/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.blocks.ModBlocks;
import com.hfr.main.ResourceManager;
import com.hfr.render.tmt.ModelMedTent;
import com.hfr.render.tmt.ModelTpTent;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderProp
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tile, double x, double y, double z, float p_147500_8_) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        Block b = tile.func_145838_q();
        if (b == ModBlocks.med_tent) {
            GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        if (b == ModBlocks.tp_tent) {
            GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        if (b == ModBlocks.statue) {
            GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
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
        float p = 0.0625f;
        if (b == ModBlocks.palisade) {
            GL11.glTranslated((double)((double)(-p) * 0.5), (double)0.0, (double)(-0.5 - (double)p * 0.5));
        }
        if (b == ModBlocks.stone_wall) {
            GL11.glTranslated((double)0.0, (double)0.0, (double)0.5);
        }
        if (b == ModBlocks.brick_wall) {
            GL11.glTranslated((double)0.0, (double)0.0, (double)0.5);
        }
        if (b == ModBlocks.great_wall) {
            GL11.glTranslated((double)0.0, (double)0.0, (double)0.5);
        }
        if (b == ModBlocks.berlin_wall) {
            GL11.glTranslated((double)0.0, (double)0.0, (double)0.5);
        }
        if (b == ModBlocks.med_tent) {
            GL11.glTranslated((double)(1.5 + (double)(p * 2.0f)), (double)0.0, (double)(2.25 + (double)p * 1.5));
        }
        if (b == ModBlocks.tp_tent) {
            GL11.glTranslated((double)(1.5 + (double)(p * 2.0f)), (double)0.0, (double)(2.25 + (double)p * 1.5));
        }
        if (b == ModBlocks.statue) {
            GL11.glTranslated((double)0.0, (double)0.0, (double)(p * 3.0f));
        }
        if (b == ModBlocks.med_tent) {
            this.func_147499_a(ResourceManager.tmt_medtent);
            ModelMedTent.instance.render();
        }
        if (b == ModBlocks.tp_tent) {
            this.func_147499_a(ResourceManager.tmt_tptent);
            ModelTpTent.instance.render();
        }
        if (b == ModBlocks.statue) {
            this.func_147499_a(ResourceManager.tmt_statue);
            ResourceManager.statue.renderAll();
        }
        GL11.glPopMatrix();
    }
}

