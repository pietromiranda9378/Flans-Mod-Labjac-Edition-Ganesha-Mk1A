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
import com.hfr.tileentity.machine.TileEntityMachineRadar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderRadar
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tileEntity, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.radar_body_tex);
        ResourceManager.radar_body.renderAll();
        GL11.glPopMatrix();
        this.renderTileEntityAt2(tileEntity, x, y, z, f);
    }

    public void renderTileEntityAt2(TileEntity tileEntity, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        TileEntityMachineRadar radar = (TileEntityMachineRadar)tileEntity;
        if (radar.storage.getEnergyStored() > 0) {
            GL11.glRotatef((float)(System.currentTimeMillis() / 10L % 360L), (float)0.0f, (float)1.0f, (float)0.0f);
        }
        this.func_147499_a(ResourceManager.radar_head_tex);
        ResourceManager.radar_head.renderAll();
        GL11.glPopMatrix();
    }
}

