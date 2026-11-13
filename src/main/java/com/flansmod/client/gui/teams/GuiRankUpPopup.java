/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@SideOnly(value=Side.CLIENT)
public class GuiRankUpPopup
extends Gui {
    private static final ResourceLocation ACHIEVEMENT_TEX = new ResourceLocation("textures/gui/achievement/achievement_background.png");
    private static final ResourceLocation ranks = new ResourceLocation("flansmod", "gui/teamsRanks.png");
    private static final ResourceLocation rankUpIcon = new ResourceLocation("flansmod", "gui/rankUp.png");
    private final Minecraft mc;
    private long startTime = 0L;
    private int oldRank;
    private int newRank;
    private int prestige;

    public GuiRankUpPopup(Minecraft mc) {
        this.mc = mc;
    }

    public void trigger(int oldRank, int newRank, int prestige) {
        this.oldRank = oldRank;
        this.newRank = newRank;
        this.prestige = prestige;
        this.startTime = Minecraft.func_71386_F();
    }

    private void drawRankIcon(int rank, int prestige, int x, int y, boolean doubleSize) {
        this.mc.field_71446_o.func_110577_a(ranks);
        if (doubleSize) {
            GuiRankUpPopup.func_146110_a((int)x, (int)y, (float)(rank * 32), (float)(prestige * 32), (int)32, (int)32, (float)1024.0f, (float)512.0f);
        } else {
            GuiRankUpPopup.func_146110_a((int)x, (int)y, (float)(rank * 16), (float)(prestige * 16), (int)16, (int)16, (float)512.0f, (float)256.0f);
        }
    }

    private void drawRankUpIconint(int x, int y) {
        this.mc.field_71446_o.func_110577_a(rankUpIcon);
        GuiRankUpPopup.func_146110_a((int)x, (int)y, (float)16.0f, (float)16.0f, (int)16, (int)16, (float)16.0f, (float)16.0f);
    }

    public void render(int width, int height) {
        if (this.startTime == 0L || this.mc.field_71439_g == null) {
            return;
        }
        double d0 = (double)(Minecraft.func_71386_F() - this.startTime) / 6000.0;
        if (d0 < 0.0 || d0 > 1.0) {
            this.startTime = 0L;
            return;
        }
        double d1 = d0 * 2.0;
        if (d1 > 1.0) {
            d1 = 2.0 - d1;
        }
        d1 *= 4.0;
        if ((d1 = 1.0 - d1) < 0.0) {
            d1 = 0.0;
        }
        d1 *= d1;
        d1 *= d1;
        int x = width - 160;
        int y = 0 - (int)(d1 * 36.0);
        this.mc.field_71460_t.func_78478_c();
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.mc.func_110434_K().func_110577_a(ACHIEVEMENT_TEX);
        this.func_73729_b(x, y, 96, 202, 160, 32);
        this.mc.field_71466_p.func_78276_b("Rank Up!", x + 30, y + 7, 0xFFFF00);
        this.drawRankUpIconint(x + 8, y + 7);
        GuiRankUpPopup.drawTextScaled("You are promoted to rank " + this.newRank, x + 30, y + 20, 0.8, 0xFFFFFF);
        this.drawRankIcon(this.oldRank, this.prestige, x + 95, y + 4, false);
        this.drawRankIcon(this.newRank, this.prestige, x + 131, y + 4, false);
        int color = 0xAAAAAA;
        this.mc.field_71466_p.func_78276_b("  >", x + 115, y + 9, color);
        this.mc.field_71466_p.func_78276_b("-", x + 113, y + 9, color);
        this.mc.field_71466_p.func_78276_b(" -", x + 113, y + 9, color);
        this.mc.field_71466_p.func_78276_b("-", x + 121, y + 9, color);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable((int)2929);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawTextScaled(String text, int posX, int posY, double par4, int par5) {
        GL11.glPushMatrix();
        GL11.glTranslated((double)posX, (double)posY, (double)0.0);
        GL11.glScaled((double)par4, (double)par4, (double)par4);
        Minecraft mc = Minecraft.func_71410_x();
        mc.field_71466_p.func_78276_b(text, 0, 0, par5);
        GL11.glPopMatrix();
    }
}

