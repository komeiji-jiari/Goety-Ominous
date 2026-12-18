package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ai.ServantHurtByTargetGoal;
import com.Polarice3.Goety.common.entities.ai.SummonTargetGoal;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.config.MobsConfig;
import com.Polarice3.Goety.utils.MathHelper;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.endergetic.api.entity.util.EntityItemStackHelper;
import com.teamabnormals.endergetic.common.entity.booflo.BoofloAdolescent;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloNearestAttackableTargetGoal;
import com.teamabnormals.endergetic.core.registry.EEItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.scores.Team;

import javax.annotation.Nullable;

public class BoofloAdolescentServant extends BoofloAdolescent implements EndergeticServant {

    private EndergeticServantState servantState;

    public BoofloAdolescentServant(EntityType<? extends BoofloAdolescentServant> type, Level worldIn) {
        super(type, worldIn);
        this.checkHostility();
    }

    @Override
    public EndergeticServantState getServantState() {
        if (this.servantState == null) {
            this.servantState = new EndergeticServantState(this);
        }
        return this.servantState;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        EndergeticServantState.define(this);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        EndergeticServantUtil.gateGoal(this.goalSelector, this, RandomStrollGoal.class, true);
        EndergeticServantUtil.gateGoal(this.targetSelector, this, BoofloNearestAttackableTargetGoal.class, true);
        this.targetSelector.addGoal(1, new Owned.OwnerHurtByTargetGoal<>(this));
        this.targetSelector.addGoal(2, new Owned.OwnerHurtTargetGoal<>(this));
        this.targetSelector.addGoal(1, new ServantHurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new SummonTargetGoal(this));
        this.goalSelector.addGoal(5, new EndergeticFollowOwnerGoal<>(this, 1.1, 10.0F, 2.0F));
    }

    @Override
    public void tick() {
        super.tick();
        this.ownedTick();
        this.servantTick();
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
        super.setBoofloAttackTarget(target);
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
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(EeItems.BOOFLO_SERVANT_SPAWN_EGG.get());
    }

    @Override
    @Nullable
    public Entity getBoofloAttackTarget() {
        Entity target = super.getBoofloAttackTarget();
        if (target != null && EndergeticServantUtil.isFriendly(this, target)) {
            super.setBoofloAttackTarget(null);
            return null;
        }
        return target;
    }

    @Override
    public void setBoofloAttackTarget(@Nullable Entity entity) {
        if (entity != null) {
            if (EndergeticServantUtil.isFriendly(this, entity)) {
                entity = null;
            } else if (entity instanceof LivingEntity living && this.isGuardingArea() && !this.isPrioritizing() && living.distanceToSqr(this.vec3BoundPos()) > (double) Mth.square(IServant.GUARDING_RANGE)) {
                entity = null;
            }
        }
        super.setBoofloAttackTarget(entity);
        if (entity instanceof LivingEntity living) {
            if (this.getTarget() != living) {
                super.setTarget(living);
            }
        } else if (entity == null && this.getTarget() != null) {
            super.setTarget(null);
        }
    }

    @Override
    public LivingEntity growUp() {
        if (this.isAlive()) {
            this.spawnAtLocation(EEItems.BOOFLO_HIDE.get(), 1);
            BoofloServant booflo = EeEntityRegistry.BOOFLO_SERVANT.get().create(this.level());
            if (booflo != null) {
                booflo.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                if (this.hasCustomName()) {
                    booflo.setCustomName(this.getCustomName());
                    booflo.setCustomNameVisible(this.isCustomNameVisible());
                }
                if (this.isLeashed()) {
                    booflo.setLeashedTo(this.getLeashHolder(), true);
                    this.dropLeash(true, false);
                }
                if (this.getVehicle() != null) {
                    booflo.startRiding(this.getVehicle());
                }
                booflo.wasBred = this.wasBred;
                booflo.setHealth(booflo.getMaxHealth());
                EndergeticServantUtil.copyServant(this, booflo);
                this.level().addFreshEntity(booflo);
                this.discard();
                return booflo;
            }
        }
        return this;
    }

    @Override
    public LivingEntity growDown() {
        if (this.isAlive()) {
            BoofloBabyServant boofloBaby = EeEntityRegistry.BOOFLO_BABY_SERVANT.get().create(this.level());
            if (boofloBaby != null) {
                boofloBaby.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                if (this.hasCustomName()) {
                    boofloBaby.setCustomName(this.getCustomName());
                    boofloBaby.setCustomNameVisible(this.isCustomNameVisible());
                }
                if (this.isLeashed()) {
                    boofloBaby.setLeashedTo(this.getLeashHolder(), true);
                    this.dropLeash(true, false);
                }
                if (this.getVehicle() != null) {
                    boofloBaby.startRiding(this.getVehicle());
                }
                boofloBaby.wasBred = this.wasBred;
                boofloBaby.setHealth(boofloBaby.getMaxHealth());
                EndergeticServantUtil.copyServant(this, boofloBaby);
                this.level().addFreshEntity(boofloBaby);
                this.discard();
                return boofloBaby;
            }
        }
        return this;
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (EndergeticServantUtil.isBoofloSpawnEgg(itemstack)) {
            if (!this.level().isClientSide) {
                BoofloBabyServant baby = EeEntityRegistry.BOOFLO_BABY_SERVANT.get().create(this.level());
                if (baby != null) {
                    baby.setGrowingAge(-24000);
                    baby.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
                    EndergeticServantUtil.copyServant(this, baby);
                    this.level().addFreshEntity(baby);
                    if (itemstack.hasCustomHoverName()) {
                        baby.setCustomName(itemstack.getHoverName());
                    }
                }
                EntityItemStackHelper.consumeItemFromStack(player, itemstack);
            }
            return InteractionResult.PASS;
        }
        return super.mobInteract(player, hand);
    }
}
