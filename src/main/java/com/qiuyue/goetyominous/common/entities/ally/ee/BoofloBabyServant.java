package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BabyFollowParentGoal;
import com.teamabnormals.endergetic.core.registry.EEItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class BoofloBabyServant extends BoofloBabySummoned {

    public BoofloBabyServant(EntityType<? extends BoofloBabyServant> type, Level worldIn) {
        super(type, worldIn);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        EndergeticServantUtil.gateGoal(this.goalSelector, this, BabyFollowParentGoal.class, true);
        EndergeticServantUtil.gateGoal(this.goalSelector, this, RandomStrollGoal.class, true);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(EeItems.BOOFLO_SERVANT_SPAWN_EGG.get());
    }

    @Override
    public LivingEntity growUp() {
        if (this.isAlive()) {
            this.spawnAtLocation(EEItems.BOOFLO_HIDE.get(), 1);
            BoofloAdolescentServant booflo = EeEntityRegistry.BOOFLO_ADOLESCENT_SERVANT.get().create(this.level());
            if (booflo != null) {
                booflo.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                if (this.hasCustomName()) {
                    booflo.setCustomName(this.getCustomName());
                    booflo.setCustomNameVisible(this.isCustomNameVisible());
                }
                if (this.isLeashed()) {
                    booflo.setLeashedTo(this.getLeashHolder(), true);
                    this.dropLeash(true, false);
                }
                if (this.getVehicle() != null) {
                    booflo.startRiding(this.getVehicle());
                }
                booflo.setHealth(booflo.getMaxHealth());
                booflo.setGrowingAge(-24000);
                booflo.wasBred = this.wasBred;
                EndergeticServantUtil.copyServant(this, booflo);
                this.level().addFreshEntity(booflo);
                this.discard();
                return booflo;
            }
        }
        return this;
    }
}
