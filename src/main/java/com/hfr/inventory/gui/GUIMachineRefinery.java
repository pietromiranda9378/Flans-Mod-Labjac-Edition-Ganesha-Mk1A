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

import com.hfr.inventory.container.ContainerMachineRefinery;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineRefinery
extends GuiContainer {
    private static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_refinery.png");
    private TileEntityMachineRefinery refinery;

    public GUIMachineRefinery(InventoryPlayer invPlayer, TileEntityMachineRefinery tedf) {
        super((Container)new ContainerMachineRefinery(invPlayer, tedf));
        this.refinery = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 222;
    }

    protected void func_146979_b(int i, int j) {
        String name = this.refinery.func_145818_k_() ? this.refinery.func_145825_b() : I18n.func_135052_a((String)this.refinery.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int j = (int)this.refinery.getPowerScaled(52L);
        this.func_73729_b(this.field_147003_i + 8, this.field_147009_r + 70 - j, 176, 52 - j, 16, j);
        int k = (int)this.refinery.getOilScaled(52L);
        this.func_73729_b(this.field_147003_i + 26, this.field_147009_r + 70 - k, 192, 52 - k, 34, k);
        int l = (int)this.refinery.getHeavyScaled(52L);
        this.func_73729_b(this.field_147003_i + 80, this.field_147009_r + 70 - l, 176, 104 - l, 16, l);
        int m = (int)this.refinery.getNaphScaled(52L);
        this.func_73729_b(this.field_147003_i + 98, this.field_147009_r + 70 - m, 192, 104 - m, 16, m);
        int n = (int)this.refinery.getLightScaled(52L);
        this.func_73729_b(this.field_147003_i + 116, this.field_147009_r + 70 - n, 208, 104 - n, 16, n);
        int o = (int)this.refinery.getPetroScaled(52L);
        this.func_73729_b(this.field_147003_i + 134, this.field_147009_r + 70 - o, 224, 104 - o, 16, o);
    }
}

