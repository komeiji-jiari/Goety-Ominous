package com.qiuyue.goetyominous.common.init;

import com.Polarice3.Goety.common.items.ServantSpawnEggItem;
import com.Polarice3.Goety.common.items.magic.DarkStaff;
import com.Polarice3.Goety.common.items.magic.MagicFocus;
import com.Polarice3.Goety.common.items.revive.ReviveServantItem;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.blocks.trial.TrialBlocks;
import com.qiuyue.goetyominous.common.items.HurricaneCoreItem;
import com.qiuyue.goetyominous.common.items.ModItems;
import com.qiuyue.goetyominous.common.items.OminousIconItem;
import com.qiuyue.goetyominous.common.items.PlushieBlockItem;
import com.qiuyue.goetyominous.common.items.WargSpawnEggItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ModCreativeTab {

    private static final List<CompatItemSource> COMPAT_ITEM_SOURCES = new ArrayList<>();
    private static final List<CompatItemSource> MAIN_TAB_ITEM_SOURCES = new ArrayList<>();

    public static void registerCompatItems(DeferredRegister<Item> registry) {
        registerCompatItems(CompatItemSource.of(registry));
    }

    public static void registerCompatItems(CompatItemSource source) {
        COMPAT_ITEM_SOURCES.add(source);
    }

    public static void registerMainTabItems(DeferredRegister<Item> registry) {
        MAIN_TAB_ITEM_SOURCES.add(CompatItemSource.of(registry));
    }

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister
            .create(Registries.CREATIVE_MODE_TAB, GoetyOminous.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS
            .register(GoetyOminous.MOD_ID, () -> CreativeModeTab.builder()
                    .icon(() -> ModItems.SHAMAN_TOTEM.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup." + GoetyOminous.MOD_ID))
                    .withSearchBar()
                    .displayItems((parameters, output) -> {
                        Buckets buckets = Buckets.collect();
                        buckets.totems.forEach(output::accept);
                        buckets.materials.forEach(output::accept);
                        buckets.consumables.forEach(output::accept);
                        buckets.other.forEach(output::accept);
                        buckets.revive.forEach(output::accept);
                        buckets.keys.forEach(output::accept);
                        buckets.curios.forEach(output::accept);
                        buckets.armor.forEach(output::accept);
                        buckets.staves.forEach(output::accept);
                        buckets.weapons.forEach(output::accept);
                        buckets.discs.forEach(output::accept);
                        buckets.mobArmor.forEach(output::accept);
                        buckets.spawnEggs.forEach(output::accept);
                    }).build());

    public static final RegistryObject<CreativeModeTab> BLOCKS_TAB = CREATIVE_MODE_TABS
            .register("goetyominous_blocks", () -> CreativeModeTab.builder()
                    .icon(() -> ModItems.WHIRLING_CAGE.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.goetyominous.blocks"))
                    .withTabsBefore(MAIN_TAB.getKey())
                    .withSearchBar()
                    .displayItems((parameters, output) -> {
                        Buckets buckets = Buckets.collect();
                        buckets.blocks.forEach(output::accept);
                        buckets.plushies.forEach(output::accept);
                    }).build());

    public static final RegistryObject<CreativeModeTab> FOCUS_TAB = CREATIVE_MODE_TABS
            .register("goetyominous_focuses", () -> CreativeModeTab.builder()
                    .icon(() -> ModItems.SPIDER_FOCUS.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.goetyominous.focuses"))
                    .withTabsBefore(BLOCKS_TAB.getKey())
                    .displayItems((parameters, output) ->
                            Buckets.collect().foci.forEach(output::accept)).build());

    public static final RegistryObject<CreativeModeTab> SERVANT_TAB = CREATIVE_MODE_TABS
            .register("goetyominous_servants", () -> CreativeModeTab.builder()
                    .icon(() -> ModItems.STORM_SOUL_JAR.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.goetyominous.servants"))
                    .withTabsBefore(FOCUS_TAB.getKey())
                    .withSearchBar()
                    .displayItems((parameters, output) ->
                            Buckets.collect().servantEggs.forEach(output::accept)).build());

    public static final RegistryObject<CreativeModeTab> COMPAT_TAB = CREATIVE_MODE_TABS
            .register("goetyominous_compat", () -> CreativeModeTab.builder()
                    .icon(() -> com.Polarice3.Goety.common.items.ModItems.HUNGER_CORE.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.goetyominous.compat"))
                    .withTabsBefore(SERVANT_TAB.getKey())
                    .displayItems((parameters, output) -> {
                        CompatBuckets buckets = CompatBuckets.collect();
                        buckets.staves.forEach(output::accept);
                        buckets.weapons.forEach(output::accept);
                        buckets.foci.forEach(output::accept);
                        buckets.materials.forEach(output::accept);
                        buckets.revive.forEach(output::accept);
                        buckets.summons.forEach(output::accept);
                        buckets.blocks.forEach(output::accept);
                        buckets.dinoEggs.forEach(output::accept);
                        buckets.spawnEggs.forEach(output::accept);
                    }).build());

    private static final class Buckets {
        final List<Item> spawnEggs = new ArrayList<>();
        final List<Item> servantEggs = new ArrayList<>();
        final List<Item> foci = new ArrayList<>();
        final List<Item> staves = new ArrayList<>();
        final List<Item> weapons = new ArrayList<>();
        final List<Item> curios = new ArrayList<>();
        final List<Item> armor = new ArrayList<>();
        final List<Item> mobArmor = new ArrayList<>();
        final List<Item> materials = new ArrayList<>();
        final List<Item> totems = new ArrayList<>();
        final List<Item> keys = new ArrayList<>();
        final List<Item> consumables = new ArrayList<>();
        final List<Item> revive = new ArrayList<>();
        final List<Item> other = new ArrayList<>();
        final List<Item> discs = new ArrayList<>();
        final List<Item> blocks = new ArrayList<>();
        final List<Item> plushies = new ArrayList<>();

        static Buckets collect() {
            Buckets buckets = new Buckets();
            collectFrom(ModItems.ITEMS, buckets);
            MAIN_TAB_ITEM_SOURCES.forEach(source -> collectFrom(source.registry(), buckets));
            sortByOrder(buckets.totems, TotemOrder.INDEX, TotemOrder.LIST.size());
            sortByOrder(buckets.materials, MaterialOrder.INDEX, MaterialOrder.LIST.size());
            sortByOrder(buckets.keys, KeyOrder.INDEX, KeyOrder.LIST.size());
            sortByOrder(buckets.consumables, ConsumableOrder.INDEX, ConsumableOrder.LIST.size());
            sortByOrder(buckets.blocks, BlockOrder.INDEX, BlockOrder.LIST.size());
            buckets.plushies.sort(Comparator
                    .comparingInt((Item item) -> PlushieOrder.INDEX.getOrDefault(item, -1))
                    .thenComparing(item -> BuiltInRegistries.ITEM.getKey(item).getPath()));
            sortByOrder(buckets.curios, CurioOrder.INDEX, CurioOrder.LIST.size());
            return buckets;
        }
    }

    private static final class CompatBuckets {
        final List<Item> staves = new ArrayList<>();
        final List<Item> weapons = new ArrayList<>();
        final List<Item> foci = new ArrayList<>();
        final List<Item> materials = new ArrayList<>();
        final List<Item> revive = new ArrayList<>();
        final List<Item> reviveLast = new ArrayList<>();
        final List<Item> summons = new ArrayList<>();
        final List<Item> blocks = new ArrayList<>();
        final List<Item> dinoEggs = new ArrayList<>();
        final List<Item> spawnEggs = new ArrayList<>();

        static CompatBuckets collect() {
            CompatBuckets buckets = new CompatBuckets();

            COMPAT_ITEM_SOURCES.forEach(source -> collectFrom(source.registry(), source, buckets));

            buckets.revive.addAll(buckets.reviveLast);
            return buckets;
        }

        private static void collectFrom(DeferredRegister<Item> registry, CompatItemSource source, CompatBuckets buckets) {
            registry.getEntries().forEach(entry -> {
                if (entry.isPresent()) {
                    Item item = entry.get();
                    if (item instanceof SpawnEggItem) {
                        buckets.spawnEggs.add(item);
                    } else if (item instanceof DarkStaff) {
                        buckets.staves.add(item);
                    } else if (isWeapon(item)) {
                        buckets.weapons.add(item);
                    } else if (item instanceof MagicFocus) {
                        buckets.foci.add(item);
                    } else if (source.isRevive(item)) {
                        if (source.reviveLast(item)) {
                            buckets.reviveLast.add(item);
                        } else {
                            buckets.revive.add(item);
                        }
                    } else if (item instanceof BlockItem blockItem && source.isSummon(blockItem.getBlock())) {
                        buckets.summons.add(item);
                    } else if (item instanceof BlockItem blockItem && source.isDinosaurEgg(blockItem.getBlock())) {
                        buckets.dinoEggs.add(item);
                    } else if (item instanceof BlockItem) {
                        buckets.blocks.add(item);
                    } else {
                        buckets.materials.add(item);
                    }
                }
            });
        }
    }

    private static void collectFrom(DeferredRegister<Item> registry, Buckets buckets) {
        registry.getEntries().forEach(entry -> {
            if (entry.isPresent()) {
                Item item = entry.get();
                if (isVanillaTabbed(item)
                        || item instanceof OminousIconItem) {
                    return;
                }
                if (TotemOrder.SET.contains(item)) {
                    buckets.totems.add(item);
                } else if (KeyOrder.SET.contains(item)) {
                    buckets.keys.add(item);
                } else if (MaterialOrder.SET.contains(item)) {
                    buckets.materials.add(item);
                } else if (ConsumableOrder.SET.contains(item)) {
                    buckets.consumables.add(item);
                } else if (item instanceof PlushieBlockItem) {
                    buckets.plushies.add(item);
                } else if (item instanceof SpawnEggItem) {
                    if (isServantEgg(item)) {
                        buckets.servantEggs.add(item);
                    } else {
                        buckets.spawnEggs.add(item);
                    }
                } else if (item instanceof DarkStaff) {
                    buckets.staves.add(item);
                } else if (item instanceof ICurioItem) {
                    buckets.curios.add(item);
                } else if (item instanceof MagicFocus) {
                    buckets.foci.add(item);
                } else if (isWeapon(item)) {
                    buckets.weapons.add(item);
                } else if (isMobArmor(item)) {
                    buckets.mobArmor.add(item);
                } else if (isArmor(item)) {
                    buckets.armor.add(item);
                } else if (item instanceof HurricaneCoreItem) {
                    buckets.blocks.add(item);
                } else if (item instanceof ReviveServantItem) {
                    buckets.revive.add(item);
                } else if (item instanceof BlockItem) {
                    buckets.blocks.add(item);
                } else if (item instanceof RecordItem) {
                    buckets.discs.add(item);
                } else {
                    buckets.other.add(item);
                }
            }
        });
    }

    private static void sortByOrder(List<Item> items, Map<Item, Integer> order, int tail) {
        items.sort((a, b) -> Integer.compare(order.getOrDefault(a, tail), order.getOrDefault(b, tail)));
    }

    private static <T> Map<T, Integer> index(List<T> list) {
        Map<T, Integer> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            map.put(list.get(i), i);
        }
        return map;
    }

    private static final class TotemOrder {
        static final List<Item> LIST = List.of(
                ModItems.SHAMAN_TOTEM.get(),
                ModItems.BROKEN_SHAMAN_TOTEM.get());
        static final Set<Item> SET = Set.copyOf(LIST);
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static final class MaterialOrder {
        static final List<Item> LIST = List.of(
                com.goety_soul_witch.registry.GoetyOminousItems.FEL_CORE.get(),
                com.goety_soul_witch.registry.GoetyOminousItems.HARMONIOUS_DIAMOND.get(),
                com.goety_soul_witch.registry.GoetyOminousItems.WOLF_TONGUE.get(),
                ModItems.COLD_HEART.get(),
                ModItems.URBHADHACH_LEATHER.get(),
                ModItems.BROKEN_STORM_CROWN.get(),
                ModItems.SHATTERED_MANUSCRIPT.get());
        static final Set<Item> SET = Set.copyOf(LIST);
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static final class KeyOrder {
        static final List<Item> LIST = List.of(
                ModItems.RESET_KEY.get(),
                ModItems.OMINOUS_RESET_KEY.get(),
                ModItems.GALE_KEY.get(),
                ModItems.OMINOUS_GALE_KEY.get(),
                ModItems.CRYPT_KEY.get(),
                ModItems.OMINOUS_CRYPT_KEY.get());
        static final Set<Item> SET = Set.copyOf(LIST);
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static final class ConsumableOrder {
        static final List<Item> LIST = List.of(
                com.goety_soul_witch.registry.GoetyOminousItems.BAT_WING.get(),
                com.goety_soul_witch.registry.GoetyOminousItems.WORMY_APPLE.get(),
                ModItems.ACID_FUNGUS.get(),
                ModItems.CRIMSON_SALAD.get(),
                ModItems.NETHER_WART_POTION.get(),
                ModItems.BURNING_POTION.get(),
                ModItems.WITCH_BOMB.get(),
                ModItems.ANCIENT_HORN.get(),
                ModItems.THUNDER_HORN.get(),
                ModItems.BASTION_SCROLL.get());
        static final Set<Item> SET = Set.copyOf(LIST);
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static final class CurioOrder {
        static final List<Item> LIST = List.of(
                ModItems.FUNGUS_PACK.get(),
                ModItems.RAGGED_FUNGUS_PACK.get(),
                ModItems.RING_OF_ORIGIN.get(),
                com.goety_soul_witch.registry.ModItems.SOULGATHER_HAT.get(),
                com.goety_soul_witch.registry.GoetyOminousItems.CRONE_ROBE.get(),
                com.goety_soul_witch.registry.GoetyOminousItems.CRONE_ROBE_ALT.get(),
                com.goety_soul_witch.registry.ModItems.SOULGATHER_ROBE.get(),
                ModItems.NETHER_ETERNAL_CAULDRON.get(),
                ModItems.IRON_HIDE_AMULET.get(),
                ModItems.DARK_ANKH.get(),
                ModItems.SCREAMING_SKULL_JAR.get());
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static final class BlockOrder {
        static final List<Item> LIST = List.of(
                ModItems.WOLF_TOTEM.get(),
                ModItems.CREEP_CAGE.get(),
                ModItems.CULT_STATUE.get(),
                ModItems.GOLDEN_PIGLIN_STATUE.get(),
                ModItems.GOLDEN_CHEST.get(),
                ModItems.TRAPPED_GOLDEN_CHEST.get(),
                ModItems.WHIRLING_CAGE.get(),
                ModItems.HURRICANE_CORE.get(),
                ModItems.POLAR_CRYSTAL.get(),
                ModItems.CURSED_METAL_GRATE.get(),
                ModItems.GRAVE_COLOSSUS_SKULL.get());
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static final class PlushieOrder {
        static final List<Item> LIST = List.of(
                ModBlocks.PLUSHIE_HEAVY_SILT_MARBLE.get().asItem(),
                ModBlocks.PLUSHIE_GREEN_SMITH.get().asItem(),
                ModBlocks.PLUSHIE_NAMELESS_ONE.get().asItem(),
                ModBlocks.PLUSHIE_OLDAZHAI_PLUS.get().asItem(),
                ModBlocks.PLUSHIE_OLDAZHAI_PLUS_VARIANT.get().asItem(),
                ModBlocks.PLUSHIE_ALASJ_XIAONIAO.get().asItem(),
                ModBlocks.PLUSHIE_APOSTLE.get().asItem(),
                ModBlocks.PLUSHIE_APOSTLE_SECOND.get().asItem(),
                ModBlocks.PLUSHIE_APOLLYON.get().asItem(),
                ModBlocks.PLUSHIE_APOLLYON_SECOND.get().asItem(),
                ModBlocks.PLUSHIE_NETHER_APOLLYON.get().asItem(),
                ModBlocks.PLUSHIE_NETHER_APOLLYON_SECOND.get().asItem());
        static final Map<Item, Integer> INDEX = index(LIST);
    }

    private static boolean isWeapon(Item item) {
        if (item instanceof TieredItem) return true;
        if (item instanceof DarkStaff) return true;
        if (item instanceof com.Polarice3.Goety.common.items.equipment.DarkScytheItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.BoneCudgelItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.FirebrandItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.CogCrossbowItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.PiglinPrideItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.PitchforkItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.WitchBowItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.WindBowItem) return true;
        if (item instanceof com.qiuyue.goetyominous.common.items.MaceItem) return true;
        return false;
    }

    private static boolean isArmor(Item item) {
        return item instanceof ArmorItem;
    }

    private static boolean isMobArmor(Item item) {
        return item instanceof com.qiuyue.goetyominous.common.items.CursedMetalWolfArmorItem
                || item instanceof com.qiuyue.goetyominous.common.items.CursedWargArmorItem
                || item instanceof com.qiuyue.goetyominous.common.items.CursedBlackBeastArmorItem
                || item instanceof com.qiuyue.goetyominous.common.items.BoarArmorItem;
    }

    private static boolean isServantEgg(Item item) {
        return item instanceof ServantSpawnEggItem
                && !(item instanceof WargSpawnEggItem warg && warg.isHostile());
    }

    private static Set<Item> vanillaTabbedItems;

    private static boolean isVanillaTabbed(Item item) {
        if (vanillaTabbedItems == null) {
            Set<Item> items = new HashSet<>();
            items.add(ModItems.FLOW_POTTERY_SHERD.get());
            items.add(ModItems.GUSTER_POTTERY_SHERD.get());
            items.add(ModItems.SCRAPE_POTTERY_SHERD.get());
            items.add(ModItems.FLOW_BANNER_PATTERN.get());
            items.add(ModItems.GUSTER_BANNER_PATTERN.get());
            items.add(ModItems.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            items.add(ModItems.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE.get());
            items.add(ModItems.MUSIC_DISC_CREATOR.get());
            items.add(ModItems.MUSIC_DISC_CREATOR_MUSIC_BOX.get());
            items.add(ModItems.MUSIC_DISC_PRECIPICE.get());
            items.add(ModItems.WIND_CHARGE.get());
            items.add(ModItems.MACE.get());
            items.add(ModItems.BREEZE_ROD.get());
            items.add(ModItems.HEAVY_CORE.get());
            items.add(ModItems.TRIAL_KEY.get());
            items.add(ModItems.OMINOUS_TRIAL_KEY.get());
            items.add(ModItems.OMINOUS_BOTTLE.get());
            TrialBlocks.BLOCKS.getEntries().stream()
                    .map(RegistryObject::get)
                    .filter(Item.BY_BLOCK::containsKey)
                    .map(Item.BY_BLOCK::get)
                    .forEach(items::add);
            vanillaTabbedItems = items;
        }
        return vanillaTabbedItems.contains(item);
    }
}
