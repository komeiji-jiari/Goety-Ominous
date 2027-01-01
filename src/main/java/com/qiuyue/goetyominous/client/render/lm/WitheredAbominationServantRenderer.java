package com.qiuyue.goetyominous.client.render.lm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.client.init.ModEntityLayers;
import com.qiuyue.goetyominous.client.render.model.lm.WitheredAbominationServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.WitheredAbominationServant;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class WitheredAbominationServantRenderer extends MobRenderer<WitheredAbominationServant, WitheredAbominationServantModel<WitheredAbominationServant>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/withered_abomination/withered_abomination.png");
    private static final ResourceLocation CRACKED_TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/withered_abomination/crackiness/withered_abomination_crack1.png");
    private static final ResourceLocation BROKEN_TEXTURE = new ResourceLocation(
            "legendary_monsters", "textures/entity/withered_abomination/crackiness/withered_abomination_crack2.png");

    public WitheredAbominationServantRenderer(EntityRendererProvider.Context context) {
        super(context, new WitheredAbominationServantModel<>(
                context.bakeLayer(ModEntityLayers.WITHERED_ABOMINATION_SERVANT_LAYER)), 2.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(WitheredAbominationServant entity) {
        return switch (entity.getCrackiness()) {
            case MEDIUM -> CRACKED_TEXTURE;
            case HIGH -> BROKEN_TEXTURE;
            default -> TEXTURE;
        };
    }

    @Override
    public void render(WitheredAbominationServant entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        WitheredAbominationServant.Crackiness crackiness = entity.getCrackiness();
        this.layers.removeIf(layer -> layer instanceof WitheredAbominationServantEyesLayer);
        if (crackiness == WitheredAbominationServant.Crackiness.MEDIUM || crackiness == WitheredAbominationServant.Crackiness.HIGH) {
            this.addLayer(new WitheredAbominationServantEyesLayer<>(this, entity));
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
