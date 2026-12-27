package com.qiuyue.goetyominous.common.entities.ally.neutral;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ally.HoglinServant;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.utils.EntityFinder;
import com.Polarice3.Goety.utils.SEHelper;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class PiglinSquadHelper {
    private static final String LEADER_TAG = "PiglinSquadLeader";
    private static boolean checkedMutantHoglin;
    @Nullable
    private static EntityType<?> mutantHoglinType;
    private static boolean checkedMonstrosity;
    @Nullable
    private static EntityType<?> monstrosityType;

    private PiglinSquadHelper() {
    }

    @Nullable
    private static EntityType<?> mutantHoglinType() {
        if (!checkedMutantHoglin) {
            checkedMutantHoglin = true;
            mutantHoglinType = ForgeRegistries.ENTITY_TYPES.getValue(
                    new ResourceLocation("goetyominous", "mutant_hoglin_servant"));
        }
        return mutantHoglinType;
    }

    @Nullable
    private static EntityType<?> monstrosityType() {
        if (!checkedMonstrosity) {
            checkedMonstrosity = true;
            monstrosityType = ForgeRegistries.ENTITY_TYPES.getValue(
                    new ResourceLocation("goety_cataclysm", "netherite_monstrosity"));
        }
        return monstrosityType;
    }

    public static boolean isNetheriteMonstrosity(Summoned summoned) {
        EntityType<?> type = monstrosityType();
        return type != null && summoned.getType() == type;
    }

    public static boolean isExternalEligible(Summoned summoned) {
        return summoned instanceof HoglinServant || isNetheriteMonstrosity(summoned);
    }

    public static boolean isEligible(Summoned summoned) {
        if (summoned instanceof AbstractPiglinServant || summoned instanceof HoglinServant
                || summoned instanceof WarBoar || isNetheriteMonstrosity(summoned)) {
            return true;
        }
        EntityType<?> type = mutantHoglinType();
        return type != null && summoned.getType() == type;
    }

    @Nullable
    public static AbstractPiglinServant getLeader(Summoned summoned) {
        if (summoned instanceof AbstractPiglinServant piglin) {
            return piglin.getLeader();
        }
        if (summoned.level().isClientSide || !isEligible(summoned)) {
            return null;
        }
        if (!summoned.getPersistentData().hasUUID(LEADER_TAG)) {
            return null;
        }
        UUID uuid = summoned.getPersistentData().getUUID(LEADER_TAG);
        LivingEntity living = EntityFinder.getLivingEntityByUuiD(uuid);
        if (living instanceof AbstractPiglinServant leader && leader.isAlive()
                && leader.canBeLeader() && leader != summoned) {
            return leader;
        }
        return null;
    }

    public static void setLeader(Summoned summoned, @Nullable AbstractPiglinServant leader) {
        if (summoned instanceof AbstractPiglinServant piglin) {
            piglin.setLeader(leader);
            return;
        }
        if (summoned.level().isClientSide) {
            return;
        }
        if (leader != null && leader != summoned) {
            summoned.getPersistentData().putUUID(LEADER_TAG, leader.getUUID());
            summoned.getNavigation().stop();
        } else {
            summoned.getPersistentData().remove(LEADER_TAG);
        }
    }

    public static boolean canBeFollower(Summoned summoned) {
        if (summoned instanceof AbstractPiglinServant piglin) {
            return piglin.canBeFollower();
        }
        return true;
    }

    public static boolean isWoundedOrCrippled(Summoned summoned) {
        if (summoned instanceof AbstractPiglinServant piglin) {
            return piglin.isWoundedOrCrippled();
        }
        return summoned.hasEffect(GoetyEffects.CRIPPLED.get());
    }

    public static boolean canJoinPiglinSquad(Summoned summoned) {
        if (summoned instanceof AbstractPiglinServant piglin) {
            return piglin.canJoinPatrol();
        }
        LivingEntity owner = summoned.getTrueOwner();
        if (owner instanceof Player player && SEHelper.isGrounded(player, summoned)) {
            return false;
        }
        return !isWoundedOrCrippled(summoned);
    }

    public static boolean tryJoinFromCommand(Summoned self, LivingEntity target, boolean group) {
        if (!isEligible(self)) {
            return false;
        }
        AbstractPiglinServant leader = null;
        if (target != self) {
            if (target instanceof AbstractPiglinServant piglin) {
                if (piglin.isLeader()) {
                    leader = piglin;
                } else if (piglin.isFollower()) {
                    leader = piglin.getLeader();
                }
            } else if (target instanceof Summoned other && isEligible(other)) {
                leader = getLeader(other);
            }
        }
        if (leader == null || !canBeFollower(self)) {
            return false;
        }
        setLeader(self, leader);
        self.setFollowing();
        LivingEntity owner = self.getTrueOwner();
        if (owner instanceof Player player) {
            if (group) {
                player.displayClientMessage(Component.translatable("info.goety.servant.setLeaderGroup",
                        leader.getDisplayName()), true);
            } else {
                player.displayClientMessage(Component.translatable("info.goety.servant.setLeader",
                        self.getDisplayName(), leader.getDisplayName()), true);
            }
        }
        return true;
    }

    public static void tickFollower(Summoned self) {
        if (self.level().isClientSide) {
            return;
        }
        AbstractPiglinServant leader = getLeader(self);
        if (leader == null) {
            return;
        }
        boolean selfLeader = self instanceof AbstractPiglinServant piglin && piglin.isLeader();
        if (!((leader.tickCount < 100 || leader.isLeader()) && !leader.isDeadOrDying() && !selfLeader)) {
            setLeader(self, null);
            return;
        }
        if (self instanceof AbstractPiglinServant piglin && leader.tickCount < 20) {
            piglin.setLeaderClientId(leader.getId());
        }
        if (!isWoundedOrCrippled(self)) {
            if (leader.getTarget() != null && self.getPriorityTarget() == null && self.getTarget() == null) {
                self.setTarget(leader.getTarget());
            }
            if (leader.getTrueOwner() != null && self.getTrueOwner() != leader.getTrueOwner()) {
                self.setTrueOwner(leader.getTrueOwner());
            }
        }
    }

    public static void ensureExternalGoals(Summoned self) {
        for (WrappedGoal wrapped : self.goalSelector.getAvailableGoals()) {
            if (wrapped.getGoal() instanceof PiglinSquadFollowGoal) {
                return;
            }
        }
        List<Goal> remove = new ArrayList<>();
        for (WrappedGoal wrapped : self.goalSelector.getAvailableGoals()) {
            Goal goal = wrapped.getGoal();
            if (goal instanceof Summoned.FollowOwnerGoal || goal instanceof Summoned.WanderGoal) {
                remove.add(goal);
            }
        }
        for (Goal goal : remove) {
            self.goalSelector.removeGoal(goal);
        }
        self.goalSelector.addGoal(5, new PiglinSquadFollowGoal(self, self.getFollowSpeed(), 10.0F, 2.0F));
        if (self instanceof HoglinServant) {
            self.goalSelector.addGoal(5, new PiglinSquadWanderGoal<>(self, 0.4D));
        } else if (isNetheriteMonstrosity(self)) {
            self.goalSelector.addGoal(5, new PiglinSquadWanderGoal<>(self, 1.0D, 80.0F));
        }
    }
}
