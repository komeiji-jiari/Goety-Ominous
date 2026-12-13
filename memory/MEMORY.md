# Memory Index

## ⚠️ 本机最高优先级
- [No edit without consent](no-edit-without-consent.md) — 只改被要求处，不擅自新建/提交
- [代码不加注释](no-comments-in-code.md) — 裸代码，无 javadoc/行内注释；已有注释不动
- [⚠️Windy 移植 1:1 铁律](windy-port-1to1-principle.md) — 逐签名复刻 1.21，不许简化
- [⚠️移植数据不得捏造](port-data-fidelity-rule.md) — 先查再写；缺 API 复现同数值
- [⚠️API 不得猜想](api-must-be-empirically-verified.md) — 必须查证或实测
- [⚠️Goety Awaken 自主实现](goety-awaken-own-code-rule.md) — 表现对齐上游，代码自己写，不抄反编译

- [E:\java 笔记 30 条](e-java-notebook-index.md) — 见文件

## 徒弟错题本（仓库 memory/）

## 项目与约定
- [本仓库提交身份](git-coauthor-identity-cakeskull.md)
- [多 jar 拆分](goetyominous-split-into-modules.md)、[不改 modid](modid-rename-rejected.md)
- [远征系统方案](expedition-system-plan.md)
- [烈风神庙移植底稿](wind-shrine-port-plan.md) — 见 `D:\ark\java\.scratch\wind_shrine_port_plan.md`
- [神庙外围地形偏离](wind-shrine-apron-deviations.md) — 按 2026-11-19「除 bug 外 1:1」；2026-11-22 外围回归原版地形的试点同日已撤销；enclosed/rebiomeRaised/profiled 撤销勿加回；2026-12-08 凹陷成因已查清（8 格容差削平）；「只填不挖」和「不雕」两次试验均回滚——不雕会连山体和 wind 群系一起消失；等高线根因=涂色 16 格截断，已放开到 FOOT_BLEND_MAX（第 18 条）；等高线：第 18–20 条（涂色扩 188/距离噪声/阈值噪声）均被用户否定，已按令整体回退到 22:25「有些不错 有些还是很明显」之前——只剩 A2 域扭曲 + 山包修复；阈值噪声无效，别再折腾，要动只能动距离截断本身（第 21 条）；第 22 条海侧峭壁实验（foot 缩短+陡坡+崖噪声）已于 2026-12-09 按用户令整体回滚（第 39 条），勿再加回；2026-12-09 第 40 条全雪外观、第 45 条恢复红苔带：雪线以下约 131–192 涂 windswept_peaks、其下山脚涂 snowy_slopes、红苔地表/岩面恢复（6% 雪地红苔的雪线限制已按用户令删除）；第 46 条树恢复雪线上下都种、rebiome 4×4 孤岛加邻域补涂（第 47 条该补涂已按用户令删除）；第 47 条（2026-12-10）雪/红苔改逐方块计划 SNOW_PLANS、暖 windswept 格补雪，已部署 md5 6b1772…，用户满意但仍有方块群系边缘；第 48 条（2026-12-10）任意 active 列即涂群系、清理非 goety 松/风袭树及浮空雪；山脚群系恢复原生（该冷就冷该温就温），地表随群系（冷群系积雪、暖群系不积雪，过渡带仍裸），已部署 13bcf3e…（地表随群系 + 清理顶格修复）；第 49 条（2026-12-10）rebiome 过渡带改按 4×4 格表面高度判定（同格表面不再半原生半圣地）、保留山脚原生群系、树只在圣地群系地面内清除非 goety 树，Java 包/类/mixin 改名 GaleSanctum（`goety:wind_shrine`、`wind_shrine_foundation`、`windShrineTiming` 等数据 id 不变），已部署 md5 e7766848…；第 50 条（2026-12-10）绿边=补丁自身差一：:1300 的 heightOf(...)-1 改回 heightOf(...)（1.20.1 getHeight 已返顶层方块 y），红苔不再换进地表下一层后被 RedMossBlock 生存规则回退；clean build 部署 md5 eb1cb1fa…；第 51 条 :736 去 -1 根治已部署 md5 496215c9…；第 52 条 4×4 涂色边毛化（截断蜿蜒 paintMeander ±15 + 外缘红苔羽化 featherHere 0–9 格），已部署 md5 dfeba3d6…；第 53 条（2026-12-10）红苔误入相邻群系：删 :1116 的 column.paint 放行、换材只认表面群系，compileJava 通过未部署；第 54 条（2026-12-10）去等高线分层：rebiome 改按离 footprint 距离涂（footStart 为界）、peaksShare 距离制、山脚留原生，已 clean build 部署 md5 da818237…；第 55 条（2026-12-10）删红苔羽化 featherHere 只留圣地群系、FootField 加 biome 连通遮罩去边缘断岛（边界形状不变、内部低洼保留），已 clean build 部署 md5 efccd2a8…；第 56 条（2026-12-10）用户选方案 1：群系/圣地材质全部收进台地 footprint、台地外保留原生群系与原生表面（地形高度轮廓不改），compileJava 通过未部署；旧区块不重跑；第 57 条（2026-12-10）红边改多倍频噪声外缘：biomeRaw=center||nearest<biomeFringe（base20+22/12/6/3 @0.0035/0.008/0.018/0.045），已 clean build 部署 md5 c1ac13bb…；第 58 条（2026-12-10）zone=footprint 把红带缩成 65×65，用户报「非常非常小」，已改回 d≤footStart+噪声（居中 footStart），已 clean build 部署 md5 d174878e…；第 59 条（2026-12-10）信标处直线切边=4×4 群系格量化 + fringe 局部平坦，biomeFringe 加 0.09/5.0 短波八度打散，已 clean build 部署 md5 96f9fbbb…；第 60 条（2026-12-10）用户问「信标位置边缘能不能再平滑点」：材质/雪 plan/红苔门控改逐方块（biomeNear 3×3 膨胀 + biomeExact 连续谓词），撤掉第 59 条的 0.09/5 八度（1 格分辨率下成锯齿），已 clean build 部署 md5 1e693acb…；用户反馈「边缘圆过头」→ FINE 6→10、DETAIL 3→6、加回 0.09×2 细纹，已 clean build 部署 md5 950a50ef…；用户问「轮廓像原版山地吗 / 能不能人工轮廓相似」→ 拓扑是环带非气候 Voronoi，只能性格相似：BROAD 32/MID 20/RIDGE 26@0.006/FINE 12/BAY 35，biomeNear 邻域 2 格，已 clean build 部署 md5 ee9ef4d5…；第 61 条（2026-12-10）低地红斑用户评「扎眼」：圣地群系/材质加高度门控（core 或整形 target ≥ peaksFoot−16=121，`BIOME_FLOOR_SLACK=16`），改 rebiome painted、主写入与断崖切除的 shrine，compileJava 通过未部署，旧区块不重跑；第 62 条（2026-12-10）地图直角：`biomeFringe` 加 `biomeCellDither`（每 4×4 格 hash ±5 + 32 格晶格值噪声 ±3），离线扫描证明平滑 8/24 ±5 无效、必须逐格扰动；直角 18→4、最长直段 32→28，已 clean build 部署 md5 ea8de2ea…（含第 61 条高度门控）
- [神庙落点128群系检查已删除](wind-shrine-footprint-biome-check.md) — 2026-11-18 用户令删除，勿加回
- [神庙门控已否决/打点来自上游](wind-shrine-biome-gate-rejected.md) — 均匀打点是上游自带，别归因移植
- [神殿生成性能](wind-shrine-generation-perf.md) — 无 tick 开销；2.5–4.4s 卡顿是指南针搜结构；2026-12-11 已实施共享拼装缓存/cleanup 合一/Crypt memo/外缘削柱（编译通过未部署）
- [神庙更名 gale_sanctum/寒带门控](wind-shrine-gale-sanctum-cold-gate.md) — 中文名烈风圣地；圣地自有 structure_set（指南针可搜）
- [圣地改三寒带山地替代原版](wind-shrine-snowy-plains-only.md) — 2026-12-09 晚：雪原试点被否；圣地只在 frozen_peaks/jagged_peaks/snowy_slopes 生成，新建 Jigsaw mixin 在这三寒带压掉原版 wind_shrine（isColdSite 对称门控），其余山地/丘陵原版照常；`BiomeWindShrineMixin` 红带抑制已恢复；未打 jar/未部署；2026-12-10 用户令已删除 stony_peaks，回到三寒带门控（见 cold-gate 条目）
- [结构NBT全量扫描/FCL卡死](structure-loot-cache-fcl-oom.md)
- [玩偶状态空间≈1.5G堆/2s卡顿](goetyominous-plushie-states-gc-stutter.md) — JFR 实证是 GC；700–800ms 与 67s 启动空档同源；修复已打包进屎；旧世界自愈已按用户令删除
- [ModMobType](modmobtype-name-collision.md)、[AnnihilationBomb](annihilation-bomb-ac-lm-name-collision.md)
- [GSW 当 GO 前置库](gsw-as-go-library.md) — mcmodsrepo + fg.deobf，改库要 bump
- [问 TenkenAmainu plugin 键](gsw-mixin-plugin-key-question.md) — GSWMixinPlugin 没挂 "plugin"，不改，日志里问
- [库物品进 GO 主页签](gsw-items-in-go-main-tab.md) — 前置库不自建创造栏
- 工作偏好：[不写注释](no-code-comments.md)、[别擅自写配方手册](no-unrequested-recipes-patchouli.md)、[模组名显示面](goetyominous-name-surfaces-ask-scope.md)、[别自动 build jar](no-auto-build-jar.md)、[产物放 build\libs](build-jar-copy-to-libs.md)、[别为少数生物做窄接口](no-narrow-purpose-interfaces.md)
- 死代码：[清理偏好](goetyominous-deadcode-cleanup-preference.md)、[脚本](goetyominous-deadcode-analysis-scripts.md)
- 配置归属：[该进哪个文件](config-file-split-rule.md)、[LM 伤害](lm-servant-damage-config.md)、[敌对/仆从共用](goety-hostile-servant-shared-config.md)、[无引用键不是死键](mobsconfig-unwired-keys-are-not-dead.md)、[TOML 排序](forge-config-toml-order-historical.md)、[命名/分段](config-goety-style-naming.md)
- 落点/收尾：[modid 子包](goetyominous-mod-folder-isolation.md)、[刷怪蛋 model](servant-spawn-egg-item-model.md)、[实测实例/日志](goetyominous-test-instance-and-logs.md)、[蛋主色](spawn-egg-base-color-from-skin.md) — jar 放测试实例
- 可选依赖注册：[放 CompatManager](optional-mod-registration-manager-gated.md)；[MM 类不能自动发现](mm-compat-no-auto-subscribe.md)
- 写聚晶：[自创不移植](focus-spell-authoring-design-rules.md)
- [全局定价不做差价](global-pricing-no-diff.md)
- [MM 聚晶对齐敌对版](mm-focus-values-match-hostile.md) — 冰刺=3.0/24/160
- [疣猪冲刺外壳](hog-charge-focus-client-effects.md)
- [噬魂凶刃格挡渲染参照](ominous-candle-block-renderer-reference.md) — 第三人称链出自 Nostalgic-Tweaks，改前逐行 diff
- 移植准则：[表现原版/实现 Goety](ac-servant-parity-keep-original.md)、[飓风分叉有意](hurricane-breeze-intentional-divergence.md)、[飓风 GitHub 对照](hurricane-github-323-comparison.md) — 2026-12-13 最终按用户令还原为本项目 GitHub 版，勿再对齐 3.2.3、[移植漏单行](ac-goety-port-probability-gates.md)
- [敌对僵尸投掷者不是亡灵](z-hostile-fungus-thrower-not-undead.md) — 缺 getMobType=UNDEAD，先记不改
- [僵尸/骷髅命名必须验亡灵](zombie-skeleton-name-check-undead.md) — 名字带僵尸/骷髅的查 getMobType 是否 UNDEAD
- [僵尸灾厄村民仆从机制清单](zombie-illager-servant-required-mechanics.md) — 继承 ZombieServant/SkeletonPillager；阳光、举手、治愈、繁殖坑
- [MM 手臂道具已删](mm-mutant-jungle-zombie-arm-port.md) — 别再提
- 已按用户令删除：[移速/跟随配置](servant-speed-follow-config-removed.md)、[灵魂碎裂开关](soul-fracture-servant-option-removed.md) — 别再提
- dist 审计：[现状/脆弱点](client-dist-audit-fragile-spots.md)
- [错题本同步到仓库](memory-notebook-sync-to-repo.md)
- [Goety Awaken 经典版重写](goety-awaken-classic-rewrite.md) — `D:\ark\Goety-Awaken-Classic`，modid `goety_awaken_classic`
- [Goety Awaken 审计修复 2026-12](goety-awaken-audit-fixes-2026-12.md) — A 组 1–10、B 组全部、方块标签补齐，编译通过未提交
- [敌对刷怪审计 2026-12-08](goety-awaken-hostile-spawn-audit-2026-12.md) — 三轮审计结论+实施顺序；仅分析未改代码；含 loadedFromDisk 重载重掷、Apostle/SpecialServant 泄漏附加证据、结构覆盖核实
- [全模组审计 2026-12-08](goety-awaken-whole-mod-audit-2026-12.md) — 709 文件全扫；P0/P1/P2 当日全部落地修复，compileJava 通过未提交；AncientGong 友军过滤未改待定
- [跨版本类路径漂移](goety-class-path-version-mismatch.md) — 编译 2.5.56 / 运行 2.5.61.1，FireBreathSpell 挪进 spells.nether；类懒解析，首次实例化才炸

## Goety 仆从骨架
- 状态机：[跟随/待命](goety-servant-follow-standby.md)、[空闲冻结](goety-summon-idle-freeze.md)、[能力位vs状态位](goety-iservant-capability-vs-state.md)
- 目标/flag：[命令模式冲突](goety-command-mode-conflict.md)、[优先级/flag](goety-servant-goal-priority-flags.md)、[无 flag 抢朝向](goety-attackgoal-no-flags-yaw-fight.md)、[canContinueToUse](vanilla-goal-cancontinue-default.md)
- 解散/上限：[二次确认](goety-servant-trykill-confirm.md)、[上限两通道](goety-servant-limit-two-channels.md)、[canAttackType 废索敌](goety-servant-canattacktype-kills-targeting.md)、[多命 vs 解散](goety-multilife-servant-dismiss-conflict.md)
- 召唤法术：[约定](goety-summon-spell-conventions.md)、[王冠/长袍](goety-crown-vs-robe-two-channels.md)、[寿命锚点](summon-spell-lifespan-anchor-pattern.md)、[owner 顺序](goety-summonspawn-owner-order.md)、[属性存 NBT](goety-configurable-attrs-reset-on-load.md)
- 蛋/移速：[潜行才有主人](goety-egg-owner-requires-crouch.md)、[移速多通道](goety-move-speed-two-channels.md)、[AC 冲量式](ac-impulse-movecontrol-speed.md)、[SEHelper 冷却](goety-persistent-item-cooldown.md)
- 骑乘：[条件链](goety-servant-riding-mechanism.md)、[positionRider](forge-positionrider-two-overloads.md)、[下马摔伤](mount-dismount-fall-damage.md)、[水中速度](forge-ridden-mob-water-speed.md)、[服务端 delta](forge-travelridden-server-zero-delta.md)、[转向符号](mount-key-steering-xxa-sign.md)、[座狼对齐](warg-riding-3.2.3-alignment.md)
- 骑乘者接管：[AI 接管](goety-mount-idle-ai-authority.md)、[isImmobile](goety-mount-immobile-anim-root.md)、[AC 双重渲染](ac-rider-layer-double-render.md)、[关载具 AI](forge-mob-rider-disables-vehicle-ai.md)
- 多部件：[肢体三坑](goety-multipart-part-as-servant.md)、[肢体被打崩](goety-multipart-part-projectile-crash.md)、[部件晚一拍](sauropod-part-oldpos-teleport-neck.md)、[yBodyRot 客户端](sauropod-client-ybodyrot-local.md)、[bodyrot 硬贴](mob-tickheadturn-bodyrot-snap.md)、[骑乘扭头](goety-sauropod-ridden-neck-lag.md)、[体节抖动](goety-centipede-ringbuffer-freeze-seam.md)
- 水陆两栖：[导航 goal](goety-water-navigation-goals.md)、[水面弹跳](goety-amphibious-floatgoal-bounce.md)、[泳控对照](vanilla-swim-movecontrol-xxa-reference.md)
- 潮涌之叶：[上岸/下水](goety-leapkelp-land-water-leap.md)、[泳姿来源](leapkelp-swim-anim-coralssus-port.md)、[水中重砸](leapkelp-water-smash-resmooth.md)、[珊瑚傀儡≠巨像](cataclysm-coral-golem-vs-coralssus.md)、[游荡 AI 根因](leapkelp-wander-ai-tuning.md) — 别再主动重做
- Leapleaf：[水陆门控](goety-leapleaf-leap-goal-gating.md)、[静止姿势](goety-leapleaf-model-geometry.md)、[restTick 冻结](goety-leapleaf-rest-immobile-freeze.md)
- 灵魂鹫：[仆从移植](soul-vulture-servant-port.md) — 栖息三态
- [索敌搜索盒 ±4](goety-target-search-area-vertical-4-blocks.md)
- 长尾鲨：[两段式索敌](thrasher-servant-two-stage-targeting.md)、[玩家骑乘](thrasher-servant-player-riding.md)
- [Warden 脑/目标桥接](warden-servant-brain-bridge.md) — 不挂 SummonTargetGoal，getTarget/overrideSetTarget 桥 ATTACK_TARGET
- 移植审计：[OF 漏点](of-servant-port-checklist.md)、[蚀牙兽](corrodent-servant-fidelity-audit.md)、[试炼四效果](trial-effect-port-1.21.1.md)、[亡灵点燃重复](goety-summoned-dohurttarget-duplicate.md)、[Frowzy 偏离](frowzy-servant-deliberate-divergences.md)
- 其他仆从件：[ATTACK_DAMAGE](goety-servant-missing-attack-damage.md)、[飞行 isStableDestination](forge-goety-flyer-isStableDestination.md)、[飞行游荡死区](forge-flying-stroll-deadzone.md)、[训练方块](goety-training-block-base.md)、[FlyingItem 返还](goety-flyingitem-return-semantics.md)、[复用模型私有字段](goety-model-reuse-private-fields.md)
- [陷阱蓝线](mm-shulker-trap-texture-blue-outline.md)、[贴图自家化](mm-servant-textures-own-copies.md)、[潜影贝染色](mm-mutant-shulker-dyeing.md)
- [转化物品模板](goety-revive-item-parity-template.md)、[死亡返还](mm-zombie-servant-death-drop-hook.md)、[CFR 全限定名](mm-port-cfr-fqn-residue.md)
- 潜影贝浮空：[已删净](mm-shulker-levitation-injection-points.md) — 别再提
- 导弹弹道：[服务端制导](mm-shulker-bullet-trajectory.md)、[动画门控](mm-mutant-shulker-anim-gate.md)、[飞行已删](mm-shulker-flight-removed.md)
- 三僵尸动画：[相位突跳](mm-zombie-sinewave-walk-jitter-fix.md)、[hurt vs die](mm-hurt-inline-event-die-order.md)、[立正移动](mm-advanced-animation-client-sync.md)
- 正弦脚步：[相位定标](mm-sine-walk-phase-footstep-lock.md) — 每格 8.64
- [宽生物走路晃](mm-wide-mob-waypoint-offset-yaw-sway.md)、[walk_progress](mm-walkmodifiers-framerate-phase.md)、[倒地转向](mm-zombie-servant-down-yaw-freeze.md)
- [假死红](mm-servant-death-red-overlay.md)、[仆从不改地形](mm-servants-no-terrain-placement.md)、[突变仆从 AoE](mm-servant-aoe-ally-guards.md)
- 突变尸壳：[定案](mm-mutant-husk-servant-port-notes.md)、[地涌扑空锁 AI](mm-husk-geyser-failed-leap-lock.md)、[右键穿装备](mm-zombie-servant-equip-interaction.md)
- 方块/容器/仪式：[tesseract 容量](goety-tesseract-capacity-tags.md)、[方匣强制跟随](goety-tesseract-eject-forces-follow.md)、[仪式防 stale](goety-ritual-percast-state-stale.md)、[Mold 写死实体](goety-mold-hardcoded-mixin.md)
- 标签：[powerful_servants](goety-powerful-servants-tag.md)、[联动配方自持](compat-pack-recipes-in-own-datapack.md)、[附加模组四规则](goety-tag-library-addon-conventions.md)
- 弹射物：[基类选择](goety-projectile-base-choice.md)、[幽灵弹三要素](projectile-no-despawn-three-conditions.md)、[风弹击退](wind-charge-knockback-delivery.md)、[吞药箭效果](goety-friendly-fire-suppresses-tipped-arrow-effects.md)、[亲善名单](goety-goodwill-ally-check-api.md)
- 波/粒子：[冲击波尺寸](goety-shockwave-particle-geometry.md)、[AbstractWave 标定](goety-abstractwave-attackentities-scale.md)
- [敌对突变怪动画](mm-hostile-mob-animation-fix.md)、[areAllies 宠物](goety-areallies-servant-vs-pet.md)

## Alex's Caves 联动
- 移植要点：[要点](ac-compat-porting-notes.md)、[不许 mixin](goety-ac-no-mixin.md)、[继承而非重写](goety-ac-dinosaur-spirit-port.md)、[坐骑能力键](goety-ac-servant-keydown-channels.md)、[跳跃权威](goety-ac-servant-mount-jump-authority.md)
- 机制/伤害：[AoE 友军判定](ac-ao-ally-check-direction.md)、[Tephra 三坑](ac-tephra-explosion-quirks.md)、[核爆免疫](ac-nuke-immunity-two-halves.md)、[辐照友军](ac-radiation-ally-immunity.md)
- 杂项：[震动重复](ac-screen-shake-duplicate-handler.md)、[Post 清零头部](ac-synthetic-renderpost-head-zeroing.md)、[甘蔗钩(已回退)](ac-candy-cane-hook-port.md)、[沙虫垂直力](ac-gumworm-vertical-force-split.md)、[螺纹长枪](ac-ortholance-no-cooldown.md)

## LM 联动
- 版本/层级：[看 jar 版本](lm-mechanic-presence-version-check.md)、[切 boss 机制](lm-servant-boss-mechanic-stripping.md)、[选层看父类](lm-servant-tier-from-class-superclass.md)、[nextInt 门控](lm-nextint-overflow-random-gate.md)
- 待命/AI：[沉睡时序](lm-servant-standby-sleep-timing.md)、[ModPathNavigation 空壳](lm-modpathnavigation-shortcut-stub.md)、[共享 goal tick](lm-shared-goals-tick-rate-deviation.md)
- 弹射物/血量：[模型借不了](lm-projectile-model-borrow-impossible.md)、[圣骑盟友判定](lm-projectile-ally-check-parity-quirk.md)、[IAnimatedBoss](lm-ianimatedboss-virtual-health.md)、[Obliterator](the-obliterator-servant-port-plan.md)、[金钻皮肤](lm-knight-skin-variants.md)
- BK/RS：[脑袋挂 BK](bk-rs-head-attach-feasibility.md)、[乘客机制](bk-rs-two-passenger-mechanics.md)、[侧位跟随(已删)](bk-rs-follow-slot-formation.md)
- [屏幕震动上游开关](lm-mm-screen-shake-upstream-configs.md)

## 原版/Forge 机制
- [MobEffect 修饰符按等级缩放](mobeffect-attribute-modifier-scales-by-level.md)、[goal 交替 tick](mob-goal-alternate-tick-gating.md)、[TickTask 不是调度器](ticktask-is-not-a-scheduler.md)
- 属性/碰撞：[上台阶](forge-maxupstep-mapping.md)、[步伐 1.0≠0.6](serverplayer-step-height-1-0.md)、[近战射程](forge-meleeattackgoal-reach.md)、[sized vs getDimensions](forge-entity-sized-vs-getdimensions.md)、[溺水链](forge-1.20.1-air-supply-drown-chain.md)、[无肉 tag](forge-1.20.1-no-meat-tag.md)、[eat() 双扣](forge-livingentity-eat-double-consume.md)
- 私有方法：[collide 等](mc-1201-entity-collide-private.md) — AT 写 SRG 名
- 注入/mixin：[Redirect 冲突](mixin-redirect-conflict-return-wrap.md)、[HEAD cancel 废护甲穿透](mixin-head-cancel-armor-absorb-breaks-pierce.md)、[接口 mixin 不支持；重写原版方法别写 remap=false](mixin-interface-and-wrapoperation.md)
- tick/导航：[baseTick 绕过](forge-bypass-intermediate-tick-baseTick.md)、[MoveControl 晚于 goal](forge-movecontrol-runs-after-goals.md)、[goalSelector 位置](forge-goalselector-in-aistep-ordering.md)、[LookControl 回正](vanilla-lookcontrol-head-forward.md)、[followThePath ULP](forge-followthepath-bbwidth-ulp-freeze.md)、[别喂导航](mc-moveto-every-tick-yaw-whipsaw.md)、[Citadel moveTo](citadel-advancedpathnavigate-moveto-always-true.md)、[限转向绕圈](mob-turn-cap-min-radius-orbit.md)
- 事件/注册：[RightClickBlock](forge-rightclickblock-getlevel-pattern.md)、[re-add JoinLevel](forge-entityjoinlevelevent-on-readd.md)、[DeferredRegister 惰性](forge-deferredregister-clinit-lazy-trap.md)、[页签插入](forge-creative-tab-insert-position.md)、[dungeonsdelight 并发](dungeonsdelight-fastutil-dispenser-race.md)、[爆炸 null source](goety-1.21-explosion-null-damagesource.md)、[MobEffect 无死亡钩](forge-1.20.1-mobeffect-no-death-hook.md)
- [结构刷怪禁用 level().random](structure-entity-finalize-spawn-level-random-crash.md)
- [预言城堡 ArmoredRavager 多线程崩溃](goety-ominous-castle-armored-ravager-thread-crash.md) — GoetyNeoAwaken ominous_castle 模板带 armored_ravager，Goety 该实体 finalizeSpawn 读 ServerLevel.random；非本模组
- 寻路/同步：[NodeEvaluator 钩子](forge-nodeevaluator-per-cell-hooks.md)、[裸 Entity 位置包](forge-bare-entity-update-interval-smoothness.md)、[插值同步顺序](mc-1201-client-interp-sync-order.md)、[getDeltaMovement](mc-client-deltamovement-motion-packets.md)
- 死亡/掉落：[捕获窗口](forge-death-loot-capturedrops-window.md)、[deathTime 遮蔽](forge-deathtime-shadow-suppresses-death-roll.md)、[双格掉落](double-block-early-removal-eats-drop.md)
- 方块/标签：[blockstate 重叠键](forge-blockstate-overlapping-keys.md)、[hot_floor](forge-hot-floor-fireimmune.md)、[氧化逐档](mc-weathering-block-per-tier-props.md)、[requiresCorrectTool](forge-requirescorrecttool-needs-mineable-tag.md)、[自定义墙 tag](forge-wall-block-needs-walls-tag.md)、[biomes tag 缺失](forge-1.20.1-missing-biome-tag-no-structure.md)
- [PalettedContainer.recreate 不是拷贝](palettedcontainer-recreate-not-copy.md) — 改群系要原地 set
- [附魔改名炸战利品表](mc-121-1201-enchant-rename-breaks-loot-table.md)
- 渲染/粒子：[spriteSet](forge-particle-unbound-spriteset.md)、[remove NPE](forge-particledynamictexture-lifetime-remove.md)、[动态纹理重载](forge-renderer-dynamictexture-reload.md)、[sendParticles 速度](forge-sendparticles-velocity-semantics.md)、[局部→世界](forge-model-space-to-world.md)、[Oculus 顶点格式](oculus-extends-vanilla-vertexformat-singletons.md)、[本地玩家镜头不插值](local-player-first-person-camera-raw-rotation.md) — tick 改视角=20Hz 顿挫
- 外观/材质：[模型改贴图](mc-hardcoded-entitymodel-retexture.md)、[换皮复用](variant-servant-renderer-reuse.md)、[秘仪材质包](pokeball-tesseract-pack.md)、[材质包回退](mc-resourcepack-texture-revert.md)、[atlas 合并](mc-atlas-merge-and-item-texture-source.md)
- 动画/姿势：[姿势过渡](forge-pose-transition-from-pose.md)、[混合权重](forge-pose-blend-weight-invariants.md)、[Warg/Cerberus 定标](warg-anim-rotation-calibration.md)、[PoseBlend 权重](goety-anim-port-keep-poseblend.md)、[三头犬躯干](cerberus-torso-rigid-deviation.md)、[突变疣猪兽](mutant-hoglin-anim-fix.md)、[巨型仆从震荡](ac-servant-walk-shake-camerashake.md)、[吐息音效](tremorzilla-breath-sound-ownership.md)、[红石巨兽撞树](goety-monstrosity-foliage-smash.md)、[animateWalk looping](mc-animatewalk-requires-looping.md)
- 喂食：[HEART 粒子](goetyominous-feed-particle-heart.md)、[头顶坐标](forge-heal-particle-above-bbox.md)

## 手册与资源包
- Patchouli：[图标顺序](ominous-icon-rotation-order.md)、[排序规则](patchouli-entry-sort-read-state-first.md)、[图标带 NBT](patchouli-icon-and-ritual-ingredient-nbt.md)、[flag 条件化](patchouli-flag-conditional-content.md)、[secret 隐藏](mm-compat-secret-gated-entries.md)、[locked 推导](patchouli-category-lock-is-derived.md)、[id 由 en_us 定](patchouli-locale-fallback-en-us.md)、[条目路径=id](patchouli-entry-path-is-id-collision.md)

## 工具链与环境
- 构建/反编译：[编译配置](forge-compile-setup.md)、[SRG→mojmap](srg-to-mojmap-tsrg-lookup.md)、[原版客户端源码](vanilla-client-jar-lookup.md)、[Goety jar 以谁为准](goety-compile-jar-source-of-truth.md)
- 产物/仓库：[同 modid 两份 jar](forge-duplicate-modid-jar-silent-pick.md)、[远端 392MB jar](github-history-libs-jars-kept.md)、[脚本别 rmSync](resource-gen-script-no-rmdir.md)、[GO jar 缺 refmap](goetyominous-jar-requires-refmap.md) — 增量 build 会打出无 refmap 的 jar，启动 No refMap loaded，必须 clean build
- [读 PDF 绕路](pdf-read-workaround.md) — Read 读 PDF 报 400；用 pdftotext + npm pdf-to-img 转图片
- Windows/网络：[Java 位置](java-toolchain-location.md)、[PowerShell 毁中文](powershell-cli-mangles-nonascii-args.md)、[Git Bash 污染 cmd](gitbash-path-poisons-cmd.md)、[grep 假空结果](gitbash-grep-crash-false-negative.md)、[GitHub SSH](github-ssh-setup.md)、[Avast PKIX](java-ssl-avast-mitm.md)、[卸载 Avast+Xbox](windows-debloat-avast-xbox.md)、[管理员令牌](windows-admin-token-and-protected-paths.md)、[清 %TEMP%](windows-temp-cleanup-gotchas.md)
- IDE：[红字排查](intellij-red-font-troubleshooting.md)、[补丁失败日志](intellij-install-and-update-logs.md)、[按时间点回退](intellij-local-history-rollback.md)
- 模型导出：[Java 模型转 bbmodel](java-model-to-bbmodel-pipeline.md) — .scratch/_texref 三脚本 + uv_offset/mirror 语义铁律
- [Blockbench 位置与 .bbmodel 关联](blockbench-install-and-bbmodel-association.md) — 在 D:\Blockbench；关联已修；快捷方式受策略禁写
