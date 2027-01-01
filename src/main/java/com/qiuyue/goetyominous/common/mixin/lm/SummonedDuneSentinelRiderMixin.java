package com.qiuyue.goetyominous.common.mixin.lm;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import com.qiuyue.goetyominous.compat.mod.LegendaryMonstersCompat;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.vehicle.Boat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Summoned.class)
public abstract class SummonedDuneSentinelRiderMixin {
    @Inject(method = "isStaying", at = @At("HEAD"), cancellable = true, remap = false, require = 1)
    private void goetyominous$isStayingDuneSentinelRider(CallbackInfoReturnable<Boolean> cir) {
        Summoned self = (Summoned) (Object) this;
        if (LegendaryMonstersCompat.isLegendaryMonstersLoaded() && self.getControllingPassenger() instanceof DuneSentinelServant) {
            cir.setReturnValue(((SummonedFlagInvoker) self).goetyominous$getFlag(2) && !self.isCommanded());
        }
    }

    @Inject(method = "updateControlFlags", at = @At("HEAD"), cancellable = true, require = 1)
    private void goetyominous$updateControlFlagsDuneSentinelRider(CallbackInfo ci) {
        Summoned self = (Summoned) (Object) this;
        if (LegendaryMonstersCompat.isLegendaryMonstersLoaded() && self.getControllingPassenger() instanceof DuneSentinelServant) {
            self.goalSelector.setControlFlag(Goal.Flag.MOVE, true);
            self.goalSelector.setControlFlag(Goal.Flag.JUMP, !(self.getVehicle() instanceof Boat));
            self.goalSelector.setControlFlag(Goal.Flag.LOOK, true);
            self.goalSelector.setControlFlag(Goal.Flag.TARGET, true);
            ci.cancel();
        }
    }
}
