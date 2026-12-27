package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.layer.PiglinBannerHeadLayer;
import com.qiuyue.goetyominous.client.render.model.PiglinForgerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ZPiglinForgerRenderer extends LivingEntityRenderer<Mob, PiglinForgerModel<Mob>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/piglin/zpiglin_forger.png");

    public ZPiglinForgerRenderer(EntityRendererProvider.Context context) {
        super(context, new PiglinForgerModel<>(context.bakeLayer(PiglinForgerModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new PiglinBannerHeadLayer<>(this, context));
    }

    @Override
    public ResourceLocation getTextureLocation(Mob entity) {
        return TEXTURE;
    }

    @Override
    protected boolean shouldShowName(Mob entity) {
        return false;
    }
}
