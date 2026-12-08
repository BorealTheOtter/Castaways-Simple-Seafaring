package com.castaways.client.render.entity.armor;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {
    public static final EntityModelLayer SKIRT_LAYER =
            new EntityModelLayer(Identifier.of("simple-seafaring", "seaweed_skirt"), "main");

   public static TexturedModelData getTexturedModelData() {
       ModelData modelData = new ModelData();
       ModelPartData root = modelData.getRoot();

       root.addChild("skirt", ModelPartBuilder.create().
               uv(0, 0)
               .cuboid(-5f, 0f, -3f, 10f, 6f, 6f),
               ModelTransform.origin(0f, 12f, 0f));
       return TexturedModelData.of(modelData, 64, 32);
   }
}


