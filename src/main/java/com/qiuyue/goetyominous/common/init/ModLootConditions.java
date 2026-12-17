package com.qiuyue.goetyominous.common.init;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.utils.PlayerOrServantKillCondition;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModLootConditions {

    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, GoetyOminous.MOD_ID);

    public static final RegistryObject<LootItemConditionType> PLAYER_OR_SERVANT_KILL =
            LOOT_CONDITIONS.register("player_or_servant_kill",
                    () -> new LootItemConditionType(new PlayerOrServantKillCondition.Serializer()));

    public static void register(IEventBus modEventBus) {
        LOOT_CONDITIONS.register(modEventBus);
    }
}
