/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.schematic.SchematicRenderer;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderBuilder
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity te, double x, double y, double z, float f0) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)(y + 0.0625), (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        TileEntityMachineBuilder builder = (TileEntityMachineBuilder)te;
        GL11.glTranslated((double)builder.ox, (double)0.0, (double)builder.oz);
        this.func_147499_a(TextureMap.field_110575_b);
        if (builder.preview != null) {
            SchematicRenderer.render(builder.preview, 1.0f, x + (double)builder.ox, y, z + (double)builder.oz, 25.0);
        }
        GL11.glPopMatrix();
    }
}

