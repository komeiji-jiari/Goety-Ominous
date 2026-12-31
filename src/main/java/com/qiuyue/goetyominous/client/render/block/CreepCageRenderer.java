package com.qiuyue.goetyominous.client.render.block;

import com.Polarice3.Goety.client.render.block.TrainingBlockRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.blocks.CreepCageBlock;
import com.qiuyue.goetyominous.common.blocks.entities.CreepCageBlockEntity;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class CreepCageRenderer extends TrainingBlockRenderer<CreepCageBlockEntity> {
    private static final ResourceLocation GLOW =
            new ResourceLocation(GoetyOminous.MOD_ID, "textures/block/creep_cage_active_glow.png");

    public CreepCageRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(CreepCageBlockEntity blockEntity, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        super.render(blockEntity, partialTicks, poseStack, buffer, combinedLight, combinedOverlay);
        if (!blockEntity.getBlockState().getValue(CreepCageBlock.POWERED)) {
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.scale(1.01F, 1.01F, 1.01F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(GLOW));
        PoseStack.Pose pose = poseStack.last();
        quad(consumer, pose,
                1.0F, 1.0F, 0.0F, 0.0F, 0.0F,
                1.0F, 0.0F, 0.0F, 0.0F, 1.0F,
                0.0F, 0.0F, 0.0F, 1.0F, 1.0F,
                0.0F, 1.0F, 0.0F, 1.0F, 0.0F,
                0.0F, 0.0F, -1.0F);
        quad(consumer, pose,
                0.0F, 1.0F, 1.0F, 0.0F, 0.0F,
                0.0F, 0.0F, 1.0F, 0.0F, 1.0F,
                1.0F, 0.0F, 1.0F, 1.0F, 1.0F,
                1.0F, 1.0F, 1.0F, 1.0F, 0.0F,
                0.0F, 0.0F, 1.0F);
        quad(consumer, pose,
                0.0F, 1.0F, 0.0F, 0.0F, 0.0F,
                0.0F, 0.0F, 0.0F, 0.0F, 1.0F,
                0.0F, 0.0F, 1.0F, 1.0F, 1.0F,
                0.0F, 1.0F, 1.0F, 1.0F, 0.0F,
                -1.0F, 0.0F, 0.0F);
        quad(consumer, pose,
                1.0F, 1.0F, 1.0F, 0.0F, 0.0F,
                1.0F, 0.0F, 1.0F, 0.0F, 1.0F,
                1.0F, 0.0F, 0.0F, 1.0F, 1.0F,
                1.0F, 1.0F, 0.0F, 1.0F, 0.0F,
                1.0F, 0.0F, 0.0F);
        poseStack.popPose();
    }

    private static void quad(VertexConsumer consumer, PoseStack.Pose pose,
                             float x0, float y0, float z0, float u0, float v0,
                             float x1, float y1, float z1, float u1, float v1,
                             float x2, float y2, float z2, float u2, float v2,
                             float x3, float y3, float z3, float u3, float v3,
                             float nx, float ny, float nz) {
        vertex(consumer, pose, x0, y0, z0, u0, v0, nx, ny, nz);
        vertex(consumer, pose, x1, y1, z1, u1, v1, nx, ny, nz);
        vertex(consumer, pose, x2, y2, z2, u2, v2, nx, ny, nz);
        vertex(consumer, pose, x3, y3, z3, u3, v3, nx, ny, nz);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose,
                               float x, float y, float z, float u, float v, float nx, float ny, float nz) {
        consumer.vertex(pose.pose(), x, y, z).color(255, 255, 255, 255).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(LightTexture.FULL_BRIGHT)
                .normal(pose.normal(), nx, ny, nz).endVertex();
    }
}
