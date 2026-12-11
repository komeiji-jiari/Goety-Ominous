package com.qiuyue.goetyominous.common.mixin.galesanctum;

import com.qiuyue.goetyominous.common.worldgen.galesanctum.GaleSanctumBlend;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(WorldCarver.class)
public abstract class WorldCarverGaleSanctumMixin {
    @Inject(method = "carveBlock", at = @At("HEAD"), cancellable = true, require = 1)
    private void goetyominous$keepShrineLand(CarvingContext context, CarverConfiguration config, ChunkAccess chunk,
                                             Function<BlockPos, Holder<Biome>> biomeAccessor, CarvingMask carvingMask,
                                             BlockPos.MutableBlockPos pos, BlockPos.MutableBlockPos checkPos, Aquifer aquifer,
                                             MutableBoolean reachedSurface, CallbackInfoReturnable<Boolean> cir) {
        if (GaleSanctumBlend.protects(pos.getX(), pos.getY(), pos.getZ())) {
            cir.setReturnValue(false);
        }
    }
}
