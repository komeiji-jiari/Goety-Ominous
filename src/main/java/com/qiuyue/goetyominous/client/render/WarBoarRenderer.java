package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.WarBoarModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WarBoar;
import com.qiuyue.goetyominous.common.items.BoarArmorItem;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class WarBoarRenderer<T extends Mob> extends MobRenderer<T, WarBoarModel<T>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/warboar/warboar.png");
    private static final ResourceLocation SADDLE_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/warboar/warboar_saddle.png");

    public WarBoarRenderer(EntityRendererProvider.Context context) {
        super(context, new WarBoarModel<>(context.bakeLayer(WarBoarModel.LAYER_LOCATION)), 1.0F);
    }

    @Override
    protected boolean isShaking(T entity) {
        return super.isShaking(entity) || (entity instanceof WarBoar boar && boar.isConverting());
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        if (entity instanceof WarBoar boar) {
            ItemStack armor = boar.getArmor();
            if (armor.getItem() instanceof BoarArmorItem item) {
                return item.getEntityTexture(boar.hasSaddle());
            }
            if (boar.hasSaddle()) {
                return SADDLE_TEXTURE;
            }
        }
        return TEXTURE;
    }
}
