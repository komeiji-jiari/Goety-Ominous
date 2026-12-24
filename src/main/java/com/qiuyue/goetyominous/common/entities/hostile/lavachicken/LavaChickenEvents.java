package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.entities.ally.GuardianServant;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.common.entities.projectiles.FireTornado;
import com.Polarice3.Goety.common.entities.projectiles.GlowLight;
import com.Polarice3.Goety.common.entities.projectiles.GroundProjectile;
import com.Polarice3.Goety.common.entities.projectiles.SpellEntity;
import com.Polarice3.Goety.common.entities.util.AbstractTrap;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID)
public final class LavaChickenEvents {
    private static final List<Message> REQUESTS = new ArrayList<>();

    private LavaChickenEvents() {
    }

    @SubscribeEvent
    public static void legacyMappings(MissingMappingsEvent event) {
        for (MissingMappingsEvent.Mapping<EntityType<?>> entry
                : event.getMappings(ForgeRegistries.ENTITY_TYPES.getRegistryKey(), "sevenreturns")) {
            if (entry.getKey().getPath().equals("lava_chicken")) {
                entry.remap(ModEntityTypes.LAVA_CHICKEN.get());
            }
        }
    }

    @SubscribeEvent
    public static void drops(LivingDropsEvent event) {
        if (Army.noLoot(event.getEntity())) {
            event.getDrops().clear();
        }
    }

    @SubscribeEvent
    public static void experience(LivingExperienceDropEvent event) {
        if (Army.noLoot(event.getEntity())) {
            event.setDroppedExperience(0);
        }
    }

    private static LavaChickenEntity controller(Entity actor) {
        if (actor instanceof LavaChickenEntity chicken) {
            return chicken;
        }
        if (actor != null
                && (actor.getTags().contains("sevenreturns.temporary") || actor.getTags().contains("sevenreturns.effect"))
                && actor.getPersistentData().hasUUID("SevenReturnsMaster")
                && actor.level() instanceof ServerLevel level
                && level.getEntity(actor.getPersistentData().getUUID("SevenReturnsMaster")) instanceof LavaChickenEntity chicken) {
            return chicken;
        }
        return null;
    }

    @SubscribeEvent
    public static void spawned(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        Entity e = event.getEntity();
        if (event.loadedFromDisk()) {
            if (e.getTags().contains("sevenreturns.effect")) {
                event.setCanceled(true);
            } else if (e instanceof LivingEntity living && e.getTags().contains("sevenreturns.temporary")) {
                LavaChickenEntity boss = controller(e);
                if (boss != null) {
                    if (!boss.fight.army.currentStage(living)) {
                        event.setCanceled(true);
                    } else {
                        boss.fight.army.restored(living);
                    }
                }
            }
            return;
        }
        if (e instanceof ItemEntity item && guardedDrop(item)) {
            event.setCanceled(true);
            return;
        }
        if (e instanceof Owned owned) {
            LivingEntity parent = owned.getTrueOwner();
            LavaChickenEntity boss = controller(parent);
            if (boss != null && !boss.fight.army.acceptSummon(owned, parent)) {
                event.setCanceled(true);
            }
            return;
        }
        Entity source;
        if (e instanceof FireTornado tornado && tornado.getOwnerId() != null) {
            source = ((ServerLevel) event.getLevel()).getEntity(tornado.getOwnerId());
        } else if (e instanceof Projectile projectile) {
            source = projectile.getOwner();
        } else if (e instanceof SpellEntity spell) {
            source = spell.getOwner();
        } else if (e instanceof GroundProjectile ground) {
            source = ground.getOwner();
        } else if (e instanceof AbstractTrap trap) {
            source = trap.getOwner();
        } else {
            source = null;
        }
        LavaChickenEntity owner = controller(source);
        if (owner != null) {
            if (!owner.fight.admitEffect(e)) {
                event.setCanceled(true);
                return;
            }
            Army.markEffect(e, owner);
            if (source != null && Army.isGuard(source)) {
                Army.markGuard(e);
            }
            owner.fight.remnants.add(e);
        }
    }

    private static boolean guardedDrop(ItemEntity item) {
        CompoundTag tag = item.getItem().getTag();
        if (tag == null || !(item.level() instanceof ServerLevel level)) {
            return false;
        }
        UUID owner = null;
        if (tag.hasUUID("owner")) {
            owner = tag.getUUID("owner");
        } else if (tag.hasUUID("Owner")) {
            owner = tag.getUUID("Owner");
        } else if (tag.contains("entity", 10) && tag.getCompound("entity").hasUUID("Owner")) {
            owner = tag.getCompound("entity").getUUID("Owner");
        }
        return owner != null && level.getEntity(owner) instanceof LavaChickenEntity;
    }

    @SubscribeEvent
    public static void glowImpact(ProjectileImpactEvent event) {
        Projectile projectile = event.getProjectile();
        if (!(projectile instanceof GlowLight glow)) {
            return;
        }
        if (!(glow.getOwner() instanceof LavaChickenEntity boss)) {
            return;
        }
        if (glow.level().isClientSide) {
            return;
        }
        HitResult hitResult = event.getRayTraceResult();
        if (!(hitResult instanceof EntityHitResult hit)
                || !(hit.getEntity() instanceof LivingEntity victim)
                || !boss.hostile(victim) || victim.isCurrentlyGlowing()) {
            event.setCanceled(true);
            glow.discard();
        }
    }

    @SubscribeEvent
    public static void protectBystanders(LivingAttackEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        Entity source = event.getSource().getEntity();
        LavaChickenEntity owner = controller(source);
        if (owner != null && source instanceof GuardianServant guardian && Army.screened(guardian, event.getEntity())) {
            event.setCanceled(true);
            return;
        }
        if (owner != null && owner.own(event.getEntity())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void servantTarget(LivingChangeTargetEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        if (Army.isEcho(event.getNewTarget())) {
            event.setCanceled(true);
            return;
        }
        if (!event.getEntity().getTags().contains("sevenreturns.temporary")) {
            return;
        }
        LavaChickenEntity owner = controller(event.getEntity());
        if (owner == null) {
            return;
        }
        LivingEntity enemy = owner.getTarget();
        if (enemy == null || !enemy.isAlive()
                || event.getEntity() instanceof GuardianServant guardian && Army.screened(guardian, enemy)) {
            event.setNewTarget(null);
        } else if (event.getNewTarget() != null) {
            event.setNewTarget(enemy);
        }
    }

    @SubscribeEvent
    public static void army(LivingEvent.LivingTickEvent event) {
        Army.observe(event.getEntity());
    }

    static void later(MinecraftServer server, List<UUID> players) {
        if (!players.isEmpty()) {
            REQUESTS.add(new Message(server.getTickCount() + 40, players));
        }
    }

    @SubscribeEvent
    public static void tick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || REQUESTS.isEmpty()) {
            return;
        }
        MinecraftServer server = event.getServer();
        REQUESTS.removeIf(m -> {
            if (m.tick > server.getTickCount()) {
                return false;
            }
            for (UUID id : m.audience) {
                ServerPlayer player = server.getPlayerList().getPlayer(id);
                if (player != null) {
                    player.sendSystemMessage(LavaChickenEntity.yell(Component.translatable("message.goetyominous.lava_chicken.request")));
                }
            }
            return true;
        });
    }

    @SubscribeEvent
    public static void stop(ServerStoppedEvent event) {
        REQUESTS.clear();
    }

    private record Message(int tick, List<UUID> audience) {
    }
}
