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
import com.hfr.tileentity.machine.TileEntityWaterWheel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderWaterwheel
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)(y + 0.5), (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        switch (tile.func_145832_p()) {
            case 2: {
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 4: {
                GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 3: {
                GL11.glRotatef((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 5: {
                GL11.glRotatef((float)0.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            }
        }
        TileEntityWaterWheel mill = (TileEntityWaterWheel)tile;
        if (mill.operational()) {
            mill.rotation += 3.0f * f;
            mill.rotation %= 360.0f;
        }
        GL11.glRotatef((float)mill.rotation, (float)1.0f, (float)0.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.waterwheel_tex);
        ResourceManager.waterwheel.renderAll();
        GL11.glEnable((int)2884);
        GL11.glPopMatrix();
    }
}

