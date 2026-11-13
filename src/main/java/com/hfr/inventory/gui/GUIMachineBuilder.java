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
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.inventory.container.ContainerMachineBuilder;
import com.hfr.items.ModItems;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineBuilder
extends GuiContainer {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_builder.png");
    private TileEntityMachineBuilder diFurnace;
    private static int index = 0;

    public GUIMachineBuilder(InventoryPlayer invPlayer, TileEntityMachineBuilder tedf) {
        super((Container)new ContainerMachineBuilder(invPlayer, tedf));
        this.diFurnace = tedf;
        this.field_146999_f = 176;
        this.field_147000_g = 168;
    }

    protected void func_146979_b(int i, int j) {
        if (TileEntityMachineBuilder.offers.size() == 0) {
            return;
        }
        if (this.getSchematic(index) == null) {
            return;
        }
        TileEntityMachineBuilder.SchemOffer schem = this.getSchematic(index);
        String name = schem.name;
        String val = "Cost: " + schem.value;
        this.field_146289_q.func_78276_b(name, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(name) / 2, 21, 0x404040);
        this.field_146289_q.func_78276_b(val, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(val) / 2, 34, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 96 + 2, 0x404040);
    }

    protected void func_73864_a(int x, int y, int i) {
        super.func_73864_a(x, y, i);
        if (TileEntityMachineBuilder.offers.size() == 0) {
            return;
        }
        if (this.field_147003_i + 25 <= x && this.field_147003_i + 25 + 18 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            --index;
        }
        if (this.field_147003_i + 133 <= x && this.field_147003_i + 133 + 18 > x && this.field_147009_r + 17 < y && this.field_147009_r + 17 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            ++index;
        }
        if (this.field_147003_i + 61 <= x && this.field_147003_i + 61 + 18 > x && this.field_147009_r + 52 < y && this.field_147009_r + 52 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, this.getIndex(index), 0));
        }
        if (this.field_147003_i + 97 <= x && this.field_147003_i + 97 + 18 > x && this.field_147009_r + 52 < y && this.field_147009_r + 52 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.diFurnace.field_145851_c, this.diFurnace.field_145848_d, this.diFurnace.field_145849_e, this.getIndex(index), 1));
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        if (TileEntityMachineBuilder.offers.size() == 0) {
            return;
        }
        int cost = this.getSchematic((int)GUIMachineBuilder.index).value;
        ItemStack slot = this.diFurnace.slots[0];
        if (slot != null && slot.func_77973_b() == ModItems.wrench && slot.field_77994_a >= cost) {
            this.func_73729_b(this.field_147003_i + 97, this.field_147009_r + 52, 176, 0, 18, 18);
        }
    }

    private int getIndex(int i) {
        if ((i %= TileEntityMachineBuilder.offers.size()) < 0) {
            i = TileEntityMachineBuilder.offers.size() + i;
        }
        return i;
    }

    private TileEntityMachineBuilder.SchemOffer getSchematic(int i) {
        i = this.getIndex(i);
        return TileEntityMachineBuilder.offers.get(i);
    }
}

