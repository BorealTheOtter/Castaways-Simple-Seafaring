package com.castaways.world.gen.tree_decoration;

import com.castaways.blocks.CoconutBlock;
import com.castaways.blocks.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import net.minecraft.world.gen.treedecorator.TreeDecoratorType;

public class CoconutTreeDecorator extends TreeDecorator {
    @Override
    protected TreeDecoratorType<?> getType() {
        return null;
    }

    @Override
    public void generate(Generator generator) {

    }

    public static void placeCoconuts(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, BlockPos pos){
        for (int i = 0; i < 2; i++) {
            Direction direction = Direction.Type.HORIZONTAL.random(random);
            BlockPos.Mutable mutable = pos.mutableCopy();

            mutable.move(direction);
            if(!placer.hasPlacedBlock(mutable)){
                placer.placeBlock(mutable, ModBlocks.COCONUT.getDefaultState().with(Properties.HORIZONTAL_FACING, direction.getOpposite()).with(CoconutBlock.AGE, random.nextInt(3)));
            }
        }
    }
}
