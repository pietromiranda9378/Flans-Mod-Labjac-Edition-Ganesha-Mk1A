/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.ClientPerformanceGovernor;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.guns.EntityBullet;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderBullet
extends Render {
    private static final Map<ModelBase, Integer> MODEL_DISPLAY_LISTS = new IdentityHashMap<ModelBase, Integer>();

    public RenderBullet() {
        this.field_76989_e = 0.0f;
    }

    public void render(EntityBullet bullet, double d, double d1, double d2, float f, float f1) {
        ModelBase model;
        if (bullet.owner == Minecraft.func_71410_x().field_71439_g && (bullet.field_70173_aa < 1 || this.hasTracerBeam(bullet) && bullet.field_70173_aa < 3)) {
            this.renderTracerBeam(bullet, d, d1, d2);
            return;
        }
        if (ClientPerformanceGovernor.shouldCullBullet(bullet)) {
            this.renderTracerBeam(bullet, d, d1, d2);
            return;
        }
        this.func_110777_b(bullet);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)d), (float)((float)d1), (float)((float)d2));
        GL11.glRotatef((float)f, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(90.0f - bullet.field_70127_C - (bullet.field_70125_A - bullet.field_70127_C) * f1), (float)1.0f, (float)0.0f, (float)0.0f);
        if (bullet.type.rotorcraftDroneFlight) {
            float roll = bullet.prevDroneRenderRoll + (bullet.droneRenderRoll - bullet.prevDroneRenderRoll) * f1;
            GL11.glRotatef((float)roll, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (this.shouldTwirl(bullet)) {
            float age = (float)bullet.field_70173_aa + f1;
            float spin = age * bullet.type.missileTwirlSpeed + (float)Math.sin(age * 0.42f) * bullet.type.missileTwirlWobble;
            GL11.glRotatef((float)spin, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        ModelBase modelBase = model = bullet.useAlternateModel && bullet.type.alternateModel != null ? bullet.type.alternateModel : bullet.type.model;
        if (bullet.submunitionDelay < 0) {
            model = bullet.type.launcherMesh;
        }
        if (model != null) {
            RenderBullet.renderCachedModel(model, bullet);
            this.renderThermalModel(model, bullet);
        }
        GL11.glPopMatrix();
        this.renderTracerBeam(bullet, d, d1, d2);
    }

    private void renderThermalModel(ModelBase model, EntityBullet bullet) {
        if (!FlansModClient.isThermalVisionActive()) {
            return;
        }
        float lastLightX = OpenGlHelper.lastBrightnessX;
        float lastLightY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)1048575);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
        RenderBullet.renderCachedModel(model, bullet);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)lastLightX, (float)lastLightY);
        GL11.glPopAttrib();
    }

    private static void renderCachedModel(ModelBase model, EntityBullet bullet) {
        Integer displayList = MODEL_DISPLAY_LISTS.get(model);
        if (displayList == null) {
            model.func_78088_a((Entity)bullet, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
            int generated = GL11.glGenLists((int)1);
            if (generated <= 0) {
                return;
            }
            GL11.glNewList((int)generated, (int)4864);
            model.func_78088_a((Entity)bullet, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
            GL11.glEndList();
            MODEL_DISPLAY_LISTS.put(model, generated);
            return;
        }
        GL11.glCallList((int)displayList);
    }

    public static void clearModelCache() {
        for (Integer displayList : MODEL_DISPLAY_LISTS.values()) {
            if (displayList == null || displayList <= 0) continue;
            GL11.glDeleteLists((int)displayList, (int)1);
        }
        MODEL_DISPLAY_LISTS.clear();
    }

    private boolean shouldTwirl(EntityBullet bullet) {
        return bullet.type != null && !bullet.type.rotorcraftDroneFlight && bullet.type.missileTwirl && (bullet.type.weaponType == EnumWeaponType.MISSILE || bullet.type.manualGuidance || bullet.type.enableSACLOS || bullet.lockedOnTo != null);
    }

    private boolean hasTracerBeam(EntityBullet bullet) {
        return bullet.tracerBeamActive || bullet.type.tracerBeam || bullet.useAlternateModel && bullet.type.alternateTracerBeam;
    }

    private void renderTracerBeam(EntityBullet bullet, double d, double d1, double d2) {
        double sideZ;
        double sideY;
        float alpha;
        boolean useAlternateBeam;
        boolean bl = useAlternateBeam = bullet.useAlternateModel && bullet.type.alternateTracerBeam;
        if (!this.hasTracerBeam(bullet)) {
            return;
        }
        float red = useAlternateBeam ? bullet.type.alternateTracerBeamRed : bullet.type.tracerBeamRed;
        float green = useAlternateBeam ? bullet.type.alternateTracerBeamGreen : bullet.type.tracerBeamGreen;
        float blue = useAlternateBeam ? bullet.type.alternateTracerBeamBlue : bullet.type.tracerBeamBlue;
        float length = useAlternateBeam ? bullet.type.alternateTracerBeamLength : bullet.type.tracerBeamLength;
        float width = useAlternateBeam ? bullet.type.alternateTracerBeamWidth : bullet.type.tracerBeamWidth;
        float f = alpha = useAlternateBeam ? bullet.type.alternateTracerBeamAlpha : bullet.type.tracerBeamAlpha;
        if (length <= 0.0f || width <= 0.0f || alpha <= 0.0f) {
            return;
        }
        double dirX = bullet.field_70159_w;
        double dirY = bullet.field_70181_x;
        double dirZ = bullet.field_70179_y;
        double dirLen = Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ);
        if (dirLen < 1.0E-4) {
            return;
        }
        float speedScale = this.getTracerSpeedScale(dirLen);
        length *= speedScale;
        width *= 1.0f + (speedScale - 1.0f) * 0.2f;
        dirX /= dirLen;
        dirY /= dirLen;
        dirZ /= dirLen;
        double camX = this.field_76990_c.field_78734_h.field_70165_t - bullet.field_70165_t;
        double camZ = this.field_76990_c.field_78734_h.field_70161_v - bullet.field_70161_v;
        double camY = this.field_76990_c.field_78734_h.field_70163_u + (double)this.field_76990_c.field_78734_h.func_70047_e() - bullet.field_70163_u;
        double sideX = dirY * camZ - dirZ * camY;
        double sideLen = Math.sqrt(sideX * sideX + (sideY = dirZ * camX - dirX * camZ) * sideY + (sideZ = dirX * camY - dirY * camX) * sideZ);
        if (sideLen < 1.0E-4) {
            sideX = -dirZ;
            sideY = 0.0;
            sideZ = dirX;
            sideLen = Math.sqrt(sideX * sideX + sideZ * sideZ);
        }
        sideX = sideX / sideLen * (double)width;
        sideY = sideY / sideLen * (double)width;
        sideZ = sideZ / sideLen * (double)width;
        double tailX = d - dirX * (double)length;
        double tailY = d1 - dirY * (double)length;
        double tailZ = d2 - dirZ * (double)length;
        float lastLightX = OpenGlHelper.lastBrightnessX;
        float lastLightY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)24836);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        this.drawTracerQuad(d, d1, d2, tailX, tailY, tailZ, sideX * 3.0, sideY * 3.0, sideZ * 3.0, red, green, blue, alpha * 0.22f);
        this.drawTracerQuad(d, d1, d2, tailX, tailY, tailZ, sideX, sideY, sideZ, red, green, blue, alpha);
        this.drawTracerLine(d, d1, d2, tailX, tailY, tailZ, red, green, blue, alpha);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)lastLightX, (float)lastLightY);
        GL11.glDepthMask((boolean)true);
        GL11.glPopAttrib();
    }

    private float getTracerSpeedScale(double speed) {
        if (speed <= 15.0) {
            return 1.0f;
        }
        return (float)Math.min(3.0, Math.sqrt(speed / 15.0));
    }

    private void drawTracerQuad(double headX, double headY, double headZ, double tailX, double tailY, double tailZ, double sideX, double sideY, double sideZ, float red, float green, float blue, float alpha) {
        GL11.glBegin((int)7);
        GL11.glColor4f((float)red, (float)green, (float)blue, (float)alpha);
        GL11.glVertex3d((double)(headX + sideX), (double)(headY + sideY), (double)(headZ + sideZ));
        GL11.glVertex3d((double)(headX - sideX), (double)(headY - sideY), (double)(headZ - sideZ));
        GL11.glColor4f((float)red, (float)green, (float)blue, (float)0.0f);
        GL11.glVertex3d((double)(tailX - sideX), (double)(tailY - sideY), (double)(tailZ - sideZ));
        GL11.glVertex3d((double)(tailX + sideX), (double)(tailY + sideY), (double)(tailZ + sideZ));
        GL11.glEnd();
    }

    private void drawTracerLine(double headX, double headY, double headZ, double tailX, double tailY, double tailZ, float red, float green, float blue, float alpha) {
        GL11.glLineWidth((float)3.0f);
        GL11.glBegin((int)1);
        GL11.glColor4f((float)red, (float)green, (float)blue, (float)alpha);
        GL11.glVertex3d((double)headX, (double)headY, (double)headZ);
        GL11.glColor4f((float)red, (float)green, (float)blue, (float)0.0f);
        GL11.glVertex3d((double)tailX, (double)tailY, (double)tailZ);
        GL11.glEnd();
    }

    public void func_76986_a(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.render((EntityBullet)entity, d, d1, d2, f, f1);
    }

    protected ResourceLocation func_110775_a(Entity entity) {
        EntityBullet bullet = (EntityBullet)entity;
        if (bullet.useAlternateModel && bullet.type.alternateTexture != null) {
            return FlansModResourceHandler.getAuxiliaryTexture(bullet.type.alternateTexture);
        }
        return FlansModResourceHandler.getTexture(bullet.type);
    }
}

