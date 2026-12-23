package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

final class FlyBy {
    private final Fight fight;
    private final LavaChickenEntity boss;
    private LivingEntity target;
    private Vec3 axis;
    private Vec3 wing;
    private Vec3 intercept;
    private Vec3 velocity = Vec3.ZERO;
    private int frame;
    private int direction;
    private int boost;
    private double bank;
    private double lift;

    FlyBy(Fight fight) {
        this.fight = fight;
        this.boss = fight.b;
    }

    void reset() {
        this.target = null;
        this.velocity = Vec3.ZERO;
        this.boost = 0;
        this.frame = 0;
    }

    void accelerate(int ticks) {
        this.boost = Math.max(this.boost, ticks);
    }

    void tick(LivingEntity enemy) {
        double speed;
        Vec3 aim;
        this.boss.getNavigation().stop();
        this.boss.setNoGravity(true);
        this.boss.setXxa(0.0f);
        this.boss.setZza(0.0f);
        this.boss.fallDistance = 0.0f;
        if (this.target != enemy) {
            this.reset();
            this.target = enemy;
            this.direction = this.boss.getRandom().nextBoolean() ? 1 : -1;
            this.axis = Fight.horizontal(enemy.position().subtract(this.boss.position()));
            this.wing = this.axis.yRot((float)((double)this.direction * Math.PI / 2.0));
            this.frame = 12;
            this.lift = 10.0;
            this.bank = 8.0;
        }
        Vec3 here = this.boss.position();
        if (this.frame == 0) {
            this.direction = -this.direction;
            this.axis = Fight.horizontal(enemy.position().subtract(here)).yRot((float)((double)this.direction * 0.48));
            this.wing = this.axis.yRot((float)((double)this.direction * Math.PI / 2.0));
            this.bank = 7.0 + this.boss.getRandom().nextDouble() * 4.0;
            this.lift = 9.0 + this.boss.getRandom().nextDouble() * 5.0;
        }
        if (this.frame <= 23) {
            this.intercept = this.fight.predict(Math.min(5, 35 - this.frame));
        }
        double clearance = Math.max(1.15, Math.min(3.0, (double)enemy.getBbHeight() * 0.68));
        if (this.frame < 12) {
            aim = this.intercept.add(this.axis.scale(-15.0)).add(this.wing.scale(this.bank)).add(0.0, this.lift * 0.75, 0.0);
            speed = 1.74;
        } else if (this.frame < 23) {
            aim = this.intercept.add(this.axis.scale(-12.0)).add(this.wing.scale(-0.8)).add(0.0, this.lift, 0.0);
            speed = 1.6;
        } else if (this.frame < 36) {
            aim = this.intercept.add(0.0, clearance, 0.0);
            speed = 2.25;
            if (here.distanceToSqr(aim) < 5.0) {
                this.frame = 36;
            }
        } else if (this.frame < 44) {
            aim = this.intercept.add(this.axis.scale(16.0)).add(0.0, clearance + 0.5, 0.0);
            speed = 2.35;
        } else {
            aim = this.intercept.add(this.axis.scale(18.0)).add(this.wing.scale(this.bank)).add(0.0, this.lift, 0.0);
            speed = 1.95;
        }
        if (this.boost > 0) {
            --this.boost;
            speed *= 1.18;
        }
        Vec3 delta = aim.subtract(here);
        double remaining = this.frame < 12 ? (double)(12 - this.frame) : (this.frame < 23 ? (double)(23 - this.frame) : (this.frame < 36 ? (double)(36 - this.frame) : (this.frame < 44 ? (double)(44 - this.frame) : (double)(53 - this.frame))));
        double v = Math.min(speed, Math.max(0.84, delta.length() / Math.max(1.0, remaining - 1.0)));
        Vec3 next = this.velocity.lerp(delta.normalize().scale(v), this.frame >= 23 && this.frame < 44 ? 0.65 : 0.39);
        if (next.lengthSqr() < 0.32) {
            next = next.add(this.wing.scale(0.64));
        }
        if (!this.clear(next)) {
            Vec3 lateral = Fight.horizontal(next);
            Vec3[] turns = new Vec3[]{lateral.scale(0.9).add(0.0, 1.25, 0.0), lateral.yRot(1.1f), lateral.yRot(-1.1f), new Vec3(0.0, 1.1, 0.0), lateral.scale(-1.0), new Vec3(0.0, -0.65, 0.0)};
            next = Vec3.ZERO;
            for (Vec3 turn : turns) {
                if (!this.clear(turn)) continue;
                next = turn;
                break;
            }
        }
        if (this.frame == 23 || this.frame == 44) {
            NativeEffects.gust(this.fight, here);
        }
        this.velocity = next;
        this.boss.setDeltaMovement(next);
        this.boss.hasImpulse = true;
        if (next.horizontalDistanceSqr() > 0.01) {
            this.boss.setYBodyRot((float)Math.toDegrees(Math.atan2(-next.x, next.z)));
        }
        this.frame = (this.frame + 1) % 53;
    }

    private boolean clear(Vec3 motion) {
        BlockPos pos = BlockPos.containing((Position)this.boss.position().add(motion));
        return !this.boss.level().isOutsideBuildHeight(pos) && this.boss.level().hasChunkAt(pos) && this.boss.level().getWorldBorder().isWithinBounds(pos) && this.boss.level().noCollision((Entity)this.boss, this.boss.getBoundingBox().expandTowards(motion).deflate(0.01));
    }
}

