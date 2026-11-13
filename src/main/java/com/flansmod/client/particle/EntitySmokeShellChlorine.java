/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.particle;

import cpw.mods.fml.client.FMLClientHandler;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class EntitySmokeShellChlorine
extends EntityFX {
    public int disTime;
    public static ResourceLocation icon = new ResourceLocation("flansmod", "particle/FMSmoke.png");

    public EntitySmokeShellChlorine(World w, double px, double py, double pz, double mx, double my, double mz) {
        super(w, px, py, pz, mx, my, mz);
        this.field_70547_e = 500;
        this.field_70545_g = 1.0f;
        this.field_70159_w = mx * 0.1;
        this.field_70181_x = my;
        this.field_70179_y = mz * 0.1;
        this.field_70544_f = 0.0f;
        this.disTime = 10;
        icon = new ResourceLocation("flansmod", "particle/FMSmoke.png");
    }

    public int func_70537_b() {
        return 3;
    }

    public float getEntityBrightness(float f) {
        return 1.0f;
    }

    public void func_70539_a(Tessellator par1Tessellator, float par2, float par3, float par4, float par5, float par6, float par7) {
        GL11.glPushMatrix();
        par1Tessellator.func_78382_b();
        GL11.glAlphaFunc((int)516, (float)0.001f);
        GL11.glEnable((int)3042);
        int srcBlend = GL11.glGetInteger((int)3041);
        int dstBlend = GL11.glGetInteger((int)3040);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        GL11.glDepthMask((boolean)false);
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/FMSmokeChlorine.png"));
        float scale = 15.0f + (float)this.field_70546_d * 0.01f;
        float xPos = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * (double)par2 - field_70556_an);
        float yPos = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * (double)par2 - field_70554_ao);
        float zPos = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * (double)par2 - field_70555_ap);
        float colorIntensity = 0.5f;
        par1Tessellator.func_78369_a(this.field_70552_h * colorIntensity * 2.0f, this.field_70553_i * colorIntensity * 2.75f, this.field_70551_j * colorIntensity * 1.5f, 1.0f - (float)(this.field_70546_d * this.field_70546_d * this.field_70546_d) * 8.1E-9f);
        par1Tessellator.func_78374_a((double)(xPos - par3 * scale - par6 * scale), (double)(yPos - par4 * scale), (double)(zPos - par5 * scale - par7 * scale), 0.0, 1.0);
        par1Tessellator.func_78374_a((double)(xPos - par3 * scale + par6 * scale), (double)(yPos + par4 * scale), (double)(zPos - par5 * scale + par7 * scale), 1.0, 1.0);
        par1Tessellator.func_78374_a((double)(xPos + par3 * scale + par6 * scale), (double)(yPos + par4 * scale), (double)(zPos + par5 * scale + par7 * scale), 1.0, 0.0);
        par1Tessellator.func_78374_a((double)(xPos + par3 * scale - par6 * scale), (double)(yPos - par4 * scale), (double)(zPos + par5 * scale - par7 * scale), 0.0, 0.0);
        par1Tessellator.func_78381_a();
        GL11.glBlendFunc((int)srcBlend, (int)dstBlend);
        GL11.glDisable((int)3042);
        GL11.glDepthMask((boolean)true);
        GL11.glPopMatrix();
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_70106_y();
        }
        this.field_70181_x += 1.0E-5;
        this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        if (this.func_70090_H()) {
            this.field_70181_x *= 9.0E-5;
            this.field_70181_x += 1.0E-4;
        }
    }
}

