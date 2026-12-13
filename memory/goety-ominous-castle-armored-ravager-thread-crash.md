---
name: goety-ominous-castle-armored-ravager-thread-crash
description: 2026-12-08 崩溃 LegacyRandomSource 多线程：GoetyNeoAwaken 的 ominous_castle 模板带 goety:armored_ravager，Goety 该实体 finalizeSpawn 无条件读 ServerLevel.random；与 goetyominous 无关
metadata: 
  node_type: memory
  type: project
  originSessionId: 850d743b-c946-4594-8bc9-c3e38dc11f1b
  modified: 2026-12-08T16:42:57.756Z
---

2026-12-08 16:23 测试实例崩溃 `Accessing LegacyRandomSource from multiple threads`（栈顶 vanilla `NaturalSpawner.m_47062_`，Suspected Mods: NONE）。根因已定位：

- 结构模板放置实体时 `StructureTemplate`（1.20.1，SRG 行 363）对每个 Mob 调 `m_6518_(..., MobSpawnType.STRUCTURE, ...)`，跑在区块生成 worker 线程。
- Goety 2.5.61.1 的 `com/Polarice3/Goety/common/entities/hostile/ArmoredRavager.finalizeSpawn` **无条件**调用 `pLevel.getLevel().random.nextInt/nextFloat`（反编译行 137–147）。worker 上 `getLevel()` 是真 `ServerLevel`，`random` 是全局 `LegacyRandomSource`；同时主线程 `NaturalSpawner` 也在用它 → 撞 ThreadingDetector。
- 触发来源：**GoetyNeoAwaken 0.21** 的 `data/goetyneoawaken/structures/ominous_castle.nbt` 模板里带 `goety:armored_ravager`（全整合包 jar 扫描，只有这一处结构模板会触发该路径）。
- 同签名但安全：Goety 的 Warlock/Conquillager/Piker 只在 `MobSpawnType.EVENT` 分支读 `level().random`，Trampler 只在 raid 分支；GlacialWall/TotemicWall 是法术召唤、模板里没有。
- 正确修法（上游一行）：`pLevel.getLevel().random` → `pLevel.getRandom()` / `this.getRandom()`。本地若需应急，可给 ArmoredRavager.finalizeSpawn 加 mixin 把 `ServerLevel.random` 换成 `worldIn.getRandom()`（需用户同意）。
- 与 goetyominous 16:18 部署的 A 组 jar 无关：A 组只改风神殿地形/perf，栈里无本模组帧，worldgen 层全仓库无 `level().random`。

**Why:** 该崩溃只在「生成预言城堡 + 同时自然刷怪」时偶发，容易误判为刚部署的模组；且报告里 Suspected Mods 永远 NONE、只打印被撞线程栈。

**How to apply:** 再遇此签名先查是否有 ArmoredRavager（ominous_castle）在生成；验证可新世界 `/locate structure goetyneoawaken:ominous_castle` 过去复现。同类问题见 [[structure-entity-finalize-spawn-level-random-crash]]。
