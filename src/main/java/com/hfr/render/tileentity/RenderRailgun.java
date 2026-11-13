/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.Vec3
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import com.hfr.render.util.RenderSparks;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderRailgun
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.railgun_base_tex);
        ResourceManager.railgun_base.renderAll();
        TileEntityRailgun gun = (TileEntityRailgun)tile;
        float yaw = gun.yaw;
        float pitch = gun.pitch;
        if (System.currentTimeMillis() < gun.startTime + (long)TileEntityRailgun.cooldownDurationMillis) {
            float interpolation = (float)(System.currentTimeMillis() - gun.startTime) / (float)TileEntityRailgun.cooldownDurationMillis * 100.0f;
            float yi = (gun.yaw - gun.lastYaw) * interpolation / 100.0f;
            yaw = gun.lastYaw + yi;
            float pi = (gun.pitch - gun.lastPitch) * interpolation / 100.0f;
            pitch = gun.lastPitch + pi;
        }
        int max = 5;
        int count = max - (int)((gun.fireTime + (long)TileEntityRailgun.cooldownDurationMillis - System.currentTimeMillis()) * (long)max / (long)TileEntityRailgun.cooldownDurationMillis);
        if (System.currentTimeMillis() < gun.fireTime + (long)TileEntityRailgun.cooldownDurationMillis) {
            int i;
            Vec3 vec = Vec3.func_72443_a((double)5.375, (double)0.0, (double)0.0);
            vec.func_72446_c((float)((double)pitch * Math.PI / 180.0));
            vec.func_72442_b((float)((double)yaw * Math.PI / 180.0));
            double fX = vec.field_72450_a;
            double fY = 1.0 + vec.field_72448_b;
            double fZ = vec.field_72449_c;
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            for (i = 0; i < count; ++i) {
                RenderSparks.renderSpark((int)System.currentTimeMillis() / 100 + i * 10000, fX, fY, fZ, 0.75f, 5, 6, 35071, 0xDFDFFF);
            }
            for (i = 0; i < count; ++i) {
                RenderSparks.renderSpark((int)System.currentTimeMillis() / 50 + i * 10000, fX, fY, fZ, 0.75f, 5, 6, 35071, 0xDFDFFF);
            }
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        GL11.glRotatef((float)yaw, (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.railgun_rotor_tex);
        ResourceManager.railgun_rotor.renderAll();
        GL11.glTranslatef((float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)pitch, (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslatef((float)0.0f, (float)-1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.railgun_main_tex);
        GL11.glShadeModel((int)7425);
        ResourceManager.railgun_main.renderAll();
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }
}

