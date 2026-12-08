---
name: build-jar-copy-to-libs
description: GO 与前置库构建出的 jar 统一收集到 GO 的 build\libs
metadata: 
  node_type: memory
  type: feedback
  originSessionId: 0ee5d4b0-5001-4d74-9ad6-fe72b328d745
  modified: 2026-11-25T13:48:46.684Z
---

GO 与前置库（Goety-Soul-Witch）build 出来的 jar 都要放在 **`D:\ark\java\build\libs\`**（GO 本体的 jar 由 gradle 自然产出在这里，前置库的 jar 要手动 cp 进来），两个放一起。

**Why:** 用户要求构建产物集中落在 `build\libs` 便于取用；2026-11-15 说“都放在libs 记住”，指的是 `D:\ark\java\build\libs`，不是源码根目录的 `libs\`。

**How to apply:** 每次 `gradlew build` 后确认 `build/libs/<go jar>`，再把库的 jar 复制进 `build\libs` 集中存放。**2026-11-25 起 GO 消费 GSW 走 flatDir**：库的 `goety_soul_witch-<ver>.jar` 还必须同时放进 `D:\ark\java\libs\`（`build.gradle` 的 `flatDir { dir 'libs' }` + `blank:goety_soul_witch:<ver>`），否则编译解析不到；旧的“别放 libs、会挡 mcmodsrepo”说法已不适用。放测试实例是另一步，需用户另行确认。相关：[[goetyominous-test-instance-and-logs]]、[[gsw-as-go-library]]、[[no-auto-build-jar]]
