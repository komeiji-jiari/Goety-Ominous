package com.qiuyue.goetyominous.client.mixin;

import com.qiuyue.goetyominous.client.scope.SniperScopeClient;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MouseHandler.class)
public class SniperScopeMouseHandlerMixin {

    @Redirect(method = "turnPlayer",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void goetyominous$scopedTurn(LocalPlayer player, double yRot, double xRot) {
        if (SniperScopeClient.isScoped()) {
            player.turn(yRot * 0.125D, xRot * 0.125D);
        } else {
            player.turn(yRot, xRot);
        }
    }
}
