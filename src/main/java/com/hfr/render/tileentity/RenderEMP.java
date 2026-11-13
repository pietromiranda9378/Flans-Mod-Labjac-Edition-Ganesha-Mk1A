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
import com.hfr.render.util.RenderSparks;
import com.hfr.tileentity.machine.TileEntityMachineEMP;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderEMP
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        this.func_147499_a(ResourceManager.emp_tex);
        ResourceManager.emp.renderOnly(new String[]{"Body"});
        TileEntityMachineEMP emp = (TileEntityMachineEMP)tile;
        boolean on = emp.isOn;
        GL11.glPushMatrix();
        if (on) {
            GL11.glRotatef((float)(System.currentTimeMillis() / 2L % 360L), (float)0.0f, (float)1.0f, (float)0.0f);
        }
        float rotors = 3.0f;
        int i = 0;
        while ((float)i < rotors) {
            ResourceManager.emp.renderOnly(new String[]{"Rotor"});
            GL11.glRotatef((float)(360.0f / rotors), (float)0.0f, (float)1.0f, (float)0.0f);
            ++i;
        }
        GL11.glPopMatrix();
        if (on) {
            for (i = 0; i < 5; ++i) {
                RenderSparks.renderSpark((int)System.currentTimeMillis() / 100 + i * 10000, 0.0, 2.0, 0.0, 0.5f, 5, 10, 0xFFFF00, 0xFFFFFF);
                RenderSparks.renderSpark((int)System.currentTimeMillis() / 50 + i * 10000, 0.0, 2.0, 0.0, 0.5f, 5, 10, 0xFFFF00, 0xFFFFFF);
            }
        }
        GL11.glPopMatrix();
    }
}

