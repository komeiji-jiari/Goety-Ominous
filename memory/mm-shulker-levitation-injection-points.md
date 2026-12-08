---
name: mm-shulker-levitation-injection-points
description: 浮空施加点（当前：全部不施加）。2026-11-07 删净；2026-11-13 曾加回两个聚晶，同日再令删除 —— 潜影弹/潜影陷阱聚晶与仆从导弹/陷阱都不施加；AI 读 LEVITATION 的判定保留
metadata: 
  node_type: memory
  type: project
  originSessionId: 51f63f6c-bee0-455c-b643-9f301c3041ff
  modified: 2026-11-13T19:39:54.701Z
---

**当前状态（2026-11-13 第二次令）：不施加浮空。** 潜影导弹聚晶（`ShulkerBulletSpell`）和潜影陷阱/散射聚晶（`ShulkerScatterSpell`）都不再填浮空；仆从本体/导弹/陷阱也不施加。

删掉的全部落点：
- `MutantShulkerServantBullet` / `MutantShulkerServantTrapBullet`：`levitationLength/levitationLevel` 字段、NBT `LevitationLength`/`LevitationLevel`、`onHitEntity` 里的 `addEffect(LEVITATION, ...)`（连 `MobEffectInstance`/`MobEffects` import）。
- `MutantShulkerServantTrap`：`bulletLevitationLength/Level` 字段、NBT、造弹处转交两行。
- `ShulkerBulletSpell`：`MutantShulkerCommonConfig.mutant_shulker_bullet_levitation_*` 两行。
- `ShulkerScatterSpell`：`MutantShulkerRewardsCommonConfig.trap_shulker_bullet_levitation_*` 两行（含 import）。
- `MutantShulkerServant.shootMutantShulkerProjectile()` 两分支的取值行（2026-11-07 已删）。

**保留的是"读"不是"写"**：`MutantShulkerServant.canBeAffected` 拒收 LEVITATION、若干 goal 用 `target.hasEffect(LEVITATION)` 决定壳内/近战/散射分支——这些是 AI 对**外部来源**浮空的响应，不是施加能力，别顺手删。`BigShulkerBullet`/`GravityBigShulkerBullet`（LM 联动）与本条无关。

上游 MM 的敌对 `MutantShulker` 用 MM 自己的弹体，我们的改动管不到它；MM jar 里的 `mutant_shulker_bullet_levitation_length/_level`、`trap_shulker_bullet_levitation_length/_level` 配置键仍在，只是本仓库不再读取。

相关：[[mm-mutant-shulker-anim-gate]]、[[mm-mutant-shulker-dyeing]]、[[mm-shulker-flight-removed]]
