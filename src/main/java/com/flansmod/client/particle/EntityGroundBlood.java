/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.particle;

import com.flansmod.client.FlansModClient;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class EntityGroundBlood
extends EntityFX {
    private int skin = 0;
    private int dir = 0;

    public EntityGroundBlood(World par1World, double par2, double par4, double par6) {
        super(par1World, par2, par4, par6, 0.0, 0.0, 0.0);
        this.field_70159_w *= (double)0.8f;
        this.field_70181_x *= (double)0.8f;
        this.field_70179_y *= (double)0.8f;
        this.field_70181_x += (double)0.1f;
        this.field_70551_j = 1.0f;
        this.field_70553_i = 1.0f;
        this.field_70552_h = 1.0f;
        this.field_70547_e = 700;
        this.field_70145_X = false;
        this.field_70544_f = 2 + this.field_70146_Z.nextInt(5);
        this.dir = this.field_70146_Z.nextInt(4);
        this.skin = this.field_70146_Z.nextInt(6);
    }

    public void func_70539_a(Tessellator par1Tessellator, float par2, float par3, float par4, float par5, float par6, float par7) {
        if (!FlansModClient.renderBloodParticles) {
            return;
        }
        par3 = 0.0f + this.field_70177_z;
        par4 = 0.0f;
        par5 = 1.0f;
        par6 = -1.0f;
        par7 = 0.0f + this.field_70177_z;
        par1Tessellator.func_78381_a();
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(new ResourceLocation("flansmod", "particle/Blood_" + this.skin + ".png"));
        float ff = ((float)this.field_70546_d + par2) / (float)this.field_70547_e;
        float f6 = (float)this.field_94054_b / 16.0f;
        float f7 = f6 + 0.0624375f;
        float f8 = (float)this.field_94055_c / 16.0f;
        float f9 = f8 + 0.0624375f;
        float f10 = 0.1f * this.field_70544_f;
        float f11 = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * (double)par2 - field_70556_an);
        float f12 = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * (double)par2 - field_70554_ao - 0.05);
        float f13 = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * (double)par2 - field_70555_ap);
        float f14 = 1.0f;
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderHelper.func_74518_a();
        par1Tessellator.func_78382_b();
        par1Tessellator.func_78380_c(224);
        if (this.dir == 0) {
            f6 = 0.0f;
            f7 = 1.0f;
            f8 = 0.0f;
            f9 = 1.0f;
        } else if (this.dir == 1) {
            f6 = 0.0f;
            f7 = 1.0f;
            f8 = 1.0f;
            f9 = 0.0f;
        } else if (this.dir == 2) {
            f6 = 1.0f;
            f7 = 0.0f;
            f8 = 1.0f;
            f9 = 0.0f;
        } else {
            f6 = 1.0f;
            f7 = 0.0f;
            f8 = 0.0f;
            f9 = 1.0f;
        }
        par1Tessellator.func_78369_a(this.field_70552_h * f14, this.field_70553_i * f14, this.field_70551_j * f14, this.field_82339_as);
        par1Tessellator.func_78374_a((double)(f11 - par3 * f10 - par6 * f10), (double)(f12 - par4 * f10), (double)(f13 - par5 * f10 - par7 * f10), (double)f7, (double)f9);
        par1Tessellator.func_78374_a((double)(f11 - par3 * f10 + par6 * f10), (double)(f12 + par4 * f10), (double)(f13 - par5 * f10 + par7 * f10), (double)f7, (double)f8);
        par1Tessellator.func_78374_a((double)(f11 + par3 * f10 + par6 * f10), (double)(f12 + par4 * f10), (double)(f13 + par5 * f10 + par7 * f10), (double)f6, (double)f8);
        par1Tessellator.func_78374_a((double)(f11 + par3 * f10 - par6 * f10), (double)(f12 - par4 * f10), (double)(f13 + par5 * f10 - par7 * f10), (double)f6, (double)f9);
        par1Tessellator.func_78381_a();
        GL11.glPolygonOffset((float)0.0f, (float)0.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("textures/particle/particles.png"));
        par1Tessellator.func_78382_b();
    }

    public void func_70071_h_() {
        if (this.field_70170_p != null) {
            this.field_70169_q = this.field_70165_t;
            this.field_70167_r = this.field_70163_u;
            this.field_70166_s = this.field_70161_v;
            if (this.field_70546_d++ >= this.field_70547_e) {
                this.func_70106_y();
            }
            float f = this.field_70546_d / this.field_70547_e;
            this.field_70181_x -= 0.025;
            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= (double)0.999f;
            this.field_70181_x *= (double)0.999f;
            this.field_70179_y *= (double)0.999f;
            if (this.field_70122_E) {
                this.field_70159_w *= (double)0.7f;
                this.field_70179_y *= (double)0.7f;
            }
        }
    }
}

