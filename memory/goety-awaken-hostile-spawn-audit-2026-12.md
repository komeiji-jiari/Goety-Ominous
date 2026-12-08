---
name: goety-awaken-hostile-spawn-audit-2026-12
description: 2026-12-08 敌对生物生成审计结论与待实施修复顺序（仅分析，未改代码）
metadata: 
  node_type: memory
  type: project
  originSessionId: 4da0930c-c02d-4887-aaa4-3a4010bf2fe3
  modified: 2026-12-08T00:40:33.925Z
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

相关：[[goety-awaken-classic-rewrite]]、[[goety-awaken-audit-fixes-2026-12]]、[[structure-entity-finalize-spawn-level-random-crash]]
