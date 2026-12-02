package com.castaways.client.render.entity;

import com.castaways.SimpleSeafaring;
import com.castaways.client.render.entity.model.SealEntityModel;
import com.castaways.entity.passive.SealEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class SealEntityRenderer extends MobEntityRenderer<SealEntity, LivingEntityRenderState, SealEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(SimpleSeafaring.MOD_ID, "textures/entity/seal/seal.png");

    public SealEntityRenderer(EntityRendererFactory.Context context) {
        super(context, new SealEntityModel(context.getPart(ModEntityRenderers.SEAL_LAYER)), 0.4F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
