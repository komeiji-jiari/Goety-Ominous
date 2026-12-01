package com.qiuyue.goetyominous.common.events;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.items.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CryptLootInjection {

    private static final ResourceLocation CRYPT_LOOT =
            new ResourceLocation("goety", "chests/crypt_loot");

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (!CRYPT_LOOT.equals(event.getName())) {
            return;
        }
        event.getTable().addPool(LootPool.lootPool()
                .name("goetyominous_urbhadhach_leather")
                .setRolls(UniformGenerator.between(5.0F, 10.0F))
                .add(LootItem.lootTableItem(ModItems.URBHADHACH_LEATHER.get())
                        .setWeight(12)
                        .apply(SetItemCountFunction.setCount(
                                UniformGenerator.between(2.0F, 5.0F))))
                .add(EmptyLootItem.emptyItem().setWeight(63))
                .build());
    }
}
