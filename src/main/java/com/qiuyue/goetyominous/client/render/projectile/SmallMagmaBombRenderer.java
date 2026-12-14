package com.qiuyue.goetyominous.client.render.projectile;

import com.Polarice3.Goety.client.render.AbstractFungusRenderer;
import com.qiuyue.goetyominous.common.entities.projectile.SmallMagmaBomb;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SmallMagmaBombRenderer extends AbstractFungusRenderer<SmallMagmaBomb> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation("goety", "textures/entity/projectiles/pyroclast.png");

    public SmallMagmaBombRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(SmallMagmaBomb entity) {
        return TEXTURE;
    }
}
