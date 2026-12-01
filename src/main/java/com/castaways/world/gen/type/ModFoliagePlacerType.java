package com.castaways.world.gen.type;

import com.castaways.SimpleSeafaring;
import com.castaways.world.gen.foliage.PalmFoliagePlacer;
import com.castaways.world.gen.trunk.PalmTrunkPlacer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.gen.foliage.FoliagePlacerType;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

public class ModFoliagePlacerType {
    public static final FoliagePlacerType<PalmFoliagePlacer> PALM_FOLIAGE_PLACER = Registry.register(Registries.FOLIAGE_PLACER_TYPE, SimpleSeafaring.id("palm_foliage_placer"), new FoliagePlacerType<>(PalmFoliagePlacer.CODEC));

    public static void initialize(){

    }
}
