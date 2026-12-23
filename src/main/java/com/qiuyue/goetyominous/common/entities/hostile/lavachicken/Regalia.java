package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.items.ModItems;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

public final class Regalia {
    private Regalia() {
    }

    public static boolean active(LivingEntity wearer) {
        LavaChickenEntity boss;
        return wearer instanceof LavaChickenEntity && (boss = (LavaChickenEntity)wearer).life() == 7;
    }

    public static ItemStack find(Predicate<ItemStack> match) {
        for (ItemStack probe : Items.PROBES) {
            if (!match.test(probe)) continue;
            return probe.copy();
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack find(Item item) {
        return Items.SETS.contains(item) ? new ItemStack((ItemLike)item) : ItemStack.EMPTY;
    }

    private static final class Items {
        static final List<Item> SETS = List.of((Item)ModItems.DARK_HAT.get(), (Item)ModItems.DARK_CROWN.get(), (Item)ModItems.DARK_ROBE.get(), (Item)ModItems.WILD_CROWN.get(), (Item)ModItems.WILD_ROBE.get(), (Item)ModItems.WIND_CROWN.get(), (Item)ModItems.WIND_ROBE.get(), (Item)ModItems.AMETHYST_NECKLACE.get(), (Item)ModItems.GEO_ROBE.get(), (Item)ModItems.ABYSS_CROWN.get(), (Item)ModItems.ABYSS_ROBE.get(), (Item)ModItems.FROST_CROWN.get(), (Item)ModItems.FROST_ROBE.get(), (Item)ModItems.NETHER_CROWN.get(), (Item)ModItems.NETHER_ROBE.get(), (Item)ModItems.NECRO_CROWN.get(), (Item)ModItems.NECRO_CAPE.get(), (Item)ModItems.STORM_CROWN.get(), (Item)ModItems.STORM_ROBE.get(), (Item)ModItems.VOID_CROWN.get(), (Item)ModItems.VOID_ROBE.get(), (Item)ModItems.ILLUSION_ROBE.get(), (Item)ModItems.GRAND_ROBE.get(), (Item)ModItems.NAMELESS_CROWN.get(), (Item)ModItems.NAMELESS_CAPE.get(), (Item)ModItems.WITCH_HAT.get(), (Item)ModItems.WITCH_ROBE.get(), (Item)ModItems.WARLOCK_ROBE.get(), (Item)ModItems.UNHOLY_HAT.get(), (Item)ModItems.UNHOLY_ROBE.get());
        static final List<ItemStack> PROBES = SETS.stream().map(ItemStack::new).toList();

        private Items() {
        }
    }
}

