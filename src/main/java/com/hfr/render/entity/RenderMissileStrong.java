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

import com.hfr.entity.missile.EntityMissileEMPStrong;
import com.hfr.entity.missile.EntityMissileIncendiaryStrong;
import com.hfr.entity.missile.EntityMissileStrong;
import com.hfr.main.ResourceManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderMissileStrong
extends Render {
    public void func_76986_a(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        if (p_76986_1_.func_70096_w().func_75679_c(9) == 1) {
            return;
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)p_76986_2_), (float)((float)p_76986_4_), (float)((float)p_76986_6_));
        GL11.glScalef((float)1.5f, (float)1.5f, (float)1.5f);
        GL11.glRotatef((float)(p_76986_1_.field_70126_B + (p_76986_1_.field_70177_z - p_76986_1_.field_70126_B) * p_76986_9_ - 90.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(p_76986_1_.field_70127_C + (p_76986_1_.field_70125_A - p_76986_1_.field_70127_C) * p_76986_9_), (float)0.0f, (float)0.0f, (float)1.0f);
        if (p_76986_1_ instanceof EntityMissileStrong) {
            this.func_110776_a(ResourceManager.missileStrong_HE_tex);
        }
        if (p_76986_1_ instanceof EntityMissileIncendiaryStrong) {
            this.func_110776_a(ResourceManager.missileStrong_IN_tex);
        }
        if (p_76986_1_ instanceof EntityMissileEMPStrong) {
            this.func_110776_a(ResourceManager.missileStrong_EMP_tex);
        }
        GL11.glShadeModel((int)7425);
        ResourceManager.missileStrong.renderAll();
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return ResourceManager.missileStrong_HE_tex;
    }
}

