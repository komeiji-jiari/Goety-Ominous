package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.common.entities.projectiles.NetherMeteor;
import com.Polarice3.Goety.common.network.ModServerBossInfo;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

import javax.annotation.Nullable;

public class LavaChickenEntity extends Monster {
    private static final int MAX_PHASE = 6;
    private static final int TRANSITION_TICKS = 50;
    private static final float DAMAGE_CAP = 20.0F;
    private static final float NETHER_DAMAGE_MULTIPLIER = 0.5F;
    private static final double DOMAIN_RADIUS = 32.0D;
    private static final float REGEN_PER_SECOND = 1.5F;
    private static final EntityDataAccessor<Boolean> DATA_TRANSITIONING =
            SynchedEntityData.defineId(LavaChickenEntity.class, EntityDataSerializers.BOOLEAN);

    public float flap;
    public float flapSpeed;
    public float oFlap;
    public float oFlapSpeed;
    public float flapping = 1.0F;
    private float nextFlap = 1.0F;

    private final ModServerBossInfo bossInfo;
    private int phase;
    private int transitionTicks;

    public LavaChickenEntity(EntityType<? extends LavaChickenEntity> type, Level level) {
        super(type, level);
        this.bossInfo = new ModServerBossInfo(this, BossEvent.BossBarColor.RED, true, true);
        this.setPersistenceRequired();
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1400.0D)
                .add(Attributes.ATTACK_DAMAGE, 16.0D)
                .add(Attributes.ARMOR, 16.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 10.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_TRANSITIONING, false);
    }

    public boolean isTransitioning() {
        return this.entityData.get(DATA_TRANSITIONING);
    }

    private void setTransitioning(boolean transitioning) {
        this.entityData.set(DATA_TRANSITIONING, transitioning);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.92F;
    }

    public float getPhaseProgress() {
        float segment = this.getMaxHealth() / (MAX_PHASE + 1);
        float floor = segment * (MAX_PHASE - this.phase);
        return Mth.clamp((this.getHealth() - floor) / segment, 0.0F, 1.0F);
    }

    public void handlePhaseDamage(LivingDamageEvent event) {
        if (this.level().isClientSide || this.isTransitioning()) {
            return;
        }
        DamageSource source = event.getSource();
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return;
        }
        float amount = Math.min(event.getAmount(), DAMAGE_CAP);
        if (this.level().dimension() == Level.NETHER) {
            amount *= NETHER_DAMAGE_MULTIPLIER;
        }
        if (this.hasNearbyPlayer() && !(source.getEntity() instanceof Player)) {
            amount *= 0.5F;
        }
        if (this.phase < MAX_PHASE) {
            float segment = this.getMaxHealth() / (MAX_PHASE + 1);
            float floor = segment * (MAX_PHASE - this.phase);
            if (amount >= this.getHealth() - floor) {
                amount = Math.max(0.0F, this.getHealth() - floor);
                this.setTransitioning(true);
                this.transitionTicks = TRANSITION_TICKS;
                this.getNavigation().stop();
                this.setDeltaMovement(Vec3.ZERO);
            }
        }
        event.setAmount(amount);
    }

    private boolean hasNearbyPlayer() {
        return !this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(DOMAIN_RADIUS),
                player -> !player.isCreative() && !player.isSpectator()).isEmpty();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_FIRE)
                || source.is(DamageTypeTags.IS_FALL)
                || source.is(DamageTypes.IN_WALL)
                || source.getDirectEntity() instanceof NetherMeteor
                || source.getEntity() instanceof NetherMeteor) {
            return false;
        }
        if (this.isTransitioning() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public void knockback(double strength, double x, double z) {
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.isTransitioning();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide && this.isTransitioning()) {
            for (int i = 0; i < 40; ++i) {
                double dx = this.random.nextGaussian() * 0.2D;
                double dy = this.random.nextGaussian() * 0.2D;
                double dz = this.random.nextGaussian() * 0.2D;
                this.level().addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE,
                        this.getX(), this.getY() + 0.5D, this.getZ(), dx, dy, dz);
            }
        }
        this.oFlap = this.flap;
        this.oFlapSpeed = this.flapSpeed;
        this.flapSpeed += (this.onGround() ? -1.0F : 4.0F) * 0.3F;
        this.flapSpeed = Mth.clamp(this.flapSpeed, 0.0F, 1.0F);
        if (!this.onGround() && this.flapping < 1.0F) {
            this.flapping = 1.0F;
        }
        this.flapping *= 0.9F;
        Vec3 movement = this.getDeltaMovement();
        if (!this.onGround() && movement.y < 0.0D) {
            this.setDeltaMovement(movement.multiply(1.0D, 0.6D, 1.0D));
        }
        this.flap += this.flapping * 2.0F;
    }

    @Override
    public void tick() {
        super.tick();
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (this.isTransitioning()) {
            this.getNavigation().stop();
            ServerParticleUtil.windParticle(serverLevel, ColorUtil.BLACK,
                    2.0F, 1.5F, this.getId(), this.position());
            ServerParticleUtil.windParticle(serverLevel, ColorUtil.BLACK,
                    4.0F, 0.5F, this.getId(), this.position());
            if (--this.transitionTicks <= 0) {
                this.setTransitioning(false);
                ++this.phase;
                for (int i = 0; i < 60; ++i) {
                    float radius = this.random.nextFloat() * 4.0F;
                    float angle = this.random.nextFloat() * ((float) Math.PI * 2F);
                    double dx = Mth.cos(angle) * radius;
                    double dy = 0.01D + this.random.nextDouble() * 0.5D;
                    double dz = Mth.sin(angle) * radius;
                    serverLevel.sendParticles(ParticleTypes.FLAME,
                            this.getX() + dx * 0.1D, this.getY() + 0.3D, this.getZ() + dz * 0.1D,
                            0, dx, dy, dz, 0.25D);
                }
            }
        } else {
            this.passiveRegen();
        }
        this.applyDomainEffects(serverLevel);
        if (this.tickCount % 5 == 0) {
            this.bossInfo.update();
        }
        this.bossInfo.setProgress(this.getPhaseProgress());
    }

    private void passiveRegen() {
        float segment = this.getMaxHealth() / (MAX_PHASE + 1);
        float ceiling = segment * (MAX_PHASE + 1 - this.phase);
        if (this.getHealth() >= ceiling) {
            return;
        }
        int interval = this.phase >= 1 ? 10 : 20;
        if (this.tickCount % interval == 0) {
            this.heal(Math.min(REGEN_PER_SECOND, ceiling - this.getHealth()));
        }
    }

    private void applyDomainEffects(ServerLevel serverLevel) {
        AABB area = this.getBoundingBox().inflate(DOMAIN_RADIUS);
        for (LivingEntity entity : serverLevel.getEntitiesOfClass(LivingEntity.class, area, LivingEntity::isAlive)) {
            if (entity == this) {
                continue;
            }
            if (entity instanceof ServerPlayer player) {
                if (player.isCreative() || player.isSpectator()) {
                    continue;
                }
                if (player.getAbilities().flying) {
                    player.getAbilities().flying = false;
                    player.onUpdateAbilities();
                }
            }
            if (entity.isInWater() && !MobUtil.areAllies(this, entity)) {
                this.applyWaterDamage(entity);
            }
        }
    }

    private void applyWaterDamage(LivingEntity entity) {
        DamageSource source = this.damageSources().indirectMagic(this, this);
        if (entity.isInvulnerableTo(source)) {
            return;
        }
        float health = entity.getHealth();
        if (health > 1.0F) {
            entity.setHealth(health - 1.0F);
        } else {
            entity.invulnerableTime = 0;
            entity.hurt(source, Float.MAX_VALUE);
        }
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        this.bossInfo.setName(this.getDisplayName());
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }

    @Override
    protected boolean isFlapping() {
        return this.flyDist > this.nextFlap;
    }

    @Override
    protected void onFlap() {
        this.nextFlap = this.flyDist + this.flapSpeed / 2.0F;
    }

    @Override
    public SoundSource getSoundSource() {
        return SoundSource.NEUTRAL;
    }

    @Override
    public void playSound(SoundEvent sound, float volume, float pitch) {
        if (sound == SoundEvents.CHICKEN_AMBIENT || sound == SoundEvents.CHICKEN_HURT
                || sound == SoundEvents.CHICKEN_DEATH || sound == SoundEvents.CHICKEN_STEP) {
            pitch = 0.5F;
        }
        super.playSound(sound, volume, pitch);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.CHICKEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.CHICKEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.CHICKEN_DEATH;
    }

    @Override
    protected SoundEvent getSwimSound() {
        return SoundEvents.GENERIC_SWIM;
    }

    @Override
    protected SoundEvent getSwimSplashSound() {
        return SoundEvents.GENERIC_SPLASH;
    }

    @Override
    public LivingEntity.Fallsounds getFallSounds() {
        return new LivingEntity.Fallsounds(SoundEvents.GENERIC_SMALL_FALL, SoundEvents.GENERIC_BIG_FALL);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.CHICKEN_STEP, 0.15F, 0.5F);
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.phase = Mth.clamp(tag.getInt("LavaChickenPhase"), 0, MAX_PHASE);
        this.setTransitioning(tag.getBoolean("LavaChickenTransition"));
        this.transitionTicks = Math.max(0, tag.getInt("LavaChickenTransitionTicks"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("LavaChickenPhase", this.phase);
        tag.putBoolean("LavaChickenTransition", this.isTransitioning());
        tag.putInt("LavaChickenTransitionTicks", this.transitionTicks);
    }
}
