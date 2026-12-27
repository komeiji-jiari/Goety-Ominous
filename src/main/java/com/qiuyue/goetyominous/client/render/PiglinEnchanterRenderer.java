package com.qiuyue.goetyominous.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.layer.PiglinBannerHeadLayer;
import com.qiuyue.goetyominous.client.render.model.PiglinForgerModel;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractPiglinServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class PiglinEnchanterRenderer extends LivingEntityRenderer<Mob, PiglinForgerModel<Mob>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/piglin/piglin_enchanter.png");
    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/piglin/piglin_enchanter_glow.png");

    public PiglinEnchanterRenderer(EntityRendererProvider.Context context) {
        super(context, new PiglinForgerModel<>(context.bakeLayer(PiglinForgerModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new PiglinEnchanterGlowLayer(this, GLOW));
        this.addLayer(new PiglinBannerHeadLayer<>(this, context));
    }

    @Override
    protected boolean isShaking(Mob entity) {
        return super.isShaking(entity)
                || entity instanceof AbstractPiglinServant servant && servant.isConverting();
    }

    @Override
    protected void scale(Mob entity, PoseStack poseStack, float partialTicks) {
        poseStack.scale(1.3333F, 1.3333F, 1.3333F);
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
