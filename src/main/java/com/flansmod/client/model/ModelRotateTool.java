/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 */
package com.flansmod.client.model;

import com.flansmod.client.tmt.ModelRendererTurbo;
import net.minecraft.client.model.ModelBase;

public class ModelRotateTool
extends ModelBase {
    public ModelRendererTurbo[] rotateTool = new ModelRendererTurbo[3];
    int textureX = 128;
    int textureY = 32;

    public ModelRotateTool() {
        this.rotateTool[0] = new ModelRendererTurbo(this, 1, 1, this.textureX, this.textureY);
        this.rotateTool[1] = new ModelRendererTurbo(this, 25, 1, this.textureX, this.textureY);
        this.rotateTool[2] = new ModelRendererTurbo(this, 1, 17, this.textureX, this.textureY);
        this.rotateTool[0].addShapeBox(-0.5f, -0.5f, 0.0f, 1, 1, 9, 0.0f, 0.0f, 0.0f, 33.0f, 0.0f, 0.0f, 33.0f, 0.0f, 0.0f, 24.0f, 0.0f, 0.0f, 24.0f, 0.0f, 0.0f, 33.0f, 0.0f, 0.0f, 33.0f, 0.0f, 0.0f, 24.0f, 0.0f, 0.0f, 24.0f);
        this.rotateTool[0].func_78793_a(0.0f, 0.0f, 0.0f);
        this.rotateTool[1].addShapeBox(-0.5f, -0.5f, 0.0f, 1, 5, 9, 0.0f, 0.0f, 87.0f, 0.5f, 0.0f, 87.0f, 0.5f, 0.0f, 87.0f, -8.5f, 0.0f, 87.0f, -8.5f, 0.0f, 60.0f, 0.5f, 0.0f, 60.0f, 0.5f, 0.0f, 60.0f, -8.5f, 0.0f, 60.0f, -8.5f);
        this.rotateTool[1].func_78793_a(0.0f, 0.0f, 0.0f);
        this.rotateTool[2].addShapeBox(-26.5f, -0.5f, -0.5f, 53, 1, 1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.rotateTool[2].func_78793_a(0.0f, 0.0f, 0.0f);
        this.flipAll();
    }

    public void renderRotateTool(float f) {
        this.render(this.rotateTool, f);
    }

    public void render(ModelRendererTurbo[] flash, float f) {
        for (ModelRendererTurbo model : flash) {
            if (model == null) continue;
            model.func_78785_a(f);
        }
    }

    protected void flipAll() {
        for (ModelRendererTurbo model : this.rotateTool) {
            model.doMirror(false, true, true);
            model.func_78793_a(model.field_78800_c, -model.field_78797_d, -model.field_78798_e);
        }
    }
}

