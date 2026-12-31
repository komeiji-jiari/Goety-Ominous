package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.GaleMonstrosityModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GaleMonstrosity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GaleMonstrosityRenderer<T extends GaleMonstrosity> extends MobRenderer<T, GaleMonstrosityModel<T>> {
    private static final ResourceLocation TEXTURE_LOCATION =
            new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/gale_monstrosity.png");
    private static final ResourceLocation GLOW_LOCATION =
            new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/gale_monstrosity_glow.png");

    public GaleMonstrosityRenderer(EntityRendererProvider.Context context) {
        super(context, new GaleMonstrosityModel<>(context.bakeLayer(GaleMonstrosityModel.LAYER_LOCATION)), 2.0F);
        this.addLayer(new GlowLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return TEXTURE_LOCATION;
    }

    public static class GlowLayer<T extends GaleMonstrosity, M extends GaleMonstrosityModel<T>> extends EyesLayer<T, M> {
        private static final RenderType RENDER_TYPE = RenderType.eyes(GLOW_LOCATION);

        public GlowLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity,
                           float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                           float netHeadYaw, float headPitch) {
            if (!entity.isInvisible()) {
                VertexConsumer vertexConsumer = buffer.getBuffer(this.renderType());
                this.getParentModel().renderToBuffer(poseStack, vertexConsumer, 0xF00000,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        }

        @Override
        public RenderType renderType() {
            return RENDER_TYPE;
        }
    }
}
