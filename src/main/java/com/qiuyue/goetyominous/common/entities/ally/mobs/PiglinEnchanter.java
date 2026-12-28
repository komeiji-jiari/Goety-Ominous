package com.qiuyue.goetyominous.common.entities.ally.mobs;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import com.qiuyue.goetyominous.config.AttributesConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.ForgeEventFactory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PiglinEnchanter extends PiglinForgerServant {

    private static final int MAX_BOOKS = 10;
    private final List<ItemStack> enchantedBooks = new ArrayList<>();

    public PiglinEnchanter(EntityType<? extends AbstractPiglinServant> type, Level level) {
        super(type, level);
        this.refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        EntityDimensions base = this.getType().getDimensions();
        return EntityDimensions.scalable(base.width * 1.25F, base.height * 1.25F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, AttributesConfig.PiglinForgerHealth.get() * 1.25D)
                .add(Attributes.ARMOR, AttributesConfig.PiglinForgerArmor.get())
                .add(Attributes.ARMOR_TOUGHNESS, AttributesConfig.PiglinForgerArmorToughness.get())
                .add(Attributes.FOLLOW_RANGE, AttributesConfig.PiglinForgerFollowRange.get())
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ATTACK_DAMAGE, AttributesConfig.PiglinForgerDamage.get() * 1.2D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH), AttributesConfig.PiglinForgerHealth.get() * 1.25D);
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.PiglinForgerArmor.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR_TOUGHNESS), AttributesConfig.PiglinForgerArmorToughness.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.FOLLOW_RANGE), AttributesConfig.PiglinForgerFollowRange.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ATTACK_DAMAGE), AttributesConfig.PiglinForgerDamage.get() * 1.2D);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        ListTag list = new ListTag();
        for (ItemStack stack : this.enchantedBooks) {
            list.add(stack.save(new CompoundTag()));
        }
        compound.put("EnchantedBooks", list);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.enchantedBooks.clear();
        ListTag list = compound.getList("EnchantedBooks", 10);
        for (int i = 0; i < list.size() && this.enchantedBooks.size() < MAX_BOOKS; ++i) {
            ItemStack stack = ItemStack.of(list.getCompound(i));
            if (!stack.isEmpty()) {
                this.enchantedBooks.add(stack);
            }
        }
    }

    @Override
    public void onConversion(Entity originalEntity) {
        super.onConversion(originalEntity);
        if (originalEntity instanceof AbstractPiglinServant old && old.isImmune()) {
            this.setImmune(true);
        }
    }

    @Override
    protected EntityType<? extends Mob> getConversionTarget() {
        return ModEntityTypes.ZPIGLIN_ENCHANTER.get();
    }

    @Override
    protected EntityType<? extends Mob> getZombieVariantType() {
        return ModEntityTypes.ZPIGLIN_ENCHANTER.get();
    }

    @Override
    protected void finishConversion(ServerLevel serverLevel) {
        this.dropAllInventory();
        ZPiglinEnchanter zombified = new ZPiglinEnchanter(
                ModEntityTypes.ZPIGLIN_ENCHANTER.get(), serverLevel);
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

    @Override
    public void dropAllInventory() {
        super.dropAllInventory();
        for (ItemStack book : this.enchantedBooks) {
            if (!book.isEmpty()) {
                this.spawnAtLocation(book);
            }
        }
        this.enchantedBooks.clear();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (player == this.getTrueOwner()) {
            if (itemStack.is(Items.ENCHANTED_BOOK)) {
                if (this.level().isClientSide) {
                    return InteractionResult.SUCCESS;
                }
                if (this.acceptBook(player, itemStack.copyWithCount(1))) {
                    if (!player.getAbilities().instabuild) {
                        itemStack.shrink(1);
                    }
                    this.playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 1.0F, 1.0F);
                    return InteractionResult.SUCCESS;
                }
                this.playSound(SoundEvents.PIGLIN_BRUTE_ANGRY, 1.0F, 1.0F);
                return super.mobInteract(player, hand);
            }
            if (itemStack.is(Items.STICK)) {
                if (this.level().isClientSide) {
                    return InteractionResult.SUCCESS;
                }
                if (!this.enchantedBooks.isEmpty()) {
                    ItemStack book = this.enchantedBooks.remove(this.enchantedBooks.size() - 1);
                    this.giveBook(player, book);
                    this.playSound(SoundEvents.ITEM_PICKUP, 1.0F, 1.0F);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return super.mobInteract(player, hand);
    }

    private void giveBook(Player player, ItemStack book) {
        if (!player.getInventory().add(book)) {
            player.drop(book, false);
        }
    }

    private boolean acceptBook(Player player, ItemStack book) {
        Map<Enchantment, Integer> incoming = EnchantmentHelper.getEnchantments(book);
        if (incoming.isEmpty()) {
            return false;
        }
        Map<Enchantment, Integer> effective = this.getEffectiveEnchantments();
        boolean better = false;
        for (Map.Entry<Enchantment, Integer> entry : incoming.entrySet()) {
            if (entry.getValue() > effective.getOrDefault(entry.getKey(), 0)) {
                better = true;
                break;
            }
        }
        if (!better) {
            return false;
        }
        if (this.enchantedBooks.size() >= MAX_BOOKS) {
            this.giveBook(player, this.enchantedBooks.remove(0));
        }
        this.enchantedBooks.add(book);
        return true;
    }

    private Map<Enchantment, Integer> getEffectiveEnchantments() {
        Map<Enchantment, Integer> merged = new LinkedHashMap<>();
        for (ItemStack book : this.enchantedBooks) {
            for (Map.Entry<Enchantment, Integer> entry : EnchantmentHelper.getEnchantments(book).entrySet()) {
                merged.merge(entry.getKey(), entry.getValue(), Math::max);
            }
        }
        return merged;
    }

    @Override
    protected ItemStack enchantCrafted(ItemStack result) {
        for (Map.Entry<Enchantment, Integer> entry : this.getEffectiveEnchantments().entrySet()) {
            Enchantment enchantment = entry.getKey();
            if (!enchantment.canEnchant(result)) {
                continue;
            }
            if (!EnchantmentHelper.isEnchantmentCompatible(EnchantmentHelper.getEnchantments(result).keySet(), enchantment)) {
                continue;
            }
            result.enchant(enchantment, entry.getValue());
        }
        return result;
    }

    @Override
    protected ColorUtil getSmashParticleColor(ServerLevel serverLevel, BlockPos blockPos) {
        return new ColorUtil(0xA855F7);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        if (this.getTrueOwner() == null) {
            return super.doHurtTarget(target);
        }
        return splitHurtTarget(this, target);
    }

    public static boolean splitHurtTarget(Summoned attacker, Entity target) {
        float total = (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float knockback = (float) attacker.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
        if (target instanceof LivingEntity living) {
            total += EnchantmentHelper.getDamageBonus(attacker.getMainHandItem(), living.getMobType());
            knockback += (float) EnchantmentHelper.getKnockbackBonus(attacker);
        }
        int fire = EnchantmentHelper.getFireAspect(attacker);
        if (fire > 0) {
            target.setSecondsOnFire(fire * 4);
        }
        float physical = total * 0.7F;
        float magic = total * 0.3F;
        boolean flag = target.hurt(attacker.getServantAttack(), physical);
        if (flag) {
            if (knockback > 0.0F && target instanceof LivingEntity living) {
                living.knockback((double) (knockback * 0.5F),
                        (double) Mth.sin(attacker.getYRot() * ((float) Math.PI / 180F)),
                        (double) (-Mth.cos(attacker.getYRot() * ((float) Math.PI / 180F))));
                attacker.setDeltaMovement(attacker.getDeltaMovement().multiply(0.6D, 1.0D, 0.6D));
            }
            if (target instanceof Player player) {
                attacker.maybeDisableShield(player, attacker.getMainHandItem(),
                        player.isUsingItem() ? player.getUseItem() : ItemStack.EMPTY);
            }
            attacker.doEnchantDamageEffects(attacker, target);
            if (magic > 0.0F) {
                int invulnerable = target.invulnerableTime;
                target.invulnerableTime = 0;
                target.hurt(attacker.damageSources().indirectMagic(attacker, attacker.getTrueOwner()), magic);
                target.invulnerableTime = invulnerable;
            }
            attacker.setLastHurtMob(target);
        }
        return flag;
    }
}
