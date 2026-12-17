package com.qiuyue.goetyominous.common.events;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ModBlocks;
import com.qiuyue.goetyominous.utils.PlayerOrServantKillCondition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class PlushieLootInjection {

    private static final ResourceLocation PLUSHIE_REWARD =
            new ResourceLocation(GoetyOminous.MOD_ID, "gameplay/plushie_reward");

    private static final String TREASURE_POUCH = "goety:gameplay/treasure_pouch";
    private static final float POUCH_CHANCE = 0.15F;
    private static final String GREEN_SMITH_LOOT = "goety_supreme:entities/green_smith";
    private static final float GREEN_SMITH_CHANCE = 0.25F;
    private static final String SILT_MARBLE_HEAVY_LOOT = "goety:blocks/silt_marble_heavy";
    private static final int SILT_MARBLE_PLUSHIE_WEIGHT = 1;
    private static final int SILT_MARBLE_BLOCK_WEIGHT = 999;

    private static final List<String> CHEST_TABLES = List.of(
            "goety:chests/blacksmith_treasure",
            "goety:chests/dark_manor_treasure",
            "goety:chests/graveyard_treasure",
            "goety:chests/shack_treasure",
            "goety:chests/shrine_treasure",
            "goety:chests/sorcerous_keep_treasure"
    );

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        String name = event.getName().toString();

        if (name.equals(TREASURE_POUCH)) {
            event.getTable().addPool(pool()
                    .when(LootItemRandomChanceCondition.randomChance(POUCH_CHANCE))
                    .build());
        } else if (CHEST_TABLES.contains(name)) {
            event.getTable().addPool(pool().build());
        } else if (GREEN_SMITH_LOOT.equals(name)) {
            event.getTable().addPool(LootPool.lootPool()
                    .name("goetyominous_green_smith_plushie")
                    .add(LootItem.lootTableItem(ModBlocks.PLUSHIE_GREEN_SMITH.get().asItem()))
                    .when(LootItemRandomChanceCondition.randomChance(GREEN_SMITH_CHANCE))
                    .when(PlayerOrServantKillCondition.playerOrServantKill())
                    .build());
        } else if (SILT_MARBLE_HEAVY_LOOT.equals(name)) {
            event.setTable(LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                            .name("goetyominous_silt_marble_heavy")
                            .add(LootItem.lootTableItem(ModBlocks.PLUSHIE_HEAVY_SILT_MARBLE.get().asItem())
                                    .setWeight(SILT_MARBLE_PLUSHIE_WEIGHT))
                            .add(LootItem.lootTableItem(
                                            com.Polarice3.Goety.common.blocks.ModBlocks.SILT_MARBLE_HEAVY_BLOCK.get().asItem())
                                    .setWeight(SILT_MARBLE_BLOCK_WEIGHT))
                            .when(ExplosionCondition.survivesExplosion()))
                    .setParamSet(LootContextParamSets.BLOCK)
                    .setRandomSequence(event.getName())
                    .build());
        }
    }

    private static LootPool.Builder pool() {
        return LootPool.lootPool()
                .name("goetyominous_plushie_inject")
                .add(LootTableReference.lootTableReference(PLUSHIE_REWARD));
    }
}
