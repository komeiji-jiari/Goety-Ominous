package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.api.entities.IAutoRideable;
import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.client.particles.SlamParticleOption;
import com.Polarice3.Goety.client.particles.SoulSummonVFX;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.ally.golem.AbstractGolemServant;
import com.Polarice3.Goety.common.entities.ally.undead.GraveCube;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.common.entities.util.CameraShake;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ai.SmoothBodyRotationControl;
import com.qiuyue.goetyominous.common.entities.projectile.GraveColossusSkull;
import com.qiuyue.goetyominous.common.entities.projectile.GraveColossusSoulBomb;
import com.qiuyue.goetyominous.common.entities.util.NecroSummonCircle;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.common.items.GraveColossusSkullItem;
import com.qiuyue.goetyominous.common.items.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PlayerRideable;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

public class GraveColossus extends AbstractGolemServant implements IAutoRideable, PlayerRideable {
    protected static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(GraveColossus.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> AUTO_MODE = SynchedEntityData.defineId(GraveColossus.class, EntityDataSerializers.BOOLEAN);
    public static float SUMMON_SECONDS_TIME = 4.7F;
    public static ColorUtil SMASH_COLOR = new ColorUtil(3595275);
    private int activateTick;
    public int attackTick;
    public int summonTick;
    private int summonCool;
    private int summonCount;
    private int summonMax;
    private int hauntSummonCount;
    private int hauntSummonMax;
    private int cubeSummonVFXTicks;
    public int belchCool;
    public int shootCool;
    public int isSittingDown;
    public int isStandingUp;
    public float getGlow;
    public float deathRotation = 0.0F;
    public int deathTime = 0;
    public final SimpleContainer inventory = new SimpleContainer(64);
    public boolean hasInventory;
    public AnimationState activateAnimationState = new AnimationState();
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState attackAnimationState = new AnimationState();
    public AnimationState walkAnimationState = new AnimationState();
    public AnimationState summonAnimationState = new AnimationState();
    public AnimationState toSitAnimationState = new AnimationState();
    public AnimationState toStandAnimationState = new AnimationState();
    public AnimationState sitAnimationState = new AnimationState();
    public AnimationState shootAnimationState = new AnimationState();
    public AnimationState belchAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();

    public GraveColossus(EntityType<? extends Owned> type, Level worldIn) {
        super(type, worldIn);
        this.moveControl = new MobUtil.noSpinControl(this);
    }

    @Override
    protected BodyRotationControl createBodyControl() {
        return new SmoothBodyRotationControl(this);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new SummonGoal());
        this.goalSelector.addGoal(2, new MeleeGoal());
        this.goalSelector.addGoal(3, new GolemRangedGoal(this, 1.0D, 32.0F));
        this.goalSelector.addGoal(4, new DirectFollowGoal());
        this.goalSelector.addGoal(4, new BelchGoal(this));
        this.goalSelector.addGoal(5, new AttackGoal(1.0D));
        this.goalSelector.addGoal(8, new FollowWanderGoal());
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.GraveColossusHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.GraveColossusArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 5.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 1.0D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.GraveColossusDamage.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.GraveColossusFollowRange.get());
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.GraveColossusHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.GraveColossusArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.GraveColossusDamage.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.GraveColossusFollowRange.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_FLAGS_ID, (byte) 0);
        this.entityData.define(AUTO_MODE, false);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this, this.hasPose(Pose.EMERGING) ? 1 : 0);
    }

    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        if (packet.getData() == 1) {
            this.setPose(Pose.EMERGING);
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (DATA_POSE.equals(key) && this.getPose() == Pose.EMERGING) {
            this.activateAnimationState.start(this.tickCount);
        }
        super.onSyncedDataUpdated(key);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("ActivateTick", this.activateTick);
        compound.putInt("SummonTick", this.summonTick);
        compound.putInt("SummonCount", this.summonCount);
        compound.putInt("SummonCool", this.summonCool);
        compound.putInt("SummonMax", this.summonMax);
        compound.putInt("HauntSummonCount", this.hauntSummonCount);
        compound.putInt("HauntSummonMax", this.hauntSummonMax);
        compound.putInt("BelchCool", this.belchCool);
        compound.putInt("ShootCool", this.shootCool);
        compound.putBoolean("AutoMode", this.isAutonomous());
        ListTag listnbt = new ListTag();
        for (int i = 0; i < this.inventory.getContainerSize(); ++i) {
            ItemStack itemstack = this.inventory.getItem(i);
            if (itemstack.isEmpty()) continue;
            listnbt.add(itemstack.save(new CompoundTag()));
        }
        compound.put("Inventory", listnbt);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("ActivateTick")) {
            this.activateTick = compound.getInt("ActivateTick");
        }
        if (compound.contains("SummonTick")) {
            this.summonTick = compound.getInt("SummonTick");
        }
        if (compound.contains("SummonCount")) {
            this.summonCount = compound.getInt("SummonCount");
        }
        if (compound.contains("SummonCool")) {
            this.summonCool = compound.getInt("SummonCool");
        }
        if (compound.contains("SummonMax")) {
            this.summonMax = compound.getInt("SummonMax");
        }
        if (compound.contains("HauntSummonCount")) {
            this.hauntSummonCount = compound.getInt("HauntSummonCount");
        }
        if (compound.contains("HauntSummonMax")) {
            this.hauntSummonMax = compound.getInt("HauntSummonMax");
        }
        if (compound.contains("BelchCool")) {
            this.belchCool = compound.getInt("BelchCool");
        }
        if (compound.contains("ShootCool")) {
            this.shootCool = compound.getInt("ShootCool");
        }
        if (compound.contains("AutoMode")) {
            this.setAutonomous(compound.getBoolean("AutoMode"));
        }
        if (compound.contains("Inventory")) {
            ListTag listnbt = compound.getList("Inventory", 10);
            for (int i = 0; i < listnbt.size(); ++i) {
                ItemStack itemstack = ItemStack.of(listnbt.getCompound(i));
                if (itemstack.isEmpty()) continue;
                this.inventory.addItem(itemstack);
            }
        }
    }

    @Override
    public SlotAccess getSlot(int slot) {
        int i = slot - 300;
        return i >= 0 && i < this.inventory.getContainerSize() ? SlotAccess.forContainer(this.inventory, i) : super.getSlot(slot);
    }

    @Override
    public MobType getMobType() {
        return MobType.UNDEAD;
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag dataTag) {
        if (reason == MobSpawnType.MOB_SUMMONED) {
            this.setPose(Pose.EMERGING);
        }
        return super.finalizeSpawn(level, difficulty, reason, spawnData, dataTag);
    }

    @Override
    public boolean canAnimateMove() {
        return super.canAnimateMove() && !this.isMeleeAttacking();
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.isSummoning() || this.isActivating();
    }

    @Override
    public boolean hasLineOfSight(Entity entity) {
        return this.summonTick <= 0 && !this.isActivating() && super.hasLineOfSight(entity);
    }

    public boolean isSummoning() {
        return this.summonTick > 0;
    }

    private void glow() {
        this.getGlow = Mth.clamp(this.getGlow - 0.05F, 0.0F, 1.0F);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.GRAVE_GOLEM_AMBIENT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.GRAVE_GOLEM_HURT.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(ModSounds.GRAVE_GOLEM_STEP.get());
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.GRAVE_GOLEM_DEATH.get();
    }

    private boolean getGolemFlag(int mask) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        return (i & mask) != 0;
    }

    private void setGolemFlags(int mask, boolean value) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        i = value ? (i |= mask) : (i &= ~mask);
        this.entityData.set(DATA_FLAGS_ID, (byte) (i & 255));
    }

    public boolean isMeleeAttacking() {
        return this.getGolemFlag(1);
    }

    public void setMeleeAttacking(boolean attacking) {
        this.setGolemFlags(1, attacking);
        this.attackTick = 0;
        this.level().broadcastEntityEvent(this, (byte) 5);
    }

    public void setShooting(boolean shooting) {
        this.setGolemFlags(2, shooting);
    }

    public boolean isShooting() {
        return this.getGolemFlag(2);
    }

    public void setBelching(boolean belching) {
        this.setGolemFlags(4, belching);
    }

    public boolean isBelching() {
        return this.getGolemFlag(4);
    }

    public List<AnimationState> getAnimations() {
        ArrayList<AnimationState> animationStates = new ArrayList<>();
        animationStates.add(this.activateAnimationState);
        animationStates.add(this.attackAnimationState);
        animationStates.add(this.idleAnimationState);
        animationStates.add(this.summonAnimationState);
        animationStates.add(this.belchAnimationState);
        animationStates.add(this.toSitAnimationState);
        animationStates.add(this.toStandAnimationState);
        animationStates.add(this.sitAnimationState);
        animationStates.add(this.shootAnimationState);
        animationStates.add(this.walkAnimationState);
        animationStates.add(this.deathAnimationState);
        return animationStates;
    }

    @Override
    public void setStaying(boolean staying) {
        boolean wasStaying = this.isStaying();
        super.setStaying(staying);
        if (staying) {
            if (!wasStaying) {
                this.level().broadcastEntityEvent(this, (byte) 22);
            }
        } else if (wasStaying) {
            this.level().broadcastEntityEvent(this, (byte) 23);
        }
    }

    @Override
    public void setAutonomous(boolean autonomous) {
        this.entityData.set(AUTO_MODE, autonomous);
        if (autonomous) {
            this.playSound(SoundEvents.ARROW_HIT_PLAYER);
            if (!this.isWandering()) {
                this.setWandering(true);
                this.setStaying(false);
            }
        }
    }

    @Override
    public boolean isAutonomous() {
        return this.entityData.get(AUTO_MODE);
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        if (!this.isNoAi()) {
            Entity entity = this.getFirstPassenger();
            if (entity instanceof Mob) {
                return null;
            }
            if (entity instanceof LivingEntity livingEntity && !this.isAutonomous()) {
                return livingEntity;
            }
        }
        return null;
    }

    @Override
    public boolean isControlledByLocalInstance() {
        return this.isEffectiveAi();
    }

    @Override
    public double getPassengersRidingOffset() {
        return 3.54D;
    }

    @Override
    public void positionRider(Entity passenger, Entity.MoveFunction callback) {
        if (this.hasPassenger(passenger)) {
            Vec3 offset = new Vec3(0.0D, 0.0D, 0.6D).yRot(-this.getYRot() * ((float) Math.PI / 180.0F));
            double y = this.getY() + this.getPassengersRidingOffset() + passenger.getMyRidingOffset();
            callback.accept(passenger, this.getX() + offset.x, y, this.getZ() + offset.z);
        }
    }

    protected void doPlayerRide(Player player) {
        if (!this.level().isClientSide) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }
    }

    public boolean clientStopMoving() {
        return this.isMeleeAttacking() || this.isBelching() || this.isSummoning();
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 vec3) {
        if (this.clientStopMoving()) {
            return Vec3.ZERO;
        }
        float f = this.getRiddenSpeed(player);
        float sideways = player.xxa * f;
        float forward = player.zza * f;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }
        return new Vec3(sideways, 0.0D, forward);
    }

    @Override
    protected void tickRidden(Player player, Vec3 vec3) {
        super.tickRidden(player, vec3);
        if (!this.clientStopMoving()) {
            this.setRot(player.getYRot(), player.getXRot() * 0.5F);
            this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
        }
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= MathHelper.secondsToTicks(5)) {
            this.spawnAnim();
            ItemStack itemStack = new ItemStack(ModItems.GRAVE_COLOSSUS_SKULL.get());
            if (this.getTrueOwner() != null) {
                GraveColossusSkullItem.setOwner(this.getTrueOwner(), itemStack);
                if (this.getCustomName() != null) {
                    GraveColossusSkullItem.setCustomName(this.getCustomName().getString(), itemStack);
                }
                ItemEntity itemEntity = this.spawnAtLocation(itemStack);
                if (itemEntity != null) {
                    itemEntity.setExtendedLifetime();
                }
            } else if (this.level().getRandom().nextFloat() <= 0.11F) {
                this.spawnAtLocation(itemStack);
            }
            this.dropInventory();
            this.remove(RemovalReason.KILLED);
        }
        this.hurtTime = 1;
        this.setYRot(this.deathRotation);
        this.setYBodyRot(this.deathRotation);
    }

    @Override
    public void die(DamageSource cause) {
        this.deathRotation = this.getYRot();
        super.die(cause);
    }

    public boolean isInventoryFull() {
        for (int i = 0; i < this.inventory.getContainerSize(); ++i) {
            if (this.inventory.getItem(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void addDrops(Collection<ItemEntity> items) {
        List<ItemStack> drops = items.stream().filter(Objects::nonNull).map(ItemEntity::getItem).filter(itemStack -> !itemStack.isEmpty()).toList();
        for (ItemStack itemStack : drops) {
            if (this.inventory.canAddItem(itemStack)) {
                this.inventory.addItem(itemStack);
                continue;
            }
            ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), itemStack);
            itemEntity.setDefaultPickUpDelay();
            float f = this.random.nextFloat() * 0.5F;
            float f1 = this.random.nextFloat() * ((float) Math.PI * 2F);
            itemEntity.setDeltaMovement((double) (-Mth.sin(f1) * f), 0.2D, (double) (Mth.cos(f1) * f));
            this.level().addFreshEntity(itemEntity);
        }
    }

    public void dropInventory() {
        this.dropInventory(this.getX(), this.getY(), this.getZ());
    }

    public void dropInventory(BlockPos blockPos) {
        this.dropInventory(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public void dropInventory(double x, double y, double z) {
        if (!this.inventory.isEmpty()) {
            for (int i = 0; i < this.inventory.getContainerSize(); ++i) {
                ItemStack itemstack = this.inventory.getItem(i);
                if (itemstack == ItemStack.EMPTY) continue;
                ItemEntity itemEntity = new ItemEntity(this.level(), x, y, z, itemstack);
                itemEntity.setDefaultPickUpDelay();
                if (!this.level().addFreshEntity(itemEntity)) continue;
                this.inventory.setItem(i, ItemStack.EMPTY);
            }
        }
    }

    public void stopMostAnimations(AnimationState animationState) {
        for (AnimationState state : this.getAnimations()) {
            if (state == animationState) continue;
            state.stop();
        }
    }

    public void stopAnimations() {
        for (AnimationState state : this.getAnimations()) {
            state.stop();
        }
    }

    private boolean isActivating() {
        return this.hasPose(Pose.EMERGING);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isDeadOrDying()) {
            this.stopMostAnimations(this.deathAnimationState);
            this.setYRot(this.deathRotation);
            this.setYBodyRot(this.deathRotation);
        }
        if (this.hasPose(Pose.EMERGING)) {
            ++this.activateTick;
            if (this.activateTick == 1) {
                this.playSound(ModSounds.GRAVE_GOLEM_AWAKEN.get(), 2.0F, 1.0F);
            }
            if (this.activateTick > MathHelper.secondsToTicks(3.25F)) {
                this.setPose(Pose.STANDING);
            }
        }
        if (this.level().isClientSide() && this.isAlive() && !this.isActivating()) {
            this.glow();
            if (this.cubeSummonVFXTicks > 0) {
                int t = 28 - this.cubeSummonVFXTicks;
                if (t == 1) {
                    SoulSummonVFX.flash(this.level(), this.position(), (40 + this.random.nextInt(11)) / 2, 75.0D, 1.5D + this.random.nextDouble() * 3.0D, true);
                }
                if (t % 12 == 0) {
                    SoulSummonVFX.soul(this.level(), this.position(), this.yBodyRot, 1.5D, true);
                }
                --this.cubeSummonVFXTicks;
            }
            if (!(this.isMeleeAttacking() || this.isShooting() || this.isBelching() || this.isSummoning())) {
                if (this.isMoving()) {
                    this.isStandingUp = 0;
                    this.stopMostAnimations(this.walkAnimationState);
                    this.walkAnimationState.startIfStopped(this.tickCount);
                } else if (this.isStaying()) {
                    if (this.isSittingDown > 0) {
                        --this.isSittingDown;
                        this.stopMostAnimations(this.toSitAnimationState);
                        this.toSitAnimationState.startIfStopped(this.tickCount);
                    } else {
                        this.stopMostAnimations(this.sitAnimationState);
                        this.sitAnimationState.startIfStopped(this.tickCount);
                    }
                } else if (this.isStandingUp > 0) {
                    --this.isStandingUp;
                    this.stopMostAnimations(this.toStandAnimationState);
                    this.toStandAnimationState.startIfStopped(this.tickCount);
                } else {
                    this.stopMostAnimations(this.idleAnimationState);
                    this.idleAnimationState.startIfStopped(this.tickCount);
                }
            } else {
                this.isSittingDown = this.isStaying() ? MathHelper.secondsToTicks(1) : 0;
                this.isStandingUp = 0;
                this.sitAnimationState.stop();
                this.idleAnimationState.stop();
                this.walkAnimationState.stop();
                this.toSitAnimationState.stop();
                this.toStandAnimationState.stop();
            }
            if (this.isMeleeAttacking()) {
                this.getGlow = 1.0F;
                ++this.attackTick;
            }
            if (this.isSummoning()) {
                this.getGlow = 1.0F;
                this.stopMostAnimations(this.summonAnimationState);
                if (!this.summonAnimationState.isStarted()) {
                    this.summonAnimationState.start(this.tickCount);
                }
                --this.summonTick;
            } else {
                this.summonAnimationState.stop();
            }
            if (this.isShooting() && !this.isBelching()) {
                this.stopMostAnimations(this.shootAnimationState);
                if (!this.shootAnimationState.isStarted()) {
                    this.shootAnimationState.start(this.tickCount);
                }
            }
        }
        if (!this.level().isClientSide) {
            if (this.isAlive() && !this.isActivating() && !this.isShooting() && !this.isBelching() && this.isMeleeAttacking()) {
                ++this.attackTick;
            }
            if (this.summonTick > 0) {
                --this.summonTick;
            }
            if (this.summonCool > 0) {
                --this.summonCool;
            }
            if (this.belchCool > 0) {
                --this.belchCool;
            }
            if (this.shootCool > 0) {
                --this.shootCool;
            }
            if (this.isInventoryFull()) {
                this.level().broadcastEntityEvent(this, (byte) 19);
            } else {
                this.level().broadcastEntityEvent(this, (byte) 24);
            }
            if (this.isSummoning()) {
                Level level = this.level();
                if (level instanceof ServerLevel serverLevel) {
                    int summonProgress = MathHelper.secondsToTicks(SUMMON_SECONDS_TIME) - this.summonTick;
                    if (summonProgress == 27) {
                        this.level().broadcastEntityEvent(this, (byte) 15);
                        this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON.get());
                        CameraShake.cameraShake(this.level(), this.position(), 25.0F, 0.3F, 0, 20);
                        this.level().broadcastEntityEvent(this, (byte) 102);
                    }
                    if (summonProgress >= 27 && summonProgress % 4 == 0) {
                        if (this.summonCount < this.summonMax) {
                            int cubeCount = level.getEntitiesOfClass(GraveCube.class, this.getBoundingBox().inflate(32.0D), cube -> cube.getTrueOwner() == this || this.getTrueOwner() != null && cube.getTrueOwner() == this.getTrueOwner()).size();
                            if (cubeCount < 8) {
                                GraveCube summoned = new GraveCube(ModEntityType.GRAVE_CUBE.get(), this.level());
                                for (int i = 0; i < 16; ++i) {
                                    BlockPos blockPos = this.blockPosition().offset(-16 + this.level().getRandom().nextInt(32), 0, -16 + this.level().getRandom().nextInt(32));
                                    Vec3 vec3 = Vec3.atBottomCenterOf(blockPos);
                                    if (!this.level().noCollision(summoned, summoned.getBoundingBox().move(vec3)) || !BlockFinder.canSeeBlock(this, vec3)) continue;
                                    summoned.setTrueOwner(this);
                                    summoned.moveTo(vec3);
                                    MobUtil.moveDownToGround(summoned);
                                    summoned.setPersistenceRequired();
                                    summoned.setPlaySummonParticles(false);
                                    summoned.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(blockPos), MobSpawnType.MOB_SUMMONED, null, null);
                                    summoned.setTarget(this.getTarget());
                                    if (!this.level().addFreshEntity(summoned)) continue;
                                    ++this.summonCount;
                                    break;
                                }
                            }
                        }
                        if (this.hauntSummonCount < this.hauntSummonMax) {
                            int hauntCount = level.getEntitiesOfClass(NecroHaunt.class, this.getBoundingBox().inflate(32.0D), haunt -> haunt.getTrueOwner() == this || this.getTrueOwner() != null && haunt.getTrueOwner() == this.getTrueOwner()).size();
                            if (hauntCount < 6) {
                                for (int i = 0; i < 32; ++i) {
                                    BlockPos blockPos = this.blockPosition().offset(-8 + level.getRandom().nextInt(16), 0, -8 + level.getRandom().nextInt(16));
                                    NecroHaunt haunt = ModEntityTypes.NECRO_HAUNT.get().create(level);
                                    if (haunt == null) {
                                        break;
                                    }
                                    Vec3 vec3 = Vec3.atLowerCornerOf(blockPos);
                                    if (!level.noCollision(haunt, haunt.getBoundingBox().move(vec3))) continue;
                                    haunt.setPersistenceRequired();
                                    haunt.setLimitedLife(MathHelper.secondsToTicks(20));
                                    NecroSummonCircle circle = new NecroSummonCircle(level, blockPos, haunt, this);
                                    circle.noParticles = true;
                                    if (!level.addFreshEntity(circle)) continue;
                                    ++this.hauntSummonCount;
                                    break;
                                }
                            }
                        }
                    }
                    if (summonProgress == 55) {
                        this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_END.get());
                    }
                }
            }
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            this.stopAnimations();
            this.deathAnimationState.start(this.tickCount);
            this.deathRotation = this.getYRot();
            super.handleEntityEvent(id);
        } else if (id == 4) {
            this.stopAnimations();
            this.setBelching(false);
            this.setShooting(true);
            this.shootAnimationState.start(this.tickCount);
        } else if (id == 5) {
            this.attackTick = 0;
        } else if (id == 6) {
            this.stopAnimations();
            this.attackAnimationState.start(this.tickCount);
        } else if (id == 7) {
            this.stopAnimations();
            this.deathAnimationState.start(this.tickCount);
            this.deathRotation = this.getYRot();
            this.playSound(ModSounds.GRAVE_GOLEM_DEATH.get(), 1.0F, 1.0F);
        } else if (id == 8) {
            this.stopAnimations();
            this.activateAnimationState.start(this.tickCount);
        } else if (id == 9) {
            this.shootAnimationState.stop();
            this.setShooting(false);
        } else if (id == 10) {
            this.stopAnimations();
            this.summonAnimationState.start(this.tickCount);
            this.summonTick = MathHelper.secondsToTicks(SUMMON_SECONDS_TIME);
        } else if (id == 11) {
            this.attackAnimationState.stop();
        } else if (id == 12) {
            this.stopAnimations();
            this.setShooting(false);
            this.setBelching(true);
            this.belchAnimationState.start(this.tickCount);
        } else if (id == 13) {
            this.belchAnimationState.stop();
        } else if (id == 14) {
            this.setShooting(false);
        } else if (id == 15) {
            this.getGlow = 1.0F;
        } else if (id == 16) {
            this.setBelching(false);
        } else if (id == 17) {
            this.setMeleeAttacking(true);
        } else if (id == 18) {
            this.setMeleeAttacking(false);
        } else if (id == 19) {
            if (!this.hasInventory) {
                this.hasInventory = true;
            }
        } else if (id == 24) {
            if (this.hasInventory) {
                this.hasInventory = false;
            }
        } else if (id == 22) {
            this.isSittingDown = MathHelper.secondsToTicks(1);
        } else if (id == 23) {
            this.isStandingUp = MathHelper.secondsToTicks(1);
        } else if (id == 102) {
            this.cubeSummonVFXTicks = 28;
            RandomSource random = this.level().getRandom();
            for (int i = 0; i < (10 + random.nextInt(11)) / 2; ++i) {
                SoulSummonVFX.soul(this.level(), this.position(), this.yBodyRot, 1.5D, true);
            }
            for (int i = 0; i < (16 + random.nextInt(15)) / 2; ++i) {
                SoulSummonVFX.spark(this.level(), this.position(), random, true);
            }
            for (int i = 0; i < (40 + random.nextInt(11)) / 2; ++i) {
                SoulSummonVFX.dust(this.level(), this.position(), random, true);
            }
        } else {
            super.handleEntityEvent(id);
        }
    }

    public Vec3 getHorizontalLookAngle() {
        return this.calculateViewVector(0.0F, this.getYRot());
    }

    public Vec3 getHorizontalRightLookAngle(LivingEntity livingEntity) {
        return MobUtil.calculateViewVector(0.0F, livingEntity.getYRot() + 90.0F);
    }

    @Override
    public double getAttackReachSqr(LivingEntity enemy) {
        return (double) (this.getBbWidth() * 6.0F + enemy.getBbWidth()) + 1.0D;
    }

    public boolean targetClose(LivingEntity enemy) {
        return this.targetClose(enemy, this.distanceToSqr(enemy.getX(), enemy.getY(), enemy.getZ()));
    }

    @Override
    public boolean doHurtTarget(Entity entityIn) {
        if (!this.level().isClientSide && !this.isMeleeAttacking()) {
            this.setMeleeAttacking(true);
            this.level().broadcastEntityEvent(this, (byte) 17);
        }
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
    public InteractionResult mobInteract(Player pPlayer, InteractionHand p_230254_2_) {
        if (!this.level().isClientSide) {
            ItemStack itemstack = pPlayer.getItemInHand(p_230254_2_);
            Item item = itemstack.getItem();
            if (this.getTrueOwner() != null && pPlayer == this.getTrueOwner()) {
                if ((item == Items.BONE_BLOCK || item == Items.BONE) && this.getHealth() < this.getMaxHealth()) {
                    if (!pPlayer.getAbilities().instabuild) {
                        itemstack.shrink(1);
                    }
                    if (item == Items.BONE_BLOCK) {
                        this.heal(this.getMaxHealth() / 4.0F);
                        this.playSound(SoundEvents.IRON_GOLEM_REPAIR, 1.0F, 0.5F);
                    } else {
                        this.heal(this.getMaxHealth() / 4.0F / 8.0F);
                        this.playSound(SoundEvents.IRON_GOLEM_REPAIR, 0.25F, 0.75F);
                    }
                    Level level = this.level();
                    if (level instanceof ServerLevel serverLevel) {
                        for (int i = 0; i < 7; ++i) {
                            double d0 = serverLevel.getRandom().nextGaussian() * 0.02D;
                            double d1 = serverLevel.getRandom().nextGaussian() * 0.02D;
                            double d2 = serverLevel.getRandom().nextGaussian() * 0.02D;
                            serverLevel.sendParticles(ModParticleTypes.TOTEM_EFFECT.get(), this.getRandomX(1.0D), this.getRandomY(), this.getRandomZ(1.0D), 0, d0, d1, d2, 0.5D);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
                if (item instanceof ShovelItem && !this.inventory.isEmpty()) {
                    this.playSound(SoundEvents.SHOVEL_FLATTEN, 1.0F, 1.0F);
                    this.dropInventory(pPlayer.blockPosition());
                    return InteractionResult.SUCCESS;
                }
                if (pPlayer.getMainHandItem().isEmpty()) {
                    if (this.getFirstPassenger() != null && this.getFirstPassenger() != pPlayer) {
                        this.getFirstPassenger().stopRiding();
                        return InteractionResult.SUCCESS;
                    }
                    if (!(pPlayer.getItemInHand(p_230254_2_).getItem() instanceof IWand)) {
                        this.doPlayerRide(pPlayer);
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return InteractionResult.PASS;
    }

    public void shootProjectile(LivingEntity target) {
        Vec3 vector3d = this.getViewVector(1.0F);
        double x = this.getHorizontalRightLookAngle(this).x * 2.0D;
        double z = this.getHorizontalRightLookAngle(this).z * 2.0D;
        double d1 = target.getX() - (this.getX() + x);
        double d2 = target.getY() - this.getY(0.5D);
        double d3 = target.getZ() - (this.getZ() + z);
        for (int i = 0; i < 5; ++i) {
            double angle = Math.toRadians((i - 2.0F) * 2.5F + (this.random.nextFloat() - 0.5F) * 2.0F);
            double cos = Math.cos(angle);
            double sin = Math.sin(angle);
            double rx = d1 * cos + d3 * sin;
            double ry = d2 + (this.random.nextDouble() - 0.5D) * 0.8D;
            double rz = d3 * cos - d1 * sin;
            GraveColossusSkull soulSkull = new GraveColossusSkull(this, rx, ry, rz, this.level());
            soulSkull.setPos(this.getX() + x + vector3d.x / 2.0D, this.getY(0.75D), this.getZ() + z + vector3d.z / 2.0D);
            soulSkull.setYRot(this.getYRot());
            soulSkull.setXRot(this.getXRot());
            soulSkull.setDamage(this.getAttributeValue(Attributes.ATTACK_DAMAGE));
            soulSkull.setUpgraded(true);
            float speed = 0.92F + this.random.nextFloat() * 0.16F;
            soulSkull.xPower *= speed;
            soulSkull.yPower *= speed;
            soulSkull.zPower *= speed;
            this.level().addFreshEntity(soulSkull);
        }
        this.playSound(com.qiuyue.goetyominous.common.init.ModSounds.GRAVE_COLOSSUS_BLAST.get(), 1.0F, 1.0F);
    }

    class DirectFollowGoal extends Summoned.FollowOwnerGoal<GraveColossus> {
        private boolean direct;
        private int directFailTicks;
        private int directOkTicks;

        public DirectFollowGoal() {
            super(GraveColossus.this, GraveColossus.this.getFollowSpeed(), 10.0F, 2.0F);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            super.start();
            this.direct = this.canWalkStraight();
            this.directFailTicks = 0;
            this.directOkTicks = 0;
        }

        @Override
        public void stop() {
            super.stop();
            this.direct = false;
            this.directFailTicks = 0;
            this.directOkTicks = 0;
        }

        @Override
        public boolean canContinueToUse() {
            if (!this.summonedEntity.isFollowing() || this.summonedEntity.isCommanded()) {
                return false;
            }
            if (this.owner == null || this.summonedEntity.getTarget() != null) {
                return false;
            }
            return this.summonedEntity.distanceToSqr(this.owner) > (double) Mth.square(this.stopDistance);
        }

        @Override
        public void tick() {
            if (this.owner == null) {
                return;
            }
            if (this.summonedEntity.getControlledVehicle() != null) {
                this.direct = false;
                this.directFailTicks = 0;
                this.directOkTicks = 0;
                super.tick();
                return;
            }
            if (this.summonedEntity.isLeashed() || this.summonedEntity.isPassenger()) {
                return;
            }
            boolean straight = this.canWalkStraight();
            if (this.direct) {
                if (straight) {
                    this.directFailTicks = 0;
                } else if (++this.directFailTicks >= 4) {
                    this.direct = false;
                    this.directFailTicks = 0;
                    this.directOkTicks = 0;
                    this.timeToRecalcPath = 0;
                }
            } else if (straight) {
                if (++this.directOkTicks >= 4) {
                    this.direct = true;
                    this.directFailTicks = 0;
                    this.directOkTicks = 0;
                    this.navigation.stop();
                }
            } else {
                this.directOkTicks = 0;
            }
            if (this.direct) {
                this.navigation.stop();
                this.summonedEntity.getLookControl().setLookAt(this.owner, 10.0F, (float) this.summonedEntity.getMaxHeadXRot());
                this.summonedEntity.getMoveControl().setWantedPosition(this.owner.getX(), this.owner.getY(), this.owner.getZ(), this.followSpeed);
            } else {
                super.tick();
            }
        }

        private boolean canWalkStraight() {
            if (this.owner == null || this.owner.level() != this.summonedEntity.level()) {
                return false;
            }
            double range = this.owner instanceof Mob ? 32.0D : 16.0D;
            if (this.summonedEntity.distanceToSqr(this.owner) >= range * range) {
                return false;
            }
            if (Math.abs(this.owner.getY() - this.summonedEntity.getY()) > 1.5D) {
                return false;
            }
            if (!this.summonedEntity.hasLineOfSight(this.owner)) {
                return false;
            }
            Level level = this.summonedEntity.level();
            if (!level.getFluidState(this.summonedEntity.blockPosition()).isEmpty()) {
                return false;
            }
            double dx = this.owner.getX() - this.summonedEntity.getX();
            double dz = this.owner.getZ() - this.summonedEntity.getZ();
            double dist = Math.sqrt(dx * dx + dz * dz);
            if (dist < 1.0E-4D) {
                return true;
            }
            double nx = -dz / dist;
            double nz = dx / dist;
            float half = Math.max(0.0F, this.summonedEntity.getBbWidth() * 0.5F - 0.2F);
            double[] offsets = {0.0D, half, -half};
            double[] heights = {0.5D, Math.min(2.0D, this.summonedEntity.getBbHeight() * 0.5D)};
            for (double offset : offsets) {
                for (double height : heights) {
                    Vec3 from = new Vec3(this.summonedEntity.getX() + nx * offset, this.summonedEntity.getY() + height, this.summonedEntity.getZ() + nz * offset);
                    Vec3 to = new Vec3(this.owner.getX() + nx * offset, this.owner.getY() + height, this.owner.getZ() + nz * offset);
                    if (level.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.summonedEntity)).getType() != HitResult.Type.MISS) {
                        return false;
                    }
                }
            }
            for (double t = 1.5D; t < dist - 1.0D; t += 1.0D) {
                double x = this.summonedEntity.getX() + dx / dist * t;
                double z = this.summonedEntity.getZ() + dz / dist * t;
                BlockPos pos = BlockPos.containing(x, Math.min(this.summonedEntity.getY(), this.owner.getY()), z);
                if (!level.getFluidState(pos).isEmpty()) {
                    return false;
                }
                BlockPos below = pos.below();
                if (level.getBlockState(below).getCollisionShape(level, below).isEmpty()) {
                    return false;
                }
            }
            return true;
        }
    }

    class FollowWanderGoal extends Summoned.WanderGoal<GraveColossus> {
        public FollowWanderGoal() {
            super(GraveColossus.this, 1.0D);
        }

        @Override
        protected Vec3 getPosition() {
            LivingEntity owner = GraveColossus.this.getTrueOwner();
            if (owner != null && GraveColossus.this.isFollowing()) {
                double distSqr = GraveColossus.this.distanceToSqr(owner);
                if (distSqr <= 36.0D) {
                    return null;
                }
                if (distSqr < 100.0D) {
                    Vec3 vec3 = this.landRandomPos(3, 2);
                    if (vec3 != null) {
                        return vec3;
                    }
                }
            }
            return super.getPosition();
        }
    }

    public class SummonGoal extends Goal {
        @Override
        public boolean canUse() {
            LivingEntity livingentity = GraveColossus.this.getTarget();
            int cubes = GraveColossus.this.level().getEntitiesOfClass(GraveCube.class, GraveColossus.this.getBoundingBox().inflate(32.0D), cube -> cube.getTrueOwner() == GraveColossus.this || GraveColossus.this.getTrueOwner() != null && cube.getTrueOwner() == GraveColossus.this.getTrueOwner()).size();
            int haunts = GraveColossus.this.level().getEntitiesOfClass(NecroHaunt.class, GraveColossus.this.getBoundingBox().inflate(32.0D), haunt -> haunt.getTrueOwner() == GraveColossus.this || GraveColossus.this.getTrueOwner() != null && haunt.getTrueOwner() == GraveColossus.this.getTrueOwner()).size();
            if (livingentity != null && livingentity.isAlive()) {
                return GraveColossus.this.summonCool <= 0 && (cubes < 8 || haunts < 6) && !GraveColossus.this.isShooting() && !GraveColossus.this.isBelching() && !GraveColossus.this.isMeleeAttacking() && GraveColossus.this.onGround() && GraveColossus.this.distanceTo(livingentity) < 16.0F;
            }
            return false;
        }

        @Override
        public void start() {
            super.start();
            GraveColossus.this.playSound(ModSounds.GRAVE_MONSTROSITY_SUMMON_START.get());
            GraveColossus.this.level().broadcastEntityEvent(GraveColossus.this, (byte) 10);
            GraveColossus.this.summonTick = MathHelper.secondsToTicks(GraveColossus.SUMMON_SECONDS_TIME);
            GraveColossus.this.summonCool = MathHelper.secondsToTicks(20);
            GraveColossus.this.summonCount = 0;
            GraveColossus.this.hauntSummonCount = 0;
            GraveColossus.this.summonMax = Mth.nextInt(GraveColossus.this.random, 2, 3);
            GraveColossus.this.hauntSummonMax = Mth.nextInt(GraveColossus.this.random, 4, 6);
        }
    }

    class MeleeGoal extends Goal {
        private float yRot;

        public MeleeGoal() {
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return GraveColossus.this.getTarget() != null && !GraveColossus.this.isShooting() && !GraveColossus.this.isBelching() && GraveColossus.this.isMeleeAttacking();
        }

        @Override
        public boolean canContinueToUse() {
            return GraveColossus.this.attackTick < MathHelper.secondsToTicks(3.0417F) + 2 && !GraveColossus.this.isShooting() && !GraveColossus.this.isBelching();
        }

        @Override
        public void start() {
            GraveColossus.this.setMeleeAttacking(true);
            GraveColossus.this.level().broadcastEntityEvent(GraveColossus.this, (byte) 17);
            if (GraveColossus.this.getTarget() != null) {
                MobUtil.instaLook(GraveColossus.this, GraveColossus.this.getTarget());
            }
            this.yRot = GraveColossus.this.yBodyRot;
        }

        @Override
        public void stop() {
            GraveColossus.this.setMeleeAttacking(false);
            GraveColossus.this.level().broadcastEntityEvent(GraveColossus.this, (byte) 18);
        }

        @Override
        public void tick() {
            GraveColossus.this.setYRot(this.yRot);
            GraveColossus.this.yBodyRot = this.yRot;
            GraveColossus.this.getNavigation().stop();
            if (GraveColossus.this.attackTick == 1) {
                GraveColossus.this.playSound(ModSounds.GRAVE_GOLEM_GROWL.get(), 5.0F, 1.0F);
                GraveColossus.this.level().broadcastEntityEvent(GraveColossus.this, (byte) 6);
            }
            if (GraveColossus.this.attackTick == 22) {
                Vec3 lookH = GraveColossus.this.getHorizontalLookAngle();
                GraveColossus.this.playSound(SoundEvents.GENERIC_EXPLODE, 2.0F, 1.0F);
                AABB aabb = MobUtil.makeAttackRange(GraveColossus.this.getX() + lookH.x * 2.0D, GraveColossus.this.getY(), GraveColossus.this.getZ() + lookH.z * 2.0D, 9.0D, 7.0D, 9.0D);
                for (LivingEntity target : GraveColossus.this.level().getEntitiesOfClass(LivingEntity.class, aabb)) {
                    if (target == GraveColossus.this) continue;
                    if ((target.isAlliedTo(GraveColossus.this) || GraveColossus.this.isAlliedTo(target)) && !(target instanceof GraveCube)) continue;
                    this.hurtTarget(target);
                }
                CameraShake.cameraShake(GraveColossus.this.level(), GraveColossus.this.position(), 25.0F, 0.15F, 0, 20);
                Level level = GraveColossus.this.level();
                if (level instanceof ServerLevel serverLevel) {
                    Vec3 slamPos = GraveColossus.this.position().add(lookH.scale(5.0D));
                    serverLevel.sendParticles(new SlamParticleOption(SMASH_COLOR, GraveColossus.this.getBbWidth() * 2.0F, 20), slamPos.x, slamPos.y, slamPos.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                }
            }
        }

        public void hurtTarget(Entity target) {
            float f = (float) GraveColossus.this.getAttributeValue(Attributes.ATTACK_DAMAGE);
            float f1 = (float) GraveColossus.this.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
            if (target instanceof LivingEntity livingEntity) {
                f += livingEntity.getMaxHealth() * 0.08F;
            }
            if (target.hurt(target instanceof GraveCube ? GraveColossus.this.damageSources().generic() : GraveColossus.this.getServantAttack(), f)) {
                if (f1 > 0.0F && target instanceof LivingEntity livingEntity && !(target instanceof GraveCube)) {
                    if (livingEntity.getBoundingBox().getSize() > GraveColossus.this.getBoundingBox().getSize()) {
                        livingEntity.knockback((double) (f1 * 0.5F), (double) Mth.sin(GraveColossus.this.getYRot() * ((float) Math.PI / 180F)), (double) (-Mth.cos(GraveColossus.this.getYRot() * ((float) Math.PI / 180F))));
                    } else {
                        MobUtil.forcefulKnockBack(livingEntity, (double) (f1 * 0.5F), (double) Mth.sin(GraveColossus.this.getYRot() * ((float) Math.PI / 180F)), (double) (-Mth.cos(GraveColossus.this.getYRot() * ((float) Math.PI / 180F))), 0.5D);
                    }
                    GraveColossus.this.setDeltaMovement(GraveColossus.this.getDeltaMovement().multiply(0.6D, 1.0D, 0.6D));
                }
                GraveColossus.this.doEnchantDamageEffects(GraveColossus.this, target);
                GraveColossus.this.setLastHurtMob(target);
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    public static class GolemRangedGoal extends Goal {
        private final GraveColossus mob;
        @Nullable
        private LivingEntity target;
        private int attackTime = 0;
        private final double speedModifier;
        private int seeTime;
        private final float attackRadius;
        private final float attackRadiusSqr;

        public GolemRangedGoal(GraveColossus mob, double speed, float attackRadius) {
            this.mob = mob;
            this.speedModifier = speed;
            this.attackRadius = attackRadius;
            this.attackRadiusSqr = attackRadius * attackRadius;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity livingentity = this.mob.getTarget();
            if (livingentity != null && livingentity.isAlive() && !this.mob.targetClose(livingentity) && (double) this.mob.distanceTo(livingentity) > 8.0D) {
                this.target = livingentity;
                return this.mob.shootCool <= 0 && !this.mob.isMeleeAttacking() && !this.mob.isSummoning() && !this.mob.isBelching();
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return this.mob.shootCool <= 0 && (this.canUse() || !this.mob.isMeleeAttacking() && !this.mob.isSummoning() && !this.mob.isBelching() && this.target != null && (double) this.mob.distanceTo(this.target) > 8.0D && !this.mob.targetClose(this.target) && this.target.isAlive() && !this.mob.getNavigation().isDone());
        }

        @Override
        public void stop() {
            this.mob.setShooting(false);
            this.mob.level().broadcastEntityEvent(this.mob, (byte) 9);
            this.target = null;
            this.seeTime = 0;
            this.attackTime = 0;
            this.mob.shootCool = MathHelper.secondsToTicks(6);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (this.target != null && !this.mob.isMeleeAttacking() && !this.mob.isSummoning()) {
                double d0 = this.mob.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
                boolean flag = this.mob.getSensing().hasLineOfSight(this.target);
                this.seeTime = flag ? ++this.seeTime : 0;
                if (d0 <= (double) this.attackRadiusSqr && this.seeTime >= 5) {
                    this.mob.getNavigation().stop();
                } else {
                    this.mob.getNavigation().moveTo(this.target, this.speedModifier);
                }
                MobUtil.instaLook(this.mob, this.target);
                ++this.attackTime;
                if (this.attackTime == 1) {
                    this.mob.setShooting(true);
                    this.mob.level().broadcastEntityEvent(this.mob, (byte) 4);
                } else if (this.attackTime == 10) {
                    if (!flag) {
                        return;
                    }
                    this.mob.level().broadcastEntityEvent(this.mob, (byte) 15);
                    this.mob.shootProjectile(this.target);
                } else if (this.attackTime >= 24) {
                    this.mob.setShooting(false);
                    this.mob.level().broadcastEntityEvent(this.mob, (byte) 14);
                    this.attackTime = 0;
                    this.mob.shootCool = MathHelper.secondsToTicks(6);
                }
            }
        }
    }

    class AttackGoal extends MeleeAttackGoal {
        private final double moveSpeed;
        private int delayCounter;

        public AttackGoal(double moveSpeed) {
            super(GraveColossus.this, moveSpeed, true);
            this.moveSpeed = moveSpeed;
        }

        @Override
        public boolean canUse() {
            return GraveColossus.this.getTarget() != null && !GraveColossus.this.isSummoning() && !GraveColossus.this.isShooting() && !GraveColossus.this.isBelching() && GraveColossus.this.getTarget().isAlive();
        }

        @Override
        public void start() {
            GraveColossus.this.setAggressive(true);
            this.delayCounter = 0;
        }

        @Override
        public void stop() {
            GraveColossus.this.getNavigation().stop();
            if (GraveColossus.this.getTarget() == null) {
                GraveColossus.this.setAggressive(false);
            }
        }

        @Override
        public void tick() {
            LivingEntity livingentity = GraveColossus.this.getTarget();
            if (livingentity != null) {
                GraveColossus.this.getLookControl().setLookAt(livingentity, (float) GraveColossus.this.getMaxHeadYRot(), (float) GraveColossus.this.getMaxHeadXRot());
                if (--this.delayCounter <= 0) {
                    this.delayCounter = 10;
                    GraveColossus.this.getNavigation().moveTo(livingentity, this.moveSpeed);
                }
                this.checkAndPerformAttack(livingentity, GraveColossus.this.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ()));
            }
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity enemy, double distToEnemySqr) {
            if (GraveColossus.this.targetClose(enemy, distToEnemySqr) && !GraveColossus.this.isShooting()) {
                GraveColossus.this.doHurtTarget(enemy);
            }
        }
    }

    public static class BelchGoal extends Goal {
        private final GraveColossus mob;
        private int attackTime = 0;
        private int seeTime;

        public BelchGoal(GraveColossus mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity livingentity = this.mob.getTarget();
            if (this.mob.belchCool <= 0 && livingentity != null && livingentity.isAlive() && !this.mob.targetClose(livingentity) && (double) this.mob.distanceTo(livingentity) <= 16.0D) {
                return !this.mob.isMeleeAttacking() && !this.mob.isShooting() && !this.mob.isSummoning();
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return this.canUse() || !this.mob.isMeleeAttacking() && !this.mob.isSummoning() && !this.mob.isShooting() && this.attackTime > 0 && this.mob.belchCool <= 0;
        }

        @Override
        public void stop() {
            this.mob.setBelching(false);
            this.mob.level().broadcastEntityEvent(this.mob, (byte) 13);
            this.seeTime = 0;
            this.attackTime = 0;
            this.mob.belchCool = MathHelper.secondsToTicks(10);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = this.mob.getTarget();
            if (!this.mob.isMeleeAttacking() && !this.mob.isSummoning()) {
                if (target != null) {
                    double distance = this.mob.distanceToSqr(target.getX(), target.getY(), target.getZ());
                    boolean flag = this.mob.getSensing().hasLineOfSight(target);
                    this.seeTime = flag ? ++this.seeTime : 0;
                    if (distance <= (double) Mth.square(32) && this.seeTime >= 5) {
                        this.mob.getNavigation().stop();
                    } else {
                        this.mob.getNavigation().moveTo(target, 1.0D);
                    }
                    MobUtil.instaLook(this.mob, target);
                }
                ++this.attackTime;
                if (this.attackTime == 1) {
                    this.mob.setBelching(true);
                    this.mob.level().broadcastEntityEvent(this.mob, (byte) 12);
                    this.mob.playSound(ModSounds.GRAVE_GOLEM_GROWL.get());
                } else if (this.attackTime == 17) {
                    this.mob.level().broadcastEntityEvent(this.mob, (byte) 15);
                    Vec3 hLook = this.mob.getHorizontalLookAngle();
                    double spawnX = this.mob.getX() + hLook.x * 1.2D;
                    double spawnY = this.mob.getY() + 2.7D;
                    double spawnZ = this.mob.getZ() + hLook.z * 1.2D;
                    for (int i = 0; i < 2; ++i) {
                        GraveColossusSoulBomb snowball = new GraveColossusSoulBomb(this.mob, this.mob.level());
                        snowball.setDamage((float) this.mob.getAttributeValue(Attributes.ATTACK_DAMAGE));
                        snowball.setNecro(true);
                        snowball.moveTo(spawnX, spawnY, spawnZ);
                        Vec3 dir;
                        if (target != null) {
                            int n = Mth.clamp((int) Math.round(this.mob.distanceTo(target) * 0.75D), 7, 15);
                            double aimX = target.getX() + target.getDeltaMovement().x * (double) n;
                            double aimY = target.getY() + (double) (target.getBbHeight() * 0.5F);
                            double aimZ = target.getZ() + target.getDeltaMovement().z * (double) n;
                            double dx = aimX - spawnX;
                            double dy = aimY - spawnY;
                            double dz = aimZ - spawnZ;
                            double dh = Math.sqrt(dx * dx + dz * dz);
                            double s = (1.0D - Math.pow(0.99D, (double) n)) / 0.01D;
                            double vh = dh / s;
                            double vy = (dy + 15.0D * ((double) n - s)) / s;
                            double yawOff = Math.toRadians(i == 0 ? -1.2D : 1.2D);
                            double cos = Math.cos(yawOff);
                            double sin = Math.sin(yawOff);
                            double hx = dx * cos - dz * sin;
                            double hz = dz * cos + dx * sin;
                            double hl = Math.sqrt(hx * hx + hz * hz);
                            dir = new Vec3(hx / hl * vh, vy, hz / hl * vh);
                        } else {
                            Vec3 vec3 = this.mob.position().add(this.mob.getLookAngle().scale(10.0D));
                            double d1 = vec3.x - this.mob.getX();
                            double d2 = vec3.y - snowball.getY();
                            double d3 = vec3.z - this.mob.getZ();
                            double d4 = Math.sqrt(d1 * d1 + d3 * d3);
                            dir = new Vec3(d1, d2 + d4 * 0.6D, d3).normalize().add(this.mob.getRandom().triangle(0.0D, 0.0172275D * 30.0D), this.mob.getRandom().triangle(0.0D, 0.0861375D), this.mob.getRandom().triangle(0.0D, 0.0172275D * 30.0D));
                        }
                        snowball.setDeltaMovement(dir);
                        double hd = dir.horizontalDistance();
                        snowball.setYRot((float) (Mth.atan2(dir.x, dir.z) * (180.0F / (float) Math.PI)));
                        snowball.setXRot((float) (Mth.atan2(dir.y, hd) * (180.0F / (float) Math.PI)));
                        snowball.yRotO = snowball.getYRot();
                        snowball.xRotO = snowball.getXRot();
                        this.mob.level().addFreshEntity(snowball);
                    }
                    this.mob.playSound(com.qiuyue.goetyominous.common.init.ModSounds.GRAVE_COLOSSUS_BLAST.get());
                } else if (this.attackTime >= 38) {
                    this.mob.setBelching(false);
                    this.mob.level().broadcastEntityEvent(this.mob, (byte) 16);
                    this.attackTime = 0;
                    this.mob.belchCool = MathHelper.secondsToTicks(10);
                }
            }
        }
    }
}
