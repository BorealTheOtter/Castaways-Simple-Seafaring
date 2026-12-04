package com.castaways.world.gen.foliage;

import com.castaways.blocks.ModBlocks;
import com.castaways.world.gen.tree_decoration.CoconutTreeDecorator;
import com.castaways.world.gen.type.ModFoliagePlacerType;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.foliage.FoliagePlacerType;

import java.util.ArrayList;
import java.util.List;

public class PalmFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<PalmFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            fillFoliagePlacerFields(instance).apply(instance, PalmFoliagePlacer::new)
    );

    public PalmFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> getType() {
        return ModFoliagePlacerType.PALM_FOLIAGE_PLACER;
    }

    @Override
    protected void generate(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, TreeNode treeNode, int foliageHeight, int radius, int offset) {
        BlockPos blockPos = treeNode.getCenter();
        List<BlockPos> blockPosList = new ArrayList<>();

        blockPosList.add(blockPos);

            BlockPos.Mutable mutableTemp =  blockPos.mutableCopy();
            mutableTemp.move(Direction.UP);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.NORTH);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.EAST);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.SOUTH);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.SOUTH);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.WEST);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.WEST);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.NORTH);
            blockPosList.add(mutableTemp.mutableCopy());
            mutableTemp.move(Direction.NORTH);
            blockPosList.add(mutableTemp.mutableCopy());

        int randomH = 0;

        for (int i = 0; i < 20; i++) {
            BlockPos.Mutable mutable = blockPos.mutableCopy();

            int randomV = random.nextInt( 46);

            for (int j = 0; j < 5; j++) {
                mutable.move(getRandomDirection(random, randomH, randomV));
                if(world.testBlockState(mutable, state -> !state.isOf(Blocks.AIR)) && world.testBlockState(mutable, state -> !state.isOf(ModBlocks.PALM_LEAVES))) {
                        break;
                }
                blockPosList.add(mutable.mutableCopy());
                randomV -= 15;
            }
            randomH += 45;
        }

        for(BlockPos blockPosFinal : blockPosList){
            generateSquare(world, placer, random, config, blockPosFinal, 0, 0, false);
        }

        boolean placeCoconuts = (random.nextInt(100) <= 30);
        if(placeCoconuts){
            CoconutTreeDecorator.placeCoconuts(world, placer, random, blockPos.down());
        }
    }

    @Override
    public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
        return 0;
    }

    @Override
    protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        return false;
    }

    private static Direction getRandomDirection(Random random, int horizontalDeg, int verticalDeg) {
        horizontalDeg = Math.floorMod(horizontalDeg, 360);
        verticalDeg = Math.max(-45, Math.min(45, verticalDeg));

        Direction[] directions = {
                Direction.NORTH, Direction.EAST, Direction.SOUTH,
                Direction.WEST, Direction.UP, Direction.DOWN
        };

        double[] weights = new double[6];

        for (int i = 0; i < 4; i++) {
            int directionDeg = i * 90;
            int difference = Math.abs(horizontalDeg - directionDeg);
            difference = Math.min(difference, 360 - difference);

            weights[i] = Math.max(0, 90 - difference);
        }

        weights[4] = Math.max(0, 90 - Math.abs(90 - verticalDeg)) * 2;
        weights[5] = Math.max(0, 90 - Math.abs(-90 - verticalDeg)) * 2;

        double totalWeight = 0;
        for (double weight : weights) totalWeight += weight;

        double selection = random.nextDouble() * totalWeight;

        for (int i = 0; i < directions.length; i++) {
            selection -= weights[i];
            if (selection < 0) return directions[i];
        }

        return Direction.NORTH;
    }
}
