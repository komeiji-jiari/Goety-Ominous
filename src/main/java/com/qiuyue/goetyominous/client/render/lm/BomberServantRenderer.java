package com.qiuyue.goetyominous.client.render.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.BomberServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.BomberServant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class BomberServantRenderer extends MobRenderer<BomberServant, BomberServantModel> {

    private static final ResourceLocation BOMBER_SERVANT_TEXTURE =
            new ResourceLocation("legendary_monsters", "textures/entity/bomber_dune.png");

    public BomberServantRenderer(EntityRendererProvider.Context context) {
        super(context, new BomberServantModel(context.bakeLayer(ModEntityLayers.BOMBER_SERVANT_LAYER)), 1.0F);
    }

    @Override
    protected void scale(BomberServant entity, PoseStack poseStack, float partialTickTime) {
        float f = entity.getSwelling(partialTickTime);
        float f1 = 1.0F + Mth.sin(f * 100.0F) * f * 0.01F;
        f = Mth.clamp(f, 0.0F, 1.0F);
        f *= f;
        f *= f;
        float f2 = (1.0F + f * 0.4F) * f1;
        float f3 = (1.0F + f * 0.1F) / f1;
        poseStack.scale(f2, f3, f2);
    }

    @Override
    protected float getWhiteOverlayProgress(BomberServant entity, float partialTicks) {
        float f = entity.getSwelling(partialTicks);
        return (int) (f * 5.0F) % 2 == 0 ? 0.0F : Mth.clamp(f, 0.5F, 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(BomberServant entity) {
        return BOMBER_SERVANT_TEXTURE;
    }
}
