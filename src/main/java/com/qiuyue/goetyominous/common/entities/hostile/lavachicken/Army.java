package com.qiuyue.goetyominous.common.entities.hostile.lavachicken;

import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.api.magic.ISpell;
import com.Polarice3.Goety.api.magic.ISummonSpell;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.entities.ModEntityType;
import com.Polarice3.Goety.common.entities.ally.Doppelganger;
import com.Polarice3.Goety.common.entities.ally.GuardianServant;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.ally.Whisperer;
import com.Polarice3.Goety.common.entities.neutral.AbstractNecromancer;
import com.Polarice3.Goety.common.entities.neutral.AbstractVine;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.common.entities.neutral.SpiderEgg;
import com.Polarice3.Goety.common.entities.neutral.TotemicWall;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

final class Army {
    static final String TAG = "sevenreturns.temporary";
    static final String EFFECT = "sevenreturns.effect";
    static final String MASTER = "SevenReturnsMaster";
    private static final String STAGE = "SevenReturnsLife";
    static final int LIMIT = 32;
    static final int FINAL_LIMIT = 6;
    static final int SUPPORT_GAP = 200;
    private long nextSupport;
    private final Set<UUID> unloaded = new HashSet<UUID>();
    private int summoning;
    private static final String FOCUS = "SevenReturnsFocus";
    private final LavaChickenEntity boss;
    final Set<LivingEntity> members = new LinkedHashSet<LivingEntity>();
    static final String GUARD = "SevenReturnsGuard";
    static final String WAVE = "SevenReturnsWave";
    private final Set<LivingEntity> guards = new LinkedHashSet<LivingEntity>();
    private final Set<UUID> unloadedGuards = new HashSet<UUID>();
    private final Set<UUID> listed = new LinkedHashSet<UUID>();
    private final Map<UUID, Integer> unloadedFocus = new HashMap<UUID, Integer>();
    private final Set<UUID> unloadedWave = new HashSet<UUID>();
    private final Map<Integer, Integer> issued = new HashMap<Integer, Integer>();
    boolean guardsSummoned;

    int limit() {
        return this.boss.life() == 7 ? 6 : 32;
    }

    boolean supportReady() {
        return this.boss.life() != 7 || this.boss.level().getGameTime() >= this.nextSupport;
    }

    private boolean canSummon() {
        return this.supportReady() && !this.full();
    }

    Army(LavaChickenEntity boss) {
        this.boss = boss;
    }

    void save(CompoundTag tag) {
        if (this.boss.life() == 7) {
            tag.putLong("NextSupport", this.nextSupport);
        }
        HashSet<UUID> roster = new HashSet<UUID>(this.unloaded);
        for (LivingEntity servant : this.members) {
            if (!servant.isAlive() && !Army.temporarilyUnloaded(servant)) continue;
            roster.add(servant.getUUID());
        }
        ListTag ids = new ListTag();
        for (UUID id : roster) {
            ids.add(NbtUtils.createUUID((UUID)id));
        }
        tag.put("Servants", (Tag)ids);
        HashSet<UUID> guardRoster = new HashSet<UUID>(this.unloadedGuards);
        for (LivingEntity guard : this.guards) {
            if (!guard.isAlive() && !Army.temporarilyUnloaded(guard)) continue;
            guardRoster.add(guard.getUUID());
        }
        ListTag guardIds = new ListTag();
        for (UUID id : guardRoster) {
            guardIds.add(NbtUtils.createUUID((UUID)id));
        }
        tag.put("Guards", (Tag)guardIds);
        ListTag listedIds = new ListTag();
        for (UUID id : this.listed) {
            listedIds.add(NbtUtils.createUUID((UUID)id));
        }
        tag.put("ListedGuards", (Tag)listedIds);
        tag.putBoolean("GuardsSummoned", this.guardsSummoned);
        ListTag marks = new ListTag();
        for (UUID id : this.unloadedWave) {
            CompoundTag mark = new CompoundTag();
            mark.putUUID("Id", id);
            mark.putInt("Focus", this.unloadedFocus.getOrDefault(id, 0));
            marks.add(mark);
        }
        tag.put("UnloadedWaves", (Tag)marks);
        ListTag counters = new ListTag();
        for (Map.Entry<Integer, Integer> entry : this.issued.entrySet()) {
            CompoundTag counter = new CompoundTag();
            counter.putInt("Focus", entry.getKey());
            counter.putInt("Count", entry.getValue());
            counters.add(counter);
        }
        tag.put("WaveIssued", (Tag)counters);
    }

    void load(CompoundTag tag) {
        this.unloaded.clear();
        this.unloadedGuards.clear();
        this.listed.clear();
        this.unloadedFocus.clear();
        this.unloadedWave.clear();
        this.issued.clear();
        this.guardsSummoned = tag.getBoolean("GuardsSummoned");
        this.nextSupport = tag.getLong("NextSupport");
        for (Tag entry : tag.getList("Servants", 11)) {
            if (((IntArrayTag)entry).size() != 4) continue;
            this.unloaded.add(NbtUtils.loadUUID((Tag)entry));
        }
        for (Tag entry : tag.getList("Guards", 11)) {
            if (((IntArrayTag)entry).size() != 4) continue;
            this.unloadedGuards.add(NbtUtils.loadUUID((Tag)entry));
        }
        for (Tag entry : tag.getList("ListedGuards", 11)) {
            if (((IntArrayTag)entry).size() != 4) continue;
            this.listed.add(NbtUtils.loadUUID((Tag)entry));
        }
        for (Tag mark : tag.getList("UnloadedWaves", 10)) {
            CompoundTag data = (CompoundTag)mark;
            if (!data.hasUUID("Id")) continue;
            UUID id = data.getUUID("Id");
            this.unloadedWave.add(id);
            this.unloadedFocus.put(id, data.getInt("Focus"));
        }
        for (Tag counter : tag.getList("WaveIssued", 10)) {
            CompoundTag data = (CompoundTag)counter;
            this.issued.put(data.getInt("Focus"), data.getInt("Count"));
        }
        for (LivingEntity member : this.members) {
            this.unloaded.remove(member.getUUID());
        }
        for (LivingEntity guard : this.guards) {
            this.unloadedGuards.remove(guard.getUUID());
        }
    }

    private static boolean temporarilyUnloaded(LivingEntity e) {
        return e.getRemovalReason() == Entity.RemovalReason.UNLOADED_TO_CHUNK && !e.isDeadOrDying();
    }

    boolean full() {
        if (this.size() < this.limit()) {
            return false;
        }
        this.tick();
        return this.size() >= this.limit();
    }

    int size() {
        return this.members.size() + this.unloaded.size();
    }

    boolean currentStage(LivingEntity entity) {
        CompoundTag tag = entity.getPersistentData();
        return !tag.contains(STAGE) || tag.getInt(STAGE) == this.boss.life();
    }

    void restored(LivingEntity entity) {
        UUID id = entity.getUUID();
        this.unloaded.remove(id);
        this.unloadedGuards.remove(id);
        this.unloadedFocus.remove(id);
        this.unloadedWave.remove(id);
        if (!entity.isAlive()) {
            return;
        }
        if (Army.isGuard(entity)) {
            this.guards.removeIf(g -> g != entity && g.getUUID().equals(id));
            this.guards.add(entity);
            if (entity instanceof Owned && ((Owned)entity).isHostile()) {
                ((Owned)entity).setHostile(false);
            }
        } else {
            this.members.removeIf(m -> m != entity && m.getUUID().equals(id));
            this.members.add(entity);
        }
        if (entity instanceof Mob) {
            Mob restored = (Mob)entity;
            restored.targetSelector.disableControlFlag(Goal.Flag.TARGET);
        }
    }

    static boolean noLoot(LivingEntity e) {
        return e instanceof LavaChickenEntity || e.getTags().contains(EFFECT) || e.getTags().contains(TAG);
    }

    static boolean belongs(Entity e, LavaChickenEntity boss) {
        return e.getTags().contains(TAG) && e.getPersistentData().hasUUID(MASTER) && e.getPersistentData().getUUID(MASTER).equals(boss.getUUID());
    }

    static boolean isEcho(Entity entity) {
        return entity instanceof Doppelganger && entity.getTags().contains(EFFECT);
    }

    static boolean effectOf(Entity entity, LavaChickenEntity boss) {
        return entity.getTags().contains(EFFECT) && entity.getPersistentData().hasUUID(MASTER) && entity.getPersistentData().getUUID(MASTER).equals(boss.getUUID());
    }

    static void markEffect(Entity effect, LavaChickenEntity master) {
        effect.addTag(EFFECT);
        effect.getPersistentData().putUUID(MASTER, master.getUUID());
    }

    static boolean screened(GuardianServant guardian, LivingEntity victim) {
        return victim != null && Terrain.screened(guardian.level(), guardian.getEyePosition(), victim.position().add(0.0, (double)victim.getBbHeight() * 0.5, 0.0));
    }

    static void observe(LivingEntity entity) {
        Owned owned;
        if (entity.level().isClientSide || !entity.getTags().contains(TAG) || !(entity instanceof GuardianServant) && entity.tickCount % 5 != 0) {
            return;
        }
        CompoundTag tag = entity.getPersistentData();
        if (!tag.hasUUID(MASTER)) {
            return;
        }
        ServerLevel world = (ServerLevel)entity.level();
        Entity master = world.getEntity(tag.getUUID(MASTER));
        if (!(master instanceof LavaChickenEntity)) {
            if (StageLedger.ended(world, tag.getUUID(MASTER), tag.getInt(STAGE))) {
                entity.discard();
            }
            return;
        }
        LavaChickenEntity boss = (LavaChickenEntity)master;
        if (!boss.isAlive() || !boss.fight.army.currentStage(entity)) {
            entity.discard();
            return;
        }
        if (!entity.isAlive()) {
            return;
        }
        if (Army.isGuard(entity) && entity instanceof Owned && ((Owned)entity).isHostile()) {
            ((Owned)entity).setHostile(false);
        }
        if (!tag.contains(STAGE)) {
            tag.putInt(STAGE, boss.life());
        }
        Army army = boss.fight.army;
        if (!army.members.contains(entity) && !army.guards.contains(entity)) {
            army.restored(entity);
        }
        if (entity instanceof Owned && !(entity instanceof SpiderEgg) && (owned = (Owned)entity).hasLifespan()) {
            owned.setHasLifespan(false);
        }
        if (entity instanceof Whisperer) {
            Whisperer whisperer = (Whisperer)entity;
            if (!(army.size() < army.limit() && army.supportReady() || whisperer.isSummoning())) {
                whisperer.summonCool = Math.max(whisperer.summonCool, 6);
            }
        }
        if (!(entity instanceof Mob)) {
            return;
        }
        Mob mob = (Mob)entity;
        LivingEntity target = boss.getTarget();
        if (mob instanceof GuardianServant) {
            GuardianServant guardian = (GuardianServant)mob;
            if (target == null || Army.screened(guardian, target)) {
                if (guardian.getTarget() != null || guardian.hasActiveAttackTarget()) {
                    guardian.goalSelector.getRunningGoals().filter(goal -> goal.getFlags().contains(Goal.Flag.LOOK)).toList().forEach(WrappedGoal::stop);
                    guardian.setTarget(null);
                }
                return;
            }
        }
        if (mob.getTarget() != target) {
            mob.setTarget(target);
        }
    }

    void adopt(Owned servant, int id) {
        if (servant instanceof TotemicWall || servant instanceof Doppelganger || servant.getTags().contains(EFFECT)) {
            return;
        }
        if (!servant.getTags().contains(TAG)) {
            servant.addTag(TAG);
            servant.getPersistentData().putUUID(MASTER, this.boss.getUUID());
            servant.getPersistentData().putInt(STAGE, this.boss.life());
            servant.getPersistentData().putInt(FOCUS, id);
        }
        this.members.add((LivingEntity)servant);
        if (this.boss.life() == 7) {
            this.nextSupport = this.boss.level().getGameTime() + 200L;
        }
        servant.setTrueOwner((LivingEntity)this.boss);
        if (servant instanceof AbstractVine) {
            AbstractVine vine = (AbstractVine)servant;
            vine.setPerpetual(true);
        }
        servant.setHasLifespan(false);
        servant.setPersistenceRequired();
        servant.setCanPickUpLoot(false);
        servant.targetSelector.disableControlFlag(Goal.Flag.TARGET);
        servant.setTarget(this.boss.getTarget());
    }

    boolean acceptSummon(Owned servant, Entity parent) {
        LivingEntity ally;
        if (this.members.contains(servant) || this.guards.contains(servant) || servant.getTags().contains(EFFECT)) {
            return true;
        }
        if (servant instanceof TotemicWall || servant instanceof Doppelganger) {
            Army.markEffect((Entity)servant, this.boss);
            this.boss.fight.remnants.add((Entity)servant);
            return true;
        }
        if (this.boss.inTail() && this.boss.life() <= 6 && (parent == this.boss || Army.isGuard(parent))) {
            this.bindGuard(servant, false);
            return true;
        }
        int id = this.summoning;
        if (id == 0 && servant instanceof AbstractVine) {
            id = 28;
        }
        if (id == 0 && parent instanceof LivingEntity && Army.belongs((Entity)(ally = (LivingEntity)parent), this.boss)) {
            id = this.focus(ally);
        }
        if (id == 0) {
            id = Catalog.BY_TYPE.getOrDefault(servant.getType(), 0);
        }
        if (id == 0 && servant instanceof Summoned) {
            id = -1;
        }
        if (id != 0) {
            if (!this.canSummon()) {
                return false;
            }
            this.adopt(servant, id);
        } else {
            Army.markEffect((Entity)servant, this.boss);
            this.boss.fight.remnants.add((Entity)servant);
        }
        return true;
    }

    static List<EntityType<?>> forms(int id) {
        return Catalog.FORMS.getOrDefault(id, List.of());
    }

    private static List<EntityType<?>> resolveForms(int id) {
        return switch (id) {
            case 24 -> List.of((EntityType)ModEntityType.BLACK_WOLF.get(), (EntityType)ModEntityType.SKELETON_WOLF.get(), (EntityType)ModEntityType.STORMHOUND.get(), (EntityType)ModEntityType.TWILIGHT_GOAT.get(), (EntityType)ModEntityType.SNAPPER.get(), (EntityType)ModEntityType.WINTER_WOLF.get(), (EntityType)ModEntityType.HELLHOUND.get());
            case 25 -> List.of((EntityType)ModEntityType.BEAR_SERVANT.get(), (EntityType)ModEntityType.HOGLIN_SERVANT.get(), (EntityType)ModEntityType.GNASHER.get(), (EntityType)ModEntityType.POLAR_BEAR_SERVANT.get());
            case 26 -> List.of((EntityType)ModEntityType.SLIME_SERVANT.get(), (EntityType)ModEntityType.TROPICAL_SLIME_SERVANT.get(), (EntityType)ModEntityType.CRYPT_SLIME_SERVANT.get(), (EntityType)ModEntityType.MAGMA_CUBE_SERVANT.get());
            case 30 -> List.of((EntityType)ModEntityType.WHISPERER.get(), (EntityType)ModEntityType.WAVEWHISPERER.get());
            case 83 -> List.of((EntityType)ModEntityType.ZPIGLIN_SERVANT.get(), (EntityType)ModEntityType.FROZEN_ZOMBIE_SERVANT.get(), (EntityType)ModEntityType.DROWNED_SERVANT.get(), (EntityType)ModEntityType.FRAYED_SERVANT.get(), (EntityType)ModEntityType.JUNGLE_ZOMBIE_SERVANT.get(), (EntityType)ModEntityType.ZOMBIE_VINDICATOR_SERVANT.get());
            case 84 -> List.of((EntityType)ModEntityType.WITHER_SKELETON_SERVANT.get(), (EntityType)ModEntityType.STRAY_SERVANT.get(), (EntityType)ModEntityType.SUNKEN_SKELETON_SERVANT.get(), (EntityType)ModEntityType.RATTLED_SERVANT.get(), (EntityType)ModEntityType.MOSSY_SKELETON_SERVANT.get(), (EntityType)ModEntityType.SKELETON_PILLAGER_SERVANT.get());
            case 87 -> List.of((EntityType)ModEntityType.WRAITH_SERVANT.get(), (EntityType)ModEntityType.BORDER_WRAITH_SERVANT.get(), (EntityType)ModEntityType.MUCK_WRAITH_SERVANT.get());
            case 90 -> List.of((EntityType)ModEntityType.BLACKGUARD_SERVANT.get(), (EntityType)ModEntityType.BLACKGUARD_VARIANT_SERVANT.get());
            default -> List.of();
        };
    }

    LivingEntity form(int id, Vec3 at, int index) {
        if (this.skipWave(id)) {
            return null;
        }
        return this.formEntity(id, at, index);
    }

    private LivingEntity formEntity(int id, Vec3 at, int index) {
        List<EntityType<?>> forms = Army.forms(id);
        return forms.isEmpty() ? this.rawSpawn(id, at) : this.spawn(id, at, forms.get(Math.floorMod(index, forms.size())));
    }

    LivingEntity squad(int id, Vec3 at) {
        if (!this.canSummon()) {
            return null;
        }
        if (this.boss.life() == 7) {
            return this.form(id, at, this.boss.getRandom().nextInt(64));
        }
        List<EntityType<?>> forms = Army.forms(id);
        if (forms.isEmpty()) {
            return this.spawn(id, at);
        }
        LivingEntity first = null;
        for (int i = 0; i < forms.size() * 2 && this.canSummon(); ++i) {
            double angle = Math.PI * (double)i / (double)forms.size();
            Vec3 where = this.boss.fight.floor(at.add(Fight.polar(Math.max(2.0, (double)forms.size() * 0.62), angle)));
            LivingEntity e = this.spawn(id, where, forms.get(i % forms.size()));
            if (first != null) continue;
            first = e;
        }
        return first;
    }

    void vines(Vec3 center, double radius, int count) {
        for (int i = 0; i < count && this.canSummon(); ++i) {
            if (this.skipWave(28)) continue;
            Vec3 p;
            double initial = Math.PI * 2 * (double)i / (double)count + 0.24;
            for (int attempt = 0; attempt < 6 && this.rawSpawn(28, Vec3.atBottomCenterOf((Vec3i)BlockPos.containing((Position)(p = this.boss.fight.floor(center.add(Fight.polar(radius + (double)(attempt / 2), initial + (double)attempt * 0.14))))))) == null; ++attempt) {
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    boolean cast(int id) {
        if (!this.canSummon()) {
            return false;
        }
        if (this.boss.life() == 7) {
            Vec3 at = this.boss.fight.target.position().add(Fight.polar(5.0, this.boss.getRandom().nextDouble() * (Math.PI * 2)));
            if (id == 28) {
                at = Vec3.atBottomCenterOf((Vec3i)BlockPos.containing((Position)at));
            }
            return this.squad(id, this.boss.fight.floor(at).add(0.0, id == 88 || id == 99 || id == 105 ? 2.0 : 0.0, 0.0)) != null;
        }
        if (id == 28) {
            int before = this.members.size();
            this.vines(this.boss.fight.target.position(), 3.0, 8);
            return this.members.size() > before;
        }
        if (!Army.forms(id).isEmpty()) {
            int before = this.members.size();
            Vec3 target = this.boss.fight.target.position();
            this.ring(id, target, 2 * Army.forms(id).size(), id == 84 ? 9.0 : 6.0, id == 87 ? 1.0 : 0.0, (double)this.boss.getYRot() * 0.017);
            return this.members.size() > before;
        }
        if (id == 20) {
            int before = this.members.size();
            this.ring(20, this.boss.fight.target.position(), 1, 1.0, 0.85, 0.0);
            return this.members.size() > before;
        }
        int before = this.members.size();
        this.summoning = id;
        try {
            Focus.original(this.boss, id);
        }
        finally {
            this.summoning = 0;
        }
        return this.members.size() > before;
    }

    static EntityType<?> type(int focus) {
        return switch (focus) {
            case 20 -> (EntityType)ModEntityType.INSECT_SWARM.get();
            case 24 -> (EntityType)ModEntityType.BLACK_WOLF.get();
            case 25 -> (EntityType)ModEntityType.BEAR_SERVANT.get();
            case 26 -> (EntityType)ModEntityType.SLIME_SERVANT.get();
            case 27 -> (EntityType)ModEntityType.CARRION_FLY.get();
            case 28 -> (EntityType)ModEntityType.QUICK_GROWING_VINE.get();
            case 30 -> (EntityType)ModEntityType.WHISPERER.get();
            case 31 -> (EntityType)ModEntityType.LEAPLEAF.get();
            case 46 -> (EntityType)ModEntityType.STONE_MINISTROSITY.get();
            case 58 -> (EntityType)ModEntityType.GUARDIAN_SERVANT.get();
            case 70 -> (EntityType)ModEntityType.ICE_GOLEM.get();
            case 76 -> (EntityType)ModEntityType.MAGMA_CUBE_SERVANT.get();
            case 80 -> (EntityType)ModEntityType.MINI_GHAST.get();
            case 81 -> (EntityType)ModEntityType.BLAZE_SERVANT.get();
            case 82 -> (EntityType)ModEntityType.BURNING_HOGLIN.get();
            case 83 -> (EntityType)ModEntityType.ZOMBIE_SERVANT.get();
            case 84 -> (EntityType)ModEntityType.SKELETON_SERVANT.get();
            case 86 -> (EntityType)ModEntityType.REAPER_SERVANT.get();
            case 87 -> (EntityType)ModEntityType.WRAITH_SERVANT.get();
            case 88 -> (EntityType)ModEntityType.PHANTOM_SERVANT.get();
            case 89 -> (EntityType)ModEntityType.VANGUARD_SERVANT.get();
            case 90 -> (EntityType)ModEntityType.BLACKGUARD_SERVANT.get();
            case 93 -> (EntityType)ModEntityType.HAUNTED_SKULL.get();
            case 99 -> (EntityType)ModEntityType.SPRITE.get();
            case 105 -> (EntityType)ModEntityType.VEX_SERVANT.get();
            case 122 -> (EntityType)ModEntityType.WATCHLING_SERVANT.get();
            case 123 -> (EntityType)ModEntityType.BLASTLING_SERVANT.get();
            case 124 -> (EntityType)ModEntityType.SNARELING_SERVANT.get();
            default -> null;
        };
    }

    LivingEntity spawn(int focus, Vec3 pos) {
        if (this.skipWave(focus)) {
            return null;
        }
        return this.rawSpawn(focus, pos);
    }

    private LivingEntity rawSpawn(int focus, Vec3 pos) {
        EntityType type = Army.type(focus);
        if (Regalia.active((LivingEntity)this.boss)) {
            if (focus == 80) {
                type = (EntityType)ModEntityType.MALGHAST.get();
            }
            if (focus == 81) {
                type = (EntityType)ModEntityType.INFERNO.get();
            }
        }
        return this.spawn(focus, pos, type);
    }

    private LivingEntity spawn(int focus, Vec3 pos, EntityType<?> type) {
        AbstractVine vine;
        ServerLevel level = this.boss.server();
        if (!this.canSummon() || type == null || !level.hasChunkAt(BlockPos.containing((Position)pos))) {
            return null;
        }
        Entity raw = type.create((Level)level);
        if (!(raw instanceof Owned)) {
            return null;
        }
        Owned e = (Owned)raw;
        e.moveTo(pos.x, pos.y, pos.z, this.boss.getYRot(), 0.0f);
        for (int i = 0; i < 12 && !level.noCollision((Entity)e); ++i) {
            e.setPos(this.boss.fight.floor(pos.add(Fight.polar(1.0 + (double)i * 0.55, (double)i * 2.4))));
        }
        if (!level.noCollision((Entity)e)) {
            return null;
        }
        if (e instanceof AbstractVine && !(vine = (AbstractVine)e).canSpawn((Level)level)) {
            return null;
        }
        e.setTrueOwner((LivingEntity)this.boss);
        e.finalizeSpawn((ServerLevelAccessor)level, level.getCurrentDifficultyAt(e.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
        if (e.isRemoved() || !this.canSummon()) {
            return null;
        }
        if (e instanceof AbstractVine) {
            AbstractVine vine2 = (AbstractVine)e;
            vine2.setPerpetual(true);
            vine2.setWarmup(1);
            vine2.setProximity(false);
        }
        this.adopt(e, focus);
        if (this.boss.inTail() && this.boss.life() <= 6) {
            e.getPersistentData().putBoolean(WAVE, true);
        }
        if (!level.addFreshEntity((Entity)e)) {
            this.members.remove(e);
            return null;
        }
        ISpell iSpell = Focus.get(focus);
        if (iSpell instanceof ISummonSpell) {
            ISummonSpell spell = (ISummonSpell)iSpell;
            spell.uponSummon(level, (LivingEntity)this.boss, Focus.staff(focus), (LivingEntity)e);
        }
        return e;
    }

    void ring(int id, Vec3 center, int count, double radius, double height, double phase) {
        count = Math.max(count, Army.forms(id).size() * 2);
        for (int i = 0; i < count && this.canSummon(); ++i) {
            if (this.skipWave(id)) continue;
            Vec3 p = center.add(Fight.polar(radius, phase + (double)(i * 2) * Math.PI / (double)count));
            this.formEntity(id, this.boss.fight.floor(p).add(0.0, height, 0.0), i);
        }
    }

    void tick() {
        this.members.removeIf(e -> {
            if (e.isAlive()) {
                return false;
            }
            if (Army.temporarilyUnloaded(e)) {
                this.unloaded.add(e.getUUID());
                this.unloadedFocus.put(e.getUUID(), this.focus(e));
                if (e.getPersistentData().getBoolean(WAVE)) {
                    this.unloadedWave.add(e.getUUID());
                }
            }
            return true;
        });
        this.guards.removeIf(e -> {
            if (e.isAlive()) {
                return false;
            }
            if (Army.temporarilyUnloaded(e)) {
                this.unloadedGuards.add(e.getUUID());
            }
            return true;
        });
    }

    LivingEntity find(int id) {
        return this.members.stream().filter(e -> e.isAlive() && this.focus((LivingEntity)e) == id).findFirst().orElse(null);
    }

    int focus(LivingEntity e) {
        return e.getPersistentData().getInt(FOCUS);
    }

    boolean charge(int count) {
        int used = 0;
        for (LivingEntity e : this.members) {
            if (!e.isAlive() || e.hasEffect((MobEffect)GoetyEffects.CHARGED.get())) continue;
            e.addEffect(new MobEffectInstance((MobEffect)GoetyEffects.CHARGED.get(), 600, 0, false, true));
            if (++used < count) continue;
            break;
        }
        return used > 0;
    }

    boolean rally(boolean group) {
        LivingEntity far = this.members.stream().filter(Entity::isAlive).filter(e -> !group || this.focus((LivingEntity)e) == 122 || this.focus((LivingEntity)e) == 105).max(Comparator.comparingDouble(e -> this.boss.distanceToSqr((Entity)e))).orElse(null);
        if (far == null && group) {
            far = this.members.stream().filter(Entity::isAlive).max(Comparator.comparingDouble(e -> this.boss.distanceToSqr((Entity)e))).orElse(null);
        }
        if (far == null) {
            return false;
        }
        int index = 0;
        for (LivingEntity e2 : this.members) {
            if (!e2.isAlive() || (!group ? e2 != far : this.focus(e2) != this.focus(far))) continue;
            Vec3 to = this.boss.fight.floor(this.boss.position().add(Fight.polar(3.0, (double)index++ * 1.58)));
            if (this.boss.fight.safe((Entity)e2, to)) {
                e2.teleportTo(to.x, to.y, to.z);
            }
            if (!(e2 instanceof Mob)) continue;
            Mob mob = (Mob)e2;
            mob.setTarget(this.boss.getTarget());
        }
        return true;
    }

    boolean order(LivingEntity target) {
        if (target == null) {
            return false;
        }
        boolean changed = false;
        for (Mob mob : this.boss.server().getEntitiesOfClass(Mob.class, this.boss.getBoundingBox().inflate(18.0))) {
            OwnableEntity owned;
            IOwned servant;
            if (mob == this.boss || mob == target || mob instanceof LavaChickenEntity || Army.isEcho((Entity)mob) || mob.getTarget() == target || !mob.isAlive() || this.boss.own((Entity)mob) || mob instanceof IOwned && (servant = (IOwned)mob).getOwnerId() != null || mob instanceof OwnableEntity && (owned = (OwnableEntity)mob).getOwnerUUID() != null || MobUtil.getOwner((Entity)mob) != null || mob.isAlliedTo((Entity)target) || !mob.canAttack(target)) continue;
            mob.setTarget(target);
            changed = true;
        }
        if (this.boss.inTail() && this.boss.life() == 7 && !changed) {
            for (LivingEntity e : this.members) {
                if (!(e instanceof Mob)) continue;
                Mob m = (Mob)e;
                m.setTarget(target);
                changed = true;
            }
        }
        return changed;
    }

    void clear() {
        if (!this.members.isEmpty() || !this.guards.isEmpty() || this.boss.isAddedToWorld()) {
            StageLedger.end(this.boss);
        }
        List<LivingEntity> members = new ArrayList<>(this.members);
        List<LivingEntity> guards = new ArrayList<>(this.guards);
        this.members.clear();
        this.guards.clear();
        this.unloaded.clear();
        this.unloadedGuards.clear();
        this.listed.clear();
        this.unloadedFocus.clear();
        this.unloadedWave.clear();
        this.issued.clear();
        this.guardsSummoned = false;
        this.nextSupport = 0L;
        for (LivingEntity e : members) {
            if (!e.isRemoved()) {
                e.discard();
            }
        }
        for (LivingEntity e : guards) {
            if (!e.isRemoved()) {
                e.discard();
            }
        }
    }

    static boolean isGuard(Entity e) {
        return e.getPersistentData().getBoolean(GUARD);
    }

    static void markGuard(Entity e) {
        e.getPersistentData().putBoolean(GUARD, true);
    }

    void beginTail() {
        this.guardsSummoned = false;
        this.issued.clear();
    }

    void resetWave() {
        this.issued.clear();
    }

    private int waveAlive(int focus) {
        int n = 0;
        for (LivingEntity e : this.members) {
            if (e.isAlive() && e.getPersistentData().getBoolean(WAVE) && this.focus(e) == focus) {
                ++n;
            }
        }
        for (UUID id : this.unloadedWave) {
            Integer f = this.unloadedFocus.get(id);
            if (f != null && f == focus) {
                ++n;
            }
        }
        return n;
    }

    private boolean skipWave(int focus) {
        if (!this.boss.inTail() || this.boss.life() > 6) {
            return false;
        }
        int n = this.issued.merge(focus, 1, Integer::sum);
        return n <= this.waveAlive(focus);
    }

    boolean tailGuardsAlive() {
        this.listed.removeIf(id -> {
            if (this.unloadedGuards.contains(id)) return false;
            for (LivingEntity guard : this.guards) {
                if (guard.isAlive() && guard.getUUID().equals(id)) return false;
            }
            return true;
        });
        return !this.listed.isEmpty();
    }

    private static float face(Vec3 from, Vec3 to) {
        return (float)(Mth.atan2(to.z - from.z, to.x - from.x) * 180.0 / Math.PI) - 90.0F;
    }

    private void bindGuard(Owned servant, boolean lead) {
        if (!servant.getTags().contains(TAG)) {
            servant.addTag(TAG);
            servant.getPersistentData().putUUID(MASTER, this.boss.getUUID());
            servant.getPersistentData().putInt(STAGE, this.boss.life());
        }
        servant.getPersistentData().putBoolean(GUARD, true);
        if (lead) {
            this.listed.add(servant.getUUID());
        }
        this.guards.removeIf(g -> g.getUUID().equals(servant.getUUID()));
        this.guards.add((LivingEntity)servant);
        if (servant instanceof SpiderEgg) {
            if (servant.isHostile()) {
                servant.setHostile(false);
            }
            servant.setPersistenceRequired();
            servant.setCanPickUpLoot(false);
            return;
        }
        servant.setTrueOwner((LivingEntity)this.boss);
        if (servant.isHostile()) {
            servant.setHostile(false);
        }
        servant.setHasLifespan(false);
        servant.setPersistenceRequired();
        servant.setCanPickUpLoot(false);
        servant.targetSelector.disableControlFlag(Goal.Flag.TARGET);
        servant.setTarget(this.boss.getTarget());
    }

    private LivingEntity guard(EntityType<?> type, Vec3 at, boolean necromancer, float yaw) {
        ServerLevel level = this.boss.server();
        Vec3 pos = this.boss.fight.floor(at);
        if (type == null || !level.hasChunkAt(BlockPos.containing(pos))) {
            return null;
        }
        Entity raw = type.create(level);
        if (!(raw instanceof Owned)) {
            return null;
        }
        Owned owned = (Owned)raw;
        owned.moveTo(pos.x, pos.y, pos.z, yaw, 0.0F);
        for (int i = 0; i < 12 && !level.noCollision((Entity)owned); ++i) {
            owned.setPos(this.boss.fight.floor(pos.add(Fight.polar(1.0 + (double)i * 0.55, (double)i * 2.4))));
        }
        if (!level.noCollision((Entity)owned)) {
            return null;
        }
        owned.setTrueOwner((LivingEntity)this.boss);
        owned.finalizeSpawn((ServerLevelAccessor)level, level.getCurrentDifficultyAt(owned.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
        if (owned.isRemoved()) {
            return null;
        }
        if (necromancer && owned instanceof AbstractNecromancer) {
            AbstractNecromancer necro = (AbstractNecromancer)owned;
            necro.setNecroLevel(AbstractNecromancer.MAX_LEVEL);
            necro.setHealth(necro.getMaxHealth());
        }
        this.bindGuard(owned, true);
        if (!level.addFreshEntity((Entity)owned)) {
            this.guards.remove(owned);
            this.listed.remove(owned.getUUID());
            return null;
        }
        return owned;
    }

    private void around(Vec3 center, double radius, double phase, EntityType<?>[] types, boolean[] necromancer) {
        for (int i = 0; i < types.length; ++i) {
            Vec3 at = center.add(Fight.polar(radius, phase + (double)i * (Math.PI * 2) / (double)types.length));
            this.guard(types[i], at, necromancer != null && necromancer[i], Army.face(at, center));
        }
    }

    void guardWave(int life) {
        if (this.guardsSummoned) {
            return;
        }
        this.guardsSummoned = true;
        switch (life) {
            case 1: {
                Fight f = this.boss.fight;
                Vec3 dir = Fight.horizontal(f.center.subtract(f.start));
                Vec3 side = dir.yRot(1.5707964F);
                for (int k = 0; k < 8; ++k) {
                    Vec3 p = f.center.subtract(dir.scale(6.0)).add(side.scale(((double)k - 3.5) * 1.2));
                    this.guard(ModEntityType.ROYAL_GUARD_SERVANT.get(), p, false, Army.face(p, f.center));
                }
                for (int k = 0; k < 8; ++k) {
                    Vec3 p = f.center.subtract(dir.scale(7.5)).add(side.scale(((double)k - 3.5) * 1.2));
                    this.guard(ModEntityType.IMPERIAL_GUARD_SERVANT.get(), p, false, Army.face(p, f.center));
                }
                for (int k = 0; k < 8; ++k) {
                    Vec3 p = f.center.subtract(dir.scale(9.0)).add(side.scale(((double)k - 3.5) * 1.2));
                    this.guard(k < 4 ? ModEntityType.ENCHANTER_SERVANT.get() : ModEntityType.EVOKER_SERVANT.get(), p, false, Army.face(p, f.center));
                }
                break;
            }
            case 2: {
                this.around(this.boss.fight.lock, 10.0, 0.7853981633974483, new EntityType<?>[]{
                        ModEntityType.BROOD_MOTHER_SERVANT.get(),
                        ModEntityTypes.BROOD_MOTHER_WEB_SERVANT.get(),
                        ModEntityTypes.BROOD_MOTHER_BONE_SERVANT.get(),
                        ModEntityTypes.BROOD_MOTHER_CAVE_SERVANT.get()}, null);
                break;
            }
            case 3: {
                this.around(this.boss.fight.center, 11.0, 0.7853981633974483, new EntityType<?>[]{
                        ModEntityType.DROWNED_NECROMANCER_SERVANT.get(), ModEntityType.DROWNED_NECROMANCER_SERVANT.get(),
                        ModEntityType.REDSTONE_GOLEM.get(), ModEntityType.REDSTONE_GOLEM.get()},
                        new boolean[]{true, true, false, false});
                break;
            }
            case 4: {
                this.around(this.boss.fight.center, 12.0, 0.7853981633974483, new EntityType<?>[]{
                        ModEntityTypes.HERESIARCH_SERVANT.get(), ModEntityType.WILDFIRE.get(),
                        ModEntityTypes.BROOD_MOTHER_FIRE_SERVANT.get(), ModEntityType.WITHER_NECROMANCER_SERVANT.get()},
                        new boolean[]{false, false, false, true});
                break;
            }
            case 5: {
                this.around(this.boss.fight.center, 13.0, 0.7853981633974483, new EntityType<?>[]{
                        ModEntityType.NECROMANCER_SERVANT.get(), ModEntityType.NECROMANCER_SERVANT.get(),
                        ModEntityType.NECROMANCER_SERVANT.get(), ModEntityType.GRAVE_GOLEM.get()},
                        new boolean[]{true, true, true, false});
                break;
            }
            case 6: {
                this.around(this.boss.fight.center, 17.0, 0.0, new EntityType<?>[]{
                        ModEntityType.REDSTONE_MONSTROSITY.get(), ModEntityType.GRAVE_MONSTROSITY.get()}, null);
                break;
            }
        }
    }

    private static final class Catalog {
        static final Map<EntityType<?>, Integer> BY_TYPE = new IdentityHashMap();
        static final Map<Integer, List<EntityType<?>>> FORMS = new HashMap();

        private Catalog() {
        }

        static {
            for (int i = 20; i <= 124; ++i) {
                List<EntityType<?>> variants;
                EntityType<?> base = Army.type(i);
                if (base != null) {
                    BY_TYPE.putIfAbsent(base, i);
                }
                if (!(variants = Army.resolveForms(i)).isEmpty()) {
                    FORMS.put(i, variants);
                }
                for (EntityType<?> variant : variants) {
                    BY_TYPE.putIfAbsent(variant, i);
                }
            }
        }
    }
}

