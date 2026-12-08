---
name: mm-focus-values-match-hostile
description: MM 联动聚晶伤害/效果以敌对版 mutantmore 技能为基准；冰刺猛击允许近战叠根，用 48 魂/240t 补偿，不连 connectedSpikes；潜影弹 CD 160
metadata: 
  node_type: memory
  type: project
  originSessionId: 53a7b082-cf0b-4264-aea0-55ca12b120b2
  modified: 2026-11-14T12:53:18.462Z
---

MM（mutantmore）联动聚晶的数值基准是敌对版对应技能（查 `.scratch/mm1201_src/com/alexander/mutantmore/config/...`）。2026-11-08 已对齐：

- 冰刺猛击每根 16（敌对 `icicle_slam_icicle_damage`），魂耗 32→64、冷却 240→400t，吟唱仍 60t。
- 冰刺猛击**有意不连 connectedSpikes**：敌对版把同波冰刺连组、同一目标每波只吃一根；我们允许贴身多根叠伤（判定盒 1.6 宽、间距 1.0；法杖 3 排贴身最高约 6 根=96），用魂耗/冷却抬价补偿。用户明确要求这样。
- 投掷冰锥 12（直接读 `thrown_icicle_damage`）。
- 疣猪冲锋 14（`charge_attack_damage`）。
- 毒息 2.0（`death_poison_cloud_damage`）。
- 凋灵斩：凋灵等级 0（I 级）；大斩吸血 12、体积 3.0；伤害仍 6×2.5=15（敌对大斩 16，未跟）。
- 凋灵吐息：失明 40、凋灵 100 且 1+potency、缓慢 80/0 级、疲劳 80（与敌对 `wither_breath_*` 默认一致）。

**Why:** 用户要求联动聚晶与敌对版技能同数值；但玩家还能叠 potency/damageMultiply，且冰刺会叠根，必须额外加成本闸门。

2026-11-08 冷却/魂耗复审（跨家族对比，不只对 Goety 原版）：本工程各联动聚晶的冷却分档是 20–120t 低档、160–300t 中档、400t+ 只给大吐息/大核弹（AC 灭绝吐息 500t、Tremorzilla 吐息 1200t、OF Volt 900t、Skyvern 1200t、core Brood 1000t）。据此：

- 投掷冰锥魂耗 8→16（瞬发 3 根×12=36，8 魂过便宜；16/80t 对齐 AM Centipede/Murmur）。
- 潜影弹冷却 100→160t（3 发×3 段×8≈72；对齐 AM Crimson/DropBear 20/160、VoidShot 160 档）。
- 凋灵吐息 400t **不降**：AC 灭绝吐息 12魂/s/500t 是同类参照；引导系轻点也吃满冷却是 Goety 充能法术通病（AC 同样），不做 MM 特例。
- 其余（毒息 200、沙弹 120、沙涌 240、巨型雪球 160、杆击 160、潜影散射 200、疣猪冲锋/凋灵斩 100）都在对应魂耗档内。

**⚠️ 2026-11-08 当天已被 `751a2898` 打回（2026-11-13 复核源码）**：上面「已对齐」只对**疣猪冲锋/巨型雪球/杆击**成立；其余聚晶回退为先前的平衡值。之后 `331a5da9` 又把雪球魂耗 20→16、杆击 28→16、杆击吟唱 80t。

**2026-11-13 再次按用户令对齐敌对版（冰锥除外）**：
- 冰刺猛击每根 16（`icicleSlamDamage` 默认 3.0→16.0）。
- 刺骨（Icicle Spike）2026-11-13 稍后用户改口：按敌对投掷冰锥对齐，新增 `IcicleSpikeDamage` 默认 12.0（`thrown_icicle_damage`），魂耗 12→16、冷却 60→100；冻结/禁盾/无视无敌帧原本就读敌对配置。
- 毒息 `poisonBreathDamage` 默认 1.0→2.0（敌对 `death_poison_cloud_damage`）。
- 凋灵斩大斩（右杖）：伤害写死 16（原 6×2.5）、吸血 12（原 8）、凋灵等级 0（原 1）、体积 3.0（原 2.0）；普通斩仍读配置 6.0、吸血 4、300t/0 级。
- ~~凋灵吐息逐 tick 效果改为直接读 `MutantWitherSkeletonCommonConfig.wither_breath_*`~~ **已按用户令撤回**（2026-11-13）：保持硬编码失明 60、凋灵 100+potency、缓慢 60 且 1 级、疲劳 60。别再主动改。
- 实测实例 toml 的 `poisonBreathDamage` 已同步为 2.0（`icicleSlamDamage` 16.0 在 11-08 那批已同步）；凋灵吐息无独立数值键，无需改 toml。

**2026-11-13 冷却/魂耗复审（用户采纳，只改两处）**：
- 冰刺猛击 `icicleSlamSoulCost` 24→48、`icicleSlamCooldown` 160→240（保留近战叠根；此前 11-08 那版 64/400 更严，本次取温和档）。原来的自写 `soulCost()` 覆写（`!EnchantMultiCost` 时 ×2，导致附魔永远双倍）已删除，现完全交给法杖的 `EnchantMultiCost`。
- 潜影弹 `shulkerBulletCooldown` 100→160。
- 其余聚晶一律不动；实测实例 toml 三个键已同步（48/240/160）。

**2026-11-14 用户令**：疣猪冲锋 `hogChargeDamage` 14.0→**10.0**（有意低于敌对 `charge_attack_damage`，别再按敌对版调回 14），实测实例 toml 已同步。

**2026-11-14 同日再调**：`hogChargeDamage` **12.0→15.0**、`hogChargeSoulCost` **8→10**（伤害 +25% 与魂耗 +25% 同比，保持每点魂的伤害收益不变；实例 toml 两个键已同步）。

2026-11-13 一致性修复：12 个 MM 聚晶现在全部走 `配置伤害 × WandUtil.damageMultiply() + potency`（此前只有雪球/疣猪/杆击吃服务器 `SpellDamageMultiplier`）；潜影散射把倍率存进陷阱的 `damageMultiplier`（默认 1.0，随 NBT 保存）。潜影弹三连发改用静态队列 + `ServerTickEvent`（原 TickTask 会三发同 tick）；`ShulkerBulletSpell` 已在 `MmCompatManager` 注册事件总线。

当前事实以 `src/.../config/mm/MmConfig.java` 与各 Spell 为准。

**How to apply:** 新增/审计 mm 聚晶先读敌对版配置默认值再写；允许玩家多段叠伤时同步抬魂耗/冷却。改默认值后**必须同步实测实例的 `config/goetyominous/goetyominous-mutantmore.toml`**——旧配置里的旧默认会覆盖新默认（2026-11-08 实测实例还是 3.1.2 的整套旧值，冰刺 3.0/24/160 等）。相关 [[windy-port-1to1-principle]]、[[port-data-fidelity-rule]]、[[focus-spell-authoring-design-rules]]。
