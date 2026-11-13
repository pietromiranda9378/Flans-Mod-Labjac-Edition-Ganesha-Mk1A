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

import com.hfr.inventory.container.ContainerRBMKElement;
import com.hfr.tileentity.machine.TileEntityRBMKElement;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIRBMKElement
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_rbmk.png");
    private TileEntityRBMKElement diFurnace;

    public GUIRBMKElement(InventoryPlayer invPlayer, TileEntityRBMKElement tedf) {
        super((Container)new ContainerRBMKElement(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 168;
    }

    public void func_73863_a(int mouseX, int mouseY, float f) {
        super.func_73863_a(mouseX, mouseY, f);
        if (this.field_147003_i + 26 <= mouseX && this.field_147003_i + 26 + 16 > mouseX && this.field_147009_r + 69 - 52 < mouseY && this.field_147009_r + 69 >= mouseY) {
            this.func_146283_a(Arrays.asList("Water: " + this.diFurnace.water.getFluidAmount() + "mB", "Steam: " + this.diFurnace.steam.getFluidAmount() + "mB"), mouseX, mouseY);
        }
    }

    protected void func_146979_b(int i, int j) {
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = this.diFurnace.getXenonScaled(52);
        this.func_73729_b(this.field_147003_i + 134, this.field_147009_r + 69 - i, 208, 52 - i, 16, i);
        int j = this.diFurnace.getReactivityScaled(62);
        this.func_73729_b(this.field_147003_i + 57, this.field_147009_r + 74 - j, 176, 114 - j, 62, j);
        int k = this.diFurnace.getGaugeScaled(52, this.diFurnace.water);
        this.func_73729_b(this.field_147003_i + 26, this.field_147009_r + 69 - k, 176, 52 - k, 16, k);
        int l = this.diFurnace.getGaugeScaled(52, this.diFurnace.steam);
        this.func_73729_b(this.field_147003_i + 26, this.field_147009_r + 69 - k - l, 192, 52 - k - l, 16, l);
    }
}

