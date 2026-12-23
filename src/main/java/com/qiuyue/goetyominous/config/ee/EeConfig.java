package com.qiuyue.goetyominous.config.ee;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.common.ForgeConfigSpec;

import java.io.File;

public class EeConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Integer> PuffCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> PuffDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> PuffSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> PuffCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Double> PuffBugServantAttackDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PuffBugServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> BoofloServantAttackDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> BoofloServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Integer> PuffBugServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> BoofloServantLimit;

    static {
        BUILDER.push("Servants Attributes");
        BUILDER.push("Puff Bug Servant");
        PuffBugServantAttackDamage = BUILDER.comment("How much Attack Damage Puff Bug Servants have, Default: 5.0 (matches Endergetic Expansion Puff Bug)")
                .defineInRange("puffBugServantAttackDamage", 5.0, 0.0, Double.MAX_VALUE);
        PuffBugServantArmor = BUILDER.comment("How much natural Armor Puff Bug Servants have, Default: 0.0 (matches Endergetic Expansion Puff Bug)")
                .defineInRange("puffBugServantArmor", 0.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Booflo Servant");
        BoofloServantAttackDamage = BUILDER.comment("How much Attack Damage Booflo Servants have, Default: 7.0 (matches Endergetic Expansion Booflo)")
                .defineInRange("boofloServantAttackDamage", 7.0, 0.0, Double.MAX_VALUE);
        BoofloServantArmor = BUILDER.comment("How much natural Armor Booflo Servants have, Default: 4.0 (matches Endergetic Expansion Booflo)")
                .defineInRange("boofloServantArmor", 4.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.pop();
        BUILDER.push("Servant Limits");
        PuffBugServantLimit = BUILDER
                .comment("Maximum number of Puff Bug Servants that can be summoned (Default: 16)")
                .defineInRange("puffBugServantLimit", 16, 1, 100);
        BoofloServantLimit = BUILDER
                .comment("Maximum number of Booflo Servants that can be summoned (Default: 4)")
                .defineInRange("boofloServantLimit", 4, 1, 100);
        BUILDER.pop();
        BUILDER.push("Spells");
        BUILDER.push("Puff Spell");
        PuffCost = BUILDER.comment("Soul cost of Puff spell (Default: 10)")
                .defineInRange("puffSoulCost", 10, 1, 100);
        PuffDuration = BUILDER.comment("Cast duration of Puff spell in ticks (Default: 40)")
                .defineInRange("puffCastDuration", 40, 0, 500);
        PuffSummonDown = BUILDER.comment("Summon down duration of Puff spell in ticks (Default: 60)")
                .defineInRange("puffSummonDown", 60, 0, 5000);
        PuffCoolDown = BUILDER.comment("Cooldown of Puff spell in ticks (Default: 100)")
                .defineInRange("puffCoolDown", 100, 0, 5000);
        BUILDER.pop();
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    public static void loadConfig(ForgeConfigSpec config, String path) {
        final CommentedFileConfig file = CommentedFileConfig.builder(new File(path))
                .sync()
                .autosave()
                .writingMode(WritingMode.REPLACE)
                .build();
        file.load();
        config.setConfig(file);
    }
}
