package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.LavaChickenModel;
import com.qiuyue.goetyominous.common.entities.hostile.LavaChickenEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class LavaChickenRenderer extends MobRenderer<LavaChickenEntity, LavaChickenModel<LavaChickenEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/lava_chicken.png");

    public LavaChickenRenderer(EntityRendererProvider.Context context) {
        super(context, new LavaChickenModel<>(context.bakeLayer(LavaChickenModel.LAYER_LOCATION)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(LavaChickenEntity entity) {
        return TEXTURE;
    }

    @Override
    protected float getBob(LavaChickenEntity entity, float partialTicks) {
        float flap = Mth.lerp(partialTicks, entity.oFlap, entity.flap);
        float flapSpeed = Mth.lerp(partialTicks, entity.oFlapSpeed, entity.flapSpeed);
        return (Mth.sin(flap) + 1.0F) * flapSpeed;
    }
}
