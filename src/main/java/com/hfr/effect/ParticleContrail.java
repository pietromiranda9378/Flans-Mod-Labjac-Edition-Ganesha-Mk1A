/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.OpenGlHelper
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
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class ParticleContrail
extends EntityFX {
    private static final ResourceLocation texture = new ResourceLocation("hfr:textures/particle/contrail.png");
    private TextureManager theRenderEngine;
    private int age;
    private int maxAge;

    public ParticleContrail(TextureManager p_i1213_1_, World p_i1218_1_, double p_i1218_2_, double p_i1218_4_, double p_i1218_6_) {
        super(p_i1218_1_, p_i1218_2_, p_i1218_4_, p_i1218_6_);
        this.theRenderEngine = p_i1213_1_;
        this.maxAge = 100 + this.field_70146_Z.nextInt(40);
        this.field_70551_j = 0.0f;
        this.field_70553_i = 0.0f;
        this.field_70552_h = 0.0f;
        this.field_70544_f = 1.0f;
    }

    public ParticleContrail(TextureManager p_i1213_1_, World p_i1218_1_, double p_i1218_2_, double p_i1218_4_, double p_i1218_6_, float red, float green, float blue, float scale) {
        super(p_i1218_1_, p_i1218_2_, p_i1218_4_, p_i1218_6_);
        this.theRenderEngine = p_i1213_1_;
        this.maxAge = 100 + this.field_70146_Z.nextInt(40);
        this.field_70552_h = red;
        this.field_70553_i = green;
        this.field_70551_j = blue;
        this.field_70544_f = scale;
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_82339_as = 1.0f - (float)this.age / (float)this.maxAge;
        ++this.age;
        if (this.age == this.maxAge) {
            this.func_70106_y();
        }
    }

    public int func_70537_b() {
        return 3;
    }

    public void func_70539_a(Tessellator p_70539_1_, float p_70539_2_, float p_70539_3_, float p_70539_4_, float p_70539_5_, float p_70539_6_, float p_70539_7_) {
        this.theRenderEngine.func_110577_a(texture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        RenderHelper.func_74518_a();
        Random urandom = new Random(this.func_145782_y());
        for (int i = 0; i < 6; ++i) {
            p_70539_1_.func_78382_b();
            float mod = urandom.nextFloat() * 0.2f + 0.2f;
            p_70539_1_.func_78369_a(this.field_70552_h + mod, this.field_70553_i + mod, this.field_70551_j + mod, this.field_82339_as);
            p_70539_1_.func_78375_b(0.0f, 1.0f, 0.0f);
            p_70539_1_.func_78380_c(240);
            float scale = this.field_82339_as + 0.5f * this.field_70544_f;
            float pX = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * (double)p_70539_2_ - field_70556_an + urandom.nextGaussian() * 0.5);
            float pY = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * (double)p_70539_2_ - field_70554_ao + urandom.nextGaussian() * 0.5);
            float pZ = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * (double)p_70539_2_ - field_70555_ap + urandom.nextGaussian() * 0.5);
            p_70539_1_.func_78374_a((double)(pX - p_70539_3_ * scale - p_70539_6_ * scale), (double)(pY - p_70539_4_ * scale), (double)(pZ - p_70539_5_ * scale - p_70539_7_ * scale), 1.0, 1.0);
            p_70539_1_.func_78374_a((double)(pX - p_70539_3_ * scale + p_70539_6_ * scale), (double)(pY + p_70539_4_ * scale), (double)(pZ - p_70539_5_ * scale + p_70539_7_ * scale), 1.0, 0.0);
            p_70539_1_.func_78374_a((double)(pX + p_70539_3_ * scale + p_70539_6_ * scale), (double)(pY + p_70539_4_ * scale), (double)(pZ + p_70539_5_ * scale + p_70539_7_ * scale), 0.0, 0.0);
            p_70539_1_.func_78374_a((double)(pX + p_70539_3_ * scale - p_70539_6_ * scale), (double)(pY - p_70539_4_ * scale), (double)(pZ + p_70539_5_ * scale - p_70539_7_ * scale), 0.0, 1.0);
            p_70539_1_.func_78381_a();
        }
        GL11.glPolygonOffset((float)0.0f, (float)0.0f);
        GL11.glEnable((int)2896);
    }
}

