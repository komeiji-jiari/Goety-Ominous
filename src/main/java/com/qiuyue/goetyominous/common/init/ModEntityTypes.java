package com.qiuyue.goetyominous.common.init;

import com.qiuyue.goetyominous.common.blocks.trial.OminousItemSpawner;
import com.qiuyue.goetyominous.common.entities.ally.illager.BoundPyrologer;
import com.qiuyue.goetyominous.common.entities.ally.illager.ConquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.SkeletonConquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.InquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.ZInquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.CrimsonGuardServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.ZCrimsonGuardServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.ImperialChasseurServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.RogueChasseurServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.PyrologerServant;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.CrimsonGuard;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.ImperialChasseur;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.Pyrologer;
import com.qiuyue.goetyominous.common.entities.hostile.piglin.HostileFungusThrower;
import com.qiuyue.goetyominous.common.entities.hostile.piglin.PiglinShaman;
import com.qiuyue.goetyominous.common.entities.hostile.piglin.ZHostileFungusThrower;
import com.qiuyue.goetyominous.common.entities.ally.mobs.*;
import com.qiuyue.goetyominous.common.entities.util.NecroSummonCircle;
import com.qiuyue.goetyominous.common.entities.ally.mobs.StormNecromancerServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CrimsonSpiderServant;
import com.qiuyue.goetyominous.common.entities.hostile.*;
import com.qiuyue.goetyominous.common.entities.hostile.lavachicken.LavaChickenEntity;
import com.qiuyue.goetyominous.common.entities.hostile.cultists.*;
import com.qiuyue.goetyominous.common.entities.hostile.grimmonarch.GrimMonarchEntity;
import com.qiuyue.goetyominous.common.entities.projectile.*;
import com.qiuyue.goetyominous.common.entities.util.BurningGroundEntity;
import com.qiuyue.goetyominous.common.entities.util.FireWallEntity;
import com.qiuyue.goetyominous.utils.HurricaneCoreSummon;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import static com.qiuyue.goetyominous.GoetyOminous.MOD_ID;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister
            .create(ForgeRegistries.ENTITY_TYPES, MOD_ID);

    public static final RegistryObject<EntityType<ConquillagerServant>> CONQUILLAGER_SERVANT = ENTITY_TYPES
            .register(
                    "conquillager_servant",
                    () -> EntityType.Builder.of(ConquillagerServant::new, MobCategory.MISC)
                            .sized(0.6F, 1.95F)
                            .clientTrackingRange(8)
                            .build(MOD_ID + ":conquillager_servant"));

    public static final RegistryObject<EntityType<InquillagerServant>> INQUILLAGER_SERVANT = ENTITY_TYPES.register(
            "inquillager_servant",
            () -> EntityType.Builder.of(InquillagerServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":inquillager_servant"));

    public static final RegistryObject<EntityType<ZInquillagerServant>> ZINQUILLAGER_SERVANT = ENTITY_TYPES.register(
            "zombie_inquillager_servant",
            () -> EntityType.Builder.of(ZInquillagerServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zombie_inquillager_servant"));

    public static final RegistryObject<EntityType<SkeletonConquillagerServant>> SKELETON_CONQUILLAGER_SERVANT = ENTITY_TYPES
            .register(
                    "skeleton_conquillager_servant",
                    () -> EntityType.Builder.of(SkeletonConquillagerServant::new, MobCategory.MISC)
                            .sized(0.6F, 1.95F)
                            .clientTrackingRange(8)
                            .build(MOD_ID + ":skeleton_conquillager_servant"));

    public static final RegistryObject<EntityType<PyrologerServant>> PYROLOGER_SERVANT = ENTITY_TYPES.register(
            "pyrologer_servant",
            () -> EntityType.Builder.of(PyrologerServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":pyrologer_servant"));

    public static final RegistryObject<EntityType<Pyrologer>> PYROLOGER = ENTITY_TYPES.register(
            "pyrologer",
            () -> EntityType.Builder.of(Pyrologer::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":pyrologer"));

    public static final RegistryObject<EntityType<BoundPyrologer>> BOUND_PYROLOGER = ENTITY_TYPES.register(
            "bound_pyrologer",
            () -> EntityType.Builder.of(BoundPyrologer::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":bound_pyrologer"));

    public static final RegistryObject<EntityType<CrimsonGuardServant>> CRIMSON_GUARD_SERVANT = ENTITY_TYPES.register(
            "crimson_guard_servant",
            () -> EntityType.Builder.of(CrimsonGuardServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":crimson_guard_servant"));

    public static final RegistryObject<EntityType<ZCrimsonGuardServant>> ZCRIMSON_GUARD_SERVANT = ENTITY_TYPES.register(
            "zombie_crimson_guard_servant",
            () -> EntityType.Builder.of(ZCrimsonGuardServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zombie_crimson_guard_servant"));

    public static final RegistryObject<EntityType<CrimsonGuard>> CRIMSON_GUARD = ENTITY_TYPES.register(
            "crimson_guard",
            () -> EntityType.Builder.of(CrimsonGuard::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":crimson_guard"));

    public static final RegistryObject<EntityType<ImperialChasseurServant>> IMPERIAL_CHASSEUR_SERVANT = ENTITY_TYPES.register(
            "imperial_chasseur_servant",
            () -> EntityType.Builder.of(ImperialChasseurServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":imperial_chasseur_servant"));

    public static final RegistryObject<EntityType<RogueChasseurServant>> ROGUE_CHASSEUR_SERVANT = ENTITY_TYPES.register(
            "rogue_chasseur_servant",
            () -> EntityType.Builder.of(RogueChasseurServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":rogue_chasseur_servant"));

    public static final RegistryObject<EntityType<ImperialChasseur>> IMPERIAL_CHASSEUR = ENTITY_TYPES.register(
            "imperial_chasseur",
            () -> EntityType.Builder.of(ImperialChasseur::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":imperial_chasseur"));

    public static final RegistryObject<EntityType<DredenEntity>> DREDEN = ENTITY_TYPES.register(
            "dreden",
            () -> EntityType.Builder.of(DredenEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":dreden"));

    public static final RegistryObject<EntityType<DredenServant>> DREDEN_SERVANT = ENTITY_TYPES.register(
            "dreden_servant",
            () -> EntityType.Builder.of(DredenServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":dreden_servant"));

    public static final RegistryObject<EntityType<Leapkelp>> LEAPKELP = ENTITY_TYPES.register(
            "leapkelp",
            () -> EntityType.Builder.of(Leapkelp::new, MobCategory.MISC)
                    .sized(1.9F, 1.9F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":leapkelp"));

    public static final RegistryObject<EntityType<FrostBallEntity>> FROST_BALL = ENTITY_TYPES.register(
            "frost_ball",
            () -> EntityType.Builder.<FrostBallEntity>of((type, level) -> new FrostBallEntity(type, level), MobCategory.MISC)
                    .sized(0.35F, 0.35F)
                    .clientTrackingRange(4)
                    .build(MOD_ID + ":frost_ball"));

    public static final RegistryObject<EntityType<ChasseurArrow>> CHASSEUR_ARROW = ENTITY_TYPES.register(
            "chasseur_arrow",
            () -> EntityType.Builder.<ChasseurArrow>of(ChasseurArrow::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(MOD_ID + ":chasseur_arrow"));

    public static final RegistryObject<EntityType<QuadStarProjectile>> QUAD_STAR = ENTITY_TYPES.register(
            "quad_star",
            () -> EntityType.Builder.<QuadStarProjectile>of(QuadStarProjectile::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(MOD_ID + ":quad_star"));

    public static final RegistryObject<EntityType<WebNetEntity>> WEB_NET = ENTITY_TYPES.register(
            "web_net",
            () -> EntityType.Builder.<WebNetEntity>of(WebNetEntity::new, MobCategory.MISC)
                    .sized(0.3F, 0.3F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(MOD_ID + ":web_net"));

    public static final RegistryObject<EntityType<CrimsonEggBomb>> CRIMSON_EGG_BOMB = ENTITY_TYPES.register(
            "crimson_egg_bomb",
            () -> EntityType.Builder.<CrimsonEggBomb>of(CrimsonEggBomb::new, MobCategory.MISC)
                    .sized(1.5F, 1.5F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(MOD_ID + ":crimson_egg_bomb"));

    public static final RegistryObject<EntityType<SmallMagmaBomb>> SMALL_MAGMA_BOMB = ENTITY_TYPES.register(
            "small_magma_bomb",
            () -> EntityType.Builder.<SmallMagmaBomb>of(SmallMagmaBomb::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(MOD_ID + ":small_magma_bomb"));

    public static final RegistryObject<EntityType<BroodMotherFire>> BROOD_MOTHER_FIRE = ENTITY_TYPES.register(
            "brood_mother_fire",
            () -> EntityType.Builder.<BroodMotherFire>of(BroodMotherFire::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_fire"));

    public static final RegistryObject<EntityType<BroodMotherFireServant>> BROOD_MOTHER_FIRE_SERVANT = ENTITY_TYPES.register(
            "brood_mother_fire_servant",
            () -> EntityType.Builder.<BroodMotherFireServant>of(BroodMotherFireServant::new, MobCategory.MISC)
                    .sized(3.2F, 1.8F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_fire_servant"));

    public static final RegistryObject<EntityType<OminousBroodMotherFire>> OMINOUS_BROOD_MOTHER_FIRE = ENTITY_TYPES.register(
            "ominous_brood_mother_fire",
            () -> EntityType.Builder.<OminousBroodMotherFire>of(OminousBroodMotherFire::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_brood_mother_fire"));

    public static final RegistryObject<EntityType<SunkenNecromancerServant>> SUNKEN_NECROMANCER_SERVANT = ENTITY_TYPES.register(
            "sunken_necromancer_servant",
            () -> EntityType.Builder.of(SunkenNecromancerServant::new, MobCategory.MISC)
                    .sized(0.75F, 2.4875F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":sunken_necromancer_servant"));

    public static final RegistryObject<EntityType<SunkenNecromancer>> SUNKEN_NECROMANCER = ENTITY_TYPES.register(
            "sunken_necromancer",
            () -> EntityType.Builder.of(SunkenNecromancer::new, MobCategory.MONSTER)
                    .sized(0.75F, 2.4875F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":sunken_necromancer"));

    public static final RegistryObject<EntityType<PiglinServant>> PIGLIN_SERVANT = ENTITY_TYPES.register(
            "piglin_servant",
            () -> EntityType.Builder.of(PiglinServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_servant"));

    public static final RegistryObject<EntityType<PiglinBruteServant>> PIGLIN_BRUTE_SERVANT = ENTITY_TYPES.register(
            "piglin_brute_servant",
            () -> EntityType.Builder.of(PiglinBruteServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_brute_servant"));

    public static final RegistryObject<EntityType<StrongPiglinBruteServant>> STRONG_PIGLIN_BRUTE_SERVANT = ENTITY_TYPES.register(
            "piglin_brute_servant_strong",
            () -> EntityType.Builder.of(StrongPiglinBruteServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_brute_servant_strong"));

    public static final RegistryObject<EntityType<ElitePiglinBruteServant>> ELITE_PIGLIN_BRUTE_SERVANT = ENTITY_TYPES.register(
            "piglin_brute_servant_elite",
            () -> EntityType.Builder.of(ElitePiglinBruteServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_brute_servant_elite"));

    public static final RegistryObject<EntityType<StrongZPiglinBruteServant>> STRONG_ZPIGLIN_BRUTE_SERVANT = ENTITY_TYPES.register(
            "strong_zpiglin_brute_servant",
            () -> EntityType.Builder.of(StrongZPiglinBruteServant::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":strong_zpiglin_brute_servant"));

    public static final RegistryObject<EntityType<EliteZPiglinBruteServant>> ELITE_ZPIGLIN_BRUTE_SERVANT = ENTITY_TYPES.register(
            "elite_zpiglin_brute_servant",
            () -> EntityType.Builder.of(EliteZPiglinBruteServant::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":elite_zpiglin_brute_servant"));

    public static final RegistryObject<EntityType<PiglinHunterServant>> PIGLIN_HUNTER_SERVANT = ENTITY_TYPES.register(
            "piglin_hunter_servant",
            () -> EntityType.Builder.of(PiglinHunterServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_hunter_servant"));

    public static final RegistryObject<EntityType<StrongPiglinHunterServant>> STRONG_PIGLIN_HUNTER_SERVANT = ENTITY_TYPES.register(
            "strong_piglin_hunter_servant",
            () -> EntityType.Builder.of(StrongPiglinHunterServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":strong_piglin_hunter_servant"));

    public static final RegistryObject<EntityType<ElitePiglinHunterServant>> ELITE_PIGLIN_HUNTER_SERVANT = ENTITY_TYPES.register(
            "elite_piglin_hunter_servant",
            () -> EntityType.Builder.of(ElitePiglinHunterServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":elite_piglin_hunter_servant"));

    public static final RegistryObject<EntityType<ZPiglinHunterServant>> ZPIGLIN_HUNTER_SERVANT = ENTITY_TYPES.register(
            "zpiglin_hunter_servant",
            () -> EntityType.Builder.of(ZPiglinHunterServant::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zpiglin_hunter_servant"));

    public static final RegistryObject<EntityType<StrongZPiglinHunterServant>> STRONG_ZPIGLIN_HUNTER_SERVANT = ENTITY_TYPES.register(
            "strong_zpiglin_hunter_servant",
            () -> EntityType.Builder.of(StrongZPiglinHunterServant::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":strong_zpiglin_hunter_servant"));

    public static final RegistryObject<EntityType<EliteZPiglinHunterServant>> ELITE_ZPIGLIN_HUNTER_SERVANT = ENTITY_TYPES.register(
            "elite_zpiglin_hunter_servant",
            () -> EntityType.Builder.of(EliteZPiglinHunterServant::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":elite_zpiglin_hunter_servant"));

    public static final RegistryObject<EntityType<PiglinMerchant>> PIGLIN_MERCHANT = ENTITY_TYPES.register("piglin_merchant",
            () -> EntityType.Builder.of(PiglinMerchant::new, MobCategory.CREATURE)
                    .sized(1.0F, 2.4375F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":piglin_merchant"));

    public static final RegistryObject<EntityType<PiglinDrummer>> PIGLIN_DRUMMER = ENTITY_TYPES.register(
            "piglin_drummer",
            () -> EntityType.Builder.of(PiglinDrummer::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_drummer"));

    public static final RegistryObject<EntityType<ZPiglinDrummer>> ZPIGLIN_DRUMMER = ENTITY_TYPES.register(
            "zpiglin_drummer",
            () -> EntityType.Builder.of(ZPiglinDrummer::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zpiglin_drummer"));

    public static final RegistryObject<EntityType<PiglinForgerServant>> PIGLIN_FORGER_SERVANT = ENTITY_TYPES.register(
            "piglin_forger",
            () -> EntityType.Builder.of(PiglinForgerServant::new, MobCategory.MISC)
                    .sized(0.75F, 2.0F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_forger"));

    public static final RegistryObject<EntityType<ZPiglinForger>> ZPIGLIN_FORGER = ENTITY_TYPES.register(
            "zpiglin_forger",
            () -> EntityType.Builder.of(ZPiglinForger::new, MobCategory.MISC)
                    .sized(0.75F, 2.0F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zpiglin_forger"));

    public static final RegistryObject<EntityType<PiglinEnchanter>> PIGLIN_ENCHANTER = ENTITY_TYPES.register(
            "piglin_enchanter",
            () -> EntityType.Builder.of(PiglinEnchanter::new, MobCategory.MISC)
                    .sized(0.75F, 2.0F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":piglin_enchanter"));

    public static final RegistryObject<EntityType<ZPiglinEnchanter>> ZPIGLIN_ENCHANTER = ENTITY_TYPES.register(
            "zpiglin_enchanter",
            () -> EntityType.Builder.of(ZPiglinEnchanter::new, MobCategory.MISC)
                    .sized(0.75F, 2.0F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zpiglin_enchanter"));

    public static final RegistryObject<EntityType<HeresiarchServant>> HERESIARCH_SERVANT = ENTITY_TYPES.register(
            "heresiarch_servant",
            () -> EntityType.Builder.of(HeresiarchServant::new, MobCategory.MISC)
                    .sized(0.75F, 2.4375F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":heresiarch_servant"));

    public static final RegistryObject<EntityType<StormNecromancerServant>> STORM_NECROMANCER_SERVANT = ENTITY_TYPES.register(
            "storm_necromancer_servant",
            () -> EntityType.Builder.of(StormNecromancerServant::new, MobCategory.MISC)
                    .sized(0.75F, 2.4875F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":storm_necromancer_servant"));

    public static final RegistryObject<EntityType<StormNecromancer>> STORM_NECROMANCER = ENTITY_TYPES.register(
            "storm_necromancer",
            () -> EntityType.Builder.of(StormNecromancer::new, MobCategory.MONSTER)
                    .sized(0.75F, 2.4875F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":storm_necromancer"));

    public static final RegistryObject<EntityType<Disciple>> DISCIPLE = ENTITY_TYPES.register(
            "disciple",
            () -> EntityType.Builder.of(Disciple::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":disciple"));

    public static final RegistryObject<EntityType<DiscipleServant>> DISCIPLE_SERVANT = ENTITY_TYPES.register(
            "disciple_servant",
            () -> EntityType.Builder.of(DiscipleServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":disciple_servant"));

    public static final RegistryObject<EntityType<HostileFungusThrower>> FUNGUS_THROWER = ENTITY_TYPES.register(
            "fungus_thrower",
            () -> EntityType.Builder.of(HostileFungusThrower::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":fungus_thrower"));

    public static final RegistryObject<EntityType<ZHostileFungusThrower>> ZFUNGUS_THROWER = ENTITY_TYPES.register(
            "zfungus_thrower",
            () -> EntityType.Builder.of(ZHostileFungusThrower::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zfungus_thrower"));

    public static final RegistryObject<EntityType<FungusThrower>> FUNGUS_THROWER_SERVANT = ENTITY_TYPES.register(
            "fungus_thrower_servant",
            () -> EntityType.Builder.of(FungusThrower::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":fungus_thrower_servant"));

    public static final RegistryObject<EntityType<ZFungusThrower>> ZFUNGUS_THROWER_SERVANT = ENTITY_TYPES.register(
            "zfungus_thrower_servant",
            () -> EntityType.Builder.of(ZFungusThrower::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zfungus_thrower_servant"));

    public static final RegistryObject<EntityType<EliteFungusThrower>> ELITE_FUNGUS_THROWER = ENTITY_TYPES.register(
            "elite_fungus_thrower",
            () -> EntityType.Builder.of(EliteFungusThrower::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":elite_fungus_thrower"));

    public static final RegistryObject<EntityType<ZEliteFungusThrower>> ZELITE_FUNGUS_THROWER = ENTITY_TYPES.register(
            "zelite_fungus_thrower",
            () -> EntityType.Builder.of(ZEliteFungusThrower::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zelite_fungus_thrower"));

    public static final RegistryObject<EntityType<PiglinShaman>> PIGLIN_SHAMAN = ENTITY_TYPES.register(
            "piglin_shaman",
            () -> EntityType.Builder.of(PiglinShaman::new, MobCategory.MONSTER)
                    .sized(1.375F, 1.95F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":piglin_shaman"));

    public static final RegistryObject<EntityType<AllyPiglinShaman>> ALLY_SHAMAN = ENTITY_TYPES.register(
            "ally_shaman",
            () -> EntityType.Builder.of(AllyPiglinShaman::new, MobCategory.MONSTER)
                    .sized(1.375F, 1.95F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":ally_shaman"));

    public static final RegistryObject<EntityType<PiglinShamanBrew>> PIGLIN_SHAMAN_BREW = ENTITY_TYPES.register(
            "piglin_shaman_brew",
            () -> EntityType.Builder.<PiglinShamanBrew>of(PiglinShamanBrew::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":piglin_shaman_brew"));

    public static final RegistryObject<EntityType<AcidFungus>> ACID_FUNGUS = ENTITY_TYPES.register(
            "acid_fungus",
            () -> EntityType.Builder.<AcidFungus>of(AcidFungus::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .build(MOD_ID + ":acid_fungus"));

    public static final RegistryObject<EntityType<com.qiuyue.goetyominous.common.entities.projectile.HealFungusPool>> HEAL_FUNGUS_POOL =
            ENTITY_TYPES.register("heal_fungus_pool",
                    () -> EntityType.Builder.<com.qiuyue.goetyominous.common.entities.projectile.HealFungusPool>of(
                                    com.qiuyue.goetyominous.common.entities.projectile.HealFungusPool::new, MobCategory.MISC)
                            .sized(1.0F, 0.1F)
                            .build(MOD_ID + ":heal_fungus_pool"));

    public static final RegistryObject<EntityType<Fanatic>> FANATIC = ENTITY_TYPES.register("fanatic",
            () -> EntityType.Builder.of(Fanatic::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":fanatic"));

    public static final RegistryObject<EntityType<Zealot>> ZEALOT = ENTITY_TYPES.register("zealot",
            () -> EntityType.Builder.of(Zealot::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zealot"));

    public static final RegistryObject<EntityType<Beldam>> BELDAM = ENTITY_TYPES.register("beldam",
            () -> EntityType.Builder.of(Beldam::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":beldam"));

    public static final RegistryObject<EntityType<UrbhadhachEntity>> URBHADHACH = ENTITY_TYPES.register("urbhadhach",
            () -> EntityType.Builder.of(UrbhadhachEntity::new, MobCategory.MONSTER)
                    .sized(1.7F, 1.7F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":urbhadhach"));

    public static final RegistryObject<EntityType<UrbhadhachServant>> URBHADHACH_SERVANT = ENTITY_TYPES.register("urbhadhach_servant",
            () -> EntityType.Builder.of(UrbhadhachServant::new, MobCategory.MISC)
                    .sized(1.7F, 1.7F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":urbhadhach_servant"));

    public static final RegistryObject<EntityType<Thug>> THUG = ENTITY_TYPES.register("thug",
            () -> EntityType.Builder.of(Thug::new, MobCategory.MONSTER)
                    .sized(1.4F, 2.7F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":thug"));

    public static final RegistryObject<EntityType<Channeller>> CHANNELLER = ENTITY_TYPES.register("channeller",
            () -> EntityType.Builder.of(Channeller::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":channeller"));

    public static final RegistryObject<EntityType<Scorch>> SCORCH = ENTITY_TYPES.register(
            "scorch",
            () -> EntityType.Builder.of(Scorch::new, MobCategory.MISC)
                    .sized(0.4F, 0.8F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":scorch"));

    public static final RegistryObject<EntityType<CrimsonSpiderServant>> CRIMSON_SPIDER_SERVANT = ENTITY_TYPES.register("crimson_spider_servant",
            () -> EntityType.Builder.of(CrimsonSpiderServant::new, MobCategory.MISC)
                    .sized(1.4F, 0.9F)
                    .clientTrackingRange(8)
                    .fireImmune()
                    .build(MOD_ID + ":crimson_spider_servant"));

    public static final RegistryObject<EntityType<Returned>> RETURNED = ENTITY_TYPES.register(
            "returned",
            () -> EntityType.Builder.of(Returned::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":returned"));

    public static final RegistryObject<EntityType<Agony>> AGONY = ENTITY_TYPES.register(
            "agony",
            () -> EntityType.Builder.of(Agony::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":agony"));

    public static final RegistryObject<EntityType<BurningPotionEntity>> BURNING_POTION = ENTITY_TYPES.register("burning_potion",
            () -> EntityType.Builder.<BurningPotionEntity>of(BurningPotionEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":burning_potion"));

    public static final RegistryObject<EntityType<BurningGroundEntity>> BURNING_GROUND = ENTITY_TYPES.register("burning_ground",
            () -> EntityType.Builder.<BurningGroundEntity>of(BurningGroundEntity::new, MobCategory.MISC)
                    .sized(0.0F, 0.0F)
                    .clientTrackingRange(10)
                    .updateInterval(Integer.MAX_VALUE)
                    .build(MOD_ID + ":burning_ground"));

    public static final RegistryObject<EntityType<WitchBombEntity>> WITCH_BOMB = ENTITY_TYPES.register("witch_bomb",
            () -> EntityType.Builder.<WitchBombEntity>of(WitchBombEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":witch_bomb"));

    public static final RegistryObject<EntityType<PitchforkEntity>> PITCHFORK = ENTITY_TYPES.register("pitchfork",
            () -> EntityType.Builder.<PitchforkEntity>of(PitchforkEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(MOD_ID + ":pitchfork"));

    public static final RegistryObject<EntityType<WindCharge>> WIND_CHARGE = ENTITY_TYPES.register("wind_charge",
            () -> EntityType.Builder.<WindCharge>of(WindCharge::new, MobCategory.MISC)
                    .sized(0.3125F, 0.3125F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":wind_charge"));

    public static final RegistryObject<EntityType<ServantWindCharge>> SERVANT_WIND_CHARGE = ENTITY_TYPES.register("servant_wind_charge",
            () -> EntityType.Builder.<ServantWindCharge>of(ServantWindCharge::new, MobCategory.MISC)
                    .sized(0.3125F, 0.3125F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":servant_wind_charge"));

    public static final RegistryObject<EntityType<BreezeWindCharge>> BREEZE_WIND_CHARGE = ENTITY_TYPES.register("breeze_wind_charge",
            () -> EntityType.Builder.<BreezeWindCharge>of(BreezeWindCharge::new, MobCategory.MISC)
                    .sized(0.3125F, 0.3125F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":breeze_wind_charge"));

    public static final RegistryObject<EntityType<BreezeServant>> BREEZE_SERVANT = ENTITY_TYPES.register("breeze_servant",
            () -> EntityType.Builder.<BreezeServant>of(BreezeServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.77F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":breeze_servant"));

    public static final RegistryObject<EntityType<BreezeEntity>> BREEZE = ENTITY_TYPES.register("breeze",
            () -> EntityType.Builder.<BreezeEntity>of(BreezeEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.77F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":breeze"));

    public static final RegistryObject<EntityType<Hurricane>> HURRICANE = ENTITY_TYPES.register("hurricane",
            () -> EntityType.Builder.of(Hurricane::new, MobCategory.MONSTER)
                    .sized(1.6F, 3.4F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(MOD_ID + ":hurricane"));

    public static final RegistryObject<EntityType<GrimMonarchEntity>> GRIM_MONARCH = ENTITY_TYPES.register("grim_monarch",
            () -> EntityType.Builder.of(GrimMonarchEntity::new, MobCategory.MONSTER)
                    .sized(1.6F, 5.5F)
                    .clientTrackingRange(12)
                    .build(MOD_ID + ":grim_monarch"));

    public static final RegistryObject<EntityType<GrimMonarchEntity>> GRIM_MONARCH_ECHO = ENTITY_TYPES.register("grim_monarch_echo",
            () -> EntityType.Builder.of(GrimMonarchEntity::new, MobCategory.MISC)
                    .sized(1.6F, 5.5F)
                    .clientTrackingRange(12)
                    .build(MOD_ID + ":grim_monarch_echo"));

    public static final RegistryObject<EntityType<HurricaneServant>> HURRICANE_SERVANT = ENTITY_TYPES.register("hurricane_servant",
            () -> EntityType.Builder.of(HurricaneServant::new, MobCategory.MISC)
                    .sized(1.6F, 3.4F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(MOD_ID + ":hurricane_servant"));

    public static final RegistryObject<EntityType<HurricanePunch>> HURRICANE_PUNCH = ENTITY_TYPES.register("hurricane_punch",
            () -> EntityType.Builder.<HurricanePunch>of(HurricanePunch::new, MobCategory.MISC)
                    .sized(0.6875F, 0.6875F)
                    .clientTrackingRange(6)
                    .updateInterval(2)
                    .build(MOD_ID + ":hurricane_punch"));

    public static final RegistryObject<EntityType<HurricaneCyclone>> HURRICANE_CYCLONE = ENTITY_TYPES.register("hurricane_cyclone",
            () -> EntityType.Builder.<HurricaneCyclone>of(HurricaneCyclone::new, MobCategory.MISC)
                    .sized(1.0F, 1.5F)
                    .clientTrackingRange(4)
                    .updateInterval(1)
                    .build(MOD_ID + ":hurricane_cyclone"));

    public static final RegistryObject<EntityType<HurricaneCoreSummon>> HURRICANE_CORE_SUMMON = ENTITY_TYPES.register("hurricane_core_summon",
            () -> EntityType.Builder.<HurricaneCoreSummon>of(HurricaneCoreSummon::new, MobCategory.MISC)
                    .fireImmune()
                    .noSummon()
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(MOD_ID + ":hurricane_core_summon"));

    public static final RegistryObject<EntityType<EntityPoisonBall>> POISON_BALL = ENTITY_TYPES
            .register("poison_ball",
                    () -> EntityType.Builder.<EntityPoisonBall>of(
                                    (type, worldIn) -> new EntityPoisonBall(type, worldIn), MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .setTrackingRange(8)
                            .build(MOD_ID + ":poison_ball"));

    public static final RegistryObject<EntityType<FelBolt>> FEL_BOLT = ENTITY_TYPES
            .register("fel_bolt",
                    () -> EntityType.Builder.<FelBolt>of(
                                    (type, worldIn) -> new FelBolt(type, worldIn), MobCategory.MISC)
                            .sized(0.3125F, 0.3125F)
                            .setTrackingRange(4)
                            .build(MOD_ID + ":fel_bolt"));

    public static final RegistryObject<EntityType<Warg>> WARG = ENTITY_TYPES.register(
            "warg",
            () -> EntityType.Builder.of(Warg::new, MobCategory.MISC)
                    .sized(1.25F, 1.65F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":warg"));

    public static final RegistryObject<EntityType<Cerberus>> CERBERUS = ENTITY_TYPES.register(
            "cerberus",
            () -> EntityType.Builder.of(Cerberus::new, MobCategory.MISC)
                    .sized(2.0F, 2.6F)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":cerberus"));

    public static final RegistryObject<EntityType<MiredServant>> MIRED_SERVANT = ENTITY_TYPES.register(
            "mired_servant",
            () -> EntityType.Builder.of(MiredServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":mired_servant"));

    public static final RegistryObject<EntityType<MiredEntity>> MIRED = ENTITY_TYPES.register(
            "mired",
            () -> EntityType.Builder.of(MiredEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":mired"));

    public static final RegistryObject<EntityType<BoggedServant>> BOGGED_SERVANT = ENTITY_TYPES.register(
            "bogged_servant",
            () -> EntityType.Builder.of(BoggedServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":bogged_servant"));

    public static final RegistryObject<EntityType<BoggedEntity>> BOGGED = ENTITY_TYPES.register(
            "bogged",
            () -> EntityType.Builder.of(BoggedEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":bogged"));

    public static final RegistryObject<EntityType<SwampWolf>> SWAMP_WOLF = ENTITY_TYPES.register(
            "swamp_wolf",
            () -> EntityType.Builder.of(SwampWolf::new, MobCategory.MISC)
                    .sized(0.6F, 0.85F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":swamp_wolf"));

    public static final RegistryObject<EntityType<OminousItemSpawner>> OMINOUS_ITEM_SPAWNER = ENTITY_TYPES.register(
            "ominous_item_spawner",
            () -> EntityType.Builder.<OminousItemSpawner>of(OminousItemSpawner::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_item_spawner"));

    public static final RegistryObject<EntityType<PyromancerFireball>> PYROMANCER_FIREBALL = ENTITY_TYPES.register(
            "pyromancer_fireball",
            () -> EntityType.Builder.<PyromancerFireball>of(PyromancerFireball::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":pyromancer_fireball"));

    public static final RegistryObject<EntityType<SoulBombProjectile>> SOUL_BOMB_PROJECTILE = ENTITY_TYPES.register(
            "soul_bomb_projectile",
            () -> EntityType.Builder.<SoulBombProjectile>of(SoulBombProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(MOD_ID + ":soul_bomb_projectile"));

    public static final RegistryObject<EntityType<SharpSoulBolt>> SHARP_SOUL_BOLT = ENTITY_TYPES.register(
            "sharp_soul_bolt",
            () -> EntityType.Builder.<SharpSoulBolt>of(SharpSoulBolt::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(MOD_ID + ":sharp_soul_bolt"));

    public static final RegistryObject<EntityType<FireWallEntity>> FIRE_WALL = ENTITY_TYPES.register(
            "fire_wall",
            () -> EntityType.Builder.<FireWallEntity>of(FireWallEntity::new, MobCategory.MISC)
                    .sized(1.0F, 3.0F)
                    .clientTrackingRange(16)
                    .updateInterval(10)
                    .build(MOD_ID + ":fire_wall"));

    public static final RegistryObject<EntityType<BastionGuardServant>> BASTION_GUARD_SERVANT = ENTITY_TYPES.register(
            "bastion_guard_servant",
            () -> EntityType.Builder.of(BastionGuardServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":bastion_guard_servant"));

    public static final RegistryObject<EntityType<ZBastionGuardServant>> ZBASTION_GUARD_SERVANT = ENTITY_TYPES.register(
            "zbastion_guard_servant",
            () -> EntityType.Builder.of(ZBastionGuardServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":zbastion_guard_servant"));

    public static final RegistryObject<EntityType<WarBoar>> WARBOAR = ENTITY_TYPES.register(
            "warboar",
            () -> EntityType.Builder.of(WarBoar::new, MobCategory.MISC)
                    .sized(1.5F, 2.4F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":warboar"));

    public static final RegistryObject<EntityType<ZWarBoar>> ZWARBOAR = ENTITY_TYPES.register(
            "zwarboar",
            () -> EntityType.Builder.of(ZWarBoar::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(1.5F, 2.4F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":zwarboar"));

    public static final RegistryObject<EntityType<Guzzler>> GUZZLER = ENTITY_TYPES.register(
            "guzzler",
            () -> EntityType.Builder.of(Guzzler::new, MobCategory.MISC)
                    .sized(2.25F, 3.75F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":guzzler"));

    public static final RegistryObject<EntityType<ZGuzzler>> ZGUZZLER = ENTITY_TYPES.register(
            "zguzzler",
            () -> EntityType.Builder.of(ZGuzzler::new, MobCategory.MISC)
                    .sized(2.25F, 3.75F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":zguzzler"));

    public static final RegistryObject<EntityType<GuzzlerBoss>> GUZZLER_BOSS = ENTITY_TYPES.register(
            "guzzler_boss",
            () -> EntityType.Builder.of(GuzzlerBoss::new, MobCategory.MONSTER)
                    .sized(2.25F, 3.75F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":guzzler_boss"));

    public static final RegistryObject<EntityType<ZGuzzlerBoss>> ZGUZZLER_BOSS = ENTITY_TYPES.register(
            "zguzzler_boss",
            () -> EntityType.Builder.of(ZGuzzlerBoss::new, MobCategory.MONSTER)
                    .sized(2.25F, 3.75F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":zguzzler_boss"));

    public static final RegistryObject<EntityType<OminousSkullLord>> OMINOUS_SKULL_LORD = ENTITY_TYPES.register(
            "ominous_skull_lord",
            () -> EntityType.Builder.of(OminousSkullLord::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_skull_lord"));

    public static final RegistryObject<EntityType<OminousBoneLord>> OMINOUS_BONE_LORD = ENTITY_TYPES.register(
            "ominous_bone_lord",
            () -> EntityType.Builder.of(OminousBoneLord::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_bone_lord"));

    public static final RegistryObject<EntityType<OminousBroodMother>> OMINOUS_BROOD_MOTHER = ENTITY_TYPES.register(
            "ominous_brood_mother",
            () -> EntityType.Builder.of(OminousBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_brood_mother"));

    public static final RegistryObject<EntityType<BoneBroodMother>> BROOD_MOTHER_BONE = ENTITY_TYPES.register(
            "brood_mother_bone",
            () -> EntityType.Builder.of(BoneBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_bone"));

    public static final RegistryObject<EntityType<BoneBroodMotherServant>> BROOD_MOTHER_BONE_SERVANT = ENTITY_TYPES.register(
            "brood_mother_bone_servant",
            () -> EntityType.Builder.of(BoneBroodMotherServant::new, MobCategory.MISC)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_bone_servant"));

    public static final RegistryObject<EntityType<OminousBoneBroodMother>> OMINOUS_BROOD_MOTHER_BONE = ENTITY_TYPES.register(
            "ominous_brood_mother_bone",
            () -> EntityType.Builder.of(OminousBoneBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_brood_mother_bone"));

    public static final RegistryObject<EntityType<WebBroodMother>> BROOD_MOTHER_WEB = ENTITY_TYPES.register(
            "brood_mother_web",
            () -> EntityType.Builder.of(WebBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_web"));

    public static final RegistryObject<EntityType<WebBroodMotherServant>> BROOD_MOTHER_WEB_SERVANT = ENTITY_TYPES.register(
            "brood_mother_web_servant",
            () -> EntityType.Builder.of(WebBroodMotherServant::new, MobCategory.MISC)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_web_servant"));

    public static final RegistryObject<EntityType<OminousWebBroodMother>> OMINOUS_BROOD_MOTHER_WEB = ENTITY_TYPES.register(
            "ominous_brood_mother_web",
            () -> EntityType.Builder.of(OminousWebBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_brood_mother_web"));

    public static final RegistryObject<EntityType<CaveBroodMother>> BROOD_MOTHER_CAVE = ENTITY_TYPES.register(
            "brood_mother_cave",
            () -> EntityType.Builder.of(CaveBroodMother::new, MobCategory.MONSTER)
                    .sized(2.56F, 1.44F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_cave"));

    public static final RegistryObject<EntityType<CaveBroodMotherServant>> BROOD_MOTHER_CAVE_SERVANT = ENTITY_TYPES.register(
            "brood_mother_cave_servant",
            () -> EntityType.Builder.of(CaveBroodMotherServant::new, MobCategory.MISC)
                    .sized(2.56F, 1.44F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_cave_servant"));

    public static final RegistryObject<EntityType<OminousCaveBroodMother>> OMINOUS_BROOD_MOTHER_CAVE = ENTITY_TYPES.register(
            "ominous_brood_mother_cave",
            () -> EntityType.Builder.of(OminousCaveBroodMother::new, MobCategory.MONSTER)
                    .sized(2.56F, 1.44F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_brood_mother_cave"));

    public static final RegistryObject<EntityType<OminousIcyBroodMother>> OMINOUS_BROOD_MOTHER_ICY = ENTITY_TYPES.register(
            "ominous_brood_mother_icy",
            () -> EntityType.Builder.of(OminousIcyBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":ominous_brood_mother_icy"));

    public static final RegistryObject<EntityType<IcyBroodMother>> BROOD_MOTHER_ICY = ENTITY_TYPES.register(
            "brood_mother_icy",
            () -> EntityType.Builder.of(IcyBroodMother::new, MobCategory.MONSTER)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_icy"));

    public static final RegistryObject<EntityType<IcyBroodMotherServant>> BROOD_MOTHER_ICY_SERVANT = ENTITY_TYPES.register(
            "brood_mother_icy_servant",
            () -> EntityType.Builder.of(IcyBroodMotherServant::new, MobCategory.MISC)
                    .sized(3.2F, 1.8F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":brood_mother_icy_servant"));

    public static final RegistryObject<EntityType<LavaChickenEntity>> LAVA_CHICKEN = ENTITY_TYPES.register(
            "lava_chicken",
            () -> EntityType.Builder.of(LavaChickenEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(0.4F, 0.7F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(MOD_ID + ":lava_chicken"));

    public static final RegistryObject<EntityType<DarkLlamaServant>> DARK_LLAMA_SERVANT = ENTITY_TYPES.register(
            "dark_llama_servant",
            () -> EntityType.Builder.<DarkLlamaServant>of(DarkLlamaServant::new, MobCategory.CREATURE)
                    .sized(0.9F, 1.87F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":dark_llama_servant"));

    public static final RegistryObject<EntityType<DarkLlamaSpit>> DARK_LLAMA_SPIT = ENTITY_TYPES.register(
            "dark_llama_spit",
            () -> EntityType.Builder.<DarkLlamaSpit>of(DarkLlamaSpit::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MOD_ID + ":dark_llama_spit"));

    public static final RegistryObject<EntityType<KillerBunnyServant>> KILLER_BUNNY_SERVANT = ENTITY_TYPES.register(
            "killer_bunny",
            () -> EntityType.Builder.<KillerBunnyServant>of(KillerBunnyServant::new, MobCategory.MISC)
                    .sized(0.49F, 0.6F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":killer_bunny"));

    public static final RegistryObject<EntityType<CreeperServant>> CREEPER_SERVANT = ENTITY_TYPES.register(
            "creeper_servant",
            () -> EntityType.Builder.<CreeperServant>of(CreeperServant::new, MobCategory.MISC)
                    .sized(0.6F, 1.7F)
                    .clientTrackingRange(8)
                    .build(MOD_ID + ":creeper_servant"));

    public static final RegistryObject<EntityType<GraveColossus>> GRAVE_COLOSSUS = ENTITY_TYPES.register(
            "grave_colossus",
            () -> EntityType.Builder.<GraveColossus>of(GraveColossus::new, MobCategory.MISC)
                    .sized(2.7F, 3.9F)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":grave_colossus"));

    public static final RegistryObject<EntityType<GraveColossusSoulBomb>> GRAVE_COLOSSUS_SOUL_BOMB = ENTITY_TYPES.register(
            "grave_colossus_soul_bomb",
            () -> EntityType.Builder.<GraveColossusSoulBomb>of(GraveColossusSoulBomb::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(MOD_ID + ":grave_colossus_soul_bomb"));

    public static final RegistryObject<EntityType<GraveColossusSkull>> GRAVE_COLOSSUS_SKULL = ENTITY_TYPES.register(
            "grave_colossus_skull",
            () -> EntityType.Builder.<GraveColossusSkull>of(GraveColossusSkull::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(4)
                    .build(MOD_ID + ":grave_colossus_skull"));

    public static final RegistryObject<EntityType<NecroHaunt>> NECRO_HAUNT = ENTITY_TYPES.register(
            "necro_haunt",
            () -> EntityType.Builder.<NecroHaunt>of(NecroHaunt::new, MobCategory.MISC)
                    .sized(0.6F, 0.8F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":necro_haunt"));

    public static final RegistryObject<EntityType<NecroSummonCircle>> NECRO_SUMMON_CIRCLE = ENTITY_TYPES.register(
            "necro_summon_circle",
            () -> EntityType.Builder.<NecroSummonCircle>of(NecroSummonCircle::new, MobCategory.MISC)
                    .fireImmune()
                    .noSummon()
                    .sized(2.0F, 0.5F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build(MOD_ID + ":necro_summon_circle"));

    public static final RegistryObject<EntityType<GaleMinistrosity>> GALE_MINISTROSITY = ENTITY_TYPES.register(
            "gale_ministrosity",
            () -> EntityType.Builder.of(GaleMinistrosity::new, MobCategory.MISC)
                    .sized(0.5F, 1.0F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":gale_ministrosity"));

    public static final RegistryObject<EntityType<GaleCube>> GALE_CUBE = ENTITY_TYPES.register(
            "gale_cube",
            () -> EntityType.Builder.of(GaleCube::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(1.0F, 1.0F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":gale_cube"));

    public static final RegistryObject<EntityType<GaleMonstrosity>> GALE_MONSTROSITY = ENTITY_TYPES.register(
            "gale_monstrosity",
            () -> EntityType.Builder.of(GaleMonstrosity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(4.0F, 5.4F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":gale_monstrosity"));

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}
