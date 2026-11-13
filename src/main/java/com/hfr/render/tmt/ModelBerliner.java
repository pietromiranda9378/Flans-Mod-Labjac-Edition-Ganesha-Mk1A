/*
 * Decompiled with CFR 0.152.
 */
package com.hfr.render.tmt;

import com.hfr.tmt.ModelItemHolder;
import com.hfr.tmt.ModelRendererTurbo;

public class ModelBerliner
extends ModelItemHolder {
    public static final ModelBerliner instance = new ModelBerliner();
    int textureX = 512;
    int textureY = 512;

    public ModelBerliner() {
        this.baseModel = new ModelRendererTurbo[13];
        this.baseModel[0] = new ModelRendererTurbo(this, 1, 1, this.textureX, this.textureY);
        this.baseModel[1] = new ModelRendererTurbo(this, 121, 1, this.textureX, this.textureY);
        this.baseModel[2] = new ModelRendererTurbo(this, 169, 1, this.textureX, this.textureY);
        this.baseModel[3] = new ModelRendererTurbo(this, 217, 1, this.textureX, this.textureY);
        this.baseModel[4] = new ModelRendererTurbo(this, 353, 1, this.textureX, this.textureY);
        this.baseModel[5] = new ModelRendererTurbo(this, 161, 57, this.textureX, this.textureY);
        this.baseModel[6] = new ModelRendererTurbo(this, 249, 65, this.textureX, this.textureY);
        this.baseModel[7] = new ModelRendererTurbo(this, 337, 73, this.textureX, this.textureY);
        this.baseModel[8] = new ModelRendererTurbo(this, 393, 89, this.textureX, this.textureY);
        this.baseModel[9] = new ModelRendererTurbo(this, 1, 1, this.textureX, this.textureY);
        this.baseModel[10] = new ModelRendererTurbo(this, 73, 1, this.textureX, this.textureY);
        this.baseModel[11] = new ModelRendererTurbo(this, 217, 1, this.textureX, this.textureY);
        this.baseModel[12] = new ModelRendererTurbo(this, 297, 1, this.textureX, this.textureY);
        this.baseModel[0].func_78790_a(0.0f, 0.0f, 0.0f, 7, 97, 50, 0.0f);
        this.baseModel[0].func_78793_a(1.0f, -96.0f, -17.0f);
        this.baseModel[1].addShapeBox(0.0f, 0.0f, 0.0f, 14, 97, 6, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f, 0.0f, 0.0f, 0.05f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f, 0.0f, 0.0f, 0.05f);
        this.baseModel[1].func_78793_a(-7.1f, -96.0f, -17.1f);
        this.baseModel[2].addShapeBox(0.0f, 0.0f, 0.0f, 14, 98, 6, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f, 0.0f, 0.0f, 0.05f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f, 0.0f, 0.0f, 0.05f);
        this.baseModel[2].func_78793_a(-7.0f, -96.0f, 27.0f);
        this.baseModel[3].addShapeBox(0.0f, 0.0f, 0.0f, 14, 3, 50, 0.0f, 0.0f, 0.0f, -0.05f, -7.0f, 0.0f, -0.05f, -7.0f, 0.0f, -0.05f, 0.0f, 0.0f, -0.05f, 0.0f, 0.0f, -0.05f, 0.0f, 0.0f, -0.05f, 0.0f, 0.0f, -0.05f, 0.0f, 0.0f, -0.05f);
        this.baseModel[3].func_78793_a(1.0f, -3.0f, -17.0f);
        this.baseModel[4].addShapeBox(0.0f, 0.0f, 0.0f, 15, 15, 50, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.baseModel[4].func_78793_a(-4.0f, -116.0f, -17.0f);
        this.baseModel[5].addShapeBox(0.0f, 0.0f, 0.0f, 15, 2, 50, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.baseModel[5].func_78793_a(-4.0f, -118.0f, -17.0f);
        this.baseModel[6].addShapeBox(0.0f, 0.0f, 0.0f, 15, 2, 50, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f);
        this.baseModel[6].func_78793_a(-4.0f, -101.0f, -17.0f);
        this.baseModel[7].addShapeBox(0.0f, 0.0f, 0.0f, 2, 15, 50, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f);
        this.baseModel[7].func_78793_a(-6.0f, -116.0f, -17.0f);
        this.baseModel[8].addShapeBox(0.0f, 0.0f, 0.0f, 2, 15, 50, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.baseModel[8].func_78793_a(11.0f, -116.0f, -17.0f);
        this.baseModel[9].addShapeBox(0.0f, 0.0f, 0.0f, 15, 5, 2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f);
        this.baseModel[9].func_78793_a(-4.0f, -101.0f, -13.0f);
        this.baseModel[10].addShapeBox(0.0f, 0.0f, 0.0f, 15, 5, 2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f);
        this.baseModel[10].func_78793_a(-4.0f, -101.0f, -9.0f);
        this.baseModel[11].addShapeBox(0.0f, 0.0f, 0.0f, 15, 5, 2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f);
        this.baseModel[11].func_78793_a(-4.0f, -101.0f, 27.0f);
        this.baseModel[12].addShapeBox(0.0f, 0.0f, 0.0f, 15, 5, 2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f, -4.0f, 0.0f, 0.0f);
        this.baseModel[12].func_78793_a(-4.0f, -101.0f, 23.0f);
        this.translateAll(0.0f, 0.0f, 0.0f);
        this.flipAll();
    }
}

