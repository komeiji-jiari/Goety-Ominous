package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;

final class Footwork {
    private final LavaChickenEntity boss;
    private int sight;
    private int strafe = -1;
    private boolean clockwise;
    private boolean backwards;
    private LivingEntity target;

    Footwork(LavaChickenEntity boss) {
        this.boss = boss;
    }

    static GroundPathNavigation navigation(LavaChickenEntity chicken, Level level) {
        return new GroundPathNavigation((Mob)chicken, level){

            protected PathFinder createPathFinder(int maxNodes) {
                this.nodeEvaluator = new WalkNodeEvaluator(){

                    public BlockPathTypes getBlockPathType(BlockGetter world, int x, int y, int z) {
                        BlockPos pos;
                        BlockPathTypes type = super.getBlockPathType(world, x, y, z);
                        if ((type == BlockPathTypes.DANGER_FIRE || type == BlockPathTypes.DAMAGE_FIRE) && world.getBlockState(pos = new BlockPos(x, y, z)).getCollisionShape(world, pos).isEmpty() && world.getFluidState(pos).isEmpty() && world.getBlockState(pos.below()).isFaceSturdy(world, pos.below(), Direction.UP)) {
                            return BlockPathTypes.WALKABLE;
                        }
                        return type;
                    }
                };
                this.nodeEvaluator.setCanPassDoors(true);
                return new PathFinder(this.nodeEvaluator, maxNodes);
            }
        };
    }

    void stop() {
        this.target = null;
        this.sight = 0;
        this.strafe = -1;
        this.boss.getNavigation().stop();
        this.boss.getMoveControl().strafe(0.0f, 0.0f);
        this.boss.setXxa(0.0f);
        this.boss.setZza(0.0f);
    }

    void tick(LivingEntity enemy) {
        boolean sees;
        if (this.boss.isNoGravity() || this.boss.inTail()) {
            this.stop();
            return;
        }
        if (this.target != enemy) {
            this.target = enemy;
            this.sight = 0;
            this.strafe = -1;
        }
        if ((sees = this.boss.getSensing().hasLineOfSight((Entity)enemy)) != this.sight > 0) {
            this.sight = 0;
        }
        this.sight += sees ? 1 : -1;
        double d2 = this.boss.distanceToSqr((Entity)enemy);
        if (d2 > 225.0 || this.sight < 20) {
            this.boss.getNavigation().moveTo((Entity)enemy, 1.0);
            this.strafe = -1;
            return;
        }
        this.boss.getNavigation().stop();
        if (++this.strafe >= 20) {
            if (this.boss.getRandom().nextFloat() < 0.3f) {
                boolean bl = this.clockwise = !this.clockwise;
            }
            if (this.boss.getRandom().nextFloat() < 0.3f) {
                this.backwards = !this.backwards;
            }
            this.strafe = 0;
        }
        if (d2 > 168.75) {
            this.backwards = false;
        } else if (d2 < 56.25) {
            this.backwards = true;
        }
        this.boss.getMoveControl().strafe(this.backwards ? -0.5f : 0.5f, this.clockwise ? 0.5f : -0.5f);
    }
}

