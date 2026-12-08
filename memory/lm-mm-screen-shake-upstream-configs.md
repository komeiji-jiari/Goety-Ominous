---
name: lm-mm-screen-shake-upstream-configs
description: "2026-11-12 用户改口：LM/MM 联动的抖屏也要被上游开关关闭——LM 改回走 CameraShakeEntity.cameraShake（继承 Allow Camera Shake），MM 靠 screen_shake_amount=0；仓库自有键保留为额外总开关（AND）"
metadata: 
  node_type: memory
  type: project
  originSessionId: e440cfb1-40a1-4c83-b20f-201e147f2f8c
  modified: 2026-11-12T12:44:14.566Z
---

**2026-11-12 用户令（推翻 2026-10-16 的「不再继承传奇生物的配置」）：**「我希望我的 lm 联动和 mm 联动也是关闭前置 lm 屏幕抖动和 mm 屏幕抖动来关闭」——上游开关关掉时，我们的联动抖屏也必须关。

**当前实现：**
- **LM**：`compat/lm/LmScreenShake.shake` 先判仓库键 `LmConfig.LmServantScreenShake`（`config/lm/LmConfig.java`，`Mechanics` 组，默认 false），通过后调上游静态入口 `CameraShakeEntity.cameraShake(level, pos, radius, strength, duration, fadeDuration)`，**不再自己 new 实体 + addFreshEntity**——那样会绕开上游判定。该方法体内判 `ModConfig.MOB_CONFIG.allowCameraShake`（`config/legendary_monsters-common.toml` → `["Mob Settings"."General Settings"]` → `"Allow Camera Shake"`，默认 true）。
- **MM**：无需改代码。`compat/mm/MmScreenShake.shake` 一直转 `ShakeCameraEvent.shake(...)`；客户端 `ShakeCameraEvent.shakeCamera` 把振幅乘 `MutantMoreMiscClientConfig.screen_shake_amount`（`config/mutantmore/misc-client.toml` → `["CAMERA SHAKE"]` → `"Screen Shake Intensity (default: 1)"`），设 0 即关闭（MM 没有布尔开关）。CLIENT 配置服务端读不到，**不要**在 `MmScreenShake` 里加服务端判定。
- 仓库自有键（`LmConfig.LmServantScreenShake` / `MmConfig.MutantMoreServantScreenShake`，均默认 false）保留，语义变成 AND：两个都开才有抖动，关任意一个即无。

**判据/版本：**
- LM 静态方法 `cameraShake` 在编译依赖 `libs/legendarymonsters-2.1.18.jar`、`2.1.20.jar` 和运行 jar `2.2.3` 中均存在、签名相同（CFR 核过）。
- 上游 `ShakeCameraEvent.shake` 双端判 `level == null || isClientSide`；`ServerToClientShakeCameraPacket.handle` 也调 `ShakeCameraEvent.shake(null, ...)`，所有路径最终都过乘算配置的那段渲染代码。
- 2026-11-12 改完 `./gradlew compileJava` 通过。

**How to apply:** 上游开关常只埋在公共入口方法体里——要「继承上游」就直接调那个入口，别复制它的实体构造；要「脱钩」才自己 new/发包。同类前例 [[ac-screen-shake-duplicate-handler]]；jar 版本差异见 [[lm-mechanic-presence-version-check]]。
