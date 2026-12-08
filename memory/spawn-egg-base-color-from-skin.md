---
name: spawn-egg-base-color-from-skin
description: "刷怪蛋主色取实体皮肤贴图色(活猪灵F2BA86+亮斑块,亡灵E6918B+深斑块),别用土黄且两族靠明暗拉开"
metadata: 
  node_type: memory
  type: project
  originSessionId: d6f3435a-f571-45d8-93b4-6a962ef0f257
  modified: 2026-11-05T22:59:41.188Z
---

刷怪蛋配色约定：主色(base)取该实体皮肤贴图里出现最多的不透明像素色。

- 活猪灵 `piglin.png` → 主色 `#F2BA86`（最亮肤色）；强壮斑块 `#0077BE`（亮蓝）、精英斑块 `#C0392B`（亮红）、普通猎手斑块 `#A9743F`（提亮棕）
- 僵尸猪灵 `zombified_piglin.png` → 主色 `#E6918B`，斑块保持深色 `#003049` / `#490300`（僵尸系本来就用的这个）
- 2026-11-05 迭代：`0x9C7A3C`(土黄) → `#D5957A` → `#C98265` 都与亡灵太像；最终方案是**活猪灵提亮主色+提亮斑块**、亡灵保持深斑块，靠明暗/饱和度而不是色相拉开（用户选的方案）

活猪灵全家（PIGLIN_SERVANT / BRUTE / STRONG / ELITE / HUNTER / FUNGUS_THROWER / MERCHANT）共用这个 base，斑块色仍按变体区分（强度蓝 `0x003049`、精英暗红 `0x490300` 等）。

PP 联动猪灵（炼金术士/旅行者）：活版本保持上游 Piglin Proliferation 原色（主色=职业色：炼金术士 `0xA70063` 洋红、旅行者 `0x3AB7AB` 青绿；斑块 `0xF9F3A4`）。僵尸化版本统一为 `0xE6918B` 僵尸肤色底 + 对应职业色斑块（洋红/青绿），别再用 `0x8FA35A` 橄榄绿。

取样方法：解 `_1201_client.jar` 的 `assets/minecraft/textures/entity/piglin/*.png`，用自写 PNG 解码脚本统计不透明像素直方图（`.scratch/_pngcolors.js`，无 PIL 时可用）。

相关：[[servant-spawn-egg-item-model]]、[[variant-servant-renderer-reuse]]
