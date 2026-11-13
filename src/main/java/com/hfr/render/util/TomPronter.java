/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.TextureManager
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.util;

import com.hfr.loader.HmfController;
import com.hfr.main.ResourceManager;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import org.lwjgl.opengl.GL11;

public class TomPronter {
    public static void prontTom(int type) {
        GL11.glPushMatrix();
        GL11.glDisable((int)2884);
        GL11.glDisable((int)2896);
        GL11.glRotatef((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glScalef((float)1.0f, (float)2.0f, (float)1.0f);
        TextureManager tex = Minecraft.func_71410_x().func_110434_K();
        tex.func_110577_a(ResourceManager.tom_main_tex);
        ResourceManager.tom_main.renderAll();
        HmfController.setMod(50000.0, 2500.0);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glDisable((int)3008);
        float rot = -System.currentTimeMillis() / 10L % 360L;
        GL11.glScalef((float)0.8f, (float)5.0f, (float)0.8f);
        Random rand = new Random(0L);
        if (type == 0) {
            tex.func_110577_a(ResourceManager.tom_flame_tex);
        }
        if (type == 1) {
            tex.func_110577_a(ResourceManager.tom_flame_o_tex);
        }
        for (int i = 0; i < 20; ++i) {
            int r = rand.nextInt(90);
            GL11.glRotatef((float)(rot + (float)r), (float)0.0f, (float)1.0f, (float)0.0f);
            ResourceManager.tom_flame.renderAll();
            GL11.glRotatef((float)rot, (float)0.0f, (float)-1.0f, (float)0.0f);
            GL11.glScalef((float)-1.015f, (float)0.9f, (float)1.015f);
        }
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3008);
        GL11.glEnable((int)2884);
        GL11.glEnable((int)2896);
        HmfController.resetMod();
        GL11.glPopMatrix();
    }
}

