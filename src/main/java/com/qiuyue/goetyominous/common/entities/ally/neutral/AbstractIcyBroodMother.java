package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.client.particles.ShockwaveParticleOption;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.projectiles.IceSpike;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.Polarice3.Goety.utils.SpellExplosion;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractIcyBroodMother extends AbstractBroodMother {

    private static final EntityDataAccessor<Integer> BREATH_PHASE = SynchedEntityData.defineId(AbstractIcyBroodMother.class, EntityDataSerializers.INT);
    public static final int BREATH_ATTACK = 7;
    public static final int FROST_NOVA_ATTACK = 8;
    private static final int BREATH_PARTICLES_PER_TICK = 20;
    private static final float BREATH_FAN_HALF_ANGLE = 30.0F;
    private static final float BREATH_FAN_VERTICAL_HALF_ANGLE = 10.0F;
    private int breathCooldown;
    private int frostNovaCooldown;
    public final AnimationState icyBreathStartAnimationState = new AnimationState();
    public final AnimationState icyBreathLoopAnimationState = new AnimationState();
    public final AnimationState icyBreathEndAnimationState = new AnimationState();

    public AbstractIcyBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(BREATH_PHASE, 0);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (BREATH_PHASE.equals(key) && this.level().isClientSide) {
            switch (this.getBreathPhase()) {
                case 1:
                    this.stopAllAnimation();
                    this.icyBreathLoopAnimationState.stop();
                    this.icyBreathEndAnimationState.stop();
                    this.icyBreathStartAnimationState.start(this.tickCount);
                    break;
                case 2:
                    this.icyBreathStartAnimationState.stop();
                    this.icyBreathEndAnimationState.stop();
                    this.icyBreathLoopAnimationState.start(this.tickCount);
                    break;
                case 3:
                    this.icyBreathStartAnimationState.stop();
                    this.icyBreathLoopAnimationState.stop();
                    this.icyBreathEndAnimationState.start(this.tickCount);
                    break;
                default:
                    this.icyBreathStartAnimationState.stop();
                    this.icyBreathLoopAnimationState.stop();
                    this.icyBreathEndAnimationState.stop();
                    break;
            }
        }
        super.onSyncedDataUpdated(key);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BreathCool", this.breathCooldown);
        tag.putInt("FrostNovaCool", this.frostNovaCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.breathCooldown = tag.getInt("BreathCool");
        this.frostNovaCooldown = tag.getInt("FrostNovaCool");
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.breathCooldown > 0) {
                --this.breathCooldown;
            }
            if (this.frostNovaCooldown > 0) {
                --this.frostNovaCooldown;
            }
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FrostNovaGoal());
        this.goalSelector.addGoal(0, new FrostBreathGoal());
    }

    @Override
    public void attackAI() {
        if (!this.isAlive() || this.level().isClientSide) {
            return;
        }
        if (this.getAttackType() == AbstractBroodMother.WEB_ATTACK) {
            if (this.getAttackTicks() == 7 && this.getTarget() != null) {
                for (int i = 0; i < 12; ++i) {
                    this.performRangedAttack(this.getTarget(), 1.0F);
                }
                this.playSound(ModSounds.ICE_SPIKE_CAST.get(), 1.0F, 1.0F);
            }
            return;
        }
        super.attackAI();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.ICY_SPIDER_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ICY_SPIDER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ICY_SPIDER_DEATH.get();
    }

    @Override
    public float getVoicePitch() {
        return 0.75F;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        IceSpike iceSpike = new IceSpike(this, this.level());
        iceSpike.setPos(iceSpike.getX(), iceSpike.getY() + 1.0D, iceSpike.getZ());
        Vec3 movement = target.getDeltaMovement();
        double dx = target.getX() + movement.x - this.getX();
        double dy = target.getEyeY() - 1.1D - this.getY();
        double dz = target.getZ() + movement.z - this.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        iceSpike.shoot(dx, dy + horizontal * 0.2D, dz, 1.6F, 20.0F);
        this.level().addFreshEntity(iceSpike);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean flag = super.doHurtTarget(target);
        if (flag && target instanceof LivingEntity living) {
            int duration = this.level().getDifficulty() == Difficulty.HARD ? 30 : 15;
            living.addEffect(new MobEffectInstance(GoetyEffects.FREEZING.get(), duration * 20, 1), this);
        }
        return flag;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide && this.isAlive() && this.getBreathPhase() == 2) {
            Vec3 look = this.getViewVector(1.0F).normalize();
            Vec3 origin = new Vec3(
                    this.getX() + look.x * 1.6D,
                    this.getY() + 1.75D + look.y * 1.6D,
                    this.getZ() + look.z * 1.6D);
            for (int i = 0; i < BREATH_PARTICLES_PER_TICK; ++i) {
                double fanRadians = Math.toRadians((this.random.nextFloat() * 2.0F - 1.0F) * BREATH_FAN_HALF_ANGLE);
                double cos = Math.cos(fanRadians);
                double sin = Math.sin(fanRadians);
                double dx = look.x * cos + look.z * sin;
                double dy = look.y;
                double dz = look.z * cos - look.x * sin;
                double spread = 5.0D + this.random.nextDouble() * 2.5D;
                double speed = 0.6D + this.random.nextDouble() * 0.6D;
                dx += this.random.nextGaussian() * 0.0075D * spread;
                dy += this.random.nextGaussian() * 0.0075D * spread;
                dz += this.random.nextGaussian() * 0.0075D * spread;
                this.level().addParticle(ParticleTypes.SNOWFLAKE, origin.x, origin.y, origin.z,
                        dx * speed, dy * speed, dz * speed);
            }
        }
    }

    public int getBreathPhase() {
        return this.entityData.get(BREATH_PHASE);
    }

    public void setBreathPhase(int phase) {
        this.entityData.set(BREATH_PHASE, phase);
    }

    private void breatheFan() {
        if (this.level().isClientSide) {
            return;
        }
        Vec3 eye = this.getEyePosition();
        Vec3 look = this.getViewVector(1.0F).normalize();
        AABB area = this.getBoundingBox().expandTowards(look.scale(20.0D)).inflate(20.0D);
        float damage = (float) (AttributesConfig.BroodMotherDamage.get() / 3.0D);
        for (LivingEntity living : this.level().getEntitiesOfClass(LivingEntity.class, area,
                entity -> entity != this && entity.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(entity) && !MobUtil.areAllies(entity, this))) {
            Vec3 to = living.getEyePosition().subtract(eye);
            double distanceSqr = to.lengthSqr();
            if (distanceSqr > 400.0D || distanceSqr < 1.0E-4D) {
                continue;
            }
            if (!this.hasLineOfSight(living)) {
                continue;
            }
            double distance = Math.sqrt(distanceSqr);
            float yawTo = (float) (Math.atan2(-to.x, to.z) * (180.0D / Math.PI));
            float pitchTo = (float) (-Math.asin(Mth.clamp(to.y / distance, -1.0D, 1.0D)) * (180.0D / Math.PI));
            if (Math.abs(Mth.wrapDegrees(yawTo - this.getYRot())) > BREATH_FAN_HALF_ANGLE) {
                continue;
            }
            if (Math.abs(Mth.wrapDegrees(pitchTo - this.getXRot())) > BREATH_FAN_VERTICAL_HALF_ANGLE) {
                continue;
            }
            if (living.hurt(ModDamageSource.frostBreath(this, this), damage)) {
                living.addEffect(new MobEffectInstance(GoetyEffects.FREEZING.get(), 100, 0), this);
            }
        }
    }

    protected float frostNovaDamage() {
        return (float) (AttributesConfig.BroodMotherDamage.get() * 1.5D);
    }

    private void frostNova() {
        if (this.level().isClientSide) {
            return;
        }
        ServerLevel serverLevel = (ServerLevel) this.level();
        float radius = 5.0F;
        float damage = this.frostNovaDamage();
        new SpellExplosion(serverLevel, this, ModDamageSource.directFreeze(this), this.getX(), this.getY(), this.getZ(), radius, damage) {
            @Override
            public void explodeHurt(Entity target, DamageSource damageSource, double x, double y, double z, double seen, float actualDamage) {
                if (target instanceof LivingEntity living && !MobUtil.areAllies(AbstractIcyBroodMother.this, living) && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(living)) {
                    living.invulnerableTime = 0;
                    super.explodeHurt(target, damageSource, x, y, z, seen, actualDamage);
                    living.addEffect(new MobEffectInstance(GoetyEffects.FREEZING.get(), 100, 0), AbstractIcyBroodMother.this);
                }
            }
        };
        serverLevel.sendParticles(new ShockwaveParticleOption(0.0F, radius * 2.0F, 1),
                this.getX(), this.getY() + 0.5D, this.getZ(), 0, 0.0D, 0.0D, 0.0D, 0.0D);
        this.createParticleBall(serverLevel, this, (int) radius);
        this.playSound(ModSounds.ICE_CHUNK_HIT.get(), 1.0F, 0.5F);
    }

    private void createParticleBall(ServerLevel serverLevel, LivingEntity livingEntity, int radius) {
        double x = livingEntity.getX();
        double y = livingEntity.getY();
        double z = livingEntity.getZ();
        for (int i = -radius; i <= radius; ++i) {
            for (int j = -radius; j <= radius; ++j) {
                for (int k = -radius; k <= radius; ++k) {
                    double dx = (double) j + (livingEntity.getRandom().nextDouble() - livingEntity.getRandom().nextDouble()) * 0.5D;
                    double dy = (double) i + (livingEntity.getRandom().nextDouble() - livingEntity.getRandom().nextDouble()) * 0.5D;
                    double dz = (double) k + (livingEntity.getRandom().nextDouble() - livingEntity.getRandom().nextDouble()) * 0.5D;
                    double length = Math.sqrt(dx * dx + dy * dy + dz * dz) / 0.5D + livingEntity.getRandom().nextGaussian() * 0.05D;
                    serverLevel.sendParticles(ModParticleTypes.FROST_NOVA.get(), x, y, z, 0, dx / length, dy / length, dz / length, 0.5D);
                    if (i != -radius && i != radius && j != -radius && j != radius) {
                        k += radius * 2 - 1;
                    }
                }
            }
        }
    }

    public class FrostNovaGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractIcyBroodMother.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractIcyBroodMother.this.getAttackType() == 0
                    && AbstractIcyBroodMother.this.frostNovaCooldown <= 0
                    && !AbstractIcyBroodMother.this.isStaying()
                    && AbstractIcyBroodMother.this.hasLineOfSight(target)
                    && AbstractIcyBroodMother.this.distanceTo(target) <= 5.0F;
        }

        @Override
        public boolean canContinueToUse() {
            return AbstractIcyBroodMother.this.isAlive()
                    && AbstractIcyBroodMother.this.getAttackType() == FROST_NOVA_ATTACK
                    && AbstractIcyBroodMother.this.getAttackTicks() <= 20;
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            AbstractIcyBroodMother.this.getNavigation().stop();
            AbstractIcyBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            AbstractIcyBroodMother.this.setAnimationState(AbstractBroodMother.CALL);
            AbstractIcyBroodMother.this.setAttackType(FROST_NOVA_ATTACK);
            AbstractIcyBroodMother.this.setAttackTicks(0);
            LivingEntity target = AbstractIcyBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractIcyBroodMother.this, target);
            }
            AbstractIcyBroodMother.this.frostNova();
        }

        @Override
        public void tick() {
            AbstractIcyBroodMother.this.getNavigation().stop();
            AbstractIcyBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
        }

        @Override
        public void stop() {
            AbstractIcyBroodMother.this.setAnimationState(0);
            AbstractIcyBroodMother.this.setAttackTicks(0);
            AbstractIcyBroodMother.this.setAttackType(0);
            AbstractIcyBroodMother.this.frostNovaCooldown = MathHelper.secondsToTicks(5);
        }
    }

    public class FrostBreathGoal extends AbstractBroodMother.BroodMotherGoal {

        private final int startTicks = 15;
        private final int loopTicks = 120;
        private final int endTicks = 30;
        private int ticks;
        private int phase;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractIcyBroodMother.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractIcyBroodMother.this.getAttackType() == 0
                    && AbstractIcyBroodMother.this.breathCooldown <= 0
                    && !AbstractIcyBroodMother.this.isStaying()
                    && AbstractIcyBroodMother.this.hasLineOfSight(target)
                    && AbstractIcyBroodMother.this.distanceTo(target) <= 20.0F
                    && !(AbstractIcyBroodMother.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean canContinueToUse() {
            return this.phase != 0
                    && AbstractIcyBroodMother.this.isAlive()
                    && !(AbstractIcyBroodMother.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.phase = 1;
            AbstractIcyBroodMother.this.getNavigation().stop();
            AbstractIcyBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            AbstractIcyBroodMother.this.setAttackType(BREATH_ATTACK);
            AbstractIcyBroodMother.this.setAttackTicks(0);
            AbstractIcyBroodMother.this.setBreathPhase(1);
            LivingEntity target = AbstractIcyBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractIcyBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            AbstractIcyBroodMother.this.getNavigation().stop();
            AbstractIcyBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
            LivingEntity target = AbstractIcyBroodMother.this.getTarget();
            if (target != null && this.phase != 3) {
                MobUtil.instaLook(AbstractIcyBroodMother.this, target);
                AbstractIcyBroodMother.this.getLookControl().setLookAt(target, 180.0F, 180.0F);
            }
            ++this.ticks;
            if (this.phase == 1) {
                if (this.ticks >= this.startTicks) {
                    this.ticks = 0;
                    this.phase = 2;
                    AbstractIcyBroodMother.this.setBreathPhase(2);
                    AbstractIcyBroodMother.this.playSound(ModSounds.FROST_BREATH.get(), 1.0F,
                            0.8F + AbstractIcyBroodMother.this.getRandom().nextFloat() * 0.4F);
                }
            } else if (this.phase == 2) {
                if (this.ticks % 20 == 0) {
                    AbstractIcyBroodMother.this.playSound(ModSounds.FROST_BREATH.get(), 1.0F,
                            0.8F + AbstractIcyBroodMother.this.getRandom().nextFloat() * 0.4F);
                }
                AbstractIcyBroodMother.this.breatheFan();
                if (this.ticks >= this.loopTicks) {
                    this.ticks = 0;
                    this.phase = 3;
                    AbstractIcyBroodMother.this.setBreathPhase(3);
                }
            } else if (this.phase == 3) {
                if (this.ticks >= this.endTicks) {
                    this.phase = 0;
                }
            }
        }

        @Override
        public void stop() {
            this.phase = 0;
            this.ticks = 0;
            AbstractIcyBroodMother.this.setAnimationState(0);
            AbstractIcyBroodMother.this.setAttackTicks(0);
            AbstractIcyBroodMother.this.setAttackType(0);
            AbstractIcyBroodMother.this.setBreathPhase(0);
            AbstractIcyBroodMother.this.breathCooldown = MathHelper.secondsToTicks(10);
        }
    }
}
