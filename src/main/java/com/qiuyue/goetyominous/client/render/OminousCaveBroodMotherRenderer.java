package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.CaveBroodMotherModel;
import com.qiuyue.goetyominous.common.entities.hostile.OminousCaveBroodMother;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class OminousCaveBroodMotherRenderer extends MobRenderer<OminousCaveBroodMother, CaveBroodMotherModel<OminousCaveBroodMother>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_cave_brood_mother.png");

    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/ominous_cave_brood_mother_glow.png");

    public OminousCaveBroodMotherRenderer(EntityRendererProvider.Context context) {
        super(context, new CaveBroodMotherModel<>(context.bakeLayer(ModModelLayers.CAVE_BROOD_MOTHER)), 1.28F);
        this.addLayer(new OminousCaveBroodMotherEyesLayer<>(this));
    }

    @Override
    protected float getFlipDegrees(OminousCaveBroodMother entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(OminousCaveBroodMother entity) {
        return TEXTURE;
    }

    @Override
    protected void scale(OminousCaveBroodMother entity, PoseStack poseStack, float partialTicks) {
        poseStack.scale(0.8F, 0.8F, 0.8F);
    }

    public static class OminousCaveBroodMotherEyesLayer<T extends Entity, M extends CaveBroodMotherModel<T>> extends EyesLayer<T, M> {

        private static final RenderType EYES = RenderType.eyes(GLOW);

        public OminousCaveBroodMotherEyesLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public RenderType renderType() {
            return EYES;
        }
    }
}
