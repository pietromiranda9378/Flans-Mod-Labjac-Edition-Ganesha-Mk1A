/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderFlagOverlay {
    public static ResourceLocation flag = null;
    public static ResourceLocation overlay = null;
    public static String title = "";
    public static String zone = "";
    public static int color = 0xFF0000;
    public static long startingTime;
    public static int ttl;
    public static boolean holyland;
    private static ScaledResolution res;
    int delay;

    public static void drawFlag() {
        long endTime = startingTime + (long)ttl;
        if (endTime < System.currentTimeMillis()) {
            return;
        }
        GL11.glPushMatrix();
        Minecraft minecraft = Minecraft.func_71410_x();
        res = new ScaledResolution(minecraft, minecraft.field_71443_c, minecraft.field_71440_d);
        int width = res.func_78326_a();
        int height = res.func_78328_b();
        double posX = (double)width / 2.0;
        double posY = 30.0;
        GL11.glTranslated((double)posX, (double)posY, (double)0.0);
        byte r = (byte)(((color & 0xFF0000) >> 16) / 2);
        byte g = (byte)(((color & 0xFF00) >> 8) / 2);
        byte b = (byte)((color & 0xFF) / 2);
        int alpha = (int)((endTime - System.currentTimeMillis()) * 256L / 1000L);
        if (alpha > 255) {
            alpha = 255;
        }
        if (alpha > 10) {
            GL11.glEnable((int)3042);
            OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
            if (flag != null) {
                minecraft.func_110434_K().func_110577_a(flag);
                GL11.glColor4b((byte)r, (byte)g, (byte)b, (byte)((byte)(alpha / 2)));
                RenderFlagOverlay.drawRectangle(0.0, 0.0);
            }
            if (overlay != null) {
                minecraft.func_110434_K().func_110577_a(overlay);
                GL11.glColor4b((byte)127, (byte)127, (byte)127, (byte)((byte)(alpha / 2)));
                RenderFlagOverlay.drawRectangle(0.0, 0.0);
            }
            FontRenderer font = minecraft.field_71466_p;
            String s = title.replace('_', ' ');
            int w = font.func_78256_a(s);
            font.func_78276_b(s, -w / 2, (int)posY, color | alpha << 24);
            if (holyland) {
                String s2 = "- Core Territory -";
                int w2 = font.func_78256_a(s);
                font.func_78276_b(s2, -w / 2, (int)(posY + 20.0), color | alpha << 24);
            }
            s = zone.replace('_', ' ');
            w = font.func_78256_a(s);
            font.func_78276_b(s, -w / 2, (int)(posY + 10.0), color | alpha << 24);
            GL11.glColor4b((byte)127, (byte)127, (byte)127, (byte)127);
            GL11.glDisable((int)3042);
        }
        GL11.glPopMatrix();
    }

    private static void drawRectangle(double posX, double posY) {
        int hor = 30;
        int ver = 20;
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78382_b();
        tessellator.func_78374_a(posX - (double)hor, posY - (double)ver, 0.0, 0.0, 0.0);
        tessellator.func_78374_a(posX - (double)hor, posY + (double)ver, 0.0, 0.0, 1.0);
        tessellator.func_78374_a(posX + (double)hor, posY + (double)ver, 0.0, 1.0, 1.0);
        tessellator.func_78374_a(posX + (double)hor, posY - (double)ver, 0.0, 1.0, 0.0);
        tessellator.func_78381_a();
    }

    static {
        ttl = 5000;
        holyland = false;
        res = null;
    }
}

