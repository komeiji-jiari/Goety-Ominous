package com.qiuyue.goetyominous.common.worldgen.galesanctum;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class GaleSanctumStructures {

    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_TYPE, GoetyOminous.MOD_ID);
    public static final DeferredRegister<StructurePlacementType<?>> PLACEMENT_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PLACEMENT, GoetyOminous.MOD_ID);
    public static final DeferredRegister<StructureProcessorType<?>> PROCESSOR_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, GoetyOminous.MOD_ID);

    public static final RegistryObject<StructureType<GaleSanctumStructure>> WIND_SHRINE =
            STRUCTURE_TYPES.register("gale_sanctum", () -> () -> GaleSanctumStructure.CODEC);
    public static final RegistryObject<StructureType<GaleSanctumExpansionStructure>> WIND_SHRINE_EXPANSION =
            STRUCTURE_TYPES.register("gale_sanctum_expansion", () -> () -> GaleSanctumExpansionStructure.CODEC);
    public static final RegistryObject<StructurePlacementType<GaleSanctumExpansionPlacement>> WIND_SHRINE_EXPANSION_PLACEMENT =
            PLACEMENT_TYPES.register("gale_sanctum_expansion", () -> () -> GaleSanctumExpansionPlacement.CODEC);
    public static final RegistryObject<StructureProcessorType<GaleSanctumFoundationProcessor>> WIND_SHRINE_FOUNDATION =
            PROCESSOR_TYPES.register("wind_shrine_foundation", () -> () -> GaleSanctumFoundationProcessor.CODEC);

    private GaleSanctumStructures() {
    }
}
