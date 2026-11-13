/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.AdvancedModelLoader
 *  net.minecraftforge.client.model.IModelCustom
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.entity;

import com.hfr.entity.EntityNukeCloudSmall;
import com.hfr.main.ResourceManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.IModelCustom;
import org.lwjgl.opengl.GL11;

public class RenderSmallNukeMK3
extends Render {
    private static final ResourceLocation objTesterModelRL = new ResourceLocation("hfr", "models/mush.hmf");
    private IModelCustom blastModel = AdvancedModelLoader.loadModel((ResourceLocation)objTesterModelRL);
    private ResourceLocation blastTexture = new ResourceLocation("hfr", "textures/models/fireball.png");
    private static final ResourceLocation ringModelRL = new ResourceLocation("hfr", "models/Ring.obj");
    private IModelCustom ringModel = AdvancedModelLoader.loadModel((ResourceLocation)ringModelRL);
    private ResourceLocation ringTexture = new ResourceLocation("hfr", "textures/models/Ring2.png");
    private static final ResourceLocation ringBigModelRL = new ResourceLocation("hfr", "models/RingBig.obj");
    private IModelCustom ringBigModel = AdvancedModelLoader.loadModel((ResourceLocation)ringBigModelRL);
    private ResourceLocation ringBigTexture = new ResourceLocation("hfr", "textures/models/Ring2.png");
    public float scale = 0.0f;
    public float ring = 0.0f;

    public void func_76986_a(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        this.render((EntityNukeCloudSmall)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }

    public void render(EntityNukeCloudSmall cloud, double posX, double posY, double posZ, float fa, float fb) {
        float f;
        float i;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)((float)posX), (float)((float)posY + 0.25f), (float)((float)posZ));
        GL11.glDisable((int)2896);
        GL11.glEnable((int)2884);
        float size = cloud.func_70096_w().func_111145_d(18);
        GL11.glScalef((float)size, (float)size, (float)size);
        int age = cloud.age;
        int shockScale = age * 4;
        int fireScale = (int)((double)(age - 25) * 1.5);
        if (age < 50) {
            GL11.glPushMatrix();
            GL11.glColor4f((float)0.2f, (float)0.2f, (float)0.2f, (float)0.9f);
            GL11.glDisable((int)3553);
            GL11.glEnable((int)3042);
            GL11.glBlendFunc((int)770, (int)1);
            GL11.glScalef((float)shockScale, (float)shockScale, (float)shockScale);
            GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
            for (i = 0.9f; i <= 1.0f; i += 0.05f) {
                GL11.glScalef((float)i, (float)i, (float)i);
                ResourceManager.sphere_ruv.renderAll();
                ResourceManager.sphere_iuv.renderAll();
                GL11.glScalef((float)(1.0f / i), (float)(1.0f / i), (float)(1.0f / i));
            }
            GL11.glDisable((int)3042);
            GL11.glColor4f((float)0.4f, (float)0.4f, (float)0.4f, (float)1.0f);
            GL11.glScalef((float)0.6f, (float)(1.0f / (float)shockScale * 5.0f), (float)0.6f);
            this.ringModel.renderAll();
            GL11.glScalef((float)1.1f, (float)1.0f, (float)1.1f);
            this.ringModel.renderAll();
            GL11.glScalef((float)1.1f, (float)1.0f, (float)1.1f);
            this.ringModel.renderAll();
            GL11.glEnable((int)3553);
            GL11.glPopMatrix();
        }
        if (age >= 50 && age < 150) {
            GL11.glPushMatrix();
            GL11.glColor4f((float)0.4f, (float)0.15f, (float)0.0f, (float)0.9f);
            GL11.glDisable((int)3553);
            GL11.glEnable((int)3042);
            GL11.glBlendFunc((int)770, (int)1);
            GL11.glTranslatef((float)0.0f, (float)((float)fireScale * 0.75f), (float)0.0f);
            GL11.glScalef((float)((float)fireScale * 0.85f), (float)fireScale, (float)((float)fireScale * 0.85f));
            for (i = 0.6f; i <= 1.0f; i += 0.2f) {
                GL11.glScalef((float)i, (float)i, (float)i);
                ResourceManager.sphere_ruv.renderAll();
                GL11.glScalef((float)(1.0f / i), (float)(1.0f / i), (float)(1.0f / i));
            }
            GL11.glDisable((int)3042);
            GL11.glEnable((int)3553);
            GL11.glPopMatrix();
        }
        if (age >= 150) {
            GL11.glPushMatrix();
            this.func_110776_a(this.blastTexture);
            GL11.glTranslatef((float)0.0f, (float)-50.0f, (float)0.0f);
            GL11.glScalef((float)6.0f, (float)6.0f, (float)6.0f);
            GL11.glDisable((int)2884);
            this.blastModel.renderAll();
            GL11.glEnable((int)2884);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glDisable((int)3553);
            GL11.glScalef((float)1.5f, (float)1.5f, (float)1.5f);
            GL11.glColor4f((float)0.4f, (float)0.4f, (float)0.4f, (float)1.0f);
            GL11.glScalef((float)10.0f, (float)10.0f, (float)10.0f);
            f = 1.8f + (float)Math.sin((double)age / 20.0 + 90.0) * 0.25f * 0.5f;
            float f1 = 1.0f + (float)Math.sin((double)age / 10.0) * 0.15f;
            GL11.glScalef((float)f, (float)1.0f, (float)f);
            GL11.glTranslatef((float)0.0f, (float)(3.5f + f1 * 0.25f), (float)0.0f);
            this.ringModel.renderAll();
            GL11.glTranslatef((float)0.0f, (float)(-f1 * 0.25f * 2.0f), (float)0.0f);
            this.ringModel.renderAll();
            GL11.glEnable((int)3553);
            GL11.glPopMatrix();
        }
        if (age >= 50) {
            GL11.glPushMatrix();
            GL11.glDisable((int)3553);
            GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
            GL11.glColor4f((float)0.4f, (float)0.4f, (float)0.4f, (float)1.0f);
            f = (float)Math.min((double)(age - 50) * 0.5, 20.0);
            GL11.glScalef((float)f, (float)15.0f, (float)f);
            GL11.glScalef((float)1.5f, (float)1.0f, (float)1.5f);
            GL11.glTranslatef((float)0.0f, (float)-0.15f, (float)0.0f);
            GL11.glScalef((float)1.5f, (float)1.0f, (float)1.5f);
            GL11.glTranslatef((float)0.0f, (float)-0.15f, (float)0.0f);
            GL11.glEnable((int)3553);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glDisable((int)3553);
            GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
            GL11.glColor4f((float)0.6f, (float)0.6f, (float)0.6f, (float)1.0f);
            float f0 = (float)Math.min((double)(age - 50) * 0.25, 20.0) * 5.0f;
            GL11.glScalef((float)f0, (float)15.0f, (float)f0);
            GL11.glTranslatef((float)0.0f, (float)3.5f, (float)0.0f);
            this.ringBigModel.renderAll();
            GL11.glTranslatef((float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glScalef((float)0.65f, (float)1.0f, (float)0.65f);
            this.ringModel.renderAll();
            GL11.glEnable((int)3553);
            GL11.glPopMatrix();
        }
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glPopMatrix();
    }

    protected ResourceLocation func_110775_a(Entity p_110775_1_) {
        return this.blastTexture;
    }
}

