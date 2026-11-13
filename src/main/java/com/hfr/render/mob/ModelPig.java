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

public class ModelPig
extends ModelBase {
    public ModelRenderer neck;
    public ModelRenderer body;
    public ModelRenderer BackRightLeg;
    public ModelRenderer BackLeftLeg;
    public ModelRenderer FrontRightLeg;
    public ModelRenderer FrontLeftLeg;
    public ModelRenderer tail;
    public ModelRenderer Udders1;
    public ModelRenderer Udders2;
    public ModelRenderer Udders3;
    public ModelRenderer Udders4;
    public ModelRenderer Udders5;
    public ModelRenderer Udders6;
    public ModelRenderer Udders7;
    public ModelRenderer Udders8;
    public ModelRenderer head;
    public ModelRenderer head2;
    public ModelRenderer head3;
    public ModelRenderer head4;
    public ModelRenderer rightear;
    public ModelRenderer leftear;
    public ModelRenderer rightear2;
    public ModelRenderer leftear2;
    public ModelRenderer tail2;
    public ModelRenderer tail3;

    public ModelPig() {
        this.field_78089_u = 128;
        this.field_78090_t = 128;
        this.BackRightLeg = new ModelRenderer((ModelBase)this, 100, 29);
        this.BackRightLeg.func_78793_a(-2.5f, 16.0f, 8.5f);
        this.BackRightLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 8, 3, 0.0f);
        this.Udders7 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders7.func_78793_a(-2.5f, 15.5f, 2.0f);
        this.Udders7.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.rightear = new ModelRenderer((ModelBase)this, 25, 0);
        this.rightear.field_78809_i = true;
        this.rightear.func_78793_a(-4.0f, -5.53f, -7.4f);
        this.rightear.func_78790_a(0.0f, 0.0f, 0.0f, 4, 3, 1, 0.0f);
        this.setRotateAngle(this.rightear, 0.15707964f, -0.57648224f, 0.68416905f);
        this.FrontLeftLeg = new ModelRenderer((ModelBase)this, 116, 29);
        this.FrontLeftLeg.func_78793_a(2.5f, 16.0f, -4.5f);
        this.FrontLeftLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 8, 3, 0.0f);
        this.Udders3 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders3.func_78793_a(1.5f, 15.5f, 2.0f);
        this.Udders3.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.Udders6 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders6.func_78793_a(-2.5f, 15.5f, 0.0f);
        this.Udders6.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.Udders1 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders1.func_78793_a(1.5f, 15.5f, -2.0f);
        this.Udders1.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.head2 = new ModelRenderer((ModelBase)this, 37, 37);
        this.head2.func_78793_a(1.5f, -1.5f, -3.0f);
        this.head2.func_78790_a(-4.0f, -4.0f, -8.0f, 3, 3, 5, 0.0f);
        this.setRotateAngle(this.head2, 0.715585f, -0.0f, 0.0f);
        this.tail = new ModelRenderer((ModelBase)this, 44, 0);
        this.tail.func_78793_a(2.0f, 9.5f, 11.6f);
        this.tail.func_78790_a(-2.5f, 0.0f, -2.0f, 1, 1, 4, 0.0f);
        this.setRotateAngle(this.tail, -0.9599311f, -0.0f, 0.0f);
        this.rightear2 = new ModelRenderer((ModelBase)this, 25, 10);
        this.rightear2.func_78793_a(-0.9f, 0.6f, -1.1f);
        this.rightear2.func_78790_a(0.0f, 0.0f, 0.0f, 2, 2, 1, 0.0f);
        this.setRotateAngle(this.rightear2, 0.0f, -0.6981317f, 0.0f);
        this.BackLeftLeg = new ModelRenderer((ModelBase)this, 100, 29);
        this.BackLeftLeg.func_78793_a(2.5f, 16.0f, 8.5f);
        this.BackLeftLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 8, 3, 0.0f);
        this.Udders2 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders2.func_78793_a(1.5f, 15.5f, 0.0f);
        this.Udders2.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.body = new ModelRenderer((ModelBase)this, 28, 54);
        this.body.func_78793_a(0.5f, 17.4f, -7.5f);
        this.body.func_78790_a(-5.0f, -10.0f, 0.0f, 9, 10, 18, 0.0f);
        this.FrontRightLeg = new ModelRenderer((ModelBase)this, 116, 29);
        this.FrontRightLeg.func_78793_a(-2.5f, 16.0f, -4.5f);
        this.FrontRightLeg.func_78790_a(-1.5f, 0.0f, -1.5f, 3, 8, 3, 0.0f);
        this.neck = new ModelRenderer((ModelBase)this, 70, 17);
        this.neck.func_78793_a(0.0f, 11.6f, -1.2f);
        this.neck.func_78790_a(-3.5f, -4.0f, -8.0f, 7, 8, 8, 0.0f);
        this.setRotateAngle(this.neck, -0.08726646f, -0.0f, 0.0f);
        this.head4 = new ModelRenderer((ModelBase)this, 78, 37);
        this.head4.func_78793_a(1.5f, 6.5f, -3.3f);
        this.head4.func_78790_a(-4.0f, -4.0f, -8.0f, 3, 1, 5, 0.0f);
        this.setRotateAngle(this.head4, 0.06981317f, -0.0f, 0.0f);
        this.leftear2 = new ModelRenderer((ModelBase)this, 25, 10);
        this.leftear2.func_78793_a(3.4f, 0.6f, 0.3f);
        this.leftear2.func_78790_a(0.0f, 0.0f, 0.0f, 2, 2, 1, 0.0f);
        this.setRotateAngle(this.leftear2, 0.0f, 0.6981317f, 0.0f);
        this.Udders4 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders4.func_78793_a(1.5f, 15.5f, 4.0f);
        this.Udders4.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.Udders5 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders5.func_78793_a(-2.5f, 15.5f, -2.0f);
        this.Udders5.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.Udders8 = new ModelRenderer((ModelBase)this, 10, 20);
        this.Udders8.func_78793_a(-2.5f, 15.5f, 4.0f);
        this.Udders8.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, 0, 0);
        this.head.func_78793_a(1.0f, -0.4f, -4.6f);
        this.head.func_78790_a(-4.0f, -4.0f, -8.0f, 6, 8, 6, 0.0f);
        this.setRotateAngle(this.head, 0.08726646f, -0.0f, 0.0f);
        this.head3 = new ModelRenderer((ModelBase)this, 55, 37);
        this.head3.func_78793_a(1.0f, 3.5f, -4.0f);
        this.head3.func_78790_a(-4.0f, -4.0f, -8.0f, 4, 3, 6, 0.0f);
        this.setRotateAngle(this.head3, 0.08726646f, -0.0f, 0.0f);
        this.tail2 = new ModelRenderer((ModelBase)this, 56, 0);
        this.tail2.func_78793_a(-2.5f, 0.5f, 1.1f);
        this.tail2.func_78790_a(0.0f, 0.0f, 0.0f, 1, 1, 3, 0.0f);
        this.setRotateAngle(this.tail2, 1.4482743f, -0.0f, 0.0f);
        this.leftear = new ModelRenderer((ModelBase)this, 25, 0);
        this.leftear.field_78809_i = true;
        this.leftear.func_78793_a(-0.9f, -3.23f, -5.0f);
        this.leftear.func_78790_a(0.0f, 0.0f, 0.0f, 4, 3, 1, 0.0f);
        this.setRotateAngle(this.leftear, 0.15707964f, 0.57648224f, -0.68416905f);
        this.tail3 = new ModelRenderer((ModelBase)this, 56, 0);
        this.tail3.func_78793_a(-2.5f, -3.3f, -0.6f);
        this.tail3.func_78790_a(0.0f, 0.0f, 0.0f, 1, 1, 3, 0.0f);
        this.setRotateAngle(this.tail3, -0.28972465f, -0.0f, 0.0f);
        this.head.func_78792_a(this.rightear);
        this.head.func_78792_a(this.head2);
        this.rightear.func_78792_a(this.rightear2);
        this.head.func_78792_a(this.head4);
        this.leftear.func_78792_a(this.leftear2);
        this.neck.func_78792_a(this.head);
        this.head.func_78792_a(this.head3);
        this.tail.func_78792_a(this.tail2);
        this.head.func_78792_a(this.leftear);
        this.tail.func_78792_a(this.tail3);
    }

    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        GL11.glPushMatrix();
        if (((EntityLivingBase)entity).func_70631_g_()) {
            GL11.glTranslatef((float)0.0f, (float)0.75f, (float)0.0f);
            GL11.glScalef((float)0.5f, (float)0.5f, (float)0.5f);
        }
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.BackRightLeg.func_78785_a(f5);
        this.Udders7.func_78785_a(f5);
        this.FrontLeftLeg.func_78785_a(f5);
        this.Udders3.func_78785_a(f5);
        this.Udders6.func_78785_a(f5);
        this.Udders1.func_78785_a(f5);
        this.tail.func_78785_a(f5);
        this.BackLeftLeg.func_78785_a(f5);
        this.Udders2.func_78785_a(f5);
        this.body.func_78785_a(f5);
        this.FrontRightLeg.func_78785_a(f5);
        this.neck.func_78785_a(f5);
        this.Udders4.func_78785_a(f5);
        this.Udders5.func_78785_a(f5);
        this.Udders8.func_78785_a(f5);
        GL11.glPopMatrix();
    }

    public void func_78087_a(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
        this.neck.field_78795_f = p_78087_5_ / 57.295776f - 0.08f;
        this.neck.field_78796_g = p_78087_4_ / 159.15494f;
        this.FrontRightLeg.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f)) * 1.4f * p_78087_2_;
        this.FrontLeftLeg.field_78795_f = MathHelper.func_76134_b((float)(p_78087_1_ * 0.6662f + (float)Math.PI)) * 1.4f * p_78087_2_;
        this.BackLeftLeg.field_78795_f = this.FrontRightLeg.field_78795_f;
        this.BackRightLeg.field_78795_f = this.FrontLeftLeg.field_78795_f;
        this.body.field_78795_f = 0.05609987f;
    }

    public void setRotateAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}

