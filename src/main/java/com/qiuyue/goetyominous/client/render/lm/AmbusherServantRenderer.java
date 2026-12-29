package com.qiuyue.goetyominous.client.render.lm;

import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.AmbusherServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.AmbusherServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class AmbusherServantRenderer extends MobRenderer<AmbusherServant, AmbusherServantModel> {

    private static final ResourceLocation AMBUSHER_SERVANT_TEXTURE =
            new ResourceLocation("legendary_monsters", "textures/entity/ambusher_new.png");

    public AmbusherServantRenderer(EntityRendererProvider.Context context) {
        super(context, new AmbusherServantModel(context.bakeLayer(ModEntityLayers.AMBUSHER_SERVANT_LAYER)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(AmbusherServant entity) {
        return AMBUSHER_SERVANT_TEXTURE;
    }
}
