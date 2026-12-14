package com.qiuyue.goetyominous.common.entities.projectile;

import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.Polarice3.Goety.common.entities.projectiles.SpellThrowableProjectile;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CrimsonSpiderServant;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class CrimsonEggBomb extends AbstractMagmaBombProjectile {

    public CrimsonEggBomb(EntityType<? extends SpellThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void spawnMinions(ServerLevel serverLevel, Vec3 center, LivingEntity owner) {
        CrimsonSpiderServant servant = new CrimsonSpiderServant(
                ModEntityTypes.CRIMSON_SPIDER_SERVANT.get(), serverLevel);
        if (owner != null) {
            servant.setTrueOwner(owner);
        } else {
            servant.setHostile(true);
        }
        servant.moveTo(center.x, center.y, center.z);
        MobUtil.moveDownToGround(servant);
        servant.setPersistenceRequired();
        servant.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(servant.blockPosition()),
                MobSpawnType.MOB_SUMMONED, (SpawnGroupData) null, (CompoundTag) null);
        if (owner instanceof AbstractBroodMother broodMother && !broodMother.isHostile()) {
            servant.setLimitedLife(MobUtil.getSummonLifespan(serverLevel));
        }
        serverLevel.addFreshEntity(servant);
    }
}
