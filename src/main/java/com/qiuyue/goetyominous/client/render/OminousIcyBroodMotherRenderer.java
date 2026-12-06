package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.IcyBroodMotherModel;
import com.qiuyue.goetyominous.common.entities.hostile.OminousIcyBroodMother;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

public class OminousIcyBroodMotherRenderer extends MobRenderer<OminousIcyBroodMother, IcyBroodMotherModel<OminousIcyBroodMother>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_icy_brood_mother.png");

    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_icy_brood_mother_glow.png");

    public OminousIcyBroodMotherRenderer(EntityRendererProvider.Context context) {
        super(context, new IcyBroodMotherModel<>(context.bakeLayer(ModModelLayers.BROOD_MOTHER_ICY)), 1.6F);
        this.addLayer(new OminousIcyBroodMotherEyesLayer<>(this));
    }

    @Override
    protected float getFlipDegrees(OminousIcyBroodMother entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(OminousIcyBroodMother entity) {
        return TEXTURE;
    }

    @Nullable
    @Override
    protected RenderType getRenderType(OminousIcyBroodMother entity, boolean bodyVisible, boolean translucent, boolean glowing) {
        ResourceLocation texture = this.getTextureLocation(entity);
        if (translucent) {
            return RenderType.itemEntityTranslucentCull(texture);
        } else if (bodyVisible) {
            return RenderType.entityTranslucent(texture);
        } else {
            return glowing ? RenderType.outline(texture) : null;
        }
    }

    public static class OminousIcyBroodMotherEyesLayer<T extends Entity, M extends IcyBroodMotherModel<T>> extends EyesLayer<T, M> {

        private static final RenderType EYES = RenderType.eyes(GLOW);

        public OminousIcyBroodMotherEyesLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public RenderType renderType() {
            return EYES;
        }
    }
}
