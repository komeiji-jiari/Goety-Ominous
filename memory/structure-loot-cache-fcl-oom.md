---
name: structure-loot-cache-fcl-oom
description: 疑似 FCL/手机进档卡死根因：StructureLootCache 每次数据包重载全量解压所有模组 structures，LM space_station 解压后 217MB；待崩溃日志确认
metadata: 
  node_type: memory
  type: project
  originSessionId: 7e87f195-12b8-4a6b-8071-7a2b2aeadbe0
  modified: 2026-11-08T21:55:07.840Z
---

2026-11-08 用户转述报告：FCL（安卓）上「凶兆 + 传奇怪物(LM)」单独可进档；再加其他联动模组就进不去/卡退，并称容易数据包损坏、读档与建世界奇慢甚至闪退。

**已定位的最可疑点（未实锤，等崩溃日志）**：`common/explore/StructureLootCache`（由 `ExploreEvents.onAddReloadListener` 无条件注册）在**每次数据包重载**（建世界、每次进存档）时：

1. `manager.listResources("structures", …*.nbt)` 扫描所有已装模组的结构模板；
2. `NbtIo.readCompressed(stream)` 把每个 NBT 完整解压成 `CompoundTag` 对象树（1.20.1 的 `readCompressed` 内部是 `NbtAccounter.UNLIMITED`，无上限）；
3. 递归遍历整棵树找 `LootTable`。

实测（本机 `libs/` 与 `.scratch/allmods/`）：
- 一个常规整合包：2482 个结构 NBT，压缩后 83.8 MB；
- LM 2.1.20/2.2.3 自带 `space_station.nbt`：压缩 17.4 MB → **解压后裸 NBT 217 MB**；同系列大部件解压 15–20 MB；我们自己的 `fiery_bulwark.nbt` 13.1 MB；
- 对象树堆占用通常是二进制体积的数倍，FCL 小堆下极易 OOM/长时间卡在加载。

解释力：LM 是唯一带这个巨物的模组，所以「有 LM 才出问题」；再加别的模组抬高基线内存，就从慢变崩。PC 堆大可存活，作者本机难复现。
注意：`OutOfMemoryError` 不是 `RuntimeException`，现有 per-file catch 接不住，重载线程直接挂 → 表现为存档进不去。

**已核实不是原因的方向**：模组没有任何往世界/数据包目录写文件的代码（只有启动建配置目录）；内置兼容包缺失时原版 `PackRepository.rebuildSelected` 是静默忽略，不会导致世界加载失败。所谓「数据包损坏」更可能是进程被安卓低内存杀掉时正在写盘的连带结果。

**待办**：先要 `logs/latest.log` + `crash-reports/`，搜 `OutOfMemoryError`、`Tried to read NBT tag that was too big`、`StructureLootCache`、`Failed to reload`。

**候选修法（2026-11-08 已写好但按用户要求撤回、未提交）**：
- 最小补丁：`NbtIo.read(new DataInputStream(new FastBufferedInputStream(new GZIPInputStream(stream))), new NbtAccounter(16L*1024*1024))`，超限文件走原有 catch 跳过；16 MB 能保住 `fiery_bulwark`(13.1 MB)，会丢掉 LM 空间站本体及 15.9–20 MB 的大部件索引。
- 更彻底：把整份扫描改成懒加载/后台构建（只在首次开远征指南针时跑），进档完全不扫。

相关：[[expedition-system-plan]]、[[goetyominous-test-instance-and-logs]]
