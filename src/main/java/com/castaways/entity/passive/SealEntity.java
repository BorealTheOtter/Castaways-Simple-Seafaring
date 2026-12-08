package com.castaways.entity.passive;

import com.castaways.entity.ModEntityType;
import com.castaways.sounds.ModSounds;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.control.AquaticMoveControl;
import net.minecraft.entity.ai.goal.AnimalMateGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.SwimAroundGoal;
import net.minecraft.entity.ai.goal.WanderAroundGoal;
import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;

public class SealEntity extends AnimalEntity {

    public SealEntity(EntityType<? extends AnimalEntity> type, World world) {
        super(type, world);

        // Inside your entity constructor:
        this.moveControl = new AquaticMoveControl(this, 85, 10, 0.02F, 0.5F, true);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isOf(Items.KELP);
    }

    public static DefaultAttributeContainer.Builder createSealAttributes() {
        return WaterCreatureEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, 20.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.3)
                .add(EntityAttributes.OXYGEN_BONUS)
                .add(EntityAttributes.SCALE, 2.5D);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimAroundGoal(this, 1.0, 10));
        this.goalSelector.add(2, new WanderAroundGoal(this, 1.0));
        this.goalSelector.add(3, new LookAroundGoal(this));
        this.goalSelector.add(2, new AnimalMateGoal(this, 1.0));
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity otherParent) {
        return ModEntityType.SEAL.create(world, SpawnReason.BREEDING);
    }

    @Override
    public boolean canBreatheInWater() {
        return true;
    }

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new AmphibiousSwimNavigation(this, world);
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (this.isLogicalSideForUpdatingMovement() && this.isTouchingWater()) {
            this.updateVelocity(0.1F, movementInput);
            this.move(MovementType.SELF, this.getVelocity());
            this.setVelocity(this.getVelocity().multiply(0.9));

            // Prevents sudden vertical launches when idle or transitioning at the surface
            if (this.getTarget() == null) {
                this.setVelocity(this.getVelocity().add(0.0, -0.005, 0.0));
            }
        } else {
            super.travel(movementInput);
        }
    }

    @Override
    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        // Strongly prefer water blocks
        if (world.getFluidState(pos).isIn(FluidTags.WATER)) {
            return 10.0F;
        }
        // Still allow walking on land (like sand or grass), just less preferred
        return world.getBlockState(pos).isOf(Blocks.SAND) ||
                world.getBlockState(pos).isOf(Blocks.GRASS_BLOCK) ||
                world.getBlockState(pos).isOf(Blocks.ICE) ||
                world.getBlockState(pos).isOf(Blocks.BLUE_ICE) ||
                world.getBlockState(pos).isOf(Blocks.PACKED_ICE) ? 2.0F : 0.0F;
    }

    @Override
    protected SoundEvent getAmbientSound(){
        return ModSounds.SEAL_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source){
        return ModSounds.SEAL_HURT;
    }

    @Override
    protected SoundEvent getDeathSound(){
        return ModSounds.SEAL_DEATH;
    }

    @Override
    public boolean canSpawn(WorldView world) {
        return world.doesNotIntersectEntities(this);
    }

    public static boolean canSealSpawn(EntityType<SealEntity> type, WorldAccess world, SpawnReason reason,
                                       BlockPos pos, Random random) {
        int seaLevel = world.getSeaLevel();
        int minDepth = seaLevel - 13;
        return pos.getY() >= minDepth
                && pos.getY() <= seaLevel
                && world.getFluidState(pos.down()).isIn(FluidTags.WATER)
                && world.getBlockState(pos.up()).isOf(Blocks.WATER);
    }
}
