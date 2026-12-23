package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ICustomAttributes;
import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ai.ServantHurtByTargetGoal;
import com.Polarice3.Goety.common.entities.ai.SummonTargetGoal;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.config.MobsConfig;
import com.Polarice3.Goety.utils.EntityFinder;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.config.ee.EeConfig;
import com.teamabnormals.endergetic.common.entity.booflo.Booflo;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.scores.Team;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

public abstract class BoofloSummoned extends Booflo implements IServant, ICustomAttributes, OwnableEntity {

    protected static final EntityDataAccessor<Integer> OWNER_CLIENT_ID = SynchedEntityData.defineId(BoofloSummoned.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> HOSTILE = SynchedEntityData.defineId(BoofloSummoned.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> NATURAL = SynchedEntityData.defineId(BoofloSummoned.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Byte> SUMMONED_FLAGS = SynchedEntityData.defineId(BoofloSummoned.class, EntityDataSerializers.BYTE);
    protected static final EntityDataAccessor<Byte> UPGRADE_FLAGS = SynchedEntityData.defineId(BoofloSummoned.class, EntityDataSerializers.BYTE);

    @Nullable
    private LivingEntity priorityTarget;
    @Nullable
    public LivingEntity commandPosEntity;
    @Nullable
    public BlockPos commandPos;
    @Nullable
    public BlockPos priorityPos;
    @Nullable
    public BlockPos boundPos;
    public String boundDim = Level.OVERWORLD.location().toString();
    @Nullable
    public BlockPos revivePos;
    public String reviveDim = Level.OVERWORLD.location().toString();
    public int priorityTime;
    public int commandTick;
    public int noHealTime;
    public int killChance;
    public int revivingTime;
    public int hasSummonCheck;
    public boolean limitedLifespan;
    public int limitedLifeTicks;
    public long ticketTime;

    protected BoofloSummoned(EntityType<? extends BoofloSummoned> type, Level level) {
        super(type, level);
        this.checkHostility();
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.ATTACK_DAMAGE, EeConfig.BoofloServantAttackDamage.get())
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, 1.05F)
                .add(Attributes.ARMOR, EeConfig.BoofloServantArmor.get())
                .add(Attributes.FOLLOW_RANGE, 22.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6F);
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return EeConfig.BoofloServantLimit.get();
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof BoofloSummoned || entity instanceof BoofloAdolescentSummoned || entity instanceof BoofloBabySummoned;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(1, new Owned.OwnerHurtByTargetGoal<>(this));
        this.targetSelector.addGoal(2, new Owned.OwnerHurtTargetGoal<>(this));
        this.targetSelector.addGoal(1, new ServantHurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new SummonTargetGoal(this));
        this.goalSelector.addGoal(4, new EndergeticBoofloFollowGoal(this, 1.0, 10.0F, 2.0F));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(OWNER_CLIENT_ID, -1);
        this.entityData.define(HOSTILE, false);
        this.entityData.define(NATURAL, false);
        this.entityData.define(SUMMONED_FLAGS, (byte) 0);
        this.entityData.define(UPGRADE_FLAGS, (byte) 0);
    }

    @Override
    public void tick() {
        super.tick();
        this.ownedTick();
        this.servantTick();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        this.saveOwnedData(compound);
        this.saveServantData(compound);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.readOwnedData(compound);
        this.readServantData(compound);
        this.setConfigurableAttributes();
    }

    @Override
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor worldIn, DifficultyInstance difficultyIn, MobSpawnType reason, @Nullable SpawnGroupData spawnDataIn, @Nullable CompoundTag dataTag) {
        SpawnGroupData spawnGroupData = super.finalizeSpawn(worldIn, difficultyIn, reason, spawnDataIn, dataTag);
        if (dataTag != null) {
            this.readOwnedData(dataTag);
            this.readServantData(dataTag);
        }
        if (this.getTrueOwner() != null) {
            this.spawnUpgraded();
        }
        this.checkHostility();
        if (reason != MobSpawnType.MOB_SUMMONED && this.getTrueOwner() == null) {
            this.setNatural(true);
        } else if (this.isNatural()) {
            this.setNatural(false);
        }
        if (this.getTrueOwner() instanceof Player) {
            this.setPersistenceRequired();
        }
        if (dataTag == null || (!dataTag.contains("wandering") && !dataTag.contains("staying"))) {
            if (this.getTrueOwner() != null) {
                this.setFollowing();
            } else {
                this.setWandering(true);
            }
        }
        return spawnGroupData;
    }

    @Override
    public void checkDespawn() {
        if (this.isHostile()) {
            super.checkDespawn();
        }
    }

    @Override
    public boolean isAlliedTo(Entity entityIn) {
        return super.isAlliedTo(entityIn) || EndergeticServantUtil.isFriendly(this, entityIn);
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (target != null && EndergeticServantUtil.isFriendly(this, target)) {
            target = null;
        }
        if (this.isGuardingArea() && !this.isPrioritizing()) {
            if (target != null) {
                if (target.distanceToSqr(this.vec3BoundPos()) <= (double) Mth.square(IServant.GUARDING_RANGE)) {
                    this.overrideSetTarget(target);
                }
            } else {
                this.overrideSetTarget(null);
            }
        } else {
            this.overrideSetTarget(target);
        }
    }

    @Override
    public void overrideSetTarget(@Nullable LivingEntity target) {
        if (target != null && EndergeticServantUtil.isFriendly(this, target)) {
            target = null;
        }
        super.setTarget(target);
        super.setBoofloAttackTargetId(target != null ? target.getId() : 0);
    }

    @Override
    public void setBoofloAttackTargetId(int id) {
        if (id > 0) {
            Entity entity = this.level().getEntity(id);
            if (entity instanceof LivingEntity living) {
                if (EndergeticServantUtil.isFriendly(this, living)) {
                    return;
                }
                if (this.isGuardingArea() && !this.isPrioritizing() && living.distanceToSqr(this.vec3BoundPos()) > (double) Mth.square(IServant.GUARDING_RANGE)) {
                    return;
                }
            }
        }
        super.setBoofloAttackTargetId(id);
        if (id <= 0) {
            if (this.getTarget() != null) {
                super.setTarget(null);
            }
        } else {
            Entity entity = this.level().getEntity(id);
            if (entity instanceof LivingEntity living && this.getTarget() != living) {
                super.setTarget(living);
            }
        }
    }

    @Override
    public boolean requiresCustomPersistence() {
        return super.requiresCustomPersistence() || this.getTrueOwner() != null;
    }

    @Override
    public boolean isPersistenceRequired() {
        return super.isPersistenceRequired() || this.getTrueOwner() != null;
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return this.isHostile();
    }

    @Override
    public boolean isInvisibleTo(Player player) {
        if (player == this.getMasterOwner()) {
            return false;
        }
        return super.isInvisibleTo(player);
    }

    @Override
    @Nullable
    public Team getTeam() {
        LivingEntity livingentity = this.getTrueOwner();
        if (livingentity != null && livingentity != this && !EndergeticServantUtil.areOwnedByEachOther(this, livingentity) && livingentity.getTeam() != null) {
            return livingentity.getTeam();
        }
        return super.getTeam();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (EndergeticServantUtil.isMasterImmune(this, source)) {
            return false;
        }
        boolean flag = super.hurt(source, amount);
        if (flag) {
            this.setNoHealTime(MathHelper.secondsToTicks(MobsConfig.ServantHealHalt.get()));
        }
        return flag;
    }

    @Override
    public void die(DamageSource cause) {
        EndergeticServantUtil.sendDeathMessage(this, this);
        super.die(cause);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        if (this.getTrueOwner() != null) {
            return effect.getEffect() != GoetyEffects.GOLD_TOUCHED.get() && super.canBeAffected(effect);
        }
        return super.canBeAffected(effect);
    }

    @Override
    public void push(Entity entity) {
        if (!this.level().isClientSide && !this.isStaying()) {
            super.push(entity);
        }
    }

    @Override
    protected void doPush(Entity entity) {
        if (!this.level().isClientSide && !this.isStaying()) {
            super.doPush(entity);
        }
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        if (!this.isStaying()) {
            return super.canCollideWith(entity);
        }
        return false;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        if (this.getTrueOwner() != null) {
            return false;
        }
        return super.removeWhenFarAway(distanceToClosestPlayer);
    }

    @Override
    @Nullable
    public LivingEntity getTrueOwner() {
        UUID uuid = this.getOwnerId();
        if (uuid == null) {
            return null;
        }
        if (!this.level().isClientSide) {
            return EntityFinder.getLivingEntityByUuiD(this.level(), uuid);
        }
        LivingEntity owner = this.getOwner();
        if (owner != null) {
            return owner;
        }
        int id = this.getOwnerClientId();
        if (id <= -1) {
            return null;
        }
        Entity entity = this.level().getEntity(id);
        return entity instanceof LivingEntity living && living != this ? living : null;
    }

    @Override
    @Nullable
    public UUID getOwnerUUID() {
        return this.getOwnerId();
    }

    @Override
    public void setOwnerId(@Nullable UUID ownerId) {
        super.setOwnerId(ownerId);
        this.setTamed(ownerId != null);
    }

    @Override
    public void setTamedBy(Player player) {
        super.setTamedBy(player);
        this.setOwnerClientId(player.getId());
        this.setFollowing();
    }

    @Override
    public void setTrueOwner(@Nullable LivingEntity owner) {
        if (owner != null) {
            this.setOwnerId(owner.getUUID());
            this.setOwnerClientId(owner.getId());
            this.setHostile(false);
            this.setNatural(false);
        } else {
            this.setOwnerId(null);
            this.setOwnerClientId(-1);
        }
    }

    @Override
    public int getOwnerClientId() {
        return this.entityData.get(OWNER_CLIENT_ID);
    }

    @Override
    public void setOwnerClientId(int id) {
        this.entityData.set(OWNER_CLIENT_ID, id);
    }

    @Override
    public boolean isHostile() {
        return this.entityData.get(HOSTILE);
    }

    @Override
    public void setHostile(boolean hostile) {
        this.entityData.set(HOSTILE, hostile);
    }

    @Override
    public boolean isNatural() {
        return this.entityData.get(NATURAL);
    }

    @Override
    public void setNatural(boolean natural) {
        this.entityData.set(NATURAL, natural);
    }

    private boolean getFlag(int mask) {
        return (this.entityData.get(SUMMONED_FLAGS) & mask) != 0;
    }

    private void setFlags(int mask, boolean value) {
        int flags = this.entityData.get(SUMMONED_FLAGS);
        flags = value ? (flags | mask) : (flags & ~mask);
        this.entityData.set(SUMMONED_FLAGS, (byte) flags);
    }

    @Override
    public boolean isWandering() {
        return this.getFlag(1);
    }

    @Override
    public void setWandering(boolean wandering) {
        this.setFlags(1, wandering);
    }

    @Override
    public boolean isStaying() {
        return this.getFlag(2) && !this.isCommanded() && this.getControllingPassenger() == null;
    }

    @Override
    public void setStaying(boolean staying) {
        this.setFlags(2, staying);
    }

    @Override
    public boolean isUpgraded() {
        return (this.entityData.get(UPGRADE_FLAGS) & 4) != 0;
    }

    @Override
    public void setUpgraded(boolean upgraded) {
        byte flags = this.entityData.get(UPGRADE_FLAGS);
        if (upgraded) {
            this.entityData.set(UPGRADE_FLAGS, (byte) (flags | 4));
        } else {
            this.entityData.set(UPGRADE_FLAGS, (byte) (flags & ~4));
        }
    }

    @Override
    public void setHasLifespan(boolean lifespan) {
        this.limitedLifespan = lifespan;
    }

    @Override
    public boolean hasLifespan() {
        return this.limitedLifespan;
    }

    @Override
    public void setLifespan(int lifespan) {
        this.limitedLifeTicks = lifespan;
    }

    @Override
    public int getLifespan() {
        return this.limitedLifeTicks;
    }

    @Override
    @Nullable
    public LivingEntity getPriorityTarget() {
        return this.priorityTarget;
    }

    @Override
    public void setPriorityTarget(@Nullable LivingEntity target) {
        this.overrideSetTarget(target);
        this.priorityTarget = target;
        if (target != null) {
            this.setPriorityTime(100);
            this.setPriorityPos(target.blockPosition());
        }
    }

    @Override
    public int getPriorityTime() {
        return this.priorityTime;
    }

    @Override
    public void setPriorityTime(int time) {
        this.priorityTime = time;
    }

    @Override
    @Nullable
    public BlockPos getPriorityPos() {
        return this.priorityPos;
    }

    @Override
    public void setPriorityPos(BlockPos blockPos) {
        this.priorityPos = blockPos;
    }

    @Override
    public boolean isCommanded() {
        return this.commandPos != null;
    }

    @Override
    public void setCommandPos(BlockPos blockPos, boolean removeEntity) {
        if (removeEntity) {
            this.commandPosEntity = null;
        }
        this.commandPos = blockPos;
        this.setCommandTick(MathHelper.secondsToTicks(10));
    }

    @Override
    @Nullable
    public BlockPos getCommandPos() {
        return this.commandPos;
    }

    @Override
    public void setCommandPosEntity(@Nullable LivingEntity living) {
        this.commandPosEntity = living;
        if (living != null) {
            this.setCommandPos(living.blockPosition(), false);
        }
    }

    @Override
    @Nullable
    public LivingEntity getCommandPosEntity() {
        return this.commandPosEntity;
    }

    @Override
    public int getCommandTick() {
        return this.commandTick;
    }

    @Override
    public void setCommandTick(int time) {
        this.commandTick = time;
    }

    @Override
    @Nullable
    public BlockPos getBoundPos() {
        return this.boundPos;
    }

    @Override
    public void setBoundPos(BlockPos blockPos) {
        this.boundPos = blockPos;
        this.setBoundDim(this.level().dimension());
    }

    @Override
    public String getBoundDim() {
        return this.boundDim;
    }

    @Override
    public void setBoundDim(String string) {
        this.boundDim = string;
    }

    @Override
    public int getNoHealTime() {
        return this.noHealTime;
    }

    @Override
    public void setNoHealTime(int time) {
        this.noHealTime = time;
    }

    @Override
    public int getKillChance() {
        return this.killChance;
    }

    @Override
    public void setKillChance(int time) {
        this.killChance = time;
    }

    @Override
    public void tryKill(Player player) {
        this.hurt(ModDamageSource.getDamageSource(this.level(), ModDamageSource.DISMISSED), Float.MAX_VALUE);
    }

    @Override
    public boolean canUpdateMove() {
        return true;
    }

    @Override
    public long getTicketTime() {
        return this.ticketTime;
    }

    @Override
    public void setTicketTime(long ticketTime) {
        this.ticketTime = ticketTime;
    }

    @Override
    public long decreaseTicketTime() {
        return --this.ticketTime;
    }

    @Override
    public int getHasSummonCheck() {
        return this.hasSummonCheck;
    }

    @Override
    public void setHasSummonCheck(int count) {
        this.hasSummonCheck = count;
    }

    @Override
    public int getRevivingTime() {
        return this.revivingTime;
    }

    @Override
    public void setRevivingTime(int tick) {
        this.revivingTime = tick;
    }

    @Override
    @Nullable
    public BlockPos getRevivePos() {
        return this.revivePos;
    }

    @Override
    public void setRevivePos(BlockPos blockPos) {
        this.revivePos = blockPos;
        this.setReviveDim(this.level().dimension());
    }

    @Override
    public String getReviveDim() {
        return this.reviveDim;
    }

    @Override
    public void setReviveDim(String string) {
        this.reviveDim = string;
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), EeConfig.BoofloServantAttackDamage.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), EeConfig.BoofloServantArmor.get());
    }
}
