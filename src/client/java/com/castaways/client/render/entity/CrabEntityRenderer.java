package com.castaways.client.render.entity;

import com.castaways.SimpleSeafaring;
import com.castaways.client.render.entity.model.CrabEntityModel;
import com.castaways.client.render.entity.state.CrabEntityRenderState;
import com.castaways.entity.passive.CrabEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class CrabEntityRenderer extends MobEntityRenderer<CrabEntity, CrabEntityRenderState, CrabEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(SimpleSeafaring.MOD_ID, "textures/entity/crab/crab.png");

    public CrabEntityRenderer(EntityRendererFactory.Context context){
        super(context, new CrabEntityModel(context.getPart(ModEntityRenderers.CRAB_LAYER)), 0.4f);
    }

    @Override
    public CrabEntityRenderState createRenderState() {
        return new CrabEntityRenderState();
    }

    @Override
    public Identifier getTexture(CrabEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public void updateRenderState(CrabEntity livingEntity, CrabEntityRenderState livingEntityRenderState, float f) {
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
        livingEntityRenderState.scuttleRight = livingEntity.isScuttleRight();
        livingEntityRenderState.isMoving = livingEntity.isMoving();

        if (livingEntityRenderState.isMoving){
           float targetOffset = livingEntityRenderState.scuttleRight ? -90.0f : 90.0f;
           livingEntityRenderState.bodyYaw += targetOffset;
           livingEntityRenderState.relativeHeadYaw = MathHelper.wrapDegrees(livingEntityRenderState.relativeHeadYaw - targetOffset);
        }

        livingEntityRenderState.relativeHeadYaw = MathHelper.clamp(livingEntityRenderState.relativeHeadYaw, -75.0f, 75.0f);
        livingEntityRenderState.pitch = MathHelper.clamp(livingEntityRenderState.pitch, -60.0f, 25.0f);
    }
}
