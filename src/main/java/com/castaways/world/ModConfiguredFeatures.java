package com.castaways.world;

import com.castaways.SimpleSeafaring;
import com.castaways.blocks.ModBlocks;
import com.castaways.world.gen.foliage.PalmFoliagePlacer;
import com.castaways.world.gen.trunk.PalmTrunkPlacer;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.Registerable;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.List;

public class ModConfiguredFeatures {

    public static final RegistryKey<ConfiguredFeature<?,?>> PALM_KEY = registerKey("palm");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_PALM_TREE_KEY = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(SimpleSeafaring.MOD_ID, "fallen_palm_tree"));

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {

        register(context, PALM_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.PALM_LOG),
                new PalmTrunkPlacer(6,3,3),

                BlockStateProvider.of(ModBlocks.PALM_LEAVES),
                new PalmFoliagePlacer(ConstantIntProvider.create(4), ConstantIntProvider.create(1)),

                new TwoLayersFeatureSize(5,0,0)).build()
        );

        register(context, FALLEN_PALM_TREE_KEY, Feature.FALLEN_TREE,
                new FallenTreeFeatureConfig.Builder(BlockStateProvider.of(ModBlocks.PALM_LOG), UniformIntProvider.create(4, 7)).build()
        );
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name){
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(SimpleSeafaring.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?,?>> key, F feature, FC config){
        context.register(key, new ConfiguredFeature<>(feature, config));
    }

    private static void register(
            Registerable<ConfiguredFeature<?, ?>> context,
            RegistryKey<ConfiguredFeature<?, ?>> key,
            Feature<FallenTreeFeatureConfig> feature,
            FallenTreeFeatureConfig config
    ) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}
