package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

final class StageLedger
extends SavedData {
    private final CompoundTag completed;

    private StageLedger(CompoundTag data) {
        this.completed = data;
    }

    private static StageLedger get(ServerLevel level) {
        return (StageLedger)level.getServer().overworld().getDataStorage().computeIfAbsent(StageLedger::new, () -> new StageLedger(new CompoundTag()), "sevenreturns_completed");
    }

    static void end(LavaChickenEntity boss) {
        StageLedger ledger = StageLedger.get(boss.server());
        String key = boss.getStringUUID();
        if (ledger.completed.getInt(key) < boss.life()) {
            ledger.completed.putInt(key, boss.life());
            ledger.setDirty();
        }
    }

    static boolean ended(ServerLevel level, UUID uuid, int phase) {
        return phase > 0 && StageLedger.get((ServerLevel)level).completed.getInt(uuid.toString()) >= phase;
    }

    public CompoundTag save(CompoundTag tag) {
        return tag.merge(this.completed);
    }
}

