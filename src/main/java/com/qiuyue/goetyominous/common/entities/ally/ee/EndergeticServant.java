package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.utils.EntityFinder;
import com.Polarice3.Goety.utils.ModDamageSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;
import java.util.UUID;

public interface EndergeticServant extends IServant {

    EndergeticServantState getServantState();

    @Override
    @Nullable
    default LivingEntity getTrueOwner() {
        Entity self = (Entity) this;
        if (!self.level().isClientSide) {
            UUID uuid = this.getOwnerId();
            return uuid == null ? null : EntityFinder.getLivingEntityByUuiD(self.level(), uuid);
        }
        int id = this.getOwnerClientId();
        if (id <= -1) {
            return null;
        }
        Entity entity = self.level().getEntity(id);
        return entity instanceof LivingEntity living && living != this ? living : null;
    }

    @Override
    @Nullable
    default UUID getOwnerId() {
        return this.getServantState().getOwnerId();
    }

    @Override
    default void setOwnerId(@Nullable UUID id) {
        this.getServantState().setOwnerId(id);
    }

    @Override
    default int getOwnerClientId() {
        return this.getServantState().getOwnerClientId();
    }

    @Override
    default void setOwnerClientId(int id) {
        this.getServantState().setOwnerClientId(id);
    }

    @Override
    default void setHostile(boolean hostile) {
        this.getServantState().setHostile(hostile);
    }

    @Override
    default boolean isHostile() {
        return this.getServantState().isHostile();
    }

    @Override
    default void setNatural(boolean natural) {
        this.getServantState().setNatural(natural);
    }

    @Override
    default boolean isNatural() {
        return this.getServantState().isNatural();
    }

    @Override
    default void setHasLifespan(boolean lifespan) {
        this.getServantState().limitedLifespan = lifespan;
    }

    @Override
    default boolean hasLifespan() {
        return this.getServantState().limitedLifespan;
    }

    @Override
    default void setLifespan(int lifespan) {
        this.getServantState().limitedLifeTicks = lifespan;
    }

    @Override
    default int getLifespan() {
        return this.getServantState().limitedLifeTicks;
    }

    @Override
    default boolean isWandering() {
        return this.getServantState().isWandering();
    }

    @Override
    default void setWandering(boolean wandering) {
        this.getServantState().setWandering(wandering);
    }

    @Override
    default boolean isStaying() {
        return this.getServantState().isStayingFlag() && !this.isCommanded() && ((Entity) this).getControllingPassenger() == null;
    }

    @Override
    default void setStaying(boolean staying) {
        this.getServantState().setStaying(staying);
    }

    @Override
    default boolean canUpdateMove() {
        return true;
    }

    @Override
    default boolean isCommanded() {
        return this.getServantState().commandPos != null;
    }

    @Override
    default void setCommandPos(BlockPos blockPos, boolean removeEntity) {
        if (removeEntity) {
            this.getServantState().commandPosEntity = null;
        }
        this.getServantState().commandPos = blockPos;
        this.setCommandTick(com.Polarice3.Goety.utils.MathHelper.secondsToTicks(10));
    }

    @Override
    @Nullable
    default BlockPos getCommandPos() {
        return this.getServantState().commandPos;
    }

    @Override
    default void setCommandPosEntity(@Nullable LivingEntity living) {
        this.getServantState().commandPosEntity = living;
        if (living != null) {
            this.setCommandPos(living.blockPosition(), false);
        }
    }

    @Override
    @Nullable
    default LivingEntity getCommandPosEntity() {
        return this.getServantState().commandPosEntity;
    }

    @Override
    default int getCommandTick() {
        return this.getServantState().commandTick;
    }

    @Override
    default void setCommandTick(int time) {
        this.getServantState().commandTick = time;
    }

    @Override
    @Nullable
    default BlockPos getBoundPos() {
        return this.getServantState().boundPos;
    }

    @Override
    default void setBoundPos(BlockPos blockPos) {
        this.getServantState().boundPos = blockPos;
        this.setBoundDim(((Entity) this).level().dimension());
    }

    @Override
    default String getBoundDim() {
        return this.getServantState().boundDim;
    }

    @Override
    default void setBoundDim(String string) {
        this.getServantState().boundDim = string;
    }

    @Override
    @Nullable
    default LivingEntity getPriorityTarget() {
        return this.getServantState().priorityTarget;
    }

    @Override
    default void setPriorityTarget(@Nullable LivingEntity priorityTarget) {
        this.overrideSetTarget(priorityTarget);
        this.getServantState().priorityTarget = priorityTarget;
        if (priorityTarget != null) {
            this.setPriorityTime(100);
            this.setPriorityPos(priorityTarget.blockPosition());
        }
    }

    @Override
    default int getPriorityTime() {
        return this.getServantState().priorityTime;
    }

    @Override
    default void setPriorityTime(int time) {
        this.getServantState().priorityTime = time;
    }

    @Override
    @Nullable
    default BlockPos getPriorityPos() {
        return this.getServantState().priorityPos;
    }

    @Override
    default void setPriorityPos(BlockPos blockPos) {
        this.getServantState().priorityPos = blockPos;
    }

    @Override
    default int getNoHealTime() {
        return this.getServantState().noHealTime;
    }

    @Override
    default void setNoHealTime(int time) {
        this.getServantState().noHealTime = time;
    }

    @Override
    default int getKillChance() {
        return this.getServantState().killChance;
    }

    @Override
    default void setKillChance(int time) {
        this.getServantState().killChance = time;
    }

    @Override
    default boolean isUpgraded() {
        return this.getServantState().isUpgraded();
    }

    @Override
    default void setUpgraded(boolean upgraded) {
        this.getServantState().setUpgraded(upgraded);
    }

    @Override
    default void tryKill(Player player) {
        ((Entity) this).hurt(ModDamageSource.getDamageSource(((Entity) this).level(), ModDamageSource.DISMISSED), Float.MAX_VALUE);
    }

    @Override
    default int getHasSummonCheck() {
        return this.getServantState().hasSummonCheck;
    }

    @Override
    default void setHasSummonCheck(int count) {
        this.getServantState().hasSummonCheck = count;
    }

    @Override
    default int getRevivingTime() {
        return this.getServantState().revivingTime;
    }

    @Override
    default void setRevivingTime(int tick) {
        this.getServantState().revivingTime = tick;
    }

    @Override
    @Nullable
    default BlockPos getRevivePos() {
        return this.getServantState().revivePos;
    }

    @Override
    default void setRevivePos(BlockPos blockPos) {
        this.getServantState().revivePos = blockPos;
        this.setReviveDim(((Entity) this).level().dimension());
    }

    @Override
    default String getReviveDim() {
        return this.getServantState().reviveDim;
    }

    @Override
    default void setReviveDim(String string) {
        this.getServantState().reviveDim = string;
    }

    @Override
    default long getTicketTime() {
        return this.getServantState().ticketTime;
    }

    @Override
    default void setTicketTime(long ticketTime) {
        this.getServantState().ticketTime = ticketTime;
    }

    @Override
    default long decreaseTicketTime() {
        return --this.getServantState().ticketTime;
    }
}
