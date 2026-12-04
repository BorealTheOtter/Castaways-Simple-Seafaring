package com.castaways;

import com.castaways.blocks.ModBlocks;
import com.castaways.entity.ModEntityType;
import com.castaways.entity.passive.SealEntity;
import com.castaways.entity.passive.CrabEntity;
import com.castaways.item.ModItems;
import com.castaways.world.ModPlacedFeatures;
import com.castaways.world.gen.ModWorldGeneration;
import com.castaways.world.gen.type.ModFoliagePlacerType;
import com.castaways.world.gen.type.ModTrunkPlacerType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.util.Identifier;

import net.minecraft.world.gen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimpleSeafaring implements ModInitializer {
	public static final String MOD_ID = "simple-seafaring";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    
	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
        ModBlocks.initialize();
		ModEntityType.initialize();
		FabricDefaultAttributeRegistry.register(ModEntityType.SEAL, SealEntity.createSealAttributes());
		FabricDefaultAttributeRegistry.register(ModEntityType.CRAB, CrabEntity.createCrabAttributes());

        BiomeModifications.addFeature(
                BiomeSelectors.tag(BiomeTags.IS_BEACH),
                GenerationStep.Feature.VEGETAL_DECORATION,
                ModPlacedFeatures.FALLEN_PALM_TREE_PLACED
        );

        ModTrunkPlacerType.initialize();
        ModFoliagePlacerType.initialize();

		ModItems.registerItemGroups();
        ModItems.registerFuels();

        ModWorldGeneration.generateModWorldGen();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
