package com.qiuyue.goetyominous.common.mixin.crypt;

import com.qiuyue.goetyominous.common.worldgen.crypt.CatacombsStructure;
import com.qiuyue.goetyominous.common.worldgen.crypt.CryptWingStructure;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "me.kall.overlapless.platform.WorldGenStructures", remap = false)
public abstract class OverlaplessCompatMixin {

    @Inject(method = "allowGeneration", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private static void goetyominous$allowCatacombs(ServerLevel level, StructureStart start, int sectionX, int sectionZ,
                                                    CallbackInfoReturnable<Boolean> cir) {
        Structure structure = start.getStructure();
        if (structure instanceof CatacombsStructure || structure instanceof CryptWingStructure) {
            cir.setReturnValue(true);
        }
    }
}
