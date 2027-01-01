package com.qiuyue.goetyominous.common.entities.ally.lm.goals;

import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

public class BigCannonShootGoal extends Goal {
    private final DuneSentinelServant entity;
    private LivingEntity target;
    private int attackCooldown = 0;
    private int animationCooldown = 0;

    public BigCannonShootGoal(DuneSentinelServant entity) {
        this.entity = entity;
    }

    @Override
    public boolean canUse() {
        this.target = this.entity.getTarget();
        return this.target != null && this.target.isAlive() && !this.entity.isAttacking();
    }

    @Override
    public void start() {
        this.entity.setShooting(true);
        this.attackCooldown = 0;
        this.animationCooldown = 0;
    }

    @Override
    public void stop() {
        this.entity.setShooting(false);
        this.attackCooldown = 0;
        this.animationCooldown = 0;
    }

    @Override
    public void tick() {
        if (this.target == null || !this.target.isAlive()) {
            return;
        }
        double distanceToTarget = this.entity.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
        if (distanceToTarget < 900.0) {
            if (this.attackCooldown <= 0 && this.animationCooldown >= 2 && this.entity.canShoot()) {
                this.entity.performRangedAttack(this.target, 1.0F);
                this.attackCooldown = 17;
                this.animationCooldown = 0;
            } else {
                --this.attackCooldown;
                if (this.entity.isShooting()) {
                    ++this.animationCooldown;
                }
            }
        }
        this.entity.getLookControl().setLookAt(this.target, 30.0F, 30.0F);
    }
}
