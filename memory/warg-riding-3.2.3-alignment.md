---
name: warg-riding-3-2-3-alignment
description: 座狼骑乘高度回归 Goety 3.2.3 原版（getY()+0.75+bounce+riderJumpOffset），自研 rideLag 平滑已撤，别再加回
metadata: 
  node_type: memory
  type: project
  originSessionId: 9b21fab5-2471-49dc-8556-c47054b8d0a2
  modified: 2026-11-09T12:31:52.538Z
---

2026-11-09 用户实测：骑座狼跑动时第三人称尾巴严重挡视野，而 Goety 3.2.3 beta（1.21.1）不会。根因是本模组 2026-09-11 提交 c099d7c7 自研的 "rideLag 平滑"：`positionRider` 用 `rideHeight + 0.45`（比上游低 0.3），且 `WargClientEvents` 按 `-getRideLag` 把模型整体下移，骑手视角压低后正好与甩起的尾巴同高。

已按用户要求换回 3.2.3 的骑乘实现：
- `tick()` 里 `riderJumpOffset = Mth.approach(riderJumpOffset, onGround() ? 0.0F : 0.25F, 0.05F)`
- `positionRider` = `getY() + 0.75D + bounce + riderJumpOffset`
- 删除 `rideHeight`/`rideHeightSet`/`rideLag`/`rideLagOld`、`RIDE_LAG_*`、`updateRideHeight()`、`getRideLag()` 以及 `WargClientEvents.lagWargRender` 渲染下移事件

**Why:** 这是用户点名的观感问题；rideLag 平滑并非上游内容，恢复 1:1 后骑手抬高 0.3 格、腾空再抬 0.25 格，镜头越过尾巴。
**How to apply:** 以后动座狼骑乘别再引入自定义挂点平滑；`Cerberus` 在本模组可骑乘（上游 3.2.3 的 `canAddPassenger` 返回 false、完全不骑），它的 `positionRider` 仍用 `getY() + RIDER_HEIGHT(1.575) + bounce`，不要改回 `rideHeight`。相关 [[forge-positionrider-two-overloads]]、[[warg-anim-rotation-calibration]]。
