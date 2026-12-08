---
name: zombie-illager-servant-required-mechanics
description: Goety 僵尸/骷髅灾厄村民仆从（以僵尸卫道士、骷髅掠夺者为基准）的继承与机制清单，换皮不能只换贴图
metadata:
  node_type: memory
  type: project
  originSessionId: 7df24abb-31ca-49fe-9468-e77130da5600
  modified: 2026-11-27T11:42:17.313Z
---

2026-11-24 重做僵尸巡查官/骷髅征服者时，对照 Goety 9474033 的 `AbstractZombieVindicator`/`ZombieVindicatorServant`/`ZombieServant`、`AbstractSkeletonPillager`/`SkeletonPillagerServant`/`AbstractSkeletonServant` 修正：

- **继承（2026-11-24 用户推翻旧结论）**：
  - 僵尸巡查官 `ZInquillagerServant extends ZombieServant`，对照 `AbstractZombieVindicator`。
  - 骷髅征服者 `SkeletonConquillagerServant extends SkeletonPillagerServant`（→`AbstractSkeletonPillager`→`AbstractSkeletonServant`）。
  - 不要挂 `AbstractIllagerServant`；它的 `registerGoals` 带 `MakeLove`，会让骷髅繁殖。
- **阳光**：模型上的帽子不是 HEAD 装备，挡不了 `servantSunBurn`；要免疫必须 `isSunSensitive()=false`（两者现在都这么写）。
- **举手**：僵尸模型 `setupAnim` 对 `ZInquillagerServant` 调 `AnimationUtils.animateZombieArms`，并隐藏 crossed `arms` 组、显示 `leftArm`/`rightArm`；原 `InquillagerServantModel` 没调所以不举手。
- **施法动作（2026-11-24 补）**：僵尸版不能继承 `SpellcasterIllagerServant`，自带 `DATA_CASTING` 同步位 + `spellCastingTickCount`（NBT `SpellTicks`）+ `CastingSpellGoal`(1) 复刻上游施法姿态；`getArmPose()` 施法时返回 `SPELLCASTING`，模型据此走 `switch` 的 SPELLCASTING 分支而非僵尸举手。⚠️ 治疗 Goal 不能 `setFlags(MOVE/LOOK)`——`GoalSelector` 允许优先级数字更小的 Goal 抢占同 flag，施法 Goal(1) 会把治疗 Goal(2) 顶掉导致治愈不触发（上游 `SpellcasterUseSpellGoal` 本来就不带 flag）。粒子照抄 `spellParticles()`：`ENTITY_EFFECT` ×2、头部 y+1.8、两侧 0.6；颜色因 `IllagerServantSpell.spellColor` 是包内字段而写死 SUMMON_VEX 的 0.7/0.7/0.8。
- **模型泛型**：`InquillagerServantModel`/`ConquillagerServantModel` 改为 `<T extends Mob>`，用 `getIllagerArmPose` resolver 兼容 `AbstractIllagerServant` 与两种新仆从；渲染器分别用 `ZInquillagerServantRenderer`、`SkeletonConquillagerServantRenderer`。
- **移速（2026-11-27 用户确认）**：僵尸巡查官与僵尸绯红卫兵 `MOVEMENT_SPEED` 都应硬编码 **0.23**，对齐 `AbstractZombieVindicator`/`ZombieServant`（活卫道士/活巡查官 0.35）。僵尸巡查官重做时属性块照抄活巡查官误留 0.35；僵尸绯红卫兵原为 `CrimsonGuardSpeed - 0.04`（0.24），均已改为 0.23。2026-11-27 又按用户令删除了全部 5 个移速配置键（`crimsonGuardSpeed`/`imperialChasseurSpeed`/`pyrologerServantSpeed`/`piglinDrummerSpeed`/`grimMonarchSpeed`），相关生物各自硬编码原默认值（0.28/0.3/0.3/0.38，僵尸鼓手 0.33）。
- **亡灵身份**：`ZombieServant`/`AbstractSkeletonServant` 自带 `UNDEAD`；ZInquillager 额外保留女巫抗性。
- **音效**：僵尸巡查官 `ZOMBIE_VILLAGER_*`（含 STEP）；骷髅沿用骨系音效。
- **Necro 转换**：新基类不是 `RaiderServant`，没有 `getNecroConvert`，旧的返回 null 写法删掉；敌对 `Inquillager`→`ZInquillagerServant` 仍由 `IllagerNecroConversionEvents` 处理并复制 outfit（分支同时认 `InquillagerServant`/`ZInquillagerServant`）；`InquillagerServant.convertTo` 也补了目标 outfit。
- **金苹果治愈**：`ZInquillagerServant` 保留 `canConvert()=isNatural()`、3600–6000 tick、铁栏杆/床加速、事件 16/1027、NBT `ConversionTime`/`ConversionPlayer`；治愈目标 `INQUILLAGER_SERVANT` 并恢复 outfit。
- **装备/回血**：腐肉回血、剑/斧和护甲右键由 `ZombieServant` 提供；默认铁剑 + 火焰附加 II；骷髅骨回血、弩/剑/护甲由 `AbstractSkeletonServant` 提供。
- **骷髅专属**：保留瘟疫光环（`ILLAGUE`，8 格，非亡灵/非友方）和烟花弩弹（覆写 `getProjectile`）；骨系 thin-bone 模型仍用 `SKELETON_CONQUILLAGER_SERVANT_LAYER`。
- **标签/注册**：仍进 `zombie_servants`/`skeleton_servants`；属性事件分别用 `ZInquillagerServant.setCustomAttributes`、`SkeletonConquillagerServant.setCustomAttributes`。
- **有意保留的上游行为**：`ZombieServant.finalizeSpawn` 的婴儿/南瓜与骷髅 pillager 的 hostile 转化仍在（僵尸巡查官 `isBaby`/`setBaby` 覆写 no-op，水下转化关闭）。

相关：[[zombie-skeleton-name-check-undead]]、[[servant-spawn-egg-item-model]]、[[spawn-egg-base-color-from-skin]]、[[goety-servant-limit-two-channels]]、[[z-hostile-fungus-thrower-not-undead]]
