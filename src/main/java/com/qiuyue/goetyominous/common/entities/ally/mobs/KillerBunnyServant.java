package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ally.AnimalSummon;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.init.ModMobType;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

public class KillerBunnyServant extends AnimalSummon {

    private static final TagKey<Item> GOETY_MEAT = TagKey.create(Registries.ITEM, new ResourceLocation("goety", "meat"));
    private static final Ingredient KILLER_BUNNY_MEAT = Ingredient.merge(List.of(
            Ingredient.of(GOETY_MEAT),
            Ingredient.of(Items.ROTTEN_FLESH)));
    private static final Ingredient KILLER_BUNNY_FOOD = Ingredient.of(Items.CARROT, Items.GOLDEN_CARROT, Blocks.DANDELION);
    private static final EntityDimensions BABY_DIMENSIONS = EntityDimensions.scalable(0.24F, 0.4F);

    public final AnimationState hopAnimationState = new AnimationState();
    public final AnimationState idleHeadTiltAnimationState = new AnimationState();
    private int idleAnimationTimeout = this.random.nextInt(40) + 180;
    private int jumpTicks;
    private int jumpDuration;
    private boolean wasOnGround;
    private int jumpDelayTicks;
    private int happyCool;

    public KillerBunnyServant(EntityType<? extends KillerBunnyServant> type, Level level) {
        super(type, level);
        this.jumpControl = new HopJumpControl(this);
        this.moveControl = new HopMoveControl(this);
        this.setSpeedModifier(0.0D);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.KillerBunnyServantHealth.get())
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.KillerBunnyServantDamage.get());
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new ClimbOnTopOfPowderSnowGoal(this, this.level()));
        this.goalSelector.addGoal(1, new AnimalSummon.BreedGoal(this, 0.8D));
        this.goalSelector.addGoal(3, new KillerBunnyAttackGoal(this));
        this.goalSelector.addGoal(4, new EatKillerBunnyGoal(this));
        this.goalSelector.addGoal(4, new EatDroppedMeatGoal(this));
        this.goalSelector.addGoal(6, new Summoned.WanderGoal<>(this, 0.6D));
        super.registerGoals();
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers());
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.KillerBunnyServantHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.KillerBunnyServantDamage.get());
    }

    @Override
    public void setUpgraded(boolean upgraded) {
        super.setUpgraded(upgraded);
        AttributeInstance attack = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attack != null) {
            if (upgraded) {
                attack.setBaseValue(AttributesConfig.KillerBunnyServantDamage.get() + 4.0D);
            } else {
                attack.setBaseValue(AttributesConfig.KillerBunnyServantDamage.get());
            }
        }
        this.setHealth(this.getMaxHealth());
    }

    @Override
    public MobType getMobType() {
        return ModMobType.NATURAL;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return KILLER_BUNNY_FOOD.test(stack);
    }

    private static boolean isMeat(ItemStack stack) {
        return KILLER_BUNNY_MEAT.test(stack);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (this.getTrueOwner() != null && player == this.getTrueOwner()) {
            if (isMeat(itemstack) && this.getHealth() < this.getMaxHealth()) {
                this.healFromMeat(itemstack);
                if (!player.getAbilities().instabuild) {
                    itemstack.shrink(1);
                }
                player.swing(hand);
                return InteractionResult.SUCCESS;
            }
            if (player.getMainHandItem().isEmpty() && this.happyCool <= 0) {
                this.happyCool = 40;
                this.level().broadcastEntityEvent(this, (byte) 102);
                this.playSound(SoundEvents.RABBIT_AMBIENT, 1.0F, 0.5F);
                this.heal(1.0F);
                return InteractionResult.SUCCESS;
            }
        }
        return super.mobInteract(player, hand);
    }

    private void healFromMeat(ItemStack stack) {
        FoodProperties foodProperties = stack.getFoodProperties(this);
        if (foodProperties == null) {
            return;
        }
        this.heal((float) foodProperties.getNutrition());
        this.gameEvent(GameEvent.EAT, this);
        if (this.level() instanceof ServerLevel serverLevel) {
            for (int i = 0; i < 7; ++i) {
                double d0 = this.random.nextGaussian() * 0.02D;
                double d1 = this.random.nextGaussian() * 0.02D;
                double d2 = this.random.nextGaussian() * 0.02D;
                serverLevel.sendParticles(ParticleTypes.HEART, this.getRandomX(1.0D), this.getY() + this.getBbHeight() + 0.3F, this.getRandomZ(1.0D), 1, d0, d1, d2, 0.5F);
            }
        }
    }

    private void eatDroppedMeat(ItemEntity item) {
        if (this.level().isClientSide || this.getHealth() >= this.getMaxHealth()) {
            return;
        }
        ItemStack stack = item.getItem();
        if (stack.isEmpty() || !isMeat(stack)) {
            return;
        }
        this.healFromMeat(stack);
        stack.shrink(1);
        if (stack.isEmpty()) {
            item.discard();
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return super.isInvulnerableTo(source) || source.is(DamageTypes.THORNS);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return this.isBaby() ? BABY_DIMENSIONS : super.getDimensions(pose);
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return this.isBaby() ? 0.39F : 0.59F;
    }

    @Override
    public Vec3 getLeashOffset() {
        return new Vec3(0.0D, (double) (0.6F * this.getEyeHeight()), (double) (this.getBbWidth() * 0.4F));
    }

    @Override
    public void setBaby(boolean baby) {
        this.setAge(baby ? -9600 : 0);
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel level, AnimalSummon partner) {
        int count = this.random.nextInt(3) + 1;
        for (int i = 0; i < count; i++) {
            AnimalSummon baby = this.getBreedOffspring(level, partner);
            if (baby == null) {
                continue;
            }
            baby.setBaby(true);
            baby.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
            baby.copyTrueOwner(this);
            level.addFreshEntityWithPassengers(baby);
        }
        this.finalizeSpawnChildFromBreeding(level, partner, null);
    }

    @Override
    public void finalizeSpawnChildFromBreeding(ServerLevel level, AnimalSummon partner, AnimalSummon baby) {
        super.finalizeSpawnChildFromBreeding(level, partner, baby);
        this.setAge(2400);
        partner.setAge(2400);
    }

    @Override
    public void baseTick() {
        super.baseTick();
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        }
    }

    private void setupAnimationStates() {
        if (this.shouldPlayIdleAnimation()) {
            this.idleAnimationTimeout = this.random.nextInt(40) + 180;
            this.idleHeadTiltAnimationState.start(this.tickCount);
        } else if (this.jumpTicks > 0) {
            this.hopAnimationState.startIfStopped(this.tickCount);
            this.idleHeadTiltAnimationState.stop();
        } else {
            --this.idleAnimationTimeout;
            this.hopAnimationState.stop();
        }
    }

    private boolean shouldPlayIdleAnimation() {
        return this.idleAnimationTimeout <= 0 && !this.isLeashed() && !this.isNoAi();
    }

    @Override
    public boolean canMate(AnimalSummon other) {
        return super.canMate(other) && Objects.equals(this.getTrueOwner(), other.getTrueOwner());
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return MobsConfig.KillerBunnyServantLimit.get();
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        this.playSound(SoundEvents.RABBIT_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
        boolean flag = super.doHurtTarget(target);
        if (flag && this.isUpgraded() && target instanceof LivingEntity livingEntity) {
            livingEntity.addEffect(new MobEffectInstance(GoetyEffects.WANE.get(), 100, 0), this);
        }
        return flag;
    }

    @Override
    public void uncreditedKill(LivingEntity target) {
        if (!(target instanceof Animal || target instanceof Zombie || target instanceof AbstractSkeleton)) {
            return;
        }
        if (!this.level().getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT)) {
            return;
        }
        int count = 1 + this.random.nextInt(4);
        this.level().addFreshEntity(new ItemEntity(this.level(), target.getX(), target.getY(), target.getZ(), new ItemStack(Items.BONE_MEAL, count)));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.happyCool > 0) {
            --this.happyCool;
        }
        if (this.jumpTicks != this.jumpDuration) {
            ++this.jumpTicks;
        } else if (this.jumpDuration != 0) {
            this.jumpTicks = 0;
            this.jumpDuration = 0;
            this.setJumping(false);
        }
    }

    @Override
    protected void customServerAiStep() {
        if (this.jumpDelayTicks > 0) {
            --this.jumpDelayTicks;
        }
        if (this.onGround()) {
            if (!this.wasOnGround) {
                this.setJumping(false);
                this.checkLandingDelay();
            }
            LivingEntity target = this.getTarget();
            if (this.jumpDelayTicks == 0 && target != null && this.distanceToSqr(target) < 16.0D) {
                this.facePoint(target.getX(), target.getZ());
                this.moveControl.setWantedPosition(target.getX(), target.getY(), target.getZ(), this.moveControl.getSpeedModifier());
                this.startJumping();
                this.wasOnGround = true;
            }
            HopJumpControl hopJumpControl = (HopJumpControl) this.jumpControl;
            if (!hopJumpControl.wantJump()) {
                if (this.moveControl.hasWanted() && this.jumpDelayTicks == 0) {
                    Path path = this.getNavigation().getPath();
                    Vec3 vec3 = new Vec3(this.moveControl.getWantedX(), this.moveControl.getWantedY(), this.moveControl.getWantedZ());
                    if (path != null && !path.isDone()) {
                        vec3 = path.getNextEntityPos(this);
                    }
                    this.facePoint(vec3.x, vec3.z);
                    this.startJumping();
                }
            } else if (!hopJumpControl.canJump()) {
                hopJumpControl.setCanJump(true);
            }
        }
        this.wasOnGround = this.onGround();
    }

    @Override
    protected float getJumpPower() {
        float power = 0.3F;
        if (this.moveControl.getSpeedModifier() <= 0.6D) {
            power = 0.2F;
        }
        Path path = this.getNavigation().getPath();
        if (path != null && !path.isDone()) {
            Vec3 vec3 = path.getNextEntityPos(this);
            if (vec3.y > this.getY() + 0.5D) {
                power = 0.5F;
            }
        }
        if (this.horizontalCollision || this.jumping && this.moveControl.getWantedY() > this.getY() + 0.5D) {
            power = 0.5F;
        }
        return power * this.getBlockJumpFactor() + this.getJumpBoostPower();
    }

    @Override
    public void jumpFromGround() {
        super.jumpFromGround();
        double speed = this.moveControl.getSpeedModifier();
        if (speed > 0.0D && this.getDeltaMovement().horizontalDistanceSqr() < 0.01D) {
            this.moveRelative(0.1F, new Vec3(0.0D, this.isBaby() ? 0.5D : 1.5D, 1.0D));
        }
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte) 1);
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 1) {
            this.spawnSprintParticle();
            this.jumpDuration = 15;
            this.jumpTicks = 0;
        } else if (id == 102) {
            this.happyCool = 40;
            this.playSound(SoundEvents.WOLF_AMBIENT, 1.0F, 0.5F);
            this.addParticlesAroundSelf(ParticleTypes.HEART);
        } else {
            super.handleEntityEvent(id);
        }
    }

    protected void addParticlesAroundSelf(ParticleOptions particle) {
        for (int i = 0; i < 5; ++i) {
            double d0 = this.random.nextGaussian() * 0.02D;
            double d1 = this.random.nextGaussian() * 0.02D;
            double d2 = this.random.nextGaussian() * 0.02D;
            this.level().addParticle(particle, this.getRandomX(1.0D), this.getRandomY() + 1.0D, this.getRandomZ(1.0D), d0, d1, d2);
        }
    }

    public void startJumping() {
        this.setJumping(true);
        this.jumpDuration = 15;
        this.jumpTicks = 0;
    }

    private boolean isHopping() {
        return this.jumping;
    }

    private HopJumpControl hopJumpControl() {
        return (HopJumpControl) this.jumpControl;
    }

    public void setSpeedModifier(double speed) {
        this.getNavigation().setSpeedModifier(speed);
        this.moveControl.setWantedPosition(this.moveControl.getWantedX(), this.moveControl.getWantedY(), this.moveControl.getWantedZ(), speed);
    }

    private void facePoint(double x, double z) {
        this.setYRot((float) (Mth.atan2(z - this.getZ(), x - this.getX()) * (180.0D / Math.PI)) - 90.0F);
    }

    private void setLandingDelay() {
        this.jumpDelayTicks = this.moveControl.getSpeedModifier() < 2.2D ? 10 : 3;
    }

    private void checkLandingDelay() {
        this.setLandingDelay();
        ((HopJumpControl) this.jumpControl).setCanJump(false);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.RABBIT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.RABBIT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.RABBIT_DEATH;
    }

    @Override
    public void setJumping(boolean jumping) {
        super.setJumping(jumping);
        if (jumping) {
            this.playSound(SoundEvents.RABBIT_JUMP, this.getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * 0.8F);
        }
    }

    @Override
    public SoundSource getSoundSource() {
        return SoundSource.HOSTILE;
    }

    @Override
    public boolean canSpawnSprintParticle() {
        return false;
    }

    public float getJumpCompletion(float partialTick) {
        return this.jumpDuration == 0 ? 0.0F : ((float) this.jumpTicks + partialTick) / (float) this.jumpDuration;
    }

    private static class EatKillerBunnyGoal extends Goal {
        private static final double PACK_RADIUS = 8.0D;
        private final KillerBunnyServant rabbit;
        private KillerBunnyServant victim;
        private int cooldown;
        private int attackCooldown;

        private EatKillerBunnyGoal(KillerBunnyServant rabbit) {
            this.rabbit = rabbit;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (this.cooldown > 0) {
                --this.cooldown;
                return false;
            }
            if (this.rabbit.isStaying() || this.rabbit.isCommanded() || this.rabbit.isHostile()
                    || this.rabbit.getTarget() != null
                    || this.rabbit.getHealth() >= this.rabbit.getMaxHealth()) {
                this.cooldown = 10;
                return false;
            }
            List<KillerBunnyServant> pack = this.rabbit.level().getEntitiesOfClass(KillerBunnyServant.class,
                    this.rabbit.getBoundingBox().inflate(PACK_RADIUS),
                    other -> other.isAlive() && other != this.rabbit
                            && Objects.equals(other.getTrueOwner(), this.rabbit.getTrueOwner()));
            if (pack.size() < 5) {
                this.cooldown = 10;
                return false;
            }
            this.victim = this.findVictim(pack);
            if (this.victim == null) {
                this.cooldown = 10;
                return false;
            }
            return true;
        }

        private KillerBunnyServant findVictim(List<KillerBunnyServant> pack) {
            KillerBunnyServant nearest = null;
            double best = Double.MAX_VALUE;
            for (KillerBunnyServant other : pack) {
                if (other.isDeadOrDying() || other.getHealth() > this.rabbit.getHealth()) {
                    continue;
                }
                double distance = this.rabbit.distanceToSqr(other);
                if (distance < best) {
                    best = distance;
                    nearest = other;
                }
            }
            return nearest;
        }

        @Override
        public boolean canContinueToUse() {
            return this.victim != null && this.victim.isAlive()
                    && Objects.equals(this.victim.getTrueOwner(), this.rabbit.getTrueOwner())
                    && this.victim.getHealth() <= this.rabbit.getHealth()
                    && !this.rabbit.isStaying() && !this.rabbit.isCommanded() && !this.rabbit.isHostile()
                    && this.rabbit.getTarget() == null
                    && this.rabbit.getHealth() < this.rabbit.getMaxHealth()
                    && this.rabbit.distanceToSqr(this.victim) <= 256.0D;
        }

        @Override
        public void start() {
            this.attackCooldown = 0;
        }

        @Override
        public void stop() {
            this.victim = null;
            this.cooldown = 10;
        }

        @Override
        public void tick() {
            if (this.victim == null) {
                return;
            }
            this.rabbit.getLookControl().setLookAt(this.victim, 10.0F, (float) this.rabbit.getMaxHeadXRot());
            this.rabbit.getNavigation().moveTo(this.victim, 1.0D);
            if (this.attackCooldown > 0) {
                --this.attackCooldown;
            }
            double reach = 4.0D + this.victim.getBbWidth();
            if (this.rabbit.distanceToSqr(this.victim) <= reach && this.attackCooldown <= 0) {
                this.attackCooldown = 20;
                this.rabbit.facePoint(this.victim.getX(), this.victim.getZ());
                this.rabbit.swing(InteractionHand.MAIN_HAND);
                this.rabbit.playSound(SoundEvents.RABBIT_ATTACK, 1.0F,
                        (this.rabbit.random.nextFloat() - this.rabbit.random.nextFloat()) * 0.2F + 1.0F);
                float damage = (float) this.rabbit.getAttributeValue(Attributes.ATTACK_DAMAGE);
                this.victim.hurt(this.rabbit.damageSources().generic(), damage);
                if (this.victim.isDeadOrDying()) {
                    this.rabbit.setHealth(this.rabbit.getMaxHealth());
                    this.rabbit.gameEvent(GameEvent.EAT, this.rabbit);
                    this.victim = null;
                }
            }
        }
    }

    private static class EatDroppedMeatGoal extends Goal {
        private final KillerBunnyServant rabbit;
        private ItemEntity meat;
        private int cooldown;

        private EatDroppedMeatGoal(KillerBunnyServant rabbit) {
            this.rabbit = rabbit;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (this.cooldown > 0) {
                --this.cooldown;
                return false;
            }
            if (this.rabbit.isCommanded() || this.rabbit.isStaying() || this.rabbit.getTarget() != null
                    || this.rabbit.getHealth() >= this.rabbit.getMaxHealth()) {
                this.cooldown = 10;
                return false;
            }
            this.meat = this.findMeat();
            if (this.meat == null) {
                this.cooldown = 10;
                return false;
            }
            return true;
        }

        private ItemEntity findMeat() {
            List<ItemEntity> items = this.rabbit.level().getEntitiesOfClass(ItemEntity.class,
                    this.rabbit.getBoundingBox().inflate(16.0D, 8.0D, 16.0D),
                    item -> item.isAlive() && KillerBunnyServant.isMeat(item.getItem()));
            ItemEntity nearest = null;
            double best = Double.MAX_VALUE;
            for (ItemEntity item : items) {
                double distance = this.rabbit.distanceToSqr(item);
                if (distance < best) {
                    best = distance;
                    nearest = item;
                }
            }
            return nearest;
        }

        @Override
        public boolean canContinueToUse() {
            return this.meat != null && this.meat.isAlive()
                    && !this.meat.getItem().isEmpty() && KillerBunnyServant.isMeat(this.meat.getItem())
                    && !this.rabbit.isCommanded() && !this.rabbit.isStaying()
                    && this.rabbit.getTarget() == null
                    && this.rabbit.getHealth() < this.rabbit.getMaxHealth()
                    && this.rabbit.distanceToSqr(this.meat) <= 256.0D;
        }

        @Override
        public void start() {
            this.rabbit.getNavigation().moveTo(this.meat, 1.0D);
        }

        @Override
        public void stop() {
            this.meat = null;
            this.cooldown = 10;
        }

        @Override
        public void tick() {
            if (this.meat == null) {
                return;
            }
            this.rabbit.getNavigation().moveTo(this.meat, 1.0D);
            if (this.rabbit.distanceToSqr(this.meat) <= 2.25D
                    || this.rabbit.getBoundingBox().inflate(0.5D).intersects(this.meat.getBoundingBox())) {
                this.rabbit.eatDroppedMeat(this.meat);
            }
        }
    }

    private static class KillerBunnyAttackGoal extends MeleeAttackGoal {
        private static final double DEFAULT_ATTACK_REACH = Math.sqrt(2.04F) - 0.6F;
        private long lastCanUseCheck;

        private KillerBunnyAttackGoal(KillerBunnyServant rabbit) {
            super(rabbit, 1.4D, true);
        }

        @Override
        public boolean canUse() {
            long time = this.mob.level().getGameTime();
            if (time - this.lastCanUseCheck < 20L) {
                return false;
            }
            this.lastCanUseCheck = time;
            LivingEntity target = this.mob.getTarget();
            if (target == null || !target.isAlive()) {
                return false;
            }
            if (this.mob.getNavigation().createPath(target, 0) != null) {
                return true;
            }
            return this.isWithinMeleeAttackRange(target);
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity target, double distanceSqr) {
            if (this.isWithinMeleeAttackRange(target) && this.isTimeToAttack()) {
                this.resetAttackCooldown();
                this.mob.swing(InteractionHand.MAIN_HAND);
                this.mob.doHurtTarget(target);
            }
        }

        private boolean isWithinMeleeAttackRange(LivingEntity target) {
            AABB box = this.mob.getBoundingBox();
            if (this.mob.getVehicle() != null) {
                AABB vehicleBox = this.mob.getVehicle().getBoundingBox();
                box = new AABB(Math.min(box.minX, vehicleBox.minX), box.minY, Math.min(box.minZ, vehicleBox.minZ),
                        Math.max(box.maxX, vehicleBox.maxX), box.maxY, Math.max(box.maxZ, vehicleBox.maxZ));
            }
            return box.inflate(DEFAULT_ATTACK_REACH, 0.0D, DEFAULT_ATTACK_REACH).intersects(target.getBoundingBox());
        }
    }

    private static class HopJumpControl extends JumpControl {
        private final KillerBunnyServant rabbit;
        private boolean canJump;

        private HopJumpControl(KillerBunnyServant rabbit) {
            super(rabbit);
            this.rabbit = rabbit;
        }

        private boolean wantJump() {
            return this.jump;
        }

        private boolean canJump() {
            return this.canJump;
        }

        private void setCanJump(boolean canJump) {
            this.canJump = canJump;
        }

        @Override
        public void tick() {
            if (this.jump) {
                this.rabbit.startJumping();
                this.jump = false;
            }
        }
    }

    private static class HopMoveControl extends MoveControl {
        private final KillerBunnyServant rabbit;
        private double nextJumpSpeed;

        private HopMoveControl(KillerBunnyServant rabbit) {
            super(rabbit);
            this.rabbit = rabbit;
        }

        @Override
        public void tick() {
            if (this.rabbit.onGround() && !this.rabbit.isHopping() && !this.rabbit.hopJumpControl().wantJump()) {
                this.rabbit.setSpeedModifier(0.0D);
            } else if (this.hasWanted()) {
                this.rabbit.setSpeedModifier(this.nextJumpSpeed);
            }
            super.tick();
        }

        @Override
        public void setWantedPosition(double x, double y, double z, double speed) {
            if (this.rabbit.isInWater()) {
                speed = 1.5D;
            }
            super.setWantedPosition(x, y, z, speed);
            if (speed > 0.0D) {
                this.nextJumpSpeed = speed;
            }
        }
    }
}
