package com.qiuyue.goetyominous.common.blocks;

import com.qiuyue.goetyominous.common.blocks.entities.GoldenChestBlockEntity;
import com.qiuyue.goetyominous.common.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class GoldenChestBlock extends ChestBlock {
    protected static final VoxelShape SHAPE_NS = Block.box(-3.0D, 0.0D, 1.0D, 19.0D, 14.0D, 15.0D);
    protected static final VoxelShape SHAPE_EW = Block.box(1.0D, 0.0D, -3.0D, 15.0D, 14.0D, 19.0D);

    public GoldenChestBlock(Properties properties) {
        this(properties, ModBlockEntities.GOLDEN_CHEST::get);
    }

    protected GoldenChestBlock(Properties properties, Supplier<BlockEntityType<? extends ChestBlockEntity>> type) {
        super(properties, type);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GoldenChestBlockEntity(pos, state);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(FACING).getAxis() == Direction.Axis.X ? SHAPE_EW : SHAPE_NS;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction facing = context.getHorizontalDirection().getOpposite();
        BlockPos pos = context.getClickedPos();
        if (!hasSideSpace(context.getLevel(), pos, facing)) {
            return null;
        }
        FluidState fluidState = context.getLevel().getFluidState(pos);
        return this.defaultBlockState()
                .setValue(FACING, facing)
                .setValue(TYPE, ChestType.SINGLE)
                .setValue(WATERLOGGED, fluidState.getType() == Fluids.WATER);
    }

    public static boolean hasSideSpace(LevelReader level, BlockPos pos, Direction facing) {
        BlockPos left = pos.relative(facing.getClockWise());
        BlockPos right = pos.relative(facing.getCounterClockWise());
        return level.getBlockState(left).getCollisionShape(level, left).isEmpty()
                && level.getBlockState(right).getCollisionShape(level, right).isEmpty();
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return state;
    }
}
