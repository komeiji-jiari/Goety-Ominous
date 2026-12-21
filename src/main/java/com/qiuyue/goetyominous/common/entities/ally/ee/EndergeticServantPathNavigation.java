package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.teamabnormals.endergetic.api.entity.pathfinding.EndergeticFlyingNodeProcessor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathFinder;

public class EndergeticServantPathNavigation extends FlyingPathNavigation {

    private final boolean airOnly;

    public EndergeticServantPathNavigation(Mob mob, Level level, boolean airOnly) {
        super(mob, level);
        this.airOnly = airOnly;
    }

    @Override
    protected PathFinder createPathFinder(int maxNodes) {
        this.nodeEvaluator = new EndergeticFlyingNodeProcessor();
        return new PathFinder(this.nodeEvaluator, maxNodes);
    }

    @Override
    public boolean isStableDestination(BlockPos pos) {
        return this.airOnly ? this.level.isEmptyBlock(pos) : !this.mob.onGround();
    }
}
