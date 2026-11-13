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
import com.hfr.tileentity.machine.TileEntityMachineNet;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderNet
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tileEntity, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)(y + 0.0625), (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        TileEntityMachineNet net = (TileEntityMachineNet)tileEntity;
        if (net.isJammed) {
            this.func_147499_a(ResourceManager.net_jammed_tex);
        } else {
            this.func_147499_a(ResourceManager.net_tex);
        }
        ResourceManager.net.renderAll();
        GL11.glPopMatrix();
    }
}

