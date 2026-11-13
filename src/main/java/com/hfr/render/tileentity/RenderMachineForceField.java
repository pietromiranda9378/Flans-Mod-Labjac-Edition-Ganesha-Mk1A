/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.Vec3
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import com.hfr.tileentity.machine.TileEntityForceField;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class RenderMachineForceField
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity te, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(ResourceManager.forcefield_body_tex);
        ResourceManager.radar_body.renderAll();
        TileEntityForceField ff = (TileEntityForceField)te;
        GL11.glTranslated((double)0.0, (double)0.5, (double)0.0);
        int segments = (int)(16.0 + (double)ff.radius * 0.125);
        this.func_147499_a(ResourceManager.forcefield_head_tex);
        if (ff.isOn && ff.health > 0 && ff.storage.getEnergyStored() > 0 && ff.cooldown == 0) {
            this.generateSphere(segments, segments * 2, ff.radius, ff.color);
            double rot = (double)System.currentTimeMillis() / 5.0 % 360.0;
            GL11.glRotated((double)(-rot), (double)0.0, (double)1.0, (double)0.0);
        }
        GL11.glTranslated((double)0.0, (double)0.5, (double)0.0);
        ResourceManager.field_head.renderAll();
        GL11.glTranslated((double)0.0, (double)-0.5, (double)0.0);
        GL11.glPopMatrix();
    }

    private void generateSphere(int l, int s, float rad, int hex) {
        GL11.glPushMatrix();
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        float sRot = 360.0f / (float)s;
        float lRot = (float)Math.PI / (float)l;
        for (int k = 0; k < s; ++k) {
            GL11.glRotatef((float)sRot, (float)0.0f, (float)1.0f, (float)0.0f);
            Vec3 vec = Vec3.func_72443_a((double)0.0, (double)rad, (double)0.0);
            for (int i = 0; i < l; ++i) {
                Tessellator tessellator = Tessellator.field_78398_a;
                tessellator.func_78371_b(3);
                tessellator.func_78378_d(hex);
                tessellator.func_78377_a(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
                vec.func_72440_a(lRot);
                tessellator.func_78377_a(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
                tessellator.func_78381_a();
            }
        }
        GL11.glEnable((int)2896);
        GL11.glEnable((int)3553);
        GL11.glPopMatrix();
        this.generateSphere2(l, s, rad, hex);
    }

    private void generateSphere2(int l, int s, float rad, int hex) {
        GL11.glPushMatrix();
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        float sRot = (float)Math.PI * 2 / (float)s;
        float lRot = (float)Math.PI / (float)l;
        Vec3 vec2 = Vec3.func_72443_a((double)0.0, (double)rad, (double)0.0);
        for (int k = 0; k < l; ++k) {
            vec2.func_72446_c(lRot);
            for (int i = 0; i < s; ++i) {
                Tessellator tessellator = Tessellator.field_78398_a;
                tessellator.func_78371_b(3);
                tessellator.func_78378_d(hex);
                tessellator.func_78377_a(vec2.field_72450_a, vec2.field_72448_b, vec2.field_72449_c);
                vec2.func_72442_b(sRot);
                tessellator.func_78377_a(vec2.field_72450_a, vec2.field_72448_b, vec2.field_72449_c);
                tessellator.func_78381_a();
            }
        }
        GL11.glEnable((int)2896);
        GL11.glEnable((int)3553);
        GL11.glPopMatrix();
    }
}

