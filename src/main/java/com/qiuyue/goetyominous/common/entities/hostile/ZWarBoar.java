package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.client.particles.SlamParticleOption;
import com.Polarice3.Goety.common.entities.ai.ModMeleeAttackGoal;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ai.CenteredGroundNavigation;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.items.BoarArmorItem;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.hoglin.HoglinBase;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;

import java.util.EnumSet;
import java.util.List;
import java.util.UUID;

public class ZWarBoar extends Monster implements HoglinBase {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState attackRiddenAnimationState = new AnimationState();
    public final AnimationState stompAnimationState = new AnimationState();
    public final AnimationState stompRiddenAnimationState = new AnimationState();
    public final AnimationState stompRiddenRightAnimationState = new AnimationState();
    public final AnimationState chargePrepareAnimationState = new AnimationState();
    public final AnimationState chargeRunAnimationState = new AnimationState();
    public final AnimationState chargeEndHitAnimationState = new AnimationState();
    public final AnimationState chargeEndMissAnimationState = new AnimationState();
    public int renderPreviousAnimState = -1;
    public float renderStateChangeAge;
    public float[] renderPoseSnapshot;
    public float[] renderBlendFrom;
    public boolean renderBlendFromValid;

    private static final EntityDataAccessor<Integer> DATA_ANIM = SynchedEntityData.defineId(
            ZWarBoar.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_SADDLE = SynchedEntityData.defineId(
            ZWarBoar.class, EntityDataSerializers.BOOLEAN);

    private static final double CHARGE_SLIDE_DECAY = 0.6D;
    private static final double STUN_PUSH = 0.30D;
    private static final double STRONG_KNOCKBACK_X = 1.2D;
    private static final double STRONG_KNOCKBACK_Y = 0.05D;
    private static final double SHIELD_KNOCKBACK_X = 0.5D;
    private static final double SHIELD_KNOCKBACK_Y = 0.05D;
    private static final double LAUNCH_BONUS_X = 1.0D;
    private static final double LAUNCH_BONUS_Y = 0.35D;
    private static final double FRONT_LEG_FORWARD = 0.66D;
    private static final double STOMP_RADIUS = 4.0D;
    private static final float NO_RIDER_ATTACK_AOE = 2.0F;
    private static final double NO_RIDER_AOE_OFFSET = 1.5D;
    private static final double CONTACT_INFLATE = 0.2D;
    private static final ColorUtil SLAM_COLOR = new ColorUtil(11163136);
    private static final int STUN_PARTICLE_INTERVAL = 20;
    private static final double CHARGE_MIN_DISTANCE = 5.0D;
    private static final UUID ARMOR_MODIFIER_UUID = UUID.fromString("3d6c1a8e-7f42-4b95-9c61-2a8e5f0d7b34");
    private static final UUID TOUGHNESS_MODIFIER_UUID = UUID.fromString("8f1b2c64-5d7e-4a39-9b0f-6c2d1e8a4b57");
    private static final UUID KNOCKBACK_RESISTANCE_MODIFIER_UUID = UUID.fromString("c4e7a915-2b6d-4f83-a1d0-9e5c3f7b2a68");

    private int actionTicks;
    private int chargeTicks;
    private int chargeCooldown;
    private int stompCooldown;
    private boolean hitApplied;
    private double slideX;
    private double slideZ;
    private float stunYaw;
    private double chargeSpeed;
    private double lungeRemaining;
    private Vec3 lungeDir = Vec3.ZERO;

    public ZWarBoar(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 20;
        this.setMaxUpStep(3.0F);
        this.setPathfindingMalus(BlockPathTypes.LEAVES, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.WarBoarHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.WarBoarArmor.get() + 2.0D)
                .add(Attributes.MOVEMENT_SPEED, AttributesConfig.WarBoarSpeed.get() - 0.01D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.WarBoarDamage.get())
                .add(Attributes.ATTACK_KNOCKBACK, 1.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 0.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_ANIM, WarBoar.ANIM_IDLE);
        this.entityData.define(DATA_SADDLE, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Saddle", this.hasSaddle());
        tag.putInt("ChargeCool", this.chargeCooldown);
        tag.putInt("StompCool", this.stompCooldown);
        ItemStack armor = this.getArmor();
        if (!armor.isEmpty()) {
            CompoundTag armorTag = new CompoundTag();
            armor.save(armorTag);
            tag.put("ArmorItem", armorTag);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setSaddle(tag.getBoolean("Saddle"));
        this.chargeCooldown = tag.getInt("ChargeCool");
        this.stompCooldown = tag.getInt("StompCool");
        if (tag.contains("ArmorItem")) {
            CompoundTag armorTag = tag.getCompound("ArmorItem");
            if (!armorTag.isEmpty()) {
                this.setArmorEquipment(ItemStack.of(armorTag), false);
            }
        }
    }

    public int getAnimState() {
        return this.entityData.get(DATA_ANIM);
    }

    public void setAnimState(int state) {
        this.entityData.set(DATA_ANIM, state);
    }

    public boolean hasSaddle() {
        return this.entityData.get(DATA_SADDLE);
    }

    public void setSaddle(boolean saddle) {
        this.entityData.set(DATA_SADDLE, saddle);
    }

    public ItemStack getArmor() {
        return this.getItemBySlot(EquipmentSlot.CHEST);
    }

    public boolean isArmor(ItemStack stack) {
        return stack.getItem() instanceof BoarArmorItem;
    }

    public void setArmorEquipment(ItemStack armor, boolean sound) {
        if (!this.level().isClientSide) {
            this.setItemSlot(EquipmentSlot.CHEST, armor);
            this.setDropChance(EquipmentSlot.CHEST, MobsConfig.WarBoarArmorDrop.get() ? 2.0F : 0.0F);
            this.updateArmor();
            if (sound) {
                this.playSound(SoundEvents.HORSE_ARMOR, 0.5F, 1.0F);
            }
        }
    }

    public void updateArmor() {
        AttributeInstance attribute = this.getAttribute(Attributes.ARMOR);
        if (attribute != null) {
            attribute.removeModifier(ARMOR_MODIFIER_UUID);
            if (this.isArmor(this.getArmor())) {
                int protection = ((BoarArmorItem) this.getArmor().getItem()).getProtection();
                if (protection != 0) {
                    attribute.addTransientModifier(new AttributeModifier(ARMOR_MODIFIER_UUID, "War boar armor bonus",
                            (double) protection, Operation.ADDITION));
                }
            }
        }
        AttributeInstance toughness = this.getAttribute(Attributes.ARMOR_TOUGHNESS);
        if (toughness != null) {
            toughness.removeModifier(TOUGHNESS_MODIFIER_UUID);
            if (this.isArmor(this.getArmor())) {
                double value = ((BoarArmorItem) this.getArmor().getItem()).getToughness();
                if (value != 0.0D) {
                    toughness.addTransientModifier(new AttributeModifier(TOUGHNESS_MODIFIER_UUID, "War boar armor toughness",
                            value, Operation.ADDITION));
                }
            }
        }
        AttributeInstance knockbackResistance = this.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        if (knockbackResistance != null) {
            knockbackResistance.removeModifier(KNOCKBACK_RESISTANCE_MODIFIER_UUID);
            if (this.isArmor(this.getArmor())) {
                double value = ((BoarArmorItem) this.getArmor().getItem()).getKnockbackResistance();
                if (value != 0.0D) {
                    knockbackResistance.addTransientModifier(new AttributeModifier(KNOCKBACK_RESISTANCE_MODIFIER_UUID,
                            "War boar armor knockback resistance", value, Operation.ADDITION));
                }
            }
        }
    }

    @Override
    public float getStepHeight() {
        return 3.0F;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new CenteredGroundNavigation(this, level);
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return false;
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.getAnimState() == WarBoar.ANIM_STUN;
    }

    private boolean isTargetable(LivingEntity living) {
        EntityType<?> type = living.getType();
        return type != EntityType.ZOGLIN && type != ModEntityTypes.ZWARBOAR.get() && type != EntityType.CREEPER;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ZWarBoarChargeGoal());
        this.goalSelector.addGoal(2, new ZWarBoarStompGoal());
        this.goalSelector.addGoal(3, new ZWarBoarMeleeGoal());
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 0.6D));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false, this::isTargetable));
    }

    @Override
    public MobType getMobType() {
        return MobType.UNDEAD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.getTarget() != null ? SoundEvents.ZOGLIN_ANGRY : SoundEvents.ZOGLIN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ZOGLIN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOGLIN_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ZOGLIN_STEP, 0.15F, 1.0F);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (!(target instanceof LivingEntity living)) {
            return false;
        }
        this.playSound(SoundEvents.ZOGLIN_ATTACK, 1.0F, this.getVoicePitch());
        return HoglinBase.hurtAndThrowTarget(this, living);
    }

    @Override
    protected void blockedByShield(LivingEntity blocker) {
        if (this.getAnimState() == WarBoar.ANIM_CHARGE_RUN) {
            this.enterStun();
        } else {
            HoglinBase.throwTarget(this, blocker);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean flag = super.hurt(source, amount);
        if (flag && !this.level().isClientSide) {
            Entity entity = source.getEntity();
            if (entity instanceof LivingEntity living && living != this && this.canAttack(living) && this.isTargetable(living)) {
                LivingEntity current = this.getTarget();
                if (current == null || !current.isAlive()
                        || current == living
                        || this.distanceTo(current) > this.distanceTo(living) + 4.0D) {
                    this.setTarget(living);
                }
            }
        }
        return flag;
    }

    @Override
    public int getAttackAnimationRemainingTicks() {
        return 0;
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        if (this.hasSaddle()) {
            this.spawnAtLocation(Items.SADDLE);
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (DATA_ANIM.equals(accessor) && this.level().isClientSide) {
            this.stopSpecialAnimations();
            switch (this.getAnimState()) {
                case WarBoar.ANIM_ATTACK -> this.attackAnimationState.start(this.tickCount);
                case WarBoar.ANIM_STOMP -> this.stompAnimationState.start(this.tickCount);
                case WarBoar.ANIM_CHARGE_PREPARE -> this.chargePrepareAnimationState.start(this.tickCount);
                case WarBoar.ANIM_CHARGE_RUN -> this.chargeRunAnimationState.start(this.tickCount);
                case WarBoar.ANIM_CHARGE_END_HIT -> this.chargeEndHitAnimationState.start(this.tickCount);
                case WarBoar.ANIM_CHARGE_END_MISS -> this.chargeEndMissAnimationState.start(this.tickCount);
                default -> {
                }
            }
        }
        super.onSyncedDataUpdated(accessor);
    }

    private void stopSpecialAnimations() {
        this.attackAnimationState.stop();
        this.attackRiddenAnimationState.stop();
        this.stompAnimationState.stop();
        this.stompRiddenAnimationState.stop();
        this.chargePrepareAnimationState.stop();
        this.chargeRunAnimationState.stop();
        this.chargeEndHitAnimationState.stop();
        this.chargeEndMissAnimationState.stop();
    }

    @Override
    protected int calculateFallDamage(float distance, float multiplier) {
        return distance <= 8.0F ? 0 : super.calculateFallDamage(distance - 5.0F, multiplier);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.idleAnimationState.animateWhen(!this.isDeadOrDying(), this.tickCount);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            this.tickActions();
            this.breakLeaves();
        }
    }

    private void breakLeaves() {
        if (!this.isAlive() || !ForgeEventFactory.getMobGriefingEvent(this.level(), this)) {
            return;
        }
        AABB box = this.getBoundingBox().inflate(0.2D);
        for (BlockPos pos : BlockPos.betweenClosed(Mth.floor(box.minX), Mth.floor(box.minY), Mth.floor(box.minZ),
                Mth.floor(box.maxX), Mth.floor(box.maxY), Mth.floor(box.maxZ))) {
            BlockState state = this.level().getBlockState(pos);
            if (state.getBlock() instanceof LeavesBlock) {
                this.level().destroyBlock(pos, true, this);
            }
        }
    }

    private void clearMoveInput() {
        this.setZza(0.0F);
        this.setXxa(0.0F);
    }

    private void stopHorizontalMovement() {
        Vec3 motion = this.getDeltaMovement();
        this.setDeltaMovement(0.0D, motion.y, 0.0D);
        this.getNavigation().stop();
        this.clearMoveInput();
    }

    private double calcChargeSpeed() {
        double attr = this.getAttributeValue(Attributes.MOVEMENT_SPEED);
        return attr * attr * 3.0D * 0.98D / (1.0D - 0.546D);
    }

    private void startAttack(LivingEntity target) {
        this.actionTicks = 0;
        this.hitApplied = false;
        this.setAnimState(WarBoar.ANIM_ATTACK);
        this.stopHorizontalMovement();
        this.lungeRemaining = WarBoar.LUNGE_MAX_DISTANCE;
        Vec3 d = new Vec3(target.getX() - this.getX(), 0.0D, target.getZ() - this.getZ());
        this.lungeDir = d.lengthSqr() < 1.0E-4D ? Vec3.directionFromRotation(0.0F, this.getYRot()) : d.normalize();
        this.playSound(SoundEvents.ZOGLIN_ATTACK, 1.0F, this.getVoicePitch());
    }

    private void startStomp(LivingEntity target) {
        this.actionTicks = 0;
        this.hitApplied = false;
        this.setAnimState(WarBoar.ANIM_STOMP);
        this.stompCooldown = WarBoar.STOMP_COOLDOWN_TICKS;
        this.stopHorizontalMovement();
        this.playSound(SoundEvents.ZOGLIN_ANGRY, 1.0F, this.getVoicePitch());
        if (target != null) {
            MobUtil.instaLook(this, target);
        }
    }

    private void startCharge() {
        this.actionTicks = 0;
        this.chargeTicks = 0;
        this.hitApplied = false;
        this.setAnimState(WarBoar.ANIM_CHARGE_PREPARE);
        this.stopHorizontalMovement();
        this.playSound(SoundEvents.ZOGLIN_ANGRY, 1.0F, this.getVoicePitch());
    }

    private void enterChargeEndHit(LivingEntity target) {
        this.setAnimState(WarBoar.ANIM_CHARGE_END_HIT);
        this.actionTicks = 0;
        this.hitApplied = false;
        this.chargeCooldown = WarBoar.CHARGE_COOLDOWN_TICKS;
        Vec3 dir = Vec3.directionFromRotation(0.0F, this.getYRot());
        this.slideX = dir.x * this.chargeSpeed;
        this.slideZ = dir.z * this.chargeSpeed;
        this.setDeltaMovement(this.slideX, this.getDeltaMovement().y, this.slideZ);
        this.clearMoveInput();
        if (target != null && target.isAlive()) {
            HoglinBase.hurtAndThrowTarget(this, target);
        }
    }

    private void enterChargeEndMiss() {
        this.setAnimState(WarBoar.ANIM_CHARGE_END_MISS);
        this.actionTicks = 0;
        this.chargeCooldown = WarBoar.CHARGE_COOLDOWN_TICKS;
        Vec3 dir = Vec3.directionFromRotation(0.0F, this.getYRot());
        this.slideX = dir.x * this.chargeSpeed;
        this.slideZ = dir.z * this.chargeSpeed;
        this.setDeltaMovement(this.slideX, this.getDeltaMovement().y, this.slideZ);
        this.clearMoveInput();
    }

    private void enterStun() {
        Vec3 dir = Vec3.directionFromRotation(0.0F, this.getYRot());
        this.setAnimState(WarBoar.ANIM_STUN);
        this.actionTicks = 0;
        this.chargeCooldown = WarBoar.CHARGE_COOLDOWN_TICKS;
        this.stunYaw = this.getYRot();
        this.slideX = -dir.x * STUN_PUSH;
        this.slideZ = -dir.z * STUN_PUSH;
        this.setDeltaMovement(this.slideX, this.getDeltaMovement().y, this.slideZ);
        this.getNavigation().stop();
        this.clearMoveInput();
    }

    private void applySlide() {
        this.slideX *= CHARGE_SLIDE_DECAY;
        this.slideZ *= CHARGE_SLIDE_DECAY;
        if (this.horizontalCollision) {
            this.slideX = 0.0D;
            this.slideZ = 0.0D;
        }
        this.setDeltaMovement(this.slideX, this.getDeltaMovement().y, this.slideZ);
        this.clearMoveInput();
        this.getNavigation().stop();
    }

    private void tickActions() {
        if (this.chargeCooldown > 0) {
            --this.chargeCooldown;
        }
        if (this.stompCooldown > 0) {
            --this.stompCooldown;
        }
        switch (this.getAnimState()) {
            case WarBoar.ANIM_ATTACK -> this.tickAttack();
            case WarBoar.ANIM_STOMP -> this.tickStomp();
            case WarBoar.ANIM_CHARGE_PREPARE -> this.tickChargePrepare();
            case WarBoar.ANIM_CHARGE_RUN -> this.tickChargeRun();
            case WarBoar.ANIM_CHARGE_END_HIT -> this.tickChargeEndHit();
            case WarBoar.ANIM_CHARGE_END_MISS -> this.tickChargeEndMiss();
            case WarBoar.ANIM_STUN -> this.tickStun();
            default -> {
            }
        }
    }

    private void tickAttack() {
        ++this.actionTicks;
        LivingEntity target = this.getTarget();
        if (this.actionTicks < WarBoar.LUNGE_START_TICK) {
            this.stopHorizontalMovement();
        }
        if (this.actionTicks <= WarBoar.LUNGE_END_TICK && target != null && target.isAlive()) {
            MobUtil.instaLook(this, target);
        }
        if (this.actionTicks >= WarBoar.LUNGE_START_TICK && this.actionTicks <= WarBoar.LUNGE_END_TICK
                && this.lungeRemaining > 0.0D) {
            double step = Math.min(WarBoar.LUNGE_STEP, this.lungeRemaining);
            if (target != null && target.isAlive()) {
                double stopDist = (this.getBbWidth() + target.getBbWidth()) * 0.5D;
                double dist = Math.sqrt(this.distanceToSqr(target.getX(), target.getY(), target.getZ()));
                if (dist - stopDist < step) {
                    step = Math.max(0.0D, dist - stopDist);
                }
            }
            if (step > 0.0D) {
                this.setDeltaMovement(this.lungeDir.x * step, this.getDeltaMovement().y, this.lungeDir.z * step);
                this.lungeRemaining -= step;
            }
        }
        if (this.actionTicks == WarBoar.ATTACK_HIT_TICK && !this.hitApplied) {
            this.hitApplied = true;
            this.performAttackAoe();
        }
        if (this.actionTicks >= WarBoar.ATTACK_TICKS) {
            this.setAnimState(WarBoar.ANIM_IDLE);
        }
    }

    private void tickStomp() {
        ++this.actionTicks;
        this.stopHorizontalMovement();
        if (this.actionTicks == WarBoar.STOMP_HIT_TICK && !this.hitApplied) {
            this.hitApplied = true;
            this.performStomp();
        }
        if (this.actionTicks >= WarBoar.STOMP_TICKS) {
            this.setAnimState(WarBoar.ANIM_IDLE);
        }
    }

    private void tickChargePrepare() {
        ++this.actionTicks;
        this.stopHorizontalMovement();
        LivingEntity target = this.getTarget();
        if (target == null || !target.isAlive()) {
            this.setAnimState(WarBoar.ANIM_IDLE);
            this.chargeCooldown = WarBoar.CHARGE_COOLDOWN_TICKS;
            return;
        }
        MobUtil.instaLook(this, target);
        if (this.actionTicks == 16 || this.actionTicks == 34) {
            this.playSound(SoundEvents.RAVAGER_STEP, 0.8F, this.getVoicePitch());
        }
        if (this.actionTicks >= WarBoar.CHARGE_PREPARE_TICKS) {
            this.actionTicks = 0;
            this.chargeTicks = 0;
            this.chargeSpeed = this.calcChargeSpeed();
            this.setAnimState(WarBoar.ANIM_CHARGE_RUN);
        }
    }

    private void tickChargeRun() {
        ++this.chargeTicks;
        float yaw = this.getYRot();
        this.yBodyRot = yaw;
        this.yHeadRot = yaw;
        Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
        this.setDeltaMovement(dir.x * this.chargeSpeed, this.getDeltaMovement().y, dir.z * this.chargeSpeed);
        this.clearMoveInput();
        this.getNavigation().stop();

        DamageSource source = this.damageSources().mobAttack(this);
        float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        boolean late = this.chargeTicks > WarBoar.CHARGE_EARLY_TICKS;
        List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(CONTACT_INFLATE),
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e) && this.isTargetable(e));
        for (LivingEntity e : entities) {
            if (e.isDamageSourceBlocked(source)) {
                e.hurt(source, damage);
                Vec3 shieldBack = new Vec3(e.getX() - this.getX(), 0.0D, e.getZ() - this.getZ());
                shieldBack = shieldBack.lengthSqr() < 1.0E-4D ? dir : shieldBack.normalize();
                MobUtil.push(e, shieldBack.x * SHIELD_KNOCKBACK_X, SHIELD_KNOCKBACK_Y, shieldBack.z * SHIELD_KNOCKBACK_X);
                if (this.getAnimState() != WarBoar.ANIM_STUN) {
                    this.enterStun();
                }
                return;
            }
            if (late) {
                this.enterChargeEndHit(e);
                return;
            }
            if (e.hurt(source, damage)) {
                Vec3 back = new Vec3(e.getX() - this.getX(), 0.0D, e.getZ() - this.getZ());
                back = back.lengthSqr() < 1.0E-4D ? dir : back.normalize();
                MobUtil.push(e, back.x * STRONG_KNOCKBACK_X, STRONG_KNOCKBACK_Y, back.z * STRONG_KNOCKBACK_X);
            }
        }
        if (this.horizontalCollision || this.isInWaterOrBubble() || this.isInLava() || this.chargeTicks >= WarBoar.CHARGE_RUN_TICKS) {
            this.enterChargeEndMiss();
        }
    }

    private void tickChargeEndHit() {
        ++this.actionTicks;
        this.applySlide();
        if (this.actionTicks == WarBoar.CHARGE_END_HIT_STOMP_TICK && !this.hitApplied) {
            this.hitApplied = true;
            this.performStomp();
        }
        if (this.actionTicks >= WarBoar.CHARGE_END_HIT_TICKS) {
            this.setAnimState(WarBoar.ANIM_IDLE);
        }
    }

    private void tickChargeEndMiss() {
        ++this.actionTicks;
        this.applySlide();
        if (this.actionTicks >= WarBoar.CHARGE_END_MISS_TICKS) {
            this.setAnimState(WarBoar.ANIM_IDLE);
        }
    }

    private void tickStun() {
        ++this.actionTicks;
        this.setYRot(this.stunYaw);
        this.yRotO = this.stunYaw;
        this.yBodyRot = this.stunYaw;
        this.yHeadRot = this.stunYaw;
        this.applySlide();
        if (this.actionTicks % STUN_PARTICLE_INTERVAL == 1 && this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ModParticleTypes.STUN.get(), this.getX(),
                    this.getY() + this.getBbHeight() + 0.5D, this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.5D);
        }
        if (this.actionTicks >= WarBoar.STUN_TICKS) {
            this.setAnimState(WarBoar.ANIM_IDLE);
        }
    }

    private void performAttackAoe() {
        Vec3 fwd = MobUtil.getHorizontalLookAngle(this);
        double centerX = this.getX() + fwd.x * NO_RIDER_AOE_OFFSET;
        double centerZ = this.getZ() + fwd.z * NO_RIDER_AOE_OFFSET;
        double half = NO_RIDER_ATTACK_AOE * 0.5D;
        double centerY = this.getY() + half;
        AABB box = new AABB(centerX - half, centerY - half, centerZ - half,
                centerX + half, centerY + half, centerZ + half);
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e) && this.isTargetable(e));
        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive() && !MobUtil.areAllies(this, target) && this.isTargetable(target)
                && !targets.contains(target)) {
            targets.add(target);
        }
        for (LivingEntity e : targets) {
            if (HoglinBase.hurtAndThrowTarget(this, e)) {
                this.setLastHurtMob(e);
                Vec3 back = new Vec3(e.getX() - this.getX(), 0.0D, e.getZ() - this.getZ());
                back = back.lengthSqr() < 1.0E-4D ? MobUtil.getHorizontalLookAngle(this) : back.normalize();
                MobUtil.push(e, back.x * LAUNCH_BONUS_X, LAUNCH_BONUS_Y, back.z * LAUNCH_BONUS_X);
            }
        }
    }

    private AABB getStompBox(Vec3 forward) {
        double centerX = this.getX() + forward.x * FRONT_LEG_FORWARD;
        double centerZ = this.getZ() + forward.z * FRONT_LEG_FORWARD;
        return new AABB(centerX - STOMP_RADIUS, this.getY() - 1.0D, centerZ - STOMP_RADIUS,
                centerX + STOMP_RADIUS, this.getY() + 1.0D, centerZ + STOMP_RADIUS);
    }

    private void performStomp() {
        if (this.level().isClientSide) {
            return;
        }
        Vec3 fwd = MobUtil.getHorizontalLookAngle(this);
        AABB box = this.getStompBox(fwd);
        float damage = (float) (this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 2.0D / 3.0D);
        DamageSource source = this.damageSources().mobAttack(this);
        for (LivingEntity e : this.level().getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e) && this.isTargetable(e))) {
            e.hurt(source, damage);
        }
        double centerX = (box.minX + box.maxX) * 0.5D;
        double centerZ = (box.minZ + box.maxZ) * 0.5D;
        float radius = (float) ((box.maxX - box.minX) * 0.5D);
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(new SlamParticleOption(SLAM_COLOR, radius, 20),
                    centerX, this.getY(), centerZ, 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
        this.playSound(SoundEvents.RAVAGER_STEP, 1.0F, this.getVoicePitch());
    }

    class ZWarBoarMeleeGoal extends ModMeleeAttackGoal {
        ZWarBoarMeleeGoal() {
            super(ZWarBoar.this, 1.0D, true);
        }

        @Override
        public boolean canUse() {
            return ZWarBoar.this.getAnimState() == WarBoar.ANIM_IDLE && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            int state = ZWarBoar.this.getAnimState();
            if (state == WarBoar.ANIM_ATTACK) {
                LivingEntity target = ZWarBoar.this.getTarget();
                return target != null && target.isAlive();
            }
            if (state != WarBoar.ANIM_IDLE) {
                return false;
            }
            return super.canContinueToUse();
        }

        @Override
        public void tick() {
            if (ZWarBoar.this.getAnimState() == WarBoar.ANIM_ATTACK) {
                LivingEntity target = ZWarBoar.this.getTarget();
                if (target != null) {
                    this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
                }
                if (this.ticksUntilNextAttack > 0) {
                    --this.ticksUntilNextAttack;
                }
                return;
            }
            super.tick();
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity enemy, double distSqr) {
            if (ZWarBoar.this.getAnimState() == WarBoar.ANIM_IDLE && distSqr <= this.getAttackReachSqr(enemy)
                    && this.isTimeToAttack()) {
                this.resetAttackCooldown();
                ZWarBoar.this.startAttack(enemy);
            }
        }

        @Override
        protected double getAttackReachSqr(LivingEntity target) {
            double d = ZWarBoar.this.getBbWidth() * 0.5D + 1.5D;
            return d * d + target.getBbWidth();
        }
    }

    class ZWarBoarStompGoal extends Goal {
        ZWarBoarStompGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (ZWarBoar.this.getAnimState() != WarBoar.ANIM_IDLE || ZWarBoar.this.stompCooldown > 0) {
                return false;
            }
            LivingEntity target = ZWarBoar.this.getTarget();
            if (target == null || !target.isAlive() || !ZWarBoar.this.onGround()
                    || ZWarBoar.this.isInWaterOrBubble() || ZWarBoar.this.isInLava()) {
                return false;
            }
            if (!ZWarBoar.this.hasLineOfSight(target)) {
                return false;
            }
            double dx = target.getX() - ZWarBoar.this.getX();
            double dz = target.getZ() - ZWarBoar.this.getZ();
            Vec3 forward;
            double lenSqr = dx * dx + dz * dz;
            if (lenSqr < 1.0E-4D) {
                forward = MobUtil.getHorizontalLookAngle(ZWarBoar.this);
            } else {
                double len = Math.sqrt(lenSqr);
                forward = new Vec3(dx / len, 0.0D, dz / len);
            }
            return ZWarBoar.this.getStompBox(forward).inflate(0.2D).intersects(target.getBoundingBox());
        }

        @Override
        public boolean canContinueToUse() {
            return ZWarBoar.this.getAnimState() == WarBoar.ANIM_STOMP;
        }

        @Override
        public void start() {
            ZWarBoar.this.startStomp(ZWarBoar.this.getTarget());
        }

        @Override
        public void tick() {
            ZWarBoar.this.stopHorizontalMovement();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    class ZWarBoarChargeGoal extends Goal {
        ZWarBoarChargeGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (ZWarBoar.this.getAnimState() != WarBoar.ANIM_IDLE || ZWarBoar.this.chargeCooldown > 0) {
                return false;
            }
            LivingEntity target = ZWarBoar.this.getTarget();
            if (target == null || !target.isAlive() || !ZWarBoar.this.onGround()
                    || ZWarBoar.this.isInWaterOrBubble() || ZWarBoar.this.isInLava()) {
                return false;
            }
            if (ZWarBoar.this.distanceToSqr(target) <= CHARGE_MIN_DISTANCE * CHARGE_MIN_DISTANCE) {
                return false;
            }
            if (!ZWarBoar.this.hasLineOfSight(target)) {
                return false;
            }
            return ZWarBoar.this.getRandom().nextFloat() < WarBoar.CHARGE_CHANCE;
        }

        @Override
        public boolean canContinueToUse() {
            int state = ZWarBoar.this.getAnimState();
            return state == WarBoar.ANIM_CHARGE_PREPARE || state == WarBoar.ANIM_CHARGE_RUN
                    || state == WarBoar.ANIM_CHARGE_END_HIT || state == WarBoar.ANIM_CHARGE_END_MISS
                    || state == WarBoar.ANIM_STUN;
        }

        @Override
        public void start() {
            ZWarBoar.this.startCharge();
        }
    }

}
