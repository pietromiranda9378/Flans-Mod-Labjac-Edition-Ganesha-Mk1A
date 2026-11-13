/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerRailgun;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIRailgun
extends GuiContainer {
    private static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_railgun.png");
    private TileEntityRailgun railgun;

    public GUIRailgun(InventoryPlayer invPlayer, TileEntityRailgun tedf) {
        super((Container)new ContainerRailgun(invPlayer, tedf));
        this.railgun = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    protected void func_146979_b(int i, int j) {
        String name = this.railgun.func_145818_k_() ? this.railgun.func_145825_b() : I18n.func_135052_a((String)this.railgun.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_73864_a(int x, int y, int i) {
        super.func_73864_a(x, y, i);
        if (!this.isTargeting() && !this.isFiring()) {
            if (this.field_147003_i + 79 <= x && this.field_147003_i + 79 + 18 > x && this.field_147009_r + 16 < y && this.field_147009_r + 16 + 18 >= y) {
                PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.railgun.field_145851_c, this.railgun.field_145848_d, this.railgun.field_145849_e, 0, 0));
            }
            if (this.field_147003_i + 106 <= x && this.field_147003_i + 106 + 18 > x && this.field_147009_r + 16 < y && this.field_147009_r + 16 + 18 >= y) {
                PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.railgun.field_145851_c, this.railgun.field_145848_d, this.railgun.field_145849_e, 0, 1));
            }
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int j1 = (int)this.railgun.getPowerScaled(160L);
        this.func_73729_b(this.field_147003_i + 8, this.field_147009_r + 53, 8, 166, j1, 16);
        if (this.isTargeting()) {
            this.func_73729_b(this.field_147003_i + 79, this.field_147009_r + 16, 176, 0, 18, 18);
        }
        if (this.isFiring()) {
            this.func_73729_b(this.field_147003_i + 106, this.field_147009_r + 16, 194, 0, 18, 18);
        }
    }

    private boolean isTargeting() {
        return System.currentTimeMillis() < this.railgun.startTime + (long)TileEntityRailgun.cooldownDurationMillis;
    }

    private boolean isFiring() {
        return System.currentTimeMillis() < this.railgun.fireTime + (long)TileEntityRailgun.cooldownDurationMillis;
    }
}

