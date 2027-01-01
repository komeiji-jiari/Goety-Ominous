package com.qiuyue.goetyominous.client.render.lm;

import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.LavaEaterServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.LavaEaterServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class LavaEaterServantRenderer extends MobRenderer<LavaEaterServant, LavaEaterServantModel<LavaEaterServant>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/lava_eater.png");

    public LavaEaterServantRenderer(EntityRendererProvider.Context context) {
        super(context, new LavaEaterServantModel<>(
                context.bakeLayer(ModEntityLayers.LAVA_EATER_SERVANT_LAYER)), 1.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(LavaEaterServant entity) {
        return TEXTURE;
    }
}
