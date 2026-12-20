package com.qiuyue.goetyominous.client.events.ee;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.compat.mod.EndergeticCompat;
import com.teamabnormals.endergetic.client.renderer.entity.PuffBugRenderer;
import com.teamabnormals.endergetic.client.renderer.entity.booflo.BoofloAdolescentRenderer;
import com.teamabnormals.endergetic.client.renderer.entity.booflo.BoofloBabyRenderer;
import com.teamabnormals.endergetic.client.renderer.entity.booflo.BoofloRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class EeClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        if (!EndergeticCompat.isLoaded()) {
            return;
        }

        event.registerEntityRenderer(EeEntityRegistry.PUFF_BUG_SERVANT.get(), PuffBugRenderer::new);
        event.registerEntityRenderer(EeEntityRegistry.BOOFLO_SERVANT.get(), BoofloRenderer::new);
        event.registerEntityRenderer(EeEntityRegistry.BOOFLO_ADOLESCENT_SERVANT.get(), BoofloAdolescentRenderer::new);
        event.registerEntityRenderer(EeEntityRegistry.BOOFLO_BABY_SERVANT.get(), BoofloBabyRenderer::new);
    }
}
