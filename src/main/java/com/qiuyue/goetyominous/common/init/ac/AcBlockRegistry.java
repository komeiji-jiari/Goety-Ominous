package com.qiuyue.goetyominous.common.init.ac;

import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import com.github.alexmodguy.alexscaves.server.block.ACSoundTypes;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.blocks.ac.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AcBlockRegistry {

    private static final DeferredRegister<Block> AC_BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, GoetyOminous.MOD_ID);

    public static final RegistryObject<Block> MINE_GUARDIAN_BLOCK =
            AC_BLOCKS.register("mine_guardian_block",
                    () -> new MineGuardianBlock(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.METAL)
                            .requiresCorrectToolForDrops()
                            .strength(5.0F, 15.0F)
                            .sound(ACSoundTypes.SCRAP_METAL)
                            .noOcclusion()));

    public static final RegistryObject<Block> ATLATITAN_SERVANT_EGG =
            AC_BLOCKS.register("atlatitan_servant_egg",
                    () -> new AtlatitanServantEggBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .strength(0.5F)
                                    .sound(SoundType.METAL)
                                    .randomTicks()));

    public static final RegistryObject<Block> GROTTOCERATOPS_SERVANT_EGG =
            AC_BLOCKS.register("grottoceratops_servant_egg",
                    () -> new GrottoceratopsServantEggBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .strength(0.5F)
                                    .sound(SoundType.METAL)
                                    .randomTicks()));

    public static final RegistryObject<Block> TREMORSAURUS_SERVANT_EGG =
            AC_BLOCKS.register("tremorsaurus_servant_egg",
                    () -> new TremorsaurusServantEggBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .strength(0.5F)
                                    .sound(SoundType.METAL)
                                    .randomTicks()));

    public static final RegistryObject<Block> RELICHEIRUS_SERVANT_EGG =
            AC_BLOCKS.register("relicheirus_servant_egg",
                    () -> new RelicheirusServantEggBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .strength(0.5F)
                                    .sound(SoundType.METAL)
                                    .randomTicks()));

    public static final RegistryObject<Block> VALLUMRAPTOR_SERVANT_EGG =
            AC_BLOCKS.register("vallumraptor_servant_egg",
                    () -> new VallumraptorServantEggBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.TERRACOTTA_WHITE)
                                    .strength(0.5F)
                                    .sound(SoundType.METAL)
                                    .randomTicks()));

    public static final RegistryObject<Block> TITAN_BOMB =
            AC_BLOCKS.register("titan_bomb",
                    () -> new TitanBombBlock(
                            BlockBehaviour.Properties.of()
                                    .mapColor(MapColor.METAL)
                                    .strength(8.0F, 1001.0F)
                                    .sound(SoundType.METAL)
                                    .noOcclusion()));

    public static final RegistryObject<Block> GAMMAROACH_NEST =
            AC_BLOCKS.register("gammaroach_nest", GammaroachNestBlock::new);

    public static final RegistryObject<Block> DARK_ALTAR_ABYSSMARINE =
            AC_BLOCKS.register("dark_altar_abyssmarine", () -> new AcDarkAltarBlock(abyssmarineProps()));

    public static final RegistryObject<Block> DARK_ALTAR_GUANOSTONE =
            AC_BLOCKS.register("dark_altar_guanostone", () -> new AcDarkAltarBlock(guanostoneProps()));

    public static final RegistryObject<Block> DARK_ALTAR_GINGERBREAD =
            AC_BLOCKS.register("dark_altar_gingerbread", () -> new AcDarkAltarBlock(gingerbreadProps()));

    public static final RegistryObject<Block> DARK_ALTAR_RADROCK =
            AC_BLOCKS.register("dark_altar_radrock", () -> new AcDarkAltarBlock(radrockProps()));

    public static final RegistryObject<Block> DARK_ALTAR_LIMESTONE =
            AC_BLOCKS.register("dark_altar_limestone", () -> new AcDarkAltarBlock(limestoneProps()));

    public static final RegistryObject<Block> DARK_ALTAR_GALENA =
            AC_BLOCKS.register("dark_altar_galena", () -> new AcDarkAltarBlock(galenaProps()));

    public static final RegistryObject<Block> PEDESTAL_ABYSSMARINE =
            AC_BLOCKS.register("pedestal_abyssmarine", () -> new AcPedestalBlock(abyssmarineProps()));

    public static final RegistryObject<Block> PEDESTAL_GUANOSTONE =
            AC_BLOCKS.register("pedestal_guanostone", () -> new AcPedestalBlock(guanostoneProps()));

    public static final RegistryObject<Block> PEDESTAL_GINGERBREAD =
            AC_BLOCKS.register("pedestal_gingerbread", () -> new AcPedestalBlock(gingerbreadProps()));

    public static final RegistryObject<Block> PEDESTAL_RADROCK =
            AC_BLOCKS.register("pedestal_radrock", () -> new AcPedestalBlock(radrockProps()));

    public static final RegistryObject<Block> PEDESTAL_LIMESTONE =
            AC_BLOCKS.register("pedestal_limestone", () -> new AcPedestalBlock(limestoneProps()));

    public static final RegistryObject<Block> PEDESTAL_GALENA =
            AC_BLOCKS.register("pedestal_galena", () -> new AcPedestalBlock(galenaProps()));

    public static final RegistryObject<Block> DARK_ALTAR_CINDER =
            AC_BLOCKS.register("dark_altar_cinder", () -> new AcDarkAltarBlock(cinderProps()));

    public static final RegistryObject<Block> DARK_ALTAR_COPROLITH =
            AC_BLOCKS.register("dark_altar_coprolith", () -> new AcDarkAltarBlock(coprolithProps()));

    public static final RegistryObject<Block> DARK_ALTAR_FROSTED_GINGERBREAD =
            AC_BLOCKS.register("dark_altar_frosted_gingerbread", () -> new AcDarkAltarBlock(frostedGingerbreadProps()));

    public static final RegistryObject<Block> DARK_ALTAR_SMOOTH_BONE =
            AC_BLOCKS.register("dark_altar_smooth_bone", () -> new AcDarkAltarBlock(smoothBoneProps()));

    public static final RegistryObject<Block> PEDESTAL_CINDER =
            AC_BLOCKS.register("pedestal_cinder", () -> new AcPedestalBlock(cinderProps()));

    public static final RegistryObject<Block> PEDESTAL_COPROLITH =
            AC_BLOCKS.register("pedestal_coprolith", () -> new AcPedestalBlock(coprolithProps()));

    public static final RegistryObject<Block> PEDESTAL_FROSTED_GINGERBREAD =
            AC_BLOCKS.register("pedestal_frosted_gingerbread", () -> new AcPedestalBlock(frostedGingerbreadProps()));

    public static final RegistryObject<Block> PEDESTAL_SMOOTH_BONE =
            AC_BLOCKS.register("pedestal_smooth_bone", () -> new AcPedestalBlock(smoothBoneProps()));

    private static BlockBehaviour.Properties abyssmarineProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.ABYSSMARINE.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties guanostoneProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.GUANOSTONE.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties gingerbreadProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.GINGERBREAD_BLOCK.get())
                .noOcclusion().instrument(NoteBlockInstrument.BASS);
    }

    private static BlockBehaviour.Properties radrockProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.RADROCK.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties limestoneProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.LIMESTONE.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties galenaProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.GALENA.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties cinderProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.CINDER_BLOCK.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties coprolithProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.COPROLITH.get()).noOcclusion();
    }

    private static BlockBehaviour.Properties frostedGingerbreadProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.FROSTED_GINGERBREAD_BLOCK.get())
                .noOcclusion().instrument(NoteBlockInstrument.BASS);
    }

    private static BlockBehaviour.Properties smoothBoneProps() {
        return BlockBehaviour.Properties.copy(ACBlockRegistry.SMOOTH_BONE.get()).noOcclusion();
    }

    public static void register(IEventBus modEventBus) {
        AC_BLOCKS.register(modEventBus);
    }
}
