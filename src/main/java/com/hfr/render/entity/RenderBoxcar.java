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

import com.hfr.main.ResourceManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderBoxcar
extends Render {
    public void func_76986_a(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)p_76986_2_), (float)((float)p_76986_4_ + 1.0f), (float)((float)p_76986_6_));
        GL11.glRotatef((float)(System.currentTimeMillis() / 5L % 360L), (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_110776_a(ResourceManager.boxcar_tex);
        ResourceManager.boxcar.renderAll();
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return ResourceManager.boxcar_tex;
    }
}

