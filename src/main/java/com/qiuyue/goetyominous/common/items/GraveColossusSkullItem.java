package com.qiuyue.goetyominous.common.items;

import com.qiuyue.goetyominous.common.init.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public class GraveColossusSkullItem extends StandingAndWallBlockItem {
    public GraveColossusSkullItem(Item.Properties properties) {
        super(ModBlocks.GRAVE_COLOSSUS_SKULL_BLOCK.get(), ModBlocks.WALL_GRAVE_COLOSSUS_SKULL_BLOCK.get(), properties, Direction.DOWN);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return getOwnerID(stack) != null;
    }

    @Override
    @net.minecraftforge.api.distmarker.OnlyIn(net.minecraftforge.api.distmarker.Dist.CLIENT)
    public void initializeClient(java.util.function.Consumer<net.minecraftforge.client.extensions.common.IClientItemExtensions> consumer) {
        consumer.accept(new net.minecraftforge.client.extensions.common.IClientItemExtensions() {
            @Override
            public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return com.qiuyue.goetyominous.client.render.item.GraveColossusSkullISTER.get();
            }
        });
    }

    public static void setOwner(@Nullable LivingEntity entity, ItemStack stack) {
        CompoundTag entityTag = stack.getOrCreateTag();
        if (entity != null) {
            entityTag.putUUID("owner", entity.getUUID());
            entityTag.putString("owner_name", entity.getDisplayName().getString());
        }
    }

    public static void setCustomName(String string, ItemStack stack) {
        CompoundTag entityTag = stack.getOrCreateTag();
        entityTag.putString("mod_custom_name", string);
    }

    @Nullable
    public static String getCustomName(ItemStack stack) {
        CompoundTag entityTag = stack.getTag();
        if (entityTag != null && entityTag.contains("mod_custom_name")) {
            return entityTag.getString("mod_custom_name");
        }
        return null;
    }

    @Nullable
    public static UUID getOwnerID(ItemStack stack) {
        CompoundTag entityTag = stack.getTag();
        if (entityTag != null && entityTag.contains("owner")) {
            return entityTag.getUUID("owner");
        }
        return null;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (stack.getTag() != null) {
            if (stack.getTag().contains("owner_name")) {
                tooltip.add(Component.translatable("tooltip.goety.arcaPlayer").setStyle(net.minecraft.network.chat.Style.EMPTY.withColor(ChatFormatting.GRAY)).append(Component.literal(stack.getTag().getString("owner_name")).setStyle(net.minecraft.network.chat.Style.EMPTY.withColor(ChatFormatting.GRAY))));
            }
            if (stack.getTag().contains("mod_custom_name")) {
                tooltip.add(Component.translatable("tooltip.goety.customName").setStyle(net.minecraft.network.chat.Style.EMPTY.withColor(ChatFormatting.GRAY)).append(Component.literal(stack.getTag().getString("mod_custom_name")).setStyle(net.minecraft.network.chat.Style.EMPTY.withColor(ChatFormatting.GRAY))));
            }
        }
        super.appendHoverText(stack, level, tooltip, flag);
    }
}
