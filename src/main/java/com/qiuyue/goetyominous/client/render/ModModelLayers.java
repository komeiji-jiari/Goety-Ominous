package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.layer.CursedWolfArmorLayer;
import com.qiuyue.goetyominous.client.render.model.*;
import com.qiuyue.goetyominous.client.render.model.block.AlasjXiaoniaoPlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.ApostlePlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.GoldenChestModel;
import com.qiuyue.goetyominous.client.render.model.GaleCubeModel;
import com.qiuyue.goetyominous.client.render.model.block.GreenSmithPlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.HeavySiltMarblePlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.NamelessOnePlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.OldAZhaiPlushieModel;
import com.qiuyue.goetyominous.client.render.model.equipment.BoneCudgelModel;
import com.qiuyue.goetyominous.client.render.model.projectile.AcidFungus;
import com.qiuyue.goetyominous.client.render.model.projectile.PitchforkModel;
import com.qiuyue.goetyominous.client.render.projectile.*;
import com.qiuyue.goetyominous.common.entities.projectile.PyromancerFireball;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModModelLayers {

    public static final net.minecraft.client.model.geom.ModelLayerLocation SERVANT_WIND_CHARGE =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "servant_wind_charge"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation BREEZE_SERVANT =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "breeze_servant"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation BREEZE_SERVANT_WIND =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "breeze_servant_wind"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation HURRICANE =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "hurricane"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation HURRICANE_PUNCH =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "hurricane_punch"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation FROST_HUNTER_ARMOR_OUTER =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "frost_hunter_armor"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation FROST_HUNTER_ARMOR_INNER =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "frost_hunter_armor_inner"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation CAVE_BROOD_MOTHER =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "cave_brood_mother"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation BROOD_MOTHER_ICY =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "brood_mother_icy"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation BROOD_MOTHER_WEB =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "brood_mother_web"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation DARK_LLAMA_SERVANT =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "dark_llama_servant"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation DARK_LLAMA_DECOR =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "dark_llama_servant"), "decor");

    public static final net.minecraft.client.model.geom.ModelLayerLocation KILLER_BUNNY_SERVANT =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "killer_bunny_servant"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation KILLER_BUNNY_SERVANT_BABY =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "killer_bunny_servant"), "baby");

    public static final net.minecraft.client.model.geom.ModelLayerLocation CREEPER_SERVANT =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "creeper_servant"), "main");

    public static final net.minecraft.client.model.geom.ModelLayerLocation CREEPER_SERVANT_CHARGED =
            new net.minecraft.client.model.geom.ModelLayerLocation(
                    new net.minecraft.resources.ResourceLocation(
                            com.qiuyue.goetyominous.GoetyOminous.MOD_ID, "creeper_servant"), "charged");

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModEntityLayers.CONQUILLAGER_SERVANT_LAYER,
                ConquillagerServantModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.INQUILLAGER_SERVANT_LAYER,
                InquillagerServantModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.SKELETON_CONQUILLAGER_SERVANT_LAYER,
                ConquillagerServantModel::createSkeletonBodyLayer);

        event.registerLayerDefinition(SERVANT_WIND_CHARGE,
                com.qiuyue.goetyominous.client.render.model.WindChargeModel::createBodyLayer);

        event.registerLayerDefinition(BREEZE_SERVANT,
                () -> com.qiuyue.goetyominous.client.render.model.BreezeServantModel.createBodyLayer(32, 32));

        event.registerLayerDefinition(BREEZE_SERVANT_WIND,
                () -> com.qiuyue.goetyominous.client.render.model.BreezeServantModel.createBodyLayer(128, 128));

        event.registerLayerDefinition(HURRICANE,
                com.qiuyue.goetyominous.client.render.model.HurricaneModel::createBodyLayer);

        event.registerLayerDefinition(GrimMonarchModel.LAYER_LOCATION,
                GrimMonarchModel::createBodyLayer);

        event.registerLayerDefinition(HURRICANE_PUNCH,
                com.qiuyue.goetyominous.client.render.model.HurricanePunchModel::createBodyLayer);

        event.registerLayerDefinition(BoneCudgelModel.LAYER_LOCATION, BoneCudgelModel::createBodyLayer);

        event.registerLayerDefinition(GoldenChestModel.LAYER_LOCATION, GoldenChestModel::createBodyLayer);

        event.registerLayerDefinition(GaleCubeModel.LAYER_LOCATION, GaleCubeModel::createBodyLayer);

        event.registerLayerDefinition(GaleMonstrosityModel.LAYER_LOCATION, GaleMonstrosityModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.ACID_FUNGUS_LAYER,
                AcidFungus::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.HEAL_FUNGUS_LAYER,
                com.qiuyue.goetyominous.client.render.model.projectile.HealFungusModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.DREDEN_LAYER,
                DredenModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.URBHADHACH_LAYER,
                UrbhadhachModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.FANATIC_LAYER,
                FanaticModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.BELDAM_LAYER,
                ModWitchModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.ZEALOT_LAYER,
                ZealotModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.THUG_LAYER,
                ThugModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.CHANNELLER_LAYER,
                ChannellerModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.AGONY_LAYER,
                AgonyModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.WARG,
                WargModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.WARG_ARMOR,
                WargArmorModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.WARG_SADDLE,
                WargSaddleModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.CERBERUS,
                CerberusModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.CERBERUS_ARMOR,
                CerberusArmorModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.CURSED_BLACK_BEAST_ARMOR_LAYER,
                CursedBlackBeastArmorModel::createBodyLayer);

        event.registerLayerDefinition(FROST_HUNTER_ARMOR_OUTER,
                FrostHunterArmorModel::createOuterLayer);

        event.registerLayerDefinition(FROST_HUNTER_ARMOR_INNER,
                FrostHunterArmorModel::createInnerLayer);

        event.registerLayerDefinition(CAVE_BROOD_MOTHER,
                CaveBroodMotherModel::createBodyLayer);

        event.registerLayerDefinition(BROOD_MOTHER_ICY,
                IcyBroodMotherModel::createBodyLayer);

        event.registerLayerDefinition(BROOD_MOTHER_WEB,
                WebBroodMotherModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.FUNGUS_PACK_LAYER, FungusPackModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.PITCHFORK_LAYER, PitchforkModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.BOGGED_LAYER,
                BoggedModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.BOGGED_OUTER_LAYER,
                () -> LayerDefinition.create(
                        HumanoidModel.createMesh(new CubeDeformation(0.25F), 0.0F), 64, 32));

        event.registerLayerDefinition(ModEntityLayers.SUNKEN_NECROMANCER_LAYER,
                SunkenNecromancerModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.HERESIARCH_SERVANT_LAYER,
                HeresiarchServantModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.HERESIARCH_SERVANT_SHADOW_LAYER,
                HeresiarchServantModel::createShadowLayer);

        event.registerLayerDefinition(ModEntityLayers.DISCIPLE_LAYER,
                DiscipleModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.DISCIPLE_SERVANT_LAYER,
                DiscipleModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.STORM_NECROMANCER_LAYER,
                StormNecromancerModel::createBodyLayer);

        event.registerLayerDefinition(PiglinMerchantModel.LAYER_LOCATION,
                PiglinMerchantModel::createBodyLayer);

        event.registerLayerDefinition(PiglinDrummerModel.LAYER_LOCATION,
                PiglinDrummerModel::createBodyLayer);

        event.registerLayerDefinition(PiglinForgerModel.LAYER_LOCATION,
                PiglinForgerModel::createBodyLayer);

        event.registerLayerDefinition(EliteFungusThrowerModel.LAYER_LOCATION,
                EliteFungusThrowerModel::createBodyLayer);

        event.registerLayerDefinition(BastionGuardModel.LAYER_LOCATION,
                BastionGuardModel::createBodyLayer);

        event.registerLayerDefinition(WarBoarModel.LAYER_LOCATION,
                WarBoarModel::createBodyLayer);

        event.registerLayerDefinition(GuzzlerModel.LAYER_LOCATION,
                GuzzlerModel::createBodyLayer);

        event.registerLayerDefinition(PiglinShamanModel.LAYER_LOCATION,
                PiglinShamanModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.CURSED_BLACK_WOLF_ARMOR_LAYER,
                CursedBlackWolfArmorModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.CURSED_WOLF_ARMOR_LAYER,
                CursedWolfArmorModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.PYROLOGER_LAYER,
                PyrologerModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.IMPERIAL_CHASSEUR_LAYER,
                ImperialChasseurModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.ROGUE_CHASSEUR_LAYER,
                RogueChasseurModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.FUNGUS_THROWER_LAYER,
                () -> LayerDefinition.create(
                        PiglinServantModel.createMesh(CubeDeformation.NONE), 64, 64));

        event.registerLayerDefinition(ModEntityLayers.ZFUNGUS_THROWER_LAYER,
                com.Polarice3.Goety.client.render.model.ZPiglinModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                () -> LayerDefinition.create(
                        HumanoidModel.createMesh(new CubeDeformation(0.5F), 1.0F), 64, 32));
        event.registerLayerDefinition(ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER,
                () -> LayerDefinition.create(
                        HumanoidModel.createMesh(new CubeDeformation(1.0F), 1.0F), 64, 32));

        event.registerLayerDefinition(ModEntityLayers.CRIMSON_GUARD_LAYER,
                CrimsonGuardModel::createBodyLayer);

        event.registerLayerDefinition(ModEntityLayers.OMINOUS_SKULL_LORD_LAYER,
                OminousSkullLordModel::createBodyLayer);

        event.registerLayerDefinition(LavaChickenModel.LAYER_LOCATION,
                LavaChickenModel::createBodyLayer);

        event.registerLayerDefinition(ApostlePlushieModel.LAYER_LOCATION,
                ApostlePlushieModel::createBodyLayer);

        event.registerLayerDefinition(ApostlePlushieModel.NO_NOSE_LAYER_LOCATION,
                ApostlePlushieModel::createNoNoseLayer);

        event.registerLayerDefinition(AlasjXiaoniaoPlushieModel.LAYER_LOCATION,
                AlasjXiaoniaoPlushieModel::createBodyLayer);

        event.registerLayerDefinition(OldAZhaiPlushieModel.LAYER_LOCATION,
                OldAZhaiPlushieModel::createBodyLayer);

        event.registerLayerDefinition(GreenSmithPlushieModel.LAYER_LOCATION,
                GreenSmithPlushieModel::createBodyLayer);

        event.registerLayerDefinition(NamelessOnePlushieModel.LAYER_LOCATION,
                NamelessOnePlushieModel::createBodyLayer);

        event.registerLayerDefinition(HeavySiltMarblePlushieModel.LAYER_LOCATION,
                HeavySiltMarblePlushieModel::createBodyLayer);

        event.registerLayerDefinition(DARK_LLAMA_SERVANT,
                () -> com.qiuyue.goetyominous.client.render.model.DarkLlamaServantModel
                        .createBodyLayer(CubeDeformation.NONE));

        event.registerLayerDefinition(DARK_LLAMA_DECOR,
                () -> com.qiuyue.goetyominous.client.render.model.DarkLlamaServantModel
                        .createBodyLayer(new CubeDeformation(0.5F)));

        event.registerLayerDefinition(KILLER_BUNNY_SERVANT,
                com.qiuyue.goetyominous.client.render.model.KillerBunnyModel::createBodyLayer);
        event.registerLayerDefinition(KILLER_BUNNY_SERVANT_BABY,
                com.qiuyue.goetyominous.client.render.model.KillerBunnyModel::createBabyBodyLayer);
        event.registerLayerDefinition(CREEPER_SERVANT,
                com.qiuyue.goetyominous.client.render.model.CreeperServantModel::createBodyLayer);
        event.registerLayerDefinition(CREEPER_SERVANT_CHARGED,
                com.qiuyue.goetyominous.client.render.model.CreeperServantModel::createChargedBodyLayer);

        event.registerLayerDefinition(GraveColossusModel.LAYER_LOCATION,
                GraveColossusModel::createBodyLayer);
        event.registerLayerDefinition(GraveColossusSkullModel.LAYER_LOCATION,
                GraveColossusSkullModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
                event.registerEntityRenderer(ModEntityTypes.CONQUILLAGER_SERVANT.get(),
                ConquillagerServantRenderer::new);
                event.registerEntityRenderer(ModEntityTypes.INQUILLAGER_SERVANT.get(), InquillagerServantRenderer::new);
                event.registerEntityRenderer(ModEntityTypes.ZINQUILLAGER_SERVANT.get(),
                        ZInquillagerServantRenderer::new);
                event.registerEntityRenderer(ModEntityTypes.SKELETON_CONQUILLAGER_SERVANT.get(),
                        SkeletonConquillagerServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.CRIMSON_GUARD.get(), CrimsonGuardRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.CRIMSON_GUARD_SERVANT.get(), CrimsonGuardRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.ZCRIMSON_GUARD_SERVANT.get(), CrimsonGuardRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.FUNGUS_THROWER.get(), FungusThrowerRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.FUNGUS_THROWER_SERVANT.get(), FungusThrowerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER));

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_BRUTE_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_BRUTE_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER));

        event.registerEntityRenderer(ModEntityTypes.STRONG_PIGLIN_BRUTE_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_BRUTE_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER));

        event.registerEntityRenderer(ModEntityTypes.ELITE_PIGLIN_BRUTE_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_BRUTE_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER) {
                    @Override
                    protected void scale(Mob entity, PoseStack poseStack, float partialTicks) {
                        poseStack.scale(1.25F, 1.25F, 1.25F);
                        super.scale(entity, poseStack, partialTicks);
                    }
                });

        event.registerEntityRenderer(ModEntityTypes.STRONG_ZPIGLIN_BRUTE_SERVANT.get(),
                (context) -> new ZPiglinBruteRenderer(context));

        event.registerEntityRenderer(ModEntityTypes.ELITE_ZPIGLIN_BRUTE_SERVANT.get(),
                (context) -> new ZPiglinBruteRenderer(context) {
                    @Override
                    protected void scale(Mob entity, PoseStack poseStack, float partialTicks) {
                        poseStack.scale(1.25F, 1.25F, 1.25F);
                        super.scale(entity, poseStack, partialTicks);
                    }
                });

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_HUNTER_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER));

        event.registerEntityRenderer(ModEntityTypes.STRONG_PIGLIN_HUNTER_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER));

        event.registerEntityRenderer(ModEntityTypes.ELITE_PIGLIN_HUNTER_SERVANT.get(),
                (context) -> new PiglinServantRenderer(context,
                        ModEntityLayers.PIGLIN_SERVANT_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_INNER_ARMOR_LAYER,
                        ModEntityLayers.PIGLIN_SERVANT_OUTER_ARMOR_LAYER) {
                    @Override
                    protected void scale(Mob entity, PoseStack poseStack, float partialTicks) {
                        poseStack.scale(1.25F, 1.25F, 1.25F);
                        super.scale(entity, poseStack, partialTicks);
                    }
                });

        event.registerEntityRenderer(ModEntityTypes.ZPIGLIN_HUNTER_SERVANT.get(),
                (context) -> new ZPiglinBruteServantRenderer(context));

        event.registerEntityRenderer(ModEntityTypes.STRONG_ZPIGLIN_HUNTER_SERVANT.get(),
                (context) -> new ZPiglinBruteServantRenderer(context));

        event.registerEntityRenderer(ModEntityTypes.ELITE_ZPIGLIN_HUNTER_SERVANT.get(),
                (context) -> new ZPiglinBruteServantRenderer(context) {
                    @Override
                    protected void scale(Mob entity, PoseStack poseStack, float partialTicks) {
                        poseStack.scale(1.25F, 1.25F, 1.25F);
                        super.scale(entity, poseStack, partialTicks);
                    }
                });

        event.registerEntityRenderer(ModEntityTypes.IMPERIAL_CHASSEUR_SERVANT.get(), ImperialChasseurRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.ROGUE_CHASSEUR_SERVANT.get(), RogueChasseurRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.IMPERIAL_CHASSEUR.get(), ImperialChasseurRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.MIRED_SERVANT.get(), MiredRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.MIRED.get(), MiredRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BOGGED_SERVANT.get(), BoggedServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BOGGED.get(), BoggedRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SWAMP_WOLF.get(), SwampWolfRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BURNING_POTION.get(), BurningPotionRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BURNING_GROUND.get(), BurningGroundRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.WITCH_BOMB.get(), WitchBombRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ACID_FUNGUS.get(), AcidFungusRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PITCHFORK.get(), PitchforkRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.WEB_NET.get(), WebNetRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.CRIMSON_EGG_BOMB.get(), CrimsonEggBombRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SMALL_MAGMA_BOMB.get(), SmallMagmaBombRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_FIRE.get(), BroodMotherFireRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_FIRE_SERVANT.get(), BroodMotherFireRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BROOD_MOTHER_FIRE.get(), OminousBroodMotherFireRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.WIND_CHARGE.get(),
                com.qiuyue.goetyominous.client.render.projectile.ServantWindChargeRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SERVANT_WIND_CHARGE.get(),
                com.qiuyue.goetyominous.client.render.projectile.ServantWindChargeRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BREEZE_WIND_CHARGE.get(),
                com.qiuyue.goetyominous.client.render.projectile.ServantWindChargeRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BREEZE_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.BreezeServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BREEZE.get(),
                com.qiuyue.goetyominous.client.render.BreezeRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HURRICANE.get(),
                com.qiuyue.goetyominous.client.render.HurricaneRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_SKULL_LORD.get(),
                com.qiuyue.goetyominous.client.render.OminousSkullLordRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BONE_LORD.get(),
                com.qiuyue.goetyominous.client.render.OminousBoneLordRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BROOD_MOTHER.get(),
                com.qiuyue.goetyominous.client.render.OminousBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_BONE.get(),
                com.qiuyue.goetyominous.client.render.BoneBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_BONE_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.BoneBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BROOD_MOTHER_BONE.get(),
                com.qiuyue.goetyominous.client.render.OminousBoneBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_CAVE.get(),
                com.qiuyue.goetyominous.client.render.CaveBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_CAVE_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.CaveBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BROOD_MOTHER_CAVE.get(),
                com.qiuyue.goetyominous.client.render.OminousCaveBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_ICY.get(),
                com.qiuyue.goetyominous.client.render.IcyBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_ICY_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.IcyBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BROOD_MOTHER_ICY.get(),
                com.qiuyue.goetyominous.client.render.OminousIcyBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_WEB.get(),
                WebBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BROOD_MOTHER_WEB_SERVANT.get(),
                WebBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.OMINOUS_BROOD_MOTHER_WEB.get(),
                OminousWebBroodMotherRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GRIM_MONARCH.get(),
                com.qiuyue.goetyominous.client.render.GrimMonarchRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.GRIM_MONARCH_ECHO.get(),
                com.qiuyue.goetyominous.client.render.GrimMonarchRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HURRICANE_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.HurricaneRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HURRICANE_PUNCH.get(),
                com.qiuyue.goetyominous.client.render.HurricanePunchRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HURRICANE_CYCLONE.get(),
                com.qiuyue.goetyominous.client.render.HurricaneCycloneRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HURRICANE_CORE_SUMMON.get(),
                com.qiuyue.goetyominous.client.render.HurricaneCoreSummonRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.FEL_BOLT.get(), FelBoltRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DREDEN.get(), DredenRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DREDEN_SERVANT.get(), DredenServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.FROST_BALL.get(), FrostBallRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.URBHADHACH.get(), UrbhadhachRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.URBHADHACH_SERVANT.get(), UrbhadhachRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ZEALOT.get(), ZealotRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.FANATIC.get(), FanaticRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BELDAM.get(), BeldamRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.THUG.get(), ThugRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.CHANNELLER.get(), ChannellerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.AGONY.get(), AgonyRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.RETURNED.get(), ReturnedRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SCORCH.get(), ScorchRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.CRIMSON_SPIDER_SERVANT.get(), CrimsonSpiderServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.WARG.get(), WargRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.CERBERUS.get(), CerberusRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ZFUNGUS_THROWER.get(), ZFungusThrowerRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.ZFUNGUS_THROWER_SERVANT.get(), ZFungusThrowerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ELITE_FUNGUS_THROWER.get(), EliteFungusThrowerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ZELITE_FUNGUS_THROWER.get(), ZEliteFungusThrowerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HEAL_FUNGUS_POOL.get(),
                com.Polarice3.Goety.client.render.TrapRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SUNKEN_NECROMANCER.get(), SunkenNecromancerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SUNKEN_NECROMANCER_SERVANT.get(), SunkenNecromancerServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.LEAPKELP.get(), LeapkelpRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.HERESIARCH_SERVANT.get(), HeresiarchServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DISCIPLE.get(), DiscipleRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DISCIPLE_SERVANT.get(), DiscipleServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_MERCHANT.get(), PiglinMerchantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_DRUMMER.get(), PiglinDrummerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_FORGER_SERVANT.get(), PiglinForgerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ZPIGLIN_FORGER.get(), ZPiglinForgerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_ENCHANTER.get(), PiglinEnchanterRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ZPIGLIN_ENCHANTER.get(), ZPiglinEnchanterRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ZPIGLIN_DRUMMER.get(), ZPiglinDrummerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_SHAMAN.get(), PiglinShamanRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.ALLY_SHAMAN.get(), AllyPiglinShamanRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PIGLIN_SHAMAN_BREW.get(), ThrownItemRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.BASTION_GUARD_SERVANT.get(),
                context -> new BastionGuardRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.ZBASTION_GUARD_SERVANT.get(),
                context -> new BastionGuardRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.WARBOAR.get(),
                context -> new WarBoarRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.ZWARBOAR.get(),
                ZWarBoarRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GUZZLER.get(), context -> new GuzzlerRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.ZGUZZLER.get(), context -> new GuzzlerRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.GUZZLER_BOSS.get(), context -> new GuzzlerRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.ZGUZZLER_BOSS.get(), context -> new GuzzlerRenderer<>(context));

        event.registerEntityRenderer(ModEntityTypes.STORM_NECROMANCER.get(),
                com.qiuyue.goetyominous.client.render.StormNecromancerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.STORM_NECROMANCER_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.StormNecromancerRenderer::new);

        event.registerEntityRenderer(
                com.qiuyue.goetyominous.common.init.ModEntityTypes.POISON_BALL.get(),
                com.qiuyue.goetyominous.client.render.projectile.RenderPoisonBall::new);

        event.registerEntityRenderer(ModEntityTypes.PYROMANCER_FIREBALL.get(),
                context -> new ThrownItemRenderer<PyromancerFireball>(context, 3.0F, true));

        event.registerEntityRenderer(ModEntityTypes.SOUL_BOMB_PROJECTILE.get(),
                com.qiuyue.goetyominous.client.render.projectile.SoulBombProjectileRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.SHARP_SOUL_BOLT.get(),
                net.minecraft.client.renderer.entity.NoopRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.FIRE_WALL.get(), FireWallRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.PYROLOGER_SERVANT.get(), PyrologerRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.PYROLOGER.get(), context -> new PyrologerRenderer<>(context, false));
        event.registerEntityRenderer(ModEntityTypes.BOUND_PYROLOGER.get(), BoundPyrologerRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.LAVA_CHICKEN.get(), LavaChickenRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DARK_LLAMA_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.DarkLlamaServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.DARK_LLAMA_SPIT.get(),
                com.qiuyue.goetyominous.client.render.DarkLlamaSpitRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.KILLER_BUNNY_SERVANT.get(),
                com.qiuyue.goetyominous.client.render.KillerBunnyServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GRAVE_COLOSSUS.get(), GraveColossusRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GRAVE_COLOSSUS_SOUL_BOMB.get(),
                com.Polarice3.Goety.client.render.SoulBombRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GRAVE_COLOSSUS_SKULL.get(), GraveColossusSkullRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.NECRO_HAUNT.get(), NecroHauntRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.NECRO_SUMMON_CIRCLE.get(), NecroSummonCircleRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.CREEPER_SERVANT.get(), CreeperServantRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GALE_MINISTROSITY.get(), GaleMinistrosityRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GALE_CUBE.get(), GaleCubeRenderer::new);

        event.registerEntityRenderer(ModEntityTypes.GALE_MONSTROSITY.get(), GaleMonstrosityRenderer::new);
    }

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        if (event.getRenderer(EntityType.WOLF) instanceof WolfRenderer wolfRenderer) {
            wolfRenderer.addLayer(new CursedWolfArmorLayer(wolfRenderer, event.getEntityModels()));
        }
    }
}
