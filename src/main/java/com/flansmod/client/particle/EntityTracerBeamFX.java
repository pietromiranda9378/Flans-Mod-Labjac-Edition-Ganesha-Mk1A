/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.particle;

import com.flansmod.client.particle.ThermalParticleRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public class EntityTracerBeamFX
extends EntityFX {
    private final double startX;
    private final double startY;
    private final double startZ;
    private final double endX;
    private final double endY;
    private final double endZ;
    private final float red;
    private final float green;
    private final float blue;
    private final float beamAlpha;
    private final float beamWidth;

    public EntityTracerBeamFX(World world, double sx, double sy, double sz, double ex, double ey, double ez, float r, float g, float b, float alpha, float width) {
        super(world, ex, ey, ez, 0.0, 0.0, 0.0);
        this.startX = sx;
        this.startY = sy;
        this.startZ = sz;
        this.endX = ex;
        this.endY = ey;
        this.endZ = ez;
        this.red = r;
        this.green = g;
        this.blue = b;
        this.beamAlpha = alpha;
        this.beamWidth = width;
        this.field_70547_e = 3;
        this.field_70546_d = 0;
        this.field_70545_g = 0.0f;
        this.field_70145_X = true;
        this.field_70155_l = 2000.0;
    }

    public int func_70537_b() {
        return 3;
    }

    public float getEntityBrightness(float partialTicks) {
        return 1.0f;
    }

    public int func_70070_b(float partialTicks) {
        return 0xF000F0;
    }

    public void func_70539_a(Tessellator tessellator, float partialTicks, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        double sideZ;
        double camX;
        double sideY;
        double camY;
        float life = 1.0f - ((float)this.field_70546_d + partialTicks) / (float)this.field_70547_e;
        float alpha = this.beamAlpha * life;
        if (alpha <= 0.0f) {
            return;
        }
        double ex = this.endX - field_70556_an;
        double sx = this.startX - field_70556_an;
        double dirX = ex - sx;
        double ey = this.endY - field_70554_ao;
        double sy = this.startY - field_70554_ao;
        double dirY = ey - sy;
        double ez = this.endZ - field_70555_ap;
        double sz = this.startZ - field_70555_ap;
        double dirZ = ez - sz;
        double dirLen = Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ);
        if (dirLen < 1.0E-4) {
            return;
        }
        dirX /= dirLen;
        dirY /= dirLen;
        dirZ /= dirLen;
        EntityLivingBase camera = Minecraft.func_71410_x().field_71451_h;
        double midX = (this.startX + this.endX) * 0.5;
        double midY = (this.startY + this.endY) * 0.5;
        double midZ = (this.startZ + this.endZ) * 0.5;
        double camZ = camera == null ? 0.0 : camera.field_70161_v - midZ;
        double sideX = dirY * camZ - dirZ * (camY = camera == null ? 1.0 : camera.field_70163_u + (double)camera.func_70047_e() - midY);
        double sideLen = Math.sqrt(sideX * sideX + (sideY = dirZ * (camX = camera == null ? 0.0 : camera.field_70165_t - midX) - dirX * camZ) * sideY + (sideZ = dirX * camY - dirY * camX) * sideZ);
        if (sideLen < 1.0E-4) {
            sideX = -dirZ;
            sideY = 0.0;
            sideZ = dirX;
            sideLen = Math.sqrt(sideX * sideX + sideZ * sideZ);
        }
        double upX = dirY * (sideZ /= sideLen) - dirZ * (sideY /= sideLen);
        double upY = dirZ * (sideX /= sideLen) - dirX * sideZ;
        double upZ = dirX * sideY - dirY * sideX;
        double diagAX = sideX + upX;
        double diagAY = sideY + upY;
        double diagAZ = sideZ + upZ;
        double diagBX = sideX - upX;
        double diagBY = sideY - upY;
        double diagBZ = sideZ - upZ;
        double diagALen = Math.sqrt(diagAX * diagAX + diagAY * diagAY + diagAZ * diagAZ);
        double diagBLen = Math.sqrt(diagBX * diagBX + diagBY * diagBY + diagBZ * diagBZ);
        if (diagALen > 1.0E-4) {
            diagAX /= diagALen;
            diagAY /= diagALen;
            diagAZ /= diagALen;
        }
        if (diagBLen > 1.0E-4) {
            diagBX /= diagBLen;
            diagBY /= diagBLen;
            diagBZ /= diagBLen;
        }
        float oldLightX = OpenGlHelper.lastBrightnessX;
        float oldLightY = OpenGlHelper.lastBrightnessY;
        GL11.glPushMatrix();
        GL11.glPushAttrib((int)24832);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        this.drawBeamQuad(tessellator, sx, sy, sz, ex, ey, ez, sideX, sideY, sideZ, this.beamWidth * 2.7f, alpha * 0.22f);
        this.drawBeamQuad(tessellator, sx, sy, sz, ex, ey, ez, upX, upY, upZ, this.beamWidth * 2.7f, alpha * 0.18f);
        this.drawBeamQuad(tessellator, sx, sy, sz, ex, ey, ez, diagAX, diagAY, diagAZ, this.beamWidth * 1.45f, alpha * 0.34f);
        this.drawBeamQuad(tessellator, sx, sy, sz, ex, ey, ez, diagBX, diagBY, diagBZ, this.beamWidth * 1.45f, alpha * 0.34f);
        this.drawBeamQuad(tessellator, sx, sy, sz, ex, ey, ez, sideX, sideY, sideZ, this.beamWidth * 0.55f, alpha);
        this.drawBeamQuad(tessellator, sx, sy, sz, ex, ey, ez, upX, upY, upZ, this.beamWidth * 0.55f, alpha * 0.9f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)oldLightX, (float)oldLightY);
        GL11.glDepthMask((boolean)true);
        GL11.glPopAttrib();
        GL11.glPopMatrix();
    }

    private void drawBeamQuad(Tessellator tessellator, double sx, double sy, double sz, double ex, double ey, double ez, double sideX, double sideY, double sideZ, float width, float alpha) {
        double wx = sideX * (double)width;
        double wy = sideY * (double)width;
        double wz = sideZ * (double)width;
        tessellator.func_78382_b();
        ThermalParticleRenderer.setColor(tessellator, this.red, this.green, this.blue, alpha);
        tessellator.func_78377_a(ex + wx, ey + wy, ez + wz);
        tessellator.func_78377_a(ex - wx, ey - wy, ez - wz);
        tessellator.func_78377_a(sx - wx, sy - wy, sz - wz);
        tessellator.func_78377_a(sx + wx, sy + wy, sz + wz);
        tessellator.func_78381_a();
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_70106_y();
        }
    }
}

