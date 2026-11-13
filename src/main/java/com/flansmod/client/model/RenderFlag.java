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

import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.ModelFlagpole;
import com.flansmod.common.teams.EntityFlag;
import com.flansmod.common.teams.EntityFlagpole;
import com.flansmod.common.teams.Team;
import java.util.List;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderFlag
extends Render {
    private static final ResourceLocation texture = new ResourceLocation("flansmod", "teamsMod/Flagpole.png");
    public ModelFlagpole modelFlagpole = new ModelFlagpole();
    public static float angle;

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.func_110777_b(entity);
        EntityFlag flag = (EntityFlag)entity;
        int teamID = flag.getTeamID();
        Team team = FlansModClient.getTeam(teamID);
        if (team == null) {
            switch (teamID) {
                case 0: {
                    GL11.glColor3f((float)0.5019608f, (float)0.5019608f, (float)0.5019608f);
                    break;
                }
                case 1: {
                    GL11.glColor3f((float)0.2509804f, (float)0.2509804f, (float)0.2509804f);
                    break;
                }
                case 2: {
                    GL11.glColor3f((float)0.6313726f, (float)0.49803922f, (float)1.0f);
                    break;
                }
                case 3: {
                    GL11.glColor3f((float)1.0f, (float)0.49803922f, (float)0.7137255f);
                }
            }
        } else {
            int colour = team.teamColour;
            GL11.glColor3f((float)((float)(colour >> 16 & 0xFF) / 255.0f), (float)((float)(colour >> 8 & 0xFF) / 255.0f), (float)((float)(colour & 0xFF) / 255.0f));
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        GL11.glRotatef((float)f, (float)0.0f, (float)1.0f, (float)0.0f);
        List ents = flag.field_70170_p.func_72872_a(EntityFlagpole.class, flag.field_70121_D.func_72314_b(1.0, 2.0, 1.0));
        if (ents.size() == 0) {
            GL11.glRotatef((float)angle, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)0.5f, (float)0.0f, (float)0.0f);
        }
        GL11.glScalef((float)-1.0f, (float)-1.0f, (float)1.0f);
        this.modelFlagpole.renderFlag(0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f, flag);
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        return texture;
    }
}

