/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerMachineEMP;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.machine.TileEntityMachineEMP;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineEMP
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_emp.png");
    private TileEntityMachineEMP diFurnace;
    private GuiTextField range;

    public GUIMachineEMP(InventoryPlayer invPlayer, TileEntityMachineEMP tedf) {
        super((Container)new ContainerMachineEMP(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        this.range = new GuiTextField(this.field_146289_q, this.field_147003_i + 66, this.field_147009_r + 39, 28, 12);
        this.range.func_146193_g(-1);
        this.range.func_146204_h(-1);
        this.range.func_146185_a(false);
        this.range.func_146203_f(3);
        this.range.func_146180_a("" + this.diFurnace.range);
    }

    protected void func_146979_b(int i, int j) {
        String name = this.diFurnace.func_145818_k_() ? this.diFurnace.func_145825_b() : I18n.func_135052_a((String)this.diFurnace.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_73864_a(int x, int y, int i) {
        int r;
        super.func_73864_a(x, y, i);
        this.range.func_146192_a(x, y, i);
        if (this.field_147003_i + 142 <= x && this.field_147003_i + 142 + 18 > x && this.field_147009_r + 34 < y && this.field_147009_r + 34 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 0));
        }
        if (this.field_147003_i + 106 <= x && this.field_147003_i + 106 + 18 > x && this.field_147009_r + 34 < y && this.field_147009_r + 34 + 18 >= y && (r = this.getRange()) >= 10 && r <= 500) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, r, 1));
        }
    }

    private int getRange() {
        try {
            Integer r = Integer.valueOf(this.range.func_146179_b());
            return r;
        }
        catch (Exception ex) {
            return 0;
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = this.diFurnace.getPowerScaled(52);
        this.func_73729_b(this.field_147003_i + 8, this.field_147009_r + 69 - i, 176, 52 - i, 16, i);
        int j = this.diFurnace.getRangeScaled(61);
        this.func_73729_b(this.field_147003_i + 62, this.field_147009_r + 59, 0, 166, j, 4);
        if (this.diFurnace.isOn) {
            this.func_73729_b(this.field_147003_i + 142, this.field_147009_r + 34, 176, 52, 18, 18);
        }
        if (this.range.func_146206_l()) {
            this.func_73729_b(this.field_147003_i + 61, this.field_147009_r + 34, 176, 70, 36, 18);
        }
        this.range.func_146194_f();
    }

    protected void func_73869_a(char character, int key) {
        super.func_73869_a(character, key);
        this.range.func_146201_a(character, key);
    }
}

