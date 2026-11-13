/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.model;

import com.hfr.clowder.ClowderFlag;
import com.hfr.tmt.ModelCustomArmor;
import com.hfr.tmt.ModelRendererTurbo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;

public class ModelSashimono
extends ModelCustomArmor {
    int textureX = 64;
    int textureY = 128;
    EntityPlayer ref;

    public ModelSashimono() {
        this.bodyModel = new ModelRendererTurbo[4];
        this.initbodyModel_1();
    }

    private void initbodyModel_1() {
        this.bodyModel[0] = new ModelRendererTurbo((ModelBase)this, 1, 1, this.textureX, this.textureY);
        this.bodyModel[1] = new ModelRendererTurbo((ModelBase)this, 9, 1, this.textureX, this.textureY);
        this.bodyModel[2] = new ModelRendererTurbo((ModelBase)this, 9, 1, this.textureX, this.textureY);
        this.bodyModel[3] = new ModelRendererTurbo((ModelBase)this, 0, 8, 16, 12);
        this.bodyModel[0].addShapeBox(-0.5f, -31.5f, 4.5f, 1, 40, 1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.bodyModel[0].func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyModel[1].addShapeBox(-0.5f, -31.5f, 5.5f, 1, 1, 12, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        this.bodyModel[1].func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyModel[2].addShapeBox(-0.5f, 0.0f, 1.5f, 1, 1, 4, 0.0f, 3.3f, 0.0f, 0.3f, 3.3f, 0.0f, 0.3f, 0.3f, 0.0f, 0.3f, 0.3f, 0.0f, 0.3f, 3.3f, 0.0f, 0.3f, 3.3f, 0.0f, 0.3f, 0.3f, 0.0f, 0.3f, 0.3f, 0.0f, 0.3f);
        this.bodyModel[2].func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyModel[3].addBox(0.0f, -17.5f, -30.5f, 0, 12, 16);
        this.bodyModel[3].func_78793_a(0.0f, 0.0f, 0.0f);
    }

    @Override
    public void func_78088_a(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.ref = entity instanceof EntityPlayer ? (EntityPlayer)entity : null;
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.ref = null;
    }

    @Override
    public void render(ModelRendererTurbo[] models, ModelRenderer bodyPart, float f5, float scale) {
        if (models.length == 0) {
            return;
        }
        this.setBodyPart(models, bodyPart, scale);
        for (int i = 0; i < models.length; ++i) {
            models[i].field_78795_f = bodyPart.field_78795_f;
            models[i].field_78796_g = bodyPart.field_78796_g;
            models[i].field_78808_h = bodyPart.field_78808_h;
            if (i == 3) continue;
            models[i].func_78785_a(f5);
        }
        if (this.ref == null) {
            return;
        }
        ItemStack banner = this.ref.field_71071_by.field_70460_b[0];
        if (banner == null || !banner.func_77942_o()) {
            return;
        }
        ClowderFlag flag = ClowderFlag.values()[banner.field_77990_d.func_74762_e("flag")];
        int color = banner.field_77990_d.func_74762_e("color");
        if (flag == ClowderFlag.NONE || flag == null) {
            flag = ClowderFlag.TRICOLOR;
        }
        int r = ((color & 0xFF0000) >> 16) / 2;
        int g = ((color & 0xFF00) >> 8) / 2;
        int b = (color & 0xFF) / 2;
        GL11.glEnable((int)3042);
        GL11.glEnable((int)2884);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        GL11.glDisable((int)3008);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(flag.getFlag());
        GL11.glColor3b((byte)((byte)r), (byte)((byte)g), (byte)((byte)b));
        models[3].field_78795_f = (float)((double)models[3].field_78795_f + -1.5707963267948966);
        models[3].func_78785_a(f5);
        models[3].field_78795_f = (float)((double)models[3].field_78795_f - -1.5707963267948966);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(flag.getFlagOverlay());
        GL11.glColor3b((byte)127, (byte)127, (byte)127);
        models[3].field_78795_f = (float)((double)models[3].field_78795_f + -1.5707963267948966);
        models[3].func_78785_a(f5);
        models[3].field_78795_f = (float)((double)models[3].field_78795_f - -1.5707963267948966);
    }
}

