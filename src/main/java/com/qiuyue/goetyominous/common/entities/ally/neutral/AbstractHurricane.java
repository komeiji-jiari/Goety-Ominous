package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.client.particles.WindBlowParticleOption;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ai.JumpPursuitPlanner;

import com.qiuyue.goetyominous.common.entities.ally.mobs.BreezeServant;
import com.qiuyue.goetyominous.common.entities.hostile.BreezeEntity;
import com.qiuyue.goetyominous.common.entities.projectile.AbstractWindCharge;
import com.qiuyue.goetyominous.common.entities.projectile.HurricaneCyclone;
import com.qiuyue.goetyominous.common.entities.projectile.HurricanePunch;
import com.qiuyue.goetyominous.common.init.ModParticleTypes;
import com.qiuyue.goetyominous.common.init.ModSounds;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.utils.ProjectileDeflection;
import com.qiuyue.goetyominous.utils.ProjectileDeflector;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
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
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class AbstractHurricane extends Summoned implements ProjectileDeflector {
    private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> OMINOUS_BUFFED = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> PUNCH_AIM_YAW = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> PUNCH_AIM_PITCH = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> JUMP_ACTIVE = SynchedEntityData.defineId(AbstractHurricane.class, EntityDataSerializers.BOOLEAN);
    public static final int ANIM_NONE = 0;
    public static final int ANIM_IDLE = 1;
    public static final int ANIM_PUNCH = 2;
    public static final int ANIM_CYCLONE = 3;
    public static final int ANIM_STOMP = 4;
    public static final int ANIM_DEATH = 5;
    public static final int ANIM_WINDUP = 6;
    public static final int ANIM_RECOVER = 7;
    public static final int DEATH_DURATION = 60;
    private static final float SMASH_RADIUS = 3.5F;
    private static final float SMASH_KNOCKBACK_POWER = 0.7F;
    private static final float VOICE_VOLUME = 1.4F;
    private static final int RETREAT_VALID_TICKS = 20;
    private static final float VOICE_PITCH = 0.45F;
    private static final int WHIRL_SOUND_FREQUENCY_MIN = 1;
    private static final int WHIRL_SOUND_FREQUENCY_MAX = 80;
    private static final int IDLE_PARTICLES_AMOUNT = 1;
    private static final int JUMP_TRAIL_PARTICLES_AMOUNT = 3;
    private static final int JUMP_TRAIL_DURATION_TICKS = 5;
    private static final int WIND_BURST_PARTICLES_AMOUNT = 16;
    private static final int WIND_BURST_VISUAL_COOLDOWN = 4;
    private static final float FALL_DISTANCE_SOUND_TRIGGER_THRESHOLD = 3.0F;
    private static final int MAX_HEAD_Y_ROT = 30;
    private static final int HEAD_ROT_SPEED = 25;
    private static final double ARENA_DEEP_DROP = 6.0D;
    private static final ProjectileDeflection PROJECTILE_DEFLECTION = (projectile, entity, random) -> {
        entity.level().playSound(null, entity, ModSounds.BREEZE_DEFLECT.get(), entity.getSoundSource(), 1.2F, 0.6F);
        ProjectileDeflection.REVERSE.deflect(projectile, entity, random);
    };
    private static final int[] APPROACH_STEP_X = {1, -1, 0, 0};
    private static final int[] APPROACH_STEP_Z = {0, 0, 1, -1};
    private static final double[] FREE_OFFSETS = {0.0D, 0.35D, -0.35D};
    private static final int APPROACH_CLIMB_CHECKS = 6;
    private static final int APPROACH_CLIMB_SOLVE_BUDGET = 16;
    private static final double UNREACHABLE_PROBE_RANGE = 15.0D;
    private static final int UNREACHABLE_TTL_TICKS = 100;
    private static final int REACHABLE_TTL_TICKS = 60;
    private static final int UNREACHABLE_RECHECK_TICKS = 40;
    private static final int NEARBY_ROUTE_CACHE_TICKS = 20;

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState punchAnimationState = new AnimationState();
    public final AnimationState cycloneAnimationState = new AnimationState();
    public final AnimationState stompAnimationState = new AnimationState();
    public final AnimationState deathAnimationState = new AnimationState();
    public final AnimationState windupAnimationState = new AnimationState();
    public final AnimationState recoverAnimationState = new AnimationState();
    public final float[] animPose = new float[42];
    public final float[] animBlendFrom = new float[42];
    public float animBlendStart;
    public float animBlendTicks = 3.0F;
    public int animMask;
    public boolean animPoseReady;
    public float wobbleStrength = 1.0F;
    public float wobbleStrengthO = 1.0F;
    private boolean clientAirborne;
    public int landSquashTicks;
    private float punchAimYaw;
    private float punchAimYawO;
    private float punchAimPitch;
    private float punchAimPitchO;
    private boolean punchAimTracking;
    private int punchCooldown;
    private int stormCooldown;
    private int jumpCooldown;
    private int jumpClaim;
    private int windupEnd;
    private int recoverEnd;
    private int windBurstCooldown;
    private boolean walkBlocked;
    private boolean jumpPointArrived;
    private int walkGrace;
    private int walkMovingTicks;
    private int soundTick;
    private int jumpTrailTicks;
    private boolean jumpActive;
    @Nullable
    private Vec3 retreatFrom;
    @Nullable
    private UUID retreatSourceUuid;
    private int retreatTargetId = -1;
    private int retreatExpireTick;
    private double retreatLastX;
    private double retreatLastY;
    private double retreatLastZ;
    private boolean retreatLastPosValid;
    @Nullable
    private Vec3 approachAnchor;
    private BlockPos approachAnchorTarget = BlockPos.ZERO;
    private int approachTrackTargetId = -1;
    private BlockPos approachTrackTargetBlock = BlockPos.ZERO;
    private double approachTrackTargetX;
    private double approachTrackTargetY;
    private double approachTrackTargetZ;
    private boolean approachTrackTargetPosValid;
    private final Map<Long, Integer> approachClimbFailures = new HashMap<>();
    private int unreachableTargetId = -1;
    private double unreachableTargetY;
    @Nullable
    private BlockPos unreachableTargetBlock;
    private BlockPos unreachableMobBlock = BlockPos.ZERO;
    private int unreachableCheckTick;
    private int unreachableProbeTick;
    private boolean targetUnreachable;
    private int nearbyRouteTargetId = -1;
    private BlockPos nearbyRouteTargetBlock = BlockPos.ZERO;
    private BlockPos nearbyRouteCell = BlockPos.ZERO;
    private BlockPos nearbyRouteAimBlock = BlockPos.ZERO;
    private int nearbyRouteExpireTick;
    private boolean nearbyRouteResult;
    private DivineStormGoal divineStormGoal;
    private KeepDistanceGoal keepDistanceGoal;
    private SmashJumpGoal smashJumpGoal;
    @Nullable
    private BlockState goetyominous$inBlockState;
    private float deathRotation;

    public AbstractHurricane(EntityType<? extends Owned> type, Level level) {
        super(type, level);
        this.setMaxUpStep(2.0F);
        this.setPathfindingMalus(BlockPathTypes.TRAPDOOR, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, -1.0F);
    }

    @Override
    public void followGoal() {
        this.goalSelector.addGoal(5, new Summoned.FollowOwnerGoal<>(this, 0.6D, 10.0F, 2.0F));
    }

    @Override
    public double getCommandSpeed() {
        return 0.6D;
    }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dimensions) {
        return 3.0F;
    }

    private boolean waterJumpAllowed() {
        if (!this.isInWater()) {
            return true;
        }
        BlockPos eyePos = BlockPos.containing(this.getEyePosition());
        FluidState fluid = this.level().getFluidState(eyePos);
        if (fluid.isEmpty()
                || (double) eyePos.getY() + fluid.getHeight(this.level(), eyePos) <= this.getEyeY()) {
            return true;
        }
        return this.onGround() && this.getFluidHeight(FluidTags.WATER) <= 1.0D;
    }

    private boolean onGroundOrShallowWater() {
        return this.onGround() || (this.isInWater() && JumpPursuitPlanner.isShallowWater(this.level(), this.blockPosition()));
    }

    @Override
    public int getMaxHeadYRot() {
        return MAX_HEAD_Y_ROT;
    }

    @Override
    public int getHeadRotSpeed() {
        return HEAD_ROT_SPEED;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this) {
            @Override
            public boolean canUse() {
                return !AbstractHurricane.this.jumpActive && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !AbstractHurricane.this.jumpActive && super.canContinueToUse();
            }
        });
        this.divineStormGoal = new DivineStormGoal();
        this.goalSelector.addGoal(1, this.divineStormGoal);
        this.goalSelector.addGoal(2, new ZoomPunchGoal());
        this.smashJumpGoal = new SmashJumpGoal();
        this.goalSelector.addGoal(3, this.smashJumpGoal);
        this.keepDistanceGoal = new KeepDistanceGoal();
        this.goalSelector.addGoal(4, this.keepDistanceGoal);
        this.goalSelector.addGoal(7, new Summoned.WanderGoal<>(this, 0.6D, 0.0F));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public void targetRetaliateGoal() {
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                LivingEntity hurt = this.mob.getLastHurtByMob();
                if (this.mob instanceof IOwned self && hurt instanceof IOwned other) {
                    if (MobUtil.ownerStack(self, other) || self.isAllyWith(hurt)) {
                        return false;
                    }
                    if (self.getOwnerId() != null && self.getOwnerId().equals(other.getOwnerId())) {
                        return false;
                    }
                }
                return super.canUse();
            }

            @Override
            public void start() {
                super.start();
                this.unseenMemoryTicks = 2400;
            }
        });
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.63D)
                .add(Attributes.MAX_HEALTH, AttributesConfig.HurricaneHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.HurricaneArmor.get())
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.HurricanePunchDamage.get())
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }

    public static AttributeSupplier.Builder setServantAttributes() {
        return setCustomAttributes().add(Attributes.FOLLOW_RANGE, 16.0D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.HurricaneHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.HurricaneArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.HurricanePunchDamage.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ANIM_STATE, ANIM_NONE);
        this.entityData.define(OMINOUS_BUFFED, false);
        this.entityData.define(PUNCH_AIM_YAW, 0.0F);
        this.entityData.define(PUNCH_AIM_PITCH, 0.0F);
        this.entityData.define(JUMP_ACTIVE, false);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
        if (ANIM_STATE.equals(accessor) && this.level().isClientSide) {
            switch (this.entityData.get(ANIM_STATE)) {
                case ANIM_IDLE -> this.startAnimation(this.idleAnimationState);
                case ANIM_PUNCH -> this.startAnimation(this.punchAnimationState);
                case ANIM_CYCLONE -> this.startAnimation(this.cycloneAnimationState);
                case ANIM_STOMP -> this.startAnimation(this.stompAnimationState);
                case ANIM_DEATH -> this.startAnimation(this.deathAnimationState);
                case ANIM_WINDUP -> this.startAnimation(this.windupAnimationState);
                case ANIM_RECOVER -> this.startAnimation(this.recoverAnimationState);
                default -> this.startAnimation(null);
            }
        }
        if (JUMP_ACTIVE.equals(accessor)) {
            this.jumpActive = this.entityData.get(JUMP_ACTIVE);
        }
        super.onSyncedDataUpdated(accessor);
    }

    private void startAnimation(@Nullable AnimationState state) {
        for (AnimationState other : List.of(this.idleAnimationState, this.punchAnimationState, this.cycloneAnimationState, this.stompAnimationState, this.deathAnimationState, this.windupAnimationState, this.recoverAnimationState)) {
            if (other != state) {
                other.stop();
            }
        }
        if (state != null) {
            state.startIfStopped(this.tickCount);
        }
    }

    public void setAnimationState(int id) {
        this.entityData.set(ANIM_STATE, id);
    }

    public int getAnimationState() {
        return this.entityData.get(ANIM_STATE);
    }

    private void setJumpActive(boolean active) {
        this.jumpActive = active;
        this.entityData.set(JUMP_ACTIVE, active);
    }

    public boolean isJumpActive() {
        return this.jumpActive;
    }

    private boolean isIdleVisual() {
        int state = this.getAnimationState();
        return state == ANIM_NONE || state == ANIM_IDLE;
    }

    private boolean isAnimBusy() {
        return this.punchAnimationState.isStarted() || this.cycloneAnimationState.isStarted()
                || this.stompAnimationState.isStarted() || this.deathAnimationState.isStarted()
                || this.windupAnimationState.isStarted() || this.recoverAnimationState.isStarted();
    }

    private boolean isJumpReadyVisual() {
        int state = this.getAnimationState();
        return state == ANIM_NONE || state == ANIM_IDLE || state == ANIM_RECOVER;
    }

    private boolean isLandRecovering() {
        return this.recoverEnd > 0 || this.getAnimationState() == ANIM_RECOVER;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.isLandRecovering() && !this.jumpActive && !this.isInWater()) {
            this.getNavigation().stop();
            this.getMoveControl().setWantedPosition(this.getX(), this.getY(), this.getZ(), 0.0D);
            this.setZza(0.0F);
            this.setXxa(0.0F);
        }
    }

    private void startLandRecovery(int ticks) {
        if (this.level().isClientSide) {
            return;
        }
        this.setAnimationState(ANIM_RECOVER);
        this.recoverEnd = this.tickCount + ticks;
    }

    public void setPunchAim(float yaw, float pitch) {
        this.entityData.set(PUNCH_AIM_YAW, yaw);
        this.entityData.set(PUNCH_AIM_PITCH, pitch);
    }

    public float getPunchAimYaw() {
        return this.entityData.get(PUNCH_AIM_YAW);
    }

    public float getPunchAimPitch() {
        return this.entityData.get(PUNCH_AIM_PITCH);
    }

    public float getPunchAimYaw(float partialTicks) {
        return this.punchAimTracking ? Mth.rotLerp(partialTicks, this.punchAimYawO, this.punchAimYaw) : this.getPunchAimYaw();
    }

    public float getPunchAimPitch(float partialTicks) {
        return this.punchAimTracking ? Mth.lerp(partialTicks, this.punchAimPitchO, this.punchAimPitch) : this.getPunchAimPitch();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PunchCool", this.punchCooldown);
        tag.putInt("StormCool", this.stormCooldown);
        tag.putInt("JumpCool", this.jumpCooldown);
        tag.putBoolean("OminousBuffed", this.entityData.get(OMINOUS_BUFFED));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.punchCooldown = tag.getInt("PunchCool");
        this.stormCooldown = tag.getInt("StormCool");
        this.jumpCooldown = tag.getInt("JumpCool");
        this.entityData.set(OMINOUS_BUFFED, tag.getBoolean("OminousBuffed"));
    }

    public boolean isOminousBuffed() {
        return this.entityData.get(OMINOUS_BUFFED);
    }

    public void setOminousBuffed(boolean buffed) {
        this.entityData.set(OMINOUS_BUFFED, buffed);
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (target == null) {
            this.jumpPointArrived = false;
            LivingEntity current = this.getTarget();
            if (current != null) {
                this.clearApproachState();
            }
        } else if (target != this.getTarget()) {
            this.walkBlocked = false;
            this.jumpPointArrived = false;
            this.walkGrace = 25;
            this.clearApproachState();
        }
        super.setTarget(target);
    }

    private void clearJumpPoint() {
        this.jumpPointArrived = false;
        this.walkBlocked = false;
    }

    private void clearApproachState() {
        this.approachAnchor = null;
        this.approachAnchorTarget = BlockPos.ZERO;
        this.approachTrackTargetId = -1;
        this.approachTrackTargetBlock = BlockPos.ZERO;
        this.approachTrackTargetX = 0.0D;
        this.approachTrackTargetY = 0.0D;
        this.approachTrackTargetZ = 0.0D;
        this.approachTrackTargetPosValid = false;
        this.approachClimbFailures.clear();
        if (this.smashJumpGoal != null) {
            this.smashJumpGoal.failedApproaches.clear();
            this.smashJumpGoal.approachAttempts = 0;
        }
    }

    private boolean isTargetUnreachable(@Nullable LivingEntity target) {
        if (target == null || !target.isAlive() || target.isSpectator()) {
            this.targetUnreachable = false;
            this.unreachableTargetId = -1;
            this.unreachableProbeTick = 0;
            this.nearbyRouteTargetId = -1;
            return false;
        }
        boolean above = target.getY() - this.getY() > 2.0D;
        int targetId = target.getId();
        int now = this.tickCount;
        BlockPos targetBlock = target.blockPosition();
        BlockPos mobBlock = this.blockPosition();
        boolean sameTarget = this.unreachableTargetId == targetId
                && Math.abs(target.getY() - this.unreachableTargetY) <= 2.0D;
        boolean sameSpot = sameTarget && targetBlock.equals(this.unreachableTargetBlock)
                && mobBlock.equals(this.unreachableMobBlock);
        if (sameTarget) {
            if (now < this.unreachableProbeTick) {
                return this.targetUnreachable;
            }
            if (sameSpot && now < this.unreachableCheckTick) {
                return this.targetUnreachable;
            }
        }
        double dx = target.getX() - this.getX();
        double dz = target.getZ() - this.getZ();
        boolean far = dx * dx + dz * dz > UNREACHABLE_PROBE_RANGE * UNREACHABLE_PROBE_RANGE;
        if (!above && far) {
            this.targetUnreachable = false;
            this.unreachableTargetId = -1;
            this.unreachableProbeTick = 0;
            this.nearbyRouteTargetId = -1;
            return false;
        }
        this.unreachableProbeTick = now + UNREACHABLE_RECHECK_TICKS;
        if (!above) {
            Path walkPath = this.getNavigation().createPath(target.getX(), target.getY(), target.getZ(), 1);
            if (walkPath != null && walkPath.canReach()) {
                this.unreachableTargetId = targetId;
                this.unreachableTargetY = target.getY();
                this.unreachableTargetBlock = targetBlock;
                this.unreachableMobBlock = mobBlock;
                this.targetUnreachable = false;
                this.unreachableCheckTick = now + REACHABLE_TTL_TICKS;
                return false;
            }
        }
        Vec3 aim = JumpPursuitPlanner.lead(target, 32.0D, 45.0D);
        JumpPursuitPlanner.Route route = JumpPursuitPlanner.planRoute(
                this, SmashJumpGoal.JUMP_PROFILE, aim, true, 4);
        if (route.hops().isEmpty()) {
            route = JumpPursuitPlanner.planRoute(
                    this, SmashJumpGoal.SCRAMBLE_PROFILE, aim, true, 4);
        }
        boolean unreachable = route.hops().isEmpty() && !this.hasNearbyRoute(target, aim);
        this.unreachableTargetId = targetId;
        this.unreachableTargetY = target.getY();
        this.unreachableTargetBlock = targetBlock;
        this.unreachableMobBlock = mobBlock;
        this.targetUnreachable = unreachable;
        this.unreachableCheckTick = now + (unreachable ? UNREACHABLE_TTL_TICKS : REACHABLE_TTL_TICKS);
        return unreachable;
    }

    private List<Vec3> collectApproachPoints(Vec3 pos, double feetY, int radius) {
        int originX = Mth.floor(pos.x);
        int originZ = Mth.floor(pos.z);
        int side = radius * 2 + 1;
        boolean[] seen = new boolean[side * side];
        int[] queueX = new int[side * side];
        int[] queueZ = new int[side * side];
        int head = 0;
        int tail = 0;
        queueX[tail] = originX;
        queueZ[tail] = originZ;
        ++tail;
        seen[radius * side + radius] = true;
        List<Vec3> points = new ArrayList<>();
        while (head < tail) {
            int cellX = queueX[head];
            int cellZ = queueZ[head];
            ++head;
            for (int i = 0; i < 4; i++) {
                int cx = cellX + APPROACH_STEP_X[i];
                int cz = cellZ + APPROACH_STEP_Z[i];
                int offX = cx - originX;
                int offZ = cz - originZ;
                if (Math.abs(offX) > radius || Math.abs(offZ) > radius) {
                    continue;
                }
                int seenIndex = (offX + radius) * side + (offZ + radius);
                if (seen[seenIndex]) {
                    continue;
                }
                seen[seenIndex] = true;
                double support = this.approachSupport(cx, cz, feetY);
                if (Double.isNaN(support)) {
                    continue;
                }
                Vec3 point = this.approachFreePoint(cx, cz, support);
                if (point == null) {
                    continue;
                }
                queueX[tail] = cx;
                queueZ[tail] = cz;
                ++tail;
                points.add(point);
            }
        }
        return points;
    }

    private boolean hasNearbyRoute(LivingEntity target, Vec3 aim) {
        int now = this.tickCount;
        BlockPos targetBlock = target.blockPosition();
        BlockPos mobBlock = this.blockPosition();
        BlockPos cell = new BlockPos(mobBlock.getX() >> 2, mobBlock.getY() >> 2, mobBlock.getZ() >> 2);
        BlockPos aimBlock = BlockPos.containing(aim);
        if (this.nearbyRouteTargetId == target.getId()
                && this.nearbyRouteTargetBlock.equals(targetBlock)
                && this.nearbyRouteCell.equals(cell)
                && this.nearbyRouteAimBlock.equals(aimBlock)
                && now < this.nearbyRouteExpireTick) {
            return this.nearbyRouteResult;
        }
        Vec3 pos = this.position();
        List<Vec3> origins = new ArrayList<>();
        for (Vec3 point : this.collectApproachPoints(pos, this.getY(), 16)) {
            double moved = Math.sqrt((point.x - pos.x) * (point.x - pos.x)
                    + (point.z - pos.z) * (point.z - pos.z));
            if (moved < 1.5D || !JumpPursuitPlanner.launchSpaceClear(this, BlockPos.containing(point))) {
                continue;
            }
            origins.add(point);
        }
        boolean result = false;
        if (!origins.isEmpty()) {
            double tx = target.getX();
            double tz = target.getZ();
            origins.sort((a, b) -> {
                double da = (tx - a.x) * (tx - a.x) + (tz - a.z) * (tz - a.z);
                double db = (tx - b.x) * (tx - b.x) + (tz - b.z) * (tz - b.z);
                return Double.compare(da, db);
            });
            int limit = Math.min(2, origins.size());
            for (int i = 0; i < limit && !result; i++) {
                result = !JumpPursuitPlanner.planRoute(
                        this, SmashJumpGoal.JUMP_PROFILE, origins.get(i), aim, true, 4, false).hops().isEmpty();
            }
            for (int i = 0; i < limit && !result; i++) {
                result = !JumpPursuitPlanner.planRoute(
                        this, SmashJumpGoal.SCRAMBLE_PROFILE, origins.get(i), aim, true, 4, false).hops().isEmpty();
            }
        }
        this.nearbyRouteTargetId = target.getId();
        this.nearbyRouteTargetBlock = targetBlock;
        this.nearbyRouteCell = cell;
        this.nearbyRouteAimBlock = aimBlock;
        this.nearbyRouteExpireTick = now + NEARBY_ROUTE_CACHE_TICKS;
        this.nearbyRouteResult = result;
        return result;
    }

    @Override
    public int xpReward() {
        return this.isOminousBuffed() ? 40 : 20;
    }

    public float getPunchDamage() {
        return (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    public float getSmashDamage() {
        return AttributesConfig.HurricaneSmashDamage.get().floatValue();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isDeadOrDying()) {
            this.setYRot(this.deathRotation);
            this.setYBodyRot(this.deathRotation);
        }
        if (this.level().isClientSide) {
            this.wobbleStrengthO = this.wobbleStrength;
            float wobbleTarget = this.isAnimBusy() ? 0.25F : 1.0F;
            this.wobbleStrength += (wobbleTarget - this.wobbleStrength) * 0.35F;
            if (this.getAnimationState() == ANIM_PUNCH) {
                if (!this.punchAimTracking) {
                    this.punchAimTracking = true;
                    this.punchAimYaw = this.punchAimYawO = this.getPunchAimYaw();
                    this.punchAimPitch = this.punchAimPitchO = this.getPunchAimPitch();
                } else {
                    this.punchAimYawO = this.punchAimYaw;
                    this.punchAimPitchO = this.punchAimPitch;
                    this.punchAimYaw = this.getPunchAimYaw();
                    this.punchAimPitch = this.getPunchAimPitch();
                }
            } else {
                this.punchAimTracking = false;
            }
            if (this.landSquashTicks > 0) {
                --this.landSquashTicks;
            }
            boolean airborne = this.jumpActive && !this.onGround();
            if (airborne) {
                this.clientAirborne = true;
            } else if (this.clientAirborne && this.onGround()) {
                this.landSquashTicks = 4;
                this.clientAirborne = false;
            }
        }
        if (this.level().isClientSide && this.isAlive()) {
            if (this.jumpActive && !this.onGround()) {
                this.emitJumpTrailParticles();
            } else {
                this.resetJumpTrail();
                this.emitGroundParticles(IDLE_PARTICLES_AMOUNT);
            }
            if (--this.soundTick <= 0) {
                this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), ModSounds.BREEZE_WHIRL.get(), this.getSoundSource(), this.getSoundVolume() * 0.8F, this.getVoicePitch(), false);
                this.soundTick = Mth.randomBetweenInclusive(this.random, WHIRL_SOUND_FREQUENCY_MIN, WHIRL_SOUND_FREQUENCY_MAX);
            }
            if (this.random.nextInt(4) == 0) {
                this.level().addParticle(ParticleTypes.CLOUD, this.getRandomX(0.6D), this.getY() + this.random.nextDouble() * 0.6D, this.getRandomZ(0.6D), 0.0D, 0.02D, 0.0D);
            }
            if (this.isOminousBuffed()) {
                this.emitOminousParticles();
            }
        }
        if (!this.level().isClientSide && this.isAlive() && this.getAnimationState() == ANIM_NONE) {
            this.setAnimationState(ANIM_IDLE);
        }
    }

    public void emitOminousParticles() {
        int amount = this.random.nextInt(1, 2);
        for (int i = 0; i < amount; i++) {
            double angle = this.random.nextDouble() * Math.PI * 2.0D;
            double radius = 0.4D + this.random.nextDouble() * 0.4D;
            double x = this.getX() + Math.cos(angle) * radius;
            double y = this.getY() + this.random.nextDouble() * this.getBbHeight();
            double z = this.getZ() + Math.sin(angle) * radius;
            double speed = 0.04D + this.random.nextDouble() * 0.04D;
            this.level().addParticle(ModParticleTypes.TRIAL_OMEN.get(), x, y, z,
                    -Math.sin(angle) * speed, 0.02D + this.random.nextDouble() * 0.03D, Math.cos(angle) * speed);
        }
    }

    @Override
    public void baseTick() {
        this.goetyominous$inBlockState = null;
        super.baseTick();
    }

    public BlockState getInBlockState() {
        if (this.goetyominous$inBlockState == null) {
            this.goetyominous$inBlockState = this.level().getBlockState(this.blockPosition());
        }
        return this.goetyominous$inBlockState;
    }

    public void emitGroundParticles(int amount) {
        if (!this.isPassenger()) {
            Vec3 center = this.getBoundingBox().getCenter();
            Vec3 pos = new Vec3(center.x, this.position().y, center.z);
            BlockState blockstate = !this.getInBlockState().isAir() ? this.getInBlockState() : this.getBlockStateOn();
            if (blockstate.getRenderShape() != RenderShape.INVISIBLE) {
                for (int i = 0; i < amount; i++) {
                    this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockstate), pos.x, pos.y, pos.z, 0.0D, 0.0D, 0.0D);
                }
            }
        }
    }

    public void emitJumpTrailParticles() {
        if (++this.jumpTrailTicks > JUMP_TRAIL_DURATION_TICKS) {
            return;
        }
        BlockState blockstate = !this.getInBlockState().isAir() ? this.getInBlockState() : this.getBlockStateOn();
        Vec3 pos = this.position().add(this.getDeltaMovement()).add(0.0D, 0.1D, 0.0D);
        for (int i = 0; i < JUMP_TRAIL_PARTICLES_AMOUNT; i++) {
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockstate), pos.x, pos.y, pos.z, 0.0D, 0.0D, 0.0D);
        }
    }

    public void resetJumpTrail() {
        this.jumpTrailTicks = 0;
    }

    private void clearRetreat() {
        this.retreatFrom = null;
        this.retreatSourceUuid = null;
        this.retreatTargetId = -1;
        this.retreatExpireTick = 0;
    }

    private void updateRetreatState() {
        boolean teleported = this.retreatLastPosValid
                && this.distanceToSqr(this.retreatLastX, this.retreatLastY, this.retreatLastZ) > 64.0D;
        this.retreatLastPosValid = true;
        this.retreatLastX = this.getX();
        this.retreatLastY = this.getY();
        this.retreatLastZ = this.getZ();
        if (teleported) {
            this.clearApproachState();
        }
        LivingEntity trackedTarget = this.getTarget();
        if (trackedTarget != null) {
            double tx = trackedTarget.getX();
            double ty = trackedTarget.getY();
            double tz = trackedTarget.getZ();
            double tdx = tx - this.approachTrackTargetX;
            double tdy = ty - this.approachTrackTargetY;
            double tdz = tz - this.approachTrackTargetZ;
            boolean targetTeleported = this.approachTrackTargetId == trackedTarget.getId()
                    && this.approachTrackTargetPosValid
                    && tdx * tdx + tdy * tdy + tdz * tdz > 64.0D;
            if (this.approachTrackTargetId != trackedTarget.getId() || targetTeleported) {
                this.clearApproachState();
            }
            this.approachTrackTargetId = trackedTarget.getId();
            this.approachTrackTargetX = tx;
            this.approachTrackTargetY = ty;
            this.approachTrackTargetZ = tz;
            this.approachTrackTargetPosValid = true;
            BlockPos trackedBlock = trackedTarget.blockPosition();
            if (!this.approachTrackTargetBlock.closerThan(trackedBlock, 8.0D)) {
                this.approachAnchor = null;
                this.approachAnchorTarget = BlockPos.ZERO;
                this.approachTrackTargetBlock = trackedBlock;
            }
        } else if (this.approachTrackTargetId != -1) {
            this.clearApproachState();
        }
        if (this.retreatFrom == null) {
            return;
        }
        if (teleported || this.tickCount >= this.retreatExpireTick) {
            this.clearRetreat();
            return;
        }
        LivingEntity currentTarget = this.getTarget();
        if (currentTarget == null || currentTarget.getId() != this.retreatTargetId) {
            this.clearRetreat();
            return;
        }
        if (this.level() instanceof ServerLevel serverLevel) {
            Entity source = this.retreatSourceUuid == null ? null : serverLevel.getEntity(this.retreatSourceUuid);
            if (source == null || !source.isAlive()) {
                this.clearRetreat();
            }
        }
    }

    @Override
    public void aiStep() {
        if (!this.level().isClientSide) {
            this.updateRetreatState();
        }
        super.aiStep();
        if (!this.level().isClientSide) {
            if (this.punchCooldown > 0) {
                --this.punchCooldown;
            }
            if (this.stormCooldown > 0) {
                --this.stormCooldown;
            }
            if (this.jumpCooldown > 0) {
                --this.jumpCooldown;
            }
            if (this.jumpClaim > 0) {
                --this.jumpClaim;
            }
            if (this.windBurstCooldown > 0) {
                --this.windBurstCooldown;
            }
            if (this.walkGrace > 0) {
                --this.walkGrace;
            }
            if (this.walkMovingTicks > 0) {
                --this.walkMovingTicks;
            }
            if (this.windupEnd > 0 && this.tickCount >= this.windupEnd) {
                this.windupEnd = 0;
                if (this.getAnimationState() == ANIM_WINDUP) {
                    this.setAnimationState(ANIM_NONE);
                }
            }
            if (this.recoverEnd > 0 && this.tickCount >= this.recoverEnd) {
                this.recoverEnd = 0;
                if (this.getAnimationState() == ANIM_RECOVER) {
                    this.setAnimationState(ANIM_NONE);
                }
            }
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return super.isInvulnerableTo(source)
                || source.getEntity() instanceof BreezeEntity
                || source.getEntity() instanceof BreezeServant
                || source.getEntity() instanceof AbstractHurricane
                || source.getDirectEntity() instanceof AbstractArrow
                || source.is(AbstractWindCharge.WIND_CHARGE_DAMAGE_TYPE)
                || source.is(DamageTypeTags.IS_FALL);
    }

    @Override
    public ProjectileDeflection deflection(Projectile projectile) {
        if (!(projectile instanceof AbstractWindCharge)) {
            return this.getType().is(com.qiuyue.goetyominous.common.init.ModTags.DEFLECTS_PROJECTILES) ? PROJECTILE_DEFLECTION : ProjectileDeflection.NONE;
        }
        return ProjectileDeflection.NONE;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !this.level().isClientSide && this.isAlive() && amount > 0.0F) {
            this.windBurst(amount);
            if (this.getTarget() != null && this.isIdleVisual() && !this.jumpActive
                    && source.getEntity() != null && source.getEntity() != this
                    && this.getTarget().getY() - this.getY() <= 2.0D) {
                Entity attacker = source.getEntity();
                this.retreatFrom = attacker.position();
                this.retreatSourceUuid = attacker.getUUID();
                this.retreatTargetId = this.getTarget().getId();
                this.retreatExpireTick = this.tickCount + RETREAT_VALID_TICKS;
                this.retreatLastX = this.getX();
                this.retreatLastY = this.getY();
                this.retreatLastZ = this.getZ();
                this.retreatLastPosValid = true;
            }
        }
        return hurt;
    }

    private void windBurst(float amount) {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        double strength = Mth.clamp(0.4D + amount * 0.08D, 0.4D, 2.5D);
        double radius = Mth.clamp(2.5D + amount * 0.1D, 2.5D, 6.0D);
        for (Entity entity : this.level().getEntities(this, this.getBoundingBox().inflate(radius))) {
            if (entity instanceof LivingEntity living && living.isAlive() && !living.isSpectator() && !(entity instanceof AbstractHurricane)
                    && !MobUtil.areAllies(this, living) && !entity.getType().is(ModTags.EntityTypes.UNBLOWABLE_ENTITIES)
                    && this.distanceTo(entity) <= radius) {
                MobUtil.knockBack(entity, this, strength, 0.15D * strength, strength);
            }
        }
        if (this.windBurstCooldown > 0) {
            return;
        }
        this.windBurstCooldown = WIND_BURST_VISUAL_COOLDOWN;
        double y = this.getY(0.5D);
        for (int i = 0; i < WIND_BURST_PARTICLES_AMOUNT; i++) {
            float angle = this.random.nextFloat() * (float) Math.PI * 2.0F;
            double velocity = 0.3D + this.random.nextDouble() * 0.3D * strength;
            int width = this.random.nextIntBetweenInclusive(1, 4);
            float height = this.random.nextFloat() * 0.5F;
            serverLevel.sendParticles(new WindBlowParticleOption(ColorUtil.WHITE, width, height),
                    this.getX() + Mth.cos(angle) * 0.8D, y + this.random.nextGaussian() * 0.6D, this.getZ() + Mth.sin(angle) * 0.8D,
                    0, Mth.cos(angle) * velocity, 0.02D, Mth.sin(angle) * velocity, 1.0D);
        }
        serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_SMALL.get(), this.getX(), y, this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.BREEZE_WIND_CHARGE_BURST.get(), this.getSoundSource(), 0.8F, 0.7F);
    }

    @Override
    protected float getSoundVolume() {
        return VOICE_VOLUME;
    }

    @Override
    public float getVoicePitch() {
        return (this.random.nextFloat() - this.random.nextFloat()) * 0.1F + VOICE_PITCH;
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.onGround() ? ModSounds.BREEZE_IDLE_GROUND.get() : ModSounds.BREEZE_IDLE_AIR.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
    }

    @Nullable
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.BREEZE_HURT.get();
    }

    @Nullable
    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.BREEZE_DEATH.get();
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.EVENTS;
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        if (fallDistance > FALL_DISTANCE_SOUND_TRIGGER_THRESHOLD) {
            this.playVoice(ModSounds.BREEZE_LAND.get(), 1.5F);
        }
        return super.causeFallDamage(fallDistance, multiplier, source);
    }

    private void playVoice(SoundEvent sound, float volumeScale) {
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), sound, this.getSoundSource(), this.getSoundVolume() * volumeScale, this.getVoicePitch());
    }

    @Override
    public void die(DamageSource cause) {
        this.deathRotation = this.getYRot();
        this.setAnimationState(ANIM_DEATH);
        this.jumpClaim = 0;
        this.windupEnd = 0;
        this.recoverEnd = 0;
        if (this.divineStormGoal != null) {
            this.divineStormGoal.discardHeldCyclone();
        }
        if (this.smashJumpGoal != null) {
            this.smashJumpGoal.cancelOnDeath();
        }
        this.haltMovement();
        super.die(cause);
    }

    private void haltMovement() {
        this.setDiscardFriction(false);
        this.setJumpActive(false);
        this.getNavigation().stop();
        this.setDeltaMovement(0.0D, Math.min(this.getDeltaMovement().y, 0.0D), 0.0D);
        this.hasImpulse = true;
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        this.haltMovement();
        if (this.deathTime >= DEATH_DURATION && !this.level().isClientSide && !this.isRemoved()) {
            if (this.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY(0.5D), this.getZ(), 40, 0.8D, 1.2D, 0.8D, 0.05D);
                serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_LARGE.get(), this.getX(), this.getY(), this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
            }
            this.remove(Entity.RemovalReason.KILLED);
        }
        this.setYRot(this.deathRotation);
        this.setYBodyRot(this.deathRotation);
    }

    public float getDeathFade(float partialTicks) {
        if (this.deathTime <= 0) {
            return 1.0F;
        }
        return Mth.clamp(1.0F - ((float) this.deathTime + partialTicks) / (float) DEATH_DURATION, 0.0F, 1.0F);
    }

    public boolean hasLineOfSight(Vec3 pos) {
        return this.hasLineOfSight(this.getEyePosition(), pos);
    }

    private boolean hasLineOfSight(Vec3 from, Vec3 to) {
        return JumpPursuitPlanner.hasSight(this, from, to);
    }

    private boolean hasLineOfSightToTarget(LivingEntity target) {
        return this.hasLineOfSight(target.position()) || this.hasLineOfSight(target.getEyePosition());
    }

    private boolean canSmash(LivingEntity entity) {
        if (entity == this || !entity.isAlive() || entity.isSpectator() || entity instanceof AbstractHurricane) {
            return false;
        }
        if (MobUtil.areAllies(this, entity)) {
            return false;
        }
        if (!this.isHostile() && !(entity instanceof Enemy) && entity != this.getTarget()) {
            return false;
        }
        return !(entity instanceof Enemy) || entity == this.getTarget();
    }

    private boolean isDescendingTarget(@Nullable LivingEntity target) {
        return target != null
                && (target.onGround() || target.getY() - this.getY() < -ARENA_DEEP_DROP)
                && target.getY() - this.getY() < -3.0D;
    }

    private void smash() {
        if (this.isDeadOrDying()) {
            return;
        }
        this.level().levelEvent(2013, this.getOnPos(), 750);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSounds.MACE_SMASH_GROUND_HEAVY.get(), this.getSoundSource(), 1.6F, 0.8F);
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ModParticleTypes.GUST_EMITTER_LARGE.get(), this.getX(), this.getY(), this.getZ(), 1, 0.0D, 0.0D, 0.0D, 0.0D);
        }
        float damage = this.getSmashDamage();
        for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(SMASH_RADIUS), this::canSmash)) {
            double distance = entity.distanceTo(this);
            if (distance > SMASH_RADIUS) {
                continue;
            }
            entity.hurt(this.damageSources().mobAttack(this), damage);
            Vec3 away = new Vec3(entity.getX() - this.getX(), 0.0D, entity.getZ() - this.getZ());
            if (away.lengthSqr() < 1.0E-4D) {
                away = new Vec3(0.0D, 0.0D, 1.0D);
            }
            double power = (SMASH_RADIUS - distance) * SMASH_KNOCKBACK_POWER;
            Vec3 push = away.normalize().scale(power);
            MobUtil.push(entity, push.x, SMASH_KNOCKBACK_POWER, push.z);
        }
    }

    @Nullable
    private Vec3 approachPoint(LivingEntity target, @Nullable List<BlockPos> failed) {
        Vec3 pos = this.position();
        double feetY = this.getY();
        Vec3 flat = new Vec3(target.getX() - pos.x, 0.0D, target.getZ() - pos.z);
        if (flat.lengthSqr() < 1.0E-4D) {
            return null;
        }
        double current = flat.length();
        if (this.approachAnchor != null) {
            Vec3 anchor = this.approachAnchor;
            double moved = Math.sqrt((anchor.x - pos.x) * (anchor.x - pos.x)
                    + (anchor.z - pos.z) * (anchor.z - pos.z));
            if (this.approachAnchorTarget.equals(target.blockPosition())
                    && (failed == null || !this.isExcludedApproach(anchor, failed))
                    && JumpPursuitPlanner.launchClear(this, anchor)) {
                if (moved >= 1.5D) {
                    return anchor;
                }
                if (failed == null) {
                    this.approachAnchor = null;
                    return null;
                }
            }
            this.approachAnchor = null;
        }
        List<Vec3> climbCandidates = new ArrayList<>();
        Vec3 best = null;
        double bestScore = current - 0.5D;
        Vec3 fallback = null;
        double fallbackScore = Double.MAX_VALUE;
        Vec3 bestSight = null;
        double bestSightScore = Double.MAX_VALUE;
        Vec3 bestHead = null;
        double bestHeadScore = Double.MAX_VALUE;
        Vec3 eyeTarget = target.getEyePosition();
        for (Vec3 point : this.collectApproachPoints(pos, feetY, 16)) {
            if (failed != null && this.isExcludedApproach(point, failed)) {
                continue;
            }
            double moved = Math.sqrt((point.x - pos.x) * (point.x - pos.x) + (point.z - pos.z) * (point.z - pos.z));
            if (moved < 1.5D && failed != null) {
                continue;
            }
            if (!JumpPursuitPlanner.launchSpaceClear(this, BlockPos.containing(point))) {
                continue;
            }
            if (moved >= 1.5D && target.getY() - feetY > 2.0D) {
                climbCandidates.add(point);
            }
            double dx = target.getX() - point.x;
            double dz = target.getZ() - point.z;
            double score = Math.sqrt(dx * dx + dz * dz);
            if (bestSight != null) {
                if (score >= bestSightScore) {
                    continue;
                }
                Vec3 eye = new Vec3(point.x, point.y + this.getEyeHeight(), point.z);
                if (JumpPursuitPlanner.clipClear(this, eye, eyeTarget)) {
                    bestSightScore = score;
                    bestSight = point;
                }
                continue;
            }
            Vec3 eye = new Vec3(point.x, point.y + this.getEyeHeight(), point.z);
            boolean sight = JumpPursuitPlanner.clipClear(this, eye, eyeTarget);
            if (sight) {
                bestSightScore = score;
                bestSight = point;
                continue;
            }
            if (this.approachHeadroom(point, target.getY()) && score < bestHeadScore) {
                bestHeadScore = score;
                bestHead = point;
            }
            if (score < bestScore) {
                bestScore = score;
                best = point;
            }
            if (score <= current + 1.5D && score < fallbackScore) {
                fallbackScore = score;
                fallback = point;
            }
        }
        if (!climbCandidates.isEmpty()) {
            double tx = target.getX();
            double tz = target.getZ();
            climbCandidates.sort((a, b) -> {
                double da = (tx - a.x) * (tx - a.x) + (tz - a.z) * (tz - a.z);
                double db = (tx - b.x) * (tx - b.x) + (tz - b.z) * (tz - b.z);
                return Double.compare(da, db);
            });
            int checked = 0;
            int now = this.tickCount;
            long targetY = (long) Mth.floor(target.getY()) * 0x9E3779B97F4A7C15L;
            for (Vec3 candidate : climbCandidates) {
                if (checked >= APPROACH_CLIMB_CHECKS) {
                    break;
                }
                long key = BlockPos.containing(candidate).asLong() ^ targetY;
                Integer expiry = this.approachClimbFailures.get(key);
                if (expiry != null && expiry > now) {
                    continue;
                }
                ++checked;
                if (this.climbFeasible(candidate, target)) {
                    this.approachAnchor = candidate;
                    this.approachAnchorTarget = target.blockPosition();
                    return candidate;
                }
                if (this.approachClimbFailures.size() >= 64) {
                    this.approachClimbFailures.entrySet().removeIf(entry -> entry.getValue() <= now);
                }
                this.approachClimbFailures.put(key, now + 200);
            }
        }
        if (bestSight != null) {
            return bestSight;
        }
        if (bestHead != null) {
            return bestHead;
        }
        return best != null ? best : fallback;
    }

    private boolean climbFeasible(Vec3 point, LivingEntity target) {
        Vec3 velocity = target.getDeltaMovement();
        JumpPursuitPlanner.Request request = new JumpPursuitPlanner.Request(
                JumpPursuitPlanner.Mode.CLIMB, JumpPursuitPlanner.lead(target, 32.0D, 45.0D),
                new Vec3(velocity.x, 0.0D, velocity.z),
                0.5D, target.getY() + 3.0D - point.y,
                true, true, 0.0F, 1.0D, 15.0D, 1.0D, 160);
        return JumpPursuitPlanner.climbReachable(this, SmashJumpGoal.JUMP_PROFILE, point, request,
                APPROACH_CLIMB_SOLVE_BUDGET);
    }

    private boolean isExcludedApproach(Vec3 point, List<BlockPos> failed) {
        BlockPos pos = BlockPos.containing(point);
        for (BlockPos excluded : failed) {
            if (excluded.closerThan(pos, 4.0D)) {
                return true;
            }
        }
        return false;
    }

    private boolean approachHeadroom(Vec3 point, double maxY) {
        int x = Mth.floor(point.x);
        int z = Mth.floor(point.z);
        int from = Mth.floor(point.y + this.getBbHeight());
        int to = Mth.floor(maxY + 2.0D);
        for (int y = from; y <= to; y++) {
            BlockPos blockPos = new BlockPos(x, y, z);
            if (!this.level().getBlockState(blockPos).getCollisionShape(this.level(), blockPos).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private double approachSupport(int cx, int cz, double feetY) {
        int from = Mth.floor(feetY + 1.0D);
        int to = Mth.floor(feetY - 1.0D) - 1;
        for (int y = from; y >= to; y--) {
            BlockPos blockPos = new BlockPos(cx, y, cz);
            BlockState state = this.level().getBlockState(blockPos);
            if (state.getCollisionShape(this.level(), blockPos).isEmpty()) {
                continue;
            }
            double top = y + state.getCollisionShape(this.level(), blockPos).max(Direction.Axis.Y);
            double delta = top - feetY;
            if (delta > 0.7D || delta < -1.0D - 1.0E-3D) {
                return Double.NaN;
            }
            BlockPos feet = new BlockPos(cx, Mth.floor(top + 0.01D), cz);
            if (!this.level().getFluidState(feet).isEmpty()
                    && !JumpPursuitPlanner.isShallowWater(this.level(), feet)) {
                return Double.NaN;
            }
            if (this.getType().isBlockDangerous(state)) {
                return Double.NaN;
            }
            return top;
        }
        return Double.NaN;
    }

    @Nullable
    private Vec3 approachFreePoint(int cx, int cz, double top) {
        for (double ox : FREE_OFFSETS) {
            for (double oz : FREE_OFFSETS) {
                Vec3 point = new Vec3(cx + 0.5D + ox, top, cz + 0.5D + oz);
                if (JumpPursuitPlanner.standingFits(this, point)) {
                    return point;
                }
            }
        }
        return null;
    }

    private boolean safeWalkTo(double x, double y, double z, double speed) {
        if (!this.getNavigation().moveTo(x, y, z, speed)) {
            return false;
        }
        Path path = this.getNavigation().getPath();
        if (path == null) {
            return false;
        }
        int from = Math.max(0, path.getNextNodeIndex());
        BlockPos here = this.blockPosition();
        for (int i = from; i < path.getNodeCount(); i++) {
            BlockPos node = path.getNodePos(i);
            if (node.equals(here)) {
                continue;
            }
            if (!this.walkNodeSupported(node)) {
                this.getNavigation().stop();
                return false;
            }
        }
        Vec3 start = this.position();
        for (int j = path.getNodeCount() - 1; j > from; j--) {
            BlockPos node = path.getNodePos(j);
            if (node.equals(here)) {
                continue;
            }
            if (this.straightWalkable(start, node)) {
                path.setNextNodeIndex(j);
                break;
            }
        }
        return true;
    }

    private boolean straightWalkable(Vec3 start, BlockPos node) {
        double ey = node.getY();
        if (Math.abs(ey - start.y) > 0.6D) {
            return false;
        }
        double ex = node.getX() + 0.5D;
        double ez = node.getZ() + 0.5D;
        double dx = ex - start.x;
        double dz = ez - start.z;
        double dist = Math.sqrt(dx * dx + dz * dz);
        if (dist > 16.0D) {
            return false;
        }
        int steps = Math.max(1, Mth.ceil(dist / 0.45D));
        for (int i = 1; i <= steps; i++) {
            double t = i / (double) steps;
            Vec3 feet = new Vec3(start.x + dx * t, ey, start.z + dz * t);
            if (!JumpPursuitPlanner.standingFits(this, feet)) {
                return false;
            }
            BlockPos cell = BlockPos.containing(feet.x, ey, feet.z);
            BlockPos below = cell.below();
            if (this.level().getBlockState(below).getCollisionShape(this.level(), below).isEmpty()) {
                return false;
            }
            FluidState fluid = this.level().getFluidState(cell);
            if (!fluid.isEmpty() && !JumpPursuitPlanner.isShallowWater(this.level(), cell)) {
                return false;
            }
            if (JumpPursuitPlanner.unsafeFoot(this, this.level(), cell)) {
                return false;
            }
        }
        return true;
    }

    private boolean walkNodeSupported(BlockPos node) {
        for (int y = node.getY() - 1; y >= node.getY() - 2; y--) {
            BlockPos support = new BlockPos(node.getX(), y, node.getZ());
            if (!this.level().getBlockState(support).getCollisionShape(this.level(), support).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    class ZoomPunchGoal extends Goal {
        private static final int AIM_TICKS = 13;
        private static final int LAUNCH_TICK = 15;
        private static final int DURATION = 25;
        private static final double MIN_RANGE_SQR = 3.0D * 3.0D;
        private static final double MAX_RANGE_SQR = 14.0D * 14.0D;
        private static final double ARM_LINE_LIFT = 3.0D / 16.0D;
        private static final double BODY_TOP_OFFSET = 1.0D / 16.0D;
        private static final double BODY_TOP_PIVOT_HEIGHT = 1.501D + 17.0D / 16.0D;
        private static final double BODY_TWIST_DEGREES = 35.0D;
        private static final double LAUNCH_THRUST = 19.0D / 16.0D;
        private static final double PUNCH_REACH = 23.0D / 16.0D;
        private static final double PUNCH_SPAWN_ADVANCE = (19.0D + 23.0D) / 16.0D;
        private static final float TURN_SPEED = 15.0F;
        private int timer;
        private boolean launched;
        @Nullable
        private Vec3 aim;

        ZoomPunchGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null || !target.isAlive() || AbstractHurricane.this.jumpActive
                    || AbstractHurricane.this.jumpClaim > 0
                    || AbstractHurricane.this.punchCooldown > 0 || !AbstractHurricane.this.onGroundOrShallowWater()
                    || !AbstractHurricane.this.isIdleVisual()) {
                return false;
            }
            double distance = AbstractHurricane.this.distanceToSqr(target);
            return distance > MIN_RANGE_SQR && distance < MAX_RANGE_SQR
                    && AbstractHurricane.this.hasLineOfSightToTarget(target);
        }

        @Override
        public boolean canContinueToUse() {
            return !AbstractHurricane.this.isDeadOrDying() && this.timer < DURATION;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            this.timer = 0;
            this.launched = false;
            this.aim = null;
            AbstractHurricane.this.getNavigation().stop();
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target != null) {
                this.aim = this.predict(target);
                this.syncAim();
                this.faceAim();
            }
            AbstractHurricane.this.setAnimationState(ANIM_PUNCH);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_INHALE.get(), 1.0F);
        }

        @Override
        public void tick() {
            if (AbstractHurricane.this.isDeadOrDying()) {
                return;
            }
            ++this.timer;
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null) {
                return;
            }
            if (this.timer <= AIM_TICKS) {
                this.aim = this.predict(target);
            }
            if (this.timer <= LAUNCH_TICK) {
                this.syncAim();
            }
            if (this.timer <= AIM_TICKS) {
                this.faceAim();
            }
            if (this.timer == LAUNCH_TICK && this.aim != null && target.isAlive()) {
                this.launch();
            }
        }

        private void faceAim() {
            AbstractHurricane hurricane = AbstractHurricane.this;
            float yaw = hurricane.getPunchAimYaw();
            hurricane.setYRot(Mth.approachDegrees(hurricane.getYRot(), yaw, TURN_SPEED));
            hurricane.setXRot(hurricane.getPunchAimPitch());
            hurricane.yBodyRot = Mth.approachDegrees(hurricane.yBodyRot, yaw, TURN_SPEED);
            hurricane.yHeadRot = Mth.approachDegrees(hurricane.yHeadRot, yaw, TURN_SPEED);
        }

        private Vec3 punchBase() {
            AbstractHurricane hurricane = AbstractHurricane.this;
            double angle = Math.toRadians(hurricane.yBodyRot - BODY_TWIST_DEGREES);
            double bob = Mth.sin(hurricane.tickCount * 0.1F) / 16.0D;
            return new Vec3(
                    hurricane.getX() - BODY_TOP_OFFSET * Math.sin(angle),
                    hurricane.getY() + BODY_TOP_PIVOT_HEIGHT - bob,
                    hurricane.getZ() + BODY_TOP_OFFSET * Math.cos(angle));
        }

        private void syncAim() {
            if (this.aim == null) {
                return;
            }
            Vec3 base = this.punchBase();
            double dx = this.aim.x - base.x;
            double dy = this.aim.y - base.y;
            double dz = this.aim.z - base.z;
            double horizontal = Math.sqrt(dx * dx + dz * dz);
            double range = Math.sqrt(horizontal * horizontal + dy * dy);
            if (horizontal < 1.0E-4D || range < 1.0E-4D) {
                return;
            }
            double yawRad = Math.atan2(-dx, dz);
            double pitchRad = Math.asin(Mth.clamp(ARM_LINE_LIFT / range, -1.0D, 1.0D)) - Math.atan2(dy, horizontal);
            AbstractHurricane.this.setPunchAim((float) Math.toDegrees(yawRad), (float) Math.toDegrees(pitchRad));
        }

        private Vec3 predict(LivingEntity target) {
            double distance = target.distanceTo(AbstractHurricane.this);
            int flightTicks = (LAUNCH_TICK - this.timer) + Mth.ceil(Math.max(0.0D, distance - PUNCH_SPAWN_ADVANCE) / HurricanePunch.SPEED);
            Vec3 motion = target.getDeltaMovement();
            if (target.onGround()) {
                motion = new Vec3(motion.x, 0.0D, motion.z);
            }
            return target.position().add(motion.scale(flightTicks)).add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
        }

        private void launch() {
            this.launched = true;
            double yawRad = Math.toRadians(AbstractHurricane.this.getPunchAimYaw());
            double pitchRad = Math.toRadians(AbstractHurricane.this.getPunchAimPitch());
            double sinYaw = Math.sin(yawRad);
            double cosYaw = Math.cos(yawRad);
            double cosPitch = Math.cos(pitchRad);
            double sinPitch = Math.sin(pitchRad);
            Vec3 direction = new Vec3(-sinYaw * cosPitch, -sinPitch, cosYaw * cosPitch);
            Vec3 pivot = this.punchBase().add(
                    -ARM_LINE_LIFT * sinYaw * sinPitch,
                    ARM_LINE_LIFT * cosPitch,
                    ARM_LINE_LIFT * cosYaw * sinPitch);
            Vec3 origin = pivot.add(direction.scale(LAUNCH_THRUST + PUNCH_REACH));
            HurricanePunch punch = new HurricanePunch(AbstractHurricane.this.level(), AbstractHurricane.this, AbstractHurricane.this.getPunchDamage());
            punch.setPos(origin.x, origin.y - punch.getBbHeight() * 0.5D, origin.z);
            punch.setDeltaMovement(direction.scale(HurricanePunch.SPEED));
            float punchYaw = (float) (Mth.atan2(direction.z, direction.x) * (180.0D / Math.PI)) + 90.0F;
            float punchPitch = (float) (Mth.atan2(direction.horizontalDistance(), direction.y) * (180.0D / Math.PI)) - 90.0F;
            punch.setYRot(punchYaw);
            punch.setXRot(punchPitch);
            punch.yRotO = punchYaw;
            punch.xRotO = punchPitch;
            AbstractHurricane.this.level().addFreshEntity(punch);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_SHOOT.get(), 1.2F);
            AbstractHurricane.this.level().playSound(null, AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), ModSounds.MACE_SMASH_AIR.get(), AbstractHurricane.this.getSoundSource(), 1.5F, 0.6F);
        }

        @Override
        public void stop() {
            if (!AbstractHurricane.this.isDeadOrDying()) {
                AbstractHurricane.this.setAnimationState(ANIM_NONE);
            }
            AbstractHurricane.this.punchCooldown = this.launched
                    ? 40 + AbstractHurricane.this.random.nextInt(30)
                    : 10 + AbstractHurricane.this.random.nextInt(10);
            this.aim = null;
        }
    }

    class DivineStormGoal extends Goal {
        private static final int SPAWN_TICK = 5;
        private static final int LAUNCH_TICK = 30;
        private static final int DURATION = 37;
        private static final double MIN_RANGE_SQR = 5.0D * 5.0D;
        private static final double MAX_RANGE_SQR = 12.0D * 12.0D;
        private static final float CYCLONE_SIZE = 2.0F;
        private static final int CYCLONE_LIFE = 150;
        private int timer;
        private boolean launched;
        @Nullable
        private HurricaneCyclone cyclone;

        DivineStormGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null || !target.isAlive() || AbstractHurricane.this.jumpActive
                    || AbstractHurricane.this.jumpClaim > 0
                    || AbstractHurricane.this.stormCooldown > 0 || !AbstractHurricane.this.onGroundOrShallowWater()
                    || !AbstractHurricane.this.isIdleVisual()) {
                return false;
            }
            double distance = AbstractHurricane.this.distanceToSqr(target);
            return distance > MIN_RANGE_SQR && distance < MAX_RANGE_SQR
                    && AbstractHurricane.this.hasLineOfSightToTarget(target);
        }

        @Override
        public boolean canContinueToUse() {
            return !AbstractHurricane.this.isDeadOrDying() && this.timer < DURATION;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            this.timer = 0;
            this.launched = false;
            this.cyclone = null;
            AbstractHurricane.this.getNavigation().stop();
            AbstractHurricane.this.setAnimationState(ANIM_CYCLONE);
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_CHARGE.get(), 1.5F);
        }

        private Vec3 anchor() {
            return new Vec3(AbstractHurricane.this.getX(), AbstractHurricane.this.getY() + AbstractHurricane.this.getBbHeight() + 0.2D, AbstractHurricane.this.getZ());
        }

        @Override
        public void tick() {
            if (AbstractHurricane.this.isDeadOrDying()) {
                return;
            }
            ++this.timer;
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target != null) {
                AbstractHurricane.this.getLookControl().setLookAt(target, 30.0F, 30.0F);
            }
            Vec3 anchor = this.anchor();
            if (this.timer == SPAWN_TICK) {
                HurricaneCyclone cyclone = new HurricaneCyclone(AbstractHurricane.this.level(), AbstractHurricane.this);
                cyclone.setOwner(AbstractHurricane.this);
                cyclone.setDamage(AttributesConfig.HurricaneCycloneDamage.get().floatValue());
                cyclone.setSize(CYCLONE_SIZE);
                cyclone.setTotalLife(CYCLONE_LIFE);
                cyclone.hold(anchor);
                if (AbstractHurricane.this.level().addFreshEntity(cyclone)) {
                    this.cyclone = cyclone;
                }
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_IDLE_AIR.get(), 1.5F);
            } else if (this.timer < LAUNCH_TICK && this.cyclone != null) {
                if (this.cyclone.isRemoved()) {
                    this.cyclone = null;
                } else {
                    this.cyclone.hold(anchor);
                }
            }
            if (this.timer == LAUNCH_TICK) {
                AbstractHurricane.this.setAnimationState(ANIM_STOMP);
                if (this.cyclone != null && !this.cyclone.isRemoved()) {
                    if (target != null && target.isAlive()) {
                        Vec3 to = target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D).subtract(this.cyclone.position());
                        this.cyclone.launch(to);
                        this.launched = true;
                    } else {
                        this.cyclone.discard();
                    }
                }
                this.cyclone = null;
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_SHOOT.get(), 1.3F);
                AbstractHurricane.this.level().playSound(null, AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), ModSounds.BREEZE_WIND_CHARGE_BURST.get(), AbstractHurricane.this.getSoundSource(), 1.5F, 0.6F);
            }
        }

        private void discardHeldCyclone() {
            if (this.cyclone != null && !this.cyclone.isRemoved()) {
                this.cyclone.discard();
            }
            this.cyclone = null;
        }

        @Override
        public void stop() {
            if (!AbstractHurricane.this.isDeadOrDying()) {
                AbstractHurricane.this.setAnimationState(ANIM_NONE);
            }
            AbstractHurricane.this.stormCooldown = this.launched
                    ? 200 + AbstractHurricane.this.random.nextInt(120)
                    : 20 + AbstractHurricane.this.random.nextInt(20);
            if (this.cyclone != null && !this.cyclone.isRemoved()) {
                this.cyclone.discard();
            }
            this.cyclone = null;
        }
    }

    class SmashJumpGoal extends Goal {
        private static final int INHALE_TICKS = 10;
        private static final int WINDUP_TICKS = 13;
        private static final int RECOVER_TICKS = 12;
        private static final float MAX_JUMP_VELOCITY = 3.0F;
        private static final int REQUIRED_AIR_BLOCKS_ABOVE = 5;
        private static final int MAX_AIR_TICKS = 100;
        private static final float MIN_HOP = 8.0F;
        private static final float MAX_HOP = 15.0F;
        private static final double SNAP_RANGE = 20.0D;
        private static final int JUMP_COOLDOWN_TICKS = 10;
        private static final int CLEARANCE_FAIL_COOLDOWN = 20;
        private static final double APPROACH_SPEED = 1.0D;
        private static final float SCRAMBLE_JUMP_VELOCITY = 1.5F;
        private static final int SCRAMBLE_AIR_TICKS = 30;
        private static final List<Integer> FLAT_ANGLES = List.of(40, 50, 60, 70);
        private static final List<Integer> CLIMB_ANGLES = List.of(60, 70, 80, 50);
        private static final List<Integer> STEEP_ANGLES = List.of(80, 85, 75);
        private static final List<Integer> CLEARANCE_STEEP_ANGLES = List.of(80, 85, 75, 70, 60, 50, 88);
        private static final List<Integer> SCRAMBLE_FLAT_ANGLES = List.of(20, 30, 40, 50, 60);
        private static final List<Integer> SCRAMBLE_CLIMB_ANGLES = List.of(40, 50, 60, 30, 70);
        private static final List<Integer> SCRAMBLE_STEEP_ANGLES = List.of(70, 80, 60, 50, 40, 30);
        private static final List<Integer> SCRAMBLE_CLEARANCE_ANGLES = List.of(70, 80, 60, 50, 40, 30, 20);
        private static final JumpPursuitPlanner.Profile JUMP_PROFILE = new JumpPursuitPlanner.Profile(
                MAX_JUMP_VELOCITY, MAX_AIR_TICKS, REQUIRED_AIR_BLOCKS_ABOVE,
                FLAT_ANGLES, CLIMB_ANGLES, STEEP_ANGLES, CLEARANCE_STEEP_ANGLES,
                MIN_HOP, MAX_HOP, SNAP_RANGE, 2.0D);
        private static final JumpPursuitPlanner.Profile SCRAMBLE_PROFILE = new JumpPursuitPlanner.Profile(
                SCRAMBLE_JUMP_VELOCITY, SCRAMBLE_AIR_TICKS, 2,
                SCRAMBLE_FLAT_ANGLES, SCRAMBLE_CLIMB_ANGLES, SCRAMBLE_STEEP_ANGLES, SCRAMBLE_CLEARANCE_ANGLES,
                4.0F, MAX_HOP, SNAP_RANGE, 1.0D);

        private enum Phase {
            RELOCATING,
            APPROACHING,
            INHALING,
            JUMPING,
            THINKING
        }

        @Nullable
        private Phase phase;
        private boolean skipStopCooldown;
        private int timer;
        private int chain;
        private boolean leftWater = true;
        private boolean follow;
        private boolean climb;
        private boolean descend;
        private boolean vault;
        private boolean staging;
        private int planFailures;
        private boolean clearance;
        @Nullable
        private BlockPos landing;
        @Nullable
        private Vec3 backOff;
        private int approachLimit;
        @Nullable
        private JumpPursuitPlanner.Plan plan;
        @Nullable
        private JumpPursuitPlanner.Request request;
        @Nullable
        private List<BlockPos> route;
        private int routeHop;
        private BlockPos routeTargetPos = BlockPos.ZERO;
        private float sectorBiasDeg;
        private int pursuitStalls;
        private double pursuitBestPlanar = Double.MAX_VALUE;
        private double pursuitLastY = Double.NEGATIVE_INFINITY;
        @Nullable
        private LivingEntity pursuitLastTarget;
        private int followStuckTicks;
        private JumpPursuitPlanner.Profile activeProfile = JUMP_PROFILE;
        private final List<BlockPos> failedApproaches = new ArrayList<>();
        private int approachAttempts;
        private double phaseBestDist = Double.MAX_VALUE;
        private int phaseStuckTicks;
        private int approachIdleTicks;
        private int laneAttempt;
        private int laneTargetId = -1;
        private float laneBaseYaw;
        private Vec3 laneOrigin = Vec3.ZERO;
        private Vec3 laneAimVelocity = Vec3.ZERO;

        SmashJumpGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        private void clearRoute() {
            this.route = null;
            this.routeHop = 0;
        }

        private int planFailCooldown() {
            return this.descend || this.climb || this.vault
                    ? CLEARANCE_FAIL_COOLDOWN * 3 + AbstractHurricane.this.random.nextInt(20)
                    : CLEARANCE_FAIL_COOLDOWN + AbstractHurricane.this.random.nextInt(20);
        }

        private boolean phaseStuck() {
            if (this.backOff == null) {
                return false;
            }
            Vec3 pos = AbstractHurricane.this.position();
            double dx = pos.x - this.backOff.x;
            double dz = pos.z - this.backOff.z;
            double dist = Math.sqrt(dx * dx + dz * dz);
            if (dist < this.phaseBestDist - 0.25D) {
                this.phaseBestDist = dist;
                this.phaseStuckTicks = 0;
                return false;
            }
            return ++this.phaseStuckTicks > 60;
        }

        private boolean hasRouteContinuation(@Nullable LivingEntity target) {
            if (this.route == null || target == null || !target.isAlive() || this.follow) {
                return false;
            }
            if (this.routeHop >= this.route.size()) {
                return false;
            }
            return target.blockPosition().closerThan(this.routeTargetPos, 12.0D);
        }

        @Override
        public boolean canUse() {
            if (AbstractHurricane.this.keepDistanceGoal != null && AbstractHurricane.this.keepDistanceGoal.escaping()) {
                if (AbstractHurricane.this.jumpPointArrived) {
                    AbstractHurricane.this.clearJumpPoint();
                }
                return false;
            }
            LivingEntity pendingTarget = AbstractHurricane.this.getTarget();
            boolean descending = AbstractHurricane.this.isDescendingTarget(pendingTarget);
            if (!(AbstractHurricane.this.onGround() || AbstractHurricane.this.isInWater())
                    || !AbstractHurricane.this.isJumpReadyVisual()
                    || !JumpPursuitPlanner.launchClear(AbstractHurricane.this)) {
                if (AbstractHurricane.this.jumpPointArrived) {
                    AbstractHurricane.this.clearJumpPoint();
                }
                return false;
            }
            boolean inWater = AbstractHurricane.this.isInWater();
            boolean shouldSwim = AbstractHurricane.this.isInLava()
                    || (inWater && !AbstractHurricane.this.waterJumpAllowed());
            if (shouldSwim) {
                if (AbstractHurricane.this.jumpPointArrived) {
                    AbstractHurricane.this.clearJumpPoint();
                }
                return false;
            }
            LivingEntity target = pendingTarget;
            if (AbstractHurricane.this.retreatFrom != null) {
                if (target != null && target.getY() - AbstractHurricane.this.getY() <= 2.0D) {
                    if (AbstractHurricane.this.jumpPointArrived) {
                        AbstractHurricane.this.clearJumpPoint();
                    }
                    return true;
                }
                AbstractHurricane.this.clearRetreat();
            }
            if (target != null && AbstractHurricane.this.isTargetUnreachable(target)) {
                if (AbstractHurricane.this.jumpPointArrived) {
                    AbstractHurricane.this.clearJumpPoint();
                }
                return false;
            }
            if (target != null) {
                boolean waterJump = inWater && AbstractHurricane.this.hasLineOfSight(target.position());
                boolean routeContinuation = this.hasRouteContinuation(target);
                if (!descending && !waterJump && !routeContinuation && !AbstractHurricane.this.walkBlocked && !AbstractHurricane.this.getNavigation().isDone()) {
                    if (AbstractHurricane.this.jumpPointArrived) {
                        AbstractHurricane.this.clearJumpPoint();
                    }
                    return false;
                }
                if (!descending && !waterJump && !routeContinuation && !AbstractHurricane.this.walkBlocked
                        && (AbstractHurricane.this.walkGrace > 0 || AbstractHurricane.this.walkMovingTicks > 0)) {
                    if (AbstractHurricane.this.jumpPointArrived) {
                        AbstractHurricane.this.clearJumpPoint();
                    }
                    return false;
                }
                if (descending && !routeContinuation && !AbstractHurricane.this.walkBlocked
                        && !AbstractHurricane.this.getNavigation().isDone()
                        && AbstractHurricane.this.walkMovingTicks > 0) {
                    if (AbstractHurricane.this.jumpPointArrived) {
                        AbstractHurricane.this.clearJumpPoint();
                    }
                    return false;
                }
                boolean canJump = target.isAlive() && AbstractHurricane.this.jumpCooldown <= 0 && target.distanceTo(AbstractHurricane.this) - 4.0F > 0.0F;
                if (!canJump && AbstractHurricane.this.jumpPointArrived) {
                    AbstractHurricane.this.clearJumpPoint();
                }
                return canJump;
            }
            if (AbstractHurricane.this.jumpPointArrived) {
                AbstractHurricane.this.clearJumpPoint();
            }
            return this.followOwner() != null && AbstractHurricane.this.jumpCooldown <= 0;
        }

        @Nullable
        private LivingEntity followOwner() {
            if (AbstractHurricane.this.isHostile() || AbstractHurricane.this.isCommanded() || !AbstractHurricane.this.isFollowing()) {
                this.followStuckTicks = 0;
                return null;
            }
            LivingEntity owner = AbstractHurricane.this.getTrueOwner();
            if (owner == null || !owner.isAlive() || owner.isSpectator() || owner.isPassenger() || !owner.onGround()) {
                this.followStuckTicks = 0;
                return null;
            }
            double distance = Math.sqrt(AbstractHurricane.this.distanceToSqr(owner));
            if (distance > 24.0D || !AbstractHurricane.this.getNavigation().isDone()) {
                this.followStuckTicks = 0;
                return null;
            }
            if (owner.getY() - AbstractHurricane.this.getY() >= 1.5D) {
                double dx = owner.getX() - AbstractHurricane.this.getX();
                double dz = owner.getZ() - AbstractHurricane.this.getZ();
                this.followStuckTicks = 0;
                return dx * dx + dz * dz >= 2.25D ? owner : null;
            }
            if (distance < 10.0D) {
                this.followStuckTicks = 0;
                return null;
            }
            if (++this.followStuckTicks < 20) {
                return null;
            }
            return owner;
        }

        @Override
        public boolean canContinueToUse() {
            return this.phase != null && !AbstractHurricane.this.isDeadOrDying();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void start() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            Vec3 retreatFrom = AbstractHurricane.this.retreatFrom;
            AbstractHurricane.this.clearRetreat();
            AbstractHurricane.this.clearJumpPoint();
            this.follow = false;
            this.climb = false;
            this.descend = false;
            this.staging = false;
            if (target == null) {
                target = this.followOwner();
                this.follow = target != null;
            }
            this.climb = target != null && !this.follow && retreatFrom == null
                    && target.getY() - AbstractHurricane.this.getY() > 2.0D;
            this.descend = target != null && !this.follow && !this.climb && retreatFrom == null
                    && AbstractHurricane.this.isDescendingTarget(target);
            this.vault = target != null && !this.follow && !this.climb && !this.descend && retreatFrom == null
                    && AbstractHurricane.this.distanceToSqr(target) > 36.0D
                    && (!AbstractHurricane.this.hasLineOfSight(target.position())
                    || AbstractHurricane.this.getNavigation().isDone());
            this.clearance = this.follow || this.climb || this.vault;
            this.timer = 0;
            this.phaseBestDist = Double.MAX_VALUE;
            this.phaseStuckTicks = 0;
            this.approachIdleTicks = 0;
            this.landing = null;
            this.backOff = null;
            this.plan = null;
            this.request = null;
            Vec3 origin = AbstractHurricane.this.position();
            Vec3 aimVelocity = this.horizontalVelocity(target);
            boolean continuingRoute = retreatFrom == null && this.hasRouteContinuation(target);
            if (!continuingRoute) {
                this.clearRoute();
            }
            if (!continuingRoute && target != null && !this.follow && retreatFrom == null
                    && !AbstractHurricane.this.isInWater() && this.tryPlatformRoute(target)) {
                this.finishStart(target, retreatFrom == null);
                return;
            } else if (continuingRoute && this.route != null) {
                this.landing = this.route.get(this.routeHop);
            } else if (this.climb) {
                    Vec3 aim = JumpPursuitPlanner.lead(target, 32.0D, 45.0D);
                    this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                            JumpPursuitPlanner.Mode.CLIMB, aim, aimVelocity,
                            0.5D, target.getY() + 2.0D - origin.y, true,
                            this.clearance, this.sectorBiasDeg, 1.0D, 15.0D, 1.0D, 160));
                    if (this.landing == null) {
                        this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                                JumpPursuitPlanner.Mode.CLIMB, aim, aimVelocity,
                                0.5D, target.getY() + 3.0D - origin.y, true,
                                this.clearance, this.sectorBiasDeg, 1.0D, 15.0D, 1.0D, 160));
                    }
                } else if (this.descend) {
                    Vec3 aim = JumpPursuitPlanner.lead(target, 24.0D, 35.0D);
                    this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                            JumpPursuitPlanner.Mode.DESCEND, aim, aimVelocity,
                            Double.NEGATIVE_INFINITY, target.getY() + 1.0D - origin.y, true,
                            this.clearance, this.sectorBiasDeg, 2.0D, 8.0D, 1.0D, 160));
                    Vec3 flat = new Vec3(target.getX() - origin.x, 0.0D, target.getZ() - origin.z);
                    if (this.landing == null) {
                        Vec3 dir = flat.lengthSqr() < 1.0E-4D
                                ? Vec3.directionFromRotation(0.0F, this.sectorBiasDeg)
                                : flat.normalize();
                        Vec3 dropAim = origin.add(dir.scale(6.0D));
                        this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                                JumpPursuitPlanner.Mode.DESCEND, dropAim, aimVelocity,
                                Double.NEGATIVE_INFINITY, -3.0D, true,
                                this.clearance, this.sectorBiasDeg, 3.0D, 9.0D, 0.0D, 160));
                    }
                    if (this.landing == null) {
                        this.laneBaseYaw = flat.lengthSqr() < 1.0E-4D
                                ? this.sectorBiasDeg
                                : (float) (Mth.atan2(-flat.x, flat.z) * 180.0F / (float) Math.PI);
                        this.laneOrigin = origin;
                        this.laneAimVelocity = aimVelocity;
                        this.laneTargetId = target.getId();
                        this.laneAttempt = 0;
                        this.phase = Phase.THINKING;
                        this.timer = 0;
                        AbstractHurricane.this.getNavigation().stop();
                        return;
                    }
                } else if (this.vault && target != null) {
                    Vec3 aim = JumpPursuitPlanner.lead(target, 32.0D, 45.0D);
                    double targetRise = target.getY() - origin.y;
                    double vaultMinRise = targetRise > 0.5D ? 1.01D : targetRise - 1.0D;
                    this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                            JumpPursuitPlanner.Mode.VAULT, aim, aimVelocity,
                            vaultMinRise, target.getY() + 2.0D - origin.y, true,
                            this.clearance, this.sectorBiasDeg, 3.0D, 14.0D, 0.0D, 160));
                    if (this.landing == null) {
                        this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                                JumpPursuitPlanner.Mode.VAULT, aim, aimVelocity,
                                target.getY() - 3.0D - origin.y, target.getY() + 3.0D - origin.y,
                                true, this.clearance, this.sectorBiasDeg,
                                3.0D, 8.0D, 0.0D, 160));
                    }
                    if (this.landing == null) {
                        this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                                JumpPursuitPlanner.Mode.STAGE, aim, aimVelocity,
                                2.0D, Double.POSITIVE_INFINITY, true,
                                true, this.sectorBiasDeg, 4.0D, 14.0D, 0.0D, 160));
                        this.staging = this.landing != null;
                    }
                } else if (this.follow && target != null) {
                    Vec3 aim = JumpPursuitPlanner.lead(target, 24.0D, 35.0D);
                    this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                            JumpPursuitPlanner.Mode.FOLLOW, aim, aimVelocity,
                            target.getY() - 1.0D - origin.y, Double.POSITIVE_INFINITY, true,
                            this.clearance, this.sectorBiasDeg, 2.0D, 6.0D, 0.0D, 160));
                    if (this.landing == null) {
                        this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                                JumpPursuitPlanner.Mode.CLIMB, aim, aimVelocity,
                                Math.max(0.5D, target.getY() - 1.0D - origin.y), target.getY() + 2.0D - origin.y,
                                true, this.clearance, this.sectorBiasDeg, 1.0D, 8.0D, 0.0D, 160));
                    }
                } else if (retreatFrom != null) {
                    Vec3 away = new Vec3(origin.x - retreatFrom.x, 0.0D, origin.z - retreatFrom.z);
                    Vec3 dir = away.lengthSqr() < 1.0E-4D
                            ? Vec3.directionFromRotation(0.0F, AbstractHurricane.this.random.nextFloat() * 360.0F)
                            : away.normalize();
                    Vec3 aim = origin.add(dir.scale(MAX_HOP));
                    boolean blind = target == null || !AbstractHurricane.this.hasLineOfSightToTarget(target);
                    this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                            JumpPursuitPlanner.Mode.RETREAT, aim, Vec3.ZERO,
                            Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, blind,
                            this.clearance, this.sectorBiasDeg, 8.0D, 15.0D, 0.0D, 160));
                } else if (target != null) {
                    Vec3 aim = JumpPursuitPlanner.lead(target, 32.0D, 45.0D);
                    boolean blind = !AbstractHurricane.this.hasLineOfSight(target.position());
                    this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                            JumpPursuitPlanner.Mode.PURSUE, aim, aimVelocity,
                            Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, blind,
                            this.clearance, this.sectorBiasDeg, 8.0D, 15.0D, 1.0D, 160));
                }
            this.finishStart(target, retreatFrom == null);
        }

        private void finishStart(@Nullable LivingEntity target, boolean allowRouteFallback) {
            if (this.landing == null && target != null && !this.follow && allowRouteFallback
                    && AbstractHurricane.this.isInWater()) {
                this.tryPlatformRoute(target);
            }
            if (this.landing != null && this.clearance && this.plan != null && !this.hasJumpHeadroom(this.landing)) {
                for (JumpPursuitPlanner.Landing candidate : this.plan.landings()) {
                    if (this.hasJumpHeadroom(candidate.pos())) {
                        this.landing = candidate.pos();
                        break;
                    }
                }
            }
            if (this.landing == null) {
                this.phase = null;
                this.chain = 0;
                if ((this.climb || this.vault) && !this.follow && target != null && this.approachAttempts < 3) {
                    Vec3 point = AbstractHurricane.this.approachPoint(target, this.failedApproaches);
                    if (point != null && !this.isFailedApproach(point)) {
                        ++this.approachAttempts;
                        this.backOff = point;
                        this.phase = Phase.APPROACHING;
                        this.timer = 0;
                        double approachDist = Math.sqrt(AbstractHurricane.this.position().distanceToSqr(point));
                        if (AbstractHurricane.this.isInWater()) {
                            this.approachLimit = Math.min(1200, 80 + (int) Math.ceil(approachDist * 60.0D));
                        } else {
                            this.approachLimit = Math.min(240, 40 + (int) Math.ceil(approachDist * 10.0D));
                        }
                        this.phaseBestDist = Double.MAX_VALUE;
                        this.phaseStuckTicks = 0;
                        this.approachIdleTicks = 0;
                        AbstractHurricane.this.getNavigation().stop();
                        return;
                    }
                }
                if (this.vault && !this.follow && target != null) {
                    ++this.planFailures;
                    if (this.planFailures >= 2) {
                        this.planFailures = 0;
                        this.staging = false;
                        Vec3 point = this.relocationPoint(target.position());
                        if (point != null) {
                            this.backOff = point;
                            this.phase = Phase.RELOCATING;
                            this.timer = 0;
                            this.phaseBestDist = Double.MAX_VALUE;
                            this.phaseStuckTicks = 0;
                            AbstractHurricane.this.getNavigation().stop();
                            return;
                        }
                    }
                }
                AbstractHurricane.this.jumpCooldown = this.planFailCooldown();
                return;
            }
            this.planFailures = 0;
            this.approachAttempts = 0;
            if (this.clearance && !this.hasJumpHeadroom(this.landing)) {
                this.phase = null;
                this.chain = 0;
                AbstractHurricane.this.jumpCooldown = this.planFailCooldown();
                return;
            }
            Vec3 preSolved = null;
            if (this.plan != null) {
                for (JumpPursuitPlanner.Landing candidate : this.plan.landings()) {
                    if (this.clearance && !this.hasJumpHeadroom(candidate.pos())) {
                        continue;
                    }
                    Optional<Vec3> vector = JumpPursuitPlanner.solveLive(
                            AbstractHurricane.this, this.activeProfile, candidate.pos(), this.clearance);
                    if (vector.isPresent()) {
                        this.landing = candidate.pos();
                        preSolved = vector.get();
                        break;
                    }
                }
            } else {
                Optional<Vec3> vector = JumpPursuitPlanner.solveLive(
                        AbstractHurricane.this, this.activeProfile, this.landing, this.clearance);
                if (vector.isPresent()) {
                    preSolved = vector.get();
                } else if (this.route != null && target != null && target.isAlive() && !this.follow
                        && this.tryPlatformRoute(target) && this.landing != null
                        && (!this.clearance || this.hasJumpHeadroom(this.landing))) {
                    Optional<Vec3> rerouted = JumpPursuitPlanner.solveLive(
                            AbstractHurricane.this, this.activeProfile, this.landing, this.clearance);
                    if (rerouted.isPresent()) {
                        preSolved = rerouted.get();
                    }
                }
            }
            if (preSolved == null) {
                this.phase = null;
                this.chain = 0;
                AbstractHurricane.this.jumpCooldown = this.planFailCooldown();
                return;
            }
            if (this.follow) {
                this.chain = 1;
            } else if (this.staging || this.route != null) {
                this.chain = Math.max(2, this.chain);
            } else if (this.chain <= 0) {
                this.chain = this.pickChain();
            }
            this.backOff = null;
            this.timer = 0;
            this.phase = Phase.INHALING;
            AbstractHurricane.this.setJumpActive(true);
            AbstractHurricane.this.getNavigation().stop();
            AbstractHurricane.this.setAnimationState(ANIM_WINDUP);
            AbstractHurricane.this.windupEnd = AbstractHurricane.this.tickCount + WINDUP_TICKS;
            AbstractHurricane.this.playVoice(ModSounds.BREEZE_CHARGE.get(), 1.3F);
        }

        private void turnToward(Vec3 point) {
            AbstractHurricane mob = AbstractHurricane.this;
            double dx = point.x - mob.getX();
            double dy = point.y - mob.getEyeY();
            double dz = point.z - mob.getZ();
            float targetYaw = (float) (Mth.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F;
            float targetPitch = (float) (-(Mth.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * (180.0D / Math.PI)));
            float yaw = mob.getYRot() + Mth.clamp(Mth.wrapDegrees(targetYaw - mob.getYRot()), -18.0F, 18.0F);
            float pitch = mob.getXRot() + Mth.clamp(targetPitch - mob.getXRot(), -18.0F, 18.0F);
            mob.setYRot(yaw);
            mob.setXRot(pitch);
            mob.yHeadRot = yaw;
        }

        private boolean tryPlatformRoute(LivingEntity target) {
            Vec3 routeAim = JumpPursuitPlanner.lead(target, 32.0D, 45.0D);
            JumpPursuitPlanner.Route planned = JumpPursuitPlanner.planRoute(
                    AbstractHurricane.this, JUMP_PROFILE, routeAim, this.clearance, 3);
            JumpPursuitPlanner.Profile used = JUMP_PROFILE;
            if (planned.hops().isEmpty()) {
                planned = JumpPursuitPlanner.planRoute(
                        AbstractHurricane.this, SCRAMBLE_PROFILE, routeAim, this.clearance, 3);
                used = SCRAMBLE_PROFILE;
            }
            if (planned.hops().isEmpty()) {
                return false;
            }
            this.activeProfile = used;
            this.installRoute(planned, target);
            return true;
        }

        private void installRoute(JumpPursuitPlanner.Route planned, LivingEntity target) {
            this.route = new ArrayList<>();
            for (JumpPursuitPlanner.Landing hop : planned.hops()) {
                this.route.add(hop.pos());
            }
            this.routeHop = 0;
            this.routeTargetPos = target.blockPosition();
            this.landing = this.route.get(0);
            this.plan = null;
            this.request = null;
        }

        private boolean isFailedApproach(Vec3 point) {
            BlockPos pos = BlockPos.containing(point);
            for (BlockPos failed : this.failedApproaches) {
                if (failed.closerThan(pos, 4.0D)) {
                    return true;
                }
            }
            return false;
        }

        private void recordFailedApproach(@Nullable Vec3 point) {
            if (point == null) {
                return;
            }
            this.failedApproaches.add(BlockPos.containing(point));
            if (this.failedApproaches.size() > 8) {
                this.failedApproaches.remove(0);
            }
        }

        private int pickChain() {
            float roll = AbstractHurricane.this.random.nextFloat();
            if (roll < 0.5F) {
                return 1;
            }
            return roll < 0.8F ? 2 : 3;
        }

        private Vec3 horizontalVelocity(@Nullable LivingEntity target) {
            if (target == null) {
                return Vec3.ZERO;
            }
            Vec3 velocity = target.getDeltaMovement();
            return new Vec3(velocity.x, 0.0D, velocity.z);
        }

        @Nullable
        private BlockPos runPlan(JumpPursuitPlanner.Request request) {
            this.request = request;
            this.activeProfile = JUMP_PROFILE;
            this.plan = JumpPursuitPlanner.plan(AbstractHurricane.this, JUMP_PROFILE, request);
            if (this.plan.landings().isEmpty()) {
                this.activeProfile = SCRAMBLE_PROFILE;
                this.plan = JumpPursuitPlanner.plan(AbstractHurricane.this, SCRAMBLE_PROFILE, request);
            }
            return this.plan.landings().isEmpty() ? null : this.plan.landings().get(0).pos();
        }

        private JumpPursuitPlanner.Request retryRequest(JumpPursuitPlanner.Request request) {
            this.sectorBiasDeg = (this.sectorBiasDeg + 17.0F) % 360.0F;
            return this.withAim(request, request.aim(), request.aimVelocity());
        }

        private JumpPursuitPlanner.Request withAim(JumpPursuitPlanner.Request request, Vec3 aim, Vec3 aimVelocity) {
            return new JumpPursuitPlanner.Request(request.mode(), aim, aimVelocity,
                    request.minRise(), request.maxRise(),
                    request.ignoreSight(), request.clearance(), this.sectorBiasDeg,
                    request.ringMin(), request.ringMax(), request.minProgress(),
                    request.maxCandidates());
        }

        @Nullable
        private Vec3 liveAim(@Nullable LivingEntity target, JumpPursuitPlanner.Mode mode) {
            if (target == null) {
                return null;
            }
            if (mode == JumpPursuitPlanner.Mode.PURSUE || mode == JumpPursuitPlanner.Mode.VAULT
                    || mode == JumpPursuitPlanner.Mode.CLIMB) {
                return JumpPursuitPlanner.lead(target, 20.0D, 30.0D);
            }
            if (mode == JumpPursuitPlanner.Mode.FOLLOW) {
                return JumpPursuitPlanner.lead(target, 18.0D, 30.0D);
            }
            if (mode == JumpPursuitPlanner.Mode.DESCEND) {
                return JumpPursuitPlanner.lead(target, 14.0D, 30.0D);
            }
            return null;
        }

        @Nullable
        private Vec3 relocationPoint(Vec3 anchor) {
            Vec3 toward = anchor.subtract(AbstractHurricane.this.position());
            toward = new Vec3(toward.x, 0.0D, toward.z);
            if (toward.lengthSqr() < 1.0E-4D) {
                toward = Vec3.directionFromRotation(0.0F, AbstractHurricane.this.random.nextFloat() * 360.0F);
            }
            toward = toward.normalize();
            double[] distances = {8.0D, 6.0D, 4.0D};
            double[] turns = {60.0D, -60.0D, 90.0D, -90.0D, 120.0D, -120.0D, 150.0D, -150.0D, 180.0D};
            double ox = AbstractHurricane.this.getX() - anchor.x;
            double oz = AbstractHurricane.this.getZ() - anchor.z;
            double currentDistance = Math.sqrt(ox * ox + oz * oz);
            Vec3 best = null;
            double bestScore = Double.MAX_VALUE;
            Level level = AbstractHurricane.this.level();
            for (double distance : distances) {
                for (double turn : turns) {
                    double rad = Math.toRadians(turn);
                    double cos = Math.cos(rad);
                    double sin = Math.sin(rad);
                    Vec3 dir = new Vec3(toward.x * cos - toward.z * sin, 0.0D, toward.x * sin + toward.z * cos);
                    Vec3 base = AbstractHurricane.this.position().add(dir.scale(distance));
                    double ax = base.x - anchor.x;
                    double az = base.z - anchor.z;
                    double newDistance = Math.sqrt(ax * ax + az * az);
                    if (newDistance > currentDistance + 8.0D) {
                        continue;
                    }
                    BlockPos feet = this.relocationSurface(base);
                    if (feet == null || !this.hasJumpHeadroom(feet)) {
                        continue;
                    }
                    Vec3 eye = new Vec3(feet.getX() + 0.5D, feet.getY() + 3.0D, feet.getZ() + 0.5D);
                    boolean los = JumpPursuitPlanner.clipClear(AbstractHurricane.this, eye, anchor);
                    double score = newDistance - (los ? 3.0D : 0.0D);
                    if (score < bestScore) {
                        bestScore = score;
                        best = Vec3.atBottomCenterOf(feet);
                    }
                }
            }
            return best;
        }

        @Nullable
        private BlockPos relocationSurface(Vec3 base) {
            Level level = AbstractHurricane.this.level();
            Vec3 start = new Vec3(base.x, AbstractHurricane.this.getY() + 2.0D, base.z);
            Vec3 end = new Vec3(base.x, AbstractHurricane.this.getY() - 5.0D, base.z);
            HitResult hit = level.clip(new ClipContext(start, end,
                    ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, AbstractHurricane.this));
            if (!(hit instanceof BlockHitResult blockHit)) {
                return null;
            }
            BlockPos feet = blockHit.getBlockPos().above();
            Vec3 center = Vec3.atBottomCenterOf(feet);
            if (!JumpPursuitPlanner.standingFits(AbstractHurricane.this, center)) {
                return null;
            }
            if (JumpPursuitPlanner.unsafeFoot(AbstractHurricane.this, level, feet)) {
                return null;
            }
            return feet;
        }

        private boolean hasJumpHeadroom(BlockPos landing) {
            return JumpPursuitPlanner.launchClear(AbstractHurricane.this, Vec3.atBottomCenterOf(landing));
        }

        @Override
        public void tick() {
            if (AbstractHurricane.this.isDeadOrDying()) {
                return;
            }
            ++this.timer;
            if (this.phase == Phase.APPROACHING || this.phase == Phase.RELOCATING || this.phase == Phase.THINKING) {
                if (AbstractHurricane.this.jumpClaim < 2) {
                    AbstractHurricane.this.jumpClaim = 2;
                }
            } else if (AbstractHurricane.this.jumpClaim <= 2) {
                AbstractHurricane.this.jumpClaim = 0;
            }
            if (this.phase != null && this.phase != Phase.JUMPING) {
                LivingEntity liveTarget = AbstractHurricane.this.getTarget();
                if (liveTarget != null && AbstractHurricane.this.isTargetUnreachable(liveTarget)) {
                    AbstractHurricane.this.getNavigation().stop();
                    this.landing = null;
                    this.backOff = null;
                    this.plan = null;
                    this.request = null;
                    this.clearRoute();
                    this.chain = 0;
                    this.skipStopCooldown = true;
                    this.phase = null;
                    return;
                }
            }
            if (this.phase == Phase.APPROACHING) {
                LivingEntity target = AbstractHurricane.this.getTarget();
                boolean arrived = this.backOff != null
                        && AbstractHurricane.this.position().distanceToSqr(this.backOff) < 2.25D;
                boolean climbCancel = this.climb && target != null
                        && target.getY() - AbstractHurricane.this.getY() <= 2.0D;
                boolean vaultCancel = this.vault && target != null
                        && AbstractHurricane.this.distanceToSqr(target) <= 36.0D;
                if (this.backOff == null || target == null || !target.isAlive() || climbCancel || vaultCancel) {
                    AbstractHurricane.this.getNavigation().stop();
                    this.phase = null;
                    this.backOff = null;
                    this.skipStopCooldown = true;
                    return;
                }
                if (arrived) {
                    AbstractHurricane.this.getNavigation().stop();
                    this.recordFailedApproach(this.backOff);
                    this.phase = null;
                    this.backOff = null;
                    this.skipStopCooldown = true;
                    this.planFailures = 0;
                    AbstractHurricane.this.walkBlocked = true;
                    AbstractHurricane.this.jumpPointArrived = true;
                    return;
                }
                boolean pathMissing = false;
                if (AbstractHurricane.this.getNavigation().isDone()) {
                    if (this.timer <= 1 || this.timer % 5 == 0) {
                        pathMissing = !AbstractHurricane.this.safeWalkTo(
                                this.backOff.x, this.backOff.y, this.backOff.z, APPROACH_SPEED);
                    }
                    ++this.approachIdleTicks;
                } else {
                    this.approachIdleTicks = 0;
                }
                boolean stuck = pathMissing || this.approachIdleTicks > 20 || this.phaseStuck();
                if (this.timer > this.approachLimit || stuck) {
                    AbstractHurricane.this.getNavigation().stop();
                    this.recordFailedApproach(this.backOff);
                    this.phase = null;
                    this.backOff = null;
                    this.skipStopCooldown = true;
                    AbstractHurricane.this.clearJumpPoint();
                }
                return;
            }
            if (this.phase == Phase.RELOCATING) {
                boolean arrived = this.backOff != null
                        && AbstractHurricane.this.position().distanceToSqr(this.backOff) < 4.0D;
                if (!arrived && this.backOff != null && AbstractHurricane.this.getNavigation().isDone()
                        && (this.timer <= 1 || this.timer % 10 == 0)) {
                    AbstractHurricane.this.safeWalkTo(
                            this.backOff.x, this.backOff.y, this.backOff.z, APPROACH_SPEED);
                }
                boolean stuck = this.backOff == null || this.phaseStuck();
                if (arrived || this.timer > 80 || stuck) {
                    this.phase = null;
                    this.backOff = null;
                    this.skipStopCooldown = true;
                }
                return;
            }
            if (this.phase == Phase.THINKING) {
                LivingEntity target = AbstractHurricane.this.getTarget();
                if (target == null || !target.isAlive() || target.getId() != this.laneTargetId) {
                    this.phase = null;
                    this.skipStopCooldown = true;
                    return;
                }
                int index = this.laneAttempt++;
                Vec3 laneDir = Vec3.directionFromRotation(0.0F, this.laneBaseYaw + 45.0F * (index + 1));
                Vec3 laneAim = this.laneOrigin.add(laneDir.scale(6.0D));
                this.landing = this.runPlan(new JumpPursuitPlanner.Request(
                        JumpPursuitPlanner.Mode.DESCEND, laneAim, this.laneAimVelocity,
                        Double.NEGATIVE_INFINITY, -3.0D, true,
                        this.clearance, this.sectorBiasDeg, 3.0D, 9.0D, 0.0D, 64));
                if (this.landing != null) {
                    this.finishStart(target, true);
                } else if (index >= 6) {
                    this.finishStart(target, true);
                }
                return;
            }
            if (this.phase == Phase.INHALING) {
                LivingEntity inhaleTarget = this.follow
                        ? AbstractHurricane.this.getTrueOwner()
                        : AbstractHurricane.this.getTarget();
                if (inhaleTarget == null || !inhaleTarget.isAlive()
                        || (this.follow && (inhaleTarget.isSpectator() || inhaleTarget.isPassenger()))) {
                    this.phase = null;
                    this.clearRoute();
                    this.chain = 0;
                    AbstractHurricane.this.jumpCooldown = this.planFailCooldown();
                    return;
                }
                AbstractHurricane.this.getNavigation().stop();
                AbstractHurricane.this.getMoveControl().setWantedPosition(
                        AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), 0.0D);
                AbstractHurricane.this.setZza(0.0F);
                AbstractHurricane.this.setXxa(0.0F);
                if (this.landing != null) {
                    this.turnToward(this.landing.getCenter());
                }
                int inhaleTicks = AbstractHurricane.this.isInWater() ? 3 : INHALE_TICKS;
                if (this.timer < inhaleTicks) {
                    return;
                }
                Vec3 velocity = null;
                if (this.landing != null
                        && (!this.clearance || this.hasJumpHeadroom(this.landing))) {
                    Optional<Vec3> keep = JumpPursuitPlanner.solveLive(
                            AbstractHurricane.this, this.activeProfile, this.landing, this.clearance);
                    if (keep.isPresent()) {
                        velocity = keep.get();
                    }
                }
                LivingEntity liveTarget = AbstractHurricane.this.getTarget();
                if (velocity == null && this.request != null && liveTarget != null && liveTarget.isAlive()) {
                    Vec3 refreshed = this.liveAim(liveTarget, this.request.mode());
                    if (refreshed != null) {
                        this.request = this.withAim(this.request, refreshed, this.horizontalVelocity(liveTarget));
                        JumpPursuitPlanner.Plan fresh = JumpPursuitPlanner.plan(
                                AbstractHurricane.this, this.activeProfile, this.request);
                        if (!fresh.landings().isEmpty()) {
                            this.plan = fresh;
                        }
                    }
                }
                int alternatives = velocity == null && this.plan != null ? this.plan.landings().size() : 0;
                if (this.plan != null) {
                    for (int i = 0; i < alternatives; i++) {
                        BlockPos candidate = this.plan.landings().get(i).pos();
                        if (this.clearance && !this.hasJumpHeadroom(candidate)) {
                            continue;
                        }
                        Optional<Vec3> vector = JumpPursuitPlanner.solveLive(AbstractHurricane.this, this.activeProfile, candidate, this.clearance);
                        if (vector.isPresent()) {
                            this.landing = candidate;
                            velocity = vector.get();
                            break;
                        }
                    }
                }
                if (velocity == null && this.route != null && this.landing != null) {
                    Optional<Vec3> routeVector = JumpPursuitPlanner.solveLive(
                            AbstractHurricane.this, this.activeProfile, this.landing, this.clearance);
                    if (routeVector.isPresent()) {
                        velocity = routeVector.get();
                    }
                }
                if (velocity == null && this.request != null) {
                    this.request = this.retryRequest(this.request);
                    this.plan = JumpPursuitPlanner.plan(AbstractHurricane.this, this.activeProfile, this.request);
                    alternatives = this.plan.landings().size();
                    for (int i = 0; i < alternatives; i++) {
                        BlockPos candidate = this.plan.landings().get(i).pos();
                        if (this.clearance && !this.hasJumpHeadroom(candidate)) {
                            continue;
                        }
                        Optional<Vec3> vector = JumpPursuitPlanner.solveLive(AbstractHurricane.this, this.activeProfile, candidate, this.clearance);
                        if (vector.isPresent()) {
                            this.landing = candidate;
                            velocity = vector.get();
                            break;
                        }
                    }
                }
                if (velocity == null && this.request == null && this.route != null && this.landing != null
                        && liveTarget != null && liveTarget.isAlive() && !this.follow
                        && this.tryPlatformRoute(liveTarget)) {
                    if (this.landing != null && (!this.clearance || this.hasJumpHeadroom(this.landing))) {
                        Optional<Vec3> rerouted = JumpPursuitPlanner.solveLive(
                                AbstractHurricane.this, this.activeProfile, this.landing, this.clearance);
                        if (rerouted.isPresent()) {
                            velocity = rerouted.get();
                        }
                    }
                }
                if (velocity == null) {
                    this.phase = null;
                    this.clearRoute();
                    this.chain = 0;
                    AbstractHurricane.this.jumpCooldown = this.planFailCooldown();
                    return;
                }
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_JUMP.get(), 1.5F);
                AbstractHurricane.this.setYRot(AbstractHurricane.this.yBodyRot);
                AbstractHurricane.this.setZza(0.0F);
                AbstractHurricane.this.setXxa(0.0F);
                AbstractHurricane.this.setDiscardFriction(true);
                AbstractHurricane.this.setDeltaMovement(velocity);
                AbstractHurricane.this.hasImpulse = true;
                this.leftWater = !AbstractHurricane.this.isInWater();
                this.phase = Phase.JUMPING;
                this.timer = 0;
                AbstractHurricane.this.windupEnd = 0;
                AbstractHurricane.this.setAnimationState(ANIM_NONE);
            } else if (this.phase == Phase.JUMPING) {
                if (AbstractHurricane.this.level() instanceof ServerLevel serverLevel && this.timer % 2 == 0) {
                    serverLevel.sendParticles(ParticleTypes.CLOUD, AbstractHurricane.this.getX(), AbstractHurricane.this.getY(), AbstractHurricane.this.getZ(), 3, 0.3D, 0.1D, 0.3D, 0.0D);
                }
                if (!AbstractHurricane.this.isInWater()) {
                    this.leftWater = true;
                }
                boolean grounded = AbstractHurricane.this.onGround();
                boolean waterTouch = AbstractHurricane.this.isInWater() && this.leftWater;
                boolean shallow = waterTouch && JumpPursuitPlanner.isShallowWater(
                        AbstractHurricane.this.level(), AbstractHurricane.this.blockPosition());
                boolean deepLanding = waterTouch && this.landing != null
                        && JumpPursuitPlanner.isDeepWater(AbstractHurricane.this.level(), this.landing);
                boolean waterLanded = waterTouch && (this.nearLanding()
                        || (deepLanding && this.horizontalNearLanding()));
                boolean groundLanding = grounded || (shallow && waterLanded);
                boolean landed = this.timer > 3 && (groundLanding || waterLanded);
                if (landed || this.timer > MAX_AIR_TICKS) {
                    this.land(groundLanding);
                }
            }
        }

        private boolean nearLanding() {
            if (this.landing == null) {
                return true;
            }
            Vec3 pos = AbstractHurricane.this.position();
            double dx = pos.x - (this.landing.getX() + 0.5D);
            double dz = pos.z - (this.landing.getZ() + 0.5D);
            double dy = pos.y - this.landing.getY();
            return dx * dx + dz * dz <= 6.25D && dy <= 1.0D && dy >= -2.5D;
        }

        private boolean horizontalNearLanding() {
            if (this.landing == null) {
                return true;
            }
            Vec3 pos = AbstractHurricane.this.position();
            double dx = pos.x - (this.landing.getX() + 0.5D);
            double dz = pos.z - (this.landing.getZ() + 0.5D);
            return dx * dx + dz * dz <= 6.25D && pos.y >= this.landing.getY() - 2.5D;
        }

        private void land(boolean grounded) {
            AbstractHurricane.this.setDiscardFriction(false);
            this.failedApproaches.clear();
            this.approachAttempts = 0;
            if (grounded) {
                AbstractHurricane.this.playVoice(ModSounds.BREEZE_LAND.get(), 1.5F);
            }
            double miss = this.landing == null ? -1.0D
                    : Math.round(Math.sqrt(AbstractHurricane.this.distanceToSqr(Vec3.atBottomCenterOf(this.landing))) * 10.0D) / 10.0D;
            if (!this.follow && grounded) {
                AbstractHurricane.this.smash();
            }
            if (grounded) {
                AbstractHurricane.this.startLandRecovery(RECOVER_TICKS);
            }
            if (this.route != null) {
                ++this.routeHop;
                LivingEntity target = AbstractHurricane.this.getTarget();
                boolean keep = this.routeHop < this.route.size() && miss <= 2.5D
                        && target != null && target.isAlive()
                        && target.blockPosition().closerThan(this.routeTargetPos, 12.0D);
                if (keep) {
                    this.chain = 2;
                } else {
                    this.clearRoute();
                }
            }
            --this.chain;
            AbstractHurricane.this.jumpCooldown = this.chain > 0 ? 6 + AbstractHurricane.this.random.nextInt(6)
                    : 20 + AbstractHurricane.this.random.nextInt(20);
            AbstractHurricane.this.clearJumpPoint();
            this.trackProgress();
            this.phase = null;
        }

        private void trackProgress() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null || this.follow) {
                return;
            }
            if (this.route != null) {
                this.pursuitStalls = 0;
                return;
            }
            if (target != this.pursuitLastTarget || target.distanceToSqr(AbstractHurricane.this) > 4096.0D) {
                this.pursuitLastTarget = target;
                this.pursuitBestPlanar = Double.MAX_VALUE;
                this.pursuitStalls = 0;
                this.planFailures = 0;
                this.sectorBiasDeg = 0.0F;
                this.pursuitLastY = AbstractHurricane.this.getY();
                this.failedApproaches.clear();
                this.approachAttempts = 0;
            }
            if (AbstractHurricane.this.getY() > this.pursuitLastY + 1.0D) {
                this.pursuitLastY = AbstractHurricane.this.getY();
                this.approachAttempts = 0;
                this.pursuitBestPlanar = Double.MAX_VALUE;
                this.pursuitStalls = 0;
                this.sectorBiasDeg = 0.0F;
                return;
            }
            double planar = Math.sqrt(AbstractHurricane.this.distanceToSqr(target));
            if (planar <= this.pursuitBestPlanar - 1.0D) {
                this.pursuitBestPlanar = planar;
                this.pursuitStalls = 0;
                this.sectorBiasDeg = 0.0F;
                return;
            }
            ++this.pursuitStalls;
            if (this.pursuitStalls >= 2) {
                this.pursuitStalls = 0;
                this.recoverFromStall(target);
            }
        }

        private void recoverFromStall(LivingEntity target) {
            if (AbstractHurricane.this.isTargetUnreachable(target)) {
                this.pursuitStalls = 0;
                return;
            }
            Vec3 aim = JumpPursuitPlanner.lead(target, 32.0D, 45.0D);
            JumpPursuitPlanner.Route planned = JumpPursuitPlanner.planRoute(
                    AbstractHurricane.this, SCRAMBLE_PROFILE, aim, this.clearance, 2, true);
            JumpPursuitPlanner.Profile used = SCRAMBLE_PROFILE;
            if (planned.hops().isEmpty()) {
                planned = JumpPursuitPlanner.planRoute(
                        AbstractHurricane.this, JUMP_PROFILE, aim, this.clearance, 2, true);
                used = JUMP_PROFILE;
            }
            if (!planned.hops().isEmpty()) {
                this.activeProfile = used;
                this.installRoute(planned, target);
                this.chain = 2;
                AbstractHurricane.this.jumpCooldown = 0;
                AbstractHurricane.this.jumpClaim = 15;
                this.skipStopCooldown = true;
                return;
            }
            AbstractHurricane.this.jumpCooldown = 15 + AbstractHurricane.this.random.nextInt(10);
            AbstractHurricane.this.clearJumpPoint();
        }

        private void cancelOnDeath() {
            this.phase = null;
            this.landing = null;
            this.backOff = null;
            this.plan = null;
            this.request = null;
            this.chain = 0;
            this.clearRoute();
        }

        @Override
        public void stop() {
            boolean active = this.phase != null;
            AbstractHurricane.this.setDiscardFriction(false);
            AbstractHurricane.this.setJumpActive(false);
            if (AbstractHurricane.this.windupEnd > 0
                    || AbstractHurricane.this.getAnimationState() == ANIM_WINDUP) {
                AbstractHurricane.this.windupEnd = 0;
                if (!AbstractHurricane.this.isDeadOrDying()
                        && AbstractHurricane.this.getAnimationState() == ANIM_WINDUP) {
                    AbstractHurricane.this.setAnimationState(ANIM_NONE);
                }
                if (!AbstractHurricane.this.jumpPointArrived) {
                    AbstractHurricane.this.jumpClaim = 0;
                }
            }
            this.landing = null;
            this.backOff = null;
            this.plan = null;
            this.request = null;
            this.phase = null;
            if (active) {
                this.chain = 0;
            }
            this.leftWater = true;
            this.staging = false;
            this.phaseBestDist = Double.MAX_VALUE;
            this.phaseStuckTicks = 0;
            this.approachIdleTicks = 0;
            if (this.skipStopCooldown) {
                this.skipStopCooldown = false;
                return;
            }
            if (AbstractHurricane.this.jumpCooldown <= 0) {
                AbstractHurricane.this.jumpCooldown = JUMP_COOLDOWN_TICKS;
            }
        }
    }

    class KeepDistanceGoal extends Goal {
        private static final double IDEAL_DISTANCE = 7.0D;
        private static final double TOO_CLOSE = 5.0D;
        private static final double TOO_FAR = 10.0D;
        private static final double MOVE_SPEED = 1.0D;
        private static final double CIRCLE_SPEED = 0.8D;
        private int repathTimer;
        private int repathAge;
        private float circleDirection = 1.0F;
        private int circleFlipHold;
        @Nullable
        private Vec3 walkLastTarget;
        private double walkBestPlanar = Double.MAX_VALUE;
        private int walkNoProgress;
        @Nullable
        private Vec3 stuckAnchor;
        private int stuckTicks;
        @Nullable
        private BlockPos escapeTarget;
        private int escapeTicks;
        private final Map<BlockPos, Integer> failedEscapes = new HashMap<>();
        private boolean escapeWaterMode;
        private boolean escapeDropMode;
        @Nullable
        private BlockPos lastDropOrigin;
        @Nullable
        private BlockPos lastDropTarget;
        private int lastDropTick;

        KeepDistanceGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            return (target != null && target.isAlive() || AbstractHurricane.this.isInWater())
                    && AbstractHurricane.this.isJumpReadyVisual() && !AbstractHurricane.this.jumpActive
                    && !AbstractHurricane.this.isLandRecovering()
                    && !AbstractHurricane.this.jumpPointArrived;
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        boolean escaping() {
            return this.escapeTarget != null;
        }

        @Override
        public void start() {
            this.repathTimer = 0;
            this.repathAge = 0;
            this.walkLastTarget = null;
            this.walkBestPlanar = Double.MAX_VALUE;
            this.walkNoProgress = 0;
            this.stuckAnchor = null;
            this.stuckTicks = 0;
            this.escapeTarget = null;
            this.escapeTicks = 0;
            this.escapeWaterMode = false;
            this.escapeDropMode = false;
            this.circleDirection = AbstractHurricane.this.random.nextBoolean() ? 1.0F : -1.0F;
            this.circleFlipHold = 0;
            AbstractHurricane.this.walkMovingTicks = 0;
            AbstractHurricane.this.walkGrace = AbstractHurricane.this.walkBlocked ? 0 : 25;
        }

        @Override
        public void tick() {
            LivingEntity target = AbstractHurricane.this.getTarget();
            if (target == null) {
                if (!AbstractHurricane.this.isInLava()) {
                    this.tickEscape();
                }
                return;
            }
            AbstractHurricane.this.getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (!AbstractHurricane.this.isInLava() && this.tickEscape()) {
                return;
            }
            if (target.getY() - AbstractHurricane.this.getY() > 2.0D) {
                if (--this.repathTimer > 0) {
                    return;
                }
                this.repathTimer = 10;
                Vec3 point = AbstractHurricane.this.approachPoint(target, null);
                if (point == null) {
                    AbstractHurricane.this.getNavigation().stop();
                } else if (point.distanceToSqr(AbstractHurricane.this.position()) > 1.0D) {
                    AbstractHurricane.this.walkBlocked = !AbstractHurricane.this.safeWalkTo(
                            point.x, point.y, point.z, MOVE_SPEED);
                } else {
                    AbstractHurricane.this.walkBlocked = false;
                    AbstractHurricane.this.getNavigation().stop();
                }
                return;
            }
            Vec3 targetPos = target.position();
            if (this.walkLastTarget == null || this.walkLastTarget.distanceToSqr(targetPos) > 64.0D) {
                this.walkLastTarget = targetPos;
                this.walkBestPlanar = Double.MAX_VALUE;
                this.walkNoProgress = 0;
            }
            double dx = AbstractHurricane.this.getX() - target.getX();
            double dz = AbstractHurricane.this.getZ() - target.getZ();
            double planar = dx * dx + dz * dz;
            if (planar < this.walkBestPlanar - 1.0D) {
                this.walkBestPlanar = planar;
                this.walkNoProgress = 0;
                AbstractHurricane.this.walkMovingTicks = 20;
            } else if (++this.walkNoProgress > 30 && AbstractHurricane.this.getNavigation().isDone()) {
                AbstractHurricane.this.walkBlocked = true;
            }
            boolean below = AbstractHurricane.this.isDescendingTarget(target);
            if (below) {
                this.walkNoProgress = 0;
                if (--this.repathTimer > 0) {
                    return;
                }
                Vec3 edge = this.descendWalkPoint(target);
                if (edge != null && edge.distanceToSqr(AbstractHurricane.this.position()) > 1.0D
                        && AbstractHurricane.this.safeWalkTo(edge.x, edge.y, edge.z, MOVE_SPEED)) {
                    this.repathTimer = 10;
                    AbstractHurricane.this.walkBlocked = false;
                    return;
                }
                this.repathTimer = 0;
            }
            if (this.repathAge < 100) {
                ++this.repathAge;
            }
            boolean arrived = AbstractHurricane.this.getNavigation().isDone()
                    && !AbstractHurricane.this.walkBlocked && this.repathAge >= 4;
            if (--this.repathTimer > 0 && !arrived) {
                return;
            }
            this.repathAge = 0;
            double distance = AbstractHurricane.this.distanceTo(target);
            Vec3 toUs = new Vec3(AbstractHurricane.this.getX() - target.getX(), 0.0D, AbstractHurricane.this.getZ() - target.getZ());
            if (toUs.lengthSqr() < 1.0E-4D) {
                toUs = new Vec3(1.0D, 0.0D, 0.0D);
            }
            Vec3 destination;
            double speed = MOVE_SPEED;
            if (distance < TOO_CLOSE) {
                Vec3 away = DefaultRandomPos.getPosAway(AbstractHurricane.this, 8, 4, target.position());
                destination = away != null ? away : target.position().add(toUs.normalize().scale(IDEAL_DISTANCE));
                this.repathTimer = 8;
            } else if (distance > TOO_FAR) {
                destination = target.position().add(toUs.normalize().scale(IDEAL_DISTANCE));
                this.repathTimer = 10;
            } else {
                float angle = (float) Mth.atan2(toUs.z, toUs.x) + this.circleDirection * ((float) Math.PI / 6.0F);
                destination = target.position().add(Mth.cos(angle) * IDEAL_DISTANCE, 0.0D, Mth.sin(angle) * IDEAL_DISTANCE);
                speed = CIRCLE_SPEED;
                this.repathTimer = 10;
                if (this.circleFlipHold > 0) {
                    --this.circleFlipHold;
                } else if (AbstractHurricane.this.random.nextInt(4) == 0) {
                    this.circleDirection = -this.circleDirection;
                    this.circleFlipHold = 5 + AbstractHurricane.this.random.nextInt(4);
                }
            }
            Vec3 walkDest = this.supportedDestination(destination);
            boolean moved = walkDest != null
                    && AbstractHurricane.this.safeWalkTo(walkDest.x, walkDest.y, walkDest.z, speed);
            if (!moved) {
                if (AbstractHurricane.this.getNavigation().isDone()) {
                    if (!AbstractHurricane.this.walkBlocked) {
                        AbstractHurricane.this.walkBlocked = true;
                    }
                } else {
                    AbstractHurricane.this.walkBlocked = false;
                }
                this.circleDirection = -this.circleDirection;
                this.repathTimer = 5;
            } else {
                AbstractHurricane.this.walkBlocked = false;
            }
        }

        private boolean tickEscape() {
            AbstractHurricane mob = AbstractHurricane.this;
            Vec3 pos = mob.position();
            boolean inWater = mob.isInWater();
            boolean deepWater = inWater && JumpPursuitPlanner.isDeepWater(mob.level(), BlockPos.containing(pos));
            if (inWater && !deepWater) {
                if (this.escapeTarget != null) {
                    this.escapeTarget = null;
                    this.escapeWaterMode = false;
                    this.escapeDropMode = false;
                    this.escapeTicks = 0;
                }
                this.stuckTicks = 0;
                this.stuckAnchor = null;
                return false;
            }
            int now = mob.tickCount;
            if (!this.failedEscapes.isEmpty()) {
                this.failedEscapes.values().removeIf(expiry -> expiry <= now);
            }
            if (this.escapeTarget != null) {
                boolean arrived = this.escapeWaterMode ? !inWater || !deepWater
                        : pos.distanceToSqr(Vec3.atBottomCenterOf(this.escapeTarget)) < 2.25D
                        && this.launchable(pos);
                if (arrived || ++this.escapeTicks > 100) {
                    if (arrived) {
                        this.failedEscapes.clear();
                    } else {
                        this.failedEscapes.put(this.escapeTarget, now + 400);
                    }
                    this.escapeTarget = null;
                    this.escapeWaterMode = false;
                    this.escapeDropMode = false;
                    this.escapeTicks = 0;
                    this.stuckAnchor = pos;
                    this.stuckTicks = 0;
                    return false;
                }
                if (this.escapeDropMode) {
                    mob.getNavigation().stop();
                    if (mob.onGround()) {
                        mob.getMoveControl().setWantedPosition(
                                this.escapeTarget.getX() + 0.5D, this.escapeTarget.getY(),
                                this.escapeTarget.getZ() + 0.5D, 1.0D);
                    } else {
                        Vec3 delta = mob.getDeltaMovement();
                        mob.setDeltaMovement(0.0D, delta.y, 0.0D);
                    }
                    return true;
                }
                if (inWater) {
                    if (this.escapeTicks <= 1 || this.escapeTicks % 10 == 0) {
                        mob.getNavigation().moveTo(
                                this.escapeTarget.getX() + 0.5D, this.escapeTarget.getY(),
                                this.escapeTarget.getZ() + 0.5D, 1.0D);
                    }
                    if (mob.getNavigation().isDone()) {
                        mob.getMoveControl().setWantedPosition(
                                this.escapeTarget.getX() + 0.5D, this.escapeTarget.getY(),
                                this.escapeTarget.getZ() + 0.5D, 1.0D);
                    }
                } else if (this.escapeTicks <= 1 || this.escapeTicks % 10 == 0) {
                    mob.getNavigation().moveTo(
                            this.escapeTarget.getX() + 0.5D, this.escapeTarget.getY(),
                            this.escapeTarget.getZ() + 0.5D, 1.0D);
                }
                return true;
            }
            LivingEntity target = mob.getTarget();
            if (target != null && target.getY() - mob.getY() > 2.0D && mob.onGround() && this.launchable(pos)) {
                this.stuckAnchor = pos;
                this.stuckTicks = 0;
                return false;
            }
            double anchorRange = deepWater ? 4.0D : 0.25D;
            if (this.stuckAnchor == null || this.stuckAnchor.distanceToSqr(pos) > anchorRange) {
                this.stuckAnchor = pos;
                this.stuckTicks = 0;
                return false;
            }
            int threshold = deepWater ? 15 : 20;
            if (++this.stuckTicks < threshold) {
                return false;
            }
            BlockPos originPos = mob.blockPosition();
            BlockPos shore = this.findEscapePoint(deepWater);
            boolean drop = false;
            if (shore == null && !inWater && !this.launchable(pos)) {
                if (this.lastDropOrigin != null && this.lastDropTarget != null
                        && this.lastDropOrigin.closerThan(originPos, 2.0D)
                        && now - this.lastDropTick < 200) {
                    this.failedEscapes.put(this.lastDropTarget, now + 200);
                }
                shore = this.findDropEscapePoint();
                drop = shore != null;
            }
            if (shore == null) {
                if (this.stuckTicks > threshold + 25) {
                    this.stuckTicks = 0;
                    this.stuckAnchor = pos;
                }
                return false;
            }
            this.escapeTarget = shore;
            this.escapeWaterMode = deepWater;
            this.escapeDropMode = drop;
            this.escapeTicks = 0;
            this.stuckTicks = 0;
            this.stuckAnchor = pos;
            if (drop) {
                this.lastDropOrigin = originPos;
                this.lastDropTarget = shore;
                this.lastDropTick = now;
                mob.getNavigation().stop();
                mob.getMoveControl().setWantedPosition(
                        shore.getX() + 0.5D, shore.getY(), shore.getZ() + 0.5D, 1.0D);
            } else if (inWater) {
                if (!mob.getNavigation().moveTo(
                        shore.getX() + 0.5D, shore.getY(), shore.getZ() + 0.5D, 1.0D)) {
                    mob.getMoveControl().setWantedPosition(
                            shore.getX() + 0.5D, shore.getY(), shore.getZ() + 0.5D, 1.0D);
                }
            } else {
                mob.getNavigation().moveTo(
                        shore.getX() + 0.5D, shore.getY(), shore.getZ() + 0.5D, 1.0D);
            }
            return true;
        }

        @Nullable
        private BlockPos findDropEscapePoint() {
            Level level = AbstractHurricane.this.level();
            BlockPos origin = AbstractHurricane.this.blockPosition();
            int top = Mth.ceil(AbstractHurricane.this.getBbHeight());
            int radius = 6;
            BlockPos best = null;
            double bestScore = Double.MAX_VALUE;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (dx * dx + dz * dz > radius * radius || (dx == 0 && dz == 0)) {
                        continue;
                    }
                    for (int dy = -8; dy <= -1; dy++) {
                        BlockPos ground = new BlockPos(origin.getX() + dx, origin.getY() + dy, origin.getZ() + dz);
                        BlockState groundState = level.getBlockState(ground);
                        if (groundState.getCollisionShape(level, ground).isEmpty()) {
                            continue;
                        }
                        if (AbstractHurricane.this.getType().isBlockDangerous(groundState)) {
                            continue;
                        }
                        BlockPos feet = ground.above();
                        if (feet.getY() > AbstractHurricane.this.getY() - 1.0D) {
                            continue;
                        }
                        boolean dry = true;
                        for (int i = 0; i <= top; i++) {
                            if (!level.getFluidState(feet.relative(Direction.UP, i)).isEmpty()) {
                                dry = false;
                                break;
                            }
                        }
                        if (!dry) {
                            continue;
                        }
                        Vec3 center = Vec3.atBottomCenterOf(feet);
                        double ax = center.x - AbstractHurricane.this.getX();
                        double az = center.z - AbstractHurricane.this.getZ();
                        if (ax * ax + az * az < 2.25D) {
                            continue;
                        }
                        double sx = feet.getX() + 0.5D - AbstractHurricane.this.getX();
                        double sz = feet.getZ() + 0.5D - AbstractHurricane.this.getZ();
                        double below = Math.max(0.0D, AbstractHurricane.this.getY() - feet.getY());
                        double score = Math.sqrt(sx * sx + sz * sz) + below * 0.5D;
                        if (score >= bestScore) {
                            continue;
                        }
                        if (!this.launchable(center)) {
                            continue;
                        }
                        boolean failed = false;
                        for (BlockPos failedPoint : this.failedEscapes.keySet()) {
                            if (feet.closerThan(failedPoint, 2.0D)) {
                                failed = true;
                                break;
                            }
                        }
                        if (failed) {
                            continue;
                        }
                        if (!this.dropApproachClear(center)) {
                            continue;
                        }
                        bestScore = score;
                        best = feet;
                    }
                }
            }
            return best;
        }

        private boolean dropApproachClear(Vec3 center) {
            AbstractHurricane mob = AbstractHurricane.this;
            double dx = center.x - mob.getX();
            double dz = center.z - mob.getZ();
            double dist = Math.sqrt(dx * dx + dz * dz);
            if (dist < 0.01D) {
                return true;
            }
            int steps = Math.max(1, Mth.ceil(dist / 0.25D));
            AABB dims = mob.getDimensions(Pose.STANDING).makeBoundingBox(Vec3.ZERO);
            for (int i = 1; i <= steps; i++) {
                double t = (double) i / (double) steps;
                double x = mob.getX() + dx * t;
                double z = mob.getZ() + dz * t;
                if (!mob.level().noCollision(mob, dims.move(x, mob.getY() + 0.01D, z))) {
                    return false;
                }
            }
            return true;
        }

        @Nullable
        private BlockPos findEscapePoint(boolean inWater) {
            if (inWater) {
                BlockPos strict = this.scanEscapePoint(true, 0.75D, 8);
                return strict != null ? strict : this.scanEscapePoint(false, 0.75D, 8);
            }
            BlockPos near = this.scanEscapePoint(true, 3.0D, 8);
            return near != null ? near : this.scanEscapePoint(true, 3.0D, 14);
        }

        @Nullable
        private BlockPos scanEscapePoint(boolean requireHeadroom, double minPlanar, int radius) {
            Level level = AbstractHurricane.this.level();
            BlockPos origin = AbstractHurricane.this.blockPosition();
            int top = Mth.ceil(AbstractHurricane.this.getBbHeight());
            BlockPos[] topCandidates = new BlockPos[8];
            double[] topScores = new double[8];
            int topCount = 0;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (dx * dx + dz * dz > radius * radius || (dx == 0 && dz == 0)) {
                        continue;
                    }
                    for (int dy = -8; dy <= 4; dy++) {
                        BlockPos ground = new BlockPos(origin.getX() + dx, origin.getY() + dy, origin.getZ() + dz);
                        BlockState groundState = level.getBlockState(ground);
                        if (groundState.getCollisionShape(level, ground).isEmpty()) {
                            continue;
                        }
                        if (AbstractHurricane.this.getType().isBlockDangerous(groundState)) {
                            continue;
                        }
                        BlockPos feet = ground.above();
                        double ax = feet.getX() + 0.5D - AbstractHurricane.this.getX();
                        double az = feet.getZ() + 0.5D - AbstractHurricane.this.getZ();
                        double planar = Math.sqrt(ax * ax + az * az);
                        if (planar < minPlanar) {
                            continue;
                        }
                        double vertical = Math.max(0.0D, feet.getY() - AbstractHurricane.this.getY());
                        double score = planar + vertical * 2.0D;
                        if (topCount >= 8 && score >= topScores[7]) {
                            continue;
                        }
                        boolean dry = true;
                        for (int i = 0; i <= top; i++) {
                            if (!level.getFluidState(feet.relative(Direction.UP, i)).isEmpty()) {
                                dry = false;
                                break;
                            }
                        }
                        if (!dry) {
                            continue;
                        }
                        Vec3 center = Vec3.atBottomCenterOf(feet);
                        if (!JumpPursuitPlanner.standingFits(AbstractHurricane.this, center)) {
                            continue;
                        }
                        if (requireHeadroom && !this.launchable(center)) {
                            continue;
                        }
                        boolean failed = false;
                        for (BlockPos failedPoint : this.failedEscapes.keySet()) {
                            if (feet.closerThan(failedPoint, 2.0D)) {
                                failed = true;
                                break;
                            }
                        }
                        if (failed) {
                            continue;
                        }
                        int insert = topCount < 8 ? topCount : 7;
                        if (topCount >= 8) {
                            topCandidates[7] = null;
                        }
                        while (insert > 0 && topScores[insert - 1] > score) {
                            topScores[insert] = topScores[insert - 1];
                            topCandidates[insert] = topCandidates[insert - 1];
                            --insert;
                        }
                        topScores[insert] = score;
                        topCandidates[insert] = feet;
                        if (topCount < 8) {
                            ++topCount;
                        }
                    }
                }
            }
            if (topCount == 0) {
                return null;
            }
            int checked = 0;
            for (int i = 0; i < topCount; i++) {
                if (this.escapeReachable(topCandidates[i])) {
                    return topCandidates[i];
                }
                if (++checked >= 8) {
                    break;
                }
            }
            return null;
        }

        private boolean escapeReachable(BlockPos feet) {
            Path path = AbstractHurricane.this.getNavigation()
                    .createPath(feet.getX(), feet.getY(), feet.getZ(), 1);
            return path != null && path.canReach() && this.pathClear(path);
        }

        private boolean pathClear(Path path) {
            Level level = AbstractHurricane.this.level();
            for (int i = 1; i < path.getNodeCount(); i++) {
                BlockPos node = path.getNodePos(i);
                VoxelShape support = level.getBlockState(node).getCollisionShape(level, node);
                double feetY = support.isEmpty() ? node.getY() : node.getY() + support.max(Direction.Axis.Y);
                Vec3 center = new Vec3(node.getX() + 0.5D, feetY, node.getZ() + 0.5D);
                if (!level.noCollision(AbstractHurricane.this,
                        AbstractHurricane.this.getDimensions(Pose.STANDING).makeBoundingBox(center))) {
                    return false;
                }
            }
            return true;
        }

        @Nullable
        private Vec3 supportedDestination(Vec3 desired) {
            double feetY = AbstractHurricane.this.getY();
            int bx = Mth.floor(desired.x);
            int bz = Mth.floor(desired.z);
            Vec3 direct = this.supportedPoint(bx, bz, feetY);
            if (direct != null) {
                return direct;
            }
            for (int r = 1; r <= 5; r++) {
                Vec3 best = null;
                double bestDist = Double.MAX_VALUE;
                for (int dx = -r; dx <= r; dx++) {
                    for (int dz = -r; dz <= r; dz++) {
                        if (Math.max(Math.abs(dx), Math.abs(dz)) != r) {
                            continue;
                        }
                        Vec3 point = this.supportedPoint(bx + dx, bz + dz, feetY);
                        if (point == null) {
                            continue;
                        }
                        double ox = point.x - desired.x;
                        double oz = point.z - desired.z;
                        double dist = ox * ox + oz * oz;
                        if (dist < bestDist) {
                            bestDist = dist;
                            best = point;
                        }
                    }
                }
                if (best != null) {
                    return best;
                }
            }
            return null;
        }

        @Nullable
        private Vec3 supportedPoint(int cx, int cz, double feetY) {
            Level level = AbstractHurricane.this.level();
            int from = Mth.floor(feetY + 1.0D);
            int to = Mth.floor(feetY - 4.0D);
            for (int y = from; y >= to; y--) {
                BlockPos blockPos = new BlockPos(cx, y, cz);
                BlockState state = level.getBlockState(blockPos);
                if (state.isAir()) {
                    continue;
                }
                VoxelShape shape = state.getCollisionShape(level, blockPos);
                if (shape.isEmpty()) {
                    continue;
                }
                double top = y + shape.max(Direction.Axis.Y);
                double delta = top - feetY;
                if (delta > 1.0D || delta < -4.0D) {
                    return null;
                }
                if (AbstractHurricane.this.getType().isBlockDangerous(state)) {
                    return null;
                }
                BlockPos feet = new BlockPos(cx, Mth.floor(top + 0.01D), cz);
                if (level.getFluidState(feet).is(FluidTags.LAVA)) {
                    return null;
                }
                if (!level.getFluidState(feet).isEmpty()
                        && !JumpPursuitPlanner.isShallowWater(level, feet)) {
                    return null;
                }
                Vec3 center = new Vec3(cx + 0.5D, top, cz + 0.5D);
                if (!JumpPursuitPlanner.standingFits(AbstractHurricane.this, center)) {
                    return null;
                }
                if (!JumpPursuitPlanner.launchSpaceClear(AbstractHurricane.this, feet)) {
                    return null;
                }
                return center;
            }
            return null;
        }

        @Nullable
        private Vec3 descendWalkPoint(LivingEntity target) {
            Vec3 pos = AbstractHurricane.this.position();
            Vec3 flat = new Vec3(target.getX() - pos.x, 0.0D, target.getZ() - pos.z);
            float baseYaw = flat.lengthSqr() < 1.0E-4D
                    ? AbstractHurricane.this.random.nextFloat() * 360.0F
                    : (float) (Mth.atan2(-flat.x, flat.z) * 180.0F / (float) Math.PI);
            List<Vec3> candidates = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                Vec3 dir = Vec3.directionFromRotation(0.0F, baseYaw + i * 45.0F);
                Vec3 point = this.edgePoint(pos, dir, 10.0D);
                if (point != null) {
                    candidates.add(point);
                }
            }
            if (candidates.isEmpty()) {
                return null;
            }
            candidates.sort(Comparator.comparingDouble(point -> {
                double dx = target.getX() - point.x;
                double dz = target.getZ() - point.z;
                double score = Math.sqrt(dx * dx + dz * dz);
                if (!this.launchable(point)) {
                    score += 12.0D;
                }
                return score;
            }));
            int checked = 0;
            for (Vec3 point : candidates) {
                if (!this.launchable(point)) {
                    continue;
                }
                Path path = AbstractHurricane.this.getNavigation().createPath(point.x, point.y, point.z, 1);
                if (path != null && path.canReach() && this.pathClear(path)) {
                    return point;
                }
                if (++checked >= 4) {
                    break;
                }
            }
            return null;
        }

        private boolean launchable(Vec3 point) {
            return JumpPursuitPlanner.launchClear(AbstractHurricane.this, point);
        }

        @Nullable
        private Vec3 edgePoint(Vec3 pos, Vec3 dir, double maxDistance) {
            Vec3 best = null;
            for (double d = 1.0D; d <= maxDistance; d += 1.0D) {
                int cx = Mth.floor(pos.x + dir.x * d);
                int cz = Mth.floor(pos.z + dir.z * d);
                double support = this.supportTop(cx, cz, pos.y);
                if (Double.isNaN(support)) {
                    break;
                }
                Vec3 point = this.freePoint(cx, cz, support);
                if (point == null) {
                    break;
                }
                best = point;
            }
            return best;
        }

        private double supportTop(int cx, int cz, double feetY) {
            int from = Mth.floor(feetY + 2.0D) - 1;
            int to = Mth.floor(feetY - 4.0D);
            for (int y = from; y >= to; y--) {
                BlockPos blockPos = new BlockPos(cx, y, cz);
                BlockState state = AbstractHurricane.this.level().getBlockState(blockPos);
                if (state.getCollisionShape(AbstractHurricane.this.level(), blockPos).isEmpty()) {
                    continue;
                }
                double top = y + state.getCollisionShape(AbstractHurricane.this.level(), blockPos).max(Direction.Axis.Y);
                double delta = top - feetY;
                if (delta > 2.0D || delta < -1.5D) {
                    return Double.NaN;
                }
                return top;
            }
            return Double.NaN;
        }

        @Nullable
        private Vec3 freePoint(int cx, int cz, double top) {
            for (double ox : FREE_OFFSETS) {
                for (double oz : FREE_OFFSETS) {
                    Vec3 point = new Vec3(cx + 0.5D + ox, top, cz + 0.5D + oz);
                    if (JumpPursuitPlanner.standingFits(AbstractHurricane.this, point)
                            && this.supported(point)) {
                        return point;
                    }
                }
            }
            return null;
        }

        private boolean supported(Vec3 point) {
            Level level = AbstractHurricane.this.level();
            AABB box = AbstractHurricane.this.getDimensions(Pose.STANDING).makeBoundingBox(point);
            double ox = (box.maxX - box.minX) * 0.5D - 0.05D;
            double oz = (box.maxZ - box.minZ) * 0.5D - 0.05D;
            int solid = 0;
            for (int ix = -1; ix <= 1; ix++) {
                for (int iz = -1; iz <= 1; iz++) {
                    double x = point.x + ix * ox;
                    double z = point.z + iz * oz;
                    BlockPos support = new BlockPos(Mth.floor(x), Mth.floor(point.y - 0.1D), Mth.floor(z));
                    BlockState state = level.getBlockState(support);
                    VoxelShape shape = state.getCollisionShape(level, support);
                    if (!shape.isEmpty()
                            && Math.abs(support.getY() + shape.max(Direction.Axis.Y) - point.y) <= 0.05D) {
                        solid++;
                    }
                }
            }
            return solid >= 5;
        }

        @Override
        public void stop() {
            AbstractHurricane.this.getNavigation().stop();
            this.escapeTarget = null;
            this.escapeWaterMode = false;
            this.escapeDropMode = false;
            this.escapeTicks = 0;
            this.stuckAnchor = null;
            this.stuckTicks = 0;
        }
    }
}
