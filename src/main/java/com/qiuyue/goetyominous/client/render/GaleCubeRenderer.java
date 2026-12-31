package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.GaleCubeModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.GaleCube;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GaleCubeRenderer<T extends GaleCube> extends MobRenderer<T, GaleCubeModel<T>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/gale_cube.png");
    private static final ResourceLocation GLOW_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/gale_cube_glow.png");

    public GaleCubeRenderer(EntityRendererProvider.Context context) {
        super(context, new GaleCubeModel<>(context.bakeLayer(GaleCubeModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new GlowLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return TEXTURE;
    }

    public static class GlowLayer<T extends GaleCube, M extends GaleCubeModel<T>> extends EyesLayer<T, M> {
        private static final RenderType RENDER_TYPE = RenderType.eyes(GLOW_TEXTURE);

        public GlowLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public RenderType renderType() {
            return RENDER_TYPE;
        }
    }
}
