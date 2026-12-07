package com.castaways.entity.passive;

import com.castaways.entity.ModEntityType;
import com.castaways.sounds.ModSounds;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.control.JumpControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;

import java.util.logging.Logger;

public class CrabEntity extends AnimalEntity {
    private static final TrackedData<Boolean> SCUTTLE_RIGHT = DataTracker.registerData(CrabEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private static final TrackedData<Boolean> IS_MOVING = DataTracker.registerData(CrabEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    private boolean hasRetaliated = false;
    private boolean wasMoving = false;
    private int attackAnimTicks = 0;
    private float lastMoveYaw = 0.0f;
    private float idleBodyYaw = 0.0f;
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();

    public CrabEntity(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
        this.jumpControl = new NoJumpControl(this);
        this.setPathfindingPenalty(PathNodeType.WATER, 0.0f);
        this.setPathfindingPenalty(PathNodeType.WATER_BORDER, 0.0f);
    }

    public static DefaultAttributeContainer.Builder createCrabAttributes(){
        return AnimalEntity.createAnimalAttributes()
                .add(EntityAttributes.MAX_HEALTH, 6.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.25)
                .add(EntityAttributes.ATTACK_DAMAGE, 2.0)
                .add(EntityAttributes.STEP_HEIGHT, 1.5)
                .add(EntityAttributes.WATER_MOVEMENT_EFFICIENCY, 0.6);
    }

    public boolean isMoving(){
        return this.dataTracker.get(IS_MOVING);
    }

    public boolean isScuttleRight(){
        return this.dataTracker.get(SCUTTLE_RIGHT);
    }

    public void setScuttleRight(boolean scuttleRight){
        this.dataTracker.set(SCUTTLE_RIGHT, scuttleRight);
    }

    @Override
    public void jump() {
    }

    @Override
    public boolean canBreatheInWater() {
        return true;
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (this.isLogicalSideForUpdatingMovement() && this.isTouchingWater()){
           this.updateVelocity(this.getMovementSpeed(), movementInput);
           this.move(MovementType.SELF, this.getVelocity());

           Vec3d velocity = this.getVelocity();
           double verticalVelocity = this.isOnGround() ? 0.0 :velocity.y - 0.04;
           this.setVelocity(velocity.x * 0.8, verticalVelocity, velocity.z * 0.8);
           return;
        }
        super.travel(movementInput);
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isOf(Items.KELP);
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return ModEntityType.CRAB.create(world, SpawnReason.BREEDING);
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        boolean damaged = super.damage(world, source, amount);
        if (damaged && source.getAttacker() instanceof LivingEntity){
            this.hasRetaliated = false;
        }
        return damaged;
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new PinchGoal(this, 1.35, true));
        this.goalSelector.add(1, new EscapeDangerGoal(this, 1.45));
        this.goalSelector.add(2, new AnimalMateGoal(this, 1.0));
        this.goalSelector.add(3, new TemptGoal(this, 1.15, Ingredient.ofItems(Items.KELP), false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(5, new LookAtEntityGoal(this, PlayerEntity.class, 6.0f));
        this.goalSelector.add(6, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(SCUTTLE_RIGHT, true);
        builder.add(IS_MOVING, false);
    }

    @Override
    protected void mobTick(ServerWorld world) {
        super.mobTick(world);

        double horizontalSpeedSq = this.getVelocity().horizontalLengthSquared();
        boolean moving = this.attackAnimTicks <= 0
                && (horizontalSpeedSq > 0.0004 || !this.navigation.isIdle());
        this.dataTracker.set(IS_MOVING, moving);

        if (this.attackAnimTicks > 0) {
            // Keep the crab facing its target while the pinch animation plays
            this.idleBodyYaw = this.bodyYaw;
        } else if (moving && !this.wasMoving) {
            this.setScuttleRight(this.random.nextBoolean());
            this.lastMoveYaw = this.bodyYaw;
        } else if (moving) {
            float yawDelta = Math.abs(MathHelper.wrapDegrees(this.bodyYaw - this.lastMoveYaw));
            if (yawDelta > 120.0f) {
                this.setScuttleRight(!this.isScuttleRight());
            }
            this.lastMoveYaw = this.bodyYaw;
            this.idleBodyYaw = this.bodyYaw;
        } else {
            this.bodyYaw = this.idleBodyYaw;
        }
        this.wasMoving = moving;
    }

    private static class PinchGoal extends MeleeAttackGoal{
        private final CrabEntity crab;

        public PinchGoal(CrabEntity crab, double speed, boolean pauseWhenMobIdle){
            super((PathAwareEntity) crab, speed, pauseWhenMobIdle);
            this.crab = crab;
        }

        @Override
        public boolean canStart() {
            if(this.crab.hasRetaliated){
                return false;
            }
            LivingEntity target = this.crab.getTarget();
            return target != null && target.isAlive() && this.crab.canTarget(target);
        }

        @Override
        public boolean shouldContinue() {
            if(this.crab.hasRetaliated){
                return false;
            }
            LivingEntity target = this.crab.getTarget();
            return target != null && target.isAlive() && this.crab.canTarget(target);
        }

        @Override
        protected void attack(LivingEntity target) {
            int previousAttackTime = this.crab.getLastAttackTime();
            super.attack(target);

            if (this.crab.getLastAttackTime() != previousAttackTime){
                this.crab.attackAnimTicks = 15;
                this.crab.getEntityWorld().sendEntityStatus(this.crab, EntityStatuses.PLAY_ATTACK_SOUND);
                this.crab.hasRetaliated = true;
                this.crab.setTarget(null);
            }
        }
    }

    private static class NoJumpControl extends JumpControl{
        public NoJumpControl(MobEntity entity){
            super(entity);
        }

        @Override
        public void tick() {
            this.active = false;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.attackAnimTicks > 0) {
            this.attackAnimTicks--;
        }

        if (this.getEntityWorld().isClient()) {
            if (this.attackAnimTicks > 0) {
                this.idleAnimationState.stop();
                this.walkAnimationState.stop();
            } else {
                this.attackAnimationState.stop();
                if (this.isMoving()) {
                    this.idleAnimationState.stop();
                    this.walkAnimationState.startIfNotRunning(this.age);
                } else {
                    this.walkAnimationState.stop();
                    this.idleAnimationState.startIfNotRunning(this.age);
                }
            }
        }
    }

    public static boolean canSpawn(EntityType<CrabEntity> type, WorldAccess world, SpawnReason reason,
                                   BlockPos pos, Random random) {
        BlockState below = world.getBlockState(pos.down());
        return (below.isIn(BlockTags.SAND) || below.isIn(BlockTags.ANIMALS_SPAWNABLE_ON))
                && isLightLevelValidForNaturalSpawn(world, pos);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_ATTACK_SOUND) {
            this.attackAnimTicks = 15; // Matches 0.75s ATTACKING duration
            this.attackAnimationState.start(this.age);
        } else {
            super.handleStatus(status);
        }
    }

    @Override
    protected SoundEvent getAmbientSound(){
        return ModSounds.CRAB_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source){
        return ModSounds.CRAB_HURT;
    }

    @Override
    protected SoundEvent getDeathSound(){
        return ModSounds.CRAB_DEATH;
    }
}
