package com.qiuyue.goetyominous.client.render;

import com.Polarice3.Goety.client.render.ModModelLayer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.BoneBroodMotherModel;
import com.qiuyue.goetyominous.common.entities.ally.mobs.BoneBroodMotherServant;
import com.qiuyue.goetyominous.common.entities.ally.neutral.AbstractBoneBroodMother;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class BoneBroodMotherRenderer<T extends AbstractBoneBroodMother> extends MobRenderer<T, BoneBroodMotherModel<T>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/bone_brood_mother.png");
    private static final ResourceLocation SERVANT_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/bone_brood_mother_servant.png");
    private static final ResourceLocation GLOW = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/spider/bone_brood_mother_glow.png");

    public BoneBroodMotherRenderer(EntityRendererProvider.Context context) {
        this(context, GLOW);
    }

    protected BoneBroodMotherRenderer(EntityRendererProvider.Context context, ResourceLocation glow) {
        super(context, new BoneBroodMotherModel<>(context.bakeLayer(ModModelLayer.BROOD_MOTHER)), 1.6F);
        this.addLayer(new BoneBroodMotherEyesLayer<>(this, glow));
    }

    @Override
    protected float getFlipDegrees(T entity) {
        return 180.0F;
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return entity instanceof BoneBroodMotherServant ? SERVANT_TEXTURE : TEXTURE;
    }

    public static class BoneBroodMotherEyesLayer<T extends Entity, M extends BoneBroodMotherModel<T>> extends EyesLayer<T, M> {

        private final RenderType renderType;

        public BoneBroodMotherEyesLayer(RenderLayerParent<T, M> parent, ResourceLocation glow) {
            super(parent);
            this.renderType = RenderType.eyes(glow);
        }

        @Override
        public RenderType renderType() {
            return this.renderType;
        }
    }
}
