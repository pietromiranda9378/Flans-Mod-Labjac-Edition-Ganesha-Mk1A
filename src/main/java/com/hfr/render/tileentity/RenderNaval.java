/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import com.hfr.tileentity.weapon.TileEntityNaval;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderNaval
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        GL11.glShadeModel((int)7425);
        GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.naval_base_tex);
        ResourceManager.naval_base.renderAll();
        TileEntityNaval gun = (TileEntityNaval)tile;
        float yaw = gun.yaw;
        float pitch = gun.pitch;
        if (System.currentTimeMillis() < gun.startTime + (long)TileEntityNaval.cooldownDurationMillis) {
            float interpolation = (float)(System.currentTimeMillis() - gun.startTime) / (float)TileEntityNaval.cooldownDurationMillis * 100.0f;
            float yi = (gun.yaw - gun.lastYaw) * interpolation / 100.0f;
            yaw = gun.lastYaw + yi;
            float pi = (gun.pitch - gun.lastPitch) * interpolation / 100.0f;
            pitch = gun.lastPitch + pi;
        }
        GL11.glRotatef((float)yaw, (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.naval_main_tex);
        ResourceManager.naval_main.renderAll();
        GL11.glTranslatef((float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)pitch, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glTranslatef((float)0.0f, (float)-1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.naval_cannons_tex);
        ResourceManager.naval_cannons.renderAll();
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }
}

