package com.castaways.sounds;

import com.castaways.SimpleSeafaring;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;

public class ModSounds {
    public static final SoundEvent CRAB_IDLE = register("entity.crab.idle");
    public static final SoundEvent CRAB_HURT = register("entity.crab.hurt");
    public static final SoundEvent CRAB_DEATH = register("entity.crab.death");

    private static SoundEvent register(String name) {
        var id = SimpleSeafaring.id(name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void initialize() {
        SimpleSeafaring.LOGGER.info("Registering sounds for " + SimpleSeafaring.MOD_ID);
    }
}