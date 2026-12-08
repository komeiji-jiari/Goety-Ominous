---
name: goety-anim-port-keep-poseblend
description: 从 Goety 移植动画时别丢掉 PoseBlend 权重层，逐帧硬切会姿势瞬跳
metadata: 
  node_type: memory
  type: project
  originSessionId: 9b21fab5-2471-49dc-8556-c47054b8d0a2
  modified: 2026-11-09T11:45:50.724Z
---

把 1.21 Goety 的 AnimationState 状态机 1:1 搬下来时，上游用的是 `startIfStopped(tickCount)`/`stop()` 硬切，照抄会让站走跑、坐站、起跳三段、攻击、喷火等切换"姿势瞬间跳变"。本工程原有的 `PoseBlend` + 4 tick 权重交叉淡化要保留并给每个状态补上权重。

**Why:** 1.20.1 实测（javap）`KeyframeAnimations.animate` 第 4 个 float 乘进关键帧值，`AnimationChannel$Targets` 是加法写回 ModelPart 的 x/y/z、xRot/yRot/zRot、scale，所以"状态各自按权重加偏移、权重互补"就是真交叉淡化；`AnimationState.updateTime` 按绝对时间戳增量，同帧多模型（本体/护甲/鞍）重复调用幂等，不会加速。

**How to apply:** 实体侧每 tick 用 `approach(..., 0.25F)` 步进权重并保存 Old 值，渲染侧按 partialTick 插值取权重；state 在权重 > 0 时 start、归零才 stop，淡出过程不被截断。权重成对互补，过渡期和恒为 1。参考 [[warg-anim-rotation-calibration]]、[[port-data-fidelity-rule]]。
