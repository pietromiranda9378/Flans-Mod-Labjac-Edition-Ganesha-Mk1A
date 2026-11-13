/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerHydro;
import com.hfr.tileentity.machine.TileEntityHydro;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIHydro
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_hydro.png");
    private TileEntityHydro diFurnace;

    public GUIHydro(InventoryPlayer invPlayer, TileEntityHydro tedf) {
        super((Container)new ContainerHydro(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 168;
    }

    protected void func_146979_b(int i, int j) {
        String name = this.diFurnace.func_145818_k_() ? this.diFurnace.func_145825_b() : I18n.func_135052_a((String)this.diFurnace.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
        int walls = this.diFurnace.getWallNr();
        int turbines = this.diFurnace.getTurbineNr();
        this.field_146289_q.func_78276_b("Size: " + walls, 16, 24, 0x404040);
        this.field_146289_q.func_78276_b("Turbines: " + turbines, 16, 34, 0x404040);
        this.field_146289_q.func_78276_b("Output: " + (double)this.diFurnace.getRate(walls, turbines) / 500.0 + " TE/s", 16, 44, 0x404040);
        if (walls > 0 && turbines > 0) {
            this.field_146289_q.func_78276_b((double)Math.round(1.0 / ((double)this.diFurnace.getRate(walls, turbines) / 500.0) * 10.0) / 10.0 + " s/TE", 54, 54, 0x404040);
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = (int)this.diFurnace.getPowerScaled(52L);
        this.func_73729_b(this.field_147003_i + 152, this.field_147009_r + 69 - i, 176, 52 - i, 16, i);
    }
}

