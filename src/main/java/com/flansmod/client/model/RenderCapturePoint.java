/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.model.IModelCustom
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import com.hfr.render.loader.HFRWavefrontObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModelCustom;
import org.lwjgl.opengl.GL11;

public class RenderCapturePoint
extends TileEntitySpecialRenderer {
    private static final IModelCustom model = new HFRWavefrontObject(new ResourceLocation("flansmod", "models/CapturePoint.obj"));
    private static final ResourceLocation poleTexture = new ResourceLocation("flansmod", "teamsMod/CapturePoint.png");
    private static final ResourceLocation neutralFlagTexture = new ResourceLocation("flansmod", "gui/flags/flag_Neutral.png");

    public void func_147500_a(TileEntity tile, double x, double y, double z, float partialTicks) {
        if (!(tile instanceof TileEntityCapturePoint)) {
            return;
        }
        TileEntityCapturePoint point = (TileEntityCapturePoint)tile;
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)y, (double)(z + 0.5));
        GL11.glEnable((int)2896);
        GL11.glEnable((int)2884);
        GL11.glRotatef((float)point.getRenderYaw(), (float)0.0f, (float)1.0f, (float)0.0f);
        this.func_147499_a(poleTexture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glShadeModel((int)7425);
        model.renderOnly(new String[]{"Pole"});
        GL11.glShadeModel((int)7424);
        GL11.glDisable((int)2884);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)0.0f, (float)(-4.0f + point.getInterpolatedRenderProgress(partialTicks) * 4.0f), (float)0.0f);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)3042);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        GL11.glDisable((int)3008);
        this.func_147499_a(this.getFlagTexture(point));
        this.applyFlagColour(point);
        model.renderOnly(new String[]{"Flag"});
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glEnable((int)3008);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2896);
        GL11.glPopMatrix();
        RenderHelper.func_74519_b();
        GL11.glEnable((int)2884);
        GL11.glPopMatrix();
        this.renderLabel(point, x, y, z);
    }

    private void renderLabel(TileEntityCapturePoint point, double x, double y, double z) {
        double dz;
        Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null) {
            return;
        }
        double dx = mc.field_71439_g.field_70165_t - point.getPosX();
        if (dx * dx + (dz = mc.field_71439_g.field_70161_v - point.getPosZ()) * dz > 2304.0) {
            return;
        }
        FontRenderer font = this.func_147498_b();
        String symbol = String.valueOf(point.getSymbol());
        String name = point.getName();
        int width = Math.max(font.func_78256_a(symbol), font.func_78256_a(name));
        GL11.glPushMatrix();
        GL11.glTranslated((double)(x + 0.5), (double)(y + 5.85), (double)(z + 0.5));
        GL11.glRotatef((float)(-RenderManager.field_78727_a.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)RenderManager.field_78727_a.field_78732_j, (float)1.0f, (float)0.0f, (float)0.0f);
        float scale = 0.026f;
        GL11.glScalef((float)(-scale), (float)(-scale), (float)scale);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)3042);
        OpenGlHelper.func_148821_a((int)770, (int)771, (int)1, (int)0);
        Gui.func_73734_a((int)(-width / 2 - 4), (int)-4, (int)(width / 2 + 4), (int)20, (int)0x70000000);
        font.func_78261_a(symbol, -font.func_78256_a(symbol) / 2, -1, 0xFFFFFF);
        font.func_78261_a(name, -font.func_78256_a(name) / 2, 9, 0xE0E0E0);
        GL11.glDisable((int)3042);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)2896);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glPopMatrix();
    }

    private ResourceLocation getFlagTexture(TileEntityCapturePoint point) {
        String key = point.getRenderFlagTexture();
        if (key == null || key.length() == 0 || "Neutral".equals(key)) {
            return neutralFlagTexture;
        }
        return new ResourceLocation("flansmod", "gui/flags/flag_" + key + ".png");
    }

    private void applyFlagColour(TileEntityCapturePoint point) {
        if (point.getRenderTeamID() == 0) {
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            return;
        }
        if (point.hasCustomRenderFlagTexture()) {
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            return;
        }
        Team team = FlansModClient.getTeam(point.getRenderTeamID());
        int colour = team == null ? point.getRenderTeamColour() : team.teamColour;
        GL11.glColor4f((float)((float)(colour >> 16 & 0xFF) / 255.0f), (float)((float)(colour >> 8 & 0xFF) / 255.0f), (float)((float)(colour & 0xFF) / 255.0f), (float)1.0f);
    }
}

