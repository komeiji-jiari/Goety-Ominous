package com.qiuyue.goetyominous.common.raid;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;

import java.util.List;

public final class RaidSpawnController {

    private RaidSpawnController() {
    }

    public static void spawnExtraRaiders(Raid raid, ServerLevel level, int wave, BlockPos pos, int soulEnergy) {
        if (soulEnergy <= 0) {
            return;
        }
        for (RaidSpawnDesign.Tier tier : RaidSpawnDesignManager.tiers()) {
            if (!tier.matches(soulEnergy, wave)) {
                continue;
            }
            if (tier.perEntry()) {
                for (RaidSpawnDesign.Entry entry : tier.entries()) {
                    int count = randomBetween(level.random, tier.countMin(), tier.countMax());
                    for (int i = 0; i < count; i++) {
                        spawn(raid, level, wave, pos, entry.type());
                    }
                }
            } else {
                int count = randomBetween(level.random, tier.countMin(), tier.countMax()) * tier.countMultiplier();
                for (int i = 0; i < count; i++) {
                    RaidSpawnDesign.Entry entry = pick(level.random, tier.entries());
                    if (entry != null) {
                        spawn(raid, level, wave, pos, entry.type());
                    }
                }
            }
        }
    }

    private static void spawn(Raid raid, ServerLevel level, int wave, BlockPos pos, EntityType<?> type) {
        Entity entity = type.create(level);
        if (entity instanceof Raider raider) {
            raid.joinRaid(wave, raider, pos, false);
        }
    }

    private static int randomBetween(RandomSource random, int min, int max) {
        return max <= min ? min : min + random.nextInt(max - min + 1);
    }

    private static RaidSpawnDesign.Entry pick(RandomSource random, List<RaidSpawnDesign.Entry> entries) {
        int total = 0;
        for (RaidSpawnDesign.Entry entry : entries) {
            total += entry.weight();
        }
        if (total <= 0) {
            return null;
        }
        int roll = random.nextInt(total);
        for (RaidSpawnDesign.Entry entry : entries) {
            roll -= entry.weight();
            if (roll < 0) {
                return entry;
            }
        }
        return entries.get(entries.size() - 1);
    }
}
