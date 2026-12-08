---
name: wind-shrine-apron-deviations
description: 烈风神庙外围地形：2026-11-19「除 bug 外 1:1」方针仍生效；2026-11-22「外围回归原版地形」试点同日已按用户令撤销
metadata: 
  node_type: memory
  type: project
  originSessionId: a9f48bf4-cebb-4be8-a0a2-d12693257216
  modified: 2026-11-22T12:10:08.631Z
---

环形"平原"来自 `WindShrineBlend` 的 `foot()`：脚线 `peaksFoot = summitY - 85`，外缘 `150×(0.75~1.25)` 格 smoothstep 抬升，`settle()` 连水源也填成土/石。属刻意机制（上游 `VivideruWorldConfig` 注释明说 classic=false 时有 mountain、terrain shaping、wings、Windswept Peaks biome），但无环形结构/装饰/材质/群系适配，低地被抬成一圈裸环是副产物。

2026-11-18 曾批准、同日稍后经用户令**撤销**的两处偏离（已恢复 1.21.1 原样，勿再加回）：
1. ~~`WindShrineTerrain.rebiomeRaised()`~~ 已删除（连带 `WindShrineBlend.landGrid()` 包内 helper、`isAquatic()`、`paintBiome()`）；`settle()` 恢复上游直接 `area()` + `new LandGrid(...)` 写法。
2. ~~`rebiome()` 只涂 `column.active && profiled`~~ 已恢复上游 `shaped = column.active`，`Column.profiled` 字段一并删除。
3. ~~山脚 `foot()` 三层噪声偏离~~ **2026-11-18 用户令改回 1.21.1 同款**：已恢复上游两层噪声（`0.025/0.07`）、`FOOT_RELIEF=6`、`dd/16`。
4. `extent` Lipschitz 包络（整形范围判定）：2026-11-18 晚曾撤销，2026-11-19 白天恢复，**同日用户澄清"我说的是要孤岛 不是不要孤岛"后彻底删除，恢复 1.21.1 原样**。现 `Slope` 无 `extent` 字段，`EXTENT_RADIUS`/`EXTENT_SLOPE`/`extentLength()` 均已删；`shape()` 截断回到 `d >= slope.footStart() + FOOT_PAINT`、`pastProfile = d > footStart`；`FootField` under 回到 `d <= footStart`。warp 梯度 >1 产生的孤立距离场口袋（地形孤岛）是上游特性，**用户要的就是这个，勿再"修"**。
5. 梯田：2026-11-18 白天恢复、当晚删除；2026-11-19 先 1:1 恢复，中途曾改"只用于涂色"（`paintShift`），**同日晚用户令"除了明显是bug的以外都按照1.21.1原版来"后全部恢复上游原样**：`h = Mth.lerp(0.85·min(1,dd/12), h, shelf)`、`Column.terraced`、半径 2 平滑（中心权重 3）、`(!terraced || naturalY-targetY>8)` 例外、`rebiome()` 用整数 `y` 无位移。`paintShift` 已删净。

6. `cleanup()` 里上游没有的"悬空 `BushBlock`/`DoublePlantBlock` 清理循环"是**刻意保留**（2026-11-19 用户令："这个别删 这个需要"）。同日晚 4 处表层逻辑偏离已按上游同步（删 `goetySurfaceBiome()` 门控 3 处、`windsweptSurface()` 补 `peaks` 参数与 `roll < peaks*100` 红苔土分支、雪地红苔恢复 `roll < 6`、`groundCover()` 去掉 `windsweptCell` 门控）。

8. **2026-11-19 总方针：除明显 bug 外一律 1:1 复刻上游**。`WindShrineTerrain` 与上游 diff 现仅剩：清理循环、1.20.1 必需的 `section == null` 空判、`getStatus`/`Blocks.GRASS`/`CryptTerrain`/`ResourceLocation` 构造等 API 适配、`gentleRate()` helper（同式）、`apply()` 早退（行为等价）。`WindShrineBlend` 唯一差异是移植自加的 `AREA_CACHES` 区块面积缓存（性能用）；`WindShrineStructure` 的 classic 分支未移植（`classicWindShrine()` 直接返回 `Optional.empty()`）。另加一处 bug 修复：`cutColumn`/`stripAbove` 不再删除 `LEAVES`/`LOGS`——FEATURES 阶段邻块先掉树、本块后整形时会把越界树冠切半（用户报"树叶子被切一半"）；整形时本块尚无自家树，留下的只能是邻块树冠。其余照旧。改动前先跑 `sed 's/goetyominous:/goety:/g' | tr -d '\r' | diff -u -w -B` 对照 `D:\ark\java\.scratch\goety3_git\...`。

7. 2026-11-18 曾实现 `enclosed()` 8 向射线包围检测（消除外围孤岛 W 群系），当日经用户令**全部撤销**：`enclosed()`/`profileHeight()`/`ENCLOSE_RADIUS`/`ENCLOSE_STEP`/`rebiome` 的 plan 参数均已删除，涂色恢复为纯高度规则。勿再加回。

9. ~~2026-11-22 风袭山地外围改回原版地形~~ **同日经用户令撤销，文件已 `git checkout` 回提交版**（梯田量化、抬升环、距离变换 `FootField` 均恢复原样）。勿再加回；如需重做需重新确认。

旧存档已生成区块不变，验证需新世界。相关：[[wind-shrine-port-plan]]、[[wind-shrine-biome-gate-rejected]]
