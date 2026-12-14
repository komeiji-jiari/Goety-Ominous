package com.qiuyue.goetyominous.client.render.projectile;

import com.Polarice3.Goety.client.render.AbstractFungusRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.common.entities.projectile.CrimsonEggBomb;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class CrimsonEggBombRenderer extends AbstractFungusRenderer<CrimsonEggBomb> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation("goety", "textures/entity/projectiles/pyroclast.png");

    public CrimsonEggBombRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected void scale(CrimsonEggBomb entity, PoseStack poseStack, float partialTicks) {
        poseStack.scale(2.0F, 2.0F, 2.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(CrimsonEggBomb entity) {
        return TEXTURE;
    }
}
