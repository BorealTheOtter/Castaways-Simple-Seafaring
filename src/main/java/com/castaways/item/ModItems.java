package com.castaways.item;

import com.castaways.armor.ModArmorMaterials;
import com.castaways.entity.ModEntityType;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.*;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import com.castaways.SimpleSeafaring;
import com.castaways.blocks.ModBlocks;
import java.util.function.Function;

public class ModItems {
    public static final RegistryKey<ItemGroup> GROUP_KEY = RegistryKey.of(
            RegistryKeys.ITEM_GROUP,
            Identifier.of(SimpleSeafaring.MOD_ID, "simple_seafarers")
    );

    public static final ItemGroup CUSTOM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.COCONUT))
            .displayName(Text.translatable("itemgroup." + SimpleSeafaring.MOD_ID))
            .entries((displayContext, entries) -> {
                //BLOCKS
                entries.add(ModBlocks.PALM_LOG);
                entries.add(ModBlocks.PALM_WOOD);
                entries.add(ModBlocks.STRIPPED_PALM_LOG);
                entries.add(ModBlocks.STRIPPED_PALM_WOOD);
                entries.add(ModBlocks.PALM_LEAVES);
                entries.add(ModBlocks.PALM_SAPLING);
                entries.add(ModBlocks.PALM_PLANKS);
                entries.add(ModBlocks.PALM_STAIRS);
                entries.add(ModBlocks.PALM_SLAB);
                entries.add(ModBlocks.PALM_FENCE);
                entries.add(ModBlocks.PALM_FENCE_GATE);
                entries.add(ModBlocks.PALM_BUTTON);
                entries.add(ModBlocks.PALM_PRESSURE_PLATE);
                entries.add(ModItems.PALM_SIGN);
                entries.add(ModItems.PALM_DOOR);
                entries.add(ModBlocks.PALM_TRAPDOOR);
                //ITEMS
                entries.add(ModItems.COCONUT);
                entries.add(ModItems.CRAB_LEG);
                entries.add(ModItems.COOKED_CRAB_LEG);
                entries.add(ModItems.SEAL_SPAWN_EGG);
                entries.add(ModItems.CRAB_SPAWN_EGG);
                //ENTITY
                entries.add(ModItems.PALM_BOAT);
                //armor
                entries.add(ModItems.SEAWEED_HEADBAND);
                entries.add(ModItems.SEAWEED_SKIRT);
                entries.add(ModItems.PALM_CHEST_BOAT);
            }).build();


    public static void registerItemGroups() {
        Registry.register(Registries.ITEM_GROUP, GROUP_KEY, CUSTOM_GROUP);
    }

    public static void registerFuels() {
        FuelRegistryEvents.BUILD.register((builder, context) -> {
            builder.add(PALM_BOAT, 1200);
            builder.add(ModBlocks.PALM_SAPLING, 100);
            builder.add(ModBlocks.PALM_PLANKS, 300);
            builder.add(ModBlocks.PALM_LEAVES, 1);
            builder.add(ModBlocks.PALM_STAIRS, 300);
            builder.add(ModBlocks.PALM_SLAB, 150);
            builder.add(ModBlocks.PALM_FENCE, 300);
            builder.add(ModBlocks.PALM_FENCE_GATE, 300);
            builder.add(ModBlocks.PALM_BUTTON, 100);
            builder.add(ModBlocks.PALM_PRESSURE_PLATE, 300);
            builder.add(ModItems.PALM_SIGN, 200);
            builder.add(ModItems.PALM_DOOR, 200);
            builder.add(ModBlocks.PALM_TRAPDOOR, 300);
        });
    }

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(SimpleSeafaring.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        return Registry.register(Registries.ITEM, itemKey, item);
    }


    //ITEMS

    public static final Item COCONUT = register("coconut",
            settings -> new BlockItem(ModBlocks.COCONUT, settings),
            new Item.Settings().food(new FoodComponent.Builder()
                    .nutrition(4)
                    .saturationModifier(2.5f)
                    .build()
            )
    );

    public static final Item CRAB_LEG = register("crab_leg",
            Item::new,
            new Item.Settings().food(new FoodComponent.Builder()
                    .nutrition(2)
                    .saturationModifier(0.6F)
                    .build()
            )
    );

    public static final Item COOKED_CRAB_LEG = register("cooked_crab_leg",
            Item::new,
            new Item.Settings().food(new FoodComponent.Builder()
                    .nutrition(6)
                    .saturationModifier(1.0F)
                    .build()
            )
    );

    public static final Item SEAL_SPAWN_EGG = register(
            "seal_spawn_egg",
            SpawnEggItem::new,
            new Item.Settings().spawnEgg(ModEntityType.SEAL)
    );

    public static final Item CRAB_SPAWN_EGG = register(
            "crab_spawn_egg",
            SpawnEggItem::new,
            new Item.Settings().spawnEgg(ModEntityType.CRAB)
    );

    public static final Item PALM_BOAT = register("palm_boat", settings -> new BoatItem(ModEntityType.PALM_BOAT, settings), new Item.Settings().maxCount(1));

    public static final Item SEAWEED_HEADBAND = register("seaweed_headband",
            Item::new, new Item.Settings()
                    .maxDamage(EquipmentType.HELMET.getMaxDamage(ModArmorMaterials.SEAWEED.durability()))
                    .attributeModifiers(ModArmorMaterials.SEAWEED.createAttributeModifiers(EquipmentType.HELMET))
                    .enchantable(ModArmorMaterials.SEAWEED.enchantmentValue())
                    .repairable(ModArmorMaterials.SEAWEED.repairIngredient())
                    .component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.HEAD)
                            .equipSound(ModArmorMaterials.SEAWEED.equipSound())
                            .build()));


    public static final Item SEAWEED_SKIRT = register("seaweed_skirt",
            Item::new, new Item.Settings().armor(ModArmorMaterials.SEAWEED, EquipmentType.LEGGINGS));
    
    public static final Item PALM_CHEST_BOAT = register("palm_chest_boat", settings -> new BoatItem(ModEntityType.PALM_CHEST_BOAT, settings), new Item.Settings().maxCount(1));

    public static final Item PALM_SIGN = register("palm_sign",
            settings -> new SignItem(ModBlocks.PALM_SIGN, ModBlocks.PALM_WALL_SIGN, settings),
            new Item.Settings().maxCount(16).useBlockPrefixedTranslationKey());

    public static final Item PALM_DOOR = register("palm_door",
            settings -> new TallBlockItem(ModBlocks.PALM_DOOR, settings),
            new Item.Settings().useBlockPrefixedTranslationKey());
}
