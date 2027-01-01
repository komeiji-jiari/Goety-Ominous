package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.projectiles.FlyingItem;
import com.qiuyue.goetyominous.config.lm.LmConfig;
import net.miauczel.legendary_monsters.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public class WarpedFungussusServant extends Summoned implements LmServantDamageMultiplier {

    private static final EntityDataAccessor<Boolean> ATTACKING =
            SynchedEntityData.defineId(WarpedFungussusServant.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout;
    public final AnimationState attackAnimationState = new AnimationState();
    public int attackAnimationTimeout;
    public int dragonDeathTime;
    public final AnimationState deathAnimationState = new AnimationState();
    public int deathAnimationTimeout = 60;

    public WarpedFungussusServant(EntityType<? extends WarpedFungussusServant> entityType, Level level) {
        super(entityType, level);
        this.xpReward = 4;
        this.setNoAi(false);
        this.setPersistenceRequired();
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }

    @Override
    public ItemEntity spawnAtLocation(ItemStack stack) {
        ItemEntity itemEntity = super.spawnAtLocation(stack, 0.0F);
        if (itemEntity != null) {
            itemEntity.setGlowingTag(true);
            itemEntity.setExtendedLifetime();
        }
        return itemEntity;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.WarpedFungussusServantLimit.get();
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.WarpedFungussusServantDamageMultiplier.get();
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
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof WarpedFungussusServant;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.deathAnimationState.isStarted()) {
            --this.deathAnimationTimeout;
            if (this.deathAnimationTimeout <= 0) {
                this.deathAnimationState.stop();
            }
        }
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        }
    }

    private void setupAnimationStates() {
        if (this.deathAnimationTimeout >= 60) {
            if (this.dragonDeathTime > 0 && !this.deathAnimationState.isStarted()) {
                this.deathAnimationState.start(this.tickCount);
                --this.deathAnimationTimeout;
                this.stopAllOtherAnimations();
            }
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = this.random.nextInt(80) + 80;
                this.idleAnimationState.start(this.tickCount);
            } else {
                --this.idleAnimationTimeout;
            }
            if (this.isAttacking() && this.attackAnimationTimeout <= 0) {
                this.attackAnimationTimeout = 29;
                this.attackAnimationState.start(this.tickCount);
            } else {
                --this.attackAnimationTimeout;
            }
            if (!this.isAttacking() && this.attackAnimationTimeout <= 0) {
                this.attackAnimationState.stop();
            }
        }
    }

    @Override
    public void updateWalkAnimation(float pPartialTick) {
        float f = this.getPose() == Pose.STANDING ? Math.min(pPartialTick * 6.0F, 1.0F) : 0.0F;
        this.walkAnimation.update(f, 0.2F);
    }

    public void setAttacking(boolean attacking) {
        this.entityData.set(ATTACKING, attacking);
    }

    public boolean isAttacking() {
        return this.entityData.get(ATTACKING);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACKING, false);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new AttackGoal(this, 3.0D, true));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 3.0F));
        this.goalSelector.addGoal(1, new Summoned.WanderGoal<>(this, this.getFollowSpeed(), 40, 0.001F));
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        LivingEntity target = this.getTarget();
        if (target != null) {
            double targetX = target.getX() - this.getX();
            double targetY = target.getEyeY() - this.getEyeY();
            double targetZ = target.getZ() - this.getZ();
            double horizontalDistance = Math.sqrt(targetX * targetX + targetZ * targetZ);
            float yaw = (float) (Math.atan2(targetZ, targetX) * 57.29577951308232) - 90.0F;
            float pitch = (float) (-(Math.atan2(targetY, horizontalDistance) * 57.29577951308232));
            this.yHeadRot = this.yBodyRot = yaw;
            this.yBodyRot = pitch;
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.WarpedFungussusServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0)
                .add(Attributes.ARMOR, LmConfig.WarpedFungussusServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.1F)
                .add(Attributes.ATTACK_KNOCKBACK, 1.0)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.WarpedFungussusServantDamage.get());
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENDERMAN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENDERMAN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDERMAN_DEATH;
    }

    @Override
    public void die(DamageSource source) {
        if (!this.level().isClientSide && this.getTrueOwner() != null) {
            ItemStack itemStack = new ItemStack(ModItems.WARPED_MUSHROOM_CAP_PART.get());
            FlyingItem flyingItem = new FlyingItem(
                    com.Polarice3.Goety.common.entities.ModEntityType.FLYING_ITEM.get(),
                    this.level(),
                    this.getX(),
                    this.getY(),
                    this.getZ());
            flyingItem.setOwner(this.getTrueOwner());
            flyingItem.setItem(itemStack);
            flyingItem.setParticle(ParticleTypes.HAPPY_VILLAGER);
            this.level().addFreshEntity(flyingItem);
        }
        super.die(source);
        this.dragonDeathTime = 0;
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.LAVA)) {
            return false;
        }
        if (source.is(DamageTypes.IN_FIRE)) {
            return false;
        }
        if (source.is(DamageTypes.ON_FIRE)) {
            return false;
        }
        if (source.getDirectEntity() instanceof ThrownPotion || source.getDirectEntity() instanceof AreaEffectCloud) {
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    protected void tickDeath() {
        ++this.dragonDeathTime;
        if (this.level() instanceof ServerLevel && this.dragonDeathTime > 1 && !this.isSilent()) {
            this.setNoAi(true);
        }
        if (this.dragonDeathTime == 60 && this.level() instanceof ServerLevel) {
            this.remove(Entity.RemovalReason.KILLED);
            this.gameEvent(GameEvent.ENTITY_DIE);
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

    private void stopAllOtherAnimations() {
        this.attackAnimationState.stop();
    }

    public static class AttackGoal extends MeleeAttackGoal {

        private final WarpedFungussusServant entity;
        private int attackDelay = 15;
        private int ticksUntilNextAttack = 15;
        private boolean shouldCountTillNextAttack;

        public AttackGoal(WarpedFungussusServant mob, double speedModifier, boolean followingTargetEvenIfNotSeen) {
            super(mob, speedModifier, followingTargetEvenIfNotSeen);
            this.entity = mob;
        }

        @Override
        public void start() {
            super.start();
            this.attackDelay = 15;
            this.ticksUntilNextAttack = 15;
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity enemy, double distToEnemySqr) {
            if (this.isEnemyWithinAttackDistance(enemy, distToEnemySqr)) {
                this.shouldCountTillNextAttack = true;
                if (this.isTimeToStartAttackAnimation()) {
                    this.entity.setAttacking(true);
                }
                if (this.isTimeToAttack()) {
                    this.mob.getLookControl().setLookAt(enemy.getX(), enemy.getEyeY(), enemy.getZ());
                    this.performAttack(enemy);
                }
            } else {
                this.resetAttackCooldown();
                this.shouldCountTillNextAttack = false;
                this.entity.setAttacking(false);
                this.entity.attackAnimationTimeout = 5;
            }
        }

        private boolean isEnemyWithinAttackDistance(LivingEntity enemy, double distToEnemySqr) {
            return distToEnemySqr <= 18.0D;
        }

        @Override
        protected void resetAttackCooldown() {
            this.ticksUntilNextAttack = this.adjustedTickDelay(this.attackDelay * 2);
        }

        @Override
        protected boolean isTimeToAttack() {
            return this.ticksUntilNextAttack <= 0;
        }

        private boolean isTimeToStartAttackAnimation() {
            return this.ticksUntilNextAttack <= this.attackDelay;
        }

        @Override
        protected int getTicksUntilNextAttack() {
            return this.ticksUntilNextAttack;
        }

        protected void performAttack(LivingEntity enemy) {
            this.resetAttackCooldown();
            this.mob.swing(InteractionHand.MAIN_HAND);
            this.mob.doHurtTarget(enemy);
            if (this.entity.getRandom().nextFloat() < 0.5F) {
                this.teleportRandomly();
            }
            if (enemy instanceof Player player && player.isBlocking()
                    && (player.getMainHandItem().getItem() instanceof ShieldItem
                    || player.getOffhandItem().getItem() instanceof ShieldItem)) {
                Item shieldItem = player.getMainHandItem().getItem() instanceof ShieldItem
                        ? player.getMainHandItem().getItem() : player.getOffhandItem().getItem();
                if (!player.getCooldowns().isOnCooldown(shieldItem)) {
                    player.getCooldowns().addCooldown(shieldItem, 40);
                    if (player.isBlocking()) {
                        player.stopUsingItem();
                    }
                }
            }
        }

        private void teleportRandomly() {
            Vec3 entityPos = this.mob.position();
            Level level = this.mob.level();
            for (int i = 0; i < 10; ++i) {
                double x = entityPos.x() + (this.mob.getRandom().nextDouble() - 0.5D) * 10.0D;
                double z = entityPos.z() + (this.mob.getRandom().nextDouble() - 0.5D) * 10.0D;
                double y = entityPos.y();
                int ix = Mth.floor(x);
                int iz = Mth.floor(z);
                int iy = Mth.floor(y);
                if (!level.isEmptyBlock(new BlockPos(ix, iy, iz))
                        || level.getBlockState(new BlockPos(ix, iy - 1, iz)).isAir()) {
                    continue;
                }
                this.mob.teleportTo(x, y, z);
                return;
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (this.shouldCountTillNextAttack) {
                this.ticksUntilNextAttack = Math.max(this.ticksUntilNextAttack - 1, 0);
            }
        }

        @Override
        public void stop() {
            this.entity.setAttacking(false);
            super.stop();
        }
    }
}
