package com.qiuyue.goetyominous.common.entities.util;

import com.Polarice3.Goety.common.entities.util.SummonCircle;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class NecroSummonCircle extends SummonCircle {

    public NecroSummonCircle(EntityType<?> type, Level level) {
        super(type, level);
    }

    public NecroSummonCircle(Level level, BlockPos pos, Entity entity, LivingEntity owner) {
        super(ModEntityTypes.NECRO_SUMMON_CIRCLE.get(), level);
        this.setPos(pos.getX(), pos.getY(), pos.getZ());
        this.entity = entity;
        this.preMade = true;
        this.noPos = true;
        this.setTrueOwner(owner);
    }
}
