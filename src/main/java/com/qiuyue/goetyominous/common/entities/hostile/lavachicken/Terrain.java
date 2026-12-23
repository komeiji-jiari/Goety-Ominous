package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.neutral.AbstractMonolith;
import com.Polarice3.Goety.common.entities.neutral.GlacialWall;
import com.Polarice3.Goety.common.entities.neutral.TotemicWall;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class Terrain {
    private final Fight f;
    private final LavaChickenEntity b;
    final List<AbstractMonolith> walls = new ArrayList<AbstractMonolith>();
    private final List<Patch> sand = new ArrayList<Patch>();
    Vec3 origin = Vec3.ZERO;
    boolean rotated;

    Terrain(Fight f) {
        this.f = f;
        this.b = f.b;
    }

    void tick() {
        this.walls.removeIf(Entity::isRemoved);
        this.sand.removeIf(s -> s.until <= this.f.clock);
        if (this.f.clock % 15 == 0) {
            for (Patch patch : this.sand) {
                this.dust(patch.pos);
            }
        }
    }

    void clear() {
        this.removeWalls();
        this.sand.clear();
    }

    void removeWalls() {
        for (AbstractMonolith cover : this.walls) {
            if (cover.isRemoved()) continue;
            cover.discard();
        }
        this.walls.clear();
    }

    void raise(Vec3 around) {
        this.removeWalls();
        this.origin = Vec3.atBottomCenterOf((Vec3i)BlockPos.containing((Position)around));
        this.rotated = false;
        this.build();
    }

    private void build() {
        for (int i = 0; i < 4; ++i) {
            int dx = i == 0 ? 1 : (i == 2 ? -1 : 0);
            int dz = i == 1 ? 1 : (i == 3 ? -1 : 0);
            for (int j = -3; j <= 3; ++j) {
                AbstractMonolith wall;
                int along = this.rotated ? 6 + j : 6;
                int side = this.rotated ? 0 : j;
                Vec3 p = this.f.floor(this.origin.add((double)(dx * along - dz * side), 0.0, (double)(dz * along + dx * side)));
                if (!this.f.level().hasChunkAt(BlockPos.containing((Position)p))) continue;
                AbstractMonolith abstractMonolith = wall = Math.abs(j) == 3 ? (AbstractMonolith)((EntityType)ModEntityType.GLACIAL_WALL.get()).create((Level)this.f.level()) : (AbstractMonolith)((EntityType)ModEntityType.TOTEMIC_WALL.get()).create((Level)this.f.level());
                if (wall == null) continue;
                wall.moveTo(p.x, p.y, p.z, (float)i * 90.0f, 0.0f);
                wall.setTrueOwner((LivingEntity)this.b);
                wall.setNoGravity(true);
                wall.setLifeSpan(this.b.inTail() ? 26 : 14);
                if (!wall.canSpawn((Level)this.f.level()) || !this.f.level().getEntitiesOfClass(LivingEntity.class, wall.getInitialBB().deflate(0.04), e -> !(e instanceof TotemicWall)).isEmpty()) continue;
                Army.markEffect((Entity)wall, this.b);
                wall.finalizeSpawn((ServerLevelAccessor)this.f.level(), this.f.level().getCurrentDifficultyAt(wall.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                if (!this.f.level().addFreshEntity((Entity)wall)) continue;
                this.walls.add(wall);
            }
        }
    }

    void rotate(int lead) {
        if (this.walls.isEmpty()) {
            return;
        }
        this.f.later(lead, () -> {
            if (this.walls.isEmpty()) {
                return;
            }
            this.removeWalls();
            this.rotated = !this.rotated;
            this.build();
        });
    }

    private static Vec3 stopAtWall(Level world, Vec3 a, Vec3 end) {
        Vec3 nearest = end;
        for (AbstractMonolith wall : world.getEntitiesOfClass(AbstractMonolith.class, new AABB(a, end).inflate(0.12))) {
            if (!(wall instanceof TotemicWall) && !(wall instanceof GlacialWall) || !wall.isAlive()) continue;
            AABB bounds = wall.getBoundingBox().inflate(0.045, 0.005, 0.045);
            if (bounds.contains(a)) {
                return a;
            }
            Optional hit = bounds.clip(a, nearest);
            if (!hit.isPresent()) continue;
            nearest = (Vec3)hit.get();
        }
        return nearest;
    }

    static boolean screened(Level world, Vec3 a, Vec3 end) {
        return Terrain.stopAtWall(world, a, end).distanceToSqr(end) > 1.0E-4;
    }

    Vec3 clip(Vec3 a, Vec3 z) {
        return Terrain.stopAtWall((Level)this.f.level(), a, z);
    }

    boolean blocked(Vec3 a, Vec3 z) {
        return Terrain.screened((Level)this.f.level(), a, z);
    }

    void breach(Vec3 a, Vec3 z) {
        AbstractMonolith near = this.walls.stream().filter(w -> !w.isRemoved() && w.getBoundingBox().inflate(0.32).clip(a, z).isPresent()).min(Comparator.comparingDouble(w -> w.distanceToSqr(a))).orElse(null);
        if (near != null) {
            this.crumble(near.position());
        }
    }

    void pulverize(Vec3 p) {
        Vec3 site = this.walls.stream().filter(w -> !w.isRemoved()).min(Comparator.comparingDouble(w -> w.distanceToSqr(p))).map(Entity::position).orElse(this.f.floor(p));
        this.crumble(site);
    }

    private void crumble(Vec3 p) {
        this.walls.removeIf(w -> {
            if (w.position().distanceToSqr(p) > 5.2) {
                return false;
            }
            w.discard();
            return true;
        });
        this.sand(p);
    }

    void sand(Vec3 near) {
        Vec3 p = this.f.floor(near);
        if (this.dry(p)) {
            return;
        }
        this.sand.add(new Patch(p, this.f.clock + 185));
        this.dust(p);
    }

    private void dust(Vec3 p) {
        this.f.level().sendParticles((ParticleOptions)new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SAND.defaultBlockState()), p.x, p.y + 0.06, p.z, 8, 1.05, 0.02, 1.05, 0.04);
    }

    boolean dry(Vec3 p) {
        for (Patch s : this.sand) {
            if (!(Fight.distanceXZ(p, s.pos) <= 2.5)) continue;
            return true;
        }
        return false;
    }

    void shockFloor(int id, Vec3 p, double r) {
        NativeEffects.burst(this.f, id, p, r);
        for (LivingEntity e : this.f.people(new AABB(p, p).inflate(r, 4.0, r))) {
            boolean wet;
            if (this.dry(e.position()) || Fight.distanceXZ(p, e.position()) > r || id == 56 != (wet = e.isInWaterOrRain() || Fight.distanceXZ(p, e.position()) > 6.0) || !wet && !e.onGround()) continue;
            this.f.hit(e, id, 1.0);
        }
    }

    void tunnel(Vec3 destination) {
        Vec3 from = this.b.position();
        NativeEffects.portal(this.f, from.add(0.0, 1.0, 0.0));
        NativeEffects.portal(this.f, destination.add(0.0, 1.0, 0.0));
        this.breach(from.add(0.0, 0.5, 0.0), destination.add(0.0, 0.5, 0.0));
        this.f.later(9, () -> this.f.blink(destination));
    }

    void banish(LivingEntity who, Vec3 around) {
        for (int i = 0; i < 16; ++i) {
            Vec3 p = this.f.floor(around.add(Fight.polar(7.0, (double)i * Math.PI / 8.0 + 0.38)));
            if (!this.f.safe((Entity)who, p) || Fight.distanceXZ(p, who.position()) < 3.0 || Fight.distanceXZ(p, this.b.position()) < 4.0 || Fight.distanceXZ(p, this.f.lock) < 3.0 || Fight.distanceXZ(p, this.f.anchor) < 3.0) continue;
            NativeEffects.portal(this.f, p.add(0.0, 1.0, 0.0));
            who.teleportTo(p.x, p.y, p.z);
            who.fallDistance = 0.0f;
            return;
        }
    }

    private record Patch(Vec3 pos, int until) {
    }
}

