package com.qiuyue.goetyominous.compat.mod;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithLootingCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GoetyRevelationLootCompat {

    private static final ResourceLocation OMINOUS_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/ominous_brood_mother");
    private static final ResourceLocation OMINOUS_CAVE_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/ominous_brood_mother_cave");
    private static final ResourceLocation OMINOUS_ICY_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/ominous_brood_mother_icy");
    private static final ResourceLocation OMINOUS_WEB_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/ominous_brood_mother_web");
    private static final ResourceLocation OMINOUS_BONE_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/ominous_brood_mother_bone");
    private static final ResourceLocation OMINOUS_FIRE_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/ominous_brood_mother_fire");
    private static final ResourceLocation CAVE_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/brood_mother_cave");
    private static final ResourceLocation ICY_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/brood_mother_icy");
    private static final ResourceLocation WEB_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/brood_mother_web");
    private static final ResourceLocation BONE_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/brood_mother_bone");
    private static final ResourceLocation FIRE_TABLE = new ResourceLocation(GoetyOminous.MOD_ID, "entities/brood_mother_fire");
    private static final ResourceLocation SPIDER_FANG = new ResourceLocation("goety_revelation", "spider_fang");
    private static final Set<ResourceLocation> NORMAL_TABLES = Set.of(CAVE_TABLE, ICY_TABLE, WEB_TABLE, BONE_TABLE, FIRE_TABLE);
    private static final Set<ResourceLocation> OMINOUS_TABLES = Set.of(OMINOUS_TABLE, OMINOUS_CAVE_TABLE, OMINOUS_ICY_TABLE, OMINOUS_WEB_TABLE, OMINOUS_BONE_TABLE, OMINOUS_FIRE_TABLE);

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (!GoetyRevelationCompat.isLoaded()) {
            return;
        }
        boolean normal = NORMAL_TABLES.contains(event.getName());
        boolean ominous = OMINOUS_TABLES.contains(event.getName());
        if (!normal && !ominous) {
            return;
        }
        Item item = ForgeRegistries.ITEMS.getValue(SPIDER_FANG);
        if (item == null) {
            return;
        }
        if (normal) {
            event.getTable().addPool(fangPool(item));
            event.getTable().addPool(fangPool(item));
            return;
        }
        LootPool pool = LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(6.0F, 10.0F)))
                        .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F))))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .build();
        event.getTable().addPool(pool);
    }

    private static LootPool fangPool(Item item) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 4.0F)))
                        .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F))))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(0.5F, 0.1F))
                .build();
    }
}
