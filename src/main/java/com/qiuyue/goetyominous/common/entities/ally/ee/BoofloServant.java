package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ai.ServantHurtByTargetGoal;
import com.Polarice3.Goety.common.entities.ai.SummonTargetGoal;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.config.MobsConfig;
import com.Polarice3.Goety.utils.EntityFinder;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.blueprint.core.util.MathUtil;
import com.teamabnormals.endergetic.api.entity.util.EntityItemStackHelper;
import com.teamabnormals.endergetic.common.entity.booflo.Booflo;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloFaceRandomGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloGiveBirthGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloHuntFruitGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloHuntPuffBugGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloNearestAttackableTargetGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloSwimGoal;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloTemptGoal;
import com.teamabnormals.endergetic.core.other.EEPlayableEndimations;
import com.teamabnormals.endergetic.core.registry.EEItems;
import com.teamabnormals.endergetic.core.registry.EEParticleTypes;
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
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.Team;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BoofloServant extends Booflo implements EndergeticServant {

    private EndergeticServantState servantState;

    public BoofloServant(EntityType<? extends BoofloServant> type, Level world) {
        super(type, world);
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
        List<WrappedGoal> goals = new ArrayList<>(this.goalSelector.getAvailableGoals());
        for (WrappedGoal wrapped : goals) {
            if (wrapped.getGoal() instanceof BoofloGiveBirthGoal) {
                this.goalSelector.removeGoal(wrapped.getGoal());
            }
        }
        this.goalSelector.addGoal(0, new EndergeticBoofloGiveBirthGoal(this));
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloTemptGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloHuntPuffBugGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloHuntFruitGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloSwimGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BoofloFaceRandomGoal.class, true);
        EndergeticServantUtil.gateGoal(this.targetSelector, this, BoofloNearestAttackableTargetGoal.class, true);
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
        super.setBoofloAttackTargetId(target != null ? target.getId() : 0);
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
    public void setBoofloAttackTargetId(int id) {
        if (id > 0) {
            Entity entity = this.level().getEntity(id);
            if (entity instanceof LivingEntity living) {
                if (EndergeticServantUtil.isFriendly(this, living)) {
                    super.setBoofloAttackTargetId(0);
                    return;
                }
                if (this.isGuardingArea() && !this.isPrioritizing() && living.distanceToSqr(this.vec3BoundPos()) > (double) Mth.square(IServant.GUARDING_RANGE)) {
                    super.setBoofloAttackTargetId(0);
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
    public void boof(float internalStrength, float offensiveStrength, boolean slam) {
        float verticalStrength = 1.0F;
        if (this.isControlledByLocalInstance() && !(this.getControllingPassenger() instanceof Player && this.isEndimationPlaying(EEPlayableEndimations.BOOFLO_INFLATE) && this.getBoostPower() > 0)) {
            this.push(-Mth.sin((float) (this.getYRot() * Math.PI / 180.0)) * (4.0F * internalStrength * (this.random.nextFloat() + 0.1F)) * 0.1F, 1.3F * verticalStrength, Mth.cos((float) (this.getYRot() * Math.PI / 180.0)) * (4.0F * internalStrength * (this.random.nextFloat() + 0.1F)) * 0.1F);
        }
        if (slam && this.level().isClientSide) {
            for (int i = 0; i < 12; ++i) {
                double offsetX = MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.25F, this.random);
                double offsetZ = MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.25F, this.random);
                double x = this.getX() + 0.5 + offsetX;
                double y = this.getY() + 0.5 + (this.random.nextFloat() * 0.05F);
                double z = this.getZ() + 0.5 + offsetZ;
                this.level().addParticle(EEParticleTypes.POISE_BUBBLE.get(), x, y, z, MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.3F, this.random) + 0.025, this.random.nextFloat() * 0.15F + 0.1F, MathUtil.makeNegativeRandomly(this.random.nextFloat() * 0.3F, this.random) + 0.025);
            }
        }
        LivingEntity rider = this.getControllingPassenger();
        LivingEntity owner = this.getTrueOwner();
        for (Entity entity2 : this.level().getEntitiesOfClass(Entity.class, this.getBoundingBox().inflate(3.5F * Math.max(offensiveStrength / 2.0F, 1.0F)), entity -> entity != this && entity != rider && (entity instanceof ItemEntity || entity instanceof LivingEntity) && !(entity instanceof Player player && player.isCreative() && player.getAbilities().flying) && !EndergeticServantUtil.isFriendly(this, entity))) {
            float resistance = this.isResistantToBoof(entity2) ? 0.15F : 1.0F;
            float amount = 0.2F * offensiveStrength * resistance;
            if (offensiveStrength > 2.0F && resistance > 0.15F) {
                DamageSource source = owner != null ? ModDamageSource.summonAttack(this, owner) : this.damageSources().mobAttack(this);
                entity2.hurt(source, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE));
                entity2.hurtMarked = false;
            }
            Vec3 result = entity2.position().subtract(this.position());
            entity2.push(result.x * amount, (this.random.nextFloat() * 0.75 + 0.25) * (offensiveStrength * 0.75F), result.z * amount);
        }
    }

    @Override
    public LivingEntity growDown() {
        if (this.isAlive()) {
            BoofloAdolescentServant adolescent = EeEntityRegistry.BOOFLO_ADOLESCENT_SERVANT.get().create(this.level());
            if (adolescent != null) {
                adolescent.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                if (this.hasCustomName()) {
                    adolescent.setCustomName(this.getCustomName());
                    adolescent.setCustomNameVisible(this.isCustomNameVisible());
                }
                if (this.isLeashed()) {
                    adolescent.setLeashedTo(this.getLeashHolder(), true);
                    this.dropLeash(true, false);
                }
                if (this.getVehicle() != null) {
                    adolescent.startRiding(this.getVehicle());
                }
                adolescent.wasBred = this.wasBred;
                adolescent.setHealth(adolescent.getMaxHealth());
                EndergeticServantUtil.copyServant(this, adolescent);
                this.level().addFreshEntity(adolescent);
                this.discard();
                return adolescent;
            }
        }
        return this;
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(EeItems.BOOFLO_SERVANT_SPAWN_EGG.get());
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == EEItems.BOLLOOM_FRUIT.get() && this.getHealth() < this.getMaxHealth()) {
            if (!this.level().isClientSide) {
                this.heal(5.0F);
                EntityItemStackHelper.consumeItemFromStack(player, itemstack);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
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
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }
}
