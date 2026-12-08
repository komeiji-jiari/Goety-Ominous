---
name: goety-awaken-classic-rewrite
description: Goety Awaken 1.3.7 内容重写为独立工程 D:\ark\Goety-Awaken-Classic，modid goety_awaken_classic
metadata: 
  node_type: memory
  type: project
  originSessionId: 1b406263-e64b-43db-aaab-2c949aefda1b
  modified: 2026-12-04T00:46:32.015Z
---

2026-11-29 起，把 goetyawaken 1.3.7 的内容整体重写为独立工程 `D:\ark\Goety-Awaken-Classic`。

- modid：`goety_awaken_classic`（用户 2026-11-29 选定）；显示名 `Goety Awaken: Classic`；包 `com.qiuyue.goetyawakenclassic`；起始版本 `0.1.0`。
- 依赖：MC 1.20.1 / Forge 47.3.22 / Java 17；Goety 2.5.56.0（`libs/goety-2.5.56.0.jar`，`fg.deobf`）；Curios 5.14.1；Patchouli 运行时。
- 许可：代码 MIT；**美术用户确认已有授权**，保留 Team k1sak1 / Polarice3 / lcy0x1 / MegaDarkness 署名；代码从零重写，不搬反编译源码。
- 新 modid ⇒ 旧 goetyawaken 存档不兼容；好处是可与原 mod 共存。
- 范围暂按 1.3.7 全量：约 90 实体、212 物品、59 方块、17 效果、23 结构、60 个结构 NBT、199 配方、512 贴图。
- 骨架已于 2026-11-29 建好并 `compileJava --offline` 通过；未 `git init`、未打 jar、未提交。
- 三个已知大坑：60 个结构 NBT 是二进制，需按命名空间重写内部 ID；实体模型不在资源里（59 个 Java 模型 + 125 个渲染器），授权范围要确认是否覆盖几何代码；Goety 的 `Summoned`/`Owned`/`ResearchList`/`IllagerType` 不在 api 包，所有内部调用集中在 `common/goety` 适配层。
- 待用户定：第一版是否真做全量，还是先砍到核心内容。

## 进度（2026-11-30 夜）
- 已完成：AttributesConfig 全量 port（71 键，永久排除项未收）；所有已有自定义实体的属性接线（Warden/Creeper/IceCreeper/SpiderCreeder/Enderman/Shulker/Wither/PaleGolem/Caerbannog/MushroomMonstrosity/AngryMooshroom/WraithNecromancer/ParchedNecromancer/Illusioner/ArchIllusioner/BoundSorcerer 仆从+敌对），含动态公式（AngryMooshroom 幼体/升级、Caerbannog 升级、Parched 等级血量、BoundSorcerer 等级血量）；`compileJava processResources --offline` BUILD SUCCESSFUL。
- 已完成（2026-11-30 续）：客户端重写五批（生物仆从/灾厄仆从/亡灵/巨型敌对/投射物尾迹）全部回收并接线；实体贴图 44→122 张；新增 40 个客户端类（模型/图层/动画/渲染器），Endersent 与 ObsidianMonolith、Wight 改用自己的渲染器；Warden/Wither/Creeper 等贴图与层序按上游；补了 `SHADER_COMPAT_TRAIL_EFFECT`；`ClientEvents`/`ModEntityLayers` 已同步；`compileJava processResources --offline` BUILD SUCCESSFUL。
- 未接线键（有意）：`endermiteServant*`、`silverfishServant*` —— 我们直接注册 Goety 原类，上游是自定义子类；补齐需先移植上游子类。Skeleton/Witch/Endersent/Apostle/ObsidianMonolith/EnderKeeper 等同名键在上游实际读的是 Goety 配置，不算缺口。
- 已完成（2026-11-30）：NeoEnderKeeper + EnderKeeper 完整机制（#40）；Sorcerer 交易 + RUBY_GRIMOIRE（#41，含 5 档魔导书、交易表/重载监听、升级触发/成就）；CroneServantBrew + 毒气药水（#42，与上游逐行核对 SupportAllyGoal/投掷分支一致）；实体重写总任务 #27 已收口（74 个注册实体全部有属性（投射物除外）与渲染器，无 SRG/CFR 残留，编译通过）。
- 已完成（2026-11-30 收尾小项）：`WRAITH_NECROMANCER_SOUL_JAR` 与 `PARCHED_NECROMANCER_SOUL_JAR` 两物品（继承 Goety `SoulJar`，用 `ReviveServantItem.getSummon`+`instanceof` 而非 `getNecromancer`；`die()`+`soulJar()` 捕获，Has* 旗标；主手升级 = 等级+1(≤2)/回血/7×SCULK_SOUL/笑声）；对应 model/贴图/lang 齐；删除死代码 `ParchedArrow`、未用的 `CreeperServantPowerLayer`；`compileJava processResources --offline` BUILD SUCCESSFUL。
- 已完成（2026-11-30 续）：Wither 仆从飞行键 —— `ModKeyBindings` 真正注册 fly_up(space)/fly_down(left ctrl)（Goety 的 `key.goety.mount.category`），新 `CWitherFlightPacket` 在 `ModNetwork.init` 注册，`WitherFlightHandler` 客户端 tick 发送三个布尔组合，服务端 `WitherServant.handleFlightControl`。
- 已完成（2026-11-30 续）：Champion 护甲套装（材料/模型/物品/事件四件套，护甲减伤、坠落免疫、Shielding、三叉戟冲刺，贴图+lang 齐）+ 武器/护甲资源 44 model/37 贴图回收；`compileJava processResources --offline` BUILD SUCCESSFUL。
- 已完成（2026-11-30 续）：材料/食物/唱片/日耀物品批次 —— GildedIngot、EchoingShard（registry `profound_echoing_shard`）、Mucilage、No1337Candy、PulsePie、SunGrace（HammerItem 子类 + AttributesConfig 两个新键）、SoulSapphire/TerrorSoul 改为专类、6 张唱片（Baka/17 Wraith/Mooshroom/Nameless/Ruins/Ancient）；model/贴图（accg_candy、music_disc_wraithnecr、sun_grace model+inventory、两个 mcmeta）/lang 齐；`compileJava processResources --offline` BUILD SUCCESSFUL。
- 已完成（2026-11-30 续）：Curios 四件（AssassinGlove/DauntlessGloves/GatlingCharm/RippleWalk，registry 依次 assassin_glove/dauntless_gloves/gatling_charm/ripplewalk）+ 全部消费者：FluidWalkingHandler（Ripple Walk 水面行走/岩浆判定）、ItemEvents PlayerTick（Dauntless +25% 攻速，UUID 4f480e4c-…，`addPermanentModifier`）、WeaponAttackEvents 补 Truthseeker 失血加成与 Assassin 背刺 ×2、ArrowRain/Blizzard 两个 Goety 法术 mixin（蹲下+GatlingCharm 前置生成）、curios 槽 `feet` + charm/hands/feet 标签、`dauntless_glove_boost`/`assassin_glove_boost` 物品标签与 AlternativeTagChecker；model/贴图/lang 齐；`compileJava processResources --offline` BUILD SUCCESSFUL。注：上游 `RuntimeTagRegistrar` 是纯 no-op 未移植；mod 目标 mixin 的 refmap 为空属正常（与上游 jar 一致，reobf 负责方法体）。
- 已完成（2026-11-30 续）：Mirage/Ominous/PrisonEye 三眼批次 —— EyeBaseEntity（同步 ItemStack/Particle/寿命、80 tick 掉落、1:1 复刻自 Java EyeOfEnder）+ 三子实体与 entity type（ominous_eye/prison_eye/mirage_eye，0.25 尺寸、tracking 4/10）、三物品（结构定位消耗、`explorer_maps/*` 结构标签 `goety_awaken_classic` 命名空间）、`ModStructureTags`、EyeEntityRenderer+3 渲染器（item 渲染、距离 12.25 门控）、model/贴图/lang 齐；`compileJava processResources --offline` BUILD SUCCESSFUL。注：结构标签目前解析为空（对应 23 结构未移植），眼睛实际会在附近找不到结构时原地消耗，属预期。
- 已完成（2026-12-01）：#38 WalkLikeNameless —— `ModEventHandler` 被杀 == PARCHED_NECROMANCER 时按 ServerPlayer → Summoned.getMasterOwner → Projectile.getOwner 解析玩家并 trigger；新增 advancement JSON（parent `goety:goety/root`、icon taboo_fragment）+ en_us 两键；编译通过。
- 已完成（2026-12-01）：#37 无名者 BossBar/音乐全量移植 —— SBossBarPacket + CustomBossBarHandler + NamelessOneBossBarEvent（3 张 gui 贴图）+ BossLoopMusic/ClientBossMusicEvents（Goety MainConfig.BossMusic 全局闸门 + ClientConfig.NAMELESS_ONE_BOSS_MUSIC）+ ModProxy/CommonProxy/ClientProxy（主类 PROXY 字段）+ NamelessOne startSeen/stopSeen 发 packet；编译通过。
- 已完成（2026-12-01）：23 结构 + 60 结构 NBT —— worldgen/structure 23、structure_set 23、template_pool 52、processor_list 22、structures NBT 60、chests 7、has_structure 23、explorer_maps 5、mob_spawn 2 全量拷入并改命名空间；NBT 用 `.scratch/NbtRewrite.java` 解析后重写（1466 处，0 残留）；新增 SecretKitchenStructure/SecretKitchenPlacement/ModStructureTypes/ModStructurePlacementTypes + foundation/FoundationConfigManager + foundation/TerrainConformUtil + mixin/ChunkGeneratorSurfaceMixin（refmap 已生成）+ config/WorldgenConfig（foundationScanAbove/Below/Whitelist）；编译通过。未搬上游 parched_spawn / wildfire_spawn 两个 Mob 刷怪 tag。
- 已完成（2026-12-03）：GoetyAwakenIllagerType —— `utils/AdvancedBlockFinder`（上游 295 行全量）+ `common/entities/ally/illager/train/GoetyAwakenIllagerType`（ITrainIllager：Envioker/Royalguard/Sorcerer 五级/Preacher/Illusioner 环境链，SRG 全部经 tsrg 核对）+ loadComplete 里 `IllagerType.create("GOETY_AWAKEN", ...)`；编译通过。
- 已完成（2026-12-03）：MaidFairyServant（车万女仆联动）—— 实体 MaidFairyServant（FlyingMoveControl/FairyType/DanmakuShoot 弹幕/rick 1/20/TLM 音效/dropPowerPoint）+ FairyFocus/FairyFocusSpell（暗法杖 1 只否则 2 只，需 TLM loaded）+ SpellConfig 四键（键名同上游）+ AdaptedMaidFairyModel/ModelAdapterFactory（TLM EntityFairyModel 反射；上游在 TLM 缺失时 fallback 返回自身导致构造递归，本地 createMaidFairyModel 返回 null）+ MaidFairyServantRenderer（18 TLM 贴图 + 3 本地命名贴图 + 空中 Axis.XN 0.13962634）+ 实体/物品/蛋/图层/ClientEvents 注册 + 贴图/模型/配方(gohei tag)/lang；上游 registerGoals mixin 改为内联反射；编译通过。
- 已完成（2026-12-03）：SummonApostleServant —— `common/entities/util/SummonApostleServant`（Entity+IOwned，tick 150/300/450 三阶段音效+actionbar+黑暗+召唤 ApostleServant，PORTAL/ENCHANT/FLAME/LARGE_SMOKE 粒子，完全不可推/不可伤/不可碰撞）+ `client/render/SummonApostleServantRenderer`（三层 Goety 环贴图）+ `ModEntityTypes.SUMMON_APOSTLE_SERVANT`（MISC 2.0×0.5 fireImmune tracking 10 updateInterval MAX）+ ClientEvents/en_us；上游无刷怪来源，仅 `/summon`；编译通过。
- 已完成（2026-12-03）：BlockClusterEntity —— `utils/GoetyAwakenNBTUtil` + `common/init/GoetyAwakenDataSerializers`（block_state_pos_map/compound_list/vector2f，主类注册）+ `common/entities/projectiles/BlockClusterEntity`（13 同步访问器、球体集群工厂、方块/BlockEntity 采集与回填、振荡、命中 flyIntoWall、寿命/掉落、尺寸包围盒）+ 客户端 `ClientBlockClusterEntity`/`BlockClusterWorld`/`BoulderClusterFactory`/`BoulderClusterModel`/`BoulderClusterRenderer` + `ModEntityTypes.BOULDER_CLUSTER`/图层/ClientEvents/en_us；无刷怪来源，仅 `/summon`；编译通过。
- 已完成（2026-12-03）：ModEventHandler.onLivingDeath 剩余钩子 —— WitherServant.onKillEntity、IAncientGlint ancient 掉 GLOWING_EMBER+TREASURE_POUCH、MUSHROOM_MONSTROSITY_KILL/SPOREARM_RACE 触发、ApostleServant 64 格内转化 Damned、MoonlightCut 掉 MUCILAGE；新增三触发器（MushroomMonstrosityKill/SporearmRace/ChaosPrison）+ 成就链 chaos_prison→mushroom_monstrosity_kill→sporearm_race + PlayerTick 检测本地 chaos_prison 结构；上游 `GameRules.f_46135_` 经本机 tsrg 是 RULE_DOMOBLOOT（非 DOENTITYDROPS），按 1:1 保留；编译通过。
- 已完成（2026-12-03）：魔像模具 + 剩余成就 —— `config/MobsConfig` 三上限（paleGolemLimit 4 / shulkerServantLimit 8 / mushroomMonstrosityLimit 1）；`common/magic/construct/{PaleGolemMold,ShulkerMold,MooshroomGiantMold}`（坐标列表脚本比对与上游逐项一致；Mooshroom 的 conditionsMet 上游计 AngryMooshroom、且不判创造模式，均 1:1）；`common/magic/GolemTypeRegistry`（MOD setup）+ `utils/GolemTypeHelper`（ServerStarting 复制 GolemType.getGolemList）；`utils/AnimatorBlockEntityHelper`（反射私有 checkCage/cursedCageTile + 公共 getPosition/getOwner/getSoulCost/generateManyParticles；HauntedArmorStand→增强模具→SpawnFromBlock）；`ModEventHandler` 新增 onRightClickBlock/onBlockEvent/onServerStarting/onEntityJoinWorld + HIGH_AND_DRY；ApostleServantConverter 触发 APOSTLE_ACTS；新增 HIGH_AND_DRY/APOSTLE_ACTS/SUMMON_PALE_GOLEM/MUSHROOM_MONSTROSITY/ROYAL_RESEARCH_COMPLETED/CLASH_ROYALE/THE_SWARM 触发器 + `ResearchCompletionEvents` + 9 个成就 JSON（eternal_no_more 复用 summon_wither_servant；bed_lice/creeper_focus/the_end_envoy 用 inventory_changed）+ en_us；编译通过。
- 仍遗留：`MushroomMonstrosityHeadModel` 因无战利品头颅方块未注册；祭坛透视键（AccessFocus）与 EnderAccessLectern 方块/容器同批未做。
- 挂起缺口：obsidian_tear 配方（等 `nether_reactor_core`）。

## 未完成清单（2026-11-30 夜记录，明天继续）
详细版在 `D:\ark\Goety-Awaken-Classic\.scratch\remaining_work.md`。要点：
- **#38 WalkLikeNameless 触发**（下一步）：上游 `ModEvents.onLivingDeath` 在被杀类型 == `PARCHED_NECROMANCER` 时解析 killer（ServerPlayer → `Summoned.getMasterOwner()` → `Projectile.getOwner()`）并 `trigger`；本地 trigger 已注册但零调用、无成就 JSON、无 lang。成就 parent `goety:goety/root`（Goety jar 内已确认存在）、icon `taboo_fragment`（本地已有）。
- **#37 无名者 Boss 血条/音乐**：上游 NamelessOneBossBarEvent + SBossBarPacket/PROXY + 3 张 GUI 贴图、BossLoopMusic/MainConfig.BossMusic 全缺；本地用 Goety ModServerBossInfo 黄条，`ClientConfig.NAMELESS_ONE_BOSS_MUSIC` 无消费者。
- 大项 backlog 已清空：BlockClusterEntity 于 2026-12-03 完成（仅 `/summon`），AoeEntity 行为已在本地 EchoingStrikeEntity/PureLightEntity 内联覆盖。（23 结构+60 NBT、#37、#38、刷怪蛋 model、GoetyAwakenIllagerType、MaidFairyServant、SummonApostleServant、BlockClusterEntity 均已完成）
- 同一上游 onLivingDeath 里的其他钩子（MUSHROOM_MONSTROSITY_KILL/SPOREARM_RACE、ancient glint 掉落、apostle 变 Damned、MoonlightCut 掉 MUCILAGE、WitherServant.onKillEntity）已于 2026-12-03 全部补齐。

相关：[[goetyominous-mod-folder-isolation]]、[[goety-compile-jar-source-of-truth]]、[[no-auto-build-jar]]、[[java-model-to-bbmodel-pipeline]]、[[no-edit-without-consent]]、[[goety-awaken-audit-fixes-2026-12]]
