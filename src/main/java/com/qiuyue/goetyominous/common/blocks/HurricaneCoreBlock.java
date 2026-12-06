package com.qiuyue.goetyominous.common.blocks;

import com.qiuyue.goetyominous.common.blocks.entities.HurricaneCoreBlockEntity;
import com.qiuyue.goetyominous.common.items.ModItems;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class HurricaneCoreBlock extends HeavyCoreBlock implements EntityBlock {

    public HurricaneCoreBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public Item asItem() {
        return ModItems.HURRICANE_CORE.isPresent() ? ModItems.HURRICANE_CORE.get() : super.asItem();
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HurricaneCoreBlockEntity(pos, state);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        BlockEntity blockEntity = params.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (blockEntity instanceof HurricaneCoreBlockEntity coreBlockEntity && !coreBlockEntity.getCore().isEmpty()) {
            return List.of(coreBlockEntity.getCore().copy());
        }
        return super.getDrops(state, params);
    }
}
