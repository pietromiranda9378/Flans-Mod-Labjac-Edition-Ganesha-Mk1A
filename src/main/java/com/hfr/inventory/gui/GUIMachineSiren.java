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

import com.hfr.inventory.container.ContainerMachineSiren;
import com.hfr.items.ItemCassette;
import com.hfr.tileentity.machine.TileEntityMachineSiren;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineSiren
extends GuiContainer {
    private static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_siren.png");
    private TileEntityMachineSiren siren;

    public GUIMachineSiren(InventoryPlayer invPlayer, TileEntityMachineSiren tedf) {
        super((Container)new ContainerMachineSiren(invPlayer, tedf));
        this.siren = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    protected void func_146979_b(int i, int j) {
        String name = this.siren.func_145818_k_() ? this.siren.func_145825_b() : I18n.func_135052_a((String)this.siren.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
        if (!this.siren.getCurrentType().name().equals(ItemCassette.TrackType.NULL.name())) {
            int color = this.siren.getCurrentType().getColor();
            this.field_146289_q.func_78276_b(this.siren.getCurrentType().getTrackTitle(), 46, 28, color);
            this.field_146289_q.func_78276_b("Type: " + this.siren.getCurrentType().getType().name(), 46, 40, color);
            this.field_146289_q.func_78276_b("Volume: " + this.siren.getCurrentType().getVolume(), 46, 52, color);
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
    }
}

