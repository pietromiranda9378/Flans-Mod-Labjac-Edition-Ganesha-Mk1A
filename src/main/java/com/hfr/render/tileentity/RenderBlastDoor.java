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
import com.hfr.tileentity.machine.TileEntityBlastDoor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;

public class RenderBlastDoor
extends TileEntitySpecialRenderer {
    public void func_147500_a(TileEntity tileEntity, double x, double y, double z, float f) {
        this.renderDoor((TileEntityBlastDoor)tileEntity, x, y, z, f);
    }

    public void renderDoor(TileEntityBlastDoor tileEntity, double x, double y, double z, float f) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glRotatef((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        if (tileEntity.func_145832_p() == 2) {
            GL11.glRotatef((float)90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        double timer = tileEntity.state == 0 ? RenderBlastDoor.getAnimationFromSysTime(5000L) : (tileEntity.state == 2 ? 0.0 : (tileEntity.isOpening ? RenderBlastDoor.getAnimationFromSysTime(tileEntity.sysTime + 5000L - System.currentTimeMillis()) : RenderBlastDoor.getAnimationFromSysTime(System.currentTimeMillis() - tileEntity.sysTime)));
        this.func_147499_a(ResourceManager.blast_door_base_tex);
        ResourceManager.blast_door_base.renderAll();
        GL11.glTranslated((double)0.0, (double)3.0, (double)0.0);
        this.func_147499_a(ResourceManager.blast_door_block_tex);
        ResourceManager.blast_door_block.renderAll();
        GL11.glTranslated((double)0.0, (double)(-timer), (double)0.0);
        GL11.glTranslated((double)0.0, (double)2.0, (double)0.0);
        this.func_147499_a(ResourceManager.blast_door_tooth_tex);
        ResourceManager.blast_door_tooth.renderAll();
        if (timer > 1.0) {
            this.func_147499_a(ResourceManager.blast_door_slider_tex);
            ResourceManager.blast_door_slider.renderAll();
        }
        if (timer > 2.0) {
            GL11.glTranslated((double)0.0, (double)1.0, (double)0.0);
            this.func_147499_a(ResourceManager.blast_door_slider_tex);
            ResourceManager.blast_door_slider.renderAll();
        }
        if (timer > 3.0) {
            GL11.glTranslated((double)0.0, (double)1.0, (double)0.0);
            this.func_147499_a(ResourceManager.blast_door_slider_tex);
            ResourceManager.blast_door_slider.renderAll();
        }
        if (timer > 4.0) {
            GL11.glTranslated((double)0.0, (double)1.0, (double)0.0);
            this.func_147499_a(ResourceManager.blast_door_slider_tex);
            ResourceManager.blast_door_slider.renderAll();
        }
        GL11.glPopMatrix();
    }

    private static double getAnimationFromSysTime(long time) {
        double duration = 5000.0;
        double extend = 5.0;
        return Math.max(Math.min((double)time, duration) / duration * extend, 0.0);
    }
}

