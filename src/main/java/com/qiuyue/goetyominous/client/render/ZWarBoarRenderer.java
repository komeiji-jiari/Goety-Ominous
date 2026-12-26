package com.qiuyue.goetyominous.client.render;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.WarBoarModel;
import com.qiuyue.goetyominous.common.entities.hostile.ZWarBoar;
import com.qiuyue.goetyominous.common.items.BoarArmorItem;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ZWarBoarRenderer extends MobRenderer<ZWarBoar, WarBoarModel<ZWarBoar>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/warboar/zwarboar.png");
    private static final ResourceLocation SADDLE_TEXTURE = new ResourceLocation(GoetyOminous.MOD_ID,
            "textures/entity/warboar/zwarboar_saddle.png");

    public ZWarBoarRenderer(EntityRendererProvider.Context context) {
        super(context, new WarBoarModel<>(context.bakeLayer(WarBoarModel.LAYER_LOCATION)), 1.0F);
    }

    @Override
    public ResourceLocation getTextureLocation(ZWarBoar entity) {
        ItemStack armor = entity.getArmor();
        if (armor.getItem() instanceof BoarArmorItem item) {
            return item.getZombieEntityTexture(entity.hasSaddle());
        }
        if (entity.hasSaddle()) {
            return SADDLE_TEXTURE;
        }
        return TEXTURE;
    }
}
