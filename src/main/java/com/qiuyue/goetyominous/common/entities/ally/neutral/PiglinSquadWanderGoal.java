package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class PiglinSquadWanderGoal<T extends PathfinderMob & IServant> extends Summoned.WanderGoal<T> {
    public PiglinSquadWanderGoal(T entity, double speedModifier) {
        super(entity, speedModifier);
    }

    public PiglinSquadWanderGoal(T entity, double speedModifier, float probability) {
        super(entity, speedModifier, probability);
    }

    public PiglinSquadWanderGoal(T entity, double speedModifier, int interval, float probability) {
        super(entity, speedModifier, interval, probability);
    }

    @Override
    protected @Nullable Vec3 getPosition() {
        if (this.summonedEntity instanceof Summoned summoned) {
            AbstractPiglinServant leader = PiglinSquadHelper.getLeader(summoned);
            if (leader != null) {
                if (this.summonedEntity.isInWaterOrBubble()) {
                    Vec3 vec3 = this.landRandomPos(15, 7);
                    return vec3 == null ? this.defaultRandomPos() : vec3;
                }
                Vec3 vec3 = null;
                for (int i = 0; i < 10; ++i) {
                    BlockPos blockPos = leader.blockPosition().offset(
                            this.summonedEntity.getRandom().nextIntBetweenInclusive(-8, 8),
                            this.summonedEntity.getRandom().nextIntBetweenInclusive(-4, 4),
                            this.summonedEntity.getRandom().nextIntBetweenInclusive(-8, 8));
                    BlockPos blockPos1 = LandRandomPos.movePosUpOutOfSolid(this.summonedEntity, blockPos);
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
