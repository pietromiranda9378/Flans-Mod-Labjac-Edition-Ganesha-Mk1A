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

public class ModelCow
extends ModelBase {
    public ModelRenderer Body2;
    public ModelRenderer Neck;
    public ModelRenderer Body1;
    public ModelRenderer Body3;
    public ModelRenderer FrontLeftLeg;
    public ModelRenderer FrontRightLeg;
    public ModelRenderer Tail1;
    public ModelRenderer BackRightLeg;
    public ModelRenderer BackLeftLeg;
    public ModelRenderer Tail2;
    public ModelRenderer Tail3;
    public ModelRenderer Head1;
    public ModelRenderer Head2;
    public ModelRenderer Head3;
    public ModelRenderer Head4;
    public ModelRenderer Mouth;
    public ModelRenderer RightEar;
    public ModelRenderer LeftEar;
    public ModelRenderer Horns;
    public ModelRenderer RightHorn;
    public ModelRenderer LeftHorn;

    public ModelCow() {
        this.field_78089_u = 128;
        this.field_78090_t = 128;
        this.Neck = new ModelRenderer((ModelBase)this, 30, 26);
        this.Neck.func_78793_a(0.0f, 9.0f, -5.0f);
        this.Neck.func_78790_a(-3.0f, -7.0f, -10.0f, 6, 7, 10, 0.0f);
        this.setRotateAngle(this.Neck, -0.36651915f, -0.0f, 0.0f);
        this.Head1 = new ModelRenderer((ModelBase)this, 36, 0);
        this.Head1.func_78793_a(-0.5f, -7.5f, -9.5f);
        this.Head1.func_78790_a(-3.0f, 0.0f, -7.0f, 7, 7, 7, 0.0f);
        this.setRotateAngle(this.Head1, 0.5934119f, 0.0f, 0.0f);
        this.FrontLeftLeg = new ModelRenderer((ModelBase)this, 0, 51);
        this.FrontLeftLeg.func_78793_a(9.0f, 12.4f, 4.0f);
        this.FrontLeftLeg.func_78790_a(-1.5f, 0.0f, -2.0f, 3, 11, 4, 0.0f);
        this.LeftHorn = new ModelRenderer((ModelBase)this, 26, 0);
        this.LeftHorn.func_78793_a(7.7f, -2.7f, -4.5f);
        this.LeftHorn.func_78790_a(-3.0f, 0.0f, 0.0f, 1, 4, 1, 0.0f);
        this.setRotateAngle(this.LeftHorn, 0.2617994f, -0.0f, 0.5061455f);
        this.Tail3 = new ModelRenderer((ModelBase)this, 0, 38);
        this.Tail3.func_78793_a(-0.5f, 5.7f, -0.5f);
        this.Tail3.func_78790_a(0.0f, 0.0f, 0.0f, 3, 4, 3, 0.0f);
        this.setRotateAngle(this.Tail3, -0.15358898f, 0.0f, 0.0f);
        this.BackLeftLeg = new ModelRenderer((ModelBase)this, 0, 51);
        this.BackLeftLeg.func_78793_a(9.0f, 12.4f, 4.0f);
        this.BackLeftLeg.func_78790_a(-1.5f, 0.0f, -2.0f, 3, 11, 4, 0.0f);
        this.FrontRightLeg = new ModelRenderer((ModelBase)this, 0, 51);
        this.FrontRightLeg.func_78793_a(2.0f, 12.4f, 4.0f);
        this.FrontRightLeg.func_78790_a(-1.5f, 0.0f, -2.0f, 3, 11, 4, 0.0f);
        this.Body3 = new ModelRenderer((ModelBase)this, 50, 44);
        this.Body3.func_78793_a(-0.5f, -0.3f, 10.5f);
        this.Body3.func_78790_a(0.0f, 0.0f, 0.0f, 11, 13, 7, 0.0f);
        this.Body1 = new ModelRenderer((ModelBase)this, 14, 44);
        this.Body1.func_78793_a(-0.5f, -0.3f, -6.5f);
        this.Body1.func_78790_a(0.0f, 0.0f, 0.0f, 11, 13, 7, 0.0f);
        this.Head4 = new ModelRenderer((ModelBase)this, 67, 5);
        this.Head4.func_78793_a(1.0f, -0.6f, -5.0f);
        this.Head4.func_78790_a(-3.0f, 0.0f, -0.0f, 5, 1, 4, 0.0f);
        this.setRotateAngle(this.Head4, 0.06981317f, -0.0f, 0.0f);
        this.Mouth = new ModelRenderer((ModelBase)this, 41, 19);
        this.Mouth.func_78793_a(1.5f, 6.1f, -10.8f);
        this.Mouth.func_78790_a(-3.0f, 0.0f, 0.0f, 4, 1, 6, 0.0f);
        this.setRotateAngle(this.Mouth, 0.06981317f, -0.0f, 0.0f);
        this.LeftEar = new ModelRenderer((ModelBase)this, 0, 22);
        this.LeftEar.func_78793_a(6.0f, -0.4f, -2.8f);
        this.LeftEar.func_78790_a(-3.0f, 0.0f, 0.0f, 3, 2, 1, 0.0f);
        this.setRotateAngle(this.LeftEar, 0.0f, 0.0f, -0.20943952f);
        this.Body2 = new ModelRenderer((ModelBase)this, 86, 41);
        this.Body2.func_78793_a(-5.0f, 1.0f, -2.5f);
        this.Body2.func_78790_a(0.0f, 0.0f, 0.0f, 10, 12, 11, 0.0f);
        this.Tail1 = new ModelRenderer((ModelBase)this, 0, 68);
        this.Tail1.func_78793_a(4.5f, 0.9f, 4.8f);
        this.Tail1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 7, 2, 0.0f);
        this.setRotateAngle(this.Tail1, 0.38397244f, -0.0f, 0.0f);
        this.BackRightLeg = new ModelRenderer((ModelBase)this, 0, 51);
        this.BackRightLeg.func_78793_a(2.0f, 12.4f, 4.0f);
        this.BackRightLeg.func_78790_a(-1.5f, 0.0f, -2.0f, 3, 11, 4, 0.0f);
        this.Head3 = new ModelRenderer((ModelBase)this, 19, 22);
        this.Head3.func_78793_a(1.5f, 2.6f, -10.3f);
        this.Head3.func_78790_a(-3.0f, 0.0f, 0.0f, 4, 1, 5, 0.0f);
        this.setRotateAngle(this.Head3, 0.2617994f, 0.0f, 0.0f);
        this.Tail2 = new ModelRenderer((ModelBase)this, 0, 68);
        this.Tail2.func_78793_a(0.0f, 6.5f, 0.1f);
        this.Tail2.func_78790_a(0.0f, 0.0f, 0.0f, 2, 7, 2, 0.0f);
        this.setRotateAngle(this.Tail2, -0.23038346f, -0.0f, 0.0f);
        this.Head2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Head2.func_78793_a(0.0f, 1.0f, -5.9f);
        this.Head2.func_78790_a(-2.0f, 1.33f, -5.5f, 5, 4, 6, 0.0f);
        this.RightEar = new ModelRenderer((ModelBase)this, 0, 31);
        this.RightEar.func_78793_a(-2.0f, 0.4f, -2.8f);
        this.RightEar.func_78790_a(-3.0f, 0.0f, 0.0f, 3, 2, 1, 0.0f);
        this.setRotateAngle(this.RightEar, 0.0f, -0.0f, 0.20943952f);
        this.RightHorn = new ModelRenderer((ModelBase)this, 26, 0);
        this.RightHorn.func_78793_a(-2.2f, -5.2f, -4.6f);
        this.RightHorn.func_78790_a(-3.0f, 0.0f, 0.0f, 1, 4, 1, 0.0f);
        this.setRotateAngle(this.RightHorn, 0.2617994f, 0.0f, -0.5061455f);
        this.Horns = new ModelRenderer((ModelBase)this, 68, 0);
        this.Horns.func_78793_a(0.0f, -1.2f, -3.7f);
        this.Horns.func_78790_a(-3.0f, 0.0f, 0.0f, 7, 1, 1, 0.0f);
        this.setRotateAngle(this.Horns, 0.2443461f, 0.0f, 0.0f);
        this.Neck.func_78792_a(this.Head1);
        this.Body1.func_78792_a(this.FrontLeftLeg);
        this.Head1.func_78792_a(this.LeftHorn);
        this.Tail2.func_78792_a(this.Tail3);
        this.Body3.func_78792_a(this.BackLeftLeg);
        this.Body1.func_78792_a(this.FrontRightLeg);
        this.Body2.func_78792_a(this.Body3);
        this.Body2.func_78792_a(this.Body1);
        this.Head1.func_78792_a(this.Head4);
        this.Head1.func_78792_a(this.Mouth);
        this.Head1.func_78792_a(this.LeftEar);
        this.Body3.func_78792_a(this.Tail1);
        this.Body3.func_78792_a(this.BackRightLeg);
        this.Head1.func_78792_a(this.Head3);
        this.Tail1.func_78792_a(this.Tail2);
        this.Head1.func_78792_a(this.Head2);
        this.Head1.func_78792_a(this.RightEar);
        this.Head1.func_78792_a(this.RightHorn);
        this.Head1.func_78792_a(this.Horns);
    }

    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        GL11.glPushMatrix();
        if (((EntityLivingBase)entity).func_70631_g_()) {
            GL11.glTranslatef((float)0.0f, (float)0.75f, (float)0.0f);
            GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        }
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.Neck.func_78785_a(f5);
        this.Body2.func_78785_a(f5);
        GL11.glPopMatrix();
    }

    public void func_78087_a(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
        this.Head1.field_78795_f = p_78087_5_ / 57.295776f + 0.5f;
        this.Neck.field_78796_g = p_78087_4_ / 57.295776f;
        this.FrontRightLeg.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f)) * 1.4f * p_78087_2_;
        this.FrontLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78087_2_;
        this.BackLeftLeg.field_78795_f = this.FrontRightLeg.field_78795_f;
        this.BackRightLeg.field_78795_f = this.FrontLeftLeg.field_78795_f;
        this.Body1.field_78795_f = 0.05609987f;
    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}

