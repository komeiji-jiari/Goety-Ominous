package com.qiuyue.goetyominous.client.mixin;

import com.qiuyue.goetyominous.client.scope.SniperScopeClient;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(GameRenderer.class)
public class SniperScopeFovSpeedMixin {

    @ModifyConstant(method = "tickFov", constant = @Constant(floatValue = 0.5F))
    private float goetyominous$scopeFovSpeed(float original) {
        return SniperScopeClient.getScopeLerpFactor();
    }
}
