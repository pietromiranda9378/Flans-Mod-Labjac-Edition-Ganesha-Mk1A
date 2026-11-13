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

import com.flansmod.client.model.ModelFlagpole;
import com.flansmod.common.teams.EntityFlagpole;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderFlagpole
extends Render {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "teamsMod/Flagpole.png");
    public ModelFlagpole modelFlagpole = new ModelFlagpole();

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.func_110777_b(entity);
        EntityFlagpole flagpole = (EntityFlagpole)entity;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        GL11.glRotatef((float)f, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glScalef((float)-1.0f, (float)-1.0f, (float)1.0f);
        GL11.glColor3f((float)1.0f, (float)1.0f, (float)1.0f);
        this.modelFlagpole.renderPole(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, flagpole);
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return texture;
    }
}

