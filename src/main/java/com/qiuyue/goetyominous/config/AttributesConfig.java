package com.qiuyue.goetyominous.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.common.ForgeConfigSpec;

import java.io.File;

public class AttributesConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Double> BreezeHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> BreezeArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> BreezeRangeDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> DarkLlamaServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> DarkLlamaServantMinHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> DarkLlamaServantMaxHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> KillerBunnyServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> KillerBunnyServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> KillerBunnyServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> HurricaneHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> HurricaneArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> HurricanePunchDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> HurricaneSmashDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> HurricaneCycloneDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> MiredHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> MiredDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> MiredArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> BoggedHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> BoggedArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> BoggedDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> BoggedRangeDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> WargHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> WargArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> WargDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> CerberusHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> CerberusArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> CerberusDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> DredenHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> DredenDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> SunkenNecromancerHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> SunkenNecromancerArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> SunkenNecromancerDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> StormNecromancerHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> StormNecromancerArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> StormNecromancerDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> ReturnedHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ReturnedArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> AgonyHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> AgonyDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> BeldamHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ZealotHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> FanaticHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> FanaticDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> ThugHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ThugDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> MartyrHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ChannellerHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ScorchHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ScorchDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> UrbhadhachHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> UrbhadhachDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantEvolvedHealthBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantEvolvedDamageBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantEvolved2HealthBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinBruteServantEvolved2DamageBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantEvolvedHealthBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantEvolvedDamageBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantEvolved2HealthBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinHunterServantEvolved2DamageBonus;
    public static final ForgeConfigSpec.ConfigValue<Double> FungusThrowerServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> FungusThrowerServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> FungusThrowerServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonSpiderServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonSpiderServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> DiscipleHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> DiscipleArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> DiscipleDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> HeresiarchServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> HeresiarchServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> HeresiarchServantDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardToughness;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardKnockbackResistance;
    public static final ForgeConfigSpec.ConfigValue<Double> CrimsonGuardAttackKnockback;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurToughness;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurRangeDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurKnockbackResistance;
    public static final ForgeConfigSpec.ConfigValue<Double> ImperialChasseurAttackKnockback;
    public static final ForgeConfigSpec.ConfigValue<Double> PyrologerServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PyrologerServantFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> PyrologerServantAttackDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PyrologerServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinDrummerHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinDrummerArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinDrummerArmorToughness;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinDrummerFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinDrummerDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinForgerHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinForgerArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinForgerArmorToughness;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinForgerFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinForgerDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> BastionGuardServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> BastionGuardServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> BastionGuardServantArmorToughness;
    public static final ForgeConfigSpec.ConfigValue<Double> BastionGuardServantAttackDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GuzzlerServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> GuzzlerServantAttackDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> WarBoarHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> WarBoarArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> WarBoarSpeed;
    public static final ForgeConfigSpec.ConfigValue<Double> WarBoarDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinShamanHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinShamanArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinShamanDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> PiglinShamanFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchAttackDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchHPPercentDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchKnockbackResistance;
    public static final ForgeConfigSpec.IntValue GrimMonarchExperience;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchDamageCap;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchEchoHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> GrimMonarchEchoDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GraveColossusHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> GraveColossusArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> GraveColossusDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GraveColossusFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> CreeperServantHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> CreeperServantArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityHealth;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityArmor;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityFollowRange;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityHPPercentDamage;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityHurtRange;
    public static final ForgeConfigSpec.ConfigValue<Double> GaleMonstrosityDamageCap;

    static {
        BUILDER.push("Servants Attributes");
        BUILDER.push("Breeze Servant");
        BreezeHealth = BUILDER.comment("How much Max Health Breezes have, Default: 30.0")
                .defineInRange("breezeHealth", 30.0, 1.0, Double.MAX_VALUE);
        BreezeArmor = BUILDER.comment("How much natural Armor Breezes have, Default: 0.0")
                .defineInRange("breezeArmor", 0.0, 0.0, Double.MAX_VALUE);
        BreezeRangeDamage = BUILDER.comment("How much damage a direct hit from a Breeze Servant's wind charge deals, Default: 3.0. Hostile Breezes keep vanilla's flat 1.0 direct hit; this value only feeds their ATTACK_DAMAGE attribute.")
                .defineInRange("breezeRangeDamage", 3.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Hurricane Servant");
        HurricaneHealth = BUILDER.comment("How much Max Health Hurricanes have, Default: 110.0")
                .defineInRange("hurricaneHealth", 110.0, 1.0, Double.MAX_VALUE);
        HurricaneArmor = BUILDER.comment("How much natural Armor Hurricanes have, Default: 0.0")
                .defineInRange("hurricaneArmor", 0.0, 0.0, Double.MAX_VALUE);
        HurricanePunchDamage = BUILDER.comment("How much damage the Hurricane's Zoom-Punch deals, Default: 15.0")
                .defineInRange("hurricanePunchDamage", 15.0, 1.0, Double.MAX_VALUE);
        HurricaneSmashDamage = BUILDER.comment("How much damage the Hurricane's landing smash deals, Default: 8.0")
                .defineInRange("hurricaneSmashDamage", 8.0, 1.0, Double.MAX_VALUE);
        HurricaneCycloneDamage = BUILDER.comment("How much damage the Hurricane's cyclone deals each time it strikes, Default: 2.0")
                .defineInRange("hurricaneCycloneDamage", 2.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Mired Servant");
        MiredHealth = BUILDER.comment("How much Max Health Mired and Mired Servants have, Default: 24.0")
                .defineInRange("miredHealth", 24.0, 1.0, Double.MAX_VALUE);
        MiredDamage = BUILDER.comment("How much damage Mired and Mired Servants deal, Default: 3.0")
                .defineInRange("miredDamage", 3.0, 1.0, Double.MAX_VALUE);
        MiredArmor = BUILDER.comment("How much natural Armor Mired and Mired Servants have, Default: 6.0")
                .defineInRange("miredArmor", 6.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Bogged Servant");
        BoggedHealth = BUILDER.comment("How much Max Health Bogged and Bogged Servants have, Default: 16.0")
                .defineInRange("boggedHealth", 16.0, 1.0, Double.MAX_VALUE);
        BoggedArmor = BUILDER.comment("How much natural Armor Bogged and Bogged Servants have, Default: 0.0")
                .defineInRange("boggedArmor", 0.0, 0.0, Double.MAX_VALUE);
        BoggedDamage = BUILDER.comment("How much melee damage Bogged and Bogged Servants deal, Default: 3.0")
                .defineInRange("boggedDamage", 3.0, 0.0, Double.MAX_VALUE);
        BoggedRangeDamage = BUILDER.comment("How much damage Bogged and Bogged Servant arrows deal, Default: 2.0")
                .defineInRange("boggedRangeDamage", 2.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Warg Servant");
        WargHealth = BUILDER.comment("How much Max Health Wargs have, Default: 50.0")
                .defineInRange("wargHealth", 50.0, 1.0, Double.MAX_VALUE);
        WargArmor = BUILDER.comment("How much armor Wargs have, Default: 0.0")
                .defineInRange("wargArmor", 0.0, 0.0, Double.MAX_VALUE);
        WargDamage = BUILDER.comment("How much damage Wargs deal, Default: 8.0")
                .defineInRange("wargDamage", 8.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Cerberus Servant");
        CerberusHealth = BUILDER.comment("How much Max Health Cerberuses have, Default: 100.0")
                .defineInRange("cerberusHealth", 100.0, 1.0, Double.MAX_VALUE);
        CerberusArmor = BUILDER.comment("How much natural Armor Cerberuses have, Default: 0.0")
                .defineInRange("cerberusArmor", 0.0, 0.0, Double.MAX_VALUE);
        CerberusDamage = BUILDER.comment("How much damage Cerberus melee attacks deal, Default: 8.0")
                .defineInRange("cerberusDamage", 8.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Dreden Servant");
        DredenHealth = BUILDER.comment("How much Max Health Dredens have, Default: 30.0")
                .defineInRange("dredenHealth", 30.0, 1.0, Double.MAX_VALUE);
        DredenDamage = BUILDER.comment("How much damage Dreden deals, Default: 2.0")
                .defineInRange("dredenDamage", 2.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Sunken Necromancer Servant");
        SunkenNecromancerHealth = BUILDER.comment("How much Max Health Sunken Necromancers have, Default: 50.0")
                .defineInRange("sunkenNecromancerHealth", 50.0, 1.0, Double.MAX_VALUE);
        SunkenNecromancerArmor = BUILDER.comment("How much natural Armor Sunken Necromancers have, Default: 5.0")
                .defineInRange("sunkenNecromancerArmor", 5.0, 0.0, Double.MAX_VALUE);
        SunkenNecromancerDamage = BUILDER.comment("How much damage Sunken Necromancers deals, Default: 5.0")
                .defineInRange("sunkenNecromancerDamage", 5.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Storm Necromancer Servant");
        StormNecromancerHealth = BUILDER.comment("How much Max Health Storm Necromancers have, Default: 220.0")
                .defineInRange("stormNecromancerHealth", 220.0, 1.0, Double.MAX_VALUE);
        StormNecromancerArmor = BUILDER.comment("How much natural Armor Storm Necromancers have, Default: 4.0")
                .defineInRange("stormNecromancerArmor", 4.0, 0.0, Double.MAX_VALUE);
        StormNecromancerDamage = BUILDER.comment("How much damage Storm Necromancers deals, Default: 3.0")
                .defineInRange("stormNecromancerDamage", 3.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Returned Servant");
        ReturnedHealth = BUILDER.comment("How much Max Health Returned have, Default: 10.0")
                .defineInRange("returnedHealth", 40.0, 1.0, Double.MAX_VALUE);
        ReturnedArmor = BUILDER.comment("How much natural Armor Returned have, Default: 2.0")
                .defineInRange("returnedArmor", 2.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Agony Servant");
        AgonyHealth = BUILDER.comment("How much Max Health Agony have, Default: 50.0")
                .defineInRange("agonyHealth", 50.0, 1.0, Double.MAX_VALUE);
        AgonyDamage = BUILDER.comment("How much damage Agony deals, Default: 9.0")
                .defineInRange("agonyDamage", 9.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Beldam Servant");
        BeldamHealth = BUILDER
                .comment("How much Max Health Beldam have, Default: 26.0")
                .defineInRange("beldamHealth", 26.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Zealot Servant");
        ZealotHealth = BUILDER
                .comment("How much Max Health Zealot have, Default: 24.0")
                .defineInRange("zealotHealth", 24.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Fanatic Servant");
        FanaticHealth = BUILDER
                .comment("How much Max Health Fanatic have, Default: 24.0")
                .defineInRange("fanaticHealth", 24.0, 1.0, Double.MAX_VALUE);
        FanaticDamage = BUILDER
                .comment("How much damage Fanatic deals, Default: 2.0")
                .defineInRange("fanaticDamage", 2.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Thug Servant");
        ThugHealth = BUILDER.comment("How much Max Health Thug have, Default: 50.0")
                .defineInRange("thugHealth", 50.0, 1.0, Double.MAX_VALUE);
        ThugDamage = BUILDER.comment("How much damage Thug deals, Default: 7.0")
                .defineInRange("thugDamage", 7.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Martyr Servant");
        MartyrHealth = BUILDER
                .comment("How much Max Health Martyr have, Default: 32.0")
                .defineInRange("martyrHealth", 32.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Channeller Servant");
        ChannellerHealth = BUILDER.comment("How much Max Health Channeller have, Default: 32.0")
                .defineInRange("channellerHealth", 32.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Scorch Servant");
        ScorchHealth = BUILDER.comment("How much Max Health Scorch have, Default: 14.0")
                .defineInRange("scorchHealth", 14.0, 1.0, Double.MAX_VALUE);
        ScorchDamage = BUILDER.comment("How much damage Scorch deals, Default: 6.0")
                .defineInRange("scorchDamage", 6.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Urbhadhach Servant");
        UrbhadhachHealth = BUILDER.comment("How much Max Health Urbhadhach have, Default: 50.0")
                .defineInRange("urbhadhachHealth", 50.0, 1.0, Double.MAX_VALUE);
        UrbhadhachDamage = BUILDER.comment("How much damage Urbhadhach deals, Default: 12.0")
                .defineInRange("urbhadhachDamage", 12.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Piglin Servant");
        PiglinServantHealth = BUILDER.comment("How much Max Health Piglin Servants have, Default: 16.0")
                .defineInRange("piglinServantHealth", 16.0, 1.0, Double.MAX_VALUE);
        PiglinServantArmor = BUILDER.comment("How much natural Armor Piglin Servants have, Default: 0.0")
                .defineInRange("piglinServantArmor", 0.0, 0.0, Double.MAX_VALUE);
        PiglinServantDamage = BUILDER.comment("How much damage Piglin Servants deals, Default: 5.0")
                .defineInRange("piglinServantDamage", 5.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Piglin Brute Servant");
        PiglinBruteServantHealth = BUILDER.comment("How much Max Health Piglin Brute Servants have, Default: 50.0")
                .defineInRange("piglinBruteServantHealth", 50.0, 1.0, Double.MAX_VALUE);
        PiglinBruteServantArmor = BUILDER.comment("How much natural Armor Piglin Brute Servants have, Default: 0.0")
                .defineInRange("piglinBruteServantArmor", 0.0, 0.0, Double.MAX_VALUE);
        PiglinBruteServantDamage = BUILDER.comment("How much damage Piglin Brute Servants deals, Default: 7.0")
                .defineInRange("piglinBruteServantDamage", 7.0, 1.0, Double.MAX_VALUE);
        PiglinBruteServantEvolvedHealthBonus = BUILDER
                .comment("How much bonus Max Health Evolved Piglin Brute Servants gain, Default: 20.0")
                .defineInRange("piglinBruteServantEvolvedHealthBonus", 20.0, 0.0, Double.MAX_VALUE);
        PiglinBruteServantEvolvedDamageBonus = BUILDER
                .comment("How much bonus damage Evolved Piglin Brute Servants deal, Default: 3.0")
                .defineInRange("piglinBruteServantEvolvedDamageBonus", 3.0, 0.0, Double.MAX_VALUE);
        PiglinBruteServantEvolved2HealthBonus = BUILDER
                .comment("How much bonus Max Health Stage 2 Evolved Piglin Brute Servants gain, Default: 20.0")
                .defineInRange("piglinBruteServantEvolved2HealthBonus", 20.0, 0.0, Double.MAX_VALUE);
        PiglinBruteServantEvolved2DamageBonus = BUILDER
                .comment("How much bonus damage Stage 2 Evolved Piglin Brute Servants deal, Default: 3.0")
                .defineInRange("piglinBruteServantEvolved2DamageBonus", 3.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Piglin Hunter Servant");
        PiglinHunterServantHealth = BUILDER.comment("How much Max Health Piglin Hunter Servants have, Default: 50.0")
                .defineInRange("piglinHunterServantHealth", 50.0, 1.0, Double.MAX_VALUE);
        PiglinHunterServantArmor = BUILDER.comment("How much natural Armor Piglin Hunter Servants have, Default: 0.0")
                .defineInRange("piglinHunterServantArmor", 0.0, 0.0, Double.MAX_VALUE);
        PiglinHunterServantDamage = BUILDER.comment("How much damage Piglin Hunter Servants deal, Default: 7.0")
                .defineInRange("piglinHunterServantDamage", 7.0, 1.0, Double.MAX_VALUE);
        PiglinHunterServantEvolvedHealthBonus = BUILDER
                .comment("How much bonus Max Health Evolved Piglin Hunter Servants gain, Default: 20.0")
                .defineInRange("piglinHunterServantEvolvedHealthBonus", 20.0, 0.0, Double.MAX_VALUE);
        PiglinHunterServantEvolvedDamageBonus = BUILDER
                .comment("How much bonus damage Evolved Piglin Hunter Servants deal, Default: 3.0")
                .defineInRange("piglinHunterServantEvolvedDamageBonus", 3.0, 0.0, Double.MAX_VALUE);
        PiglinHunterServantEvolved2HealthBonus = BUILDER
                .comment("How much bonus Max Health Stage 2 Evolved Piglin Hunter Servants gain, Default: 20.0")
                .defineInRange("piglinHunterServantEvolved2HealthBonus", 20.0, 0.0, Double.MAX_VALUE);
        PiglinHunterServantEvolved2DamageBonus = BUILDER
                .comment("How much bonus damage Stage 2 Evolved Piglin Hunter Servants deal, Default: 3.0")
                .defineInRange("piglinHunterServantEvolved2DamageBonus", 3.0, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Fungus Thrower Servant");
        FungusThrowerServantHealth = BUILDER.comment("How much Max Health Fungus Thrower have, Default: 20.0")
                .defineInRange("fungusThrowerHealth", 16.0, 1.0, Double.MAX_VALUE);
        FungusThrowerServantArmor = BUILDER.comment("How much natural Armor Fungus Thrower have, Default: 0.0")
                .defineInRange("fungusThrowerArmor", 0.0, 0.0, Double.MAX_VALUE);
        FungusThrowerServantDamage = BUILDER.comment("How much damage Fungus Thrower deal, Default: 3.0")
                .defineInRange("fungusThrowerDamage", 2.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Crimson Spider Servant");
        CrimsonSpiderServantHealth = BUILDER
                .comment("How much Max Health Crimson Spider Servants have, Default: 24.0")
                .defineInRange("crimsonSpiderServantHealth", 24.0, 1.0, Double.MAX_VALUE);
        CrimsonSpiderServantDamage = BUILDER
                .comment("How much damage Crimson Spider Servants deal, Default: 5.0")
                .defineInRange("crimsonSpiderServantDamage", 5.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Disciple Servant");
        DiscipleHealth = BUILDER.comment("How much Max Health Disciples have, Default: 50.0")
                .defineInRange("discipleHealth", 50.0, 1.0, Double.MAX_VALUE);
        DiscipleArmor = BUILDER.comment("How much natural Armor Disciples have, Default: 2.0")
                .defineInRange("discipleArmor", 2.0, 0.0, Double.MAX_VALUE);
        DiscipleDamage = BUILDER.comment("How much damage Disciples deal, Default: 3.0")
                .defineInRange("discipleDamage", 3.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Heresiarch Servant");
        HeresiarchServantHealth = BUILDER.comment("How much Max Health Heresiarch Servants have, Default: 200.0")
                .defineInRange("heresiarchServantHealth", 130.0, 1.0, Double.MAX_VALUE);
        HeresiarchServantArmor = BUILDER.comment("How much natural Armor Heresiarch Servants have, Default: 10.0")
                .defineInRange("heresiarchServantArmor", 4.0, 0.0, Double.MAX_VALUE);
        HeresiarchServantDamage = BUILDER.comment("How much damage Heresiarch Servants deals, Default: 8.0")
                .defineInRange("heresiarchServantDamage", 2.0, 1.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Crimson Guard");
        CrimsonGuardHealth = BUILDER.comment("How much Max Health Crimson Guards have, Default: 48.0")
                .defineInRange("crimsonGuardHealth", 48.0, 1.0, Double.MAX_VALUE);
        CrimsonGuardArmor = BUILDER.comment("How much natural Armor Crimson Guards have, Default: 18.0")
                .defineInRange("crimsonGuardArmor", 18.0, 0.0, Double.MAX_VALUE);
        CrimsonGuardToughness = BUILDER.comment("How much natural Armor Toughness Crimson Guards have, Default: 6.0")
                .defineInRange("crimsonGuardToughness", 6.0, 0.0, Double.MAX_VALUE);
        CrimsonGuardDamage = BUILDER.comment("How much damage Crimson Guards deal, Default: 8.0")
                .defineInRange("crimsonGuardDamage", 8.0, 1.0, Double.MAX_VALUE);
        CrimsonGuardFollowRange = BUILDER.comment("How far Crimson Guards follow targets, Default: 16.0")
                .defineInRange("crimsonGuardFollowRange", 16.0, 0.0, Double.MAX_VALUE);
        CrimsonGuardKnockbackResistance = BUILDER.comment("How much knockback resistance Crimson Guards have, Default: 1.0")
                .defineInRange("crimsonGuardKnockbackResistance", 1.0, 0.0, 1.0);
        CrimsonGuardAttackKnockback = BUILDER.comment("How much knockback Crimson Guards deal, Default: 1.5")
                .defineInRange("crimsonGuardAttackKnockback", 1.5, 0.0, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Imperial Chasseur");
        ImperialChasseurHealth = BUILDER.comment("How much Max Health Imperial Chasseurs have, Default: 48.0")
                .defineInRange("imperialChasseurHealth", 48.0D, 1.0D, Double.MAX_VALUE);
        ImperialChasseurArmor = BUILDER.comment("How much natural Armor Imperial Chasseurs have, Default: 12.0")
                .defineInRange("imperialChasseurArmor", 12.0D, 0.0D, Double.MAX_VALUE);
        ImperialChasseurToughness = BUILDER.comment("How much natural Armor Toughness Imperial Chasseurs have, Default: 2.0")
                .defineInRange("imperialChasseurToughness", 2.0D, 0.0D, Double.MAX_VALUE);
        ImperialChasseurDamage = BUILDER.comment("How much melee damage Imperial Chasseurs deal, Default: 10.0")
                .defineInRange("imperialChasseurDamage", 10.0D, 1.0D, Double.MAX_VALUE);
        ImperialChasseurRangeDamage = BUILDER.comment("Base damage of an Imperial Chasseur's heavy arrow, Default: 10.0")
                .defineInRange("imperialChasseurRangeDamage", 10.0D, 0.0D, Double.MAX_VALUE);
        ImperialChasseurFollowRange = BUILDER.comment("How far Imperial Chasseurs target enemies, Default: 64.0")
                .defineInRange("imperialChasseurFollowRange", 64.0D, 0.0D, Double.MAX_VALUE);
        ImperialChasseurKnockbackResistance = BUILDER.comment("How much knockback resistance Imperial Chasseurs have, Default: 1.0")
                .defineInRange("imperialChasseurKnockbackResistance", 1.0D, 0.0D, 1.0D);
        ImperialChasseurAttackKnockback = BUILDER.comment("How much knockback Imperial Chasseurs deal, Default: 2.0")
                .defineInRange("imperialChasseurAttackKnockback", 2.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Pyrologer Servant");
        PyrologerServantHealth = BUILDER.comment("How much Max Health Pyrologer Servants have, Default: 32.0")
                .defineInRange("pyrologerServantHealth", 32.0D, 1.0D, Double.MAX_VALUE);
        PyrologerServantFollowRange = BUILDER.comment("How far Pyrologer Servants target enemies, Default: 24.0")
                .defineInRange("pyrologerServantFollowRange", 24.0D, 0.0D, Double.MAX_VALUE);
        PyrologerServantAttackDamage = BUILDER.comment("How much attack damage Pyrologer Servants have, Default: 8.0")
                .defineInRange("pyrologerServantAttackDamage", 8.0D, 1.0D, Double.MAX_VALUE);
        PyrologerServantArmor = BUILDER.comment("How much natural Armor Pyrologer Servants have, Default: 0.0")
                .defineInRange("pyrologerServantArmor", 0.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Piglin Drummer");
        PiglinDrummerHealth = BUILDER.comment("How much Max Health Piglin Drummers and their zombified version have, Default: 18.0")
                .defineInRange("piglinDrummerHealth", 18.0D, 1.0D, Double.MAX_VALUE);
        PiglinDrummerArmor = BUILDER.comment("How much natural Armor Piglin Drummers and their zombified version have, Default: 0.0")
                .defineInRange("piglinDrummerArmor", 0.0D, 0.0D, Double.MAX_VALUE);
        PiglinDrummerArmorToughness = BUILDER.comment("How much natural Armor Toughness Piglin Drummers and their zombified version have, Default: 0.0")
                .defineInRange("piglinDrummerArmorToughness", 0.0D, 0.0D, Double.MAX_VALUE);
        PiglinDrummerFollowRange = BUILDER.comment("How far Piglin Drummers and their zombified version target enemies, Default: 32.0")
                .defineInRange("piglinDrummerFollowRange", 32.0D, 0.0D, Double.MAX_VALUE);
        PiglinDrummerDamage = BUILDER.comment("How much attack damage Piglin Drummers and their zombified version have, Default: 1.0")
                .defineInRange("piglinDrummerDamage", 1.0D, 1.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Piglin Forger");
        PiglinForgerHealth = BUILDER.comment("How much Max Health Piglin Forger Servants have, Default: 40.0")
                .defineInRange("piglinForgerHealth", 40.0D, 1.0D, Double.MAX_VALUE);
        PiglinForgerArmor = BUILDER.comment("How much natural Armor Piglin Forger Servants have, Default: 0.0")
                .defineInRange("piglinForgerArmor", 0.0D, 0.0D, Double.MAX_VALUE);
        PiglinForgerArmorToughness = BUILDER.comment("How much natural Armor Toughness Piglin Forger Servants have, Default: 0.0")
                .defineInRange("piglinForgerArmorToughness", 0.0D, 0.0D, Double.MAX_VALUE);
        PiglinForgerFollowRange = BUILDER.comment("How far Piglin Forger Servants target enemies, Default: 32.0")
                .defineInRange("piglinForgerFollowRange", 32.0D, 0.0D, Double.MAX_VALUE);
        PiglinForgerDamage = BUILDER.comment("How much attack damage Piglin Forger Servants have, Default: 10.0")
                .defineInRange("piglinForgerDamage", 10.0D, 1.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Bastion Guard Servant");
        BastionGuardServantHealth = BUILDER.comment("How much Max Health Bastion Guard Servants have (Default: 40.0)")
                .defineInRange("bastionGuardServantHealth", 40.0D, 1.0D, Double.MAX_VALUE);
        BastionGuardServantArmor = BUILDER.comment("How much natural Armor Bastion Guard Servants have (Default: 24.0)")
                .defineInRange("bastionGuardServantArmor", 24.0D, 0.0D, Double.MAX_VALUE);
        BastionGuardServantArmorToughness = BUILDER.comment("How much Armor Toughness Bastion Guard Servants have (Default: 6.0)")
                .defineInRange("bastionGuardServantArmorToughness", 6.0D, 0.0D, Double.MAX_VALUE);
        BastionGuardServantAttackDamage = BUILDER.comment("How much damage Bastion Guard Servants deal (Default: 12.0)")
                .defineInRange("bastionGuardServantAttackDamage", 12.0D, 1.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Guzzler Servant");
        GuzzlerServantHealth = BUILDER.comment("How much Max Health Guzzlers have (Default: 90.0)")
                .defineInRange("guzzlerServantHealth", 90.0D, 1.0D, Double.MAX_VALUE);
        GuzzlerServantAttackDamage = BUILDER.comment("How much damage Guzzlers deal (Default: 12.0)")
                .defineInRange("guzzlerServantAttackDamage", 12.0D, 1.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("War Boar");
        WarBoarHealth = BUILDER.comment("How much Max Health War Boars have (Default: 70.0)")
                .defineInRange("warBoarHealth", 70.0D, 1.0D, Double.MAX_VALUE);
        WarBoarArmor = BUILDER.comment("How much natural Armor War Boars have (Default: 0.0)")
                .defineInRange("warBoarArmor", 0.0D, 0.0D, Double.MAX_VALUE);
        WarBoarSpeed = BUILDER.comment("How fast War Boars move (Default: 0.32)")
                .defineInRange("warBoarSpeed", 0.32D, 0.0D, Double.MAX_VALUE);
        WarBoarDamage = BUILDER.comment("How much damage War Boars deal (Default: 9.0)")
                .defineInRange("warBoarDamage", 9.0D, 1.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Gale Monstrosity");
        GaleMonstrosityHealth = BUILDER.comment("How much Max Health Gale Monstrosities have (Default: 600.0)")
                .defineInRange("galeMonstrosityHealth", 600.0D, 1.0D, Double.MAX_VALUE);
        GaleMonstrosityArmor = BUILDER.comment("How much natural Armor Gale Monstrosities have (Default: 0.0)")
                .defineInRange("galeMonstrosityArmor", 0.0D, 0.0D, Double.MAX_VALUE);
        GaleMonstrosityDamage = BUILDER.comment("How much damage Gale Monstrosities deal (Default: 16.0)")
                .defineInRange("galeMonstrosityDamage", 16.0D, 1.0D, Double.MAX_VALUE);
        GaleMonstrosityFollowRange = BUILDER.comment("How far Gale Monstrosities follow targets (Default: 50.0)")
                .defineInRange("galeMonstrosityFollowRange", 50.0D, 0.0D, Double.MAX_VALUE);
        GaleMonstrosityHPPercentDamage = BUILDER.comment("Extra attack damage equal to this fraction of the target's max health (Default: 0.08 = 8%)")
                .defineInRange("galeMonstrosityHPPercentDamage", 0.08D, 0.0D, 1.0D);
        GaleMonstrosityHurtRange = BUILDER.comment("How far away an attack can be from Gale Monstrosities to damage them (Default: 20.0)")
                .defineInRange("galeMonstrosityHurtRange", 20.0D, 0.0D, Double.MAX_VALUE);
        GaleMonstrosityDamageCap = BUILDER.comment("Maximum health Gale Monstrosities can lose from a single hit (Default: 25.0)")
                .defineInRange("galeMonstrosityDamageCap", 25.0D, 1.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.pop();
        BUILDER.push("Grim Monarch");
        GrimMonarchHealth = BUILDER.comment("How much Max Health the Grim Monarch has (Default: 600.0)")
                .defineInRange("grimMonarchHealth", 600.0D, 1.0D, Double.MAX_VALUE);
        GrimMonarchArmor = BUILDER.comment("How much natural Armor the Grim Monarch has (Default: 10.0)")
                .defineInRange("grimMonarchArmor", 10.0D, 0.0D, Double.MAX_VALUE);
        GrimMonarchFollowRange = BUILDER.comment("How far the Grim Monarch targets enemies (Default: 64.0)")
                .defineInRange("grimMonarchFollowRange", 64.0D, 0.0D, Double.MAX_VALUE);
        GrimMonarchAttackDamage = BUILDER.comment("Base damage used by all Grim Monarch attacks (Default: 16.0)")
                .defineInRange("grimMonarchAttackDamage", 16.0D, 0.0D, Double.MAX_VALUE);
        GrimMonarchHPPercentDamage = BUILDER.comment("Extra melee damage equal to this fraction of the target's max health (Default: 0.05 = 5%)")
                .defineInRange("grimMonarchHPPercentDamage", 0.05D, 0.0D, 1.0D);
        GrimMonarchKnockbackResistance = BUILDER.comment("How much knockback resistance the Grim Monarch has (Default: 1.0)")
                .defineInRange("grimMonarchKnockbackResistance", 1.0D, 0.0D, 1.0D);
        GrimMonarchExperience = BUILDER.comment("Experience dropped by the Grim Monarch (Default: 200)")
                .defineInRange("grimMonarchExperience", 200, 0, Integer.MAX_VALUE);
        GrimMonarchDamageCap = BUILDER
                .comment("Maximum health the Grim Monarch can lose from a single hit. Set to 0 to disable. Default: 25.0")
                .defineInRange("grimMonarchDamageCap", 25.0D, 0.0D, Double.MAX_VALUE);
        GrimMonarchEchoHealth = BUILDER.comment("How much Max Health the Grim Monarch's Echo has (Default: 200.0)")
                .defineInRange("grimMonarchEchoHealth", 200.0D, 1.0D, Double.MAX_VALUE);
        GrimMonarchEchoDamage = BUILDER.comment("Damage multiplier applied to every Grim Monarch Echo attack (Default: 0.7)")
                .defineInRange("grimMonarchEchoDamage", 0.7D, 0.0D, 10.0D);
        BUILDER.pop();
        BUILDER.push("Piglin Shaman");
        PiglinShamanHealth = BUILDER.comment("How much Max Health Piglin Shamans have (Default: 230.0)")
                .defineInRange("piglinShamanHealth", 230.0D, 1.0D, Double.MAX_VALUE);
        PiglinShamanArmor = BUILDER.comment("How much natural Armor Piglin Shamans have (Default: 2.0)")
                .defineInRange("piglinShamanArmor", 2.0D, 0.0D, Double.MAX_VALUE);
        PiglinShamanDamage = BUILDER.comment("How much damage Piglin Shamans deal (Default: 6.0)")
                .defineInRange("piglinShamanDamage", 6.0D, 1.0D, Double.MAX_VALUE);
        PiglinShamanFollowRange = BUILDER.comment("How far Piglin Shamans target enemies (Default: 32.0)")
                .defineInRange("piglinShamanFollowRange", 32.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Dark Llama Servant");
        DarkLlamaServantMinHealth = BUILDER.comment("Minimum Max Health a Dark Llama Servant spawns with (Default: 15.0)")
                .defineInRange("darkLlamaServantMinHealth", 15.0D, 1.0D, Double.MAX_VALUE);
        DarkLlamaServantMaxHealth = BUILDER.comment("Maximum Max Health a Dark Llama Servant spawns with (Default: 30.0)")
                .defineInRange("darkLlamaServantMaxHealth", 30.0D, 1.0D, Double.MAX_VALUE);
        DarkLlamaServantDamage = BUILDER.comment("How much damage a Dark Llama Servant's spit deals (Default: 2.0)")
                .defineInRange("darkLlamaServantDamage", 2.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Killer Bunny Servant");
        KillerBunnyServantHealth = BUILDER.comment("How much Max Health a Killer Bunny Servant has (Default: 3.0)")
                .defineInRange("killerBunnyServantHealth", 3.0D, 1.0D, Double.MAX_VALUE);
        KillerBunnyServantDamage = BUILDER.comment("How much damage a Killer Bunny Servant deals (Default: 8.0)")
                .defineInRange("killerBunnyServantDamage", 8.0D, 0.0D, Double.MAX_VALUE);
        KillerBunnyServantArmor = BUILDER.comment("How much natural Armor a Killer Bunny Servant has (Default: 8.0)")
                .defineInRange("killerBunnyServantArmor", 8.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Grave Colossus");
        GraveColossusHealth = BUILDER.comment("How much Max Health Grave Colossi have (Default: 250.0)")
                .defineInRange("graveColossusHealth", 250.0D, 1.0D, Double.MAX_VALUE);
        GraveColossusArmor = BUILDER.comment("How much natural Armor Grave Colossi have (Default: 0.0)")
                .defineInRange("graveColossusArmor", 0.0D, 0.0D, Double.MAX_VALUE);
        GraveColossusDamage = BUILDER.comment("How much damage Grave Colossi deal (Default: 16.0)")
                .defineInRange("graveColossusDamage", 16.0D, 1.0D, Double.MAX_VALUE);
        GraveColossusFollowRange = BUILDER.comment("How far Grave Colossi target enemies (Default: 32.0)")
                .defineInRange("graveColossusFollowRange", 32.0D, 0.0D, Double.MAX_VALUE);
        BUILDER.pop();
        BUILDER.push("Creeper Servant");
        CreeperServantHealth = BUILDER.comment("How much Max Health Creeper Servants have (Default: 20.0)")
                .defineInRange("creeperServantHealth", 20.0D, 1.0D, Double.MAX_VALUE);
        CreeperServantArmor = BUILDER.comment("How much natural Armor Creeper Servants have (Default: 0.0)")
                .defineInRange("creeperServantArmor", 0.0D, 0.0D, Double.MAX_VALUE);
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
