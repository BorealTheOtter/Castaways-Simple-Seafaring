
package com.castaways.client.render.entity;

import com.castaways.SimpleSeafaring;
import com.castaways.client.render.entity.model.SealEntityModel;
import com.castaways.entity.passive.SealEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class SealEntityRenderer extends MobEntityRenderer<SealEntity, LivingEntityRenderState, SealEntityModel> {

    private static final Identifier TEXTURE =
            Identifier.of(SimpleSeafaring.MOD_ID, "textures/entity/seal/seal.png");

    public SealEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new SealEntityModel(context.getPart(ModEntityRenderers.SEAL_LAYER)), 0.5F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void updateRenderState(SealEntity entity, LivingEntityRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);
    }

    @Override
    protected void scale(LivingEntityRenderState state, MatrixStack matrices) {
        if (state.baby) {
            matrices.scale(0.5F, 0.5F, 0.5F);
        } else {
            matrices.scale(1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
