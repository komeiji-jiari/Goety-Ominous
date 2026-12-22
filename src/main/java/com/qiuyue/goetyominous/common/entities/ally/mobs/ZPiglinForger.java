package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.client.particles.SmashParticleOption;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.neutral.ZPiglinServant;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.config.AttributesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.EnumSet;

public class ZPiglinForger extends ZPiglinServant {

    protected static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(ZPiglinForger.class, EntityDataSerializers.BYTE);
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    private float walkWeight;
    private boolean lastAttacking;
    public int attackTick;

    public ZPiglinForger(EntityType<? extends ZPiglinServant> type, Level level) {
        super(type, level);
        this.xpReward = 5;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinForgerHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.PiglinForgerArmor.get() + 2.0D)
                .add(Attributes.ARMOR_TOUGHNESS, AttributesConfig.PiglinForgerArmorToughness.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.PiglinForgerFollowRange.get())
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinForgerDamage.get());
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.PiglinForgerHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.PiglinForgerArmor.get() + 2.0D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR_TOUGHNESS), AttributesConfig.PiglinForgerArmorToughness.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.PiglinForgerFollowRange.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MOVEMENT_SPEED), 0.23D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.PiglinForgerDamage.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_FLAGS_ID, (byte) 0);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(goal -> goal instanceof Summoned.WanderGoal);
        this.goalSelector.addGoal(16, new Summoned.WanderGoal<>(this, 0.6D));
        this.goalSelector.addGoal(0, new MeleeGoal());
    }

    @Override
    public void attackGoal() {
        this.goalSelector.addGoal(1, new AttackGoal(1.0D));
    }

    @Override
    public boolean isBaby() {
        return false;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public void populateDefaultWeapons(net.minecraft.util.RandomSource random, net.minecraft.world.DifficultyInstance difficulty) {
    }

    @Override
    public boolean canSpawnArmor() {
        return false;
    }

    @Override
    public boolean canHaveWeapon() {
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isAggressive() ? SoundEvents.ZOMBIFIED_PIGLIN_ANGRY : SoundEvents.ZOMBIFIED_PIGLIN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ZOMBIFIED_PIGLIN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIFIED_PIGLIN_DEATH;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        }
        if (this.isMeleeAttacking()) {
            ++this.attackTick;
        }
    }

    private void setupAnimationStates() {
        boolean attacking = this.isMeleeAttacking();
        if (attacking && !this.lastAttacking) {
            this.attackAnimationState.start(this.tickCount);
        } else if (!attacking && this.lastAttacking) {
            this.attackAnimationState.stop();
        }
        this.walkAnimationState.startIfStopped(this.tickCount);
        this.idleAnimationState.startIfStopped(this.tickCount);
        this.walkWeight = approach(this.walkWeight, this.walkAnimation.speed() > 0.01F ? 1.0F : 0.0F, 0.2F);
        this.lastAttacking = attacking;
    }

    private static float approach(float value, float target, float step) {
        return value < target ? Math.min(value + step, target) : Math.max(value - step, target);
    }

    public float getWalkWeight() {
        return this.walkWeight;
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 5) {
            this.attackTick = 0;
        } else if (id == 6) {
            this.setAggressive(true);
        } else if (id == 7) {
            this.setAggressive(false);
        } else if (id == 8) {
            this.setMeleeAttacking(true);
            this.attackAnimationState.stop();
            this.attackAnimationState.start(this.tickCount);
        } else if (id == 9) {
            this.setMeleeAttacking(false);
            this.attackAnimationState.stop();
        } else {
            super.handleEntityEvent(id);
        }
    }

    private boolean getFlag(int mask) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        return (i & mask) != 0;
    }

    private void setFlag(int mask, boolean value) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        if (value) {
            i |= mask;
        } else {
            i &= ~mask;
        }
        this.entityData.set(DATA_FLAGS_ID, (byte) (i & 255));
    }

    public boolean isMeleeAttacking() {
        return this.getFlag(1);
    }

    public void setMeleeAttacking(boolean attacking) {
        this.setFlag(1, attacking);
        this.attackTick = 0;
        this.level().broadcastEntityEvent(this, (byte) 5);
    }

    public Vec3 getHorizontalLookAngle() {
        return this.calculateViewVector(0.0F, this.getYRot());
    }

    public double getAttackReachSqr(LivingEntity enemy) {
        return (double) (this.getBbWidth() * 4.0F * this.getBbWidth() * 4.0F + enemy.getBbWidth());
    }

    public boolean targetClose(LivingEntity enemy, double distToEnemySqr) {
        double reach = this.getAttackReachSqr(enemy);
        return distToEnemySqr <= reach || this.getBoundingBox().intersects(enemy.getBoundingBox());
    }

    protected ColorUtil getSmashParticleColor(ServerLevel serverLevel, BlockPos blockPos) {
        int color = serverLevel.getBlockState(blockPos).getMapColor(serverLevel, blockPos).col;
        return color == 0 ? ColorUtil.WHITE : new ColorUtil(color);
    }

    class AttackGoal extends MeleeAttackGoal {
        private final double moveSpeed;
        private int delayCounter;

        public AttackGoal(double moveSpeed) {
            super(ZPiglinForger.this, moveSpeed, true);
            this.moveSpeed = moveSpeed;
        }

        @Override
        public boolean canUse() {
            return ZPiglinForger.this.getTarget() != null && ZPiglinForger.this.getTarget().isAlive();
        }

        @Override
        public void start() {
            ZPiglinForger.this.setAggressive(true);
            ZPiglinForger.this.level().broadcastEntityEvent(ZPiglinForger.this, (byte) 6);
            this.delayCounter = 0;
        }

        @Override
        public void stop() {
            ZPiglinForger.this.getNavigation().stop();
            ZPiglinForger.this.setAggressive(false);
            ZPiglinForger.this.level().broadcastEntityEvent(ZPiglinForger.this, (byte) 7);
        }

        @Override
        public void tick() {
            LivingEntity livingentity = ZPiglinForger.this.getTarget();
            if (livingentity != null) {
                ZPiglinForger.this.getLookControl().setLookAt(livingentity, (float) ZPiglinForger.this.getMaxHeadYRot(), (float) ZPiglinForger.this.getMaxHeadXRot());
                if (--this.delayCounter <= 0) {
                    this.delayCounter = 10;
                    ZPiglinForger.this.getNavigation().moveTo(livingentity, this.moveSpeed);
                }
                this.checkAndPerformAttack(livingentity, ZPiglinForger.this.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ()));
            }
        }

        @Override
        protected void checkAndPerformAttack(@NotNull LivingEntity enemy, double distToEnemySqr) {
            if (ZPiglinForger.this.targetClose(enemy, distToEnemySqr) && !ZPiglinForger.this.isMeleeAttacking()) {
                ZPiglinForger.this.setMeleeAttacking(true);
                ZPiglinForger.this.level().broadcastEntityEvent(ZPiglinForger.this, (byte) 8);
            }
        }
    }

    class MeleeGoal extends Goal {
        private float yRot;

        public MeleeGoal() {
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return ZPiglinForger.this.getTarget() != null && ZPiglinForger.this.isMeleeAttacking();
        }

        @Override
        public boolean canContinueToUse() {
            return ZPiglinForger.this.attackTick < 25;
        }

        @Override
        public void start() {
            ZPiglinForger.this.setMeleeAttacking(true);
            ZPiglinForger.this.level().broadcastEntityEvent(ZPiglinForger.this, (byte) 8);
            if (ZPiglinForger.this.getTarget() != null) {
                MobUtil.instaLook(ZPiglinForger.this, ZPiglinForger.this.getTarget());
            }
            this.yRot = ZPiglinForger.this.yBodyRot;
        }

        @Override
        public void stop() {
            ZPiglinForger.this.setMeleeAttacking(false);
            ZPiglinForger.this.level().broadcastEntityEvent(ZPiglinForger.this, (byte) 9);
        }

        @Override
        public void tick() {
            ZPiglinForger.this.setYRot(this.yRot);
            ZPiglinForger.this.yBodyRot = this.yRot;
            ZPiglinForger.this.getNavigation().stop();
            if (ZPiglinForger.this.attackTick == 1) {
                ZPiglinForger.this.playSound(SoundEvents.ZOMBIFIED_PIGLIN_ANGRY, 1.0F, ZPiglinForger.this.getVoicePitch());
            }
            if (ZPiglinForger.this.attackTick == 10) {
                ZPiglinForger.this.playSound(ModSounds.HAMMER_SWING.get());
            }
            if (ZPiglinForger.this.attackTick == 11) {
                Vec3 look = ZPiglinForger.this.getHorizontalLookAngle();
                AABB aabb = MobUtil.makeAttackRange(
                        ZPiglinForger.this.getX() + look.x * 2.0D,
                        ZPiglinForger.this.getY(),
                        ZPiglinForger.this.getZ() + look.z * 2.0D,
                        3.0D, 3.0D, 3.0D);
                AABB boundingBox = ZPiglinForger.this.getBoundingBox();
                for (LivingEntity target : ZPiglinForger.this.level().getEntitiesOfClass(LivingEntity.class, aabb.minmax(boundingBox))) {
                    if (target == ZPiglinForger.this) {
                        continue;
                    }
                    AABB box = target.getBoundingBox();
                    if (!box.intersects(aabb) && !box.intersects(boundingBox)) {
                        continue;
                    }
                    if (ZPiglinForger.this.getTarget() != target) {
                        boolean attackingMe = target instanceof Mob mob && mob.getTarget() == ZPiglinForger.this;
                        if (!attackingMe && MobUtil.areAllies(ZPiglinForger.this, target)) {
                            continue;
                        }
                    }
                    this.hurtTarget(target);
                }
                ZPiglinForger.this.playSound(ModSounds.HAMMER_IMPACT.get());
                ZPiglinForger.this.playSound(ModSounds.DIRT_DEBRIS.get());
                if (ZPiglinForger.this.level() instanceof ServerLevel serverLevel) {
                    BlockPos blockPos = BlockPos.containing(
                            ZPiglinForger.this.getX() + look.x * 2.0D,
                            ZPiglinForger.this.getY() - 1.0D,
                            ZPiglinForger.this.getZ() + look.z * 2.0D);
                    BlockParticleOption option = new BlockParticleOption(ParticleTypes.BLOCK, serverLevel.getBlockState(blockPos));
                    Vec3 vec3 = new Vec3(
                            ZPiglinForger.this.getX() + look.x * 2.0D,
                            ZPiglinForger.this.getY() + 0.25D,
                            ZPiglinForger.this.getZ() + look.z * 2.0D);
                    for (int i = 0; i < 8; ++i) {
                        ServerParticleUtil.circularParticles(serverLevel, option, vec3.x, vec3.y, vec3.z, 1.5F);
                    }
                    ColorUtil colorUtil = ZPiglinForger.this.getSmashParticleColor(serverLevel, blockPos);
                    serverLevel.sendParticles(new SmashParticleOption(colorUtil, 3.0F, 5), vec3.x, vec3.y, vec3.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                }
            }
        }

        public void hurtTarget(Entity target) {
            ZPiglinForger.this.doHurtTarget(target);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }
}
