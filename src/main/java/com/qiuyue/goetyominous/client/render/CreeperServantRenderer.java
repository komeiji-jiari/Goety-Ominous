package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.layer.CreeperServantChargeLayer;
import com.qiuyue.goetyominous.client.render.model.CreeperServantModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CreeperServant;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CreeperServantRenderer extends MobRenderer<CreeperServant, CreeperServantModel> {
    private static final ResourceLocation CREEPER_LOCATION = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/creeper_servant.png");
    private static final ResourceLocation FUSE_LOCATION = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/creeper_servant_anim.png");
    private static final int FUSE_FRAMES = 11;

    public CreeperServantRenderer(EntityRendererProvider.Context context) {
        super(context, new CreeperServantModel(context.bakeLayer(ModModelLayers.CREEPER_SERVANT)), 0.5F);
        this.addLayer(new CreeperServantChargeLayer(this, context.getModelSet()));
    }

    @Override
    public void render(CreeperServant entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.getSwellFraction(1.0F) <= 0.0F) {
            super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
            return;
        }
        float swell = Mth.clamp(entity.getSwellFraction(partialTicks), 0.0F, 1.0F);
        int frame = Mth.clamp((int) (swell * (FUSE_FRAMES - 1) + 0.5F), 0, FUSE_FRAMES - 1);
        RenderType fuseType = RenderType.entityTranslucent(FUSE_LOCATION);
        RenderType ghostType = RenderType.itemEntityTranslucentCull(FUSE_LOCATION);
        RenderType outlineType = RenderType.outline(FUSE_LOCATION);
        MultiBufferSource wrapped = type -> type == fuseType || type == ghostType || type == outlineType
                ? new FrameVertexConsumer(buffer.getBuffer(type), frame)
                : buffer.getBuffer(type);
        super.render(entity, entityYaw, partialTicks, poseStack, wrapped, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(CreeperServant entity) {
        return entity.getSwellFraction(1.0F) > 0.0F ? FUSE_LOCATION : CREEPER_LOCATION;
    }

    private static final class FrameVertexConsumer implements VertexConsumer {
        private final VertexConsumer delegate;
        private final float vOffset;

        private FrameVertexConsumer(VertexConsumer delegate, int frame) {
            this.delegate = delegate;
            this.vOffset = (float) frame / FUSE_FRAMES;
        }

        @Override
        public VertexConsumer vertex(double x, double y, double z) {
            this.delegate.vertex(x, y, z);
            return this;
        }

        @Override
        public VertexConsumer color(int r, int g, int b, int a) {
            this.delegate.color(r, g, b, a);
            return this;
        }

        @Override
        public VertexConsumer uv(float u, float v) {
            this.delegate.uv(u, v / FUSE_FRAMES + this.vOffset);
            return this;
        }

        @Override
        public VertexConsumer overlayCoords(int u, int v) {
            this.delegate.overlayCoords(u, v);
            return this;
        }

        @Override
        public VertexConsumer uv2(int u, int v) {
            this.delegate.uv2(u, v);
            return this;
        }

        @Override
        public VertexConsumer normal(float x, float y, float z) {
            this.delegate.normal(x, y, z);
            return this;
        }

        @Override
        public void endVertex() {
            this.delegate.endVertex();
        }

        @Override
        public void defaultColor(int r, int g, int b, int a) {
            this.delegate.defaultColor(r, g, b, a);
        }

        @Override
        public void unsetDefaultColor() {
            this.delegate.unsetDefaultColor();
        }
    }
}
