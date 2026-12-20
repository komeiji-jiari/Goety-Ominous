package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.endergetic.api.entity.util.EntityItemStackHelper;
import com.teamabnormals.endergetic.common.entity.booflo.ai.BoofloNearestAttackableTargetGoal;
import com.teamabnormals.endergetic.core.registry.EEItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class BoofloAdolescentServant extends BoofloAdolescentSummoned {

    public BoofloAdolescentServant(EntityType<? extends BoofloAdolescentServant> type, Level worldIn) {
        super(type, worldIn);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        EndergeticServantUtil.gateGoal(this.goalSelector, this, RandomStrollGoal.class, true);
        EndergeticServantUtil.gateGoal(this.targetSelector, this, BoofloNearestAttackableTargetGoal.class, true);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        return new ItemStack(EeItems.BOOFLO_SERVANT_SPAWN_EGG.get());
    }

    @Override
    public LivingEntity growUp() {
        if (this.isAlive()) {
            this.spawnAtLocation(EEItems.BOOFLO_HIDE.get(), 1);
            BoofloServant booflo = EeEntityRegistry.BOOFLO_SERVANT.get().create(this.level());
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
                booflo.wasBred = this.wasBred;
                booflo.setHealth(booflo.getMaxHealth());
                EndergeticServantUtil.copyServant(this, booflo);
                this.level().addFreshEntity(booflo);
                this.discard();
                return booflo;
            }
        }
        return this;
    }

    @Override
    public LivingEntity growDown() {
        if (this.isAlive()) {
            BoofloBabyServant boofloBaby = EeEntityRegistry.BOOFLO_BABY_SERVANT.get().create(this.level());
            if (boofloBaby != null) {
                boofloBaby.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                if (this.hasCustomName()) {
                    boofloBaby.setCustomName(this.getCustomName());
                    boofloBaby.setCustomNameVisible(this.isCustomNameVisible());
                }
                if (this.isLeashed()) {
                    boofloBaby.setLeashedTo(this.getLeashHolder(), true);
                    this.dropLeash(true, false);
                }
                if (this.getVehicle() != null) {
                    boofloBaby.startRiding(this.getVehicle());
                }
                boofloBaby.wasBred = this.wasBred;
                boofloBaby.setHealth(boofloBaby.getMaxHealth());
                EndergeticServantUtil.copyServant(this, boofloBaby);
                this.level().addFreshEntity(boofloBaby);
                this.discard();
                return boofloBaby;
            }
        }
        return this;
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (EndergeticServantUtil.isBoofloSpawnEgg(itemstack)) {
            if (!this.level().isClientSide) {
                BoofloBabyServant baby = EeEntityRegistry.BOOFLO_BABY_SERVANT.get().create(this.level());
                if (baby != null) {
                    baby.setGrowingAge(-24000);
                    baby.moveTo(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
                    EndergeticServantUtil.copyServant(this, baby);
                    this.level().addFreshEntity(baby);
                    if (itemstack.hasCustomHoverName()) {
                        baby.setCustomName(itemstack.getHoverName());
                    }
                }
                EntityItemStackHelper.consumeItemFromStack(player, itemstack);
            }
            return InteractionResult.PASS;
        }
        return super.mobInteract(player, hand);
    }
}
