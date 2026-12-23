package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.api.magic.ISpell;
import com.Polarice3.Goety.api.magic.SpellType;
import com.Polarice3.Goety.common.items.ModItems;
import com.Polarice3.Goety.common.magic.ModSpells;
import com.Polarice3.Goety.common.magic.Spell;
import com.Polarice3.Goety.config.SpellConfig;
import com.Polarice3.Goety.utils.WandUtil;
import java.util.List;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.RegistryObject;

final class Focus {
    private Focus() {
    }

    static ISpell get(int id) {
        return switch (id) {
            case 1 -> ModSpells.ILLUSION;
            case 2 -> ModSpells.IGNITE;
            case 3 -> ModSpells.SOUL_BOLT;
            case 4 -> ModSpells.MAGIC_BOLT;
            case 6 -> ModSpells.GLOW_LIGHT;
            case 9 -> ModSpells.IRON_HIDE;
            case 10 -> ModSpells.BULWARK;
            case 11 -> ModSpells.SOUL_HEAL;
            case 12 -> ModSpells.SHOCKWAVE;
            case 13 -> ModSpells.WEAKENING;
            case 14 -> ModSpells.ARROW_RAIN;
            case 15 -> ModSpells.TELEKINESIS;
            case 17 -> ModSpells.ORDER;
            case 18 -> ModSpells.SONIC_BOOM;
            case 19 -> ModSpells.CORRUPTION;
            case 20 -> ModSpells.SWARM;
            case 21 -> ModSpells.POISON_DART;
            case 22 -> ModSpells.BLOSSOMING;
            case 23 -> ModSpells.GRAPPLE;
            case 24 -> ModSpells.HUNTING;
            case 25 -> ModSpells.MAULING;
            case 26 -> ModSpells.SLIMY;
            case 27 -> ModSpells.CARRION;
            case 28 -> ModSpells.OVERGROWTH;
            case 29 -> ModSpells.ENTANGLING;
            case 30 -> ModSpells.WHISPERING;
            case 31 -> ModSpells.LEAPING;
            case 32 -> ModSpells.LAUNCH;
            case 33 -> ModSpells.FLYING;
            case 35 -> ModSpells.WHIRLWIND;
            case 36 -> ModSpells.CYCLONE;
            case 37 -> ModSpells.UPDRAFT;
            case 38 -> ModSpells.WIND_BLAST;
            case 39 -> ModSpells.RAZOR_WIND;
            case 40 -> ModSpells.TREMBLING;
            case 41 -> ModSpells.BARRICADE;
            case 42 -> ModSpells.QUAKING;
            case 43 -> ModSpells.EARTH_PUNCH;
            case 44 -> ModSpells.SMACK_STONE;
            case 45 -> ModSpells.TEMBLOR_CLAP;
            case 46 -> ModSpells.MINISTROUS;
            case 47 -> ModSpells.PULVERIZE;
            case 48 -> ModSpells.ROTATION;
            case 49 -> ModSpells.BURROWING;
            case 50 -> ModSpells.SENSING;
            case 51 -> ModSpells.SCATTER;
            case 52 -> ModSpells.ERUPTION;
            case 53 -> ModSpells.WATER_JET;
            case 54 -> ModSpells.BOUNCY_BUBBLE;
            case 55 -> ModSpells.STEAMING;
            case 56 -> ModSpells.TRIDENT_STORM;
            case 57 -> ModSpells.PRISMA_BEAM;
            case 58 -> ModSpells.GUARDIAN;
            case 59 -> ModSpells.BIOMINE;
            case 60 -> ModSpells.WATER_WHIP;
            case 61 -> ModSpells.TIDAL;
            case 62 -> ModSpells.FROST_BREATH;
            case 63 -> ModSpells.ICE_SPIKE;
            case 64 -> ModSpells.ICE_STORM;
            case 65 -> ModSpells.HAIL;
            case 66 -> ModSpells.ICEOLOGY;
            case 67 -> ModSpells.BLIZZARD;
            case 68 -> ModSpells.CHILLING;
            case 69 -> ModSpells.FROST_NOVA;
            case 70 -> ModSpells.FROSTBORN;
            case 71 -> ModSpells.FIRE_BREATH;
            case 72 -> ModSpells.FIREBALL;
            case 73 -> ModSpells.LAVABALL;
            case 74 -> ModSpells.BOMBARDMENT;
            case 75 -> ModSpells.METEOR_SHOWER;
            case 76 -> ModSpells.MAGMA_BOMB;
            case 77 -> ModSpells.FIRE_BLAST;
            case 78 -> ModSpells.FLAME_STRIKE;
            case 79 -> ModSpells.WITHER_SKULL;
            case 80 -> ModSpells.GHASTLY;
            case 81 -> ModSpells.BLAZING;
            case 82 -> ModSpells.HOGGING;
            case 83 -> ModSpells.ROTTING;
            case 84 -> ModSpells.OSSEOUS;
            case 85 -> ModSpells.GHOST_FIRE;
            case 86 -> ModSpells.REAPING;
            case 87 -> ModSpells.SPOOKY;
            case 88 -> ModSpells.PHANTASM;
            case 89 -> ModSpells.VANGUARD;
            case 90 -> ModSpells.BLACKGUARD;
            case 91 -> ModSpells.LEECHING;
            case 92 -> ModSpells.KILLING;
            case 93 -> ModSpells.SKULL;
            case 94 -> ModSpells.CHARGE;
            case 95 -> ModSpells.SHOCKING;
            case 96 -> ModSpells.THUNDERBOLT;
            case 97 -> ModSpells.ELECTROCUTE;
            case 98 -> ModSpells.SURGING;
            case 99 -> ModSpells.SPRIGHTLY;
            case 100 -> ModSpells.MONSOON;
            case 101 -> ModSpells.DISCHARGE;
            case 102 -> ModSpells.BOLTING;
            case 103 -> ModSpells.LIGHTNING;
            case 104 -> ModSpells.THUNDERSTORM;
            case 105 -> ModSpells.VEXING;
            case 106 -> ModSpells.BITING;
            case 107 -> ModSpells.FEAST;
            case 108 -> ModSpells.TEETH;
            case 109 -> ModSpells.SHREDDING;
            case 110 -> ModSpells.SWORD;
            case 111 -> ModSpells.CALL;
            case 112 -> ModSpells.TROOP;
            case 113 -> ModSpells.RECALL;
            case 114 -> ModSpells.ENDER_CHEST;
            case 115 -> ModSpells.END_WALK;
            case 116 -> ModSpells.BLINK;
            case 117 -> ModSpells.BANISH;
            case 118 -> ModSpells.TUNNEL;
            case 119 -> ModSpells.RUPTURE;
            case 120 -> ModSpells.STELLAR;
            case 121 -> ModSpells.VOID_FLASH;
            case 122 -> ModSpells.WATCHING;
            case 123 -> ModSpells.BLASTING;
            case 124 -> ModSpells.SNARING;
            default -> throw new IllegalArgumentException("Unassigned focus " + id);
        };
    }

    static int cooldown(int life, int id, LivingEntity caster) {
        if (life == 7) {
            return 0;
        }
        if (id == 3) {
            return Math.max(0, (Integer)SpellConfig.SoulBoltCoolDown.get());
        }
        if (life == 1 && id == 11) {
            return 6000;
        }
        if (life == 1 && id == 18) {
            return 1800;
        }
        return Rotation.interval(life, Focus.get(id).spellCooldown(caster));
    }

    static ItemStack staff(int id) {
        return new ItemStack((ItemLike)(switch (Focus.get(id).getSpellType()) {
            case WILD -> (Item)ModItems.WILD_STAFF.get();
            case WIND -> (Item)ModItems.WIND_STAFF.get();
            case GEOMANCY -> (Item)ModItems.GEO_STAFF.get();
            case ABYSS -> (Item)ModItems.ABYSS_STAFF.get();
            case FROST -> (Item)ModItems.FROST_STAFF.get();
            case NETHER -> (Item)ModItems.NETHER_STAFF.get();
            case NECROMANCY -> (Item)ModItems.NECRO_STAFF.get();
            case STORM -> (Item)ModItems.STORM_STAFF.get();
            case ILL -> (Item)ModItems.OMINOUS_STAFF.get();
            case VOID -> (Item)ModItems.VOID_STAFF.get();
            default -> (Item)ModItems.DARK_WAND.get();
        }));
    }

    static boolean amplified(int id) {
        Spell spell;
        ISpell iSpell = Focus.get(id);
        return iSpell instanceof Spell && (spell = (Spell)iSpell).rightStaff(Focus.staff(id));
    }

    static void original(LavaChickenEntity boss, int id) {
        ISpell spell = Focus.get(id);
        spell.SpellResult(boss.server(), (LivingEntity)boss, Focus.staff(id), WandUtil.getStats((LivingEntity)boss, (ISpell)spell));
        if (id == 38) {
            for (RegistryObject other : List.of(ModItems.WILD_STAFF, ModItems.NETHER_STAFF, ModItems.FROST_STAFF, ModItems.VOID_STAFF, ModItems.STORM_STAFF)) {
                spell.SpellResult(boss.server(), (LivingEntity)boss, new ItemStack((ItemLike)other.get()), WandUtil.getStats((LivingEntity)boss, (ISpell)spell));
            }
        }
        if (id == 85) {
            spell.SpellResult(boss.server(), (LivingEntity)boss, new ItemStack((ItemLike)ModItems.NAMELESS_STAFF.get()), WandUtil.getStats((LivingEntity)boss, (ISpell)spell));
        }
    }

    static float damage(int id) {
        return switch (id) {
            case 3 -> ((Double)SpellConfig.SoulBoltDamage.get()).floatValue();
            case 4 -> ((Double)SpellConfig.MagicBoltDamage.get()).floatValue();
            case 12 -> ((Double)SpellConfig.ShockwaveDamage.get()).floatValue();
            case 18 -> ((Double)SpellConfig.SonicBoomDamage.get()).floatValue();
            case 19 -> ((Double)SpellConfig.CorruptedBeamDamage.get()).floatValue();
            case 20 -> ((Double)SpellConfig.SwarmDamage.get()).floatValue();
            case 21 -> ((Double)SpellConfig.PoisonDartDamage.get()).floatValue();
            case 22 -> ((Double)SpellConfig.BlossomDamage.get()).floatValue();
            case 37 -> ((Double)SpellConfig.UpdraftBlastDamage.get()).floatValue();
            case 39 -> ((Double)SpellConfig.RazorWindDamage.get()).floatValue();
            case 42 -> ((Double)SpellConfig.QuakingDamage.get()).floatValue();
            case 43 -> ((Double)SpellConfig.EarthFistDamage.get()).floatValue();
            case 44 -> ((Double)SpellConfig.SmackStoneDamage.get()).floatValue();
            case 45 -> ((Double)SpellConfig.TemblorClapDamage.get()).floatValue();
            case 51 -> ((Double)SpellConfig.ScatterMineDamage.get()).floatValue();
            case 52 -> ((Double)SpellConfig.PyroclastDamage.get()).floatValue();
            case 53 -> ((Double)SpellConfig.WaterJetDamage.get()).floatValue();
            case 54 -> ((Double)SpellConfig.BouncyBubbleDamage.get()).floatValue();
            case 55 -> ((Double)SpellConfig.SteamingDamage.get()).floatValue();
            case 56 -> ((Double)SpellConfig.TridentStormDamage.get()).floatValue();
            case 57 -> ((Double)SpellConfig.PrismaBeamDamage.get()).floatValue();
            case 59 -> ((Double)SpellConfig.BiomineDamage.get()).floatValue();
            case 60 -> ((Double)SpellConfig.WaterWhipDamage.get()).floatValue();
            case 61 -> ((Double)SpellConfig.TidalBaseDamage.get()).floatValue();
            case 62 -> ((Double)SpellConfig.FrostBreathDamage.get()).floatValue();
            case 63 -> ((Double)SpellConfig.IceSpikeDamage.get()).floatValue();
            case 64 -> ((Double)SpellConfig.IceStormDamage.get()).floatValue();
            case 65 -> ((Double)SpellConfig.HailDamage.get()).floatValue();
            case 66 -> ((Double)SpellConfig.IceChunkDamage.get()).floatValue();
            case 67 -> ((Double)SpellConfig.IceStormDamage.get()).floatValue();
            case 69 -> ((Double)SpellConfig.FrostNovaDamage.get()).floatValue();
            case 71 -> ((Double)SpellConfig.FireBreathDamage.get()).floatValue();
            case 72 -> ((Double)SpellConfig.FireballDamage.get()).floatValue();
            case 73 -> ((Double)SpellConfig.LavaballDamage.get()).floatValue();
            case 75 -> ((Double)SpellConfig.FireballDamage.get()).floatValue();
            case 76 -> ((Double)SpellConfig.LavaballDamage.get()).floatValue();
            case 77 -> ((Double)SpellConfig.FireBlastDamage.get()).floatValue();
            case 78 -> ((Double)SpellConfig.FlameStrikeDamage.get()).floatValue();
            case 79 -> ((Double)SpellConfig.WitherSkullDamage.get()).floatValue();
            case 91 -> ((Double)SpellConfig.LeechingDamage.get()).floatValue();
            case 93 -> ((Double)SpellConfig.HauntedSkullDamage.get()).floatValue();
            case 95 -> ((Double)SpellConfig.ShockingDamage.get()).floatValue();
            case 96 -> ((Double)SpellConfig.ThunderboltDamage.get()).floatValue();
            case 97 -> ((Double)SpellConfig.ElectroOrbDamage.get()).floatValue();
            case 98 -> ((Double)SpellConfig.SurgingDamage.get()).floatValue();
            case 101 -> ((Double)SpellConfig.DischargeDamage.get()).floatValue();
            case 102 -> ((Double)SpellConfig.BoltingDamage.get()).floatValue();
            case 103 -> ((Double)SpellConfig.LightningDamage.get()).floatValue();
            case 104 -> ((Double)SpellConfig.ThunderstormDamage.get()).floatValue();
            case 106 -> ((Double)SpellConfig.FangDamage.get()).floatValue();
            case 107 -> ((Double)SpellConfig.FangDamage.get()).floatValue();
            case 108 -> ((Double)SpellConfig.ViciousToothDamage.get()).floatValue();
            case 109 -> ((Double)SpellConfig.SpikeDamage.get()).floatValue();
            case 119 -> ((Double)SpellConfig.RuptureDamage.get()).floatValue();
            case 120 -> ((Double)SpellConfig.VoidShockDamage.get()).floatValue();
            case 121 -> ((Double)SpellConfig.VoidBombDamage.get()).floatValue();
            case 14 -> 4.0f + ((Double)SpellConfig.ArrowRainExtraDamage.get()).floatValue();
            case 6, 15, 31, 50 -> 0.0f;
            case 23, 28, 29, 35, 36, 38, 40 -> 3.0f;
            case 92 -> 30.0f;
            case 110 -> 9.0f;
            default -> 6.0f;
        };
    }
}

