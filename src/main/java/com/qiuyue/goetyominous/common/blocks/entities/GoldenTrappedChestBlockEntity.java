package com.qiuyue.goetyominous.common.blocks.entities;

import com.qiuyue.goetyominous.common.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class GoldenTrappedChestBlockEntity extends GoldenChestBlockEntity {
    public GoldenTrappedChestBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.GOLDEN_TRAPPED_CHEST.get(), pos, state);
    }

    @Override
    protected void signalOpenCount(Level level, BlockPos pos, BlockState state, int oldCount, int newCount) {
        super.signalOpenCount(level, pos, state, oldCount, newCount);
        if (oldCount != newCount) {
            Block block = state.getBlock();
            level.updateNeighborsAt(pos, block);
            level.updateNeighborsAt(pos.below(), block);
        }
    }
}
