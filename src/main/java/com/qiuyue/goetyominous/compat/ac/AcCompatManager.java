package com.qiuyue.goetyominous.compat.ac;

import com.qiuyue.goetyominous.common.entities.ally.ac.NuclearGuardianServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.AtlatitanServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.BrainiacServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.CandicornServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.CaniacServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.CaramelCubeServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.CorrodentServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.DeepOneKnightServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.DeepOneMageServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.DeepOneServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.ForsakenServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.GammaroachServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.GrottoceratopsServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.GumbeeperServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.GummyBearServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.GumWormServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.HullbreakerServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.LicowitchServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.MineGuardianServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.NucleeperServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.LuxtructosaurusServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.RelicheirusServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.TeletorServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.TremorsaurusServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.TremorzillaServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.VallumraptorServant;
import com.qiuyue.goetyominous.common.entities.ally.ac.VesperServant;
import com.qiuyue.goetyominous.common.events.ac.*;
import com.qiuyue.goetyominous.common.init.ac.*;
import com.qiuyue.goetyominous.common.items.ac.AcItems;
import com.qiuyue.goetyominous.common.magic.spells.AbyssBreathSpell;
import com.qiuyue.goetyominous.compat.curios.CuriosIntegration;
import com.qiuyue.goetyominous.compat.mod.PatchouliCompat;
import com.qiuyue.goetyominous.config.ac.AcConfig;
import com.qiuyue.goetyominous.utils.ac.CurseOfRlyehHelper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.loading.FMLPaths;

public class AcCompatManager {

    public static void init(IEventBus modEventBus) {
                com.qiuyue.goetyominous.common.network.ac.AcPackets.register();
                AcBlockRegistry.register(modEventBus);
                AcBlockEntityRegistry.register(modEventBus);
                AcEntityRegistry.register(modEventBus);
                AcItems.register(modEventBus);

                com.qiuyue.goetyominous.common.init.ModCreativeTab.registerCompatItems(new com.qiuyue.goetyominous.compat.ac.AcCompatItems());
                CuriosIntegration.registerCompatCurio(AcItems.RAYCAT_AMULET);
                AcParticles.register(modEventBus);
                AcEffects.register(modEventBus);

                AbyssBreathSpell.setKeyStaffBonus(new AbyssBreathSpell.KeyStaffBonus() {
                    @Override
                    public float amplifyDamage(LivingEntity target, float amount) {
                        return CurseOfRlyehHelper.amplifyKeySpellDamage(target, amount);
                    }

                    @Override
                    public void applyCurseOnHit(LivingEntity target, ItemStack staff) {
                        CurseOfRlyehHelper.applyCurseOnHit(target, staff);
                    }
                });

                MinecraftForge.EVENT_BUS.register(CataclysmKeySpellHandler.class);
                MinecraftForge.EVENT_BUS.register(NucleeperNukeProtectionHandler.class);
                MinecraftForge.EVENT_BUS.register(NucleeperNukeKillHandler.class);
                MinecraftForge.EVENT_BUS.register(RaycatAmuletEvents.class);
                MinecraftForge.EVENT_BUS.register(RadiationAllyEvents.class);
                MinecraftForge.EVENT_BUS.register(NuclearGuardianSummonHandler.class);
                MinecraftForge.EVENT_BUS.register(MineGuardianExplosionProtectionHandler.class);
                MinecraftForge.EVENT_BUS.register(NucleeperSummonHandler.class);
                MinecraftForge.EVENT_BUS.register(AtomicBombCleanupHandler.class);
                MinecraftForge.EVENT_BUS.register(TremorzillaBreathHandler.class);
                MinecraftForge.EVENT_BUS.register(MineGuardianSummonHandler.class);
                MinecraftForge.EVENT_BUS.register(BubbledVisualCleanupHandler.class);
                MinecraftForge.EVENT_BUS.register(CurseOfRlyehEvents.class);
                MinecraftForge.EVENT_BUS.register(LuxtructosaurusTephraHandler.class);
                MinecraftForge.EVENT_BUS.register(ExtinctionCatalystHandler.class);
                MinecraftForge.EVENT_BUS.register(TremorsaurusSpiritHandler.class);
                MinecraftForge.EVENT_BUS.register(GrottoceratopsSpiritHandler.class);

                modEventBus.addListener(AcCompatManager::setCustomAttributes);
                modEventBus.addListener(AcCompatManager::commonSetup);
    }

    public static void registerConfig() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, AcConfig.SPEC,
                "goetyominous/goetyominous-alexscaves.toml");
        AcConfig.loadConfig(AcConfig.SPEC,
                FMLPaths.CONFIGDIR.get().resolve("goetyominous/goetyominous-alexscaves.toml").toString());
    }

    public static void commonSetup(FMLCommonSetupEvent event) {
        if (PatchouliCompat.isLoaded()) {
            GoetyOminousPatchouliIntegration.setup(event);
        }
    }

    public static void setCustomAttributes(EntityAttributeCreationEvent event) {
        event.put(AcEntityRegistry.ATLATITAN_SERVANT.get(), AtlatitanServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.GROTTOCERATOPS_SERVANT.get(), GrottoceratopsServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.TREMORSAURUS_SERVANT.get(), TremorsaurusServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.TREMORZILLA_SERVANT.get(), TremorzillaServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.VALLUMRAPTOR_SERVANT.get(), VallumraptorServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.NUCLEEPER_SERVANT.get(), NucleeperServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.BRAINIAC_SERVANT.get(), BrainiacServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.CANIAC_SERVANT.get(), CaniacServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.GAMMAROACH_SERVANT.get(), GammaroachServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.CORRODENT_SERVANT.get(), CorrodentServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.GUMMY_BEAR_SERVANT.get(), GummyBearServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.CARAMEL_CUBE_SERVANT.get(), CaramelCubeServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.GUMBEEPER_SERVANT.get(), GumbeeperServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.GUM_WORM_SERVANT.get(), GumWormServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.VESPER_SERVANT.get(), VesperServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.TELETOR_SERVANT.get(), TeletorServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.FORSAKEN_SERVANT.get(), ForsakenServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.CANDICORN_SERVANT.get(), CandicornServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.MINE_GUARDIAN_SERVANT.get(), MineGuardianServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.NUCLEAR_GUARDIAN_SERVANT.get(), NuclearGuardianServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.HULLBREAKER_SERVANT.get(), HullbreakerServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.DEEP_ONE_SERVANT.get(), DeepOneServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.DEEP_ONE_KNIGHT_SERVANT.get(), DeepOneKnightServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.DEEP_ONE_MAGE_SERVANT.get(), DeepOneMageServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.LICOWITCH_SERVANT.get(), LicowitchServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.RELICHEIRUS_SERVANT.get(), RelicheirusServant.setCustomAttributes().build());
        event.put(AcEntityRegistry.LUXTRUCTOSAURUS_SERVANT.get(), LuxtructosaurusServant.setCustomAttributes().build());
    }
}
