package com.castaways.client.render.entity;

import com.castaways.SimpleSeafaring;
import com.castaways.client.render.entity.model.CrabEntityModel;
import com.castaways.client.render.entity.state.CrabEntityRenderState;
import com.castaways.entity.passive.CrabEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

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
}
