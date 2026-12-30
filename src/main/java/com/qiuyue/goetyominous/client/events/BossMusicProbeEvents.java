package com.qiuyue.goetyominous.client.events;

import com.Polarice3.Goety.client.audio.BossLoopMusic;
import com.Polarice3.Goety.client.events.ClientEvents;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT)
public final class BossMusicProbeEvents {

    private static final SlotTracker BOSS_TRACKER = new SlotTracker("BOSS_MUSIC");
    private static final SlotTracker PRE_TRACKER = new SlotTracker("PRE_BOSS_MUSIC");
    private static final SlotTracker POST_TRACKER = new SlotTracker("POST_BOSS_MUSIC");
    private static final Map<Integer, Integer> PLAY_ATTEMPTS = new HashMap<>();
    private static final Map<String, Integer> PLAY_SEEN = new HashMap<>();
    private static int ticks;

    private BossMusicProbeEvents() {
    }

    @SubscribeEvent
    public static void probeMusic(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        ticks++;
        Minecraft minecraft = Minecraft.getInstance();
        SoundManager soundManager = minecraft.getSoundManager();
        if (minecraft.level == null) {
            BOSS_TRACKER.reset();
            PRE_TRACKER.reset();
            POST_TRACKER.reset();
            return;
        }
        probeSlot(minecraft, soundManager, BOSS_TRACKER, ClientEvents.BOSS_MUSIC);
        probeSlot(minecraft, soundManager, PRE_TRACKER, ClientEvents.PRE_BOSS_MUSIC);
        probeSlot(minecraft, soundManager, POST_TRACKER, ClientEvents.POST_BOSS_MUSIC);
    }

    private static void probeSlot(Minecraft minecraft, SoundManager soundManager, SlotTracker tracker, TickableSoundInstance music) {
        boolean active = music != null && soundManager.isActive(music);
        String state;
        if (music == null) {
            state = "none";
        } else if (!music.isStopped() && !active) {
            state = "zombie";
        } else {
            state = music.isStopped() ? "stopped" : "active";
        }
        if (!state.equals(tracker.lastState)) {
            int held = tracker.zombieSince >= 0 ? ticks - tracker.zombieSince : -1;
            GoetyOminous.LOGGER.info("[PROBE] {} {} -> {} held={} pool=[{}] volumes=[{}] {}",
                    tracker.name, tracker.lastState, state, held, soundManager.getDebugString(), volumes(minecraft),
                    describe(minecraft, soundManager, music));
            tracker.lastState = state;
            tracker.zombieSince = "zombie".equals(state) ? ticks : -1;
        } else if ("zombie".equals(state) && ticks % 20 == 0) {
            GoetyOminous.LOGGER.info("[PROBE] {} zombie {}t pool=[{}] volumes=[{}] {}",
                    tracker.name, ticks - tracker.zombieSince, soundManager.getDebugString(), volumes(minecraft),
                    describe(minecraft, soundManager, music));
        }
    }

    private static String describe(Minecraft minecraft, SoundManager soundManager, TickableSoundInstance music) {
        if (music == null) {
            return "";
        }
        int id = System.identityHashCode(music);
        StringBuilder builder = new StringBuilder();
        builder.append("id=@").append(Integer.toHexString(id));
        builder.append(" attempts=").append(PLAY_ATTEMPTS.getOrDefault(id, 0));
        builder.append(" loc=").append(music.getLocation());
        builder.append(" cls=").append(music.getClass().getSimpleName());
        builder.append(" stopped=").append(music.isStopped());
        builder.append(" active=").append(soundManager.isActive(music));
        builder.append(" loop=").append(music.isLooping());
        builder.append(" vol=").append(music.getVolume());
        builder.append(" pitch=").append(music.getPitch());
        builder.append(" src=").append(music.getSource());
        if (music instanceof BossLoopMusic boss) {
            builder.append(" stale=").append(boss.isStale());
            builder.append(" fields=[").append(bossFields(music)).append("]");
        }
        builder.append(" mob=").append(describeMob(minecraft, music));
        builder.append(" engine=").append(describeEngine(soundManager, music));
        return builder.toString();
    }

    private static String describeInstance(SoundInstance sound) {
        if (sound == null) {
            return "null";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("loc=").append(sound.getLocation());
        builder.append(" cls=").append(sound.getClass().getSimpleName());
        builder.append(" id=@").append(Integer.toHexString(System.identityHashCode(sound)));
        builder.append(" src=").append(sound.getSource());
        builder.append(" vol=").append(sound.getVolume());
        builder.append(" pitch=").append(sound.getPitch());
        builder.append(" rel=").append(sound.isRelative());
        builder.append(" loop=").append(sound.isLooping());
        if (sound instanceof TickableSoundInstance tickable) {
            builder.append(" stopped=").append(tickable.isStopped());
        }
        if (sound instanceof BossLoopMusic boss) {
            builder.append(" stale=").append(boss.isStale());
            builder.append(" fields=[").append(bossFields(boss)).append("]");
        }
        builder.append(" mob=").append(describeMob(Minecraft.getInstance(), sound));
        return builder.toString();
    }

    private static String bossFields(SoundInstance music) {
        Object post = field(music, "postBossMusic");
        return "trueVolume=" + field(music, "trueVolume")
                + ",timeUntilFade=" + field(music, "timeUntilFade")
                + ",ticksExisted=" + field(music, "ticksExisted")
                + ",finished=" + field(music, "finished")
                + ",post=" + (post instanceof SoundEvent soundEvent ? soundEvent.getLocation() : post);
    }

    private static String describeMob(Minecraft minecraft, SoundInstance music) {
        Object mob = field(music, "mobEntity");
        if (!(mob instanceof Entity entity)) {
            return "none";
        }
        return "e" + entity.getId() + ":" + BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType())
                + "{alive=" + entity.isAlive()
                + ",deadOrDying=" + (entity instanceof LivingEntity living && living.isDeadOrDying())
                + ",removed=" + entity.isRemoved()
                + ",sameLevel=" + (entity.level() == minecraft.level)
                + ",noAi=" + (entity instanceof Mob mobEntity && mobEntity.isNoAi())
                + ",pos=" + entity.blockPosition().toShortString()
                + "}";
    }

    private static String describeEngine(SoundManager soundManager, SoundInstance music) {
        Object engine = field(soundManager, "soundEngine", "f_120349_");
        if (engine == null) {
            return "unknown";
        }
        Object loaded = field(engine, "loaded", "f_120219_");
        Object tickCount = field(engine, "tickCount", "f_120225_");
        Map<?, ?> channels = (Map<?, ?>) field(engine, "instanceToChannel", "f_120226_");
        List<?> ticking = (List<?>) field(engine, "tickingSounds", "f_120228_");
        Map<?, ?> queued = (Map<?, ?>) field(engine, "queuedSounds", "f_120229_");
        Map<?, ?> deleteTimes = (Map<?, ?>) field(engine, "soundDeleteTime", "f_120230_");
        return "loaded=" + loaded
                + ",tick=" + tickCount
                + ",inChannel=" + (channels != null && channels.containsKey(music))
                + ",channels=" + (channels == null ? -1 : channels.size())
                + ",inTicking=" + (ticking != null && ticking.contains(music))
                + ",ticking=" + (ticking == null ? -1 : ticking.size())
                + ",inQueued=" + (queued != null && queued.containsKey(music))
                + ",deleteAt=" + (deleteTimes == null ? null : deleteTimes.get(music));
    }

    private static String volumes(Minecraft minecraft) {
        return "master=" + minecraft.options.getSoundSourceVolume(SoundSource.MASTER)
                + ",records=" + minecraft.options.getSoundSourceVolume(SoundSource.RECORDS)
                + ",music=" + minecraft.options.getSoundSourceVolume(SoundSource.MUSIC);
    }

    private static Object field(Object target, String... names) {
        if (target == null) {
            return null;
        }
        for (Class<?> clazz = target.getClass(); clazz != null && clazz != Object.class; clazz = clazz.getSuperclass()) {
            for (String name : names) {
                try {
                    Field declared = clazz.getDeclaredField(name);
                    declared.setAccessible(true);
                    return declared.get(target);
                } catch (NoSuchFieldException e) {
                } catch (ReflectiveOperationException e) {
                    return null;
                }
            }
        }
        return null;
    }

    private static boolean isBossMusicRelated(SoundInstance sound) {
        if (sound.getClass().getName().startsWith("com.Polarice3.Goety.client.audio")) {
            return true;
        }
        String path = sound.getLocation().getPath();
        return path.contains("boss") || path.contains("theme") || path.contains("arena_end")
                || path.contains("music_disc") || path.contains("guzzler");
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void probePlaySound(PlaySoundEvent event) {
        SoundInstance original = event.getOriginalSound();
        SoundInstance result = event.getSound();
        if (original == null) {
            return;
        }
        boolean modified = result != original;
        if (!isBossMusicRelated(original) && !(modified && original instanceof TickableSoundInstance)) {
            return;
        }
        int attempts = PLAY_ATTEMPTS.merge(System.identityHashCode(original), 1, Integer::sum);
        StackTraceElement[] stack = new Throwable().getStackTrace();
        String caller = callerOf(stack);
        String key = original.getClass().getName() + "|" + original.getLocation() + "|" + caller;
        int seen = PLAY_SEEN.merge(key, 1, Integer::sum);
        if (seen > 1 && seen % 100 != 0) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        SoundManager soundManager = minecraft.getSoundManager();
        GoetyOminous.LOGGER.info("[PROBE] PlaySound seen={} attempts={} modified={} volumes=[{}] pool=[{}] {} caller=[{}]",
                seen, attempts, modified, volumes(minecraft), soundManager.getDebugString(),
                modified ? "original{" + describeInstance(original) + "} result{" + describeInstance(result) + "}"
                        : describeInstance(original),
                caller);
        GoetyOminous.LOGGER.info("[PROBE] PlaySound stack: {}", stackOf(stack));
    }

    private static String callerOf(StackTraceElement[] stack) {
        int start = -1;
        for (int i = 0; i < stack.length; i++) {
            if ("net.minecraft.client.sounds.SoundManager".equals(stack[i].getClassName())) {
                start = i;
                break;
            }
        }
        if (start < 0) {
            for (int i = 0; i < stack.length; i++) {
                String name = stack[i].getClassName();
                if (!name.startsWith("java.") && !name.startsWith("jdk.")
                        && !name.startsWith("net.minecraftforge.eventbus")
                        && !name.equals(BossMusicProbeEvents.class.getName())) {
                    start = i;
                    break;
                }
            }
        }
        if (start < 0) {
            start = 0;
        }
        StringBuilder builder = new StringBuilder();
        for (int i = start; i < Math.min(stack.length, start + 6); i++) {
            if (i > start) {
                builder.append(" <- ");
            }
            builder.append(shortFrame(stack[i]));
        }
        return builder.toString();
    }

    private static String stackOf(StackTraceElement[] stack) {
        StringBuilder builder = new StringBuilder();
        int limit = Math.min(stack.length, 20);
        for (int i = 0; i < limit; i++) {
            if (i > 0) {
                builder.append(" <- ");
            }
            builder.append(shortFrame(stack[i]));
        }
        if (stack.length > limit) {
            builder.append(" <- ...");
        }
        return builder.toString();
    }

    private static String shortFrame(StackTraceElement element) {
        String clazz = element.getClassName();
        int dot = clazz.lastIndexOf('.');
        return (dot >= 0 ? clazz.substring(dot + 1) : clazz) + "." + element.getMethodName() + ":" + element.getLineNumber();
    }

    private static final class SlotTracker {
        private final String name;
        private String lastState = "none";
        private int zombieSince = -1;

        private SlotTracker(String name) {
            this.name = name;
        }

        private void reset() {
            this.lastState = "none";
            this.zombieSince = -1;
        }
    }
}
