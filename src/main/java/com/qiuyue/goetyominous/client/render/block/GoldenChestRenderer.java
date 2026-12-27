package com.qiuyue.goetyominous.client.render.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.block.GoldenChestModel;
import com.qiuyue.goetyominous.common.blocks.GoldenTrappedChestBlock;
import com.qiuyue.goetyominous.common.blocks.entities.GoldenChestBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GoldenChestRenderer implements BlockEntityRenderer<GoldenChestBlockEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/chest/golden_chest.png");
    private final GoldenChestModel model;

    public GoldenChestRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new GoldenChestModel(context.bakeLayer(GoldenChestModel.LAYER_LOCATION));
    }

    @Override
    public void render(GoldenChestBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        BlockState blockState = blockEntity.getBlockState();
        float f = 1.0F - blockEntity.getOpenNess(partialTick);
        f = 1.0F - f * f * f;
        this.model.setOpen(f);
        this.model.setTrapped(blockState.getBlock() instanceof GoldenTrappedChestBlock);
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-blockState.getValue(ChestBlock.FACING).toYRot()));
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityCutout(TEXTURE));
        this.model.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
    }
}
