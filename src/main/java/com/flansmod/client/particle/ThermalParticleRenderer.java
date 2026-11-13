/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 */
package com.flansmod.client.particle;

import com.flansmod.client.FlansModClient;
import net.minecraft.client.renderer.Tessellator;

final class ThermalParticleRenderer {
    private ThermalParticleRenderer() {
    }

    static void setColor(Tessellator tessellator, float red, float green, float blue, float alpha) {
        if (FlansModClient.isThermalVisionActive()) {
            tessellator.func_78369_a(1.0f, 0.0f, 1.0f, alpha);
        } else {
            tessellator.func_78369_a(red, green, blue, alpha);
        }
    }
}

