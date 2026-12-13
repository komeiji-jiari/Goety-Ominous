---
name: goetyominous-plushie-states-gc-stutter
description: 玩偶旧状态空间(72.6万)≈1.5GB常驻堆，撑爆朋友3G堆致700-800ms/2s卡顿；实测+JFR证据；修复已提交推送
metadata: 
  node_type: memory
  type: project
  originSessionId: 850d743b-c946-4594-8bc9-c3e38dc11f1b
  modified: 2026-12-08T15:20:01.258Z
---

2026-12-08 诊断「进世界约每 2 秒卡 700–800 ms」：

**根因是 GC，不是周期任务。** 旧版玩偶 10,368 状态/方块（ROTATION16×WATERLOGGED2×SIZE3×PART9×LAYER3×FACING4）× 70 方块 = 725,760 个常驻 BlockState。Vanilla `StateHolder.m_61133_`（populateNeighbours）为每个状态建一个稠密 `ArrayTable`（行=属性数，列=属性的值并集，整数 0..15 高度重叠 → 每状态约 2.1 KB，实测见下），且 `getStateForPlacement` 期间每状态再造 31 个临时 HashMap。

**实测**（Guava 31.1 + JDK17 微基准，`.scratch/TableSize.java`）：旧形态 2110 B/状态 × 725,760 ≈ **1.53 GB**；新形态 2003 B/状态 × 53,760 ≈ **108 MB**。节省约 1.4 GB 存活堆（省的是状态数量，不是每状态体积）。

**JFR 证据**（屎实例 2026-12-08 14:04 旧 jar，`D:\ark\.scratch\stall_1406.jfr`）：125 s 内 147 次 GC、总暂停 13.5 s（10.8%）、19 次 >100 ms、最大 954 ms，全部 G1 Evacuation Pause；标题界面期间 After-GC 存活堆 1.2→3.2 GB（MaxHeap 6.1 GB 系 ergonomic）。ExecutionSample 栈命中 `StateHolder.m_61133_`/`StateDefinition`/`Block.<init>`。朋友 3 GB 堆 → 存活集逼近上限 → 每 1–2 s 一次长停顿，与描述同型。

**周期性审计**：GO + Goety 2.5.5.6 全部 Server/Level/Player/ClientTick、全部 BE ticker、%N 实体逻辑、getAllEntities 调用点、mixin——无 700 ms 量级、~2 s 周期的代码。最接近的 2 s 周期是 Raycat 护符（`tickCount % 40`，16 格实体扫描，条件触发）。

**修复**（MASTER 取代 PART+LAYER：768 状态/方块，共 53,760）：源码已改（`PlushieBlock.java`、`HimPlushieRitual.java`）。2026-12-08 14:24 clean build（含 refmap），jar 已拷入屎实例（sha256 86ec9bf8…）；javap 确认新 class 只有 ROTATION/WATERLOGGED/SIZE/FACING/MASTER，无 PART/LAYER。2026-12-08 15:16 含 tag 修正重新 clean build（sha256 2b26232b…，未装入屎）；同日已提交 `69097226`（状态压缩）与 `51537747`（tag 命名空间）并推送 origin/master。

**实测验证**（2026-12-08 14:59 运行，`屎/logs/stall.jfr`，283 s 含启动+进世界）：368 次 GC pause、总暂停 3.48 s（1.2%）、平均 9.5 ms、最长 114 ms、>100 ms 仅 1 次；GC 后存活堆峰值 1,019.8 MB。对比旧 jar（125 s）：147 次、总 13.5 s、最长 954 ms、存活堆 3.2 GB。结论：3 GB 堆环境下不再有 700–800 ms/2 s 的停顿。启动最大无日志空档 26 s（模型烘焙），其余 17–34 s 空档均为暂停存档/传送。

**同日日志审计**（与本次改动无关）：测试实例只装 5 个 mod（Patchouli/Goety/Curios/GSW/GO），jar 的联动数据无条件发布 → 18 个 tag（54 条）、31 张战利品表（93 条）、48 个纹饰调色板加载失败，均属缺联动 mod 的噪音。真 bug 一处：`data/goety/tags/entity_types/void_touched_immune.json` 写 `goety:grim_monarch`，实际注册名 `goetyominous:grim_monarch`；2026-12-08 已修（仅改命名空间）。`golden_piglin_statue_raw` 的 "Missing axis" 是原版预扫描误报（实际走 free_rotations loader 自读 template，渲染正常）。

**旧世界兼容（2026-12-08 补充）**：旧巨型玩偶存档只带原点 BE（`newBlockEntity` 只在 PART=0/LAYER=0 创建，setBlockState 会主动建 BE 并保存）。新版加载后 8 个 part 格因 palette 丢弃 part/layer 且 master 默认 true 变成伪 MASTER——但**视觉只渲染一次**（无 BE 的格子不渲染），症状是：每格各报一个 3×3 足迹 → 周围多 2 格隐形碰撞/选取框；点非原点格挤压无效；拆任一格按该格为锚点清 3×3×3。2026-12-08 曾加 BE 首次 tick 的一次性自愈，用户令删除（「不需要这个」），源码已恢复，勿再加回；屎实例 jar（14:14）本就不含该改动。

副作用发现：7 张贴图文件名含大写（U-Tsar*/PYKO01/Melechlyon/Alasj_xiaoniao，在 `textures/block/plushie/`）被资源包加载器判非法路径忽略，对应玩偶缺贴图；未改。

相关：[[structure-loot-cache-fcl-oom]]、[[wind-shrine-generation-perf]]
