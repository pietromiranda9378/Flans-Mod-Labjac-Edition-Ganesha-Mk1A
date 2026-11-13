/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.entity;

import com.hfr.entity.missile.EntityMissileShell;
import com.hfr.entity.projectile.EntityShell;
import com.hfr.render.util.TomPronter;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderTom
extends Render {
    public void func_76986_a(Entity entity, double x, double y, double z, float f0, float f1) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)x, (double)y, (double)z);
        GL11.glRotatef((float)(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * f1 - 90.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * f1), (float)0.0f, (float)0.0f, (float)1.0f);
        int i = 0;
        if (entity instanceof EntityShell || entity instanceof EntityMissileShell) {
            i = 1;
        }
        TomPronter.prontTom(i);
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return null;
    }
}

