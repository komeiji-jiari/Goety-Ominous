package com.qiuyue.goetyominous.client.render.block;

import com.Polarice3.Goety.client.render.block.ModBlockLayer;
import com.Polarice3.Goety.client.render.model.PlushieModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.client.render.model.block.AlasjXiaoniaoPlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.ApostlePlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.GreenSmithPlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.HeavySiltMarblePlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.ModeledPlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.NamelessOnePlushieModel;
import com.qiuyue.goetyominous.client.render.model.block.OldAZhaiPlushieModel;
import com.qiuyue.goetyominous.common.blocks.AlasjXiaoniaoPlushieBlock;
import com.qiuyue.goetyominous.common.blocks.ApostlePlushieBlock;
import com.qiuyue.goetyominous.common.blocks.ModeledPlushieBlock;
import com.qiuyue.goetyominous.common.blocks.OldAZhaiPlushieBlock;
import com.qiuyue.goetyominous.common.blocks.PlushieBlock;
import com.qiuyue.goetyominous.common.blocks.entities.PlushieBlockEntity;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class PlushieBlockEntityRenderer implements BlockEntityRenderer<PlushieBlockEntity> {
    protected static final ResourceLocation TEXTURE =
            new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/plushie/0.png");

    public PlushieBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    private static PlushieModel model() {
        return new PlushieModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModBlockLayer.PLUSHIE));
    }

    private static ApostlePlushieModel apostleModel(ApostlePlushieBlock block) {
        ModelLayerLocation layer = block.hasNose()
                ? ApostlePlushieModel.LAYER_LOCATION
                : ApostlePlushieModel.NO_NOSE_LAYER_LOCATION;
        return new ApostlePlushieModel(Minecraft.getInstance().getEntityModels().bakeLayer(layer));
    }

    private static AlasjXiaoniaoPlushieModel alasjXiaoniaoModel() {
        return new AlasjXiaoniaoPlushieModel(Minecraft.getInstance().getEntityModels()
                .bakeLayer(AlasjXiaoniaoPlushieModel.LAYER_LOCATION));
    }

    private static ModeledPlushieModel modeledModel(ModeledPlushieBlock.Kind kind) {
        return switch (kind) {
            case GREEN_SMITH -> new GreenSmithPlushieModel(Minecraft.getInstance().getEntityModels()
                    .bakeLayer(GreenSmithPlushieModel.LAYER_LOCATION));
            case NAMELESS_ONE -> new NamelessOnePlushieModel(Minecraft.getInstance().getEntityModels()
                    .bakeLayer(NamelessOnePlushieModel.LAYER_LOCATION));
            case HEAVY_SILT_MARBLE -> new HeavySiltMarblePlushieModel(Minecraft.getInstance().getEntityModels()
                    .bakeLayer(HeavySiltMarblePlushieModel.LAYER_LOCATION));
        };
    }

    private static OldAZhaiPlushieModel oldAZhaiModel() {
        return new OldAZhaiPlushieModel(Minecraft.getInstance().getEntityModels()
                .bakeLayer(OldAZhaiPlushieModel.LAYER_LOCATION));
    }

    @Override
    public void render(PlushieBlockEntity blockEntity, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        BlockState blockstate = blockEntity.getBlockState();
        float rotateY = 22.5F * blockstate.getValue(PlushieBlock.ROTATION);
        renderPlushie(blockEntity, partialTicks, rotateY, blockstate, poseStack, buffer, combinedLight);
    }

    public static void renderPlushie(PlushieBlockEntity blockEntity, float partialTicks, float rotateY,
                                     BlockState blockstate, PoseStack poseStack, MultiBufferSource buffer, int light) {
        poseStack.pushPose();
        poseStack.translate(0.5D, 0.0D, 0.5D);
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        float f = blockEntity.getAnimation(partialTicks);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityTranslucent(getTexture(blockEntity.getBlockState())));
        if (blockstate.getBlock() instanceof ModeledPlushieBlock modeled) {
            poseStack.scale(ModeledPlushieBlock.MODEL_SCALE, ModeledPlushieBlock.MODEL_SCALE, ModeledPlushieBlock.MODEL_SCALE);
            ModeledPlushieModel plushieModel = modeledModel(modeled.getKind());
            plushieModel.setupAnim(f, rotateY, 0.0F);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockstate);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else if (blockstate.getBlock() instanceof ApostlePlushieBlock apostle) {
            float ageSeconds = blockEntity.getLevel() != null
                    ? (blockEntity.getLevel().getGameTime() % 800L + partialTicks) / 20.0F
                    : 0.0F;
            ApostlePlushieModel apostleModel = apostleModel(apostle);
            apostleModel.setupAnim(f, rotateY, 0.0F, ageSeconds);
            apostleModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockstate);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                apostleModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else if (blockstate.getBlock() instanceof OldAZhaiPlushieBlock) {
            OldAZhaiPlushieModel plushieModel = oldAZhaiModel();
            plushieModel.setupAnim(f, rotateY, 0.0F);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockstate);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else if (blockstate.getBlock() instanceof AlasjXiaoniaoPlushieBlock) {
            float ageSeconds = blockEntity.getLevel() != null
                    ? (blockEntity.getLevel().getGameTime() % 800L + partialTicks) / 20.0F
                    : 0.0F;
            AlasjXiaoniaoPlushieModel plushieModel = alasjXiaoniaoModel();
            plushieModel.setupAnim(f, rotateY, 0.0F, ageSeconds);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockstate);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else {
            PlushieModel plushieModel = model();
            plushieModel.setupAnim(f, rotateY, 0.0F);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockstate);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        }
        poseStack.popPose();
    }

    public static void renderItemPlushie(ItemStack stack, BlockState blockState, float rotateY,
                                         PoseStack poseStack, MultiBufferSource buffer, int light) {
        poseStack.pushPose();
        poseStack.translate(0.5D, 0.0D, 0.5D);
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.scale(0.5F, 0.5F, 0.5F);
        VertexConsumer consumer = ItemRenderer.getFoilBufferDirect(buffer,
                RenderType.entityTranslucent(getTexture(blockState)), true, stack.hasFoil());
        if (blockState.getBlock() instanceof ModeledPlushieBlock modeled) {
            poseStack.scale(ModeledPlushieBlock.MODEL_SCALE, ModeledPlushieBlock.MODEL_SCALE, ModeledPlushieBlock.MODEL_SCALE);
            ModeledPlushieModel plushieModel = modeledModel(modeled.getKind());
            plushieModel.setupAnim(0.0F, rotateY, 0.0F);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockState);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else if (blockState.getBlock() instanceof ApostlePlushieBlock apostle) {
            ApostlePlushieModel apostleModel = apostleModel(apostle);
            float ageSeconds = (Util.getMillis() % 40000L) / 1000.0F;
            apostleModel.setupAnim(0.0F, rotateY, 0.0F, ageSeconds);
            apostleModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockState);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                apostleModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else if (blockState.getBlock() instanceof OldAZhaiPlushieBlock) {
            OldAZhaiPlushieModel plushieModel = oldAZhaiModel();
            plushieModel.setupAnim(0.0F, rotateY, 0.0F);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockState);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else if (blockState.getBlock() instanceof AlasjXiaoniaoPlushieBlock) {
            float ageSeconds = (Util.getMillis() % 40000L) / 1000.0F;
            AlasjXiaoniaoPlushieModel plushieModel = alasjXiaoniaoModel();
            plushieModel.setupAnim(0.0F, rotateY, 0.0F, ageSeconds);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockState);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        } else {
            PlushieModel plushieModel = model();
            plushieModel.setupAnim(0.0F, rotateY, 0.0F);
            plushieModel.renderToBuffer(poseStack, consumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            ResourceLocation glowTexture = getGlowTexture(blockState);
            if (glowTexture != null) {
                VertexConsumer glowConsumer = buffer.getBuffer(RenderType.entityTranslucentEmissive(glowTexture));
                plushieModel.renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT,
                        OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        }
        poseStack.popPose();
    }

    public static ResourceLocation getTexture(BlockState blockState) {
        ResourceLocation texture = TEXTURE;
        Block block = blockState.getBlock();
        if (block instanceof PlushieBlock plushieBlock) {
            texture = new ResourceLocation(GoetyOminous.MOD_ID,
                    "textures/entity/plushie/" + plushieBlock.getPlushieName() + ".png");
        }
        return texture;
    }

    public static ResourceLocation getGlowTexture(BlockState blockState) {
        Block block = blockState.getBlock();
        if (block instanceof ApostlePlushieBlock apostle && apostle.getGlowTexture() != null) {
            return new ResourceLocation(GoetyOminous.MOD_ID,
                    "textures/entity/plushie/" + apostle.getGlowTexture() + ".png");
        }
        if (block instanceof OldAZhaiPlushieBlock oldAZhai && oldAZhai.getGlowTexture() != null) {
            return new ResourceLocation(GoetyOminous.MOD_ID,
                    "textures/entity/plushie/" + oldAZhai.getGlowTexture() + ".png");
        }
        if (block instanceof AlasjXiaoniaoPlushieBlock alasj && alasj.getGlowTexture() != null) {
            return new ResourceLocation(GoetyOminous.MOD_ID,
                    "textures/entity/plushie/" + alasj.getGlowTexture() + ".png");
        }
        if (block instanceof PlushieBlock plushie && "him".equals(plushie.getPlushieName())) {
            return new ResourceLocation(GoetyOminous.MOD_ID, "textures/entity/plushie/him_glow.png");
        }
        if (block instanceof ModeledPlushieBlock modeled && modeled.getGlowTexture() != null) {
            return new ResourceLocation(GoetyOminous.MOD_ID,
                    "textures/entity/plushie/" + modeled.getGlowTexture() + ".png");
        }
        return null;
    }
}