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
import com.hfr.tileentity.clowder.TileEntityCap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderCap
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity te, double x, double y, double z, float p_147500_8_) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        TileEntityCap point = (TileEntityCap)te;
        int color = point.color;
        int r = ((color & 0xFF0000) >> 16) / 2;
        int g = ((color & 0xFF00) >> 8) / 2;
        int b = (color & 0xFF) / 2;
        GL11.glShadeModel((int)7425);
        this.func_147499_a(ResourceManager.cap_tex);
        ResourceManager.cap.renderOnly(new String[]{"Base"});
        GL11.glColor3b((byte)((byte)r), (byte)((byte)g), (byte)((byte)b));
        this.func_147499_a(ResourceManager.cap_point_tex);
        ResourceManager.cap.renderOnly(new String[]{"Point"});
        GL11.glColor3b((byte)127, (byte)127, (byte)127);
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }
}

