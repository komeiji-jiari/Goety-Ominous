---
name: ticktask-is-not-a-scheduler
description: "MinecraftServer.tell(new TickTask(未来tick, runnable)) 不会延后执行——haveTime() 为真时当 tick 立刻跑,13 发弹幕全挤同一 tick。要逐 tick 请用 Forge ServerTickEvent 队列"
metadata: 
  node_type: memory
  type: reference
  originSessionId: cfb724b4-c74c-4e2f-8959-868ee318d0ca
  modified: 2026-11-13T18:21:38.147Z
---

`server.tell(new TickTask(targetTick, runnable))` **不是**按 tick 排队；它只是把任务塞进 `BlockableEventLoop.pendingRunnables`。1.20.1 的判定在 `MinecraftServer.shouldRun(TickTask)`：

```java
return t.getTick() + 3 < this.tickCount || this.haveTime();
```

`haveTime()` = 本 tick 还有剩余时间（没超时），绝大多数 tick 都是 true ⇒ 不管 `t.getTick()` 是未来多少，任务在本 tick 的 `runAllTasks()` 里立刻执行。TickTask 的 tick 字段只在服务器卡到没时间时才起"宽限"作用，所以它只能保证"不早于"，不能保证"等到"。

**Why:** 名字像调度器、`ShulkerBulletSpell` 也这么写，很容易照抄。2026-11-07 唤杖聚晶就因此 13 根杖火同 tick 齐射（用户报"是连发 不是一起发射"）；`ShulkerBulletSpell` 同样写法导致三发同 tick，已于 2026-11-13 改成下面的静态队列模式并在 `MmCompatManager` 注册事件总线。

**How to apply:** 需要"每 tick 一发/延迟 N tick"就用项目里已有的模式：静态 `List<Pending>` + `@SubscribeEvent TickEvent.ServerTickEvent`（只处理 `Phase.END`）+ 比较 `server.getTickCount()`，到期 `iterator.remove()` 后执行；配 `ServerStoppingEvent` 清空。参照 `TremorzillaBreathHandler` / `DiscipleSpawnEvents`，实现见 `RodStrikeSpell`（任务在施法 tick 内登记，END 时 `now == startTick`，所以 `startTick + i` 从下一 tick 起每 tick 一发）。相关：[[forge-sendparticles-velocity-semantics]]、[[forge-movecontrol-runs-after-goals]]。
