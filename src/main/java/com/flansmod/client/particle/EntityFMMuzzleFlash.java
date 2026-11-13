/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.particle;

import com.flansmod.client.particle.ParticleRenderHelper;
import cpw.mods.fml.client.FMLClientHandler;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class EntityFMMuzzleFlash
extends EntityFX {
    public EntityFMMuzzleFlash(World w, double px, double py, double pz, double mx, double my, double mz) {
        super(w, px, py, pz, mx, my, mz);
        this.field_70547_e = (int)((double)this.field_70547_e * 0.25);
        this.field_70545_g = 0.0f;
        this.field_70159_w = mx;
        this.field_70181_x = my;
        this.field_70179_y = mz;
    }

    public int func_70537_b() {
        return 3;
    }

    public float getEntityBrightness(float f) {
        return 1.0f;
    }

    public void func_70539_a(Tessellator par1Tessellator, float par2, float par3, float par4, float par5, float par6, float par7) {
        GL11.glPushMatrix();
        GL11.glPushAttrib((int)24832);
        GL11.glAlphaFunc((int)516, (float)0.001f);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        double progress = (double)this.field_70546_d / (double)this.field_70547_e;
        if (progress < 0.3) {
            FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/MuzzleFlash1.png"));
        } else if (progress < 0.6) {
            FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/MuzzleFlash2.png"));
        } else if (progress < 0.8) {
            FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/MuzzleFlash3.png"));
        } else {
            FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/MuzzleFlash4.png"));
        }
        float scale = 0.1f * this.field_70544_f;
        float xPos = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * (double)par2 - field_70556_an);
        float yPos = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * (double)par2 - field_70554_ao);
        float zPos = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * (double)par2 - field_70555_ap);
        float colorIntensity = 1.0f;
        par1Tessellator.func_78382_b();
        par1Tessellator.func_78386_a(this.field_70552_h * colorIntensity, this.field_70553_i * colorIntensity, this.field_70551_j * colorIntensity);
        par1Tessellator.func_78380_c(0xF000F0);
        par1Tessellator.func_78374_a((double)(xPos - par3 * scale - par6 * scale), (double)(yPos - par4 * scale), (double)(zPos - par5 * scale - par7 * scale), 0.0, 1.0);
        par1Tessellator.func_78374_a((double)(xPos - par3 * scale + par6 * scale), (double)(yPos + par4 * scale), (double)(zPos - par5 * scale + par7 * scale), 1.0, 1.0);
        par1Tessellator.func_78374_a((double)(xPos + par3 * scale + par6 * scale), (double)(yPos + par4 * scale), (double)(zPos + par5 * scale + par7 * scale), 1.0, 0.0);
        par1Tessellator.func_78374_a((double)(xPos + par3 * scale - par6 * scale), (double)(yPos - par4 * scale), (double)(zPos + par5 * scale - par7 * scale), 0.0, 0.0);
        par1Tessellator.func_78381_a();
        ParticleRenderHelper.drawDepthCutout(par1Tessellator, 0.5f, xPos, yPos, zPos, par3, par4, par5, par6, par7, scale);
        GL11.glPopAttrib();
        GL11.glPopMatrix();
    }

    public AxisAlignedBB func_70046_E() {
        this.field_70121_D.func_72314_b(1.0, 1.0, 1.0);
        return this.field_70121_D;
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70159_w += this.field_70146_Z.nextGaussian() * 0.005;
        this.field_70181_x += this.field_70146_Z.nextGaussian() * 0.005;
        this.field_70179_y += this.field_70146_Z.nextGaussian() * 0.005;
        this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.5;
        this.field_70181_x *= 0.1;
        this.field_70179_y *= 0.5;
        if (this.field_70122_E || this.field_70546_d++ >= this.field_70547_e) {
            this.func_70106_y();
        }
    }
}

