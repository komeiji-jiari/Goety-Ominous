package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.common.entities.projectiles.SpellThrowableProjectile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class SmallMagmaBomb extends AbstractMagmaBombProjectile {

    public SmallMagmaBomb(EntityType<? extends SpellThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected int igniteSeconds() {
        return 5;
    }
}
