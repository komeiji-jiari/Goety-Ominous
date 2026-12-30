package com.qiuyue.goetyominous.client.render.layer;

import com.qiuyue.goetyominous.client.render.ModModelLayers;
import com.qiuyue.goetyominous.client.render.model.CreeperServantModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CreeperServant;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EnergySwirlLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CreeperServantChargeLayer extends EnergySwirlLayer<CreeperServant, CreeperServantModel> {
    private static final ResourceLocation POWER_LOCATION = new ResourceLocation("textures/entity/creeper/creeper_armor.png");
    private final CreeperServantModel model;

    public CreeperServantChargeLayer(RenderLayerParent<CreeperServant, CreeperServantModel> parent, EntityModelSet modelSet) {
        super(parent);
        this.model = new CreeperServantModel(modelSet.bakeLayer(ModModelLayers.CREEPER_SERVANT_CHARGED));
    }

    @Override
    protected float xOffset(float tick) {
        return tick * 0.01F;
    }

    @Override
    protected ResourceLocation getTextureLocation() {
        return POWER_LOCATION;
    }

    @Override
    protected EntityModel<CreeperServant> model() {
        return this.model;
    }
}
