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

import com.flansmod.common.FlansMod;
import cpw.mods.fml.client.FMLClientHandler;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class EntitySmokeGrenade
extends EntityFX {
    public int dischargeTime;

    public EntitySmokeGrenade(World w, double px, double py, double pz, double mx, double my, double mz) {
        super(w, px, py, pz, mx, my, mz);
        this.field_70547_e *= 20;
        this.field_70545_g = 3.0f;
        this.field_70159_w = mx;
        this.field_70181_x = my;
        this.field_70179_y = mz;
        this.dischargeTime = 3;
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
        GL11.glBlendFunc((int)1, (int)771);
        GL11.glDepthMask((boolean)false);
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/case.png"));
        float scale = 0.1f * this.field_70544_f;
        float xPos = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * (double)par2 - field_70556_an);
        float yPos = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * (double)par2 - field_70554_ao);
        float zPos = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * (double)par2 - field_70555_ap);
        float colorIntensity = 1.0f;
        par1Tessellator.func_78386_a(this.field_70552_h * colorIntensity, this.field_70553_i * colorIntensity, this.field_70551_j * colorIntensity);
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

    public AxisAlignedBB func_70046_E() {
        this.field_70121_D.func_72314_b(1.0, 1.0, 1.0);
        return this.field_70121_D;
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_70106_y();
        }
        this.field_70181_x -= 0.08 * (double)this.field_70545_g;
        this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 1.29;
        this.field_70181_x *= 1.29;
        this.field_70179_y *= 1.29;
        if (this.field_70170_p.func_72953_d(this.field_70121_D)) {
            this.field_70181_x = 1.0;
        }
        --this.dischargeTime;
        if (this.dischargeTime < 0) {
            double dx = this.field_70165_t - this.field_70169_q;
            double dy = this.field_70163_u - this.field_70167_r;
            double dz = this.field_70161_v - this.field_70166_s;
            FlansMod.proxy.spawnParticle("flansmod.smokeburst", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
            FlansMod.proxy.spawnParticle("flansmod.bigsmoke", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
            this.func_70106_y();
        }
        int NUM = 5;
        for (int i = 0; i < NUM; ++i) {
            double dx = (this.field_70165_t - this.field_70169_q) / (double)NUM;
            double dy = (this.field_70163_u - this.field_70167_r) / (double)NUM;
            double dz = (this.field_70161_v - this.field_70166_s) / (double)NUM;
            FlansMod.proxy.spawnParticle("explode", this.field_70169_q + dx * (double)i, this.field_70167_r + dy * (double)i, this.field_70166_s + dz * (double)i, 0.0, 0.0, 0.0);
        }
        if (this.field_70122_E) {
            this.func_70106_y();
        }
    }
}

