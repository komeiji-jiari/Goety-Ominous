---
name: serverplayer-step-height-1-0
description: "1.20.1 ServerPlayer 构造里 setMaxUpStep(1.0F)，客户端 LocalPlayer 保持 0.6；服务端用 getStepHeight() 判断\"能迈上去\"会与客户端实际自动上台阶不一致"
metadata: 
  node_type: memory
  type: reference
  originSessionId: c87bc9ae-a5f0-4227-a4eb-65b488d76465
  modified: 2026-11-14T23:37:39.924Z
---

1.20.1（Forge 官方映射源码实读）：
- `LivingEntity` 构造函数 `setMaxUpStep(0.6F)`，客户端 `LocalPlayer`/`Player` 之后不再改 → 客户端步伐 0.6。
- `ServerPlayer` 构造函数第 255 行 `this.setMaxUpStep(1.0F)`（原版行为，不是 Forge 补丁）→ 服务端玩家 `maxUpStep()` = 1.0。
- Forge `IForgeEntity.getStepHeight()` = `maxUpStep()` + `forge:step_height_addition` 属性（默认 0.0，syncable）；`Entity.collide` 里的自动上台阶用的是 `getStepHeight()`。

**Why**：移动是客户端权威——真正能不能迈上去由客户端的 `Entity.collide` 决定（0.6），而服务端任何"这格我能迈上去"的判定若用 `caster.getStepHeight()` 会得到 1.0，正好把一整格高的障碍当成"可迈上"放过，客户端却迈不上去 → 卡住。

**How to apply**：服务端做破坏/寻路类"可跨越高度"判定时不要直接信 `LivingEntity#getStepHeight()`（玩家 = 1.0）；改用客户端真实值 0.6（且只在 `onGround()` 时），或显式加 `ForgeMod.STEP_HEIGHT_ADDITION` 修正。实例：[[hog-charge-focus-client-effects]] 的破块跳过条件。
