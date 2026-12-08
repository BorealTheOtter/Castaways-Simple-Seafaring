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
    public void updateRenderState(CrabEntity crabEntity, CrabEntityRenderState crabEntityRenderState, float f) {
        super.updateRenderState(crabEntity, crabEntityRenderState, f);
        crabEntityRenderState.idleAnimationState.copyFrom(crabEntity.idleAnimationState);
        crabEntityRenderState.walkAnimationState.copyFrom(crabEntity.walkAnimationState);
        crabEntityRenderState.attackAnimationState.copyFrom(crabEntity.attackAnimationState);
        crabEntityRenderState.scuttleRight = crabEntity.isScuttleRight();
        crabEntityRenderState.isMoving = crabEntity.isMoving();

        if (crabEntityRenderState.isMoving){
           float targetOffset = crabEntityRenderState.scuttleRight ? -90.0f : 90.0f;
           crabEntityRenderState.bodyYaw += targetOffset;
           crabEntityRenderState.relativeHeadYaw = MathHelper.wrapDegrees(crabEntityRenderState.relativeHeadYaw - targetOffset);
        }

        crabEntityRenderState.relativeHeadYaw = MathHelper.clamp(crabEntityRenderState.relativeHeadYaw, -75.0f, 75.0f);
        crabEntityRenderState.pitch = MathHelper.clamp(crabEntityRenderState.pitch, -60.0f, 25.0f);
    }
}
