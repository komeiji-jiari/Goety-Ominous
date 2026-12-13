---
name: wind-shrine-snowy-plains-only
description: 2026-12-09 烈风圣地改到三个寒带山地（frozen_peaks/jagged_peaks/snowy_slopes）替代原版风神庙；雪原试点被否决，Biome 雪抑制 mixin 已恢复
metadata: 
  node_type: memory
  type: project
  originSessionId: 55ade029-2525-4848-8328-50f738f0ee95
  modified: 2026-12-09T21:30:31.898Z
---

2026-12-09 用户决定：烈风圣地（gale_sanctum）不再做新旧替换，Goety 原版 `goety:wind_shrine` 在山地/丘陵照常生成。

- 雪原试点当天被否决：用户「雪原生成结构删了 效果不好」，标签一度清空；随后用户令「frozen_peaks/jagged_peaks/snowy_slopes 这三个替代为圣地」，`has_structure/gale_sanctum` 现为这三个寒带山地，圣地在其中生成。
- 替代实现：新建 `JigsawStructureWindShrineMixin`（`JigsawStructure.findGenerationPoint` HEAD），当结构是 `goety:wind_shrine` 且 `WindShrineStructure.isColdSite(context)` 为真（即候选区块的群系在圣地标签内）时返回空，原版神庙在三个寒带让位；其余山地/丘陵原版照常生成。`isColdSite` 用 summit_y=222 采样，深度参数仍落在表层群系族，与圣地自身的群系门控完全对称。
- 同日用户「不追加」：已删除 `data/minecraft/tags/worldgen/biome/is_mountain.json` 与 `is_hill.json` 两个追加文件，原版风神庙恢复只在原版山地/丘陵标签生成；`goetyominous:windswept_peaks` 不再属于 `is_mountain`（`is_overworld` 仍保留）。
- 删除 `WorldGenConfig.classicWindShrine` 配置项及全部开关分支（8 个调用点），新神殿路径成为唯一路径。
- 旧的 `JigsawStructureWindShrineMixin`（整庙委托给圣地、配 classicWindShrine 开关）曾删除；现以新的冷区替代版重建，不再有 classic 配置。
- `BiomeWindShrineMixin` 曾于同日删除，但当晚上用户报「十字雪线涨回来了」——红苔带上又出现横条纹雪层。之前「群系 temperature=0.8 所以 no-op」的判断是错的：生成期 vanilla 降雪用的冷基础群系判定仍为真，mixin 读区块调色板里的 windswept 群系来取消 `shouldSnow`，这才是红带不落雪的原因。已原样恢复（去掉 classicWindShrine 门控）；`cleanup()` 在雪层已放置后受高度图时序所限清不干净。
- 两套结构集 salt/spacing/separation 相同（1321010123/60/20）。若以后把山地群系加回自定义标签，会在相同候选区块新旧叠生成；要么保持标签互斥，要么恢复抑制 mixin。
- 测试实例里的 jar 仍是旧版（md5 d61300a1474cf8b4946ddf0f01c59ee5，不含本次寒带替代）；本次改动仅 compileJava 通过，未打 jar、未部署（等用户要求）。

相关：[[wind-shrine-apron-deviations]]、[[wind-shrine-port-plan]]、[[wind-shrine-gale-sanctum-cold-gate]]
