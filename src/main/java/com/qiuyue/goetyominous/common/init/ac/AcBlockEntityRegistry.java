package com.qiuyue.goetyominous.common.init.ac;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.blocks.entities.ac.AcDarkAltarBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.AcPedestalBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.TitanBombBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.AtlatitanServantEggBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.GammaroachNestBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.GrottoceratopsServantEggBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.RelicheirusServantEggBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.TremorsaurusServantEggBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.ac.VallumraptorServantEggBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AcBlockEntityRegistry {

    private static final DeferredRegister<BlockEntityType<?>> AC_BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GoetyOminous.MOD_ID);

    public static final RegistryObject<BlockEntityType<AtlatitanServantEggBlockEntity>> ATLATITAN_SERVANT_EGG =
            AC_BLOCK_ENTITIES.register("atlatitan_servant_egg",
                    () -> BlockEntityType.Builder.of(
                            AtlatitanServantEggBlockEntity::new,
                            AcBlockRegistry.ATLATITAN_SERVANT_EGG.get()).build(null));

    public static final RegistryObject<BlockEntityType<GrottoceratopsServantEggBlockEntity>> GROTTOCERATOPS_SERVANT_EGG =
            AC_BLOCK_ENTITIES.register("grottoceratops_servant_egg",
                    () -> BlockEntityType.Builder.of(
                            GrottoceratopsServantEggBlockEntity::new,
                            AcBlockRegistry.GROTTOCERATOPS_SERVANT_EGG.get()).build(null));

    public static final RegistryObject<BlockEntityType<TremorsaurusServantEggBlockEntity>> TREMORSAURUS_SERVANT_EGG =
            AC_BLOCK_ENTITIES.register("tremorsaurus_servant_egg",
                    () -> BlockEntityType.Builder.of(
                            TremorsaurusServantEggBlockEntity::new,
                            AcBlockRegistry.TREMORSAURUS_SERVANT_EGG.get()).build(null));

    public static final RegistryObject<BlockEntityType<RelicheirusServantEggBlockEntity>> RELICHEIRUS_SERVANT_EGG =
            AC_BLOCK_ENTITIES.register("relicheirus_servant_egg",
                    () -> BlockEntityType.Builder.of(
                            RelicheirusServantEggBlockEntity::new,
                            AcBlockRegistry.RELICHEIRUS_SERVANT_EGG.get()).build(null));

    public static final RegistryObject<BlockEntityType<VallumraptorServantEggBlockEntity>> VALLUMRAPTOR_SERVANT_EGG =
            AC_BLOCK_ENTITIES.register("vallumraptor_servant_egg",
                    () -> BlockEntityType.Builder.of(
                            VallumraptorServantEggBlockEntity::new,
                            AcBlockRegistry.VALLUMRAPTOR_SERVANT_EGG.get()).build(null));

    public static final RegistryObject<BlockEntityType<TitanBombBlockEntity>> TITAN_BOMB =
            AC_BLOCK_ENTITIES.register("titan_bomb",
                    () -> BlockEntityType.Builder.of(
                            TitanBombBlockEntity::new,
                            AcBlockRegistry.TITAN_BOMB.get()).build(null));

    public static final RegistryObject<BlockEntityType<GammaroachNestBlockEntity>> GAMMAROACH_NEST =
            AC_BLOCK_ENTITIES.register("gammaroach_nest",
                    () -> BlockEntityType.Builder.of(
                            GammaroachNestBlockEntity::new,
                            AcBlockRegistry.GAMMAROACH_NEST.get()).build(null));

    public static final RegistryObject<BlockEntityType<AcDarkAltarBlockEntity>> DARK_ALTAR =
            AC_BLOCK_ENTITIES.register("dark_altar",
                    () -> BlockEntityType.Builder.of(
                            AcDarkAltarBlockEntity::new,
                            AcBlockRegistry.DARK_ALTAR_ABYSSMARINE.get(),
                            AcBlockRegistry.DARK_ALTAR_GUANOSTONE.get(),
                            AcBlockRegistry.DARK_ALTAR_GINGERBREAD.get(),
                            AcBlockRegistry.DARK_ALTAR_RADROCK.get(),
                            AcBlockRegistry.DARK_ALTAR_LIMESTONE.get(),
                            AcBlockRegistry.DARK_ALTAR_GALENA.get(),
                            AcBlockRegistry.DARK_ALTAR_CINDER.get(),
                            AcBlockRegistry.DARK_ALTAR_COPROLITH.get(),
                            AcBlockRegistry.DARK_ALTAR_FROSTED_GINGERBREAD.get(),
                            AcBlockRegistry.DARK_ALTAR_SMOOTH_BONE.get()).build(null));

    public static final RegistryObject<BlockEntityType<AcPedestalBlockEntity>> PEDESTAL =
            AC_BLOCK_ENTITIES.register("pedestal",
                    () -> BlockEntityType.Builder.of(
                            AcPedestalBlockEntity::new,
                            AcBlockRegistry.PEDESTAL_ABYSSMARINE.get(),
                            AcBlockRegistry.PEDESTAL_GUANOSTONE.get(),
                            AcBlockRegistry.PEDESTAL_GINGERBREAD.get(),
                            AcBlockRegistry.PEDESTAL_RADROCK.get(),
                            AcBlockRegistry.PEDESTAL_LIMESTONE.get(),
                            AcBlockRegistry.PEDESTAL_GALENA.get(),
                            AcBlockRegistry.PEDESTAL_CINDER.get(),
                            AcBlockRegistry.PEDESTAL_COPROLITH.get(),
                            AcBlockRegistry.PEDESTAL_FROSTED_GINGERBREAD.get(),
                            AcBlockRegistry.PEDESTAL_SMOOTH_BONE.get()).build(null));

    public static void register(IEventBus eventBus) {
        AC_BLOCK_ENTITIES.register(eventBus);
    }
}
