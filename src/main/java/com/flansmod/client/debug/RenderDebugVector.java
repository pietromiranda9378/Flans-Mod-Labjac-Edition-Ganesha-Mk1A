/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.debug;

import com.flansmod.client.debug.EntityDebugVector;
import com.flansmod.common.FlansMod;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderDebugVector
extends Render {
    public void func_76986_a(Entity entity, double d0, double d1, double d2, float f, float f1) {
        if (!FlansMod.DEBUG) {
            return;
        }
        EntityDebugVector ent = (EntityDebugVector)entity;
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2929);
        GL11.glColor3f((float)ent.red, (float)ent.green, (float)ent.blue);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d0), (float)((float)d1), (float)((float)d2));
        GL11.glLineWidth((float)5.0f);
        GL11.glBegin((int)3);
        GL11.glVertex3f((float)0.0f, (float)0.0f, (float)0.0f);
        GL11.glVertex3f((float)ent.vector.x, (float)ent.vector.y, (float)ent.vector.z);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return null;
    }
}

