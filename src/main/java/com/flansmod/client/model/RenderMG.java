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
import com.flansmod.client.model.ModelMG;
import com.flansmod.common.guns.EntityMG;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderMG
extends Render {
    public RenderMG() {
        this.field_76989_e = 0.5f;
    }

    public void render(EntityMG mg, double d, double d1, double d2, float f, float f1) {
        this.func_110777_b(mg);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        GL11.glRotatef((float)(180.0f - (float)mg.direction * 90.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        ModelMG model = mg.type.deployableModel;
        if (model != null) {
            model.renderBipod(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, mg);
            GL11.glRotatef((float)(-(mg.field_70126_B + (mg.field_70177_z - mg.field_70126_B) * f1)), (float)0.0f, (float)1.0f, (float)0.0f);
            model.renderGun(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, f1, mg);
        }
        GL11.glPopMatrix();
    }

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.render((EntityMG)entity, d, d1, d2, f, f1);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return FlansModResourceHandler.getDeployableTexture(((EntityMG)entity).type);
    }
}

