package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.projectiles.BoneShard;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractBoneBroodMother extends AbstractBroodMother {

    private static final EntityDataAccessor<Integer> BONE_SPIT_PHASE = SynchedEntityData.defineId(AbstractBoneBroodMother.class, EntityDataSerializers.INT);
    public final AnimationState boneSpitAnimationState = new AnimationState();
    private int boneSpitCooldown;

    public AbstractBoneBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractBroodMother.setCustomAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.BroodMotherHealth.get() * 1.5D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.BroodMotherDamage.get() * 1.5D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.BroodMotherHealth.get() * 1.5D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.BroodMotherArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.BroodMotherDamage.get() * 1.5D);
        if (this.getHealth() > this.getMaxHealth()) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    public boolean isAlliedTo(Entity entity) {
        if (entity instanceof IOwned owned && owned.getTrueOwner() == this) {
            return true;
        }
        return super.isAlliedTo(entity);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(BONE_SPIT_PHASE, 0);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (BONE_SPIT_PHASE.equals(key) && this.level().isClientSide) {
            if (this.getBoneSpitPhase() == 1) {
                this.stopAllAnimation();
                this.boneSpitAnimationState.start(this.tickCount);
            } else {
                this.boneSpitAnimationState.stop();
            }
        }
        super.onSyncedDataUpdated(key);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BoneSpitCool", this.boneSpitCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.boneSpitCooldown = tag.getInt("BoneSpitCool");
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.removeAllGoals(goal -> goal.getClass() == AbstractBroodMother.WebGoal.class
                || goal.getClass() == AbstractBroodMother.ChargeGoal.class);
        this.goalSelector.addGoal(1, new BoneChargeGoal());
        this.goalSelector.addGoal(1, new BoneSpitGoal());
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.boneSpitCooldown > 0) {
            --this.boneSpitCooldown;
        }
        LivingEntity target = this.getTarget();
        if (this.isAlive() && !this.isStaying() && target != null && this.getAttackType() == 0 && this.distanceTo(target) >= 4.0F) {
            this.isCircling = true;
            this.circleTargetBone(target);
            MobUtil.instaLook(this, target);
        } else {
            this.isCircling = false;
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.BONE_SPIDER_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.BONE_SPIDER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.BONE_SPIDER_DEATH.get();
    }

    @Override
    public float getVoicePitch() {
        return this.isDeadOrDying() ? 0.75F : super.getVoicePitch();
    }

    @Override
    public void playAmbientSound() {
        this.playSound(ModSounds.BONE_SPIDER_AMBIENT.get(), this.getSoundVolume(), 0.75F);
    }

    @Override
    protected void playHurtSound(DamageSource source) {
        this.playSound(ModSounds.BONE_SPIDER_HURT.get(), this.getSoundVolume(), 0.75F);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSounds.BONE_SPIDER_STEP.get(), 0.15F, 0.75F);
    }

    public int getBoneSpitPhase() {
        return this.entityData.get(BONE_SPIT_PHASE);
    }

    public void setBoneSpitPhase(int phase) {
        this.entityData.set(BONE_SPIT_PHASE, phase);
    }

    public Vec3 getHeadOrigin() {
        Vec3 look = this.getViewVector(1.0F).normalize();
        return new Vec3(this.getX() + look.x * 1.6D, this.getY() + 1.75D + look.y * 1.6D,
                this.getZ() + look.z * 1.6D);
    }

    private void circleTargetBone(Entity target) {
        double t = (double) this.circleTick * 0.5D * 0.8D / 10.0D;
        Vec3 movePos = target.position().add(10.0D * Math.cos(t), 0.0D, 10.0D * Math.sin(t));
        this.getNavigation().moveTo(movePos.x, movePos.y, movePos.z, 1.0D);
    }

    protected void spitBoneVolley(LivingEntity target) {
        Vec3 origin = this.getHeadOrigin();
        Vec3 movement = target.getDeltaMovement();
        double dx = target.getX() + movement.x - origin.x;
        double dy = target.getEyeY() - 1.1D - origin.y;
        double dz = target.getZ() + movement.z - origin.z;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        boolean accurate = this.getRandom().nextBoolean();
        int count = accurate ? this.boneSpitAccurateCount() : this.boneSpitSpreadCount();
        float inaccuracy = accurate ? this.boneSpitAccurateInaccuracy() : this.boneSpitSpreadInaccuracy();
        for (int i = 0; i < count; ++i) {
            BoneShard shard = new BoneShard(this, this.level());
            shard.setPos(origin.x, origin.y, origin.z);
            shard.setBaseDamage(this.boneSpitDamage());
            shard.shoot(dx, dy + horizontal * 0.2D, dz, 1.6F, inaccuracy);
            this.level().addFreshEntity(shard);
        }
        this.playSound(ModSounds.BONE_SPIDER_SPIT.get(), this.getSoundVolume(), 0.75F);
    }

    protected int boneSpitAccurateCount() {
        return 5;
    }

    protected int boneSpitSpreadCount() {
        return 16;
    }

    protected float boneSpitAccurateInaccuracy() {
        return 5.0F;
    }

    protected float boneSpitSpreadInaccuracy() {
        return 15.0F;
    }

    protected double boneSpitDamage() {
        return AttributesConfig.BroodMotherDamage.get();
    }

    public class BoneSpitGoal extends AbstractBroodMother.BroodMotherGoal {

        private static final int FIRE_TICK = 13;
        private static final int END_TICK = 33;
        private int ticks;
        private boolean fired;

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractBoneBroodMother.this.getTarget();
            return target != null && target.isAlive()
                    && AbstractBoneBroodMother.this.getAttackType() == 0
                    && AbstractBoneBroodMother.this.boneSpitCooldown <= 0
                    && AbstractBoneBroodMother.this.meleeTicks <= 0
                    && !AbstractBoneBroodMother.this.isStaying()
                    && !(AbstractBoneBroodMother.this.getControllingPassenger() instanceof Player)
                    && AbstractBoneBroodMother.this.distanceTo(target) >= 4.0F
                    && AbstractBoneBroodMother.this.hasLineOfSight(target);
        }

        @Override
        public boolean canContinueToUse() {
            return this.ticks <= END_TICK
                    && AbstractBoneBroodMother.this.isAlive()
                    && !(AbstractBoneBroodMother.this.getControllingPassenger() instanceof Player);
        }

        @Override
        public boolean isInterruptable() {
            return false;
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.fired = false;
            AbstractBoneBroodMother.this.setBoneSpitPhase(1);
            LivingEntity target = AbstractBoneBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractBoneBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            ++this.ticks;
            LivingEntity target = AbstractBoneBroodMother.this.getTarget();
            if (!this.fired && this.ticks >= FIRE_TICK) {
                this.fired = true;
                if (target != null && target.isAlive() && AbstractBoneBroodMother.this.hasLineOfSight(target)) {
                    AbstractBoneBroodMother.this.spitBoneVolley(target);
                }
            }
        }

        @Override
        public void stop() {
            AbstractBoneBroodMother.this.setBoneSpitPhase(0);
            AbstractBoneBroodMother.this.boneSpitCooldown = MathHelper.secondsToTicks(3);
            this.ticks = 0;
            this.fired = false;
        }
    }

    public class BoneChargeGoal extends AbstractBroodMother.BroodMotherGoal {

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractBoneBroodMother.this.getTarget();
            return target != null
                    && AbstractBoneBroodMother.this.getChargeCooldown() <= 0
                    && !AbstractBoneBroodMother.this.isStaying()
                    && AbstractBoneBroodMother.this.hasLineOfSight(target)
                    && AbstractBoneBroodMother.this.distanceTo(target) < 4.0F;
        }

        @Override
        public boolean canContinueToUse() {
            return (AbstractBoneBroodMother.this.getAttackTicks() <= 25
                    || !AbstractBoneBroodMother.this.onGround() && AbstractBoneBroodMother.this.getAttackTicks() <= 30)
                    && AbstractBoneBroodMother.this.getAttackType() == AbstractBroodMother.CHARGE_ATTACK;
        }

        @Override
        public void start() {
            AbstractBoneBroodMother.this.setAnimationState(AbstractBroodMother.CHARGE);
            AbstractBoneBroodMother.this.setAttackType(AbstractBroodMother.CHARGE_ATTACK);
            LivingEntity target = AbstractBoneBroodMother.this.getTarget();
            if (target != null) {
                MobUtil.instaLook(AbstractBoneBroodMother.this, target);
            }
        }

        @Override
        public void tick() {
            AbstractBoneBroodMother.this.getNavigation().stop();
            AbstractBoneBroodMother.this.getMoveControl().strafe(0.0F, 0.0F);
        }

        @Override
        public void stop() {
            AbstractBoneBroodMother.this.setAnimationState(0);
            AbstractBoneBroodMother.this.setAttackTicks(0);
            AbstractBoneBroodMother.this.setAttackType(0);
            AbstractBoneBroodMother.this.setChargeCooldown(MathHelper.secondsToTicks(5));
        }
    }
}
