/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.tileentity;

import com.hfr.main.ResourceManager;
import com.hfr.tileentity.machine.TileEntityVaultDoor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderVaultDoor
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tileEntity, double x, double y, double z, float f) {
        this.renderDoor((TileEntityVaultDoor)tileEntity, x, y, z, f);
    }

    public void renderDoor(TileEntityVaultDoor tileEntity, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        switch (tileEntity.func_145832_p()) {
            case 2: {
                GL11.glRotatef((float)270.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 4: {
                GL11.glRotatef((float)0.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 3: {
                GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                break;
            }
            case 5: {
                GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            }
        }
        this.func_147499_a(ResourceManager.vault_frame_tex);
        ResourceManager.vault_frame.renderAll();
        GL11.glTranslated((double)-1.0, (double)0.0, (double)0.0);
        this.func_147499_a(ResourceManager.universal);
        ResourceManager.vault_teeth.renderAll();
        GL11.glTranslated((double)1.0, (double)0.0, (double)0.0);
        GL11.glTranslated((double)0.0, (double)-2.5, (double)0.0);
        double[] timer = tileEntity.state == 0 ? new double[]{0.0, 0.0, 0.0, 0.0, 0.0} : (tileEntity.state == 2 ? RenderVaultDoor.getAnimationFromSysTime(6000L) : (tileEntity.isOpening ? RenderVaultDoor.getAnimationFromSysTime(System.currentTimeMillis() - tileEntity.sysTime) : RenderVaultDoor.getAnimationFromSysTime(tileEntity.sysTime + 6000L - System.currentTimeMillis())));
        GL11.glTranslated((double)(-timer[0]), (double)0.0, (double)timer[1]);
        GL11.glTranslated((double)0.0, (double)5.0, (double)0.0);
        GL11.glRotated((double)timer[2], (double)1.0, (double)0.0, (double)0.0);
        GL11.glTranslated((double)0.0, (double)-2.5, (double)0.0);
        switch (tileEntity.type) {
            case 1: 
            case 2: {
                this.func_147499_a(ResourceManager.vault_cog_tex);
                break;
            }
            case 3: 
            case 4: {
                this.func_147499_a(ResourceManager.stable_cog_tex);
                break;
            }
            case 5: 
            case 6: {
                this.func_147499_a(ResourceManager.vault4_cog_tex);
                break;
            }
            case 7: {
                this.func_147499_a(ResourceManager.lvl9_cog_tex);
                break;
            }
            default: {
                this.func_147499_a(ResourceManager.vault_cog_tex);
            }
        }
        ResourceManager.vault_cog.renderAll();
        switch (tileEntity.type) {
            case 1: {
                this.func_147499_a(ResourceManager.vault_label_87_tex);
                break;
            }
            case 2: {
                this.func_147499_a(ResourceManager.vault_label_106_tex);
                break;
            }
            case 3: {
                this.func_147499_a(ResourceManager.stable_label_tex);
                break;
            }
            case 4: {
                this.func_147499_a(ResourceManager.stable_99_label_tex);
                break;
            }
            case 5: {
                this.func_147499_a(ResourceManager.vault4_label_111_tex);
                break;
            }
            case 6: {
                this.func_147499_a(ResourceManager.vault4_label_81_tex);
                break;
            }
            case 7: {
                this.func_147499_a(ResourceManager.lvl9_label_tex);
                break;
            }
            default: {
                this.func_147499_a(ResourceManager.vault_label_101_tex);
            }
        }
        ResourceManager.vault_label.renderAll();
        GL11.glPopMatrix();
    }

    private static double[] getAnimationFromSysTime(long time) {
        double pullOutDuration = 2000.0;
        double slideDuration = 800.0;
        double diameter = 4.5;
        double circumference = diameter * Math.PI;
        double x = (double)time / pullOutDuration;
        if (x > 1.0) {
            x = 1.0;
        }
        if (x < 0.0) {
            x = 0.0;
        }
        double z = ((double)time - pullOutDuration) / slideDuration;
        if ((double)time < pullOutDuration) {
            z = 0.0;
        }
        if (z > 5.0) {
            z = 5.0;
        }
        if (z < 0.0) {
            z = 0.0;
        }
        double roll = z / circumference * 360.0;
        return new double[]{x + 5.0E-4, z, roll};
    }
}

