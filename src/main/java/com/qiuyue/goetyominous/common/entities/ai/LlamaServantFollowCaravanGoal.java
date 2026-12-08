package com.qiuyue.goetyominous.common.entities.ai;

import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.List;

public class LlamaServantFollowCaravanGoal extends Goal {
    private final DarkLlamaServant llama;
    private double speedModifier;
    private int distCheckCounter;

    public LlamaServantFollowCaravanGoal(DarkLlamaServant llama, double speedModifier) {
        this.llama = llama;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.llama.isLeashed() || this.llama.inCaravan()) {
            return false;
        }
        List<DarkLlamaServant> list = this.llama.level().getEntitiesOfClass(DarkLlamaServant.class,
                this.llama.getBoundingBox().inflate(9.0D, 4.0D, 9.0D));
        DarkLlamaServant head = null;
        double best = Double.MAX_VALUE;
        for (DarkLlamaServant other : list) {
            if (!other.inCaravan() || other.hasCaravanTail()) {
                continue;
            }
            double distance = this.llama.distanceToSqr(other);
            if (distance > best) {
                continue;
            }
            best = distance;
            head = other;
        }
        if (head == null) {
            for (DarkLlamaServant other : list) {
                if (!isOwnerLeashed(other) || other.hasCaravanTail()) {
                    continue;
                }
                double distance = this.llama.distanceToSqr(other);
                if (distance > best) {
                    continue;
                }
                best = distance;
                head = other;
            }
        }
        if (head == null) {
            return false;
        }
        if (best < 4.0D) {
            return false;
        }
        if (!isOwnerLeashed(head) && !this.firstIsLeashed(head, 1)) {
            return false;
        }
        this.llama.joinCaravan(head);
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        if (!(this.llama.inCaravan() && this.llama.getCaravanHead().isAlive()
                && this.firstIsLeashed(this.llama, 0))) {
            return false;
        }
        double distance = this.llama.distanceToSqr(this.llama.getCaravanHead());
        if (distance > 676.0D) {
            if (this.speedModifier <= 3.0D) {
                this.speedModifier *= 1.2D;
                this.distCheckCounter = reducedTickDelay(40);
                return true;
            }
            if (this.distCheckCounter == 0) {
                return false;
            }
        }
        if (this.distCheckCounter > 0) {
            --this.distCheckCounter;
        }
        return true;
    }

    @Override
    public void stop() {
        this.llama.leaveCaravan();
        this.speedModifier = 2.1D;
    }

    @Override
    public void tick() {
        if (!this.llama.inCaravan()) {
            return;
        }
        if (this.llama.getLeashHolder() instanceof LeashFenceKnotEntity) {
            return;
        }
        DarkLlamaServant head = this.llama.getCaravanHead();
        double distance = this.llama.distanceTo(head);
        Vec3 vec = new Vec3(head.getX() - this.llama.getX(), head.getY() - this.llama.getY(),
                head.getZ() - this.llama.getZ()).normalize().scale(Math.max(distance - 2.0D, 0.0D));
        this.llama.getNavigation().moveTo(this.llama.getX() + vec.x, this.llama.getY() + vec.y,
                this.llama.getZ() + vec.z, this.speedModifier);
    }

    private boolean firstIsLeashed(DarkLlamaServant llama, int depth) {
        if (depth > 8) {
            return false;
        }
        if (llama.inCaravan()) {
            if (isOwnerLeashed(llama.getCaravanHead())) {
                return true;
            }
            return this.firstIsLeashed(llama.getCaravanHead(), depth + 1);
        }
        return false;
    }

    private static boolean isOwnerLeashed(DarkLlamaServant llama) {
        Entity holder = llama.getLeashHolder();
        if (holder instanceof LeashFenceKnotEntity) {
            return true;
        }
        return holder instanceof Player player && player == llama.getTrueOwner();
    }
}
