package com.qiuyue.goetyominous.compat.ee.jade;

import com.qiuyue.goetyominous.compat.mod.EndergeticCompat;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class EeJadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        if (EndergeticCompat.isLoaded()) {
            EeJadeRegistration.register(registration);
        }
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        if (EndergeticCompat.isLoaded()) {
            EeJadeRegistration.registerClient(registration);
        }
    }
}
