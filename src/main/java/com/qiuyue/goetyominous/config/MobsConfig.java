package com.qiuyue.goetyominous.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.common.ForgeConfigSpec;

import java.io.File;

public class MobsConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Integer> ShamanServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> WargLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> BreezeServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> HurricaneServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Boolean> HurricaneServantCore;
    public static final ForgeConfigSpec.ConfigValue<Boolean> WarBoarArmorDrop;
    public static final ForgeConfigSpec.ConfigValue<Integer> CerberusLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> DarkLlamaServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> KillerBunnyServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> WarBoarLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> HeresiarchServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> GraveColossusLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> CreeperServantLimit;
    public static final ForgeConfigSpec.ConfigValue<Boolean> LeapkelpMoistness;
    public static final ForgeConfigSpec.ConfigValue<Boolean> ApostleSpawnDisciple;
    public static final ForgeConfigSpec.ConfigValue<Boolean> HeresiarchHysteriaEnabled;
    public static final ForgeConfigSpec.ConfigValue<Boolean> CultistSpread;
    public static final ForgeConfigSpec.ConfigValue<Integer> ChannellerMaxStealHealth;
    public static final ForgeConfigSpec.ConfigValue<Boolean> CultistPatrol;
    public static final ForgeConfigSpec.ConfigValue<Integer> CultistPatrolInterval;
    public static final ForgeConfigSpec.ConfigValue<Boolean> MonolithConversionEnabled;
    public static final ForgeConfigSpec.ConfigValue<Integer> MonolithConversionTime;
    public static final ForgeConfigSpec.ConfigValue<Integer> BeldamSpawnWeight;
    public static final ForgeConfigSpec.ConfigValue<Integer> BeldamSpawnMinCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> BeldamSpawnMaxCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> FanaticSpawnWeight;
    public static final ForgeConfigSpec.ConfigValue<Integer> FanaticSpawnMinCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> FanaticSpawnMaxCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> ZealotSpawnWeight;
    public static final ForgeConfigSpec.ConfigValue<Integer> ZealotSpawnMinCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> ZealotSpawnMaxCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachSpawnWeight;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachSpawnMinCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> UrbhadhachSpawnMaxCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenSpawnWeight;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenSpawnMinCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> DredenSpawnMaxCount;
    public static final ForgeConfigSpec.ConfigValue<Integer> PiglinServantBabyGrowthTime;
    public static final ForgeConfigSpec.ConfigValue<Integer> PiglinServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> PiglinBruteServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> StrongPiglinBruteServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> BastionGuardServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> PiglinForgerServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> PiglinServantRangedEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> PiglinHunterServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> StrongPiglinHunterServantEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> FungusThrowerEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Integer> WarBoarEvolutionDamage;
    public static final ForgeConfigSpec.ConfigValue<Boolean> PiglinServantCollectLoot;
    public static final ForgeConfigSpec.ConfigValue<Boolean> RaidCaptainDropsOminousBottle;
    public static final ForgeConfigSpec.ConfigValue<Boolean> RaidOmen;
    public static final ForgeConfigSpec.ConfigValue<Boolean> ProtectTrialChambers;
    public static final ForgeConfigSpec.ConfigValue<Integer> CultStatueBindLimit;
    public static final ForgeConfigSpec.ConfigValue<Integer> CultStatueReviveCost;
    public static final ForgeConfigSpec.ConfigValue<Boolean> GrimMonarchBossBar;
    public static final ForgeConfigSpec.ConfigValue<Boolean> GrimMonarchAntiHeal;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchAntiHealThreshold;
    public static final ForgeConfigSpec.ConfigValue<Double> MaverickDarkLlamaLeashChance;
    public static final ForgeConfigSpec.ConfigValue<Double> MaverickDarkLlamaRideChance;
    public static final ForgeConfigSpec.ConfigValue<Boolean> LavaChickenJoinWorld;

    static {
        BUILDER.push("Servant Limits");
        ShamanServantLimit = BUILDER
                .comment("Maximum number of Piglin Shaman Servants that an individual player can have in total (Default: 2)")
                .defineInRange("shamanServantLimit", 2, 0, 100);
        WargLimit = BUILDER
                .comment("Maximum number of Wargs that can be summoned (Default: 3)")
                .defineInRange("wargLimit", 3, 1, 100);
        BreezeServantLimit = BUILDER
                .comment("Maximum number of Breeze Servants that can be summoned (Default: 16)")
                .defineInRange("breezeServantLimit", 16, 1, 100);
        HurricaneServantLimit = BUILDER
                .comment("Number of Hurricane Servants that an individual player can have in total (Default: 3)")
                .defineInRange("hurricaneServantLimit", 3, 1, 100);
        CerberusLimit = BUILDER
                .comment("The maximum number of living Cerberuses owned by one player (Default: 1)")
                .defineInRange("cerberusLimit", 1, 0, 100);
        UrbhadhachServantLimit = BUILDER
                .comment("Maximum number of Urbhadhach Servants that can be summoned (Default: 8)")
                .defineInRange("urbhadhachServantLimit", 8, 1, 100);
        HeresiarchServantLimit = BUILDER
                .comment("Maximum number of Heresiarch Servants that can be summoned (Default: 3)")
                .defineInRange("heresiarchServantLimit", 3, 1, 100);
        DarkLlamaServantLimit = BUILDER
                .comment("Maximum number of Dark Llama Servants that an individual player can have in total (Default: 16)")
                .defineInRange("darkLlamaServantLimit", 16, 1, 100);
        KillerBunnyServantLimit = BUILDER
                .comment("Maximum number of Killer Bunny Servants that an individual player can have in total (Default: 32)")
                .defineInRange("killerBunnyServantLimit", 32, 1, 100);
        WarBoarLimit = BUILDER
                .comment("Maximum number of War Boars that an individual player can have in total (Default: 6)")
                .defineInRange("warBoarLimit", 6, 1, 100);
        GraveColossusLimit = BUILDER
                .comment("Maximum number of Grave Colossi that an individual player can have in total (Default: 2)")
                .defineInRange("graveColossusLimit", 2, 0, 100);
        CreeperServantLimit = BUILDER
                .comment("Maximum number of Creeper Servants that an individual player can have in total (Default: 16)")
                .defineInRange("creeperServantLimit", 16, 1, 100);
        BUILDER.pop();
        BUILDER.push("Servants");
        HeresiarchHysteriaEnabled = BUILDER
                .comment("Whether Heresiarch Servants can apply Hysteria effect to nearby cultist servants (Default: true)")
                .define("heresiarchHysteriaEnabled", true);
        ChannellerMaxStealHealth = BUILDER
                .comment("Maximum health for mobs that Channeller can steal/control (Default: 40)")
                .defineInRange("channellerMaxStealHealth", 40, 1, 1000);
        PiglinServantBabyGrowthTime = BUILDER.comment("How many ticks it takes for a baby Piglin Servant to grow up, Default: 12000 (10 minutes)")
                .defineInRange("piglinServantBabyGrowthTime", 12000, 1, Integer.MAX_VALUE);
        PiglinServantEvolutionDamage = BUILDER
                .comment("How much melee damage a Piglin Servant needs to evolve into a Brute, Default: 100")
                .defineInRange("piglinServantEvolutionDamage", 100, 1, Integer.MAX_VALUE);
        PiglinBruteServantEvolutionDamage = BUILDER
                .comment("How much melee damage a Brute needs to evolve into Strong, Default: 180")
                .defineInRange("piglinBruteServantEvolutionDamage", 180, 1, Integer.MAX_VALUE);
        StrongPiglinBruteServantEvolutionDamage = BUILDER
                .comment("How much melee damage a Strong Brute needs to evolve into Elite, Default: 260")
                .defineInRange("strongPiglinBruteServantEvolutionDamage", 260, 1, Integer.MAX_VALUE);
        BastionGuardServantEvolutionDamage = BUILDER
                .comment("How much melee damage a Firebrand-wielding piglin brute needs to evolve into a Bastion Guard, Default: 320")
                .defineInRange("bastionGuardServantEvolutionDamage", 320, 1, Integer.MAX_VALUE);
        PiglinForgerServantEvolutionDamage = BUILDER
                .comment("How much melee damage a Hammer-wielding Piglin Servant needs to evolve into a Piglin Forger, Default: 60")
                .defineInRange("piglinForgerServantEvolutionDamage", 60, 1, Integer.MAX_VALUE);
        PiglinServantRangedEvolutionDamage = BUILDER
                .comment("How much ranged damage a Piglin Servant needs to evolve into a Hunter, Default: 60")
                .defineInRange("piglinServantRangedEvolutionDamage", 60, 1, Integer.MAX_VALUE);
        PiglinHunterServantEvolutionDamage = BUILDER
                .comment("How much ranged damage a Hunter needs to evolve into Strong, Default: 80")
                .defineInRange("piglinHunterServantEvolutionDamage", 80, 1, Integer.MAX_VALUE);
        StrongPiglinHunterServantEvolutionDamage = BUILDER
                .comment("How much ranged damage a Strong Hunter needs to evolve into Elite, Default: 160")
                .defineInRange("strongPiglinHunterServantEvolutionDamage", 160, 1, Integer.MAX_VALUE);
        FungusThrowerEvolutionDamage = BUILDER
                .comment("How much ranged damage a Fungus Thrower needs to evolve into Elite, Default: 120")
                .defineInRange("fungusThrowerEvolutionDamage", 120, 1, Integer.MAX_VALUE);
        WarBoarEvolutionDamage = BUILDER
                .comment("How much damage a Hoglin Servant needs to deal to ascend into a War Boar, Default: 200")
                .defineInRange("warBoarEvolutionDamage", 200, 1, Integer.MAX_VALUE);
        PiglinServantCollectLoot = BUILDER
                .comment("Whether Piglin Servants will instantly store drops from their kills into their inventory, before throwing them back to their owner or store them in bounded chest, Default: true")
                .define("piglinServantCollectLoot", true);
        HurricaneServantCore = BUILDER
                .comment("Whether owned Hurricane Servants drop Hurricane Cores, Default: true")
                .define("hurricaneServantCore", true);
        WarBoarArmorDrop = BUILDER
                .comment("Whether armored War Boars owned by players will drop their armor, Default: true")
                .define("warBoarArmorDrop", true);
        LeapkelpMoistness = BUILDER.comment("Whether Leapkelp Servants have a moistness meter; when false they never dry out (Default: true)")
                .define("leapkelpMoistness", true);
        BUILDER.pop();
        BUILDER.push("Mechanics");
        ApostleSpawnDisciple = BUILDER
                .comment("Whether Apostles spawn with Disciple servants in the Nether Sabbath Ritual (Default: false)")
                .define("apostleSpawnDisciple", false);
        CultistSpread = BUILDER
                .comment("Whether Villagers are able to become secret Cultists (Default: true)")
                .define("cultistSpread", true);
        CultistPatrol = BUILDER
                .comment("Whether AbstractGOCultists can spawn in night patrols near players (Default: true)")
                .define("cultistPatrol", true);
        CultistPatrolInterval = BUILDER
                .comment("Ticks between cultist patrol spawn attempts (Default: 18000)")
                .defineInRange("cultistPatrolInterval", 18000, 1200, 72000);
        MonolithConversionEnabled = BUILDER
                .comment("Whether Obsidian Monolith can convert nearby villagers/witches/wandering traders into cultists (Default: true)")
                .define("monolithConversionEnabled", true);
        MonolithConversionTime = BUILDER
                .comment("How many seconds it takes for a villager to be converted near an Obsidian Monolith (Default: 300)")
                .defineInRange("monolithConversionTime", 300, 10, 3600);
        BeldamSpawnWeight = BUILDER
                .comment("Natural spawn weight for Beldam (0 to disable, Default: 5)")
                .defineInRange("beldamSpawnWeight", 5, 0, 100);
        BeldamSpawnMinCount = BUILDER
                .comment("Minimum group size for Beldam natural spawn (Default: 1)")
                .defineInRange("beldamSpawnMinCount", 1, 1, 10);
        BeldamSpawnMaxCount = BUILDER
                .comment("Maximum group size for Beldam natural spawn (Default: 1)")
                .defineInRange("beldamSpawnMaxCount", 1, 1, 10);
        FanaticSpawnWeight = BUILDER
                .comment("Natural spawn weight for Fanatic (0 to disable, Default: 10)")
                .defineInRange("fanaticSpawnWeight", 10, 0, 100);
        FanaticSpawnMinCount = BUILDER
                .comment("Minimum group size for Fanatic natural spawn (Default: 1)")
                .defineInRange("fanaticSpawnMinCount", 1, 1, 10);
        FanaticSpawnMaxCount = BUILDER
                .comment("Maximum group size for Fanatic natural spawn (Default: 4)")
                .defineInRange("fanaticSpawnMaxCount", 4, 1, 10);
        ZealotSpawnWeight = BUILDER
                .comment("Natural spawn weight for Zealot (0 to disable, Default: 7)")
                .defineInRange("zealotSpawnWeight", 7, 0, 100);
        ZealotSpawnMinCount = BUILDER
                .comment("Minimum group size for Zealot natural spawn (Default: 1)")
                .defineInRange("zealotSpawnMinCount", 1, 1, 10);
        ZealotSpawnMaxCount = BUILDER
                .comment("Maximum group size for Zealot natural spawn (Default: 2)")
                .defineInRange("zealotSpawnMaxCount", 2, 1, 10);
        UrbhadhachSpawnWeight = BUILDER
                .comment("Natural spawn weight for Urbhadhach (0 to disable, Default: 12)")
                .defineInRange("urbhadhachSpawnWeight", 12, 0, 100);
        UrbhadhachSpawnMinCount = BUILDER
                .comment("Minimum group size for Urbhadhach natural spawn (Default: 1)")
                .defineInRange("urbhadhachSpawnMinCount", 1, 1, 10);
        UrbhadhachSpawnMaxCount = BUILDER
                .comment("Maximum group size for Urbhadhach natural spawn (Default: 1)")
                .defineInRange("urbhadhachSpawnMaxCount", 1, 1, 10);
        DredenSpawnWeight = BUILDER.comment("Spawn weight of Dreden in snowy biomes (Default: 16)")
                .defineInRange("dredenSpawnWeight", 16, 0, Integer.MAX_VALUE);
        DredenSpawnMinCount = BUILDER.comment("Dreden spawn pack min (Default: 1)")
                .defineInRange("dredenSpawnMinCount", 1, 1, 10);
        DredenSpawnMaxCount = BUILDER.comment("Dreden spawn pack max (Default: 2)")
                .defineInRange("dredenSpawnMaxCount", 2, 1, 10);
        RaidCaptainDropsOminousBottle = BUILDER
                .comment("Whether raid captains not in a raid drop an Ominous Bottle (I-V, equal chance) on death instead of giving Bad Omen (Default: true)")
                .define("trialCaptainDropsOminousBottle", true);
        RaidOmen = BUILDER
                .comment("Whether Bad Omen becomes a 30-second Raid Omen in a village and starts the raid when it expires, as in 1.21. When false, the 1.20 behavior is kept (Default: true)")
                .define("raidOmen", true);
        ProtectTrialChambers = BUILDER
                .comment("Whether trial chamber structures are protected from worldgen features replacing their solid blocks (Default: true)")
                .define("protectTrialChambers", true);
        BUILDER.pop();
        BUILDER.push("Cult Statue");
        CultStatueBindLimit = BUILDER
                .comment("Maximum number of Piglin Servants a Cult Statue can bind (Default: 12)")
                .defineInRange("cultStatueBindLimit", 12, 0, Integer.MAX_VALUE);
        CultStatueReviveCost = BUILDER
                .comment("Soul Energy required to revive a bound Piglin Servant (Default: 500)")
                .defineInRange("cultStatueReviveCost", 500, 0, Integer.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Grim Monarch");
        GrimMonarchBossBar = BUILDER
                .comment("Whether the Grim Monarch shows a boss bar (Default: true)")
                .define("grimMonarchBossBar", true);
        GrimMonarchAntiHeal = BUILDER
                .comment("Whether successful Grim Monarch hits prevent mobs from healing for 20 seconds (Default: false)")
                .define("grimMonarchAntiHeal", false);
        GrimMonarchAntiHealThreshold = BUILDER
                .comment("Anti-heal only applies to mobs whose max health is above this value (Default: 600)")
                .defineInRange("grimMonarchAntiHealThreshold", 600.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Maverick Dark Llamas");
        MaverickDarkLlamaLeashChance = BUILDER
                .comment("Chance for a naturally spawned surface Maverick to be leashed to 1-3 Dark Llamas (Default: 0.15)")
                .defineInRange("maverickDarkLlamaLeashChance", 0.15D, 0.0D, 1.0D);
        MaverickDarkLlamaRideChance = BUILDER
                .comment("Chance for a naturally spawned surface Maverick to ride one Dark Llama; only checked when the leash variant does not trigger (Default: 0.10)")
                .defineInRange("maverickDarkLlamaRideChance", 0.10D, 0.0D, 1.0D);
        BUILDER.pop();
        BUILDER.push("Easter Eggs");
        LavaChickenJoinWorld = BUILDER
                .comment("Allows 'Lava Chicken, The Sanguine Raptor' to join the world. SEVERE WARNING: this easter egg is extremely destructive (Default: false)")
                .define("lavaChickenJoinWorld", false);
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
