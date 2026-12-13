---
name: wind-shrine-generation-perf
description: 烈风神殿世界生成性能结论与已实施优化（2026-12-11）
metadata: 
  node_type: memory
  type: project
  originSessionId: 5f981da2-fc65-495b-8334-93cdf9a5d8b5
  modified: 2026-12-11T00:12:33.905Z
---

烈风神殿（goetyominous 移植版）**没有运行时 tick 开销**，重负载全在世界生成阶段（applyBiomeDecoration / initializeLight / Blender / iterateNoiseColumn）。低配机卡顿来自：

1. 单线程尖峰：`WindShrinePlans.compute()` 生成主塔+8 翼，`planFor()` 9 次全量 O(P²) 重算；`FootField` 懒构建约 430×430 网格 × 全部 footprints（含 sqrt），粗估低配 1–3 秒。`synchronized(plan)` + `IN_FLIGHT` 让其它区块线程等它。
2. 每区块成本 × 面积：`slope_radius=192` ⇒ reach 405 / footReach 594 格；每块 WaterProfile 40×40 列扫描、20×20×footprints 的 `slope()`、96 格 `findNaturalTerrainY`；且剪枝在扫描之后才做。
3. 内存：Plan 缓存 512、FootField ~1–2MB/份、Area 缓存 1024。

**Why:** 用户反馈"低配机还是卡"，核实后成立；2026-12-08 用户选择「暂不改代码」。

**2026-12-08 A 组已实施（输出不变，compileJava 通过，未打包/未提交/未实测）**：
- `WindShrineTerrain.shape`：区块级早退——用 `profileSpan`（footprint 最高 floorAt 推出的 steep+windswept+footLength 上界，warp ≤0.3×total）得 `nearest` 上界，按 `Footprint.distanceTo ≥0.82×欧氏距` 反推可跳过区块，整块不采样；列级把 `beyond/d ≥ footStart+FOOT_PAINT` 剪枝移到 `heightAt`/`findNaturalTerrainY` 之前（纯读，语义不变）。
- `WaterProfile` 改为首个活跃列到来时才 `sample`（采样点在任何写块之前，结果相同），远处空转区块完全不扫 40×40。
- `FootField` 网格 margin 从 `reach+FOOT_BLEND_MAX` 缩为 `min(reach, PLATEAU_MARGIN+1.3×profileSpan)+FOOT_BLEND_MAX+2×STEP`（under 条件 d≤footStart ⇒ nearest≤margin+1.3×span；查询 dd<max length 必在 under+length 内，故网格可缩）。
- `WindShrinePlans`：删除 9 次全量 `planFor`，改 `PlanBuilder` 增量——片段框一次性入 `allBoxes`，`resting` 单调置真（新增框 vs 旧片段、新片段 vs 全部旧框），每步 `plan()` 只 O(P) 重建 byBox/stairs/hull；中间 partial 计划与全量重算逐步一致。

**How to apply:** 若之后要动，优先做输出不变的优化（外观 1:1 不变）：提前 `beyond/d` 剪枝、WaterProfile 每区块采样一次、FootField 网格缩到 footStart+FOOT_BLEND_MAX、planFor 增量。影响外观的选项是降 slope_radius / spacing，或给低配包加 classicWindShrine/关闭开关。改动前需用户同意。相关 [[windy-port-1to1-principle]]、[[wind-shrine-port-plan]]。

**2026-12-08 实测日志（测试实例 latest.log）**：两次可归因卡顿 16:51:04（4435ms，88 ticks）+ 16:55:44（2548ms，50 ticks），前一行均为 `explorerscompass ... RandomSpreadSearchWorker starting with 10000 max radius, 100000 max samples`，且随后 SGI 报 `goety:wind_shrine`、玩家传送到神殿。即：几秒级卡顿来自探险者指南针在服务器线程大范围搜结构（会按 STRUCTURE_STARTS 强制生成候选区块的 jigsaw start，每个候选跑 `isSiteSuitable` 25 次 getBaseHeight + size 10 拼图），不是区块生成本身；把 maxRadius 调小（如 2000）即可。区块生成方面日志无逐区块计时；SGI 在 16:51:09–11 处理附近结构、玩家 16:51:25 传送即时进殿，说明目标区已提前生成。出生点准备 6444ms/1024ms 属整体水平。

**2026-12-11 已实施（compileJava 通过，未打包/未部署）**：
- `GaleSanctumPlans.STARTS`：按 (generator, seed, structure, chunk) 缓存主殿/翼在 prune+openExits 之后的 piece 列表；`GaleSanctumStructure` 与 `GaleSanctumExpansionStructure` 的 GenerationStub consumer 先查缓存，未命中才拼装并回写。原版结构生成路径与 plan 路径不再各拼一遍（翼的 obstaclesFor 只含序号更小的翼，两路径确定一致）。
- `cleanup` 由 3 次（FEATURES 尾 + initializeLight + lightChunk）减为 1 次：只留 `ChunkStatus.initializeLight` 注入（INITIALIZE_LIGHT 状态，晚于 CryptMound，看到最终方块），删 TAIL 调用与 lightChunk 注入；`GaleSanctumTerrain.cleanup` 只保留消费 plan 的单参版本。
- `CryptPlans.reserves` 加单槽 `ReserveMemo`（generator+seed+chunk，结果与询问的结构无关）；每结构 entry 不再重复 candidates/plan/allBoxes。
- 信标旁石柱=涂色带内、整形范围外的天然尖柱（未激活列 limited=NONE），旧区块不会变；2026-12-11 用户选方案 3：`shape` 写块后加外缘削柱——`!active` 且 `field.biomeZone` 内，顶部比切比雪夫距离 2 环带最高地形高 >2、无树叶/原木/流体、冷群系的列，先收集再统一削到环带高度（`cutColumn`），置 `finalTop`/`rockFace`，不写 `snowPlan`；compileJava 通过未部署。

**不做群系的可行性（2026-12-08 调研，用户暂不改）：** 群系与结构是软耦合。只删群系（方案 A）可行且小：删 `WindShrineTerrain.shape` 里的 `rebiome` 调用、`WINDSWEPT_PEAKS_BIOME`/`cleanup` 群系门控/`windsweptSurface` 群系分支、`BiomeWindShrineMixin`、biome JSON、`patch_firethorn`、tags/lang；结构与整地不动，表面回原群系风格。A 对低配性能几乎无帮助（rebiome/cleanup 占比很小）。连整地也不要（方案 B）需改 `summit_y=222` 固定锚点为 surface 高度图并实测模板适配，属实质改造、偏离 1:1；`classicWindShrine=true` 是零代码近似但换回 base 经典神庙。
