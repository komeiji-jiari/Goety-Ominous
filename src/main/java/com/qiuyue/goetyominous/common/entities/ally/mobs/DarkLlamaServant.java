package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.entities.ai.servant.ServantFollowOwnerGoal;
import com.Polarice3.Goety.common.entities.ally.AnimalSummon;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.entities.neutral.Owned;
import com.Polarice3.Goety.api.items.magic.IWand;
import com.Polarice3.Goety.init.ModMobType;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ModLootTables;
import com.qiuyue.goetyominous.common.entities.ai.DarkLlamaMoveControl;
import com.qiuyue.goetyominous.common.entities.ai.DarkLlamaOwnerTargetGoal;
import com.qiuyue.goetyominous.common.entities.ai.LlamaServantFollowCaravanGoal;
import com.qiuyue.goetyominous.common.entities.ai.LlamaSpitAttackGoal;
import com.qiuyue.goetyominous.common.entities.projectile.DarkLlamaSpit;
import com.qiuyue.goetyominous.common.inventory.container.DarkLlamaMenu;
import com.qiuyue.goetyominous.config.AttributesConfig;
import com.qiuyue.goetyominous.config.MobsConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerListener;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WoolCarpetBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.network.NetworkHooks;

import javax.annotation.Nullable;
import java.util.List;

public class DarkLlamaServant extends AnimalSummon
        implements ContainerListener, RangedAttackMob, HasCustomInventoryScreen, PlayerRideable {
    private static final EntityDataAccessor<Boolean> DATA_CHEST = SynchedEntityData.defineId(DarkLlamaServant.class,
            EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_SWAG = SynchedEntityData.defineId(DarkLlamaServant.class,
            EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_STRENGTH = SynchedEntityData.defineId(DarkLlamaServant.class,
            EntityDataSerializers.INT);

    private double darkLlamaBaseHealth = -1.0D;
    private double darkLlamaBaseDamage = -1.0D;
    protected SimpleContainer inventory;
    private LazyOptional<IItemHandler> itemHandler = LazyOptional.empty();
    @Nullable
    private DarkLlamaServant caravanHead;
    @Nullable
    private DarkLlamaServant caravanTail;

    public DarkLlamaServant(EntityType<? extends Owned> type, Level level) {
        super(type, level);
        this.moveControl = new DarkLlamaMoveControl(this);
        this.setMaxUpStep(1.0F);
        this.createInventory();
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return net.minecraft.world.entity.Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, Math.max(minHealth(), maxHealth()))
                .add(Attributes.MOVEMENT_SPEED, 0.175D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.DarkLlamaServantDamage.get());
    }

    private static int minHealth() {
        return (int) Math.round(AttributesConfig.DarkLlamaServantMinHealth.get());
    }

    private static int maxHealth() {
        return (int) Math.round(AttributesConfig.DarkLlamaServantMaxHealth.get());
    }

    @Override
    public int getSummonLimit(LivingEntity owner) {
        return MobsConfig.DarkLlamaServantLimit.get();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_CHEST, false);
        this.entityData.define(DATA_SWAG, -1);
        this.entityData.define(DATA_STRENGTH, 0);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LlamaServantFollowCaravanGoal(this, 2.1F));
        this.goalSelector.addGoal(2, new AnimalSummon.BreedGoal(this, 1.0D));
        this.targetSelector.addGoal(2, new DarkLlamaOwnerTargetGoal(this));
        this.goalSelector.addGoal(3, new LlamaSpitAttackGoal(this, 1.25D, 40, 20.0F));
        this.goalSelector.addGoal(5, new Summoned.WanderGoal<>(this, 1.0D, 60, 0.001F));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public void followGoal() {
        this.goalSelector.addGoal(5, new ServantFollowOwnerGoal<DarkLlamaServant>(this,
                this.getFollowSpeed(), 10.0F, 2.0F) {
            @Override
            public boolean canUse() {
                return !DarkLlamaServant.this.inCaravan() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !DarkLlamaServant.this.inCaravan() && super.canContinueToUse();
            }
        });
    }

    public MobType getMobType() {
        return ModMobType.NATURAL;
    }

    protected int getInventorySize() {
        if (this.hasChest()) {
            return 2 + 3 * this.getInventoryColumns();
        }
        return 2;
    }

    protected void createInventory() {
        SimpleContainer old = this.inventory;
        this.inventory = new SimpleContainer(this.getInventorySize());
        if (old != null) {
            old.removeListener(this);
            int i = Math.min(old.getContainerSize(), this.inventory.getContainerSize());
            for (int j = 0; j < i; j++) {
                ItemStack stack = old.getItem(j);
                if (!stack.isEmpty()) {
                    this.inventory.setItem(j, stack.copy());
                }
            }
        }
        this.inventory.addListener(this);
        this.updateContainerEquipment();
        this.itemHandler.invalidate();
        this.itemHandler = LazyOptional.of(() -> new InvWrapper(this.inventory));
    }

    public SimpleContainer getInventory() {
        return this.inventory;
    }

    public int getInventoryColumns() {
        return this.getStrength();
    }

    public boolean hasInventoryChanged(Container container) {
        return this.inventory != container;
    }

    @Override
    public void containerChanged(Container container) {
        DyeColor old = this.getSwag();
        this.updateContainerEquipment();
        DyeColor now = this.getSwag();
        if (this.tickCount > 20 && now != null && now != old) {
            this.playSound(SoundEvents.LLAMA_SWAG, 0.5F, 0.5F);
        }
    }

    protected void updateContainerEquipment() {
        if (!this.level().isClientSide) {
            this.setSwag(getDyeColor(this.inventory.getItem(1)));
        }
    }

    private void setSwag(@Nullable DyeColor color) {
        this.entityData.set(DATA_SWAG, color == null ? -1 : color.getId());
    }

    @Nullable
    public DyeColor getSwag() {
        int id = this.entityData.get(DATA_SWAG);
        return id == -1 ? null : DyeColor.byId(id);
    }

    @Nullable
    private static DyeColor getDyeColor(ItemStack stack) {
        Block block = Block.byItem(stack.getItem());
        if (block instanceof WoolCarpetBlock carpet) {
            return carpet.getColor();
        }
        return null;
    }

    @Override
    public void setUpgraded(boolean upgraded) {
        AttributeInstance health = this.getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance attack = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (health != null && attack != null) {
            if (upgraded) {
                if (this.darkLlamaBaseHealth < 0.0D) {
                    this.darkLlamaBaseHealth = health.getBaseValue();
                }
                if (this.darkLlamaBaseDamage < 0.0D) {
                    this.darkLlamaBaseDamage = attack.getBaseValue();
                }
                health.setBaseValue(this.darkLlamaBaseHealth * 1.5D);
                attack.setBaseValue(this.darkLlamaBaseDamage * 2.0D);
            } else {
                if (this.darkLlamaBaseHealth >= 0.0D) {
                    health.setBaseValue(this.darkLlamaBaseHealth);
                }
                if (this.darkLlamaBaseDamage >= 0.0D) {
                    attack.setBaseValue(this.darkLlamaBaseDamage);
                }
            }
        }
        super.setUpgraded(upgraded);
        this.setHealth(this.getMaxHealth());
    }

    public boolean hasChest() {
        return this.entityData.get(DATA_CHEST);
    }

    public void setChest(boolean chest) {
        this.entityData.set(DATA_CHEST, chest);
    }

    public int getStrength() {
        return this.entityData.get(DATA_STRENGTH);
    }

    private void setStrength(int strength) {
        this.entityData.set(DATA_STRENGTH, Math.max(1, Math.min(5, strength)));
    }

    private void setRandomStrength(RandomSource random) {
        int i = random.nextFloat() < 0.04F ? 5 : 3;
        this.setStrength(1 + random.nextInt(i));
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return this.itemHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        this.itemHandler.invalidate();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ChestedHorse", this.hasChest());
        tag.putInt("Strength", this.getStrength());
        if (this.darkLlamaBaseHealth >= 0.0D) {
            tag.putDouble("DarkLlamaBaseHealth", this.darkLlamaBaseHealth);
        }
        if (this.darkLlamaBaseDamage >= 0.0D) {
            tag.putDouble("DarkLlamaBaseDamage", this.darkLlamaBaseDamage);
        }
        if (!this.inventory.getItem(1).isEmpty()) {
            tag.put("DecorItem", this.inventory.getItem(1).save(new CompoundTag()));
        }
        if (this.hasChest()) {
            ListTag list = new ListTag();
            for (int i = 2; i < this.inventory.getContainerSize(); i++) {
                ItemStack stack = this.inventory.getItem(i);
                if (stack.isEmpty()) {
                    continue;
                }
                CompoundTag compound = new CompoundTag();
                compound.putByte("Slot", (byte) i);
                stack.save(compound);
                list.add(compound);
            }
            tag.put("Items", list);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        this.darkLlamaBaseHealth = tag.contains("DarkLlamaBaseHealth")
                ? tag.getDouble("DarkLlamaBaseHealth") : -1.0D;
        this.darkLlamaBaseDamage = tag.contains("DarkLlamaBaseDamage")
                ? tag.getDouble("DarkLlamaBaseDamage") : -1.0D;
        super.readAdditionalSaveData(tag);
        if (tag.contains("Strength")) {
            this.setStrength(tag.getInt("Strength"));
        }
        this.setChest(tag.getBoolean("ChestedHorse"));
        this.createInventory();
        if (this.hasChest()) {
            ListTag list = tag.getList("Items", 10);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag compound = list.getCompound(i);
                int slot = compound.getByte("Slot") & 255;
                if (slot >= 2 && slot < this.inventory.getContainerSize()) {
                    this.inventory.setItem(slot, ItemStack.of(compound));
                }
            }
        }
        if (tag.contains("DecorItem", 10)) {
            this.inventory.setItem(1, ItemStack.of(tag.getCompound("DecorItem")));
        }
        this.updateContainerEquipment();
    }

    private boolean isTransportPassive() {
        return this.inCaravan() || (this.isLeashed() && this.getTrueOwner() instanceof Player);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.isTransportPassive() && this.getTarget() != null) {
            this.setTarget(null);
        }
    }

    @Override
    public void dropLeash(boolean broadcast, boolean dropLead) {
        super.dropLeash(broadcast, dropLead && !this.isRemoved());
    }

    @Override
    protected void dropEquipment() {
        super.dropEquipment();
        if (this.inventory != null) {
            for (int i = 0; i < this.inventory.getContainerSize(); i++) {
                ItemStack stack = this.inventory.getItem(i);
                if (stack.isEmpty() || EnchantmentHelper.hasVanishingCurse(stack)) {
                    continue;
                }
                this.spawnAtLocation(stack);
            }
        }
        if (this.hasChest()) {
            if (!this.level().isClientSide) {
                this.spawnAtLocation(Blocks.CHEST);
            }
            this.setChest(false);
        }
    }

    public void equipMaverickCarpet(RandomSource random) {
        Item[] carpets = new Item[]{
                Items.WHITE_CARPET, Items.ORANGE_CARPET, Items.MAGENTA_CARPET, Items.LIGHT_BLUE_CARPET,
                Items.YELLOW_CARPET, Items.LIME_CARPET, Items.PINK_CARPET, Items.GRAY_CARPET,
                Items.LIGHT_GRAY_CARPET, Items.CYAN_CARPET, Items.PURPLE_CARPET, Items.BLUE_CARPET,
                Items.BROWN_CARPET, Items.GREEN_CARPET, Items.RED_CARPET, Items.BLACK_CARPET
        };
        this.inventory.setItem(1, new ItemStack(carpets[random.nextInt(carpets.length)]));
    }

    public void equipMaverickChest(ServerLevel level, RandomSource random) {
        if (this.getStrength() < 2) {
            this.setStrength(2);
        }
        this.setChest(true);
        this.createInventory();
        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, this)
                .withParameter(LootContextParams.ORIGIN, this.position())
                .withLuck(0.0F)
                .create(LootContextParamSets.GIFT);
        LootTable table = level.getServer().getLootData().getLootTable(ModLootTables.MAVERICK_BARTER);
        int count = 3 + random.nextInt(3);
        int slot = 2;
        for (int i = 0; i < count && slot < this.inventory.getContainerSize(); i++) {
            List<ItemStack> drops = table.getRandomItems(params);
            if (drops.isEmpty()) {
                continue;
            }
            ItemStack stack = drops.get(0);
            if (!stack.isEmpty()) {
                this.inventory.setItem(slot, stack.copy());
                slot++;
            }
        }
    }

    private boolean feed(Player player, InteractionHand hand, ItemStack stack) {
        boolean wheat = stack.is(Items.WHEAT);
        boolean hay = stack.is(Blocks.HAY_BLOCK.asItem());
        if (!wheat && !hay) {
            return false;
        }
        int ageUp = wheat ? 10 : 90;
        float heal = wheat ? 2.0F : 10.0F;
        boolean acted = false;
        if (this.getHealth() < this.getMaxHealth()) {
            this.heal(heal);
            acted = true;
        }
        if (this.isBaby() && ageUp > 0) {
            this.level().addParticle(net.minecraft.core.particles.ParticleTypes.HAPPY_VILLAGER,
                    this.getRandomX(1.0D), this.getRandomY() + 0.5D, this.getRandomZ(1.0D), 0.0D, 0.0D, 0.0D);
            if (!this.level().isClientSide) {
                this.ageUp(ageUp);
            }
            acted = true;
        }
        if (wheat && !this.level().isClientSide && this.getAge() == 0 && this.canFallInLove()) {
            this.setInLove(player);
            acted = true;
        }
        this.usePlayerItem(player, hand, stack);
        if (acted && !this.isSilent()) {
            SoundEvent sound = this.getEatingSound();
            if (sound != null) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), sound, this.getSoundSource(),
                        1.0F, (1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F) * 0.5F);
            }
        }
        return true;
    }

    private void equipChest(Player player, ItemStack stack) {
        this.setChest(true);
        this.playChestEquipsSound();
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        this.createInventory();
    }

    protected void playChestEquipsSound() {
        this.playSound(SoundEvents.LLAMA_CHEST, 1.0F,
                ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * 0.5F);
    }

    public boolean canWearArmor() {
        return true;
    }

    public boolean isWearingArmor() {
        return !this.inventory.getItem(1).isEmpty();
    }

    public boolean isArmor(ItemStack stack) {
        return stack.is(ItemTags.WOOL_CARPETS);
    }

    public boolean isSaddleable() {
        return false;
    }

    public void equipArmor(Player player, ItemStack stack) {
        if (this.isArmor(stack)) {
            this.inventory.setItem(1, stack.copyWithCount(1));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.getItem() instanceof IWand) {
            return super.mobInteract(player, hand);
        }
        boolean owner = player == this.getTrueOwner();
        boolean canUse = !this.isVehicle() && !this.isBaby();
        if (canUse && owner && player.isSecondaryUseActive()) {
            this.openInventory(player);
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if (owner && this.feed(player, hand, stack)) {
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if (canUse) {
            if (owner && !stack.isEmpty()) {
                if (!this.hasChest() && stack.is(Items.CHEST)) {
                    this.equipChest(player, stack);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
                if (this.canWearArmor() && this.isArmor(stack) && !this.isWearingArmor()) {
                    this.equipArmor(player, stack);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            }
            InteractionResult result = super.mobInteract(player, hand);
            if (result.consumesAction()) {
                return result;
            }
            if (owner && !player.isSecondaryUseActive()) {
                this.doPlayerRide(player);
                return InteractionResult.sidedSuccess(this.level().isClientSide);
            }
            return result;
        }
        return super.mobInteract(player, hand);
    }

    private void openInventory(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, new SimpleMenuProvider(
                            (id, inv, p) -> new DarkLlamaMenu(id, inv, this),
                            this.getDisplayName()),
                    buf -> {
                        buf.writeVarInt(this.getId());
                        buf.writeVarInt(this.getInventoryColumns());
                        buf.writeBoolean(this.hasChest());
                    });
        }
    }

    @Override
    public void openCustomInventoryScreen(Player player) {
        if (!this.level().isClientSide && (!this.isVehicle() || this.hasPassenger(player))
                && player == this.getTrueOwner()) {
            this.openInventory(player);
        }
    }

    @Override
    public boolean canBeLeashed(Player player) {
        if (!super.canBeLeashed(player)) {
            return false;
        }
        LivingEntity owner = this.getTrueOwner();
        if (owner == null) {
            return this.getOwnerId() != null && this.getOwnerId().equals(player.getUUID());
        }
        return player == owner || MobUtil.areAllies(player, owner);
    }

    @Override
    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if (!this.hasPassenger(passenger)) {
            return;
        }
        float cos = Mth.cos(this.yBodyRot * ((float) Math.PI / 180));
        float sin = Mth.sin(this.yBodyRot * ((float) Math.PI / 180));
        moveFunction.accept(passenger, this.getX() + 0.3F * sin,
                this.getY() + this.getPassengersRidingOffset() + passenger.getMyRidingOffset(),
                this.getZ() - 0.3F * cos);
    }

    @Override
    public double getPassengersRidingOffset() {
        return this.getBbHeight() * 0.6D;
    }

    @Override
    @Nullable
    public LivingEntity getControllingPassenger() {
        return null;
    }

    protected void doPlayerRide(Player player) {
        if (!this.level().isClientSide) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }
    }

    @Override
    public Vec3 getLeashOffset() {
        return new Vec3(0.0D, 0.75D * this.getEyeHeight(), this.getBbWidth() * 0.5D);
    }

    @Override
    public double getFollowSpeed() {
        return 1.5D;
    }

    public void leaveCaravan() {
        if (this.caravanHead != null) {
            this.caravanHead.caravanTail = null;
        }
        this.caravanHead = null;
    }

    public void joinCaravan(DarkLlamaServant head) {
        this.caravanHead = head;
        this.caravanHead.caravanTail = this;
        this.setTarget(null);
    }

    public boolean hasCaravanTail() {
        return this.caravanTail != null;
    }

    public boolean inCaravan() {
        return this.caravanHead != null;
    }

    @Nullable
    public DarkLlamaServant getCaravanHead() {
        return this.caravanHead;
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (target != null && this.isTransportPassive()) {
            return;
        }
        super.setTarget(target);
    }

    @Override
    public void overrideSetTarget(@Nullable LivingEntity target) {
        if (target != null && this.isTransportPassive()) {
            return;
        }
        super.overrideSetTarget(target);
    }

    @Override
    @Nullable
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType spawnType, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag tag) {
        this.setRandomStrength(level.getRandom());
        int min = minHealth();
        int max = maxHealth();
        if (max < min) {
            int swap = min;
            min = max;
            max = swap;
        }
        this.getAttribute(Attributes.MAX_HEALTH)
                .setBaseValue(min + level.getRandom().nextInt(max - min + 1));
        this.setHealth(this.getMaxHealth());
        return super.finalizeSpawn(level, difficulty, spawnType, spawnData, tag);
    }

    @Override
    @Nullable
    public DarkLlamaServant getBreedOffspring(ServerLevel level, AnimalSummon partner) {
        AnimalSummon child = super.getBreedOffspring(level, partner);
        if (!(child instanceof DarkLlamaServant llama)) {
            return null;
        }
        ForgeEventFactory.onFinalizeSpawn(llama, level, level.getCurrentDifficultyAt(this.blockPosition()),
                MobSpawnType.BREEDING, (SpawnGroupData) null, (CompoundTag) null);
        llama.copyStance(partner);
        if (partner instanceof DarkLlamaServant other) {
            int strength = this.random.nextInt(Math.max(this.getStrength(), other.getStrength())) + 1;
            if (this.random.nextFloat() < 0.03F) {
                strength++;
            }
            llama.setStrength(strength);
        }
        return llama;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float velocity) {
        DarkLlamaSpit spit = new DarkLlamaSpit(this.level(), this);
        double dx = target.getX() - this.getX();
        double dy = target.getY(0.3333333333333333D) - spit.getY();
        double dz = target.getZ() - this.getZ();
        double horiz = Math.sqrt(dx * dx + dz * dz) * 0.2D;
        spit.shoot(dx, dy + horiz, dz, 1.5F, 10.0F);
        if (!this.isSilent()) {
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.LLAMA_SPIT,
                    this.getSoundSource(), 1.0F,
                    (1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F) * 0.5F);
        }
        this.level().addFreshEntity(spit);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.LLAMA_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.LLAMA_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.LLAMA_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() * 0.5F;
    }

    @Nullable
    protected SoundEvent getEatingSound() {
        return SoundEvents.LLAMA_EAT;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.LLAMA_STEP, 0.15F, 0.5F);
    }
}
