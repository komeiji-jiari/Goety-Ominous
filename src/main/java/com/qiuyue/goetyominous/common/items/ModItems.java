package com.qiuyue.goetyominous.common.items;

import com.Polarice3.Goety.common.items.magic.MagicFocus;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import com.Polarice3.Goety.common.items.ServantSpawnEggItem;
import com.Polarice3.Goety.common.items.block.BlockItemBase;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.item.BoneCudgelRenderer;
import com.qiuyue.goetyominous.common.entities.ally.mobs.Warg;
import com.qiuyue.goetyominous.common.init.ModBlocks;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.init.ModSounds;
import com.qiuyue.goetyominous.common.items.armor.FrostHunterArmorItem;
import com.qiuyue.goetyominous.common.items.curios.*;
import com.qiuyue.goetyominous.common.research.ResearchList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
            GoetyOminous.MOD_ID);

    public static void init() {
        ModItems.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
    }

    public static final RegistryObject<Item> WIND_CHARGE = ITEMS.register("wind_charge",
            () -> new WindChargeItem(new Item.Properties()));

    public static final RegistryObject<Item> BREEZE_ROD = ITEMS.register("breeze_rod",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RESET_KEY = ITEMS.register("reset_key",
            () -> new ResetKeyItem(new Item.Properties(), "info.goetyominous.reset_key"));

    public static final RegistryObject<Item> OMINOUS_RESET_KEY = ITEMS.register("ominous_reset_key",
            () -> new ResetKeyItem(new Item.Properties(), "info.goetyominous.ominous_reset_key"));

    public static final RegistryObject<Item> TRIAL_KEY = ITEMS.register("trial_key",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> OMINOUS_TRIAL_KEY = ITEMS.register("ominous_trial_key",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CRYPT_KEY = ITEMS.register("crypt_key",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> OMINOUS_CRYPT_KEY = ITEMS.register("ominous_crypt_key",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GALE_KEY = ITEMS.register("gale_key",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> OMINOUS_GALE_KEY = ITEMS.register("ominous_gale_key",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FLOW_POTTERY_SHERD = ITEMS.register("flow_pottery_sherd",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GUSTER_POTTERY_SHERD = ITEMS.register("guster_pottery_sherd",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SCRAPE_POTTERY_SHERD = ITEMS.register("scrape_pottery_sherd",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> OMINOUS_ICON = ITEMS.register("ominous_icon",
            () -> new OminousIconItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> SHATTERED_MANUSCRIPT = ITEMS.register(
            "shattered_manuscript",
            () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> COLD_HEART = ITEMS.register("cold_heart",
            () -> new ColdHeartItem());

    public static final RegistryObject<Item> CRIMSON_SALAD = ITEMS.register("crimson_salad",
            () -> new CrimsonSaladItem(new Item.Properties().stacksTo(1)
                    .food((new FoodProperties.Builder()).nutrition(6).saturationMod(0.6F).build())));

    public static final RegistryObject<Item> URBHADHACH_LEATHER = ITEMS.register("urbhadhach_leather",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ACID_FUNGUS = ITEMS.register("acid_fungus",
            () -> new AcidFungusItem());

    public static final RegistryObject<Item> BURNING_POTION = ITEMS.register("burning_potion",
            () -> new BurningPotionItem());

    public static final RegistryObject<Item> WITCH_BOMB = ITEMS.register("witch_bomb",
            () -> new WitchBombItem());

    public static final RegistryObject<CursedMetalWolfArmorItem> CURSED_METAL_WOLF_ARMOR = ITEMS.register(
            "cursed_wolf_armor",
            () -> new CursedMetalWolfArmorItem(new Item.Properties()));

    public static final RegistryObject<DarkWolfArmorItem> DARK_WOLF_ARMOR = ITEMS.register(
            "dark_wolf_armor",
            () -> new DarkWolfArmorItem(new Item.Properties()));

    public static final RegistryObject<CursedWargArmorItem> CURSED_WARG_ARMOR = ITEMS.register(
            "warg_cursed_armor", () -> new CursedWargArmorItem(new Item.Properties()));

    public static final RegistryObject<DarkWargArmorItem> DARK_WARG_ARMOR = ITEMS.register(
            "warg_dark_armor", () -> new DarkWargArmorItem(new Item.Properties()));

    public static final RegistryObject<CursedBlackBeastArmorItem> CURSED_BLACK_BEAST_ARMOR = ITEMS.register(
            "black_beast_cursed_armor", () -> new CursedBlackBeastArmorItem(new Item.Properties()));

    public static final RegistryObject<DarkBlackBeastArmorItem> DARK_BLACK_BEAST_ARMOR = ITEMS.register(
            "black_beast_dark_armor", () -> new DarkBlackBeastArmorItem(new Item.Properties()));

    public static final RegistryObject<BoarArmorItem> IRON_BOAR_ARMOR = ITEMS.register(
            "iron_boar_armor", () -> new BoarArmorItem(7, "iron", 0.0D, 0.0D, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<BoarArmorItem> GOLD_BOAR_ARMOR = ITEMS.register(
            "gold_boar_armor", () -> new BoarArmorItem(11, "golden", 0.0D, 0.0D, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<BoarArmorItem> DIAMOND_BOAR_ARMOR = ITEMS.register(
            "diamond_boar_armor", () -> new BoarArmorItem(15, "diamond", 2.0D, 0.0D, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<BoarArmorItem> NETHERITE_BOAR_ARMOR = ITEMS.register(
            "netherite_boar_armor", () -> new BoarArmorItem(20, "netherite", 3.0D, 0.1D, new Item.Properties().stacksTo(1).fireResistant()));

    public static final RegistryObject<FrostHunterArmorItem> FROST_HUNTER_HELMET = ITEMS.register(
            "frost_hunter_helmet", () -> new FrostHunterArmorItem(ArmorItem.Type.HELMET));

    public static final RegistryObject<FrostHunterArmorItem> FROST_HUNTER_CHESTPLATE = ITEMS.register(
            "frost_hunter_chestplate", () -> new FrostHunterArmorItem(ArmorItem.Type.CHESTPLATE));

    public static final RegistryObject<FrostHunterArmorItem> FROST_HUNTER_LEGGINGS = ITEMS.register(
            "frost_hunter_leggings", () -> new FrostHunterArmorItem(ArmorItem.Type.LEGGINGS));

    public static final RegistryObject<FrostHunterArmorItem> FROST_HUNTER_BOOTS = ITEMS.register(
            "frost_hunter_boots", () -> new FrostHunterArmorItem(ArmorItem.Type.BOOTS));

    public static final RegistryObject<Item> MACE = ITEMS.register("mace",
            () -> new MaceItem(new Item.Properties().durability(500).rarity(Rarity.EPIC)));

    public static final RegistryObject<Item> LORDSWORNS_SWORD = ITEMS.register("lordsworns_sword",
            LordswornsSwordItem::new);

    public static final RegistryObject<PitchforkItem> PITCHFORK = ITEMS.register("pitchfork",
            () -> new PitchforkItem());

    public static final RegistryObject<Item> BONE_CUDGEL = ITEMS.register("bone_cudgel",
            () -> new BoneCudgelItem() {
                @OnlyIn(Dist.CLIENT)
                @Override
                public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
                    consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
                        @Override
                        public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                            Minecraft mc = Minecraft.getInstance();
                            return new BoneCudgelRenderer(mc.getBlockEntityRenderDispatcher(), mc.getEntityModels());
                        }
                    });
                }
            });

    public static final RegistryObject<Item> FIREBRAND = ITEMS.register("firebrand",
            () -> new FirebrandItem());

    public static final RegistryObject<WitchBowItem> WITCH_BOW = ITEMS.register("witch_bow",
            () -> new WitchBowItem());

    public static final RegistryObject<WindBowItem> WINDBOW = ITEMS.register("windbow",
            () -> new WindBowItem());

    public static final RegistryObject<Item> COG_CROSSBOW = ITEMS.register("cog_crossbow",
            () -> new CogCrossbowItem());

    public static final RegistryObject<Item> PIGLIN_PRIDE = ITEMS.register("piglin_pride",
            () -> new PiglinPrideItem());

    public static final RegistryObject<Item> SHAMAN_TOTEM = ITEMS.register("shaman_totem",
            () -> new ShamanTotemItem());

    public static final RegistryObject<Item> BROKEN_SHAMAN_TOTEM = ITEMS.register("broken_shaman_totem",
            () -> new BrokenShamanTotemItem());

    public static final RegistryObject<Item> BASTION_SCROLL = ITEMS.register("bastion_scroll",
            () -> new ScrollItem(ResearchList.BASTION));

    public static final RegistryObject<Item> SUNKEN_SOUL_JAR = ITEMS.register("sunken_soul_jar",
            () -> new SunkenSoulJar());

    public static final RegistryObject<Item> STORM_SOUL_JAR = ITEMS.register("storm_soul_jar",
            () -> new StormSoulJar());

    public static final RegistryObject<Item> ANCIENT_HORN = ITEMS.register("ancient_horn",
            () -> new AncientHornItem());

    public static final RegistryObject<Item> THUNDER_HORN = ITEMS.register("thunder_horn",
            () -> new ThunderHorn());

    public static final RegistryObject<Item> BROKEN_STORM_CROWN = ITEMS.register("broken_storm_crown",
            () -> new BrokenStormCrown());

    public static final RegistryObject<Item> IRON_HIDE_AMULET = ITEMS.register("iron_hide_amulet",
            () -> new IronHideAmulet());

    public static final RegistryObject<Item> RING_OF_ORIGIN = ITEMS.register("ring_of_origin",
            () -> new RingOfOriginItem());

    public static final RegistryObject<Item> DARK_ANKH = ITEMS.register("dark_ankh",
            () -> new DarkAnkh());

    public static final RegistryObject<Item> NETHER_ETERNAL_CAULDRON = ITEMS.register("nether_eternal_cauldron",
            NetherEternalCauldronItem::new);

    public static final RegistryObject<Item> SCREAMING_SKULL_JAR = ITEMS.register("screaming_skull_jar",
            () -> new ScreamingSkullJar());

    public static final RegistryObject<Item> FUNGUS_PACK = ITEMS.register("fungus_pack",
            () -> new FungusPackItem());

    public static final RegistryObject<Item> RAGGED_FUNGUS_PACK = ITEMS.register("ragged_fungus_pack",
            () -> new RaggedFungusPackItem());

    public static final RegistryObject<Item> NETHER_WART_POTION = ITEMS.register("nether_wart_potion",
            () -> new NetherWartPotion());

    public static final RegistryObject<Item> OMINOUS_BOTTLE = ITEMS.register("ominous_bottle",
            () -> new OminousBottleItem(new Item.Properties()));

    public static final RegistryObject<Item> BOLT_ARMOR_TRIM_SMITHING_TEMPLATE = ITEMS.register("bolt_armor_trim_smithing_template",
            () -> SmithingTemplateItem.createArmorTrimTemplate(new ResourceLocation("bolt")));

    public static final RegistryObject<Item> FLOW_ARMOR_TRIM_SMITHING_TEMPLATE = ITEMS.register("flow_armor_trim_smithing_template",
            () -> SmithingTemplateItem.createArmorTrimTemplate(new ResourceLocation("flow")));

    public static final RegistryObject<Item> FLOW_BANNER_PATTERN = ITEMS.register("flow_banner_pattern",
            () -> new BannerPatternItem(TagKey.create(Registries.BANNER_PATTERN,
                    new ResourceLocation(GoetyOminous.MOD_ID, "pattern_item/flow")), new Item.Properties()));

    public static final RegistryObject<Item> GUSTER_BANNER_PATTERN = ITEMS.register("guster_banner_pattern",
            () -> new BannerPatternItem(TagKey.create(Registries.BANNER_PATTERN,
                    new ResourceLocation(GoetyOminous.MOD_ID, "pattern_item/guster")), new Item.Properties()));

    public static final RegistryObject<Item> MUSIC_DISC_CREATOR = ITEMS.register("music_disc_creator",
            () -> new RecordItem(12, ModSounds.MUSIC_DISC_CREATOR.get(),
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 3520));

    public static final RegistryObject<Item> MUSIC_DISC_CREATOR_MUSIC_BOX = ITEMS.register("music_disc_creator_music_box",
            () -> new RecordItem(11, ModSounds.MUSIC_DISC_CREATOR_MUSIC_BOX.get(),
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 1460));

    public static final RegistryObject<Item> MUSIC_DISC_PRECIPICE = ITEMS.register("music_disc_precipice",
            () -> new RecordItem(13, ModSounds.MUSIC_DISC_PRECIPICE.get(),
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 5980));

    public static final RegistryObject<Item> MUSIC_DISC_SPORE = ITEMS.register("music_disc_spore",
            () -> new RecordItem(14, ModSounds.MUSIC_DISC_SPORE.get(),
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 4921));

    public static final RegistryObject<Item> MUSIC_DISC_GUZZLER = ITEMS.register("music_disc_guzzler",
            () -> new RecordItem(15, ModSounds.MUSIC_DISC_GUZZLER.get(),
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE), 2386));

    public static final RegistryObject<MagicFocus> ABYSS_BREATH_FOCUS = ITEMS.register("abyss_breath_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.AbyssBreathSpell()));

    public static final RegistryObject<MagicFocus> KILLER_FOCUS = ITEMS.register("killer_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.KillerSpell()));

    public static final RegistryObject<MagicFocus> CREEPING_FOCUS = ITEMS.register("creeping_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.CreeperSpell()));

    public static final RegistryObject<Item> BREEZE_FOCUS = ITEMS.register("breeze_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.BreezeSpell()));

    public static final RegistryObject<Item> HAUNT_FOCUS = ITEMS.register("haunt_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.HauntSpell()));

    public static final RegistryObject<Item> SOULSTAR_FOCUS = ITEMS.register("soulstar_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.SoulStarSpell()));

    public static final RegistryObject<MagicFocus> SOUL_BOMB_FOCUS = ITEMS.register("soul_bomb_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.SoulBombSpell()));

    public static final RegistryObject<MagicFocus> SHARP_SOUL_BOLT_FOCUS = ITEMS.register("sharp_soul_bolt_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.SharpSoulBoltSpell()));

    public static final RegistryObject<Item> DREDEN_FOCUS = ITEMS.register("rigid_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.DredenSpell()));

    public static final RegistryObject<Item> BROOD_FOCUS = ITEMS.register("brood_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.BroodSpell()));

    public static final RegistryObject<Item> SPIDER_FOCUS = ITEMS.register("spider_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.SpiderSpell()));

    public static final RegistryObject<Item> REDSTONE_FOCUS = ITEMS.register("redstone_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.RedstoneSpell()));

    public static final RegistryObject<Item> URBHADHACH_FOCUS = ITEMS.register("urbhadhach_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.UrbhadhachSpell()));

    public static final RegistryObject<Item> SCORCH_FOCUS = ITEMS.register("scorch_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.ScorchSpell()));

    public static final RegistryObject<Item> BRAINEATER_FOCUS = ITEMS.register("braineater_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.BrainEaterSpell()));

    public static final RegistryObject<Item> POISONBALL_FOCUS = ITEMS.register("poison_ball_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.PoisonBallSpell()));

    public static final RegistryObject<Item> ACID_POOL_FOCUS = ITEMS.register("acid_pool_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new com.qiuyue.goetyominous.common.magic.spells.AcidPoolSpell()));

    public static final RegistryObject<Item> WOLF_TOTEM = ITEMS.register("wolf_totem",
            () -> new BlockItemBase(ModBlocks.WOLF_TOTEM.get()));

    public static final RegistryObject<Item> CREEP_CAGE = ITEMS.register("creep_cage",
            () -> new BlockItemBase(ModBlocks.CREEP_CAGE.get()));

    public static final RegistryObject<Item> CULT_STATUE = ITEMS.register("cult_statue",
            () -> new CultStatueBlockItem());

    public static final RegistryObject<Item> GOLDEN_PIGLIN_STATUE = ITEMS.register("golden_piglin_statue",
            () -> new CultStatueBlockItem(ModBlocks.GOLDEN_PIGLIN_STATUE.get()));

    public static final RegistryObject<Item> GOLDEN_CHEST = ITEMS.register("golden_chest",
            () -> new GoldenChestBlockItem(ModBlocks.GOLDEN_CHEST.get()));

    public static final RegistryObject<Item> TRAPPED_GOLDEN_CHEST = ITEMS.register("trapped_golden_chest",
            () -> new GoldenChestBlockItem(ModBlocks.TRAPPED_GOLDEN_CHEST.get()));

    public static final RegistryObject<Item> WHIRLING_CAGE = ITEMS.register("whirling_cage",
            () -> new BlockItemBase(ModBlocks.WHIRLING_CAGE.get()));

    public static final RegistryObject<Item> HURRICANE_CORE = ITEMS.register("hurricane_core",
            () -> new HurricaneCoreItem(ModBlocks.HURRICANE_CORE.get()));

    public static final RegistryObject<Item> HEAVY_CORE = ITEMS.register("heavy_core",
            () -> new BlockItemBase(ModBlocks.HEAVY_CORE.get()));

    public static final RegistryObject<Item> CURSED_METAL_GRATE = ITEMS.register("cursed_metal_grate",
            () -> new BlockItemBase(ModBlocks.CURSED_METAL_GRATE.get()));

    public static final RegistryObject<Item> POLAR_CRYSTAL = ITEMS.register("polar_crystal",
            () -> new BlockItemBase(ModBlocks.POLAR_CRYSTAL.get()));


    public static final RegistryObject<ForgeSpawnEggItem> BREEZE_SPAWN_EGG = ITEMS.register(
            "breeze_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BREEZE, 0xAB9CCB, 0x576C9D, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BREEZE_SERVANT_SPAWN_EGG = ITEMS.register(
            "breeze_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BREEZE_SERVANT, 0xDFDAE8, 0x8F90AF, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> HURRICANE_SPAWN_EGG = ITEMS.register(
            "hurricane_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.HURRICANE, 0x5E6FA8, 0xE8ECFF, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_HURRICANE_SPAWN_EGG = ITEMS.register(
            "ominous_hurricane_spawn_egg",
            () -> new OminousHurricaneSpawnEggItem(ModEntityTypes.HURRICANE, 0x5E6FA8, 0xE8ECFF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> HURRICANE_SERVANT_SPAWN_EGG = ITEMS.register(
            "hurricane_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.HURRICANE_SERVANT, 0xB9C4E8, 0x5E6FA8, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_SKULL_LORD_SPAWN_EGG = ITEMS.register(
            "ominous_skull_lord_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_SKULL_LORD, 0xD3D3D3, 0x74F1F5, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_BROOD_MOTHER_SPAWN_EGG = ITEMS.register(
            "ominous_brood_mother_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_BROOD_MOTHER, 0x4A3020, 0x8FA0F0, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BROOD_MOTHER_BONE_SPAWN_EGG = ITEMS.register(
            "brood_mother_bone_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BROOD_MOTHER_BONE, 0x301020, 0xE0F0F0, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BROOD_MOTHER_BONE_SERVANT_SPAWN_EGG = ITEMS.register(
            "brood_mother_bone_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BROOD_MOTHER_BONE_SERVANT, 0xE0F0F0, 0x301020, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_BROOD_MOTHER_BONE_SPAWN_EGG = ITEMS.register(
            "ominous_brood_mother_bone_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_BROOD_MOTHER_BONE, 0x301020, 0xE0F0F0, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BROOD_MOTHER_WEB_SPAWN_EGG = ITEMS.register(
            "brood_mother_web_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BROOD_MOTHER_WEB, 0xE9E6E9, 0x3B4A34, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BROOD_MOTHER_WEB_SERVANT_SPAWN_EGG = ITEMS.register(
            "brood_mother_web_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BROOD_MOTHER_WEB_SERVANT, 0x3B4A34, 0xE9E6E9, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_BROOD_MOTHER_WEB_SPAWN_EGG = ITEMS.register(
            "ominous_brood_mother_web_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_BROOD_MOTHER_WEB, 0xE9E6E9, 0x3B4A34, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BROOD_MOTHER_CAVE_SPAWN_EGG = ITEMS.register(
            "brood_mother_cave_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BROOD_MOTHER_CAVE, 0x1E4B4A, 0xB02E26, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BROOD_MOTHER_CAVE_SERVANT_SPAWN_EGG = ITEMS.register(
            "brood_mother_cave_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BROOD_MOTHER_CAVE_SERVANT, 0x1E4B4A, 0xB02E26, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_BROOD_MOTHER_CAVE_SPAWN_EGG = ITEMS.register(
            "ominous_brood_mother_cave_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_BROOD_MOTHER_CAVE, 0x1E4B4A, 0xB02E26, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BROOD_MOTHER_ICY_SPAWN_EGG = ITEMS.register(
            "brood_mother_icy_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BROOD_MOTHER_ICY, 0xAEC6CC, 0x13A5FF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BROOD_MOTHER_ICY_SERVANT_SPAWN_EGG = ITEMS.register(
            "brood_mother_icy_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BROOD_MOTHER_ICY_SERVANT, 0x13A5FF, 0xAEC6CC, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_BROOD_MOTHER_ICY_SPAWN_EGG = ITEMS.register(
            "ominous_brood_mother_icy_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_BROOD_MOTHER_ICY, 0xAEC6CC, 0x13A5FF, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BROOD_MOTHER_FIRE_SPAWN_EGG = ITEMS.register(
            "brood_mother_fire_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BROOD_MOTHER_FIRE, 0x3A0A0A, 0xFF6A1A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BROOD_MOTHER_FIRE_SERVANT_SPAWN_EGG = ITEMS.register(
            "brood_mother_fire_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BROOD_MOTHER_FIRE_SERVANT, 0xFF6A1A, 0x3A0A0A, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> OMINOUS_BROOD_MOTHER_FIRE_SPAWN_EGG = ITEMS.register(
            "ominous_brood_mother_fire_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.OMINOUS_BROOD_MOTHER_FIRE, 0x3A0A0A, 0xFF6A1A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> MIRED_SERVANT_SPAWN_EGG = ITEMS.register(
            "mired_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.MIRED_SERVANT, 0x3D2E21, 0xEEC5AD, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> MIRED_SPAWN_EGG = ITEMS.register(
            "mired_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.MIRED, 0x2D2013, 0xEEC5AD, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BOGGED_SERVANT_SPAWN_EGG = ITEMS.register(
            "bogged_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BOGGED_SERVANT, 0x1D3B06, 0x8FB85A, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BOGGED_SPAWN_EGG = ITEMS.register(
            "bogged_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BOGGED, 0x8FB85A, 0x1D3B06, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CONQUILLAGER_SERVANT_SPAWN_EGG = ITEMS.register(
            "conquillager_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.CONQUILLAGER_SERVANT, 0x161616, 0x8B0000, egg()));

    public static final RegistryObject<ServantSpawnEggItem> INQUILLAGER_SERVANT_SPAWN_EGG = ITEMS.register(
            "inquillager_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.INQUILLAGER_SERVANT, 0x660028, 0xF3CE3F, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZOMBIE_INQUILLAGER_SERVANT_SPAWN_EGG = ITEMS.register(
            "zombie_inquillager_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZINQUILLAGER_SERVANT, 0x6C7E4F, 0x660028, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SKELETON_CONQUILLAGER_SERVANT_SPAWN_EGG = ITEMS.register(
            "skeleton_conquillager_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.SKELETON_CONQUILLAGER_SERVANT, 0xC6C6C6, 0x8B0000, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PYROLOGER_SERVANT_SPAWN_EGG = ITEMS.register(
            "pyrologer_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PYROLOGER_SERVANT, 0x2B1B12, 0xFF6A1E, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> PYROLOGER_SPAWN_EGG = ITEMS.register(
            "pyrologer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.PYROLOGER, 0xFF6A1E, 0x2B1B12, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BOUND_PYROLOGER_SPAWN_EGG = ITEMS.register(
            "bound_pyrologer_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BOUND_PYROLOGER, 0x1B1B20, 0xB03A16, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> CRIMSON_GUARD_SPAWN_EGG = ITEMS.register(
            "crimson_guard_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.CRIMSON_GUARD, 0x2B2B2B, 0xA11E1E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CRIMSON_GUARD_SERVANT_SPAWN_EGG = ITEMS.register(
            "crimson_guard_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.CRIMSON_GUARD_SERVANT, 0xA11E1E, 0x2B2B2B, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZCRIMSON_GUARD_SERVANT_SPAWN_EGG = ITEMS.register(
            "zombie_crimson_guard_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZCRIMSON_GUARD_SERVANT, 0x3D5A3A, 0xA11E1E, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> IMPERIAL_CHASSEUR_SPAWN_EGG = ITEMS.register(
            "imperial_chasseur_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.IMPERIAL_CHASSEUR, 0x4B2E83, 0xD4AF37, egg()));

    public static final RegistryObject<ServantSpawnEggItem> IMPERIAL_CHASSEUR_SERVANT_SPAWN_EGG = ITEMS.register(
            "imperial_chasseur_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.IMPERIAL_CHASSEUR_SERVANT, 0x4B2E83, 0xD5D5D5, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ROGUE_CHASSEUR_SERVANT_SPAWN_EGG = ITEMS.register(
            "rogue_chasseur_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ROGUE_CHASSEUR_SERVANT, 0xD5D5D5, 0x4B2E83, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SUNKEN_NECROMANCER_SERVANT_SPAWN_EGG = ITEMS.register(
            "sunken_necromancer_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.SUNKEN_NECROMANCER_SERVANT, 0x1B4F72, 0xF9BE26, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> SUNKEN_NECROMANCER_SPAWN_EGG = ITEMS.register(
            "sunken_necromancer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.SUNKEN_NECROMANCER, 0x2B3E56, 0x049FD0, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> STORM_NECROMANCER_SPAWN_EGG = ITEMS.register(
            "storm_necromancer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.STORM_NECROMANCER, 0x40250D, 0xF9BD23, egg()));

    public static final RegistryObject<ServantSpawnEggItem> STORM_NECROMANCER_SERVANT_SPAWN_EGG = ITEMS.register(
            "storm_necromancer_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.STORM_NECROMANCER_SERVANT, 0x5B3E1C, 0xF9BD23, egg()));

    public static final RegistryObject<ServantSpawnEggItem> HERESIARCH_SERVANT_SPAWN_EGG = ITEMS.register(
            "heresiarch_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.HERESIARCH_SERVANT, 0x0E0E10, 0xC0BC9F, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> DISCIPLE_SPAWN_EGG = ITEMS.register(
            "disciple_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.DISCIPLE, 0x120E0E, 0xE6B800, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DISCIPLE_SERVANT_SPAWN_EGG = ITEMS.register(
            "disciple_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.DISCIPLE_SERVANT, 0x8B0000, 0xE6B800, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PIGLIN_SERVANT_SPAWN_EGG = ITEMS.register(
            "piglin_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PIGLIN_SERVANT, 0xF2BA86, 0xF0D7A7, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PIGLIN_BRUTE_SERVANT_SPAWN_EGG = ITEMS.register(
            "piglin_brute_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PIGLIN_BRUTE_SERVANT, 0xF2BA86, 0x492F24, egg()));

    public static final RegistryObject<ServantSpawnEggItem> STRONG_PIGLIN_BRUTE_SERVANT_SPAWN_EGG = ITEMS.register(
            "piglin_brute_servant_strong_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.STRONG_PIGLIN_BRUTE_SERVANT, 0xF2BA86, 0x0077BE, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ELITE_PIGLIN_BRUTE_SERVANT_SPAWN_EGG = ITEMS.register(
            "piglin_brute_servant_elite_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ELITE_PIGLIN_BRUTE_SERVANT, 0xF2BA86, 0xC0392B, egg()));

    public static final RegistryObject<ServantSpawnEggItem> STRONG_ZPIGLIN_BRUTE_SERVANT_SPAWN_EGG = ITEMS.register(
            "strong_zpiglin_brute_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.STRONG_ZPIGLIN_BRUTE_SERVANT, 0xE6918B, 0x003049, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ELITE_ZPIGLIN_BRUTE_SERVANT_SPAWN_EGG = ITEMS.register(
            "elite_zpiglin_brute_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ELITE_ZPIGLIN_BRUTE_SERVANT, 0xE6918B, 0x490300, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PIGLIN_HUNTER_SERVANT_SPAWN_EGG = ITEMS.register(
            "piglin_hunter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PIGLIN_HUNTER_SERVANT, 0xF2BA86, 0xA9743F, egg()));

    public static final RegistryObject<ServantSpawnEggItem> STRONG_PIGLIN_HUNTER_SERVANT_SPAWN_EGG = ITEMS.register(
            "strong_piglin_hunter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.STRONG_PIGLIN_HUNTER_SERVANT, 0xF2BA86, 0x0077BE, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ELITE_PIGLIN_HUNTER_SERVANT_SPAWN_EGG = ITEMS.register(
            "elite_piglin_hunter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ELITE_PIGLIN_HUNTER_SERVANT, 0xF2BA86, 0xC0392B, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZPIGLIN_HUNTER_SERVANT_SPAWN_EGG = ITEMS.register(
            "zpiglin_hunter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZPIGLIN_HUNTER_SERVANT, 0xE6918B, 0x594036, egg()));

    public static final RegistryObject<ServantSpawnEggItem> STRONG_ZPIGLIN_HUNTER_SERVANT_SPAWN_EGG = ITEMS.register(
            "strong_zpiglin_hunter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.STRONG_ZPIGLIN_HUNTER_SERVANT, 0xE6918B, 0x003049, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ELITE_ZPIGLIN_HUNTER_SERVANT_SPAWN_EGG = ITEMS.register(
            "elite_zpiglin_hunter_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ELITE_ZPIGLIN_HUNTER_SERVANT, 0xE6918B, 0x490300, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> FUNGUS_THROWER_SPAWN_EGG = ITEMS.register(
            "fungus_thrower_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.FUNGUS_THROWER, 0xF2BA86, 0x8B1A1A, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> ZFUNGUS_THROWER_SPAWN_EGG = ITEMS.register(
            "zfungus_thrower_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.ZFUNGUS_THROWER, 0xE6918B, 0x8B1A1A, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> PIGLIN_SHAMAN_SPAWN_EGG = ITEMS.register(
            "piglin_shaman_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.PIGLIN_SHAMAN, 0x29343D, 0xF5DA2A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ALLY_SHAMAN_SPAWN_EGG = ITEMS.register(
            "ally_shaman_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ALLY_SHAMAN, 0x3A1A00, 0xF4DA29, egg()));

    public static final RegistryObject<ServantSpawnEggItem> FUNGUS_THROWER_SERVANT_SPAWN_EGG = ITEMS.register(
            "fungus_thrower_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.FUNGUS_THROWER_SERVANT, 0xF2BA86, 0xA800BF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZFUNGUS_THROWER_SERVANT_SPAWN_EGG = ITEMS.register(
            "zfungus_thrower_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZFUNGUS_THROWER_SERVANT, 0xE6918B, 0xA800BF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ELITE_FUNGUS_THROWER_SPAWN_EGG = ITEMS.register(
            "elite_fungus_thrower_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ELITE_FUNGUS_THROWER, 0xF2BA86, 0x6A0DAD, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZELITE_FUNGUS_THROWER_SPAWN_EGG = ITEMS.register(
            "zelite_fungus_thrower_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZELITE_FUNGUS_THROWER, 0xE6918B, 0x6A0DAD, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PIGLIN_DRUMMER_SPAWN_EGG = ITEMS.register(
            "piglin_drummer_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PIGLIN_DRUMMER, 0xE8B48C, 0x8B2A1E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PIGLIN_FORGER_SPAWN_EGG = ITEMS.register(
            "piglin_forger_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PIGLIN_FORGER_SERVANT, 0xD9A066, 0x5C4033, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZPIGLIN_FORGER_SPAWN_EGG = ITEMS.register(
            "zpiglin_forger_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZPIGLIN_FORGER, 0x6E8B3D, 0x5C4033, egg()));

    public static final RegistryObject<ServantSpawnEggItem> PIGLIN_ENCHANTER_SPAWN_EGG = ITEMS.register(
            "piglin_enchanter_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.PIGLIN_ENCHANTER, 0xD9A066, 0x7A3E9A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZPIGLIN_ENCHANTER_SPAWN_EGG = ITEMS.register(
            "zpiglin_enchanter_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZPIGLIN_ENCHANTER, 0x6E8B3D, 0x7A3E9A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZPIGLIN_DRUMMER_SPAWN_EGG = ITEMS.register(
            "zpiglin_drummer_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZPIGLIN_DRUMMER, 0xE6918B, 0x8B2A1E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BASTION_GUARD_SERVANT_SPAWN_EGG = ITEMS.register(
            "bastion_guard_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.BASTION_GUARD_SERVANT, 0x2B2B2B, 0xE9AF15, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZBASTION_GUARD_SERVANT_SPAWN_EGG = ITEMS.register(
            "zbastion_guard_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZBASTION_GUARD_SERVANT, 0x2B2B2B, 0x4E6B4E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GUZZLER_SPAWN_EGG = ITEMS.register(
            "guzzler_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.GUZZLER, 0xD9A066, 0x4A2F1B, egg()));

    public static final RegistryObject<ServantSpawnEggItem> ZGUZZLER_SPAWN_EGG = ITEMS.register(
            "zguzzler_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.ZGUZZLER, 0xE6918B, 0x4E6B4E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> WARBOAR_SPAWN_EGG = ITEMS.register(
            "warboar_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.WARBOAR, 0xD5957A, 0x7A2621, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> ZWARBOAR_SPAWN_EGG = ITEMS.register(
            "zwarboar_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.ZWARBOAR, 0xE99089, 0x546224, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> GUZZLER_BOSS_SPAWN_EGG = ITEMS.register(
            "guzzler_boss_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.GUZZLER_BOSS, 0xD9A066, 0x8B1A1A, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> ZGUZZLER_BOSS_SPAWN_EGG = ITEMS.register(
            "zguzzler_boss_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.ZGUZZLER_BOSS, 0xE6918B, 0x8B1A1A, egg()));

    public static final RegistryObject<net.minecraftforge.common.ForgeSpawnEggItem> PIGLIN_MERCHANT_SPAWN_EGG = ITEMS.register(
            "piglin_merchant_spawn_egg",
            () -> new net.minecraftforge.common.ForgeSpawnEggItem(ModEntityTypes.PIGLIN_MERCHANT,
                    0xF2BA86, 0x6B4E2E, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> DREDEN_SPAWN_EGG = ITEMS.register(
            "dreden_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.DREDEN, 0x0A0A12, 0x00BFFF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DREDEN_SERVANT_SPAWN_EGG = ITEMS.register(
            "dreden_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.DREDEN_SERVANT, 0x0F0F12, 0x3A86FF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> LEAPKELP_SPAWN_EGG = ITEMS.register(
            "leapkelp_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.LEAPKELP, 0x2E5B34, 0x6FBF73, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> FANATIC_SPAWN_EGG = ITEMS.register(
            "fanatic_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.FANATIC, 0xAB9F8D, 0x80725E, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> ZEALOT_SPAWN_EGG = ITEMS.register(
            "zealot_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.ZEALOT, 0x111111, 0xAB9F8D, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> BELDAM_SPAWN_EGG = ITEMS.register(
            "beldam_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.BELDAM, 0x191919, 0x8B0000, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> THUG_SPAWN_EGG = ITEMS.register(
            "thug_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.THUG, 0x0E0E0E, 0xA39483, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> CHANNELLER_SPAWN_EGG = ITEMS.register(
            "channeller_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.CHANNELLER, 0x9F1818, 0xF2E157, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CRIMSON_SPIDER_SERVANT_SPAWN_EGG = ITEMS.register(
            "crimson_spider_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.CRIMSON_SPIDER_SERVANT, 0xCC0000, 0xFFAA00, egg()));

    public static final RegistryObject<ServantSpawnEggItem> RETURNED_SPAWN_EGG = ITEMS.register(
            "returned_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.RETURNED, 0x191919, 0x8b0000, egg()));

    public static final RegistryObject<ServantSpawnEggItem> AGONY_SPAWN_EGG = ITEMS.register(
            "agony_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.AGONY, 0x2b0f0f, 0x8b0000, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SCORCH_SPAWN_EGG = ITEMS.register(
            "scorch_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.SCORCH, 0xC90437, 0x8C00A8, egg()));

    public static final RegistryObject<ForgeSpawnEggItem> URBHADHACH_SPAWN_EGG = ITEMS.register(
            "urbhadhach_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.URBHADHACH, 0x484848, 0x1c302f, egg()));

    public static final RegistryObject<ServantSpawnEggItem> URBHADHACH_SERVANT_SPAWN_EGG = ITEMS.register(
            "urbhadhach_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.URBHADHACH_SERVANT, 0x484848, 0x88CCFF, egg()));

    public static final RegistryObject<ServantSpawnEggItem> SWAMP_WOLF_SPAWN_EGG = ITEMS.register(
            "swamp_wolf_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.SWAMP_WOLF, 0x6C8031, 0x1B1A0E, egg()));

    public static final RegistryObject<WargSpawnEggItem> WARG_SPAWN_EGG = ITEMS.register(
            "warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0x17141B, 0x6B6572, egg(), Warg.Variant.BLACK, false));

    public static final RegistryObject<WargSpawnEggItem> SWAMP_WARG_SPAWN_EGG = ITEMS.register(
            "swamp_warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0x3A4A2A, 0x7A8C4F, egg(), Warg.Variant.SWAMP, false));

    public static final RegistryObject<WargSpawnEggItem> WINTER_WARG_SPAWN_EGG = ITEMS.register(
            "winter_warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0xDCE7ED, 0xFFFFFF, egg(), Warg.Variant.COLD, false));

    public static final RegistryObject<WargSpawnEggItem> STORM_WARG_SPAWN_EGG = ITEMS.register(
            "storm_warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0x6E422F, 0xB36A43, egg(), Warg.Variant.MODERATE, false));

    public static final RegistryObject<WargSpawnEggItem> SKELETAL_WARG_SPAWN_EGG = ITEMS.register(
            "skeletal_warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0xE8E8E8, 0x4A4A50, egg(), Warg.Variant.SKELETAL, false));

    public static final RegistryObject<WargSpawnEggItem> GRAY_WARG_SPAWN_EGG = ITEMS.register(
            "gray_warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0x7E8084, 0xC8C8C8, egg(), Warg.Variant.GRAY, false));

    public static final RegistryObject<WargSpawnEggItem> HOSTILE_WARG_SPAWN_EGG = ITEMS.register(
            "hostile_warg_spawn_egg",
            () -> new WargSpawnEggItem(ModEntityTypes.WARG, 0x132025, 0x495065, egg(), Warg.Variant.BLACK, true));

    public static final RegistryObject<ServantSpawnEggItem> CERBERUS_SPAWN_EGG = ITEMS.register(
            "cerberus_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.CERBERUS, 0x2B1210, 0xC1440E, egg()));

    public static final RegistryObject<ServantSpawnEggItem> DARK_LLAMA_SERVANT_SPAWN_EGG = ITEMS.register(
            "dark_llama_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.DARK_LLAMA_SERVANT, 0x1E1B24, 0x7A5FA0, egg()));

    public static final RegistryObject<ServantSpawnEggItem> KILLER_BUNNY_SERVANT_SPAWN_EGG = ITEMS.register(
            "killer_bunny_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.KILLER_BUNNY_SERVANT, 0xFFFFFF, 0xFF0000, egg()));

    public static final RegistryObject<ServantSpawnEggItem> CREEPER_SERVANT_SPAWN_EGG = ITEMS.register(
            "creeper_servant_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.CREEPER_SERVANT, 0x677925, 0x0C1307, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GRAVE_COLOSSUS_SPAWN_EGG = ITEMS.register(
            "grave_colossus_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.GRAVE_COLOSSUS, 0x4B463F, 0xA99F8F, egg()));

    public static final RegistryObject<GraveColossusSkullItem> GRAVE_COLOSSUS_SKULL = ITEMS.register(
            "grave_colossus_skull",
            () -> new GraveColossusSkullItem(new Item.Properties()));

    public static final RegistryObject<ServantSpawnEggItem> NECRO_HAUNT_SPAWN_EGG = ITEMS.register(
            "necro_haunt_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.NECRO_HAUNT, 0x2C4A2E, 0x6FD34A, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GALE_MINISTROSITY_SPAWN_EGG = ITEMS.register(
            "gale_ministrosity_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.GALE_MINISTROSITY, 0x5E656F, 0x20B6AD, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GALE_CUBE_SPAWN_EGG = ITEMS.register(
            "gale_cube_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.GALE_CUBE, 0x5E656F, 0x20B6AD, egg()));

    public static final RegistryObject<ServantSpawnEggItem> GALE_MONSTROSITY_SPAWN_EGG = ITEMS.register(
            "gale_monstrosity_spawn_egg",
            () -> new ServantSpawnEggItem(ModEntityTypes.GALE_MONSTROSITY, 0x5E656F, 0x20B6AD, egg()));

    public static Item.Properties egg() {
        return new Item.Properties();
    }
}
