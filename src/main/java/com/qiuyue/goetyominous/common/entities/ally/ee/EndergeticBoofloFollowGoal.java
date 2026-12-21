package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.config.MobsConfig;
import com.teamabnormals.blueprint.core.endimator.entity.EndimatedGoal;
import com.teamabnormals.endergetic.common.entity.booflo.Booflo;
import com.teamabnormals.endergetic.core.other.EEPlayableEndimations;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;

import javax.annotation.Nullable;
import java.util.EnumSet;

public class EndergeticBoofloFollowGoal extends EndimatedGoal<BoofloSummoned> {

    private final BoofloSummoned booflo;
    private final double followSpeed;
    private final float startDistance;
    private final float stopDistance;
    @Nullable
    private LivingEntity owner;
    private int timeToRecalcPath;
    private float oldWaterCost;

    public EndergeticBoofloFollowGoal(BoofloSummoned booflo, double followSpeed, float startDistance, float stopDistance) {
        super(booflo, EEPlayableEndimations.BOOFLO_HOP);
        this.booflo = booflo;
        this.followSpeed = followSpeed;
        this.startDistance = startDistance;
        this.stopDistance = stopDistance;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity livingentity = this.booflo.getTrueOwner();
        if (livingentity == null || livingentity.isSpectator()) {
            return false;
        }
        if (this.booflo.distanceToSqr(livingentity) < (double) Mth.square(this.startDistance)) {
            return false;
        }
        if (!this.booflo.isFollowing() || this.booflo.isCommanded()) {
            return false;
        }
        if (this.booflo.getTarget() != null) {
            return false;
        }
        this.owner = livingentity;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.owner == null || this.booflo.getTrueOwner() != this.owner) {
            return false;
        }
        if (!this.booflo.isFollowing() || this.booflo.isCommanded()) {
            return false;
        }
        if (this.booflo.getTarget() != null) {
            return false;
        }
        return this.booflo.distanceToSqr(this.owner) > (double) Mth.square(this.stopDistance);
    }

    @Override
    public void start() {
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.booflo.getPathfindingMalus(BlockPathTypes.WATER);
        this.booflo.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
    }

    @Override
    public void stop() {
        this.owner = null;
        this.booflo.getNavigation().stop();
        this.booflo.setPathfindingMalus(BlockPathTypes.WATER, this.oldWaterCost);
    }

    @Override
    public void tick() {
        if (this.owner == null) {
            return;
        }
        this.booflo.getLookControl().setLookAt(this.owner, 10.0F, (float) this.booflo.getMaxHeadXRot());
        if (this.booflo.isLeashed() || this.booflo.isPassenger()) {
            return;
        }
        if (this.booflo.isBoofed()) {
            if (--this.timeToRecalcPath <= 0) {
                this.timeToRecalcPath = 10;
                if (this.shouldTeleport()) {
                    this.tryToTeleportNearEntity();
                } else {
                    this.booflo.getNavigation().moveTo(this.owner, this.followSpeed);
                }
            }
            return;
        }
        if (this.booflo.onGround()) {
            this.booflo.hopDelay = 0;
            if (this.booflo.isNoEndimationPlaying()) {
                this.playEndimation();
            }
        }
        if (this.booflo.getMoveControl() instanceof Booflo.GroundMoveHelperController ground) {
            ground.setSpeed(1.0);
            double dx = this.owner.getX() - this.booflo.getX();
            double dz = this.owner.getZ() - this.booflo.getZ();
            float angle = (float) (Mth.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F;
            ground.setDirection(angle, false);
        }
        if (--this.timeToRecalcPath <= 0) {
            this.timeToRecalcPath = 10;
            if (this.shouldTeleport()) {
                this.tryToTeleportNearEntity();
            }
        }
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    private boolean shouldTeleport() {
        double range = this.owner instanceof Mob ? 32.0 : 16.0;
        boolean flag = this.booflo.distanceToSqr(this.owner) >= Mth.square(range);
        if (this.owner instanceof Mob) {
            return flag || !this.booflo.hasLineOfSight(this.owner) && this.booflo.distanceToSqr(this.owner) >= Mth.square(8.0);
        }
        return flag && (Boolean) MobsConfig.ServantTeleport.get();
    }

    private void tryToTeleportNearEntity() {
        BlockPos blockpos = this.owner.blockPosition();
        for (int i = 0; i < 10; ++i) {
            int j = this.getRandomNumber(-3, 3);
            int k = this.getRandomNumber(-1, 1);
            int l = this.getRandomNumber(-3, 3);
            if (this.tryToTeleportToLocation(blockpos.getX() + j, blockpos.getY() + k, blockpos.getZ() + l)) {
                return;
            }
        }
    }

    private boolean tryToTeleportToLocation(int x, int y, int z) {
        if (Math.abs((double) x - this.owner.getX()) < 2.0 && Math.abs((double) z - this.owner.getZ()) < 2.0) {
            return false;
        }
        if (!this.isTeleportFriendlyBlock(new BlockPos(x, y, z))) {
            return false;
        }
        this.booflo.moveTo((double) x + 0.5, (double) y, (double) z + 0.5, this.booflo.getYRot(), this.booflo.getXRot());
        this.booflo.getNavigation().stop();
        return true;
    }

    private boolean isTeleportFriendlyBlock(BlockPos pos) {
        BlockPathTypes pathnodetype = WalkNodeEvaluator.getBlockPathTypeStatic((BlockGetter) this.booflo.level(), pos.mutable());
        if (pathnodetype != BlockPathTypes.WALKABLE) {
            return false;
        }
        BlockState blockstate = this.booflo.level().getBlockState(pos.below());
        if (blockstate.getBlock() instanceof LeavesBlock) {
            return false;
        }
        BlockPos blockpos = pos.subtract(this.booflo.blockPosition());
        return this.booflo.level().noCollision(this.booflo, this.booflo.getBoundingBox().move(blockpos));
    }

    private int getRandomNumber(int min, int max) {
        return this.booflo.getRandom().nextInt(max - min + 1) + min;
    }
}
