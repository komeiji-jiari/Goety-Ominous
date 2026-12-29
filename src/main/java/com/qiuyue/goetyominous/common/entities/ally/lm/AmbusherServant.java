package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.utils.ModDamageSource;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IAttackGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IMoveGoal;
import com.qiuyue.goetyominous.common.init.lm.LmEntityRegistry;
import com.qiuyue.goetyominous.config.lm.LmConfig;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.miauczel.legendary_monsters.sound.ModSounds;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.function.Predicate;

import static com.qiuyue.goetyominous.common.entities.ally.lm.IAnimatedMonsterServant.ATTACK_STATE;

public class AmbusherServant extends IAnimatedMonsterServant {

    public int dragonDeathTime;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState toungueAnimationState = new AnimationState();
    public final AnimationState deathAnimationState = new AnimationState();

    public AmbusherServant(EntityType<? extends AmbusherServant> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 2;
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.AmbusherServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.FOLLOW_RANGE, 14.0)
                .add(Attributes.ARMOR, LmConfig.AmbusherServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.1)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.AmbusherServantDamage.get());
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.AmbusherServantDamageMultiplier.get();
    }

    @Override
    public double getFollowSpeed() {
        return 3.0D;
    }

    @Override
    public double getCommandSpeed() {
        return 3.0D;
    }

    @Override
    public void updateWalkAnimation(float pPartialTick) {
        float f = this.getPose() == Pose.STANDING ? Math.min(pPartialTick * 6.0F, 1.0F) : 0.0F;
        this.walkAnimation.update(f, 0.2F);
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof AmbusherServant;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.AmbusherServantLimit.get();
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(6, new Summoned.WanderGoal<>(this, this.getFollowSpeed(), 40, 0.001F));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 3.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(2, new IMoveGoal(this, false, 3.0D));
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 2, 0, 15, 48, 3.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && AmbusherServant.this.getTarget() != null;
            }
        });
    }

    @Override
    public void tick() {
        super.tick();
        this.updateWithAttack();
    }

    public void updateWithAttack() {
        if (this.getAttackState() == 2) {
            if (this.attackTicks == 1) {
                this.playSound(SoundEvents.SLIME_ATTACK, 1.0F, 1.0F);
            }
            if (this.attackTicks == 8) {
                this.areaAttack(4.0F, 3.0F, 150.0F, 8.0F);
            }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.horizontalCollision && this.isInWall()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.1D, 0.0D, 0.1D));
        }
        LivingEntity target = this.getTarget();
        if (target != null) {
            double targetX = target.getX() - this.getX();
            double targetY = target.getEyeY() - this.getEyeY();
            double targetZ = target.getZ() - this.getZ();
            double horizontalDistance = Math.sqrt(targetX * targetX + targetZ * targetZ);
            float yaw = (float) (Math.atan2(targetZ, targetX) * 57.29577951308232) - 90.0F;
            float pitch = (float) (-(Math.atan2(targetY, horizontalDistance) * 57.29577951308232));
            this.yHeadRot = this.yBodyRot = yaw;
            this.setXRot(pitch);
        }
    }

    private void areaAttack(float range, float height, float arc, float damage) {
        for (LivingEntity entityHit : this.getEntityLivingBaseNearby(range, height, range, range)) {
            double dx = entityHit.getX() - this.getX();
            double dz = entityHit.getZ() - this.getZ();
            float entityHitAngle = (float) ((Math.atan2(dz, dx) * 57.29577951308232 - 90.0) % 360.0);
            float entityAttackingAngle = this.yBodyRot % 360.0F;
            if (entityHitAngle < 0.0F) {
                entityHitAngle += 360.0F;
            }
            if (entityAttackingAngle < 0.0F) {
                entityAttackingAngle += 360.0F;
            }
            float entityRelativeAngle = entityHitAngle - entityAttackingAngle;
            float entityHitDistance = (float) Math.sqrt(dx * dx + dz * dz);
            if ((entityHitDistance <= range && entityRelativeAngle <= arc / 2.0F && entityRelativeAngle >= -arc / 2.0F
                    || entityRelativeAngle >= 360.0F - arc / 2.0F
                    || entityRelativeAngle <= -360.0F + arc / 2.0F)
                    && entityHit == this.getTarget()
                    && !ServantAllyUtil.areAllied(this, entityHit)
                    && entityHit != this
                    && !(entityHit instanceof AmbusherServant)) {
                entityHit.hurt(this.damageSources().mobAttack(this), damage);
            }
        }
    }

    @Override
    public boolean isAlliedTo(Entity pEntity) {
        if (super.isAlliedTo(pEntity)) {
            return true;
        }
        if (pEntity == null) {
            return false;
        }
        LivingEntity owner = this.getOwner();
        if (owner != null) {
            if (pEntity == owner) {
                return true;
            }
            if (pEntity instanceof OwnableEntity other && other.getOwner() == owner) {
                return true;
            }
            return owner.isAlliedTo(pEntity);
        }
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (LmConfig.AmbusherServantProjectileImmunity.get() && source.getDirectEntity() instanceof AbstractArrow) {
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        if (source.is(DamageTypes.TRIDENT)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        this.dragonDeathTime = 0;
        this.setAttackState(3);
        if (source.is(ModDamageSource.DISMISSED)) {
            return;
        }
        if (this.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 3; ++i) {
                SpikebugServant spikebug = new SpikebugServant(LmEntityRegistry.SPIKY_BUG_SERVANT.get(), serverLevel);
                spikebug.copyTrueOwner(this);
                spikebug.setPos(this.getX(), this.getY(), this.getZ());
                spikebug.setDeltaMovement(0.0D, 0.0D, 0.0D);
                serverLevel.addFreshEntity(spikebug);
            }
        }
    }

    @Override
    protected void tickDeath() {
        ++this.dragonDeathTime;
        if (this.level() instanceof ServerLevel && this.dragonDeathTime > 1) {
            this.setNoAi(true);
            if (this.dragonDeathTime == 20) {
                this.remove(Entity.RemovalReason.KILLED);
                this.gameEvent(GameEvent.ENTITY_DIE);
            }
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.ANCIENT_GUARDIAN_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.CHORUSLING_DEATH.get();
    }

    public AnimationState getAnimationState(String input) {
        if ("idle".equals(input)) {
            return this.idleAnimationState;
        }
        if ("toungue".equals(input)) {
            return this.toungueAnimationState;
        }
        if ("death".equals(input)) {
            return this.deathAnimationState;
        }
        return new AnimationState();
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (ATTACK_STATE.equals(accessor) && this.level().isClientSide) {
            switch (this.getAttackState()) {
                case 0 -> this.stopAllAnimationStates();
                case 1 -> {
                    this.stopAllAnimationStates();
                    this.idleAnimationState.startIfStopped(this.tickCount);
                }
                case 2 -> {
                    this.stopAllAnimationStates();
                    this.toungueAnimationState.startIfStopped(this.tickCount);
                }
                case 3 -> {
                    this.stopAllAnimationStates();
                    this.deathAnimationState.startIfStopped(this.tickCount);
                }
                default -> {
                }
            }
        }
        super.onSyncedDataUpdated(accessor);
    }

    public void stopAllAnimationStates() {
        this.idleAnimationState.stop();
        this.toungueAnimationState.stop();
        this.deathAnimationState.stop();
    }
}
