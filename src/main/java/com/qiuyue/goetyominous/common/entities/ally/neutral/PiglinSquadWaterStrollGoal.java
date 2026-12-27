package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class PiglinSquadWaterStrollGoal extends WaterAvoidingRandomStrollGoal {
    public PiglinSquadWaterStrollGoal(PathfinderMob mob, double speedModifier) {
        super(mob, speedModifier);
    }

    @Override
    protected @Nullable Vec3 getPosition() {
        if (this.mob instanceof Summoned summoned) {
            AbstractPiglinServant leader = PiglinSquadHelper.getLeader(summoned);
            if (leader != null) {
                if (this.mob.isInWaterOrBubble()) {
                    Vec3 vec3 = LandRandomPos.getPos(this.mob, 15, 7);
                    return vec3 == null ? super.getPosition() : vec3;
                }
                Vec3 vec3 = null;
                for (int i = 0; i < 10; ++i) {
                    BlockPos blockPos = leader.blockPosition().offset(
                            this.mob.getRandom().nextIntBetweenInclusive(-8, 8),
                            this.mob.getRandom().nextIntBetweenInclusive(-4, 4),
                            this.mob.getRandom().nextIntBetweenInclusive(-8, 8));
                    BlockPos blockPos1 = LandRandomPos.movePosUpOutOfSolid(this.mob, blockPos);
                    if (blockPos1 != null) {
                        vec3 = Vec3.atBottomCenterOf(blockPos1);
                        break;
                    }
                }
                return vec3;
            }
        }
        return super.getPosition();
    }
}
