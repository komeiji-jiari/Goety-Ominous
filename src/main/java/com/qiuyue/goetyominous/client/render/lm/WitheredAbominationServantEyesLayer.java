package com.qiuyue.goetyominous.client.render.lm;

import com.qiuyue.goetyominous.client.render.model.lm.WitheredAbominationServantModel;
import com.qiuyue.goetyominous.common.entities.ally.lm.WitheredAbominationServant;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class WitheredAbominationServantEyesLayer<T extends WitheredAbominationServant> extends EyesLayer<T, WitheredAbominationServantModel<T>> {

    private static final RenderType EYES1 = RenderType.eyes(new ResourceLocation(
            "legendary_monsters", "textures/entity/withered_abomination/glow/withered_abomination_eyes1.png"));
    private static final RenderType EYES2 = RenderType.eyes(new ResourceLocation(
            "legendary_monsters", "textures/entity/withered_abomination/glow/withered_abomination_eyes2.png"));
    private final T entity;

    public WitheredAbominationServantEyesLayer(RenderLayerParent<T, WitheredAbominationServantModel<T>> parent, T entity) {
        super(parent);
        this.entity = entity;
    }

    @Override
    public RenderType renderType() {
        if (this.entity.getCrackiness() == WitheredAbominationServant.Crackiness.HIGH) {
            return EYES2;
        }
        return EYES1;
    }
}
