---
name: wind-shrine-port-plan
description: 烈风神庙 1:1 移植的完整方案底稿位置与三条最容易丢的结论
metadata: 
  node_type: memory
  type: project
  originSessionId: d1dddabb-744b-4c08-847c-b1c15e8b18d7
  modified: 2026-11-18T14:17:48.737Z
---

烈风神庙（Goety 3.2.3 → 1.20.1）移植的完整方案底稿在 `D:\ark\java\.scratch\wind_shrine_port_plan.md`，新会话先读它即可恢复全部结论。

底稿里最容易在压缩后丢失的三条：

1. 上游模板是「三套」：新版 `structure/wind_shrine/`（68 个，1.21 NBT）、经典 `structure/wind_shrine_classic/`（57 个，图案名 `goety:gale`，**1.20.1 不可用**）、legacy `structures/wind_shrine/`（57 个，与 base 2.5.60.6 完全一致，经典模式直接用它）。
2. 1.20.1 战旗按 `BannerPattern.hashname` 查表，必须写 `{"Pattern":"gale","Color":0}`；带命名空间会丢图案。
3. 不需要移植 665 行 `StructureTerrain`：神庙不在其 `PROFILES` 里，仓库 `CryptTerrain` 已有等价的 `structureState/enter/exit/refreshHeightmaps`；只需把 `WindShrineTerrain.apply/cleanup` 和 `WindShrinePlans.reservesSurface` 并进现有 `CryptChunkGeneratorMixin`。

**Why:** 这轮结论是五轮审计 + 官方 1.20.1 映射源码核验得来的，重查成本极高。

**How to apply:** 实施前先定命名空间方案（覆盖 `data/goety` vs 自建 `goetyominous:` + 改写 241 个 jigsaw id），再按底稿第 9 节顺序推进。相关铁律见 [[windy-port-1to1-principle]]、[[port-data-fidelity-rule]]、[[api-must-be-empirically-verified]]。
