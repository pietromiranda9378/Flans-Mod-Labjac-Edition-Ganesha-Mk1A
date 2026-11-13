/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.effect;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class ParticleMush
extends EntityFX {
    private static final ResourceLocation texture = new ResourceLocation("hfr:textures/particle/mush.png");
    private TextureManager theRenderEngine;
    private int age;
    private int maxAge;

    public ParticleMush(TextureManager p_i1213_1_, World p_i1218_1_, double p_i1218_2_, double p_i1218_4_, double p_i1218_6_) {
        super(p_i1218_1_, p_i1218_2_, p_i1218_4_, p_i1218_6_);
        this.theRenderEngine = p_i1213_1_;
        this.maxAge = 50;
        this.field_70551_j = 0.0f;
        this.field_70553_i = 0.0f;
        this.field_70552_h = 0.0f;
        this.field_70544_f = 10.0f;
    }

    public ParticleMush(TextureManager p_i1213_1_, World p_i1218_1_, double p_i1218_2_, double p_i1218_4_, double p_i1218_6_, float red, float green, float blue, float scale) {
        super(p_i1218_1_, p_i1218_2_, p_i1218_4_, p_i1218_6_);
        this.theRenderEngine = p_i1213_1_;
        this.maxAge = 50;
        this.field_70552_h = red;
        this.field_70553_i = green;
        this.field_70551_j = blue;
        this.field_70544_f = scale;
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        ++this.age;
        if (this.age == this.maxAge) {
            this.func_70106_y();
        }
    }

    public int func_70537_b() {
        return 3;
    }

    public void func_70539_a(Tessellator tessellaator, float p_70539_2_, float x, float y, float z, float sx, float sz) {
        this.theRenderEngine.func_110577_a(texture);
        int segs = 30;
        double frame = 1.0 / (double)segs;
        int prog = this.age * segs / this.maxAge;
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)3042);
        GL11.glDepthMask((boolean)false);
        RenderHelper.func_74518_a();
        Random urandom = new Random(this.func_145782_y());
        tessellaator.func_78382_b();
        tessellaator.func_78375_b(0.0f, 1.0f, 0.0f);
        tessellaator.func_78380_c(240);
        float scale = this.field_70544_f * 2.5f;
        float pX = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * (double)p_70539_2_ - field_70556_an);
        float pY = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * (double)p_70539_2_ - field_70554_ao) + this.field_70544_f;
        float pZ = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * (double)p_70539_2_ - field_70555_ap);
        tessellaator.func_78374_a((double)(pX - x * scale - sx * scale), (double)(pY - y * scale), (double)(pZ - z * scale - sz * scale), 1.0, (double)(prog + 1) * frame);
        tessellaator.func_78374_a((double)(pX - x * scale + sx * scale), (double)(pY + y * scale), (double)(pZ - z * scale + sz * scale), 1.0, (double)prog * frame);
        tessellaator.func_78374_a((double)(pX + x * scale + sx * scale), (double)(pY + y * scale), (double)(pZ + z * scale + sz * scale), 0.0, (double)prog * frame);
        tessellaator.func_78374_a((double)(pX + x * scale - sx * scale), (double)(pY - y * scale), (double)(pZ + z * scale - sz * scale), 0.0, (double)(prog + 1) * frame);
        tessellaator.func_78381_a();
        GL11.glPolygonOffset((float)0.0f, (float)0.0f);
        GL11.glEnable((int)2896);
    }
}

