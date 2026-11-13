/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GLAllocation
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Random;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class RenderRift
extends TileEntitySpecialRenderer {
    private static final ResourceLocation sky = new ResourceLocation("textures/environment/end_sky.png");
    private static final ResourceLocation portal = new ResourceLocation("textures/entity/end_portal.png");
    private static final Random random = new Random(31100L);
    FloatBuffer buffer = GLAllocation.func_74529_h((int)16);

    public void func_147500_a(TileEntity tile, double x, double y, double z, float f) {
        World world = tile.func_145831_w();
        GL11.glPushMatrix();
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        this.func_147499_a(ResourceManager.rift_tex);
        ResourceManager.rift.renderPart("Frame");
        GL11.glPopMatrix();
        float f1 = (float)this.field_147501_a.field_147560_j;
        float f2 = (float)this.field_147501_a.field_147561_k;
        float f3 = (float)this.field_147501_a.field_147558_l;
        GL11.glDisable((int)2896);
        random.setSeed(31110L);
        GL11.glDisable((int)2896);
        GL11.glTexGeni((int)8192, (int)9472, (int)9216);
        GL11.glTexGeni((int)8193, (int)9472, (int)9216);
        GL11.glTexGeni((int)8194, (int)9472, (int)9216);
        GL11.glTexGeni((int)8195, (int)9472, (int)9216);
        GL11.glEnable((int)3168);
        GL11.glEnable((int)3169);
        GL11.glEnable((int)3170);
        GL11.glEnable((int)3171);
        GL11.glMatrixMode((int)5890);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        float f100 = (float)(world.func_82737_E() % 500L) / 500.0f;
        GL11.glTranslatef((float)random.nextFloat(), (float)f100, (float)random.nextFloat());
        Tessellator tessellator = Tessellator.field_78398_a;
        int end = 10;
        for (int i = 0; i < 10; ++i) {
            float f5 = 10 - i;
            float f7 = 1.0f / (f5 + 1.0f);
            if (i == 0) {
                this.func_147499_a(sky);
                f7 = 0.0f;
                f5 = 65.0f;
                GL11.glEnable((int)3042);
                GL11.glBlendFunc((int)770, (int)771);
            }
            if (i == 1) {
                this.func_147499_a(portal);
                GL11.glEnable((int)3042);
                GL11.glBlendFunc((int)1, (int)1);
            }
            GL11.glTranslatef((float)(random.nextFloat() * (1.0f - f7)), (float)(random.nextFloat() * (1.0f - f7)), (float)(random.nextFloat() * (1.0f - f7)));
            float scale = 0.9f;
            GL11.glScalef((float)scale, (float)scale, (float)scale);
            float ang = 36.0f;
            GL11.glRotatef((float)(ang * (float)i + ang * random.nextFloat()), (float)0.0f, (float)0.0f, (float)1.0f);
            float f11 = (float)random.nextDouble() * 0.5f + 0.9f;
            float f12 = (float)random.nextDouble() * 0.5f + 0.1f;
            float f13 = (float)random.nextDouble() * 0.5f + 0.9f;
            if (i == 0) {
                f13 = 1.0f;
                f12 = 1.0f;
                f11 = 1.0f;
            }
            f13 *= f7;
            f12 *= f7;
            f11 *= f7;
            GL11.glTexGen((int)8192, (int)9474, (FloatBuffer)this.func_147525_a(1.0f, 0.0f, 0.0f, 0.0f));
            GL11.glTexGen((int)8193, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 0.0f, 1.0f, 0.0f));
            GL11.glTexGen((int)8194, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 0.0f, 0.0f, 1.0f));
            GL11.glTexGen((int)8195, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 1.0f, 0.0f, 0.0f));
            GL11.glRotatef((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            tessellator.func_78382_b();
            tessellator.func_78386_a(f11, f12, f13);
            tessellator.func_78380_c(0xF000F0);
            tessellator.func_78377_a(x + 0.125, y + 0.125, z + 0.875);
            tessellator.func_78377_a(x + 0.125, y + 0.125, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.125, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.125, z + 0.875);
            tessellator.func_78381_a();
            tessellator.func_78382_b();
            tessellator.func_78386_a(f11, f12, f13);
            tessellator.func_78380_c(0xF000F0);
            tessellator.func_78377_a(x + 0.875, y + 0.875, z + 0.875);
            tessellator.func_78377_a(x + 0.875, y + 0.875, z + 0.125);
            tessellator.func_78377_a(x + 0.125, y + 0.875, z + 0.125);
            tessellator.func_78377_a(x + 0.125, y + 0.875, z + 0.875);
            tessellator.func_78381_a();
            GL11.glTexGen((int)8192, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 1.0f, 0.0f, 0.0f));
            GL11.glTexGen((int)8193, (int)9474, (FloatBuffer)this.func_147525_a(1.0f, 0.0f, 0.0f, 0.0f));
            GL11.glTexGen((int)8194, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 0.0f, 0.0f, 1.0f));
            GL11.glTexGen((int)8195, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 0.0f, 1.0f, 0.0f));
            tessellator.func_78382_b();
            tessellator.func_78386_a(f11, f12, f13);
            tessellator.func_78380_c(0xF000F0);
            tessellator.func_78377_a(x + 0.125, y + 0.125, z + 0.125);
            tessellator.func_78377_a(x + 0.125, y + 0.875, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.875, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.125, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.125, z + 0.875);
            tessellator.func_78377_a(x + 0.875, y + 0.875, z + 0.875);
            tessellator.func_78377_a(x + 0.125, y + 0.875, z + 0.875);
            tessellator.func_78377_a(x + 0.125, y + 0.125, z + 0.875);
            tessellator.func_78381_a();
            GL11.glTexGen((int)8192, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 1.0f, 0.0f, 0.0f));
            GL11.glTexGen((int)8193, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 0.0f, 1.0f, 0.0f));
            GL11.glTexGen((int)8194, (int)9474, (FloatBuffer)this.func_147525_a(0.0f, 0.0f, 0.0f, 1.0f));
            GL11.glTexGen((int)8195, (int)9474, (FloatBuffer)this.func_147525_a(1.0f, 0.0f, 0.0f, 0.0f));
            tessellator.func_78382_b();
            tessellator.func_78386_a(f11, f12, f13);
            tessellator.func_78380_c(0xF000F0);
            tessellator.func_78377_a(x + 0.125, y + 0.125, z + 0.875);
            tessellator.func_78377_a(x + 0.125, y + 0.875, z + 0.875);
            tessellator.func_78377_a(x + 0.125, y + 0.875, z + 0.125);
            tessellator.func_78377_a(x + 0.125, y + 0.125, z + 0.125);
            tessellator.func_78381_a();
            tessellator.func_78382_b();
            tessellator.func_78386_a(f11, f12, f13);
            tessellator.func_78380_c(0xF000F0);
            tessellator.func_78377_a(x + 0.875, y + 0.125, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.875, z + 0.125);
            tessellator.func_78377_a(x + 0.875, y + 0.875, z + 0.875);
            tessellator.func_78377_a(x + 0.875, y + 0.125, z + 0.875);
            tessellator.func_78381_a();
        }
        GL11.glPopMatrix();
        GL11.glMatrixMode((int)5888);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)3168);
        GL11.glDisable((int)3169);
        GL11.glDisable((int)3170);
        GL11.glDisable((int)3171);
        GL11.glEnable((int)2896);
        GL11.glPopMatrix();
    }

    private FloatBuffer func_147525_a(float x, float y, float z, float w) {
        ((Buffer)this.buffer).clear();
        this.buffer.put(x).put(y).put(z).put(w);
        ((Buffer)this.buffer).flip();
        return this.buffer;
    }
}

