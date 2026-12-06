package com.qiuyue.goetyominous.common.entities.hostile;

import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.network.ModServerBossInfo;
import com.Polarice3.Goety.config.MainConfig;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.MiscCapHelper;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractCaveBroodMother;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.Tags;

import javax.annotation.Nullable;

public class CaveBroodMother extends AbstractCaveBroodMother {

    private final ModServerBossInfo bossInfo = new ModServerBossInfo(this, BossBarColor.RED, false, false);

    public CaveBroodMother(EntityType<? extends AbstractBroodMother> type, Level level) {
        super(type, level);
        this.setHostile(true);
        this.setHealth(this.getMaxHealth());
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (this.hasCustomName()) {
            this.bossInfo.setName(this.getDisplayName());
        }
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        this.bossInfo.setName(this.getDisplayName());
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        if (MainConfig.SpecialBossBar.get()) {
            this.bossInfo.addPlayer(player);
        }
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount % 5 == 0) {
            this.bossInfo.update();
        }
        this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
        MiscCapHelper.updateMobTarget(this);
    }

    @Override
    public boolean isAlliedTo(Entity entity) {
        if (entity == this) {
            return true;
        } else if (super.isAlliedTo(entity)) {
            return true;
        } else if (!(entity instanceof Spider)) {
            return false;
        } else {
            return this.getTeam() == null && entity.getTeam() == null;
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        this.alertSpooders();
        return super.hurt(source, amount);
    }

    protected void alertSpooders() {
        double range = this.getAttributeValue(Attributes.FOLLOW_RANGE);
        AABB area = AABB.unitCubeFromLowerCorner(this.position()).inflate(range, 10.0D, range);
        for (Mob mob : this.level().getEntitiesOfClass(Mob.class, area)) {
            if (mob.getTarget() != null
                    || this.getLastHurtByMob() == null
                    || this.getLastHurtByMob() instanceof Spider
                    || MobUtil.areAllies(this.getLastHurtByMob(), this)
                    || !(mob instanceof Spider)
                    || mob.getType().is(ModTags.EntityTypes.MINI_BOSSES)
                    || mob.getType().is(Tags.EntityTypes.BOSSES)
                    || !EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(this.getLastHurtByMob())) {
                continue;
            }
            mob.setTarget(this.getLastHurtByMob());
        }
    }
}
