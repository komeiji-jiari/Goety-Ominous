---
name: ominous-candle-block-renderer-reference
description: OminousCandleBlockRenderer 的第三人称链式变换出自 Nostalgic-Tweaks SwordBlockingRenderer，改动前先逐行对参照
metadata: 
  node_type: memory
  type: reference
  originSessionId: a2fe39d6-865a-4f08-ab72-2c4545f49611
  modified: 2026-11-21T12:10:07.091Z
---

噬魂凶刃的第三人称格挡渲染（`client/render/item/OminousCandleBlockRenderer.java`）18 步链式变换 + display-transform 逆变换，原始出处是 **Nostalgic-Tweaks** 的 `mod/adrenix/nostalgic/helper/gameplay/combat/SwordBlockingRenderer.java`：`renderModelBlockingInHand`（第三人称）、`applyThirdPerson`（手臂 -2π/10，即 [[ominous-candle-block-pose]] 里的 0.62831855）、`applyFirstPerson`（第一人称）。逐行拷贝版已存 `.scratch/sbr_ref.java`，原链接 `https://git.nostalgica.net/Nostalgica-Reverie/Nostalgic-Tweaks/raw/commit/5dd8fa7a42576e2781322dfdaa996a72ac3db703/common/src/main/java/mod/adrenix/nostalgic/helper/gameplay/combat/SwordBlockingRenderer.java`（curl 可直接下）。

**Why:** 2026-11-21 修「第三人称格挡渲染错误」时，发现本仓库的拷贝把链中 `mulPose(YN,50)`→`mulPose(ZP,335)` 转写成 `ZP,50`→`YP,335`（轴和符号都错），还多了一句 `mulPose(ZP,90)`，其余 18 步一致。第一人称用的是 1.8 原版数值（-102.25/13.365/78.05，与 ViaFabricPlus 一致），**没有**照参考的 `applyFirstPerson`。

**How to apply:** 再动这个渲染器先 curl 参照逐行 diff，别凭感觉调角度；第一人称和第三人称故意不同源，改一边别顺手改另一边。相关：[[windy-port-1to1-principle]]、[[port-data-fidelity-rule]]
