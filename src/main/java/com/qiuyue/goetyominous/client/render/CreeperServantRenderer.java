package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.layer.CreeperServantChargeLayer;
import com.qiuyue.goetyominous.client.render.model.CreeperServantModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CreeperServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CreeperServantRenderer extends MobRenderer<CreeperServant, CreeperServantModel> {
    private static final ResourceLocation CREEPER_LOCATION = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/creeper_servant.png");

    public CreeperServantRenderer(EntityRendererProvider.Context context) {
        super(context, new CreeperServantModel(context.bakeLayer(ModModelLayers.CREEPER_SERVANT)), 0.5F);
        this.addLayer(new CreeperServantChargeLayer(this, context.getModelSet()));
    }

    @Override
    protected float getWhiteOverlayProgress(CreeperServant creeper, float partialTick) {
        float f = creeper.getSwelling(partialTick);
        return (int) (f * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(f, 0.5F, 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(CreeperServant entity) {
        return CREEPER_LOCATION;
    }
}
