package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.HowlingBehemothModel;
import com.qiuyue.goetyominous.common.entities.hostile.HowlingBehemoth;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HowlingBehemothRenderer extends MobRenderer<HowlingBehemoth, HowlingBehemothModel<HowlingBehemoth>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/howling_behemoth/howling_behemoth.png");

    public HowlingBehemothRenderer(EntityRendererProvider.Context context) {
        super(context, new HowlingBehemothModel<>(context.bakeLayer(HowlingBehemothModel.LAYER_LOCATION)), 2.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(HowlingBehemoth entity) {
        return TEXTURE;
    }
}
