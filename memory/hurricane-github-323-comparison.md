---
name: hurricane-github-323-comparison
description: 飓风与 GitHub Goety-3 3.2.3 的逐项对照；2026-12-13 用户最终令「飓风不改」，已整体还原为本项目 GitHub master 版，勿再按 3.2.3 对齐
metadata: 
  node_type: memory
  type: project
  originSessionId: 676c22aa-c394-4ec1-a318-4dc849c6cd9c
  modified: 2026-12-13T19:04:13.115Z
---

**最终决定（2026-12-13 晚，用户令「飓风不改 还原 go 的 github 版本飓风」）**：这里的「Go 的 GitHub」指本项目 `komeiji-jiari/Goety-Ominous` master（`30b41d18`，与本地 HEAD 相同），不是 Vivideru/Goety-3。`AbstractHurricane`、`HurricaneModel`、`HurricaneAnimations`、`HurricaneCyclone` 四个文件已全部 `git checkout HEAD --` 还原，工作区与 GitHub master 完全一致，**今天做的三处 3.2.3 对齐已丢弃，不要重新加回**。下面保留对照研究作为背景资料。

2026-12-13 前半段用户曾令「还原到 GitHub 版本飓风」。上游核对对象：GitHub `Vivideru/Goety-3` 的 `main`（mod_version 3.2.3，最新提交「3.2.3 update」2026-11-17），与本地反编译 `.scratch/egg321_src` 逐行一致；`kloati/Goety-Awaken` 没有飓风文件，不是来源。`gh` CLI 没装，用 curl 打 api.github.com / raw.githubusercontent.com 下载到 `.scratch/gh_goety3/`。

**已还原的三处（2026-12-13，compileJava 通过，未部署）**
1. `HurricaneModel.setupAnim`：在 `rods.yRot` 之后补走路倾斜块 —— `if (limbSwingAmount > 0.01F) { body.zRot = cos(limbSwing*0.6)*0.06*amount; bodyTop.xRot += 0.08*amount; }`（上游 :109-112）。
2. `HurricaneAnimations.PUNCH`：关键帧恢复上游时点 0.5/0.75/1.0/1.0833（本地曾被改成 0.2/0.45/0.65 并多一个 0.75 持帧）；right_arm POSITION 上游为 0.5(-10,1,15)/0.75(-10,1,15)/1.0(14,1,-103)；body_top POSITION 为 0.5(0,0,2)/0.75(0,0,2)/1.0(0,0,-1)；长度 1.25。其余动画（IDLE、CREATING_CYCLONE 1.5、STOMPING_TORNADO 0.3333、DEATH 3.0）本来就一致。
3. `AbstractHurricane.isInvulnerableTo`：补 `source.getEntity() instanceof BreezeEntity`（上游是原版 `Breeze`；本模组 1.20.1 的野生狂风人对应件），现在与上游顺序一致：Breeze → BreezeServant → AbstractHurricane → AbstractArrow → WIND_CHARGE → IS_FALL。

同一轮还回退了工作区里残留的自创改动：`hurt()` 的 windBurst 恢复「任何 hurt 都爆」，只有 retreatFrom 才门控 attacker 非空；DivineStorm 的 `canContinueToUse` 恢复 `timer < DURATION && getTarget() != null`；风暴 tick 的朝向恢复 `lookControl.setLookAt(target, 30, 30)`；删掉无用 import。

**核对过的上游数值（1:1 已对齐）**
- ZoomPunch：AIM 13 / LAUNCH 15 / DURATION 25；距离 9.0–196.0（3–14 格）；HAND_BELOW_EYE 0.8、HAND_FORWARD 1.2。
- DivineStorm：5/30/37，范围 5–24，cyclone size 2.0，寿命 150。
- SmashJump：INHALE 10、最大速度 3.0、滞空 5 格、超时 100、落点 8–15 格在目标身后 ±45°、snap 20、冷却 10、4 次尝试；角度 FLAT[40,50,60,70]/CLIMB[60,70,80,50]/STEEP[80,85,75]。
- KeepDistance 7/5/10，速度 1.0/0.8，重寻路 8/10/20，只认 MOVE。
- 冷却：punch 40+rand(30)，storm 200+rand(120)，连发 6–11 / 20–39；smash 半径 3.5、击退 0.7。
- HurricanePunch 整个类与上游同值：SPEED 1.3、MAX_DISTANCE 12、MAX_LIFE 40、KNOCKBACK 2.2、LIFT 0.35、盾禁 100 tick。
- die/tickDeath 60 tick、音量 1.4/音高 0.45、xpReward 40、boss 条等均一致。

**仍存在的差异（未改，记录待定）**
- `HurricaneServant`：核心掉落在本类 `tickDeath()`（deathTime==40，POOF）而上游在 `die()` 立刻掉（CLOUD）；`getSummonLimit` 用 `MobsConfig.HurricaneServantLimit` 而上游用 `SpellConfig.HurricaneLimit`；额外有 breeze rod / wind charge 右键治疗。
- `HurricaneCyclone`：上游重写 `travel()` 直接 setPos；本地重写 `tick()` 后走 1.20.1 `WaterHurtingProjectile.travel`，步进等价（0.14 缩放），另加主人死亡时 `trueRemove()` 清理（额外）。
- 有意保留的本模组扩展：ominous 增益/粒子/双倍血、死亡朝向锁、getMaxHeadYRot 30 / getHeadRotSpeed 25、getStandingEyeHeight 3.0、地面与跳跃尾迹粒子、windBurst 视觉冷却 4 tick（只节流视觉）、坠落 BREEZE_LAND 音、playAmbientSound、getMovementEmission EVENTS、setMaxUpStep(2.0)。
- 1.20.1 适配层（非漂移）：ModSounds 包装、自研 `AbstractWindCharge`/WIND_CHARGE_DAMAGE_TYPE、渲染器 float RGBA + WindChargeRenderTypes、贴图放 goetyominous 命名空间、ModModelLayers、无原版 Breeze（野生用 BreezeEntity，仆从用 BreezeServant）。

与 [[hurricane-breeze-intentional-divergence]] 的关系：那条记的是飓风与狂风人「同名方法实现不同」的有意分叉；本次是「飓风对齐上游 1.21.1」，两者不冲突。BreezeEntity 免疫是上游本来就有（原版 Breeze），不算破坏分叉。参照 [[windy-port-1to1-principle]]。
