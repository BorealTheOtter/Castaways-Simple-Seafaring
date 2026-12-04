package com.castaways.world;

import com.castaways.SimpleSeafaring;
import com.castaways.blocks.ModBlocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;

import java.util.List;

public class
ModPlacedFeatures {
    public static void bootstrap(Registerable<PlacedFeature> context){
        var configuredFeatures = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        RegistryEntry<ConfiguredFeature<?, ?>> palmConfigured =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.PALM_KEY);

        register(
                context,
                PALM_PLACED_KEY,
                palmConfigured, // <-- THIS binds your specific palm config!
                VegetationPlacedFeatures.treeModifiersWithWouldSurvive(
                        PlacedFeatures.createCountExtraModifier(2, 0.1f, 1),
                        ModBlocks.PALM_SAPLING
                )
        );

        configuredFeatures = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

        RegistryEntry<ConfiguredFeature<?, ?>> fallenPalmTree =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.FALLEN_PALM_TREE_KEY);

        context.register(
                FALLEN_PALM_TREE_PLACED,
                new PlacedFeature(
                        fallenPalmTree,
                        List.of(
                                CountPlacementModifier.of(1),
                                SquarePlacementModifier.of(),
                                PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP,
                                BiomePlacementModifier.of()
                        )
                )
        );
    }

    public static RegistryKey<PlacedFeature> registryKey(String name){
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(SimpleSeafaring.MOD_ID, name));
    }

    public static final RegistryKey<PlacedFeature> FALLEN_PALM_TREE_PLACED = RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(SimpleSeafaring.MOD_ID, "fallen_palm_tree"));

    private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?,?>> configuration, List<PlacementModifier> modifiers){
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?,?>> configuration, PlacementModifier... modifier){
        register(context, key, configuration, List.of(modifier));
    }

    public static final RegistryKey<PlacedFeature> PALM_PLACED_KEY = registryKey("palm_placed");
}
