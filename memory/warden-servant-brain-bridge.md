---
name: warden-servant-brain-bridge
description: Goety Awaken 经典版 Warden 仆从不挂 SummonTargetGoal，用 getTarget/overrideSetTarget 桥接原版 Brain 的 ATTACK_TARGET
metadata: 
  node_type: memory
  type: project
  originSessionId: 1b406263-e64b-43db-aaab-2c949aefda1b
  modified: 2026-11-29T18:01:48.461Z
---

`D:\ark\Goety-Awaken-Classic` 的 `WardenServant` 沿用原版 Warden 的 Brain（AngerManagement 门控），而不是 Goety 仆从常规的 `SummonTargetGoal`。因此 `registerGoals()` 故意不调 `super`，只手动加 `ownerHurtGoals()` / `followGoal()` / `targetRetaliateGoal()`；IDLE 活动里的 `RandomStroll` 已删，让 `FollowOwnerGoal` 独占导航。`getTarget()` 读 Brain 的 `ATTACK_TARGET`，`overrideSetTarget()` 反向写入，并顺带 `increaseAngerAt(ANGRY+ON_HURT_ANGER_BOOST)`。`setDisturbanceLocation` 在 `isStaying()/isCommanded()` 时直接返回。

**Why:** 若挂上 SummonTargetGoal，每轮扫描都会强制写 Brain 的目标，绕过怒火分级（原版 Warden 只对愤怒目标动手）；保留 RandomStroll 又会和 FollowOwnerGoal 抢导航、让仆从脱离玩家。

**How to apply:** 不要把缺少的 goal 当成移植遗漏“补回”；这是有意偏离，参照 [[goety-attackgoal-no-flags-yaw-fight]]、[[goety-servant-goal-priority-flags]]、[[goety-servant-follow-standby]]。
