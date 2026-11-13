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

import com.hfr.clowder.Clowder;
import com.hfr.inventory.container.ContainerFlag;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.clowder.TileEntityFlag;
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

public class GUIFlag
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_flag.png");
    private TileEntityFlag diFurnace;
    private long press;

    public GUIFlag(InventoryPlayer invPlayer, TileEntityFlag tedf) {
        super((Container)new ContainerFlag(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 168;
    }

    protected void func_146979_b(int x, int y) {
        String name = I18n.func_135052_a((String)this.diFurnace.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
        float prestige = this.diFurnace.prestige;
        float prestigeReq = this.diFurnace.prestigeReq;
        int color = 0xFF0000;
        if (prestigeReq <= prestige) {
            color = 32768;
        }
        this.field_146289_q.func_78276_b("Prestige: " + Clowder.round(prestige), 50, 34, 0x404040);
        this.field_146289_q.func_78276_b("Required: " + Clowder.round(prestigeReq), 50, 46, color);
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 18 >= y) {
            this.func_146283_a(Arrays.asList("Requires 3 prestige", "Claims land in a 10 chunk radius"), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 35 < y && this.field_147009_r + 35 + 18 >= y) {
            this.func_146283_a(Arrays.asList("Requires 2 prestige", "Claims land in a 5 chunk radius"), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 53 < y && this.field_147009_r + 53 + 18 >= y) {
            this.func_146283_a(Arrays.asList("Requires 1 prestige", "Claims land in a 1 chunk radius"), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 133 <= x && this.field_147003_i + 133 + 18 > x && this.field_147009_r + 52 < y && this.field_147009_r + 52 + 18 >= y) {
            if (this.diFurnace.height < 1.0f) {
                this.func_146283_a(Arrays.asList("Not claimed"), x - this.field_147003_i, y - this.field_147009_r);
            } else if (this.diFurnace.mode == 0) {
                this.func_146283_a(Arrays.asList("Not active"), x - this.field_147003_i, y - this.field_147009_r);
            } else {
                this.func_146283_a(Arrays.asList("Active"), x - this.field_147003_i, y - this.field_147009_r);
            }
        }
    }

    protected void func_73864_a(int x, int y, int i) {
        super.func_73864_a(x, y, i);
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 18 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 0));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 35 < y && this.field_147009_r + 35 + 18 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 1));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 53 < y && this.field_147009_r + 53 + 18 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, 0, 2));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int i = this.diFurnace.mode;
        if (i > 0) {
            this.func_73729_b(this.field_147003_i + 25, this.field_147009_r + 16 - 18 + 18 * i, 176, -18 + 18 * this.diFurnace.mode, 18, 18);
        }
        if (this.diFurnace.height < 1.0f) {
            this.func_73729_b(this.field_147003_i + 133, this.field_147009_r + 52, 176, 72, 18, 18);
        } else if (i > 0) {
            this.func_73729_b(this.field_147003_i + 133, this.field_147009_r + 52, 176, 108, 18, 18);
        } else {
            this.func_73729_b(this.field_147003_i + 133, this.field_147009_r + 52, 176, 90, 18, 18);
        }
        if (this.isPressed()) {
            this.func_73729_b(this.field_147003_i + 133, this.field_147009_r + 16, 176, 54, 18, 18);
        }
    }

    private boolean isPressed() {
        return this.press + 1000L >= System.currentTimeMillis();
    }
}

