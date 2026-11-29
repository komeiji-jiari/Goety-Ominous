package com.qiuyue.goetyominous.client.events;

import com.goety_soul_witch.client.screen.CroneRobeBrewingScreen;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.config.ClientConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class UiClientEvents {

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> CroneRobeBrewingScreen.setCustomTexture(
                () -> ClientConfig.SpecialUiTextures.get()));
    }
}
