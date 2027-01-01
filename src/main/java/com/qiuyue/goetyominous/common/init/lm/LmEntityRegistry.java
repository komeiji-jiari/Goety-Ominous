package com.qiuyue.goetyominous.common.init.lm;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.lm.AmbusherServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.AncientGuardianServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.AnnihilationPursuerServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.BeheadedKnightServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.BomberServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.ChoruslingServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.CloudGolemServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.DuneSentinelServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.EndersentServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.FlameDrifterServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.FlamebornGuardServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.FlamebornWarriorServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.FracturedApostleServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.FracturedServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.FrostbittenGolemServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.HauntedGuardServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.HauntedKnightServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.HoveringHurricaneServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.LavaEaterServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.OvergrownColossusServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.PossessedPaladinServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.ResurrectedKnightServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.ShulkerMimicServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.SkeletosaurusServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.SpikebugServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.TheObliteratorServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.WanderingEyeServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.WarpedFungussusServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.WitheredAbominationServant;
import com.qiuyue.goetyominous.common.entities.ally.lm.obliterator.TheObliteratorClone;
import com.qiuyue.goetyominous.common.entities.ally.lm.obliterator.TheObliteratorCloneArmed;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.AnnihilationBomb;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.AnnihilationExplosion;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.AnnihilationFlameStrike;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.BigShulkerBullet;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.FallingSoulBlade;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.FireBreath;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.FireColumnEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.IceShockwaveEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.IceShockwaveSpawner;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.IceSpikeEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.ShockwaveEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulBlade;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulPillar;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulPillarExplosionEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulJavelin;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulShield;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulStrike;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SoulTrident;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.ThrownKnight;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.ThrownPhantomDagger;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.CloudEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.DuneSentinelBomb;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.EntityThrown;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.GravityBigShulkerBullet;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.ElectricityEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.EnergyBeamEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.LightningBoltEntity;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.PoisonousShockwave;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.SmallAnnihilationBomb;
import com.qiuyue.goetyominous.common.entities.ally.lm.projectile.Tornado;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class LmEntityRegistry {

    private static final DeferredRegister<EntityType<?>> LM_ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GoetyOminous.MOD_ID);

    public static final RegistryObject<EntityType<OvergrownColossusServant>> OVERGROWN_COLOSSUS_SERVANT =
            LM_ENTITIES.register("overgrown_colossus_servant",
                    () -> EntityType.Builder.of(OvergrownColossusServant::new, MobCategory.MONSTER)
                            .sized(2.0F, 2.6F)
                            .build(GoetyOminous.MOD_ID + ":overgrown_colossus_servant"));

    public static final RegistryObject<EntityType<FrostbittenGolemServant>> FROSTBITTEN_GOLEM_SERVANT =
            LM_ENTITIES.register("frostbitten_golem_servant",
                    () -> EntityType.Builder.of(FrostbittenGolemServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 2.5F)
                            .build(GoetyOminous.MOD_ID + ":frostbitten_golem_servant"));

    public static final RegistryObject<EntityType<AncientGuardianServant>> ANCIENT_GUARDIAN_SERVANT =
            LM_ENTITIES.register("ancient_guardian_servant",
                    () -> EntityType.Builder.of(AncientGuardianServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 2.25F)
                            .build(GoetyOminous.MOD_ID + ":ancient_guardian_servant"));

    public static final RegistryObject<EntityType<IceShockwaveSpawner>> ICE_SHOCKWAVE_SPAWNER =
            LM_ENTITIES.register("ice_shockwave_spawner",
                    () -> EntityType.Builder.<IceShockwaveSpawner>of(IceShockwaveSpawner::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":ice_shockwave_spawner"));

    public static final RegistryObject<EntityType<IceShockwaveEntity>> ICE_SHOCKWAVE =
            LM_ENTITIES.register("ice_shockwave",
                    () -> EntityType.Builder.<IceShockwaveEntity>of(IceShockwaveEntity::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":ice_shockwave"));

    public static final RegistryObject<EntityType<IceSpikeEntity>> ICE_SPIKE =
            LM_ENTITIES.register("ice_spike",
                    () -> EntityType.Builder.<IceSpikeEntity>of(IceSpikeEntity::new, MobCategory.MISC)
                            .sized(0.6F, 1.95F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":ice_spike"));

    public static final RegistryObject<EntityType<TheObliteratorServant>> THE_OBLITERATOR_SERVANT =
            LM_ENTITIES.register("the_obliterator_servant",
                    () -> EntityType.Builder.of(TheObliteratorServant::new, MobCategory.MONSTER)
                            .sized(3.0F, 5.0F)
                            .fireImmune()
                            .build(GoetyOminous.MOD_ID + ":the_obliterator_servant"));

    // 碰撞箱尺寸照抄传奇怪物的 posessed_paladin：1.0 宽 x 3.0 高。
    public static final RegistryObject<EntityType<PossessedPaladinServant>> POSSESSED_PALADIN_SERVANT =
            LM_ENTITIES.register("possessed_paladin_servant",
                    () -> EntityType.Builder.of(PossessedPaladinServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 3.0F)
                            .build(GoetyOminous.MOD_ID + ":possessed_paladin_servant"));

    public static final RegistryObject<EntityType<PoisonousShockwave>> POISONOUS_SHOCKWAVE =
            LM_ENTITIES.register("poisonous_shockwave",
                    () -> EntityType.Builder.<PoisonousShockwave>of(PoisonousShockwave::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(1)
                            .build(GoetyOminous.MOD_ID + ":poisonous_shockwave"));

    // 参数逐项照抄传奇怪物 ModEntities:244 的 soul_strike：
    // MISC 分类、1.0 见方的碰撞箱、客户端 6 格追踪、每 2 tick 同步一次、免疫火焰。
    //
    // ⚠️ 它<b>没有模型也没有贴图</b>，外观全靠粒子，所以渲染器注册的是 EmptyRenderer，
    //    这不是漏了东西。详见 SoulStrike 的类注释。
    public static final RegistryObject<EntityType<SoulStrike>> SOUL_STRIKE =
            LM_ENTITIES.register("soul_strike",
                    () -> EntityType.Builder.<SoulStrike>of(SoulStrike::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":soul_strike"));

    // 参数逐项照抄传奇怪物 ModEntities:289 的 thrown_phantom_dagger：
    // MISC 分类（不参与生物生成、不被当成怪）、0.75 的碰撞箱、客户端 6 格追踪距离
    // （匕首飞得快，近了会一卡一卡）、每 2 tick 同步一次（默认是 3）、免疫火焰。
    public static final RegistryObject<EntityType<ThrownPhantomDagger>> THROWN_PHANTOM_DAGGER =
            LM_ENTITIES.register("thrown_phantom_dagger",
                    () -> EntityType.Builder.<ThrownPhantomDagger>of(ThrownPhantomDagger::new, MobCategory.MISC)
                            .sized(0.75F, 0.75F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":thrown_phantom_dagger"));

    public static final RegistryObject<EntityType<SoulBlade>> SOUL_BLADE_UNDERGROUND =
            LM_ENTITIES.register("underground_soul_blade",
                    () -> EntityType.Builder.<SoulBlade>of(SoulBlade::new, MobCategory.MISC)
                            .sized(1.0F, 3.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":underground_soul_blade"));

    public static final RegistryObject<EntityType<FallingSoulBlade>> FALLING_SOUL_BLADE =
            LM_ENTITIES.register("falling_soul_blade",
                    () -> EntityType.Builder.<FallingSoulBlade>of(FallingSoulBlade::new, MobCategory.MISC)
                            .sized(1.0F, 3.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":falling_soul_blade"));

    public static final RegistryObject<EntityType<SoulShield>> SOUL_SHIELD =
            LM_ENTITIES.register("soul_shield",
                    () -> EntityType.Builder.<SoulShield>of(SoulShield::new, MobCategory.MISC)
                            .sized(1.75F, 2.75F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":soul_shield"));

    // 参数逐项照抄传奇怪物 ModEntities:194 的 soul_trident：
    // MISC 分类、1.0 见方的碰撞箱、客户端 4 格追踪、每 20 tick 同步一次（默认是 3）。
    //
    // ⚠️ 追踪距离和同步频率都<b>比别的弹射物低得多</b>，看着像抄错了，但这就是原版的数值。
    //    原因大概是：灵魂三叉戟从扔出去到插地只有 1 秒多，玩家基本不会贴着它看，
    //    而且它插地时会自己炸出一圈灵魂柱 —— 真正的演出在那圈柱子上，不在戟本身。
    //    另外它<b>没有</b> fireImmune()，也和别的弹射物不一样，同样是照抄原版（原版就漏了）。
    public static final RegistryObject<EntityType<SoulTrident>> SOUL_TRIDENT =
            LM_ENTITIES.register("soul_trident",
                    () -> EntityType.Builder.<SoulTrident>of(SoulTrident::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(4).updateInterval(20)
                            .build(GoetyOminous.MOD_ID + ":soul_trident"));

    public static final RegistryObject<EntityType<SoulJavelin>> SOUL_JAVELIN =
            LM_ENTITIES.register("soul_javelin",
                    () -> EntityType.Builder.<SoulJavelin>of(SoulJavelin::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(4).updateInterval(20)
                            .build(GoetyOminous.MOD_ID + ":soul_javelin"));

    // 参数逐项照抄传奇怪物 ModEntities:161 的 soul_pillar_explosion：
    // MISC 分类、1.0 宽 x 3.0 高、客户端 6 格追踪、每 2 tick 同步一次、免疫火焰。
    //
    // ⚠️ 这一条以前是「借」传奇怪物自己的注册项的（三叉戟那边直接 new 它的类）。
    //    现在三叉戟要搬成我们自己的类，这个爆炸实体也只能跟着搬 ——
    //    否则我们的三叉戟就得去 new 别人的类，等于没搬干净。
    public static final RegistryObject<EntityType<SoulPillarExplosionEntity>> SOUL_PILLAR_EXPLOSION =
            LM_ENTITIES.register("soul_pillar_explosion",
                    () -> EntityType.Builder.<SoulPillarExplosionEntity>of(SoulPillarExplosionEntity::new, MobCategory.MISC)
                            .sized(1.0F, 3.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":soul_pillar_explosion"));

    public static final RegistryObject<EntityType<SoulPillar>> SOUL_PILLAR =
            LM_ENTITIES.register("soul_pillar",
                    () -> EntityType.Builder.<SoulPillar>of(SoulPillar::new, MobCategory.MISC)
                            .sized(1.0F, 3.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":soul_pillar"));

    public static final RegistryObject<EntityType<HoveringHurricaneServant>> HOVERING_HURRICANE_SERVANT =
            LM_ENTITIES.register("hovering_hurricane_servant",
                    () -> EntityType.Builder.of(HoveringHurricaneServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.0F)
                            .build(GoetyOminous.MOD_ID + ":hovering_hurricane_servant"));

    public static final RegistryObject<EntityType<Tornado>> TORNADO =
            LM_ENTITIES.register("tornado",
                    () -> EntityType.Builder.<Tornado>of(Tornado::new, MobCategory.MISC)
                            .sized(1.5F, 3.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":tornado"));

    public static final RegistryObject<EntityType<CloudGolemServant>> CLOUD_GOLEM_SERVANT =
            LM_ENTITIES.register("cloud_golem_servant",
                    () -> EntityType.Builder.of(CloudGolemServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 2.5F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":cloud_golem_servant"));

    public static final RegistryObject<EntityType<WanderingEyeServant>> WANDERING_EYE_SERVANT =
            LM_ENTITIES.register("wandering_eye_servant",
                    () -> EntityType.Builder.of(WanderingEyeServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 1.75F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":wandering_eye_servant"));

    public static final RegistryObject<EntityType<ShulkerMimicServant>> SHULKER_MIMIC_SERVANT =
            LM_ENTITIES.register("shulker_mimic_servant",
                    () -> EntityType.Builder.of(ShulkerMimicServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 2.5F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":shulker_mimic_servant"));

    public static final RegistryObject<EntityType<BigShulkerBullet>> BIG_SHULKER_BULLET =
            LM_ENTITIES.register("big_shulker_bullet",
                    () -> EntityType.Builder.<BigShulkerBullet>of(BigShulkerBullet::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":big_shulker_bullet"));

    public static final RegistryObject<EntityType<GravityBigShulkerBullet>> GRAVITY_BIG_SHULKER_BULLET =
            LM_ENTITIES.register("gravity_big_shulker_bullet",
                    () -> EntityType.Builder.<GravityBigShulkerBullet>of(GravityBigShulkerBullet::new, MobCategory.MISC)
                            .sized(1.5F, 1.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":gravity_big_shulker_bullet"));

    public static final RegistryObject<EntityType<CloudEntity>> CLOUD =
            LM_ENTITIES.register("cloud",
                    () -> EntityType.Builder.<CloudEntity>of(CloudEntity::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(4).updateInterval(20)
                            .build(GoetyOminous.MOD_ID + ":cloud"));

    public static final RegistryObject<EntityType<EnergyBeamEntity>> ENERGY_BEAM =
            LM_ENTITIES.register("energy_beam",
                    () -> EntityType.Builder.<EnergyBeamEntity>of(EnergyBeamEntity::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":energy_beam"));

    public static final RegistryObject<EntityType<ElectricityEntity>> ELECTRIC_BURST =
            LM_ENTITIES.register("electric_burst",
                    () -> EntityType.Builder.<ElectricityEntity>of(ElectricityEntity::new, MobCategory.MISC)
                            .sized(1.0F, 4.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":electric_burst"));

    public static final RegistryObject<EntityType<LightningBoltEntity>> LIGHTNING_STRIKE =
            LM_ENTITIES.register("lightning_strike",
                    () -> EntityType.Builder.<LightningBoltEntity>of(LightningBoltEntity::new, MobCategory.MISC)
                            .sized(1.0F, 4.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":lightning_strike"));

    public static final RegistryObject<EntityType<AnnihilationPursuerServant>> ANNIHILATION_PURSUER_SERVANT =
            LM_ENTITIES.register("annihilation_pursuer_servant",
                    () -> EntityType.Builder.of(AnnihilationPursuerServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 5.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":annihilation_pursuer_servant"));

    public static final RegistryObject<EntityType<FlameDrifterServant>> FLAME_DRIFTER_SERVANT =
            LM_ENTITIES.register("flame_drifter_servant",
                    () -> EntityType.Builder.of(FlameDrifterServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 1.5F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":flame_drifter_servant"));

    public static final RegistryObject<EntityType<BeheadedKnightServant>> BEHEADED_KNIGHT_SERVANT =
            LM_ENTITIES.register("beheaded_knight_servant",
                    () -> EntityType.Builder.of(BeheadedKnightServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 4.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":beheaded_knight_servant"));

    public static final RegistryObject<EntityType<ResurrectedKnightServant>> RESURRECTED_KNIGHT_SERVANT =
            LM_ENTITIES.register("resurrected_knight_servant",
                    () -> EntityType.Builder.of(ResurrectedKnightServant::new, MobCategory.MONSTER)
                            .sized(1.25F, 3.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":resurrected_knight_servant"));

    public static final RegistryObject<EntityType<EndersentServant>> ENDERSENT_SERVANT =
            LM_ENTITIES.register("chorusent",
                    () -> EntityType.Builder.of(EndersentServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 6.0F)
                            .build(GoetyOminous.MOD_ID + ":chorusent"));

    public static final RegistryObject<EntityType<ChoruslingServant>> CHORUSLING_SERVANT =
            LM_ENTITIES.register("chorusling_servant",
                    () -> EntityType.Builder.of(ChoruslingServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.5F)
                            .build(GoetyOminous.MOD_ID + ":chorusling_servant"));

    public static final RegistryObject<EntityType<FracturedServant>> FRACTURED_SERVANT =
            LM_ENTITIES.register("fractured_servant",
                    () -> EntityType.Builder.of(FracturedServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":fractured_servant"));

    public static final RegistryObject<EntityType<FracturedApostleServant>> FRACTURED_APOSTLE_SERVANT =
            LM_ENTITIES.register("fractured_apostle_servant",
                    () -> EntityType.Builder.of(FracturedApostleServant::new, MobCategory.MONSTER)
                            .sized(1.25F, 2.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":fractured_apostle_servant"));

    public static final RegistryObject<EntityType<HauntedKnightServant>> HAUNTED_KNIGHT_SERVANT =
            LM_ENTITIES.register("haunted_knight_servant",
                    () -> EntityType.Builder.of(HauntedKnightServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.5F)
                            .build(GoetyOminous.MOD_ID + ":haunted_knight_servant"));

    public static final RegistryObject<EntityType<HauntedGuardServant>> HAUNTED_GUARD_SERVANT =
            LM_ENTITIES.register("haunted_guard_servant",
                    () -> EntityType.Builder.of(HauntedGuardServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.5F)
                            .build(GoetyOminous.MOD_ID + ":haunted_guard_servant"));

    public static final RegistryObject<EntityType<AmbusherServant>> AMBUSHER_SERVANT =
            LM_ENTITIES.register("ambusher_servant",
                    () -> EntityType.Builder.of(AmbusherServant::new, MobCategory.MONSTER)
                            .sized(1.5F, 1.5F)
                            .build(GoetyOminous.MOD_ID + ":ambusher_servant"));

    public static final RegistryObject<EntityType<SpikebugServant>> SPIKY_BUG_SERVANT =
            LM_ENTITIES.register("spiky_bug_servant",
                    () -> EntityType.Builder.of(SpikebugServant::new, MobCategory.MONSTER)
                            .sized(0.7F, 0.5F)
                            .build(GoetyOminous.MOD_ID + ":spiky_bug_servant"));

    public static final RegistryObject<EntityType<BomberServant>> BOMBER_SERVANT =
            LM_ENTITIES.register("bomber_servant",
                    () -> EntityType.Builder.of(BomberServant::new, MobCategory.MONSTER)
                            .sized(0.5F, 1.0F)
                            .build(GoetyOminous.MOD_ID + ":bomber_servant"));

    public static final RegistryObject<EntityType<WarpedFungussusServant>> WARPED_FUNGUSSUS_SERVANT =
            LM_ENTITIES.register("warped_fungussus_servant",
                    () -> EntityType.Builder.of(WarpedFungussusServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 2.5F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":warped_fungussus_servant"));

    public static final RegistryObject<EntityType<LavaEaterServant>> LAVA_EATER_SERVANT =
            LM_ENTITIES.register("lava_eater_servant",
                    () -> EntityType.Builder.of(LavaEaterServant::new, MobCategory.MONSTER)
                            .sized(2.0F, 1.75F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":lava_eater_servant"));

    public static final RegistryObject<EntityType<SkeletosaurusServant>> SKELETOSAURUS_SERVANT =
            LM_ENTITIES.register("skeletosaurus_servant",
                    () -> EntityType.Builder.of(SkeletosaurusServant::new, MobCategory.MONSTER)
                            .sized(3.0F, 3.5F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":skeletosaurus_servant"));

    public static final RegistryObject<EntityType<WitheredAbominationServant>> WITHERED_ABOMINATION_SERVANT =
            LM_ENTITIES.register("withered_abomination_servant",
                    () -> EntityType.Builder.of(WitheredAbominationServant::new, MobCategory.MONSTER)
                            .sized(3.0F, 2.5F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":withered_abomination_servant"));

    public static final RegistryObject<EntityType<DuneSentinelServant>> DUNE_SENTINEL_SERVANT =
            LM_ENTITIES.register("dune_sentinel_servant",
                    () -> EntityType.Builder.of(DuneSentinelServant::new, MobCategory.MONSTER)
                            .sized(1.25F, 4.0F)
                            .build(GoetyOminous.MOD_ID + ":dune_sentinel_servant"));

    public static final RegistryObject<EntityType<DuneSentinelBomb>> DUNE_SENTINEL_BOMB =
            LM_ENTITIES.register("dune_sentinel_bomb",
                    () -> EntityType.Builder.<DuneSentinelBomb>of(DuneSentinelBomb::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20)
                            .build(GoetyOminous.MOD_ID + ":dune_sentinel_bomb"));

    public static final RegistryObject<EntityType<ShockwaveEntity>> SHOCKWAVE =
            LM_ENTITIES.register("shockwave",
                    () -> EntityType.Builder.<ShockwaveEntity>of(ShockwaveEntity::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":shockwave"));

    public static final RegistryObject<EntityType<ThrownKnight>> THROWN_KNIGHT =
            LM_ENTITIES.register("thrown_knight",
                    () -> EntityType.Builder.<ThrownKnight>of(ThrownKnight::new, MobCategory.MISC)
                            .sized(1.5F, 1.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":thrown_knight"));

    public static final RegistryObject<EntityType<FlamebornWarriorServant>> FLAMEBORN_WARRIOR_SERVANT =
            LM_ENTITIES.register("flameborn_warrior_servant",
                    () -> EntityType.Builder.of(FlamebornWarriorServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 3.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":flameborn_warrior_servant"));

    public static final RegistryObject<EntityType<FlamebornGuardServant>> FLAMEBORN_GUARD_SERVANT =
            LM_ENTITIES.register("flameborn_guard_servant",
                    () -> EntityType.Builder.of(FlamebornGuardServant::new, MobCategory.MONSTER)
                            .sized(1.0F, 3.0F).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":flameborn_guard_servant"));

    public static final RegistryObject<EntityType<FireColumnEntity>> FIRE_PILLAR =
            LM_ENTITIES.register("fire_pillar",
                    () -> EntityType.Builder.<FireColumnEntity>of(FireColumnEntity::new, MobCategory.MISC)
                            .sized(0.75F, 0.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":fire_pillar"));

    public static final RegistryObject<EntityType<FireBreath>> FIRE_BREATH =
            LM_ENTITIES.register("fire_breath",
                    () -> EntityType.Builder.<FireBreath>of(FireBreath::new, MobCategory.MISC)
                            .sized(0.75F, 0.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":fire_breath"));

    public static final RegistryObject<EntityType<SmallAnnihilationBomb>> SMALL_ANNIHILATION_BOMB =
            LM_ENTITIES.register("small_annihilation_bomb",
                    () -> EntityType.Builder.<SmallAnnihilationBomb>of(SmallAnnihilationBomb::new, MobCategory.MISC)
                            .sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":small_annihilation_bomb"));

    public static final RegistryObject<EntityType<AnnihilationExplosion>> ANNIHILATION_EXPLOSION =
            LM_ENTITIES.register("annihilation_explosion",
                    () -> EntityType.Builder.<AnnihilationExplosion>of(AnnihilationExplosion::new, MobCategory.MISC)
                            .sized(2.25F, 3.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":annihilation_explosion"));

    public static final RegistryObject<EntityType<AnnihilationFlameStrike>> ANNIHILATION_FLAME_STRIKE =
            LM_ENTITIES.register("annihilation_flame_strike",
                    () -> EntityType.Builder.<AnnihilationFlameStrike>of(AnnihilationFlameStrike::new, MobCategory.MISC)
                            .sized(1.0F, 2.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":annihilation_flame_strike"));

    public static final RegistryObject<EntityType<EntityThrown>> ENTITY_THROWN =
            LM_ENTITIES.register("entity_thrown",
                    () -> EntityType.Builder.<EntityThrown>of(EntityThrown::new, MobCategory.MISC)
                            .sized(1.5F, 1.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":entity_thrown"));

    public static final RegistryObject<EntityType<TheObliteratorClone>> THE_OBLITERATOR_CLONE =
            LM_ENTITIES.register("the_obliterator_clone",
                    () -> EntityType.Builder.<TheObliteratorClone>of(TheObliteratorClone::new, MobCategory.MISC)
                            .sized(2.0F, 2.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":the_obliterator_clone"));

    public static final RegistryObject<EntityType<TheObliteratorCloneArmed>> THE_OBLITERATOR_CLONE_ARMED =
            LM_ENTITIES.register("the_obliterator_clone_armed",
                    () -> EntityType.Builder.<TheObliteratorCloneArmed>of(TheObliteratorCloneArmed::new, MobCategory.MISC)
                            .sized(2.0F, 2.5F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":the_obliterator_clone_armed"));

    public static final RegistryObject<EntityType<AnnihilationBomb>> ANNIHILATION_BOMB =
            LM_ENTITIES.register("annihilation_bomb",
                    () -> EntityType.Builder.<AnnihilationBomb>of(AnnihilationBomb::new, MobCategory.MISC)
                            .sized(2.0F, 2.0F).clientTrackingRange(6).updateInterval(2).fireImmune()
                            .build(GoetyOminous.MOD_ID + ":annihilation_bomb"));

    public static void register(IEventBus modEventBus) {
        LM_ENTITIES.register(modEventBus);
    }
}
