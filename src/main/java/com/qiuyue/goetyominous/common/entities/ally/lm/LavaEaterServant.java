package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.common.entities.projectiles.FlyingItem;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IAttackGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IAttackGoalMin;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IMoveGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IStateGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.FireBreath;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.FireColumnEntity;
import com.qiuyue.goetyominous.common.init.lm.LmEntityRegistry;
import com.qiuyue.goetyominous.config.lm.LmConfig;
import com.qiuyue.goetyominous.utils.ServantAllyUtil;
import net.miauczel.legendary_monsters.item.ModItems;
import net.miauczel.legendary_monsters.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class LavaEaterServant extends IAnimatedMiniBossServant {
    private static final int AWAKE_TICKS = 20;
    public int bigsmashCooldown2 = 0;
    public int bigsmashCooldown = 0;
    public final int SMASH_ANCHOR_COOLDOWN = 100;
    private int teleportCooldown = 0;
    private int anger;
    public int dragonDeathTime;
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState fAnimationState = new AnimationState();
    public AnimationState awakeAnimationState = new AnimationState();
    public AnimationState sleepAnimationState = new AnimationState();
    public AnimationState attackDigAnimationState = new AnimationState();
    public AnimationState attackBiteAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();
    public AnimationState spinAnimationState = new AnimationState();
    public AnimationState slamAnimationState = new AnimationState();

    public LavaEaterServant(EntityType<? extends IAnimatedMiniBossServant> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 5;
        this.setNoAi(false);
        this.setPersistenceRequired();
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof LavaEaterServant;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.LavaEaterServantLimit.get();
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.LavaEaterServantDamageMultiplier.get();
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
    public boolean addEffect(MobEffectInstance pEffectInstance, @Nullable Entity pEntity) {
        if (this.isSleep()) {
            return false;
        }
        return super.addEffect(pEffectInstance, pEntity);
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

    public void resetSmashAnchorCooldown() {
        if (this.bigsmashCooldown <= 0) {
            this.bigsmashCooldown = 100;
        }
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && this.isStandby() && this.getAttackState() == 0) {
            this.setSleep(true);
        }
        if (this.bigsmashCooldown > 0) {
            --this.bigsmashCooldown;
        }
        if (this.bigsmashCooldown2 > 0) {
            --this.bigsmashCooldown2;
        }
        if (this.anger > 0) {
            --this.anger;
        }
        if (this.getAttackState() != 4) {
            this.ejectPassengers();
        }
        this.updateWithAttack();
        super.tick();
        if (!this.level().isClientSide) {
            if (this.getAttackState() == 1 && !this.isStandby()) {
                this.setAttackState(2);
            } else if (this.getAttackState() == 2 && this.attackTicks >= AWAKE_TICKS) {
                this.setSleep(false);
            }
        }
        if (this.teleportCooldown > 0) {
            --this.teleportCooldown;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("is_Sleep", this.isSleep());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setSleep(compound.getBoolean("is_Sleep"));
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(2, new IMoveGoal(this, false, 3.0D));
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 3, 0, 24, 18, 4.5F) {
            @Override
            public boolean canUse() {
                return super.canUse() && LavaEaterServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && LavaEaterServant.this.getTarget() != null
                        && LavaEaterServant.this.getAttackState() != 6
                        && LavaEaterServant.this.getAttackState() != 7;
            }
        });
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 6, 0, 48, 15, 5.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && LavaEaterServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && LavaEaterServant.this.bigsmashCooldown <= 0
                        && LavaEaterServant.this.getTarget() != null
                        && LavaEaterServant.this.getAttackState() != 3
                        && LavaEaterServant.this.getAttackState() != 7;
            }

            @Override
            public void stop() {
                super.stop();
                LavaEaterServant.this.resetSmashAnchorCooldown();
            }
        });
        this.goalSelector.addGoal(1, new FlamethrowerGoal(this, 0, 8, 0, 80, 20, 7.0F, -1.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && LavaEaterServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && LavaEaterServant.this.k()
                        && LavaEaterServant.this.getTarget() != null
                        && LavaEaterServant.this.getAttackState() != 3
                        && LavaEaterServant.this.getAttackState() != 7;
            }

            @Override
            public void stop() {
                super.stop();
                LavaEaterServant.this.anger = 160;
            }
        });
        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 7, 0, 48, 15, 5.0F) {
            @Override
            public boolean canUse() {
                return super.canUse() && LavaEaterServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && LavaEaterServant.this.bigsmashCooldown2 <= 0
                        && LavaEaterServant.this.getTarget() != null
                        && LavaEaterServant.this.getAttackState() != 3
                        && LavaEaterServant.this.getAttackState() != 6;
            }

            @Override
            public void stop() {
                super.stop();
                LavaEaterServant.this.bigsmashCooldown2 = 200;
            }
        });
        this.goalSelector.addGoal(1, new IAttackGoalMin(this, 0, 4, 0, 104, 64, 12.0F, 6.0F) {
            @Override
            public void start() {
                LavaEaterServant.this.setInvulnerable(true);
                super.start();
            }

            @Override
            public boolean canUse() {
                return super.canUse() && LavaEaterServant.this.getRandom().nextFloat() * 20.0F < 9.0F
                        && LavaEaterServant.this.teleportCooldown <= 0;
            }

            @Override
            public void stop() {
                super.stop();
                LavaEaterServant.this.setInvulnerable(false);
                LavaEaterServant.this.teleportCooldown = 300;
            }
        });
        this.goalSelector.addGoal(1, new IStateGoal(this, 1, 1, 0, 0, 0) {
            @Override
            public boolean canContinueToUse() {
                return this.entity.getAttackState() == 1 || this.entity.getAttackState() == 2;
            }

            @Override
            public void stop() {
                if (this.entity.getAttackState() == 1) {
                    super.stop();
                }
            }

            @Override
            public void tick() {
                this.entity.setDeltaMovement(0.0D, this.entity.getDeltaMovement().y, 0.0D);
            }
        });
        this.goalSelector.addGoal(0, new IAttackGoal(this, 1, 2, 0, AWAKE_TICKS, 0, 15.0F));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.horizontalCollision && this.isInWall()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.1D, 0.0D, 0.1D));
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.LavaEaterServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0)
                .add(Attributes.ARMOR, LmConfig.LavaEaterServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.1F)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.LavaEaterServantDamage.get());
    }

    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), LmConfig.LavaEaterServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), LmConfig.LavaEaterServantArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), LmConfig.LavaEaterServantDamage.get());
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return ModSounds.ENDERSENT_HURT1.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.ENDERSENT_DEATH.get();
    }

    @Override
    public void die(DamageSource source) {
        if (!this.level().isClientSide && this.getTrueOwner() != null) {
            ItemStack itemStack = new ItemStack(ModItems.LAVA_EATERS_SKIN.get());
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
        this.setAttackState(5);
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
        return this.getAttackState() != 4;
    }

    public boolean k() {
        return this.anger <= 0;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isSleep() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (!this.level().isClientSide && source.getEntity() instanceof LivingEntity attacker) {
                this.setLastHurtByMob(attacker);
                if (this.getAttackState() == 1) {
                    this.setAttackState(2);
                }
            }
            return false;
        }
        if (source.is(DamageTypes.IN_FIRE)) {
            return false;
        }
        if (LmConfig.LavaEaterServantProjectileImmunity.get() && source.getDirectEntity() instanceof AbstractArrow) {
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        if (source.is(DamageTypes.ON_FIRE)) {
            return false;
        }
        if (source.is(DamageTypes.HOT_FLOOR)) {
            return false;
        }
        if (source.is(DamageTypes.LAVA)) {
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

    public AnimationState getAnimationState(String input) {
        if (input == "sleep") {
            return this.sleepAnimationState;
        }
        if (input == "awake") {
            return this.awakeAnimationState;
        }
        if (input == "idle") {
            return this.idleAnimationState;
        }
        if (input == "dig") {
            return this.attackDigAnimationState;
        }
        if (input == "bite") {
            return this.attackBiteAnimationState;
        }
        if (input == "spin") {
            return this.spinAnimationState;
        }
        if (input == "slam") {
            return this.slamAnimationState;
        }
        if (input == "fire") {
            return this.fAnimationState;
        }
        if (input == "death") {
            return this.deathAnimationState;
        }
        return new AnimationState();
    }

    public boolean isSleep() {
        return this.getAttackState() == 1 || this.getAttackState() == 2;
    }

    public void setSleep(boolean sleep) {
        this.setAttackState(sleep ? 1 : 0);
    }

    private boolean isStandby() {
        return this.isStaying() && !this.isCommanded() && this.getTarget() == null;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (ATTACK_STATE.equals(key) && this.level().isClientSide) {
            switch (this.getAttackState()) {
                case 0 -> this.stopAllAnimationStates();
                case 1 -> {
                    this.stopAllAnimationStates();
                    this.sleepAnimationState.startIfStopped(this.tickCount);
                }
                case 2 -> {
                    this.stopAllAnimationStates();
                    this.awakeAnimationState.startIfStopped(this.tickCount);
                }
                case 3 -> {
                    this.stopAllAnimationStates();
                    this.attackBiteAnimationState.startIfStopped(this.tickCount);
                }
                case 4 -> {
                    this.stopAllAnimationStates();
                    this.attackDigAnimationState.startIfStopped(this.tickCount);
                }
                case 5 -> {
                    this.stopAllAnimationStates();
                    this.deathAnimationState.startIfStopped(this.tickCount);
                }
                case 6 -> {
                    this.stopAllAnimationStates();
                    this.spinAnimationState.startIfStopped(this.tickCount);
                }
                case 7 -> {
                    this.stopAllAnimationStates();
                    this.slamAnimationState.startIfStopped(this.tickCount);
                }
                case 8 -> {
                    this.stopAllAnimationStates();
                    this.fAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        super.onSyncedDataUpdated(key);
    }

    private void launch2(LivingEntity entity, boolean huge) {
        double deltaX = entity.getX() - this.getX();
        double deltaZ = entity.getZ() - this.getZ();
        double distanceSquared = Math.max(deltaX * deltaX + deltaZ * deltaZ, 1.0E-4);
        float multiplier = huge ? 2.0F : 0.5F;
        entity.push(deltaX / distanceSquared * (double) multiplier, huge ? 0.5 : 0.2, deltaZ / distanceSquared * (double) multiplier);
    }

    public void stopAllAnimationStates() {
        this.sleepAnimationState.stop();
        this.fAnimationState.stop();
        this.awakeAnimationState.stop();
        this.deathAnimationState.stop();
        this.attackDigAnimationState.stop();
        this.attackBiteAnimationState.stop();
        this.spinAnimationState.stop();
        this.slamAnimationState.stop();
    }

    private void AreaAttack(float range, float height, float arc, float damage, int shieldbreakticks, boolean stun, float knockback, boolean BNknockback, float Lstrenght, boolean launch) {
        List<LivingEntity> entitiesHit = this.getEntityLivingBaseNearby(range, height, range, range);
        for (LivingEntity entityHit : entitiesHit) {
            float entityHitAngle = (float) ((Math.atan2(entityHit.getZ() - this.getZ(), entityHit.getX() - this.getX()) * 57.29577951308232 - 90.0) % 360.0);
            float entityAttackingAngle = this.yBodyRot % 360.0F;
            if (entityHitAngle < 0.0F) {
                entityHitAngle += 360.0F;
            }
            if (entityAttackingAngle < 0.0F) {
                entityAttackingAngle += 360.0F;
            }
            float entityRelativeAngle = entityHitAngle - entityAttackingAngle;
            float entityHitDistance = (float) Math.sqrt((entityHit.getZ() - this.getZ()) * (entityHit.getZ() - this.getZ()) + (entityHit.getX() - this.getX()) * (entityHit.getX() - this.getX()));
            boolean inArc = entityHitDistance <= range && entityRelativeAngle <= arc / 2.0F && entityRelativeAngle >= -arc / 2.0F
                    || entityRelativeAngle >= 360.0F - arc / 2.0F
                    || entityRelativeAngle <= -360.0F + arc / 2.0F;
            if (!inArc || this.isAlliedTo(entityHit) || ServantAllyUtil.areAllied(this, entityHit) || entityHit instanceof LavaEaterServant || entityHit == this) {
                continue;
            }
            if (this.getAttackState() == 3 && this.attackTicks == 8) {
                entityHit.setRemainingFireTicks(80);
            }
            entityHit.hurt(this.damageSources().mobAttack(this), damage);
            if (launch) {
                if (this.getAttackState() == 6) {
                    this.launch(entityHit, true);
                }
                if (this.getAttackState() == 7) {
                    this.launch2(entityHit, true);
                }
            }
            if (entityHit instanceof Player && entityHit.isBlocking() && shieldbreakticks > 0) {
                disableShield(entityHit, shieldbreakticks);
            }
        }
    }

    private void spawnFire(double x, double z, double minY, double maxY, float rotation, int delay) {
        BlockPos blockpos = new BlockPos((int) x, (int) maxY, (int) z);
        boolean flag = false;
        double d0 = 0.0D;
        do {
            BlockPos blockpos1 = blockpos.below();
            BlockState blockstate = this.level().getBlockState(blockpos1);
            if (!blockstate.isFaceSturdy(this.level(), blockpos1, Direction.UP)) {
                continue;
            }
            if (!this.level().isEmptyBlock(blockpos)) {
                BlockState blockstate1 = this.level().getBlockState(blockpos);
                VoxelShape voxelshape = blockstate1.getCollisionShape(this.level(), blockpos);
                if (!voxelshape.isEmpty()) {
                    d0 = voxelshape.max(Direction.Axis.Y);
                }
            }
            flag = true;
            break;
        } while ((blockpos = blockpos.below()).getY() >= Mth.floor(minY) - 1);
        if (flag && !this.level().isClientSide) {
            this.level().addFreshEntity(new FireColumnEntity(this.level(), x, (double) blockpos.getY() + d0, z, rotation, delay, this));
        }
    }

    private void strikeFire(int rune, double time) {
        for (int i = 0; i < rune; ++i) {
            float throwAngle = (float) i * (float) Math.PI / (float) (rune / 2);
            for (int k = 0; k < 8; ++k) {
                double d2 = 1.15D * (double) (k + 1);
                int d3 = (int) (time * (double) (k + 1));
                this.spawnFire(this.getX() + (double) Mth.cos(throwAngle) * 1.25D * d2, this.getZ() + (double) Mth.sin(throwAngle) * 1.25D * d2, this.getY(), this.getY() + 2.0D, throwAngle, d3);
            }
        }
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    private void teleportToTarget(LivingEntity target) {
        this.teleportTo(target.getX(), target.getY(), target.getZ());
    }

    private void teleportToTarget2(LivingEntity target) {
        this.teleportTo(target.getX() + 2.0D, target.getY(), target.getZ());
    }

    private void spawnDigParticles() {
        for (int i = 0; i < 80; ++i) {
            BlockState block = this.level().getBlockState(this.blockPosition().below());
            double d0 = this.getX() + (this.random.nextDouble() * 2.0D - 1.0D) * (double) this.getBbWidth() * 0.5D;
            double d1 = this.getY() + 0.03D;
            double d2 = this.getZ() + (this.random.nextDouble() * 2.0D - 1.0D) * (double) this.getBbWidth() * 0.5D;
            double d3 = this.random.nextGaussian() * 0.07D;
            double d4 = this.random.nextGaussian() * 0.07D;
            double d5 = this.random.nextGaussian() * 0.07D;
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, block), d0, d1, d2, d3, d4, d5);
        }
    }

    public void updateWithAttack() {
        if (this.getAttackState() == 8) {
            if (this.attackTicks > 5 && this.attackTicks < 60) {
                this.playSound(SoundEvents.WARDEN_SONIC_CHARGE, 1.0F, 1.0F);
            }
            if (this.attackTicks == 13) {
                Vec3 mouthPos = new Vec3(0.0D, 1.0D, 0.0D);
                mouthPos = mouthPos.yRot((float) Math.toRadians(-this.getYRot() - 90.0F));
                mouthPos = mouthPos.add(this.position());
                mouthPos = mouthPos.add(new Vec3(0.0D, 0.0D, 0.0D).xRot((float) Math.toRadians(-this.getXRot())).yRot((float) Math.toRadians(-this.yHeadRot)));
                FireBreath breath = new FireBreath(LmEntityRegistry.FIRE_BREATH.get(), this.level(), 11.0F, this);
                breath.moveTo(mouthPos.x, mouthPos.y, mouthPos.z, this.yHeadRot, this.getXRot());
                this.level().addFreshEntity(breath);
            }
        }
        if (this.getAttackState() == 6 && this.attackTicks == 13) {
            this.AreaAttack(6.7F, 3.0F, 140.0F, 12.0F, 40, false, 0.75F, false, 0.75F, true);
            this.playSound(ModSounds.POSESSED_PALADIN_ATTACK.get(), 2.0F, 1.0F);
        }
        if (this.getAttackState() == 3) {
            if (this.attackTicks == 3) {
                this.playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1.0F, 1.0F);
            }
            if (this.attackTicks == 8) {
                this.AreaAttack(4.5F, 3.0F, 100.0F, 8.0F, 40, false, 0.75F, true, 0.75F, false);
            }
        }
        if (this.getAttackState() == 7 && this.attackTicks == 28) {
            this.playSound(SoundEvents.DRAGON_FIREBALL_EXPLODE, 2.0F, 1.0F);
            this.AreaAttack(7.5F, 6.0F, 200.0F, 16.0F, 40, false, 0.75F, false, 0.75F, true);
            this.strikeFire(10, 0.5D);
            this.spawnCircleParticle(2.0F, 0.0F, 30.0F, true, 5.0F, 1.0F, 0.2F, 0.2F, 1.0F);
        }
        if (this.getAttackState() == 4) {
            if (this.attackTicks > 10 && this.attackTicks < 27 && this.tickCount % 2 == 0) {
                this.playSound(SoundEvents.ROOTED_DIRT_BREAK, 2.0F, 1.0F);
            }
            if (this.attackTicks == 1) {
                this.setInvulnerable(true);
            }
            if (this.attackTicks == 10) {
                this.spawnDigParticles();
            }
            if (this.attackTicks == 20) {
                this.spawnDigParticles();
            }
            if (this.attackTicks == 25) {
                this.setInvisible(true);
                this.spawnDigParticles();
            }
            if (this.attackTicks >= 27 && this.attackTicks <= 50) {
                LivingEntity target = this.getTarget();
                if (target != null && this.distanceToSqr(target.getX(), target.getY(), target.getZ()) < 225.0) {
                    this.teleportToTarget(target);
                }
            }
            if (this.attackTicks > 24 && this.attackTicks < 35 && this.tickCount % 2 == 0) {
                this.playSound(SoundEvents.ROOTED_DIRT_BREAK, 2.0F, 1.0F);
            }
            if (this.attackTicks == 50) {
                this.setInvisible(false);
            }
            if (this.attackTicks == 54) {
                LivingEntity target2 = this.getTarget();
                if (target2 != null) {
                    if (this.getPassengers().isEmpty()) {
                        if (!target2.isBlocking()) {
                            target2.startRiding(this, true);
                        } else if (target2 instanceof Player) {
                            disableShield(target2, 200);
                        }
                    }
                }
                this.spawnDigParticles();
            }
            if (this.attackTicks >= 54 && this.attackTicks <= 90) {
                LivingEntity target3 = this.getTarget();
                if (target3 != null) {
                    if (this.distanceToSqr(target3.getX(), target3.getY(), target3.getZ()) < 9.0) {
                        float m = (float) ((double) target3.getMaxHealth() * 0.01D);
                        if (!this.getPassengers().isEmpty()) {
                            this.AreaAttack(2.0F, 5.0F, 560.0F, 10.0F + m, 0, false, 0.75F, false, 0.75F, false);
                            if (this.tickCount % 5 == 0) {
                                this.heal(2.0F);
                            }
                        }
                        if (target3.isShiftKeyDown()) {
                            target3.setShiftKeyDown(false);
                        }
                    }
                }
                this.setInvulnerable(false);
            }
            if (this.attackTicks == 93) {
                LivingEntity target4 = this.getTarget();
                if (target4 != null) {
                    target4.stopRiding();
                }
            }
            if (this.attackTicks == 95) {
                LivingEntity target5 = this.getTarget();
                if (target5 != null) {
                    this.teleportToTarget2(target5);
                }
            }
            if (!this.getPassengers().isEmpty()) {
                Entity entity = this.getPassengers().get(0);
                LivingEntity target6 = this.getTarget();
                if (target6 != null && target6.isShiftKeyDown()) {
                    target6.setShiftKeyDown(false);
                }
            }
        }
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        return null;
    }

    @Override
    public boolean canRiderInteract() {
        return true;
    }

    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    public class FlamethrowerGoal extends Goal {
        protected final LavaEaterServant entity;
        private final int getattackstate;
        private final int attackstate;
        private final int attackendstate;
        private final int attackMaxtick;
        private final int attackseetick;
        private final float attackrange;
        private final float attackrangemin;

        public FlamethrowerGoal(LavaEaterServant entity, int getattackstate, int attackstate, int attackendstate, int attackMaxtick, int attackseetick, float attackrange, float attackrangemin) {
            this.entity = entity;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
            this.getattackstate = getattackstate;
            this.attackstate = attackstate;
            this.attackendstate = attackendstate;
            this.attackMaxtick = attackMaxtick;
            this.attackseetick = attackseetick;
            this.attackrange = attackrange;
            this.attackrangemin = attackrangemin;
        }

        public FlamethrowerGoal(LavaEaterServant entity, int getattackstate, int attackstate, int attackendstate, int attackMaxtick, int attackseetick, float attackrange, float attackrangemin, EnumSet<Goal.Flag> interruptFlagTypes) {
            this.entity = entity;
            this.setFlags(interruptFlagTypes);
            this.getattackstate = getattackstate;
            this.attackstate = attackstate;
            this.attackendstate = attackendstate;
            this.attackMaxtick = attackMaxtick;
            this.attackseetick = attackseetick;
            this.attackrange = attackrange;
            this.attackrangemin = attackrangemin;
        }

        @Override
        public boolean canUse() {
            LivingEntity target = this.entity.getTarget();
            return target != null && target.isAlive() && this.entity.distanceTo(target) < this.attackrange
                    && this.entity.getAttackState() == this.getattackstate
                    && this.entity.distanceTo(target) > this.attackrangemin;
        }

        @Override
        public void start() {
            this.entity.setAttackState(this.attackstate);
        }

        @Override
        public void stop() {
            this.entity.setAttackState(this.attackendstate);
            this.entity.attackCooldown = 0;
        }

        @Override
        public boolean canContinueToUse() {
            return this.entity.attackTicks < this.attackMaxtick;
        }

        @Override
        public void tick() {
            float laserSpeed = 0.0F;
            LivingEntity target = this.entity.getTarget();
            if (target != null) {
                float distanceToTarget = this.entity.distanceTo(target);
                laserSpeed = Math.min(3.76F, Math.max(0.54F, distanceToTarget / 5.0F));
            }
            float yRotSpeed = 1.5F + laserSpeed;
            if (this.entity.attackTicks < this.attackseetick && target != null) {
                this.entity.setYRot(this.entity.yBodyRotO);
            } else if (this.entity.attackTicks > this.attackseetick && target != null) {
                this.entity.getLookControl().setLookAt(target.getX(), target.getY() + (double) (target.getBbHeight() / 2.0F), target.getZ(), yRotSpeed, 90.0F);
            } else if (target == null) {
                this.entity.setYRot(LavaEaterServant.this.getYRot());
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return false;
        }
    }
}
