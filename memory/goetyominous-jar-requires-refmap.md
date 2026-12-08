---
name: goetyominous-jar-requires-refmap
description: GO 增量 build 可能打包出不带 mixin refmap 的 jar，启动即 No refMap loaded 崩溃；必须 clean build 并验 jar 内 refmap
metadata: 
  node_type: memory
  type: reference
  originSessionId: 12eb5f2c-d786-4d5b-8916-ff8382dcae11
  modified: 2026-11-28T14:42:08.033Z
---

`./gradlew build`（GO）在 `compileJava` UP-TO-DATE 时会照常重打 jar；若 `build/tmp/compileJava/compileJava-refmap.json` 已不在（clean、IDE 编译、缓存被清等），jar 就**没有 `goetyominous.mixins.refmap.json`**。启动时生产环境按 SRG 名找不到注入目标，直接 `MixinApplyError: ... could not find any targets matching 'shouldEntityAppearGlowing' ... No refMap loaded`（任意 GO mixin 都可能先爆，不一定是出问题的那条）。

**Why:** build.gradle 的 jar 任务是从 `build/tmp/compileJava/compileJava-refmap.json` 复制 refmap 的，没有增量保护；只在源码变动触发重编译时才会重新生成。

**How to apply:** GO 出 jar 后先 `unzip -l <jar> | grep refmap` 验证；缺了就 `./gradlew clean build`（~1 分钟）。GSW 的 jar 同样机制但源码有改动时通常没事，也顺手验一下。部署前 md5 两侧核对，见 [[goetyominous-test-instance-and-logs]]。
