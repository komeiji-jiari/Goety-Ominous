package com.qiuyue.goetyominous.common.raid;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.Gson;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class RaidSpawnDesignManager extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = new Gson();
    private static volatile List<RaidSpawnDesign.Tier> tiers = List.of();

    public RaidSpawnDesignManager() {
        super(GSON, "raid_spawns");
    }

    @SubscribeEvent
    public static void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(new RaidSpawnDesignManager());
    }

    public static List<RaidSpawnDesign.Tier> tiers() {
        return tiers;
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        List<RaidSpawnDesign.Tier> loaded = new ArrayList<>();
        files.forEach((file, json) -> {
            if (!json.isJsonObject()) {
                return;
            }
            JsonElement tiersElement = json.getAsJsonObject().get("tiers");
            if (tiersElement == null || !tiersElement.isJsonArray()) {
                return;
            }
            for (JsonElement element : tiersElement.getAsJsonArray()) {
                RaidSpawnDesign.Tier tier = parseTier(element);
                if (tier != null) {
                    loaded.add(tier);
                }
            }
        });
        tiers = List.copyOf(loaded);
    }

    private static RaidSpawnDesign.Tier parseTier(JsonElement element) {
        if (!element.isJsonObject()) {
            return null;
        }
        JsonObject json = element.getAsJsonObject();
        int minSoulEnergy = getInt(json, "minSoulEnergy", 0);
        int maxSoulEnergy = getInt(json, "maxSoulEnergy", -1);
        int minWave = getInt(json, "minWave", 0);
        int maxWave = getInt(json, "maxWave", -1);
        int waveModulo = getInt(json, "waveModulo", 0);
        int waveRemainder = getInt(json, "waveRemainder", 0);
        int countMin = Math.max(1, getInt(json, "countMin", 1));
        int countMax = Math.max(countMin, getInt(json, "countMax", countMin));
        int countMultiplier = Math.max(1, getInt(json, "countMultiplier", 1));
        boolean perEntry = getBoolean(json, "perEntry", false);
        JsonElement entriesElement = json.get("entries");
        if (entriesElement == null || !entriesElement.isJsonArray()) {
            return null;
        }
        List<RaidSpawnDesign.Entry> entries = new ArrayList<>();
        for (JsonElement entryElement : entriesElement.getAsJsonArray()) {
            if (!entryElement.isJsonObject()) {
                continue;
            }
            JsonObject entryJson = entryElement.getAsJsonObject();
            ResourceLocation location = ResourceLocation.tryParse(getString(entryJson, "type", ""));
            if (location == null) {
                continue;
            }
            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(location);
            if (type == null) {
                continue;
            }
            entries.add(new RaidSpawnDesign.Entry(type, Math.max(1, getInt(entryJson, "weight", 1))));
        }
        if (entries.isEmpty()) {
            return null;
        }
        return new RaidSpawnDesign.Tier(minSoulEnergy, maxSoulEnergy, minWave, maxWave,
                waveModulo, waveRemainder, countMin, countMax, countMultiplier, perEntry, List.copyOf(entries));
    }

    private static int getInt(JsonObject json, String name, int fallback) {
        JsonElement element = json.get(name);
        return element == null || !element.isJsonPrimitive() ? fallback : element.getAsInt();
    }

    private static boolean getBoolean(JsonObject json, String name, boolean fallback) {
        JsonElement element = json.get(name);
        return element == null || !element.isJsonPrimitive() ? fallback : element.getAsBoolean();
    }

    private static String getString(JsonObject json, String name, String fallback) {
        JsonElement element = json.get(name);
        return element == null || !element.isJsonPrimitive() ? fallback : element.getAsString();
    }
}
