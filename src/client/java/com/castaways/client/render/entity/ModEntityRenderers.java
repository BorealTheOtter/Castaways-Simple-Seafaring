package com.castaways.client.render.entity;

import com.castaways.SimpleSeafaring;
import com.castaways.client.render.entity.model.SealEntityModel;
import com.castaways.client.render.entity.model.CrabEntityModel;
import com.castaways.entity.ModEntityType;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.EntityRendererFactories;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.BoatEntityModel;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.util.Identifier;

public class ModEntityRenderers {

    public static final EntityModelLayer PALM_BOAT_LAYER = registerVanillaBoat("palm", ModEntityType.PALM_BOAT, false);
    public static final EntityModelLayer PALM_CHEST_BOAT_LAYER = registerVanillaBoat("palm", ModEntityType.PALM_CHEST_BOAT, true);
    public static final EntityModelLayer CRAB_LAYER = new EntityModelLayer(Identifier.of(SimpleSeafaring.MOD_ID, "crab"), "main");
    public static final EntityModelLayer SEAL_LAYER = new EntityModelLayer(Identifier.of(SimpleSeafaring.MOD_ID, "seal"), "main");



    private static EntityModelLayer registerVanillaBoat(String woodName, EntityType<? extends AbstractBoatEntity> type, boolean isChestBoat){
        EntityModelLayer layer = new EntityModelLayer(Identifier.of(SimpleSeafaring.MOD_ID, (isChestBoat ? "chest_boat/" : "boat/") + woodName), "main");

        EntityModelLayerRegistry.registerModelLayer(layer, isChestBoat ? BoatEntityModel::getChestTexturedModelData : BoatEntityModel::getTexturedModelData);

        EntityRendererFactories.register(type, (context) -> new ModBoatEntityRenderer(context, layer));
        return layer;
    }

    public static void register(){
        EntityModelLayerRegistry.registerModelLayer(CRAB_LAYER, CrabEntityModel::getTexturedModelData);
        EntityRendererFactories.register(ModEntityType.CRAB, CrabEntityRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(SEAL_LAYER, SealEntityModel::getTexturedModelData);
        EntityRendererFactories.register(ModEntityType.SEAL, SealEntityRenderer::new);

    }

}
