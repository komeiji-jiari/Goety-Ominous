package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.api.entities.IGolem;
import com.Polarice3.Goety.api.entities.IMobCrafter;
import com.Polarice3.Goety.api.entities.IOwned;
import com.Polarice3.Goety.api.entities.IShielded;
import com.Polarice3.Goety.api.entities.ally.IServant;
import com.Polarice3.Goety.client.particles.ModParticleTypes;
import com.Polarice3.Goety.client.particles.SmashParticleOption;
import com.Polarice3.Goety.common.blocks.DarkAnvilBlock;
import com.Polarice3.Goety.common.entities.ai.MobCraftingGoal;
import com.Polarice3.Goety.common.entities.ai.MobFurnaceGoal;
import com.Polarice3.Goety.common.entities.ai.MobSingleCraftingGoal;
import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.common.items.ModItems;
import com.Polarice3.Goety.common.items.equipment.HammerItem;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.Polarice3.Goety.utils.ServerParticleUtil;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ai.PiglinChestGoal;
import com.qiuyue.goetyominous.common.entities.ai.PiglinStoreChestGoal;
import com.qiuyue.goetyominous.common.items.BoneCudgelItem;
import com.qiuyue.goetyominous.common.recipes.ForgerFirebrandRecipe;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import com.qiuyue.goetyominous.config.AttributesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.monster.piglin.PiglinArmPose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BlastFurnaceBlock;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public class PiglinForgerServant extends AbstractPiglinServant implements IMobCrafter {

    protected static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(PiglinForgerServant.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> CRAFTING = SynchedEntityData.defineId(PiglinForgerServant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SMELTING = SynchedEntityData.defineId(PiglinForgerServant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Optional<BlockPos>> FURNACE_POS = SynchedEntityData.defineId(PiglinForgerServant.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);
    private static final EntityDataAccessor<Optional<BlockPos>> CRAFT_TABLE_POS = SynchedEntityData.defineId(PiglinForgerServant.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);

    private static final TagKey<Item> FORGER_CAN_SMELT = TagKey.create(Registries.ITEM, new ResourceLocation(GoetyOminous.MOD_ID, "forger_can_smelt"));
    private static final TagKey<Item> FORGER_CANNOT_SMELT = TagKey.create(Registries.ITEM, new ResourceLocation(GoetyOminous.MOD_ID, "forger_cannot_smelt"));
    private static final TagKey<Item> FORGER_CANNOT_CRAFT = TagKey.create(Registries.ITEM, new ResourceLocation(GoetyOminous.MOD_ID, "forger_cannot_craft"));

    private static List<CraftingRecipe> ARMOR_RECIPE_CACHE = null;
    private static List<CraftingRecipe> WEAPON_RECIPE_CACHE = null;
    private static List<CraftingRecipe> ALL_CRAFTING_CACHE = null;
    private static CraftingRecipe PUTTY_RECIPE = null;
    private static CraftingRecipe FIREBRAND_RECIPE = null;

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState forgeAnimationState = new AnimationState();
    private static final int FORGE_ANIMATION_TICKS = 70;
    private float walkWeight;
    private boolean lastAttacking;
    private boolean lastCrafting;
    public int attackTick;
    private int forgeAnimTicks;
    private boolean forgeFinishing;

    public PiglinForgerServant(EntityType<? extends AbstractPiglinServant> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinForgerHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.PiglinForgerArmor.get())
                .add(Attributes.ARMOR_TOUGHNESS, AttributesConfig.PiglinForgerArmorToughness.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.PiglinForgerFollowRange.get())
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinForgerDamage.get());
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.PiglinForgerHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.PiglinForgerArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR_TOUGHNESS), AttributesConfig.PiglinForgerArmorToughness.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.PiglinForgerFollowRange.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.PiglinForgerDamage.get());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_FLAGS_ID, (byte) 0);
        this.entityData.define(CRAFTING, false);
        this.entityData.define(SMELTING, false);
        this.entityData.define(FURNACE_POS, Optional.empty());
        this.entityData.define(CRAFT_TABLE_POS, Optional.empty());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        this.saveCrafterData(compound);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.readCrafterData(compound);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new ForgeFinishGoal(this));
        this.goalSelector.addGoal(0, new MeleeGoal());
        this.goalSelector.addGoal(1, new AttackGoal(1.0D));
        this.goalSelector.addGoal(6, new StoreSmeltedGoal(this));
        this.goalSelector.addGoal(8, new ForgePuttyGoal<>(this));
        this.goalSelector.addGoal(9, new ForgeArmorGoal<>(this));
        this.goalSelector.addGoal(9, new RepairShieldGoal(this));
        this.goalSelector.addGoal(10, new ForgeWeaponGoal<>(this));
        this.goalSelector.addGoal(11, new SmeltingGoal<>(this));
        this.goalSelector.addGoal(12, new RepairGolemGoal(this));
        this.goalSelector.addGoal(13, new EquipArmorGoal(this));
        this.goalSelector.addGoal(14, new EquipWeaponGoal(this));
        this.goalSelector.addGoal(15, new LootOreGoal(this));
        this.goalSelector.addGoal(15, new LootPuttyGoal(this));
        this.goalSelector.addGoal(16, new com.qiuyue.goetyominous.common.entities.ally.neutral.PiglinSquadWanderGoal<>(this, 0.6D));
        this.goalSelector.addGoal(17, new LookAtPlayerGoal(this, Player.class, 15.0F, 1.0F));
        this.goalSelector.addGoal(18, new LookAtPlayerGoal(this, Mob.class, 15.0F));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        } else if (this.isCrafting()) {
            ++this.forgeAnimTicks;
            if (this.forgeFinishing && this.forgeAnimTicks % FORGE_ANIMATION_TICKS == 0) {
                this.forgeFinishing = false;
                this.forgeAnimTicks = 0;
                this.entityData.set(CRAFTING, false);
            }
        } else {
            this.forgeAnimTicks = 0;
        }
        if (this.isMeleeAttacking()) {
            ++this.attackTick;
        }
    }

    private void setupAnimationStates() {
        boolean attacking = this.isMeleeAttacking();
        boolean crafting = this.isCrafting();
        if (attacking && !this.lastAttacking) {
            this.attackAnimationState.start(this.tickCount);
        } else if (!attacking && this.lastAttacking) {
            this.attackAnimationState.stop();
        }
        if (crafting && !this.lastCrafting) {
            this.forgeAnimationState.start(this.tickCount);
        } else if (!crafting && this.lastCrafting) {
            this.forgeAnimationState.stop();
        }
        this.walkAnimationState.startIfStopped(this.tickCount);
        this.idleAnimationState.startIfStopped(this.tickCount);
        this.walkWeight = approach(this.walkWeight, this.walkAnimation.speed() > 0.01F ? 1.0F : 0.0F, 0.2F);
        this.lastAttacking = attacking;
        this.lastCrafting = crafting;
    }

    private static float approach(float value, float target, float step) {
        return value < target ? Math.min(value + step, target) : Math.max(value - step, target);
    }

    public float getWalkWeight() {
        return this.walkWeight;
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 5) {
            this.attackTick = 0;
        } else if (id == 6) {
            this.setAggressive(true);
        } else if (id == 7) {
            this.setAggressive(false);
        } else if (id == 8) {
            this.setMeleeAttacking(true);
            this.attackAnimationState.stop();
            this.attackAnimationState.start(this.tickCount);
        } else if (id == 9) {
            this.setMeleeAttacking(false);
            this.attackAnimationState.stop();
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void die(DamageSource cause) {
        if (!this.isFurnaceActuallyCooking()) {
            this.setFurnaceLit(false);
        }
        super.die(cause);
    }

    private boolean getFlag(int mask) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        return (i & mask) != 0;
    }

    private void setFlag(int mask, boolean value) {
        int i = this.entityData.get(DATA_FLAGS_ID);
        if (value) {
            i |= mask;
        } else {
            i &= ~mask;
        }
        this.entityData.set(DATA_FLAGS_ID, (byte) (i & 255));
    }

    public boolean isMeleeAttacking() {
        return this.getFlag(1);
    }

    public void setMeleeAttacking(boolean attacking) {
        this.setFlag(1, attacking);
        this.attackTick = 0;
        this.level().broadcastEntityEvent(this, (byte) 5);
    }

    public Vec3 getHorizontalLookAngle() {
        return this.calculateViewVector(0.0F, this.getYRot());
    }

    public double getAttackReachSqr(LivingEntity enemy) {
        return (double) (this.getBbWidth() * 4.0F * this.getBbWidth() * 4.0F + enemy.getBbWidth());
    }

    public boolean targetClose(LivingEntity enemy, double distToEnemySqr) {
        double reach = this.getAttackReachSqr(enemy);
        return distToEnemySqr <= reach || this.getBoundingBox().intersects(enemy.getBoundingBox());
    }

    protected ColorUtil getSmashParticleColor(ServerLevel serverLevel, BlockPos blockPos) {
        int color = serverLevel.getBlockState(blockPos).getMapColor(serverLevel, blockPos).col;
        return color == 0 ? ColorUtil.WHITE : new ColorUtil(color);
    }

    @Override
    public Optional<BlockPos> getFurnacePos() {
        return this.entityData.get(FURNACE_POS);
    }

    @Override
    public void setFurnacePos(@Nullable BlockPos pos) {
        this.entityData.set(FURNACE_POS, Optional.ofNullable(pos));
    }

    @Override
    public Optional<BlockPos> getCraftTablePos() {
        return this.entityData.get(CRAFT_TABLE_POS);
    }

    @Override
    public void setCraftTablePos(@Nullable BlockPos pos) {
        this.entityData.set(CRAFT_TABLE_POS, Optional.ofNullable(pos));
    }

    @Override
    public void setUsingFurnace(boolean cooking) {
        this.entityData.set(SMELTING, cooking);
    }

    @Override
    public boolean isUsingFurnace() {
        return this.entityData.get(SMELTING);
    }

    @Override
    public boolean isFurnace(BlockState blockState) {
        return blockState.getBlock() instanceof FurnaceBlock || blockState.getBlock() instanceof BlastFurnaceBlock;
    }

    @Override
    public void setCrafting(boolean crafting) {
        if (crafting) {
            this.forgeFinishing = false;
            this.entityData.set(CRAFTING, true);
            return;
        }
        if (this.isCrafting() && this.forgeAnimTicks % FORGE_ANIMATION_TICKS != 0) {
            this.forgeFinishing = true;
            return;
        }
        this.forgeFinishing = false;
        this.forgeAnimTicks = 0;
        this.entityData.set(CRAFTING, false);
    }

    @Override
    public boolean isCrafting() {
        return this.entityData.get(CRAFTING);
    }

    public boolean isForgeFinishing() {
        return this.forgeFinishing;
    }

    @Override
    public boolean isCraftTable(BlockState blockState) {
        return blockState.getBlock() instanceof AnvilBlock || blockState.getBlock() instanceof DarkAnvilBlock;
    }

    @Override
    protected boolean canHunt() {
        return false;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.getTrueOwner() != null && player == this.getTrueOwner() && hand == InteractionHand.MAIN_HAND
                && player.getMainHandItem().isEmpty() && (player.isShiftKeyDown() || player.isCrouching())) {
            if (this.level() instanceof ServerLevel serverLevel) {
                List<ItemStack> items = this.itemsInInv(PiglinForgerServant::validCraft);
                if (items.isEmpty()) {
                    items = this.itemsInInv(itemStack -> isCraftingIngredient(itemStack, serverLevel));
                }
                if (!items.isEmpty()) {
                    player.setItemInHand(hand, items.get(0).copyAndClear());
                    this.getInventory().setChanged();
                    if (this.getAmbientSound() != null) {
                        this.playSound(this.getAmbientSound(), 1.0F, 1.25F);
                    }
                    this.level().playSound(player, player, SoundEvents.ITEM_PICKUP, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public PiglinArmPose getArmPose() {
        return PiglinArmPose.DEFAULT;
    }

    @Override
    protected boolean canBarter() {
        return false;
    }

    @Override
    public boolean canHaveWeapon() {
        return false;
    }

    @Override
    protected boolean isAcceptedWeapon(Item item) {
        return false;
    }

    @Override
    public boolean canSpawnArmor() {
        return false;
    }

    @Override
    public boolean validLootToStore(ItemStack itemStack) {
        if (itemStack.getItem() instanceof ArmorItem) {
            return false;
        }
        if (validWeapon(itemStack)) {
            return false;
        }
        if (itemStack.is(ModItems.REPAIR_PUTTY.get())) {
            return false;
        }
        boolean flag = super.validLootToStore(itemStack);
        if (!itemStack.is(Tags.Items.RAW_MATERIALS) && !itemStack.is(Tags.Items.ORES)) {
            if (this.level() instanceof ServerLevel serverLevel) {
                return flag && !isCraftingIngredient(itemStack, serverLevel);
            }
            return flag;
        }
        return false;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.PIGLIN_BRUTE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PIGLIN_BRUTE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PIGLIN_BRUTE_DEATH;
    }

    @Override
    protected void playConvertedSound() {
        this.playSound(SoundEvents.PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED, 1.0F, 1.0F);
    }

    @Override
    protected EntityType<? extends Mob> getConversionTarget() {
        return com.qiuyue.goetyominous.common.init.ModEntityTypes.ZPIGLIN_FORGER.get();
    }

    @Override
    protected void finishConversion(ServerLevel serverLevel) {
        this.dropAllInventory();
        ZPiglinForger zombified = new ZPiglinForger(
                com.qiuyue.goetyominous.common.init.ModEntityTypes.ZPIGLIN_FORGER.get(), serverLevel);
        zombified.copyTrueOwner(this);
        zombified.setBaby(this.isBaby());
        zombified.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
        this.copyConversionRotation(zombified);
        this.copyLeaderBannerTo(zombified);
        zombified.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
        zombified.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(this.blockPosition()),
                MobSpawnType.CONVERSION, null, null);
        this.keepLeaderBannerDrop(zombified);
        ForgeEventFactory.onLivingConvert(this, zombified);
        this.discard();
        serverLevel.addFreshEntity(zombified);
    }

    public static void invalidateRecipeCache() {
        ARMOR_RECIPE_CACHE = null;
        WEAPON_RECIPE_CACHE = null;
        ALL_CRAFTING_CACHE = null;
        PUTTY_RECIPE = null;
        FIREBRAND_RECIPE = null;
    }

    private static CraftingRecipe getFirebrandRecipe() {
        if (FIREBRAND_RECIPE == null) {
            FIREBRAND_RECIPE = new ForgerFirebrandRecipe();
        }
        return FIREBRAND_RECIPE;
    }

    private static List<CraftingRecipe> getArmorRecipes(ServerLevel level) {
        if (ARMOR_RECIPE_CACHE == null) {
            ARMOR_RECIPE_CACHE = level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING).stream()
                    .filter(r -> validCraft(r.getResultItem(level.registryAccess())) && r.getResultItem(level.registryAccess()).getItem() instanceof ArmorItem)
                    .toList();
        }
        return ARMOR_RECIPE_CACHE;
    }

    private static List<CraftingRecipe> getWeaponRecipes(ServerLevel level) {
        if (WEAPON_RECIPE_CACHE == null) {
            List<CraftingRecipe> recipes = new ArrayList<>(level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING).stream()
                    .filter(r -> validWeapon(r.getResultItem(level.registryAccess())))
                    .toList());
            if (validWeapon(new ItemStack(com.qiuyue.goetyominous.common.items.ModItems.FIREBRAND.get()))) {
                recipes.add(getFirebrandRecipe());
            }
            WEAPON_RECIPE_CACHE = recipes;
        }
        return WEAPON_RECIPE_CACHE;
    }

    private static List<CraftingRecipe> getAllCraftingRecipes(ServerLevel level) {
        if (ALL_CRAFTING_CACHE == null) {
            List<CraftingRecipe> recipes = new ArrayList<>(level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING).stream()
                    .filter(r -> validCraft(r.getResultItem(level.registryAccess())))
                    .toList());
            if (validCraft(new ItemStack(com.qiuyue.goetyominous.common.items.ModItems.FIREBRAND.get()))) {
                recipes.add(getFirebrandRecipe());
            }
            ALL_CRAFTING_CACHE = recipes;
        }
        return ALL_CRAFTING_CACHE;
    }

    @Nullable
    private static CraftingRecipe getPuttyRecipe(ServerLevel level) {
        if (PUTTY_RECIPE == null) {
            for (CraftingRecipe recipe : level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
                if (recipe.getResultItem(level.registryAccess()).is(ModItems.REPAIR_PUTTY.get())) {
                    PUTTY_RECIPE = recipe;
                    break;
                }
            }
        }
        return PUTTY_RECIPE;
    }

    public static ItemStack canSmelt(ItemStack stack, ServerLevel level) {
        return level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SimpleContainer(new ItemStack[]{stack}), level)
                .map(smeltingRecipe -> smeltingRecipe.getResultItem(level.registryAccess()))
                .filter(itemStack -> !itemStack.isEmpty())
                .orElse(ItemStack.EMPTY);
    }

    public static boolean canBeSmelted(ItemStack stack, ServerLevel level) {
        if (stack.is(FORGER_CANNOT_SMELT)) {
            return false;
        }
        return !canSmelt(stack, level).isEmpty()
                && (stack.is(Tags.Items.RAW_MATERIALS) || stack.is(Tags.Items.ORES) || stack.is(FORGER_CAN_SMELT));
    }

    public static int emptySlots(Container container) {
        int i = 0;
        for (int j = 0; j < container.getContainerSize(); ++j) {
            if (!container.getItem(j).isEmpty()) {
                continue;
            }
            ++i;
        }
        return i;
    }

    public static boolean isSmeltedMineral(ItemStack itemStack, ServerLevel serverLevel) {
        if (itemStack.isEmpty() || canBeSmelted(itemStack, serverLevel)) {
            return false;
        }
        return itemStack.is(Tags.Items.INGOTS) || itemStack.is(Tags.Items.GEMS) || itemStack.is(Tags.Items.NUGGETS);
    }

    public static boolean validCraft(ItemStack itemStack) {
        if (itemStack.is(FORGER_CANNOT_CRAFT)) {
            return false;
        }
        return validWeapon(itemStack)
                || itemStack.getItem() instanceof ArmorItem
                || itemStack.is(Tags.Items.ARMORS)
                || itemStack.is(ModItems.REPAIR_PUTTY.get());
    }

    public static boolean validWeapon(ItemStack itemStack) {
        if (itemStack.is(FORGER_CANNOT_CRAFT)) {
            return false;
        }
        Item item = itemStack.getItem();
        return item instanceof TieredItem || item instanceof CrossbowItem;
    }

    @Nullable
    public static Tier getItemTier(ItemStack stack) {
        if (stack.getItem() instanceof TieredItem tiered) {
            return tiered.getTier();
        }
        return null;
    }

    public static boolean isBetterTier(ItemStack currentWeapon, ItemStack newWeapon) {
        Tier current = getItemTier(currentWeapon);
        Tier next = getItemTier(newWeapon);
        if (current != null && next != null) {
            return next.getAttackDamageBonus() > current.getAttackDamageBonus();
        }
        return false;
    }

    @Nullable
    public static CraftingRecipe findSatisfiableRecipe(ItemStack stack, ServerLevel level, Container inventory, @Nullable EquipmentSlot targetSlot) {
        List<CraftingRecipe> recipes = targetSlot != null ? getArmorRecipes(level) : getAllCraftingRecipes(level);
        return recipes.stream().filter(recipe -> {
            ItemStack result = recipe.getResultItem(level.registryAccess());
            if (!validCraft(result)) {
                return false;
            }
            if (targetSlot != null) {
                if (!(result.getItem() instanceof ArmorItem armorItem) || armorItem.getEquipmentSlot() != targetSlot) {
                    return false;
                }
            }
            if (recipe.getIngredients().stream().noneMatch(ing -> ing.test(stack))) {
                return false;
            }
            Map<Item, Integer> required = new HashMap<>();
            for (Ingredient ingredient : recipe.getIngredients()) {
                if (ingredient.isEmpty()) {
                    continue;
                }
                boolean matched = false;
                for (int i = 0; i < inventory.getContainerSize(); ++i) {
                    ItemStack slot = inventory.getItem(i);
                    if (!slot.isEmpty() && ingredient.test(slot)) {
                        required.merge(slot.getItem(), 1, Integer::sum);
                        matched = true;
                        break;
                    }
                }
                if (!matched) {
                    return false;
                }
            }
            for (Map.Entry<Item, Integer> entry : required.entrySet()) {
                int have = 0;
                for (int i = 0; i < inventory.getContainerSize(); ++i) {
                    ItemStack s = inventory.getItem(i);
                    if (s.getItem() == entry.getKey()) {
                        have += s.getCount();
                    }
                }
                if (have < entry.getValue()) {
                    return false;
                }
            }
            return true;
        }).findFirst().orElse(null);
    }

    @Nullable
    public static CraftingRecipe findSatisfiableWeaponRecipe(ItemStack stack, ServerLevel level, Container inventory, @Nullable Predicate<ItemStack> resultFilter) {
        List<CraftingRecipe> recipes = getWeaponRecipes(level);
        return recipes.stream().filter(recipe -> {
            ItemStack result = recipe.getResultItem(level.registryAccess());
            if (!validWeapon(result)) {
                return false;
            }
            if (resultFilter != null && !resultFilter.test(result)) {
                return false;
            }
            if (recipe.getIngredients().stream().noneMatch(ing -> ing.test(stack))) {
                return false;
            }
            Map<Item, Integer> required = new HashMap<>();
            for (Ingredient ingredient : recipe.getIngredients()) {
                if (ingredient.isEmpty()) {
                    continue;
                }
                boolean matched = false;
                for (int i = 0; i < inventory.getContainerSize(); ++i) {
                    ItemStack slot = inventory.getItem(i);
                    if (!slot.isEmpty() && ingredient.test(slot)) {
                        required.merge(slot.getItem(), 1, Integer::sum);
                        matched = true;
                        break;
                    }
                }
                if (!matched) {
                    return false;
                }
            }
            for (Map.Entry<Item, Integer> entry : required.entrySet()) {
                int have = 0;
                for (int i = 0; i < inventory.getContainerSize(); ++i) {
                    ItemStack s = inventory.getItem(i);
                    if (s.getItem() == entry.getKey()) {
                        have += s.getCount();
                    }
                }
                if (have < entry.getValue()) {
                    return false;
                }
            }
            return true;
        }).findFirst().orElse(null);
    }

    public static boolean isCraftingIngredient(ItemStack stack, ServerLevel level) {
        if (stack.isEmpty()) {
            return false;
        }
        return getAllCraftingRecipes(level).stream().anyMatch(recipe -> recipe.getIngredients().stream().anyMatch(ingredient -> ingredient.test(stack)));
    }

    protected ItemStack enchantCrafted(ItemStack result) {
        return result;
    }

    protected void craft(SimpleContainer inv, CraftingRecipe recipe, ServerLevel serverLevel, BlockPos pos) {
        ItemStack result = this.enchantCrafted(recipe.getResultItem(serverLevel.registryAccess()).copy());
        for (Ingredient ingredient : recipe.getIngredients()) {
            if (ingredient.isEmpty()) {
                continue;
            }
            for (int i = 0; i < inv.getContainerSize(); ++i) {
                ItemStack slot = inv.getItem(i);
                if (slot.isEmpty() || !ingredient.test(slot)) {
                    continue;
                }
                ItemStack remainder = slot.getCraftingRemainingItem() != null ? slot.getCraftingRemainingItem() : ItemStack.EMPTY;
                slot.shrink(1);
                if (slot.isEmpty()) {
                    inv.setItem(i, remainder);
                } else if (!remainder.isEmpty() && inv.canAddItem(remainder)) {
                    inv.addItem(remainder);
                }
                break;
            }
        }
        inv.setChanged();
        if (inv.canAddItem(result)) {
            inv.addItem(result);
            serverLevel.playSound(null, pos, SoundEvents.ANVIL_USE, net.minecraft.sounds.SoundSource.NEUTRAL, 0.5F, 1.0F);
        }
    }

    public static class ForgeFinishGoal extends Goal {
        private final PiglinForgerServant forger;

        public ForgeFinishGoal(PiglinForgerServant forger) {
            this.forger = forger;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return this.forger.isForgeFinishing();
        }

        @Override
        public boolean canContinueToUse() {
            return this.forger.isForgeFinishing();
        }

        @Override
        public void tick() {
            this.forger.getNavigation().stop();
        }
    }

    class AttackGoal extends MeleeAttackGoal {
        private final double moveSpeed;
        private int delayCounter;

        public AttackGoal(double moveSpeed) {
            super(PiglinForgerServant.this, moveSpeed, true);
            this.moveSpeed = moveSpeed;
        }

        @Override
        public boolean canUse() {
            return PiglinForgerServant.this.getTarget() != null && PiglinForgerServant.this.getTarget().isAlive();
        }

        @Override
        public void start() {
            PiglinForgerServant.this.setAggressive(true);
            PiglinForgerServant.this.level().broadcastEntityEvent(PiglinForgerServant.this, (byte) 6);
            this.delayCounter = 0;
        }

        @Override
        public void stop() {
            PiglinForgerServant.this.getNavigation().stop();
            PiglinForgerServant.this.setAggressive(false);
            PiglinForgerServant.this.level().broadcastEntityEvent(PiglinForgerServant.this, (byte) 7);
        }

        @Override
        public void tick() {
            LivingEntity livingentity = PiglinForgerServant.this.getTarget();
            if (livingentity != null) {
                PiglinForgerServant.this.getLookControl().setLookAt(livingentity, (float) PiglinForgerServant.this.getMaxHeadYRot(), (float) PiglinForgerServant.this.getMaxHeadXRot());
                if (--this.delayCounter <= 0) {
                    this.delayCounter = 10;
                    PiglinForgerServant.this.getNavigation().moveTo(livingentity, this.moveSpeed);
                }
                this.checkAndPerformAttack(livingentity, PiglinForgerServant.this.distanceToSqr(livingentity.getX(), livingentity.getY(), livingentity.getZ()));
            }
        }

        @Override
        protected void checkAndPerformAttack(@NotNull LivingEntity enemy, double distToEnemySqr) {
            if (PiglinForgerServant.this.targetClose(enemy, distToEnemySqr) && !PiglinForgerServant.this.isMeleeAttacking()) {
                PiglinForgerServant.this.setMeleeAttacking(true);
                PiglinForgerServant.this.level().broadcastEntityEvent(PiglinForgerServant.this, (byte) 8);
            }
        }
    }

    class MeleeGoal extends Goal {
        private float yRot;

        public MeleeGoal() {
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return PiglinForgerServant.this.getTarget() != null && PiglinForgerServant.this.isMeleeAttacking();
        }

        @Override
        public boolean canContinueToUse() {
            return PiglinForgerServant.this.attackTick < 25;
        }

        @Override
        public void start() {
            PiglinForgerServant.this.setMeleeAttacking(true);
            PiglinForgerServant.this.level().broadcastEntityEvent(PiglinForgerServant.this, (byte) 8);
            if (PiglinForgerServant.this.getTarget() != null) {
                MobUtil.instaLook(PiglinForgerServant.this, PiglinForgerServant.this.getTarget());
            }
            this.yRot = PiglinForgerServant.this.yBodyRot;
        }

        @Override
        public void stop() {
            PiglinForgerServant.this.setMeleeAttacking(false);
            PiglinForgerServant.this.level().broadcastEntityEvent(PiglinForgerServant.this, (byte) 9);
        }

        @Override
        public void tick() {
            PiglinForgerServant.this.setYRot(this.yRot);
            PiglinForgerServant.this.yBodyRot = this.yRot;
            PiglinForgerServant.this.getNavigation().stop();
            if (PiglinForgerServant.this.attackTick == 1) {
                PiglinForgerServant.this.playSound(SoundEvents.PIGLIN_BRUTE_ANGRY, 1.0F, PiglinForgerServant.this.getVoicePitch());
            }
            if (PiglinForgerServant.this.attackTick == 10) {
                PiglinForgerServant.this.playSound(ModSounds.HAMMER_SWING.get());
            }
            if (PiglinForgerServant.this.attackTick == 11) {
                Vec3 look = PiglinForgerServant.this.getHorizontalLookAngle();
                AABB aabb = MobUtil.makeAttackRange(
                        PiglinForgerServant.this.getX() + look.x * 2.0D,
                        PiglinForgerServant.this.getY(),
                        PiglinForgerServant.this.getZ() + look.z * 2.0D,
                        3.0D, 3.0D, 3.0D);
                AABB boundingBox = PiglinForgerServant.this.getBoundingBox();
                for (LivingEntity target : PiglinForgerServant.this.level().getEntitiesOfClass(LivingEntity.class, aabb.minmax(boundingBox))) {
                    if (target == PiglinForgerServant.this) {
                        continue;
                    }
                    AABB box = target.getBoundingBox();
                    if (!box.intersects(aabb) && !box.intersects(boundingBox)) {
                        continue;
                    }
                    if (PiglinForgerServant.this.getTarget() != target) {
                        boolean attackingMe = target instanceof Mob mob && mob.getTarget() == PiglinForgerServant.this;
                        if (!attackingMe && MobUtil.areAllies(PiglinForgerServant.this, target)) {
                            continue;
                        }
                    }
                    this.hurtTarget(target);
                }
                PiglinForgerServant.this.playSound(ModSounds.HAMMER_IMPACT.get());
                PiglinForgerServant.this.playSound(ModSounds.DIRT_DEBRIS.get());
                if (PiglinForgerServant.this.level() instanceof ServerLevel serverLevel) {
                    BlockPos blockPos = BlockPos.containing(
                            PiglinForgerServant.this.getX() + look.x * 2.0D,
                            PiglinForgerServant.this.getY() - 1.0D,
                            PiglinForgerServant.this.getZ() + look.z * 2.0D);
                    BlockParticleOption option = new BlockParticleOption(ParticleTypes.BLOCK, serverLevel.getBlockState(blockPos));
                    Vec3 vec3 = new Vec3(
                            PiglinForgerServant.this.getX() + look.x * 2.0D,
                            PiglinForgerServant.this.getY() + 0.25D,
                            PiglinForgerServant.this.getZ() + look.z * 2.0D);
                    for (int i = 0; i < 8; ++i) {
                        ServerParticleUtil.circularParticles(serverLevel, option, vec3.x, vec3.y, vec3.z, 1.5F);
                    }
                    ColorUtil colorUtil = PiglinForgerServant.this.getSmashParticleColor(serverLevel, blockPos);
                    serverLevel.sendParticles(new SmashParticleOption(colorUtil, 3.0F, 5), vec3.x, vec3.y, vec3.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
                }
            }
        }

        public void hurtTarget(Entity target) {
            PiglinForgerServant.this.doHurtTarget(target);
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }
    }

    public static class EquipArmorGoal extends Goal {
        private final PiglinForgerServant forger;

        public EquipArmorGoal(PiglinForgerServant forger) {
            this.forger = forger;
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        @Nullable
        private ItemStack findArmorForSlot(EquipmentSlot slot) {
            return this.forger.itemsInInv(stack -> {
                if (stack.getItem() instanceof ArmorItem armor) {
                    return armor.getEquipmentSlot() == slot;
                }
                return false;
            }).stream().findFirst().orElse(null);
        }

        private boolean slotIsEmpty(LivingEntity entity, EquipmentSlot slot) {
            if (entity instanceof IServant servant && !servant.canWearArmorSlot(slot)) {
                return false;
            }
            return entity.getItemBySlot(slot).isEmpty();
        }

        @Nullable
        private AbstractPiglinServant findUnequippedAlly() {
            return this.forger.level().getEntitiesOfClass(AbstractPiglinServant.class, this.forger.getBoundingBox().inflate(16.0D),
                    ally -> ally != this.forger && ally.getTrueOwner() == this.forger.getTrueOwner() && ally.canWearArmor() && this.hasArmorForAlly(ally))
                    .stream().findFirst().orElse(null);
        }

        private boolean hasArmorForAlly(LivingEntity ally) {
            for (EquipmentSlot slot : armorSlots()) {
                if (this.slotIsEmpty(ally, slot) && this.findArmorForSlot(slot) != null) {
                    return true;
                }
            }
            return false;
        }

        private boolean forgerNeedsArmor() {
            for (EquipmentSlot slot : armorSlots()) {
                if (this.slotIsEmpty(this.forger, slot) && this.findArmorForSlot(slot) != null) {
                    return true;
                }
            }
            return false;
        }

        private static EquipmentSlot[] armorSlots() {
            return new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        }

        @Override
        public boolean canUse() {
            if (this.forger.getTarget() != null) {
                return false;
            }
            if (this.forger.isStaying()) {
                return false;
            }
            if (!(this.forger.level() instanceof ServerLevel)) {
                return false;
            }
            AbstractPiglinServant ally = this.findUnequippedAlly();
            LivingEntity target = ally != null ? ally : this.forger;
            if (target != this.forger && !this.forger.hasLineOfSight(target)) {
                return false;
            }
            return ally != null || this.forgerNeedsArmor();
        }

        @Override
        public boolean canContinueToUse() {
            AbstractPiglinServant ally = this.findUnequippedAlly();
            LivingEntity target = ally != null ? ally : this.forger;
            if (target != this.forger && !this.forger.hasLineOfSight(target)) {
                return false;
            }
            return ally != null || this.forgerNeedsArmor();
        }

        @Override
        public void tick() {
            AbstractPiglinServant ally = this.findUnequippedAlly();
            AbstractPiglinServant target = ally != null ? ally : this.forger;
            if (target != this.forger && !this.forger.isWithinDistance(target, 2.0D)) {
                this.forger.getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 0.75D);
            } else {
                this.forger.getNavigation().stop();
                for (EquipmentSlot slot : armorSlots()) {
                    if (this.slotIsEmpty(target, slot)) {
                        ItemStack armor = this.findArmorForSlot(slot);
                        if (armor != null) {
                            target.setItemSlot(slot, armor.copyAndClear());
                            target.setGuaranteedDrop(slot);
                            this.forger.getInventory().setChanged();
                            this.forger.level().playSound(null, target.blockPosition(), SoundEvents.ARMOR_EQUIP_GENERIC, this.forger.getSoundSource(), 1.0F, 1.0F);
                        }
                    }
                }
            }
        }
    }

    public static class EquipWeaponGoal extends Goal {
        private final PiglinForgerServant forger;

        public EquipWeaponGoal(PiglinForgerServant forger) {
            this.forger = forger;
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        @Nullable
        private ItemStack findWeaponForAlly(AbstractPiglinServant ally) {
            if (!(this.forger.level() instanceof ServerLevel serverLevel)) {
                return null;
            }
            return this.forger.itemsInInv(stack -> {
                if (!validWeapon(stack)) {
                    return false;
                }
                if (findSatisfiableWeaponRecipe(stack, serverLevel, this.forger.getInventory(), null) != null) {
                    return false;
                }
                if (!ally.acceptsWeapon(stack)) {
                    return false;
                }
                ItemStack current = ally.getMainHandItem();
                if (current.isEmpty()) {
                    return true;
                }
                if (current.getItem() instanceof HammerItem) {
                    return false;
                }
                if (current.isEnchanted()) {
                    return false;
                }
                if (current.getItem() instanceof BoneCudgelItem) {
                    return false;
                }
                if (stack.getItem() instanceof CrossbowItem) {
                    return !(current.getItem() instanceof CrossbowItem);
                }
                return isBetterTier(current, stack);
            }).stream().findFirst().orElse(null);
        }

        @Nullable
        private AbstractPiglinServant findAllyNeedingWeapon() {
            return this.forger.level().getEntitiesOfClass(AbstractPiglinServant.class, this.forger.getBoundingBox().inflate(16.0D),
                    ally -> ally != this.forger && ally.getTrueOwner() == this.forger.getTrueOwner() && ally.canHaveWeapon() && this.findWeaponForAlly(ally) != null)
                    .stream().findFirst().orElse(null);
        }

        @Override
        public boolean canUse() {
            if (this.forger.getTarget() != null) {
                return false;
            }
            if (this.forger.isStaying()) {
                return false;
            }
            if (!(this.forger.level() instanceof ServerLevel)) {
                return false;
            }
            return this.findAllyNeedingWeapon() != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.findAllyNeedingWeapon() != null;
        }

        @Override
        public void tick() {
            AbstractPiglinServant ally = this.findAllyNeedingWeapon();
            if (ally != null) {
                if (!this.forger.isWithinDistance(ally, 2.0D)) {
                    this.forger.getNavigation().moveTo(ally.getX(), ally.getY(), ally.getZ(), 0.75D);
                } else {
                    this.forger.getNavigation().stop();
                    ItemStack weapon = this.findWeaponForAlly(ally);
                    if (weapon != null) {
                        ItemStack oldWeapon = ally.getMainHandItem();
                        if (!oldWeapon.isEmpty() && this.forger.getInventory().canAddItem(oldWeapon)) {
                            this.forger.getInventory().addItem(oldWeapon.copy());
                        }
                        ally.setItemInHand(InteractionHand.MAIN_HAND, weapon.copyAndClear());
                        ally.setGuaranteedDrop(EquipmentSlot.MAINHAND);
                        this.forger.getInventory().setChanged();
                        this.forger.level().playSound(null, ally.blockPosition(), SoundEvents.ARMOR_EQUIP_GENERIC, this.forger.getSoundSource(), 1.0F, 1.0F);
                    }
                }
            }
        }
    }

    public static class RepairGolemGoal extends Goal {
        private final PiglinForgerServant forger;

        public RepairGolemGoal(PiglinForgerServant forger) {
            this.forger = forger;
            this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
        }

        @Nullable
        private ItemStack findPutty() {
            return this.forger.itemsInInv(stack -> stack.is(ModItems.REPAIR_PUTTY.get())).stream().findFirst().orElse(null);
        }

        @Nullable
        private Mob findGolemNeedingRepairs() {
            return this.forger.level().getEntitiesOfClass(Mob.class, this.forger.getBoundingBox().inflate(16.0D), this.predicate())
                    .stream().findFirst().orElse(null);
        }

        public Predicate<Mob> predicate() {
            return living -> {
                if (living.getType().is(ModTags.EntityTypes.GARMENT_HEAL)) {
                    return false;
                }
                if (living instanceof IGolem && living instanceof IServant servant) {
                    return servant.getTrueOwner() == this.forger.getTrueOwner()
                            && living.getHealth() < living.getMaxHealth()
                            && living.getTarget() == null;
                }
                return false;
            };
        }

        @Override
        public boolean canUse() {
            if (this.forger.getTarget() != null) {
                return false;
            }
            if (this.forger.isStaying()) {
                return false;
            }
            if (!(this.forger.level() instanceof ServerLevel)) {
                return false;
            }
            return this.findGolemNeedingRepairs() != null && this.findPutty() != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.findGolemNeedingRepairs() != null && this.findPutty() != null;
        }

        @Override
        public void tick() {
            Mob ally = this.findGolemNeedingRepairs();
            if (ally != null) {
                ItemStack itemStack = this.findPutty();
                if (itemStack != null) {
                    if (!this.forger.isWithinDistance(ally, (double) (ally.getBbWidth() + 1.0F))) {
                        this.forger.getNavigation().moveTo(ally.getX(), ally.getY(), ally.getZ(), 0.75D);
                    } else {
                        this.forger.getNavigation().stop();
                        ally.heal(25.0F);
                        float pitch = 1.0F + (ally.getRandom().nextFloat() - ally.getRandom().nextFloat()) * 0.2F;
                        ally.playSound(SoundEvents.IRON_GOLEM_REPAIR, 1.0F, pitch);
                        itemStack.shrink(1);
                        if (ally.level() instanceof ServerLevel serverLevel) {
                            for (int i = 0; i < 7; ++i) {
                                double d0 = ally.getRandom().nextGaussian() * 0.02D;
                                double d1 = ally.getRandom().nextGaussian() * 0.02D;
                                double d2 = ally.getRandom().nextGaussian() * 0.02D;
                                serverLevel.sendParticles(ModParticleTypes.HEAL_EFFECT.get(), ally.getRandomX(1.0D), ally.getRandomY() + 0.5D, ally.getRandomZ(1.0D), 0, d0, d1, d2, 0.5D);
                            }
                        }
                        this.forger.getInventory().setChanged();
                    }
                }
            }
        }
    }

    public static class RepairShieldGoal extends AbstractPiglinServant.ThrowItemGoal {
        public RepairShieldGoal(AbstractPiglinServant piglin) {
            super(piglin);
            this.predicate = itemStack -> itemStack.is(Items.GOLD_INGOT);
            this.targetPredicate = living -> living instanceof BastionGuardServant guard
                    && guard.getTrueOwner() == piglin.getTrueOwner()
                    && guard.getShieldHealth() < guard.getMaxShieldHealth()
                    && guard.getTarget() == null;
        }

        @Override
        public void tick() {
            if (this.target == null) {
                this.stop();
            }
            this.piglin.getLookControl().setLookAt(this.target, 10.0F, (float) this.piglin.getMaxHeadXRot());
            if (!this.piglin.itemsInInv(this.predicate).isEmpty()) {
                Optional<ItemStack> optional = this.piglin.itemsInInv(this.predicate).stream().findFirst();
                if (optional.isPresent()) {
                    ItemStack itemStack = optional.get();
                    if (!itemStack.isEmpty()) {
                        if (this.piglin.isWithinThrowingDistance(this.target)) {
                            this.piglin.getNavigation().stop();
                            ++this.throwTime;
                            if (this.throwTime > 20) {
                                if (this.target instanceof IShielded shielded) {
                                    shielded.repairShield(this.piglin, itemStack);
                                }
                                this.throwTime = 0;
                                if (this.target.level() instanceof ServerLevel serverLevel) {
                                    for (int i = 0; i < 7; ++i) {
                                        double d0 = this.target.getRandom().nextGaussian() * 0.02D;
                                        double d1 = this.target.getRandom().nextGaussian() * 0.02D;
                                        double d2 = this.target.getRandom().nextGaussian() * 0.02D;
                                        serverLevel.sendParticles(ModParticleTypes.HEAL_EFFECT.get(), this.target.getRandomX(1.0D), this.target.getRandomY() + 0.5D, this.target.getRandomZ(1.0D), 0, d0, d1, d2, 0.5D);
                                    }
                                }
                            }
                        } else {
                            this.piglin.getNavigation().moveTo(this.target, 0.6D);
                        }
                    } else {
                        this.stop();
                    }
                } else {
                    this.stop();
                }
            } else {
                this.stop();
            }
        }
    }

    public static class ForgeArmorGoal<T extends PiglinForgerServant> extends MobCraftingGoal<T> {
        private List<AbstractPiglinServant> cachedAllies = List.of();
        private int allyCheckCooldown = 0;

        public ForgeArmorGoal(T mob) {
            super(mob, 60, 0.75F);
        }

        private List<AbstractPiglinServant> getAllies() {
            if (--this.allyCheckCooldown <= 0) {
                this.cachedAllies = this.mob.level().getEntitiesOfClass(AbstractPiglinServant.class, this.mob.getBoundingBox().inflate(16.0D),
                        ally -> ally != this.mob && ally.getTrueOwner() == this.mob.getTrueOwner() && ally.canWearArmor());
                this.allyCheckCooldown = 60;
            }
            return this.cachedAllies;
        }

        @Override
        public boolean canStartCrafting() {
            return this.mob.level() instanceof ServerLevel serverLevel && this.findCraftableStack(serverLevel) != null;
        }

        private static EquipmentSlot[] armorSlots() {
            return new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        }

        @Nullable
        public ItemStack findCraftableStack(ServerLevel level) {
            SimpleContainer inv = this.mob.getInventory();
            for (EquipmentSlot slot : armorSlots()) {
                boolean forgerNeeds = this.mob.getItemBySlot(slot).isEmpty() && this.mob.itemsInInv(s -> {
                    if (s.getItem() instanceof ArmorItem a) {
                        return a.getEquipmentSlot() == slot;
                    }
                    return false;
                }).isEmpty();
                boolean allyNeeds = this.getAllies().stream().anyMatch(ally -> ally.getItemBySlot(slot).isEmpty() && this.mob.itemsInInv(s -> {
                    if (s.getItem() instanceof ArmorItem a) {
                        return a.getEquipmentSlot() == slot;
                    }
                    return false;
                }).isEmpty());
                if (forgerNeeds || allyNeeds) {
                    for (ItemStack stack : this.mob.itemsInInv(s -> !s.isEmpty())) {
                        CraftingRecipe recipe = findSatisfiableRecipe(stack, level, inv, slot);
                        if (recipe != null) {
                            int needed = (int) recipe.getIngredients().stream().filter(ing -> ing.test(stack)).count();
                            if (inv.countItem(stack.getItem()) >= needed) {
                                return stack;
                            }
                        }
                    }
                }
            }
            return null;
        }

        @Override
        public void onCraft(ServerLevel serverLevel) {
            SimpleContainer inv = this.mob.getInventory();
            List<AbstractPiglinServant> allies = this.mob.level().getEntitiesOfClass(AbstractPiglinServant.class,
                    this.mob.getBoundingBox().inflate(16.0D),
                    ally -> ally != this.mob && ally.getTrueOwner() == this.mob.getTrueOwner() && ally.canWearArmor());
            EquipmentSlot targetSlot = null;
            ItemStack source = null;
            outer:
            for (EquipmentSlot slot : armorSlots()) {
                boolean forgerNeeds = this.mob.getItemBySlot(slot).isEmpty() && this.mob.itemsInInv(s -> {
                    if (s.getItem() instanceof ArmorItem a) {
                        return a.getEquipmentSlot() == slot;
                    }
                    return false;
                }).isEmpty();
                boolean allyNeeds = allies.stream().anyMatch(ally -> ally.getItemBySlot(slot).isEmpty() && this.mob.itemsInInv(s -> {
                    if (s.getItem() instanceof ArmorItem a) {
                        return a.getEquipmentSlot() == slot;
                    }
                    return false;
                }).isEmpty());
                if (forgerNeeds || allyNeeds) {
                    for (ItemStack stack : this.mob.itemsInInv(s -> !s.isEmpty())) {
                        CraftingRecipe recipe = findSatisfiableRecipe(stack, serverLevel, inv, slot);
                        if (recipe != null) {
                            int needed = (int) recipe.getIngredients().stream().filter(ing -> ing.test(stack)).count();
                            if (inv.countItem(stack.getItem()) >= needed) {
                                targetSlot = slot;
                                source = stack;
                                break outer;
                            }
                        }
                    }
                }
            }
            if (source != null && targetSlot != null) {
                CraftingRecipe recipe = findSatisfiableRecipe(source, serverLevel, inv, targetSlot);
                if (recipe != null) {
                    this.mob.craft(inv, recipe, serverLevel, this.mob.blockPosition());
                }
            }
        }
    }

    public static class ForgeWeaponGoal<T extends PiglinForgerServant> extends MobCraftingGoal<T> {
        private List<AbstractPiglinServant> cachedAllies = List.of();
        private int allyCheckCooldown = 0;

        public ForgeWeaponGoal(T mob) {
            super(mob, 60, 0.75F);
        }

        private List<AbstractPiglinServant> getAllies() {
            if (--this.allyCheckCooldown <= 0) {
                this.cachedAllies = this.mob.level().getEntitiesOfClass(AbstractPiglinServant.class, this.mob.getBoundingBox().inflate(16.0D),
                        ally -> ally != this.mob && ally.getTrueOwner() == this.mob.getTrueOwner() && ally.canHaveWeapon());
                this.allyCheckCooldown = 60;
            }
            return this.cachedAllies;
        }

        @Override
        public boolean canStartCrafting() {
            return this.mob.level() instanceof ServerLevel serverLevel && this.findCraftableStack(serverLevel) != null;
        }

        private boolean allyNeedsWeapon(AbstractPiglinServant ally, ItemStack candidateResult) {
            if (!ally.acceptsWeapon(candidateResult)) {
                return false;
            }
            ItemStack current = ally.getMainHandItem();
            if (current.isEmpty()) {
                return true;
            }
            if (current.getItem() instanceof HammerItem) {
                return false;
            }
            if (current.isEnchanted()) {
                return false;
            }
            if (current.getItem() instanceof BoneCudgelItem) {
                return false;
            }
            if (candidateResult.getItem() instanceof CrossbowItem) {
                return !(current.getItem() instanceof CrossbowItem);
            }
            return isBetterTier(current, candidateResult);
        }

        @Nullable
        public ItemStack findCraftableStack(ServerLevel level) {
            SimpleContainer inv = this.mob.getInventory();
            List<AbstractPiglinServant> allies = this.getAllies();
            Predicate<ItemStack> filter = allies.isEmpty() ? null
                    : candidate -> allies.stream().anyMatch(ally -> ally.acceptsWeapon(candidate));
            for (ItemStack stack : this.mob.itemsInInv(s -> !s.isEmpty())) {
                CraftingRecipe recipe = findSatisfiableWeaponRecipe(stack, level, inv, filter);
                if (recipe != null) {
                    ItemStack result = recipe.getResultItem(level.registryAccess()).copy();
                    int needed = (int) recipe.getIngredients().stream().filter(ing -> ing.test(stack)).count();
                    if (inv.countItem(stack.getItem()) >= needed) {
                        boolean allyNeeds = allies.stream().anyMatch(ally ->
                                this.allyNeedsWeapon(ally, result)
                                        && ally.itemsInInv(s -> s.getItem() == result.getItem()).isEmpty());
                        if (allyNeeds) {
                            return stack;
                        }
                    }
                }
            }
            return null;
        }

        @Override
        public void onCraft(ServerLevel serverLevel) {
            SimpleContainer inv = this.mob.getInventory();
            List<AbstractPiglinServant> allies = this.mob.level().getEntitiesOfClass(AbstractPiglinServant.class,
                    this.mob.getBoundingBox().inflate(16.0D),
                    ally -> ally != this.mob && ally.getTrueOwner() == this.mob.getTrueOwner() && ally.canHaveWeapon());
            Predicate<ItemStack> filter = allies.isEmpty() ? null
                    : candidate -> allies.stream().anyMatch(ally -> ally.acceptsWeapon(candidate));
            for (ItemStack stack : this.mob.itemsInInv(s -> !s.isEmpty())) {
                CraftingRecipe recipe = findSatisfiableWeaponRecipe(stack, serverLevel, inv, filter);
                if (recipe != null) {
                    ItemStack result = recipe.getResultItem(serverLevel.registryAccess()).copy();
                    int needed = (int) recipe.getIngredients().stream().filter(ing -> ing.test(stack)).count();
                    if (inv.countItem(stack.getItem()) >= needed) {
                        boolean allyNeeds = allies.stream().anyMatch(ally ->
                                this.allyNeedsWeapon(ally, result)
                                        && ally.itemsInInv(s -> s.getItem() == result.getItem()).isEmpty());
                        if (allyNeeds) {
                            this.mob.craft(inv, recipe, serverLevel, this.mob.blockPosition());
                            return;
                        }
                    }
                }
            }
        }
    }

    public static class ForgePuttyGoal<T extends PiglinForgerServant> extends MobSingleCraftingGoal<T> {
        public ForgePuttyGoal(T mob) {
            super(mob, 60, 0.75F, predicate(mob), itemStack -> itemStack.is(ModItems.REPAIR_PUTTY.get()));
        }

        public static Predicate<LivingEntity> predicate(IOwned owned) {
            return living -> {
                if (living.getType().is(ModTags.EntityTypes.GARMENT_HEAL)) {
                    return false;
                }
                if (living instanceof IGolem && living instanceof IServant servant && living instanceof Mob mob) {
                    return servant.getTrueOwner() == owned.getTrueOwner()
                            && living.getHealth() < living.getMaxHealth()
                            && mob.getTarget() == null;
                }
                return false;
            };
        }

        @Override
        public CraftingRecipe getRecipe(ServerLevel serverLevel) {
            return getPuttyRecipe(serverLevel);
        }
    }

    public static class StoreSmeltedGoal extends PiglinStoreChestGoal<PiglinForgerServant> {
        public StoreSmeltedGoal(PiglinForgerServant piglin) {
            super(piglin);
            this.predicate = itemStack -> piglin.level() instanceof ServerLevel serverLevel
                    && isSmeltedMineral(itemStack, serverLevel)
                    && !this.isKeptStack(itemStack);
            this.chestPredicate = itemStack -> true;
        }

        public boolean isKeptStack(ItemStack itemStack) {
            if (itemStack.getCount() >= itemStack.getMaxStackSize()) {
                return false;
            }
            SimpleContainer inventory = this.piglin.getInventory();
            int selfIndex = indexOf(inventory, itemStack);
            for (int i = 0; i < inventory.getContainerSize(); ++i) {
                ItemStack other = inventory.getItem(i);
                if (other == itemStack || !ItemStack.isSameItemSameTags(other, itemStack)) {
                    continue;
                }
                if (other.getCount() < itemStack.getCount()
                        || other.getCount() == itemStack.getCount() && i < selfIndex) {
                    return false;
                }
            }
            return true;
        }

        private static int indexOf(Container inventory, ItemStack stack) {
            for (int i = 0; i < inventory.getContainerSize(); ++i) {
                if (inventory.getItem(i) == stack) {
                    return i;
                }
            }
            return -1;
        }

        @Override
        public boolean canUse() {
            if (emptySlots(this.piglin.getInventory()) > 0) {
                return false;
            }
            return super.canUse();
        }

        @Override
        protected boolean isValidTarget(LevelReader worldIn, BlockPos pos) {
            return pos != null && this.getChest(worldIn, pos) != null;
        }

        @Override
        public void chestInteract(Container container) {
            for (ItemStack itemStack : this.piglin.itemsInInv(this.predicate)) {
                insert(container, itemStack);
            }
            this.piglin.getInventory().setChanged();
            container.setChanged();
        }

        public static void insert(Container container, ItemStack itemStack) {
            int i;
            for (i = 0; i < container.getContainerSize() && !itemStack.isEmpty(); ++i) {
                ItemStack containerItem = container.getItem(i);
                if (containerItem.isEmpty() || !ItemStack.isSameItemSameTags(containerItem, itemStack)) {
                    continue;
                }
                int max = Math.min(container.getMaxStackSize(), containerItem.getMaxStackSize());
                int k = Math.min(itemStack.getCount(), max - containerItem.getCount());
                if (k <= 0) {
                    continue;
                }
                containerItem.grow(k);
                itemStack.shrink(k);
            }
            for (i = 0; i < container.getContainerSize() && !itemStack.isEmpty(); ++i) {
                if (!container.getItem(i).isEmpty() || !container.canPlaceItem(i, itemStack)) {
                    continue;
                }
                int k = Math.min(itemStack.getCount(), Math.min(container.getMaxStackSize(), itemStack.getMaxStackSize()));
                container.setItem(i, itemStack.split(k));
            }
        }
    }

    public static class SmeltingGoal<T extends PiglinForgerServant> extends MobFurnaceGoal<T> {
        public SmeltingGoal(T mob) {
            super(mob, 100, 0.75F);
        }

        @Override
        public boolean canStartFurnaceUsing() {
            if (this.mob.level() instanceof ServerLevel serverLevel) {
                return !this.mob.itemsInInv(itemStack -> this.canSmeltStack(itemStack, serverLevel)).isEmpty();
            }
            return false;
        }

        public boolean canSmeltStack(ItemStack itemStack, ServerLevel serverLevel) {
            if (!canBeSmelted(itemStack, serverLevel)) {
                return false;
            }
            if (itemStack.getCount() <= 1) {
                return true;
            }
            return this.mob.getInventory().canAddItem(smelt(itemStack.copyWithCount(1), serverLevel));
        }

        @Override
        public void onSmelt(ServerLevel serverLevel) {
            Optional<ItemStack> optional = this.mob.itemsInInv(itemStack -> this.canSmeltStack(itemStack, serverLevel)).stream().findFirst();
            if (optional.isPresent()) {
                ItemStack itemStack = smelt(optional.get().split(1), serverLevel);
                if (this.mob.getInventory().canAddItem(itemStack)) {
                    itemStack = this.mob.getInventory().addItem(itemStack);
                }
                if (!itemStack.isEmpty()) {
                    this.mob.spawnAtLocation(itemStack);
                }
            }
        }

        public static ItemStack smelt(ItemStack stack, ServerLevel level) {
            return level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SimpleContainer(new ItemStack[]{stack}), level)
                    .map(smeltingRecipe -> smeltingRecipe.getResultItem(level.registryAccess()))
                    .filter(itemStack -> !itemStack.isEmpty())
                    .map(itemStack -> {
                        ItemStack copy = itemStack.copy();
                        copy.setCount(stack.getCount() * itemStack.getCount());
                        return copy;
                    })
                    .orElse(stack);
        }
    }

    public static class LootOreGoal extends PiglinChestGoal<PiglinForgerServant> {
        public static final int MIN_FREE_SLOTS_FOR_INGREDIENTS = 4;

        public LootOreGoal(PiglinForgerServant piglin) {
            super(piglin);
            this.chestPredicate = itemStack -> {
                if (itemStack.isEmpty()) {
                    return false;
                }
                if (piglin.level() instanceof ServerLevel serverLevel) {
                    return canBeSmelted(itemStack, serverLevel) || isCraftingIngredient(itemStack, serverLevel);
                }
                return false;
            };
        }

        @Override
        public boolean hasItemInInv() {
            return true;
        }

        @Override
        public boolean canUse() {
            if (this.piglin.getChestPos() == null) {
                return false;
            }
            if (this.piglin.getBoundPos() != null && !this.piglin.isWithinGuard(this.piglin.getChestPos())) {
                return false;
            }
            if (this.piglin.getChestLevel() != this.piglin.level().dimension()) {
                return false;
            }
            if (!this.isChestRaidable(this.piglin.level(), this.piglin.getChestPos())) {
                return false;
            }
            if (this.piglin.level() instanceof ServerLevel serverLevel) {
                int craftableCount = this.piglin.itemsInInv(stack -> canBeSmelted(stack, serverLevel) || isCraftingIngredient(stack, serverLevel)).size();
                if (craftableCount >= 24) {
                    return false;
                }
                if (!this.hasAnythingToTake(serverLevel)) {
                    return false;
                }
            }
            return super.canUse();
        }

        public boolean hasAnythingToTake(ServerLevel serverLevel) {
            Container container = this.getChest(serverLevel, this.piglin.getChestPos());
            if (container != null) {
                for (ItemStack itemStack : this.getItems(container)) {
                    if (this.canTake(itemStack, serverLevel)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean canTake(ItemStack itemStack, ServerLevel serverLevel) {
            if (itemStack.isEmpty() || !this.piglin.getInventory().canAddItem(itemStack)) {
                return false;
            }
            if (canBeSmelted(itemStack, serverLevel)) {
                return true;
            }
            return emptySlots(this.piglin.getInventory()) >= MIN_FREE_SLOTS_FOR_INGREDIENTS;
        }

        @Override
        public void chestInteract(Container container) {
            if (this.piglin.level() instanceof ServerLevel serverLevel) {
                for (ItemStack itemStack : this.getItems(container)) {
                    if (!this.canTake(itemStack, serverLevel)) {
                        continue;
                    }
                    this.takeFromChest(container, itemStack, itemStack.getCount());
                }
            }
        }
    }

    public static class LootPuttyGoal extends PiglinChestGoal<PiglinForgerServant> {
        public LootPuttyGoal(PiglinForgerServant piglin) {
            super(piglin);
            this.chestPredicate = itemStack -> itemStack.is(ModItems.REPAIR_PUTTY.get());
        }

        @Override
        public boolean hasItemInInv() {
            return true;
        }

        @Override
        public boolean canUse() {
            if (this.piglin.getChestPos() == null) {
                return false;
            }
            if (this.piglin.getBoundPos() != null && !this.piglin.isWithinGuard(this.piglin.getChestPos())) {
                return false;
            }
            if (this.piglin.getChestLevel() != this.piglin.level().dimension()) {
                return false;
            }
            if (!this.isChestRaidable(this.piglin.level(), this.piglin.getChestPos())) {
                return false;
            }
            if (this.hasNoRoomForLoot()) {
                return false;
            }
            int getPutties = this.piglin.itemsInInv(stack -> stack.is(ModItems.REPAIR_PUTTY.get())).size();
            if (getPutties >= 24) {
                return false;
            }
            return super.canUse();
        }

        @Override
        public void chestInteract(Container container) {
            for (ItemStack itemStack : this.getItems(container)) {
                if (!this.piglin.getInventory().canAddItem(itemStack)) {
                    continue;
                }
                this.takeFromChest(container, itemStack, itemStack.getCount());
            }
        }
    }
}
