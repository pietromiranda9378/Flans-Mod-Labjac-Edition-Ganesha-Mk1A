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

import com.hfr.entity.missile.EntityMissileCruise1;
import com.hfr.entity.missile.EntityMissileDevon1;
import com.hfr.entity.missile.EntityMissileDevon2;
import com.hfr.entity.missile.EntityMissileDevon3;
import com.hfr.main.ResourceManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderMissileSpear
extends Render {
    public void func_76986_a(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)p_76986_2_), (float)((float)p_76986_4_), (float)((float)p_76986_6_));
        GL11.glRotatef((float)(p_76986_1_.field_70126_B + (p_76986_1_.field_70177_z - p_76986_1_.field_70126_B) * p_76986_9_ - 90.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(p_76986_1_.field_70127_C + (p_76986_1_.field_70125_A - p_76986_1_.field_70127_C) * p_76986_9_), (float)0.0f, (float)0.0f, (float)1.0f);
        this.func_110776_a(this.func_110775_a(p_76986_1_));
        GL11.glShadeModel((int)7425);
        ResourceManager.slbm_spear.renderAll();
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        if (entity instanceof EntityMissileDevon1) {
            return ResourceManager.missile_devon1_tex;
        }
        if (entity instanceof EntityMissileDevon2) {
            return ResourceManager.missile_devon2_tex;
        }
        if (entity instanceof EntityMissileDevon3) {
            return ResourceManager.missile_devon3_tex;
        }
        if (entity instanceof EntityMissileCruise1) {
            return ResourceManager.missile_cruise_at1_tex;
        }
        return ResourceManager.slbm_spear_tex;
    }
}

