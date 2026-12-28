package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.client.render.HauntRenderer;
import com.Polarice3.Goety.common.entities.ally.undead.Haunt;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class NecroHauntRenderer extends HauntRenderer {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/necro_haunt.png");

    public NecroHauntRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(Haunt entity) {
        return TEXTURE;
    }
}
