package com.qiuyue.goetyominous.common.mixin.galesanctum;

import com.qiuyue.goetyominous.common.worldgen.galesanctum.GaleSanctumPlans;
import com.qiuyue.goetyominous.common.worldgen.galesanctum.GaleSanctumStructure;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(JigsawStructure.class)
public abstract class JigsawStructureGaleSanctumMixin {
    @Inject(method = "findGenerationPoint", at = @At("HEAD"), cancellable = true, require = 1)
    private void goetyominous$replaceGaleSanctumWithSanctum(Structure.GenerationContext context, CallbackInfoReturnable<Optional<Structure.GenerationStub>> cir) {
        Registry<Structure> structures = context.registryAccess().registryOrThrow(Registries.STRUCTURE);
        Optional<ResourceKey<Structure>> key = structures.getResourceKey((Structure) (Object) this);
        if (key.isEmpty() || !key.get().location().equals(GaleSanctumPlans.MAIN_ID)) {
            return;
        }
        Structure sanctum = structures.get(GaleSanctumPlans.ID);
        if (sanctum instanceof GaleSanctumStructure shrine && shrine.isColdSite(context)) {
            cir.setReturnValue(Optional.empty());
        }
    }
}
