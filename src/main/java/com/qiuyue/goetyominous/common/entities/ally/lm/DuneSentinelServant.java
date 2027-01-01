package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.common.entities.ally.golem.RedstoneMonstrosity;
import com.Polarice3.Goety.common.entities.ally.undead.GraveMonstrosity;
import com.Polarice3.Goety.common.entities.projectiles.FlyingItem;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.BigCannonAttackGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.BigCannonShootGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.DuneSentinelBomb;
import com.qiuyue.goetyominous.common.init.lm.LmEntityRegistry;
import com.qiuyue.goetyominous.compat.lm.LmScreenShake;
import com.qiuyue.goetyominous.config.lm.LmConfig;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.miauczel.legendary_monsters.entity.AnimatedMonster.Effect.CameraShakeEntity;
import net.miauczel.legendary_monsters.entity.AnimatedMonster.Mobs.Pets.MossyGolemEntity;
import net.miauczel.legendary_monsters.item.ModItems;
import net.miauczel.legendary_monsters.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class DuneSentinelServant extends IAnimatedMiniBossServant {
    private static final EntityDataAccessor<Boolean> ATTACKING = SynchedEntityData.defineId(DuneSentinelServant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SHOOTING = SynchedEntityData.defineId(DuneSentinelServant.class, EntityDataSerializers.BOOLEAN);
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    public final AnimationState attackAnimationState = new AnimationState();
    public int attackAnimationTimeout = 0;
    public final AnimationState shootAnimationState = new AnimationState();
    public int shootAnimationTimeout = 0;
    public final AnimationState DeathAnimationState = new AnimationState();
    public int DeathAnimationTimeout = 200;
    private static final long ATTACK_ANIMATION_DURATION_MS = 1042L;
    private int shootCooldown = 0;
    private int shootAnimCooldown = 0;
    public int dragonDeathTime;
    private static boolean checkedNetheriteMonstrosity;
    @Nullable
    private static EntityType<?> netheriteMonstrosityType;

    @Nullable
    private static EntityType<?> netheriteMonstrosityType() {
        if (!checkedNetheriteMonstrosity) {
            checkedNetheriteMonstrosity = true;
            netheriteMonstrosityType = ForgeRegistries.ENTITY_TYPES.getValue(
                    new ResourceLocation("goety_cataclysm", "netherite_monstrosity"));
        }
        return netheriteMonstrosityType;
    }

    public static boolean isRideableMount(Entity entity) {
        if (entity instanceof RedstoneMonstrosity || entity instanceof GraveMonstrosity) {
            return true;
        }
        EntityType<?> type = netheriteMonstrosityType();
        return type != null && entity.getType() == type;
    }

    public DuneSentinelServant(EntityType<? extends IAnimatedMiniBossServant> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 2;
        this.setNoAi(false);
        this.setPersistenceRequired();
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof DuneSentinelServant;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.DuneSentinelServantLimit.get();
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.DuneSentinelServantDamageMultiplier.get();
    }

    public void attackTargets(Entity entity1) {
        DamageSource damageSource = this.damageSources().mobAttack(this);
        double damage = 16.0;
        if (entity1 instanceof LivingEntity livingEntity) {
            if (this.level().getDifficulty() == Difficulty.HARD) {
                livingEntity.hurt(damageSource, (float) (damage - 5.0));
            } else if (this.level().getDifficulty() == Difficulty.NORMAL) {
                livingEntity.hurt(damageSource, (float) damage);
            } else if (this.level().getDifficulty() == Difficulty.EASY) {
                livingEntity.hurt(damageSource, (float) (damage + 14.0));
            }
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide && !this.isPassenger()) {
            this.yBodyRot = Mth.approachDegrees(this.yBodyRot, this.yHeadRot, 10.0F);
        }
        if (this.DeathAnimationState.isStarted()) {
            --this.DeathAnimationTimeout;
            if (this.DeathAnimationTimeout <= 0) {
                this.DeathAnimationState.stop();
            }
        }
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        }
        if (this.shootCooldown > 0) {
            --this.shootCooldown;
        }
        if (this.shootAnimCooldown > 0) {
            this.entityData.set(SHOOTING, false);
            --this.shootAnimCooldown;
        } else if (!this.isAttacking() && this.shootAnimCooldown == 0 && this.getTarget() != null) {
            this.entityData.set(SHOOTING, true);
        }
    }

    public Crackiness getCrackiness() {
        return Crackiness.byFraction(this.getHealth() / this.getMaxHealth());
    }

    private void setupAnimationStates() {
        if (this.DeathAnimationTimeout >= 200) {
            if (this.dragonDeathTime > 0 && !this.DeathAnimationState.isStarted()) {
                this.DeathAnimationState.start(this.tickCount);
                --this.DeathAnimationTimeout;
                this.attackAnimationState.stop();
                this.shootAnimationState.stop();
            }
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = this.random.nextInt(40) + 80;
                this.idleAnimationState.start(this.tickCount);
            } else {
                --this.idleAnimationTimeout;
            }
            if (this.isAttacking() && this.attackAnimationTimeout <= 0) {
                if (!this.attackAnimationState.isStarted() || this.attackAnimationState.getAccumulatedTime() >= ATTACK_ANIMATION_DURATION_MS) {
                    this.attackAnimationTimeout = 17;
                    this.attackAnimationState.start(this.tickCount);
                }
            } else {
                --this.attackAnimationTimeout;
            }
            if (this.isShooting() && this.shootAnimationTimeout <= 0 && this.shootCooldown == 0) {
                this.shootAnimationTimeout = 35;
                this.shootAnimationState.start(this.tickCount);
            } else {
                --this.shootAnimationTimeout;
            }
        }
    }

    public void setShooting(boolean shooting) {
        this.entityData.set(SHOOTING, shooting);
    }

    public boolean isShooting() {
        return this.entityData.get(SHOOTING);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACKING, false);
        this.entityData.define(SHOOTING, false);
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
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BigCannonAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(2, new BigCannonShootGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 3.0F));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 3.0D));
    }

    @Override
    public void aiStep() {
        float prevHeadRot = this.yHeadRot;
        float prevXRot = this.getXRot();
        super.aiStep();
        if (this.level().isClientSide && this.getCrackiness() == Crackiness.HIGH) {
            if (this.random.nextInt(24) == 0 && !this.isSilent()) {
                this.level().playLocalSound(this.getX() + 0.5, this.getY() + 0.5, this.getZ() + 0.5, SoundEvents.BLAZE_BURN, this.getSoundSource(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F, false);
            }
            for (int i = 0; (double) i < 0.5; ++i) {
                this.level().addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, this.getRandomX(1.0), this.getRandomY(), this.getRandomZ(1.0), 0.0, 0.025, 0.0);
                this.level().addParticle(ParticleTypes.FLAME, this.getRandomX(1.0), this.getRandomY(), this.getRandomZ(1.0), 0.0, 0.0, 0.0);
            }
        }
        if (this.level().isClientSide && this.getCrackiness() == Crackiness.MEDIUM) {
            if (this.random.nextInt(24) == 0 && !this.isSilent()) {
                this.level().playLocalSound(this.getX() + 0.5, this.getY() + 0.5, this.getZ() + 0.5, SoundEvents.BLAZE_BURN, this.getSoundSource(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F, false);
            }
            for (int i = 0; (double) i < 0.5; ++i) {
                this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(1.0), this.getRandomY(), this.getRandomZ(1.0), 0.0, 0.0, 0.0);
            }
        }
        LivingEntity target = this.getTarget();
        if (target != null) {
            double targetX = target.getX() - this.getX();
            double targetY = target.getEyeY() - this.getEyeY();
            double targetZ = target.getZ() - this.getZ();
            double horizontalDistance = Math.sqrt(targetX * targetX + targetZ * targetZ);
            float yaw = (float) (Math.atan2(targetZ, targetX) * 57.29577951308232) - 90.0F;
            float pitch = (float) (-(Math.atan2(targetY, horizontalDistance) * 57.29577951308232));
            if (!this.isPassenger()) {
                this.yBodyRot = Mth.approachDegrees(this.yBodyRot, yaw, 10.0F);
            }
            float relativeYaw = Mth.clamp(Mth.wrapDegrees(yaw - this.yBodyRot), -30.0F, 30.0F);
            this.yHeadRot = this.yBodyRot + Mth.approachDegrees(Mth.wrapDegrees(prevHeadRot - this.yBodyRot), relativeYaw, 15.0F);
            this.setXRot(Mth.approach(prevXRot, pitch, 10.0F));
            if (this.attackAnimationTimeout <= 0) {
                this.performRangedAttack(target, (float) (horizontalDistance / 20.0D));
                this.attackAnimationTimeout = 20;
            }
        }
    }

    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        DuneSentinelBomb bomb = new DuneSentinelBomb(LmEntityRegistry.DUNE_SENTINEL_BOMB.get(), this.level(), this);
        double d0 = target.getX() - this.getX();
        double d1 = target.getY(0.3333333333333333) - bomb.getY();
        double d2 = target.getZ() - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        bomb.shoot(d0, d1 + d3 * 0.2, d2, 0.8F, 14 - this.level().getDifficulty().getId() * 4);
        bomb.setOwner(this);
        if (Math.random() < 0.5) {
            this.playSound(ModSounds.CANNON_SHOOT_2.get(), 3.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        } else {
            this.playSound(ModSounds.CANNON_SHOOT_1.get(), 3.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        }
        this.level().addFreshEntity(bomb);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.DuneSentinelServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 100.0)
                .add(Attributes.FOLLOW_RANGE, 30.0)
                .add(Attributes.ARMOR, LmConfig.DuneSentinelServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.0)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.DuneSentinelServantDamage.get());
    }

    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), LmConfig.DuneSentinelServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), LmConfig.DuneSentinelServantArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), LmConfig.DuneSentinelServantDamage.get());
    }

    @Override
    public void push(Entity pEntity) {
    }

    @Override
    public void push(double pX, double pY, double pZ) {
    }

    @Override
    public void knockback(double pStrength, double pX, double pZ) {
    }

    public void ResetShootCooldown() {
        this.shootCooldown = 40;
    }

    public void ResetShootAnimCooldown() {
        this.shootAnimCooldown = 40;
    }

    public boolean canShoot() {
        return this.shootCooldown <= 0;
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.shootCooldown = compound.getInt("ShootCooldown");
        this.shootAnimCooldown = compound.getInt("ShootAnimCooldown");
    }

    public void performAreaAttack() {
        double attackRadius = 4.0;
        double attackHeight = 3.0;
        AABB attackBox = new AABB(this.getX() - attackRadius, this.getY(), this.getZ() - attackRadius, this.getX() + attackRadius, this.getY() + attackHeight, this.getZ() + attackRadius);
        List<Entity> entities = this.level().getEntities(this, attackBox);
        for (Entity entity : entities) {
            if (!(entity instanceof LivingEntity livingEntity)) continue;
            if (entity == this || entity == this.getTarget() || entity instanceof MossyGolemEntity || entity instanceof CameraShakeEntity || this.isAlliedTo(livingEntity) || ServantAllyUtil.areAllied(this, livingEntity)) continue;
            this.doHurtTarget(livingEntity);
        }
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return ModSounds.DUNE_SENTINEL_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.DUNE_SENTINEL_DEATH.get();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("ShootCooldown", this.shootCooldown);
        compound.putInt("ShootAnimCooldown", this.shootAnimCooldown);
    }

    @Override
    public void die(DamageSource source) {
        if (!this.level().isClientSide && this.getTrueOwner() != null) {
            ItemStack itemStack = new ItemStack(ModItems.CRYSTAL_OF_SANDSTORM.get());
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
    public void tryKill(Player player) {
        if (this.killChance <= 0) {
            this.warnKill(player);
        } else {
            super.tryKill(player);
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.IN_FIRE)) {
            return false;
        }
        if (LmConfig.DuneSentinelServantProjectileImmunity.get() && source.getDirectEntity() instanceof AbstractArrow) {
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        if (source.is(DamageTypes.EXPLOSION)) {
            return false;
        }
        if (source.is(DamageTypes.PLAYER_EXPLOSION)) {
            return false;
        }
        if (source.is(DamageTypes.MOB_PROJECTILE)) {
            return false;
        }
        if (source.is(DamageTypes.TRIDENT)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    protected void tickDeath() {
        ++this.dragonDeathTime;
        if (this.dragonDeathTime >= 180 && this.dragonDeathTime <= 200) {
            float f = (this.random.nextFloat() - 0.5F) * 8.0F;
            float f1 = (this.random.nextFloat() - 0.5F) * 4.0F;
            float f2 = (this.random.nextFloat() - 0.5F) * 8.0F;
            this.playSound(SoundEvents.GENERIC_EXPLODE, 1.0F, 0.5F);
            this.level().addParticle(ParticleTypes.EXPLOSION_EMITTER, this.getX() + (double) f, this.getY() + 2.0 + (double) f1, this.getZ() + (double) f2, 0.0, 0.0, 0.0);
        }
        if (this.level() instanceof ServerLevel && this.dragonDeathTime > 1 && !this.isSilent()) {
            this.setNoAi(true);
        }
        if (this.dragonDeathTime > 100 && this.level().isClientSide) {
            for (int i = 0; (double) i < 0.5; ++i) {
                this.level().addParticle(ParticleTypes.ASH, this.getRandomX(1.0), this.getRandomY(), this.getRandomZ(1.0), 0.0, 0.025, 0.0);
                this.level().addParticle(ParticleTypes.LAVA, this.getRandomX(1.0), this.getRandomY(), this.getRandomZ(1.0), 0.0, 0.025, 0.0);
                this.level().addParticle(ParticleTypes.FLAME, this.getRandomX(1.0), this.getRandomY(), this.getRandomZ(1.0), 0.0, 0.0, 0.0);
            }
        }
        if (this.dragonDeathTime == 60) {
            this.setRemainingFireTicks(140);
        }
        if (this.dragonDeathTime == 190) {
            LmScreenShake.shake(this.level(), this.position(), 40.0F, 0.1F, 20, 20);
        }
        if (this.dragonDeathTime == 200 && this.level() instanceof ServerLevel) {
            this.remove(Entity.RemovalReason.KILLED);
            this.gameEvent(GameEvent.ENTITY_DIE);
        }
    }

    @Override
    protected boolean canRide(Entity pVehicle) {
        return true;
    }

    @Override
    public boolean isAbleToRide(LivingEntity livingEntity) {
        return isRideableMount(livingEntity)
                && ServantAllyUtil.areAllied(this, livingEntity)
                && livingEntity.isAlive()
                && livingEntity.getFirstPassenger() == null;
    }

    @Override
    public void commandMode() {
        if (this.isCommanded()) {
            LivingEntity commandEntity = this.getCommandPosEntity();
            if (commandEntity != null && commandEntity.isAlive()) {
                this.setCommandTick(this.getCommandTick() - 1);
                if (this.isAbleToRide(commandEntity)) {
                    if (!this.isPassenger() && this.startRiding(commandEntity)) {
                        if (this.getTrueOwner() instanceof Player player) {
                            player.displayClientMessage(Component.translatable("info.goety.servant.dismount"), true);
                        }
                    }
                    this.setCommandPosEntity(null);
                    this.setCommandPos(null);
                } else if (this.getCommandTick() <= 0 || this.getBoundingBox().inflate(1.25D).intersects(commandEntity.getBoundingBox())) {
                    this.setCommandPosEntity(null);
                    this.setCommandPos(null);
                }
            } else {
                BlockPos commandPos = this.getCommandPos();
                if (commandPos != null) {
                    this.setCommandTick(this.getCommandTick() - 1);
                    if (this.getCommandTick() <= 0 || this.getBoundingBox().inflate(0.5D).intersects(new AABB(commandPos))) {
                        this.setCommandPosEntity(null);
                        this.setCommandPos(null);
                    }
                }
            }
        }
    }

    @Override
    @Nullable
    public Entity getControlledVehicle() {
        return null;
    }

    @Override
    public boolean isStaying() {
        return !this.isPassenger() && super.isStaying();
    }

    @Override
    protected float tickHeadTurn(float pYRot, float pAnimHeight) {
        return pAnimHeight;
    }

    @Override
    public void rideTick() {
        final Entity entity = this.getVehicle();
        if (this.isPassenger() && !entity.isAlive()) {
            this.stopRiding();
        } else {
            this.setDeltaMovement(0, 0, 0);
            this.tick();
            if (this.isPassenger()) {
                final Entity mount = this.getVehicle();
                mount.positionRider(this);
                float yaw = mount instanceof LivingEntity livingMount ? livingMount.yBodyRot : mount.getYRot();
                this.setYRot(yaw);
                this.yBodyRot = yaw;
                this.setXRot(0.0F);
            }
        }
    }

    public enum Crackiness {
        NONE(1.0F),
        LOW(0.75F),
        MEDIUM(0.5F),
        HIGH(0.25F);

        private static final List<Crackiness> BY_DAMAGE = Stream.of(values()).sorted(Comparator.comparingDouble(c -> c.fraction)).toList();
        public final float fraction;

        Crackiness(float fraction) {
            this.fraction = fraction;
        }

        public static Crackiness byFraction(float fraction) {
            for (Crackiness crackiness : BY_DAMAGE) {
                if (fraction < crackiness.fraction) {
                    return crackiness;
                }
            }
            return NONE;
        }
    }
}
