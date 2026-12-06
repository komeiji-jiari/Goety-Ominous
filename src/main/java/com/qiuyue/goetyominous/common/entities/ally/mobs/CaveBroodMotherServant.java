package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractCaveBroodMother;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class CaveBroodMotherServant extends AbstractCaveBroodMother {

    public CaveBroodMotherServant(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
    }
}
