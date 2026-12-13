---
name: local-player-first-person-camera-raw-rotation
description: 1.20.1 本地玩家第一人称镜头不做 partial-tick 插值（LocalPlayer.getViewXRot 直接返回 xRot），按 tick 改视角=20Hz 顿挫，必须每帧更新
metadata: 
  node_type: memory
  type: reference
  originSessionId: 38c24675-4d46-4715-994b-088d8994a4ec
  modified: 2026-12-10T22:55:10.767Z
---

2026-12-10 查 1.20.1 反编译源码验证（灵魂狙击/灵魂炸弹聚晶后坐力"帧率低"问题）：

- `LocalPlayer.getViewXRot(float)` 直接 `return this.getXRot()`（`getViewYRot` 非乘客时也直接返回 `getYRot()`），覆写了 `Entity` 的 `Mth.lerp(partialTick, xRotO, xRot)`。`Camera.setup` 调用的正是 `entity.getViewXRot(partialTick)`，所以**本地玩家第一人称镜头按原始 `xRot` 每帧渲染、不做 tick 插值**；鼠标视角之所以平滑，是因为 `turn()` 在每帧的 `mouseHandler.turnPlayer()` 里施加。
- 推论：在 `ClientTickEvent`（20Hz）里 `player.setXRot(...)` 做任何渐变/后坐力/镜头抖动，视觉上只能 20Hz 跳变，提高 FPS 无效。要做平滑必须每帧按真实时间更新——`TickEvent.RenderTickEvent` Phase.START 在 `mouseHandler.turnPlayer()` 之后、`gameRenderer.render()` 之前；指数衰减 `exp(-k*dt)`，k 由原每 tick 系数换算 `k = -ln(每tick系数)*20`。
- 其他实体仍走 `Entity.getViewXRot`/`xRotO` 插值，见 [[mc-1201-client-interp-sync-order]]；本地玩家骑乘时 `getViewYRot` 才回退到 `super`（插值）。
