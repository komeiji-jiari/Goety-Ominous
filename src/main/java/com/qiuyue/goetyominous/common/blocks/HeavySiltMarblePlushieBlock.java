package com.qiuyue.goetyominous.common.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class HeavySiltMarblePlushieBlock extends ModeledPlushieBlock {
    private static final VoxelShape CUBE_SHAPE = Block.box(1.2D, 0.0D, 1.2D, 14.8D, 13.6D, 14.8D);

    public HeavySiltMarblePlushieBlock(String name) {
        super(name, Kind.HEAVY_SILT_MARBLE);
    }

    @Override
    public boolean canUpgrade() {
        return true;
    }

    @Override
    public boolean isIndestructible() {
        return false;
    }

    @Override
    public boolean isUpgradeMaterial(ItemStack stack) {
        return stack.is(com.Polarice3.Goety.common.blocks.ModBlocks.SILT_MARBLE_HEAVY_BLOCK.get().asItem());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(SIZE) == 1 ? CUBE_SHAPE : super.getShape(state, level, pos, context);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(SIZE) == 1 ? CUBE_SHAPE : super.getCollisionShape(state, level, pos, context);
    }
}
