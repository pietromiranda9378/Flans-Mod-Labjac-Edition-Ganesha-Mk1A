/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.model.ModelAAGun;
import com.flansmod.common.guns.EntityAAGun;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderAAGun
extends Render {
    public RenderAAGun() {
        this.field_76989_e = 1.0f;
    }

    public void render(EntityAAGun aa, double d, double d1, double d2, float f, float f1) {
        float dYaw;
        if (aa.field_70154_o != null && aa.field_70154_o.getClass().toString().indexOf("mcheli.aircraft.MCH_EntitySeat") > 0) {
            return;
        }
        this.func_110777_b(aa);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
        for (dYaw = aa.gunYaw - aa.prevGunYaw; dYaw > 180.0f; dYaw -= 360.0f) {
        }
        while (dYaw <= -180.0f) {
            dYaw += 360.0f;
        }
        ModelAAGun modelAAGun = aa.type.model;
        if (modelAAGun != null) {
            modelAAGun.renderBase(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, aa);
            GL11.glRotatef((float)(180.0f - (aa.prevGunYaw + dYaw * f1)), (float)0.0f, (float)1.0f, (float)0.0f);
            modelAAGun.renderGun(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, aa);
        }
        GL11.glPopMatrix();
    }

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.render((EntityAAGun)entity, d, d1, d2, f, f1);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return FlansModResourceHandler.getTexture(((EntityAAGun)entity).type);
    }
}

