/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.clowder.ClowderFlag;
import com.hfr.main.ResourceManager;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class RenderFlagBig
extends TileEntitySpecialRenderer {
    private static final ResourceLocation field_147523_b = new ResourceLocation("textures/entity/beacon_beam.png");

    public void func_147500_a(TileEntity te, double x, double y, double z, float interp) {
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
        TileEntityFlagBig flagpole = (TileEntityFlagBig)te;
        this.func_147499_a(ResourceManager.flag_tex);
        GL11.glShadeModel((int)7425);
        ResourceManager.flag_big.renderOnly(new String[]{"Pole"});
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
        if (!flagpole.isClaimed) {
            GL11.glTranslatef((float)0.0f, (float)-8.0f, (float)0.0f);
        }
        GL11.glEnable((int)3042);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        GL11.glDisable((int)3008);
        this.func_147499_a(flag.getFlag());
        GL11.glColor3b((byte)((byte)r), (byte)((byte)g), (byte)((byte)b));
        ResourceManager.flag_big.renderOnly(new String[]{"Flag"});
        this.func_147499_a(flag.getFlagOverlay());
        GL11.glColor3b((byte)127, (byte)127, (byte)127);
        ResourceManager.flag_big.renderOnly(new String[]{"Flag"});
        GL11.glEnable((int)3008);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2884);
        GL11.glPopMatrix();
        GL11.glDisable((int)2912);
        this.renderFlare(te.func_145831_w(), x, y + 10.25, z, interp);
        GL11.glEnable((int)2912);
    }

    private void renderFlare(World world, double x, double y, double z, float interp) {
        float f1 = 1.0f;
        GL11.glAlphaFunc((int)516, (float)0.1f);
        if (f1 > 0.0f) {
            Tessellator tessellator = Tessellator.field_78398_a;
            this.func_147499_a(field_147523_b);
            GL11.glTexParameterf((int)3553, (int)10242, (float)10497.0f);
            GL11.glTexParameterf((int)3553, (int)10243, (float)10497.0f);
            GL11.glDisable((int)2896);
            GL11.glDisable((int)2884);
            GL11.glDisable((int)3042);
            GL11.glDepthMask((boolean)true);
            OpenGlHelper.func_148821_a((int)770, (int)1, (int)1, (int)0);
            float f2 = (float)world.func_82737_E() + interp;
            float f3 = -f2 * 0.2f - (float)MathHelper.func_76141_d((float)(-f2 * 0.1f));
            boolean b0 = true;
            double d3 = (double)f2 * 0.025 * (1.0 - (double)(b0 & true) * 2.5);
            tessellator.func_78382_b();
            tessellator.func_78370_a(127, 255, 255, 32);
            double d5 = (double)b0 * 0.1;
            double d7 = 0.5 + Math.cos(d3 + 2.356194490192345) * d5;
            double d9 = 0.5 + Math.sin(d3 + 2.356194490192345) * d5;
            double d11 = 0.5 + Math.cos(d3 + 0.7853981633974483) * d5;
            double d13 = 0.5 + Math.sin(d3 + 0.7853981633974483) * d5;
            double d15 = 0.5 + Math.cos(d3 + 3.9269908169872414) * d5;
            double d17 = 0.5 + Math.sin(d3 + 3.9269908169872414) * d5;
            double d19 = 0.5 + Math.cos(d3 + 5.497787143782138) * d5;
            double d21 = 0.5 + Math.sin(d3 + 5.497787143782138) * d5;
            double d23 = 256.0f * f1;
            double d25 = 0.0;
            double d27 = 1.0;
            double d28 = -1.0f + f3;
            double d29 = (double)(256.0f * f1) * (0.5 / d5) + d28;
            tessellator.func_78374_a(x + d7, y + d23, z + d9, d27, d29);
            tessellator.func_78374_a(x + d7, y, z + d9, d27, d28);
            tessellator.func_78374_a(x + d11, y, z + d13, d25, d28);
            tessellator.func_78374_a(x + d11, y + d23, z + d13, d25, d29);
            tessellator.func_78374_a(x + d19, y + d23, z + d21, d27, d29);
            tessellator.func_78374_a(x + d19, y, z + d21, d27, d28);
            tessellator.func_78374_a(x + d15, y, z + d17, d25, d28);
            tessellator.func_78374_a(x + d15, y + d23, z + d17, d25, d29);
            tessellator.func_78374_a(x + d11, y + d23, z + d13, d27, d29);
            tessellator.func_78374_a(x + d11, y, z + d13, d27, d28);
            tessellator.func_78374_a(x + d19, y, z + d21, d25, d28);
            tessellator.func_78374_a(x + d19, y + d23, z + d21, d25, d29);
            tessellator.func_78374_a(x + d15, y + d23, z + d17, d27, d29);
            tessellator.func_78374_a(x + d15, y, z + d17, d27, d28);
            tessellator.func_78374_a(x + d7, y, z + d9, d25, d28);
            tessellator.func_78374_a(x + d7, y + d23, z + d9, d25, d29);
            tessellator.func_78381_a();
            GL11.glEnable((int)3042);
            OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
            GL11.glDepthMask((boolean)false);
            tessellator.func_78382_b();
            tessellator.func_78370_a(127, 255, 255, 64);
            double pixel = 0.0625;
            int inner = 6;
            int outer = 16 - inner;
            double d30 = pixel * (double)inner;
            double d4 = pixel * (double)inner;
            double d6 = pixel * (double)outer;
            double d8 = pixel * (double)inner;
            double d10 = pixel * (double)inner;
            double d12 = pixel * (double)outer;
            double d14 = pixel * (double)outer;
            double d16 = pixel * (double)outer;
            double d18 = 256.0f * f1;
            double d20 = 0.0;
            double d22 = 1.0;
            double d24 = -1.0f + f3;
            double d26 = (double)(256.0f * f1) + d24;
            tessellator.func_78374_a(x + d30, y + d18, z + d4, d22, d26);
            tessellator.func_78374_a(x + d30, y, z + d4, d22, d24);
            tessellator.func_78374_a(x + d6, y, z + d8, d20, d24);
            tessellator.func_78374_a(x + d6, y + d18, z + d8, d20, d26);
            tessellator.func_78374_a(x + d14, y + d18, z + d16, d22, d26);
            tessellator.func_78374_a(x + d14, y, z + d16, d22, d24);
            tessellator.func_78374_a(x + d10, y, z + d12, d20, d24);
            tessellator.func_78374_a(x + d10, y + d18, z + d12, d20, d26);
            tessellator.func_78374_a(x + d6, y + d18, z + d8, d22, d26);
            tessellator.func_78374_a(x + d6, y, z + d8, d22, d24);
            tessellator.func_78374_a(x + d14, y, z + d16, d20, d24);
            tessellator.func_78374_a(x + d14, y + d18, z + d16, d20, d26);
            tessellator.func_78374_a(x + d10, y + d18, z + d12, d22, d26);
            tessellator.func_78374_a(x + d10, y, z + d12, d22, d24);
            tessellator.func_78374_a(x + d30, y, z + d4, d20, d24);
            tessellator.func_78374_a(x + d30, y + d18, z + d4, d20, d26);
            tessellator.func_78381_a();
            GL11.glEnable((int)2896);
            GL11.glEnable((int)3553);
            GL11.glDepthMask((boolean)true);
        }
    }
}

