package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import net.minecraft.util.Mth;

public class PiglinSquadFollowGoal extends Summoned.FollowOwnerGoal<Summoned> {
    public PiglinSquadFollowGoal(Summoned summoned, double speed, float startDistance, float stopDistance) {
        super(summoned, speed, startDistance, stopDistance);
    }

    @Override
    public boolean canUse() {
        AbstractPiglinServant leader = PiglinSquadHelper.getLeader(this.summonedEntity);
        if (leader != null) {
            if (leader.isSpectator()) {
                return false;
            }
            if (this.summonedEntity.distanceToSqr(leader) < (double) Mth.square(this.startDistance)) {
                return false;
            }
            if (!this.summonedEntity.isFollowing() || this.summonedEntity.isCommanded()) {
                return false;
            }
            if (this.summonedEntity.getTarget() != null) {
                return false;
            }
            if (PiglinSquadHelper.isWoundedOrCrippled(this.summonedEntity)) {
                return false;
            }
            this.owner = leader;
            return true;
        }
        return super.canUse();
    }
}
