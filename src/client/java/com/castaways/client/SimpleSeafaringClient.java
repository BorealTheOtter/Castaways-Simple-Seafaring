package com.castaways.client;

import com.castaways.blocks.ModBlocks;
import com.castaways.client.render.entity.ModEntityRenderers;
import com.castaways.client.render.entity.armor.ModModelLayers;
import com.castaways.client.render.entity.armor.SeaweedSkirtFeatureRenderer;
import com.castaways.client.render.entity.armor.SeaweedSkirtModel;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.world.EntityList;
import net.minecraft.world.biome.FoliageColors;

public class SimpleSeafaringClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
        BlockRenderLayerMap.putBlock(ModBlocks.PALM_SAPLING, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.COCONUT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.PALM_DOOR, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.PALM_TRAPDOOR, BlockRenderLayer.CUTOUT);

		ModEntityRenderers.register();

        EntityModelLayerRegistry.registerModelLayer(
                ModModelLayers.SKIRT_LAYER,
                SeaweedSkirtModel::getTexturedModelData
        );

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityRenderer instanceof PlayerEntityRenderer playerRenderer) {
                        registrationHelper.register(new SeaweedSkirtFeatureRenderer(playerRenderer, context));
                    }
                });

		ColorProviderRegistry.BLOCK.register((state, world, pos, tintIndex) -> {
			if (world != null && pos != null) {
				return BiomeColors.getFoliageColor(world, pos);
			}
			return FoliageColors.DEFAULT;
		}, ModBlocks.PALM_LEAVES);
	}
}