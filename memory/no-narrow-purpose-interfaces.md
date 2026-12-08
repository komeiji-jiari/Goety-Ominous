---
name: no-narrow-purpose-interfaces
description: 用户不喜欢为少数几个生物量身做接口（如动画接口），接口应服务宽泛抽象；此类窄接口视为堆结构、影响美观
metadata: 
  node_type: memory
  type: feedback
  originSessionId: e99a9574-7640-410b-9f21-85027e4f6af5
  modified: 2026-11-18T09:39:00.032Z
---

2026-11-18 用户看到 `FungusThrowerAnimated`（只为菌菇投掷者家族 4 个实体实现、2 个模型消费的动画接口）后表示：不喜欢给动画做接口、单纯为了几个生物做接口，认为不妥；接口是为了更宽泛的东西准备的，这种做法影响代码结构美观度。用户明确说“不改”，仅记录偏好。

**Why:** 接口应是宽泛契约；只服务少数实现者/消费者的窄接口只是多一层间接，增加文件数和阅读成本，不带来扩展收益。

**How to apply:** 以后新代码不要为几个生物或少数实现者发明 `XxxAnimated` 这类窄接口；优先共享抽象基类、工具方法、调用方 `instanceof` 分支，或在已有公共基类上放方法。已有窄接口（如 `FungusThrowerAnimated`）保持现状，除非用户要求重构。与 [[no-edit-without-consent]] 一致：不主动改。
