package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.WebBroodMotherModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.WebBroodMotherServant;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractWebBroodMother;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
public class WebBroodMotherRenderer<T extends AbstractWebBroodMother> extends MobRenderer<T, WebBroodMotherModel<T>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/web_brood_mother.png");

    private static final ResourceLocation SERVANT_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/web_brood_mother_servant.png");

    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/web_brood_mother_glow.png");

    public WebBroodMotherRenderer(EntityRendererProvider.Context context) {
        super(context, new WebBroodMotherModel<>(context.bakeLayer(ModModelLayers.BROOD_MOTHER_WEB)), 1.6F);
        this.addLayer(new WebBroodMotherEyesLayer<>(this));
    }

    @Override
    protected float getFlipDegrees(T entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return entity instanceof WebBroodMotherServant ? SERVANT_TEXTURE : TEXTURE;
    }

    @Nullable
    @Override
    protected RenderType getRenderType(T entity, boolean bodyVisible, boolean translucent, boolean glowing) {
        ResourceLocation texture = this.getTextureLocation(entity);
        if (translucent) {
            return RenderType.itemEntityTranslucentCull(texture);
        } else if (bodyVisible) {
            return RenderType.entityTranslucent(texture);
        } else {
            return glowing ? RenderType.outline(texture) : null;
        }
    }

    public static class WebBroodMotherEyesLayer<T extends Entity, M extends WebBroodMotherModel<T>> extends EyesLayer<T, M> {

        private static final RenderType EYES = RenderType.eyes(GLOW);

        public WebBroodMotherEyesLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public RenderType renderType() {
            return EYES;
        }
    }
}
