/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerFoundry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.machine.TileEntityFoundry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIFoundry
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/nuMachines/gui_caster.png");
    private TileEntityFoundry foundry;

    public GUIFoundry(InventoryPlayer invPlayer, TileEntityFoundry tedf) {
        super((Container)new ContainerFoundry(invPlayer, tedf));
        this.foundry = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    protected void func_73864_a(int x, int y, int i) {
        super.func_73864_a(x, y, i);
        if (this.field_147003_i + 108 <= x && this.field_147003_i + 108 + 6 > x && this.field_147009_r + 21 < y && this.field_147009_r + 21 + 8 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.foundry.field_145851_c, this.foundry.field_145848_d, this.foundry.field_145849_e, 0, 0));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
        if (this.field_147003_i + 134 <= x && this.field_147003_i + 134 + 6 > x && this.field_147009_r + 21 < y && this.field_147009_r + 21 + 8 >= y) {
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.foundry.field_145851_c, this.foundry.field_145848_d, this.foundry.field_145849_e, 0, 1));
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
        }
    }

    protected void func_146979_b(int x, int y) {
        String name = this.foundry.func_145818_k_() ? this.foundry.func_145825_b() : I18n.func_135052_a((String)this.foundry.func_145825_b(), (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
        if (this.field_147003_i + 115 <= x && this.field_147003_i + 115 + 18 > x && this.field_147009_r + 16 < y && this.field_147009_r + 16 + 18 >= y) {
            String[] stringArray = new String[2];
            stringArray[0] = EnumChatFormatting.YELLOW + I18n.func_135052_a((String)(TileEntityFoundry.options.get(this.foundry.index).func_77658_a() + ".name"), (Object[])new Object[0]);
            stringArray[1] = "Costs " + TileEntityFoundry.recipes.get(TileEntityFoundry.options.get(this.foundry.index).func_77658_a());
            this.func_146283_a(Arrays.asList(stringArray), x - this.field_147003_i, y - this.field_147009_r);
        }
        if (this.field_147003_i + 26 <= x && this.field_147003_i + 52 + 18 > x && this.field_147009_r + 37 < y && this.field_147009_r + 37 + 12 >= y) {
            this.func_146283_a(Arrays.asList(this.foundry.steel + " Ingots"), x - this.field_147003_i, y - this.field_147009_r);
        }
        RenderHelper.func_74520_c();
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        int steel = this.foundry.getSteelScaled(52);
        this.func_73729_b(this.field_147003_i + 26, this.field_147009_r + 37, 176, 0, steel, 12);
        int heat = this.foundry.getHeatScaled(16);
        this.func_73729_b(this.field_147003_i + 38, this.field_147009_r + 69 - heat, 228, 16 - heat, 4, heat);
        int progress = this.foundry.getProgressScaled(48);
        this.func_73729_b(this.field_147003_i + 80, this.field_147009_r + 40, 176, 12, progress, 11);
        int i = this.foundry.index;
        this.func_73729_b(this.field_147003_i + 115, this.field_147009_r + 16, 18 * (i % 8), 166 + 18 * (i / 8), 18, 18);
    }
}

