package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.client.render.ModModelLayer;
import com.Polarice3.Goety.client.render.model.HauntedSkullModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.projectile.GraveColossusSkull;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GraveColossusSkullRenderer extends EntityRenderer<GraveColossusSkull> {
    private static final ResourceLocation CHARGE_TEXTURE = GraveColossusSkullTextures.location("attack/skull_charge.png");
    private final HauntedSkullModel<GraveColossusSkull> model;
    private final HauntedSkullModel<GraveColossusSkull> chargeModel;

    public GraveColossusSkullRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new HauntedSkullModel<>(context.bakeLayer(ModModelLayer.HAUNTED_SKULL));
        this.chargeModel = new HauntedSkullModel<>(context.bakeLayer(ModModelLayer.HAUNTED_SKULL_FIRELESS));
    }

    @Override
    protected int getBlockLightLevel(GraveColossusSkull entity, BlockPos pos) {
        return 15;
    }

    @Override
    public void render(GraveColossusSkull entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0D, -1.5D, 0.0D);
        float yRot = Mth.rotLerp(partialTicks, entity.yRotO, entity.getYRot());
        float xRot = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
        VertexConsumer ivertexbuilder = buffer.getBuffer(RenderType.entityCutoutNoCull(this.getTextureLocation(entity)));
        this.model.setupAnim(0.0F, yRot, xRot);
        this.model.renderToBuffer(poseStack, ivertexbuilder, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        if (entity.isPowered()) {
            float f0 = (float) entity.tickCount + partialTicks;
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.energySwirl(CHARGE_TEXTURE, this.xOffset(f0) % 1.0F, f0 * 0.01F % 1.0F));
            this.chargeModel.setupAnim(0.0F, yRot, xRot);
            this.chargeModel.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 0.5F, 0.5F, 0.5F, 1.0F);
        }
        poseStack.popPose();
    }

    private float xOffset(float tick) {
        return Mth.cos(tick * 0.02F) * 3.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(GraveColossusSkull entity) {
        return entity.getResourceLocation();
    }
}
