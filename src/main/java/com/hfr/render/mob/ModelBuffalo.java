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

public class ModelBuffalo
extends ModelBase {
    public ModelRenderer leg1;
    public ModelRenderer leg2;
    public ModelRenderer leg3;
    public ModelRenderer leg4;
    public ModelRenderer Body1;
    public ModelRenderer Body2;
    public ModelRenderer Body3;
    public ModelRenderer Body4;
    public ModelRenderer Tail1;
    public ModelRenderer Tail2;
    public ModelRenderer Tail3;
    public ModelRenderer Neck;
    public ModelRenderer Neck2;
    public ModelRenderer Head1;
    public ModelRenderer Head2;
    public ModelRenderer Head3;
    public ModelRenderer Head4;
    public ModelRenderer Mouth;
    public ModelRenderer Horns;
    public ModelRenderer RightHorn1;
    public ModelRenderer RightHorn2;
    public ModelRenderer RightHorn3;
    public ModelRenderer LeftHorn1;
    public ModelRenderer LeftHorn2;
    public ModelRenderer LeftHorn3;
    public ModelRenderer LeftEar;
    public ModelRenderer RightEar;

    public ModelBuffalo() {
        this.field_78090_t = 128;
        this.field_78089_u = 128;
        this.init();
    }

    public void init() {
        this.Body2 = new ModelRenderer((ModelBase)this, 86, 41);
        this.Body2.func_78793_a(-5.5f, 1.0f, -2.5f);
        this.Body2.func_78790_a(0.0f, 0.0f, 0.0f, 11, 13, 11, 0.0f);
        this.leg3 = new ModelRenderer((ModelBase)this, 0, 51);
        this.leg3.func_78793_a(-5.5f, 13.0f, -7.0f);
        this.leg3.func_78790_a(0.0f, 0.0f, 0.0f, 3, 11, 4, 0.0f);
        this.Neck = new ModelRenderer((ModelBase)this, 44, 27);
        this.Neck.func_78793_a(-3.0f, -1.0f, -11.5f);
        this.Neck.func_78790_a(0.0f, 0.0f, 0.0f, 6, 8, 8, 0.0f);
        this.setRotateAngle(this.Neck, -0.55850536f, -0.0f, 0.0f);
        this.RightHorn2 = new ModelRenderer((ModelBase)this, 26, 7);
        this.RightHorn2.func_78793_a(-6.1f, 2.4f, -13.366667f);
        this.RightHorn2.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 2, 0.0f);
        this.setRotateAngle(this.RightHorn2, 1.1582099f, -0.41177368f, 0.23056632f);
        this.Horns = new ModelRenderer((ModelBase)this, 68, 0);
        this.Horns.func_78793_a(-4.0f, -2.5f, -13.0f);
        this.Horns.func_78790_a(0.0f, 0.0f, -3.0f, 8, 2, 2, 0.0f);
        this.setRotateAngle(this.Horns, 0.38397244f, -0.0f, 0.0f);
        this.leg1 = new ModelRenderer((ModelBase)this, 0, 51);
        this.leg1.func_78793_a(-5.5f, 13.0f, 10.0f);
        this.leg1.func_78790_a(0.0f, 0.0f, 0.0f, 3, 11, 4, 0.0f);
        this.LeftHorn3 = new ModelRenderer((ModelBase)this, 26, 12);
        this.LeftHorn3.func_78793_a(7.4f, 0.6f, -8.6f);
        this.LeftHorn3.func_78790_a(0.0f, 0.0f, 0.0f, 1, 2, 1, 0.0f);
        this.setRotateAngle(this.LeftHorn3, -1.4500154f, -0.1584248f, 1.4743294f);
        this.leg4 = new ModelRenderer((ModelBase)this, 0, 51);
        this.leg4.func_78793_a(2.5f, 13.0f, -7.0f);
        this.leg4.func_78790_a(0.0f, 0.0f, 0.0f, 3, 11, 4, 0.0f);
        this.Neck2 = new ModelRenderer((ModelBase)this, 18, 66);
        this.Neck2.func_78793_a(-0.5f, 2.0f, -10.0f);
        this.Neck2.func_78790_a(0.0f, 0.0f, 0.0f, 1, 6, 10, 0.0f);
        this.setRotateAngle(this.Neck2, -1.0297443f, -0.0f, 0.0f);
        this.Head1 = new ModelRenderer((ModelBase)this, 36, 0);
        this.Head1.func_78793_a(-3.5f, 0.2f, -18.2f);
        this.Head1.func_78790_a(0.0f, 0.0f, 0.0f, 7, 7, 7, 0.0f);
        this.setRotateAngle(this.Head1, 0.2268928f, -0.0f, 0.0f);
        this.Tail3 = new ModelRenderer((ModelBase)this, 0, 38);
        this.Tail3.func_78793_a(-1.5f, 13.0f, 15.8f);
        this.Tail3.func_78790_a(0.0f, 0.0f, 0.0f, 3, 4, 3, 0.0f);
        this.RightHorn3 = new ModelRenderer((ModelBase)this, 26, 12);
        this.RightHorn3.func_78793_a(-7.266667f, 2.8666666f, -10.7f);
        this.RightHorn3.func_78790_a(0.0f, 0.0f, 0.0f, 1, 2, 1, 0.0f);
        this.setRotateAngle(this.RightHorn3, 1.5282503f, -0.16933681f, 0.2125249f);
        this.Head4 = new ModelRenderer((ModelBase)this, 67, 5);
        this.Head4.func_78793_a(-2.5f, -0.8f, -16.5f);
        this.Head4.func_78790_a(0.0f, 0.0f, -9.992007E-15f, 5, 1, 4, 0.0f);
        this.setRotateAngle(this.Head4, 0.29670596f, -0.0f, 0.0f);
        this.Head3 = new ModelRenderer((ModelBase)this, 19, 22);
        this.Head3.func_78793_a(-2.0f, 3.8f, -21.5f);
        this.Head3.func_78790_a(0.0f, 0.0f, 0.0f, 4, 1, 5, 0.0f);
        this.setRotateAngle(this.Head3, 0.4886922f, -0.0f, 0.0f);
        this.RightHorn1 = new ModelRenderer((ModelBase)this, 26, 0);
        this.RightHorn1.func_78793_a(-4.133333f, -2.0666666f, -14.466666f);
        this.RightHorn1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 5, 2, 0.0f);
        this.setRotateAngle(this.RightHorn1, 0.66300416f, 0.69643027f, 1.2159331f);
        this.Mouth = new ModelRenderer((ModelBase)this, 41, 19);
        this.Mouth.func_78793_a(-2.0f, 7.0f, -20.5f);
        this.Mouth.func_78790_a(0.0f, 0.0f, 0.0f, 4, 1, 6, 0.0f);
        this.setRotateAngle(this.Mouth, 0.29670596f, -0.0f, 0.0f);
        this.leg2 = new ModelRenderer((ModelBase)this, 0, 51);
        this.leg2.func_78793_a(2.5f, 13.0f, 10.0f);
        this.leg2.func_78790_a(0.0f, 0.0f, 0.0f, 3, 11, 4, 0.0f);
        this.Body3 = new ModelRenderer((ModelBase)this, 50, 66);
        this.Body3.func_78793_a(-6.0f, 0.6f, 8.0f);
        this.Body3.func_78790_a(0.0f, 0.0f, 0.0f, 12, 14, 7, 0.0f);
        this.Tail2 = new ModelRenderer((ModelBase)this, 0, 68);
        this.Tail2.func_78793_a(-1.0f, 8.0f, 15.3f);
        this.Tail2.func_78790_a(0.0f, 0.0f, 0.0f, 2, 7, 2, 0.0f);
        this.setRotateAngle(this.Tail2, 0.15358898f, -0.0f, 0.0f);
        this.LeftHorn1 = new ModelRenderer((ModelBase)this, 26, 0);
        this.LeftHorn1.func_78793_a(6.9666667f, 0.76666665f, -11.933333f);
        this.LeftHorn1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 5, 2, 0.0f);
        this.setRotateAngle(this.LeftHorn1, -0.6953573f, 0.62131834f, 1.872849f);
        this.LeftEar = new ModelRenderer((ModelBase)this, 0, 21);
        this.LeftEar.func_78793_a(-3.3f, 0.0f, -14.5f);
        this.LeftEar.func_78790_a(0.0f, 0.0f, 0.0f, 2, 7, 1, 0.0f);
        this.setRotateAngle(this.LeftEar, 0.043271773f, -0.0f, 0.54105204f);
        this.LeftHorn2 = new ModelRenderer((ModelBase)this, 26, 7);
        this.LeftHorn2.func_78793_a(7.5f, 2.3f, -10.366667f);
        this.LeftHorn2.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 2, 0.0f);
        this.setRotateAngle(this.LeftHorn2, -1.4618412f, -0.5425759f, 2.938256f);
        this.RightEar = new ModelRenderer((ModelBase)this, 0, 21);
        this.RightEar.func_78793_a(1.6f, 1.0f, -14.5f);
        this.RightEar.func_78790_a(0.0f, 0.0f, 0.0f, 2, 7, 1, 0.0f);
        this.setRotateAngle(this.RightEar, 0.07817836f, -0.0f, -0.54105204f);
        this.Tail1 = new ModelRenderer((ModelBase)this, 0, 68);
        this.Tail1.func_78793_a(-1.0f, 2.0f, 12.8f);
        this.Tail1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 7, 2, 0.0f);
        this.setRotateAngle(this.Tail1, 0.38397244f, -0.0f, 0.0f);
        this.Body1 = new ModelRenderer((ModelBase)this, 14, 44);
        this.Body1.func_78793_a(-6.0f, 0.7f, -9.0f);
        this.Body1.func_78790_a(0.0f, 0.0f, 0.0f, 12, 14, 7, 0.0f);
        this.Body4 = new ModelRenderer((ModelBase)this, 1, 83);
        this.Body4.func_78793_a(-4.0f, -3.0f, -7.0f);
        this.Body4.func_78790_a(0.0f, 0.0f, 0.0f, 8, 6, 7, 0.0f);
        this.setRotateAngle(this.Body4, -0.2617994f, -0.0f, 0.0f);
        this.Head2 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Head2.func_78793_a(-2.5f, 3.5f, -22.0f);
        this.Head2.func_78790_a(0.0f, 0.0f, 0.0f, 5, 4, 6, 0.0f);
        this.setRotateAngle(this.Head2, 0.2268928f, -0.0f, 0.0f);
    }

    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        GL11.glPushMatrix();
        if (((EntityLivingBase)entity).func_70631_g_()) {
            GL11.glTranslatef((float)0.0f, (float)0.75f, (float)0.0f);
            GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        }
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.Neck.func_78785_a(f5);
        this.Neck2.func_78785_a(f5);
        this.Head1.func_78785_a(f5);
        this.Head2.func_78785_a(f5);
        this.Head3.func_78785_a(f5);
        this.Head4.func_78785_a(f5);
        this.Mouth.func_78785_a(f5);
        this.LeftEar.func_78785_a(f5);
        this.RightEar.func_78785_a(f5);
        this.Horns.func_78785_a(f5);
        this.LeftHorn1.func_78785_a(f5);
        this.LeftHorn2.func_78785_a(f5);
        this.LeftHorn3.func_78785_a(f5);
        this.RightHorn1.func_78785_a(f5);
        this.RightHorn2.func_78785_a(f5);
        this.RightHorn3.func_78785_a(f5);
        this.Body1.func_78785_a(f5);
        this.Body3.func_78785_a(f5);
        this.Body2.func_78785_a(f5);
        this.Body4.func_78785_a(f5);
        this.leg1.func_78785_a(f5);
        this.leg2.func_78785_a(f5);
        this.leg3.func_78785_a(f5);
        this.leg4.func_78785_a(f5);
        this.Tail1.func_78785_a(f5);
        this.Tail2.func_78785_a(f5);
        this.Tail3.func_78785_a(f5);
        GL11.glPopMatrix();
    }

    public void func_78087_a(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
        this.leg1.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f)) * 1.4f * p_78087_2_;
        this.leg2.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78087_2_;
        this.leg3.field_78795_f = this.leg1.field_78795_f;
        this.leg4.field_78795_f = this.leg2.field_78795_f;
    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}

