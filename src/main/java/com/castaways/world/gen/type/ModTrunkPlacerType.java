package com.castaways.world.gen.type;

import com.castaways.SimpleSeafaring;
import com.castaways.world.gen.trunk.PalmTrunkPlacer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

public class ModTrunkPlacerType{
    public static final TrunkPlacerType<PalmTrunkPlacer> PALM_TRUNK_PLACER = Registry.register(Registries.TRUNK_PLACER_TYPE, SimpleSeafaring.id("palm_trunk_placer"), new TrunkPlacerType<>(PalmTrunkPlacer.CODEC));

    public static void initialize(){

    }
}
