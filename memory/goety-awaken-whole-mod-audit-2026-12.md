---
name: goety-awaken-whole-mod-audit-2026-12
description: 2026-12-08 Goety-Awaken-Classic 全模组缺陷审计（8 路扫描+复核）+ 当日 P0/P1/P2 全部落地修复，compileJava 通过
metadata: 
  node_type: memory
  type: project
  originSessionId: 4da0930c-c02d-4887-aaa4-3a4010bf2fe3
  modified: 2026-12-08T10:37:13.106Z
---

2026-12-08 在敌对刷怪三轮审计之后，对 `D:\ark\Goety-Awaken-Classic` 全模组（709 文件/9.4 万行）做只读审计：8 个并行分块 + 逐条复核。除下列外全部与上游 `gaw_src`（k1sak1）逐行对照，绝大多数为上游原样带入；只有 EchoEffectHandler 取错实体可确认是重写引入。

**P0（崩溃/冻结/刷物）**
- `WightServant.java:789-794` surroundTremor 向下 while 无 `getMinBuildHeight` 下界；虚空列 `getBlockState` 恒 VOID_AIR → 服务端死循环（上游同款，`gaw WightServant:1362`）。
- `NamelessOneQuote.java:281` 临时引语 `id=ALL_QUOTES.size()`；`SNamelessOneQuotePacket.java:17/22` 只传 id；`getByID` 直接 `ALL_QUOTES.get(id)` → 客户端 decode 越界断线。触发：无名者主人击杀特殊敌人（resources 里有 JSON）。上游同款。
- `GridItemInsertMessage.java:51-65` + `ModNetwork.java:50`：服务端信任客户端 ItemStack、只从首个同类槽扣除；改包全仓无发送方，伪造客户端可凭空造物。上游同款。
- `VizierServantRenderer.java:57`、`VizierServantCapeLayer.java:69/82-84` 把未校验的 `VizierName` 直接拼进 `new ResourceLocation`；非法 NBT 名 → 客户端渲染硬崩。上游同款。

**P1（数据丢失/泄漏/每 tick 浪费）**
- `DarkMenderBlock.java:107` 破坏只掉 `getItem(0)`，64 格配方槽全丢（上游同款）；`DarkMenderBlockEntity.java:189-196` removeItem 在 itemStack 非空时却取 items[0]（上游 m_7407_ 同款）；`DarkMenderBlock.java:82` 用 `==` 比较 ItemStack 引用，手持取回分支不可达（上游同款）。
- `EndermanServant.java:74-75/139-143` 搬运方块与目标方块 NBT 不存；`:430` 每 100 tick 做 65³ getBlockState 且距离过滤在取方块之后。上游同款。
- `ShulkerServant.java:154-162` 贴附面/颜色/开壳不落盘（上游同款）。
- `StorageDiskManager.remove` 零调用者 + `EnderStorageBookBase.java:37` 用 `!stack.hasTag()` 判初始化 → 磁盘永久留存、带任意 NBT 的书永远初始化不了（上游同款）。
- `EnderStorageBookBase.java:52` appendHoverText 每帧向服务端发 disk 请求；`StorageDiskSync.data` 无清理（上游同款）。
- 每 tick 大范围扫描：ApostleServant:566（64 格在 %20 外）、VizierServant:264（双 64 格）、CroneServant:820/879（无目标每 tick 扫）、EnviokerServant:535（每次循环 3 次 8 格查询+建表）、SkullLordServant:316（100 格 + 每 tick 广播 4/5）、AbstractTowerWraith:400（每 tick 广播 7）、ParchedNecromancer:825 与 WraithNecromancerServant:932（canUse 先扫 64×16×64 再判 target）、NamelessOneQuoteEvents:95（每次击杀 64 格查询）、MinisterServant（32×16×32 多 goal 每 tick）。多数上游同款。
- `MushroomMonstrosity.java:221` 缓存条件恒真 → 每次受击 35,937 次方块查询（上游同款）。
- `TowerWitchServant.java:116-120/233-248` convokePos 每次附近死亡追加、仅成功召唤才删，整表写 NBT 无界增长（上游同名类未见追加逻辑，仆从版是本仓库代码）。
- `BerserkEffect`/`MucilagePossessionEffect` 每 tick remove+add 属性修饰符 → 每 tick 属性包广播（上游同款）。

**P2（逻辑/边角）**
- `EchoEffectHandler.java:24-29` 先取 `getDirectEntity()` 再判 `instanceof LivingEntity`，箭矢直接 return → Echo 弓分支永远不可达。**重写偏离**：上游取 `getEntity()`。
- `DamageCapEventHandler.java:46-48/61-63` 先 setAmount 再算差值，记录恒 0（上游同款）。
- `MushroomMonstrosity.java:957-971 与 1006-1020` 服务端冷却双倍递减（上游同款）。
- `MushroomMonstrosityHeadBlock.java:126` 生成傀儡后仍无条件补 UPPER 半块；`playerDestroy` 上半块拿不到 BE。
- `VaultServerData.copyFrom:105-111` 漏拷 totalEjectionsNeeded。
- `PoisonousMushroomBlockEntity.java:27/100-113` existenceTimer 不入 NBT（上游同款）。
- `TrialSpawnerBlock.java:128` 读 `"SpawnData"`，实际键 `"spawn_data"`（上游同款）。
- `ScarletVex.java:292-320` 冲锋 goal 从不 `setIsCharging(true)` → 冲锋物理死代码（上游同款）。
- `WightServant.java:309-322` 目标玩家魂不足也照给主人加魂 → 可无限刷魂。
- `WraithNecromancerServant.java:177` 写死 220 血，配置失效。
- `VizierServant.java:295-296` airBound 双自增；`registerGoals` 两次 super（上游同款）。
- `IllusionerServant.java:215/225/234` copyWithCount + 末尾 shrink(1) → 整叠复制；部分补充分支多扣 1（上游同款）。
- `AncientGong.java:111-118` 以玩家为中心不过滤 → 自己/友军吃 SAPPED VII（上游同款）。
- `MooShroomMaceItem.java:78-80` 未蓄力时补满伤害、下砸重复计 baseDamage（上游同款）。
- `PaleGolemServant.java:178/190` 命中音效双播（上游用别的音效 ID，疑似重写引入）。
- `GlowingEmberAnvilHandler.java:52-55` NBT 字符串直接 new ResourceLocation，可抛异常。

已核实为误报：ApostleServant.die 的 deathTime 门禁（Goety `Apostle.tickDeath` 会以 deathTime>0 回调 die，且 deathBlow 默认 generic 非空）。

## 2026-12-08 修复落地（用户令"你先把这些修了"）

上述 P0/P1/P2 全部已修，`gradlew compileJava --offline` BUILD SUCCESSFUL；**未打 jar、未提交**（工程非 git）。约 40 个文件：
- P0：Wight 虚空 while 加 `getMinBuildHeight` 下界；引语改为动态引语 `createDynamic` + 包内传 name/duration；`ModNetwork` 注销 GridItemInsertMessage；Vizier 纹理 `tryBuild` 回退默认。
- P1 数据：DarkMender 掉落全槽 + `isSameItemSameTags`；Enderman/Shulker 搬运与开壳落盘；EnderStorageBook `onDestroyed` 清磁盘 + `isValid` 判初始化；StorageDiskSync 请求节流/缓存上限；Vault `totalEjectionsNeeded`；Poisonous 计时器落盘；TrialSpawner 键改 `spawn_data`。
- P1 性能：Apostle/Vizier/Crone/Envioker/SkullLord/TowerWraith/两个 ParchedNecromancer 的扫描移到 %N/target/cooldown 之后；MinisterServant 同 tick 缓存 + 8×4×8 每 10 tick；MushroomMonstrosity 缓存改"位置>2 或 100 tick"；冷却双递减改客户端专用；TowerWitch convokePos 上限 16；AttributeModifierManager 相同 id/数值/操作则跳过 remove+add（顺带修 Berserk/Mucilage 每 tick 脏标记）。
- P2：Wight 魂不足直接 return；Echo 改用 `getEntity()`；DamageCap 先记录后 setAmount；Wraith 220 改配置；Illusioner 箭矢按实际扣减；ScarletVex `start()` 补 `setIsCharging(true)`；头部方块 UPPER 仅在下方仍为本块时补、playerDestroy 上半取下方 BE；MooShroomMace 未蓄力不再追加满伤、下砸只追加 mace 加成；PaleGolem 删 doHurtTarget 重复音效；Anvil `tryParse` 空判；WitherFlight 失焦发 stop 包；AccessFocus 魂在验证讲台/能量之后才扣、热键加 GLFW_PRESS + 无 GUI 门控。
- 唯一未改：`AncientGong.applyEffectsToNearbyEntities` 不过滤玩家/友军（意图不明，上游同款），待用户决定。

**How to apply:** 下一轮审计以此文清单为基线；此前的 2026-12-04 修复见 [[goety-awaken-audit-fixes-2026-12]]。

相关：[[goety-awaken-hostile-spawn-audit-2026-12]]、[[goety-awaken-classic-rewrite]]、[[goety-awaken-audit-fixes-2026-12]]
