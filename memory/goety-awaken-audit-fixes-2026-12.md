---
name: goety-awaken-audit-fixes-2026-12
description: Goety Awaken Classic 2026-12 代码审计修复记录：A 组 1–10 + B 组全部 + 方块标签补齐，compileJava 通过、未提交
metadata: 
  node_type: memory
  type: project
  originSessionId: 31febda5-6b7c-44f0-bc8c-2bd2ed9feac9
  modified: 2026-12-04T00:46:30.619Z
---

2026-12-04 完成 `D:\ark\Goety-Awaken-Classic` 的代码审计修复，`gradlew compileJava` BUILD SUCCESSFUL；**未打 jar、未 git 提交**。审计原文在 `D:\ark\java\.scratch\audit_report.md`。

## A 组（本地引入或漏移）

1. `ResultCraftingGridSlot`：不再叠加 `super.onTake`，消除原料双倍消耗；补 `checkTakeAchievements` / `PlayerCraftingEvent`。
2. `GridItemInsertMessage`：服务端按 `remainder` 收缩背包并返还剩余，堵住伪造包刷物品；客户端插入仍可用。
3. `MaidFairyServant`：删除 TLM 反射 `addTouhouLittleMaidGoals()`，恢复普通 `RangedAttackGoal`（原反射必失败且空 catch 吞掉）。
4. `MushroomMonstrosityHostile`：空 `if (random < 0.5F)` 补 50% `MUSIC_DISC_MOOSHROOM` 掉落。
5. 生物附魔：改为实体 `IMobEnchantable.getMobEnchantCapabilityInstance()` 委托，去掉静态 map + mixin 字段双份状态，附魔随实体 NBT 落盘。
6. 刷怪：`ModMobSpawnBiomeModifier` 按上游重写（14 条规则、`MobsConfig` 开关、`COMMON_BLACKLIST`、alexscaves 排除、`addMobCharge(1.0, 0.15)`）；新增 `ModMobSpawnStructureModifier` + `wildfire_spawn` 结构标签 + `forge/structure_modifier/structure_mob_spawns.json`；补 15 个 `MobsConfig` 布尔键与对应 biome/exclude 标签；`MobSpawnEventHandler` 恢复自然 wildfire 95% 自毁。
7. 方块标签：`mineable/hoe`、`mineable/pickaxe`、`needs_iron_tool`、`needs_netherite_tool`（37 个 `requiresCorrectToolForDrops()` 全覆盖；`trial_spawner` 与上游一致不打标签）。2026-12-04 复查再补 `walls.json`、`dirt.json`、`mushroom_grow_block.json`。
8. `VizierServantRenderer`：charging 时改用 `setYRot`（同上游，不再 `setYBodyRot`）。
9. 删除 `data/forge/biome_modifier/` 下两份无效 JSON（Forge 不读该路径）。
10. `MobSpawnEventHandler`：`ResourceKey` 用 `equals` 比较；`isJungleBiome` 覆盖 jungle/sparse_jungle/bamboo_jungle；补 95% discard。

## B 组（上游同源 bug，本轮全修）

- `ExplosiveArrow`、`MushroomMissile`：加 `exploded` 幂等守卫，消除一次命中重复爆炸。
- `SilverfishEggEntity`：删 `onHitEntity` 直伤，避免直击 + AoE 两次 `extraDamage`。
- `FrostScytheSlash`：NBT `"Damage"` 改为 `setDamage(getFloat)`（原来误读进 lifespan）。
- `StarlessNightItem`：`originalHealth` 在 `hurt` 前采样，修复连锁伤害永不触发。
- `VanguardChampion`：`chargeTick == 27` 突刺移到 25–38 区间判断之前；`MeleeGoal.start()` 按距离设置 `useAttack2`。
- `TowerWitchServant`：`aiStep` 补 `healAlliesGoal.decrementCooldown()`（与 CroneServant 一致）。
- `AngryMooshroom`：删 `readAdditionalSaveData` 里冗余的 `setConfigurableAttributes()`（`Owned` 已调用）。
- `ModShulkerBullet`：覆写 `setOwner(Entity)` 同步 `ownerUUID`，修无目标分支 `isFriendly` 失效。
- `CWitherFlightPacket` / `CWitherRoarPacket` / `CWardenRoarPacket`：逻辑移入 `ctx.enqueueWork`。
- `SOpenAccessFocusMessage`：补 slot 负值、背包 `getContainerSize()`、Curios `getSlots()` 越界检查。
- `EnderAccessLecternBlock.onRemove`：掉落矩阵/结果后清空；`EnderAccessLecternContainer.stillValid` 改 `!blockEntity.isRemoved()`（**不加距离判定**，访问焦点支持跨维度）。
- `SummonApostleServant`：150/300/450 tick 音效/消息/黑暗仅服务端执行。
- `SearchWidget`：静态 `HISTORY` 加 50 条上限（同上游）。
- 复核为误报/上游一致，未改：客户端无每帧 bake；讲台清除按钮仅 tooltip 与上游相同；`trial_spawner` 无工具标签与上游相同；`zombie_darkguard`/`skeleton_vanguard` 结构标签上游亦是死标签（Goety 2.5.56.0 结构修饰器只认 necromancer）。

**Why:** 后续继续修 bug 或审查时，先确认是否已覆盖本轮，避免重复劳动；B 组虽为上游同款，用户已明确要求修。

**How to apply:** 再开修时以 `audit_report.md` 为清单基线，先跑 `compileJava` 验证；本工程不自动打 jar、不提交。相关：[[goety-awaken-classic-rewrite]]、[[windy-port-1to1-principle]]、[[no-edit-without-consent]]、[[no-auto-build-jar]]。
