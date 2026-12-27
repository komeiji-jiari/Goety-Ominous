package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadHelper;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Summoned.class)
public abstract class SummonedPiglinSquadJoinMixin {
    @Inject(method = "setCommandPosEntity", at = @At("HEAD"), cancellable = true, remap = false)
    private void goetyominous$piglinSquadJoin(LivingEntity living, CallbackInfo ci) {
        Summoned self = (Summoned) (Object) this;
        if (PiglinSquadHelper.isExternalEligible(self) && PiglinSquadHelper.tryJoinFromCommand(self, living, false)) {
            ci.cancel();
        }
    }
}
