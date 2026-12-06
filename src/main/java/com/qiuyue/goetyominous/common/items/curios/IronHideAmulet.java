package com.qiuyue.goetyominous.common.items.curios;

import com.Polarice3.Goety.Goety;
import com.Polarice3.Goety.api.items.curios.IActivatable;
import com.Polarice3.Goety.api.items.magic.IMobCharm;
import com.Polarice3.Goety.api.items.magic.ISoulContainer;
import com.Polarice3.Goety.api.items.magic.ISpellHolder;
import com.Polarice3.Goety.api.magic.ISpell;
import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.common.enchantments.ModEnchantments;
import com.Polarice3.Goety.common.magic.ModSpells;
import com.Polarice3.Goety.init.ModKeybindings;
import com.Polarice3.Goety.init.ModSounds;
import com.Polarice3.Goety.utils.MathHelper;
import com.Polarice3.Goety.utils.SEHelper;
import com.Polarice3.Goety.utils.WandUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import javax.annotation.Nullable;
import java.util.List;

public class IronHideAmulet extends Item implements ICurioItem, ISoulContainer, IActivatable, IMobCharm, ISpellHolder {

    public IronHideAmulet() {
        super(new Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    }

    @Override
    public ISpell getSpell() {
        return ModSpells.IRON_HIDE;
    }

    @Override
    public int getMaxSouls() {
        return this.getSpell().defaultSoulCost() * 6;
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return stack.getCount() == 1;
    }

    @Override
    public int getEnchantmentValue() {
        return 15;
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return this.getSpell().acceptedEnchantments().contains(enchantment);
    }

    public int getSoulCost(LivingEntity livingEntity) {
        return WandUtil.getSoulUse(livingEntity, this.getDefaultInstance(),
                this.getSpell().soulCost(livingEntity, ItemStack.EMPTY));
    }

    @Override
    public void charmTick(ItemStack itemStack) {
        IMobCharm.super.charmTick(itemStack);
        this.setTagTick(itemStack);
    }

    @Override
    public void activate(Level level, Player player, ItemStack itemStack) {
        if (SEHelper.isOnCooldown(player, itemStack)) {
            return;
        }
        int soulCost = this.getSoulCost(player);
        if (!SEHelper.getSoulsAmount(player, soulCost) || !(level instanceof ServerLevel serverLevel)) {
            return;
        }
        this.mobUse(serverLevel, player, itemStack);
        if (!player.getAbilities().instabuild) {
            SEHelper.decreaseSouls(player, soulCost);
            SEHelper.sendSEUpdatePacket(player);
        }
    }

    @Override
    public boolean mobShouldUse(ServerLevel serverLevel, LivingEntity livingEntity, ItemStack itemStack) {
        return ISoulContainer.currentSouls(itemStack) >= this.getSoulCost(livingEntity)
                && !livingEntity.hasEffect(GoetyEffects.IRON_HIDE.get())
                && IMobCharm.isNotOnCoolDown(itemStack)
                && livingEntity instanceof Mob mob
                && mob.getTarget() != null
                && mob.getTarget().isAlive();
    }

    @Override
    public void mobUse(ServerLevel serverLevel, LivingEntity livingEntity, ItemStack itemStack) {
        this.cast(serverLevel, livingEntity, itemStack);
        if (livingEntity instanceof Player player) {
            SEHelper.addSpellCooldown(player, this.getSpell(), this.getSpell().spellCooldown(livingEntity));
        } else {
            ISoulContainer.decreaseSouls(itemStack, this.getSoulCost(livingEntity));
            IMobCharm.setCoolDown(itemStack, this.getSpell().spellCooldown(livingEntity));
        }
    }

    private void cast(ServerLevel serverLevel, LivingEntity caster, ItemStack itemStack) {
        int potency = WandUtil.getPotencyItemLevel(itemStack);
        int minutes = 1 + itemStack.getEnchantmentLevel(ModEnchantments.DURATION.get());
        caster.addEffect(new MobEffectInstance(GoetyEffects.IRON_HIDE.get(),
                MathHelper.minutesToTicks(minutes), potency, false, false, true));
        serverLevel.playSound(null, caster.getX(), caster.getY(), caster.getZ(),
                ModSounds.IRON_HIDE.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!SEHelper.isOnCooldown(player, itemStack)) {
            int soulCost = this.getSoulCost(player);
            if (SEHelper.getSoulsAmount(player, soulCost)) {
                if (level instanceof ServerLevel serverLevel) {
                    this.mobUse(serverLevel, player, itemStack);
                    if (!player.getAbilities().instabuild) {
                        SEHelper.decreaseSouls(player, soulCost);
                        SEHelper.sendSEUpdatePacket(player);
                    }
                }
                return InteractionResultHolder.success(itemStack);
            }
        }
        return super.use(level, player, hand);
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return false;
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return oldStack.getItem() != newStack.getItem();
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);

        tooltip.add(Component.translatable("info.goetyominous.iron_hide_amulet",
                ModKeybindings.useCurios().getTranslatedKeyMessage().getString()).withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.translatable("info.goety.soul_healer.give").withStyle(ChatFormatting.DARK_PURPLE));
        tooltip.add(Component.empty());

        Player player = Goety.PROXY.getPlayer();
        if (player != null) {
            tooltip.add(Component.translatable("info.goety.wand.cost", this.getSoulCost(player)));
            tooltip.add(Component.translatable("info.goety.wand.coolDown",
                    (float) this.getSpell().spellCooldown(player) / 20.0F));
        }
    }
}
