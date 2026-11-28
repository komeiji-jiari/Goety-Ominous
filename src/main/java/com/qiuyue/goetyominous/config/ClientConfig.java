package com.qiuyue.goetyominous.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.common.ForgeConfigSpec;

import java.io.File;

public class ClientConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Boolean> SpecialUiTextures;

    static {
        BUILDER.push("GUI");
        SpecialUiTextures = BUILDER
                .comment("Use custom GUI textures (Crone Robe brewing stand, Fungus Pack, Nether Eternal Cauldron). Set to false to fall back to vanilla-style GUI textures. Boss bars are not affected, Default: true")
                .define("specialUiTextures", true);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    public static void loadConfig(ForgeConfigSpec spec, String path) {
        final CommentedFileConfig configData = CommentedFileConfig.builder(new File(path))
                .sync()
                .autosave()
                .writingMode(WritingMode.REPLACE)
                .build();
        configData.load();
        spec.setConfig(configData);
    }
}
