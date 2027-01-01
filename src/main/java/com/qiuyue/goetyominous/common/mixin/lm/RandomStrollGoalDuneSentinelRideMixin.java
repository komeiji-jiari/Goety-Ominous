package com.qiuyue.goetyominous.common.mixin.lm;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import com.qiuyue.goetyominous.compat.mod.LegendaryMonstersCompat;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RandomStrollGoal.class)
public abstract class RandomStrollGoalDuneSentinelRideMixin {

    @WrapOperation(method = "canUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/PathfinderMob;isVehicle()Z"), require = 1)
    private boolean goetyominous$canUseVehicle(PathfinderMob mob, Operation<Boolean> original) {
        if (LegendaryMonstersCompat.isLegendaryMonstersLoaded() && mob.getFirstPassenger() instanceof DuneSentinelServant) {
            return false;
        }
        return original.call(mob);
    }

    @WrapOperation(method = "canContinueToUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/PathfinderMob;isVehicle()Z"), require = 1)
    private boolean goetyominous$canContinueToUseVehicle(PathfinderMob mob, Operation<Boolean> original) {
        if (LegendaryMonstersCompat.isLegendaryMonstersLoaded() && mob.getFirstPassenger() instanceof DuneSentinelServant) {
            return false;
        }
        return original.call(mob);
    }
}
