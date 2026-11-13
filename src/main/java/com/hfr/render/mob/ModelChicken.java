/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.MathHelper
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.mob;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelChicken
extends ModelBase {
    public ModelRenderer RightLeg2;
    public ModelRenderer LeftLeg2;
    public ModelRenderer Body1;
    public ModelRenderer RightLeg1;
    public ModelRenderer RightLeg3;
    public ModelRenderer LeftLeg1;
    public ModelRenderer LeftLeg3;
    public ModelRenderer Neck;
    public ModelRenderer Body3;
    public ModelRenderer RightWing;
    public ModelRenderer LeftWing;
    public ModelRenderer Neck2;
    public ModelRenderer Head;
    public ModelRenderer Beak1;
    public ModelRenderer Beak2;
    public ModelRenderer Crest;
    public ModelRenderer Crest2;
    public ModelRenderer Body4;
    public ModelRenderer Body5;

    public ModelChicken() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        this.LeftLeg3 = new ModelRenderer((ModelBase)this, 0, 29);
        this.LeftLeg3.func_78793_a(0.0f, -0.1f, 0.0f);
        this.LeftLeg3.func_78790_a(-1.0f, 3.0f, -4.0f, 3, 0, 3, 0.0f);
        this.setRotateAngle(this.LeftLeg3, 0.3403392f, -0.0f, 0.0f);
        this.RightWing = new ModelRenderer((ModelBase)this, 54, 0);
        this.RightWing.func_78793_a(-3.0f, -4.0f, -3.0f);
        this.RightWing.func_78790_a(-1.0f, -0.13f, -1.0f, 1, 3, 4, 0.0f);
        this.setRotateAngle(this.RightWing, 0.10471976f, -0.13962634f, 0.0f);
        this.Body1 = new ModelRenderer((ModelBase)this, 40, 20);
        this.Body1.func_78793_a(0.0f, 20.0f, 0.0f);
        this.Body1.func_78790_a(-3.0f, -5.53f, -4.0f, 6, 6, 6, 0.0f);
        this.LeftWing = new ModelRenderer((ModelBase)this, 54, 0);
        this.LeftWing.func_78793_a(3.0f, -4.0f, -3.0f);
        this.LeftWing.func_78790_a(0.0f, -0.13f, -1.0f, 1, 3, 4, 0.0f);
        this.setRotateAngle(this.LeftWing, 0.10471976f, 0.13962634f, 0.0f);
        this.Head = new ModelRenderer((ModelBase)this, 0, 13);
        this.Head.func_78793_a(0.0f, -2.2f, -1.73f);
        this.Head.func_78790_a(-1.5f, -2.87f, -3.0f, 3, 4, 3, 0.0f);
        this.setRotateAngle(this.Head, 0.83775806f, 0.0f, 0.0f);
        this.Beak2 = new ModelRenderer((ModelBase)this, 0, 10);
        this.Beak2.func_78793_a(0.0f, 0.3f, 0.27f);
        this.Beak2.func_78790_a(-0.5f, -1.2f, -4.6f, 1, 1, 2, 0.0f);
        this.Crest = new ModelRenderer((ModelBase)this, 0, 0);
        this.Crest.func_78793_a(0.0f, -0.1f, 0.77f);
        this.Crest.func_78790_a(0.0f, -4.07f, -3.87f, 0, 2, 3, 0.0f);
        this.setRotateAngle(this.Crest, 0.2443461f, -0.0f, 0.0f);
        this.RightLeg2 = new ModelRenderer((ModelBase)this, 12, 27);
        this.RightLeg2.func_78793_a(-1.0f, 21.0f, 0.0f);
        this.RightLeg2.func_78790_a(-1.5f, -2.0f, -1.4666667f, 2, 3, 2, 0.0f);
        this.setRotateAngle(this.RightLeg2, 0.15707964f, -0.0f, 0.0f);
        this.Neck2 = new ModelRenderer((ModelBase)this, 0, 20);
        this.Neck2.func_78793_a(0.0f, -0.4f, -3.53f);
        this.Neck2.func_78790_a(-2.0f, -3.13f, -2.93f, 4, 4, 3, 0.0f);
        this.setRotateAngle(this.Neck2, -0.36651915f, 0.0f, 0.0f);
        this.Body4 = new ModelRenderer((ModelBase)this, 22, 0);
        this.Body4.func_78793_a(0.0f, 1.0f, 0.5f);
        this.Body4.func_78790_a(-2.0f, -4.13f, 4.5f, 4, 2, 3, 0.0f);
        this.setRotateAngle(this.Body4, 0.12217305f, -0.0f, 0.0f);
        this.RightLeg1 = new ModelRenderer((ModelBase)this, 20, 26);
        this.RightLeg1.func_78793_a(0.0f, 0.0f, 0.0f);
        this.RightLeg1.func_78790_a(-1.0f, -1.5f, -1.0f, 1, 5, 1, 0.0f);
        this.setRotateAngle(this.RightLeg1, -0.4886922f, -0.0f, 0.0f);
        this.Body3 = new ModelRenderer((ModelBase)this, 36, 0);
        this.Body3.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Body3.func_78790_a(-2.5f, -4.13f, 1.03f, 5, 4, 4, 0.0f);
        this.setRotateAngle(this.Body3, 0.54105204f, -0.0f, 0.0f);
        this.Neck = new ModelRenderer((ModelBase)this, 46, 11);
        this.Neck.func_78793_a(0.0f, -0.9f, -2.6f);
        this.Neck.func_78790_a(-2.5f, -4.13f, -4.0f, 5, 5, 4, 0.0f);
        this.setRotateAngle(this.Neck, -0.4537856f, 0.0f, 0.0f);
        this.Beak1 = new ModelRenderer((ModelBase)this, 0, 10);
        this.Beak1.func_78793_a(0.0f, 0.1f, -0.03f);
        this.Beak1.func_78790_a(-0.5f, -2.07f, -4.2f, 1, 1, 2, 0.0f);
        this.setRotateAngle(this.Beak1, 0.2443461f, -0.0f, 0.0f);
        this.LeftLeg2 = new ModelRenderer((ModelBase)this, 12, 27);
        this.LeftLeg2.func_78793_a(1.0f, 21.0f, 0.0f);
        this.LeftLeg2.func_78790_a(-0.5f, -2.0f, -1.4666667f, 2, 3, 2, 0.0f);
        this.setRotateAngle(this.LeftLeg2, 0.15707964f, -0.0f, 0.0f);
        this.Crest2 = new ModelRenderer((ModelBase)this, 7, 0);
        this.Crest2.func_78793_a(0.0f, -0.1f, 0.17f);
        this.Crest2.func_78790_a(0.0f, -0.73f, -2.87f, 0, 2, 1, 0.0f);
        this.LeftLeg1 = new ModelRenderer((ModelBase)this, 20, 26);
        this.LeftLeg1.func_78793_a(0.0f, 0.0f, 0.0f);
        this.LeftLeg1.func_78790_a(0.0f, -1.47f, -1.0f, 1, 5, 1, 0.0f);
        this.setRotateAngle(this.LeftLeg1, -0.4886922f, -0.0f, 0.0f);
        this.RightLeg3 = new ModelRenderer((ModelBase)this, 0, 29);
        this.RightLeg3.func_78793_a(0.0f, -0.1f, 0.0f);
        this.RightLeg3.func_78790_a(-2.0f, 3.0f, -4.0f, 3, 0, 3, 0.0f);
        this.setRotateAngle(this.RightLeg3, 0.3403392f, -0.0f, 0.0f);
        this.Body5 = new ModelRenderer((ModelBase)this, 24, 5);
        this.Body5.func_78793_a(0.0f, 1.2f, 0.0f);
        this.Body5.func_78790_a(-1.5f, -0.13f, 4.5f, 3, 1, 3, 0.0f);
        this.setRotateAngle(this.Body5, 0.54105204f, -0.0f, 0.0f);
        this.LeftLeg1.func_78792_a(this.LeftLeg3);
        this.Body1.func_78792_a(this.RightWing);
        this.Body1.func_78792_a(this.LeftWing);
        this.Neck2.func_78792_a(this.Head);
        this.Head.func_78792_a(this.Beak2);
        this.Head.func_78792_a(this.Crest);
        this.Neck.func_78792_a(this.Neck2);
        this.Body3.func_78792_a(this.Body4);
        this.RightLeg2.func_78792_a(this.RightLeg1);
        this.Body1.func_78792_a(this.Body3);
        this.Body1.func_78792_a(this.Neck);
        this.Head.func_78792_a(this.Beak1);
        this.Head.func_78792_a(this.Crest2);
        this.LeftLeg2.func_78792_a(this.LeftLeg1);
        this.RightLeg1.func_78792_a(this.RightLeg3);
        this.Body3.func_78792_a(this.Body5);
    }

    public void func_78087_a(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
        super.func_78087_a(p_78087_1_, p_78087_2_, p_78087_3_, p_78087_4_, p_78087_5_, p_78087_6_, p_78087_7_);
        this.Neck.field_78795_f = p_78087_5_ / 57.295776f - 6.8f;
        this.Neck.field_78796_g = p_78087_4_ / 63.661976f;
        this.RightLeg2.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f)) * 1.4f * p_78087_2_;
        this.LeftLeg2.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78087_2_;
        this.RightWing.field_78808_h = p_78087_3_;
        this.LeftWing.field_78808_h = -p_78087_3_;
        this.Body1.field_78795_f = 0.05609987f;
    }

    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        GL11.glPushMatrix();
        if (((EntityLivingBase)entity).func_70631_g_()) {
            GL11.glTranslatef((float)0.0f, (float)0.75f, (float)0.0f);
            GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        }
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.Body1.func_78785_a(f5);
        GL11.glEnable((int)2884);
        this.RightLeg2.func_78785_a(f5);
        this.LeftLeg2.func_78785_a(f5);
        GL11.glDisable((int)2884);
        GL11.glPopMatrix();
    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}

