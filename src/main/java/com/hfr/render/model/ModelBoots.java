/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.entity.Entity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.model;

import com.hfr.tmt.ModelCustomArmor;
import com.hfr.tmt.ModelRendererTurbo;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public class ModelBoots
extends ModelCustomArmor {
    public ModelBoots() {
        this.leftLegModel = new ModelRendererTurbo[3];
        this.rightLegModel = new ModelRendererTurbo[3];
        this.field_78090_t = 512;
        this.field_78089_u = 512;
        float scale = 0.1f;
        this.leftLegModel[0] = new ModelRendererTurbo((ModelBase)this, 161, 17);
        this.leftLegModel[0].addBox(-2.0f, 9.0f, -2.75f, 4, 1, 1, scale, 1.0f);
        this.leftLegModel[0].func_78793_a(0.0f, 0.0f, 0.0f);
        this.leftLegModel[0].func_78787_b(512, 512);
        this.leftLegModel[0].field_78809_i = true;
        this.leftLegModel[1] = new ModelRendererTurbo((ModelBase)this, 169, 17);
        this.leftLegModel[1].addBox(-2.0f, 7.049999f, -2.0f, 4, 5, 4, scale, 1.0f);
        this.leftLegModel[1].func_78793_a(0.0f, 0.0f, 0.0f);
        this.leftLegModel[1].func_78787_b(512, 512);
        this.leftLegModel[1].field_78809_i = true;
        this.leftLegModel[2] = new ModelRendererTurbo((ModelBase)this, 185, 17);
        this.leftLegModel[2].addBox(-2.0f, 10.0f, -2.75f, 4, 2, 1, scale, 1.0f);
        this.leftLegModel[2].func_78793_a(0.0f, 0.0f, 0.0f);
        this.leftLegModel[2].func_78787_b(512, 512);
        this.leftLegModel[2].field_78809_i = true;
        this.rightLegModel[0] = new ModelRendererTurbo((ModelBase)this, 217, 17);
        this.rightLegModel[0].addBox(-2.0f, 7.049999f, -2.0f, 4, 5, 4, scale, 1.0f);
        this.rightLegModel[0].func_78793_a(0.0f, 0.0f, 0.0f);
        this.rightLegModel[0].func_78787_b(512, 512);
        this.rightLegModel[0].field_78809_i = true;
        this.rightLegModel[1] = new ModelRendererTurbo((ModelBase)this, 209, 17);
        this.rightLegModel[1].addBox(-2.0f, 10.0f, -2.75f, 4, 2, 1, scale, 1.0f);
        this.rightLegModel[1].func_78793_a(0.0f, 0.0f, 0.0f);
        this.rightLegModel[1].func_78787_b(512, 512);
        this.rightLegModel[1].field_78809_i = true;
        this.rightLegModel[2] = new ModelRendererTurbo((ModelBase)this, 233, 17);
        this.rightLegModel[2].addBox(-2.0f, 9.0f, -2.75f, 4, 1, 1, scale, 1.0f);
        this.rightLegModel[2].func_78793_a(0.0f, 0.0f, 0.0f);
        this.rightLegModel[2].func_78787_b(512, 512);
        this.rightLegModel[2].field_78809_i = true;
    }

    @Override
    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        GL11.glPushMatrix();
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        GL11.glPopMatrix();
    }
}

