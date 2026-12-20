package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.ally.IServant;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugAttachToHiveGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugBoostGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugCreateItemGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugDescentGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugPollinateGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugRestOnHiveGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugTeleportToBudGoal;
import com.teamabnormals.endergetic.common.entity.puffbug.ai.PuffBugTeleportToRestGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class PuffBugServant extends PuffBugSummoned {

    public PuffBugServant(EntityType<? extends PuffBugServant> type, Level worldIn) {
        super(type, worldIn);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugRestOnHiveGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugAttachToHiveGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugCreateItemGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugTeleportToRestGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugPollinateGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugDescentGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugTeleportToBudGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, FollowParentGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, PuffBugBoostGoal.class, true);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(EeItems.PUFF_BUG_SERVANT_SPAWN_EGG.get());
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        PuffBugServant baby = EeEntityRegistry.PUFF_BUG_SERVANT.get().create(level);
        if (baby != null) {
            if (this.getOwnerId() == null && otherParent instanceof IServant other) {
                EndergeticServantUtil.copyServant(other, baby);
            } else {
                EndergeticServantUtil.copyServant(this, baby);
            }
        }
        return baby;
    }
}
