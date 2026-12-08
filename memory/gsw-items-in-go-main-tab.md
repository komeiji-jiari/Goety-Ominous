---
name: gsw-items-in-go-main-tab
description: 前置库不自建创造页签，所有库物品并入 GO 原有主页签
metadata: 
  node_type: memory
  type: feedback
  originSessionId: 0ee5d4b0-5001-4d74-9ad6-fe72b328d745
  modified: 2026-11-15T21:16:59.179Z
---

2026-11-15 用户明确否决给 Goety:Soul Witch 加独立创造物品栏（曾实现 `soul_witch` 页签并以 1.0.5 发布，随即回退；1.0.6 起库内不再有 CreativeModeTab）。前置库自身**不注册创造页签**，所有库物品都放进 Goety Ominous 已有的主页签。

**Why:** 用户不想要多出来的页签；库只是 GO 的附属，物品归 GO 的栏就够。

**How to apply:** 库新增物品时，在 GO 的 `GoetyOminous` 构造函数里对库的每个 `DeferredRegister<Item>` 各调一次 `ModCreativeTab.registerMainTabItems(...)`（现有两个：`com.goety_soul_witch.registry.ModItems.ITEMS`、`GoetyOminousItems.ITEMS`），材料顺序加进 `ModCreativeTab.sortOther`。不要在库里建 tab；`itemGroup.goety_soul_witch.soul_witch` 这个 lang 键现在无人使用，留着无妨。

相关：[[gsw-as-go-library]]
