package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.GraveColossusModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GraveColossus;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GraveColossusRenderer<T extends GraveColossus> extends MobRenderer<T, GraveColossusModel<T>> {
    private static final ResourceLocation TEXTURES = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/grave_colossus/grave_colossus.png");
    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/grave_colossus/grave_colossus_glow.png");

    public GraveColossusRenderer(EntityRendererProvider.Context renderManagerIn) {
        super(renderManagerIn, new GraveColossusModel<>(renderManagerIn.bakeLayer(GraveColossusModel.LAYER_LOCATION)), 1.5F);
        this.addLayer(new GraveColossusEyesLayer<>(this));
        this.addLayer(new GraveColossusContainedLayer<>(this));
        this.addLayer(new GGEmissiveLayer<>(this, GLOW, (entity, partialTicks, ageInTicks) -> !entity.isDeadOrDying() ? entity.getGlow : 0.0F));
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return TEXTURES;
    }

    public static class GraveColossusEyesLayer<T extends GraveColossus, M extends GraveColossusModel<T>> extends EyesLayer<T, M> {
        private static final ResourceLocation EYES = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/grave_colossus/grave_colossus_eyes.png");

        public GraveColossusEyesLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
            if (entity.deathTime < 26 && !entity.isInvisible()) {
                super.render(poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
            }
        }

        @Override
        public RenderType renderType() {
            return RenderType.eyes(EYES);
        }
    }

    public static class GraveColossusContainedLayer<T extends GraveColossus, M extends GraveColossusModel<T>> extends EyesLayer<T, M> {
        private static final ResourceLocation EYES = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/grave_colossus/grave_colossus_contained.png");

        public GraveColossusContainedLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
            if (entity.hasInventory) {
                super.render(poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
            }
        }

        @Override
        public RenderType renderType() {
            return RenderType.eyes(EYES);
        }
    }

    public static class GGEmissiveLayer<T extends GraveColossus, M extends GraveColossusModel<T>> extends RenderLayer<T, M> {
        private final ResourceLocation texture;
        private final AlphaFunction<T> alphaFunction;

        public GGEmissiveLayer(RenderLayerParent<T, M> parent, ResourceLocation texture, AlphaFunction<T> alphaFunction) {
            super(parent);
            this.texture = texture;
            this.alphaFunction = alphaFunction;
        }

        @Override
        public void render(PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
            if (!entity.isInvisible()) {
                VertexConsumer vertexconsumer = bufferIn.getBuffer(RenderType.entityTranslucentEmissive(this.texture));
                this.getParentModel().renderToBuffer(matrixStackIn, vertexconsumer, packedLightIn, LivingEntityRenderer.getOverlayCoords(entity, 0.0F), 1.0F, 1.0F, 1.0F, this.alphaFunction.apply(entity, partialTicks, ageInTicks));
            }
        }

        public interface AlphaFunction<T extends GraveColossus> {
            float apply(T entity, float partialTicks, float ageInTicks);
        }
    }
}
