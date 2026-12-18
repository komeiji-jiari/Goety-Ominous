package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.config.MobsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;

import javax.annotation.Nullable;
import java.util.EnumSet;

public class EndergeticFollowOwnerGoal<T extends Mob & EndergeticServant> extends Goal {

    private final T mob;
    @Nullable
    private LivingEntity owner;
    private final double followSpeed;
    private final float stopDistance;
    private final float startDistance;
    private int timeToRecalcPath;
    private float oldWaterCost;

    public EndergeticFollowOwnerGoal(T mob, double speed, float startDistance, float stopDistance) {
        this.mob = mob;
        this.followSpeed = speed;
        this.startDistance = startDistance;
        this.stopDistance = stopDistance;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity livingentity = this.mob.getTrueOwner();
        if (livingentity == null) {
            return false;
        }
        if (livingentity.isSpectator()) {
            return false;
        }
        if (this.mob.distanceToSqr(livingentity) < (double) Mth.square(this.startDistance)) {
            return false;
        }
        if (!this.mob.isFollowing() || this.mob.isCommanded()) {
            return false;
        }
        if (this.mob.getTarget() != null) {
            return false;
        }
        this.owner = livingentity;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.mob.getNavigation().isDone()) {
            return false;
        }
        if (this.mob.getTarget() != null) {
            return false;
        }
        return !(this.mob.distanceToSqr(this.owner) <= (double) Mth.square(this.stopDistance));
    }

    @Override
    public void start() {
        this.timeToRecalcPath = 0;
        this.oldWaterCost = this.mob.getPathfindingMalus(BlockPathTypes.WATER);
        this.mob.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
    }

    @Override
    public void stop() {
        this.owner = null;
        this.mob.getNavigation().stop();
        this.mob.setPathfindingMalus(BlockPathTypes.WATER, this.oldWaterCost);
    }

    @Override
    public void tick() {
        if (this.owner == null) {
            return;
        }
        this.mob.getLookControl().setLookAt(this.owner, 10.0F, (float) this.mob.getMaxHeadXRot());
        PathNavigation navigation = this.mob.getNavigation();
        if (this.mob.getControlledVehicle() != null) {
            navigation.moveTo(this.owner, this.followSpeed + 0.25);
            Entity entity = this.mob.getControlledVehicle();
            if (entity instanceof Mob mob) {
                mob.getNavigation().moveTo(this.owner, this.followSpeed + 0.25);
            }
        } else if (--this.timeToRecalcPath <= 0) {
            this.timeToRecalcPath = 10;
            if (!this.mob.isLeashed() && !this.mob.isPassenger()) {
                double range = this.owner instanceof Mob ? 32.0 : 16.0;
                boolean flag = this.mob.distanceToSqr(this.owner) >= Mth.square(range);
                if (this.owner instanceof Mob) {
                    flag |= !this.mob.hasLineOfSight(this.owner) && this.mob.distanceToSqr(this.owner) >= Mth.square(8.0);
                } else {
                    flag &= this.canTeleport();
                }
                if (flag) {
                    this.tryToTeleportNearEntity();
                } else {
                    navigation.moveTo(this.owner, this.followSpeed);
                }
            }
        }
    }

    protected boolean canTeleport() {
        return MobsConfig.ServantTeleport.get();
    }

    protected void tryToTeleportNearEntity() {
        BlockPos blockpos = this.owner.blockPosition();
        for (int i = 0; i < 10; ++i) {
            int j = this.getRandomNumber(-3, 3);
            int k = this.getRandomNumber(-1, 1);
            int l = this.getRandomNumber(-3, 3);
            boolean flag = this.tryToTeleportToLocation(blockpos.getX() + j, blockpos.getY() + k, blockpos.getZ() + l);
            if (!flag) {
                continue;
            }
            return;
        }
    }

    protected boolean tryToTeleportToLocation(int x, int y, int z) {
        if (Math.abs((double) x - this.owner.getX()) < 2.0 && Math.abs((double) z - this.owner.getZ()) < 2.0) {
            return false;
        }
        if (!this.isTeleportFriendlyBlock(new BlockPos(x, y, z))) {
            return false;
        }
        this.mob.moveTo((double) x + 0.5, (double) y, (double) z + 0.5, this.mob.getYRot(), this.mob.getXRot());
        this.mob.getNavigation().stop();
        return true;
    }

    protected boolean isTeleportFriendlyBlock(BlockPos pos) {
        BlockPathTypes pathnodetype = WalkNodeEvaluator.getBlockPathTypeStatic(this.mob.level(), pos.mutable());
        if (pathnodetype != BlockPathTypes.WALKABLE) {
            return false;
        }
        BlockState blockstate = this.mob.level().getBlockState(pos.below());
        if (blockstate.getBlock() instanceof LeavesBlock) {
            return false;
        }
        BlockPos blockpos = pos.subtract(this.mob.blockPosition());
        return this.mob.level().noCollision(this.mob, this.mob.getBoundingBox().move(blockpos));
    }

    protected int getRandomNumber(int min, int max) {
        return this.mob.getRandom().nextInt(max - min + 1) + min;
    }
}
