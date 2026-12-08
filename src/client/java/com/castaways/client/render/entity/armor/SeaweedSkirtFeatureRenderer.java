package com.castaways.client.render.entity.armor;

import com.castaways.item.ModItems;

import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.util.Identifier;

public class SeaweedSkirtFeatureRenderer
        extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {

    private static final Identifier TEXTURE =
            Identifier.of("simple-seafaring", "textures/entity/seaweed_skirt.png");

    private final SeaweedSkirtModel model;

    public SeaweedSkirtFeatureRenderer(
            FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context,
            EntityRendererFactory.Context factoryContext) {
        super(context);
        this.model = new SeaweedSkirtModel(
                factoryContext.getEntityModels().getModelPart(ModModelLayers.SKIRT_LAYER));
    }

    @Override
    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        // 1. Only draw if the player is wearing the skirt in the legs slot.
        if (!state.equippedLegsStack.isOf(ModItems.SEAWEED_SKIRT)) return;

        // 2. Follow the player's body (sneaking, swimming, etc.).
        model.getRoot().setTransform(this.getContextModel().body.getTransform());

        // 3. Submit the model for drawing.
        queue.submitModelPart(
                model.getRoot(), matrices,
                RenderLayers.armorCutoutNoCull(TEXTURE),
                light, OverlayTexture.DEFAULT_UV, null);
    }
}