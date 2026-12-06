package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.utils.CuriosFinder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.items.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class RingOfOriginEvents extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = new Gson();
    private static final Map<EntityType<?>, EntityType<?>> DOWNGRADES = new HashMap<>();
    private static final ThreadLocal<Boolean> ADDING = ThreadLocal.withInitial(() -> Boolean.FALSE);

    public RingOfOriginEvents() {
        super(GSON, "ring_of_origin");
    }

    @SubscribeEvent
    public static void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(new RingOfOriginEvents());
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        DOWNGRADES.clear();
        files.forEach((file, json) -> {
            if (!json.isJsonObject()) {
                return;
            }
            json.getAsJsonObject().entrySet().forEach(entry -> {
                ResourceLocation variantId = ResourceLocation.tryParse(entry.getKey());
                ResourceLocation baseId = ResourceLocation.tryParse(entry.getValue().getAsString());
                if (variantId == null || baseId == null) {
                    return;
                }
                EntityType<?> variant = ForgeRegistries.ENTITY_TYPES.getValue(variantId);
                EntityType<?> base = ForgeRegistries.ENTITY_TYPES.getValue(baseId);
                if (variant != null && base != null && variant != base) {
                    DOWNGRADES.put(variant, base);
                }
            });
        });
    }

    public static Entity downgrade(ServerLevel level, Entity entity) {
        if (!(entity instanceof Mob mob) || !(entity instanceof IOwned owned)) {
            return null;
        }
        LivingEntity owner = owned.getTrueOwner();
        if (!(owner instanceof Player player)) {
            return null;
        }
        if (!CuriosFinder.hasCurio(player, stack -> stack.is(ModItems.RING_OF_ORIGIN.get()))) {
            return null;
        }
        MobSpawnType spawnType = mob.getSpawnType();
        if (spawnType == MobSpawnType.NATURAL || spawnType == MobSpawnType.SPAWN_EGG) {
            return null;
        }
        EntityType<?> baseType = DOWNGRADES.get(mob.getType());
        if (baseType == null) {
            return null;
        }
        Entity replacement = baseType.create(level);
        if (!(replacement instanceof Mob newMob)) {
            return null;
        }
        CompoundTag tag = mob.saveWithoutId(new CompoundTag());
        newMob.load(tag);
        newMob.setUUID(UUID.randomUUID());
        newMob.moveTo(mob.getX(), mob.getY(), mob.getZ(), mob.getYRot(), mob.getXRot());
        newMob.setDeltaMovement(mob.getDeltaMovement());
        if (newMob instanceof IOwned newOwned) {
            newOwned.setTrueOwner(owner);
        }
        if (mob.getTarget() != null) {
            newMob.setTarget(mob.getTarget());
        }
        newMob.setPersistenceRequired();
        if (newMob.getHealth() > newMob.getMaxHealth()) {
            newMob.setHealth(newMob.getMaxHealth());
        }
        return newMob;
    }

    public static boolean isAdding() {
        return ADDING.get();
    }

    public static void setAdding(boolean value) {
        ADDING.set(value);
    }
}
