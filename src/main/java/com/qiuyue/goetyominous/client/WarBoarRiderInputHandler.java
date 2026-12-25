package com.qiuyue.goetyominous.client;

import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import com.qiuyue.goetyominous.common.network.ModNetwork;
import com.qiuyue.goetyominous.common.network.WarBoarChargePacket;
import com.qiuyue.goetyominous.common.network.WarBoarStompPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class WarBoarRiderInputHandler {
    private static boolean useMainHandPressed;
    private static boolean useOffHandPressed;
    private static int riderStompBoarId = -1;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (riderStompBoarId != -1) {
            boolean keep = player != null && mc.screen == null && mc.options.keyUse.isDown()
                    && player.getVehicle() instanceof WarBoar boar && boar.getId() == riderStompBoarId
                    && !player.isShiftKeyDown() && player.getMainHandItem().isEmpty() && player.getOffhandItem().isEmpty();
            if (!keep) {
                ModNetwork.CHANNEL.sendToServer(new WarBoarStompPacket(riderStompBoarId, false));
                riderStompBoarId = -1;
            }
        }
        if (!mc.options.keyUse.isDown() || !(mc.crosshairPickEntity instanceof WarBoar)) {
            useMainHandPressed = false;
            useOffHandPressed = false;
        }
        if (player != null && mc.screen == null && player.getVehicle() instanceof WarBoar boar) {
            while (ModKeyBindings.RIDER_CHARGE_KEY.consumeClick()) {
                ModNetwork.CHANNEL.sendToServer(new WarBoarChargePacket(boar.getId()));
            }
        } else {
            while (ModKeyBindings.RIDER_CHARGE_KEY.consumeClick()) {
            }
        }
    }

    @SubscribeEvent
    public static void onInteractionKeyMappingTriggered(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) {
            return;
        }
        if (event.getKeyMapping() != mc.options.keyUse) {
            return;
        }
        if (player.getVehicle() instanceof WarBoar boar) {
            if (event.getHand() != InteractionHand.MAIN_HAND) {
                return;
            }
            if (player.isShiftKeyDown() || !player.getMainHandItem().isEmpty() || !player.getOffhandItem().isEmpty()) {
                return;
            }
            if (riderStompBoarId != boar.getId()) {
                if (riderStompBoarId != -1) {
                    ModNetwork.CHANNEL.sendToServer(new WarBoarStompPacket(riderStompBoarId, false));
                }
                riderStompBoarId = boar.getId();
                ModNetwork.CHANNEL.sendToServer(new WarBoarStompPacket(boar.getId(), true));
            }
            event.setSwingHand(false);
            event.setCanceled(true);
            return;
        }
        if (!(mc.crosshairPickEntity instanceof WarBoar)) {
            return;
        }
        if (event.getHand() == InteractionHand.MAIN_HAND) {
            if (useMainHandPressed) {
                event.setSwingHand(false);
                event.setCanceled(true);
            }
            useMainHandPressed = true;
        } else {
            if (useOffHandPressed) {
                event.setSwingHand(false);
                event.setCanceled(true);
            }
            useOffHandPressed = true;
        }
    }
}
