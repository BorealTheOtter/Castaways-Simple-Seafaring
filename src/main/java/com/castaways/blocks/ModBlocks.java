package com.castaways.blocks;


import com.castaways.world.tree.ModSaplingGenerators;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import java.util.function.Function;
import com.castaways.SimpleSeafaring;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;

public class ModBlocks {

    public static final WoodType PALM_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK)
            .register(SimpleSeafaring.id("palm"), BlockSetType.OAK);

    public static final Block STRIPPED_PALM_LOG = register("stripped_palm_log", PillarBlock::new,
            AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_LOG)
                    .strength(2.0f)
                    .sounds(BlockSoundGroup.WOOD)
                    .burnable());

    public static final Block PALM_LOG = register("palm_log", PillarBlock::new,
            AbstractBlock.Settings.copy(Blocks.OAK_LOG)
                    .strength(2.0f)
                    .sounds(BlockSoundGroup.WOOD)
                    .burnable());

    public static final Block PALM_WOOD = register("palm_wood", PillarBlock::new,
            AbstractBlock.Settings.copy(Blocks.OAK_WOOD)
                    .strength(2.0f)
                    .sounds(BlockSoundGroup.WOOD)
                    .burnable());

    public static final Block STRIPPED_PALM_WOOD = register("stripped_palm_wood", PillarBlock::new,
            AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_WOOD)
                    .strength(2.0f)
                    .sounds(BlockSoundGroup.WOOD)
                    .burnable());

    public static final Block PALM_LEAVES = register("palm_leaves", PalmLeavesBlock::new,
            AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)
                    .strength(0.2f)
                    .sounds(BlockSoundGroup.GRASS)
                    .burnable());

    public static final Block PALM_PLANKS = register("palm_planks", Block::new, AbstractBlock.Settings.create()
            .mapColor(MapColor.RAW_IRON_PINK).instrument(NoteBlockInstrument.BASS)
            .strength(2.0f, 3.0f).sounds(BlockSoundGroup.WOOD)
            .burnable());

    public static final Block COCONUT = registerBlockOnly("coconut", CoconutBlock::new,
            AbstractBlock.Settings.copy(Blocks.COCOA));


    public static final Block PALM_SAPLING = register("palm_sapling",
            settings -> new PalmSaplingBlock(ModSaplingGenerators.PALM, settings),
            AbstractBlock.Settings.copy(Blocks.OAK_SAPLING));

    public static final Block PALM_STAIRS = register("palm_stairs",
            settings -> new StairsBlock(ModBlocks.PALM_PLANKS.getDefaultState(), settings),
            AbstractBlock.Settings.copy(ModBlocks.PALM_PLANKS));

    public static final Block PALM_SLAB = register("palm_slab",
            SlabBlock::new,
            AbstractBlock.Settings.copy(ModBlocks.PALM_PLANKS));

    public static final Block PALM_FENCE = register("palm_fence",
            FenceBlock::new,
            AbstractBlock.Settings.copy(ModBlocks.PALM_PLANKS));

    public static final Block PALM_FENCE_GATE = register("palm_fence_gate",
            settings -> new FenceGateBlock(WoodType.OAK, settings),
            AbstractBlock.Settings.copy(ModBlocks.PALM_PLANKS));

    public static final Block PALM_BUTTON = register("palm_button",
            settings -> new ButtonBlock(BlockSetType.OAK, 30, settings) {},
            AbstractBlock.Settings.copy(Blocks.OAK_BUTTON));

    public static final Block PALM_PRESSURE_PLATE = register("palm_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.OAK, settings) {},
            AbstractBlock.Settings.copy(Blocks.OAK_PRESSURE_PLATE));

    public static final Block PALM_SIGN = registerBlockOnly("palm_sign",
            settings -> new SignBlock(PALM_WOOD_TYPE, settings),
            AbstractBlock.Settings.copy(Blocks.OAK_SIGN));

    public static final Block PALM_WALL_SIGN = registerBlockOnly("palm_wall_sign",
            settings -> new WallSignBlock(PALM_WOOD_TYPE, settings),
            AbstractBlock.Settings.copy(Blocks.OAK_WALL_SIGN).lootTable(PALM_SIGN.getLootTableKey()));

    public static final Block PALM_DOOR = registerBlockOnly("palm_door",
            settings -> new DoorBlock(BlockSetType.OAK, settings) {},
            AbstractBlock.Settings.copy(Blocks.OAK_DOOR));

    public static final Block PALM_TRAPDOOR = register("palm_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.OAK, settings) {},
            AbstractBlock.Settings.copy(Blocks.OAK_TRAPDOOR));

    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory,
                                  AbstractBlock.Settings settings) {
        Identifier id = Identifier.of(SimpleSeafaring.MOD_ID, name);

        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        Block block = factory.apply(settings.registryKey(blockKey));

        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);
        BlockItem item = new BlockItem(block,
                new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());

        Registry.register(Registries.ITEM, itemKey, item);
        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static Block registerBlockOnly(String name, Function<AbstractBlock.Settings, Block> factory,
                                           AbstractBlock.Settings settings) {
        Identifier id = Identifier.of(SimpleSeafaring.MOD_ID, name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        Block block = factory.apply(settings.registryKey(blockKey));
        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    public static void initialize() {
        StrippableBlockRegistry.register(PALM_LOG, STRIPPED_PALM_LOG);

        BlockEntityType.SIGN.addSupportedBlock(PALM_SIGN);
        BlockEntityType.SIGN.addSupportedBlock(PALM_WALL_SIGN);
        //Flammable registry
        FlammableBlockRegistry flammableRegistry = FlammableBlockRegistry.getDefaultInstance();

        // Logs and wood
        flammableRegistry.add(PALM_LOG, 5, 5);
        flammableRegistry.add(STRIPPED_PALM_LOG, 5, 5);
        flammableRegistry.add(PALM_WOOD, 5, 5);
        flammableRegistry.add(STRIPPED_PALM_WOOD, 5, 5);

        // Leaves
        flammableRegistry.add(PALM_LEAVES, 30, 60);

        // Planks and adjacent
        flammableRegistry.add(PALM_PLANKS, 5, 20);
        flammableRegistry.add(PALM_STAIRS, 5, 20);
        flammableRegistry.add(PALM_SLAB, 5, 20);
        flammableRegistry.add(PALM_FENCE, 5, 20);
        flammableRegistry.add(PALM_FENCE_GATE, 5, 20);
    }
}
