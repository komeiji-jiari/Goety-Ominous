---
name: mm-mutant-shulker-anim-gate
description: 潜影贝仆从模型 2026-11-07 起是「基础层 + 动作层」双段混合：基础层恒算（idle/走路 或 壳内 idle），动作层只在动作状态 started 时算并快照，用实体上的 actionAmount 在两者间淡入淡出；实体动画链里的每条动作都必须在模型的 actionActive 列表里出现
metadata: 
  node_type: memory
  type: project
  originSessionId: 51f63f6c-bee0-455c-b643-9f301c3041ff
  modified: 2026-11-08T10:59:42.729Z
---

**新结构（2026-11-07 修「走路↔开火/撕咬硬切」「咆哮被门控漏掉」后）**：`MutantShulkerServantModel.setupAnim` 不再用 `if (!priorityActive)` 布尔门，改成两段姿态 + 权重混合：

1. **基础层（每帧都算，不再门控）**：在壳内 → `IDLE_IN_SHELL`；否则 idle（`applyIdleBase`，只含 IDLE）与 WALK 按 `walkAmount` 混合。`walkScale`/`walkPhaseSeconds` 也挪出槽位、每帧推进。
2. **动作层**：`actionActive`（death/idleRare/anvil/壳内三件/out-of-box 三件）为真时，reset 后单独贴动作姿态，并 `capturePose` 进实体字段 `actionPoseSnapshot`。**淡出时状态已被 stop，不能再喂，必须用上一帧快照**，否则会跳到 rest 再回来。
3. **权重**：`pEntity.actionAmount` 用 `tickAmountMultiplierChange(value, actionActive, deltaTicks * 0.25F)`（约 4 tick）线性淡入淡出，最终 `lerpTo(basePose, 快照, actionAmount)`。
4. **相位连续**：实体链里 `idleAnimation`/`idleInShellAnimation` 改成只按 `isInBox()` 开关、不再被 `somethingAnimating` 停（它们排在链尾，不影响前面的优先级），所以动作期间 idle 相位不归零、淡出时基础层可用。

**仍然成立的老坑**：`actionActive` 是实体 `updateAnimations` 动作链的手抄镜像——链里新加一条 `animateWhen(...)` 动作，就必须同步加进模型的 actionActive 和动作层 `mathAnimateState`，否则该动画根本不显示；`walkAmount/wasWalking`、`walkScale/walkPhaseSeconds`、`actionAmount` 这些状态**必须更新在层选择之外**。

**已知未修**：进出壳仍是一帧切换（无过渡动画）。intro 那条里 IDLE_RARE 仍叠在 IDLE 之上（上游也是如此，`everything` 的 +9 会叠加）。

**2026-11-08 用户令删「空闲时爪子抓壳/悬空」动画**：这是**概率触发的 out-of-box `IDLE_RARE`**（1/400 空闲无目标，45 tick，`everything` 与 `IDLE` 各 +9 导致整只悬空 9 单位，同时掀上壳、四条腿扭上去抓壳）。已删：随机触发里的 else 分支（ROAR + `specialAnimationTick = 45` + 事件 4）、`specialAnimationTick` 字段及其在 `animationsUseable`/事件 4/递减里的引用、`updateAnimations` 尾部的 `!isInBox && specialAnimationTick > 0` 那行。**保留**：intro 那条（`introAnimationTick` → `idleRareAnimation`，与 `onMutated` 绑定）以及壳内的 `IDLE_RARE_IN_SHELL`；敌对 MM 的 `MutantShulker` 不受影响。

相关：[[mm-sine-walk-phase-footstep-lock]]、[[goety-model-reuse-private-fields]]、[[mm-shulker-flight-removed]]
