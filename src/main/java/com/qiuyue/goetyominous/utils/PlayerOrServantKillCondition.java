package com.qiuyue.goetyominous.utils;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.qiuyue.goetyominous.common.init.ModLootConditions;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import java.util.Set;

public class PlayerOrServantKillCondition implements LootItemCondition {

    private static final PlayerOrServantKillCondition INSTANCE = new PlayerOrServantKillCondition();

    private PlayerOrServantKillCondition() {
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.PLAYER_OR_SERVANT_KILL.get();
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return ImmutableSet.of(LootContextParams.KILLER_ENTITY);
    }

    @Override
    public boolean test(LootContext context) {
        return ServantAllyUtil.isPlayerKill(context.getParamOrNull(LootContextParams.KILLER_ENTITY));
    }

    public static Builder playerOrServantKill() {
        return () -> INSTANCE;
    }

    public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<PlayerOrServantKillCondition> {

        @Override
        public void serialize(JsonObject json, PlayerOrServantKillCondition condition, JsonSerializationContext context) {
        }

        @Override
        public PlayerOrServantKillCondition deserialize(JsonObject json, JsonDeserializationContext context) {
            return INSTANCE;
        }
    }
}
