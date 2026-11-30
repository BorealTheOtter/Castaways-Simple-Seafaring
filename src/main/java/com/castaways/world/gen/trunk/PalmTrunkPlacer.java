package com.castaways.world.gen.trunk;

import com.castaways.world.gen.type.ModTrunkPlacerType;
import com.google.common.collect.Lists;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.AirBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.predicate.block.BlockStatePredicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.floatprovider.FloatProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.trunk.TrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacerType;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;
import java.util.function.BiConsumer;

public class PalmTrunkPlacer extends TrunkPlacer {


    public static final MapCodec<PalmTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
            fillTrunkPlacerFields(instance).apply(instance, PalmTrunkPlacer::new)
    );

    public PalmTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) {
        super(baseHeight, firstRandomHeight, secondRandomHeight);
    }

    @Override
    protected TrunkPlacerType<?> getType() {
        return ModTrunkPlacerType.PALM_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
        if(world.testBlockState(startPos.down(), state -> state.isOf(Blocks.GRASS_BLOCK))) {
            setToDirt(world, replacer, random, startPos.down(), config);
        }
        
        Direction direction = getDirectionToLean(world, startPos);
        int leanWeight = getInterference(world, startPos, direction.getOpposite());
        if(leanWeight == 0) {leanWeight = 1;}
        BlockPos.Mutable mutable = startPos.mutableCopy();
        
        int realHeight = height - 1;
        List<FoliagePlacer.TreeNode> list = Lists.newArrayList();

        float leanChange = (float) leanWeight / 3.3f;
        float doLean = leanWeight / 3.0f + 0.01f;

        float changeInLeanDivisor = 0;

        if(height < 7) changeInLeanDivisor = 2.4f;
        else if(height >= 7 && height < 10) changeInLeanDivisor = 3f;
        else changeInLeanDivisor = 3.5f;

        for (int i = 0; i < realHeight; i++) {
            if (TreeFeature.canReplace(world, mutable)) {
                this.getAndSetState(world, replacer, random, mutable, config);
            }

            if(doLean > 1.0f){
                mutable.move(direction);
                doLean = 0;

                if(i < realHeight / changeInLeanDivisor){
                    leanChange *= 0.85f;
                }else if (i < realHeight / changeInLeanDivisor / 2){
                    leanChange *= 0.25f;
                }else{
                    leanChange *= 0.05f;
                }

            }

            doLean += leanChange;

            mutable.move(Direction.UP);
        }

//        list.add(new FoliagePlacer.TreeNode(mutable.toImmutable(), 0, false));

        BlockPos.Mutable mutable1 = mutable.mutableCopy();
        BlockPos.Mutable mutable2 = mutable.mutableCopy();

        Direction directionTop1 = Direction.Type.HORIZONTAL.random(random);
        while(directionTop1 == direction){
            directionTop1 = Direction.Type.HORIZONTAL.random(random);
        }

        Direction directionTop2 = Direction.Type.HORIZONTAL.random(random);
        while(directionTop2 == direction && directionTop2 == directionTop1){
            directionTop2 = Direction.Type.HORIZONTAL.random(random);
        }

        mutable1.move(directionTop1);
        mutable2.move(directionTop2);

        if (TreeFeature.canReplace(world, mutable1)) {
            this.getAndSetState(world, replacer, random, mutable1, config);
        }
        if (TreeFeature.canReplace(world, mutable2)) {
            this.getAndSetState(world, replacer, random, mutable2, config);
        }

        return list;
    }

    private static Direction getDirectionToLean(TestableWorld world, BlockPos startingPos){
        int heighestInterference = -1;
        Direction chosenDirection = Direction.NORTH;
        for (Direction direction : Direction.Type.HORIZONTAL) {
            int i = getInterference(world, startingPos, direction);

            if(i > heighestInterference){
                heighestInterference = i;
                chosenDirection = direction;
            }
        }

        return chosenDirection.getOpposite();
    }

    private static int getInterference(TestableWorld world, BlockPos startingPos, Direction direction){
        int interference = 0;
        BlockPos checkPos;

        for (int i = 3; i > 0; i--) {
            checkPos = startingPos.offset(direction, i);
            if(!world.testBlockState(checkPos, state -> state.isAir())){
                interference += 1;
            }
        }
        
        if(interference == 3){
            checkPos = startingPos.offset(direction, 2).up();
            if(!world.testBlockState(checkPos, state -> state.isAir())){
                interference += 1;
            }
        }
        
        return interference;
    }
}
