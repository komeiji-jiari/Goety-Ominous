package com.qiuyue.goetyominous;

import com.Polarice3.Goety.api.entities.ally.illager.IllagerType;
import com.Polarice3.Goety.common.entities.ally.BlackWolf;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.common.entities.neutral.ZPiglinServant;
import com.Polarice3.Goety.common.items.curios.EternalCauldronItem;
import com.qiuyue.goetyominous.common.blocks.trial.TrialBlocks;
import com.qiuyue.goetyominous.common.entities.ally.illager.BoundPyrologer;
import com.qiuyue.goetyominous.common.entities.ally.illager.ImperialChasseurServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.RogueChasseurServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.PyrologerServant;
import com.qiuyue.goetyominous.common.explore.ExploreEvents;
import com.qiuyue.goetyominous.common.blocks.trial.TrialSounds;
import com.qiuyue.goetyominous.common.entities.ally.illager.ConquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.InquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.SkeletonConquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.ZInquillagerServant;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractDredenEntity;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractHurricane;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractMiredEntity;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractUrbhadhach;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CrimsonSpiderServant;
import com.qiuyue.goetyominous.common.entities.hostile.Scorch;
import com.qiuyue.goetyominous.common.entities.hostile.lavachicken.LavaChickenEntity;
import com.qiuyue.goetyominous.common.entities.hostile.cultists.Disciple;
import com.qiuyue.goetyominous.common.entities.hostile.BoggedEntity;
import com.qiuyue.goetyominous.common.entities.hostile.BreezeEntity;
import com.qiuyue.goetyominous.common.entities.hostile.GuzzlerBoss;
import com.qiuyue.goetyominous.common.entities.hostile.ZGuzzlerBoss;
import com.qiuyue.goetyominous.common.entities.hostile.ZWarBoar;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBoneLord;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.CaveBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousCaveBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.IcyBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousIcyBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.WebBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousWebBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.BoneBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBoneBroodMother;
import com.qiuyue.goetyominous.common.entities.hostile.BroodMotherFire;
import com.qiuyue.goetyominous.common.entities.hostile.OminousBroodMotherFire;
import com.qiuyue.goetyominous.common.entities.ally.mobs.BoneBroodMotherServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.IcyBroodMotherServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WebBroodMotherServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.BroodMotherFireServant;
import com.qiuyue.goetyominous.common.entities.hostile.OminousSkullLord;
import com.qiuyue.goetyominous.common.entities.hostile.cultists.*;
import com.qiuyue.goetyominous.common.init.*;
import com.qiuyue.goetyominous.common.items.CogCrossbowItem;
import com.qiuyue.goetyominous.common.network.ModNetwork;
import com.qiuyue.goetyominous.common.research.ResearchList;
import com.qiuyue.goetyominous.common.ritual.FelRitualType;
import com.qiuyue.goetyominous.common.world.ModMobSpawnBiomeModifier;
import com.qiuyue.goetyominous.common.worldgen.crypt.CryptStructures;
import com.qiuyue.goetyominous.common.worldgen.jigsaw.TrialJigsaw;
import com.qiuyue.goetyominous.compat.mod.*;
import com.qiuyue.goetyominous.config.ExpeditionConfig;
import com.qiuyue.goetyominous.config.MobsConfig;
import com.qiuyue.goetyominous.config.SpellConfig;
import com.qiuyue.goetyominous.config.WorldGenConfig;
import com.qiuyue.goetyominous.common.entities.ally.illager.CrimsonGuardServant;
import com.qiuyue.goetyominous.common.entities.ally.illager.train.GoetyOminousType;
import com.qiuyue.goetyominous.common.entities.ally.mobs.*;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractStormNecromancer;
import com.qiuyue.goetyominous.common.entities.hostile.SunkenNecromancer;
import com.qiuyue.goetyominous.common.entities.hostile.grimmonarch.GrimMonarchEntity;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.CrimsonGuard;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.ImperialChasseur;
import com.qiuyue.goetyominous.common.entities.hostile.illagers.Pyrologer;
import com.qiuyue.goetyominous.common.entities.hostile.piglin.HostileFungusThrower;
import com.qiuyue.goetyominous.common.entities.hostile.piglin.PiglinShaman;
import com.qiuyue.goetyominous.common.entities.hostile.piglin.ZHostileFungusThrower;
import com.qiuyue.goetyominous.common.items.ModItems;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.config.ClientConfig;
import com.qiuyue.goetyominous.compat.curios.CuriosIntegration;
import com.qiuyue.goetyominous.compat.patchouli.GaleCubeMultiblocks;
import com.qiuyue.goetyominous.compat.patchouli.GraveColossusMultiblocks;
import com.qiuyue.goetyominous.config.WeaponConfig;
import com.qiuyue.goetyominous.utils.BuiltinPacksRegistry;
import com.qiuyue.goetyominous.client.OminousIconRotation;
import com.qiuyue.goetyominous.utils.ModRituals;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.FileAlreadyExistsException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static net.minecraftforge.fml.loading.LogMarkers.CORE;

@Mod(GoetyOminous.MOD_ID)
public class GoetyOminous {

    public static final String MOD_ID = "goetyominous";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final com.Polarice3.Goety.api.magic.SpellType FEL =
            com.goety_soul_witch.registry.ModSpellType.FEL;

    public GoetyOminous() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addAttributes);
        modEventBus.addListener(this::loadComplete);
        modEventBus.addListener(BuiltinPacksRegistry::register);
        modEventBus.addListener(this::onClientSetup);
        ModNetwork.init();
        ExploreEvents.register();
        ModEntityTypes.register(modEventBus);
        ModContainerTypes.register(modEventBus);
        var biomeModifiers = DeferredRegister.create(
                ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, GoetyOminous.MOD_ID);
        biomeModifiers.register(modEventBus);
        biomeModifiers.register("mob_spawns", ModMobSpawnBiomeModifier::makeCodec);
        ModSounds.init();
        ModParticleTypes.init();
        ModEffects.init();
        ModPotions.init();
        ModBannerPatterns.init();
        ModLootFunctions.register(modEventBus);
        ModLootConditions.register(modEventBus);
        ModEnchantments.init();
        ModItems.init();
        ModBlocks.register(modEventBus);
        TrialSounds.register(modEventBus);
        TrialBlocks.register(modEventBus);
        ModProcessorTypes.register(modEventBus);
        TrialJigsaw.STRUCTURE_TYPES.register(modEventBus);
        CryptStructures.STRUCTURE_TYPES.register(modEventBus);
        CryptStructures.PLACEMENT_TYPES.register(modEventBus);
        com.qiuyue.goetyominous.common.worldgen.galesanctum.GaleSanctumStructures.STRUCTURE_TYPES.register(modEventBus);
        com.qiuyue.goetyominous.common.worldgen.galesanctum.GaleSanctumStructures.PLACEMENT_TYPES.register(modEventBus);
        com.qiuyue.goetyominous.common.worldgen.galesanctum.GaleSanctumStructures.PROCESSOR_TYPES.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModRituals.register(modEventBus);
        ModCreativeTab.registerMainTabItems(com.goety_soul_witch.registry.ModItems.ITEMS);
        ModCreativeTab.registerMainTabItems(com.goety_soul_witch.registry.GoetyOminousItems.ITEMS);
        ModCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);
        com.Polarice3.Goety.api.ritual.RitualType.addRitualType("fel",
                new FelRitualType("fel"));
        MinecraftForge.EVENT_BUS.addListener((LivingAttackEvent event) -> {
            if (event.getSource().getDirectEntity() instanceof AbstractArrow arrow
                    && arrow.getPersistentData().getBoolean("goetyominous:no_invul")) {
                event.getEntity().invulnerableTime = 0;
            }
        });

        getOrCreateDirectory(FMLPaths.CONFIGDIR.get().resolve("goetyominous"), "goetyominous");
        com.qiuyue.goetyominous.compat.ac.AcCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.am.AmCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.ua.UaCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.sar.SarCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.lm.LmCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.pp.PpCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.mm.MmCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.of.OfCompatManager.registerConfig();
        com.qiuyue.goetyominous.compat.ee.EeCompatManager.registerConfig();

        if (com.qiuyue.goetyominous.compat.mod.IronsSpellbooksCompat.isLoaded()) {
            com.qiuyue.goetyominous.compat.iss.IssCompatManager.init(modEventBus);
        }

        if (SavageRavageCompat.isSavageRavageLoaded()) {
            com.qiuyue.goetyominous.compat.sar.SarCompatManager.init(modEventBus);
        }

        if (UpgradeAquaticCompat.isUpgradeAquaticLoaded()) {
            com.qiuyue.goetyominous.compat.ua.UaCompatManager.init(modEventBus);
        }

        if (MutantMoreCompat.isMutantMoreLoaded()) {
            com.qiuyue.goetyominous.compat.mm.MmCompatManager.init(modEventBus);
        }

        if (LegendaryMonstersCompat.isLegendaryMonstersLoaded()) {
            com.qiuyue.goetyominous.compat.lm.LmCompatManager.init(modEventBus);
        }

        if (OpposingForceCompat.isOpposingForceLoaded()) {
            com.qiuyue.goetyominous.compat.of.OfCompatManager.init(modEventBus);
        }

        if (AlexMobsCompat.isAlexMobsLoaded()) {
            com.qiuyue.goetyominous.compat.am.AmCompatManager.init(modEventBus);
        }

        if (AlexCavesCompat.isAlexCavesLoaded()) {
            com.qiuyue.goetyominous.compat.ac.AcCompatManager.init(modEventBus);
        }

        if (PiglinProliferationCompat.isLoaded()) {
            com.qiuyue.goetyominous.compat.pp.PpCompatManager.init(modEventBus);
        }

        if (com.qiuyue.goetyominous.compat.mod.EndergeticCompat.isLoaded()) {
            com.qiuyue.goetyominous.compat.ee.EeCompatManager.init(modEventBus);
        }

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, AttributesConfig.SPEC,
                "goetyominous/goetyominous-attributes.toml");
        AttributesConfig.loadConfig(AttributesConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-attributes.toml").toString());

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, MobsConfig.SPEC,
                "goetyominous/goetyominous-mobs.toml");
        MobsConfig.loadConfig(MobsConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-mobs.toml").toString());

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ExpeditionConfig.SPEC,
                "goetyominous/goetyominous-expeditions.toml");
        ExpeditionConfig.loadConfig(ExpeditionConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-expeditions.toml").toString());

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SpellConfig.SPEC,
                "goetyominous/goetyominous-spells.toml");
        SpellConfig.loadConfig(SpellConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-spells.toml").toString());

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, WeaponConfig.SPEC,
                "goetyominous/goetyominous-weapons.toml");
        WeaponConfig.loadConfig(WeaponConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-weapons.toml").toString());

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, WorldGenConfig.SPEC,
                "goetyominous/goetyominous-worldgen.toml");
        WorldGenConfig.loadConfig(WorldGenConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-worldgen.toml").toString());

        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC,
                "goetyominous/goetyominous-client.toml");
        ClientConfig.loadConfig(ClientConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-client.toml").toString());

    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        new CuriosIntegration().setup(event);
        if (PatchouliCompat.isLoaded()) {
            GraveColossusMultiblocks.setup();
            GaleCubeMultiblocks.setup();
        }

        event.enqueueWork(() -> {
            net.minecraftforge.common.brewing.BrewingRecipeRegistry.addRecipe(
                    new com.Polarice3.Goety.utils.ModPotionUtil(
                            net.minecraft.world.item.Items.WARPED_FUNGUS.getDefaultInstance(),
                            net.minecraft.world.item.crafting.Ingredient.of(
                                    net.minecraft.world.item.Items.LILY_OF_THE_VALLEY),
                            new net.minecraft.world.item.ItemStack(
                                    com.qiuyue.goetyominous.common.items.ModItems.ACID_FUNGUS.get())
                    ));
            net.minecraftforge.common.brewing.BrewingRecipeRegistry.addRecipe(
                    new com.Polarice3.Goety.utils.ModPotionUtil(
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    net.minecraft.world.item.alchemy.Potions.AWKWARD),
                            net.minecraft.world.item.crafting.Ingredient.of(
                                    com.qiuyue.goetyominous.common.items.ModItems.BREEZE_ROD.get()),
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    ModPotions.WIND_CHARGED.get())));
            net.minecraftforge.common.brewing.BrewingRecipeRegistry.addRecipe(
                    new com.Polarice3.Goety.utils.ModPotionUtil(
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    net.minecraft.world.item.alchemy.Potions.AWKWARD),
                            net.minecraft.world.item.crafting.Ingredient.of(
                                    net.minecraft.world.item.Items.SLIME_BLOCK),
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    ModPotions.OOZING.get())));
            net.minecraftforge.common.brewing.BrewingRecipeRegistry.addRecipe(
                    new com.Polarice3.Goety.utils.ModPotionUtil(
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    net.minecraft.world.item.alchemy.Potions.AWKWARD),
                            net.minecraft.world.item.crafting.Ingredient.of(
                                    net.minecraft.world.item.Items.STONE),
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    ModPotions.INFESTED.get())));
            net.minecraftforge.common.brewing.BrewingRecipeRegistry.addRecipe(
                    new com.Polarice3.Goety.utils.ModPotionUtil(
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    net.minecraft.world.item.alchemy.Potions.AWKWARD),
                            net.minecraft.world.item.crafting.Ingredient.of(
                                    net.minecraft.world.item.Items.COBWEB),
                            com.Polarice3.Goety.utils.ModPotionUtil.setPotion(
                                    ModPotions.WEAVING.get())));
        });

        SpawnPlacements.register(ModEntityTypes.DREDEN.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) ->
                        level.getDifficulty() != Difficulty.PEACEFUL
                                && Monster.isDarkEnoughToSpawn(level, pos, random)
                                && Mob.checkMobSpawnRules(type, level, spawnType, pos, random));
        SpawnPlacements.register(ModEntityTypes.BELDAM.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        SpawnPlacements.register(ModEntityTypes.FANATIC.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        SpawnPlacements.register(ModEntityTypes.ZEALOT.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        SpawnPlacements.register(ModEntityTypes.URBHADHACH.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) -> {
                    if (MobsConfig.UrbhadhachSpawnWeight.get() <= 0) return false;
                    if (level.getMoonPhase() != 0) return false;
                    return Owned.checkHostileSpawnRules(type, level, spawnType, pos, random);
                });
        ResearchList.register();
    }

    private void addAttributes(final EntityAttributeCreationEvent event) {
        event.put(ModEntityTypes.CONQUILLAGER_SERVANT.get(), ConquillagerServant.setCustomAttributes().build());
        event.put(ModEntityTypes.INQUILLAGER_SERVANT.get(), InquillagerServant.setCustomAttributes().build());
        event.put(ModEntityTypes.ZINQUILLAGER_SERVANT.get(), ZInquillagerServant.setCustomAttributes().build());
        event.put(ModEntityTypes.SKELETON_CONQUILLAGER_SERVANT.get(),
                SkeletonConquillagerServant.setCustomAttributes().build());
        event.put(ModEntityTypes.PYROLOGER_SERVANT.get(), PyrologerServant.setCustomAttributes().build());
        event.put(ModEntityTypes.PYROLOGER.get(), Pyrologer.createAttributes().build());
        event.put(ModEntityTypes.BOUND_PYROLOGER.get(), BoundPyrologer.setCustomAttributes().build());
        event.put(ModEntityTypes.BREEZE_SERVANT.get(), BreezeServant.setCustomAttributes().build());
        event.put(ModEntityTypes.DARK_LLAMA_SERVANT.get(), DarkLlamaServant.setCustomAttributes().build());
        event.put(ModEntityTypes.KILLER_BUNNY_SERVANT.get(), KillerBunnyServant.createAttributes().build());
        event.put(ModEntityTypes.CREEPER_SERVANT.get(), CreeperServant.createAttributes().build());
        event.put(ModEntityTypes.BREEZE.get(), BreezeEntity.setCustomAttributes().build());
        event.put(ModEntityTypes.HURRICANE.get(), AbstractHurricane.setCustomAttributes().build());
        event.put(ModEntityTypes.HURRICANE_SERVANT.get(), AbstractHurricane.setServantAttributes().build());
        event.put(ModEntityTypes.GRIM_MONARCH.get(), GrimMonarchEntity.createAttributes().build());
        event.put(ModEntityTypes.GRIM_MONARCH_ECHO.get(), GrimMonarchEntity.createEchoAttributes().build());
        event.put(ModEntityTypes.URBHADHACH.get(), AbstractUrbhadhach.setCustomAttributes().build());
        event.put(ModEntityTypes.URBHADHACH_SERVANT.get(), AbstractUrbhadhach.setCustomAttributes().build());
        event.put(ModEntityTypes.MIRED_SERVANT.get(), AbstractMiredEntity.setCustomAttributes().build());
        event.put(ModEntityTypes.MIRED.get(), AbstractMiredEntity.setCustomAttributes().build());
        event.put(ModEntityTypes.BOGGED_SERVANT.get(), BoggedServant.setCustomAttributes().build());
        event.put(ModEntityTypes.BOGGED.get(), BoggedEntity.setCustomAttributes().build());
        event.put(ModEntityTypes.SWAMP_WOLF.get(), BlackWolf.setCustomAttributes().build());
        event.put(ModEntityTypes.SUNKEN_NECROMANCER_SERVANT.get(), SunkenNecromancerServant.setCustomAttributes().build());
        event.put(ModEntityTypes.SUNKEN_NECROMANCER.get(), SunkenNecromancer.setCustomAttributes().build());
        event.put(ModEntityTypes.LEAPKELP.get(), Leapkelp.setCustomAttributes().build());
        event.put(ModEntityTypes.WARG.get(), Warg.setCustomAttributes().build());
        event.put(ModEntityTypes.CERBERUS.get(), Cerberus.setCustomAttributes().build());
        event.put(ModEntityTypes.IMPERIAL_CHASSEUR_SERVANT.get(), ImperialChasseurServant.createAttributes().build());
        event.put(ModEntityTypes.ROGUE_CHASSEUR_SERVANT.get(), RogueChasseurServant.createAttributes().build());
        event.put(ModEntityTypes.IMPERIAL_CHASSEUR.get(), ImperialChasseur.createAttributes().build());
        event.put(ModEntityTypes.HERESIARCH_SERVANT.get(), HeresiarchServant.setCustomAttributes().build());
        event.put(ModEntityTypes.DISCIPLE.get(), Disciple.setCustomAttributes().build());
        event.put(ModEntityTypes.CRIMSON_SPIDER_SERVANT.get(), CrimsonSpiderServant.setCustomAttributes().build());
        event.put(ModEntityTypes.BELDAM.get(), Beldam.setCustomAttributes().build());
        event.put(ModEntityTypes.FANATIC.get(), Fanatic.setCustomAttributes().build());
        event.put(ModEntityTypes.ZEALOT.get(), Zealot.setCustomAttributes().build());
        event.put(ModEntityTypes.THUG.get(), Thug.setCustomAttributes().build());
        event.put(ModEntityTypes.CHANNELLER.get(), Channeller.setCustomAttributes().build());
        event.put(ModEntityTypes.SCORCH.get(), Scorch.setCustomAttributes().build());
        event.put(ModEntityTypes.RETURNED.get(), Returned.setCustomAttributes().build());
        event.put(ModEntityTypes.AGONY.get(), Agony.setCustomAttributes().build());
        event.put(ModEntityTypes.DREDEN.get(), AbstractDredenEntity.createAttributes().build());
        event.put(ModEntityTypes.DREDEN_SERVANT.get(), AbstractDredenEntity.createAttributes().build());
        event.put(ModEntityTypes.CRIMSON_GUARD.get(), CrimsonGuard.createAttributes().build());
        event.put(ModEntityTypes.CRIMSON_GUARD_SERVANT.get(), CrimsonGuardServant.createAttributes().build());
        event.put(ModEntityTypes.ZCRIMSON_GUARD_SERVANT.get(), com.qiuyue.goetyominous.common.entities.ally.illager.ZCrimsonGuardServant.createAttributes().build());
        event.put(ModEntityTypes.DISCIPLE_SERVANT.get(), DiscipleServant.setCustomAttributes().build());
        event.put(ModEntityTypes.STORM_NECROMANCER_SERVANT.get(), AbstractStormNecromancer.setCustomAttributes().build());
        event.put(ModEntityTypes.STORM_NECROMANCER.get(), AbstractStormNecromancer.setCustomAttributes().build());
        event.put(ModEntityTypes.FUNGUS_THROWER.get(), HostileFungusThrower.createAttributes().build());
        event.put(ModEntityTypes.ZFUNGUS_THROWER.get(), ZHostileFungusThrower.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_SHAMAN.get(), PiglinShaman.createAttributes().build());
        event.put(ModEntityTypes.ALLY_SHAMAN.get(), com.qiuyue.goetyominous.common.entities.ally.mobs.AllyPiglinShaman.createAttributes().build());
        event.put(ModEntityTypes.FUNGUS_THROWER_SERVANT.get(), FungusThrower.createAttributes().build());
        event.put(ModEntityTypes.ZFUNGUS_THROWER_SERVANT.get(), ZPiglinServant.setCustomAttributes().build());
        event.put(ModEntityTypes.ELITE_FUNGUS_THROWER.get(), EliteFungusThrower.createAttributes().build());
        event.put(ModEntityTypes.ZELITE_FUNGUS_THROWER.get(), ZEliteFungusThrower.createAttributes().build());
        event.put(ModEntityTypes.BASTION_GUARD_SERVANT.get(), BastionGuardServant.createAttributes().build());
        event.put(ModEntityTypes.ZBASTION_GUARD_SERVANT.get(), ZBastionGuardServant.createAttributes().build());
        event.put(ModEntityTypes.GUZZLER.get(), Guzzler.createAttributes().build());
        event.put(ModEntityTypes.ZGUZZLER.get(), ZGuzzler.createAttributes().build());
        event.put(ModEntityTypes.GUZZLER_BOSS.get(), GuzzlerBoss.createAttributes().build());
        event.put(ModEntityTypes.ZGUZZLER_BOSS.get(), ZGuzzlerBoss.createAttributes().build());
        event.put(ModEntityTypes.WARBOAR.get(), WarBoar.createAttributes().build());
        event.put(ModEntityTypes.ZWARBOAR.get(), ZWarBoar.createAttributes().build());
        event.put(ModEntityTypes.GRAVE_COLOSSUS.get(), GraveColossus.setCustomAttributes().build());
        event.put(ModEntityTypes.NECRO_HAUNT.get(), NecroHaunt.setCustomAttributes().build());
        event.put(ModEntityTypes.GALE_MINISTROSITY.get(), GaleMinistrosity.setCustomAttributes().build());
        event.put(ModEntityTypes.GALE_CUBE.get(), GaleCube.setCustomAttributes().build());
        event.put(ModEntityTypes.GALE_MONSTROSITY.get(), GaleMonstrosity.setCustomAttributes().build());
        event.put(ModEntityTypes.OMINOUS_SKULL_LORD.get(), OminousSkullLord.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BONE_LORD.get(), OminousBoneLord.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BROOD_MOTHER.get(), OminousBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_CAVE.get(), CaveBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_CAVE_SERVANT.get(),CaveBroodMotherServant.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BROOD_MOTHER_CAVE.get(), OminousCaveBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_ICY.get(), IcyBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_ICY_SERVANT.get(), IcyBroodMotherServant.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BROOD_MOTHER_ICY.get(), OminousIcyBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_WEB.get(), WebBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_WEB_SERVANT.get(), WebBroodMotherServant.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BROOD_MOTHER_WEB.get(), OminousWebBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_BONE.get(), BoneBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_BONE_SERVANT.get(), BoneBroodMotherServant.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BROOD_MOTHER_BONE.get(), OminousBoneBroodMother.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_FIRE.get(), BroodMotherFire.createAttributes().build());
        event.put(ModEntityTypes.BROOD_MOTHER_FIRE_SERVANT.get(), BroodMotherFireServant.createAttributes().build());
        event.put(ModEntityTypes.OMINOUS_BROOD_MOTHER_FIRE.get(), OminousBroodMotherFire.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_MERCHANT.get(), PiglinMerchant.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_DRUMMER.get(), PiglinDrummer.createAttributes().build());
        event.put(ModEntityTypes.ZPIGLIN_DRUMMER.get(), ZPiglinDrummer.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_FORGER_SERVANT.get(), PiglinForgerServant.createAttributes().build());
        event.put(ModEntityTypes.ZPIGLIN_FORGER.get(), ZPiglinForger.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_ENCHANTER.get(), PiglinEnchanter.createAttributes().build());
        event.put(ModEntityTypes.ZPIGLIN_ENCHANTER.get(), ZPiglinEnchanter.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_SERVANT.get(), PiglinServant.createAttributes().build());
        event.put(ModEntityTypes.PIGLIN_BRUTE_SERVANT.get(), PiglinBruteServant.createAttributes().build());
        event.put(ModEntityTypes.STRONG_PIGLIN_BRUTE_SERVANT.get(), StrongPiglinBruteServant.createAttributes().build());
        event.put(ModEntityTypes.ELITE_PIGLIN_BRUTE_SERVANT.get(), ElitePiglinBruteServant.createAttributes().build());
        event.put(ModEntityTypes.STRONG_ZPIGLIN_BRUTE_SERVANT.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinBruteServantHealth.get()
                        + AttributesConfig.PiglinBruteServantEvolvedHealthBonus.get())
                .add(Attributes.ARMOR, com.Polarice3.Goety.config.AttributesConfig.ZPiglinBruteServantArmor.get())
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinBruteServantDamage.get()
                        + AttributesConfig.PiglinBruteServantEvolvedDamageBonus.get()).build());
        event.put(ModEntityTypes.ELITE_ZPIGLIN_BRUTE_SERVANT.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinBruteServantHealth.get()
                        + AttributesConfig.PiglinBruteServantEvolvedHealthBonus.get()
                        + AttributesConfig.PiglinBruteServantEvolved2HealthBonus.get())
                .add(Attributes.ARMOR, com.Polarice3.Goety.config.AttributesConfig.ZPiglinBruteServantArmor.get())
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinBruteServantDamage.get()
                        + AttributesConfig.PiglinBruteServantEvolvedDamageBonus.get()
                        + AttributesConfig.PiglinBruteServantEvolved2DamageBonus.get()).build());
        event.put(ModEntityTypes.PIGLIN_HUNTER_SERVANT.get(), PiglinHunterServant.createAttributes().build());
        event.put(ModEntityTypes.STRONG_PIGLIN_HUNTER_SERVANT.get(), StrongPiglinHunterServant.createAttributes().build());
        event.put(ModEntityTypes.ELITE_PIGLIN_HUNTER_SERVANT.get(), ElitePiglinHunterServant.createAttributes().build());
        event.put(ModEntityTypes.ZPIGLIN_HUNTER_SERVANT.get(), ZPiglinHunterServant.createAttributes().build());
        event.put(ModEntityTypes.STRONG_ZPIGLIN_HUNTER_SERVANT.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinHunterServantHealth.get()
                        + AttributesConfig.PiglinHunterServantEvolvedHealthBonus.get())
                .add(Attributes.ARMOR, com.Polarice3.Goety.config.AttributesConfig.ZPiglinBruteServantArmor.get())
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinHunterServantDamage.get()
                        + AttributesConfig.PiglinHunterServantEvolvedDamageBonus.get()).build());
        event.put(ModEntityTypes.ELITE_ZPIGLIN_HUNTER_SERVANT.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinHunterServantHealth.get()
                        + AttributesConfig.PiglinHunterServantEvolvedHealthBonus.get()
                        + AttributesConfig.PiglinHunterServantEvolved2HealthBonus.get())
                .add(Attributes.ARMOR, com.Polarice3.Goety.config.AttributesConfig.ZPiglinBruteServantArmor.get())
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinHunterServantDamage.get()
                        + AttributesConfig.PiglinHunterServantEvolvedDamageBonus.get()
                        + AttributesConfig.PiglinHunterServantEvolved2DamageBonus.get()).build());
        event.put(ModEntityTypes.LAVA_CHICKEN.get(), LavaChickenEntity.createAttributes().build());

    }

    private void loadComplete(final FMLLoadCompleteEvent event) {
        event.enqueueWork(() -> {
            IllagerType.create("GoetyOminous", new GoetyOminousType());
        });
    }

    public void onClientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(ModItems.WITCH_BOW.get(), new ResourceLocation("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || entity.getUseItem() != stack) return 0.0F;
                        return (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / 20.0F;
                    });
            ItemProperties.register(ModItems.WITCH_BOW.get(), new ResourceLocation("pulling"),
                    (stack, level, entity, seed) ->
                            entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);

            ItemProperties.register(ModItems.WINDBOW.get(), new ResourceLocation("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || entity.getUseItem() != stack) return 0.0F;
                        return (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / 20.0F;
                    });
            ItemProperties.register(ModItems.WINDBOW.get(), new ResourceLocation("pulling"),
                    (stack, level, entity, seed) ->
                            entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);

            ItemProperties.register(ModItems.COG_CROSSBOW.get(), new ResourceLocation("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || !entity.isUsingItem() || entity.getUseItem() != stack) return 0.0F;
                        return (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks())
                                / CogCrossbowItem.getChargeDuration(stack);
                    });
            ItemProperties.register(ModItems.COG_CROSSBOW.get(), new ResourceLocation("pulling"),
                    (stack, level, entity, seed) ->
                            entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.COG_CROSSBOW.get(), new ResourceLocation("charged"),
                    (stack, level, entity, seed) -> CogCrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.COG_CROSSBOW.get(), new ResourceLocation("firework"),
                    (stack, level, entity, seed) ->
                            CogCrossbowItem.isCharged(stack) && CogCrossbowItem.containsChargedProjectile(stack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F);

            ItemProperties.register(ModItems.PIGLIN_PRIDE.get(), new ResourceLocation("pull"),
                    (stack, level, entity, seed) -> {
                        if (entity == null || !entity.isUsingItem() || entity.getUseItem() != stack) return 0.0F;
                        return (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks())
                                / CogCrossbowItem.getChargeDuration(stack);
                    });
            ItemProperties.register(ModItems.PIGLIN_PRIDE.get(), new ResourceLocation("pulling"),
                    (stack, level, entity, seed) ->
                            entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.PIGLIN_PRIDE.get(), new ResourceLocation("charged"),
                    (stack, level, entity, seed) -> CogCrossbowItem.isCharged(stack) ? 1.0F : 0.0F);
            ItemProperties.register(ModItems.PIGLIN_PRIDE.get(), new ResourceLocation("firework"),
                    (stack, level, entity, seed) ->
                            CogCrossbowItem.isCharged(stack) && CogCrossbowItem.containsChargedProjectile(stack, Items.FIREWORK_ROCKET) ? 1.0F : 0.0F);

            ItemProperties.register(ModItems.NETHER_ETERNAL_CAULDRON.get(), new ResourceLocation("filled"),
                    (stack, level, entity, seed) ->
                            EternalCauldronItem.getBottle(stack).isEmpty() ? 0.0F : 1.0F);
            OminousIconRotation.register();
        });
        net.minecraft.client.gui.screens.MenuScreens.register(
                com.qiuyue.goetyominous.common.init.ModContainerTypes.FUNGUS_PACK.get(),
                com.qiuyue.goetyominous.client.gui.screen.inventory.FungusPackScreen::new);
        net.minecraft.client.gui.screens.MenuScreens.register(
                com.qiuyue.goetyominous.common.init.ModContainerTypes.NETHER_ETERNAL_CAULDRON.get(),
                com.qiuyue.goetyominous.client.gui.screen.inventory.NetherEternalCauldronScreen::new);
        net.minecraft.client.gui.screens.MenuScreens.register(
                com.qiuyue.goetyominous.common.init.ModContainerTypes.DARK_LLAMA.get(),
                com.qiuyue.goetyominous.client.gui.screen.inventory.DarkLlamaScreen::new);

}

    public static Path getOrCreateDirectory(Path dirPath, String dirLabel) {
        if (!Files.isDirectory(dirPath.getParent())) {
            getOrCreateDirectory(dirPath.getParent(), "parent of "+dirLabel);
        }
        if (!Files.isDirectory(dirPath))
        {
            LOGGER.debug(CORE, "Making {} directory : {}", dirLabel, dirPath);
            try {
                Files.createDirectory(dirPath);
            } catch (IOException e) {
                if (e instanceof FileAlreadyExistsException) {
                    LOGGER.error(CORE, "Failed to create {} directory - there is a file in the way", dirLabel);
                } else {
                    LOGGER.error(CORE, "Problem with creating {} directory (Permissions?)", dirLabel, e);
                }
                throw new RuntimeException("Problem creating directory", e);
            }
            LOGGER.debug(CORE, "Created {} directory : {}", dirLabel, dirPath);
        } else {
            LOGGER.debug(CORE, "Found existing {} directory : {}", dirLabel, dirPath);
        }
        return dirPath;
    }
}
