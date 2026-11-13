/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerTurbine;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.machine.TileEntityMachineTurbine;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUITurbine
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_turbine.png");
    private TileEntityMachineTurbine diFurnace;

    public GUITurbine(InventoryPlayer invPlayer, TileEntityMachineTurbine tedf) {
        super((Container)new ContainerTurbine(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 168;
    }

    protected void func_73864_a(int x, int y, int i) {
        super.func_73864_a(x, y, i);
        if (this.field_147003_i + 7 <= x && this.field_147003_i + 7 + 18 > x && this.field_147009_r + 16 < y && this.field_147009_r + 16 + 18 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 0));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
        if (this.field_147003_i + 7 <= x && this.field_147003_i + 7 + 18 > x && this.field_147009_r + 34 < y && this.field_147009_r + 34 + 18 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 1));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
        if (this.field_147003_i + 7 <= x && this.field_147003_i + 7 + 18 > x && this.field_147009_r + 52 < y && this.field_147009_r + 52 + 18 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 2));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
    }

    protected void func_146979_b(int x, int y) {
        String name = this.diFurnace.func_145818_k_() ? this.diFurnace.func_145825_b() : I18n.func_135052_a((String)this.diFurnace.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
        if (this.field_147003_i + 7 <= x && this.field_147003_i + 7 + 18 > x && this.field_147009_r + 16 < y && this.field_147009_r + 16 + 18 >= y) {
            this.func_146283_a(Arrays.asList("DISCARD ALL WATER", "Not recommended for setups that", "require a water cycle. Since there's no", "water coming out, you know."), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 7 <= x && this.field_147003_i + 7 + 18 > x && this.field_147009_r + 34 < y && this.field_147009_r + 34 + 18 >= y) {
            this.func_146283_a(Arrays.asList("DISCARD WATER WHEN FULL", "May lead to water deficit", "when overloaded."), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 7 <= x && this.field_147003_i + 7 + 18 > x && this.field_147009_r + 52 < y && this.field_147009_r + 52 + 18 >= y) {
            this.func_146283_a(Arrays.asList("STOP TURBINE WHEN FULL", "Necessary for setups that", "completely rely on the water cycle."), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 44 <= x && this.field_147003_i + 44 + 16 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 52 >= y) {
            this.func_146283_a(Arrays.asList("Steam:", this.diFurnace.steam.getFluidAmount() + "mB"), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 80 <= x && this.field_147003_i + 80 + 16 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 52 >= y) {
            this.func_146283_a(Arrays.asList("Water:", this.diFurnace.water.getFluidAmount() + "mB"), x - this.field_147003_i, y - this.field_147009_r);
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = this.diFurnace.getPowerScaled(52);
        this.func_73729_b(this.field_147003_i + 116, this.field_147009_r + 69 - i, 208, 52 - i, 16, i);
        int j = this.diFurnace.getWaterScaled(52);
        this.func_73729_b(this.field_147003_i + 80, this.field_147009_r + 69 - j, 192, 52 - j, 16, j);
        int k = this.diFurnace.getSteamScaled(52);
        this.func_73729_b(this.field_147003_i + 44, this.field_147009_r + 69 - k, 176, 52 - k, 16, k);
        int l = this.diFurnace.mode;
        this.func_73729_b(this.field_147003_i + 7, this.field_147009_r + 16 + l * 18, 176, 52 + l * 18, 18, 18);
    }
}

