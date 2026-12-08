package com.qiuyue.goetyominous.client.scope;

import com.mojang.blaze3d.systems.RenderSystem;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class SniperScopeOverlay {

    private static final ResourceLocation SCOPE_TEXTURE =
            new ResourceLocation("textures/misc/spyglass_scope.png");
    private static float scopeScale = 0.5F;

    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAbove(VanillaGuiOverlay.PORTAL.id(), "sniper_scope", SniperScopeOverlay::render);
    }

    private static void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int screenWidth, int screenHeight) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui || !SniperScopeClient.isScoped()) {
            scopeScale = 0.5F;
            return;
        }
        scopeScale = Mth.lerp(SniperScopeClient.getScopeLerpFactor() * minecraft.getFrameTime(), scopeScale, 1.125F);
        float srcWidth = Math.min(screenWidth, screenHeight);
        float ratio = Math.min((float) screenWidth / srcWidth, (float) screenHeight / srcWidth) * scopeScale;
        int width = Mth.floor(srcWidth * ratio);
        int height = Mth.floor(srcWidth * ratio);
        int left = (screenWidth - width) / 2;
        int top = (screenHeight - height) / 2;
        int right = left + width;
        int bottom = top + height;
        RenderSystem.enableBlend();
        graphics.blit(SCOPE_TEXTURE, left, top, -90, 0.0F, 0.0F, width, height, width, height);
        RenderSystem.disableBlend();
        graphics.fill(RenderType.gui(), 0, bottom, screenWidth, screenHeight, -90, 0xFF000000);
        graphics.fill(RenderType.gui(), 0, 0, screenWidth, top, -90, 0xFF000000);
        graphics.fill(RenderType.gui(), 0, top, left, bottom, -90, 0xFF000000);
        graphics.fill(RenderType.gui(), right, top, screenWidth, bottom, -90, 0xFF000000);
    }

    private SniperScopeOverlay() {
    }
}
