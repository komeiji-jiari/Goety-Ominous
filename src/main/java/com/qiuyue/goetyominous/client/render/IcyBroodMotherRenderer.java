package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.common.entities.neutral.AbstractBroodMother;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.IcyBroodMotherModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.IcyBroodMotherServant;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

public class IcyBroodMotherRenderer<T extends AbstractBroodMother> extends MobRenderer<T, IcyBroodMotherModel<T>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/icy_brood_mother.png");

    private static final ResourceLocation SERVANT_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/icy_brood_mother_servant.png");

    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/icy_brood_mother_glow.png");

    public IcyBroodMotherRenderer(EntityRendererProvider.Context context) {
        super(context, new IcyBroodMotherModel<>(context.bakeLayer(ModModelLayers.BROOD_MOTHER_ICY)), 1.6F);
        this.addLayer(new IcyBroodMotherEyesLayer<>(this));
    }

    @Override
    protected float getFlipDegrees(T entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return entity instanceof IcyBroodMotherServant ? SERVANT_TEXTURE : TEXTURE;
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

    public static class IcyBroodMotherEyesLayer<T extends Entity, M extends IcyBroodMotherModel<T>> extends EyesLayer<T, M> {

        private static final RenderType EYES = RenderType.eyes(GLOW);

        public IcyBroodMotherEyesLayer(RenderLayerParent<T, M> parent) {
            super(parent);
        }

        @Override
        public RenderType renderType() {
            return EYES;
        }
    }
}
