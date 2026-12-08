---
name: cerberus-torso-rigid-deviation
description: 三头犬 mane/body 前后躯干的自身动画被锁回静止姿势——用户要求，别再按 1:1 恢复
metadata: 
  node_type: memory
  type: project
  originSessionId: 9b21fab5-2471-49dc-8556-c47054b8d0a2
  modified: 2026-11-09T12:14:33.490Z
---

三头犬模型里 `mane`（前躯干，挂三个头+前腿）和 `body`（后躯干，挂后腿+尾巴）在 `CerberusAnimations` 中各有 ROTATION/POSITION 通道：`jumping` 里 mane 俯仰 ±35°、`biting` 俯仰 -42.6° 且 z 位移到 -2.5，而 body 基本不动，于是两段在动画中裂成前后两截。2026-11-09 用户明确要求“躯干前部和躯干后部不要分开”，所以在 `CerberusModel.setupAnim` 和 `CerberusArmorModel.setupAnim` 的 PoseBlend 调用之后，把 mane 自身的 x/y/z、xRot/yRot/zRot 写回静止姿势（0.5/-1.5/10、1.5708/0/0）；头、腿等子部件的动画不受影响。

**Why:** 这是有意偏离上游 1:1（上游 3.2.3 同样会分离），后来者不要按“移植铁律”把 mane 的动画通道恢复回去。同批还改过跳跃：用户先后两次抱怨“离敌人近了/拉扯时一直跳”，上游 0.27F 扑击在 2-4 格区间每 tick 20% 概率反复触发，观感就是原地连跳。最终定案（2026-11-09 用户要求“保留少量的跳”）：Warg 的 `getLeapPower()` 回 0.27F，但匿名 `LeapAtTargetGoal` 额外加了 `nextLeapTick` 冷却（`LEAP_COOLDOWN_TICKS = 100`，即 5 秒最多一次）、`distanceToSqr(target) > 9.0D`（>3 格才扑，避免贴脸原地蹦），并保留 `!isStaying()` 门控；Cerberus 覆写 `getLeapPower()` 返回 0.0F，完全不扑。

**How to apply:** 以后重导/重新生成 `CerberusAnimations` 或改 Cerberus 的 setupAnim 时，保留这 6 行复位，本体与护甲两套模型都要。跳跃姿势在 `Warg.updateAnimationStates`/`Cerberus.updateCerberusAnimationStates` 里也改成空中最高优先级：空中不再被 `attacking`/`biting`/`breathing` 清掉（攻击姿势只在落地时生效），否则腾空时一开打跳跃动画就被腰斩。相关 [[goety-anim-port-keep-poseblend]]、[[warg-anim-rotation-calibration]]。
