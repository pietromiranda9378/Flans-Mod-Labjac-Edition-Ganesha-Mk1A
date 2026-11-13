/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 */
package com.flansmod.client.model;

import com.flansmod.client.tmt.ModelRendererTurbo;
import net.minecraft.client.model.ModelBase;

public class ModelMuzzleSmoke
extends ModelBase {
    public ModelRendererTurbo[] smokeModel = new ModelRendererTurbo[0];

    public void renderSmoke(float f) {
        this.render(this.smokeModel, f);
    }

    public void render(ModelRendererTurbo[] smoke, float f) {
        for (ModelRendererTurbo model : smoke) {
            if (model == null) continue;
            model.func_78785_a(f);
        }
    }

    protected void flipAll() {
        for (ModelRendererTurbo model : this.smokeModel) {
            model.doMirror(false, true, true);
            model.func_78793_a(model.field_78800_c, -model.field_78797_d, -model.field_78798_e);
        }
    }
}

