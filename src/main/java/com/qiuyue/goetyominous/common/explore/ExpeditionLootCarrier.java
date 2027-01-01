package com.qiuyue.goetyominous.common.explore;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class ExpeditionLootCarrier {
    private final List<ItemStack> loot = new ArrayList<>();

    public List<ItemStack> getLoot() {
        return this.loot;
    }

    public boolean hasLoot() {
        return !this.loot.isEmpty();
    }

    public void add(ItemStack stack) {
        if (!stack.isEmpty()) {
            this.loot.add(stack.copy());
        }
    }

    public void clear() {
        this.loot.clear();
    }

    public void dropAll(LivingEntity holder) {
        for (ItemStack stack : this.loot) {
            if (!stack.isEmpty()) {
                holder.spawnAtLocation(stack.copy());
            }
        }
        this.loot.clear();
    }

    public void handOver(LivingEntity holder, Player player) {
        int count = 0;
        for (ItemStack stack : this.loot) {
            if (!stack.isEmpty()) {
                BehaviorUtils.throwItem(holder, stack.copy(), player.position());
                count++;
            }
        }
        this.loot.clear();
        if (count > 0) {
            player.displayClientMessage(Component.translatable("message.goetyominous.expedition.lootHanded", count), true);
        }
    }

    public void write(CompoundTag compound) {
        ExpeditionLootStorage.write(compound, this.loot);
    }

    public void read(CompoundTag compound) {
        this.loot.clear();
        this.loot.addAll(ExpeditionLootStorage.read(compound));
    }

    public static void markBindingDead(LivingEntity holder) {
        if (holder.level() instanceof ServerLevel serverLevel) {
            ExpeditionData.get(serverLevel.getServer()).markDeadBinding(holder.getUUID());
            ExpeditionManager.flush(serverLevel.getServer());
        }
    }
}
