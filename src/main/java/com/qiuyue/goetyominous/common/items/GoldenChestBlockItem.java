package com.qiuyue.goetyominous.common.items;

import com.Polarice3.Goety.common.items.block.BlockItemBase;
import com.qiuyue.goetyominous.client.render.item.GoldenChestItemRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class GoldenChestBlockItem extends BlockItemBase {
    public GoldenChestBlockItem(Block block) {
        super(block, new Item.Properties());
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return GoldenChestItemRenderer.get();
            }
        });
    }
}
