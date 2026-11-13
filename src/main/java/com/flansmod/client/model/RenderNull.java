/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.common.FlansMod;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderNull
extends Render {
    private static final ResourceLocation texture = new ResourceLocation("Flan", "null.png");
    protected ModelBase model;

    public RenderNull() {
        this.field_76989_e = 0.0f;
    }

    public void func_157_a(Entity entity, double d, double d1, double d2, float f, float f1) {
    }

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        if (FlansMod.DEBUG) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
            GL11.glRotatef((float)(-entity.field_70177_z), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glDisable((int)3553);
            GL11.glEnable((int)3042);
            GL11.glColor4f((float)0.0f, (float)0.0f, (float)1.0f, (float)0.3f);
            GL11.glScalef((float)-1.0f, (float)1.0f, (float)-1.0f);
            RenderNull.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)-0.25, (double)-0.25, (double)-0.25, (double)0.25, (double)0.25, (double)0.25));
            GL11.glEnable((int)3553);
            GL11.glEnable((int)2929);
            GL11.glDisable((int)3042);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GL11.glPopMatrix();
        }
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return texture;
    }
}

