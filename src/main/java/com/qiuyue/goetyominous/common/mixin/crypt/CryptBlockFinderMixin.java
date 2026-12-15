package com.qiuyue.goetyominous.common.mixin.crypt;

import com.Polarice3.Goety.common.world.structures.ModStructures;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.BlockFinder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockFinder.class)
public abstract class CryptBlockFinderMixin {

    @Inject(method = "findStructure(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/resources/ResourceKey;)Z", at = @At("RETURN"), cancellable = true, require = 1, remap = false)
    private static void goetyominous$catacombsKey(ServerLevel serverLevel, BlockPos blockPos,
                                                  ResourceKey<Structure> resourceKey,
                                                  CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && ModStructures.CRYPT_KEY.equals(resourceKey)
                && serverLevel.structureManager().getStructureWithPieceAt(blockPos, ModTags.Structures.CRYPT).isValid()) {
            cir.setReturnValue(true);
        }
    }
}
