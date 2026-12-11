package com.qiuyue.goetyominous.client.scope;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT)
public final class SniperScopeRecoil {

    private static final float RECOIL_PITCH = 1.2F;
    private static final float RECOIL_YAW = 0.6F;
    private static final float EXPLOSIVE_MULTIPLIER = 1.4F;
    private static final double DECAY_PER_SECOND = -Math.log(0.75D) * 20.0D;
    private static final int RISE_FRAMES = 3;
    private static float appliedPitch;
    private static float appliedYaw;
    private static float risePitch;
    private static float riseYaw;
    private static int riseFrames;
    private static long lastNanos;

    public static void kick(boolean explosive) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        float strength = explosive ? EXPLOSIVE_MULTIPLIER : 1.0F;
        risePitch += RECOIL_PITCH * strength;
        riseYaw += (player.getRandom().nextFloat() - 0.5F) * RECOIL_YAW * strength;
        riseFrames = RISE_FRAMES;
    }

    public static void reset() {
        appliedPitch = 0.0F;
        appliedYaw = 0.0F;
        risePitch = 0.0F;
        riseYaw = 0.0F;
        riseFrames = 0;
        lastNanos = 0L;
    }

    @SubscribeEvent
    public static void onRenderTick(TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        long now = System.nanoTime();
        long previous = lastNanos;
        lastNanos = now;
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            reset();
            return;
        }
        if (riseFrames <= 0 && appliedPitch == 0.0F && appliedYaw == 0.0F) {
            return;
        }
        double dt = previous == 0L ? 0.0D : Math.min(0.1D, (now - previous) * 1.0E-9D);
        if (riseFrames > 0) {
            float stepPitch = risePitch / riseFrames;
            float stepYaw = riseYaw / riseFrames;
            player.setXRot(player.getXRot() - stepPitch);
            player.setYRot(player.getYRot() + stepYaw);
            appliedPitch += stepPitch;
            appliedYaw += stepYaw;
            risePitch -= stepPitch;
            riseYaw -= stepYaw;
            if (--riseFrames <= 0) {
                risePitch = 0.0F;
                riseYaw = 0.0F;
            }
            return;
        }
        if (dt <= 0.0D) {
            return;
        }
        double decay = Math.exp(-DECAY_PER_SECOND * dt);
        float nextPitch = (float) (appliedPitch * decay);
        float nextYaw = (float) (appliedYaw * decay);
        float deltaPitch = appliedPitch - nextPitch;
        float deltaYaw = appliedYaw - nextYaw;
        player.setXRot(player.getXRot() + deltaPitch);
        player.setYRot(player.getYRot() - deltaYaw);
        appliedPitch = Math.abs(nextPitch) < 0.01F ? 0.0F : nextPitch;
        appliedYaw = Math.abs(nextYaw) < 0.01F ? 0.0F : nextYaw;
    }

    private SniperScopeRecoil() {
    }
}
