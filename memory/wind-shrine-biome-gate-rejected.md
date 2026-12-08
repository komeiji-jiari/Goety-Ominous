---
name: wind-shrine-biome-gate-rejected
description: 烈风神庙“均匀打点”是上游 3.2.3 自带行为，不是移植/门控引入；按群系门控的版本曾被用户要求撤销
metadata: 
  node_type: memory
  type: feedback
  originSessionId: a9f48bf4-cebb-4be8-a0a2-d12693257216
  modified: 2026-11-18T16:12:50.972Z
---

2026-11-18 试过把 `WindShrineTerrain` 里红苔/赭草/松树/岩石的写入按“该列是否已重绘为 windswept_peaks / jagged_peaks”门控，用来阻止峰脚把本群系方块刷进邻居群系。用户实测后要求撤销。

**Why:** 用户后来发现，“均匀打点”的观感上游 3.2.3 本来就有（`windsweptSurface` 的分支 `roll < peaks * 100` 概率红苔、`groundCover` 的 `roll % 7 < peaks * 7` 概率赭草/赭蕨/枯灌木），不是门控或移植新加的；但门控版本仍被要求撤销。上游“方块带比群系带略宽一档”的软过渡是有意设计（`.scratch/goety3_git` 10e104de 与本仓库该段逐行一致）。

**How to apply:** 遇到“均匀打点”先说明是上游 1:1 的坐标哈希概率撒点，不要归因于移植或某次改动；要改观感需用户明确要求。2026-11-18 曾按用户要求删除雪面/草土概率红苔，实测后用户又要求恢复到 15:27 的上游带撒点版本，`windsweptSurface` 已与上游逐行一致；不要再擅自去撒点。相关：[[windy-port-1to1-principle]]、[[wind-shrine-port-plan]]
