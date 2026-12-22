package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.entities.neutral.ZPiglinServant;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.config.AttributesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class ZPiglinEnchanter extends ZPiglinForger {

    public ZPiglinEnchanter(EntityType<? extends ZPiglinServant> type, Level level) {
        super(type, level);
        this.refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        EntityDimensions base = this.getType().getDimensions();
        return EntityDimensions.scalable(base.width * 1.25F, base.height * 1.25F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinForgerHealth.get() * 1.25D)
                .add(Attributes.ARMOR, AttributesConfig.PiglinForgerArmor.get() + 2.0D)
                .add(Attributes.ARMOR_TOUGHNESS, AttributesConfig.PiglinForgerArmorToughness.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.PiglinForgerFollowRange.get())
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinForgerDamage.get() * 1.2D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.PiglinForgerHealth.get() * 1.25D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.PiglinForgerArmor.get() + 2.0D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR_TOUGHNESS), AttributesConfig.PiglinForgerArmorToughness.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.PiglinForgerFollowRange.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MOVEMENT_SPEED), 0.23D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.PiglinForgerDamage.get() * 1.2D);
    }

    @Override
    protected ColorUtil getSmashParticleColor(ServerLevel serverLevel, BlockPos blockPos) {
        return new ColorUtil(0xA855F7);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (this.getTrueOwner() == null) {
            return super.doHurtTarget(target);
        }
        return PiglinEnchanter.splitHurtTarget(this, target);
    }
}
