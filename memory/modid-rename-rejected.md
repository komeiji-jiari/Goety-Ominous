---
name: modid-rename-rejected
description: 用户决定不改 goetyominous 的 modid/命名空间，别再提出
metadata: 
  node_type: memory
  type: project
  originSessionId: 0ee5d4b0-5001-4d74-9ad6-fe72b328d745
  modified: 2026-11-15T20:30:59.206Z
---

2026-11-15 用户问过把 modid 改成 `goety_ominous` 的影响后决定“那不管”——保持 `goetyominous` 不变（modid、注册命名空间、资源目录都不动）。

**Why:** 只改 modid 需要把 `GoetyOminous.MOD_ID` 与 39 个 DeferredRegister 的命名空间拆开，工作量不小；全改命名空间会废掉旧存档和所有联动配方。

**How to apply:** 不要再主动提议改 modid/命名空间；用户再问可复用已有分析（modid 与命名空间两层、`goetyominous:fel_heal` 跨工程引用）。相关：[[gsw-as-go-library]]
