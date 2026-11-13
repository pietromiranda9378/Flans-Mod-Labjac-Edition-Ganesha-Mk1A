/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.clowder.ClowderFlag;
import com.hfr.main.ResourceManager;
import com.hfr.tileentity.clowder.TileEntityConquerer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderConquerer
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity te, double x, double y, double z, float p_147500_8_) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        switch (te.func_145832_p()) {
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
        TileEntityConquerer flagpole = (TileEntityConquerer)te;
        this.func_147499_a(ResourceManager.flag_conq_tex);
        GL11.glShadeModel((int)7425);
        ResourceManager.flag.renderOnly(new String[]{"Pole"});
        GL11.glShadeModel((int)7424);
        GL11.glDisable((int)2884);
        ClowderFlag flag = flagpole.flag;
        int color = flagpole.color;
        if (flag == ClowderFlag.NONE || flag == null) {
            flag = ClowderFlag.TRICOLOR;
        }
        int r = ((color & 0xFF0000) >> 16) / 2;
        int g = ((color & 0xFF00) >> 8) / 2;
        int b = (color & 0xFF) / 2;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)0.0f, (float)-4.0f, (float)0.0f);
        GL11.glTranslatef((float)0.0f, (float)(flagpole.height * 4.0f), (float)0.0f);
        GL11.glEnable((int)3042);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        GL11.glDisable((int)3008);
        this.func_147499_a(flag.getFlag());
        GL11.glColor3b((byte)((byte)r), (byte)((byte)g), (byte)((byte)b));
        ResourceManager.flag.renderOnly(new String[]{"Flag"});
        this.func_147499_a(flag.getFlagOverlay());
        GL11.glColor3b((byte)127, (byte)127, (byte)127);
        ResourceManager.flag.renderOnly(new String[]{"Flag"});
        GL11.glPopMatrix();
        if (flagpole.height < 1.0f) {
            GL11.glPushMatrix();
            GL11.glDisable((int)3553);
            GL11.glShadeModel((int)7425);
            GL11.glBlendFunc((int)770, (int)1);
            GL11.glDepthMask((boolean)false);
            RenderHelper.func_74518_a();
            Tessellator tess = Tessellator.field_78398_a;
            GL11.glTranslatef((float)0.0f, (float)5.0f, (float)0.0f);
            GL11.glRotated((double)(System.currentTimeMillis() / 10L % 360L), (double)0.0, (double)1.0, (double)0.0);
            double length = 2.5;
            double height = 0.75;
            for (int i = 0; i < 2; ++i) {
                tess.func_78371_b(4);
                tess.func_78369_a(1.0f, 0.0f, 0.0f, 1.0f);
                tess.func_78377_a(0.0, 0.0, 0.0);
                tess.func_78369_a(1.0f, 0.0f, 0.0f, 0.0f);
                tess.func_78377_a(length, height, 0.0);
                tess.func_78377_a(length, -height, 0.0);
                tess.func_78381_a();
                tess.func_78371_b(4);
                tess.func_78369_a(1.0f, 0.0f, 0.0f, 1.0f);
                tess.func_78377_a(0.0, 0.0, 0.0);
                tess.func_78369_a(1.0f, 0.0f, 0.0f, 0.0f);
                tess.func_78377_a(-length, height, 0.0);
                tess.func_78377_a(-length, -height, 0.0);
                tess.func_78381_a();
            }
            GL11.glEnable((int)3553);
            GL11.glShadeModel((int)7424);
            GL11.glDepthMask((boolean)true);
            GL11.glPopMatrix();
        }
        GL11.glEnable((int)3008);
        GL11.glDisable((int)3042);
        RenderHelper.func_74519_b();
        GL11.glEnable((int)2884);
        GL11.glPopMatrix();
    }
}

