---
name: mobeffect-attribute-modifier-scales-by-level
description: MobEffect.addAttributeModifier 的数值会自动乘 (amplifier+1)，无需自行按等级缩放
metadata: 
  node_type: memory
  type: reference
  originSessionId: 9dfcc4bd-801e-4c56-aa27-4d032ed83b71
  modified: 2026-11-05T21:14:50.043Z
---

1.20.1 的 `MobEffect.addAttributeModifiers`（javap 字节码核实）用 `getAttributeModifierValue(amplifier, raw) = raw.amount * (amplifier + 1)` 生成实际修饰符，并以 `addPermanentModifier` 挂到实体；`removeAttributeModifiers` 按同一 UUID 移除。所以 `addAttributeModifier(Attributes.ARMOR, uuid, 3.0, ADDITION)` 在 amplifier 1 时给 6 点，文案“每级 3 点”成立。别再把“固定值不随等级缩放”当 bug 上报。相关：[[goety-dynamic-attribute-modifier]]
