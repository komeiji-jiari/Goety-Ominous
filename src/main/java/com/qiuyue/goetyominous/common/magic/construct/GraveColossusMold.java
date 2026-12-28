package com.qiuyue.goetyominous.common.magic.construct;

import com.Polarice3.Goety.api.magic.IMold;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.Polarice3.Goety.common.research.ResearchList;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.SEHelper;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GraveColossus;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.Predicate;

public class GraveColossusMold implements IMold {
    private static final List<BlockPos> SCULK = List.of(
            new BlockPos(0, 0, 0));
    private static final List<BlockPos> SKULL_PILE = List.of(
            new BlockPos(-1, 0, -1), new BlockPos(0, 0, -1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, 0),
            new BlockPos(1, 0, 0), new BlockPos(-1, 0, 1), new BlockPos(0, 0, 1), new BlockPos(1, 0, 1));
    private static final List<BlockPos> GRAVE_SOIL = List.of(
            new BlockPos(-1, 0, -2), new BlockPos(1, 0, -2), new BlockPos(-2, 0, -1), new BlockPos(2, 0, -1),
            new BlockPos(-2, 0, 1), new BlockPos(2, 0, 1), new BlockPos(-1, 0, 2), new BlockPos(1, 0, 2));
    private static final List<BlockPos> BONE = List.of(
            new BlockPos(0, 0, -2), new BlockPos(-2, 0, 0), new BlockPos(2, 0, 0), new BlockPos(0, 0, 2));
    private static final List<BlockPos> SHADE_STONE = List.of(
            new BlockPos(-1, 0, -3), new BlockPos(0, 0, -3), new BlockPos(1, 0, -3), new BlockPos(-2, 0, -2),
            new BlockPos(2, 0, -2), new BlockPos(-3, 0, -1), new BlockPos(3, 0, -1), new BlockPos(-3, 0, 0),
            new BlockPos(3, 0, 0), new BlockPos(-3, 0, 1), new BlockPos(3, 0, 1), new BlockPos(-2, 0, 2),
            new BlockPos(2, 0, 2), new BlockPos(-1, 0, 3), new BlockPos(0, 0, 3), new BlockPos(1, 0, 3));
    private static final List<BlockPos> CRYPT_STONE = List.of(
            new BlockPos(-1, -1, -3), new BlockPos(1, -1, -3), new BlockPos(-1, -1, -2), new BlockPos(0, -1, -2),
            new BlockPos(1, -1, -2), new BlockPos(-3, -1, -1), new BlockPos(-2, -1, -1), new BlockPos(-1, -1, -1),
            new BlockPos(0, -1, -1), new BlockPos(1, -1, -1), new BlockPos(2, -1, -1), new BlockPos(3, -1, -1),
            new BlockPos(-2, -1, 0), new BlockPos(-1, -1, 0), new BlockPos(0, -1, 0), new BlockPos(1, -1, 0),
            new BlockPos(2, -1, 0), new BlockPos(-3, -1, 1), new BlockPos(-2, -1, 1), new BlockPos(-1, -1, 1),
            new BlockPos(0, -1, 1), new BlockPos(1, -1, 1), new BlockPos(2, -1, 1), new BlockPos(3, -1, 1),
            new BlockPos(-1, -1, 2), new BlockPos(0, -1, 2), new BlockPos(1, -1, 2), new BlockPos(-1, -1, 3),
            new BlockPos(1, -1, 3), new BlockPos(-1, 0, -4), new BlockPos(1, 0, -4), new BlockPos(-2, 0, -3),
            new BlockPos(2, 0, -3), new BlockPos(-3, 0, -2), new BlockPos(3, 0, -2), new BlockPos(-4, 0, -1),
            new BlockPos(4, 0, -1), new BlockPos(-4, 0, 1), new BlockPos(4, 0, 1), new BlockPos(-3, 0, 2),
            new BlockPos(3, 0, 2), new BlockPos(-2, 0, 3), new BlockPos(2, 0, 3), new BlockPos(-1, 0, 4),
            new BlockPos(1, 0, 4));
    private static final List<BlockPos> DARK_MOLD = List.of(
            new BlockPos(0, -1, -3), new BlockPos(-2, -1, -2), new BlockPos(2, -1, -2), new BlockPos(-3, -1, 0),
            new BlockPos(3, -1, 0), new BlockPos(-2, -1, 2), new BlockPos(2, -1, 2), new BlockPos(0, -1, 3),
            new BlockPos(0, 0, -4), new BlockPos(-3, 0, -3), new BlockPos(3, 0, -3), new BlockPos(-4, 0, 0),
            new BlockPos(4, 0, 0), new BlockPos(-3, 0, 3), new BlockPos(3, 0, 3), new BlockPos(0, 0, 4));

    private static boolean check(Level level, BlockPos origin, List<BlockPos> offsets, Predicate<BlockState> predicate) {
        for (BlockPos offset : offsets) {
            if (!predicate.test(level.getBlockState(origin.offset(offset)))) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkBlocks(Level level, BlockPos blockPos) {
        return check(level, blockPos, SCULK, state -> state.is(Blocks.SCULK))
                && check(level, blockPos, SKULL_PILE, state -> state.is(ModBlocks.SKULL_PILE.get()))
                && check(level, blockPos, GRAVE_SOIL, state -> state.is(ModBlocks.GRAVE_SOIL.get()))
                && check(level, blockPos, BONE, state -> state.is(Blocks.BONE_BLOCK))
                && check(level, blockPos, SHADE_STONE, state -> state.is(ModTags.Blocks.SHADE_STONE))
                && check(level, blockPos, CRYPT_STONE, state -> state.is(ModTags.Blocks.CRYPT_STONE))
                && check(level, blockPos, DARK_MOLD, state -> state.is(ModBlocks.DARK_MOLD_BLOCK.get()));
    }

    @Override
    public boolean isStructureValid(Level level, BlockPos blockPos) {
        return checkBlocks(level, blockPos);
    }

    @Override
    public boolean spawnServant(Player player, ItemStack stack, Level level, BlockPos blockPos) {
        if (level.isClientSide || !level.getBlockState(blockPos).is(Blocks.SCULK)) {
            return false;
        }
        if (!checkBlocks(level, blockPos)) {
            player.displayClientMessage(Component.translatable("info.goety.block.fail"), true);
            return false;
        }
        if (!SEHelper.hasResearch(player, ResearchList.WARRED) || !SEHelper.hasResearch(player, ResearchList.HAUNTING)) {
            player.displayClientMessage(Component.translatable("info.goety.research.fail"), true);
            return false;
        }
        if (!conditionsMet(level, player)) {
            player.displayClientMessage(Component.translatable("info.goety.summon.limit"), true);
            return false;
        }
        GraveColossus colossus = ModEntityTypes.GRAVE_COLOSSUS.get().create(level);
        if (colossus == null) {
            return false;
        }
        colossus.setTrueOwner(player);
        colossus.finalizeSpawn((ServerLevelAccessor) level, level.getCurrentDifficultyAt(colossus.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
        colossus.moveTo(blockPos.getX() + 0.5D, blockPos.getY() + 0.05D, blockPos.getZ() + 0.5D, 0.0F, 0.0F);
        if (!level.addFreshEntity(colossus)) {
            return false;
        }
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ModParticleTypes.MAGIC_RUNES.get(), colossus.getX(), colossus.getY() + 1.0D, colossus.getZ(), 0, 0.24F, 0.0D, 1.0D, 1.0D);
        }
        removeBlocks(level, blockPos);
        stack.shrink(1);
        if (player instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.SUMMONED_ENTITY.trigger(serverPlayer, colossus);
        }
        return true;
    }

    public static boolean conditionsMet(Level worldIn, LivingEntity entityLiving) {
        int count = 0;
        if (worldIn instanceof ServerLevel serverLevel) {
            for (Entity entity : serverLevel.getAllEntities()) {
                if (entity instanceof GraveColossus colossus && colossus.getTrueOwner() == entityLiving && colossus.isAlive()) {
                    ++count;
                }
            }
        }
        return count < MobsConfig.GraveColossusLimit.get();
    }

    public static void removeBlocks(Level level, BlockPos blockPos) {
        if (!level.isClientSide) {
            clear(level, blockPos, GRAVE_SOIL, state -> state.is(ModBlocks.GRAVE_SOIL.get()));
            clear(level, blockPos, SKULL_PILE, state -> state.is(ModBlocks.SKULL_PILE.get()));
            clear(level, blockPos, SHADE_STONE, state -> state.is(ModTags.Blocks.SHADE_STONE));
            clear(level, blockPos, BONE, state -> state.is(Blocks.BONE_BLOCK));
            clear(level, blockPos, SCULK, state -> state.is(Blocks.SCULK));
        }
    }

    private static void clear(Level level, BlockPos center, List<BlockPos> offsets, Predicate<BlockState> predicate) {
        for (BlockPos offset : offsets) {
            BlockPos target = center.offset(offset);
            BlockState state = level.getBlockState(target);
            if (predicate.test(state)) {
                level.levelEvent(2001, target, Block.getId(state));
                level.setBlock(target, Blocks.AIR.defaultBlockState(), 3);
            }
        }
    }
}
