---
name: global-pricing-no-diff
description: 平衡调整一律全局同一档，禁止按持杖/形态做魂耗或冷却差价
metadata: 
  node_type: memory
  type: feedback
  originSessionId: 50430b06-eee5-4ba1-a4f7-7e4b270f0459
  modified: 2026-11-13T19:05:48.340Z
---

2026-11-13 MM 聚晶平衡时用户明确要求：魂耗、冷却等数值调整**全部走全局**，不要按“是否拿对应法杖”或形态做区别定价，宁可整体一起变贵/变便宜。

**Why:** 差价会让普通玩法变弱、只有特定装备才可用，用户认为这是区别对待、不公平。

**How to apply:** 只改 `MmConfig` 的全局键（soulCost/cooldown/damage 默认值），不要用 `soulCost(caster, staff)` 里的 `rightStaff` 分支做持杖差价；给建议时直接给全局数值。相关：[[mm-focus-values-match-hostile]]
