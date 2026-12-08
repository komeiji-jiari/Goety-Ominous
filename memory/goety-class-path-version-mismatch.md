---
name: goety-class-path-version-mismatch
description: 编译期 Goety 与运行时 Goety 版本不一致时，被挪包的类只在首次解析时抛 NoClassDefFoundError；2.5.61.1 把 FireBreathSpell 从 spells 根挪进 spells.nether
metadata: 
  node_type: memory
  type: reference
  originSessionId: 4da0930c-c02d-4887-aaa4-3a4010bf2fe3
  modified: 2026-12-07T17:30:06.343Z
---

**知识点：第三方 mod 的类引用是编译期常量，JVM 懒解析，所以跨版本挪包不会在启动时报错，而是在第一次执行到该引用时才炸。**

2026-12-07 实例：`Goety-Awaken-Classic` 编译依赖 `libs/goety-2.5.56.0.jar`，测试实例运行 `goety-2.5.61.1.jar`。2.5.61.1 删除了根路径 `com.Polarice3.Goety.common.magic.spells.FireBreathSpell`，只保留 `...spells.nether.FireBreathSpell`（2.5.56.0 两份都有）。mod 加载全程无事，直到开创造栏悬停术士仆从蛋：

- Goety `ServantSpawnEggItem.m_7373_` tooltip → `EntityType.create` 实例化 `SorcererServant`
- 该类静态初始化里 `SorcererSpell.FLAMES = new FireBreathSpell()` → 首次解析旧 FQN
- `java.lang.NoClassDefFoundError: .../spells/FireBreathSpell`，`Caused by: ClassNotFoundException`，栈顶 `ModuleClassLoader.loadClass`
- 判据：类明明编译过、mod 也能加载，错误只在特定交互触发 ⇒ 先查二进制版本漂移，别怀疑 mixin/refmap

**排查配方（类存在性）：**
1. `grep -rhoE "^import (static )?com\.Polarice3\.Goety\..+;" src` 取全部 import
2. `unzip -l <运行时 jar> | awk '{print $4}' | grep '\.class$' | sed 's#/#.#g; s/\.class$//'` 取类表
3. `comm -23` 比对；**嵌套类会误报**——源码 import `Outer.Inner`，jar 里是 `Outer$Inner`（这次 `AbstractIllagerServant.IllagerServantArmPose` 就是假阳性）
4. 顺带 `grep` 全限定名字面量（不经过 import 的引用）

**修法**：改成两版都存在的路径 `spells.nether.FireBreathSpell`；用 `javap -p` 核对 API（`mobSpellResult` 两个重载都在父类 `Spell`：`(LivingEntity, ItemStack)` 与 `(LivingEntity, ItemStack, SpellStat)`，返回 void）。`FireBreathSpell` 在 2.5.61.1 只多一个父类方法 `getSpellType()`，其余签名一致。

**通用铁律**：编译依赖 jar 必须与目标运行时对齐（见 [[goety-compile-jar-source-of-truth]]）；要兼容多版本时只用交集类/方法，并跑上面的 import-vs-jar 审计。相关：[[goety-awaken-classic-rewrite]]。
