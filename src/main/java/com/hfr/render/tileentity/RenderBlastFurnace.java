/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import com.hfr.tileentity.machine.TileEntityMachineBlastFurnace;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderBlastFurnace
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        GL11.glRotatef((float)-90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        TileEntityMachineBlastFurnace furnace = (TileEntityMachineBlastFurnace)tile;
        float gauge = 4.0f * furnace.meter;
        GL11.glPushMatrix();
        switch (tile.func_145832_p() - 10) {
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
        this.func_147499_a(ResourceManager.furn_wall);
        ResourceManager.blast_furnace.renderPart("Wall");
        this.func_147499_a(ResourceManager.furn_wall_inner);
        ResourceManager.blast_furnace.renderPart("WallInner");
        this.func_147499_a(ResourceManager.furn_furnace);
        ResourceManager.blast_furnace.renderPart("Crubicle");
        this.func_147499_a(ResourceManager.furn_roof);
        ResourceManager.blast_furnace.renderPart("Roof");
        this.func_147499_a(ResourceManager.furn_tower);
        ResourceManager.blast_furnace.renderPart("Tower");
        this.func_147499_a(ResourceManager.furn_tower_inner);
        ResourceManager.blast_furnace.renderPart("TowerInner");
        if (gauge > 0.0f) {
            this.func_147499_a(ResourceManager.furn_furnace_on);
        } else {
            this.func_147499_a(ResourceManager.furn_furnace_off);
        }
        ResourceManager.blast_furnace.renderPart("Furnace");
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
        if (gauge > 0.0f) {
            GL11.glPushMatrix();
            GL11.glPushAttrib((int)64);
            GL11.glDisable((int)2896);
            GL11.glDisable((int)2884);
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
            GL11.glRotatef((float)-90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            Tessellator t = Tessellator.field_78398_a;
            float size = 0.75f;
            GL11.glTranslatef((float)0.0f, (float)(gauge + 0.5f), (float)0.0f);
            this.func_147499_a(ResourceManager.furn_lava);
            t.func_78382_b();
            t.func_78374_a((double)(-size), 0.0, (double)(-size), 0.0, 0.0);
            t.func_78374_a((double)(-size), 0.0, (double)size, 0.0, 1.0);
            t.func_78374_a((double)size, 0.0, (double)size, 1.0, 1.0);
            t.func_78374_a((double)size, 0.0, (double)(-size), 1.0, 0.0);
            t.func_78381_a();
            GL11.glEnable((int)2884);
            GL11.glEnable((int)2896);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
        }
        GL11.glPopMatrix();
    }
}

