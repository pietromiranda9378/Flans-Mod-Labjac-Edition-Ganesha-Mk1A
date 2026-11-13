/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public class ModelM65
extends ModelBiped {
    ModelRenderer mask;
    ModelRenderer Shape1;
    ModelRenderer Shape2;
    ModelRenderer Shape3;
    ModelRenderer Shape4;
    ModelRenderer Shape5;
    ModelRenderer Shape6;
    ModelRenderer Shape7;
    ModelRenderer Shape8;
    ModelRenderer Shape9;
    ModelRenderer Shape10;

    public ModelM65() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        float yOffset = 0.5f;
        this.mask = new ModelRenderer((ModelBase)this, 0, 0);
        this.Shape1 = new ModelRenderer((ModelBase)this, 0, 0);
        this.Shape1.func_78789_a(0.0f, 0.0f, 0.0f, 8, 8, 8);
        this.Shape1.func_78793_a(-4.0f, -8.0f + yOffset, -4.0f);
        this.Shape1.func_78787_b(32, 32);
        this.Shape1.field_78809_i = true;
        this.setRotation(this.Shape1, 0.0f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape1);
        this.Shape2 = new ModelRenderer((ModelBase)this, 0, 16);
        this.Shape2.func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 1);
        this.Shape2.func_78793_a(-1.5f, -3.5f + yOffset, -5.0f);
        this.Shape2.func_78787_b(32, 32);
        this.Shape2.field_78809_i = true;
        this.setRotation(this.Shape2, 0.0f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape2);
        this.Shape3 = new ModelRenderer((ModelBase)this, 0, 20);
        this.Shape3.func_78789_a(0.0f, -2.0f, 0.0f, 2, 2, 1);
        this.Shape3.func_78793_a(-1.0f, -3.5f + yOffset, -5.0f);
        this.Shape3.func_78787_b(32, 32);
        this.Shape3.field_78809_i = true;
        this.setRotation(this.Shape3, -0.4799655f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape3);
        this.Shape4 = new ModelRenderer((ModelBase)this, 8, 16);
        this.Shape4.func_78789_a(0.0f, 0.0f, -2.0f, 3, 2, 2);
        this.Shape4.func_78793_a(-1.5f, -2.0f + yOffset, -4.0f);
        this.Shape4.func_78787_b(32, 32);
        this.Shape4.field_78809_i = true;
        this.setRotation(this.Shape4, 0.6108652f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape4);
        this.Shape5 = new ModelRenderer((ModelBase)this, 0, 23);
        this.Shape5.func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 0);
        this.Shape5.func_78793_a(-3.5f, -6.0f + yOffset, -4.2f);
        this.Shape5.func_78787_b(32, 32);
        this.Shape5.field_78809_i = true;
        this.setRotation(this.Shape5, 0.0f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape5);
        this.Shape6 = new ModelRenderer((ModelBase)this, 0, 26);
        this.Shape6.func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 0);
        this.Shape6.func_78793_a(0.5f, -6.0f + yOffset, -4.2f);
        this.Shape6.func_78787_b(32, 32);
        this.Shape6.field_78809_i = true;
        this.setRotation(this.Shape6, 0.0f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape6);
        this.Shape7 = new ModelRenderer((ModelBase)this, 6, 20);
        this.Shape7.func_78789_a(0.0f, 0.0f, 0.0f, 2, 2, 1);
        this.Shape7.func_78793_a(-1.0f, -3.2f + yOffset, -6.0f);
        this.Shape7.func_78787_b(32, 32);
        this.Shape7.field_78809_i = true;
        this.setRotation(this.Shape7, 0.0f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape7);
        this.Shape8 = new ModelRenderer((ModelBase)this, 6, 23);
        this.Shape8.func_78789_a(0.0f, 0.0f, -3.0f, 2, 2, 1);
        this.Shape8.func_78793_a(-1.0f, -2.0f + yOffset, -4.0f);
        this.Shape8.func_78787_b(32, 32);
        this.Shape8.field_78809_i = true;
        this.setRotation(this.Shape8, 0.6108652f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape8);
        this.Shape9 = new ModelRenderer((ModelBase)this, 18, 21);
        this.Shape9.func_78789_a(0.0f, -1.0f, -5.0f, 3, 4, 2);
        this.Shape9.func_78793_a(-1.5f, -2.0f + yOffset, -4.0f);
        this.Shape9.func_78787_b(32, 32);
        this.Shape9.field_78809_i = true;
        this.setRotation(this.Shape9, 0.6108652f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape9);
        this.Shape10 = new ModelRenderer((ModelBase)this, 18, 16);
        this.Shape10.func_78789_a(0.0f, -0.5f, -5.0f, 4, 3, 2);
        this.Shape10.func_78793_a(-2.0f, -2.0f + yOffset, -4.0f);
        this.Shape10.func_78787_b(32, 32);
        this.Shape10.field_78809_i = true;
        this.setRotation(this.Shape10, 0.6108652f, 0.0f, 0.0f);
        this.convertToChild(this.mask, this.Shape10);
    }

    public void func_78087_a(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
        if (entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)entity;
            this.field_78117_n = player.func_70093_af();
        }
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.mask.field_78800_c = this.field_78116_c.field_78800_c;
        this.mask.field_78797_d = this.field_78116_c.field_78797_d;
        this.mask.field_78796_g = this.field_78116_c.field_78796_g;
        this.mask.field_78795_f = this.field_78116_c.field_78795_f;
    }

    public void func_78088_a(Entity par1Entity, float par2, float par3, float par4, float par5, float par6, float par7) {
        this.func_78087_a(par2, par3, par4, par5, par6, par7, par1Entity);
        GL11.glPushMatrix();
        double d = 1.125;
        GL11.glScaled((double)d, (double)d, (double)d);
        GL11.glScaled((double)1.01, (double)1.01, (double)1.01);
        this.mask.func_78785_a(par7);
        GL11.glPopMatrix();
    }

    private void setRotation(ModelRenderer model, float x, float y, float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }

    protected void convertToChild(ModelRenderer parParent, ModelRenderer parChild) {
        parChild.field_78800_c -= parParent.field_78800_c;
        parChild.field_78797_d -= parParent.field_78797_d;
        parChild.field_78798_e -= parParent.field_78798_e;
        parChild.field_78795_f -= parParent.field_78795_f;
        parChild.field_78796_g -= parParent.field_78796_g;
        parChild.field_78808_h -= parParent.field_78808_h;
        parParent.func_78792_a(parChild);
    }
}

