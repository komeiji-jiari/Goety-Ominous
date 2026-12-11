package com.qiuyue.goetyominous.utils;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.qiuyue.goetyominous.common.blocks.entities.WolfTotemBlockEntity;
import com.qiuyue.goetyominous.common.init.ModLootFunctions;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class WolfTotemServantsFunction extends LootItemConditionalFunction {
    private WolfTotemServantsFunction(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public LootItemFunctionType getType() {
        return ModLootFunctions.WOLF_TOTEM_SERVANTS.get();
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.BLOCK_ENTITY);
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        BlockEntity blockEntity = context.getParamOrNull(LootContextParams.BLOCK_ENTITY);
        if (blockEntity instanceof WolfTotemBlockEntity totem) {
            totem.storeServants(stack);
        }
        return stack;
    }

    public static class Serializer extends LootItemConditionalFunction.Serializer<WolfTotemServantsFunction> {
        @Override
        public void serialize(JsonObject json, WolfTotemServantsFunction function, JsonSerializationContext context) {
            super.serialize(json, function, context);
        }

        @Override
        public WolfTotemServantsFunction deserialize(JsonObject json, JsonDeserializationContext context,
                                                      LootItemCondition[] conditions) {
            return new WolfTotemServantsFunction(conditions);
        }
    }
}
