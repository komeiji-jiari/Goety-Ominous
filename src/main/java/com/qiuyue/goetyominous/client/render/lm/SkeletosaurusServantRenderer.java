package com.qiuyue.goetyominous.client.render.lm;

import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.SkeletosaurusServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.SkeletosaurusServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class SkeletosaurusServantRenderer extends MobRenderer<SkeletosaurusServant, SkeletosaurusServantModel<SkeletosaurusServant>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/skeletosaurus_new5.png");

    public SkeletosaurusServantRenderer(EntityRendererProvider.Context context) {
        super(context, new SkeletosaurusServantModel<>(
                context.bakeLayer(ModEntityLayers.SKELETOSAURUS_SERVANT_LAYER)), 2.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(SkeletosaurusServant entity) {
        return TEXTURE;
    }
}
