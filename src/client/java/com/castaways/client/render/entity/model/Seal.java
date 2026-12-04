
package com.castaways.client.render.entity.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.ModelPart;
import net.minecraft.util.math.MathHelper;

public class Seal extends EntityModel<Seal.RenderState>  {

    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart tail_fin;
    private final ModelPart left_flipper;
    private final ModelPart right_flipper;

    public static class RenderState extends LivingEntityRenderState {
        public boolean inWater;
        public boolean moving;
    }

    public Seal(ModelPart root) {
        super(root);

        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.tail = root.getChild("tail");
        this.tail_fin = root.getChild("tail_fin");
        this.left_flipper = root.getChild("left_flipper");
        this.right_flipper = root.getChild("right_flipper");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        // Body
        root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0)
                        .cuboid(-2.0F, -4.0F, -5.0F, 5.0F, 4.0F, 9.0F),
                ModelTransform.origin(0.0F, 24.0F, -1.0F));

        // Head
        root.addChild("head",
                ModelPartBuilder.create()
                        .uv(10, 21)
                        .cuboid(-1.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F),
                ModelTransform.origin(0.0F, 23.0F, -7.0F));

        // Tail
        ModelPartData tail = root.addChild("tail",
                ModelPartBuilder.create()
                        .uv(20, 21)
                        .cuboid(-1.0F, -2.0F, -3.0F, 3.0F, 2.0F, 2.0F)
                        .uv(0, 23)
                        .cuboid(-1.0F, -1.0F, -1.0F, 3.0F, 1.0F, 2.0F),
                ModelTransform.origin(0.0F, 23.0F, 6.0F));

        // Tail fin (separate root-level part)
        root.addChild("tail_fin",
                ModelPartBuilder.create()
                        .uv(20, 13)
                        .cuboid(-2.0F, -1.0F, -3.0F, 5.0F, 1.0F, 1.0F)
                        .uv(0, 15)
                        .cuboid(-3.0F, -1.0F, -2.0F, 7.0F, 1.0F, 1.0F)
                        .uv(0, 13)
                        .cuboid(-4.0F, -1.0F, -1.0F, 9.0F, 1.0F, 1.0F),
                ModelTransform.origin(0.0F, 23.0F, 10.0F));

        // Left flipper
        root.addChild("left_flipper",
                ModelPartBuilder.create()
                        .uv(0, 17)
                        .cuboid(0.0F, -2.0F, -1.0F, 1.0F, 2.0F, 4.0F),
                ModelTransform.origin(3.0F, 23.0F, -4.0F));

        // Right flipper
        root.addChild("right_flipper",
                ModelPartBuilder.create()
                        .uv(16, 15)
                        .cuboid(0.0F, -2.0F, -1.0F, 1.0F, 2.0F, 4.0F),
                ModelTransform.origin(-3.0F, 23.0F, -4.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }

    private void resetPose() {
        body.resetTransform();
        head.resetTransform();
        tail.resetTransform();
        tail_fin.resetTransform();
        left_flipper.resetTransform();
        right_flipper.resetTransform();
    }

    // Original Blockbench: Idle_land
    private void applyLandIdleAnimation() {

        // Head position: (0, 4, 1)
        // Head: raise it 4 model pixels
        head.setOrigin(0.0F, 19.0F, -6.0F);

        // Body: raise it 2 model pixels
        body.setOrigin(0.0F, 22.0F, -1.0F);
        body.pitch = radians(-17.5F);

        // Tail: leave its position unchanged
        tail.setOrigin(0.0F, 22.0F, 6.0F);

        // Tail fin
        tail_fin.pitch = radians(-22.5F);

        // Left flipper
        left_flipper.setOrigin(3.0F, 21.0F, -4.0F);
        left_flipper.pitch = radians(-90.0F);

        // Right flipper
        right_flipper.setOrigin(-3.0F, 21.0F, -4.0F);
        right_flipper.pitch = radians(-90.0F);
    }

    // Original Blockbench: Flippers, Tail, TailFin
    private void applySwimmingAnimation(float age) {

        // All three animations are 2 seconds long.
        // Minecraft age is measured in ticks (20 ticks = 1 second).
        float time = (age % 40.0F) / 20.0F;

        // FLIPPERS ANIMATION

        applyTrack(
                left_flipper,
                3.0F, 23.0F, -4.0F,
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {1.0F, -1.0F, 0.0F, 0.0F},
                        {1.5F, -1.0F, 0.5F, 0.0F},
                        {2.0F, 0.0F, 0.0F, 0.0F}
                },
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {1.0F, 90.0F, -30.0F, -90.0F},
                        {1.5F, 90.0F, -65.0F, -90.0F},
                        {2.0F, 0.0F, 0.0F, 0.0F}
                },
                time
        );

        applyTrack(
                right_flipper,
                -3.0F, 23.0F, -4.0F,
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {1.0F, 0.0F, 1.0F, -1.0F},
                        {1.5F, 0.0F, 1.0F, -1.0F},
                        {2.0F, 0.0F, 0.0F, 0.0F}
                },
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {1.0F, 87.1821F, 27.4718F, 88.6993F},
                        {1.5F, 64.633F, 62.1428F, 62.9618F},
                        {2.0F, -0.485F, 0.9501F, 0.7009F}
                },
                time
        );

        // TAIL ANIMATION

        applyTrack(
                tail,
                0.0F, 23.0F, 6.0F,
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {0.66667F, 0.0F, 1.0F, 0.0F},
                        {1.25F, 0.0F, -1.0F, -1.0F},
                        {2.0F, 0.0F, 0.0F, 0.0F}
                },
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {0.66667F, -22.5F, 0.0F, 0.0F},
                        {1.25F, 25.31F, 0.0F, 0.0F},
                        {2.0F, 0.31F, 0.0F, 0.0F}
                },
                time
        );

        // TAIL FIN ANIMATION

        applyTrack(
                tail_fin,
                0.0F, 23.0F, 10.0F,
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {0.66667F, 0.0F, 2.5F, -0.5F},
                        {1.25F, 0.0F, -3.0F, -1.75F},
                        {2.0F, 0.0F, 0.0F, 0.0F}
                },
                new float[][] {
                        {0.0F, 0.0F, 0.0F, 0.0F},
                        {0.66667F, -25.0F, 0.0F, 0.0F},
                        {1.25F, 32.5F, 0.0F, 0.0F},
                        {2.0F, 0.0F, 0.0F, 0.0F}
                },
                time
        );
    }

    // Applies position and rotation keyframes to a model part.
// Each keyframe is formatted as: {time, x, y, z}.
    private void applyTrack(
            ModelPart part,
            float baseX, float baseY, float baseZ,
            float[][] positionKeys,
            float[][] rotationKeys,
            float time
    ) {
        float[] position = sampleKeyframes(time, positionKeys);
        float[] rotation = sampleKeyframes(time, rotationKeys);

        part.setOrigin(
                baseX + position[0],
                baseY - position[1],
                baseZ + position[2]
        );

        part.pitch = radians(-rotation[0]);
        part.yaw = radians(-rotation[1]);
        part.roll = radians(-rotation[2]);
    }

    // Linear interpolation between the original Blockbench keyframes.
    private float[] sampleKeyframes(float time, float[][] keys) {

        if (time <= keys[0][0]) {
            return new float[] {
                    keys[0][1], keys[0][2], keys[0][3]
            };
        }

        for (int i = 0; i < keys.length - 1; i++) {

            float[] current = keys[i];
            float[] next = keys[i + 1];

            if (time <= next[0]) {

                float progress =
                        (time - current[0]) / (next[0] - current[0]);

                return new float[] {
                        current[1] + (next[1] - current[1]) * progress,
                        current[2] + (next[2] - current[2]) * progress,
                        current[3] + (next[3] - current[3]) * progress
                };
            }
        }

        float[] last = keys[keys.length - 1];

        return new float[] {
                last[1], last[2], last[3]
        };
    }

    private static float radians(float degrees) {
        return degrees * ((float) Math.PI / 180.0F);
    }

    @Override
    public void setAngles(Seal.RenderState state) {
        super.setAngles(state);

        resetPose();

        if (!state.inWater) {
            applyLandIdleAnimation();
        } else if (state.moving) {
            applySwimmingAnimation(state.age);
        }

        // Stationary in water:
        // resetPose() leaves the model in its original neutral pose.
    }
}
