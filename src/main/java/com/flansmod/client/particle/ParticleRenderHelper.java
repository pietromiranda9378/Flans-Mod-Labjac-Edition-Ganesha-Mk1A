/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.particle;

import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;

final class ParticleRenderHelper {
    private ParticleRenderHelper() {
    }

    static void drawDepthCutout(Tessellator tessellator, float alphaCutoff, float xPos, float yPos, float zPos, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ, float scale) {
        GL11.glPushAttrib((int)24832);
        GL11.glEnable((int)3008);
        GL11.glEnable((int)2929);
        GL11.glDisable((int)3042);
        GL11.glAlphaFunc((int)516, (float)alphaCutoff);
        GL11.glColorMask((boolean)false, (boolean)false, (boolean)false, (boolean)false);
        GL11.glDepthMask((boolean)true);
        tessellator.func_78382_b();
        tessellator.func_78386_a(1.0f, 1.0f, 1.0f);
        ParticleRenderHelper.addBillboard(tessellator, xPos, yPos, zPos, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ, scale);
        tessellator.func_78381_a();
        GL11.glPopAttrib();
    }

    static void addBillboard(Tessellator tessellator, float xPos, float yPos, float zPos, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ, float scale) {
        tessellator.func_78374_a((double)(xPos - rotationX * scale - rotationXY * scale), (double)(yPos - rotationZ * scale), (double)(zPos - rotationYZ * scale - rotationXZ * scale), 0.0, 1.0);
        tessellator.func_78374_a((double)(xPos - rotationX * scale + rotationXY * scale), (double)(yPos + rotationZ * scale), (double)(zPos - rotationYZ * scale + rotationXZ * scale), 1.0, 1.0);
        tessellator.func_78374_a((double)(xPos + rotationX * scale + rotationXY * scale), (double)(yPos + rotationZ * scale), (double)(zPos + rotationYZ * scale + rotationXZ * scale), 1.0, 0.0);
        tessellator.func_78374_a((double)(xPos + rotationX * scale - rotationXY * scale), (double)(yPos - rotationZ * scale), (double)(zPos + rotationYZ * scale - rotationXZ * scale), 0.0, 0.0);
    }
}

