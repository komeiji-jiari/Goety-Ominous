package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.layer.KillerBunnyGlowLayer;
import com.qiuyue.goetyominous.client.render.model.KillerBunnyModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.KillerBunnyServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class KillerBunnyServantRenderer
        extends MobRenderer<KillerBunnyServant, KillerBunnyModel> {
    private static final ResourceLocation KILLER_BUNNY_TEXTURE =
            new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/killer_bunny.png");
    private static final ResourceLocation KILLER_BUNNY_BABY_TEXTURE =
            new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/killer_bunny_baby.png");

    public KillerBunnyServantRenderer(EntityRendererProvider.Context context) {
        super(context,
                new KillerBunnyModel(context.bakeLayer(ModModelLayers.KILLER_BUNNY_SERVANT),
                        context.bakeLayer(ModModelLayers.KILLER_BUNNY_SERVANT_BABY)), 0.3F);
        this.addLayer(new KillerBunnyGlowLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(KillerBunnyServant entity) {
        return entity.isBaby() ? KILLER_BUNNY_BABY_TEXTURE : KILLER_BUNNY_TEXTURE;
    }
}
