package com.qiuyue.goetyominous.compat.mod;

import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

public class GoetyRevelationCompat {

    private static Boolean modLoaded = null;

    public static boolean isLoaded() {
        if (modLoaded == null) {
            modLoaded = ModList.get().isLoaded("goety_revelation");
        }
        return modLoaded;
    }

    public static Item getSoulOfObsidian() {
        if (!isLoaded()) {
            return null;
        }

        try {
            return ForgeRegistries.ITEMS.getValue(
                    new net.minecraft.resources.ResourceLocation("goety_revelation", "soul_of_obsidian")
            );
        } catch (Exception e) {
            GoetyOminous.LOGGER.error("Failed to get Soul of Obsidian", e);
            return null;
        }
    }

    public static boolean isHeresiarchServant(LivingEntity entity) {
        try {
            Class<?> heresiarchClass = Class.forName("com.qiuyue.goetyominous.common.entities.ally.mobs.HeresiarchServant");
            return heresiarchClass.isInstance(entity);
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static boolean isApollyon(LivingEntity entity) {
        return isLoaded() && RevelationApollyonHelper.isApollyon(entity);
    }

    private static final class RevelationApollyonHelper {
        private static Class<?> helperClass;
        private static java.lang.reflect.Method isApollyonMethod;
        private static boolean resolved;

        private static boolean isApollyon(LivingEntity entity) {
            if (!resolved) {
                resolved = true;
                try {
                    helperClass = Class.forName("z1gned.goetyrevelation.util.ApollyonAbilityHelper");
                    isApollyonMethod = helperClass.getMethod("allTitlesApostle_1_20_1$isApollyon");
                } catch (ReflectiveOperationException e) {
                    helperClass = null;
                    isApollyonMethod = null;
                }
            }
            if (helperClass == null || isApollyonMethod == null || !helperClass.isInstance(entity)) {
                return false;
            }
            try {
                return (Boolean) isApollyonMethod.invoke(entity);
            } catch (ReflectiveOperationException e) {
                return false;
            }
        }
    }
}
