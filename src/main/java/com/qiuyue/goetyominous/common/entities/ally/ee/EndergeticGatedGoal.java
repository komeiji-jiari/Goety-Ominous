package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class EndergeticGatedGoal<T extends Mob & IServant> extends Goal {

    private final T mob;
    private final Goal goal;
    private final boolean wildernessOnly;

    public EndergeticGatedGoal(T mob, Goal goal, boolean wildernessOnly) {
        this.mob = mob;
        this.goal = goal;
        this.wildernessOnly = wildernessOnly;
        this.setFlags(EnumSet.copyOf(goal.getFlags()));
    }

    private boolean allowed() {
        return !this.wildernessOnly || this.mob.getTrueOwner() == null || this.mob.isWandering();
    }

    @Override
    public boolean canUse() {
        return this.allowed() && this.goal.canUse();
    }

    @Override
    public boolean canContinueToUse() {
        return this.allowed() && this.goal.canContinueToUse();
    }

    @Override
    public boolean isInterruptable() {
        return this.goal.isInterruptable();
    }

    @Override
    public void start() {
        this.goal.start();
    }

    @Override
    public void stop() {
        this.goal.stop();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return this.goal.requiresUpdateEveryTick();
    }

    @Override
    public void tick() {
        this.goal.tick();
    }
}
