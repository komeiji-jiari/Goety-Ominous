package com.qiuyue.goetyominous.common.entities.ally.ee;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class EndergeticServantState {

    private static final Map<Class<?>, Accessors> ACCESSORS = new HashMap<>();

    private final EndergeticServant servant;

    @Nullable
    public LivingEntity priorityTarget;
    @Nullable
    public BlockPos priorityPos;
    @Nullable
    public BlockPos commandPos;
    @Nullable
    public LivingEntity commandPosEntity;
    @Nullable
    public BlockPos boundPos;
    public String boundDim = "minecraft:overworld";
    @Nullable
    public BlockPos revivePos;
    public String reviveDim = "minecraft:overworld";
    public int priorityTime;
    public int commandTick;
    public int noHealTime;
    public int killChance;
    public int revivingTime;
    public int hasSummonCheck;
    public boolean limitedLifespan;
    public int limitedLifeTicks;
    public long ticketTime;

    public EndergeticServantState(EndergeticServant servant) {
        this.servant = servant;
    }

    public static final class Accessors {
        final EntityDataAccessor<Optional<UUID>> ownerUniqueId;
        final EntityDataAccessor<Integer> ownerClientId;
        final EntityDataAccessor<Boolean> hostile;
        final EntityDataAccessor<Boolean> natural;
        final EntityDataAccessor<Boolean> upgraded;
        final EntityDataAccessor<Byte> servantFlags;

        Accessors(EntityDataAccessor<Optional<UUID>> ownerUniqueId, EntityDataAccessor<Integer> ownerClientId, EntityDataAccessor<Boolean> hostile, EntityDataAccessor<Boolean> natural, EntityDataAccessor<Boolean> upgraded, EntityDataAccessor<Byte> servantFlags) {
            this.ownerUniqueId = ownerUniqueId;
            this.ownerClientId = ownerClientId;
            this.hostile = hostile;
            this.natural = natural;
            this.upgraded = upgraded;
            this.servantFlags = servantFlags;
        }
    }

    @SuppressWarnings("unchecked")
    private static Accessors getAccessors(Class<?> clazz) {
        return ACCESSORS.computeIfAbsent(clazz, key -> new Accessors(
                SynchedEntityData.defineId((Class<? extends Entity>) key, EntityDataSerializers.OPTIONAL_UUID),
                SynchedEntityData.defineId((Class<? extends Entity>) key, EntityDataSerializers.INT),
                SynchedEntityData.defineId((Class<? extends Entity>) key, EntityDataSerializers.BOOLEAN),
                SynchedEntityData.defineId((Class<? extends Entity>) key, EntityDataSerializers.BOOLEAN),
                SynchedEntityData.defineId((Class<? extends Entity>) key, EntityDataSerializers.BOOLEAN),
                SynchedEntityData.defineId((Class<? extends Entity>) key, EntityDataSerializers.BYTE)
        ));
    }

    public static void define(Entity entity) {
        SynchedEntityData data = entity.getEntityData();
        Accessors accessors = getAccessors(entity.getClass());
        data.define(accessors.ownerUniqueId, Optional.empty());
        data.define(accessors.ownerClientId, -1);
        data.define(accessors.hostile, false);
        data.define(accessors.natural, false);
        data.define(accessors.upgraded, false);
        data.define(accessors.servantFlags, (byte) 0);
    }

    private SynchedEntityData data() {
        return ((Entity) this.servant).getEntityData();
    }

    private Accessors accessors() {
        return getAccessors(((Entity) this.servant).getClass());
    }

    @Nullable
    public UUID getOwnerId() {
        return this.data().get(this.accessors().ownerUniqueId).orElse(null);
    }

    public void setOwnerId(@Nullable UUID uuid) {
        this.data().set(this.accessors().ownerUniqueId, Optional.ofNullable(uuid));
    }

    public int getOwnerClientId() {
        return this.data().get(this.accessors().ownerClientId);
    }

    public void setOwnerClientId(int id) {
        this.data().set(this.accessors().ownerClientId, id);
    }

    public boolean isHostile() {
        return this.data().get(this.accessors().hostile);
    }

    public void setHostile(boolean hostile) {
        this.data().set(this.accessors().hostile, hostile);
    }

    public boolean isNatural() {
        return this.data().get(this.accessors().natural);
    }

    public void setNatural(boolean natural) {
        this.data().set(this.accessors().natural, natural);
    }

    public boolean isUpgraded() {
        return this.data().get(this.accessors().upgraded);
    }

    public void setUpgraded(boolean upgraded) {
        this.data().set(this.accessors().upgraded, upgraded);
    }

    public boolean isWandering() {
        return (this.data().get(this.accessors().servantFlags) & 1) != 0;
    }

    public void setWandering(boolean wandering) {
        this.setFlag(1, wandering);
    }

    public boolean isStayingFlag() {
        return (this.data().get(this.accessors().servantFlags) & 2) != 0;
    }

    public void setStaying(boolean staying) {
        this.setFlag(2, staying);
    }

    private void setFlag(int mask, boolean value) {
        Accessors accessors = this.accessors();
        int flags = this.data().get(accessors.servantFlags);
        flags = value ? (flags | mask) : (flags & ~mask);
        this.data().set(accessors.servantFlags, (byte) flags);
    }
}
