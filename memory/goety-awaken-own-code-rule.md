---
name: goety-awaken-own-code-rule
description: Goety Awaken Classic 要自己实现，上游只作行为参考，不逐行抄反编译代码
metadata: 
  node_type: memory
  type: feedback
  originSessionId: 1b406263-e64b-43db-aaab-2c949aefda1b
  modified: 2026-11-29T22:35:08.749Z
---

2026-11-29 用户明确：`D:\ark\Goety-Awaken-Classic`（Goety Awaken 的 1.20.1 版本）的 Java 代码要参考上游/Goety **自主实现**，不是 copy 反编译代码；但表现严格对齐上游 1.3.7。

**Why:** 此前把上游 CFR 反编译产物逐行翻译成 1.20.1 名，用户认为这是 copy，不是做 1.20.1 版本。

**How to apply:** 先归纳行为规格（数值/概率/判定顺序），再用自己的类结构、命名、辅助方法实现；不沿用上游的类划分和实现路径；资源（贴图/模型/语言/NBT/data JSON）仍用上游同源文件。已写的 263 个类按批逐步重写。相关 [[port-data-fidelity-rule]]；[[windy-port-1to1-principle]] 只适用于 Windy 项目，不适用本仓库。
