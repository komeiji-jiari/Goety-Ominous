package com.qiuyue.goetyominous.client.events;

import com.Polarice3.Goety.client.events.BossBarEvent;
import com.Polarice3.Goety.common.entities.ally.Doppelganger;
import com.Polarice3.Goety.config.MainConfig;
import com.mojang.blaze3d.systems.RenderSystem;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.hostile.lavachicken.LavaChickenEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT)
public final class LavaChickenClientEvents {
    private static final ResourceLocation FRAME = new ResourceLocation("goety", "textures/gui/boss_bar.png");
    private static final ResourceLocation FILL = new ResourceLocation("goety", "textures/gui/boss_bar_1.png");
    private static final ResourceLocation HURT = new ResourceLocation("goety", "textures/gui/boss_bar_hurt.png");

    private LavaChickenClientEvents() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void renderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        if (!MainConfig.SpecialBossBar.get()) {
            return;
        }
        Mob boss = BossBarEvent.BOSS_BARS.get(event.getBossEvent().getId());
        if (!(boss instanceof LavaChickenEntity lavaChicken)) {
            return;
        }
        event.setCanceled(true);
        Minecraft minecraft = Minecraft.getInstance();
        GuiGraphics graphics = event.getGuiGraphics();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int x = screenWidth / 2 - 100;
        int y = event.getY();
        float partial = event.getPartialTick();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        float percent = event.getBossEvent().getProgress();
        int fillWidth = (int) (percent * 182.0F);
        int offset = (int) (((float) lavaChicken.tickCount + partial) % 364.0F);
        if (percent <= 0.25F) {
            offset = (int) (((float) lavaChicken.tickCount + partial) * 4.0F % 364.0F);
        } else if (percent <= 0.5F) {
            offset = (int) (((float) lavaChicken.tickCount + partial) * 2.0F % 364.0F);
        }
        if (fillWidth > 0) {
            graphics.blit(FILL, x + 9, y + 4, (float) offset, 0.0F, fillWidth, 8, 364, 64);
            if (lavaChicken.hurtTime >= 5) {
                int shake = lavaChicken.getRandom().nextInt(lavaChicken.hurtTime);
                int damage = lavaChicken.getRandom().nextInt(lavaChicken.hurtTime);
                graphics.blit(HURT, x + 9, y + 4, (float) shake, (float) damage, fillWidth, 8, 256, 256);
            }
        }
        graphics.blit(FRAME, x, y, 0.0F, 0.0F, 200, 16, 256, 256);
        Component name = event.getBossEvent().getName();
        int nameWidth = minecraft.font.width(name);
        graphics.drawString(minecraft.font, name, screenWidth / 2 - nameWidth / 2, y - 9, 0xFFFFFF);
        if (y < minecraft.getWindow().getGuiScaledHeight() / 3) {
            event.setIncrement(21);
        }
    }

    @SubscribeEvent
    public static void renderEcho(RenderLivingEvent.Pre<?, ?> event) {
        if (!(event.getEntity() instanceof Doppelganger mirror)) {
            return;
        }
        if (!(mirror.getTrueOwner() instanceof LavaChickenEntity owner)) {
            return;
        }
        EntityRenderer renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(owner);
        event.setCanceled(true);
        renderer.render(owner, mirror.getYRot(), event.getPartialTick(), event.getPoseStack(),
                event.getMultiBufferSource(), event.getPackedLight());
    }
}
