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

import com.hfr.inventory.container.ContainerBattery;
import com.hfr.tileentity.machine.TileEntityBattery;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIBattery
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_battery.png");
    private TileEntityBattery diFurnace;

    public GUIBattery(InventoryPlayer invPlayer, TileEntityBattery tedf) {
        super((Container)new ContainerBattery(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 168;
    }

    protected void func_146979_b(int x, int y) {
        String name = this.diFurnace.func_145818_k_() ? this.diFurnace.func_145825_b() : I18n.func_135052_a((String)this.diFurnace.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
        if (this.field_147003_i + 71 <= x && this.field_147003_i + 71 + 34 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 52 >= y) {
            this.func_146283_a(Arrays.asList(this.diFurnace.storage.getEnergyStored() + "/" + this.diFurnace.storage.getMaxEnergyStored() + "RF"), x - this.field_147003_i, y - this.field_147009_r);
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = this.diFurnace.getPowerScaled(52);
        this.func_73729_b(this.field_147003_i + 71, this.field_147009_r + 69 - i, 176, 52 - i, 34, i);
    }
}

