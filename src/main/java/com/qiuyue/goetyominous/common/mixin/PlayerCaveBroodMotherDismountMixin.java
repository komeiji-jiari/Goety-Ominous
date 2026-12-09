package com.qiuyue.goetyominous.common.mixin;

import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractCaveBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousWebBroodMother;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerCaveBroodMotherDismountMixin {

    @Inject(method = "wantsToStopRiding", at = @At("HEAD"), cancellable = true, require = 1)
    private void goetyominous$blockGrabDismount(CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player) (Object) this;
        if (player.getVehicle() instanceof AbstractCaveBroodMother cave && cave.isGrabbingPassenger(player)) {
            cir.setReturnValue(false);
        } else if (player.getVehicle() instanceof OminousWebBroodMother web && web.isGrabbingPassenger(player)) {
            cir.setReturnValue(false);
        }
    }
}
