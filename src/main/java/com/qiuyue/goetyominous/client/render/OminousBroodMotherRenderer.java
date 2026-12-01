package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.client.render.ModModelLayer;
import com.Polarice3.Goety.client.render.model.BroodMotherModel;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBroodMother;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class OminousBroodMotherRenderer extends MobRenderer<OminousBroodMother, BroodMotherModel<OminousBroodMother>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/brood_mother_ominous.png");

    public OminousBroodMotherRenderer(EntityRendererProvider.Context context) {
        super(context, new BroodMotherModel<>(context.bakeLayer(ModModelLayer.BROOD_MOTHER)), 1.6F);
        this.addLayer(new OminousBroodMotherEyesLayer<>(this));
    }

    @Override
    protected float getFlipDegrees(OminousBroodMother entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(OminousBroodMother entity) {
        return TEXTURE;
    }

    public static class OminousBroodMotherEyesLayer<T extends Entity, M extends BroodMotherModel<T>> extends EyesLayer<T, M> {

        private static final RenderType EYES = RenderType.eyes(new ResourceLocation(GoetyOminous.MOD_ID,
                "textures/entity/spider/brood_mother_ominous_eyes.png"));

        public OminousBroodMotherEyesLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public RenderType renderType() {
            return EYES;
        }
    }
}
