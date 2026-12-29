package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.client.render.ModModelLayer;
import com.Polarice3.Goety.client.render.model.SummonCircleModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.util.NecroSummonCircle;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class NecroSummonCircleRenderer extends EntityRenderer<NecroSummonCircle> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/summon_circle_necro.png");
    private final SummonCircleModel<NecroSummonCircle> model;

    public NecroSummonCircleRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new SummonCircleModel<>(context.bakeLayer(ModModelLayer.SUMMON_CIRCLE));
    }

    @Override
    public void render(NecroSummonCircle entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        VertexConsumer vertexConsumer = buffer.getBuffer(this.model.renderType(this.getTextureLocation(entity)));
        float spin = entity.noSpin ? 0.0F : partialTicks / 10.0F;
        this.model.setupAnim(entity, 0.0F, 0.0F, spin, entity.getYRot(), entity.getXRot());
        poseStack.scale(1.5F, 1.5F, 1.5F);
        poseStack.translate(0.0D, 1.6D, 0.0D);
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 0.15F);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(NecroSummonCircle entity) {
        return TEXTURE;
    }
}
