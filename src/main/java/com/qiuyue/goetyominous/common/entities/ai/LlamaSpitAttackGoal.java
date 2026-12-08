package com.qiuyue.goetyominous.common.entities.ai;

import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.SupportType;

import java.util.EnumSet;

public class LlamaSpitAttackGoal extends Goal {
    private final DarkLlamaServant mob;
    private final double speedModifier;
    private final int attackIntervalMin;
    private final int attackIntervalMax;
    private final float attackRadius;
    private final float attackRadiusSqr;
    private LivingEntity target;
    private int attackTime = -1;
    private int seeTime;

    public LlamaSpitAttackGoal(DarkLlamaServant mob, double speedModifier, int attackInterval, float attackRadius) {
        this(mob, speedModifier, attackInterval, attackInterval, attackRadius);
    }

    public LlamaSpitAttackGoal(DarkLlamaServant mob, double speedModifier, int attackIntervalMin,
            int attackIntervalMax, float attackRadius) {
        this.mob = mob;
        this.speedModifier = speedModifier;
        this.attackIntervalMin = attackIntervalMin;
        this.attackIntervalMax = attackIntervalMax;
        this.attackRadius = attackRadius;
        this.attackRadiusSqr = attackRadius * attackRadius;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity living = this.mob.getTarget();
        if (living == null || !living.isAlive()) {
            return false;
        }
        this.target = living;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return this.canUse() || this.target != null && this.target.isAlive() && !this.mob.getNavigation().isDone();
    }

    @Override
    public void stop() {
        this.target = null;
        this.seeTime = 0;
        this.attackTime = -1;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (this.target == null) {
            return;
        }
        double distSqr = this.mob.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
        boolean canSee = this.mob.getSensing().hasLineOfSight(this.target);
        this.seeTime = canSee ? this.seeTime + 1 : 0;
        if (distSqr > this.attackRadiusSqr || this.seeTime < 5) {
            this.mob.getNavigation().moveTo(this.target, this.speedModifier);
        } else {
            this.mob.getNavigation().stop();
            if (distSqr <= 196.0D && this.mob.getBlockStateOn().isFaceSturdy(this.mob.level(),
                    this.mob.blockPosition(), Direction.UP, SupportType.CENTER)) {
                this.mob.getMoveControl().strafe(-3.0F, 0.0F);
            }
        }
        this.mob.getLookControl().setLookAt(this.target, 30.0F, 30.0F);
        if (--this.attackTime == 0) {
            if (!canSee) {
                return;
            }
            float spread = (float) Math.sqrt(distSqr) / this.attackRadius;
            float velocity = Mth.clamp(spread, 0.1F, 1.0F);
            this.mob.performRangedAttack(this.target, velocity);
            this.attackTime = Mth.floor(spread * (float) (this.attackIntervalMax - this.attackIntervalMin)
                    + (float) this.attackIntervalMin);
        } else if (this.attackTime < 0) {
            this.attackTime = Mth.floor(Mth.lerp(Math.sqrt(distSqr) / (double) this.attackRadius,
                    this.attackIntervalMin, this.attackIntervalMax));
        }
    }
}
