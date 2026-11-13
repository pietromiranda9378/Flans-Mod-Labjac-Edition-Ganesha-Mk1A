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
import com.hfr.tileentity.machine.TileEntityFoundry;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderFoundry
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float interp) {
        TileEntityFoundry foundry = (TileEntityFoundry)tile;
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2884);
        switch (tile.func_145832_p() - 10) {
            case 2: {
                GL11.glRotatef((float)0.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 4: {
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 3: {
                GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 5: {
                GL11.glRotatef((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            }
        }
        GL11.glTranslated((double)-0.5, (double)0.0, (double)-0.25);
        this.func_147499_a(ResourceManager.foundry_tex);
        ResourceManager.foundry.renderPart("Scaffold");
        float tilt = foundry.lastTilt + (foundry.tilt - foundry.lastTilt) * interp;
        float pixel = 0.0625f;
        double dheight = 3.75;
        double doffset = 0.425;
        GL11.glPushMatrix();
        GL11.glTranslated((double)doffset, (double)dheight, (double)0.0);
        GL11.glRotatef((float)(-tilt), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslated((double)(-doffset), (double)(-dheight), (double)0.0);
        ResourceManager.foundry.renderPart("Crucible");
        GL11.glPopMatrix();
        if (tilt >= 30.0f) {
            Tessellator tess = Tessellator.field_78398_a;
            this.func_147499_a(ResourceManager.furn_lava);
            GL11.glPushMatrix();
            GL11.glPushAttrib((int)64);
            GL11.glDisable((int)2896);
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
            float offset = 1.0f - pixel * 1.5f;
            float height = 2.5f;
            float min = 5.0f * pixel;
            float slide = (float)(System.currentTimeMillis() % 1000L) * -0.001f;
            tess.func_78382_b();
            tess.func_78374_a((double)(offset + pixel), (double)height, (double)(-pixel), (double)slide, 0.0);
            tess.func_78374_a((double)(offset + pixel), (double)height, (double)pixel, (double)slide, 0.125);
            tess.func_78374_a((double)(offset + pixel), (double)min, (double)pixel, (double)(slide + 1.0f), 0.125);
            tess.func_78374_a((double)(offset + pixel), (double)min, (double)(-pixel), (double)(slide + 1.0f), 0.0);
            tess.func_78374_a((double)offset, (double)height, (double)pixel, (double)slide, 0.125);
            tess.func_78374_a((double)offset, (double)height, (double)(-pixel), (double)slide, 0.0);
            tess.func_78374_a((double)offset, (double)min, (double)(-pixel), (double)(slide + 1.0f), 0.0);
            tess.func_78374_a((double)offset, (double)min, (double)pixel, (double)(slide + 1.0f), 0.125);
            tess.func_78374_a((double)(offset + pixel), (double)height, (double)pixel, (double)slide, 0.1875);
            tess.func_78374_a((double)offset, (double)height, (double)pixel, (double)slide, 0.125);
            tess.func_78374_a((double)offset, (double)min, (double)pixel, (double)(slide + 1.0f), 0.125);
            tess.func_78374_a((double)(offset + pixel), (double)min, (double)pixel, (double)(slide + 1.0f), 0.1875);
            tess.func_78374_a((double)offset, (double)height, (double)(-pixel), (double)slide, 0.125);
            tess.func_78374_a((double)(offset + pixel), (double)height, (double)(-pixel), (double)slide, 0.1875);
            tess.func_78374_a((double)(offset + pixel), (double)min, (double)(-pixel), (double)(slide + 1.0f), 0.1875);
            tess.func_78374_a((double)offset, (double)min, (double)(-pixel), (double)(slide + 1.0f), 0.125);
            float size = 8.0f;
            tess.func_78374_a((double)(offset - pixel * size), (double)min, (double)(-pixel * size), 0.0, 0.0);
            tess.func_78374_a((double)(offset - pixel * size), (double)min, (double)(pixel * size), 0.0, 1.0);
            tess.func_78374_a((double)(offset + pixel * size), (double)min, (double)(pixel * size), 1.0, 1.0);
            tess.func_78374_a((double)(offset + pixel * size), (double)min, (double)(-pixel * size), 1.0, 0.0);
            tess.func_78381_a();
            GL11.glEnable((int)2896);
            GL11.glPopAttrib();
            GL11.glPopMatrix();
            this.func_147499_a(ResourceManager.foundry_tex);
        }
        GL11.glPopMatrix();
    }
}

