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
    private static final float DECAY = 0.75F;
    private static float appliedPitch;
    private static float appliedYaw;

    public static void kick(boolean explosive) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        float strength = explosive ? EXPLOSIVE_MULTIPLIER : 1.0F;
        float pitch = RECOIL_PITCH * strength;
        float yaw = (player.getRandom().nextFloat() - 0.5F) * RECOIL_YAW * strength;
        player.setXRot(player.getXRot() - pitch);
        player.setYRot(player.getYRot() + yaw);
        appliedPitch += pitch;
        appliedYaw += yaw;
    }

    public static void reset() {
        appliedPitch = 0.0F;
        appliedYaw = 0.0F;
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            reset();
            return;
        }
        if (appliedPitch == 0.0F && appliedYaw == 0.0F) {
            return;
        }
        float nextPitch = appliedPitch * DECAY;
        float nextYaw = appliedYaw * DECAY;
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
