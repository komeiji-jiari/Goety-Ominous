package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBroodMotherFire;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class OminousBroodMotherFireRenderer extends BroodMotherFireRenderer<OminousBroodMotherFire> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_fire_brood_mother.png");
    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_fire_brood_mother_glow.png");

    public OminousBroodMotherFireRenderer(EntityRendererProvider.Context context) {
        super(context, TEXTURE, TEXTURE, GLOW);
    }
}
