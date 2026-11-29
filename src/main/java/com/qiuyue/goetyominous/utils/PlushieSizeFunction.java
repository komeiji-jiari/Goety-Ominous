package com.qiuyue.goetyominous.utils;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.qiuyue.goetyominous.common.blocks.PlushieBlock;
import com.qiuyue.goetyominous.common.init.ModLootFunctions;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public class PlushieSizeFunction extends LootItemConditionalFunction {
    private PlushieSizeFunction(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public LootItemFunctionType getType() {
        return ModLootFunctions.PLUSHIE_SIZE.get();
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.BLOCK_STATE);
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state != null && state.getBlock() instanceof PlushieBlock plushie && stack.is(plushie.asItem())) {
            int size = state.getValue(PlushieBlock.SIZE);
            if (size > 1) {
                PlushieBlock.setItemSize(stack, size);
            }
        }
        return stack;
    }

    public static class Serializer extends LootItemConditionalFunction.Serializer<PlushieSizeFunction> {
        @Override
        public void serialize(JsonObject json, PlushieSizeFunction function, JsonSerializationContext context) {
            super.serialize(json, function, context);
        }

        @Override
        public PlushieSizeFunction deserialize(JsonObject json, JsonDeserializationContext context,
                                               LootItemCondition[] conditions) {
            return new PlushieSizeFunction(conditions);
        }
    }
}
