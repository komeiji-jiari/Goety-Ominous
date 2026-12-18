package com.qiuyue.goetyominous.common.entities.ally.illager;

import com.Polarice3.Goety.common.entities.ally.illager.AbstractIllagerServant;
import com.Polarice3.Goety.common.entities.ally.undead.skeleton.AbstractSkeletonServant;
import com.Polarice3.Goety.common.entities.ally.undead.skeleton.SkeletonPillagerServant;
import com.Polarice3.Goety.config.AttributesConfig;
import com.Polarice3.Goety.utils.MobUtil;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.Map;

public class SkeletonConquillagerServant extends SkeletonPillagerServant {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/illager/skeleton_conquillager.png");

    public SkeletonConquillagerServant(EntityType<? extends AbstractSkeletonServant> type, Level level) {
        super(type, level);
        this.xpReward = 20;
    }

    public static AttributeSupplier.Builder setCustomAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.MAX_HEALTH, AttributesConfig.ConquillagerHealth.get())
                .add(Attributes.ARMOR, AttributesConfig.ConquillagerArmor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D);
    }

    @Override
    public void setConfigurableAttributes() {
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.MAX_HEALTH),
                AttributesConfig.ConquillagerHealth.get());
        MobUtil.setBaseAttributes(this.getAttribute(Attributes.ARMOR), AttributesConfig.ConquillagerArmor.get());
    }

    public ResourceLocation getResourceLocation() {
        return TEXTURE;
    }

    @Override
    protected boolean isSunSensitive() {
        return false;
    }

    @Override
    public EntityType<?> getVariant(Level level, BlockPos blockPos) {
        return ModEntityTypes.SKELETON_CONQUILLAGER_SERVANT.get();
    }

    @Override
    public EntityType<?> getVariant(@Nullable Player player, Level level, BlockPos blockPos) {
        return ModEntityTypes.SKELETON_CONQUILLAGER_SERVANT.get();
    }

    public AbstractIllagerServant.IllagerServantArmPose getArmPose() {
        if (this.isChargingCrossbow()) {
            return AbstractIllagerServant.IllagerServantArmPose.CROSSBOW_CHARGE;
        } else if (this.isAggressive() && this.isHolding(item -> item.getItem() instanceof CrossbowItem)) {
            return AbstractIllagerServant.IllagerServantArmPose.CROSSBOW_HOLD;
        } else {
            return this.isAggressive() ? AbstractIllagerServant.IllagerServantArmPose.ATTACKING
                    : AbstractIllagerServant.IllagerServantArmPose.NEUTRAL;
        }
    }

    @Override
    protected void enchantSpawnedWeapon(RandomSource randomsource, float p_241844_1_) {
        super.enchantSpawnedWeapon(randomsource, p_241844_1_);
        ItemStack itemstack = this.getMainHandItem();
        if (itemstack.getItem() == Items.CROSSBOW) {
            Map<Enchantment, Integer> map = EnchantmentHelper.getEnchantments(itemstack);
            map.putIfAbsent(Enchantments.PIERCING, 4);
            EnchantmentHelper.setEnchantments(map, itemstack);
            this.setItemSlot(EquipmentSlot.MAINHAND, itemstack);
        }
    }

    @Override
    public ItemStack getProjectile(ItemStack shootable) {
        int difficulty = this.level().getCurrentDifficultyAt(this.blockPosition()).getDifficulty().getId();
        return MobUtil.createFirework(difficulty * 2, DyeColor.values());
    }

}
