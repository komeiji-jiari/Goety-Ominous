package com.qiuyue.goetyominous.compat.jade;

import com.Polarice3.Goety.common.items.equipment.HammerItem;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.mobs.PiglinBruteServant;
import com.qiuyue.goetyominous.common.entities.ally.mobs.PiglinServant;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IServerDataProvider;

public enum PiglinEvolutionProvider implements IServerDataProvider<EntityAccessor> {
    INSTANCE;

    @Override
    public void appendServerData(CompoundTag tag, EntityAccessor accessor) {
        if (accessor.getEntity() instanceof AbstractPiglinServant piglin && !piglin.isBaby()) {
            tag.putInt("MeleeDamageDealt", piglin.getMeleeDamageDealt());
            tag.putInt("RangedDamageDealt", piglin.getRangedDamageDealt());
            tag.putBoolean("UpgradesLocked", piglin.upgradesLocked());
            if (piglin instanceof PiglinBruteServant brute) {
                tag.putBoolean("Firebrand", brute.isFirebrandHeld());
            }
            if (piglin instanceof PiglinServant) {
                tag.putBoolean("Hammer", piglin.getMainHandItem().getItem() instanceof HammerItem);
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation(GoetyOminous.MOD_ID, "piglin_evolution");
    }
}
