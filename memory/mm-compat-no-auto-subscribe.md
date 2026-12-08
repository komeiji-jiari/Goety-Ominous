---
name: mm-compat-no-auto-subscribe
description: MM 联动类不能用自动发现注解（EventBusSubscriber/WailaPlugin 直接引用 MM 类型），必须走 MmCompatManager 门控注册
metadata: 
  node_type: memory
  type: project
  originSessionId: 3be8a92f-9af1-475a-b5dc-50386d259468
  modified: 2026-11-08T18:01:59.433Z
---

MutantMore 在 mods.toml 里是 `mandatory=false`，但 FML 的 `AutomaticEventSubscriber.inject` 会在 constructMod 阶段 `Class.forName` 所有 `@Mod.EventBusSubscriber` 类，JVM 验证父类时直接抛 `NoClassDefFoundError: com/alexander/mutantmore/...`，整个 goetyominous 加载失败（2026-11-08 实测崩溃）。

**Why:** 注解扫描绕过了 `MutantMoreCompat.isMutantMoreLoaded()` 门控——类还没执行任何代码就被加载了。

**How to apply:** MM 相关事件类一律不加 `@Mod.EventBusSubscriber`，改由 `MmCompatManager.init()`（已在 GoetyOminous 里用 isMutantMoreLoaded 门控）里的 `MinecraftForge.EVENT_BUS.register(Xxx.class)` 注册；客户端类走 `DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> MmClientCompatManager.register(modEventBus))`，保证专用服不加载客户端类。

Jade 的 `@WailaPlugin` 也是自动发现：插件类本身必须不含 MM 类型（包括常量池里的 `AbstractMutantServant.class`），只做 `isMutantMoreLoaded()` 判断后委托给单独的 `MutantServantJadeRegistration`（实例：`compat/mm/jade/`）。

相关：[[goetyominous-soft-dep-reflection]]、[[optional-mod-registration-manager-gated]]
