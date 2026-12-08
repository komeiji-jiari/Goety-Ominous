---
name: patchouli-entry-path-is-id-collision
description: 条目 id 就是文件路径，同名路径会整份覆盖上游条目（不是合并），给上游手册加内容必须换文件名
metadata: 
  node_type: memory
  type: reference
  originSessionId: 963c1648-17e9-418d-8d28-3e70b252c914
  modified: 2026-11-12T14:58:21.399Z
---

Patchouli 的条目 id = `entries/` 下的相对路径（如 `summons/bound_illagers`）。在自家 jar 的 `assets/goety/patchouli_books/black_book/.../entries/` 下放同名文件不是"追加"，而是**整份替换**上游 Goety 的同 id 条目——因为本模组资源包排在 goety 之后加载。

**实例（2026-11-12）**：加绑定火术师时把文件建在 `en_us/entries/summons/bound_illagers.json`，结果书里 Goety 原本的"被绑定的灾厄村民"（唤魔者/地卜师/冰术师/泣术师/唤风者/风暴施法者整套页面）全部消失。

**How to apply:** 给上游已有条目补充内容一律另起唯一文件名，沿用本仓已有惯例 `*_addition(s).json`（如 `illager_servants_addition`、`ominous_pyre_additions`），并给一个不同的标题，放进对应的 `goety:ominous_*` 类目。加完顺手比对一遍 Goety jar 里的 entries 路径，确认没有其他撞名。

相关：[[patchouli-category-lock-is-derived]]、[[patchouli-flag-conditional-content]]、[[patchouli-locale-fallback-en-us]]
