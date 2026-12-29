package com.qiuyue.goetyominous.client.render.lm;

import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.SpikebugServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.SpikebugServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SpikebugServantRenderer extends MobRenderer<SpikebugServant, SpikebugServantModel> {

    private static final ResourceLocation SPIKY_BUG_SERVANT_TEXTURE =
            new ResourceLocation("legendary_monsters", "textures/entity/spiky_worm.png");

    public SpikebugServantRenderer(EntityRendererProvider.Context context) {
        super(context, new SpikebugServantModel(context.bakeLayer(ModEntityLayers.SPIKY_BUG_SERVANT_LAYER)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(SpikebugServant entity) {
        return SPIKY_BUG_SERVANT_TEXTURE;
    }
}
