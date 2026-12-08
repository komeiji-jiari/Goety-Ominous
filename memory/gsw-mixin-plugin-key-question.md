---
name: gsw-mixin-plugin-key-question
description: "GSW 的 GSWMixinPlugin 未在 mixins.json 挂 \"plugin\" 键；用户决定暂不改，下次写日志/推送时问 TenkenAmainu"
metadata: 
  node_type: memory
  type: project
  originSessionId: 0ee5d4b0-5001-4d74-9ad6-fe72b328d745
  modified: 2026-11-16T00:32:11.619Z
---

2026-11-16 合并远端 `dc7a932`（TenkenAmainu）后确认：该提交新增了 `com.goety_soul_witch.mixin.GSWMixinPlugin`（在 `onLoad` 里调 `MixinExtrasBootstrap.init()`），但 `src/main/resources/mixins.goety_soul_witch.json` 里没有 `"plugin"` 键，这个类目前不会被调用。

用户决定：**先不改**，留到下次写提交日志/推送时当面问 TenkenAmainu（远端作者，dlchts@163.com）是不是还没接完、要不要补 `"plugin": "com.goety_soul_witch.mixin.GSWMixinPlugin"`。

**Why:** 缺少 `"plugin"` 不一定会报错（包里别的 mod 也可能初始化 MixinExtras），用户不想擅自改别人的 WIP 结构。

**How to apply:** 2026-11-16 曾用空提交 `fe8438b` 把问题写进库历史，用户随后要求撤回——已 `reset` 并 force-push，远端回到 `7b68fd8`。问题仍未问出口，用户打算直接联系 TenkenAmainu；除非用户改主意，否则别动 `mixins.goety_soul_witch.json` 的 plugin 键。相关背景见 [[gsw-as-go-library]]。
