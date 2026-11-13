/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 */
package com.hfr.tmt;

import com.hfr.tmt.ModelRendererTurbo;
import net.minecraft.client.model.ModelBase;

public class ModelItemHolder
extends ModelBase {
    public ModelRendererTurbo[] baseModel;

    public void render() {
        float f5 = 0.0625f;
        for (ModelRendererTurbo model : this.baseModel) {
            model.func_78785_a(f5);
        }
    }

    public void flipAll() {
        this.flip(this.baseModel);
    }

    protected void flip(ModelRendererTurbo[] model) {
        for (ModelRendererTurbo part : model) {
            part.doMirror(false, true, true);
            part.func_78793_a(part.field_78800_c, -part.field_78797_d, -part.field_78798_e);
        }
    }

    public void translateAll(float x, float y, float z) {
        this.translate(this.baseModel, x, y, z);
    }

    protected void translate(ModelRendererTurbo[] model, float x, float y, float z) {
        for (ModelRendererTurbo mod : model) {
            mod.field_78800_c += x;
            mod.field_78797_d += y;
            mod.field_78798_e += z;
        }
    }
}

