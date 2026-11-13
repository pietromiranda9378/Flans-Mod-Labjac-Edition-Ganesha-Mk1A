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

import com.hfr.inventory.container.ContainerMachineOilWell;
import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineOilWell
extends GuiContainer {
    private static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_well.png");
    private TileEntityMachineDerrick derrick;

    public GUIMachineOilWell(InventoryPlayer invPlayer, TileEntityMachineDerrick tedf) {
        super((Container)new ContainerMachineOilWell(invPlayer, tedf));
        this.derrick = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 222;
    }

    protected void func_146979_b(int i, int j) {
        String name = this.derrick.func_145818_k_() ? this.derrick.func_145825_b() : I18n.func_135052_a((String)this.derrick.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = (int)this.derrick.getPowerScaled(52L);
        this.func_73729_b(this.field_147003_i + 8, this.field_147009_r + 70 - i, 176, 52 - i, 16, i);
        int k = this.derrick.warning;
        if (k == 2) {
            this.func_73729_b(this.field_147003_i + 44, this.field_147009_r + 18, 176, 52, 16, 16);
        }
        if (k == 1) {
            this.func_73729_b(this.field_147003_i + 44, this.field_147009_r + 18, 192, 52, 16, 16);
        }
        int j = (int)this.derrick.getOilScaled(52);
        this.func_73729_b(this.field_147003_i + 80, this.field_147009_r + 70 - j, 192, 52 - j, 34, j);
        int l = (int)this.derrick.getGasScaled(52);
        this.func_73729_b(this.field_147003_i + 80, this.field_147009_r + 124 - l, 176, 120 - l, 34, l);
    }
}

