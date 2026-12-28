package com.qiuyue.goetyominous.client.render;

import com.google.common.collect.Maps;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

public class GraveColossusSkullTextures {
    public static final Map<Integer, ResourceLocation> TEXTURES = Util.make(Maps.newHashMap(), map -> {
        map.put(9, location("attack/skull1.png"));
        map.put(10, location("attack/skull2.png"));
        map.put(11, location("attack/skull3.png"));
        map.put(12, location("attack/skull4.png"));
        map.put(13, location("attack/skull5.png"));
        map.put(14, location("attack/skull6.png"));
        map.put(15, location("attack/skull7.png"));
        map.put(16, location("attack/skull8.png"));
    });

    public static ResourceLocation location(String path) {
        return new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/grave_colossus_skull/" + path);
    }
}
