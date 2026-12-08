---
name: wind-shrine-footprint-biome-check
description: 烈风神庙落点整片群系检查（半径128过半数）曾加过、2026-11-18 用户要求已删除，勿重新加回
metadata: 
  node_type: memory
  type: project
  originSessionId: a9f48bf4-cebb-4be8-a0a2-d12693257216
  modified: 2026-11-18T21:07:08.964Z
---

2026-11-18 曾按用户要求给 `WindShrineStructure.findGenerationPoint` 加过 `isFootprintSuitable`：在 `JigsawPlacement.addPieces` 之后，对起点周围半径 `max_distance_from_center`（JSON 128）的圆盘按 32 格网格采样 49 点，逐点用 `biomeSource.getNoiseBiome` + `this.biomes()` 判定，过半数命中才生成（起因：恶地存档里起点是 stony_peaks 小补丁、山体却铺进 eroded_badlands/savanna）。

**同日用户要求"删除那个128格的地形生成限制"，已整段删除**（方法、调用点、`QuartPos`/`Biome` import 一并清掉），现只保留 `isSiteSuitable` 的高度/坡度检查；`max_distance_from_center` 仍作为拼图生成参数传给 `JigsawPlacement.addPieces`，不是群系门。

**How to apply:** 不要按旧记忆把它加回来。删掉后神庙在 `#goetyominous:has_structure/wind_shrine` 群系内只要 `isSiteSuitable` 通过就会生成。相关：[[wind-shrine-apron-deviations]]、[[windy-port-1to1-principle]]
