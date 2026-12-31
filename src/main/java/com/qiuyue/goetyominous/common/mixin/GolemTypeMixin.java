package com.qiuyue.goetyominous.common.mixin;

import com.Polarice3.Goety.api.magic.GolemType;
import com.Polarice3.Goety.api.magic.IMold;
import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.qiuyue.goetyominous.common.magic.construct.GaleCubeMold;
import com.qiuyue.goetyominous.common.magic.construct.GraveColossusMold;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Map;

@Mixin(GolemType.class)
public class GolemTypeMixin {

    @Inject(method = "getGolemList", at = @At("RETURN"), remap = false, require = 1)
    private static void goetyominous$allowWaterloggedRoots(CallbackInfoReturnable<Map<BlockState, IMold>> cir) {
        Map<BlockState, IMold> map = cir.getReturnValue();
        BlockState roots = ModBlocks.OVERGROWN_ROOTS.get().defaultBlockState();
        if (!roots.hasProperty(BlockStateProperties.WATERLOGGED)) {
            return;
        }
        IMold mold = map.get(roots);
        if (mold != null) {
            map.putIfAbsent(roots.setValue(BlockStateProperties.WATERLOGGED, true), mold);
        }
    }

    @Inject(method = "getMolds", at = @At("RETURN"), remap = false, require = 1)
    private static void goetyominous$allowWaterloggedRootsMolds(BlockState state, CallbackInfoReturnable<List<IMold>> cir) {
        if (!state.is(ModBlocks.OVERGROWN_ROOTS.get())
                || !state.hasProperty(BlockStateProperties.WATERLOGGED)
                || !state.getValue(BlockStateProperties.WATERLOGGED)) {
            return;
        }
        cir.getReturnValue().add(GolemType.LEAPLEAF.getMold());
    }

    @Inject(method = "getGolemList", at = @At("RETURN"), remap = false, require = 1)
    private static void goetyominous$addGraveColossusMold(CallbackInfoReturnable<Map<BlockState, IMold>> cir) {
        cir.getReturnValue().putIfAbsent(Blocks.SCULK.defaultBlockState(), new GraveColossusMold());
    }

    @Inject(method = "getMolds", at = @At("RETURN"), remap = false, require = 1)
    private static void goetyominous$addGraveColossusMolds(BlockState state, CallbackInfoReturnable<List<IMold>> cir) {
        if (state.is(Blocks.SCULK)) {
            cir.getReturnValue().add(new GraveColossusMold());
        }
    }

    @Inject(method = "getGolemList", at = @At("RETURN"), remap = false, require = 1)
    private static void goetyominous$addGaleCubeMold(CallbackInfoReturnable<Map<BlockState, IMold>> cir) {
        cir.getReturnValue().putIfAbsent(ModBlocks.MARBLE_BLOCK.get().defaultBlockState(), new GaleCubeMold());
    }

    @Inject(method = "getMolds", at = @At("RETURN"), remap = false, require = 1)
    private static void goetyominous$addGaleCubeMolds(BlockState state, CallbackInfoReturnable<List<IMold>> cir) {
        if (state.is(ModBlocks.MARBLE_BLOCK.get())) {
            cir.getReturnValue().add(new GaleCubeMold());
        }
    }
}
