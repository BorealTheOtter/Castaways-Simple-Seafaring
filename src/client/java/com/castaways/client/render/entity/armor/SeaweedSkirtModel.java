package com.castaways.client.render.entity.armor;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;


public class SeaweedSkirtModel {
    private static final float SCALE = 0.625f;
    private static final float PIVOT_Y = 10f;

    private final ModelPart root;

    public SeaweedSkirtModel(ModelPart root) {
        this.root = root;
        ModelPart skirt = root.getChild("skirt");
        skirt.xScale = SCALE;
        skirt.yScale = SCALE;
        skirt.zScale = SCALE;
    }

    public ModelPart getRoot() {
        return root;
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData rootData = data.getRoot();
        ModelPartData skirt = rootData.addChild("skirt",
                ModelPartBuilder.create(),
                ModelTransform.origin(0f, PIVOT_Y, 0f));

        cube(skirt, 0, 32, -7f, 0f, -5.5f, 14f, 2f, 11f); // waist
        cube(skirt, 0, 0, -8f, 2f, -4.5f, 2f, 2f, 2f); // leaf 1
        cube(skirt, 8, 0, -9f, 4f, -4.5f, 2f, 2f, 2f); // leaf 2
        cube(skirt, 16, 0, -8f, 6f, -3.5f, 2f, 2f, 2f); // leaf 3
        cube(skirt, 24, 0, -6f, 6f, -5.5f, 2f, 2f, 2f); // leaf 4
        cube(skirt, 32, 0, -8f, 4f, -6.5f, 2f, 2f, 2f); // leaf 5
        cube(skirt, 40, 0, -7f, 2f, -6.5f, 2f, 2f, 2f); // leaf 6
        cube(skirt, 48, 0, -9f, 4f, -4.5f, 2f, 2f, 2f); // leaf 7
        cube(skirt, 56, 0, 6f, 6f, -0.5f, 2f, 2f, 2f); // leaf 8
        cube(skirt, 0, 4, 7f, 4f, -0.5f, 2f, 2f, 2f); // leaf 9
        cube(skirt, 8, 4, 6f, 2f, -0.5f, 2f, 2f, 2f); // leaf 10
        cube(skirt, 16, 4, 6f, 6f, 3.5f, 2f, 2f, 2f); // leaf 11
        cube(skirt, 24, 4, 7f, 4f, 3.5f, 2f, 2f, 2f); // leaf 12
        cube(skirt, 32, 4, 6f, 2f, 3.5f, 2f, 2f, 2f); // leaf 13
        cube(skirt, 40, 4, 4f, 6f, 5.5f, 2f, 2f, 2f); // leaf 14
        cube(skirt, 48, 4, 5f, 4f, 5.5f, 2f, 2f, 2f); // leaf 15
        cube(skirt, 56, 4, 4f, 2f, 4.5f, 2f, 2f, 2f); // leaf 16
        cube(skirt, 0, 8, -8f, 2f, -0.5f, 2f, 2f, 2f); // leaf 17
        cube(skirt, 8, 8, -9f, 4f, -0.5f, 2f, 2f, 2f); // leaf 18
        cube(skirt, 16, 8, -8f, 6f, -0.5f, 2f, 2f, 2f); // leaf 19
        cube(skirt, 24, 8, -8f, 2f, 3.5f, 2f, 2f, 2f); // leaf 20
        cube(skirt, 32, 8, -6f, 6f, 5.5f, 2f, 2f, 2f); // leaf 21
        cube(skirt, 40, 8, -7f, 4f, 5.5f, 2f, 2f, 2f); // leaf 22
        cube(skirt, 48, 8, -7f, 2f, 4.5f, 2f, 2f, 2f); // leaf 23
        cube(skirt, 56, 8, -9f, 4f, 3.5f, 2f, 2f, 2f); // leaf 24
        cube(skirt, 0, 12, -8f, 6f, 3.5f, 2f, 2f, 2f); // leaf 25
        cube(skirt, 8, 12, 5f, 6f, -6.5f, 2f, 2f, 2f); // leaf 26
        cube(skirt, 16, 12, 6f, 4f, -7.5f, 2f, 2f, 2f); // leaf 27
        cube(skirt, 24, 12, 5f, 2f, -6.5f, 2f, 2f, 2f); // leaf 28
        cube(skirt, 32, 12, 6f, 6f, -4.5f, 2f, 2f, 2f); // leaf 29
        cube(skirt, 40, 12, 7f, 4f, -5.5f, 2f, 2f, 2f); // leaf 30
        cube(skirt, 48, 12, 6f, 2f, -4.5f, 2f, 2f, 2f); // leaf 31
        cube(skirt, 56, 12, 2f, 6f, -7.5f, 2f, 2f, 2f); // leaf 32
        cube(skirt, 0, 16, 2f, 2f, -6.5f, 2f, 2f, 2f); // leaf 33
        cube(skirt, 8, 16, 3f, 4f, -7.5f, 2f, 2f, 2f); // leaf 34
        cube(skirt, 16, 16, -1f, 6f, -6.5f, 2f, 2f, 2f); // leaf 35
        cube(skirt, 24, 16, 1f, 4f, 5.5f, 2f, 2f, 2f); // leaf 36
        cube(skirt, 32, 16, 1f, 2f, 4.5f, 2f, 2f, 2f); // leaf 37
        cube(skirt, 40, 16, -3f, 6f, 4.5f, 2f, 2f, 2f); // leaf 38
        cube(skirt, 48, 16, -3f, 4f, 5.5f, 2f, 2f, 2f); // leaf 39
        cube(skirt, 56, 16, -3f, 2f, 4.5f, 2f, 2f, 2f); // leaf 40
        cube(skirt, 0, 20, 1f, 6f, 4.5f, 2f, 2f, 2f); // leaf 41
        cube(skirt, 8, 20, -1f, 4f, -7.5f, 2f, 2f, 2f); // leaf 42
        cube(skirt, 16, 20, -1f, 2f, -6.5f, 2f, 2f, 2f); // leaf 43
        cube(skirt, 24, 20, -4f, 6f, -7.5f, 2f, 2f, 2f); // leaf 44
        cube(skirt, 32, 20, -5f, 4f, -7.5f, 2f, 2f, 2f); // leaf 45
        cube(skirt, 40, 20, -4f, 2f, -6.5f, 2f, 2f, 2f); // leaf 46

        return TexturedModelData.of(data, 64, 64);
    }

    private static void cube(ModelPartData parent, int u, int v,
                             float x, float y, float z, float sx, float sy, float sz) {
        parent.addChild("c_" + u + "_" + v,
                ModelPartBuilder.create().uv(u, v).cuboid(x, y, z, sx, sy, sz),
                ModelTransform.NONE);
    }
}