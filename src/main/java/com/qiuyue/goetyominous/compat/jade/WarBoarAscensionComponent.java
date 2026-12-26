package com.qiuyue.goetyominous.compat.jade;

import com.Polarice3.Goety.common.entities.ally.HoglinServant;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum WarBoarAscensionComponent implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, EntityAccessor accessor, IPluginConfig config) {
        if (!(accessor.getEntity() instanceof HoglinServant)) {
            return;
        }
        CompoundTag data = accessor.getServerData();
        if (!data.getBoolean("WarBoarAscensionUnlocked")) {
            return;
        }
        tooltip.add(Component.translatable("jade.goetyominous.warboar_ascension_progress",
                data.getInt("WarBoarAscensionDamage"), MobsConfig.WarBoarEvolutionDamage.get()));
    }

    @Override
    public ResourceLocation getUid() {
        return new ResourceLocation(GoetyOminous.MOD_ID, "warboar_ascension");
    }
}
