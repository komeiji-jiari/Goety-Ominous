---
name: mixin-interface-and-wrapoperation
description: Mixin 0.8.5 不支持接口 mixin；@WrapOperation 签名/remap 规则（含重写原版方法禁止 remap=false）
metadata: 
  node_type: memory
  type: reference
  originSessionId: 0ee5d4b0-5001-4d74-9ad6-fe72b328d745
  modified: 2026-11-15T20:43:41.670Z
---

- **接口 mixin 不可用**（Mixin 0.8.5）：`@Mixin(接口)` 里写 `@Inject` 编译期 AP 直接报 "Injector in interface is unsupported"，运行期 `MixinApplicatorInterface` 也不做注入。想改接口 default 方法（如 `ISpell.castDuration`/`IServant.healServant`）只能改**调用点**或**实现类**。
- **改 default 方法的等价做法**：用 MixinExtras `@WrapOperation` 包住调用点（`DarkWand`/`PotionEvents`），或在被调用的静态工具方法 HEAD 注入（`ServantUtil.healServant`）。
- **@WrapOperation handler 签名**：`(接收者, 实参..., Operation<T>)`；接收者类型必须**精确匹配** invokeinterface 的 owner（`IChargingSpell` 的调用点不能写 `ISpell`）。外层方法参数不能放前面——要捕获只能放在 `Operation` **之后**。
- **remap=false 的适用**：目标类/方法是模组自己的（名字不进 SRG）时用 `@Inject(..., remap = false)`；1.20.1 Forge 的 refmap **只重映射成员名**（`m_xxx_`），类名保持 `net/minecraft/...`，所以 `remap=false` 时描述符里带原版类名是安全的。
- **重写原版方法的注入不能写 `remap = false`**：mod 类里 override 的 `appendHoverText`/`releaseUsing` 在 SRG 生产包里是 `m_7373_`/`m_5551_`，`remap=false` 只在开发环境（mojmap 名）命中，生产直接 InvalidInjectionException（GSW 1.0.3 `DarkWandMixin` 实测崩服）；保留默认 remap，让 AP 生成 refmap 条目（同库 `TargetGoalMixin.getFollowDistance → m_7623_`）。Goety 自有方法（`setSpellConditions`/`canCastTouch`/`MagicResults`）仍写 `remap=false`。
- **方法选择器**：`method = "名字(描述符)"` 可消歧重载；只写名字时 SELECT_MEMBER 默认 SINGLE 只命中第一个重载，可用 `名字*` 匹配全部重载。

相关：[[gsw-as-go-library]]、[[mixin-redirect-conflict-return-wrap]]
