---
name: hog-charge-focus-client-effects
description: 疣猪冲刺聚晶 = 客户端伪造的燃烧突变疣猪兽外壳（整只模型渲染）+ 2.9×3.0 判定盒 + 爆炸收尾（有伤害，第一人称不显示外壳与爆炸粒子）；单独的 mutant_burning_hoglin_charge_focus 已按用户令删除
metadata:
  node_type: memory
  type: project
  originSessionId: b5c1de65-5689-4d3c-86b1-3d1b2a549480
  modified: 2026-11-14T23:56:40.665Z
---

**2026-11-14 定案（用户令"我说的是疣猪冲刺聚晶 外面套一个燃烧突变疣猪兽的特效 之前新加的哪个聚晶删除"）**：

- 删掉 `mutant_burning_hoglin_charge_focus`（`MutantBurningHoglinChargeSpell`）：物品注册、`MmConfig` 三个键、focuses tag 条目、lang 两条、物品模型/贴图、测试实例 toml 的 `[Spells."Mutant Burning Hoglin Charge Spell"]`。**实体 `mutant_burning_hoglin_servant` 保留**——它是外壳的模型/贴图来源。
- `hog_charge_focus`（`HogChargeSpell`，EverCharge）现在外面套燃烧突变疣猪兽：
  - 客户端 `HogChargeShellEvents`（替代原 `HogChargeAuraEvents`，ChargeAura 光球已删）：按 UUID 每玩家造一个永不进世界的 `MutantBurningHoglinServant` 当壳，`tickShell` 拷位置/朝向/`tickCount`/`setCharging(true)`；`RenderPlayerEvent.Post` 第三人称直接 `renderer.render`；**第一人称不渲染**（用户令 11-14；本地玩家在第一人称压根不走 `PlayerRenderer`，原 `RenderLevelStageEvent` 分支已整个删除，"相机在壳里"的问题自然不存在）。
  - 判定盒改成实体碰撞箱：以施法者脚下的 2.9×3.0 AABB。
  - **爆炸只在完整施法后触发**（11-14 令"只有在完整施法完的情况下才能触发爆炸"）：`IWand.ShotsFired(staff) >= MAX_CAST_TICKS`（120，`DarkWand.onUseTick` 在调 `SpellResult` 前 `increaseShots`，所以最后一发时读到 120）在 `SpellResult` 里走 `endChannel`；松手走的 `stopSpell` **只** `channeling.remove(uuid)`，不爆炸、不刷粒子（提前松手＝什么都没发生）。满条那 tick 之后 `MagicResults` 会把 Shots 归零并上冷却，下一 tick `cannotCast` → `stopUsingItem`（不走 `stopSpell`），所以不会二次爆炸。→ 燃烧疣猪兽同款粒子（Circle/Sphere + 32× BIG_CULT_SPELL/BIG_FIRE_GROUND + MM `SHOCKWAVE` + GENERIC_EXPLODE + CameraShake）+ `new SpellExplosion(level, caster, damageSources().explosion(caster,caster), x,y,z, 5.0F, 0.0F)`（半径 5，damage=0 走 Goety 自动公式，中心约 36 递减；原来是自写 `shockwave()` 推开无伤，11-14 用户令"爆炸允许有伤害"后按上游 `BurningHoglin.explode` 1:1 换回）。
  - 第一人称**爆炸粒子也不显示**（11-14 令）：`client/mixin/HogChargeExplosionParticleMixin` 拦截 `ClientLevel.addParticle(ParticleOptions,ZDDDDDD)` HEAD（所有服务端粒子包都走这个重载，count=0 的单粒子也走），命中 `HogChargeShellEvents.shouldSuppressFirstPersonExplosion` 就 cancel；判定=本地玩家第一人称 + 10 格内 + 粒子是 Circle/Sphere Explode、BIG_CULT_SPELL/BIG_FIRE_GROUND、`mutantmore:shockwave`（按注册名匹配，不引 MM 类）。门控用"本地玩家手上选了 HogCharge 聚晶"（每 client tick 算一次布尔），不用"正在施法"，因为爆炸粒子包可能在客户端看到 isUsingItem=false 之前就到了、短按也会漏。

**Why（不写进代码注释）**：
- 用假实体渲染而不是真骑乘：用户要的是"套一层特效"，玩家仍是本体、无实体同步/骑乘/清理负担；假实体不进 level，`getRenderer(type)` 照样能拿到注册好的渲染器。
- 第一人称直接不画外壳（用户定的）：省掉"相机高 ~1.62 在壳内部糊脸"的整套隐藏 head/neck/chest 处理，别人视角仍能看到壳，因为那是 `PlayerRenderer`→`RenderPlayerEvent.Post` 的第三人称路径。
- 收尾要两处挂钩：Goety `DarkWand.stopUsingItem` 路径（满 120 发、灵魂耗尽）**不调用 `releaseUsing`→`stopSpell`**，所以满条那一 tick 必须在 `SpellResult` 内自己判 `ShotsFired`；`channeling` 集合用于幂等防双炸（满条先移除，之后就算再走 stopSpell 也不会再炸）。
- `MutantBurningHoglinServant` 里残留的 ride/`endSpell` 逻辑现在无人调用（旧聚晶删除后成死路径），但不动它，外壳只借它的渲染/动画。

**破块跳过条件不能用 `caster.getStepHeight()`（2026-11-14 修复"被一格高方块拦住"）**：`ServerPlayer` 构造里 `setMaxUpStep(1.0F)`，客户端 `LocalPlayer` 是 0.6 —— 服务端把整格高方块（顶 = 脚 + 1.0）当成"可迈上"跳过，客户端却迈不上去，冲刺卡住；所以两格高时上面那格碎、下面那格不碎。现改为 `caster.onGround() ? 0.6D : 0.0D` 作为跳过阈值（空中只跳过不高于脚底的块）。详见 [[serverplayer-step-height-1-0]]。

**空中不推 + 冲刺期间禁跳（2026-11-14 用户令"空中推力删除"）**：跳起来会飞很远的原因——每 tick 固定 +0.5 水平推力，地面摩擦 f3≈0.546/tick（稳态≈0.6 格/tick），空中 f3 只有 0.91/tick（稳态≈5 格/tick，被 `ClientboundSetEntityMotionPacket` 钳到 ±3.9 ≈ 78 格/秒），再叠加逐 tick `resetFallDistance()` 不掉血。最终态同时堵两条：① 推力与 `hurtMarked` 只在 `onGround() || isInWater() || isInLava()` 时施加，空中只继承起跳前速度（0.91 空气阻尼双方一致）；②**客户端禁跳**——`HogChargeShellEvents.onLivingJump` 监听 `LivingEvent.LivingJumpEvent`（非 Cancelable；`LivingEntity.jumpFromGround()` 末尾经 `ForgeHooks.onLivingJump` 发出，位置在 `aiStep` 调 `travel` **之前**），命中本地玩家且满足 `isCasting`（手上 `IWand` 的 `getSpellOnHand` 是 `HogChargeSpell`、`isUsingItem`）就把 `setDeltaMovement(y=0)`，本 tick 的 `travel` 不会离地。移动客户端权威，服务端不需要再拦；`jumpInFluid`（深水游泳上浮）不经过 `jumpFromGround`，不受影响。（中间曾一度回退成无条件推力、只留禁跳，同日用户改口要删空中推力。）

**外壳贴图来源（2026-11-14 用户令）**：`textures/entity/mutant_burning_hoglin_servant.png` 必须从**敌对**突变疣猪兽贴图（MM jar `assets/mutantmore/textures/entities/mutant_hoglin.png`）重新生成，不得基于仆从版 `mutant_hoglin_servant.png`（仆从版只是敌对版饱和度×0.78 的改色）。生成方式：取敌对贴图逐像素按 Rec.601 亮度走火焰渐变（锚点由旧燃烧贴图的亮度→RGB 映射统计得出），alpha 固定 127（外壳用 `entityTranslucent`）。脚本 `.scratch/_hogburn.mjs`，对照组 `.scratch/hogtex/compare.png`。

相关：[[mutant-hoglin-anim-fix]]、[[mm-focus-values-match-hostile]]、[[global-pricing-no-diff]]。
