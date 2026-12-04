
package com.castaways.client.render.entity;

import com.castaways.SimpleSeafaring;
import com.castaways.client.render.entity.model.Seal;
import com.castaways.entity.passive.SealEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class SealEntityRenderer extends MobEntityRenderer<SealEntity, Seal.RenderState, Seal> {

    private static final Identifier TEXTURE =
            Identifier.of(SimpleSeafaring.MOD_ID, "textures/entity/seal/seal.png");

    public SealEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new Seal(context.getPart(ModEntityRenderers.SEAL_LAYER)), 0.5F);
    }

    @Override
    public Seal.RenderState createRenderState() {
        return new Seal.RenderState();
    }

    @Override
    public void updateRenderState(
            SealEntity entity,
            Seal.RenderState state,
            float tickDelta
    ) {
        super.updateRenderState(entity, state, tickDelta);

        state.inWater = entity.isTouchingWater();

        state.moving = state.inWater
                && entity.getVelocity().horizontalLengthSquared() > 0.0001;
    }

    @Override
    public Identifier getTexture(Seal.RenderState state) {
        return Identifier.of(
                SimpleSeafaring.MOD_ID,
                "textures/entity/seal/seal.png"
        );
    }

    @Override
    protected void scale(Seal.RenderState state, MatrixStack matrices) {
        if (state.baby) {
            matrices.scale(0.5F, 0.5F, 0.5F);
        } else {
            matrices.scale(1.0F, 1.0F, 1.0F);
        }
    }

}
