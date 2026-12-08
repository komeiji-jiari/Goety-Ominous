package com.qiuyue.goetyominous.common.scope;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SniperFireContext {

    private static final Map<UUID, Vec3> DIRECTIONS = new HashMap<>();

    public static void put(LivingEntity entity, Vec3 direction) {
        DIRECTIONS.put(entity.getUUID(), direction);
    }

    public static Vec3 take(LivingEntity entity) {
        return DIRECTIONS.remove(entity.getUUID());
    }

    public static void clear(LivingEntity entity) {
        DIRECTIONS.remove(entity.getUUID());
    }

    private SniperFireContext() {
    }
}
