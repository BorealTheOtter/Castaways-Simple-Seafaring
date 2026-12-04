package com.castaways.sounds;

import com.castaways.SimpleSeafaring;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {
    public static final SoundEvent CRAB_AMBIENT = registerSoundEvent("crab_ambient");
    public static final SoundEvent CRAB_HURT = registerSoundEvent("crab_hurt");
    public static final SoundEvent CRAB_DEATH = registerSoundEvent("crab_death");

    public static final SoundEvent SEAL_AMBIENT = registerSoundEvent("seal_ambient");
    public static final SoundEvent SEAL_HURT = registerSoundEvent("seal_hurt");
    public static final SoundEvent SEAL_DEATH = registerSoundEvent("seal_death");


    private static SoundEvent registerSoundEvent(String name){
        Identifier id = Identifier.of(SimpleSeafaring.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

   public static void initialize(){

   }
}