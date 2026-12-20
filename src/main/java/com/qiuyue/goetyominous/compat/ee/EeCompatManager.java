package com.qiuyue.goetyominous.compat.ee;

import com.qiuyue.goetyominous.common.events.ee.EeServantEvents;
import com.qiuyue.goetyominous.common.init.ModCreativeTab;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.endergetic.common.entity.booflo.Booflo;
import com.teamabnormals.endergetic.common.entity.booflo.BoofloAdolescent;
import com.teamabnormals.endergetic.common.entity.booflo.BoofloBaby;
import com.teamabnormals.endergetic.common.entity.puffbug.PuffBug;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;

public class EeCompatManager {

    public static void init(IEventBus modEventBus) {
        EeEntityRegistry.register(modEventBus);
        EeItems.register(modEventBus);
        ModCreativeTab.registerCompatItems(new EeCompatItems());
        MinecraftForge.EVENT_BUS.register(EeServantEvents.class);
        modEventBus.addListener(EeCompatManager::setCustomAttributes);
    }

    public static void setCustomAttributes(EntityAttributeCreationEvent event) {
        event.put(EeEntityRegistry.PUFF_BUG_SERVANT.get(), PuffBug.registerAttributes().build());
        event.put(EeEntityRegistry.BOOFLO_SERVANT.get(), Booflo.registerAttributes().build());
        event.put(EeEntityRegistry.BOOFLO_ADOLESCENT_SERVANT.get(), BoofloAdolescent.registerAttributes().build());
        event.put(EeEntityRegistry.BOOFLO_BABY_SERVANT.get(), BoofloBaby.registerAttributes().build());
    }
}
