package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.api.entities.IAnimated;
import com.Polarice3.Goety.api.entities.IAutoRideable;
import com.Polarice3.Goety.api.entities.IMonstrosity;
import com.Polarice3.Goety.api.entities.IPoise;
import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.api.magic.ISummonSpell;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ai.path.LargeMobNavigation;
import com.Polarice3.Goety.common.entities.ai.path.MonstrosityBodyRotControl;
import com.Polarice3.Goety.common.entities.ai.servant.ServantWanderGoal;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.ally.golem.AbstractGolemServant;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.common.entities.projectiles.RazorWind;
import com.Polarice3.Goety.common.entities.util.CameraShake;
import com.Polarice3.Goety.common.entities.util.MagicLightningTrap;
import com.Polarice3.Goety.config.MobsConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.config.AttributesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

public class GaleMonstrosity extends AbstractGolemServant implements IAnimated, IPoise, IAutoRideable, IMonstrosity {
    private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(GaleMonstrosity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> AUTO_MODE = SynchedEntityData.defineId(GaleMonstrosity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SITTING = SynchedEntityData.defineId(GaleMonstrosity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> PHASE2 = SynchedEntityData.defineId(GaleMonstrosity.class, EntityDataSerializers.BOOLEAN);
    public static final TagKey<DamageType> WIND_ATTACKS = TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(GoetyOminous.MOD_ID, "wind_attacks"));
    public static final TagKey<DamageType> STORM_ATTACKS = TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(GoetyOminous.MOD_ID, "storm_attacks"));
    public static String ACTIVATE = "activate";
    public static String IDLE = "idle";
    public static String SUMMON = "summon";
    public static String ATTACK_COMBO = "attack_combo";
    public static String ATTACK_COMBO_END = "attack_combo_end";
    public static String ATTACK_SWIPE = "attack_swipe";
    public static String CHARGE = "charge";
    public static String CHARGE_LOOP = "charge_loop";
    public static String CHARGE_PUNCH = "charge_punch";
    public static String CHARGE_END = "charge_end";
    public static String PROJECTILE = "projectile";
    public static String CALL = "call";
    public static String STAGGERED = "staggered";
    public static String TO_SIT = "to_sit";
    public static String TO_STAND = "to_stand";
    public static String DEATH = "death";
    public static String SHOOT = "shoot";
    public static String SMASH = "smash";
    public static int SIT_DOWN_TICKS = 12;
    public static int STAND_UP_TICKS = 10;
    public static int CHARGE_COOLDOWN = MathHelper.secondsToTicks(6);
    public static int SUMMON_COOLDOWN = MathHelper.secondsToTicks(20);
    public int activateTick;
    public int attackTick;
    public int summonCount;
    public int summonMax;
    public int chargeCool;
    public int summonCool;
    private boolean chubu = false;
    public int isSittingDown;
    public int isStandingUp;
    public int poise = 0;
    public int poiseCool = 0;
    public float deathRotation = 0.0F;
    public int deathTime = 0;
    public boolean clientStop;
    public final AnimationState activateAnimationState = new AnimationState();
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState summonAnimationState = new AnimationState();
    public final AnimationState attackSwipeAnimationState = new AnimationState();
    public final AnimationState attackComboAnimationState = new AnimationState();
    public final AnimationState attackComboEndAnimationState = new AnimationState();
    public final AnimationState chargeAnimationState = new AnimationState();
    public final AnimationState chargeLoopAnimationState = new AnimationState();
    public final AnimationState chargePunchAnimationState = new AnimationState();
    public final AnimationState chargeEndAnimationState = new AnimationState();
    public final AnimationState projectileAnimationState = new AnimationState();
    public final AnimationState callAnimationState = new AnimationState();
    public final AnimationState toSitAnimationState = new AnimationState();
    public final AnimationState toStandAnimationState = new AnimationState();
    public final AnimationState sitAnimationState = new AnimationState();
    public final AnimationState staggeredAnimationState = new AnimationState();
    public final AnimationState deathAnimationState = new AnimationState();
    public final AnimationState shootAnimationState = new AnimationState();
    public final AnimationState smashAnimationState = new AnimationState();

    public GaleMonstrosity(EntityType<? extends Owned> type, Level level) {
        super(type, level);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.UNPASSABLE_RAIL, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.LEAVES, 0.0F);
        this.moveControl = new MobUtil.noSpinControl(this);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(9, new ServantWanderGoal<GaleMonstrosity>(this, 1.0));
        this.attackGoals();
    }

    public void attackGoals() {
        this.goalSelector.addGoal(0, new MonstrosityAttackGoal(this, IDLE, STAGGERED, IDLE, 78, 0, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return this.entity.shouldStagger() && this.entity.getCurrentAnimation() == this.currentAttackType;
            }

            @Override
            public void start() {
                super.start();
                this.entity.playSound(ModSounds.GRAVE_MONSTROSITY_STAGGER_START.get());
            }

            @Override
            public void stop() {
                this.entity.poise = 0;
                this.entity.poiseCool = 0;
                super.stop();
            }
        });
        this.goalSelector.addGoal(1, new MonstrosityAttackGoal(this, IDLE, SUMMON, IDLE, 86, 10, 0.0F, 40.0F) {
            @Override
            public boolean canUse() {
                int i = this.entity.level().getEntitiesOfClass(Summoned.class, this.entity.getBoundingBox().inflate(32.0D), summoned -> summoned.getTrueOwner() == this.entity || (this.entity.getTrueOwner() != null && summoned.getTrueOwner() == this.entity.getTrueOwner())).size();
                return super.canUse() && this.entity.summonCool <= 0 && i < 15;
            }

            @Override
            public void start() {
                super.start();
                this.entity.summonCount = 0;
                this.entity.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_START.get());
                this.entity.summonMax = this.entity.getRandom().nextIntBetweenInclusive(5, 7);
            }

            @Override
            public void stop() {
                super.stop();
                this.entity.summonCount = 0;
                this.entity.summonCool = SUMMON_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(2, new MonstrosityAttackGoal(this, IDLE, ATTACK_COMBO, ATTACK_COMBO_END, 40, 40, 0.0F, 6.0F) {
            @Override
            public boolean canUse() {
                if (this.entity.getTarget() != null) {
                    LivingEntity livingEntity = this.entity.getTarget();
                    if (livingEntity.getY() > this.entity.getY() + (2.5F * 1.2F)) {
                        return false;
                    }
                }
                return super.canUse();
            }

            @Override
            public void start() {
                super.start();
                this.entity.playSound(ModSounds.GRAVE_MONSTROSITY_ATTACK_COMBO.get());
            }
        });
        this.goalSelector.addGoal(0, new MonstrosityAttackGoal(this, ATTACK_COMBO_END, ATTACK_COMBO_END, ATTACK_SWIPE, 22, 22, 0.0F, 0.0F) {
            public boolean swipe = false;

            @Override
            public boolean canUse() {
                return this.entity.getCurrentAnimation() == this.currentAttackType;
            }

            @Override
            public boolean canContinueToUse() {
                int maxTick = this.attackMaxTick;
                LivingEntity target = this.entity.getTarget();
                if (target != null && target.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && this.entity.distanceTo(target) <= 10) {
                    maxTick = 10;
                    this.swipe = true;
                } else {
                    this.swipe = false;
                }
                return this.entity.getCurrentAnimation() == this.attackType && this.entity.attackTick <= maxTick;
            }

            @Override
            public void stop() {
                LivingEntity target = this.entity.getTarget();
                if (!this.swipe) {
                    this.entity.setAnimationState(IDLE);
                    if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                        this.entity.setTarget(null);
                    }
                    this.entity.getNavigation().stop();
                    if (this.entity.getTarget() == null) {
                        this.entity.setAggressive(false);
                    }
                    this.entity.attackTick = 0;
                } else {
                    super.stop();
                }
            }
        });
        this.goalSelector.addGoal(0, new MonstrosityAttackGoal(this, ATTACK_SWIPE, ATTACK_SWIPE, IDLE, 50, 17, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return this.entity.getCurrentAnimation() == this.currentAttackType;
            }
        });
        this.chargeGoals();
        this.goalSelector.addGoal(8, new ChaseGoal(this));
    }

    public void chargeGoals() {
        this.goalSelector.addGoal(3, new MonstrosityAttackGoal(this, IDLE, CHARGE, CHARGE_LOOP, 24, 10, 4.5F, 40.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && this.entity.chargeCool <= 0 && !this.entity.isStaying();
            }

            @Override
            public void start() {
                super.start();
                this.entity.chubu = false;
                this.entity.playSound(ModSounds.GRAVE_MONSTROSITY_CHARGE_START.get());
            }
        });
        this.goalSelector.addGoal(0, new MonstrosityAttackGoal(this, CHARGE_LOOP, CHARGE_LOOP, CHARGE_PUNCH, 14, 0, 0.0F, 0.0F) {
            public boolean punch = false;

            @Override
            public boolean canUse() {
                return this.entity.getCurrentAnimation() == this.currentAttackType;
            }

            @Override
            public boolean canContinueToUse() {
                LivingEntity target = this.entity.getTarget();
                if (target == null || target.isDeadOrDying() || !EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) || target.distanceTo(this.entity) > 6.0F) {
                    AABB aabb = new AABB(this.entity.position(), this.entity.position()).inflate(6.0F);
                    target = this.entity.level().getNearestEntity(LivingEntity.class,
                            TargetingConditions.forCombat()
                            .range(6.0F)
                            .selector(livingEntity -> MobUtil.isOwnedTargetable(this.entity, livingEntity)), this.entity, this.entity.getX(), this.entity.getY(), this.entity.getZ(), aabb);
                    this.entity.setTarget(target);
                }
                this.punch = target != null && target.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && this.entity.distanceTo(target) <= 6.0F;
                if (this.entity.chubu) {
                    return false;
                }
                return super.canContinueToUse();
            }

            @Override
            public void stop() {
                LivingEntity target = this.entity.getTarget();
                if (!this.punch) {
                    this.entity.setAnimationState(CHARGE_END);
                    if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                        this.entity.setTarget(null);
                    }
                    this.entity.getNavigation().stop();
                    if (this.entity.getTarget() == null) {
                        this.entity.setAggressive(false);
                    }
                    this.entity.attackTick = 0;
                } else {
                    super.stop();
                }
            }

            @Override
            public void tick() {
                if (this.entity.onGround()) {
                    Vec3 vector3d = this.entity.getDeltaMovement();
                    float f = this.entity.getYRot() * ((float) Math.PI / 180F);
                    Vec3 vector3d1 = new Vec3(-Mth.sin(f), this.entity.getDeltaMovement().y, Mth.cos(f)).scale(1.0D).add(vector3d.scale(0.5D));
                    this.entity.setDeltaMovement(vector3d1.x, this.entity.getDeltaMovement().y, vector3d1.z);
                }
            }
        });
        this.goalSelector.addGoal(0, new MonstrosityAttackGoal(this, CHARGE_PUNCH, CHARGE_PUNCH, IDLE, 87, 29, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return this.entity.getCurrentAnimation() == this.currentAttackType;
            }

            @Override
            public void start() {
                super.start();
                this.entity.playSound(ModSounds.GRAVE_MONSTROSITY_CHARGE_END.get());
            }

            @Override
            public void stop() {
                super.stop();
                this.entity.chargeCool = CHARGE_COOLDOWN;
            }
        });
        this.goalSelector.addGoal(0, new MonstrosityAttackGoal(this, CHARGE_END, CHARGE_END, IDLE, 4, 0, 0.0F, 0.0F) {
            @Override
            public boolean canUse() {
                return this.entity.getCurrentAnimation() == this.currentAttackType;
            }

            @Override
            public void stop() {
                super.stop();
                this.entity.chargeCool = CHARGE_COOLDOWN;
            }
        });
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.GaleMonstrosityHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.GaleMonstrosityArmor.get())
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.GaleMonstrosityDamage.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.GaleMonstrosityFollowRange.get())
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 6.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 2.0D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.GaleMonstrosityHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.GaleMonstrosityArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.GaleMonstrosityDamage.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.GaleMonstrosityFollowRange.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIM_STATE, 0);
        this.entityData.define(AUTO_MODE, false);
        this.entityData.define(SITTING, false);
        this.entityData.define(PHASE2, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("ActivateTick", this.activateTick);
        compound.putInt("SummonCount", this.summonCount);
        compound.putInt("ChargeCool", this.chargeCool);
        compound.putInt("SummonCool", this.summonCool);
        compound.putBoolean("Sitting", this.isSitting());
        compound.putBoolean("Phase2", this.isPhase2());
        this.savePoiseData(compound);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("ActivateTick")) {
            this.activateTick = compound.getInt("ActivateTick");
        }
        if (compound.contains("SummonCount")) {
            this.summonCount = compound.getInt("SummonCount");
        }
        if (compound.contains("ChargeCool")) {
            this.chargeCool = compound.getInt("ChargeCool");
        }
        if (compound.contains("SummonCool")) {
            this.summonCool = compound.getInt("SummonCool");
        }
        if (compound.contains("Sitting")) {
            this.setSitting(compound.getBoolean("Sitting"));
        }
        if (compound.getBoolean("Phase2")) {
            this.setPhase2(true);
        }
        this.readPoiseData(compound);
    }

    public boolean isPhase2() {
        return this.entityData.get(PHASE2);
    }

    public void setPhase2(boolean phase2) {
        this.entityData.set(PHASE2, phase2);
    }

    @Override
    public void setAutonomous(boolean autonomous) {
        this.entityData.set(AUTO_MODE, autonomous);
        if (autonomous) {
            this.playSound(SoundEvents.ARROW_HIT_PLAYER);
            if (!this.isWandering()) {
                this.setWandering(true);
                this.setStaying(false);
            }
        }
    }

    @Override
    public boolean isAutonomous() {
        return this.entityData.get(AUTO_MODE);
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        if (!this.isNoAi()) {
            Entity entity = this.getFirstPassenger();
            if (entity instanceof Mob mob) {
                if (MobsConfig.ServantRideAutonomous.get()) {
                    return null;
                }
                return mob;
            } else if (entity instanceof LivingEntity && !this.isAutonomous()) {
                return (LivingEntity) entity;
            }
        }
        return null;
    }

    @Override
    public boolean isControlledByLocalInstance() {
        return this.isEffectiveAi();
    }

    @Override
    public double getPassengersRidingOffset() {
        return this.getBbHeight();
    }

    protected void doPlayerRide(Player player) {
        if (!this.level().isClientSide) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }
    }

    @Override
    public void travel(@NotNull Vec3 pTravelVector) {
        if (this.isAlive()) {
            LivingEntity rider = this.getControllingPassenger();
            if (this.isVehicle() && rider instanceof Player player && !this.clientStopMoving() && !this.isAutonomous()) {
                this.setYRot(rider.getYRot());
                this.yRotO = this.getYRot();
                this.setXRot(rider.getXRot() * 0.5F);
                this.setRot(this.getYRot(), this.getXRot());
                this.yBodyRot = this.getYRot();
                this.yHeadRot = this.yBodyRot;
                float speed = this.getRiddenSpeed(player);
                float f = rider.xxa * speed;
                float f1 = rider.zza * speed;
                if (f1 <= 0.0F) {
                    f1 *= 0.25F;
                }
                this.setSpeed((float) this.getAttributeValue(Attributes.MOVEMENT_SPEED));
                super.travel(new Vec3(f, pTravelVector.y, f1));
                this.lerpSteps = 0;
                this.calculateEntityAnimation(false);
                return;
            }
        }
        if (this.clientStopMoving() && !this.isCharging()) {
            pTravelVector = new Vec3(0.0D, pTravelVector.y, 0.0D);
        }
        super.travel(pTravelVector);
    }

    public boolean clientStopMoving() {
        if (this.isSeated()) {
            return true;
        }
        if (this.level().isClientSide) {
            return this.clientStop;
        }
        return !this.isCurrentAnimation(IDLE);
    }

    public boolean isCharging() {
        return this.isCurrentAnimation(CHARGE) || this.isCurrentAnimation(CHARGE_LOOP)
                || this.isCurrentAnimation(CHARGE_PUNCH) || this.isCurrentAnimation(CHARGE_END);
    }

    @Override
    protected float nextStep() {
        return this.moveDist + 1.0F;
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new MonstrosityBodyRotControl(this);
    }

    public boolean isSeated() {
        return this.isSitting() || this.isCurrentAnimation(TO_SIT) || this.isCurrentAnimation(TO_STAND);
    }

    @Override
    protected float tickHeadTurn(float yRot, float animStep) {
        if (this.isSeated() && this.isAlive()) {
            this.yBodyRot = this.getYRot();
            this.yHeadRot = this.getYRot();
            return animStep;
        }
        return super.tickHeadTurn(yRot, animStep);
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        return new LargeMobNavigation(this, level);
    }

    @Override
    public void playAmbientSound() {
        if (!this.isActivating()) {
            super.playAmbientSound();
        }
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.GRAVE_MONSTROSITY_AMBIENT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.GRAVE_MONSTROSITY_HURT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.GRAVE_MONSTROSITY_DEATH.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSounds.GRAVE_MONSTROSITY_STEP.get(), 2.0F, 1.0F);
        CameraShake.cameraShake(this.level(), this.position(), 20.0F, 0.03F, 0, 20);
    }

    @Override
    protected float getSoundVolume() {
        return 3.0F;
    }

    @Override
    public void playSound(SoundEvent sound) {
        if (!this.isSilent()) {
            this.playSound(sound, this.getSoundVolume(), this.getVoicePitch());
        }
    }

    public boolean isActivating() {
        return this.hasPose(Pose.EMERGING);
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag dataTag) {
        if (reason == MobSpawnType.MOB_SUMMONED || reason == MobSpawnType.COMMAND) {
            this.setPose(Pose.EMERGING);
        }
        return super.finalizeSpawn(level, difficulty, reason, spawnData, dataTag);
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.isActivating();
    }

    @Override
    public boolean hasLineOfSight(Entity entity) {
        return !this.isActivating() && super.hasLineOfSight(entity);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this, this.hasPose(Pose.EMERGING) ? 1 : 0);
    }

    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        if (packet.getData() == 1) {
            this.setPose(Pose.EMERGING);
        }
    }

    @Override
    public int getMaxPoise() {
        return 1200;
    }

    @Override
    public int getPoiseRecover() {
        return 10;
    }

    @Override
    public int getPoise() {
        return this.poise;
    }

    @Override
    public void setPoise(int poise) {
        this.poise = poise;
    }

    @Override
    public int getPoiseCoolLength() {
        return MathHelper.secondsToTicks(5);
    }

    @Override
    public int getPoiseCool() {
        return this.poiseCool;
    }

    @Override
    public void setPoiseCool(int cool) {
        this.poiseCool = cool;
    }

    @Override
    protected boolean isAffectedByFluids() {
        return false;
    }

    public double canHurtRange(DamageSource source) {
        if (source.getEntity() != null) {
            return this.distanceTo(source.getEntity());
        } else if (source.getSourcePosition() != null) {
            return source.getSourcePosition().distanceTo(this.position());
        }
        return -1.0D;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.canHurtRange(source) > AttributesConfig.GaleMonstrosityHurtRange.get() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        boolean flag = super.hurt(source, amount);
        if (flag && !this.shouldStagger()) {
            this.addPoise(source, amount, AttributesConfig.GaleMonstrosityDamageCap.get().floatValue());
        }
        return flag;
    }

    @Override
    protected void actuallyHurt(DamageSource source, float amount) {
        MobUtil.bossHurt(this, source, amount, AttributesConfig.GaleMonstrosityDamageCap.get().floatValue());
    }

    @Override
    protected float getDamageAfterMagicAbsorb(DamageSource damageSource, float damage) {
        damage = super.getDamageAfterMagicAbsorb(damageSource, damage);
        if (damageSource.getEntity() == this) {
            damage = 0.0F;
        }
        if (damageSource.is(WIND_ATTACKS) || damageSource.is(STORM_ATTACKS)) {
            damage *= 0.25F;
        }
        return damage;
    }

    @Override
    public void die(DamageSource source) {
        this.deathRotation = this.getYRot();
        super.die(source);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= MathHelper.secondsToTicks(10)) {
            this.spawnAnim();
            this.remove(Entity.RemovalReason.KILLED);
        }
        this.setYRot(this.deathRotation);
        this.setYBodyRot(this.deathRotation);
    }

    public int getDeathTime() {
        return this.deathTime;
    }

    @Override
    public void handleDamageEvent(DamageSource source) {
        this.invulnerableTime = 20;
        this.hurtDuration = 10;
        this.hurtTime = this.hurtDuration;
        SoundEvent soundevent = this.getHurtSound(source);
        if (soundevent != null) {
            this.playSound(soundevent, this.getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
        }
        this.hurt(this.damageSources().generic(), 0.0F);
        this.lastDamageSource = source;
        this.lastDamageStamp = this.level().getGameTime();
    }

    @Override
    public void setAnimationState(int id) {
        this.entityData.set(ANIM_STATE, id);
    }

    @Override
    public int getAnimationState(String animation) {
        if (Objects.equals(animation, ACTIVATE)) {
            return 1;
        } else if (Objects.equals(animation, SUMMON)) {
            return 2;
        } else if (Objects.equals(animation, ATTACK_COMBO)) {
            return 3;
        } else if (Objects.equals(animation, ATTACK_COMBO_END)) {
            return 4;
        } else if (Objects.equals(animation, ATTACK_SWIPE)) {
            return 5;
        } else if (Objects.equals(animation, CHARGE)) {
            return 6;
        } else if (Objects.equals(animation, CHARGE_LOOP)) {
            return 7;
        } else if (Objects.equals(animation, CHARGE_PUNCH)) {
            return 8;
        } else if (Objects.equals(animation, CHARGE_END)) {
            return 9;
        } else if (Objects.equals(animation, PROJECTILE)) {
            return 10;
        } else if (Objects.equals(animation, CALL)) {
            return 11;
        } else if (Objects.equals(animation, STAGGERED)) {
            return 12;
        } else if (Objects.equals(animation, DEATH)) {
            return 13;
        } else if (Objects.equals(animation, TO_SIT)) {
            return 14;
        } else if (Objects.equals(animation, TO_STAND)) {
            return 15;
        } else if (Objects.equals(animation, SHOOT)) {
            return 16;
        } else if (Objects.equals(animation, SMASH)) {
            return 17;
        } else {
            return 0;
        }
    }

    @Override
    public List<AnimationState> getAllAnimations() {
        List<AnimationState> list = new ArrayList<>();
        list.add(this.activateAnimationState);
        list.add(this.idleAnimationState);
        list.add(this.summonAnimationState);
        list.add(this.attackComboAnimationState);
        list.add(this.attackComboEndAnimationState);
        list.add(this.attackSwipeAnimationState);
        list.add(this.chargeAnimationState);
        list.add(this.chargeLoopAnimationState);
        list.add(this.chargePunchAnimationState);
        list.add(this.chargeEndAnimationState);
        list.add(this.projectileAnimationState);
        list.add(this.callAnimationState);
        list.add(this.toSitAnimationState);
        list.add(this.toStandAnimationState);
        list.add(this.sitAnimationState);
        list.add(this.staggeredAnimationState);
        list.add(this.deathAnimationState);
        list.add(this.shootAnimationState);
        list.add(this.smashAnimationState);
        return list;
    }

    @Override
    public int getCurrentAnimation() {
        return this.entityData.get(ANIM_STATE);
    }

    @Override
    public boolean canAnimateMove() {
        return this.isCurrentAnimation(IDLE) && !this.isSitting();
    }

    public boolean isAttacking() {
        return !this.isCurrentAnimation(IDLE) && !this.isCurrentAnimation(TO_SIT) && !this.isCurrentAnimation(TO_STAND) && !this.isActivating() && !this.isDeadOrDying();
    }

    public boolean isSitting() {
        return this.entityData.get(SITTING);
    }

    public void setSitting(boolean sitting) {
        this.entityData.set(SITTING, sitting);
    }

    public boolean wantsToSit() {
        LivingEntity target = this.getTarget();
        return this.isStaying() && (target == null || !target.isAlive());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (SITTING.equals(accessor) && this.level().isClientSide && this.isCurrentAnimation(IDLE)) {
            if (this.isSitting()) {
                this.idleAnimationState.stop();
                this.sitAnimationState.startIfStopped(this.tickCount);
            } else {
                this.sitAnimationState.stop();
                if (!this.walkAnimation.isMoving()) {
                    this.idleAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        if (ANIM_STATE.equals(accessor) && this.level().isClientSide) {
            switch (this.entityData.get(ANIM_STATE)) {
                case 0:
                    if (this.isSitting()) {
                        this.sitAnimationState.startIfStopped(this.tickCount);
                    } else if (!this.walkAnimation.isMoving()) {
                        this.idleAnimationState.startIfStopped(this.tickCount);
                    }
                    this.stopMostAnimation(new AnimationState[]{this.idleAnimationState, this.sitAnimationState});
                    break;
                case 1:
                    this.activateAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.activateAnimationState);
                    break;
                case 2:
                    this.summonAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.summonAnimationState);
                    break;
                case 3:
                    this.attackComboAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackComboAnimationState);
                    break;
                case 4:
                    this.attackComboEndAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackComboEndAnimationState);
                    break;
                case 5:
                    this.attackSwipeAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackSwipeAnimationState);
                    break;
                case 6:
                    this.chargeAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargeAnimationState);
                    break;
                case 7:
                    this.chargeLoopAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargeLoopAnimationState);
                    break;
                case 8:
                    this.chargePunchAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargePunchAnimationState);
                    break;
                case 9:
                    this.chargeEndAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.chargeEndAnimationState);
                    break;
                case 10:
                    this.projectileAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.projectileAnimationState);
                    break;
                case 11:
                    this.callAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.callAnimationState);
                    break;
                case 12:
                    this.staggeredAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.staggeredAnimationState);
                    break;
                case 13:
                    this.deathAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.deathAnimationState);
                    break;
                case 14:
                    this.toSitAnimationState.start(this.tickCount);
                    this.walkAnimation.setSpeed(0.0F);
                    this.stopMostAnimation(this.toSitAnimationState);
                    break;
                case 15:
                    this.toStandAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.toStandAnimationState);
                    break;
                case 16:
                    this.shootAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.shootAnimationState);
                    break;
                case 17:
                    this.smashAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.smashAnimationState);
                    break;
                default:
                    break;
            }
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 6) {
            this.clientStop = true;
        } else if (id == 7) {
            this.clientStop = false;
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.isAlive() && !this.isPhase2() && this.getHealth() <= this.getMaxHealth() / 2.0F) {
            this.setPhase2(true);
        }
        if (this.isDeadOrDying()) {
            this.setAnimationState(DEATH);
            this.setYRot(this.deathRotation);
            this.setYBodyRot(this.deathRotation);
        }
        if (this.hasPose(Pose.EMERGING)) {
            ++this.activateTick;
            this.isSittingDown = 0;
            this.isStandingUp = 0;
            this.setAnimationState(ACTIVATE);
            if (this.activateTick == 1) {
                this.playSound(ModSounds.MONSTROSITY_SPAWN.get(), 10.0F, 1.0F);
            }
            if (this.activateTick == 46) {
                this.playSound(ModSounds.GRAVE_MONSTROSITY_AWAKEN.get(), 10.0F, 1.0F);
                CameraShake.cameraShake(this.level(), this.position(), 40.0F, 0.5F, 0, 20);
            }
            if (this.activateTick >= MathHelper.secondsToTicks(4.6F)) {
                this.setPose(Pose.STANDING);
            }
        } else if (this.isCurrentAnimation(ACTIVATE)) {
            this.setAnimationState(IDLE);
        }
        if (this.level().isClientSide) {
            this.idleAnimationState.animateWhen(this.isCurrentAnimation(IDLE) && !this.isSitting() && !this.walkAnimation.isMoving(), this.tickCount);
            this.sitAnimationState.animateWhen(this.isCurrentAnimation(IDLE) && this.isSitting(), this.tickCount);
        }
        if (!this.level().isClientSide && this.isAlive() && !this.isActivating()) {
            if (!this.isAttacking()) {
                this.level().broadcastEntityEvent(this, (byte) 7);
                if (this.isCurrentAnimation(TO_SIT)) {
                    this.stopForSitting();
                    if (--this.isSittingDown <= 0) {
                        this.setSitting(true);
                        this.setAnimationState(IDLE);
                    }
                } else if (this.isCurrentAnimation(TO_STAND)) {
                    if (--this.isStandingUp <= 0) {
                        this.setSitting(false);
                        this.setAnimationState(IDLE);
                    }
                } else if (this.wantsToSit() && !this.isSitting()) {
                    this.isSittingDown = SIT_DOWN_TICKS;
                    this.stopForSitting();
                    this.setAnimationState(TO_SIT);
                } else if (!this.wantsToSit() && this.isSitting()) {
                    this.isStandingUp = STAND_UP_TICKS;
                    this.setAnimationState(TO_STAND);
                } else if (!this.isCurrentAnimation(IDLE)) {
                    this.setAnimationState(IDLE);
                }
            } else {
                this.level().broadcastEntityEvent(this, (byte) 6);
                this.isSittingDown = 0;
                this.isStandingUp = 0;
                this.setSitting(false);
            }
            if (!this.isCurrentAnimation(STAGGERED)) {
                this.poiseTick();
            }
            if (MobsConfig.MonstrosityLeafBreak.get() && ForgeEventFactory.getMobGriefingEvent(this.level(), this)) {
                AABB aabb = this.getBoundingBox().inflate(0.2D);
                for (BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                    BlockState blockstate = this.level().getBlockState(blockpos);
                    if (blockstate.getBlock() instanceof LeavesBlock || blockstate.is(ModTags.Blocks.MONSTROSITY_BREAKS)) {
                        this.level().destroyBlock(blockpos, true, this);
                    }
                }
            }
            if (this.isAttacking()) {
                ++this.attackTick;
                this.level().broadcastEntityEvent(this, (byte) 6);
            } else {
                this.attackTick = 0;
                this.level().broadcastEntityEvent(this, (byte) 7);
            }
            if (this.chargeCool > 0) {
                --this.chargeCool;
            }
            if (this.summonCool > 0) {
                --this.summonCool;
            }
            this.attackAI();
        }
    }

    private void stopForSitting() {
        this.getMoveControl().strafe(0.0F, 0.0F);
        this.getNavigation().stop();
        this.setDeltaMovement(0.0D, this.getDeltaMovement().y, 0.0D);
    }

    public void attackAI() {
        if (this.level() instanceof ServerLevel serverLevel) {
            float attackDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
            float comboDamage = attackDamage * (20.0F / 16.0F);
            float swipeDamage = attackDamage * (30.0F / 16.0F);
            float chargeDamage = attackDamage * 2.0F;
            float chargeEndDamage = attackDamage * 3.0F;
            float hpMultiply = AttributesConfig.GaleMonstrosityHPPercentDamage.get().floatValue();
            if (this.isCurrentAnimation(STAGGERED)) {
                this.getNavigation().stop();
                this.getMoveControl().strafe(0.0F, 0.0F);
                if (this.attackTick == 52) {
                    this.playSound(ModSounds.GRAVE_MONSTROSITY_STAGGER_END.get());
                }
            }
            if (this.isCurrentAnimation(SUMMON)) {
                if (this.attackTick == 27) {
                    this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON.get());
                    CameraShake.cameraShake(this.level(), this.position(), 25.0F, 0.3F, 0, 20);
                }
                if (this.attackTick >= 27 && this.attackTick % 4 == 0 && this.summonCount < this.summonMax) {
                    GaleCube summoned = new GaleCube(ModEntityTypes.GALE_CUBE.get(), this.level());
                    BlockPos blockPos = this.blockPosition();
                    for (int i = 0; i < 16; ++i) {
                        blockPos = blockPos.offset(-16 + this.level().getRandom().nextInt(32), 0, -16 + this.level().random.nextInt(32));
                        Vec3 vec3 = Vec3.atBottomCenterOf(blockPos);
                        if (!this.level().noCollision(summoned, summoned.getBoundingBox().move(vec3)) || !BlockFinder.canSeeBlock(this, vec3)) {
                            continue;
                        }
                        summoned.setTrueOwner(this);
                        summoned.moveTo(vec3);
                        MobUtil.moveDownToGround(summoned);
                        summoned.setPersistenceRequired();
                        summoned.setPlaySummonParticles(false);
                        summoned.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(blockPos), MobSpawnType.MOB_SUMMONED, null, null);
                        summoned.setTarget(this.getTarget());
                        if (!this.level().addFreshEntity(summoned)) {
                            continue;
                        }
                        ServerParticleUtil.summonUndeadParticles(serverLevel, summoned, ISummonSpell.GEO_SUMMON, 16763392, 0xFFFF00);
                        ++this.summonCount;
                        break;
                    }
                }
                if (this.attackTick == 55) {
                    this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_END.get());
                }
            }
            if (this.isCurrentAnimation(ATTACK_COMBO)) {
                if (this.attackTick == 14 || this.attackTick == 35) {
                    MobUtil.mcd2Dash(this, 50.0F);
                }
                if (this.attackTick == 18 || this.attackTick == 37) {
                    MobUtil.meleeConeAttack(this, 6.0F * 1.2F, 120.0F - 30.0F, 2.5F * 1.2F, comboDamage, hpMultiply, 100, this.getServantAttack(), 1000.0F, 20.0F, this::lessInvul);
                }
                if (this.attackTick == 29) {
                    this.playSound(ModSounds.GRAVE_MONSTROSITY_ATTACK_COMBO_END.get());
                }
            }
            if (this.isCurrentAnimation(ATTACK_SWIPE)) {
                if (this.attackTick == 2) {
                    this.playSound(ModSounds.GRAVE_MONSTROSITY_ATTACK_SWIPE.get());
                }
                if (this.attackTick == 22) {
                    MobUtil.mcd2Dash(this, 50.0F);
                }
                if (this.attackTick == 23) {
                    MobUtil.meleeConeAttack(this, 8.0F * 1.2F, 60.0F, 2.5F * 1.2F, swipeDamage, hpMultiply, 100, this.getServantAttack(), 1600.0F, 30.0F, this::lessInvul);
                    if (this.isPhase2()) {
                        this.doSwipeThunder(attackDamage);
                    }
                }
            }
            if (this.isCurrentAnimation(CHARGE_LOOP)) {
                if (this.horizontalCollision) {
                    this.chubu = true;
                }
                DamageSource damageSource = this.getServantAttack();
                for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(1.5F), target -> target != this && target.isAlive() && target.isAttackable() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target))) {
                    if (!MobUtil.areAllies(this, target)) {
                        boolean blocked = target.isDamageSourceBlocked(damageSource);
                        if (target.hurt(damageSource, chargeDamage + (target.getMaxHealth() * hpMultiply))) {
                            MobUtil.mcd2Knockback(this, target, 4000.0F, 20.0F);
                            if (target.isAlive()) {
                                this.chargeStun(target);
                            }
                        }
                        if (blocked) {
                            MobUtil.disableShield(target, 100);
                        }
                    }
                }
            }
            if (this.isCurrentAnimation(CHARGE_PUNCH)) {
                if (this.attackTick == 45) {
                    MobUtil.mcd2Dash(this, 250.0F);
                }
                if (this.attackTick == 48) {
                    MobUtil.meleeConeAttack(this, 6.0F * 1.2F, 120.0F - 30.0F, (2.0F * 1.2F) + 3.0F, chargeEndDamage, hpMultiply, 100, this.getServantAttack(), 2000.0F, 35.0F, null);
                    if (this.isPhase2()) {
                        this.doPunchThunder(attackDamage);
                    } else {
                        this.doPunchWind(chargeEndDamage);
                    }
                }
            }
        }
    }

    public void chargeStun(Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            livingEntity.addEffect(new MobEffectInstance(GoetyEffects.STUNNED.get(), 30, 0, false, false), this);
        }
    }

    private void doPunchWind(float chargeEndDamage) {
        RazorWind razorWind = new RazorWind(this.level(), this);
        razorWind.setPos(this.getEyePosition());
        razorWind.slash(this.getLookAngle(), 2.0D);
        razorWind.setRadius(1.3F);
        razorWind.setMaxRadius(razorWind.getMaxRadius() + 1.0F);
        razorWind.setDamage(chargeEndDamage * 0.5F);
        razorWind.setMaxLifeSpan(40);
        this.level().addFreshEntity(razorWind);
        this.playSound(ModSounds.WIND.get(), 2.0F, 1.5F);
    }

    private void doPunchThunder(float trapDamage) {
        for (int line = -1; line <= 1; ++line) {
            float lineYaw = this.getYRot() + line * 20.0F;
            for (int i = 0; i < 10; ++i) {
                Vec3 dir = MobUtil.calculateViewVector(0.0F, lineYaw);
                Vec3 pos = this.position().add(dir.scale(4.0D + i * 2.0D));
                this.spawnLightningTrap(pos.x, this.getY(), pos.z, trapDamage);
            }
        }
    }

    private void doSwipeThunder(float trapDamage) {
        for (int ring = 0; ring < 2; ++ring) {
            double dist = ring == 0 ? 6.0D : 10.0D;
            for (int i = 0; i < 10; ++i) {
                float offset = -60.0F + 120.0F * i / 9.0F;
                Vec3 dir = MobUtil.calculateViewVector(0.0F, this.getYRot() + offset);
                Vec3 pos = this.position().add(dir.scale(dist));
                this.spawnLightningTrap(pos.x, this.getY(), pos.z, trapDamage);
            }
        }
    }

    private void spawnLightningTrap(double x, double y, double z, float damage) {
        MagicLightningTrap trap = new MagicLightningTrap(this.level(), x, y, z);
        trap.setOwner(this);
        trap.setDuration(40);
        trap.setDamage(damage);
        trap.setRadius(1.5F);
        MobUtil.moveDownToGround(trap);
        this.level().addFreshEntity(trap);
    }

    public void lessInvul(Entity entity) {
        entity.invulnerableTime = 10;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide && this.getTrueOwner() != null && player == this.getTrueOwner()) {
            if (player.getMainHandItem().isEmpty()) {
                if (this.getFirstPassenger() != null && this.getFirstPassenger() != player) {
                    this.getFirstPassenger().stopRiding();
                    return InteractionResult.SUCCESS;
                }
                if (!(player.getItemInHand(hand).getItem() instanceof IWand)) {
                    this.doPlayerRide(player);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    public static class MonstrosityAttackGoal extends Goal {
        protected final GaleMonstrosity entity;
        protected final int currentAttackType;
        protected final int attackType;
        protected final int attackEndType;
        protected final int attackMaxTick;
        protected final int attackSeeTick;
        protected final float attackOuterRange;
        protected final float attackRange;

        public MonstrosityAttackGoal(GaleMonstrosity entity, int currentAttackType, int attackType, int attackEndType, int attackMaxTick, int attackSeeTick, float attackOuterRange, float attackRange) {
            this.entity = entity;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
            this.currentAttackType = currentAttackType;
            this.attackType = attackType;
            this.attackEndType = attackEndType;
            this.attackMaxTick = attackMaxTick;
            this.attackSeeTick = attackSeeTick;
            this.attackOuterRange = attackOuterRange;
            this.attackRange = attackRange;
        }

        public MonstrosityAttackGoal(GaleMonstrosity entity, String currentAttackType, String attackType, String attackEndType, int attackMaxTick, int attackSeeTick, float attackOuterRange, float attackRange) {
            this(entity, entity.getAnimationState(currentAttackType), entity.getAnimationState(attackType), entity.getAnimationState(attackEndType), attackMaxTick, attackSeeTick, attackOuterRange, attackRange);
        }

        @Override
        public boolean canUse() {
            LivingEntity target = this.entity.getTarget();
            return target != null
                    && target.isAlive()
                    && (this.attackRange <= 0.0F || this.entity.distanceTo(target) < this.attackRange)
                    && (this.attackOuterRange <= 0.0F || this.entity.distanceTo(target) >= this.attackOuterRange)
                    && !this.entity.isSitting()
                    && this.entity.getCurrentAnimation() == this.currentAttackType;
        }

        @Override
        public boolean canContinueToUse() {
            return this.entity.getCurrentAnimation() == this.attackType && this.entity.attackTick <= this.attackMaxTick;
        }

        @Override
        public void start() {
            this.entity.setAnimationState(this.attackType);
            this.entity.getNavigation().stop();
        }

        @Override
        public void stop() {
            this.entity.setAnimationState(this.attackEndType);
            LivingEntity target = this.entity.getTarget();
            if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                this.entity.setTarget(null);
            }
            this.entity.getNavigation().stop();
            if (this.entity.getTarget() == null) {
                this.entity.setAggressive(false);
            }
            this.entity.attackTick = 0;
        }

        @Override
        public void tick() {
            LivingEntity target = this.entity.getTarget();
            if (this.entity.attackTick < this.attackSeeTick && target != null) {
                MobUtil.instaLook(this.entity, target);
            } else {
                this.entity.setYRot(this.entity.yRotO);
            }
            this.entity.getNavigation().stop();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    public static class ChaseGoal extends Goal {
        public GaleMonstrosity monstrosity;
        public Path path;
        public double pathedTargetX;
        public double pathedTargetY;
        public double pathedTargetZ;
        public int ticksUntilNextPathRecalculation;
        public int ticksUntilNextAttack;
        public long lastCanUseCheck;
        public int failedPathFindingPenalty = 0;
        public boolean canPenalize = false;

        public ChaseGoal(GaleMonstrosity monstrosity) {
            this.monstrosity = monstrosity;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            long i = this.monstrosity.level().getGameTime();
            if (i - this.lastCanUseCheck < 20L) {
                return false;
            } else {
                this.lastCanUseCheck = i;
                LivingEntity livingentity = this.monstrosity.getTarget();
                if (livingentity == null) {
                    return false;
                } else if (!livingentity.isAlive()) {
                    return false;
                } else {
                    if (this.canPenalize) {
                        if (--this.ticksUntilNextPathRecalculation <= 0) {
                            this.path = this.monstrosity.getNavigation().createPath(livingentity, 0);
                            this.ticksUntilNextPathRecalculation = 4 + this.monstrosity.getRandom().nextInt(7);
                            return this.path != null;
                        } else {
                            return true;
                        }
                    }
                    this.path = this.monstrosity.getNavigation().createPath(livingentity, 0);
                    if (this.path != null) {
                        return true;
                    } else {
                        return this.getAttackReachSqr(livingentity) >= this.monstrosity.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ());
                    }
                }
            }
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (livingentity == null) {
                return false;
            } else if (!livingentity.isAlive()) {
                return false;
            } else if (!this.monstrosity.isWithinRestriction(livingentity.blockPosition())) {
                return false;
            } else {
                return EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity);
            }
        }

        @Override
        public void start() {
            this.monstrosity.getNavigation().moveTo(this.path, 1.0);
            this.monstrosity.setAggressive(true);
            this.ticksUntilNextPathRecalculation = 0;
            this.ticksUntilNextAttack = 0;
        }

        @Override
        public void stop() {
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity)) {
                this.monstrosity.setTarget(null);
            }
            this.monstrosity.setAggressive(false);
            this.monstrosity.getNavigation().stop();
        }

        @Override
        public void tick() {
            LivingEntity livingentity = this.monstrosity.getTarget();
            if (livingentity != null) {
                this.monstrosity.getLookControl().setLookAt(livingentity, 30.0F, 30.0F);
                double d0 = this.monstrosity.getPerceivedTargetDistanceSquareForMeleeAttack(livingentity);
                this.ticksUntilNextPathRecalculation = Math.max(this.ticksUntilNextPathRecalculation - 1, 0);
                if (this.monstrosity.getSensing().hasLineOfSight(livingentity) && this.ticksUntilNextPathRecalculation <= 0 && (this.pathedTargetX == 0.0D && this.pathedTargetY == 0.0D && this.pathedTargetZ == 0.0D || livingentity.distanceToSqr(this.pathedTargetX, this.pathedTargetY, this.pathedTargetZ) >= 1.0D || this.monstrosity.getRandom().nextFloat() < 0.05F)) {
                    this.pathedTargetX = livingentity.getX();
                    this.pathedTargetY = livingentity.getY();
                    this.pathedTargetZ = livingentity.getZ();
                    this.ticksUntilNextPathRecalculation = 4 + this.monstrosity.getRandom().nextInt(7);
                    if (this.canPenalize) {
                        this.ticksUntilNextPathRecalculation += this.failedPathFindingPenalty;
                        if (this.monstrosity.getNavigation().getPath() != null) {
                            Node finalPathPoint = this.monstrosity.getNavigation().getPath().getEndNode();
                            if (finalPathPoint != null && livingentity.distanceToSqr(finalPathPoint.x, finalPathPoint.y, finalPathPoint.z) < 1) {
                                this.failedPathFindingPenalty = 0;
                            } else {
                                this.failedPathFindingPenalty += 10;
                            }
                        } else {
                            this.failedPathFindingPenalty += 10;
                        }
                    }
                    if (d0 > 1024.0D) {
                        this.ticksUntilNextPathRecalculation += 10;
                    } else if (d0 > 256.0D) {
                        this.ticksUntilNextPathRecalculation += 5;
                    }
                    if (!this.monstrosity.getNavigation().moveTo(livingentity, 1.0)) {
                        this.ticksUntilNextPathRecalculation += 15;
                    }
                    this.ticksUntilNextPathRecalculation = this.adjustedTickDelay(this.ticksUntilNextPathRecalculation);
                }
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        protected double getAttackReachSqr(LivingEntity target) {
            return this.monstrosity.getBbWidth() * 2.0F * this.monstrosity.getBbWidth() * 2.0F + target.getBbWidth();
        }
    }
}
