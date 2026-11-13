/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.model.ModelChest
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.blocks.clowder.OfficerChest;
import com.hfr.tileentity.clowder.TileEntityOfficerChest;
import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderChest
extends TileEntitySpecialRenderer {
    public static final ResourceLocation tex = new ResourceLocation("hfr", "textures/models/chest.png");
    private ModelChest field_147510_h = new ModelChest();
    private boolean field_147509_j;
    private static final String __OBFID = "CL_00000965";

    public RenderChest() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(2) + 1 == 12 && calendar.get(5) >= 24 && calendar.get(5) <= 26) {
            this.field_147509_j = true;
        }
    }

    public void renderTileEntityAt(TileEntityOfficerChest p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_) {
        int i;
        if (!p_147500_1_.func_145830_o()) {
            i = 0;
        } else {
            Block block = p_147500_1_.func_145838_q();
            i = p_147500_1_.func_145832_p();
            if (block instanceof OfficerChest && i == 0) {
                i = p_147500_1_.func_145832_p();
            }
        }
        ModelChest modelchest = this.field_147510_h;
        this.func_147499_a(tex);
        GL11.glPushMatrix();
        GL11.glEnable((int)32826);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glTranslatef((float)((float)p_147500_2_), (float)((float)p_147500_4_ + 1.0f), (float)((float)p_147500_6_ + 1.0f));
        GL11.glScalef((float)1.0f, (float)-1.0f, (float)-1.0f);
        GL11.glTranslatef((float)0.5f, (float)0.5f, (float)0.5f);
        int short1 = 0;
        if (i == 2) {
            short1 = 180;
        }
        if (i == 3) {
            short1 = 0;
        }
        if (i == 4) {
            short1 = 90;
        }
        if (i == 5) {
            short1 = -90;
        }
        GL11.glRotatef((float)short1, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glTranslatef((float)-0.5f, (float)-0.5f, (float)-0.5f);
        float f1 = p_147500_1_.prevLidAngle + (p_147500_1_.lidAngle - p_147500_1_.prevLidAngle) * p_147500_8_;
        f1 = 1.0f - f1;
        f1 = 1.0f - f1 * f1 * f1;
        modelchest.field_78234_a.field_78795_f = -(f1 * (float)Math.PI / 2.0f);
        modelchest.func_78231_a();
        GL11.glDisable((int)32826);
        GL11.glPopMatrix();
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public void func_147500_a(TileEntity p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_) {
        this.renderTileEntityAt((TileEntityOfficerChest)p_147500_1_, p_147500_2_, p_147500_4_, p_147500_6_, p_147500_8_);
    }
}

