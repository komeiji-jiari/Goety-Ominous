package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.layer.DarkLlamaServantDecorLayer;
import com.qiuyue.goetyominous.client.render.model.DarkLlamaServantModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.DarkLlamaServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DarkLlamaServantRenderer
        extends MobRenderer<DarkLlamaServant, DarkLlamaServantModel<DarkLlamaServant>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/black_llama.png");

    public DarkLlamaServantRenderer(EntityRendererProvider.Context context) {
        super(context,
                new DarkLlamaServantModel<>(context.bakeLayer(ModModelLayers.DARK_LLAMA_SERVANT)), 0.7F);
        this.addLayer(new DarkLlamaServantDecorLayer(this, context.getModelSet()));
    }

    @Override
    public ResourceLocation getTextureLocation(DarkLlamaServant entity) {
        return TEXTURE;
    }
}
