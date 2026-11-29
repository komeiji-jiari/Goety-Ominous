package com.qiuyue.goetyominous.common.entities.hostile.grimmonarch;

import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

final class GrimMonarchAntiHeal {
    private static final String TAG = "GoetyOminousGrimMonarchAntiHeal";
    private static final String UNTIL = "Until";
    private static final String CAP = "Cap";
    private static final int DURATION_TICKS = 400;

    private GrimMonarchAntiHeal() {
    }

    static void apply(LivingEntity target) {
        if (!MobsConfig.GrimMonarchAntiHeal.get()) {
            return;
        }
        if (target.level().isClientSide || target instanceof Player) {
            return;
        }
        if (target.getMaxHealth() <= MobsConfig.GrimMonarchAntiHealThreshold.get()) {
            return;
        }
        long now = target.level().getGameTime();
        CompoundTag state = target.getPersistentData().getCompound(TAG);
        float cap = target.getHealth();
        if (state.getLong(UNTIL) > now) {
            cap = Math.min(cap, state.getFloat(CAP));
        }
        CompoundTag next = new CompoundTag();
        next.putLong(UNTIL, now + DURATION_TICKS);
        next.putFloat(CAP, cap);
        target.getPersistentData().put(TAG, next);
    }

    static boolean active(LivingEntity entity) {
        if (!MobsConfig.GrimMonarchAntiHeal.get() || entity instanceof Player) {
            return false;
        }
        CompoundTag state = entity.getPersistentData().getCompound(TAG);
        return state.contains(CAP) && state.getLong(UNTIL) > entity.level().getGameTime();
    }

    static void tick(LivingEntity entity) {
        if (entity.level().isClientSide || entity instanceof Player) {
            return;
        }
        CompoundTag data = entity.getPersistentData();
        CompoundTag state = data.getCompound(TAG);
        if (!state.contains(CAP)) {
            return;
        }
        if (!MobsConfig.GrimMonarchAntiHeal.get()
                || state.getLong(UNTIL) <= entity.level().getGameTime()) {
            data.remove(TAG);
            return;
        }
        float cap = state.getFloat(CAP);
        if (entity.getHealth() > cap) {
            entity.setHealth(cap);
        }
    }
}
