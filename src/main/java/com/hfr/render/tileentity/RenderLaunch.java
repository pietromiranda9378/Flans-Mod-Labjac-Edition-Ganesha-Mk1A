/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.AdvancedModelLoader
 *  net.minecraftforge.client.model.IModelCustom
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.IModelCustom;
import org.lwjgl.opengl.GL11;

public class RenderLaunch
extends TileEntitySpecialRenderer {
    private static final ResourceLocation objTesterModelRL = new ResourceLocation("hfr", "models/missilePad.obj");
    private IModelCustom padModel = AdvancedModelLoader.loadModel((ResourceLocation)objTesterModelRL);
    private ResourceLocation padTexture = new ResourceLocation("hfr", "textures/models/missilePad.png");

    public void func_147500_a(TileEntity tileEntity, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        this.func_147499_a(this.padTexture);
        this.padModel.renderAll();
        GL11.glDisable((int)2884);
        int state = 0;
        if (tileEntity instanceof TileEntityLaunchPad) {
            state = ((TileEntityLaunchPad)tileEntity).state;
        }
        GL11.glTranslated((double)0.0, (double)1.0, (double)0.0);
        GL11.glShadeModel((int)7425);
        if (state == 1) {
            GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
            this.func_147499_a(ResourceManager.missileV2_HE_tex);
            ResourceManager.missileV2.renderAll();
        }
        if (state == 2) {
            GL11.glScalef((float)1.5f, (float)1.5f, (float)1.5f);
            this.func_147499_a(ResourceManager.missileStrong_HE_tex);
            ResourceManager.missileStrong.renderAll();
        }
        if (state == 3) {
            GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
            this.func_147499_a(ResourceManager.missileHuge_HE_tex);
            ResourceManager.missileNeon.renderAll();
        }
        if (state == 4) {
            GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
            this.func_147499_a(ResourceManager.missileV2_IN_tex);
            ResourceManager.missileV2.renderAll();
        }
        if (state == 5) {
            GL11.glScalef((float)1.5f, (float)1.5f, (float)1.5f);
            this.func_147499_a(ResourceManager.missileStrong_IN_tex);
            ResourceManager.missileStrong.renderAll();
        }
        if (state == 6) {
            GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
            this.func_147499_a(ResourceManager.missileHuge_IN_tex);
            ResourceManager.missileNeon.renderAll();
        }
        if (state == 7) {
            GL11.glScalef((float)1.5f, (float)1.5f, (float)1.5f);
            this.func_147499_a(ResourceManager.missileStrong_EMP_tex);
            ResourceManager.missileStrong.renderAll();
        }
        if (state == 8) {
            GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
            this.func_147499_a(ResourceManager.missileAA_tex);
            ResourceManager.missileV2.renderAll();
        }
        if (state == 9) {
            GL11.glScalef((float)1.0f, (float)1.0f, (float)1.0f);
            this.func_147499_a(ResourceManager.missile_decoy_tex);
            ResourceManager.missileV2.renderAll();
        }
        if (state == 10) {
            GL11.glScalef((float)2.0f, (float)2.0f, (float)2.0f);
            this.func_147499_a(ResourceManager.missileNuclear_tex);
            ResourceManager.missileNeon.renderAll();
        }
        if (state == 11) {
            this.func_147499_a(ResourceManager.missile_devon1_tex);
            ResourceManager.slbm_spear.renderAll();
        }
        if (state == 12) {
            this.func_147499_a(ResourceManager.missile_devon2_tex);
            ResourceManager.slbm_spear.renderAll();
        }
        if (state == 13) {
            this.func_147499_a(ResourceManager.missile_devon3_tex);
            ResourceManager.slbm_spear.renderAll();
        }
        if (state == 14) {
            this.func_147499_a(ResourceManager.missileV2_AT_tex);
            ResourceManager.missileV2.renderAll();
        }
        if (state == 15) {
            this.func_147499_a(ResourceManager.missile_cruise_at1_tex);
            ResourceManager.slbm_spear.renderAll();
        }
        GL11.glEnable((int)2884);
        GL11.glShadeModel((int)7424);
        GL11.glPopMatrix();
    }
}

