package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.client.render.ModModelLayer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.BroodMotherFireModel;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractBroodMotherFire;
import com.qiuyue.goetyominous.common.entities.ally.mobs.BroodMotherFireServant;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

import javax.annotation.Nullable;

public class BroodMotherFireRenderer<T extends AbstractBroodMotherFire> extends MobRenderer<T, BroodMotherFireModel<T>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/brood_mother_fire.png");
    private static final ResourceLocation SERVANT_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/brood_mother_fire_servant.png");
    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/brood_mother_fire_glow.png");
    private final ResourceLocation texture;
    private final ResourceLocation servantTexture;

    public BroodMotherFireRenderer(EntityRendererProvider.Context context) {
        this(context, TEXTURE, SERVANT_TEXTURE, GLOW);
    }

    protected BroodMotherFireRenderer(EntityRendererProvider.Context context, ResourceLocation texture, ResourceLocation servantTexture, ResourceLocation glow) {
        super(context, new BroodMotherFireModel<T>(context.bakeLayer(ModModelLayer.BROOD_MOTHER)), 1.6F);
        this.texture = texture;
        this.servantTexture = servantTexture;
        this.addLayer(new BroodMotherFireEyesLayer<>(this, glow));
    }

    @Override
    protected float getFlipDegrees(T entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return entity instanceof BroodMotherFireServant ? this.servantTexture : this.texture;
    }

    @Nullable
    @Override
    protected RenderType getRenderType(T entity, boolean bodyVisible, boolean translucent, boolean glowing) {
        if (translucent) {
            return RenderType.itemEntityTranslucentCull(this.texture);
        } else if (bodyVisible) {
            return RenderType.entityTranslucent(this.texture);
        } else {
            return glowing ? RenderType.outline(this.texture) : null;
        }
    }

    public static class BroodMotherFireEyesLayer<T extends Entity, M extends BroodMotherFireModel<T>> extends EyesLayer<T, M> {

        private final RenderType renderType;

        public BroodMotherFireEyesLayer(RenderLayerParent<T, M> parent, ResourceLocation glow) {
            super(parent);
            this.renderType = RenderType.eyes(glow);
        }

        @Override
        public RenderType renderType() {
            return this.renderType;
        }
    }
}
