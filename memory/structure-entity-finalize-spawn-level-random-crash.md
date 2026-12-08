---
name: structure-entity-finalize-spawn-level-random-crash
description: 结构 NBT 刷怪时 finalizeSpawn 跑在世界生成线程，用 level().random 会多线程崩，要用 this.random / worldIn.getRandom()
metadata: 
  node_type: memory
  type: project
  originSessionId: e36ba249-72cc-46cb-a8c7-adddb0ffbb3e
  modified: 2026-11-05T17:18:15.324Z
---

结构模板（如 `goetyominous:heretic_watch_tower`）里的实体在 `StructureTemplate.addEntitiesToWorld` → Forge `onFinalizeSpawn` 里被创建，执行线程是**区块生成 worker 线程（Worker-Main-N）**，不是主线程。此时：
- `this.level()` 是真实的 `ServerLevel`（`pLevel.getLevel()`），`this.level().random` 是**全局共享**的 `LegacyRandomSource`，带 `ThreadingDetector`。主线程生成任务和 worker 同时调就抛 `IllegalStateException: Accessing LegacyRandomSource from multiple threads`（2026-11-05 实例：`Zealot.populateDefaultEquipmentSlots` 第 240 行 `this.level().random.nextInt(2)`）。
- `worldIn.getRandom()` 是 `WorldGenRegion` 自带的 `RandomSource`（`f_9482_`），每个生成区域独立，是安全的；vanilla `Mob.finalizeSpawn` 也是这么用。
- 实体自己的 `this.random` 是每实体 `RandomSource.create()`，也安全（上游 1.16 时代 `populateDefaultEquipmentSlots(DifficultyInstance)` 就是这么写）。

**Why:** 崩溃只在结构生成时偶发，且报错名是随机源多线程访问，很容易误判成 modernfix/oculus 之类；实际是代码在生成线程碰了全局 random。

**How to apply:** 凡是会被结构 NBT 刷出的实体，`finalizeSpawn` / `populateDefaultEquipmentSlots` / `populateDefaultEquipmentEnchantments` 里只用 `this.random` 或 `worldIn.getRandom()`，**禁止 `this.level().random`**。运行时（tick、法术召唤）用 `level().random` 无妨。相关：[[forge-entity-sized-vs-getdimensions]]
