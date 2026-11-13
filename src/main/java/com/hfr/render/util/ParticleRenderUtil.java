/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.entity.Entity
 */
package com.hfr.render.util;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;

public class ParticleRenderUtil {
    public static void doRender(Entity p_76986_1_, double x, double y, double z, Tessellator tessellator) {
    }

    private static void func_77026_a(Tessellator tess, double x, double y, double z) {
        tess.func_78374_a(x - 1.0, y - 1.0, z, 1.0, 0.0);
        tess.func_78374_a(x - 1.0, y + 1.0, z, 0.0, 0.0);
        tess.func_78374_a(x + 1.0, y + 1.0, z, 0.0, 1.0);
        tess.func_78374_a(x + 1.0, y - 1.0, z, 1.0, 1.0);
    }
}

