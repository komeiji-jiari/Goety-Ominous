---
name: mob-goal-alternate-tick-gating
description: Mob.serverAiStep 奇数 tick 只跑 requiresUpdateEveryTick 的 goal，普通 goal tick 频率减半
metadata: 
  node_type: memory
  type: reference
  originSessionId: 9dfcc4bd-801e-4c56-aa27-4d032ed83b71
  modified: 2026-11-05T21:14:51.101Z
---

1.20.1 `Mob.serverAiStep`：`(serverTick + getId()) % 2 != 0` 分支只调 `tickRunningGoals(false)`，仅执行覆写 `requiresUpdateEveryTick() == true` 的 goal；另一分支才走 `GoalSelector.tick()` 全量。自定义 goal 若在 tick 里自管充能/喷射/动画计时，必须覆写 `requiresUpdateEveryTick()` 返回 true，否则按半速推进且与动画/实体 tick 计时脱节（实例：Pyrologer 的 FireBreathGoal 漏覆写，喷火速度与 DPS 减半）。另外 `Goal.adjustedTickDelay` 对该类 goal 会再做一次减半。相关：[[forge-goalselector-in-aistep-ordering]]
