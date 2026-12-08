---
name: gsw-as-go-library
description: Goety Ominous 已把 Goety-Soul-Witch 接成强制前置库（flatDir libs 消费）及其开发期坑
metadata: 
  node_type: memory
  type: project
  originSessionId: 0ee5d4b0-5001-4d74-9ad6-fe72b328d745
  modified: 2026-11-25T13:48:48.855Z
---

2026-11-15 起 Goety Ominous（D:\ark\java）把 Goety:Soul Witch（D:\ark\Goety-Soul-Witch，modid `goety_soul_witch`）当强制前置：FEL 学派改用 `com.goety_soul_witch.registry.ModSpellType.FEL`，控制器法术基类换成库里的 `ContinuousControllerSpell`/`BaseController`，GO 自己的重复基类已删。

- 消费方式（2026-11-25 核对 build.gradle）：已改回 flatDir——GO `build.gradle` 的 `flatDir { dir 'libs' }` + `implementation fg.deobf("blank:goety_soul_witch:<ver>")`（build.gradle:226），即把 GSW 的 jar 拷进 `D:\ark\java\libs\` 并 bump 版本号。GSW 自身仍保留 `publish` 到 `mcmodsrepo` 的配置（坐标 `com.goety_soul_witch:goety_soul_witch:<ver>`），但 GO 目前不从这里解析。`blank:` 前缀是 flatDir 的忽略 group 写法。
- **改库后必须 bump 版本或 `--refresh-dependencies` + 删 `~/.gradle/caches/forge_gradle/deobf_dependencies/com/goety_soul_witch`**，否则 GO 拿的是旧 jar。
- GO 开发期必须显式加 `implementation 'io.github.llamalad7:mixinextras-forge:0.4.1'`：Goety 本体（2.5.60.5）的 mixin 也依赖 MixinExtras，dev 环境下 fg.deobf 的 jar 不会带出内嵌依赖，否则三个 mod 全部 `ClassMetadataNotFoundException: ...Operation`。
- 两模都对 `ServantUtil$HealType.getConfig` 做 HEAD cancel，条件互斥，实测同服可共存。
- 1.0.1 起物品本体也归库：`GoetyOminousItems` 注册 fel_staff/crone_robe/crone_robe_alt/fel_core/harmonious_diamond/bat_wing/wormy_apple/wolf_tongue；GO 用 `ModCreativeTab.registerMainTabItems(GoetyOminousItems.ITEMS)` 让创造栏照收，配置 `felStaffDamage` 挪进库的 `ItemConfig`。1.0.6 起两个物品注册表（另有 `ModItems` 的 soulgather_staff/robe/hat）都进 GO 主页签，库自身没有创造页签，见 [[gsw-items-in-go-main-tab]]。
- **1.0.3 起物品注册命名空间改为 `goety_soul_witch`**（原 `goetyominous`）：模型/贴图挪到 `assets/goety_soul_witch/{models/item,textures/item}`，语言键 `item.goety_soul_witch.*`、长袍 tooltip `info.goety_soul_witch.crone_robe*`，Curios 贴图 `goety_soul_witch:textures/models/curios/...`。GO 侧所有 `"item"/"result"/"icon"/tag 值` 改为 `goety_soul_witch:*`，但**配方 ID 仍是 `goetyominous:*`**（文件在 `data/goetyominous/recipes`，Patchouli `"recipe"` 引用不动）。`ModTags.FEL_HEAL` 仍指向 `goetyominous:fel_heal`（数据在 GO）。
- 1.0.2 起巫婆长袍配套功能整体归库：`CroneCuriosUtil`、`CroneRobeEvents`、客户端粒子/按键、`CCroneRobePacket`/`CExtractPotionPacket`、Curios 渲染器+模型、`WitchRobeInventory`/`CuriosFinder`/`BrewCauldron` 三个 mixin 都在 GSW；GO 只留直接调用库 util 的内容代码。FEL `MobType` 与 `FEL_HEAL` tag 常量进库，GO 侧改为别名（同一实例，`==` 判定不变）。
- **增删 channel 包必须同时升协议版本**：GSW `ModNetwork.PROTOCOL` 1→2，GO `PROTOCOL_VERSION` 8→9（删包会让后续 id 前移）。
- 库 mixin 配置 `defaultRequire: 1`，目标方法一旦缺失会直接启动崩溃（GO 原来是 0）。
- **1.0.4 起长袍/FEL 表现类 mixin 全在库**：`HealTypeMixin`（FEL+巫婆长袍固定 1/1/1.0 与魂聚长袍治疗合并在一个 HEAD cancel 里）、`SingleStackItemMixin`（巫婆帽 tooltip，键 `info.goety_soul_witch.crone_hat*`）、`SpellFelParticleMixin`（邪能法术粒子）、`SummonedFelCrownMixin`（戴帽时 FEL 仆从永续）。GO 只保留 `SoulBoltSpellFelMixin`/`WindBlastSpellFelMixin`/`WraithSpellFelMixin` 三个法术变体。同一方法不再有两模各注一次的情况。

相关：[[mixin-interface-and-wrapoperation]]、[[goetyominous-compat-architecture]]
