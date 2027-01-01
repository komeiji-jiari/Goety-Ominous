package com.qiuyue.goetyominous.client.render.lm;

import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.WarpedFungussusServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.WarpedFungussusServant;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class WarpedFungussusServantRenderer extends MobRenderer<WarpedFungussusServant, WarpedFungussusServantModel> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/warped_fungussus/warped_fungussus.png");
    private static final RenderType GLOW = RenderType.eyes(new ResourceLocation(
            "legendary_monsters", "textures/entity/warped_fungussus/glow.png"));

    public WarpedFungussusServantRenderer(EntityRendererProvider.Context context) {
        super(context, new WarpedFungussusServantModel(
                context.bakeLayer(ModEntityLayers.WARPED_FUNGUSSUS_SERVANT_LAYER)), 1.0F);
        this.addLayer(new EyesLayer<WarpedFungussusServant, WarpedFungussusServantModel>(this) {
            @Override
            public RenderType renderType() {
                return GLOW;
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(WarpedFungussusServant entity) {
        return TEXTURE;
    }
}
