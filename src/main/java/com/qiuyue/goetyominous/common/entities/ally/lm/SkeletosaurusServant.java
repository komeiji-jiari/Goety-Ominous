package com.qiuyue.goetyominous.common.entities.ally.lm;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.api.items.magic.IWand;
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
import net.miauczel.legendary_monsters.block.ModBlocks;
import net.miauczel.legendary_monsters.effect.ModEffects;
import net.miauczel.legendary_monsters.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.PlayerRideable;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class SkeletosaurusServant extends IAnimatedMiniBossServant implements PlayerRideable {
    private static final int AWAKE_TICKS = 70;
    private int walkAnimationTickCounter = 0;
    private static final int MESSAGE_INTERVAL = 15;
    private int speedDuration = 0;
    private int tailmCooldown = 0;
    private int roarCooldown = 0;
    private int shockCooldown = 0;
    private int tailCooldown = 0;
    private boolean isSpeed = false;
    public int dragonDeathTime;
    public AnimationState sleepAnimationState = new AnimationState();
    public AnimationState tailAnimationState = new AnimationState();
    public AnimationState tailmAnimationState = new AnimationState();
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState awakeAnimationState = new AnimationState();
    public AnimationState biteAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();
    public AnimationState roarAnimationState = new AnimationState();
    public AnimationState shockwaveAnimationState = new AnimationState();

    public SkeletosaurusServant(EntityType<? extends IAnimatedMiniBossServant> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 10;
        this.setNoAi(false);
        this.setPersistenceRequired();
        this.refreshDimensions();
    }

    @Override
    public Predicate<Entity> summonPredicate() {
        return entity -> entity instanceof SkeletosaurusServant;
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return LmConfig.SkeletosaurusServantLimit.get();
    }

    @Override
    public double damageMultiplier() {
        return LmConfig.SkeletosaurusServantDamageMultiplier.get();
    }

    @Override
    public boolean isControlledByLocalInstance() {
        return this.isEffectiveAi();
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        Entity entity = this.getFirstPassenger();
        if (entity instanceof Player player) {
            return player;
        }
        return null;
    }

    @Override
    public boolean isStaying() {
        return (this.entityData.get(SUMMONED_FLAGS) & 2) != 0 && !this.isCommanded();
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        if (!this.getPassengers().isEmpty()) {
            return false;
        }
        if (passenger instanceof Player) {
            return true;
        }
        return passenger instanceof IServant servant
                && (this.getTrueOwner() == null || this.getTrueOwner() == servant.getTrueOwner());
    }

    @Override
    public boolean canBeRidden(LivingEntity livingEntity) {
        return livingEntity instanceof IServant servant
                && (this.getTrueOwner() == null || this.getTrueOwner() == servant.getTrueOwner());
    }

    @Override
    public double getPassengersRidingOffset() {
        return 3.5625D;
    }

    @Override
    protected void updateControlFlags() {
        super.updateControlFlags();
        boolean steering = this.getControllingPassenger() instanceof Player player && (player.zza != 0.0F || player.xxa != 0.0F);
        boolean notInBoat = !(this.getVehicle() instanceof Boat);
        this.goalSelector.setControlFlag(Goal.Flag.MOVE, !steering);
        this.goalSelector.setControlFlag(Goal.Flag.JUMP, !steering && notInBoat);
        this.goalSelector.setControlFlag(Goal.Flag.LOOK, !steering);
        this.goalSelector.setControlFlag(Goal.Flag.TARGET, !steering);
    }

    protected void doPlayerRide(Player player) {
        if (!this.level().isClientSide) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 vec3) {
        float f = player.zza < 0.0F ? 0.5F : 1.0F;
        return new Vec3(player.xxa * 0.35F, 0.0D, player.zza * 0.8F * f);
    }

    @Override
    protected void tickRidden(Player player, Vec3 vec3) {
        super.tickRidden(player, vec3);
        if (player.zza != 0.0F || player.xxa != 0.0F) {
            this.setRot(player.getYRot(), player.getXRot() * 0.25F);
            this.yBodyRot = this.yHeadRot = this.getYRot();
            this.yRotO = this.yHeadRot;
            this.getNavigation().stop();
            this.setTarget(null);
        }
    }

    @Override
    protected float getRiddenSpeed(Player rider) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            ItemStack mainHand = player.getMainHandItem();
            ItemStack offHand = player.getOffhandItem();
            if (this.getTrueOwner() != null && player == this.getTrueOwner()
                    && !player.isCrouching()
                    && !(mainHand.getItem() instanceof IWand) && !(offHand.getItem() instanceof IWand)) {
                Entity passenger = this.getFirstPassenger();
                if (passenger != null && passenger != player) {
                    passenger.stopRiding();
                    return InteractionResult.SUCCESS;
                }
                if (this.getPassengers().isEmpty()) {
                    this.doPlayerRide(player);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public double getFollowSpeed() {
        return 3.0D;
    }

    @Override
    public double getCommandSpeed() {
        return 3.0D;
    }

    public boolean isSpeedy() {
        return this.isSpeed;
    }

    public Crackiness getCrackiness() {
        return Crackiness.byFraction(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public boolean addEffect(MobEffectInstance pEffectInstance, @Nullable Entity pEntity) {
        if (this.isSleep()) {
            return false;
        }
        return super.addEffect(pEffectInstance, pEntity);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    private void runawayMobs() {
        List<LivingEntity> list = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(30.0D, 10.0D, 30.0D));
        for (LivingEntity e : list) {
            if (this.isAlliedTo(e) || ServantAllyUtil.areAllied(this, e) || !(e instanceof PathfinderMob mob) || (mob instanceof TamableAnimal && ((TamableAnimal) mob).isInSittingPose()) || e == this) {
                continue;
            }
            mob.setTarget(null);
            mob.setLastHurtByMob(null);
            if (mob.onGround()) {
                Vec3 randomShake = new Vec3((double) (this.random.nextFloat() - 0.5F), 0.0D, (double) (this.random.nextFloat() - 0.5F)).scale((double) 0.1F);
                mob.setDeltaMovement(mob.getDeltaMovement().multiply((double) 0.7F, 1.0D, (double) 0.7F).add(randomShake));
            }
            mob.getNavigation().stop();
            if (!mob.getNavigation().isDone()) {
                continue;
            }
            Vec3 vec = LandRandomPos.getPosAway(mob, 15, 7, this.position());
            if (vec == null) {
                continue;
            }
            mob.getNavigation().moveTo(vec.x, vec.y, vec.z, 2.0D);
        }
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
        this.updateWithAttack();
        if (this.isSpeedy()) {
            AttributeInstance attributeInstance = this.getAttribute(Attributes.MOVEMENT_SPEED);
            if (attributeInstance != null) {
                attributeInstance.setBaseValue(0.15F);
            }
        } else {
            AttributeInstance attributeInstance = this.getAttribute(Attributes.MOVEMENT_SPEED);
            if (attributeInstance != null) {
                attributeInstance.setBaseValue(0.1F);
            }
        }
        if (this.speedDuration <= 0) {
            this.speedDuration = 0;
            this.isSpeed = false;
        }
        if (this.speedDuration > 0) {
            --this.speedDuration;
        }
        if (this.roarCooldown > 0) {
            --this.roarCooldown;
        }
        if (this.shockCooldown > 0) {
            --this.shockCooldown;
        }
        if (this.tailCooldown > 0) {
            --this.tailCooldown;
        }
        if (this.tailmCooldown > 0) {
            --this.tailmCooldown;
        }
        this.handleWalkingMessage();
    }

    private void handleWalkingMessage() {
        if (this.hasMotion()) {
            ++this.walkAnimationTickCounter;
            if (this.walkAnimationTickCounter >= MESSAGE_INTERVAL) {
                this.walkAnimationTickCounter = 0;
            }
        } else {
            this.walkAnimationTickCounter = 0;
        }
    }

    private boolean hasMotion() {
        return this.getDeltaMovement().lengthSqr() > 0.01D;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(2, new IMoveGoal(this, false, 3.0D));

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 6, 0, 80, 80, 7.0F) {
            public boolean canUse() {
                return super.canUse() && SkeletosaurusServant.this.getRandom().nextFloat() * 42.0F < 16.0F
                        && SkeletosaurusServant.this.shockCooldown <= 0
                        && SkeletosaurusServant.this.getTarget() != null
                        && SkeletosaurusServant.this.getAttackState() != 8
                        && SkeletosaurusServant.this.getAttackState() != 3
                        && SkeletosaurusServant.this.getAttackState() != 6;
            }

            public void stop() {
                super.stop();
                SkeletosaurusServant.this.shockCooldown = 100;
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 7, 0, 50, 50, 7.0F) {
            public boolean canUse() {
                return super.canUse() && SkeletosaurusServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && SkeletosaurusServant.this.tailCooldown <= 0
                        && (SkeletosaurusServant.this.getCrackiness() == Crackiness.NONE || SkeletosaurusServant.this.getCrackiness() == Crackiness.LOW)
                        && SkeletosaurusServant.this.getTarget() != null
                        && SkeletosaurusServant.this.getAttackState() != 6
                        && SkeletosaurusServant.this.getAttackState() != 3
                        && SkeletosaurusServant.this.getAttackState() != 8;
            }

            public void stop() {
                super.stop();
                SkeletosaurusServant.this.tailCooldown = 100;
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 8, 0, 48, 48, 7.0F) {
            public boolean canUse() {
                return super.canUse() && SkeletosaurusServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && SkeletosaurusServant.this.getTarget() != null
                        && SkeletosaurusServant.this.getAttackState() != 6
                        && (SkeletosaurusServant.this.getCrackiness() == Crackiness.HIGH || SkeletosaurusServant.this.getCrackiness() == Crackiness.MEDIUM)
                        && SkeletosaurusServant.this.getAttackState() != 6
                        && SkeletosaurusServant.this.tailmCooldown <= 0
                        && SkeletosaurusServant.this.getAttackState() != 3
                        && SkeletosaurusServant.this.getAttackState() != 7;
            }

            public void stop() {
                super.stop();
                SkeletosaurusServant.this.tailmCooldown = 180;
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoal(this, 0, 3, 0, 20, 20, 6.0F) {
            public boolean canUse() {
                return super.canUse() && SkeletosaurusServant.this.getRandom().nextFloat() * 40.0F < 16.0F
                        && SkeletosaurusServant.this.getTarget() != null;
            }
        });

        this.goalSelector.addGoal(1, new IAttackGoalMin(this, 0, 5, 0, 50, 64, 12.0F, 9.0F) {
            public void start() {
                SkeletosaurusServant.this.isSpeed = false;
                super.start();
            }

            public boolean canUse() {
                return super.canUse() && SkeletosaurusServant.this.getRandom().nextFloat() * 20.0F < 9.0F
                        && SkeletosaurusServant.this.roarCooldown <= 0
                        && SkeletosaurusServant.this.getAttackState() != 6
                        && SkeletosaurusServant.this.getAttackState() != 7
                        && SkeletosaurusServant.this.getAttackState() != 3;
            }

            public void stop() {
                super.stop();
                SkeletosaurusServant.this.isSpeed = true;
                SkeletosaurusServant.this.speedDuration = 40;
                SkeletosaurusServant.this.setInvulnerable(false);
                SkeletosaurusServant.this.roarCooldown = 300;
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

    @Override
    public void baseTick() {
        super.baseTick();
        this.refreshDimensions();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, LmConfig.SkeletosaurusServantHealth.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.FOLLOW_RANGE, 30.0)
                .add(Attributes.ARMOR, LmConfig.SkeletosaurusServantArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.1F)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5)
                .add(Attributes.ATTACK_DAMAGE, LmConfig.SkeletosaurusServantDamage.get());
    }

    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), LmConfig.SkeletosaurusServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), LmConfig.SkeletosaurusServantArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), LmConfig.SkeletosaurusServantDamage.get());
    }

    @Override
    protected void playStepSound(BlockPos pPos, BlockState pBlock) {
        this.playSound(ModSounds.STEP_SOUND.get(), 1.0F, 1.0F);
        LmScreenShake.shake(this.level(), this.position(), 10.0F, 0.05F, 0, 20);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("is_Sleep", this.isSleep());
        compound.putBoolean("isSpeed", this.isSpeed);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setSleep(compound.getBoolean("is_Sleep"));
        this.isSpeed = compound.getBoolean("isSpeed");
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.SKELETON_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return ModSounds.SKELETOSAURUS_HURT3.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.SKELETOSAURUS_DEATH.get();
    }

    @Override
    public void die(DamageSource source) {
        if (!this.level().isClientSide && this.getTrueOwner() != null) {
            ItemStack itemStack = new ItemStack(ModBlocks.SKELETOSAURUS_EGG.get());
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
        this.setAttackState(4);
        this.dragonDeathTime = 0;
    }

    public boolean isSleep() {
        return this.getAttackState() == 1;
    }

    public void setSleep(boolean sleep) {
        this.setAttackState(sleep ? 1 : 0);
    }

    private boolean isStandby() {
        return this.isStaying() && !this.isCommanded() && this.getTarget() == null;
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

    @Override
    protected void tickDeath() {
        ++this.dragonDeathTime;
        if (this.level() instanceof ServerLevel && this.dragonDeathTime > 1 && !this.isSilent()) {
            this.setNoAi(true);
        }
        if (this.dragonDeathTime == 20) {
            LmScreenShake.shake(this.level(), this.position(), 40.0F, 0.1F, 0, 20);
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
        if (input == "biteattack") {
            return this.biteAnimationState;
        }
        if (input == "death") {
            return this.deathAnimationState;
        }
        if (input == "roar") {
            return this.roarAnimationState;
        }
        if (input == "shockwaves") {
            return this.shockwaveAnimationState;
        }
        if (input == "tail") {
            return this.tailAnimationState;
        }
        if (input == "tailm") {
            return this.tailmAnimationState;
        }
        return new AnimationState();
    }

    private void ApplyEffects(float range, float height, float arc, int shieldbreakticks, int Duration) {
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
            if (!(entityHitDistance <= range && entityRelativeAngle <= arc / 2.0F && entityRelativeAngle >= -arc / 2.0F || entityRelativeAngle >= 360.0F - arc / 2.0F) && !(entityRelativeAngle <= -360.0F + arc / 2.0F) || this.isAlliedTo(entityHit) || ServantAllyUtil.areAllied(this, entityHit) || entityHit == this) {
                continue;
            }
            if (!this.level().isClientSide) {
                entityHit.addEffect(new MobEffectInstance(ModEffects.FEAR.get(), Duration, 0));
            }
            if (!(entityHit instanceof Player) || !entityHit.isBlocking() || shieldbreakticks <= 0) {
                continue;
            }
            disableShield(entityHit, shieldbreakticks);
        }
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
                    this.biteAnimationState.startIfStopped(this.tickCount);
                }
                case 4 -> {
                    this.stopAllAnimationStates();
                    this.deathAnimationState.startIfStopped(this.tickCount);
                }
                case 5 -> {
                    this.stopAllAnimationStates();
                    this.roarAnimationState.startIfStopped(this.tickCount);
                }
                case 6 -> {
                    this.stopAllAnimationStates();
                    this.shockwaveAnimationState.startIfStopped(this.tickCount);
                }
                case 7 -> {
                    this.stopAllAnimationStates();
                    this.tailAnimationState.startIfStopped(this.tickCount);
                }
                case 8 -> {
                    this.stopAllAnimationStates();
                    this.tailmAnimationState.startIfStopped(this.tickCount);
                }
            }
        }
        super.onSyncedDataUpdated(key);
    }

    public void stopAllAnimationStates() {
        this.sleepAnimationState.stop();
        this.awakeAnimationState.stop();
        this.tailAnimationState.stop();
        this.tailmAnimationState.stop();
        this.deathAnimationState.stop();
        this.shockwaveAnimationState.stop();
        this.roarAnimationState.stop();
        this.biteAnimationState.stop();
    }

    public void updateWithAttack() {
        if (this.getAttackState() == 6) {
            if (this.attackTicks == 12) {
                this.shockwaveBurst();
            }
            if (this.attackTicks == 13 && this.getTarget() != null) {
                this.shockwaveRing(11, 3.5F, 0.62831855F);
            }
            if (this.attackTicks == 16 && this.getTarget() != null) {
                this.shockwaveRing(14, 4.5F, 0.31415927F);
            }
            if (this.attackTicks == 19 && this.getTarget() != null) {
                this.shockwaveRing(19, 5.5F, 0.25132743F);
            }
            if (this.attackTicks == 21 && this.getTarget() != null) {
                this.shockwaveRing(26, 6.5F, 0.17951958F);
            }
            if (this.attackTicks == 37) {
                this.shockwaveBurst();
            }
            if (this.attackTicks == 40 && this.getTarget() != null) {
                this.shockwaveRing(11, 3.5F, 0.62831855F);
            }
            if (this.attackTicks == 43 && this.getTarget() != null) {
                this.shockwaveRing(14, 4.5F, 0.31415927F);
            }
            if (this.attackTicks == 46 && this.getTarget() != null) {
                this.shockwaveRing(19, 5.5F, 0.25132743F);
            }
            if (this.attackTicks == 49 && this.getTarget() != null) {
                this.shockwaveRing(26, 6.5F, 0.17951958F);
            }
            if (this.attackTicks == 62) {
                this.shockwaveBurst();
            }
            if (this.attackTicks == 65 && this.getTarget() != null) {
                this.shockwaveRing(11, 3.5F, 0.62831855F);
            }
            if (this.attackTicks == 68 && this.getTarget() != null) {
                this.shockwaveRing(14, 4.5F, 0.31415927F);
            }
            if (this.attackTicks == 71 && this.getTarget() != null) {
                this.shockwaveRing(19, 5.5F, 0.25132743F);
            }
            if (this.attackTicks == 74 && this.getTarget() != null) {
                this.shockwaveRing(26, 6.5F, 0.17951958F);
            }
        }
        if (this.getAttackState() == 7) {
            if (this.attackTicks == 7) {
                this.playSound(ModSounds.WEAPON_SPIN.get(), 2.0F, 1.0F);
            }
            if (this.attackTicks == 16) {
                this.AreaAttack(8.0F, 7.0F, 380.0F, 14.0F, 40, false, 0.0F, false, 0.75F, true);
            }
        }
        if (this.getAttackState() == 8) {
            if (this.attackTicks == 7) {
                this.playSound(ModSounds.WEAPON_SPIN.get(), 2.0F, 1.0F);
            }
            if (this.attackTicks == 16) {
                this.AreaAttack(8.0F, 7.0F, 380.0F, 14.0F, 40, false, 0.0F, false, 0.75F, true);
            }
            if (this.attackTicks == 33) {
                this.playSound(ModSounds.WEAPON_SPIN.get(), 2.0F, 1.0F);
            }
            if (this.attackTicks == 36) {
                this.AreaAttack(8.0F, 7.0F, 380.0F, 14.0F, 40, false, 0.0F, false, 0.75F, true);
            }
        }
        if (this.getAttackState() == 3) {
            if (this.attackTicks == 3) {
                this.playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1.0F, 1.0F);
            }
            if (this.attackTicks == 8) {
                this.AreaAttack(8.0F, 5.0F, 380.0F, 9.0F, 40, false, 0.0F, false, 0.75F, false);
            }
        }
        if (this.getAttackState() == 5) {
            if (this.attackTicks == 1) {
                this.playSound(ModSounds.ANCIENT_GUARDIAN_ROAR.get(), 4.0F, 0.75F);
            }
            if (this.attackTicks > 1 && this.attackTicks < 10) {
                this.runawayMobs();
            }
            if (this.attackTicks == 6) {
                this.ApplyEffects(16.0F, 10.0F, 360.0F, 0, 240);
            }
        }
        if (this.getAttackState() == 2) {
            if (this.attackTicks > 23 && this.attackTicks < 33) {
                this.runawayMobs();
            }
            if (this.attackTicks == 23) {
                this.playSound(ModSounds.ANCIENT_GUARDIAN_ROAR.get(), 4.0F, 0.75F);
                this.runawayMobs();
            }
            if (this.attackTicks == 45) {
                this.ApplyEffects(16.0F, 10.0F, 360.0F, 0, 140);
            }
        }
    }

    @Override
    public MobType getMobType() {
        return MobType.UNDEAD;
    }

    private void shockwaveBurst() {
        this.spawnCircleParticle(0.25F, -1.0F, 20.0F, true, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F);
        this.playSound(SoundEvents.DRAGON_FIREBALL_EXPLODE, 2.0F, 1.0F);
        LmScreenShake.shake(this.level(), this.position(), 20.0F, 0.05F, 0, 20);
        if (this.getTarget() != null) {
            this.shockwaveRing(6, 2.5F, 1.2566371F);
        }
    }

    private void shockwaveRing(int count, float radius, float offset) {
        int standingOnY = Mth.floor(this.getY());
        for (int k = 0; k < count; ++k) {
            float f = (float) k * (float) Math.PI * 2.0F / (float) count + offset;
            this.spawnShockwaves(this.getX() + (double) Mth.cos(f) * (double) radius, this.getZ() + (double) Mth.sin(f) * (double) radius, (double) standingOnY, this.getY() + 1.0D, f, 0);
        }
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
            if (!(entityHitDistance <= range && entityRelativeAngle <= arc / 2.0F && entityRelativeAngle >= -arc / 2.0F || entityRelativeAngle >= 360.0F - arc / 2.0F) && !(entityRelativeAngle <= -360.0F + arc / 2.0F) || this.isAlliedTo(entityHit) || ServantAllyUtil.areAllied(this, entityHit) || entityHit instanceof SkeletosaurusServant || entityHit == this) {
                continue;
            }
            entityHit.hurt(this.damageSources().mobAttack(this), damage);
            if (launch) {
                this.playSound(ModSounds.POSESSED_PALADIN_ATTACK.get(), 2.0F, 1.0F);
                this.launch(entityHit, true);
            }
            if (!(entityHit instanceof Player) || !entityHit.isBlocking() || shieldbreakticks <= 0) {
                continue;
            }
            disableShield(entityHit, shieldbreakticks);
        }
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
            this.level().addFreshEntity(new ShockwaveEntity(this.level(), x, (double) blockpos.getY() + d0, z, rotation, delay, this, false, 17.0F));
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
