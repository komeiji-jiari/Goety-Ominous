package com.qiuyue.goetyominous.common.init;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.blocks.PiglinMerchantSpawnerBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.CreepCageBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.CultStatueBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.GoldenChestBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.GraveColossusSkullBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.GoldenTrappedChestBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.HurricaneCoreBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.PlushieBlockEntity;
import com.qiuyue.goetyominous.common.blocks.entities.WolfTotemBlockEntity;
import com.qiuyue.goetyominous.common.blocks.trial.TrialBlocks;
import com.qiuyue.goetyominous.common.blocks.trial.TrialSpawnerBlockEntity;
import com.qiuyue.goetyominous.common.blocks.trial.VaultBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GoetyOminous.MOD_ID);

    public static final RegistryObject<BlockEntityType<VaultBlockEntity>> VAULT =
            BLOCK_ENTITIES.register("vault",
                    () -> BlockEntityType.Builder.of(
                            VaultBlockEntity::new,
                            TrialBlocks.VAULT.get()).build(null));

    public static final RegistryObject<BlockEntityType<TrialSpawnerBlockEntity>> TRIAL_SPAWNER =
            BLOCK_ENTITIES.register("trial_spawner",
                    () -> BlockEntityType.Builder.of(
                            TrialSpawnerBlockEntity::new,
                            TrialBlocks.TRIAL_SPAWNER.get()).build(null));

    public static final RegistryObject<BlockEntityType<PiglinMerchantSpawnerBlockEntity>> PIGLIN_MERCHANT_SPAWNER =
            BLOCK_ENTITIES.register("piglin_merchant_spawner",
                    () -> BlockEntityType.Builder.of(
                            PiglinMerchantSpawnerBlockEntity::new,
                            ModBlocks.PIGLIN_MERCHANT_SPAWNER.get()).build(null));

    public static final RegistryObject<BlockEntityType<HurricaneCoreBlockEntity>> HURRICANE_CORE =
            BLOCK_ENTITIES.register("hurricane_core",
                    () -> BlockEntityType.Builder.of(
                            HurricaneCoreBlockEntity::new,
                            ModBlocks.HURRICANE_CORE.get()).build(null));

    public static final RegistryObject<BlockEntityType<WolfTotemBlockEntity>> WOLF_TOTEM =
            BLOCK_ENTITIES.register("wolf_totem",
                    () -> BlockEntityType.Builder.of(
                            WolfTotemBlockEntity::new,
                            ModBlocks.WOLF_TOTEM.get()).build(null));

    public static final RegistryObject<BlockEntityType<CreepCageBlockEntity>> CREEP_CAGE =
            BLOCK_ENTITIES.register("creep_cage",
                    () -> BlockEntityType.Builder.of(
                            CreepCageBlockEntity::new,
                            ModBlocks.CREEP_CAGE.get()).build(null));

    public static final RegistryObject<BlockEntityType<CultStatueBlockEntity>> CULT_STATUE =
            BLOCK_ENTITIES.register("cult_statue",
                    () -> BlockEntityType.Builder.of(
                            CultStatueBlockEntity::new,
                            ModBlocks.CULT_STATUE.get(),
                            ModBlocks.GOLDEN_PIGLIN_STATUE.get()).build(null));

    public static final RegistryObject<BlockEntityType<PlushieBlockEntity>> PLUSHIE =
            BLOCK_ENTITIES.register("plushie",
                    () -> BlockEntityType.Builder.of(
                            PlushieBlockEntity::new,
                            ModBlocks.plushieBlocks()).build(null));

    public static final RegistryObject<BlockEntityType<GoldenChestBlockEntity>> GOLDEN_CHEST =
            BLOCK_ENTITIES.register("golden_chest",
                    () -> BlockEntityType.Builder.of(
                            GoldenChestBlockEntity::new,
                            ModBlocks.GOLDEN_CHEST.get()).build(null));

    public static final RegistryObject<BlockEntityType<GoldenTrappedChestBlockEntity>> GOLDEN_TRAPPED_CHEST =
            BLOCK_ENTITIES.register("trapped_golden_chest",
                    () -> BlockEntityType.Builder.of(
                            GoldenTrappedChestBlockEntity::new,
                            ModBlocks.TRAPPED_GOLDEN_CHEST.get()).build(null));

    public static final RegistryObject<BlockEntityType<GraveColossusSkullBlockEntity>> GRAVE_COLOSSUS_SKULL =
            BLOCK_ENTITIES.register("grave_colossus_skull",
                    () -> BlockEntityType.Builder.of(
                            GraveColossusSkullBlockEntity::new,
                            ModBlocks.GRAVE_COLOSSUS_SKULL_BLOCK.get(),
                            ModBlocks.WALL_GRAVE_COLOSSUS_SKULL_BLOCK.get()).build(null));

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }
}