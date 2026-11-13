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
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderCoalMine
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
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
        GL11.glTranslated((double)1.0, (double)0.0, (double)0.0);
        GL11.glShadeModel((int)7425);
        this.func_147499_a(ResourceManager.mine_foundation);
        ResourceManager.coal_mine.renderPart("Foundation");
        this.func_147499_a(ResourceManager.mine_hut);
        ResourceManager.coal_mine.renderPart("Hut");
        this.func_147499_a(ResourceManager.mine_roof);
        ResourceManager.coal_mine.renderPart("Roof");
        this.func_147499_a(ResourceManager.mine_steel);
        ResourceManager.coal_mine.renderPart("Frame");
        this.func_147499_a(ResourceManager.mine_steel_dark);
        ResourceManager.coal_mine.renderPart("Wheels");
        this.func_147499_a(ResourceManager.mine_hole);
        ResourceManager.coal_mine.renderPart("Hole");
        ResourceManager.coal_mine.renderPart("Rope");
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }
}

