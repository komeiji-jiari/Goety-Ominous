package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.common.entities.ally.HoglinServant;
import com.Polarice3.Goety.common.ritual.RitualRequirements;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.common.items.ModItems;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public class HoglinServantAscensionEvents {
    public static final String KEY_UNLOCKED = "WarBoarAscension";
    public static final String KEY_DAMAGE = "WarBoarAscensionDamage";
    public static final String KEY_READY = "WarBoarAscensionReady";

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getSide() != LogicalSide.SERVER) return;
        if (!(event.getTarget() instanceof HoglinServant hoglin)) return;
        Player player = event.getEntity();
        LivingEntity owner = hoglin.getTrueOwner();
        if (owner == null || !owner.getUUID().equals(player.getUUID())) return;
        ItemStack held = event.getItemStack();
        boolean salad = held.is(ModItems.CRIMSON_SALAD.get());
        Item snapWarts = ForgeRegistries.ITEMS.getValue(new ResourceLocation("goety", "snap_warts"));
        boolean snap = snapWarts != null && held.is(snapWarts);
        if (!salad && !snap) return;
        CompoundTag data = hoglin.getPersistentData();
        boolean unlocked = data.getBoolean(KEY_UNLOCKED);
        if (!salad && !unlocked) return;
        if (salad) {
            if (!player.getAbilities().instabuild) {
                player.setItemInHand(event.getHand(), new ItemStack(Items.BOWL));
            }
            if (!unlocked && !hoglin.isBaby()) {
                data.putBoolean(KEY_UNLOCKED, true);
                data.putInt(KEY_DAMAGE, 0);
                data.putBoolean(KEY_READY, false);
            }
            hoglin.heal(10.0F);
            hoglin.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 0));
            hoglin.playSound(SoundEvents.GENERIC_EAT, 1.0F, 1.0F);
            if (hoglin.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                        hoglin.getX(), hoglin.getY() + 1.0D, hoglin.getZ(),
                        7, 0.5D, 0.5D, 0.5D, 0.0D);
            }
        } else {
            if (!player.getAbilities().instabuild) {
                held.shrink(1);
            }
            data.putBoolean(KEY_UNLOCKED, false);
            data.putInt(KEY_DAMAGE, 0);
            data.putBoolean(KEY_READY, false);
            hoglin.playSound(SoundEvents.PIGLIN_JEALOUS, 1.0F, 1.0F);
        }
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide) return;
        if (!(event.getSource().getEntity() instanceof HoglinServant hoglin)) return;
        if (victim == hoglin) return;
        CompoundTag data = hoglin.getPersistentData();
        if (!data.getBoolean(KEY_UNLOCKED)) return;
        int dealt = (int) Math.ceil(event.getAmount());
        if (dealt <= 0) return;
        int max = MobsConfig.WarBoarEvolutionDamage.get();
        int prev = data.getInt(KEY_DAMAGE);
        int total = Math.min(prev + dealt, max);
        data.putInt(KEY_DAMAGE, total);
        if (prev < max && total >= max && !hoglin.isBaby() && !data.getBoolean(KEY_READY)) {
            if (!tryAscend(hoglin, true)) {
                data.putBoolean(KEY_READY, true);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;
        if (!(entity instanceof HoglinServant hoglin)) return;
        if (hoglin.tickCount % 20 != 0) return;
        if (hoglin.isBaby()) return;
        CompoundTag data = hoglin.getPersistentData();
        if (!data.getBoolean(KEY_UNLOCKED)) return;
        if (data.getInt(KEY_DAMAGE) < MobsConfig.WarBoarEvolutionDamage.get()) return;
        if (!data.getBoolean(KEY_READY)) {
            if (!tryAscend(hoglin, true)) {
                data.putBoolean(KEY_READY, true);
            }
        } else {
            tryAscend(hoglin, false);
        }
    }

    private static boolean tryAscend(HoglinServant hoglin, boolean notify) {
        if (!(hoglin.level() instanceof ServerLevel serverLevel)) return false;
        LivingEntity owner = hoglin.getTrueOwner();
        if (owner instanceof Player player) {
            boolean allowed = notify
                    ? RitualRequirements.canSummon(serverLevel, player, ModEntityTypes.WARBOAR.get())
                    : canAscendSilently(serverLevel, player);
            if (!allowed) return false;
        }
        ascend(hoglin);
        return true;
    }

    private static boolean canAscendSilently(ServerLevel level, Player player) {
        WarBoar probe = ModEntityTypes.WARBOAR.get().create(level);
        if (probe == null) return true;
        int count = 0;
        for (ServerLevel other : level.getServer().getAllLevels()) {
            for (Entity entity : other.getAllEntities()) {
                if (!(entity instanceof IOwned servant)) continue;
                if (!probe.summonPredicate().test(entity) || servant.getTrueOwner() != player) continue;
                ++count;
            }
        }
        return count < probe.getSummonLimit(player);
    }

    private static void ascend(HoglinServant hoglin) {
        if (!(hoglin.level() instanceof ServerLevel serverLevel)) return;
        WarBoar boar = new WarBoar(ModEntityTypes.WARBOAR.get(), serverLevel);
        boar.copyTrueOwner(hoglin);
        boar.moveTo(hoglin.getX(), hoglin.getY(), hoglin.getZ(), hoglin.getYRot(), hoglin.getXRot());
        boar.setYHeadRot(hoglin.getYHeadRot());
        boar.setYBodyRot(hoglin.yBodyRot);
        boar.yHeadRotO = hoglin.yHeadRotO;
        boar.yBodyRotO = hoglin.yBodyRotO;
        boar.yRotO = hoglin.yRotO;
        boar.xRotO = hoglin.xRotO;
        if (hoglin.hasCustomName()) {
            boar.setCustomName(hoglin.getCustomName());
            boar.setCustomNameVisible(hoglin.isCustomNameVisible());
        }
        boar.setHealth(boar.getMaxHealth());
        for (MobEffectInstance effect : hoglin.getActiveEffects()) {
            boar.addEffect(new MobEffectInstance(effect));
        }
        boar.setNoAi(hoglin.isNoAi());
        if (hoglin.isPersistenceRequired()) {
            boar.setPersistenceRequired();
        }
        CompoundTag hoglinTag = new CompoundTag();
        hoglin.addAdditionalSaveData(hoglinTag);
        if (hoglinTag.getBoolean("IsImmuneToZombification")) {
            boar.setImmuneToZombification(true);
        }
        ForgeEventFactory.onLivingConvert(hoglin, boar);
        hoglin.discard();
        serverLevel.addFreshEntity(boar);
        serverLevel.sendParticles(ParticleTypes.FLASH, boar.getX(), boar.getY() + 1.0D, boar.getZ(),
                1, 0.0D, 0.0D, 0.0D, 0.0D);
    }
}
