package com.qiuyue.goetyominous.common.raid;

import net.minecraft.world.entity.EntityType;

import java.util.List;

public record RaidSpawnDesign(List<Tier> tiers) {

    public record Tier(
            int minSoulEnergy,
            int maxSoulEnergy,
            int minWave,
            int maxWave,
            int waveModulo,
            int waveRemainder,
            int countMin,
            int countMax,
            int countMultiplier,
            boolean perEntry,
            List<Entry> entries
    ) {
        public boolean matches(int soulEnergy, int wave) {
            if (soulEnergy < this.minSoulEnergy) {
                return false;
            }
            if (this.maxSoulEnergy >= 0 && soulEnergy > this.maxSoulEnergy) {
                return false;
            }
            if (wave < this.minWave) {
                return false;
            }
            if (this.maxWave >= 0 && wave > this.maxWave) {
                return false;
            }
            return this.waveModulo <= 1 || wave % this.waveModulo == this.waveRemainder;
        }
    }

    public record Entry(EntityType<?> type, int weight) {
    }
}
