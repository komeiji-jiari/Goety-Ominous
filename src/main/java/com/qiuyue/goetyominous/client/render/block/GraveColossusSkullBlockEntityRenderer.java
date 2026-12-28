package com.qiuyue.goetyominous.client.render.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.GraveColossusSkullModel;
import com.qiuyue.goetyominous.common.blocks.GraveColossusSkullBlock;
import com.qiuyue.goetyominous.common.blocks.WallGraveColossusSkullBlock;
import com.qiuyue.goetyominous.common.blocks.entities.GraveColossusSkullBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public class GraveColossusSkullBlockEntityRenderer implements BlockEntityRenderer<GraveColossusSkullBlockEntity> {
    protected static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/grave_colossus/grave_colossus_skull.png");

    public GraveColossusSkullBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(GraveColossusSkullBlockEntity blockEntity, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        BlockState blockstate = blockEntity.getBlockState();
        boolean flag = blockstate.getBlock() instanceof WallGraveColossusSkullBlock;
        Direction direction = flag ? blockstate.getValue(WallGraveColossusSkullBlock.FACING) : null;
        float f1 = 22.5F * (float) (flag ? (2 + direction.get2DDataValue()) * 4 : blockstate.getValue(GraveColossusSkullBlock.ROTATION));
        renderSkull(direction, f1, poseStack, buffer, combinedLight);
    }

    public static void renderSkull(@Nullable Direction direction, float yRot, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        GraveColossusSkullModel skullModel = new GraveColossusSkullModel(Minecraft.getInstance().getEntityModels().bakeLayer(GraveColossusSkullModel.LAYER_LOCATION));
        poseStack.pushPose();
        if (direction == null) {
            poseStack.translate(0.5D, 0.0D, 0.5D);
        } else {
            float f = 0.25F;
            poseStack.translate((double) (0.5F - (float) direction.getStepX() * f), (double) f, (double) (0.5F - (float) direction.getStepZ() * f));
        }
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        VertexConsumer ivertexbuilder = buffer.getBuffer(RenderType.entityCutoutNoCullZOffset(TEXTURE));
        skullModel.setupAnim(0.0F, yRot, 0.0F);
        skullModel.renderToBuffer(poseStack, ivertexbuilder, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
    }

    public static void renderItemSkull(ItemStack stack, @Nullable Direction direction, float yRot, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        GraveColossusSkullModel skullModel = new GraveColossusSkullModel(Minecraft.getInstance().getEntityModels().bakeLayer(GraveColossusSkullModel.LAYER_LOCATION));
        poseStack.pushPose();
        if (direction == null) {
            poseStack.translate(0.5D, 0.0D, 0.5D);
        } else {
            float f = 0.25F;
            poseStack.translate((double) (0.5F - (float) direction.getStepX() * f), (double) f, (double) (0.5F - (float) direction.getStepZ() * f));
        }
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.scale(0.5F, 0.5F, 0.5F);
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBufferDirect(buffer, RenderType.entityTranslucent(TEXTURE), true, stack.hasFoil());
        skullModel.setupAnim(0.0F, yRot, 0.0F);
        skullModel.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
    }
}
