package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.ally.undead.Haunt;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.utils.MobUtil;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class NecroHaunt extends Haunt {

    public NecroHaunt(EntityType<? extends Summoned> type, Level worldIn) {
        super(type, worldIn);
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.HauntHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.HauntArmor.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.HauntFollowRange.get())
                .add(Attributes.MOVEMENT_SPEED, 0.15D)
                .add(Attributes.FLYING_SPEED, 0.15D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.HauntDamage.get() * 1.5D);
    }

    @Override
    public void setConfigurableAttributes() {
        super.setConfigurableAttributes();
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.HauntDamage.get() * 1.5D);
    }

    @Override
    protected boolean isSunSensitive() {
        return false;
    }

    @Override
    public void die(DamageSource cause) {
        super.die(cause);
        if (!this.level().isClientSide && this.getTrueOwner() instanceof GraveColossus colossus && colossus.isAlive()) {
            colossus.heal(2.0F);
        }
    }
}
