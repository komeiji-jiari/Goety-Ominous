package com.qiuyue.goetyominous.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.common.blocks.GoldenChestBlock;
import com.qiuyue.goetyominous.common.blocks.entities.GoldenChestBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.HashMap;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class GoldenChestItemRenderer extends BlockEntityWithoutLevelRenderer {
    private static GoldenChestItemRenderer instance;
    private final Map<Block, GoldenChestBlockEntity> cache = new HashMap<>();

    private GoldenChestItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    public static GoldenChestItemRenderer get() {
        if (instance == null) {
            instance = new GoldenChestItemRenderer();
        }
        return instance;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof GoldenChestBlock block) {
            GoldenChestBlockEntity blockEntity = this.chestEntity(block);
            Minecraft.getInstance().getBlockEntityRenderDispatcher().renderItem(blockEntity, poseStack, buffer, packedLight, packedOverlay);
        }
    }

    private GoldenChestBlockEntity chestEntity(Block block) {
        return this.cache.computeIfAbsent(block,
                b -> (GoldenChestBlockEntity) ((EntityBlock) b).newBlockEntity(BlockPos.ZERO, b.defaultBlockState()));
    }
}
