package com.qiuyue.goetyominous.compat.mod;

import net.minecraftforge.fml.ModList;

public class EndergeticCompat {

    private static Boolean loaded = null;

    public static boolean isLoaded() {
        if (loaded == null) {
            loaded = ModList.get().isLoaded("endergetic");
        }
        return loaded;
    }
}
