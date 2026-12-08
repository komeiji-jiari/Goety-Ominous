package com.qiuyue.goetyominous.common.events;

import com.Polarice3.Goety.common.entities.hostile.cultists.Maverick;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = GoetyOminous.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class DarkLlamaMaverickEvents {
    private static final String ESCORT_TAG = "dark_llama_escort";
    private static final String ESCORT_SPAWN_TIME = "dark_llama_escort_spawn_time";
    private static final long ESCORT_DESPAWN_GRACE_TICKS = 6000L;

    @SubscribeEvent
    public static void onPositionCheck(MobSpawnEvent.PositionCheck event) {
        if (!(event.getEntity() instanceof Maverick maverick)) {
            return;
        }
        if (event.getSpawnType() != MobSpawnType.NATURAL
                && event.getSpawnType() != MobSpawnType.CHUNK_GENERATION) {
            return;
        }
        if (!maverick.level().canSeeSky(maverick.blockPosition())) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onMaverickFinalizeSpawn(MobSpawnEvent.FinalizeSpawn event) {
        if (!(event.getEntity() instanceof Maverick maverick)) {
            return;
        }
        if (event.getSpawnType() != MobSpawnType.NATURAL) {
            return;
        }
        if (!(maverick.level() instanceof ServerLevel level)) {
            return;
        }
        if (!level.canSeeSky(maverick.blockPosition())) {
            return;
        }
        if (maverick.getTags().contains(ESCORT_TAG)) {
            return;
        }
        maverick.addTag(ESCORT_TAG);
        RandomSource random = maverick.getRandom();
        double leashChance = Mth.clamp(MobsConfig.MaverickDarkLlamaLeashChance.get(), 0.0D, 1.0D);
        double rideChance = Mth.clamp(MobsConfig.MaverickDarkLlamaRideChance.get(), 0.0D, 1.0D);
        double roll = random.nextDouble();
        if (roll < leashChance) {
            int count = 1 + random.nextInt(3);
            int spawned = 0;
            for (int i = 0; i < count; i++) {
                BlockPos pos = findSpawnPositionNear(level, maverick.blockPosition(), 4);
                if (pos == null) {
                    continue;
                }
                DarkLlamaServant llama = spawnLlama(level, maverick,
                        pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
                if (llama != null) {
                    llama.setLeashedTo(maverick, true);
                    spawned++;
                }
            }
            if (spawned > 0) {
                maverick.getPersistentData().putLong(ESCORT_SPAWN_TIME, level.getGameTime());
            }
        } else if (roll < leashChance + rideChance) {
            DarkLlamaServant llama = spawnLlama(level, maverick,
                    maverick.getX(), maverick.getY(), maverick.getZ());
            if (llama != null) {
                maverick.startRiding(llama, true);
                maverick.getPersistentData().putLong(ESCORT_SPAWN_TIME, level.getGameTime());
            }
        }
    }

    @SubscribeEvent
    public static void onMaverickAllowDespawn(MobSpawnEvent.AllowDespawn event) {
        if (!(event.getEntity() instanceof Maverick maverick)) {
            return;
        }
        if (!maverick.getPersistentData().contains(ESCORT_SPAWN_TIME)) {
            return;
        }
        if (!(maverick.level() instanceof ServerLevel level)) {
            return;
        }
        long spawnTime = maverick.getPersistentData().getLong(ESCORT_SPAWN_TIME);
        if (level.getGameTime() - spawnTime < ESCORT_DESPAWN_GRACE_TICKS) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onMaverickLeaveLevel(EntityLeaveLevelEvent event) {
        if (!(event.getEntity() instanceof Maverick maverick)) {
            return;
        }
        if (maverick.getRemovalReason() != Entity.RemovalReason.DISCARDED) {
            return;
        }
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        for (DarkLlamaServant llama : level.getEntitiesOfClass(DarkLlamaServant.class,
                maverick.getBoundingBox().inflate(128.0D))) {
            if (llama.getOwnerId() != null && llama.getOwnerId().equals(maverick.getUUID())) {
                llama.dropLeash(true, false);
                llama.discard();
            }
        }
    }

    @Nullable
    private static DarkLlamaServant spawnLlama(ServerLevel level, Maverick maverick,
                                               double x, double y, double z) {
        DarkLlamaServant llama = ModEntityTypes.DARK_LLAMA_SERVANT.get().create(level);
        if (llama == null) {
            return null;
        }
        llama.moveTo(x, y, z, maverick.getYRot(), 0.0F);
        llama.setTrueOwner(maverick);
        llama.setHostile(true);
        llama.finalizeSpawn(level, level.getCurrentDifficultyAt(llama.blockPosition()),
                MobSpawnType.NATURAL, null, null);
        level.addFreshEntity(llama);
        RandomSource random = level.getRandom();
        if (random.nextFloat() < 0.75F) {
            llama.equipMaverickCarpet(random);
        }
        if (random.nextFloat() < 0.5F) {
            llama.equipMaverickChest(level, random);
        }
        return llama;
    }

    @Nullable
    private static BlockPos findSpawnPositionNear(ServerLevel level, BlockPos center, int radius) {
        RandomSource random = level.getRandom();
        for (int i = 0; i < 10; i++) {
            int x = center.getX() + random.nextInt(radius * 2 + 1) - radius;
            int z = center.getZ() + random.nextInt(radius * 2 + 1) - radius;
            int y = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
            BlockPos pos = new BlockPos(x, y, z);
            if (level.isEmptyBlock(pos) && level.isEmptyBlock(pos.above())
                    && level.getBlockState(pos.below()).isSolid()) {
                return pos;
            }
        }
        return null;
    }
}
