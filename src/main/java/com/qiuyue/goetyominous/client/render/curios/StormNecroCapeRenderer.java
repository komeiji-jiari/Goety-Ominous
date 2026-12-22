package com.qiuyue.goetyominous.client.render.curios;

import com.Polarice3.Goety.client.render.CuriosRenderer;
import com.Polarice3.Goety.client.render.WearRenderer;
import com.Polarice3.Goety.client.render.model.NecroCapeModel;
import com.Polarice3.Goety.config.ItemConfig;
import com.Polarice3.Goety.utils.CuriosFinder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.qiuyue.goetyominous.GoetyOminous;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.client.ICurioRenderer;

public class StormNecroCapeRenderer implements ICurioRenderer {

    private static final ResourceLocation STORM = new ResourceLocation(GoetyOminous.MOD_ID, "textures/models/curios/necro_cape_storm.png");

    private final WearRenderer base;
    private final WearRenderer storm;

    public StormNecroCapeRenderer(ModelLayerLocation layer) {
        Minecraft minecraft = Minecraft.getInstance();
        this.base = new WearRenderer(CuriosRenderer.render("necro_cape.png"),
                new NecroCapeModel<LivingEntity>(minecraft.getEntityModels().bakeLayer(layer)));
        this.storm = new WearRenderer(STORM,
                new NecroCapeModel<LivingEntity>(minecraft.getEntityModels().bakeLayer(layer)));
    }

    @Override
    public <T extends LivingEntity, M extends EntityModel<T>> void render(ItemStack stack, SlotContext slotContext, PoseStack poseStack, RenderLayerParent<T, M> renderLayerParent, MultiBufferSource buffer, int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        WearRenderer renderer = useStorm(slotContext.entity()) ? this.storm : this.base;
        renderer.render(stack, slotContext, poseStack, renderLayerParent, buffer, light, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
    }

    private static boolean useStorm(LivingEntity entity) {
        if (!ItemConfig.NecroCapeChangeTexture.get()) {
            return false;
        }
        if (CuriosFinder.hasFrostRobes(entity) || CuriosFinder.hasAbyssRobes(entity) || CuriosFinder.hasNetherRobe(entity) || CuriosFinder.hasWildRobe(entity)) {
            return false;
        }
        return CuriosFinder.hasStormRobes(entity);
    }
}
