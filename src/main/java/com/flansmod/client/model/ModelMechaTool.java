/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.driveables.mechas.EntityMecha;
import net.minecraft.client.model.ModelBase;
import org.lwjgl.opengl.GL11;

public class ModelMechaTool
extends ModelBase {
    public ModelRendererTurbo[] baseModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] drillModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] sawModel = new ModelRendererTurbo[0];

    public void render(EntityMecha mecha, float f1) {
        float f5 = 0.0625f;
        for (ModelRendererTurbo model : this.baseModel) {
            model.func_78785_a(f5);
        }
    }

    public void renderDrill(EntityMecha mecha, float f1) {
        float f5 = 0.0625f;
        for (ModelRendererTurbo model : this.drillModel) {
            model.func_78785_a(f5);
        }
    }

    public void renderSaw(EntityMecha mecha, float f1, boolean spin) {
        float f5 = 0.0625f;
        for (ModelRendererTurbo model : this.sawModel) {
            GL11.glPushMatrix();
            if (spin) {
                GL11.glTranslatef((float)(model.field_78800_c / 16.0f), (float)(model.field_78797_d / 16.0f), (float)(model.field_78798_e / 16.0f));
                GL11.glRotatef((float)(25.0f * (float)mecha.field_70173_aa), (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glTranslatef((float)(-model.field_78800_c / 16.0f), (float)(-model.field_78797_d / 16.0f), (float)(-model.field_78798_e / 16.0f));
            }
            model.func_78785_a(f5);
            GL11.glPopMatrix();
        }
    }
}

