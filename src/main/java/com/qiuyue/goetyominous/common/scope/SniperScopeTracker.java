package com.qiuyue.goetyominous.common.scope;

import com.Polarice3.Goety.api.items.magic.IFocus;
import com.Polarice3.Goety.api.items.magic.IWand;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.magic.spells.SharpSoulBoltSpell;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public final class SniperScopeTracker {

    public static final int FIRE_INTERVAL_TICKS = 10;
    private static final Map<UUID, InteractionHand> SCOPED = new HashMap<>();
    private static final Map<UUID, Long> LAST_SHOT = new HashMap<>();

    public static SharpSoulBoltSpell findSpell(ItemStack stack) {
        if (!(stack.getItem() instanceof IWand)) {
            return null;
        }
        ItemStack focus = IWand.getFocus(stack);
        if (focus.isEmpty() || !(focus.getItem() instanceof IFocus iFocus)) {
            return null;
        }
        if (iFocus.getSpell() instanceof SharpSoulBoltSpell spell) {
            return spell;
        }
        return null;
    }

    public static boolean setScoped(ServerPlayer player, InteractionHand hand) {
        if (findSpell(player.getItemInHand(hand)) == null) {
            return false;
        }
        SCOPED.put(player.getUUID(), hand);
        return true;
    }

    public static boolean isScoped(ServerPlayer player, InteractionHand hand) {
        return SCOPED.get(player.getUUID()) == hand;
    }

    public static boolean canFire(ServerPlayer player, long now) {
        Long last = LAST_SHOT.get(player.getUUID());
        return last == null || now - last >= FIRE_INTERVAL_TICKS;
    }

    public static void markFire(ServerPlayer player, long now) {
        LAST_SHOT.put(player.getUUID(), now);
    }

    public static void clear(ServerPlayer player) {
        clear(player.getUUID());
    }

    private static void clear(UUID uuid) {
        SCOPED.remove(uuid);
        LAST_SHOT.remove(uuid);
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        clear(event.getEntity().getUUID());
    }

    @SubscribeEvent
    public static void onChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        clear(event.getEntity().getUUID());
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        clear(event.getEntity().getUUID());
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof net.minecraft.world.entity.player.Player player) {
            clear(player.getUUID());
        }
    }

    private SniperScopeTracker() {
    }
}
