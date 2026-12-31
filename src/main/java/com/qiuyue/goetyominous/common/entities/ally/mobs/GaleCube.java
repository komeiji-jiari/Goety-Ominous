package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.Polarice3.Goety.common.entities.ally.golem.AbstractGolemServant;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.projectile.AbstractWindCharge;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import com.qiuyue.goetyominous.utils.WindChargeExplosion;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GaleCube extends AbstractGolemServant {
    private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(GaleCube.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(GaleCube.class, EntityDataSerializers.BYTE);
    public static String IDLE = "idle";
    public static String ATTACK = "attack";
    public static final int CHARGE_COOLDOWN_TICKS = 120;
    public static final int CHARGE_BACKSTEP_TICKS = 10;
    public static final double CHARGE_BACKSTEP_SPEED = 0.1D;
    public static final double CHARGE_SPEED = 0.6D;
    public static final double CHARGE_MAX_DISTANCE = 14.0D;
    public static final double CHARGE_SLIDE_DECAY = 0.6D;
    public static final double CHARGE_MIN_DISTANCE_SQR = 9.0D;
    public static final double CHARGE_CONTACT_INFLATE = 0.2D;
    public static final double CHARGE_KNOCKBACK_X = 0.5D;
    public static final double CHARGE_KNOCKBACK_Y = 0.05D;
    public int attackTick;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    private int chargeCooldown;
    private int chargePhase;
    private double chargeDistance;
    private double chargeLastX;
    private double chargeLastZ;
    private int actionTicks;
    private double chargeDirX;
    private double chargeDirZ;
    private double slideX;
    private double slideZ;

    public GaleCube(EntityType<? extends Owned> type, Level level) {
        super(type, level);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.UNPASSABLE_RAIL, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0F);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.RedstoneCubeHealth.get())
                .add(Attributes.MOVEMENT_SPEED, 0.33D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.RedstoneCubeDamage.get())
                .add(Attributes.ARMOR, AttributesConfig.RedstoneCubeArmor.get())
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 1.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75D)
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.RedstoneCubeFollowRange.get());
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.RedstoneCubeHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.RedstoneCubeArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.RedstoneCubeDamage.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.RedstoneCubeFollowRange.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_FLAGS_ID, (byte) 0);
        this.entityData.define(ANIM_STATE, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ChargeCool", this.chargeCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.chargeCooldown = tag.getInt("ChargeCool");
    }

    @Nullable
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.REDSTONE_CUBE_HURT.get();
    }

    @Nullable
    protected SoundEvent getDeathSound() {
        return ModSounds.REDSTONE_CUBE_HURT.get();
    }

    @Override
    public float getVoicePitch() {
        return 1.25F;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSounds.REDSTONE_CUBE_WALK.get(), 0.5F, 1.25F);
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean isPushable() {
        return this.isAlive() && !this.isSpectator() && !this.onClimbable();
    }

    @Override
    protected boolean isAffectedByFluids() {
        return false;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (entity instanceof Mob mob && mob.getTarget() != this) {
            mob.setTarget(this);
        }
        return super.doHurtTarget(entity);
    }

    @Override
    public void handleDamageEvent(DamageSource source) {
        this.invulnerableTime = 20;
        this.hurtTime = this.hurtDuration = 10;
        SoundEvent soundevent = this.getHurtSound(source);
        if (soundevent != null) {
            this.playSound(soundevent, this.getSoundVolume(), 1.25F);
        }
        this.hurt(this.damageSources().generic(), 0.0F);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType reason, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag dataTag) {
        spawnData = super.finalizeSpawn(level, difficulty, reason, spawnData, dataTag);
        if (reason == MobSpawnType.MOB_SUMMONED) {
            this.playSound(ModSounds.REDSTONE_CUBE_BURST.get(), 0.65F, 1.25F);
        }
        return spawnData;
    }

    public void setAnimationState(String input) {
        this.setAnimationState(this.getAnimationState(input));
    }

    public void setAnimationState(int id) {
        this.entityData.set(ANIM_STATE, id);
    }

    public int getAnimationState(String animation) {
        if (Objects.equals(animation, IDLE)) {
            return 1;
        }
        if (Objects.equals(animation, ATTACK)) {
            return 2;
        }
        return 0;
    }

    public List<AnimationState> getAllAnimations() {
        List<AnimationState> animationStates = new ArrayList<>();
        animationStates.add(this.idleAnimationState);
        animationStates.add(this.attackAnimationState);
        return animationStates;
    }

    public void stopMostAnimation(AnimationState exception) {
        for (AnimationState state : this.getAllAnimations()) {
            if (state != exception) {
                state.stop();
            }
        }
    }

    public int getCurrentAnimation() {
        return this.entityData.get(ANIM_STATE);
    }

    public boolean isCurrentAnimation(String animation) {
        return this.getCurrentAnimation() == this.getAnimationState(animation);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (ANIM_STATE.equals(accessor) && this.level().isClientSide) {
            switch (this.entityData.get(ANIM_STATE)) {
                case 1:
                    this.stopMostAnimation(this.idleAnimationState);
                    break;
                case 2:
                    this.attackAnimationState.start(this.tickCount);
                    this.stopMostAnimation(this.attackAnimationState);
                    break;
                default:
                    break;
            }
        }
    }

    private boolean getFlag(int mask) {
        byte i = this.entityData.get(DATA_FLAGS_ID);
        return (i & mask) != 0;
    }

    private void setFlag(int mask, boolean value) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        i = value ? (i | mask) : (i & ~mask);
        this.entityData.set(DATA_FLAGS_ID, (byte) (i & 0xFF));
    }

    public boolean isMeleeAttacking() {
        return this.getFlag(1);
    }

    public void setMeleeAttacking(boolean attack) {
        this.setFlag(1, attack);
        this.attackTick = 0;
        this.level().broadcastEntityEvent(this, (byte) 5);
    }

    public boolean isCharging() {
        return this.chargePhase == 2;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide() && this.isAlive()) {
            this.idleAnimationState.animateWhen(!this.walkAnimation.isMoving() && this.isCurrentAnimation(IDLE), this.tickCount);
        }
        if (this.isAlive() && !this.level().isClientSide) {
            if (this.chargePhase != 0) {
                this.tickCharge();
            } else {
                if (this.chargeCooldown > 0) {
                    --this.chargeCooldown;
                }
                this.tickMelee();
            }
        }
    }

    private void tickMelee() {
        if (this.isMeleeAttacking()) {
            this.getNavigation().stop();
            ++this.attackTick;
            if (this.attackTick >= 20) {
                this.setMeleeAttacking(false);
                this.setAnimationState(IDLE);
            } else if (this.getCurrentAnimation() != this.getAnimationState(ATTACK)) {
                this.setAnimationState(ATTACK);
            }
        } else {
            this.setAnimationState(IDLE);
        }
        LivingEntity target = this.getTarget();
        if (target != null) {
            if (target.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target) && this.hasLineOfSight(target)) {
                if (this.targetClose(target, this.distanceToSqr(target))) {
                    if (!this.isMeleeAttacking()) {
                        this.setMeleeAttacking(true);
                    }
                    if (this.attackTick == 8) {
                        this.doHurtTarget(target);
                        this.playSound(ModSounds.REDSTONE_CUBE_ATTACK.get(), 0.6F, 1.25F);
                    }
                } else {
                    this.getNavigation().moveTo(target, 1.25);
                }
            }
            if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
                this.setTarget(null);
            } else if (!this.isMeleeAttacking() && this.canStartCharge()) {
                this.startCharge();
            }
        }
    }

    private boolean canStartCharge() {
        if (this.chargeCooldown > 0 || !this.onGround() || this.isInWaterOrBubble() || this.isInLava()) {
            return false;
        }
        LivingEntity target = this.getTarget();
        return target != null && target.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)
                && this.distanceToSqr(target) > CHARGE_MIN_DISTANCE_SQR;
    }

    private void startCharge() {
        this.chargePhase = 1;
        this.actionTicks = 0;
        this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
        this.getNavigation().stop();
        this.clearMoveInput();
        this.setAnimationState(IDLE);
    }

    private void tickCharge() {
        if (this.chargePhase == 1) {
            ++this.actionTicks;
            this.getNavigation().stop();
            this.clearMoveInput();
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()) {
                this.abortCharge();
                return;
            }
            MobUtil.instaLook(this, target);
            Vec3 toTarget = new Vec3(target.getX() - this.getX(), 0.0D, target.getZ() - this.getZ());
            if (toTarget.lengthSqr() > 1.0E-4D) {
                Vec3 dir = toTarget.normalize();
                this.setDeltaMovement(-dir.x * CHARGE_BACKSTEP_SPEED, this.getDeltaMovement().y, -dir.z * CHARGE_BACKSTEP_SPEED);
            } else {
                this.setDeltaMovement(0.0D, this.getDeltaMovement().y, 0.0D);
            }
            if (this.actionTicks >= CHARGE_BACKSTEP_TICKS) {
                this.beginDash(target);
            }
        } else if (this.chargePhase == 2) {
            double movedX = this.getX() - this.chargeLastX;
            double movedZ = this.getZ() - this.chargeLastZ;
            this.chargeDistance += Math.sqrt(movedX * movedX + movedZ * movedZ);
            this.chargeLastX = this.getX();
            this.chargeLastZ = this.getZ();
            float yaw = this.getYRot();
            this.yBodyRot = yaw;
            this.yHeadRot = yaw;
            this.setDeltaMovement(this.chargeDirX * CHARGE_SPEED, this.getDeltaMovement().y, this.chargeDirZ * CHARGE_SPEED);
            this.clearMoveInput();
            this.getNavigation().stop();
            DamageSource source = this.damageSources().mobAttack(this);
            float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
            List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class,
                    this.getBoundingBox().inflate(CHARGE_CONTACT_INFLATE),
                    e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e));
            for (LivingEntity e : entities) {
                if (e.hurt(source, damage)) {
                    Vec3 back = new Vec3(e.getX() - this.getX(), 0.0D, e.getZ() - this.getZ());
                    back = back.lengthSqr() < 1.0E-4D
                            ? new Vec3(this.chargeDirX, 0.0D, this.chargeDirZ)
                            : back.normalize();
                    MobUtil.push(e, back.x * CHARGE_KNOCKBACK_X, CHARGE_KNOCKBACK_Y, back.z * CHARGE_KNOCKBACK_X);
                }
            }
            if (this.horizontalCollision || this.isInWaterOrBubble() || this.isInLava() || this.chargeDistance >= CHARGE_MAX_DISTANCE) {
                this.finishCharge();
            }
        } else {
            this.slideX *= CHARGE_SLIDE_DECAY;
            this.slideZ *= CHARGE_SLIDE_DECAY;
            if (this.horizontalCollision) {
                this.slideX = 0.0D;
                this.slideZ = 0.0D;
            }
            this.setDeltaMovement(this.slideX, this.getDeltaMovement().y, this.slideZ);
            this.clearMoveInput();
            this.getNavigation().stop();
            if (Math.abs(this.slideX) + Math.abs(this.slideZ) < 0.02D) {
                this.chargePhase = 0;
                this.slideX = 0.0D;
                this.slideZ = 0.0D;
            }
        }
    }

    private void beginDash(LivingEntity target) {
        Vec3 d = new Vec3(target.getX() - this.getX(), 0.0D, target.getZ() - this.getZ());
        if (d.lengthSqr() < 1.0E-4D) {
            this.abortCharge();
            return;
        }
        d = d.normalize();
        this.chargeDirX = d.x;
        this.chargeDirZ = d.z;
        float yaw = (float) (Mth.atan2(-d.x, d.z) * (180.0D / Math.PI));
        this.setYRot(yaw);
        this.yHeadRot = yaw;
        this.yBodyRot = yaw;
        this.actionTicks = 0;
        this.chargeDistance = 0.0D;
        this.chargeLastX = this.getX();
        this.chargeLastZ = this.getZ();
        this.chargePhase = 2;
    }

    private void finishCharge() {
        this.slideX = this.chargeDirX * CHARGE_SPEED;
        this.slideZ = this.chargeDirZ * CHARGE_SPEED;
        this.chargePhase = 3;
        this.actionTicks = 0;
        this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
    }

    private void abortCharge() {
        this.chargePhase = 0;
        this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
        this.setDeltaMovement(0.0D, this.getDeltaMovement().y, 0.0D);
    }

    private void clearMoveInput() {
        this.setZza(0.0F);
        this.setXxa(0.0F);
    }

    @Override
    public double getAttackReachSqr(LivingEntity enemy) {
        return this.getBbWidth() * 2.0F * this.getBbWidth() * 2.0F + enemy.getBbWidth();
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 5) {
            this.attackTick = 0;
        } else if (id == 6) {
            this.setAggressive(true);
        } else if (id == 7) {
            this.setAggressive(false);
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.chargePhase != 0) {
            this.chargePhase = 0;
            this.slideX = 0.0D;
            this.slideZ = 0.0D;
            this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
        }
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= 20 && !this.level().isClientSide() && !this.isRemoved()) {
            if (this.level() instanceof ServerLevel serverLevel) {
                Vec3 center = this.getBoundingBox().getCenter();
                WindChargeExplosion explosion = new WindChargeExplosion(serverLevel, this, null,
                        AbstractWindCharge.EXPLOSION_DAMAGE_CALCULATOR,
                        center.x, center.y, center.z, 3.0F,
                        ModParticleTypes.GUST_EMITTER_SMALL.get(), ModParticleTypes.GUST_EMITTER_LARGE.get(),
                        com.qiuyue.goetyominous.common.init.ModSounds.BREEZE_WIND_CHARGE_BURST.get())
                        .setAllyOwner(this)
                        .setTriggerBlocks(this.isHostile());
                explosion.explode();
                explosion.finalizeExplosion(true);
            }
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            ItemStack stack = player.getItemInHand(hand);
            if (this.getTrueOwner() != null && player == this.getTrueOwner()
                    && stack.is(ModBlocks.JADE_TILES.get().asItem())
                    && this.getHealth() < this.getMaxHealth()) {
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                this.heal(this.getMaxHealth());
                this.playSound(SoundEvents.IRON_GOLEM_REPAIR, 1.0F, 1.25F);
                if (this.level() instanceof ServerLevel serverLevel) {
                    for (int i = 0; i < 7; ++i) {
                        double dx = serverLevel.random.nextGaussian() * 0.02D;
                        double dy = serverLevel.random.nextGaussian() * 0.02D;
                        double dz = serverLevel.random.nextGaussian() * 0.02D;
                        serverLevel.sendParticles(com.Polarice3.Goety.client.particles.ModParticleTypes.HEAL_EFFECT.get(),
                                this.getRandomX(1.0D), this.getRandomY(), this.getRandomZ(1.0D), 0, dx, dy, dz, 0.5D);
                    }
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }
}
