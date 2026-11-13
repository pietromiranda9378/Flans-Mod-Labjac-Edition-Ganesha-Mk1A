/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.debug;

import com.flansmod.client.debug.EntityDebugAABB;
import com.flansmod.common.FlansMod;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderDebugAABB
extends Render {
    public void func_76986_a(Entity entity, double d0, double d1, double d2, float f, float f1) {
        EntityDebugAABB ent = (EntityDebugAABB)entity;
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        if (FlansMod.DEBUG) {
            GL11.glColor4f((float)5.0f, (float)5.0f, (float)5.0f, (float)0.5f);
        } else {
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)5.0f, (float)0.3f);
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d0), (float)((float)d1), (float)((float)d2));
        GL11.glRotatef((float)(-ent.field_70177_z), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)ent.field_70125_A, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)ent.rotationRoll, (float)0.0f, (float)0.0f, (float)1.0f);
        RenderDebugAABB.func_76980_a((AxisAlignedBB)AxisAlignedBB.func_72330_a((double)ent.offset.x, (double)ent.offset.y, (double)ent.offset.z, (double)(ent.offset.x + ent.vector.x), (double)(ent.offset.y + ent.vector.y), (double)(ent.offset.z + ent.vector.z)));
        GL11.glPopMatrix();
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2929);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return null;
    }
}

