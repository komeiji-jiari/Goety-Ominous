package com.qiuyue.goetyominous.compat.patchouli;

import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.Polarice3.Goety.init.ModTags;
import com.google.common.base.Suppliers;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import vazkii.patchouli.api.IMultiblock;
import vazkii.patchouli.api.IStateMatcher;
import vazkii.patchouli.api.PatchouliAPI;

import java.util.function.Supplier;

public class GraveColossusMultiblocks {

    public static final Supplier<IMultiblock> GRAVE_COLOSSUS = Suppliers.memoize(() -> {
        IStateMatcher cryptStone = PatchouliAPI.get().predicateMatcher(ModBlocks.CRYPT_STONE_BLOCK.get(),
                state -> state.is(ModTags.Blocks.CRYPT_STONE));
        IStateMatcher darkMold = PatchouliAPI.get().predicateMatcher(ModBlocks.DARK_MOLD_BLOCK.get(),
                state -> state.is(ModBlocks.DARK_MOLD_BLOCK.get()));
        IStateMatcher shadeStone = PatchouliAPI.get().predicateMatcher(ModBlocks.SHADE_STONE_BLOCK.get(),
                state -> state.is(ModTags.Blocks.SHADE_STONE));
        IStateMatcher graveSoil = PatchouliAPI.get().predicateMatcher(ModBlocks.GRAVE_SOIL.get(),
                state -> state.is(ModBlocks.GRAVE_SOIL.get()));
        IStateMatcher boneBlock = PatchouliAPI.get().predicateMatcher(Blocks.BONE_BLOCK,
                state -> state.is(Blocks.BONE_BLOCK));
        IStateMatcher skullPile = PatchouliAPI.get().predicateMatcher(ModBlocks.SKULL_PILE.get(),
                state -> state.is(ModBlocks.SKULL_PILE.get()));
        IStateMatcher sculk = PatchouliAPI.get().predicateMatcher(Blocks.SCULK,
                state -> state.is(Blocks.SCULK));
        return PatchouliAPI.get().makeMultiblock(
                new String[][]{
                        {"___CMC___", "_MC###CM_", "_C#GBG#C_", "C#GPPPG#C", "M#BP0PB#M",
                                "C#GPPPG#C", "_C#GBG#C_", "_MC###CM_", "___CMC___"},
                        {"_________", "___CMC___", "__MCCCM__", "_CCCCCCC_", "_MCCCCCM_",
                                "_CCCCCCC_", "__MCCCM__", "___CMC___", "_________"}},
                new Object[]{'C', cryptStone, 'M', darkMold, '#', shadeStone, 'G', graveSoil,
                        'B', boneBlock, 'P', skullPile, '0', sculk});
    });

    public static final Supplier<IMultiblock> GRAVE_COLOSSUS_REVIVE = Suppliers.memoize(() -> {
        IStateMatcher skullBlock = PatchouliAPI.get().predicateMatcher(
                com.qiuyue.goetyominous.common.init.ModBlocks.GRAVE_COLOSSUS_SKULL_BLOCK.get(),
                state -> state.is(com.qiuyue.goetyominous.common.init.ModBlocks.GRAVE_COLOSSUS_SKULL_BLOCK.get())
                        || state.is(com.qiuyue.goetyominous.common.init.ModBlocks.WALL_GRAVE_COLOSSUS_SKULL_BLOCK.get()));
        IStateMatcher boneBlock = PatchouliAPI.get().predicateMatcher(Blocks.BONE_BLOCK,
                state -> state.is(Blocks.BONE_BLOCK));
        IStateMatcher graveSoil = PatchouliAPI.get().predicateMatcher(ModBlocks.GRAVE_SOIL.get(),
                state -> state.is(ModBlocks.GRAVE_SOIL.get()));
        IStateMatcher sculk = PatchouliAPI.get().predicateMatcher(Blocks.SCULK,
                state -> state.is(Blocks.SCULK));
        IStateMatcher shadeStone = PatchouliAPI.get().predicateMatcher(ModBlocks.SHADE_STONE_BLOCK.get(),
                state -> state.is(ModTags.Blocks.SHADE_STONE));
        IStateMatcher skullPile = PatchouliAPI.get().predicateMatcher(ModBlocks.SKULL_PILE.get(),
                state -> state.is(ModBlocks.SKULL_PILE.get()));
        IStateMatcher darkMold = PatchouliAPI.get().predicateMatcher(ModBlocks.DARK_MOLD_BLOCK.get(),
                state -> state.is(ModBlocks.DARK_MOLD_BLOCK.get()));
        return PatchouliAPI.get().makeMultiblock(
                new String[][]{{"__H__"}, {"BGSGB"}, {"_#D#_"}, {"__0__"}},
                new Object[]{'H', skullBlock, 'B', boneBlock, 'G', graveSoil, 'S', sculk,
                        '#', shadeStone, 'D', skullPile, '0', darkMold});
    });

    public static void setup() {
        PatchouliAPI.get().registerMultiblock(
                new ResourceLocation(GoetyOminous.MOD_ID, "grave_colossus"), GRAVE_COLOSSUS.get());
        PatchouliAPI.get().registerMultiblock(
                new ResourceLocation(GoetyOminous.MOD_ID, "grave_colossus_revive"), GRAVE_COLOSSUS_REVIVE.get());
    }
}
