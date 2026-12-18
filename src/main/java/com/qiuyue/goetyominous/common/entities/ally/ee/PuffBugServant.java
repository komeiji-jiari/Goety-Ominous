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
import com.teamabnormals.endergetic.common.entity.puffbug.PuffBug;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugAttachToHiveGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugBoostGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugCreateItemGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugDescentGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugPollinateGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugRestOnHiveGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugTeleportToBudGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugTeleportToRestGoal;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.scores.Team;

import javax.annotation.Nullable;

public class PuffBugServant extends PuffBug implements EndergeticServant {

    private EndergeticServantState servantState;

    public PuffBugServant(EntityType<? extends PuffBugServant> type, Level worldIn) {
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
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugRestOnHiveGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugAttachToHiveGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugCreateItemGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugTeleportToRestGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugPollinateGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugDescentGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugTeleportToBudGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, FollowParentGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugBoostGoal.class, true);
        this.targetSelector.addGoal(1, new Owned.OwnerHurtByTargetGoal<>(this));
        this.targetSelector.addGoal(2, new Owned.OwnerHurtTargetGoal<>(this));
        this.targetSelector.addGoal(1, new ServantHurtByTargetGoal(this));
        this.targetSelector.addGoal(1, new SummonTargetGoal(this));
        this.goalSelector.addGoal(4, new EndergeticFollowOwnerGoal<>(this, 1.0, 10.0F, 2.0F));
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
        return new ItemStack(EeItems.PUFF_BUG_SERVANT_SPAWN_EGG.get());
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        PuffBugServant baby = EeEntityRegistry.PUFF_BUG_SERVANT.get().create(level);
        if (baby != null) {
            if (this.getOwnerId() == null && otherParent instanceof EndergeticServant other) {
                EndergeticServantUtil.copyServant(other, baby);
            } else {
                EndergeticServantUtil.copyServant(this, baby);
            }
        }
        return baby;
    }
}
