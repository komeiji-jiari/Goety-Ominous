package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractStormNecromancer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class StormNecromancerServant extends AbstractStormNecromancer {

    public StormNecromancerServant(EntityType<? extends AbstractStormNecromancer> type, Level level) {
        super(type, level);
    }

    @Override
    protected void addBehaviourGoals() {
        this.goalSelector.addGoal(5, new Summoned.WanderGoal<>(this, 1.0D));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
    }
}
