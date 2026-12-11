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

    private static final double DECAY_PER_SECOND = -Math.log(0.7D) * 20.0D;
    private static final int RISE_FRAMES = 3;
    private static float pendingPitch;
    private static int riseFrames;
    private static long lastNanos;

    private RecoilClientHandler() {
    }

    public static void apply(float pitch) {
        pendingPitch += pitch;
        riseFrames = RISE_FRAMES;
    }

    @SubscribeEvent
    public static void onRenderTick(TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        long now = System.nanoTime();
        long previous = lastNanos;
        lastNanos = now;
        if (pendingPitch == 0.0F) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            pendingPitch = 0.0F;
            riseFrames = 0;
            return;
        }
        double dt = previous == 0L ? 0.0D : Math.min(0.1D, (now - previous) * 1.0E-9D);
        if (dt <= 0.0D) {
            return;
        }
        float nextPitch = (float) (pendingPitch * Math.exp(-DECAY_PER_SECOND * dt));
        float step = pendingPitch - nextPitch;
        if (riseFrames > 0) {
            --riseFrames;
            step *= 1.0F / RISE_FRAMES;
            nextPitch = pendingPitch - step;
        }
        if (Math.abs(nextPitch) < 0.01F) {
            step = pendingPitch;
            nextPitch = 0.0F;
            riseFrames = 0;
        }
        player.setXRot(player.getXRot() - step);
        pendingPitch = nextPitch;
    }
}
