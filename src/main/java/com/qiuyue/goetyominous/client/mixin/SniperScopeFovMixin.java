package com.qiuyue.goetyominous.client.mixin;

import com.qiuyue.goetyominous.client.scope.SniperScopeClient;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public class SniperScopeFovMixin {

    @Inject(method = "getFieldOfViewModifier", at = @At("HEAD"), cancellable = true)
    private void goetyominous$scopeFov(CallbackInfoReturnable<Float> cir) {
        if (SniperScopeClient.isScoped()) {
            cir.setReturnValue(0.125F);
        }
    }
}
