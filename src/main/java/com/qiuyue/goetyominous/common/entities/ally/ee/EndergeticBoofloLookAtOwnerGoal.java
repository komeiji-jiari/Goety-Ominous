package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.teamabnormals.endergetic.common.entity.booflo.Booflo;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import javax.annotation.Nullable;
import java.util.EnumSet;

public class EndergeticBoofloLookAtOwnerGoal extends Goal {

    private final BoofloSummoned booflo;
    @Nullable
    private LivingEntity owner;

    public EndergeticBoofloLookAtOwnerGoal(BoofloSummoned booflo) {
        this.booflo = booflo;
        this.setFlags(EnumSet.of(Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity owner = this.booflo.getTrueOwner();
        if (owner == null || !owner.isAlive() || owner.isSpectator()) {
            return false;
        }
        if (this.booflo.getTarget() != null) {
            return false;
        }
        if (this.booflo.distanceToSqr(owner) > (double) Mth.square(10.0F)) {
            return false;
        }
        this.owner = owner;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.owner == null || this.booflo.getTrueOwner() != this.owner) {
            return false;
        }
        if (!this.owner.isAlive() || this.owner.isSpectator()) {
            return false;
        }
        if (this.booflo.getTarget() != null) {
            return false;
        }
        return this.booflo.distanceToSqr(this.owner) <= (double) Mth.square(10.0F);
    }

    @Override
    public void stop() {
        this.owner = null;
    }

    @Override
    public void tick() {
        if (this.owner == null) {
            return;
        }
        this.booflo.getLookControl().setLookAt(this.owner, 10.0F, (float) this.booflo.getMaxHeadXRot());
        if (this.booflo.getMoveControl() instanceof Booflo.GroundMoveHelperController ground) {
            double dx = this.owner.getX() - this.booflo.getX();
            double dz = this.owner.getZ() - this.booflo.getZ();
            float angle = (float) (Mth.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F;
            ground.setDirection(angle, false);
        }
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }
}
