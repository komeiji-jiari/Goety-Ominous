---
name: goety-awaken-hostile-spawn-audit-2026-12
description: 2026-12-08 敌对生物生成审计结论与待实施修复顺序（仅分析，未改代码）
metadata: 
  node_type: memory
  type: project
  originSessionId: 4da0930c-c02d-4887-aaa4-3a4010bf2fe3
  modified: 2026-12-08T00:57:33.459Z
---

2026-12-08 对 `D:\ark\Goety-Awaken-Classic` 做了敌对刷怪/内存/TPS 两轮审计，只分析未改任何文件。用户当天收工。

已核实的关键结论：
- SpawnPlacements 未注册类型 = NO_RESTRICTIONS 且谓词恒 true（`SpawnPlacements.java:52-65`）；ICE_CREEPER/BOULDERING/JUNGLE/FROZEN 确实缺失注册（`GoetyAwakenClassic.java:285-297`），IceCreeper 属 Owned 要用 `Owned::checkHostileSpawnRules`。
- 结构刷怪覆盖仍走 `NaturalSpawner` 的 `MobSpawnType.NATURAL`（`ChunkGenerator.getMobsAt` + `NaturalSpawner.java:175/217`），所以 HostileWildfire 95% NATURAL 剔除对结构刷出的也生效，不是 bug。
- Forge 1.20.1 区块卸载**不**发 `EntityLeaveLevelEvent`（`PersistentEntitySectionManager.unloadEntity`），该事件只在 discard/维度切换等走 `onTrackingEnd` 时发出；`EntityJoinLevelEvent` 在实体插入 section **之前**发出（同文件 :78-81），所以 join 里加的实体不会被自家计数逻辑拦住。
- `ApostleUpgradeManager.isMarkedForUpgrade` 内部 `getUpgradeData` 无条件 put，且 `ApostleUpgradeEvents.onPlayerTick` 缺 isClientSide → 全服所有 LivingEntity（含客户端）被强引用永久缓存。
- `MobEnchantEventHandler.onLivingTick` 每个生物每 tick 调 `processResurrection` → 队列/粒子按生物数放大。
- `EnhancedEntityEvents` 用自增 int entity.getId() 当 HashSet 键且永不清空：换世界 ID 重用会静默跳过增强；各 apply 本身按修饰符 UUID 幂等，Set 可删。八个增强默认全 true。

建议实施顺序：ApostleUpgradeManager 泄漏 → 复活队列改 LevelTick → Enhanced Set → 复活 leave 加 isDeadOrDying / 失败删条目 → join 转换分支加 return → 补 4 个 SpawnPlacements → 客户端 boss 条 remove / 死代码 / MultiShot try-finally / 杂项每 tick 浪费。

第三遍（同日）补充，仍未改代码：
- `EntityJoinLevelEvent.loadedFromDisk()` 在 1.20.1 可用（`PersistentEntitySectionManager.java:79` 传入，`EntityJoinLevelEvent.java:60` 读取）。`MobSpawnEventHandler.onEntityJoinWorld` 未判 → 区块重载反复重掷：`forge:spawn_type` 持久化（`Mob.java:433/480`），`finalizeSpawn` 写 spawnType（`Mob.java:1034`）；Bouldering/Frozen/JungleZombie 均 `extends Zombie`，重载后再次按 25%/50% 被 discard 换满血新个体，命名/装备丢失；HostileWildfire 每次重载 95% 被删。转换分支缺 return：cold+mountain 重叠群系一次 join 可一换多并递归。
- `HostileWildfire.isNaturalSpawn` 不写 NBT：重载后 5% 幸存者开始显示 boss 血条。
- `SpecialServantEvents.lastMoneyAmounts` 是 `static Map<Entity,Integer>`，右键交易即 put、从不 remove（独立泄漏）；其 onPlayerTick 不判 isClientSide，每玩家每 tick 64 半径全实体扫描（ApostleUpgradeEvents 再扫一次）。
- Apostle 泄漏驱动点补实：`ApostleUpgradeEvents.onLivingTick` 对每个 LivingEntity 每 tick 调 `isMarkedForUpgrade` → `getUpgradeData` 无条件 put；onPlayerTick 无 isClientSide，客户端也灌入。
- `AttributeModifierManager.RAMPAGING_END_TIME`（static HashMap<UUID,Long>）只在 onEffectRemoved 删；带效果死亡/卸载留坑，每实体每 tick 查一次（双端）。
- `ModEffectsEvents` 玩家攻击双触发：AttackEntityEvent(onAttackEntity) 与 LivingAttackEvent(onLivingAttack) 各跑 CHAINS/SHOCKWAVE/THUNDERING（玩家约双倍触发率）。
- `ModEventHandler.onLivingTick` 无 isClientSide：双端对每个有目标的 Mob 每 tick 做 followRange×2 半径扫描。
- 结构覆盖已核实：fortress 原生 monster override（blaze10/zpig5/witherSkel8/skel2/magma3）+ wildfire weight1 ≈3.6%，再叠 95% 剔除 ≈0.18%/次；`getOrAddSpawnOverrides` 对无 override 的结构会新建，别轻易往 wildfire tag 加别的结构。
- 已核实无问题：14 类型均 MONSTER；Forge `MobSpawnSettingsBuilder.getSpawner` 返回可变 List；`addMobCharge` 参数序 (charge, energyBudget)；cold tag 的末地风险被 ice_creeper/frozen_zombie exclude tag 挡住；IceCreeper/Parched 不匹配 join 的 instanceof（不回炉）。

相关：[[goety-awaken-classic-rewrite]]、[[goety-awaken-audit-fixes-2026-12]]、[[structure-entity-finalize-spawn-level-random-crash]]
