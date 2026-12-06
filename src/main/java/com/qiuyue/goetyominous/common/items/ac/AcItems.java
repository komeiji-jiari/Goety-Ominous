package com.qiuyue.goetyominous.common.items.ac;

import com.Polarice3.Goety.common.items.ServantSpawnEggItem;
import com.Polarice3.Goety.common.items.magic.MagicFocus;
import com.github.alexmodguy.alexscaves.server.item.ACFoods;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ac.AcBlockRegistry;
import com.qiuyue.goetyominous.common.init.ac.AcEntityRegistry;
import com.qiuyue.goetyominous.common.magic.spells.ac.*;
import com.qiuyue.goetyominous.compat.mod.GoetyRevelationCompat;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.awt.*;
import java.util.function.Supplier;

public class AcItems {

    public static final DeferredRegister<Item> AC_ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, GoetyOminous.MOD_ID);

    public static final Rarity RARITY_DEEP_SEA = Rarity.create("goetyominous:deep_sea",
            style -> {
                float progress = (float) (System.currentTimeMillis() % 6000L) / 6000.0F;
                float hue = 0.58F + 0.08F * (float) Math.sin(progress * Math.PI * 2.0D);
                return style.withColor(Color.HSBtoRGB(hue, 0.85F, 0.95F));
            });

    public static final RegistryObject<Item> KEY_OF_RLYEH = AC_ITEMS.register("key_of_rlyeh",
            () -> GoetyRevelationCompat.isLoaded()
                    ? KeyOfRlyehHolder.REVELATION.get()
                    : new KeyOfRlyehItem(new Item.Properties().stacksTo(1).rarity(RARITY_DEEP_SEA)));

    private static final class KeyOfRlyehHolder {
        private static final Supplier<Item> REVELATION = () -> {
            try {
                return new KeyOfRlyehStaffItem(new Item.Properties().stacksTo(1).rarity(RARITY_DEEP_SEA));
            } catch (Throwable t) {
                return new KeyOfRlyehItem(new Item.Properties().stacksTo(1).rarity(RARITY_DEEP_SEA));
            }
        };
    }

    public static final RegistryObject<BarbaricAxeItem> BARBARIC_AXE =
            AC_ITEMS.register("barbaric_axe", BarbaricAxeItem::new);

    public static final RegistryObject<ServantSpawnEggItem> ATLATITAN_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("atlatitan_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.ATLATITAN_SERVANT, 0xB67000, 0xBFBAA4, egg()));

    public static final RegistryObject<ServantSpawnEggItem> LUXTRUCTOSAURUS_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("luxtructosaurus_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.LUXTRUCTOSAURUS_SERVANT, 0x1F0E15, 0xB30C03, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GROTTOCERATOPS_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("grottoceratops_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.GROTTOCERATOPS_SERVANT, 0xAC3B03, 0xD39B4E, egg()));

    public static final RegistryObject<BlockItem> MINE_GUARDIAN_BLOCK =
            AC_ITEMS.register("mine_guardian_block",
                    () -> new BlockItem(AcBlockRegistry.MINE_GUARDIAN_BLOCK.get(), egg()));

    public static final RegistryObject<BlockItem> GAMMAROACH_NEST =
            AC_ITEMS.register("gammaroach_nest",
                    () -> new BlockItem(AcBlockRegistry.GAMMAROACH_NEST.get(), egg()));

    public static final RegistryObject<BlockItem> TITAN_BOMB =
            AC_ITEMS.register("titan_bomb",
                    () -> new TitanBombBlockItem(AcBlockRegistry.TITAN_BOMB.get(),
                            new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final RegistryObject<BlockItem> ATLATITAN_SERVANT_EGG =
            AC_ITEMS.register("atlatitan_servant_egg",
                    () -> new BlockItem(AcBlockRegistry.ATLATITAN_SERVANT_EGG.get(), egg()));

    public static final RegistryObject<BlockItem> GROTTOCERATOPS_SERVANT_EGG =
            AC_ITEMS.register("grottoceratops_servant_egg",
                    () -> new BlockItem(AcBlockRegistry.GROTTOCERATOPS_SERVANT_EGG.get(), egg()));

    public static final RegistryObject<ServantSpawnEggItem> TREMORSAURUS_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("tremorsaurus_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.TREMORSAURUS_SERVANT, 0x53780E, 0xDFA211, egg()));

    public static final RegistryObject<BlockItem> TREMORSAURUS_SERVANT_EGG =
            AC_ITEMS.register("tremorsaurus_servant_egg",
                    () -> new BlockItem(AcBlockRegistry.TREMORSAURUS_SERVANT_EGG.get(), egg()));

    public static final RegistryObject<ServantSpawnEggItem> RELICHEIRUS_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("relicheirus_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.RELICHEIRUS_SERVANT, 0x6AE4F9, 0x5B2152, egg()));

    public static final RegistryObject<BlockItem> RELICHEIRUS_SERVANT_EGG =
            AC_ITEMS.register("relicheirus_servant_egg",
                    () -> new BlockItem(AcBlockRegistry.RELICHEIRUS_SERVANT_EGG.get(), egg()));

    public static final RegistryObject<ServantSpawnEggItem> VALLUMRAPTOR_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("vallumraptor_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.VALLUMRAPTOR_SERVANT, 0x22389A, 0xEEE5AB, egg()));

    public static final RegistryObject<BlockItem> VALLUMRAPTOR_SERVANT_EGG =
            AC_ITEMS.register("vallumraptor_servant_egg",
                    () -> new BlockItem(AcBlockRegistry.VALLUMRAPTOR_SERVANT_EGG.get(), egg()));

    public static final RegistryObject<ServantSpawnEggItem> TREMORZILLA_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("tremorzilla_servant_spawn_egg",
                                        () -> new ServantSpawnEggItem(AcEntityRegistry.TREMORZILLA_SERVANT, 0x574D2F, 0x8CFF08, egg()));

    public static final RegistryObject<ServantSpawnEggItem> NUCLEEPER_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("nucleeper_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.NUCLEEPER_SERVANT, 0x95A1A5, 0xFF00, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BRAINIAC_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("brainiac_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.BRAINIAC_SERVANT, 0x3E5136, 0xE87C9E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CANIAC_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("caniac_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.CANIAC_SERVANT, 0xF9F0FF, 0xFF3F56, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GAMMAROACH_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("gammaroach_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.GAMMAROACH_SERVANT, 0x56682A, 0x2A2B19, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CORRODENT_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("corrodent_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.CORRODENT_SERVANT, 0x351A14, 0x593B33, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GUMMY_BEAR_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("gummy_bear_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.GUMMY_BEAR_SERVANT, 0xFF463F, 0xFDA09E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CARAMEL_CUBE_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("caramel_cube_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.CARAMEL_CUBE_SERVANT, 0xCC8015, 0xFFE2A8, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GUMBEEPER_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("gumbeeper_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.GUMBEEPER_SERVANT, 0xFF2B44, 0xE7BAFF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GUM_WORM_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("gum_worm_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.GUM_WORM_SERVANT, 0x92FFD9, 0xFFA1DC, egg()));

    public static final RegistryObject<ServantSpawnEggItem> VESPER_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("vesper_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.VESPER_SERVANT, 0x884E2A, 0xA54A6B, egg()));

    public static final RegistryObject<ServantSpawnEggItem> TELETOR_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("teletor_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.TELETOR_SERVANT, 0x433B4A, 0x60EF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FORSAKEN_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("forsaken_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.FORSAKEN_SERVANT, 0x0B0B10, 0x9AA7C7, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CANDICORN_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("candicorn_servant_spawn_egg",

                    () -> new ServantSpawnEggItem(AcEntityRegistry.CANDICORN_SERVANT, 0xE86B00, 0xFFEF57, egg()));

    public static final RegistryObject<ServantSpawnEggItem> MINE_GUARDIAN_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("mine_guardian_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.MINE_GUARDIAN_SERVANT, 0x404253, 0xE62008, egg()));

    public static final RegistryObject<ServantSpawnEggItem> NUCLEAR_GUARDIAN_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("nuclear_guardian_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.NUCLEAR_GUARDIAN_SERVANT, 0x242E36, 0x00DF00, egg()));

    public static final RegistryObject<ServantSpawnEggItem> HULLBREAKER_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("hullbreaker_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.HULLBREAKER_SERVANT, 0x182538, 0x76FFFD, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DEEP_ONE_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("deep_one_servant_spawn_egg",

                    () -> new ServantSpawnEggItem(AcEntityRegistry.DEEP_ONE_SERVANT, 0x0D2547, 0x0A843B, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DEEP_ONE_KNIGHT_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("deep_one_knight_servant_spawn_egg",

                    () -> new ServantSpawnEggItem(AcEntityRegistry.DEEP_ONE_KNIGHT_SERVANT, 0x472C3B, 0xD4CCC3, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DEEP_ONE_MAGE_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("deep_one_mage_servant_spawn_egg",

                    () -> new ServantSpawnEggItem(AcEntityRegistry.DEEP_ONE_MAGE_SERVANT, 0x96DEF6, 0xD1FF00, egg()));

    public static final RegistryObject<ServantSpawnEggItem> LICOWITCH_SERVANT_SPAWN_EGG =
            AC_ITEMS.register("licowitch_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(AcEntityRegistry.LICOWITCH_SERVANT, 0x681182, 0xFF6CD7, egg()));

    public static final RegistryObject<Item> EXTINCTION_BREATH_FOCUS = AC_ITEMS.register("extinction_breath_focus",
            () -> new MagicFocus(new ExtinctionBreathSpell()));

    public static final RegistryObject<Item> EXTINCTION_METEOR_FOCUS = AC_ITEMS.register("extinction_meteor_focus",
            () -> new MagicFocus(new ExtinctionMeteorSpell()));

    public static final RegistryObject<Item> PRIMAL_PACK_FOCUS = AC_ITEMS.register("primal_pack_focus",
            () -> new MagicFocus(new PrimalPackSpell()));

    public static final RegistryObject<Item> TREMOR_SPIRIT_FOCUS = AC_ITEMS.register("tremor_spirit_focus",
            () -> new MagicFocus(new TremorSpiritSpell()));

    public static final RegistryObject<Item> GROTTO_SPIRIT_FOCUS = AC_ITEMS.register("grotto_spirit_focus",
            () -> new MagicFocus(new GrottoceratopsSpiritSpell()));

    public static final RegistryObject<Item> DEEP_ONE_FOCUS = AC_ITEMS.register("deep_one_focus",
            () -> new MagicFocus(new DeepOneSpell()));

    public static final RegistryObject<Item> DEEP_KNIGHT_FOCUS = AC_ITEMS.register("deep_knight_focus",
            () -> new MagicFocus(new DeepKnightSpell()));

    public static final RegistryObject<Item> DEEP_MAGE_FOCUS = AC_ITEMS.register("deep_mage_focus",
            () -> new MagicFocus(new DeepMageSpell()));

    public static final RegistryObject<Item> WATER_BOLT_FOCUS = AC_ITEMS.register("water_bolt_focus",
            () -> new MagicFocus(new WaterBoltSpell()));

    public static final RegistryObject<Item> DEEP_WAVE_FOCUS = AC_ITEMS.register("deep_wave_focus",
            () -> new MagicFocus(new DeepWaveSpell()));

    public static final RegistryObject<Item> WAVE_BASH_FOCUS = AC_ITEMS.register("wave_bash_focus",
            () -> new MagicFocus(new WaveBashSpell()));

    public static final RegistryObject<Item> ATOMIC_BOMB_FOCUS = AC_ITEMS.register("atomic_bomb_focus",
            () -> new MagicFocus(new AtomicBombSpell()));

    public static final RegistryObject<Item> ATOMIC_BREATH_FOCUS = AC_ITEMS.register("atomic_breath_focus",
            () -> new MagicFocus(new TremorzillaBreathSpell()));

    public static final RegistryObject<Item> XRAY_FOCUS = AC_ITEMS.register("xray_focus",
            () -> new MagicFocus(new XRaySpell()));

    public static final RegistryObject<Item> BRAINIAC_FOCUS = AC_ITEMS.register("brainiac_focus",
            () -> new MagicFocus(new BrainiacSpell()));

    public static final RegistryObject<Item> RAYCAT_AMULET =
            AC_ITEMS.register("raycat_amulet", () -> new RaycatAmuletItem());

    public static final RegistryObject<ExtinctionCatalyst> EXTINCTION_CATALYST =
            AC_ITEMS.register("extinction_catalyst", ExtinctionCatalyst::new);

    public static final RegistryObject<BlockItem> DARK_ALTAR_ABYSSMARINE =
            AC_ITEMS.register("dark_altar_abyssmarine",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_ABYSSMARINE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_GUANOSTONE =
            AC_ITEMS.register("dark_altar_guanostone",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_GUANOSTONE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_GINGERBREAD =
            AC_ITEMS.register("dark_altar_gingerbread",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_GINGERBREAD.get(),
                            new Item.Properties().food(ACFoods.GINGERBREAD)));

    public static final RegistryObject<BlockItem> DARK_ALTAR_RADROCK =
            AC_ITEMS.register("dark_altar_radrock",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_RADROCK.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_LIMESTONE =
            AC_ITEMS.register("dark_altar_limestone",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_LIMESTONE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_GALENA =
            AC_ITEMS.register("dark_altar_galena",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_GALENA.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_ABYSSMARINE =
            AC_ITEMS.register("pedestal_abyssmarine",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_ABYSSMARINE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_GUANOSTONE =
            AC_ITEMS.register("pedestal_guanostone",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_GUANOSTONE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_GINGERBREAD =
            AC_ITEMS.register("pedestal_gingerbread",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_GINGERBREAD.get(),
                            new Item.Properties().food(ACFoods.GINGERBREAD)));

    public static final RegistryObject<BlockItem> PEDESTAL_RADROCK =
            AC_ITEMS.register("pedestal_radrock",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_RADROCK.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_LIMESTONE =
            AC_ITEMS.register("pedestal_limestone",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_LIMESTONE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_GALENA =
            AC_ITEMS.register("pedestal_galena",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_GALENA.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_CINDER =
            AC_ITEMS.register("dark_altar_cinder",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_CINDER.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_COPROLITH =
            AC_ITEMS.register("dark_altar_coprolith",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_COPROLITH.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> DARK_ALTAR_FROSTED_GINGERBREAD =
            AC_ITEMS.register("dark_altar_frosted_gingerbread",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_FROSTED_GINGERBREAD.get(),
                            new Item.Properties().food(ACFoods.GINGERBREAD)));

    public static final RegistryObject<BlockItem> DARK_ALTAR_SMOOTH_BONE =
            AC_ITEMS.register("dark_altar_smooth_bone",
                    () -> new BlockItem(AcBlockRegistry.DARK_ALTAR_SMOOTH_BONE.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_CINDER =
            AC_ITEMS.register("pedestal_cinder",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_CINDER.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_COPROLITH =
            AC_ITEMS.register("pedestal_coprolith",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_COPROLITH.get(), new Item.Properties()));

    public static final RegistryObject<BlockItem> PEDESTAL_FROSTED_GINGERBREAD =
            AC_ITEMS.register("pedestal_frosted_gingerbread",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_FROSTED_GINGERBREAD.get(),
                            new Item.Properties().food(ACFoods.GINGERBREAD)));

    public static final RegistryObject<BlockItem> PEDESTAL_SMOOTH_BONE =
            AC_ITEMS.register("pedestal_smooth_bone",
                    () -> new BlockItem(AcBlockRegistry.PEDESTAL_SMOOTH_BONE.get(), new Item.Properties()));

    public static Item.Properties egg() {
        return new Item.Properties();
    }

    public static void register(IEventBus modEventBus) {
        AC_ITEMS.register(modEventBus);
    }
}
