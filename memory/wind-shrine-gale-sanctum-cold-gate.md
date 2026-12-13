---
name: wind-shrine-gale-sanctum-cold-gate
description: 神庙主结构更名 goetyominous:gale_sanctum，仅在寒带山群系替代 goety:wind_shrine；非寒带保留原版与 beard_box
metadata: 
  node_type: memory
  type: project
  originSessionId: 55ade029-2525-4848-8328-50f738f0ee95
  modified: 2026-12-10T20:47:17.218Z
---

2026-12-09 用户令实现：

- 主结构注册名 `goetyominous:wind_shrine` → `goetyominous:gale_sanctum`（StructureType id 同步；数据文件改 `gale_sanctum.json`）。模板池/NBT/处理器路径仍是 `goetyominous:wind_shrine/...`，`MAIN_ID`/`CLASSIC_POOL` 不变。
- 2026-12-09 用户令扩展结构也改名：`wind_shrine_expansion_a..h` → `gale_sanctum_expansion_a..h`（8 结构 JSON + 8 structure_set JSON 文件名/内部 id 同步），模板池目录 `wind_shrine_expansion/` → `gale_sanctum_expansion/`（5 文件 `name` 字段），结构类型 id 与放置类型 id `wind_shrine_expansion` → `gale_sanctum_expansion`（`WindShrineStructures`），`WindShrinePlans.WINGS`、`WindShrineExpansionStructure.START_POOLS` 同步。不改：NBT 模板路径 `goetyominous:wind_shrine/...`、`start_jigsaw_name: goetyominous:wind_shrine/expansion_start`、`wind_shrine_foundation` 处理器、Java 类名。隐藏前缀 `goetyominous:gale_sanctum` 以 startsWith 覆盖新扩展 id。
- 显示名：中文 `烈风圣地`，英文 `Gale Sanctum`。2026-12-09 用户令在 `assets/goetyominous/lang/zh_cn.json` 加 `structure.goetyominous.gale_sanctum` = 烈风圣地（远征罗盘 `ExpeditionCompassScreen.name()` 用 `id.toLanguageKey("structure")` 取此键；英文无键时自动回退为路径首字母大写 "Gale Sanctum"，故 en_us 可不填）。
- 替代门控：只替换寒带山群系上的 `goety:wind_shrine`。群系标签 `#goetyominous:has_structure/gale_sanctum` = `minecraft:frozen_peaks`、`jagged_peaks`、`snowy_slopes`；结构 JSON 的 `biomes` 也用这个标签。
- 2026-12-09 用户令「改生成归属」：新增 `data/goetyominous/worldgen/structure_set/gale_sanctum.json`，salt 1321010123 / spacing 60 / separation 20（与上游 `goety:wind_shrine` 集完全一致，候选区块重合）；`JigsawStructureWindShrineMixin` 从「寒带委托 `windShrine.findGenerationPoint`」改为「寒带返回 `Optional.empty()` 抑制上游」，圣地由自己的 structure_set 生成，structure start 记在 `goetyominous:gale_sanctum` 名下。这样探险者指南针/`/locate structure` 能直接搜「烈风圣地」；`goety:wind_shrine` 的搜索此后只命中非寒带原版神庙（旧存档已生成的神殿仍记在 `goety:wind_shrine` 名下）。生成前后两份集合候选区块一致，靠互斥群系门（上游原版由 mixin 在圣地的群系标签内抑制、圣地 biome 标签为同样的 4 个山峰群系）保证每座山仍只有一座庙；先 compileJava 通过，未打包未实测。
- 判据：用本结构 `biomes()` 在候选 stub 位置（chunkMinX、`summit_y`=222、chunkMinZ，与 vanilla 群系验证同一坐标）采样 `biomeSource().getNoiseBiome(...)`（`WindShrineStructure.isColdSite`）。这样 mixin 委托与 plan 计算（`Structure.generate` 的 validBiome）判据完全一致。
- 非寒带：`JigsawStructureWindShrineMixin` 不 cancel，Goety 原版 jigsaw 照常生成。
- 原 `StructureWindShrineMixin`（把 `goety:wind_shrine/start_pool` 的 terrainAdaptation 强改 NONE）已删除并清理 `WindShrineJigsawAccess`；否则非寒带原版会失去 beard_box。改为在 `CryptBeardifierMixin` 的 Beardifier lambda 里跳过模板为 `goetyominous:wind_shrine/` 的 piece（`WindShrinePlans.isShrinePiece`）：冷区自建神庙仍无 beard，非寒带原版保留 beard_box（也覆盖旧存档里已记录的自建 start）。

- 2026-12-10 实测：标签曾含第 4 项 `minecraft:stony_peaks`（原版温度 1.0，非寒带；示例结构生成在 stony_peaks、外围 jungle）。同日用户令「删了石峰生成」，已从 `has_structure/gale_sanctum` 标签删除，门控回到三寒带（frozen_peaks/jagged_peaks/snowy_slopes）；stony_peaks 恢复由上游原版 `goety:wind_shrine` 生成。旧区块已生成的圣地不会消失。外观积雪/红苔来自高度雪线（summit_y 222），与群系温度无关。同日 clean build 已部署 md5 `a090c0e386b00bd5c3431790a8e61adf`（jar 35,322,472B，refmap 73,142B 已验）。

**Why:** 用户要自定义神庙成为寒带山专属，非寒带保留上游原版；旧的全局 NONE 会连原版外观一起改掉，等于仍在“替代”。

**How to apply:** 不要给非寒带加回全局 NONE，也不要恢复 128 格群系检查（那是另一回事，见 [[wind-shrine-footprint-biome-check]]）；模板池路径不要跟着改（会破坏存档与大量 JSON）。相关：[[wind-shrine-port-plan]]、[[wind-shrine-apron-deviations]]、[[windy-port-1to1-principle]]。
