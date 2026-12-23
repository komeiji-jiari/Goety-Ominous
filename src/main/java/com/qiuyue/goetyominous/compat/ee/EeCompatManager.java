package com.qiuyue.goetyominous.compat.ee;

import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloSummoned;
import com.qiuyue.goetyominous.common.entities.ally.ee.PuffBugSummoned;
import com.qiuyue.goetyominous.common.events.ee.EeServantEvents;
import com.qiuyue.goetyominous.common.init.ModCreativeTab;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.qiuyue.goetyominous.config.ee.EeConfig;
import com.teamabnormals.endergetic.common.entity.booflo.BoofloAdolescent;
import com.teamabnormals.endergetic.common.entity.booflo.BoofloBaby;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLPaths;

public class EeCompatManager {

    public static void init(IEventBus modEventBus) {
        EeEntityRegistry.register(modEventBus);
        EeItems.register(modEventBus);
        ModCreativeTab.registerCompatItems(new EeCompatItems());
        MinecraftForge.EVENT_BUS.register(EeServantEvents.class);
        modEventBus.addListener(EeCompatManager::setCustomAttributes);
    }

    public static void registerConfig() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, EeConfig.SPEC,
                "goetyominous/goetyominous-endergetic.toml");
        EeConfig.loadConfig(EeConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-endergetic.toml").toString());
    }

    public static void setCustomAttributes(EntityAttributeCreationEvent event) {
        event.put(EeEntityRegistry.PUFF_BUG_SERVANT.get(), PuffBugSummoned.setCustomAttributes().build());
        event.put(EeEntityRegistry.BOOFLO_SERVANT.get(), BoofloSummoned.setCustomAttributes().build());
        event.put(EeEntityRegistry.BOOFLO_ADOLESCENT_SERVANT.get(), BoofloAdolescent.registerAttributes().build());
        event.put(EeEntityRegistry.BOOFLO_BABY_SERVANT.get(), BoofloBaby.registerAttributes().build());
    }
}
