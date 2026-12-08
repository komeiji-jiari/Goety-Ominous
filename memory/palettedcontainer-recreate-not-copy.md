---
name: palettedcontainer-recreate-not-copy
description: 1.20.1 的 PalettedContainerRO.recreate() 生成“默认值填满”的新容器而非拷贝；原地改群系必须强转 PalettedContainer 再 set
metadata: 
  node_type: memory
  type: reference
  originSessionId: a9f48bf4-cebb-4be8-a0a2-d12693257216
  modified: 2026-11-18T16:24:49.427Z
---

1.20.1 `LevelChunkSection.biomes` 字段类型是 `PalettedContainerRO<Holder<Biome>>`，`getBiomes()` 返回只读接口，没有 `set`。`recreate()` 的实现是 `new PalettedContainer<>(registry, this.data.palette.valueFor(0), strategy)` —— 用**调色板槽 0 的值填满整格**的新容器，不是复制原数据。原版只用它配合 `read()`/`fillBiomesFromNoise()` 全量覆写。

2026-11-18 烈风神庙移植踩坑：`WindShrineTerrain.rebiome()` 用 `recreate()` 建容器只 set 了目标格，同 section 其余格全被替换成该 section 的 palette 0（通常是低海拔草群系），导致群系带上大量原版草/花。上游 1.21.1 是把 `getBiomes()` pattern-match 成可写的 `PalettedContainer` 原地 `set()`。

**How to apply:** Java 17 不允许 `instanceof PalettedContainer<Holder<Biome>>` 这种泛型模式；写成 `instanceof PalettedContainer<?>` 判断后强转 `(PalettedContainer<Holder<Biome>>) section.getBiomes()` 再 `set`，语义与上游一致。相关：[[windy-port-1to1-principle]]、[[wind-shrine-port-plan]]。
