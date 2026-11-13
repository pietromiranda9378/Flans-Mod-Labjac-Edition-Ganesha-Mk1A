/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.model.ModelDriveable;
import com.flansmod.client.model.ModelPlane;
import com.flansmod.client.model.ModelVehicle;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.paintjob.Paintjob;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderDriveableWreck
extends Render {
    public RenderDriveableWreck() {
        this.field_76989_e = 1.0f;
    }

    public void render(EntityDriveableWreck wreck, double x, double y, double z, float yaw, float partialTicks) {
        boolean darkenWreck;
        float dRoll;
        float dPitch;
        float dYaw;
        ModelDriveable model;
        DriveableType type = wreck.getDriveableType();
        if (type == null || type.model == null) {
            return;
        }
        boolean customWreckModel = type.wreckModelObj != null;
        boolean customWreckTexture = type.wreckTexture != null && type.wreckTexture.length() > 0;
        ModelDriveable modelDriveable = model = customWreckModel ? type.wreckModelObj : type.model;
        if (customWreckTexture) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(type.wreckTexture));
        } else if (type.wreckModelObj == null) {
            this.func_110776_a(this.func_110775_a(wreck));
        } else {
            this.func_110776_a(FlansModResourceHandler.getTexture(type));
        }
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)x), (float)((float)y), (float)((float)z));
        for (dYaw = wreck.axes.getYaw() - wreck.field_70126_B; dYaw > 180.0f; dYaw -= 360.0f) {
        }
        while (dYaw <= -180.0f) {
            dYaw += 360.0f;
        }
        for (dPitch = wreck.axes.getPitch() - wreck.field_70127_C; dPitch > 180.0f; dPitch -= 360.0f) {
        }
        while (dPitch <= -180.0f) {
            dPitch += 360.0f;
        }
        for (dRoll = wreck.axes.getRoll() - wreck.prevRotationRoll; dRoll > 180.0f; dRoll -= 360.0f) {
        }
        while (dRoll <= -180.0f) {
            dRoll += 360.0f;
        }
        GL11.glRotatef((float)(180.0f - wreck.field_70126_B - dYaw * partialTicks), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(wreck.field_70127_C + dPitch * partialTicks), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)(wreck.prevRotationRoll + dRoll * partialTicks), (float)1.0f, (float)0.0f, (float)0.0f);
        if (type instanceof VehicleType) {
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        GL11.glScalef((float)type.modelScale, (float)type.modelScale, (float)type.modelScale);
        boolean bl = darkenWreck = !customWreckModel || !customWreckTexture;
        if (darkenWreck) {
            GL11.glColor4f((float)0.28f, (float)0.28f, (float)0.28f, (float)1.0f);
        }
        if (model instanceof ModelVehicle && type instanceof VehicleType) {
            ((ModelVehicle)model).renderWreck(wreck, (VehicleType)type, 0.0625f, customWreckModel);
        } else if (model instanceof ModelPlane && type instanceof PlaneType) {
            ((ModelPlane)model).renderWreck(wreck, (PlaneType)type, 0.0625f);
        } else {
            model.render(type);
        }
        if (darkenWreck) {
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
        GL11.glPopMatrix();
    }

    public void func_76986_a(Entity entity, double x, double y, double z, float yaw, float partialTicks) {
        this.render((EntityDriveableWreck)entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        DriveableType type = ((EntityDriveableWreck)entity).getDriveableType();
        if (type == null) {
            return null;
        }
        Paintjob paintjob = type.getPaintjob(((EntityDriveableWreck)entity).paintjobID);
        return FlansModResourceHandler.getPaintjobTexture(paintjob);
    }
}

