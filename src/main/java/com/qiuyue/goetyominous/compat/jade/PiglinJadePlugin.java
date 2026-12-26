package com.qiuyue.goetyominous.compat.jade;

import com.Polarice3.Goety.common.entities.ally.HoglinServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.Guzzler;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import snownee.jade.addon.vanilla.MobBreedingProvider;
import snownee.jade.addon.vanilla.MobGrowthProvider;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class PiglinJadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerEntityDataProvider(
                PiglinGrowthProvider.INSTANCE, AbstractPiglinServant.class);
        registration.registerEntityDataProvider(
                PiglinBreedProvider.INSTANCE, AbstractPiglinServant.class);
        registration.registerEntityDataProvider(
                PiglinEvolutionProvider.INSTANCE, AbstractPiglinServant.class);
        registration.registerEntityDataProvider(
                GuzzlerUpgradeProvider.INSTANCE, Guzzler.class);
        registration.registerEntityDataProvider(
                WarBoarAscensionProvider.INSTANCE, HoglinServant.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(
                MobGrowthProvider.INSTANCE, AbstractPiglinServant.class);
        registration.registerEntityComponent(
                MobBreedingProvider.INSTANCE, AbstractPiglinServant.class);
        registration.registerEntityComponent(
                PiglinEvolutionComponent.INSTANCE, AbstractPiglinServant.class);
        registration.registerEntityComponent(
                GuzzlerUpgradeComponent.INSTANCE, Guzzler.class);
        registration.registerEntityComponent(
                WarBoarAscensionComponent.INSTANCE, HoglinServant.class);


    }
}