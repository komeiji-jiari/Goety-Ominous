package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.client.particles.WindBlowParticleOption;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.mobs.BreezeServant;
import com.qiuyue.goetyominous.common.entities.projectile.AbstractWindCharge;
import com.qiuyue.goetyominous.common.entities.projectile.HurricaneCyclone;
import com.qiuyue.goetyominous.common.entities.projectile.HurricanePunch;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import com.qiuyue.goetyominous.common.init.ModSounds;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.utils.LongJumpUtil;
import com.qiuyue.goetyominous.utils.ProjectileDeflection;
import com.qiuyue.goetyominous.utils.ProjectileDeflector;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractHurricane extends Summoned implements ProjectileDeflector {
    private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> OMINOUS_BUFFED = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.BOOLEAN);
    public static final int ANIM_NONE = 0;
    public static final int ANIM_IDLE = 1;
    public static final int ANIM_PUNCH = 2;
    public static final int ANIM_CYCLONE = 3;
    public static final int ANIM_STOMP = 4;
    public static final int ANIM_DEATH = 5;
    public static final int DEATH_DURATION = 60;
    private static final float SMASH_RADIUS = 3.5F;
    private static final float SMASH_KNOCKBACK_POWER = 0.7F;
    private static final float VOICE_VOLUME = 1.4F;
    private static final float VOICE_PITCH = 0.45F;
    private static final int WHIRL_SOUND_FREQUENCY_MIN = 1;
    private static final int WHIRL_SOUND_FREQUENCY_MAX = 80;
    private static final int IDLE_PARTICLES_AMOUNT = 1;
    private static final int JUMP_TRAIL_PARTICLES_AMOUNT = 3;
    private static final int JUMP_TRAIL_DURATION_TICKS = 5;
    private static final int WIND_BURST_PARTICLES_AMOUNT = 16;
    private static final int WIND_BURST_VISUAL_COOLDOWN = 4;
    private static final float FALL_DISTANCE_SOUND_TRIGGER_THRESHOLD = 3.0F;
    private static final int MAX_HEAD_Y_ROT = 30;
    private static final int HEAD_ROT_SPEED = 25;
    private static final ProjectileDeflection PROJECTILE_DEFLECTION = (projectile, entity, random) -> {
        entity.level().playSound(null, entity, ModSounds.BREEZE_DEFLECT.get(), entity.getSoundSource(), 1.2F, 0.6F);
        ProjectileDeflection.REVERSE.deflect(projectile, entity, random);
    };

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState punchAnimationState = new AnimationState();
    public final AnimationState cycloneAnimationState = new AnimationState();
    public final AnimationState stompAnimationState = new AnimationState();
    public final AnimationState deathAnimationState = new AnimationState();
    private int punchCooldown;
    private int stormCooldown;
    private int jumpCooldown;
    private int windBurstCooldown;
    private int soundTick;
    private int jumpTrailTicks;
    private boolean jumpActive;
    @Nullable
    private Vec3 retreatFrom;
    @Nullable
    private BlockState goetyominous$inBlockState;
    private float deathRotation;

    public AbstractHurricane(EntityType<? extends Owned> type, Level level) {
        super(type, level);
        this.setMaxUpStep(2.0F);
        this.setPathfindingMalus(BlockPathTypes.TRAPDOOR, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, -1.0F);
    }

    @Override
    public void followGoal() {
        this.goalSelector.addGoal(5, new Summoned.FollowOwnerGoal<>(this, 0.6D, 10.0F, 2.0F));
    }

    @Override
    public double getCommandSpeed() {
        return 0.6D;
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 3.0F;
    }

    @Override
    public int getMaxHeadYRot() {
        return MAX_HEAD_Y_ROT;
    }

    @Override
    public int getHeadRotSpeed() {
        return HEAD_ROT_SPEED;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new DivineStormGoal());
        this.goalSelector.addGoal(2, new ZoomPunchGoal());
        this.goalSelector.addGoal(3, new SmashJumpGoal());
        this.goalSelector.addGoal(4, new KeepDistanceGoal());
        this.goalSelector.addGoal(7, new Summoned.WanderGoal<>(this, 0.6D, 0.0F));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers());
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.63D)
                .add(Attributes.MAX_HEALTH, AttributesConfig.HurricaneHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.HurricaneArmor.get())
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.HurricanePunchDamage.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.HurricaneHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.HurricaneArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.HurricanePunchDamage.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIM_STATE, ANIM_NONE);
        this.entityData.define(OMINOUS_BUFFED, false);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (ANIM_STATE.equals(accessor) && this.level().isClientSide) {
            switch (this.entityData.get(ANIM_STATE)) {
                case ANIM_IDLE -> this.startAnimation(this.idleAnimationState);
                case ANIM_PUNCH -> this.startAnimation(this.punchAnimationState);
                case ANIM_CYCLONE -> this.startAnimation(this.cycloneAnimationState);
                case ANIM_STOMP -> this.startAnimation(this.stompAnimationState);
                case ANIM_DEATH -> this.startAnimation(this.deathAnimationState);
                default -> this.startAnimation(null);
            }
        }
        super.onSyncedDataUpdated(accessor);
    }

    private void startAnimation(@Nullable AnimationState state) {
        for (AnimationState other : List.of(this.idleAnimationState, this.punchAnimationState, this.cycloneAnimationState, this.stompAnimationState, this.deathAnimationState)) {
            if (other != state) {
                other.stop();
            }
        }
        if (state != null) {
            state.startIfStopped(this.tickCount);
        }
    }

    public void setAnimationState(int id) {
        this.entityData.set(ANIM_STATE, id);
    }

    public int getAnimationState() {
        return this.entityData.get(ANIM_STATE);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PunchCool", this.punchCooldown);
        tag.putInt("StormCool", this.stormCooldown);
        tag.putInt("JumpCool", this.jumpCooldown);
        tag.putBoolean("OminousBuffed", this.entityData.get(OMINOUS_BUFFED));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.punchCooldown = tag.getInt("PunchCool");
        this.stormCooldown = tag.getInt("StormCool");
        this.jumpCooldown = tag.getInt("JumpCool");
        this.entityData.set(OMINOUS_BUFFED, tag.getBoolean("OminousBuffed"));
    }

    public boolean isOminousBuffed() {
        return this.entityData.get(OMINOUS_BUFFED);
    }

    public void setOminousBuffed(boolean buffed) {
        this.entityData.set(OMINOUS_BUFFED, buffed);
    }

    @Override
    public int xpReward() {
        return 40;
    }

    public float getPunchDamage() {
        return (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    public float getSmashDamage() {
        return AttributesConfig.HurricaneSmashDamage.get().floatValue();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isDeadOrDying()) {
            this.setYRot(this.deathRotation);
            this.setYBodyRot(this.deathRotation);
        }
        if (this.level().isClientSide && this.isAlive()) {
            if (this.jumpActive && !this.onGround()) {
                this.emitJumpTrailParticles();
            } else {
                this.resetJumpTrail();
                this.emitGroundParticles(IDLE_PARTICLES_AMOUNT);
            }
            if (--this.soundTick <= 0) {
                this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), ModSounds.BREEZE_WHIRL.get(), this.getSoundSource(), this.getSoundVolume() * 0.8F, this.getVoicePitch(), false);
                this.soundTick = Mth.randomBetweenInclusive(this.random, WHIRL_SOUND_FREQUENCY_MIN, WHIRL_SOUND_FREQUENCY_MAX);
            }
            if (this.random.nextInt(4) == 0) {
                this.level().addParticle(ParticleTypes.CLOUD, this.getRandomX(0.6D), this.getY() + this.random.nextDouble() * 0.6D, this.getRandomZ(0.6D), 0.0D, 0.02D, 0.0D);
            }
            if (this.isOminousBuffed()) {
                this.emitOminousParticles();
            }
        }
    }

    public void emitOminousParticles() {
        int amount = this.random.nextInt(1, 2);
        for (int i = 0; i < amount; i++) {
            double angle = this.random.nextDouble() * Math.PI * 2.0D;
            double radius = 0.4D + this.random.nextDouble() * 0.4D;
            double x = this.getX() + Math.cos(angle) * radius;
            double y = this.getY() + this.random.nextDouble() * this.getBbHeight();
            double z = this.getZ() + Math.sin(angle) * radius;
            double speed = 0.04D + this.random.nextDouble() * 0.04D;
            this.level().addParticle(ModParticleTypes.TRIAL_OMEN.get(), x, y, z,
                    -Math.sin(angle) * speed, 0.02D + this.random.nextDouble() * 0.03D, Math.cos(angle) * speed);
        }
    }

    @Override
    public void baseTick() {
        this.goetyominous$inBlockState = null;
        super.baseTick();
    }

    public BlockState getInBlockState() {
        if (this.goetyominous$inBlockState == null) {
            this.goetyominous$inBlockState = this.level().getBlockState(this.blockPosition());
        }
        return this.goetyominous$inBlockState;
    }

    public void emitGroundParticles(int amount) {
        if (!this.isPassenger()) {
            Vec3 center = this.getBoundingBox().getCenter();
            Vec3 pos = new Vec3(center.x, this.position().y, center.z);
            BlockState blockstate = !this.getInBlockState().isAir() ? this.getInBlockState() : this.getBlockStateOn();
            if (blockstate.getRenderShape() != RenderShape.INVISIBLE) {
                for (int i = 0; i < amount; i++) {
                    this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockstate), pos.x, pos.y, pos.z, 0.0D, 0.0D, 0.0D);
                }
            }
        }
    }

    public void emitJumpTrailParticles() {
        if (++this.jumpTrailTicks > JUMP_TRAIL_DURATION_TICKS) {
            return;
        }
        BlockState blockstate = !this.getInBlockState().isAir() ? this.getInBlockState() : this.getBlockStateOn();
        Vec3 pos = this.position().add(this.getDeltaMovement()).add(0.0D, 0.1D, 0.0D);
        for (int i = 0; i < JUMP_TRAIL_PARTICLES_AMOUNT; i++) {
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockstate), pos.x, pos.y, pos.z, 0.0D, 0.0D, 0.0D);
        }
    }

    public void resetJumpTrail() {
        this.jumpTrailTicks = 0;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            if (this.punchCooldown > 0) {
                --this.punchCooldown;
            }
            if (this.stormCooldown > 0) {
                --this.stormCooldown;
            }
            if (this.jumpCooldown > 0) {
                --this.jumpCooldown;
            }
            if (this.windBurstCooldown > 0) {
                --this.windBurstCooldown;
            }
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return super.isInvulnerableTo(source)
                || source.getEntity() instanceof BreezeServant
                || source.getEntity() instanceof AbstractHurricane
                || source.getDirectEntity() instanceof AbstractArrow
                || source.is(AbstractWindCharge.WIND_CHARGE_DAMAGE_TYPE)
                || source.is(DamageTypeTags.IS_FALL);
    }

    @Override
    public ProjectileDeflection deflection(Projectile projectile) {
        if (!(projectile instanceof AbstractWindCharge)) {
            return this.getType().is(com.qiuyue.goetyominous.common.init.ModTags.DEFLECTS_PROJECTILES) ? PROJECTILE_DEFLECTION : ProjectileDeflection.NONE;
        }
        return ProjectileDeflection.NONE;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !this.level().isClientSide && this.isAlive() && amount > 0.0F) {
            this.windBurst(amount);
            if (this.getTarget() != null && this.getAnimationState() == ANIM_NONE && !this.jumpActive && source.getEntity() != null && source.getEntity() != this) {
                this.retreatFrom = source.getEntity().position();
            }
        }
        return hurt;
    }

    private void windBurst(float amount) {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        double strength = Mth.clamp(0.4D + amount * 0.08D, 0.4D, 2.5D);
        double radius = Mth.clamp(2.5D + amount * 0.1D, 2.5D, 6.0D);
        for (Entity entity : this.level().getEntities(this, this.getBoundingBox().inflate(radius))) {
            if (entity instanceof LivingEntity living && living.isAlive() && !living.isSpectator() && !(entity instanceof AbstractHurricane)
                    && !MobUtil.areAllies(this, living) && !entity.getType().is(ModTags.EntityTypes.UNBLOWABLE_ENTITIES)
                    && this.distanceTo(entity) <= radius) {
                MobUtil.knockBack(entity, this, strength, 0.15D * strength, strength);
            }
        }
        if (this.windBurstCooldown > 0) {
            return;
        }
        this.windBurstCooldown = WIND_BURST_VISUAL_COOLDOWN;
        double y = this.getY(0.5D);
        for (int i = 0; i < WIND_BURST_PARTICLES_AMOUNT; i++) {
            float angle = this.random.nextFloat() * (float) Math.PI * 2.0F;
            double velocity = 0.3D + this.random.nextDouble() * 0.3D * strength;
            int width = this.random.nextIntBetweenInclusive(1, 4);
            float height = this.random.nextFloat() * 0.5F;
            serverLevel.sendParticles(new WindBlowParticleOption(ColorUtil.WHITE, width, height),
                    this.getX() + Mth.cos(angle) * 0.8D, y + this.random.nextGaussian() * 0.6D, this.getZ() + Mth.sin(angle) * 0.8D,
                    0, Mth.cos(angle) * velocity, 0.02D, Mth.sin(angle) * velocity, 1.0D);
        }
        serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_SMALL.get(), this.getX(), y, this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.BREEZE_WIND_CHARGE_BURST.get(), this.getSoundSource(), 0.8F, 0.7F);
    }

    @Override
    protected float getSoundVolume() {
        return VOICE_VOLUME;
    }

    @Override
    public float getVoicePitch() {
        return (this.random.nextFloat() - this.random.nextFloat()) * 0.1F + VOICE_PITCH;
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.onGround() ? ModSounds.BREEZE_IDLE_GROUND.get() : ModSounds.BREEZE_IDLE_AIR.get();
    }

    @Override
    public void playAmbientSound() {
        if (this.getTarget() == null || !this.onGround()) {
            SoundEvent sound = this.getAmbientSound();
            if (sound != null) {
                this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), sound, this.getSoundSource(), 1.0F, 1.0F, false);
            }
        }
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.BREEZE_HURT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.BREEZE_DEATH.get();
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.EVENTS;
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        if (fallDistance > FALL_DISTANCE_SOUND_TRIGGER_THRESHOLD) {
            this.playVoice(ModSounds.BREEZE_LAND.get(), 1.5F);
        }
        return super.causeFallDamage(fallDistance, multiplier, source);
    }

    private void playVoice(SoundEvent sound, float volumeScale) {
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), sound, this.getSoundSource(), this.getSoundVolume() * volumeScale, this.getVoicePitch());
    }

    @Override
    public void die(DamageSource cause) {
        this.deathRotation = this.getYRot();
        this.setAnimationState(ANIM_DEATH);
        this.haltMovement();
        super.die(cause);
    }

    private void haltMovement() {
        this.setDiscardFriction(false);
        this.getNavigation().stop();
        this.setDeltaMovement(0.0D, Math.min(this.getDeltaMovement().y, 0.0D), 0.0D);
        this.hasImpulse = true;
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        this.haltMovement();
        if (this.deathTime >= DEATH_DURATION && !this.level().isClientSide && !this.isRemoved()) {
            if (this.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY(0.5D), this.getZ(), 40, 0.8D, 1.2D, 0.8D, 0.05D);
                serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_LARGE.get(), this.getX(), this.getY(), this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
            this.remove(Entity.RemovalReason.KILLED);
        }
        this.setYRot(this.deathRotation);
        this.setYBodyRot(this.deathRotation);
    }

    public float getDeathFade(float partialTicks) {
        if (this.deathTime <= 0) {
            return 1.0F;
        }
        return Mth.clamp(1.0F - ((float) this.deathTime + partialTicks) / (float) DEATH_DURATION, 0.0F, 1.0F);
    }

    public boolean hasLineOfSight(Vec3 pos) {
        Vec3 from = this.getEyePosition();
        return pos.distanceTo(from) <= 50.0D
                && this.level().clip(new ClipContext(from, pos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
    }

    private boolean canSmash(LivingEntity entity) {
        if (entity == this || !entity.isAlive() || entity.isSpectator() || entity instanceof AbstractHurricane) {
            return false;
        }
        if (MobUtil.areAllies(this, entity)) {
            return false;
        }
        return !(entity instanceof Enemy) || entity == this.getTarget();
    }

    private void smash() {
        this.level().levelEvent(2013, this.getOnPos(), 750);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.MACE_SMASH_GROUND_HEAVY.get(), this.getSoundSource(), 1.6F, 0.8F);
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_LARGE.get(), this.getX(), this.getY(), this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
        float damage = this.getSmashDamage();
        for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(SMASH_RADIUS), this::canSmash)) {
            double distance = entity.distanceTo(this);
            if (distance > SMASH_RADIUS) {
                continue;
            }
            entity.hurt(this.damageSources().mobAttack(this), damage);
            Vec3 away = new Vec3(entity.getX() - this.getX(), 0.0D, entity.getZ() - this.getZ());
            if (away.lengthSqr() < 1.0E-4D) {
                away = new Vec3(0.0D, 0.0D, 1.0D);
            }
            double power = (SMASH_RADIUS - distance) * SMASH_KNOCKBACK_POWER;
            Vec3 push = away.normalize().scale(power);
            MobUtil.push(entity, push.x, SMASH_KNOCKBACK_POWER, push.z);
        }
    }

    class ZoomPunchGoal extends Goal {
        private static final int AIM_TICKS = 13;
        private static final int LAUNCH_TICK = 15;
        private static final int DURATION = 25;
        private static final double MIN_RANGE_SQR = 3.0D * 3.0D;
        private static final double MAX_RANGE_SQR = 14.0D * 14.0D;
        private static final double HAND_BELOW_EYE = 0.25D;
        private static final double HAND_FORWARD = 1.2D;
        private int timer;
        @Nullable
        private Vec3 aim;

        ZoomPunchGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null || !target.isAlive() || AbstractHurricane.this.punchCooldown > 0 || !AbstractHurricane.this.onGround()
                    || AbstractHurricane.this.getAnimationState() != ANIM_NONE) {
                return false;
            }
            double distance = AbstractHurricane.this.distanceToSqr(target);
            return distance > MIN_RANGE_SQR && distance < MAX_RANGE_SQR && AbstractHurricane.this.hasLineOfSight(target.position());
        }

        @Override
        public boolean canContinueToUse() {
            return this.timer < DURATION && AbstractHurricane.this.getTarget() != null;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            this.timer = 0;
            this.aim = null;
            AbstractHurricane.this.getNavigation().stop();
            AbstractHurricane.this.setAnimationState(ANIM_PUNCH);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_INHALE.get(), 1.0F);
        }

        @Override
        public void tick() {
            ++this.timer;
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null) {
                return;
            }
            if (this.timer <= AIM_TICKS) {
                this.aim = this.predict(target);
                AbstractHurricane.this.lookAt(EntityAnchorArgument.Anchor.EYES, this.aim);
                AbstractHurricane.this.yBodyRot = AbstractHurricane.this.getYRot();
                AbstractHurricane.this.yHeadRot = AbstractHurricane.this.getYRot();
            }
            if (this.timer == LAUNCH_TICK && this.aim != null) {
                this.launch();
            }
        }

        private Vec3 predict(LivingEntity target) {
            double distance = target.distanceTo(AbstractHurricane.this);
            int flightTicks = (LAUNCH_TICK - this.timer) + Mth.ceil(distance / HurricanePunch.SPEED);
            Vec3 motion = target.getDeltaMovement();
            if (target.onGround()) {
                motion = new Vec3(motion.x, 0.0D, motion.z);
            }
            return target.position().add(motion.scale(flightTicks)).add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
        }

        private void launch() {
            Vec3 origin = new Vec3(AbstractHurricane.this.getX(), AbstractHurricane.this.getEyeY() - HAND_BELOW_EYE, AbstractHurricane.this.getZ());
            Vec3 direction = this.aim.subtract(origin).normalize();
            origin = origin.add(direction.scale(HAND_FORWARD));
            HurricanePunch punch = new HurricanePunch(AbstractHurricane.this.level(), AbstractHurricane.this, AbstractHurricane.this.getPunchDamage());
            punch.setPos(origin);
            punch.setDeltaMovement(direction.scale(HurricanePunch.SPEED));
            AbstractHurricane.this.level().addFreshEntity(punch);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_SHOOT.get(), 1.2F);
            AbstractHurricane.this.level().playSound(null, AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), ModSounds.MACE_SMASH_AIR.get(), AbstractHurricane.this.getSoundSource(), 1.5F, 0.6F);
        }

        @Override
        public void stop() {
            AbstractHurricane.this.setAnimationState(ANIM_NONE);
            AbstractHurricane.this.punchCooldown = 40 + AbstractHurricane.this.random.nextInt(30);
            this.aim = null;
        }
    }

    class DivineStormGoal extends Goal {
        private static final int SPAWN_TICK = 5;
        private static final int LAUNCH_TICK = 30;
        private static final int DURATION = 37;
        private static final double MIN_RANGE_SQR = 5.0D * 5.0D;
        private static final double MAX_RANGE_SQR = 24.0D * 24.0D;
        private static final float CYCLONE_SIZE = 2.0F;
        private static final int CYCLONE_LIFE = 150;
        private int timer;
        @Nullable
        private HurricaneCyclone cyclone;

        DivineStormGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null || !target.isAlive() || AbstractHurricane.this.stormCooldown > 0 || !AbstractHurricane.this.onGround()
                    || AbstractHurricane.this.getAnimationState() != ANIM_NONE) {
                return false;
            }
            double distance = AbstractHurricane.this.distanceToSqr(target);
            return distance > MIN_RANGE_SQR && distance < MAX_RANGE_SQR && AbstractHurricane.this.hasLineOfSight(target.position());
        }

        @Override
        public boolean canContinueToUse() {
            return this.timer < DURATION && AbstractHurricane.this.getTarget() != null;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            this.timer = 0;
            this.cyclone = null;
            AbstractHurricane.this.getNavigation().stop();
            AbstractHurricane.this.setAnimationState(ANIM_CYCLONE);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_CHARGE.get(), 1.5F);
        }

        private Vec3 anchor() {
            return new Vec3(AbstractHurricane.this.getX(), AbstractHurricane.this.getY() + AbstractHurricane.this.getBbHeight() + 0.2D, AbstractHurricane.this.getZ());
        }

        @Override
        public void tick() {
            ++this.timer;
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target != null) {
                AbstractHurricane.this.getLookControl().setLookAt(target, 30.0F, 30.0F);
            }
            Vec3 anchor = this.anchor();
            if (this.timer == SPAWN_TICK) {
                HurricaneCyclone cyclone = new HurricaneCyclone(AbstractHurricane.this.level(), AbstractHurricane.this);
                cyclone.setOwner(AbstractHurricane.this);
                cyclone.setDamage(AttributesConfig.HurricaneCycloneDamage.get().floatValue());
                cyclone.setSize(CYCLONE_SIZE);
                cyclone.setTotalLife(CYCLONE_LIFE);
                cyclone.hold(anchor);
                if (AbstractHurricane.this.level().addFreshEntity(cyclone)) {
                    this.cyclone = cyclone;
                }
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_IDLE_AIR.get(), 1.5F);
            } else if (this.timer < LAUNCH_TICK && this.cyclone != null) {
                if (this.cyclone.isRemoved()) {
                    this.cyclone = null;
                } else {
                    this.cyclone.hold(anchor);
                }
            }
            if (this.timer == LAUNCH_TICK) {
                AbstractHurricane.this.setAnimationState(ANIM_STOMP);
                if (this.cyclone != null && !this.cyclone.isRemoved() && target != null) {
                    Vec3 to = target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D).subtract(this.cyclone.position());
                    this.cyclone.launch(to);
                }
                this.cyclone = null;
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_SHOOT.get(), 1.3F);
                AbstractHurricane.this.level().playSound(null, AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), ModSounds.BREEZE_WIND_CHARGE_BURST.get(), AbstractHurricane.this.getSoundSource(), 1.5F, 0.6F);
            }
        }

        @Override
        public void stop() {
            AbstractHurricane.this.setAnimationState(ANIM_NONE);
            AbstractHurricane.this.stormCooldown = 200 + AbstractHurricane.this.random.nextInt(120);
            if (this.cyclone != null && !this.cyclone.isRemoved()) {
                this.cyclone.discard();
            }
            this.cyclone = null;
        }
    }

    class SmashJumpGoal extends Goal {
        private static final int INHALE_TICKS = 10;
        private static final float MAX_JUMP_VELOCITY = 3.0F;
        private static final int REQUIRED_AIR_BLOCKS_ABOVE = 5;
        private static final int MAX_AIR_TICKS = 100;
        private static final float MIN_HOP = 8.0F;
        private static final float MAX_HOP = 15.0F;
        private static final double SNAP_RANGE = 20.0D;
        private static final int JUMP_COOLDOWN_TICKS = 10;
        private static final int LANDING_ATTEMPTS = 4;
        private static final List<Integer> FLAT_ANGLES = List.of(40, 50, 60, 70);
        private static final List<Integer> CLIMB_ANGLES = List.of(60, 70, 80, 50);
        private static final List<Integer> STEEP_ANGLES = List.of(80, 85, 75);

        private enum Phase {
            INHALING,
            JUMPING
        }

        @Nullable
        private Phase phase;
        private int timer;
        private int chain;
        private boolean leftWater = true;
        @Nullable
        private BlockPos landing;

        SmashJumpGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
        }

        @Override
        public boolean canUse() {
            if (!(AbstractHurricane.this.onGround() || AbstractHurricane.this.isInWater()) || AbstractHurricane.this.getAnimationState() != ANIM_NONE || !this.canJumpFromCurrentPosition()) {
                return false;
            }
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (AbstractHurricane.this.retreatFrom != null) {
                if (target != null) {
                    return true;
                }
                AbstractHurricane.this.retreatFrom = null;
            }
            return target != null && target.isAlive() && AbstractHurricane.this.jumpCooldown <= 0 && target.distanceTo(AbstractHurricane.this) - 4.0F > 0.0F;
        }

        @Override
        public boolean canContinueToUse() {
            return this.phase != null;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            Vec3 retreatFrom = AbstractHurricane.this.retreatFrom;
            AbstractHurricane.this.retreatFrom = null;
            this.timer = 0;
            this.landing = null;
            for (int attempt = 0; attempt < LANDING_ATTEMPTS && this.landing == null; attempt++) {
                Vec3 point;
                if (retreatFrom != null) {
                    point = this.randomPointAwayFrom(retreatFrom);
                } else if (target != null) {
                    point = this.randomPointBehindTarget(target);
                } else {
                    break;
                }
                this.landing = this.acceptLanding(this.snapToSurface(point));
            }
            if (this.landing == null) {
                this.phase = null;
                AbstractHurricane.this.jumpCooldown = JUMP_COOLDOWN_TICKS;
                return;
            }
            if (this.chain <= 0) {
                this.chain = this.pickChain();
            }
            this.phase = Phase.INHALING;
            AbstractHurricane.this.jumpActive = true;
            AbstractHurricane.this.getNavigation().stop();
            AbstractHurricane.this.lookAt(EntityAnchorArgument.Anchor.EYES, this.landing.getCenter());
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_CHARGE.get(), 1.3F);
        }

        private int pickChain() {
            float roll = AbstractHurricane.this.random.nextFloat();
            if (roll < 0.5F) {
                return 1;
            }
            return roll < 0.8F ? 2 : 3;
        }

        private Vec3 randomPointBehindTarget(LivingEntity target) {
            float yaw = target.yHeadRot + 180.0F + (float) AbstractHurricane.this.random.nextGaussian() * 90.0F / 2.0F;
            float distance = Mth.lerp(AbstractHurricane.this.random.nextFloat(), MIN_HOP, MAX_HOP);
            Vec3 offset = Vec3.directionFromRotation(0.0F, yaw).scale(distance);
            return target.position().add(offset);
        }

        private Vec3 randomPointAwayFrom(Vec3 attacker) {
            Vec3 away = new Vec3(AbstractHurricane.this.getX() - attacker.x, 0.0D, AbstractHurricane.this.getZ() - attacker.z);
            float yaw = away.lengthSqr() < 1.0E-4D
                    ? AbstractHurricane.this.random.nextFloat() * 360.0F
                    : (float) (Mth.atan2(-away.x, away.z) * (180.0D / Math.PI)) + (float) AbstractHurricane.this.random.nextGaussian() * 45.0F;
            float distance = Mth.lerp(AbstractHurricane.this.random.nextFloat(), MIN_HOP, MAX_HOP);
            return AbstractHurricane.this.position().add(Vec3.directionFromRotation(0.0F, yaw).scale(distance));
        }

        @Nullable
        private BlockPos snapToSurface(Vec3 pos) {
            ClipContext down = new ClipContext(pos, pos.relative(Direction.DOWN, SNAP_RANGE), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, AbstractHurricane.this);
            HitResult hit = AbstractHurricane.this.level().clip(down);
            if (hit.getType() == HitResult.Type.BLOCK) {
                return BlockPos.containing(hit.getLocation()).above();
            }
            ClipContext up = new ClipContext(pos, pos.relative(Direction.UP, SNAP_RANGE), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, AbstractHurricane.this);
            HitResult hitUp = AbstractHurricane.this.level().clip(up);
            if (hitUp.getType() == HitResult.Type.BLOCK) {
                return BlockPos.containing(hitUp.getLocation()).above();
            }
            BlockPos fluidPos = BlockPos.containing(pos);
            return AbstractHurricane.this.level().getFluidState(fluidPos).is(FluidTags.WATER) ? fluidPos : null;
        }

        @Nullable
        private BlockPos acceptLanding(@Nullable BlockPos landing) {
            if (landing == null) {
                return null;
            }
            Level level = AbstractHurricane.this.level();
            if (AbstractHurricane.this.getType().isBlockDangerous(level.getBlockState(landing.below()))) {
                return null;
            }
            for (int i = 0; i < 4; i++) {
                BlockPos above = landing.above(i);
                if (!level.getBlockState(above).getCollisionShape(level, above).isEmpty()) {
                    return null;
                }
            }
            if (!AbstractHurricane.this.hasLineOfSight(landing.getCenter()) && !AbstractHurricane.this.hasLineOfSight(landing.above(REQUIRED_AIR_BLOCKS_ABOVE).getCenter())) {
                return null;
            }
            return landing;
        }

        private boolean canJumpFromCurrentPosition() {
            BlockPos pos = AbstractHurricane.this.blockPosition();
            if (AbstractHurricane.this.level().getBlockState(pos).is(Blocks.HONEY_BLOCK)) {
                return false;
            }
            int top = Mth.ceil(AbstractHurricane.this.getBbHeight());
            for (int i = top; i <= top + REQUIRED_AIR_BLOCKS_ABOVE; i++) {
                BlockPos above = pos.relative(Direction.UP, i);
                if (!AbstractHurricane.this.level().getBlockState(above).isAir()
                        && !AbstractHurricane.this.level().getFluidState(above).is(FluidTags.WATER)) {
                    return false;
                }
            }
            return true;
        }

        private Optional<Vec3> jumpVector(Vec3 target) {
            double rise = target.y - AbstractHurricane.this.getY();
            List<Integer> angles;
            if (rise > 6.0D) {
                angles = STEEP_ANGLES;
            } else if (rise > 2.0D) {
                angles = CLIMB_ANGLES;
            } else {
                angles = FLAT_ANGLES;
            }
            for (int angle : angles) {
                Optional<Vec3> vector = LongJumpUtil.calculateJumpVectorForAngle(AbstractHurricane.this, target, MAX_JUMP_VELOCITY, angle, false);
                if (vector.isPresent()) {
                    return vector;
                }
            }
            return Optional.empty();
        }

        @Override
        public void tick() {
            ++this.timer;
            if (this.phase == Phase.INHALING) {
                if (this.landing != null) {
                    AbstractHurricane.this.lookAt(EntityAnchorArgument.Anchor.EYES, this.landing.getCenter());
                }
                if (this.timer < INHALE_TICKS) {
                    return;
                }
                Vec3 velocity = this.landing == null ? null : this.jumpVector(Vec3.atBottomCenterOf(this.landing)).orElse(null);
                if (velocity == null) {
                    this.phase = null;
                    AbstractHurricane.this.jumpCooldown = JUMP_COOLDOWN_TICKS;
                    return;
                }
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_JUMP.get(), 1.5F);
                AbstractHurricane.this.setYRot(AbstractHurricane.this.yBodyRot);
                AbstractHurricane.this.setDiscardFriction(true);
                AbstractHurricane.this.setDeltaMovement(velocity);
                AbstractHurricane.this.hasImpulse = true;
                this.leftWater = !AbstractHurricane.this.isInWater();
                this.phase = Phase.JUMPING;
                this.timer = 0;
            } else if (this.phase == Phase.JUMPING) {
                if (AbstractHurricane.this.level() instanceof ServerLevel serverLevel && this.timer % 2 == 0) {
                    serverLevel.sendParticles(ParticleTypes.CLOUD, AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), 3, 0.3D, 0.1D, 0.3D, 0.0D);
                }
                if (!AbstractHurricane.this.isInWater()) {
                    this.leftWater = true;
                }
                boolean landed = this.timer > 3 && (AbstractHurricane.this.onGround() || (AbstractHurricane.this.isInWater() && this.leftWater));
                if (landed || this.timer > MAX_AIR_TICKS) {
                    this.land();
                }
            }
        }

        private void land() {
            AbstractHurricane.this.setDiscardFriction(false);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_LAND.get(), 1.5F);
            AbstractHurricane.this.smash();
            --this.chain;
            AbstractHurricane.this.jumpCooldown = this.chain > 0 ? 6 + AbstractHurricane.this.random.nextInt(6) : 20 + AbstractHurricane.this.random.nextInt(20);
            this.phase = null;
        }

        @Override
        public void stop() {
            AbstractHurricane.this.setDiscardFriction(false);
            AbstractHurricane.this.jumpActive = false;
            this.landing = null;
            this.phase = null;
            this.leftWater = true;
            if (AbstractHurricane.this.jumpCooldown <= 0) {
                AbstractHurricane.this.jumpCooldown = JUMP_COOLDOWN_TICKS;
            }
        }
    }

    class KeepDistanceGoal extends Goal {
        private static final double IDEAL_DISTANCE = 7.0D;
        private static final double TOO_CLOSE = 5.0D;
        private static final double TOO_FAR = 10.0D;
        private static final double MOVE_SPEED = 1.0D;
        private static final double CIRCLE_SPEED = 0.8D;
        private int repathTimer;
        private float circleDirection = 1.0F;

        KeepDistanceGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            return target != null && target.isAlive() && AbstractHurricane.this.getAnimationState() == ANIM_NONE && !AbstractHurricane.this.jumpActive;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            this.repathTimer = 0;
            this.circleDirection = AbstractHurricane.this.random.nextBoolean() ? 1.0F : -1.0F;
        }

        @Override
        public void tick() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null) {
                return;
            }
            AbstractHurricane.this.getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (--this.repathTimer > 0) {
                return;
            }
            double distance = AbstractHurricane.this.distanceTo(target);
            Vec3 toUs = new Vec3(AbstractHurricane.this.getX() - target.getX(), 0.0D, AbstractHurricane.this.getZ() - target.getZ());
            if (toUs.lengthSqr() < 1.0E-4D) {
                toUs = new Vec3(1.0D, 0.0D, 0.0D);
            }
            Vec3 destination;
            double speed = MOVE_SPEED;
            if (distance < TOO_CLOSE) {
                Vec3 away = DefaultRandomPos.getPosAway(AbstractHurricane.this, 8, 4, target.position());
                destination = away != null ? away : target.position().add(toUs.normalize().scale(IDEAL_DISTANCE));
                this.repathTimer = 8;
            } else if (distance > TOO_FAR) {
                destination = target.position().add(toUs.normalize().scale(IDEAL_DISTANCE));
                this.repathTimer = 10;
            } else {
                float angle = (float) Mth.atan2(toUs.z, toUs.x) + this.circleDirection * ((float) Math.PI / 6.0F);
                destination = target.position().add(Mth.cos(angle) * IDEAL_DISTANCE, 0.0D, Mth.sin(angle) * IDEAL_DISTANCE);
                speed = CIRCLE_SPEED;
                this.repathTimer = 20;
                if (AbstractHurricane.this.random.nextInt(4) == 0) {
                    this.circleDirection = -this.circleDirection;
                }
            }
            if (!AbstractHurricane.this.getNavigation().moveTo(destination.x, destination.y, destination.z, speed)) {
                this.circleDirection = -this.circleDirection;
                this.repathTimer = 5;
            }
        }

        @Override
        public void stop() {
            AbstractHurricane.this.getNavigation().stop();
        }
    }
}
