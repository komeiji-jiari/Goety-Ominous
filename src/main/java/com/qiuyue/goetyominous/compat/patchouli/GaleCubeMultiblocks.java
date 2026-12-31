package com.qiuyue.goetyominous.compat.patchouli;

import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.google.common.base.Suppliers;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.resources.ResourceLocation;
import vazkii.patchouli.api.IMultiblock;
import vazkii.patchouli.api.IStateMatcher;
import vazkii.patchouli.api.PatchouliAPI;

import java.util.function.Supplier;

public class GaleCubeMultiblocks {

    public static final Supplier<IMultiblock> GALE_CUBE = Suppliers.memoize(() -> {
        IStateMatcher marble = PatchouliAPI.get().predicateMatcher(ModBlocks.MARBLE_BLOCK.get(),
                state -> state.is(ModBlocks.MARBLE_BLOCK.get()));
        IStateMatcher indentedGold = PatchouliAPI.get().predicateMatcher(ModBlocks.INDENTED_GOLD_BLOCK.get(),
                state -> state.is(ModBlocks.INDENTED_GOLD_BLOCK.get()));
        IStateMatcher jadeTiles = PatchouliAPI.get().predicateMatcher(ModBlocks.JADE_TILES.get(),
                state -> state.is(ModBlocks.JADE_TILES.get()));
        return PatchouliAPI.get().makeMultiblock(
                new String[][]{{"IJI", "J0J", "IJI"}},
                new Object[]{'I', indentedGold, 'J', jadeTiles, '0', marble});
    });

    public static void setup() {
        PatchouliAPI.get().registerMultiblock(
                new ResourceLocation(GoetyOminous.MOD_ID, "gale_cube"), GALE_CUBE.get());
    }
}
