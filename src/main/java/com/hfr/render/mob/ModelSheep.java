/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.MathHelper
 */
package com.hfr.render.mob;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class ModelSheep
extends ModelBase {
    private float field_78152_i;
    public ModelRenderer tail;
    public ModelRenderer Neck;
    public ModelRenderer body;
    public ModelRenderer BackRightLeg;
    public ModelRenderer BackLeftLeg;
    public ModelRenderer FrontRightLeg;
    public ModelRenderer FrontLeftLeg;
    public ModelRenderer Udders;
    public ModelRenderer head;
    public ModelRenderer head2;
    public ModelRenderer head3;
    public ModelRenderer head4;
    public ModelRenderer head5;
    public ModelRenderer ear1;
    public ModelRenderer ear2;

    public ModelSheep() {
        this.field_78089_u = 128;
        this.field_78090_t = 128;
        this.body = new ModelRenderer((ModelBase)this, 30, 28);
        this.body.func_78793_a(1.0f, 8.5f, 3.0f);
        this.body.func_78790_a(-5.0f, -10.0f, -7.0f, 8, 15, 8, 0.0f);
        this.setRotateAngle(this.body, 1.5707964f, -0.0f, 0.0f);
        this.tail = new ModelRenderer((ModelBase)this, 20, 40);
        this.tail.func_78793_a(-0.5f, 8.5f, 7.0f);
        this.tail.func_78790_a(0.0f, 0.0f, 0.0f, 1, 5, 1, 0.0f);
        this.setRotateAngle(this.tail, 0.5235988f, -0.0f, 0.0f);
        this.head4 = new ModelRenderer((ModelBase)this, 0, 23);
        this.head4.func_78793_a(-3.0f, 1.0f, -10.7f);
        this.head4.func_78790_a(0.0f, 0.0f, 0.0f, 3, 1, 4, 0.0f);
        this.setRotateAngle(this.head4, 0.0429351f, -0.0f, 0.0f);
        this.Neck = new ModelRenderer((ModelBase)this, 30, 14);
        this.Neck.func_78793_a(0.0f, 12.0f, -5.0f);
        this.Neck.func_78790_a(-2.0f, -3.0f, -8.5f, 4, 5, 8, 0.0f);
        this.setRotateAngle(this.Neck, -0.9599311f, 0.0f, 0.0f);
        this.FrontRightLeg = new ModelRenderer((ModelBase)this, 0, 40);
        this.FrontRightLeg.func_78793_a(-2.5f, 14.0f, -4.5f);
        this.FrontRightLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 10, 3, 0.0f);
        this.FrontLeftLeg = new ModelRenderer((ModelBase)this, 0, 40);
        this.FrontLeftLeg.func_78793_a(2.4f, 14.0f, -4.5f);
        this.FrontLeftLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 10, 3, 0.0f);
        this.BackLeftLeg = new ModelRenderer((ModelBase)this, 0, 40);
        this.BackLeftLeg.func_78793_a(2.4f, 14.0f, 6.0f);
        this.BackLeftLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 10, 3, 0.0f);
        this.head3 = new ModelRenderer((ModelBase)this, 81, 31);
        this.head3.func_78793_a(-3.0f, -1.5f, -10.8f);
        this.head3.func_78790_a(0.0f, 0.0f, 0.0f, 3, 3, 4, 0.0f);
        this.setRotateAngle(this.head3, 0.6609562f, -0.0f, 0.0f);
        this.Udders = new ModelRenderer((ModelBase)this, 12, 0);
        this.Udders.func_78793_a(-1.5f, 14.5f, 3.0f);
        this.Udders.func_78790_a(0.0f, 0.0f, 0.0f, 3, 2, 3, 0.0f);
        this.ear2 = new ModelRenderer((ModelBase)this, 40, 0);
        this.ear2.func_78793_a(0.8f, -3.8f, -5.0f);
        this.ear2.func_78790_a(0.0f, 0.0f, 0.0f, 3, 2, 1, 0.0f);
        this.setRotateAngle(this.ear2, 0.0f, -0.0f, 0.34906584f);
        this.BackRightLeg = new ModelRenderer((ModelBase)this, 0, 40);
        this.BackRightLeg.func_78793_a(-2.4f, 14.0f, 6.0f);
        this.BackRightLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 10, 3, 0.0f);
        this.head2 = new ModelRenderer((ModelBase)this, 0, 15);
        this.head2.func_78793_a(-3.5f, -1.6f, -11.2f);
        this.head2.func_78790_a(0.0f, 0.0f, 0.0f, 4, 3, 4, 0.0f);
        this.setRotateAngle(this.head2, 0.031066861f, -0.0f, 0.0f);
        this.head5 = new ModelRenderer((ModelBase)this, 100, 0);
        this.head5.func_78793_a(-3.5f, -4.7f, -7.0f);
        this.head5.func_78790_a(0.0f, 0.0f, 0.0f, 4, 1, 4, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, 70, 0);
        this.head.func_78793_a(1.5f, -3.3f, -3.6f);
        this.head.func_78790_a(-4.0f, -4.0f, -8.0f, 5, 6, 6, 0.0f);
        this.setRotateAngle(this.head, 1.0471976f, 0.0f, 0.0f);
        this.ear1 = new ModelRenderer((ModelBase)this, 40, 0);
        this.ear1.func_78793_a(-6.7f, -2.8f, -5.0f);
        this.ear1.func_78790_a(0.0f, 0.0f, 0.0f, 3, 2, 1, 0.0f);
        this.setRotateAngle(this.ear1, 0.0f, -0.0f, -0.34906584f);
        this.head.func_78792_a(this.head4);
        this.head.func_78792_a(this.head3);
        this.head.func_78792_a(this.ear2);
        this.head.func_78792_a(this.head2);
        this.head.func_78792_a(this.head5);
        this.Neck.func_78792_a(this.head);
        this.head.func_78792_a(this.ear1);
    }

    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.body.func_78785_a(f5);
        this.tail.func_78785_a(f5);
        this.Neck.func_78785_a(f5);
        this.FrontRightLeg.func_78785_a(f5);
        this.FrontLeftLeg.func_78785_a(f5);
        this.BackLeftLeg.func_78785_a(f5);
        this.Udders.func_78785_a(f5);
        this.BackRightLeg.func_78785_a(f5);
    }

    public void func_78087_a(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
        this.Neck.field_78795_f = this.field_78152_i - 7.2f;
        this.Neck.field_78796_g = p_78087_4_ / 57.295776f;
        this.FrontRightLeg.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f)) * 1.4f * p_78087_2_;
        this.FrontLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78087_2_;
        this.BackLeftLeg.field_78795_f = this.FrontRightLeg.field_78795_f;
        this.BackRightLeg.field_78795_f = this.FrontLeftLeg.field_78795_f;
        this.body.field_78795_f = 1.5707964f;
    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }

    public static class ModelSheepWooly
    extends ModelBase {
        public ModelRenderer WoolBody;
        public ModelRenderer WoollegBackRight;
        public ModelRenderer WoollegBackLeft;
        public ModelRenderer WoollegFrontRight;
        public ModelRenderer WoollegFrontLeft = new ModelRenderer((ModelBase)this, 0, 75);

        public ModelSheepWooly() {
            this.WoollegFrontLeft.func_78793_a(2.5f, 14.0f, -4.5f);
            this.WoollegFrontLeft.func_78790_a(-2.0f, 1.0f, -2.0f, 4, 4, 4, 0.0f);
            this.WoolBody = new ModelRenderer((ModelBase)this, 75, 75);
            this.WoolBody.func_78793_a(-4.5f, 16.0f, -7.5f);
            this.WoolBody.func_78790_a(0.0f, 0.0f, 0.0f, 9, 16, 9, 0.0f);
            this.setRotateAngle(this.WoolBody, 1.5707964f, 0.0f, 0.0f);
            this.WoollegBackRight = new ModelRenderer((ModelBase)this, 0, 75);
            this.WoollegBackRight.func_78793_a(-2.5f, 14.0f, 6.0f);
            this.WoollegBackRight.func_78790_a(-2.0f, 1.0f, -2.0f, 4, 4, 4, 0.0f);
            this.WoollegBackLeft = new ModelRenderer((ModelBase)this, 0, 75);
            this.WoollegBackLeft.func_78793_a(2.5f, 14.0f, 6.0f);
            this.WoollegBackLeft.func_78790_a(-2.0f, 1.0f, -2.0f, 4, 4, 4, 0.0f);
            this.WoollegFrontRight = new ModelRenderer((ModelBase)this, 0, 75);
            this.WoollegFrontRight.func_78793_a(-2.5f, 14.0f, -4.5f);
            this.WoollegFrontRight.func_78790_a(-2.0f, 1.0f, -2.0f, 4, 4, 4, 0.0f);
        }

        public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
            this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
            this.WoollegFrontLeft.func_78785_a(f5);
            this.WoolBody.func_78785_a(f5);
            this.WoollegBackRight.func_78785_a(f5);
            this.WoollegBackLeft.func_78785_a(f5);
            this.WoollegFrontRight.func_78785_a(f5);
        }

        public void func_78086_a(EntityLivingBase p_78086_1_, float p_78086_2_, float p_78086_3_, float p_78086_4_) {
            this.WoollegFrontRight.field_78795_f = MathHelper.func_76134_b((float)(p_78086_2_ * 0.6662f)) * 1.4f * p_78086_3_;
            this.WoollegFrontLeft.field_78795_f = MathHelper.func_76134_b((float)(p_78086_2_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78086_3_;
            this.WoollegBackLeft.field_78795_f = this.WoollegFrontRight.field_78795_f;
            this.WoollegBackRight.field_78795_f = this.WoollegFrontLeft.field_78795_f;
            this.WoolBody.field_78795_f = 1.5707964f;
        }

        public void func_78087_a(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
            this.WoollegFrontRight.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f)) * 1.4f * p_78087_2_;
            this.WoollegFrontLeft.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78087_2_;
            this.WoollegBackLeft.field_78795_f = this.WoollegFrontRight.field_78795_f;
            this.WoollegBackRight.field_78795_f = this.WoollegFrontLeft.field_78795_f;
            this.WoolBody.field_78795_f = 1.5707964f;
        }

        public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
            modelRenderer.field_78795_f = x;
            modelRenderer.field_78796_g = y;
            modelRenderer.field_78808_h = z;
        }
    }
}

