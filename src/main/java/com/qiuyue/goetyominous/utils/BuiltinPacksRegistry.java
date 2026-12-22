package com.qiuyue.goetyominous.utils;

import com.qiuyue.goetyominous.compat.mod.*;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.fml.ModList;

import java.nio.file.Path;

public class BuiltinPacksRegistry {

    public static void register(AddPackFindersEvent event) {
        var modFileInfo = ModList.get().getModFileById("goetyominous");
        if (modFileInfo == null) return;
        var modFile = modFileInfo.getFile();

        if (event.getPackType() == PackType.CLIENT_RESOURCES && SavageRavageCompat.isSavageRavageLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/sar_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/uasr_sar_compat",
                            Component.literal("SAR Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && UpgradeAquaticCompat.isUpgradeAquaticLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/ua_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/uasr_ua_compat",
                            Component.literal("UA Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.BOTTOM,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && PiglinProliferationCompat.isLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/pp_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/pp_compat",
                            Component.literal("PP Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && PiglinProliferationCompat.isLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/pp_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/pp_compat_data",
                            Component.literal("PP Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && AlexCavesCompat.isAlexCavesLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/ac_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/acam_ac_compat",
                            Component.literal("Goety Caves Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && AlexCavesCompat.isAlexCavesLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/ac_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/ac_compat_data",
                            Component.literal("Goety Caves Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && MutantMoreCompat.isMutantMoreLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/mm_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/mm_compat",
                            Component.literal("MM Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && MutantMoreCompat.isMutantMoreLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/mm_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/mm_compat_data",
                            Component.literal("MM Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && AlexMobsCompat.isAlexMobsLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/am_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/acam_am_compat",
                            Component.literal("Goety Mobs Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.BOTTOM,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && OpposingForceCompat.isOpposingForceLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/of_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/of_compat",
                            Component.literal("OpposingForce Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && OpposingForceCompat.isOpposingForceLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/of_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/of_compat_data",
                            Component.literal("OpposingForce Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && UpgradeAquaticCompat.isUpgradeAquaticLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/ua_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/ua_compat_data",
                            Component.literal("UA Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && SavageRavageCompat.isSavageRavageLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/sar_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/sar_compat_data",
                            Component.literal("SAR Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && AlexMobsCompat.isAlexMobsLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/am_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/am_compat_data",
                            Component.literal("Goety Mobs Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES && EndergeticCompat.isLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/ee_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/ee_compat",
                            Component.literal("Endergetic Compatibility Pack"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.BOTTOM,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }

        if (event.getPackType() == PackType.SERVER_DATA && EndergeticCompat.isLoaded()) {
            Path packPath = modFile.findResource("resourcepacks/ee_compat");
            if (packPath != null) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            "goetyominous/ee_compat_data",
                            Component.literal("Endergetic Compatibility Data"),
                            true,
                            id -> new PathPackResources(id, packPath, true),
                            PackType.SERVER_DATA,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }
    }
}