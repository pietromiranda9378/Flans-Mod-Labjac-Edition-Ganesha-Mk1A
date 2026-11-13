/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.Vec3
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.util;

import java.util.Random;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderSparks {
    public static void renderSpark(int seed, double x, double y, double z, float length, int min, int max, int color1, int color2) {
        GL11.glPushMatrix();
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glLineWidth((float)3.0f);
        Tessellator tessellator = Tessellator.field_78398_a;
        Random rand = new Random(seed);
        Vec3 vec = Vec3.func_72443_a((double)(rand.nextDouble() - 0.5), (double)(rand.nextDouble() - 0.5), (double)(rand.nextDouble() - 0.5));
        vec = vec.func_72432_b();
        for (int i = 0; i < min + rand.nextInt(max); ++i) {
            double prevX = x;
            double prevY = y;
            double prevZ = z;
            Vec3 dir = vec.func_72432_b();
            dir.field_72450_a *= (double)(length * rand.nextFloat());
            dir.field_72448_b *= (double)(length * rand.nextFloat());
            dir.field_72449_c *= (double)(length * rand.nextFloat());
            x = prevX + dir.field_72450_a;
            y = prevY + dir.field_72448_b;
            z = prevZ + dir.field_72449_c;
            GL11.glLineWidth((float)5.0f);
            tessellator.func_78371_b(3);
            tessellator.func_78378_d(color1);
            tessellator.func_78377_a(prevX, prevY, prevZ);
            tessellator.func_78377_a(x, y, z);
            tessellator.func_78381_a();
            GL11.glLineWidth((float)2.0f);
            tessellator.func_78371_b(3);
            tessellator.func_78378_d(color2);
            tessellator.func_78377_a(prevX, prevY, prevZ);
            tessellator.func_78377_a(x, y, z);
            tessellator.func_78381_a();
        }
        GL11.glEnable((int)2896);
        GL11.glEnable((int)3553);
        GL11.glPopMatrix();
    }
}

