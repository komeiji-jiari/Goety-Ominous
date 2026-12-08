---
name: focus-spell-authoring-design-rules
description: 写本模组聚晶/法术时的设计约定——参考 Goety 战斗法术的骨架与数值分档，但不做 1:1 移植
metadata: 
  node_type: memory
  type: feedback
  originSessionId: 53a7b082-cf0b-4264-aea0-55ca12b120b2
  modified: 2026-11-14T11:38:57.922Z
---

用户 2026-11-08 明确：研究 Goety 全部战斗法术是**为了学会怎么写聚晶**，写的时候「不需要移植」。

**Why:** 本模组是独立 addon，聚晶是自创内容；照搬 Goety 的法术会把上游的实现怪癖和数值一起继承过来。

**How to apply:**

技术骨架照 [[goety2-spell-system]]（ISpell/Spell/SummonSpell 契约、`defaultStats()` 每次新实例、附魔在 SpellResult 里手动再加一遍、register 无注册表只做 focus 物品）。本模组已有范式：`common/magic/spells/<联动>/XxxSpell.java` + 同包 `MmItems/AmItems/AcItems` 里 `ITEMS.register("xxx_focus", () -> new MagicFocus(new XxxSpell()))` + 配置类（如 `MmConfig`）的 `XxxSoulCost / XxxCooldown / XxxDamage / XxxCastDuration` 四件套。

写新聚晶时按这个流程，不抄 Goety 的具体法术：

1. **定档**（Goety 的实际分档，可直接当标尺）
   - 小弹幕：4~8 魂、20~40 tick 冷却、伤害 2.5~4
   - 标准攻击：16~24 魂、60~200 tick、伤害 5~8
   - 重击/大招：32~64 魂、200~400 tick、伤害 10~16
   - 瞬发爆发：40 魂 / 100 tick / 6~12 随机
   - 召唤：8~48 魂、100~1200 tick、上限 2~32
   - 持续引导：2~4 魂/秒
2. **选基类**：一次性 `Spell`；连发 `ChargingSpell`（每发扣魂）；持续喷/光束 `EverChargeSpell`/`BreathingSpell`（每 20 tick 扣一次）；召唤 `SummonSpell`（务必 `commonResult` + `isShifting` 分支 + `summonPredicate`/`summonLimit`/`SummonDownDuration`）。
3. **伤害写法**：`配置值 × WandUtil.damageMultiply() + potency`，potency 走加法；不要自创第四条伤害通道。
4. **法杖分支**：`rightStaff(staff)` 给增强（数量×2/多发/倍率），`typeStaff(staff, SpellType.X)` 给变体；shift 变体要么换形态要么传送已有仆从。
5. **友军安全**：AoE 用 `SpellExplosion`（不破方块）或自己筛 `MobUtil.areAllies`。

**不要学的上游怪癖**（这些是 bug，不是设计）：`(int)` 截断冷却折扣导致冷却归零、同 tick 两段伤害被无敌帧差额化后当成真数值、构造时缓存 damageMultiply、potency 莫名取半或覆盖、配置字段读错（用 duration 当 burning）、`radius=0` 直接算 `dist/0`、TimedEvents 双重自增、shift 分支漏写 commonResult。

数值/机制细节见本次研究（130 个法术的分档、学派分布、定位速查），需要时重新反编译 `libs/goety-2.5.56.0.jar` 核对，别凭记忆写数。
