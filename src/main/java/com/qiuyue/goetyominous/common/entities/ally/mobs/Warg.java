package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ally.BlackWolf;
import com.Polarice3.Goety.common.entities.ally.undead.skeleton.AbstractSkeletonServant;
import com.Polarice3.Goety.common.entities.ally.undead.skeleton.SkeletonWolf;
import com.Polarice3.Goety.common.entities.neutral.DrownedNecromancer;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.CuriosFinder;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.common.blocks.entities.WolfTotemBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.WolfTotemHooks;
import com.qiuyue.goetyominous.common.entities.ai.CenteredGroundNavigation;
import com.qiuyue.goetyominous.common.init.ModSounds;
import com.qiuyue.goetyominous.common.items.CursedMetalWolfArmorItem;
import com.qiuyue.goetyominous.common.items.CursedWargArmorItem;
import com.qiuyue.goetyominous.common.items.DarkWargArmorItem;
import com.goety_soul_witch.common.item.CroneRobeItem;
import com.qiuyue.goetyominous.common.world.WargTotemData;
import com.qiuyue.goetyominous.config.AttributesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.UUID;

public class Warg extends BlackWolf implements PlayerRideableJumping {
    public static final int ATTACK_NONE = 0;
    public static final int ATTACK_BITE = 1;
    public static final int ATTACK_SPIN = 2;
    public static final int ATTACK_SLASH = 3;
    private static final float HOWL_SECONDS = 3.25F;
    private static final float HOWL_BUFF_DELAY_SECONDS = 0.25F;
    private static final float HOWL_BUFF_SECONDS = 5.0F;
    private static final int HOWL_COOLDOWN = 100;
    private static final int LEAP_COOLDOWN_TICKS = 20;
    private static final double HOWL_RADIUS = 16.0D;
    private static final int AIRBORNE_ANIMATION_TICKS = 4;
    private static final int JUMP_START_TICKS = 8;
    private static final int JUMP_LAND_TICKS = 5;
    private static final double JUMP_RISE_PER_TICK = 0.05D;
    private static final float RUN_START_SPEED = 0.22F;
    private static final float RUN_STOP_SPEED = 0.18F;
    private static final float WALK_ANIMATION_SPEED = 0.15F;
    private static final float RUN_ANIMATION_SPEED = 0.4F;
    protected static final float POSE_BLEND_STEP = 0.25F;
    private static final int POSE_GROUNDED = 0;
    private static final int POSE_JUMP_START = 1;
    private static final int POSE_JUMP_LOOP = 2;
    private static final int POSE_JUMP_LAND = 3;
    private static final int POSE_BITE = 4;
    private static final int POSE_SPIN = 5;
    private static final int POSE_SLASH = 6;
    private static final int POSE_COUNT = 7;
    private static final EntityDataAccessor<Boolean> HOWLING =
            SynchedEntityData.defineId(Warg.class, EntityDataSerializers.BOOLEAN);
    private int howlingCool;
    private int nextLeapTick;
    private boolean pouncePending;
    private boolean pounceAirborne;
    private int pounceExpireTick;
    private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(Warg.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(Warg.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ATTACK_TYPE = SynchedEntityData.defineId(Warg.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ATTACK_TICKS = SynchedEntityData.defineId(Warg.class, EntityDataSerializers.INT);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState runAnimationState = new AnimationState();
    public final AnimationState groundedAnimationState = new AnimationState();
    public final AnimationState jumpStartAnimationState = new AnimationState();
    public final AnimationState jumpLoopAnimationState = new AnimationState();
    public final AnimationState jumpLandAnimationState = new AnimationState();
    public final AnimationState biteAnimationState = new AnimationState();
    public final AnimationState spinAnimationState = new AnimationState();
    public final AnimationState slashAnimationState = new AnimationState();
    @Nullable
    private LivingEntity queuedTarget;
    private float lockedAttackYaw;
    private int swordAttackCooldown;
    private float playerJumpPendingScale;
    private float riderJumpOffset;
    private int airborneTicks;
    private int airborneCountedTick = -1;
    private int airAnimationTicks;
    private int landAnimationTicks;
    private boolean leapAnimation;
    private boolean runningAnimation;
    private float animationMoveSpeed;
    private final float[] poseWeights = new float[POSE_COUNT];
    private final float[] poseWeightsOld = new float[POSE_COUNT];
    private float locomotionWeight;
    private float locomotionWeightOld;
    private float moveWeight;
    private float moveWeightOld;
    private float gallopWeight;
    private float gallopWeightOld;
    private boolean registryChecked;

    public Warg(EntityType<? extends Owned> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(goal -> goal instanceof RandomLookAroundGoal);
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this) {
            @Override
            public boolean canUse() {
                return super.canUse() && Warg.this.getRandom().nextInt(4) == 0;
            }
        });
        this.goalSelector.addGoal(3, new WargSwordAttackGoal());
        this.goalSelector.addGoal(2, new SkeletalHowlGoal());
        this.goalSelector.removeAllGoals(goal -> goal instanceof LeapAtTargetGoal);
        float leap = this.getLeapPower();
        if (leap > 0.0F) {
            this.goalSelector.addGoal(4, new LeapAtTargetGoal(this, leap) {
                @Override
                public boolean canUse() {
                    return super.canUse() && Warg.this.tickCount >= Warg.this.nextLeapTick
                            && !Warg.this.isStaying();
                }

                @Override
                public boolean canContinueToUse() {
                    return super.canContinueToUse() && !Warg.this.isStaying();
                }

                @Override
                public void start() {
                    super.start();
                    LivingEntity target = Warg.this.getTarget();
                    if (target != null) {
                        Warg.this.faceTargetInstant(target);
                    }
                    Warg.this.nextLeapTick = Warg.this.tickCount + LEAP_COOLDOWN_TICKS;
                    Warg.this.pouncePending = true;
                    Warg.this.pounceAirborne = false;
                    Warg.this.pounceExpireTick = Warg.this.tickCount + 40;
                }
            });
        }
    }

    protected float getLeapPower() {
        return 0.27F;
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.2D)
                .add(Attributes.MAX_HEALTH, AttributesConfig.WargHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.WargArmor.get())
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.WargDamage.get());
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.WargHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.WargArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.WargDamage.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SADDLED, false);
        this.entityData.define(VARIANT, Variant.BLACK.ordinal());
        this.entityData.define(ATTACK_TYPE, ATTACK_NONE);
        this.entityData.define(ATTACK_TICKS, 0);
        this.entityData.define(HOWLING, false);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        if (this.getVariant() == Variant.SKELETAL) {
            if (this.isAggressive()) {
                return com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_GROWL.get();
            } else if (this.random.nextInt(3) != 0) {
                return com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_AMBIENT.get();
            } else {
                return this.getTrueOwner() != null && this.getHealth() < this.getMaxHealth() / 2.0F
                        ? com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_WHINE.get()
                        : com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_PANT.get();
            }
        }
        return super.getAmbientSound();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return this.getVariant() == Variant.SKELETAL
                ? com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_HURT.get()
                : super.getHurtSound(source);
    }

    @Override
    protected SoundEvent getDeathSound() {
        return this.getVariant() == Variant.SKELETAL
                ? com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_DEATH.get()
                : super.getDeathSound();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        if (this.getVariant() == Variant.SKELETAL) {
            this.playSound(com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_STEP.get(), 0.15F, 1.0F);
        } else {
            super.playStepSound(pos, state);
        }
    }

    @Override
    protected float getSoundVolume() {
        return this.getVariant() == Variant.SKELETAL ? 0.4F : super.getSoundVolume();
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        boolean result = super.causeFallDamage(distance, multiplier, source);
        if (!this.level().isClientSide) {
            for (Entity passenger : this.getPassengers()) {
                passenger.resetFallDistance();
            }
        }
        return result;
    }

    @Override
    public float getStepHeight() {
        return 2.0F;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new CenteredGroundNavigation(this, level);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Saddled", this.isSaddled());
        tag.putInt("WargVariant", this.getVariant().ordinal());
        tag.putBoolean("Howling", this.isHowling());
        tag.putInt("HowlingCool", this.howlingCool);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setSaddled(tag.getBoolean("Saddled"));
        this.setVariant(Variant.byId(tag.getInt("WargVariant")));
        this.setIsHowling(tag.getBoolean("Howling"));
        this.howlingCool = tag.getInt("HowlingCool");
    }

    public boolean isHowling() {
        return this.entityData.get(HOWLING);
    }

    public void setIsHowling(boolean howling) {
        this.entityData.set(HOWLING, howling);
    }

    @Override
    public boolean isInvisible() {
        return !this.isVehicle() && super.isInvisible();
    }

    @Override
    public void tick() {
        super.tick();
        this.riderJumpOffset = Mth.approach(this.riderJumpOffset, this.onGround() ? 0.0F : 0.25F, 0.05F);
        if (this.howlingCool > 0) {
            --this.howlingCool;
        }
        if (!this.level().isClientSide) {
            this.registerPersistentAssignment();
            this.tickSwordAttack();
            this.tickPounceAttack();
            for (Entity passenger : this.getPassengers()) {
                passenger.fallDistance = 0.0F;
            }
        } else {
            this.updateAnimationStates();
        }
    }

    @Override
    public void curseTarget(Entity entity) {
        if (this.getVariant() == Variant.COLD && entity instanceof LivingEntity livingEntity) {
            int amplifier = 0;
            MobEffect effect = MobEffects.MOVEMENT_SLOWDOWN;
            if (CuriosFinder.hasFrostRobes(this.getMasterOwner())) {
                if (!entity.getType().is(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES)) {
                    effect = GoetyEffects.FREEZING.get();
                } else {
                    amplifier = 1;
                }
            }
            livingEntity.addEffect(new MobEffectInstance(effect, MathHelper.secondsToTicks(5), amplifier));
        } else if (this.getVariant() == Variant.MODERATE && entity instanceof LivingEntity livingEntity) {
            int amplifier = CuriosFinder.hasStormRobes(this.getMasterOwner()) ? 1 : 0;
            livingEntity.addEffect(new MobEffectInstance(GoetyEffects.SPASMS.get(), MathHelper.secondsToTicks(5), amplifier));
        } else if (this.getVariant() == Variant.SWAMP && entity instanceof LivingEntity livingEntity) {
            MobEffect poison = this.ownerHasCroneRobe() ? GoetyEffects.ACID_VENOM.get() : MobEffects.POISON;
            livingEntity.addEffect(new MobEffectInstance(poison, MathHelper.secondsToTicks(4), 0), this);
        } else if (this.getVariant() != Variant.WARM) {
            super.curseTarget(entity);
        }
    }

    private boolean ownerHasCroneRobe() {
        LivingEntity owner = this.getMasterOwner();
        return owner != null
                && CuriosFinder.hasCurio(owner, stack -> stack.getItem() instanceof CroneRobeItem);
    }

    @Override
    protected float getDamageAfterMagicAbsorb(DamageSource source, float amount) {
        amount = super.getDamageAfterMagicAbsorb(source, amount);
        if (this.getVariant() == Variant.MODERATE
                && (ModDamageSource.shockAttacks(source) || source.is(DamageTypeTags.IS_LIGHTNING))) {
            amount *= 0.5F;
        }
        if (this.getVariant() == Variant.SWAMP && source.is(DamageTypeTags.WITCH_RESISTANT_TO)) {
            amount *= 0.75F;
        }
        return amount;
    }

    @Override
    public boolean canFreeze() {
        return this.getVariant() != Variant.COLD && super.canFreeze();
    }

    public boolean canBeAffected(MobEffectInstance effect) {
        if (this.getVariant() == Variant.SWAMP
                && (effect.getEffect() == MobEffects.POISON
                || effect.getEffect() == GoetyEffects.ACID_VENOM.get())) {
            return false;
        }
        return super.canBeAffected(effect)
                && (this.getVariant() != Variant.MODERATE || effect.getEffect() != GoetyEffects.SPASMS.get());
    }

    private void registerPersistentAssignment() {
        BlockPos revivePos = WolfTotemHooks.getStoredRevivePos(this);
        if (!this.registryChecked && this.level() instanceof ServerLevel serverLevel
                && this.getOwnerId() != null && revivePos != null) {
            WargTotemData.get(serverLevel).register(this.getUUID(), this.getOwnerId(),
                    WolfTotemHooks.getStoredReviveLevel(this), revivePos);
            this.registryChecked = true;
        }
    }

    protected boolean tickAirborneAnimation() {
        if (this.airborneCountedTick != this.tickCount) {
            this.airborneCountedTick = this.tickCount;
            if (this.onGround() || this.hurtTime > 0) {
                this.airborneTicks = 0;
            } else if (this.airborneTicks < AIRBORNE_ANIMATION_TICKS) {
                ++this.airborneTicks;
            }
        }
        return this.airborneTicks >= AIRBORNE_ANIMATION_TICKS;
    }

    private void updateAnimationStates() {
        boolean airborne = this.tickAirborneAnimation();
        boolean attacking = this.getAttackTicks() > 0;
        boolean rising = !this.onGround() && this.hurtTime <= 0 && this.getY() - this.yo > JUMP_RISE_PER_TICK;
        double dx = this.getX() - this.xo;
        double dz = this.getZ() - this.zo;
        this.animationMoveSpeed = Mth.lerp(0.3F, this.animationMoveSpeed, (float)Math.sqrt(dx * dx + dz * dz));
        if (!attacking && (airborne || rising)) {
            if (this.airAnimationTicks == 0) {
                this.leapAnimation = rising;
            }
            ++this.airAnimationTicks;
            this.landAnimationTicks = 0;
        } else {
            if (this.airAnimationTicks > 0) {
                this.landAnimationTicks = !attacking && this.onGround() ? JUMP_LAND_TICKS : 0;
            } else if (this.landAnimationTicks > 0) {
                --this.landAnimationTicks;
            }
            this.airAnimationTicks = 0;
        }
        boolean inAir = this.airAnimationTicks > 0;
        boolean attackPose = attacking && !inAir;
        boolean takeOff = inAir && this.leapAnimation && this.airAnimationTicks <= JUMP_START_TICKS;
        boolean landing = !inAir && !attacking && this.landAnimationTicks > 0;
        boolean onFeet = !attacking && !inAir && !landing;
        boolean moving = onFeet && !this.isSitting() && this.walkAnimation.speed() > 0.05F;
        this.runningAnimation = moving && this.animationMoveSpeed > (this.runningAnimation ? RUN_STOP_SPEED : RUN_START_SPEED);
        boolean standing = onFeet && !this.isSitting();
        this.locomotionWeightOld = this.locomotionWeight;
        this.moveWeightOld = this.moveWeight;
        this.gallopWeightOld = this.gallopWeight;
        this.locomotionWeight = approach(this.locomotionWeight, standing ? 1.0F : 0.0F, POSE_BLEND_STEP);
        this.moveWeight = approach(this.moveWeight, standing && moving ? 1.0F : 0.0F, POSE_BLEND_STEP);
        this.gallopWeight = approach(this.gallopWeight, standing && moving && this.runningAnimation ? 1.0F : 0.0F, POSE_BLEND_STEP);
        this.stepPose(POSE_GROUNDED, standing ? 0.0F : onFeet ? 1.0F : 0.0F);
        this.stepPose(POSE_JUMP_START, takeOff ? 1.0F : 0.0F);
        this.stepPose(POSE_JUMP_LOOP, inAir && !takeOff ? 1.0F : 0.0F);
        this.stepPose(POSE_JUMP_LAND, landing ? 1.0F : 0.0F);
        this.stepPose(POSE_BITE, attackPose && this.getAttackType() == ATTACK_BITE ? 1.0F : 0.0F);
        this.stepPose(POSE_SPIN, attackPose && this.getAttackType() == ATTACK_SPIN ? 1.0F : 0.0F);
        this.stepPose(POSE_SLASH, attackPose && this.getAttackType() == ATTACK_SLASH ? 1.0F : 0.0F);
        this.setAnimation(this.idleAnimationState, this.locomotionActive(1.0F - this.moveWeight, 1.0F - this.moveWeightOld));
        this.setAnimation(this.walkAnimationState, this.locomotionActive(this.moveWeight * (1.0F - this.gallopWeight), this.moveWeightOld * (1.0F - this.gallopWeightOld)));
        this.setAnimation(this.runAnimationState, this.locomotionActive(this.moveWeight * this.gallopWeight, this.moveWeightOld * this.gallopWeightOld));
        this.setAnimation(this.groundedAnimationState, this.poseActive(POSE_GROUNDED));
        this.setAnimation(this.jumpStartAnimationState, this.poseActive(POSE_JUMP_START));
        this.setAnimation(this.jumpLoopAnimationState, this.poseActive(POSE_JUMP_LOOP));
        this.setAnimation(this.jumpLandAnimationState, this.poseActive(POSE_JUMP_LAND));
        this.setAnimation(this.biteAnimationState, this.poseActive(POSE_BITE));
        this.setAnimation(this.spinAnimationState, this.poseActive(POSE_SPIN));
        this.setAnimation(this.slashAnimationState, this.poseActive(POSE_SLASH));
    }

    private boolean locomotionActive(float factor, float previousFactor) {
        return this.locomotionWeight * factor > 0.0F || this.locomotionWeightOld * previousFactor > 0.0F;
    }

    private boolean poseActive(int index) {
        return this.poseWeights[index] > 0.0F || this.poseWeightsOld[index] > 0.0F;
    }

    private void stepPose(int index, float target) {
        this.poseWeightsOld[index] = this.poseWeights[index];
        this.poseWeights[index] = approach(this.poseWeights[index], target, POSE_BLEND_STEP);
    }

    protected static float approach(float value, float target, float step) {
        return value < target ? Math.min(value + step, target) : Math.max(value - step, target);
    }

    protected float partialTick(float ageInTicks) {
        return ageInTicks - Mth.floor(ageInTicks);
    }

    protected float poseWeight(int index, float ageInTicks) {
        return Mth.lerp(this.partialTick(ageInTicks), this.poseWeightsOld[index], this.poseWeights[index]);
    }

    public float getIdleWeight(float ageInTicks) {
        float partial = this.partialTick(ageInTicks);
        float locomotion = Mth.lerp(partial, this.locomotionWeightOld, this.locomotionWeight);
        float move = Mth.lerp(partial, this.moveWeightOld, this.moveWeight);
        return locomotion * (1.0F - move);
    }

    public float getWalkWeight(float ageInTicks) {
        float partial = this.partialTick(ageInTicks);
        float locomotion = Mth.lerp(partial, this.locomotionWeightOld, this.locomotionWeight);
        float move = Mth.lerp(partial, this.moveWeightOld, this.moveWeight);
        float gallop = Mth.lerp(partial, this.gallopWeightOld, this.gallopWeight);
        return locomotion * move * (1.0F - gallop);
    }

    public float getRunWeight(float ageInTicks) {
        float partial = this.partialTick(ageInTicks);
        float locomotion = Mth.lerp(partial, this.locomotionWeightOld, this.locomotionWeight);
        float move = Mth.lerp(partial, this.moveWeightOld, this.moveWeight);
        float gallop = Mth.lerp(partial, this.gallopWeightOld, this.gallopWeight);
        return locomotion * move * gallop;
    }

    public float getGroundedWeight(float ageInTicks) {
        return this.poseWeight(POSE_GROUNDED, ageInTicks);
    }

    public float getJumpStartWeight(float ageInTicks) {
        return this.poseWeight(POSE_JUMP_START, ageInTicks);
    }

    public float getJumpLoopWeight(float ageInTicks) {
        return this.poseWeight(POSE_JUMP_LOOP, ageInTicks);
    }

    public float getJumpLandWeight(float ageInTicks) {
        return this.poseWeight(POSE_JUMP_LAND, ageInTicks);
    }

    public float getBiteWeight(float ageInTicks) {
        return this.poseWeight(POSE_BITE, ageInTicks);
    }

    public float getSpinWeight(float ageInTicks) {
        return this.poseWeight(POSE_SPIN, ageInTicks);
    }

    public float getSlashWeight(float ageInTicks) {
        return this.poseWeight(POSE_SLASH, ageInTicks);
    }

    public float getWalkAnimationScale() {
        return Mth.clamp(this.animationMoveSpeed / WALK_ANIMATION_SPEED, 0.7F, 1.4F);
    }

    public float getRunAnimationScale() {
        return Mth.clamp(this.animationMoveSpeed / RUN_ANIMATION_SPEED, 0.8F, 1.3F);
    }

    private void setAnimation(AnimationState state, boolean running) {
        if (running) {
            state.startIfStopped(this.tickCount);
        } else {
            state.stop();
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (this.hasSword()) {
            if (this.getAttackTicks() <= 0 && target instanceof LivingEntity living) {
                this.startSwordAttack(living);
            }
            return true;
        }
        if (this.getAttackTicks() > 0) {
            return false;
        }
        this.setAttack(ATTACK_BITE, 20);
        if (target instanceof LivingEntity living) {
            this.faceTargetInstant(living);
        }
        return super.doHurtTarget(target);
    }

    private void tickPounceAttack() {
        if (!this.pouncePending) {
            return;
        }
        if (this.tickCount > this.pounceExpireTick) {
            this.pouncePending = false;
            return;
        }
        LivingEntity target = this.getTarget();
        if (target == null || !target.isAlive() || this.isAlliedTo(target)) {
            this.pouncePending = false;
            return;
        }
        if (!this.onGround()) {
            this.pounceAirborne = true;
            if (this.getBoundingBox().inflate(0.3D).intersects(target.getBoundingBox())) {
                this.pouncePending = false;
                this.performPounceAttack(target);
            }
            return;
        }
        if (this.pounceAirborne) {
            this.pouncePending = false;
            double width = this.getBbWidth() * 2.0F;
            if (this.distanceToSqr(target) <= width * width + target.getBbWidth()) {
                this.performPounceAttack(target);
            }
        }
    }

    private void performPounceAttack(LivingEntity target) {
        if (this.getAttackTicks() > 0) {
            return;
        }
        this.faceTargetInstant(target);
        this.setAttack(ATTACK_BITE, 20);
        super.doHurtTarget(target);
    }

    private void tickSwordAttack() {
        int ticks = this.getAttackTicks();
        if (ticks <= 0) {
            if (this.swordAttackCooldown > 0) {
                --this.swordAttackCooldown;
            }
            return;
        }
        int attackType = this.getAttackType();
        if (attackType == ATTACK_SPIN || attackType == ATTACK_SLASH) {
            this.applyLockedAttackFacing();
            this.getNavigation().stop();
        }
        if (attackType == ATTACK_SPIN && (ticks == 27 || ticks == 6)) {
            this.performSpinAttack();
        } else if (attackType == ATTACK_SLASH && ticks == 8) {
            this.performSlashAttack();
        }
        this.entityData.set(ATTACK_TICKS, ticks - 1);
        if (ticks == 1) {
            this.entityData.set(ATTACK_TYPE, ATTACK_NONE);
            this.queuedTarget = null;
            this.swordAttackCooldown = 2;
        }
    }

    private void startSwordAttack(LivingEntity target) {
        this.damageSword();
        this.queuedTarget = target;
        this.lockAttackFacing(target);
        int attack = this.horizontalDistanceToSqr(target) > 4.0D ? ATTACK_SLASH : ATTACK_SPIN;
        this.setAttack(attack, attack == ATTACK_SPIN ? 38 : 20);
        this.getNavigation().stop();
    }

    private double horizontalDistanceToSqr(LivingEntity target) {
        double x = target.getX() - this.getX();
        double z = target.getZ() - this.getZ();
        return x * x + z * z;
    }

    private void lockAttackFacing(LivingEntity target) {
        double x = target.getX() - this.getX();
        double z = target.getZ() - this.getZ();
        if (x * x + z * z > 1.0E-4D) {
            this.lockedAttackYaw = (float)(Mth.atan2(-x, z) * (180.0D / Math.PI));
        } else {
            this.lockedAttackYaw = this.getYRot();
        }
        this.applyLockedAttackFacing();
    }

    private void applyLockedAttackFacing() {
        this.setYRot(this.lockedAttackYaw);
        this.yBodyRot = this.lockedAttackYaw;
        this.yHeadRot = this.lockedAttackYaw + this.headYawOffsetToTarget();
    }

    private void faceTargetInstant(LivingEntity target) {
        double x = target.getX() - this.getX();
        double z = target.getZ() - this.getZ();
        if (x * x + z * z <= 1.0E-4D) {
            return;
        }
        float yaw = (float)(Mth.atan2(-x, z) * (180.0D / Math.PI));
        this.setYRot(yaw);
        this.yBodyRot = yaw;
        this.yHeadRot = yaw;
    }

    private float headYawOffsetToTarget() {
        if (this.queuedTarget == null) {
            return 0.0F;
        }
        double x = this.queuedTarget.getX() - this.getX();
        double z = this.queuedTarget.getZ() - this.getZ();
        if (x * x + z * z <= 1.0E-4D) {
            return 0.0F;
        }
        float targetYaw = (float)(Mth.atan2(-x, z) * (180.0D / Math.PI));
        return Mth.clamp(Mth.wrapDegrees(targetYaw - this.lockedAttackYaw), -this.getMaxHeadYRot(), this.getMaxHeadYRot());
    }

    private void performSpinAttack() {
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(3.25D), this::canHitWithSword);
        for (LivingEntity target : targets) {
            this.hurtWithSword(target, 0.5F);
        }
    }

    private void performSlashAttack() {
        Vec3 forward = Vec3.directionFromRotation(0.0F, this.lockedAttackYaw).normalize();
        AABB swept = this.getBoundingBox().expandTowards(forward.scale(2.75D)).inflate(0.75D, 0.35D, 0.75D);
        this.move(MoverType.SELF, forward.scale(2.75D));
        if (this.queuedTarget != null && this.queuedTarget.getBoundingBox().intersects(swept) && this.canHitWithSword(this.queuedTarget)) {
            this.hurtWithSword(this.queuedTarget);
            return;
        }
        this.level().getEntitiesOfClass(LivingEntity.class, swept, this::canHitWithSword).stream().findFirst().ifPresent(this::hurtWithSword);
    }

    private boolean canHitWithSword(LivingEntity target) {
        return target != this && target.isAlive() && !this.isAlliedTo(target);
    }

    private void hurtWithSword(LivingEntity target) {
        this.hurtWithSword(target, 1.0F);
    }

    private void hurtWithSword(LivingEntity target, float damageScale) {
        if (target.hurt(this.getServantAttack(), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * damageScale)) {
            this.curseTarget(target);
            if (this.level() instanceof ServerLevel serverLevel) {
                EnchantmentHelper.doPostHurtEffects(target, this);
            }
        }
    }

    private void damageSword() {
        this.getItemBySlot(EquipmentSlot.MAINHAND).hurtAndBreak(1, this,
                (entity) -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));
    }

    @Override
    protected float getJumpPower() {
        return 0.55F;
    }

    @Override
    public float getTailAngle() {
        float missing = this.getMaxHealth() > 0.0F ? Mth.clamp(1.0F - this.getHealth() / this.getMaxHealth(), 0.0F, 1.0F) : 0.0F;
        return Mth.lerp(missing, 1.427876F, -0.9F);
    }

    @Override
    public int getMaxHeadXRot() {
        return 25;
    }

    @Override
    public int getMaxHeadYRot() {
        return 35;
    }

    @Override
    public int getHeadRotSpeed() {
        return 5;
    }

    @Override
    protected int calculateFallDamage(float distance, float multiplier) {
        return distance <= 8.0F ? 0 : super.calculateFallDamage(distance - 5.0F, multiplier);
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        Entity passenger = this.getFirstPassenger();
        return this.isSaddled() && passenger instanceof Player player && this.isOwnedByPlayer(player) ? player : null;
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 travelVector) {
        float sideways = player.xxa * 0.5F;
        float forward = player.zza;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }
        return new Vec3(sideways, 0.0D, forward);
    }

    @Override
    protected void tickRidden(Player player, Vec3 travelVector) {
        super.tickRidden(player, travelVector);
        Vec2 rotation = new Vec2(player.getXRot() * 0.5F, player.getYRot());
        this.setRot(rotation.y, rotation.x);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
        if (this.onGround() && this.playerJumpPendingScale > 0.0F) {
            Vec3 movement = this.getDeltaMovement();
            double verticalPower = 0.65D + 0.20D * this.playerJumpPendingScale;
            this.setDeltaMovement(movement.x, verticalPower, movement.z);
            if (travelVector.z > 0.0D) {
                double forwardPower = 1.10D * this.playerJumpPendingScale;
                float yaw = this.getYRot() * ((float)Math.PI / 180F);
                this.setDeltaMovement(this.getDeltaMovement().add(-Mth.sin(yaw) * forwardPower, 0.0D, Mth.cos(yaw) * forwardPower));
            }
            this.hasImpulse = true;
            this.playerJumpPendingScale = 0.0F;
        }
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED) * (player.isSprinting() ? 1.25F : 1.0F);
    }

    @Override
    public void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if (this.hasPassenger(passenger)) {
            Vec3 facing = Vec3.directionFromRotation(0.0F, this.getYRot());
            Vec3 saddleOffset = facing.scale(-0.68D);
            double bounce = 0.04D * Mth.cos(this.walkAnimation.position() * 0.7F) * this.walkAnimation.speed();
            moveFunction.accept(passenger, this.getX() + saddleOffset.x,
                    this.getY() + 0.75D + bounce + this.riderJumpOffset, this.getZ() + saddleOffset.z);
        }
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.isSaddled() && this.getPassengers().isEmpty() && passenger instanceof Player;
    }

    @Override
    public void onPlayerJump(int strength) {
        strength = Mth.clamp(strength, 0, 90);
        this.playerJumpPendingScale = strength >= 90 ? 1.0F : 0.4F + 0.6F * strength / 90.0F;
    }

    @Override
    public boolean canJump() {
        return this.isSaddled() && this.onGround();
    }

    @Override
    public void handleStartJump(int strength) {
    }

    @Override
    public void handleStopJump() {
    }

    private void spawnHealParticles() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        for (int i = 0; i < 7; ++i) {
            double d0 = this.random.nextGaussian() * 0.02D;
            double d1 = this.random.nextGaussian() * 0.02D;
            double d2 = this.random.nextGaussian() * 0.02D;
            serverLevel.sendParticles(ParticleTypes.HEART,
                    this.getRandomX(1.0D), this.getRandomY() + 1.0D, this.getRandomZ(1.0D),
                    0, d0, d1, d2, 0.5D);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (this.isOwnedByPlayer(player)) {
            if (held.getItem() instanceof CursedMetalWolfArmorItem) {
                return InteractionResult.FAIL;
            }
            if (held.getItem() instanceof DarkWargArmorItem dark && dark.isBroken(held)) {
                return InteractionResult.FAIL;
            }
            boolean sneaking = player.isShiftKeyDown();
            ItemStack wargArmor = this.getItemBySlot(EquipmentSlot.CHEST);

            if (wargArmor.getItem() instanceof DarkWargArmorItem dark && dark.isBroken(wargArmor)) {
                this.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
                this.spawnAtLocation(wargArmor.copy());
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }

            if (sneaking) {

                if (held.is(ItemTags.SWORDS) && this.getMainHandItem().isEmpty()) {

                    this.setItemSlot(EquipmentSlot.MAINHAND, held.copyWithCount(1));
                    if (this.getMainHandItem().isEmpty()) {
                        return InteractionResult.PASS;
                    }
                    this.setDropChance(EquipmentSlot.MAINHAND, 2.0F);
                    consumeOne(player, held);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (wargArmor.getItem() instanceof CursedWargArmorItem
                        && wargArmor.isDamaged() && wargArmor.getItem().isValidRepairItem(wargArmor, held)) {

                    if (!player.getAbilities().instabuild) {
                        held.shrink(1);
                    }
                    boolean isDarkAlloy = held.is(com.Polarice3.Goety.common.items.ModItems.DARK_ALLOY_INGOT.get());
                    float repairMult = isDarkAlloy
                            ? com.qiuyue.goetyominous.config.WeaponConfig.WargArmorIngotRepair.get().floatValue() * 3.0F
                            : com.qiuyue.goetyominous.config.WeaponConfig.WargArmorIngotRepair.get().floatValue();
                    int repair = (int) (wargArmor.getMaxDamage() * repairMult);
                    wargArmor.setDamageValue(Math.max(0, wargArmor.getDamageValue() - repair));
                    if (!this.level().isClientSide) {
                        this.playSound(ModSounds.WOLF_ARMOR_REPAIR.get(), 1.0F, 1.0F);
                    }
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (this.isFood(held) && this.getHealth() < this.getMaxHealth()) {
                    if (!this.level().isClientSide) {
                        FoodProperties food = held.getFoodProperties(this);
                        this.heal(food != null ? (float) food.getNutrition() : 1.0F);
                        this.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
                    }
                    consumeOne(player, held);
                    this.spawnHealParticles();
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (held.is(Items.SHEARS) && this.isSaddled()) {

                    held.hurtAndBreak(1, player, (e) -> {});
                    this.setSaddled(false);
                    this.spawnAtLocation(Items.SADDLE);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            } else {

                if (held.getItem() instanceof CursedWargArmorItem && wargArmor.isEmpty()) {

                    this.setItemSlot(EquipmentSlot.CHEST, held.copyWithCount(1));
                    this.setDropChance(EquipmentSlot.CHEST, 2.0F);
                    consumeOne(player, held);
                    if (!this.level().isClientSide) {
                        this.playSound(ModSounds.WOLF_ARMOR_EQUIP.get(), 1.0F, 1.0F);
                    }
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (held.is(Items.SHEARS) && this.hasWargArmor()
                        && (!EnchantmentHelper.hasBindingCurse(this.getItemBySlot(EquipmentSlot.CHEST)) || player.isCreative())) {

                    held.hurtAndBreak(1, player, (e) -> {});
                    this.spawnAtLocation(this.getItemBySlot(EquipmentSlot.CHEST).copy());
                    this.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
                    if (!this.level().isClientSide) {
                        this.playSound(ModSounds.WOLF_ARMOR_UNEQUIP.get(), 1.0F, 1.0F);
                    }
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (held.is(Items.STICK) && this.hasSword()) {

                    if (!this.level().isClientSide) {
                        ItemStack sword = this.getMainHandItem().copy();
                        this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                        this.spawnAtLocation(sword);
                        this.playSound(SoundEvents.ITEM_PICKUP, 0.35F, 1.0F);
                    }
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (held.is(Items.SADDLE) && !this.isSaddled()) {

                    this.setSaddled(true);
                    if (!this.level().isClientSide) {
                        this.playSound(SoundEvents.HORSE_SADDLE, 0.5F, 0.85F);
                    }
                    consumeOne(player, held);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (held.isEmpty() && this.isSaddled()) {

                    if (!this.level().isClientSide) {
                        player.setYRot(this.getYRot());
                        player.setXRot(this.getXRot());
                        player.startRiding(this);
                    }
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (this.isFood(held) && this.getHealth() < this.getMaxHealth()) {
                    return InteractionResult.FAIL;
                }
            }
        }
        return super.mobInteract(player, hand);
    }

    private static void consumeOne(Player player, ItemStack stack) {
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
    }

    @Override
    public void setUpgraded(boolean upgraded) {
        boolean applied = upgraded && this.getVariant() != Variant.SKELETAL;
        super.setUpgraded(applied);
        AttributeInstance health = this.getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance armor = this.getAttribute(Attributes.ARMOR);
        AttributeInstance attack = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (health != null && armor != null && attack != null) {
            health.setBaseValue(AttributesConfig.WargHealth.get() * (applied ? 1.5D : 1.0D));
            armor.setBaseValue(AttributesConfig.WargArmor.get() + (applied ? 1.0D : 0.0D));
            attack.setBaseValue(AttributesConfig.WargDamage.get() + (applied ? 1.0D : 0.0D));
        }
        this.setHealth(this.getMaxHealth());
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int lootingLevel, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, lootingLevel, recentlyHit);
        if (this.isSaddled()) {
            this.spawnAtLocation(Items.SADDLE);
        }
        if (this.level() instanceof ServerLevel serverLevel) {
            this.releaseTotemSlot(serverLevel);
        }
    }

    @Override
    public void dismiss() {
        if (this.level() instanceof ServerLevel serverLevel) {
            this.releaseTotemSlot(serverLevel);
        }
        super.dismiss();
    }

    private void releaseTotemSlot(ServerLevel level) {
        WolfTotemBlockEntity totem = WolfTotemHooks.getTotem((LivingEntity) this);
        if (totem != null) {
            totem.releaseWarg(this.getUUID());
        }
        WargTotemData.get(level).unregister(this.getUUID());
    }

    public boolean hasSword() {
        return this.getMainHandItem().is(ItemTags.SWORDS);
    }

    public boolean hasWargArmor() {
        return this.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof CursedWargArmorItem;
    }

    public boolean isSaddled() {
        return this.entityData.get(SADDLED);
    }

    public void setSaddled(boolean saddled) {
        this.entityData.set(SADDLED, saddled);
    }

    public Variant getVariant() {
        return Variant.byId(this.entityData.get(VARIANT));
    }

    @Override
    public MobType getMobType() {
        return this.getVariant() == Variant.SKELETAL ? MobType.UNDEAD : super.getMobType();
    }

    @Override
    public boolean isFood(ItemStack stack) {
        if (this.getVariant() == Variant.SKELETAL) {
            return stack.is(Items.BONE);
        }
        return super.isFood(stack);
    }

    public void setVariant(Variant variant) {
        this.entityData.set(VARIANT, variant.ordinal());
        if (variant == Variant.SKELETAL) {
            this.setUpgraded(false);
        }
    }

    public int getAttackType() {
        return this.entityData.get(ATTACK_TYPE);
    }

    public int getAttackTicks() {
        return this.entityData.get(ATTACK_TICKS);
    }

    private void setAttack(int type, int ticks) {
        this.entityData.set(ATTACK_TYPE, type);
        this.entityData.set(ATTACK_TICKS, ticks);
    }

    protected boolean isOwnedByPlayer(Player player) {
        UUID owner = this.getOwnerId();
        return owner != null && owner.equals(player.getUUID());
    }

    private class SkeletalHowlGoal extends Goal {
        private int howlTime;

        private SkeletalHowlGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return Warg.this.getVariant() == Variant.SKELETAL
                    && Warg.this.getTarget() != null
                    && Warg.this.getTarget().isAlive()
                    && Warg.this.howlingCool <= 0
                    && Warg.this.getAttackTicks() <= 0
                    && Warg.this.onGround()
                    && Warg.this.getRandom().nextBoolean();
        }

        @Override
        public boolean canContinueToUse() {
            return this.howlTime > 0;
        }

        @Override
        public void start() {
            Warg.this.setIsHowling(true);
            this.howlTime = MathHelper.secondsToTicks(HOWL_SECONDS);
            Warg.this.playSound(com.Polarice3.Goety.init.ModSounds.SKELETON_WOLF_HOWL.get(), 1.5F, 0.8F);
            this.freezeIfNotRidden();
        }

        @Override
        public void stop() {
            Warg.this.setIsHowling(false);
            Warg.this.howlingCool = HOWL_COOLDOWN;
        }

        @Override
        public void tick() {
            --this.howlTime;
            this.freezeIfNotRidden();
            if (this.howlTime == MathHelper.secondsToTicks(HOWL_SECONDS - HOWL_BUFF_DELAY_SECONDS)) {
                this.buffAllies();
            }
        }

        private void freezeIfNotRidden() {
            if (Warg.this.getControllingPassenger() instanceof Player) {
                return;
            }
            Warg.this.getNavigation().stop();
            Warg.this.getMoveControl().strafe(0.0F, 0.0F);
            Warg.this.setDeltaMovement(Warg.this.getDeltaMovement().multiply(0.0D, 1.0D, 0.0D));
        }

        private void buffAllies() {
            for (LivingEntity livingEntity : Warg.this.level().getEntitiesOfClass(
                    LivingEntity.class, Warg.this.getBoundingBox().inflate(HOWL_RADIUS))) {
                if (livingEntity == Warg.this) {
                    continue;
                }
                boolean flag = false;
                if (Warg.this.isHostile() && livingEntity instanceof AbstractSkeleton) {
                    flag = true;
                }
                if ((livingEntity instanceof AbstractSkeletonServant
                        || livingEntity instanceof SkeletonWolf
                        || (livingEntity instanceof Warg warg && warg.getVariant() == Variant.SKELETAL)
                        || livingEntity.getType().is(ModTags.EntityTypes.SKELETON_WOLF_BUFF))
                        && !(livingEntity instanceof DrownedNecromancer)
                        && MobUtil.areAllies(Warg.this, livingEntity)) {
                    flag = true;
                }
                if (flag) {
                    livingEntity.addEffect(new MobEffectInstance(
                            MobEffects.DAMAGE_BOOST, MathHelper.secondsToTicks(HOWL_BUFF_SECONDS)));
                }
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    private class WargSwordAttackGoal extends Goal {
        private int pathRefresh;

        private WargSwordAttackGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = Warg.this.getTarget();
            return Warg.this.hasSword() && target != null && target.isAlive();
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = Warg.this.getTarget();
            return Warg.this.hasSword() && target != null && target.isAlive();
        }

        @Override
        public void start() {
            this.pathRefresh = 0;
            Warg.this.setAggressive(true);
        }

        @Override
        public void stop() {
            Warg.this.getNavigation().stop();
            Warg.this.setAggressive(false);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = Warg.this.getTarget();
            if (target == null || Warg.this.getAttackTicks() > 0) {
                return;
            }
            Warg.this.getLookControl().setLookAt(target, 90.0F, 45.0F);
            double distance = Warg.this.horizontalDistanceToSqr(target);
            if (distance <= 16.0D && Math.abs(target.getY() - Warg.this.getY()) <= 3.0D) {
                Warg.this.getNavigation().stop();
                if (Warg.this.swordAttackCooldown <= 0) {
                    Warg.this.startSwordAttack(target);
                }
            } else if (--this.pathRefresh <= 0) {
                Warg.this.getNavigation().moveTo(target, 1.35D);
                this.pathRefresh = 3;
            }
        }
    }

    public enum Variant {
        BLACK,
        COLD,
        MODERATE,
        WARM,
        SKELETAL,
        GRAY,
        SWAMP;

        public static Variant byId(int id) {
            return values()[Mth.clamp(id, 0, values().length - 1)];
        }
    }
}
