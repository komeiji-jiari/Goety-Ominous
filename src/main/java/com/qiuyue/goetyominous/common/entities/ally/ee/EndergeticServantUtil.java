package com.qiuyue.goetyominous.common.entities.ally.ee;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.config.MobsConfig;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import com.teamabnormals.endergetic.core.registry.EEEntityTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.GameRules;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EndergeticServantUtil {

    public static boolean isEndergeticServant(@Nullable Entity entity) {
        return entity instanceof BoofloSummoned || entity instanceof BoofloAdolescentSummoned || entity instanceof BoofloBabySummoned || entity instanceof PuffBugSummoned;
    }

    public static boolean isBoofloSpawnEgg(ItemStack stack) {
        if (stack.is(EeItems.BOOFLO_SERVANT_SPAWN_EGG.get())) {
            return true;
        }
        return stack.getItem() instanceof SpawnEggItem egg && egg.spawnsEntity(stack.getTag(), EEEntityTypes.BOOFLO.get());
    }

    public static boolean isFriendly(IServant servant, @Nullable Entity entity) {
        if (entity == null) {
            return false;
        }
        Entity self = (Entity) servant;
        if (entity == self) {
            return true;
        }
        if (entity instanceof IServant other) {
            LivingEntity owner = servant.getTrueOwner();
            if (owner != null && owner == other) {
                return true;
            }
            if (owner != null && other.getTrueOwner() == owner) {
                return true;
            }
            UUID a = servant.getOwnerId();
            UUID b = other.getOwnerId();
            return a != null && a.equals(b);
        }
        LivingEntity owner = servant.getTrueOwner();
        UUID ownId = servant.getOwnerId();
        if (owner != null) {
            if (entity == owner) {
                return true;
            }
            if (entity instanceof IOwned owned) {
                if (owned.getTrueOwner() == owner) {
                    return true;
                }
                UUID b = owned.getOwnerId();
                if (b != null && b.equals(owner.getUUID())) {
                    return true;
                }
                LivingEntity master = servant.getMasterOwner();
                return master != null && owned.getTrueOwner() == master;
            }
            if (entity instanceof OwnableEntity ownable) {
                LivingEntity otherOwner = ownable.getOwner();
                if (otherOwner != null && (otherOwner == owner || otherOwner == servant.getMasterOwner())) {
                    return true;
                }
            }
            if (entity instanceof LivingEntity living) {
                if (servant.isAllyWith(living)) {
                    return true;
                }
                if (owner.getTeam() != null && owner.getTeam() == living.getTeam()) {
                    return true;
                }
                return !(owner instanceof IServant) && owner.isAlliedTo(living);
            }
            return false;
        }
        if (ownId == null) {
            return false;
        }
        if (entity instanceof IOwned owned) {
            UUID b = owned.getOwnerId();
            return b != null && b.equals(ownId);
        }
        return false;
    }

    public static boolean isFriendlyByOwner(IServant servant, @Nullable Entity entity) {
        return entity instanceof LivingEntity living && isFriendly(servant, living);
    }

    public static void copyServant(IServant from, IServant to) {
        UUID ownerId = from.getOwnerId();
        if (ownerId != null) {
            to.setOwnerId(ownerId);
            int clientId = from.getOwnerClientId();
            if (clientId <= -1) {
                LivingEntity owner = from.getTrueOwner();
                if (owner != null) {
                    clientId = owner.getId();
                }
            }
            if (clientId > -1) {
                to.setOwnerClientId(clientId);
            }
        }
        to.setNatural(from.isNatural());
        to.setHostile(from.isHostile());
        to.setUpgraded(from.isUpgraded());
        if (ownerId != null) {
            to.copyStance(from);
        } else {
            to.setWandering(true);
        }
    }

    public static boolean isMasterImmune(IServant servant, DamageSource source) {
        if (!MobsConfig.ServantsMasterImmune.get()) {
            return false;
        }
        if (!(source.getEntity() instanceof IServant attacker) || attacker.isHostile() || servant.isHostile()) {
            return false;
        }
        LivingEntity owner = servant.getTrueOwner();
        return owner != null && attacker.getTrueOwner() == owner;
    }

    public static void sendDeathMessage(IServant servant, LivingEntity entity) {
        if (!entity.level().isClientSide && entity.hasCustomName() && entity.level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES) && servant.getTrueOwner() instanceof ServerPlayer player) {
            player.sendSystemMessage(entity.getCombatTracker().getDeathMessage());
        }
    }

    public static boolean areOwnedByEachOther(IServant servant, LivingEntity other) {
        if (other instanceof IOwned owned) {
            return owned.getTrueOwner() == (Object) servant && servant.getTrueOwner() == other;
        }
        return false;
    }

    public static <T extends Mob & IServant> void gateGoal(GoalSelector selector, T mob, Class<?> goalClass, boolean wildernessOnly) {
        List<WrappedGoal> goals = new ArrayList<>(selector.getAvailableGoals());
        for (WrappedGoal wrapped : goals) {
            Goal goal = wrapped.getGoal();
            if (goalClass.isInstance(goal) && !(goal instanceof EndergeticGatedGoal)) {
                selector.removeGoal(goal);
                selector.addGoal(wrapped.getPriority(), new EndergeticGatedGoal<>(mob, goal, wildernessOnly));
            }
        }
    }
}
