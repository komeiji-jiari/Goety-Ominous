package com.qiuyue.goetyominous.client;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class RecoilClientHandler {

    private static final float STEP = 0.3F;
    private static float pendingPitch;

    private RecoilClientHandler() {
    }

    public static void apply(float pitch) {
        pendingPitch += pitch;
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || pendingPitch == 0.0F) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            pendingPitch = 0.0F;
            return;
        }
        float step = pendingPitch * STEP;
        if (Math.abs(step) < 0.1F) {
            step = pendingPitch;
        }
        player.setXRot(player.getXRot() - step);
        pendingPitch -= step;
    }
}
