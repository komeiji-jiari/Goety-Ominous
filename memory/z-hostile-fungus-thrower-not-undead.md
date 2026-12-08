---
name: z-hostile-fungus-thrower-not-undead
description: 敌对僵尸菌菇投掷者 ZHostileFungusThrower 继承 AbstractPiglin，没重写 getMobType，实际不是亡灵（原版僵尸猪灵是）；用户要求先记不改
metadata: 
  node_type: memory
  type: project
  originSessionId: e99a9574-7640-410b-9f21-85027e4f6af5
  modified: 2026-11-18T09:38:45.994Z
---

糕头骨 2026-11-18 指出：敌对僵尸菌菇投掷者（`ZHostileFungusThrower`）不是 `MobType.UNDEAD`。

链路：`ZHostileFungusThrower` → `AbstractFungusThrowerHostile` → 原版 `AbstractPiglin`。`AbstractPiglin` 没有重写 `getMobType()`，继承 `LivingEntity.getMobType()` 的默认值 `MobType.UNDEFINED`（已用 1.20.1 `client_mappings.txt` 核实：`AbstractPiglin` 不声明该方法，`Zombie` 声明）。而原版 `ZombifiedPiglin extends Zombie`，`Zombie.getMobType()` 返回 `UNDEAD`，所以原版僵尸猪灵是亡灵。

**Why:** 表现为原版僵尸猪灵该有的亡灵判定缺失，例如 Smite 额外伤害、治疗/伤害药水反向、再生/中毒不生效等全部按普通生物走。

**How to apply:** 本次用户明确“先不改，memory 记住”。若要修：只在 `ZHostileFungusThrower` 重写 `getMobType()` 返回 `MobType.UNDEAD`；不要加到 `AbstractFungusThrowerHostile`（`HostileFungusThrower` 普通猪灵也继承它，猪灵不是亡灵）。仆从侧 `ZFungusThrower` 继承 Goety 的 `ZPiglinServant`（不在本仓库），如需对齐另查其父类。参考 [[zombie-undead-mobtype]]。
