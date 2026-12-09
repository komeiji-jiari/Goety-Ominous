package com.qiuyue.goetyominous.client.render.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.common.entities.projectile.WebNetEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public class WebNetRenderer extends EntityRenderer<WebNetEntity> {

    private static final int SILK_SEGMENTS = 20;
    private static final float SILK_HALF_WIDTH = 0.03F;
    private static final float NET_SCALE = 0.8F;

    public WebNetRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0F;
    }

    @Override
    public void render(WebNetEntity entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        if (!entity.isInvisible()) {
            this.renderSilk(entity, partialTicks, poseStack, buffer);
        }
        poseStack.pushPose();
        poseStack.translate(-NET_SCALE / 2.0F, -NET_SCALE / 2.0F, -NET_SCALE / 2.0F);
        poseStack.scale(NET_SCALE, NET_SCALE, NET_SCALE);
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(
                Blocks.COBWEB.defaultBlockState(), poseStack, buffer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    private void renderSilk(WebNetEntity net, float partialTicks, PoseStack poseStack,
                            MultiBufferSource buffer) {
        Vec3 position = net.getPosition(partialTicks);
        Vec3 origin = position;
        Vec3 target = net.getAttachPoint();
        Vec3 strand = target.subtract(origin);
        if (strand.lengthSqr() < 1.0E-6D) {
            return;
        }
        Vec3 horizontal = new Vec3(strand.x, 0.0D, strand.z);
        double horizontalLength = horizontal.length();
        Vec3 side = horizontalLength < 1.0E-4D
                ? new Vec3(1.0D, 0.0D, 0.0D)
                : new Vec3(-horizontal.z / horizontalLength, 0.0D, horizontal.x / horizontalLength);
        float sideX = (float) (side.x * SILK_HALF_WIDTH);
        float sideZ = (float) (side.z * SILK_HALF_WIDTH);
        BlockPos originPos = BlockPos.containing(origin);
        BlockPos targetPos = BlockPos.containing(target);
        int originBlockLight = this.getBlockLightLevel(net, originPos);
        int targetBlockLight = this.getBlockLightLevel(net, targetPos);
        int originSkyLight = this.getSkyLightLevel(net, originPos);
        int targetSkyLight = this.getSkyLightLevel(net, targetPos);
        Vec3 poseOrigin = position.add(this.getRenderOffset(net, partialTicks));
        Vec3 localOrigin = origin.subtract(poseOrigin);
        poseStack.pushPose();
        poseStack.translate(localOrigin.x, localOrigin.y, localOrigin.z);
        VertexConsumer consumer = buffer.getBuffer(RenderType.leash());
        Matrix4f matrix = poseStack.last().pose();
        for (int i = 0; i <= SILK_SEGMENTS; ++i) {
            float progress = (float) i / SILK_SEGMENTS;
            float x = (float) (strand.x * progress);
            float y = (float) (strand.y * progress);
            float z = (float) (strand.z * progress);
            int blockLight = (int) Mth.lerp(progress, originBlockLight, targetBlockLight);
            int skyLight = (int) Mth.lerp(progress, originSkyLight, targetSkyLight);
            int packedLight = LightTexture.pack(blockLight, skyLight);
            float shade = i % 2 == 0 ? 1.0F : 0.72F;
            consumer.vertex(matrix, x - sideX, y, z - sideZ)
                    .color(0.92F * shade, 0.95F * shade, 1.0F * shade, 1.0F)
                    .uv2(packedLight)
                    .endVertex();
            consumer.vertex(matrix, x + sideX, y, z + sideZ)
                    .color(0.92F * shade, 0.95F * shade, 1.0F * shade, 1.0F)
                    .uv2(packedLight)
                    .endVertex();
        }
        poseStack.popPose();
    }

    @Override
    public ResourceLocation getTextureLocation(WebNetEntity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
