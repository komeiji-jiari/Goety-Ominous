package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractBoneBroodMother;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class OminousBoneBroodMotherRenderer<T extends AbstractBoneBroodMother> extends BoneBroodMotherRenderer<T> {

    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_brood_mother_glow.png");

    public OminousBoneBroodMotherRenderer(EntityRendererProvider.Context context) {
        super(context, GLOW);
    }
}
