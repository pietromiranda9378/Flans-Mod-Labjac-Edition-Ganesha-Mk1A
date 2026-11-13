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
import com.hfr.tileentity.machine.TileEntityTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderTank
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        GL11.glRotatef((float)-90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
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
        GL11.glShadeModel((int)7425);
        this.func_147499_a(ResourceManager.tank_main_tex);
        ResourceManager.tank_main.renderAll();
        GL11.glShadeModel((int)7424);
        TileEntityTank tank = (TileEntityTank)tile;
        switch (tank.type) {
            case 0: {
                this.func_147499_a(ResourceManager.tank_0_tex);
                break;
            }
            case 1: {
                this.func_147499_a(ResourceManager.tank_1_tex);
                break;
            }
            case 2: {
                this.func_147499_a(ResourceManager.tank_2_tex);
                break;
            }
            case 3: {
                this.func_147499_a(ResourceManager.tank_3_tex);
                break;
            }
            case 4: {
                this.func_147499_a(ResourceManager.tank_4_tex);
                break;
            }
            case 5: {
                this.func_147499_a(ResourceManager.tank_5_tex);
            }
        }
        if (tank.fill == 0) {
            this.func_147499_a(ResourceManager.tank_empty_tex);
        }
        ResourceManager.tank_label.renderAll();
        GL11.glPopMatrix();
    }
}

