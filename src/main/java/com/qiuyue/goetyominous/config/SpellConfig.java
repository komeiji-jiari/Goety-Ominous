package com.qiuyue.goetyominous.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.common.ForgeConfigSpec;

import java.io.File;

public class SpellConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Integer> AcidPoolSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> AcidPoolCastDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> AcidPoolCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Double> AcidPoolBaseDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> AcidPoolBaseDuration;
    public static final ForgeConfigSpec.ConfigValue<Double> AcidPoolRadius;
    public static final ForgeConfigSpec.ConfigValue<Integer> BrainEaterDrainPerSecond;
    public static final ForgeConfigSpec.ConfigValue<Integer> BrainEaterSoulsPerDrain;
    public static final ForgeConfigSpec.ConfigValue<Integer> PoisonBallCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> PoisonBallCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Double> PoisonBallDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachCastDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenCastDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> BreezeCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> BreezeDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> BreezeSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> BreezeCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> ScorchSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> ScorchCastDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> ScorchSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> ScorchCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> BroodSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> BroodSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> BroodCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> SpiderCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> SpiderDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> SpiderCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> SpiderSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> RedstoneCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> RedstoneDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> RedstoneCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> RedstoneSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> RedstoneCubeLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> HauntSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> HauntMaxCastTime;
    public static final ForgeConfigSpec.ConfigValue<Integer> HauntCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> HauntSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> HauntLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> SoulStarSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> SoulStarCastDuration;
    public static final ForgeConfigSpec.ConfigValue<Double> SoulStarDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> SoulStarSoulGain;
    public static final ForgeConfigSpec.ConfigValue<Integer> SoulBombSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Double> SoulBombDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> SoulBombUses;
    public static final ForgeConfigSpec.ConfigValue<Integer> SoulBombCooldown;
    public static final ForgeConfigSpec.ConfigValue<Integer> SharpSoulBoltSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Double> SharpSoulBoltDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> SharpSoulBoltUses;
    public static final ForgeConfigSpec.ConfigValue<Integer> SharpSoulBoltCooldown;
    public static final ForgeConfigSpec.ConfigValue<Integer> AbyssBreathSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> AbyssBreathCooldown;
    public static final ForgeConfigSpec.ConfigValue<Double> AbyssBreathDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> AbyssBreathDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> KillerSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> KillerCoolDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> KillerSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> KillerMaxCastTime;
    public static final ForgeConfigSpec.ConfigValue<Integer> CreeperSoulCost;
    public static final ForgeConfigSpec.ConfigValue<Integer> CreeperCastDuration;
    public static final ForgeConfigSpec.ConfigValue<Integer> CreeperSummonDown;
    public static final ForgeConfigSpec.ConfigValue<Integer> CreeperCoolDown;

    static {
        BUILDER.push("Spells");
        BUILDER.push("Acid Pool Spell");
        AcidPoolSoulCost = BUILDER.comment("Soul cost of Acid Pool spell (Default: 24)")
                .defineInRange("acidPoolSoulCost", 24, 1, 100);
        AcidPoolCastDuration = BUILDER.comment("Cast duration of Acid Pool spell in ticks (Default: 60)")
                .defineInRange("acidPoolCastDuration", 60, 0, 500);
        AcidPoolCoolDown = BUILDER.comment("Cooldown of Acid Pool spell in ticks (Default: 200)")
                .defineInRange("acidPoolCoolDown", 200, 0, 5000);
        AcidPoolBaseDamage = BUILDER.comment("Base damage of Acid Pool per hit (Default: 5.0)")
                .defineInRange("acidPoolBaseDamage", 5.0D, 0.0D, 1000.0D);
        AcidPoolBaseDuration = BUILDER.comment("Base lifespan of Acid Pool in ticks (Default: 80)")
                .defineInRange("acidPoolBaseDuration", 80, 1, 20000);
        AcidPoolRadius = BUILDER.comment("Radius of Acid Pool (Default: 1.0)")
                .defineInRange("acidPoolRadius", 1.0D, 0.5D, 16.0D);
        BUILDER.pop();
        BUILDER.push("Brain Eater Spell");
        BrainEaterDrainPerSecond = BUILDER.comment("Experience drained per second while channeling (Default: 10)")
                .defineInRange("brainEaterDrainPerSecond", 10, 1, 1000);
        BrainEaterSoulsPerDrain = BUILDER.comment("Souls gained per drain (Default: 100)")
                .defineInRange("brainEaterSoulsPerDrain", 100, 1, 100000);
        BUILDER.pop();
        BUILDER.push("Poison Ball Spell");
        PoisonBallCost = BUILDER.comment("Soul cost of Poison Ball spell (Default: 8)")
                .defineInRange("poisonBallCost", 8, 1, 100);
        PoisonBallCoolDown = BUILDER.comment("Cooldown of Poison Ball (Default: 20)")
                .defineInRange("poisonBallCoolDown", 20, 0, 5000);
        PoisonBallDamage = BUILDER.comment("Base damage of Poison Ball (Default: 5.0)")
                .defineInRange("poisonBallDamage", 5.0, 1.0, 1000.0);
        BUILDER.pop();
        BUILDER.push("Urbhadhach Spell");
        UrbhadhachSoulCost = BUILDER.comment("Soul cost of Urbhadhach Servant spell (Default: 48)")
                .defineInRange("urbhadhachSoulCost", 48, 1, 100);
        UrbhadhachCastDuration = BUILDER.comment("Cast duration of Urbhadhach Servant spell in ticks (Default: 60)")
                .defineInRange("urbhadhachCastDuration", 60, 0, 500);
        UrbhadhachSummonDown = BUILDER.comment("Summon down duration of Urbhadhach Servant spell in ticks (Default: 200)")
                .defineInRange("urbhadhachSummonDown", 200, 0, 5000);
        UrbhadhachCoolDown = BUILDER.comment("Cooldown of Urbhadhach Servant spell in ticks (Default: 300)")
                .defineInRange("urbhadhachCoolDown", 300, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Rigid Spell");
        DredenSoulCost = BUILDER.comment("Soul cost of Dreden Servant spell (Default: 24)")
                .defineInRange("dredenSoulCost", 24, 1, 100);
        DredenCastDuration = BUILDER.comment("Cast duration of Dreden Servant spell in ticks (Default: 80)")
                .defineInRange("dredenCastDuration", 80, 0, 500);
        DredenSummonDown = BUILDER.comment("Summon down duration of Dreden Servant spell in ticks (Default: 300)")
                .defineInRange("dredenSummonDown", 300, 0, 5000);
        DredenCoolDown = BUILDER.comment("Cooldown of Dreden Servant spell in ticks (Default: 120)")
                .defineInRange("dredenCoolDown", 120, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Breeze Spell");
        BreezeCost = BUILDER.comment("Soul cost of Breeze Servant spell (Default: 16)")
                .defineInRange("breezeSoulCost", 16, 1, 100);
        BreezeDuration = BUILDER.comment("Cast duration of Breeze Servant spell in ticks (Default: 100)")
                .defineInRange("breezeCastDuration", 100, 0, 500);
        BreezeSummonDown = BUILDER.comment("Summon down duration of Breeze Servant spell in ticks (Default: 400)")
                .defineInRange("breezeSummonDown", 400, 0, 5000);
        BreezeCoolDown = BUILDER.comment("Cooldown of Breeze Servant spell in ticks (Default: 200)")
                .defineInRange("breezeCoolDown", 200, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Scorch Spell");
        ScorchSoulCost = BUILDER.comment("Soul cost of Scorch spell (Default: 18)")
                .defineInRange("scorchSoulCost", 18, 1, 100);
        ScorchCastDuration = BUILDER.comment("Cast duration of Scorch spell in ticks (Default: 40)")
                .defineInRange("scorchCastDuration", 40, 0, 500);
        ScorchSummonDown = BUILDER.comment("Summon down duration of Scorch spell in ticks (Default: 80)")
                .defineInRange("scorchSummonDown", 80, 0, 5000);
        ScorchCoolDown = BUILDER.comment("Cooldown of Scorch spell in ticks (Default: 100)")
                .defineInRange("scorchCoolDown", 100, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Brood Spell");
        BroodSoulCost = BUILDER.comment("Soul cost of Brood spell (Default: 100)")
                .defineInRange("broodSoulCost", 100, 1, 100);
        BroodSummonDown = BUILDER.comment("Summon down duration of Brood spell in ticks (Default: 300)")
                .defineInRange("broodSummonDown", 300, 0, 5000);
        BroodCoolDown = BUILDER.comment("Cooldown of Brood spell in ticks (Default: 1000)")
                .defineInRange("broodCoolDown", 1000, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Spider Spell");
        SpiderCost = BUILDER.comment("Soul cost of Spider spell (Default: 8)")
                .defineInRange("spiderCost", 8, 1, 100);
        SpiderDuration = BUILDER.comment("Cast duration of Spider spell in ticks (Default: 20)")
                .defineInRange("spiderDuration", 20, 0, 500);
        SpiderCoolDown = BUILDER.comment("Cooldown of Spider spell in ticks (Default: 100)")
                .defineInRange("spiderCoolDown", 100, 0, 5000);
        SpiderSummonDown = BUILDER.comment("Summon down duration of Spider spell in ticks (Default: 80)")
                .defineInRange("spiderSummonDown", 80, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Redstone Spell");
        RedstoneCost = BUILDER.comment("Soul cost of Redstone Cube spell (Default: 10)")
                .defineInRange("redstoneCost", 10, 1, 100);
        RedstoneDuration = BUILDER.comment("Cast duration of Redstone Cube spell in ticks (Default: 20)")
                .defineInRange("redstoneDuration", 20, 0, 500);
        RedstoneCoolDown = BUILDER.comment("Cooldown of Redstone Cube spell in ticks (Default: 100)")
                .defineInRange("redstoneCoolDown", 100, 0, 5000);
        RedstoneSummonDown = BUILDER.comment("Summon down duration of Redstone Cube spell in ticks (Default: 80)")
                .defineInRange("redstoneSummonDown", 80, 0, 5000);
        RedstoneCubeLimit = BUILDER.comment("Max number of Redstone Cubes summoned (Default: 16)")
                .defineInRange("redstoneCubeLimit", 16, 1, 100);
        BUILDER.pop();
        BUILDER.push("Haunt Spell");
        HauntSoulCost = BUILDER.comment("Soul cost of Haunt spell (Default: 4)")
                .defineInRange("hauntCost", 4, 0, Integer.MAX_VALUE);
        HauntCoolDown = BUILDER.comment("Cooldown of Haunt spell in ticks (Default: 200)")
                .defineInRange("hauntCoolDown", 200, 0, 72000);
        HauntSummonDown = BUILDER.comment("Summon down duration of Haunt spell for a full cast in ticks (Default: 200)")
                .defineInRange("hauntSummonDown", 200, 0, 72000);
        HauntMaxCastTime = BUILDER.comment("Maximum channel time of Haunt spell in ticks (Default: 150, five summons at 1.5s intervals)")
                .defineInRange("hauntMaxCastTime", 150, 40, 72000);
        HauntLimit = BUILDER.comment("Max number of Haunt summoned (Default: 32)")
                .defineInRange("hauntLimit", 32, 1, 100);
        BUILDER.pop();
        BUILDER.push("Soul Star Spell");
        SoulStarSoulCost = BUILDER.comment("Soul cost of Soul Star spell (Default: 32)")
                .defineInRange("soulStarCost", 32, 1, 100);
        SoulStarCastDuration = BUILDER.comment("Cast duration of Soul Star (Default: 100)")
                .defineInRange("soulStarCastDuration", 100, 0, 5000);
        SoulStarDamage = BUILDER.comment("Base damage of Soul Star (Default: 8.0)")
                .defineInRange("soulStarDamage", 8.0, 1.0, 1000.0);
        SoulStarSoulGain = BUILDER.comment("Souls gained per Soul Eater level when Soul Star hits a soul-bearing target (Default: 1)")
                .defineInRange("soulStarSoulGain", 1, 0, 1000);
        BUILDER.pop();
        BUILDER.push("Soul Bomb Spell");
        SoulBombSoulCost = BUILDER.comment("Soul cost of Soul Bomb spell (Default: 10)")
                .defineInRange("soulBombSoulCost", 10, 1, 100);
        SoulBombDamage = BUILDER.comment("Base damage of Soul Bomb (Default: 12.0)")
                .defineInRange("soulBombDamage", 12.0D, 0.0D, 1000.0D);
        SoulBombUses = BUILDER.comment("Number of casts before cooldown (Default: 3)")
                .defineInRange("soulBombUses", 3, 1, 100);
        SoulBombCooldown = BUILDER.comment("Cooldown after all casts are used, in ticks (Default: 200)")
                .defineInRange("soulBombCooldown", 200, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Sharp Soul Bolt Spell");
        SharpSoulBoltSoulCost = BUILDER.comment("Soul cost of Sharp Soul Bolt spell (Default: 8)")
                .defineInRange("sharpSoulBoltSoulCost", 8, 1, 100);
        SharpSoulBoltDamage = BUILDER.comment("Base damage of Sharp Soul Bolt (Default: 18.0)")
                .defineInRange("sharpSoulBoltDamage", 18.0D, 0.0D, 1000.0D);
        SharpSoulBoltUses = BUILDER.comment("Number of casts before cooldown (Default: 5)")
                .defineInRange("sharpSoulBoltUses", 5, 1, 100);
        SharpSoulBoltCooldown = BUILDER.comment("Cooldown after all casts are used, in ticks (Default: 100)")
                .defineInRange("sharpSoulBoltCooldown", 100, 0, 5000);
        BUILDER.pop();
        BUILDER.push("Abyss Breath Spell");
        AbyssBreathSoulCost = BUILDER.comment("Soul cost of Abyss Breath per second (Default: 2)")
                .defineInRange("abyssBreathSoulCost", 2, 1, 100);
        AbyssBreathCooldown = BUILDER.comment("Cooldown of Abyss Breath in ticks (Default: 100)")
                .defineInRange("abyssBreathCooldown", 100, 0, 5000);
        AbyssBreathDamage = BUILDER.comment("Damage per Abyss Breath hit (Default: 1.0)")
                .defineInRange("abyssBreathDamage", 1.0, 0.0, Double.MAX_VALUE);
        AbyssBreathDuration = BUILDER.comment("Breath duration of Abyss Breath (Default: 100)")
                .defineInRange("abyssBreathDuration", 100, 0, 1000);
        BUILDER.pop();
        BUILDER.push("Killer Spell");
        KillerSoulCost = BUILDER.comment("Soul cost of Killer spell (Default: 8)")
                .defineInRange("killerSoulCost", 8, 0, Integer.MAX_VALUE);
        KillerCoolDown = BUILDER.comment("Cooldown of Killer spell in ticks (Default: 400)")
                .defineInRange("killerCoolDown", 400, 0, 72000);
        KillerSummonDown = BUILDER.comment("Summon down duration of Killer spell for a full cast in ticks (Default: 200)")
                .defineInRange("killerSummonDown", 200, 0, 72000);
        KillerMaxCastTime = BUILDER.comment("Maximum channel time of Killer spell in ticks (Default: 200, five summons at 2s intervals)")
                .defineInRange("killerMaxCastTime", 200, 40, 72000);
        BUILDER.pop();
        BUILDER.push("Creeper Spell");
        CreeperSoulCost = BUILDER.comment("Soul cost of Creeper Servant spell (Default: 24)")
                .defineInRange("creeperSoulCost", 24, 1, 100);
        CreeperCastDuration = BUILDER.comment("Cast duration of Creeper Servant spell in ticks (Default: 80)")
                .defineInRange("creeperCastDuration", 80, 0, 500);
        CreeperSummonDown = BUILDER.comment("Summon down duration of Creeper Servant spell in ticks (Default: 300)")
                .defineInRange("creeperSummonDown", 300, 0, 5000);
        CreeperCoolDown = BUILDER.comment("Cooldown of Creeper Servant spell in ticks (Default: 120)")
                .defineInRange("creeperCoolDown", 120, 0, 5000);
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
