package com.qiuyue.goetyominous.compat.ee.jade;

import com.Polarice3.Goety.compat.jade.HostileIndicatorProvider;
import com.Polarice3.Goety.compat.jade.ServantModeProvider;
import com.Polarice3.Goety.compat.jade.SummonLifespanProvider;
import com.Polarice3.Goety.compat.jade.SummonOwnerProvider;
import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloAdolescentServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloBabyServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.PuffBugServant;
import net.minecraft.world.entity.Entity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;

public class EeJadeRegistration {

    public static void register(IWailaCommonRegistration registration) {
        register(registration, PuffBugServant.class);
        register(registration, BoofloServant.class);
        register(registration, BoofloAdolescentServant.class);
        register(registration, BoofloBabyServant.class);
    }

    public static void registerClient(IWailaClientRegistration registration) {
        registerClient(registration, PuffBugServant.class);
        registerClient(registration, BoofloServant.class);
        registerClient(registration, BoofloAdolescentServant.class);
        registerClient(registration, BoofloBabyServant.class);
    }

    private static void register(IWailaCommonRegistration registration, Class<? extends Entity> clazz) {
        registration.registerEntityDataProvider(SummonOwnerProvider.INSTANCE, clazz);
        registration.registerEntityDataProvider(HostileIndicatorProvider.INSTANCE, clazz);
        registration.registerEntityDataProvider(SummonLifespanProvider.INSTANCE, clazz);
        registration.registerEntityDataProvider(ServantModeProvider.INSTANCE, clazz);
    }

    private static void registerClient(IWailaClientRegistration registration, Class<? extends Entity> clazz) {
        registration.registerEntityComponent(HostileIndicatorProvider.INSTANCE, clazz);
        registration.registerEntityComponent(SummonLifespanProvider.INSTANCE, clazz);
        registration.registerEntityComponent(ServantModeProvider.INSTANCE, clazz);
    }
}
