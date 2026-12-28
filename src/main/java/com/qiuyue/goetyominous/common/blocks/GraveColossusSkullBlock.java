package com.qiuyue.goetyominous.common.blocks;

import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.qiuyue.goetyominous.common.blocks.entities.GraveColossusSkullBlockEntity;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GraveColossus;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.items.GraveColossusSkullItem;
import com.qiuyue.goetyominous.common.items.ModItems;
import com.qiuyue.goetyominous.common.magic.construct.GraveColossusMold;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
import net.minecraft.world.level.block.state.pattern.BlockPatternBuilder;
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GraveColossusSkullBlock extends BaseEntityBlock {
    public static final IntegerProperty ROTATION = BlockStateProperties.ROTATION_16;
    protected static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    private static final int[][] REVIVE_CELLS = {{2, 0}, {0, 1}, {1, 1}, {2, 1}, {3, 1}, {4, 1}, {1, 2}, {2, 2}, {3, 2}, {2, 3}};
    @Nullable
    private BlockPattern graveColossusBase;
    @Nullable
    private BlockPattern graveColossusFull;

    public GraveColossusSkullBlock() {
        super(BlockBehaviour.Properties.of().strength(1.0F).instrument(NoteBlockInstrument.CUSTOM_HEAD).pushReaction(PushReaction.DESTROY));
        this.registerDefaultState(this.stateDefinition.any().setValue(ROTATION, 0));
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        ItemStack itemStack = new ItemStack(ModItems.GRAVE_COLOSSUS_SKULL.get());
        if (player.isCrouching() && world.getBlockEntity(pos) instanceof GraveColossusSkullBlockEntity) {
            this.setOwner(itemStack, world.getBlockEntity(pos));
            this.setModCustomName(itemStack, world.getBlockEntity(pos));
        }
        return itemStack;
    }

    public void setOwner(ItemStack itemStack, @Nullable BlockEntity tileEntity) {
        if (tileEntity instanceof GraveColossusSkullBlockEntity blockEntity) {
            GraveColossusSkullItem.setOwner(blockEntity.getPlayer(), itemStack);
        }
    }

    public void setModCustomName(ItemStack itemStack, @Nullable BlockEntity tileEntity) {
        if (tileEntity instanceof GraveColossusSkullBlockEntity blockEntity && blockEntity.getCustomName() != null && !blockEntity.getCustomName().isEmpty()) {
            GraveColossusSkullItem.setCustomName(blockEntity.getCustomName(), itemStack);
        }
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        ItemStack itemStack = new ItemStack(ModItems.GRAVE_COLOSSUS_SKULL.get());
        this.setOwner(itemStack, blockEntity);
        this.setModCustomName(itemStack, blockEntity);
        popResource(level, pos, itemStack);
        super.playerDestroy(level, player, pos, state, blockEntity, tool);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (level.isClientSide) {
            return;
        }
        boolean flag = false;
        if (this.canSpawnGolem(level, pos)) {
            if (GraveColossusMold.conditionsMet(level, placer)) {
                this.trySpawnGolem(placer, level, pos, stack);
            } else {
                if (placer instanceof Player player) {
                    player.displayClientMessage(Component.translatable("info.goety.summon.limit"), true);
                }
                flag = true;
            }
        } else {
            flag = true;
        }
        if (flag && level.getBlockEntity(pos) instanceof GraveColossusSkullBlockEntity blockEntity) {
            blockEntity.setOwnerId(GraveColossusSkullItem.getOwnerID(stack));
            if (GraveColossusSkullItem.getCustomName(stack) != null) {
                blockEntity.setCustomName(GraveColossusSkullItem.getCustomName(stack));
            }
        }
    }

    public boolean canSpawnGolem(LevelReader level, BlockPos pos) {
        return this.getOrCreateGraveColossusBase().find(level, pos) != null;
    }

    private void trySpawnGolem(@Nullable LivingEntity living, Level level, BlockPos pos, ItemStack stack) {
        BlockPattern.BlockPatternMatch match = this.getOrCreateGraveColossusFull().find(level, pos);
        if (match == null) {
            return;
        }
        List<BlockPos> cells = new ArrayList<>();
        for (int[] cell : REVIVE_CELLS) {
            cells.add(match.getBlock(cell[0], cell[1], 0).getPos());
        }
        for (BlockPos cell : cells) {
            BlockState state = level.getBlockState(cell);
            level.setBlock(cell, Blocks.AIR.defaultBlockState(), 2);
            level.levelEvent(2001, cell, Block.getId(state));
        }
        BlockPos spawnPos = match.getBlock(2, 2, 0).getPos();
        GraveColossus colossus = ModEntityTypes.GRAVE_COLOSSUS.get().create(level);
        if (colossus != null) {
            UUID ownerId = GraveColossusSkullItem.getOwnerID(stack);
            if (ownerId != null) {
                colossus.setOwnerId(ownerId);
            } else if (living != null) {
                colossus.setTrueOwner(living);
            }
            String customName = GraveColossusSkullItem.getCustomName(stack);
            if (customName != null) {
                colossus.setCustomName(Component.literal(customName));
            }
            colossus.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY() + 0.05D, spawnPos.getZ() + 0.5D, 0.0F, 0.0F);
            if (level instanceof ServerLevel serverLevel) {
                colossus.finalizeSpawn(serverLevel, level.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null, null);
            }
            level.addFreshEntity(colossus);
        }
        for (BlockPos cell : cells) {
            level.destroyBlock(cell, false);
        }
    }

    private BlockPattern getOrCreateGraveColossusBase() {
        if (this.graveColossusBase == null) {
            this.graveColossusBase = BlockPatternBuilder.start()
                    .aisle("     ", "BGSGB", " #D# ", "  M  ")
                    .where('B', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.BONE_BLOCK)))
                    .where('G', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.GRAVE_SOIL.get())))
                    .where('S', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.SCULK)))
                    .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.SHADE_STONE_BLOCK.get())))
                    .where('D', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.SKULL_PILE.get())))
                    .where('M', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.DARK_MOLD_BLOCK.get())))
                    .build();
        }
        return this.graveColossusBase;
    }

    private BlockPattern getOrCreateGraveColossusFull() {
        if (this.graveColossusFull == null) {
            this.graveColossusFull = BlockPatternBuilder.start()
                    .aisle("  ^  ", "BGSGB", " #D# ", "  M  ")
                    .where('^', BlockInWorld.hasState(BlockStatePredicate.forBlock(com.qiuyue.goetyominous.common.init.ModBlocks.GRAVE_COLOSSUS_SKULL_BLOCK.get()).or(BlockStatePredicate.forBlock(com.qiuyue.goetyominous.common.init.ModBlocks.WALL_GRAVE_COLOSSUS_SKULL_BLOCK.get()))))
                    .where('B', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.BONE_BLOCK)))
                    .where('G', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.GRAVE_SOIL.get())))
                    .where('S', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.SCULK)))
                    .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.SHADE_STONE_BLOCK.get())))
                    .where('D', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.SKULL_PILE.get())))
                    .where('M', BlockInWorld.hasState(BlockStatePredicate.forBlock(ModBlocks.DARK_MOLD_BLOCK.get())))
                    .build();
        }
        return this.graveColossusFull;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(ROTATION, Mth.floor((double) (context.getRotation() * 16.0F / 360.0F) + 0.5D) & 15);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(ROTATION, rotation.rotate(state.getValue(ROTATION), 16));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(ROTATION, mirror.mirror(state.getValue(ROTATION), 16));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ROTATION);
    }

    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return false;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GraveColossusSkullBlockEntity(pos, state);
    }
}
