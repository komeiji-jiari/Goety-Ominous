package com.qiuyue.goetyominous.common.magic.construct;

import com.Polarice3.Goety.api.magic.IMold;
import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GaleCube;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.function.Predicate;

public class GaleCubeMold implements IMold {
    private static final List<BlockPos> CORNERS = List.of(
            new BlockPos(-1, 0, -1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, 1), new BlockPos(1, 0, 1));
    private static final List<BlockPos> EDGES = List.of(
            new BlockPos(1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 0), new BlockPos(0, 0, -1));

    private static boolean check(Level level, BlockPos origin, List<BlockPos> offsets, Predicate<BlockState> predicate) {
        for (BlockPos offset : offsets) {
            if (!predicate.test(level.getBlockState(origin.offset(offset)))) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkBlocks(Level level, BlockPos blockPos) {
        return level.getBlockState(blockPos).is(ModBlocks.MARBLE_BLOCK.get())
                && check(level, blockPos, CORNERS, state -> state.is(ModBlocks.INDENTED_GOLD_BLOCK.get()))
                && check(level, blockPos, EDGES, state -> state.is(ModBlocks.JADE_TILES.get()));
    }

    @Override
    public boolean isStructureValid(Level level, BlockPos blockPos) {
        return checkBlocks(level, blockPos);
    }

    @Override
    public boolean spawnServant(Player player, ItemStack stack, Level level, BlockPos blockPos) {
        if (level.isClientSide || !level.getBlockState(blockPos).is(ModBlocks.MARBLE_BLOCK.get())) {
            return false;
        }
        if (!checkBlocks(level, blockPos)) {
            player.displayClientMessage(Component.translatable("info.goety.block.fail"), true);
            return false;
        }
        if (!(level instanceof ServerLevel serverLevel)) {
            return false;
        }
        int h = 0;
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                BlockPos cell = blockPos.offset(i, 0, j);
                GaleCube cube = ModEntityTypes.GALE_CUBE.get().create(serverLevel);
                if (cube == null) {
                    continue;
                }
                cube.setTrueOwner(player);
                cube.moveTo(Vec3.atBottomCenterOf(cell).add(0.0D, 0.05D, 0.0D));
                cube.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(cube.blockPosition()),
                        MobSpawnType.MOB_SUMMONED, null, null);
                if (!serverLevel.addFreshEntity(cube)) {
                    continue;
                }
                BlockState state = serverLevel.getBlockState(cell);
                serverLevel.levelEvent(2001, cell, Block.getId(state));
                serverLevel.setBlockAndUpdate(cell, Blocks.AIR.defaultBlockState());
                stack.shrink(1);
                if (player instanceof ServerPlayer serverPlayer) {
                    CriteriaTriggers.SUMMONED_ENTITY.trigger(serverPlayer, cube);
                }
                ++h;
            }
        }
        return h > 0;
    }
}
