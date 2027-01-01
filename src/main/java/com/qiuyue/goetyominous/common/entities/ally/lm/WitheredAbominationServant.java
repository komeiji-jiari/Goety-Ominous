package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.common.entities.projectiles.FlyingItem;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IAttackGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IAttackGoalMin;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IMoveGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.goals.IStateGoal;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.ShockwaveEntity;
import com.qiuyue.goetyominous.compat.lm.LmScreenShake;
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
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.entity.PartEntity;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class WitheredAbominationServant extends IAnimatedMiniBossServant {
    private static final int AWAKE_TICKS = 25;
    private static final EntityDataAccessor<Boolean> DROPPEDHORN1 = SynchedEntityData.defineId(WitheredAbominationServant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DROPPEDHORN2 = SynchedEntityData.defineId(WitheredAbominationServant.class, EntityDataSerializers.BOOLEAN);
    private int stunCooldown = 0;
    private int arm1attackCooldown = 0;
    private int arm2attackCooldown = 35;
    private final WitheredAbominationServantPart[] subEntities;
    public final WitheredAbominationServantPart head;
    private int runcooldown = 0;
    private int smashCooldown = 0;
    public boolean shouldDoExtraDashes = true;
    private int timesToUseDash = 0;
    public AnimationState sweepComboLeftAnimationState = new AnimationState();
    public AnimationState sweepComboRightAnimationState = new AnimationState();
    public AnimationState sleepAnimationState = new AnimationState();
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState awakeAnimationState = new AnimationState();
    public AnimationState attackarm1AnimationState = new AnimationState();
    public AnimationState attackarm2AnimationState = new AnimationState();
    public AnimationState attackarmsAnimationState = new AnimationState();
    public AnimationState attackstunAnimationState = new AnimationState();
    public AnimationState attackComboAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();
    public AnimationState runAnimationState = new AnimationState();
    public AnimationState runpreAnimationState = new AnimationState();
    public AnimationState postRunAnimationState = new AnimationState();
    public int nextSweepType = 1;
    private int abominationDeathTime;

    public WitheredAbominationServant(EntityType<? extends IAnimatedMiniBossServant> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 100;
        this.setNoAi(false);
        this.setPersistenceRequired();
        this.head = new WitheredAbominationServantPart(this, "head", 1.0F, 1.0F);
        this.subEntities = new WitheredAbominationServantPart[]{this.head};
        this.setId(ENTITY_COUNTER.getAndAdd(this.subEntities.length + 1) + 1);
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof WitheredAbominationServant;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.WitheredAbominationServantLimit.get();
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.WitheredAbominationServantDamageMultiplier.get();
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
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DROPPEDHORN1, false);
        this.entityData.define(DROPPEDHORN2, false);
    }

    @Override
    public void setId(int id) {
        super.setId(id);
        for (int i = 0; i < this.subEntities.length; ++i) {
            this.subEntities[i].setId(id + i + 1);
        }
    }

    @Override
    public boolean isMultipartEntity() {
        return false;
    }

    @Override
    public PartEntity<?>[] getParts() {
        return this.subEntities;
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && this.isStandby() && this.getAttackState() == 0) {
            this.setSleep(true);
        }
        super.tick();
        if (!this.level().isClientSide) {
            if (this.getAttackState() == 1 && !this.isStandby()) {
                this.setAttackState(2);
            } else if (this.getAttackState() == 2 && this.attackTicks >= AWAKE_TICKS) {
                this.setSleep(false);
            }
        }
        if (this.runcooldown > 0) {
            --this.runcooldown;
        }
        if (this.smashCooldown > 0) {
            --this.smashCooldown;
        }
        if (this.stunCooldown > 0) {
            --this.stunCooldown;
        }
        if (this.arm1attackCooldown > 0) {
            --this.arm1attackCooldown;
        }
        if (this.arm2attackCooldown > 0) {
            --this.arm2attackCooldown;
        }
        this.updateWithAttack();
        if (this.level().isClientSide) {
            this.idleAnimationState.animateWhen(!this.walkAnimation.isMoving() && this.getAttackState() == 0, this.tickCount);
        }
        if (this.isDeadOrDying()) {
            this.tickDeath();
        }
        Crackiness crackiness = this.getCrackiness();
        if (crackiness == Crackiness.MEDIUM && !this.entityData.get(DROPPEDHORN1)) {
            this.playCrackSound();
            this.entityData.set(DROPPEDHORN1, true);
        }
        if (crackiness == Crackiness.HIGH && !this.entityData.get(DROPPEDHORN2)) {
            this.playCrackSound();
            this.entityData.set(DROPPEDHORN2, true);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.getAttackState() == 2 && this.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
            this.destroy();
        }
        if (this.getAttackState() == 11 && !this.level().isClientSide && ForgeEventFactory.getMobGriefingEvent(this.level(), this)) {
            this.destroy();
        }
    }

    private void playCrackSound() {
        this.level().playSound(null, this.blockPosition(), SoundEvents.TURTLE_EGG_BREAK, SoundSource.NEUTRAL, 2.0F, 1.0F);
        this.level().playSound(null, this.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.NEUTRAL, 15.0F, 1.0F);
    }

    public Crackiness getCrackiness() {
        return Crackiness.byFraction(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public ItemEntity spawnAtLocation(ItemStack stack) {
        ItemEntity itementity = this.spawnAtLocation(stack, 0.0F);
        if (itementity != null) {
            itementity.setGlowingTag(true);
            itementity.setExtendedLifetime();
        }
        return itementity;
    }

    @Override
    public void launch(LivingEntity entity, boolean huge) {
        double deltaX = entity.getX() - this.getX();
        double deltaZ = entity.getZ() - this.getZ();
        double distanceSquared = Math.max(deltaX * deltaX + deltaZ * deltaZ, 1.0E-4);
        float multiplier = huge ? 2.0F : 0.5F;
        entity.knockback(deltaX / distanceSquared * (double) multiplier, 0.35, deltaZ / distanceSquared * (double) multiplier);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("is_Sleep", this.isSleep());
        compound.putBoolean("DroppedHorn1", this.entityData.get(DROPPEDHORN1));
        compound.putBoolean("DroppedHorn2", this.entityData.get(DROPPEDHORN2));
        compound.putInt("StunCooldown", this.stunCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setSleep(compound.getBoolean("is_Sleep"));
        this.entityData.set(DROPPEDHORN1, compound.getBoolean("DroppedHorn1"));
        this.entityData.set(DROPPEDHORN2, compound.getBoolean("DroppedHorn2"));
        this.stunCooldown = compound.getInt("StunCooldown");
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.WitheredAbominationServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0)
                .add(Attributes.ARMOR, LmConfig.WitheredAbominationServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.1F)
                .add(Attributes.ATTACK_KNOCKBACK, 1.0)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.WitheredAbominationServantDamage.get());
    }

    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), LmConfig.WitheredAbominationServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), LmConfig.WitheredAbominationServantArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), LmConfig.WitheredAbominationServantDamage.get());
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(2, new IMoveGoal(this, false, 3.0D));

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 4, 0, 35, 15, 5.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && WitheredAbominationServant.this.getTarget() != null
                        && WitheredAbominationServant.this.getAttackState() != 3
                        && WitheredAbominationServant.this.getAttackState() != 5
                        && WitheredAbominationServant.this.getAttackState() != 6
                        && WitheredAbominationServant.this.getNextSweepType() == 1;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 3, 0, 35, 15, 5.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && WitheredAbominationServant.this.getTarget() != null
                        && WitheredAbominationServant.this.getAttackState() != 5
                        && WitheredAbominationServant.this.getAttackState() != 4
                        && WitheredAbominationServant.this.getAttackState() != 6
                        && WitheredAbominationServant.this.getNextSweepType() == 1;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 14, 0, 40, 40, 5.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && WitheredAbominationServant.this.getTarget() != null
                        && WitheredAbominationServant.this.getAttackState() != 3
                        && WitheredAbominationServant.this.getAttackState() != 5
                        && WitheredAbominationServant.this.getAttackState() != 6
                        && WitheredAbominationServant.this.getNextSweepType() == 2;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 13, 0, 40, 40, 5.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && WitheredAbominationServant.this.getTarget() != null
                        && WitheredAbominationServant.this.getAttackState() != 5
                        && WitheredAbominationServant.this.getAttackState() != 4
                        && WitheredAbominationServant.this.getAttackState() != 6
                        && WitheredAbominationServant.this.getNextSweepType() == 2;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 6, 0, 35, 15, 6.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && WitheredAbominationServant.this.smashCooldown <= 0
                        && WitheredAbominationServant.this.getTarget() != null
                        && WitheredAbominationServant.this.getAttackState() != 3
                        && WitheredAbominationServant.this.getAttackState() != 4
                        && WitheredAbominationServant.this.getAttackState() != 5;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
                WitheredAbominationServant.this.smashCooldown = 40;
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 5, 0, 47, 15, 6.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && WitheredAbominationServant.this.arm2attackCooldown <= 0
                        && WitheredAbominationServant.this.getTarget() != null
                        && WitheredAbominationServant.this.getAttackState() != 3
                        && WitheredAbominationServant.this.getAttackState() != 4
                        && WitheredAbominationServant.this.getAttackState() != 6;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
                WitheredAbominationServant.this.arm2attackCooldown = 100;
            }
        });

        this.goalSelector.addGoal(0, new IStateGoal(this, 12, 10, 11, 20, 100) {
            public void start() {
                super.start();
                if (WitheredAbominationServant.this.timesToUseDash > 0) {
                    --WitheredAbominationServant.this.timesToUseDash;
                }
            }

            public boolean canUse() {
                boolean originalCanUse = super.canUse();
                boolean hasAnyDashLeft = WitheredAbominationServant.this.timesToUseDash > 0;
                LivingEntity target = WitheredAbominationServant.this.getTarget();
                boolean isTargetFarEnough = target != null && WitheredAbominationServant.this.distanceTo(target) >= 5.0F;
                return originalCanUse && hasAnyDashLeft && isTargetFarEnough;
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoalMin(this, 0, 10, 11, 7, 6, 15.0F, 2.0F) {
            public boolean canUse() {
                return super.canUse() && WitheredAbominationServant.this.getRandom().nextFloat() * 100.0F < 9.0F
                        && WitheredAbominationServant.this.runcooldown <= 0;
            }

            public void stop() {
                super.stop();
                WitheredAbominationServant.this.setTimesToUseDashBasedOnCrackiness();
            }

            public void start() {
                WitheredAbominationServant.this.shouldDoExtraDashes = true;
                super.start();
            }
        });

        this.goalSelector.addGoal(1, new IStateGoal(this, 11, 11, 12, 20, 0) {
            public void tick() {
                if (this.entity.onGround()) {
                    Vec3 vector3d = this.entity.getDeltaMovement();
                    float f = this.entity.getYRot() * ((float) Math.PI / 180);
                    Vec3 vector3d1 = new Vec3((double) (-Mth.sin(f)), this.entity.getDeltaMovement().y, (double) Mth.cos(f)).scale(0.5D).add(vector3d.scale(0.65D));
                    this.entity.setDeltaMovement(vector3d1.x, this.entity.getDeltaMovement().y, vector3d1.z);
                }
            }
        });

        this.goalSelector.addGoal(0, new IAttackGoal(this, 11, 12, 0, 30, 40, 3.25F) {
            public void stop() {
                super.stop();
                WitheredAbominationServant.this.runcooldown = 40;
            }
        });

        this.goalSelector.addGoal(0, new IStateGoal(this, 12, 12, 0, 30, 40) {
            public void stop() {
                super.stop();
                WitheredAbominationServant.this.randomizeAllAttackTypes();
                WitheredAbominationServant.this.runcooldown = 40;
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
    public MobType getMobType() {
        return MobType.UNDEAD;
    }

    public void setTimesToUseDashBasedOnCrackiness() {
        switch (this.getCrackiness()) {
            case HIGH -> this.timesToUseDash = 2;
            case MEDIUM -> this.timesToUseDash = 1;
            default -> this.timesToUseDash = 0;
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
        if (input == "attackarm1") {
            return this.attackarm1AnimationState;
        }
        if (input == "attackarm2") {
            return this.attackarm2AnimationState;
        }
        if (input == "attackarms") {
            return this.attackarmsAnimationState;
        }
        if (input == "attackstun") {
            return this.attackstunAnimationState;
        }
        if (input == "death") {
            return this.deathAnimationState;
        }
        if (input == "attackcombo") {
            return this.attackComboAnimationState;
        }
        if (input == "run") {
            return this.runAnimationState;
        }
        if (input == "runpre") {
            return this.runpreAnimationState;
        }
        if (input == "postrun") {
            return this.postRunAnimationState;
        }
        if (input == "sweepcomboright") {
            return this.sweepComboRightAnimationState;
        }
        if (input == "sweepcomboleft") {
            return this.sweepComboLeftAnimationState;
        }
        return new AnimationState();
    }

    public void randomizeAllAttackTypes() {
        this.getRandomSweepAnimation(2);
    }

    public int getNextSweepType() {
        return this.nextSweepType;
    }

    public void getRandomSweepAnimation(int rolls) {
        if (this.getCrackiness() == Crackiness.NONE) {
            this.nextSweepType = 1;
        } else if (this.getCrackiness() == Crackiness.LOW || this.getCrackiness() == Crackiness.HIGH || this.getCrackiness() == Crackiness.MEDIUM) {
            switch (this.random.nextInt(rolls)) {
                case 0 -> this.nextSweepType = 1;
                case 1 -> this.nextSweepType = 2;
            }
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> pKey) {
        if (ATTACK_STATE.equals(pKey) && this.level().isClientSide) {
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
                    this.attackarm1AnimationState.startIfStopped(this.tickCount);
                }
                case 4 -> {
                    this.stopAllAnimationStates();
                    this.attackarm2AnimationState.startIfStopped(this.tickCount);
                }
                case 5 -> {
                    this.stopAllAnimationStates();
                    this.attackarmsAnimationState.startIfStopped(this.tickCount);
                }
                case 6 -> {
                    this.stopAllAnimationStates();
                    this.attackstunAnimationState.startIfStopped(this.tickCount);
                }
                case 8 -> {
                    this.stopAllAnimationStates();
                    this.deathAnimationState.startIfStopped(this.tickCount);
                }
                case 9 -> {
                    this.stopAllAnimationStates();
                    this.attackComboAnimationState.startIfStopped(this.tickCount);
                }
                case 12 -> {
                    this.stopAllAnimationStates();
                    this.postRunAnimationState.startIfStopped(this.tickCount);
                }
                case 11 -> {
                    this.stopAllAnimationStates();
                    this.runAnimationState.startIfStopped(this.tickCount);
                }
                case 10 -> {
                    this.stopAllAnimationStates();
                    this.runpreAnimationState.startIfStopped(this.tickCount);
                }
                case 13 -> {
                    this.stopAllAnimationStates();
                    this.sweepComboLeftAnimationState.startIfStopped(this.tickCount);
                }
                case 14 -> {
                    this.stopAllAnimationStates();
                    this.sweepComboRightAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        super.onSyncedDataUpdated(pKey);
    }

    public void stopAllAnimationStates() {
        this.sleepAnimationState.stop();
        this.awakeAnimationState.stop();
        this.attackarmsAnimationState.stop();
        this.attackstunAnimationState.stop();
        this.attackarm1AnimationState.stop();
        this.attackarm2AnimationState.stop();
        this.attackComboAnimationState.stop();
        this.deathAnimationState.stop();
        this.sweepComboRightAnimationState.stop();
        this.sweepComboLeftAnimationState.stop();
        this.postRunAnimationState.stop();
        this.runAnimationState.stop();
        this.runpreAnimationState.stop();
    }

    @Override
    public void die(DamageSource pDamageSource) {
        if (!this.level().isClientSide && this.getTrueOwner() != null) {
            ItemStack itemStack = new ItemStack(ModItems.WITHERED_HORN.get());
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
        this.abominationDeathTime = 0;
        super.die(pDamageSource);
        this.setAttackState(8);
    }

    public boolean isSleep() {
        return this.getAttackState() == 1 || this.getAttackState() == 2;
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return !this.isSleep() && super.canBeSeenAsEnemy();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.IN_FIRE)) {
            return false;
        }
        if (source.is(DamageTypes.ON_FIRE)) {
            return false;
        }
        if (source.is(DamageTypes.LAVA)) {
            return false;
        }
        if (source.is(DamageTypes.HOT_FLOOR)) {
            return false;
        }
        if (source.getDirectEntity() instanceof ThrownPotion || source.getDirectEntity() instanceof AreaEffectCloud) {
            return false;
        }
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        if (source.is(DamageTypes.WITHER)) {
            return false;
        }
        if (this.isSleep() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean fireImmune() {
        return true;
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
        return true;
    }

    public void setSleep(boolean sleep) {
        this.setAttackState(sleep ? 1 : 0);
    }

    private boolean isStandby() {
        return this.isStaying() && !this.isCommanded() && this.getTarget() == null;
    }

    @Override
    protected void tickDeath() {
        ++this.abominationDeathTime;
        if (this.abominationDeathTime == 35) {
            LmScreenShake.shake(this.level(), this.position(), 40.0F, 0.1F, 0, 20);
        }
        if (this.abominationDeathTime == 100 && this.level() instanceof ServerLevel) {
            this.remove(Entity.RemovalReason.KILLED);
            this.gameEvent(GameEvent.ENTITY_DIE);
        }
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return ModSounds.WITHERED_ABOMINATION_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.WITHERED_ABOMINATION_DEATH.get();
    }

    private void spawnShockwaves(double x, double z, double minY, double maxY, float rotation, int delay) {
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
        if (flag) {
            this.level().addFreshEntity(new ShockwaveEntity(this.level(), x, (double) blockpos.getY() + d0, z, rotation, delay, this, true, 17.0F));
        }
    }

    private void shockwaveRing(int count, float radius, float offset) {
        int standingOnY = Mth.floor(this.getY());
        for (int k = 0; k < count; ++k) {
            float f = (float) k * (float) Math.PI * 2.0F / (float) count + offset;
            this.spawnShockwaves(this.getX() + (double) Mth.cos(f) * (double) radius, this.getZ() + (double) Mth.sin(f) * (double) radius, (double) standingOnY, this.getY() + 1.0D, f, 0);
        }
    }

    public void updateWithAttack() {
        float sweepRange = 4.5F;
        float sweepDamage = 16.5F;
        if (this.getAttackState() == 13) {
            if (this.attackTicks == 8) {
                this.playSound(ModSounds.GENERIC_ARM_SWING.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 13) {
                this.AreaAttack(sweepRange, 6.0F, 150.0F, sweepDamage, 100, false, 5, false, 0.25F, false);
            }
            if (this.attackTicks == 20) {
                this.playSound(ModSounds.GENERIC_ARM_SWING.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 25) {
                this.AreaAttack(sweepRange + 0.1F, 6.0F, 150.0F, sweepDamage, 100, false, 5, false, 0.25F, true);
            }
        }
        if (this.getAttackState() == 14) {
            if (this.attackTicks == 8) {
                this.playSound(ModSounds.GENERIC_ARM_SWING.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 13) {
                this.AreaAttack(sweepRange, 6.0F, 150.0F, sweepDamage, 100, false, 5, false, 0.25F, false);
            }
            if (this.attackTicks == 20) {
                this.playSound(ModSounds.GENERIC_ARM_SWING.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 25) {
                this.AreaAttack(sweepRange + 0.1F, 6.0F, 150.0F, sweepDamage, 100, false, 5, false, 0.25F, true);
            }
        }
        if (this.getAttackState() == 3) {
            if (this.attackTicks == 8) {
                this.playSound(ModSounds.GENERIC_ARM_SWING.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 13) {
                this.AreaAttack(sweepRange, 6.0F, 150.0F, sweepDamage, 100, false, 5, false, 0.25F, true);
            }
        }
        if (this.getAttackState() == 4) {
            if (this.attackTicks == 8) {
                this.playSound(ModSounds.GENERIC_ARM_SWING.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 13) {
                this.AreaAttack(sweepRange, 6.0F, 150.0F, sweepDamage, 100, false, 5, false, 0.25F, true);
            }
        }
        if (this.getAttackState() == 5) {
            if (this.attackTicks == 24) {
                this.AreaAttack(7.0F, 6.0F, 160.0F, 21.0F, 140, false, 5, false, 0.75F, true);
                this.spawnCircleParticle(3.5F, 0.0F, 30.0F, true, 0.8F, 1.0F, 1.0F, 1.0F, 1.0F);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.15F, 0, 20);
                this.playSound(ModSounds.ENDERSENT_ATTACK.get(), 1.0F, 1.0F);
                if (this.getTarget() != null) {
                    this.shockwaveRing(6, 2.5F, 1.2566371F);
                }
            }
            if (this.attackTicks == 27 && this.getTarget() != null) {
                this.shockwaveRing(11, 3.5F, 0.62831855F);
            }
            if (this.attackTicks == 30 && this.getTarget() != null) {
                this.shockwaveRing(14, 4.5F, 0.31415927F);
            }
            if (this.attackTicks == 33 && this.getTarget() != null) {
                this.shockwaveRing(19, 5.5F, 0.25132743F);
            }
        }
        if (this.getAttackState() == 12 && this.attackTicks == 3) {
            this.AreaAttack(6.0F, 4.0F, 120.0F, 15.0F, 120, false, 1, false, 0.75F, true);
        }
        if (this.getAttackState() == 8) {
            if (this.attackTicks == 20) {
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.1F, 0, 20);
            }
        }
        if (this.getAttackState() == 6) {
            if (this.attackTicks == 16 && this.onGround()) {
                LivingEntity target = this.getTarget();
                if (this.getTarget() != null) {
                    double distanceToTarget = this.distanceToSqr(target.getX(), target.getY(), target.getZ());
                    if (distanceToTarget > 16.0D) {
                        Vec3 vector3d = this.getDeltaMovement();
                        float f = this.getYRot() * ((float) Math.PI / 180);
                        Vec3 vector3d1 = new Vec3((double) (-Mth.sin(f)), this.getDeltaMovement().y, (double) Mth.cos(f)).scale(1.8D).add(vector3d.scale(1.5D));
                        this.setDeltaMovement(vector3d1.x, this.getDeltaMovement().y, vector3d1.z);
                    }
                }
            }
            if (this.attackTicks == 22) {
                this.AreaAttack(6.0F, 4.0F, 180.0F, 15.0F, 60, false, 1, false, 0.75F, true);
            }
        }
        if (this.getAttackState() == 9) {
            if (this.attackTicks == 17) {
                this.AreaAttack(6.0F, 4.0F, 60.0F, 10.0F, 30, false, 5, false, 0.4F, true);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.15F, 0, 20);
                this.playSound(ModSounds.ENDERSENT_ATTACK.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 50) {
                this.AreaAttack(6.0F, 4.0F, 60.0F, 10.0F, 30, false, 5, false, 0.4F, true);
                this.makeParticle(0.5F, 9.0F, 1.2F);
                LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.15F, 0, 20);
                this.playSound(ModSounds.ENDERSENT_ATTACK.get(), 1.0F, 1.0F);
            }
            if (this.attackTicks == 57) {
                this.playSound(ModSounds.WITHERED_ABOMINATION_DASH2.get(), 15.0F, 1.0F);
            }
            if (this.attackTicks == 60) {
                if (!(this.getTarget() instanceof Player) && this.getTarget() != null) {
                    this.getTarget().hurt(this.damageSources().mobAttack(this), 16.0F);
                }
                if (this.onGround()) {
                    Vec3 vector3d = this.getDeltaMovement();
                    float f = this.getYRot() * ((float) Math.PI / 180);
                    Vec3 vector3d1 = new Vec3((double) (-Mth.sin(f)), this.getDeltaMovement().y, (double) Mth.cos(f)).scale(1.5D).add(vector3d.scale(1.3D));
                    this.setDeltaMovement(vector3d1.x, this.getDeltaMovement().y, vector3d1.z);
                }
            }
            if (this.attackTicks == 66) {
                this.AreaAttack(4.0F, 4.0F, 60.0F, 14.0F, 60, true, 1, true, 0.75F, false);
                this.makeParticle(0.5F, 9.0F, 1.2F);
            }
        }
    }

    private void destroy() {
        if (!this.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) {
            return;
        }
        AABB aabb = this.getBoundingBox().inflate(this.isSleep() ? 2.0D : 0.5D, 0.2D, this.isSleep() ? 2.0D : 0.5D);
        for (BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(this.getY()), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
            BlockState blockstate = this.level().getBlockState(blockpos);
            if (blockstate.isAir() || !blockstate.canEntityDestroy(this.level(), blockpos, this) || !ForgeEventFactory.onEntityDestroyBlock(this, blockpos, blockstate)) {
                continue;
            }
            float canBreakBlocks = blockstate.getDestroySpeed(this.level(), blockpos);
            if (canBreakBlocks < 0.0F) {
                continue;
            }
            this.level().destroyBlock(blockpos, false, this);
        }
    }

    private void makeParticle(float size, float vec, float math) {
        if (!this.level().isClientSide) {
            for (int i1 = 0; i1 < 80 + this.random.nextInt(6); ++i1) {
                double deltaMovementX = this.getRandom().nextGaussian() * 0.07;
                double deltaMovementY = this.getRandom().nextGaussian() * 0.07;
                double deltaMovementZ = this.getRandom().nextGaussian() * 0.07;
                float f = Mth.cos(this.yBodyRot * ((float) Math.PI / 180));
                float f1 = Mth.sin(this.yBodyRot * ((float) Math.PI / 180));
                float angle = (float) Math.PI / 180 * this.yBodyRot + (float) i1;
                double extraX = (double) size * (double) Mth.sin((float) (Math.PI + (double) angle));
                double extraY = 0.3F;
                double extraZ = (double) size * (double) Mth.cos(angle);
                double theta = (double) this.yBodyRot * (Math.PI / 180);
                double vecX = Math.cos(theta += 1.5707963267948966);
                double vecZ = Math.sin(theta);
                int hitX = Mth.floor(this.getX() + (double) vec * vecX + extraX);
                int hitY = Mth.floor(this.getY());
                int hitZ = Mth.floor(this.getZ() + (double) vec * vecZ + extraZ);
                BlockPos hit = new BlockPos(hitX, hitY, hitZ);
                BlockState block = this.level().getBlockState(hit.below());
                if (block.getRenderShape() == RenderShape.INVISIBLE) {
                    continue;
                }
                ((ServerLevel) this.level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, block), this.getX() + (double) vec * vecX + extraX + (double) (f * math), this.getY() + extraY, this.getZ() + (double) vec * vecZ + extraZ + (double) (f1 * math), 1, deltaMovementX, deltaMovementY, deltaMovementZ, 0.0D);
            }
        }
    }

    private void AreaAttack(float range, float height, float arc, float damage, int shieldbreakticks, boolean stun, int knockback, boolean BNknockback, float Lstrenght, boolean launch) {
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
            if (!inArc || this.isAlliedTo(entityHit) || ServantAllyUtil.areAllied(this, entityHit) || entityHit instanceof WitheredAbominationServant || entityHit == this) {
                continue;
            }
            boolean hurt = entityHit.hurt(this.damageSources().mobAttack(this), damage);
            if (!entityHit.isBlocking()) {
                if (hurt && launch) {
                    if (this.getAttackState() != 13 || this.getAttackState() != 14) {
                        this.launch(entityHit, true);
                    }
                    if (this.getAttackState() == 13 || this.getAttackState() == 14) {
                        this.launch(entityHit, true);
                    }
                    if (this.getAttackState() == 12) {
                        this.launch(entityHit, true);
                    }
                }
                if (hurt) {
                    if (this.getAttackState() == 4 || this.getAttackState() == 3 || this.getAttackState() == 14 || this.getAttackState() == 13) {
                        this.playSound(ModSounds.POSESSED_PALADIN_ATTACK3.get(), 1.0F, 0.5F);
                    }
                    entityHit.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 1), this);
                }
            }
            if (!(entityHit instanceof Player) || !entityHit.isBlocking() || shieldbreakticks <= 0) {
                continue;
            }
            disableShield(entityHit, shieldbreakticks);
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
