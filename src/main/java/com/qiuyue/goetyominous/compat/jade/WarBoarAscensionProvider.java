package com.qiuyue.goetyominous.compat.jade;

import com.Polarice3.Goety.common.entities.ally.HoglinServant;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.events.HoglinServantAscensionEvents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IServerDataProvider;

public enum WarBoarAscensionProvider implements IServerDataProvider<EntityAccessor> {
    INSTANCE;

    @Override
    public void appendServerData(CompoundTag tag, EntityAccessor accessor) {
        if (accessor.getEntity() instanceof HoglinServant hoglin) {
            CompoundTag data = hoglin.getPersistentData();
            if (data.getBoolean(HoglinServantAscensionEvents.KEY_UNLOCKED)) {
                tag.putBoolean("WarBoarAscensionUnlocked", true);
                tag.putInt("WarBoarAscensionDamage", data.getInt(HoglinServantAscensionEvents.KEY_DAMAGE));
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation(GoetyOminous.MOD_ID, "warboar_ascension");
    }
}
