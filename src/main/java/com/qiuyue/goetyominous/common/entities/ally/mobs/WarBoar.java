package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.client.particles.SlamParticleOption;
import com.Polarice3.Goety.common.entities.ai.ModMeleeAttackGoal;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.init.ModMobType;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.CuriosFinder;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ai.CenteredGroundNavigation;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadFollowGoal;
import com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadHelper;
import com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadWanderGoal;
import com.qiuyue.goetyominous.common.entities.hostile.ZWarBoar;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.items.BoarArmorItem;
import com.qiuyue.goetyominous.common.items.ModItems;
import com.qiuyue.goetyominous.common.items.NetherWartPotion;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PlayerRideable;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.monster.hoglin.HoglinBase;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.UUID;

public class WarBoar extends Summoned implements PlayerRideable, HoglinBase {
    public static final int ANIM_IDLE = 0;
    public static final int ANIM_ATTACK = 1;
    public static final int ANIM_ATTACK_RIDDEN = 2;
    public static final int ANIM_STOMP = 3;
    public static final int ANIM_STOMP_RIDDEN = 4;
    public static final int ANIM_CHARGE_PREPARE = 5;
    public static final int ANIM_CHARGE_RUN = 6;
    public static final int ANIM_CHARGE_END_HIT = 7;
    public static final int ANIM_CHARGE_END_MISS = 8;
    public static final int ANIM_STUN = 9;
    public static final int ANIM_STOMP_RIDDEN_RIGHT = 10;

    public static final int ATTACK_TICKS = 35;
    public static final int ATTACK_RIDDEN_TICKS = 15;
    public static final int ATTACK_HIT_TICK = 14;
    public static final int ATTACK_RIDDEN_HIT_TICK = 10;
    public static final int LUNGE_START_TICK = 12;
    public static final int LUNGE_END_TICK = 22;
    public static final double LUNGE_MAX_DISTANCE = 2.5D;
    public static final double LUNGE_STEP = 0.25D;
    public static final int STOMP_TICKS = 32;
    public static final int STOMP_RIDDEN_TICKS = 25;
    public static final int STOMP_HIT_TICK = 23;
    public static final int STOMP_RIDDEN_HIT_TICK = 12;
    public static final int CHARGE_PREPARE_TICKS = 53;
    public static final int CHARGE_RUN_TICKS = 50;
    public static final int CHARGE_EARLY_TICKS = 20;
    public static final int CHARGE_END_HIT_TICKS = 32;
    public static final int CHARGE_END_MISS_TICKS = 20;
    public static final int CHARGE_END_HIT_STOMP_TICK = 23;
    public static final int STUN_TICKS = 60;
    public static final int STOMP_COOLDOWN_TICKS = 90;
    public static final int CHARGE_COOLDOWN_TICKS = 200;
    public static final float CHARGE_CHANCE = 0.25F;

    private static final int RIDER_ATTACK_INTERVAL = 20;
    private static final int RIDER_ACTION_BUFFER_TICKS = 20;
    private static final int RIDER_ACTION_NONE = 0;
    private static final int RIDER_ACTION_CHARGE = 2;
    private static final int CHARGE_STUCK_LIMIT = 10;
    private static final double CHARGE_MIN_DISTANCE = 5.0D;
    private static final double CHARGE_SLIDE_DECAY = 0.6D;
    private static final double STUN_PUSH = 0.30D;
    private static final double STRONG_KNOCKBACK_X = 1.2D;
    private static final double STRONG_KNOCKBACK_Y = 0.05D;
    private static final double SHIELD_KNOCKBACK_X = 0.5D;
    private static final double SHIELD_KNOCKBACK_Y = 0.05D;
    private static final double LAUNCH_BONUS_X = 1.0D;
    private static final double LAUNCH_BONUS_Y = 0.35D;
    private static final double SEAT_FORWARD = 0.23D;
    private static final double SEAT_HEIGHT = 2.40D;
    private static final double RIDER_FEET_OFFSET = SEAT_HEIGHT - 0.75D;
    private static final double FRONT_LEG_FORWARD = 0.66D;
    private static final double LEFT_FOOT_SIDE = 0.44D;
    private static final double STOMP_RADIUS = 4.0D;
    private static final double STOMP_RIDDEN_RADIUS = 3.5D;
    private static final float NO_RIDER_ATTACK_AOE = 2.0F;
    private static final float RIDDEN_ATTACK_AOE = 1.5F;
    private static final double NO_RIDER_AOE_OFFSET = 1.5D;
    private static final double RIDDEN_AOE_OFFSET = 1.25D;
    private static final double CONTACT_INFLATE = 0.2D;
    private static final ColorUtil SLAM_COLOR = new ColorUtil(11163136);
    private static final int STUN_PARTICLE_INTERVAL = 20;
    private static final UUID ARMOR_MODIFIER_UUID = UUID.fromString("3d6c1a8e-7f42-4b95-9c61-2a8e5f0d7b34");
    private static final UUID TOUGHNESS_MODIFIER_UUID = UUID.fromString("8f1b2c64-5d7e-4a39-9b0f-6c2d1e8a4b57");
    private static final UUID KNOCKBACK_RESISTANCE_MODIFIER_UUID = UUID.fromString("c4e7a915-2b6d-4f83-a1d0-9e5c3f7b2a68");

    private static final EntityDataAccessor<Integer> DATA_ANIM = SynchedEntityData.defineId(
            WarBoar.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_SADDLE = SynchedEntityData.defineId(
            WarBoar.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_IMMUNE_TO_ZOMBIFICATION = SynchedEntityData.defineId(
            WarBoar.class, EntityDataSerializers.BOOLEAN);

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

    private int actionTicks;
    private int chargeTicks;
    private int chargeCooldown;
    private int stompCooldown;
    private int riderAttackCooldown;
    private int pendingRiderAction = RIDER_ACTION_NONE;
    private int pendingRiderTicks;
    private int chargeStuckTicks;
    private double lastChargeX;
    private double lastChargeZ;
    private int timeInOverworld;
    private boolean hitApplied;
    private double slideX;
    private double slideZ;
    private boolean riderSlideStarted;
    private boolean riderStompHeld;
    private boolean nextStompLeft = true;
    private float stunYaw;
    private double chargeSpeed;
    private double lungeRemaining;
    private Vec3 lungeDir = Vec3.ZERO;

    public WarBoar(EntityType<? extends Owned> type, Level level) {
        super(type, level);
        this.xpReward = 20;
        this.setMaxUpStep(3.0F);
        this.setPathfindingMalus(BlockPathTypes.LEAVES, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.WarBoarHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.WarBoarArmor.get())
                .add(Attributes.MOVEMENT_SPEED, AttributesConfig.WarBoarSpeed.get())
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.WarBoarDamage.get())
                .add(Attributes.ATTACK_KNOCKBACK, 1.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 0.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6D)
                .add(Attributes.FOLLOW_RANGE, 48.0D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.WarBoarHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.WarBoarArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MOVEMENT_SPEED), AttributesConfig.WarBoarSpeed.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.WarBoarDamage.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_ANIM, ANIM_IDLE);
        this.entityData.define(DATA_SADDLE, false);
        this.entityData.define(DATA_IMMUNE_TO_ZOMBIFICATION, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Saddle", this.hasSaddle());
        tag.putInt("ChargeCool", this.chargeCooldown);
        tag.putInt("StompCool", this.stompCooldown);
        tag.putBoolean("IsImmuneToZombification", this.isImmuneToZombification());
        tag.putInt("TimeInOverworld", this.timeInOverworld);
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
        this.setImmuneToZombification(tag.getBoolean("IsImmuneToZombification"));
        this.timeInOverworld = tag.getInt("TimeInOverworld");
        this.setConfigurableAttributes();
        if (tag.contains("ArmorItem")) {
            CompoundTag armorTag = tag.getCompound("ArmorItem");
            if (!armorTag.isEmpty()) {
                this.setArmorEquipment(ItemStack.of(armorTag), false);
            }
        }
    }

    public void setImmuneToZombification(boolean immune) {
        this.entityData.set(DATA_IMMUNE_TO_ZOMBIFICATION, immune);
    }

    public boolean isImmuneToZombification() {
        return this.entityData.get(DATA_IMMUNE_TO_ZOMBIFICATION);
    }

    public boolean isConverting() {
        return !this.level().dimensionType().piglinSafe()
                && !this.isImmuneToZombification()
                && !this.isNoAi()
                && !(this.getTrueOwner() != null && CuriosFinder.hasNetherRobe(this.getTrueOwner()));
    }

    @Override
    public MobType getMobType() {
        return ModMobType.NATURAL;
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

    public void equipSaddle(boolean playSound) {
        if (playSound) {
            this.level().playSound(null, this, SoundEvents.HORSE_SADDLE, this.getSoundSource(), 1.0F, 1.0F);
        }
        this.setSaddle(true);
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
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new WarBoarChargeGoal());
        this.goalSelector.addGoal(2, new WarBoarStompGoal());
        this.goalSelector.addGoal(3, new WarBoarMeleeGoal());
        this.goalSelector.addGoal(4, new WarBoarAvoidRepellentGoal());
        this.goalSelector.addGoal(8, new PiglinSquadWanderGoal<>(this, 0.6D));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
    }

    @Override
    public void followGoal() {
        this.goalSelector.addGoal(5, new PiglinSquadFollowGoal(this, this.getFollowSpeed(), 10.0F, 2.0F));
    }

    @Override
    public void setCommandPosEntity(@Nullable LivingEntity living) {
        if (PiglinSquadHelper.tryJoinFromCommand(this, living, false)) {
            return;
        }
        super.setCommandPosEntity(living);
    }

    @Override
    public void setCommandPosEntityOrder(LivingEntity living) {
        if (PiglinSquadHelper.tryJoinFromCommand(this, living, true)) {
            return;
        }
        super.setCommandPosEntity(living);
    }

    @Override
    public void updateMoveMode(Player player) {
        AbstractPiglinServant leader = PiglinSquadHelper.getLeader(this);
        if (leader != null) {
            player.displayClientMessage(Component.translatable("info.goety.servant.removeLeader",
                    this.getDisplayName(), leader.getDisplayName()), true);
            PiglinSquadHelper.setLeader(this, null);
            this.playSound(SoundEvents.ZOMBIE_VILLAGER_CONVERTED, 1.0F, 1.0F);
        } else {
            super.updateMoveMode(player);
        }
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.getAnimState() == ANIM_STUN;
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        boolean result = super.causeFallDamage(distance, multiplier, source);
        if (!this.level().isClientSide) {
            for (Entity passenger : this.getPassengers()) {
                passenger.resetFallDistance();
            }
        }
        return result;
    }

    @Override
    protected int calculateFallDamage(float distance, float multiplier) {
        return distance <= 8.0F ? 0 : super.calculateFallDamage(distance - 5.0F, multiplier);
    }

    @Override
    public double getPassengersRidingOffset() {
        return SEAT_HEIGHT;
    }

    @Override
    public void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if (this.isPassengerOfSameVehicle(passenger) && passenger instanceof LivingEntity living) {
            if (!this.touchingUnloadedChunk()) {
                living.fallDistance = 0.0F;
                if (living instanceof Player) {
                    living.setYBodyRot(this.yBodyRot);
                    this.clampRotation(living, 105.0F);
                } else {
                    float aimYaw = living.getYHeadRot();
                    living.setYRot(aimYaw);
                    living.setYBodyRot(aimYaw);
                }
                Vec3 facing = Vec3.directionFromRotation(0.0F, this.getYRot());
                moveFunction.accept(passenger, this.getX() + facing.x * SEAT_FORWARD,
                        this.getY() + RIDER_FEET_OFFSET, this.getZ() + facing.z * SEAT_FORWARD);
                return;
            }
        }
        super.positionRider(passenger, moveFunction);
    }

    protected void clampRotation(LivingEntity livingEntity, float clampRange) {
        livingEntity.setYBodyRot(this.getYRot());
        float f = Mth.wrapDegrees(livingEntity.getYRot() - this.getYRot());
        float f1 = Mth.clamp(f, -clampRange, clampRange);
        livingEntity.yRotO += f1 - f;
        livingEntity.yBodyRotO += f1 - f;
        livingEntity.setYRot(livingEntity.getYRot() + f1 - f);
        livingEntity.setYHeadRot(livingEntity.getYRot());
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        if (!this.hasSaddle() || !this.getPassengers().isEmpty()) {
            return false;
        }
        if (passenger instanceof Player player) {
            return player == this.getTrueOwner();
        }
        if (passenger instanceof IServant servant) {
            return this.getTrueOwner() == null || servant.getTrueOwner() == this.getTrueOwner();
        }
        return false;
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        if (this.isNoAi()) {
            return null;
        }
        Entity first = this.getFirstPassenger();
        if (first instanceof Player player && this.hasSaddle() && this.isOwnedByPlayer(player)) {
            return player;
        }
        return null;
    }

    private boolean isOwnedByPlayer(Player player) {
        UUID owner = this.getOwnerId();
        return owner != null && owner.equals(player.getUUID());
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 travelVector) {
        int state = this.getAnimState();
        if (state != ANIM_IDLE && state != ANIM_ATTACK_RIDDEN) {
            return Vec3.ZERO;
        }
        float sideways = player.xxa * 0.5F;
        float forward = player.zza;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }
        return new Vec3(sideways, 0.0D, forward);
    }

    @Override
    protected void tickRidden(Player player, Vec3 travelVector) {
        super.tickRidden(player, travelVector);
        int state = this.getAnimState();
        if (state == ANIM_CHARGE_RUN) {
            float yaw = this.getYRot();
            this.yBodyRot = yaw;
            this.yHeadRot = yaw;
            Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
            double speed = this.calcChargeSpeed();
            this.setDeltaMovement(dir.x * speed, this.getDeltaMovement().y, dir.z * speed);
            return;
        }
        if (state == ANIM_CHARGE_PREPARE || state == ANIM_CHARGE_END_HIT || state == ANIM_CHARGE_END_MISS
                || state == ANIM_STUN || state == ANIM_STOMP_RIDDEN || state == ANIM_STOMP_RIDDEN_RIGHT) {
            Vec3 motion = this.getDeltaMovement();
            if ((state == ANIM_CHARGE_END_HIT || state == ANIM_CHARGE_END_MISS || state == ANIM_STUN)
                    && this.isControlledByLocalInstance()) {
                if (!this.riderSlideStarted) {
                    this.riderSlideStarted = true;
                    Vec3 dir = Vec3.directionFromRotation(0.0F, this.getYRot());
                    double slideSpeed = state == ANIM_STUN ? -STUN_PUSH : this.calcChargeSpeed();
                    this.slideX = dir.x * slideSpeed;
                    this.slideZ = dir.z * slideSpeed;
                } else {
                    this.slideX *= CHARGE_SLIDE_DECAY;
                    this.slideZ *= CHARGE_SLIDE_DECAY;
                }
                if (this.horizontalCollision) {
                    this.slideX = 0.0D;
                    this.slideZ = 0.0D;
                }
                this.setDeltaMovement(this.slideX, motion.y, this.slideZ);
            } else {
                this.setDeltaMovement(0.0D, motion.y, 0.0D);
            }
            if (state != ANIM_CHARGE_PREPARE && state != ANIM_STOMP_RIDDEN && state != ANIM_STOMP_RIDDEN_RIGHT) {
                return;
            }
        }
        this.setYRot(player.getYRot());
        this.yRotO = this.getYRot();
        this.setXRot(player.getXRot() * 0.5F);
        this.setRot(this.getYRot(), this.getXRot());
        this.yBodyRot = this.getYRot();
        this.yHeadRot = this.yBodyRot;
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.5F * (player.isSprinting() ? 1.25F : 1.0F);
    }

    protected void doPlayerRide(Player player) {
        if (!this.level().isClientSide) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player == this.getTrueOwner()) {
            if (stack.getItem() instanceof NetherWartPotion && !this.isImmuneToZombification()) {
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                    ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
                    if (!player.getInventory().add(bottle)) {
                        player.drop(bottle, false);
                    }
                }
                this.setImmuneToZombification(true);
                this.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
                if (this.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                            this.getX(), this.getY() + 1.0D, this.getZ(),
                            7, 0.5D, 0.5D, 0.5D, 0.0D);
                }
                return InteractionResult.SUCCESS;
            }
            if (isNetherwardTinctureItem(stack.getItem()) && !this.isImmuneToZombification()) {
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                this.setImmuneToZombification(true);
                this.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
                this.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                if (this.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                            this.getX(), this.getY() + 1.0D, this.getZ(),
                            7, 0.5D, 0.5D, 0.5D, 0.0D);
                }
                return InteractionResult.SUCCESS;
            }
            if (player.isCrouching() && stack.is(ModItems.CRIMSON_SALAD.get())) {
                if (!player.getAbilities().instabuild) {
                    player.setItemInHand(hand, new ItemStack(Items.BOWL));
                }
                this.heal(10.0F);
                this.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 0));
                this.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
                if (this.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                            this.getX(), this.getY() + 1.0D, this.getZ(),
                            7, 0.5D, 0.5D, 0.5D, 0.0D);
                }
                return InteractionResult.SUCCESS;
            }
            if (player.isCrouching() && stack.is(Items.CRIMSON_FUNGUS) && this.getHealth() < this.getMaxHealth()) {
                this.heal(2.0F);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
                this.gameEvent(GameEvent.EAT, this);
                if (this.level() instanceof ServerLevel serverLevel) {
                    for (int i = 0; i < 7; ++i) {
                        double d0 = this.random.nextGaussian() * 0.02D;
                        double d1 = this.random.nextGaussian() * 0.02D;
                        double d2 = this.random.nextGaussian() * 0.02D;
                        serverLevel.sendParticles(ModParticleTypes.HEAL_EFFECT.get(), this.getRandomX(1.0D),
                                this.getRandomY() + 0.5D, this.getRandomZ(1.0D), 0, d0, d1, d2, 0.5D);
                    }
                }
                player.swing(hand);
                return InteractionResult.SUCCESS;
            }
            if (this.isArmor(stack) && this.hasSaddle()) {
                if (!this.level().isClientSide) {
                    if (this.getArmor().isEmpty() || this.spawnAtLocation(this.getArmor()) != null) {
                        this.setArmorEquipment(stack.copy(), true);
                        if (!player.getAbilities().instabuild) {
                            stack.shrink(1);
                        }
                    }
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (stack.is(Items.STICK) && !this.getArmor().isEmpty()) {
                if (!this.level().isClientSide && this.spawnAtLocation(this.getArmor()) != null) {
                    this.setArmorEquipment(ItemStack.EMPTY, true);
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (stack.is(Items.SHEARS) && this.hasSaddle() && !this.isVehicle()) {
                if (!this.level().isClientSide) {
                    stack.hurtAndBreak(1, player, (e) -> {
                    });
                    if (this.spawnAtLocation(Items.SADDLE) != null) {
                        this.setSaddle(false);
                    }
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            if (this.hasSaddle() && !player.isCrouching()) {
                if (this.getFirstPassenger() != null && this.getFirstPassenger() != player) {
                    if (!this.level().isClientSide) {
                        this.getFirstPassenger().stopRiding();
                    }
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (!(stack.getItem() instanceof IWand)) {
                    this.doPlayerRide(player);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            } else if (stack.is(Items.SADDLE) && !this.hasSaddle()) {
                if (!this.level().isClientSide) {
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                    this.equipSaddle(true);
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        if (this.hasSaddle()) {
            this.spawnAtLocation(Items.SADDLE);
        }
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return MobsConfig.WarBoarLimit.get();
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
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.HOGLIN_STEP, 0.15F, 1.0F);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.HOGLIN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.HOGLIN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.HOGLIN_DEATH;
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (!(target instanceof LivingEntity living)) {
            return false;
        }
        this.playSound(SoundEvents.HOGLIN_ATTACK, 1.0F, this.getVoicePitch());
        return HoglinBase.hurtAndThrowTarget(this, living);
    }

    @Override
    protected void blockedByShield(LivingEntity blocker) {
        if (this.getAnimState() == ANIM_CHARGE_RUN) {
            this.enterStun();
        } else {
            HoglinBase.throwTarget(this, blocker);
        }
    }

    @Override
    public int getAttackAnimationRemainingTicks() {
        return 0;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (DATA_ANIM.equals(accessor) && this.level().isClientSide) {
            this.riderSlideStarted = false;
            this.slideX = 0.0D;
            this.slideZ = 0.0D;
            this.stopSpecialAnimations();
            switch (this.getAnimState()) {
                case ANIM_ATTACK -> this.attackAnimationState.start(this.tickCount);
                case ANIM_ATTACK_RIDDEN -> this.attackRiddenAnimationState.start(this.tickCount);
                case ANIM_STOMP -> this.stompAnimationState.start(this.tickCount);
                case ANIM_STOMP_RIDDEN -> this.stompRiddenAnimationState.start(this.tickCount);
                case ANIM_STOMP_RIDDEN_RIGHT -> this.stompRiddenRightAnimationState.start(this.tickCount);
                case ANIM_CHARGE_PREPARE -> this.chargePrepareAnimationState.start(this.tickCount);
                case ANIM_CHARGE_RUN -> this.chargeRunAnimationState.start(this.tickCount);
                case ANIM_CHARGE_END_HIT -> this.chargeEndHitAnimationState.start(this.tickCount);
                case ANIM_CHARGE_END_MISS -> this.chargeEndMissAnimationState.start(this.tickCount);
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
        this.stompRiddenRightAnimationState.stop();
        this.chargePrepareAnimationState.stop();
        this.chargeRunAnimationState.stop();
        this.chargeEndHitAnimationState.stop();
        this.chargeEndMissAnimationState.stop();
    }

    @Override
    public void tick() {
        super.tick();
        PiglinSquadHelper.tickFollower(this);
        if (this.level().isClientSide) {
            this.idleAnimationState.animateWhen(!this.isDeadOrDying(), this.tickCount);
        } else {
            for (Entity passenger : this.getPassengers()) {
                passenger.fallDistance = 0.0F;
            }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            LivingEntity owner = this.getTrueOwner();
            if (owner != null && this.getOwnerClientId() != owner.getId()) {
                this.setOwnerClientId(owner.getId());
            }
            this.tickActions();
            this.breakLeaves();
            this.tickConversion();
        }
    }

    private void tickConversion() {
        if (!this.isAlive()) {
            return;
        }
        if (this.isConverting()) {
            ++this.timeInOverworld;
            if (this.timeInOverworld > 300 && ForgeEventFactory.canLivingConvert(this, ModEntityTypes.ZWARBOAR.get(),
                    (timer) -> this.timeInOverworld = timer)) {
                this.playSound(SoundEvents.HOGLIN_CONVERTED_TO_ZOMBIFIED, 1.0F, 1.0F);
                this.finishConversion((ServerLevel) this.level());
            }
        } else {
            this.timeInOverworld = 0;
        }
    }

    private void finishConversion(ServerLevel serverLevel) {
        for (Entity passenger : List.copyOf(this.getPassengers())) {
            passenger.stopRiding();
            if (passenger instanceof LivingEntity living) {
                float angle = this.random.nextFloat() * ((float) Math.PI * 2.0F);
                MobUtil.push(living, Mth.cos(angle) * LAUNCH_BONUS_X, LAUNCH_BONUS_Y, Mth.sin(angle) * LAUNCH_BONUS_X);
            }
        }
        ZWarBoar zw = ModEntityTypes.ZWARBOAR.get().create(serverLevel);
        if (zw == null) {
            return;
        }
        zw.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
        zw.setYHeadRot(this.getYHeadRot());
        zw.setYBodyRot(this.yBodyRot);
        zw.yHeadRotO = this.yHeadRotO;
        zw.yBodyRotO = this.yBodyRotO;
        zw.yRotO = this.yRotO;
        zw.xRotO = this.xRotO;
        if (this.hasCustomName()) {
            zw.setCustomName(this.getCustomName());
            zw.setCustomNameVisible(this.isCustomNameVisible());
        }
        if (this.hasSaddle()) {
            zw.setSaddle(true);
        }
        ItemStack armor = this.getArmor();
        if (!armor.isEmpty()) {
            zw.setArmorEquipment(armor.copy(), false);
        }
        if (this.isPersistenceRequired()) {
            zw.setPersistenceRequired();
        }
        for (MobEffectInstance effect : this.getActiveEffects()) {
            zw.addEffect(new MobEffectInstance(effect));
        }
        zw.setNoAi(this.isNoAi());
        zw.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
        ForgeEventFactory.onLivingConvert(this, zw);
        this.discard();
        serverLevel.addFreshEntity(zw);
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
        boolean ridden = this.isVehicle();
        this.actionTicks = 0;
        this.hitApplied = false;
        if (ridden) {
            this.setAnimState(ANIM_ATTACK_RIDDEN);
        } else {
            this.setAnimState(ANIM_ATTACK);
            this.stopHorizontalMovement();
            this.lungeRemaining = LUNGE_MAX_DISTANCE;
            Vec3 d = new Vec3(target.getX() - this.getX(), 0.0D, target.getZ() - this.getZ());
            this.lungeDir = d.lengthSqr() < 1.0E-4D ? Vec3.directionFromRotation(0.0F, this.getYRot()) : d.normalize();
        }
        this.playSound(SoundEvents.HOGLIN_ATTACK, 1.0F, this.getVoicePitch());
    }

    private void startStomp(LivingEntity target) {
        this.actionTicks = 0;
        this.hitApplied = false;
        if (this.isVehicle()) {
            this.setAnimState(this.nextStompLeft ? ANIM_STOMP_RIDDEN : ANIM_STOMP_RIDDEN_RIGHT);
            this.nextStompLeft = !this.nextStompLeft;
        } else {
            this.setAnimState(ANIM_STOMP);
        }
        if (!this.isControlledByPlayer()) {
            this.stompCooldown = STOMP_COOLDOWN_TICKS;
        }
        this.stopHorizontalMovement();
        this.playSound(SoundEvents.HOGLIN_ANGRY, 1.0F, this.getVoicePitch());
        if (target != null) {
            MobUtil.instaLook(this, target);
        }
    }

    private void startCharge() {
        this.actionTicks = 0;
        this.chargeTicks = 0;
        this.chargeStuckTicks = 0;
        this.hitApplied = false;
        this.setAnimState(ANIM_CHARGE_PREPARE);
        this.stopHorizontalMovement();
        this.playSound(SoundEvents.HOGLIN_ANGRY, 1.0F, this.getVoicePitch());
    }

    public void triggerRiderCharge() {
        if (!(this.getControllingPassenger() instanceof Player)) {
            return;
        }
        if (!this.onGround() || this.isInWaterOrBubble() || this.isInLava() || this.chargeCooldown > 0) {
            return;
        }
        if (this.getAnimState() != ANIM_IDLE) {
            this.pendingRiderAction = RIDER_ACTION_CHARGE;
            this.pendingRiderTicks = RIDER_ACTION_BUFFER_TICKS;
            return;
        }
        this.startCharge();
    }

    public void setRiderStompHeld(boolean held) {
        if (!(this.getControllingPassenger() instanceof Player)) {
            this.riderStompHeld = false;
            return;
        }
        this.riderStompHeld = held;
    }

    private void enterChargeEndHit(LivingEntity target) {
        this.setAnimState(ANIM_CHARGE_END_HIT);
        this.actionTicks = 0;
        this.hitApplied = false;
        this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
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
        this.setAnimState(ANIM_CHARGE_END_MISS);
        this.actionTicks = 0;
        this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
        Vec3 dir = Vec3.directionFromRotation(0.0F, this.getYRot());
        this.slideX = dir.x * this.chargeSpeed;
        this.slideZ = dir.z * this.chargeSpeed;
        this.setDeltaMovement(this.slideX, this.getDeltaMovement().y, this.slideZ);
        this.clearMoveInput();
    }

    private void enterStun() {
        Vec3 dir = Vec3.directionFromRotation(0.0F, this.getYRot());
        this.setAnimState(ANIM_STUN);
        this.actionTicks = 0;
        this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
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
        if (this.riderAttackCooldown > 0) {
            --this.riderAttackCooldown;
        }
        if (!this.isControlledByPlayer()) {
            this.riderStompHeld = false;
        }
        int state = this.getAnimState();
        if (state == ANIM_IDLE && this.pendingRiderAction != RIDER_ACTION_NONE && this.pendingRiderTicks > 0) {
            int action = this.pendingRiderAction;
            this.pendingRiderAction = RIDER_ACTION_NONE;
            this.pendingRiderTicks = 0;
            if (action == RIDER_ACTION_CHARGE && this.chargeCooldown <= 0) {
                this.startCharge();
            }
            state = this.getAnimState();
        } else if (this.pendingRiderTicks > 0) {
            --this.pendingRiderTicks;
            if (this.pendingRiderTicks <= 0) {
                this.pendingRiderAction = RIDER_ACTION_NONE;
            }
        }
        if (state == ANIM_IDLE && this.riderStompHeld && this.getControllingPassenger() instanceof Player rider
                && !rider.isShiftKeyDown() && rider.getMainHandItem().isEmpty() && rider.getOffhandItem().isEmpty()
                && this.onGround() && !this.isInWaterOrBubble() && !this.isInLava()) {
            this.startStomp(null);
            state = this.getAnimState();
        }
        if (state == ANIM_IDLE && this.isControlledByPlayer() && this.riderAttackCooldown <= 0
                && this.onGround() && !this.isInWaterOrBubble() && !this.isInLava()) {
            LivingEntity target = this.findRiderAttackTarget();
            if (target != null) {
                this.riderAttackCooldown = RIDER_ATTACK_INTERVAL;
                this.startAttack(target);
                state = this.getAnimState();
            }
        }
        switch (state) {
            case ANIM_ATTACK -> this.tickAttack();
            case ANIM_ATTACK_RIDDEN -> this.tickAttackRidden();
            case ANIM_STOMP -> this.tickStomp(false);
            case ANIM_STOMP_RIDDEN, ANIM_STOMP_RIDDEN_RIGHT -> this.tickStomp(true);
            case ANIM_CHARGE_PREPARE -> this.tickChargePrepare();
            case ANIM_CHARGE_RUN -> this.tickChargeRun();
            case ANIM_CHARGE_END_HIT -> this.tickChargeEndHit();
            case ANIM_CHARGE_END_MISS -> this.tickChargeEndMiss();
            case ANIM_STUN -> this.tickStun();
            default -> {
            }
        }
    }

    private void tickAttack() {
        ++this.actionTicks;
        LivingEntity target = this.getTarget();
        if (this.actionTicks < LUNGE_START_TICK) {
            this.stopHorizontalMovement();
        }
        if (this.actionTicks <= LUNGE_END_TICK && target != null && target.isAlive()) {
            MobUtil.instaLook(this, target);
        }
        if (this.actionTicks >= LUNGE_START_TICK && this.actionTicks <= LUNGE_END_TICK && this.lungeRemaining > 0.0D) {
            double step = Math.min(LUNGE_STEP, this.lungeRemaining);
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
        if (this.actionTicks == ATTACK_HIT_TICK && !this.hitApplied) {
            this.hitApplied = true;
            this.performAttackAoe(false);
        }
        if (this.actionTicks >= ATTACK_TICKS) {
            this.setAnimState(ANIM_IDLE);
        }
    }

    private void tickAttackRidden() {
        ++this.actionTicks;
        if (this.actionTicks == ATTACK_RIDDEN_HIT_TICK && !this.hitApplied) {
            this.hitApplied = true;
            this.performAttackAoe(true);
        }
        if (this.actionTicks >= ATTACK_RIDDEN_TICKS) {
            this.setAnimState(ANIM_IDLE);
        }
    }

    private void tickStomp(boolean ridden) {
        ++this.actionTicks;
        this.stopHorizontalMovement();
        int hitTick = ridden ? STOMP_RIDDEN_HIT_TICK : STOMP_HIT_TICK;
        int totalTicks = ridden ? STOMP_RIDDEN_TICKS : STOMP_TICKS;
        if (this.actionTicks == hitTick && !this.hitApplied) {
            this.hitApplied = true;
            this.performStomp(ridden);
        }
        if (this.actionTicks >= totalTicks) {
            this.setAnimState(ANIM_IDLE);
        }
    }

    private void tickChargePrepare() {
        ++this.actionTicks;
        this.stopHorizontalMovement();
        boolean controlled = this.isControlledByPlayer();
        LivingEntity target = this.getTarget();
        if (!controlled && (target == null || !target.isAlive())) {
            this.setAnimState(ANIM_IDLE);
            this.chargeCooldown = CHARGE_COOLDOWN_TICKS;
            return;
        }
        if (!controlled) {
            MobUtil.instaLook(this, target);
        }
        if (this.actionTicks == 16 || this.actionTicks == 34) {
            this.playSound(SoundEvents.RAVAGER_STEP, 0.8F, this.getVoicePitch());
        }
        if (this.actionTicks >= CHARGE_PREPARE_TICKS) {
            this.actionTicks = 0;
            this.chargeTicks = 0;
            this.chargeStuckTicks = 0;
            this.lastChargeX = this.getX();
            this.lastChargeZ = this.getZ();
            this.chargeSpeed = this.calcChargeSpeed();
            this.setAnimState(ANIM_CHARGE_RUN);
        }
    }

    private void tickChargeRun() {
        ++this.chargeTicks;
        boolean controlled = this.isControlledByPlayer();
        if (controlled) {
            double movedX = this.getX() - this.lastChargeX;
            double movedZ = this.getZ() - this.lastChargeZ;
            double moved = Math.sqrt(movedX * movedX + movedZ * movedZ);
            if (this.chargeTicks > 3 && moved < this.chargeSpeed * 0.05D) {
                ++this.chargeStuckTicks;
            } else {
                this.chargeStuckTicks = 0;
            }
            this.lastChargeX = this.getX();
            this.lastChargeZ = this.getZ();
            if (this.chargeStuckTicks >= CHARGE_STUCK_LIMIT) {
                this.enterChargeEndMiss();
                return;
            }
        }
        float yaw = this.getYRot();
        this.yBodyRot = yaw;
        this.yHeadRot = yaw;
        Vec3 dir = Vec3.directionFromRotation(0.0F, yaw);
        this.setDeltaMovement(dir.x * this.chargeSpeed, this.getDeltaMovement().y, dir.z * this.chargeSpeed);
        this.clearMoveInput();
        this.getNavigation().stop();

        DamageSource source = this.damageSources().mobAttack(this);
        float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        boolean late = this.chargeTicks > CHARGE_EARLY_TICKS;
        List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class,
                this.getBoundingBox().inflate(CONTACT_INFLATE),
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e));
        for (LivingEntity e : entities) {
            if (e.isDamageSourceBlocked(source)) {
                e.hurt(source, damage);
                Vec3 shieldBack = new Vec3(e.getX() - this.getX(), 0.0D, e.getZ() - this.getZ());
                shieldBack = shieldBack.lengthSqr() < 1.0E-4D ? dir : shieldBack.normalize();
                MobUtil.push(e, shieldBack.x * SHIELD_KNOCKBACK_X, SHIELD_KNOCKBACK_Y, shieldBack.z * SHIELD_KNOCKBACK_X);
                if (this.getAnimState() != ANIM_STUN) {
                    this.enterStun();
                }
                return;
            }
            if (late && !this.isVehicle()) {
                this.enterChargeEndHit(e);
                return;
            }
            if (e.hurt(source, damage)) {
                Vec3 back = new Vec3(e.getX() - this.getX(), 0.0D, e.getZ() - this.getZ());
                back = back.lengthSqr() < 1.0E-4D ? dir : back.normalize();
                MobUtil.push(e, back.x * STRONG_KNOCKBACK_X, STRONG_KNOCKBACK_Y, back.z * STRONG_KNOCKBACK_X);
            }
        }
        if (this.horizontalCollision || this.isInWaterOrBubble() || this.isInLava() || this.chargeTicks >= CHARGE_RUN_TICKS) {
            this.enterChargeEndMiss();
        }
    }

    private void tickChargeEndHit() {
        ++this.actionTicks;
        this.applySlide();
        if (this.actionTicks == CHARGE_END_HIT_STOMP_TICK && !this.hitApplied) {
            this.hitApplied = true;
            this.performStomp(false);
        }
        if (this.actionTicks >= CHARGE_END_HIT_TICKS) {
            this.setAnimState(ANIM_IDLE);
        }
    }

    private void tickChargeEndMiss() {
        ++this.actionTicks;
        this.applySlide();
        if (this.actionTicks >= CHARGE_END_MISS_TICKS) {
            this.setAnimState(ANIM_IDLE);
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
        if (this.actionTicks >= STUN_TICKS) {
            this.setAnimState(ANIM_IDLE);
        }
    }

    private AABB getRiderAttackBox() {
        Vec3 fwd = MobUtil.getHorizontalLookAngle(this);
        double half = RIDDEN_ATTACK_AOE * 0.5D;
        double centerX = this.getX() + fwd.x * RIDDEN_AOE_OFFSET;
        double centerZ = this.getZ() + fwd.z * RIDDEN_AOE_OFFSET;
        double centerY = this.getY() + half;
        return new AABB(centerX - half, centerY - half, centerZ - half,
                centerX + half, centerY + half, centerZ + half);
    }

    private LivingEntity findRiderAttackTarget() {
        AABB box = this.getRiderAttackBox();
        LivingEntity nearest = null;
        double best = Double.MAX_VALUE;
        for (LivingEntity e : this.level().getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e)
                        && MobUtil.isOwnedTargetable(this, e))) {
            double distance = this.distanceToSqr(e);
            if (distance < best) {
                best = distance;
                nearest = e;
            }
        }
        return nearest;
    }

    private void performAttackAoe(boolean ridden) {
        AABB box;
        if (ridden) {
            box = this.getRiderAttackBox();
        } else {
            Vec3 fwd = MobUtil.getHorizontalLookAngle(this);
            double centerX = this.getX() + fwd.x * NO_RIDER_AOE_OFFSET;
            double centerZ = this.getZ() + fwd.z * NO_RIDER_AOE_OFFSET;
            double half = NO_RIDER_ATTACK_AOE * 0.5D;
            double centerY = this.getY() + half;
            box = new AABB(centerX - half, centerY - half, centerZ - half,
                    centerX + half, centerY + half, centerZ + half);
        }
        List<LivingEntity> targets = this.level().getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e));
        LivingEntity target = this.getTarget();
        if (target != null && target.isAlive() && !MobUtil.areAllies(this, target) && !targets.contains(target)
                && !ridden) {
            targets.add(target);
        }
        for (LivingEntity e : targets) {
            this.applyAttackHit(e, ridden);
        }
    }

    private void applyAttackHit(LivingEntity entity, boolean ridden) {
        if (HoglinBase.hurtAndThrowTarget(this, entity)) {
            this.setLastHurtMob(entity);
            if (!ridden) {
                Vec3 back = new Vec3(entity.getX() - this.getX(), 0.0D, entity.getZ() - this.getZ());
                back = back.lengthSqr() < 1.0E-4D ? MobUtil.getHorizontalLookAngle(this) : back.normalize();
                MobUtil.push(entity, back.x * LAUNCH_BONUS_X, LAUNCH_BONUS_Y, back.z * LAUNCH_BONUS_X);
            }
        }
    }

    private AABB getStompBox(boolean ridden, Vec3 forward, Vec3 left) {
        double centerX = this.getX() + forward.x * FRONT_LEG_FORWARD;
        double centerZ = this.getZ() + forward.z * FRONT_LEG_FORWARD;
        if (ridden) {
            double side = this.getAnimState() == ANIM_STOMP_RIDDEN_RIGHT ? -LEFT_FOOT_SIDE : LEFT_FOOT_SIDE;
            centerX += left.x * side;
            centerZ += left.z * side;
        }
        double radius = ridden ? STOMP_RIDDEN_RADIUS : STOMP_RADIUS;
        return new AABB(centerX - radius, this.getY() - 1.0D, centerZ - radius,
                centerX + radius, this.getY() + 1.0D, centerZ + radius);
    }

    private void performStomp(boolean ridden) {
        if (this.level().isClientSide) {
            return;
        }
        Vec3 fwd = MobUtil.getHorizontalLookAngle(this);
        Vec3 left = MobUtil.getHorizontalLeftLookAngle(this);
        AABB box = this.getStompBox(ridden, fwd, left);
        float damage = (float) (this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 2.0D / 3.0D);
        DamageSource source = this.getServantAttack();
        for (LivingEntity e : this.level().getEntitiesOfClass(LivingEntity.class, box,
                e -> e != this && e.isAlive() && !MobUtil.areAllies(this, e))) {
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

    private boolean isControlledByPlayer() {
        return this.getFirstPassenger() instanceof Player;
    }

    private static boolean isNetherwardTinctureItem(Item item) {
        try {
            Class<?> clazz = Class.forName("io.redspace.ironsspellbooks.item.consumables.NetherwardTinctureItem");
            return clazz.isInstance(item);
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    class WarBoarMeleeGoal extends ModMeleeAttackGoal {
        WarBoarMeleeGoal() {
            super(WarBoar.this, 1.0D, true);
        }

        @Override
        public boolean canUse() {
            return WarBoar.this.getAnimState() == ANIM_IDLE && !WarBoar.this.isControlledByPlayer()
                    && !WarBoar.this.isStaying() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            int state = WarBoar.this.getAnimState();
            if (state == ANIM_ATTACK || state == ANIM_ATTACK_RIDDEN) {
                LivingEntity target = WarBoar.this.getTarget();
                return target != null && target.isAlive() && !WarBoar.this.isControlledByPlayer();
            }
            if (state != ANIM_IDLE || WarBoar.this.isControlledByPlayer()) {
                return false;
            }
            return super.canContinueToUse();
        }

        @Override
        public void tick() {
            if (WarBoar.this.getAnimState() == ANIM_ATTACK) {
                LivingEntity target = WarBoar.this.getTarget();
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
            if (WarBoar.this.getAnimState() == ANIM_IDLE && distSqr <= this.getAttackReachSqr(enemy)
                    && this.isTimeToAttack()) {
                this.resetAttackCooldown();
                WarBoar.this.startAttack(enemy);
            }
        }

        @Override
        protected double getAttackReachSqr(LivingEntity target) {
            double d = WarBoar.this.getBbWidth() * 0.5D + 1.5D;
            return d * d + target.getBbWidth();
        }
    }

    class WarBoarStompGoal extends Goal {
        WarBoarStompGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (WarBoar.this.getAnimState() != ANIM_IDLE || WarBoar.this.stompCooldown > 0
                    || WarBoar.this.isControlledByPlayer() || WarBoar.this.isStaying()) {
                return false;
            }
            LivingEntity target = WarBoar.this.getTarget();
            if (target == null || !target.isAlive() || !WarBoar.this.onGround()
                    || WarBoar.this.isInWaterOrBubble() || WarBoar.this.isInLava()) {
                return false;
            }
            if (!WarBoar.this.hasLineOfSight(target)) {
                return false;
            }
            double dx = target.getX() - WarBoar.this.getX();
            double dz = target.getZ() - WarBoar.this.getZ();
            Vec3 forward;
            double lenSqr = dx * dx + dz * dz;
            if (lenSqr < 1.0E-4D) {
                forward = MobUtil.getHorizontalLookAngle(WarBoar.this);
            } else {
                double len = Math.sqrt(lenSqr);
                forward = new Vec3(dx / len, 0.0D, dz / len);
            }
            Vec3 left = new Vec3(forward.z, 0.0D, -forward.x);
            return WarBoar.this.getStompBox(WarBoar.this.isVehicle(), forward, left)
                    .inflate(0.2D).intersects(target.getBoundingBox());
        }

        @Override
        public boolean canContinueToUse() {
            int state = WarBoar.this.getAnimState();
            return state == ANIM_STOMP || state == ANIM_STOMP_RIDDEN || state == ANIM_STOMP_RIDDEN_RIGHT;
        }

        @Override
        public void start() {
            WarBoar.this.startStomp(WarBoar.this.getTarget());
        }

        @Override
        public void tick() {
            WarBoar.this.stopHorizontalMovement();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    class WarBoarChargeGoal extends Goal {
        WarBoarChargeGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (WarBoar.this.getAnimState() != ANIM_IDLE || WarBoar.this.chargeCooldown > 0
                    || WarBoar.this.isControlledByPlayer() || WarBoar.this.isStaying()) {
                return false;
            }
            LivingEntity target = WarBoar.this.getTarget();
            if (target == null || !target.isAlive() || !WarBoar.this.onGround()
                    || WarBoar.this.isInWaterOrBubble() || WarBoar.this.isInLava()) {
                return false;
            }
            if (WarBoar.this.distanceToSqr(target) <= CHARGE_MIN_DISTANCE * CHARGE_MIN_DISTANCE) {
                return false;
            }
            if (!WarBoar.this.hasLineOfSight(target)) {
                return false;
            }
            return WarBoar.this.getRandom().nextFloat() < CHARGE_CHANCE;
        }

        @Override
        public boolean canContinueToUse() {
            int state = WarBoar.this.getAnimState();
            return state == ANIM_CHARGE_PREPARE || state == ANIM_CHARGE_RUN
                    || state == ANIM_CHARGE_END_HIT || state == ANIM_CHARGE_END_MISS
                    || state == ANIM_STUN;
        }

        @Override
        public void start() {
            WarBoar.this.startCharge();
        }
    }

    class WarBoarAvoidRepellentGoal extends Goal {
        private static final double AVOID_DISTANCE = 8.0D;
        private static final int SEARCH_RANGE = 8;
        private static final int VERTICAL_SEARCH_RANGE = 4;
        @Nullable
        private BlockPos repellent;
        private int scanCooldown;

        WarBoarAvoidRepellentGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (this.scanCooldown > 0) {
                --this.scanCooldown;
            } else {
                this.scanCooldown = 20;
                this.repellent = BlockPos.findClosestMatch(WarBoar.this.blockPosition(),
                        SEARCH_RANGE, VERTICAL_SEARCH_RANGE,
                        pos -> WarBoar.this.level().getBlockState(pos).is(BlockTags.HOGLIN_REPELLENTS)).orElse(null);
                if (this.repellent != null
                        && !WarBoar.this.position().closerThan(Vec3.atBottomCenterOf(this.repellent), AVOID_DISTANCE)) {
                    this.repellent = null;
                }
            }
            return this.repellent != null;
        }

        @Override
        public void start() {
            this.scanCooldown = 0;
        }

        @Override
        public void tick() {
            if (this.repellent == null) {
                return;
            }
            if (!WarBoar.this.getNavigation().isDone()) {
                return;
            }
            Vec3 repellentPos = Vec3.atBottomCenterOf(this.repellent);
            for (int i = 0; i < 10; ++i) {
                Vec3 pos = LandRandomPos.getPosAway(WarBoar.this, 16, 7, repellentPos);
                if (pos != null) {
                    WarBoar.this.getNavigation().moveTo(pos.x, pos.y, pos.z, 1.0D);
                    break;
                }
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }
}
