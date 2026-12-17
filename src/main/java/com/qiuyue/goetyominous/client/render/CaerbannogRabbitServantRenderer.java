package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.client.render.model.CaerbannogRabbitModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.CaerbannogRabbitServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CaerbannogRabbitServantRenderer
        extends MobRenderer<CaerbannogRabbitServant, CaerbannogRabbitModel> {
    private static final ResourceLocation CAERBANNOG_RABBIT_TEXTURE =
            new ResourceLocation("textures/entity/rabbit/caerbannog.png");

    public CaerbannogRabbitServantRenderer(EntityRendererProvider.Context context) {
        super(context,
                new CaerbannogRabbitModel(context.bakeLayer(ModModelLayers.CAERBANNOG_RABBIT_SERVANT)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(CaerbannogRabbitServant entity) {
        return CAERBANNOG_RABBIT_TEXTURE;
    }
}
