package com.qiuyue.goetyominous.common.items.lm;

import com.Polarice3.Goety.common.items.ServantSpawnEggItem;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.lm.LmEntityRegistry;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.Polarice3.Goety.common.items.ServantSpawnEggs.egg;

public class LmItems {

    public static final DeferredRegister<Item> LM_ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, GoetyOminous.MOD_ID);

    public static final RegistryObject<ServantSpawnEggItem> OVERGROWN_COLOSSUS_SPAWN_EGG = LM_ITEMS.register(
            "overgrown_colossus_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.OVERGROWN_COLOSSUS_SERVANT, 0x999999, 0x669900, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FROSTBITTEN_GOLEM_SPAWN_EGG = LM_ITEMS.register(
            "frostbitten_golem_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.FROSTBITTEN_GOLEM_SERVANT, 0x678191, 0x33CCFF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ANCIENT_GUARDIAN_SPAWN_EGG = LM_ITEMS.register(
            "ancient_guardian_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.ANCIENT_GUARDIAN_SERVANT, 0x52473E, 0x7A675F, egg()));

    public static final RegistryObject<ServantSpawnEggItem> POSSESSED_PALADIN_SPAWN_EGG = LM_ITEMS.register(
            "possessed_paladin_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.POSSESSED_PALADIN_SERVANT, 0x666666, 0x660099, egg()));

    public static final RegistryObject<ServantSpawnEggItem> THE_OBLITERATOR_SPAWN_EGG = LM_ITEMS.register(
            "the_obliterator_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.THE_OBLITERATOR_SERVANT, 0x427367, 0xB5E45A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> HOVERING_HURRICANE_SPAWN_EGG = LM_ITEMS.register(
            "hovering_hurricane_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.HOVERING_HURRICANE_SERVANT, 0xA3E5FF, 0x4E739C, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CLOUD_GOLEM_SPAWN_EGG = LM_ITEMS.register(
            "cloud_golem_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.CLOUD_GOLEM_SERVANT, 0xFFFFFF, 0xCCFFFF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> WANDERING_EYE_SPAWN_EGG = LM_ITEMS.register(
            "wandering_eye_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.WANDERING_EYE_SERVANT, 0xD5DA94, 0x659B7D, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SHULKER_MIMIC_SPAWN_EGG = LM_ITEMS.register(
            "shulker_mimic_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.SHULKER_MIMIC_SERVANT, 0x914A91, 0x543054, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ANNIHILATION_PURSUER_SPAWN_EGG = LM_ITEMS.register(
            "annihilation_pursuer_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.ANNIHILATION_PURSUER_SERVANT, 0x132E37, 0x579143, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FLAME_DRIFTER_SPAWN_EGG = LM_ITEMS.register(
            "flame_drifter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.FLAME_DRIFTER_SERVANT, 0xD7DA94, 0x88C35A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FLAMEBORN_WARRIOR_SPAWN_EGG = LM_ITEMS.register(
            "flameborn_warrior_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.FLAMEBORN_WARRIOR_SERVANT, 0x161616, 0x579143, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FLAMEBORN_GUARD_SPAWN_EGG = LM_ITEMS.register(
            "flameborn_guard_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.FLAMEBORN_GUARD_SERVANT, 0x161616, 0x427367, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BEHEADED_KNIGHT_SPAWN_EGG = LM_ITEMS.register(
            "beheaded_knight_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.BEHEADED_KNIGHT_SERVANT, 0x758085, 0xC73333, egg()));

    public static final RegistryObject<ServantSpawnEggItem> RESURRECTED_KNIGHT_SPAWN_EGG = LM_ITEMS.register(
            "resurrected_knight_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.RESURRECTED_KNIGHT_SERVANT, 0x758085, 0x349E9C, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ENDERSENT_SPAWN_EGG = LM_ITEMS.register(
            "chorusent_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.ENDERSENT_SERVANT, 0x000000, 0x990099, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CHORUSLING_SPAWN_EGG = LM_ITEMS.register(
            "chorusling_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.CHORUSLING_SERVANT, 0x312933, 0x473147, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FRACTURED_SPAWN_EGG = LM_ITEMS.register(
            "fractured_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.FRACTURED_SERVANT, 0x28707F, 0x39BEC5, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FRACTURED_APOSTLE_SPAWN_EGG = LM_ITEMS.register(
            "fractured_apostle_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.FRACTURED_APOSTLE_SERVANT, 0xC73333, 0xDBA213, egg()));

    public static final RegistryObject<ServantSpawnEggItem> HAUNTED_KNIGHT_SPAWN_EGG = LM_ITEMS.register(
            "haunted_knight_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.HAUNTED_KNIGHT_SERVANT, 0x666666, 0xCCCCCC, egg()));

    public static final RegistryObject<ServantSpawnEggItem> HAUNTED_GUARD_SPAWN_EGG = LM_ITEMS.register(
            "haunted_guard_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.HAUNTED_GUARD_SERVANT, 0x666666, 0xFFCC33, egg()));

    public static final RegistryObject<ServantSpawnEggItem> AMBUSHER_SPAWN_EGG = LM_ITEMS.register(
            "ambusher_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.AMBUSHER_SERVANT, 0x584848, 0x786868, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SPIKY_BUG_SPAWN_EGG = LM_ITEMS.register(
            "spiky_bug_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.SPIKY_BUG_SERVANT, 0x584848, 0x685858, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BOMBER_SPAWN_EGG = LM_ITEMS.register(
            "bomber_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.BOMBER_SERVANT, 0xC8A868, 0xE8E8B8, egg()));

    public static final RegistryObject<ServantSpawnEggItem> WARPED_FUNGUSSUS_SPAWN_EGG = LM_ITEMS.register(
            "warped_fungussus_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.WARPED_FUNGUSSUS_SERVANT, 0x009999, 0xFF9933, egg()));

    public static final RegistryObject<ServantSpawnEggItem> LAVA_EATER_SPAWN_EGG = LM_ITEMS.register(
            "lava_eater_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.LAVA_EATER_SERVANT, 0x333333, 0xCC6600, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SKELETOSAURUS_SPAWN_EGG = LM_ITEMS.register(
            "skeletosaurus_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.SKELETOSAURUS_SERVANT, 0xCCCCCC, 0x999999, egg()));

    public static final RegistryObject<ServantSpawnEggItem> WITHERED_ABOMINATION_SPAWN_EGG = LM_ITEMS.register(
            "withered_abomination_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.WITHERED_ABOMINATION_SERVANT, 0x121212, 0x000000, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DUNE_SENTINEL_SPAWN_EGG = LM_ITEMS.register(
            "dune_sentinel_servant_spawn_egg",
            () -> new ServantSpawnEggItem(LmEntityRegistry.DUNE_SENTINEL_SERVANT, 0xE8D8A0, 0xC8B070, egg()));

    public static void register(IEventBus modEventBus) {
        LM_ITEMS.register(modEventBus);
    }
}
