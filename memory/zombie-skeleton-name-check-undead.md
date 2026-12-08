---
name: zombie-skeleton-name-check-undead
description: 名字里带“僵尸/骷髅”的实体必须确认是否为亡灵（getMobType==UNDEAD），别被命名骗了
metadata: 
  node_type: memory
  type: feedback
  originSessionId: e99a9574-7640-410b-9f21-85027e4f6af5
  modified: 2026-11-23T13:49:52.302Z
---

2026-11-18 用户要求：名字里面带“僵尸”“骷髅”的（生物、变体、Boss、仆从都算），必须确认它是不是亡灵。

**Why:** 这类名字通常是照原版僵尸/骷髅命名的，但本仓库的实体大多直接继承 `Monster`/`AbstractPiglin` 等，不一定经过 `Zombie`/`AbstractSkeleton` 的 `getMobType() == MobType.UNDEAD` 重写，实际会按非亡灵结算，影响 Smite 额外伤害、治疗/伤害药水反向、再生/中毒不生效等。已发现两例：`ZGuzzlerBoss`（`GuzzlerBoss extends Monster`，无重写；2026-11-23 已补 `getMobType()` 返回 `UNDEAD`）、`ZHostileFungusThrower`（`AbstractPiglin`，无重写，见 [[z-hostile-fungus-thrower-not-undead]]）。

**How to apply:** 审查或新增此类实体时，沿父类链逐个确认有没有 `getMobType()` 返回 `MobType.UNDEAD`（`Zombie`、`AbstractSkeleton`、`Zoglin`、`WitherBoss`、`Phantom` 等原版类会重写；`Monster` 默认返回 `UNDEFINED`）。发现缺失时先报告并记录，不擅自改，遵循 [[no-edit-without-consent]]。
