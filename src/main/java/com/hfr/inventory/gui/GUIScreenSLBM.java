/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.entity.RenderItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.handler.SLBMHandler;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.SLBMCommandPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIScreenSLBM
extends GuiScreen {
    protected static final ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_slbm.png");
    private static final RenderItem itemRenderer = RenderItem.getInstance();
    protected int xSize;
    protected int ySize;
    protected int guiLeft;
    protected int guiTop;
    private final EntityPlayer player;
    private GuiTextField xCoord;
    private GuiTextField zCoord;

    public GUIScreenSLBM(EntityPlayer player) {
        this.player = player;
        this.xSize = 176;
        this.ySize = 86;
    }

    public void func_73863_a(int mouseX, int mouseY, float f) {
        this.func_146276_q_();
        this.drawGuiContainerBackgroundLayer(f, mouseX, mouseY);
        this.xCoord.func_146194_f();
        this.zCoord.func_146194_f();
        GL11.glDisable((int)2896);
        this.drawGuiContainerForegroundLayer(mouseX, mouseY);
        GL11.glEnable((int)2896);
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.xCoord = new GuiTextField(this.field_146289_q, this.guiLeft + 64, this.guiTop + 21, 50, 12);
        this.xCoord.func_146193_g(-1);
        this.xCoord.func_146204_h(-1);
        this.xCoord.func_146185_a(false);
        this.xCoord.func_146203_f(8);
        this.zCoord = new GuiTextField(this.field_146289_q, this.guiLeft + 64, this.guiTop + 57, 50, 12);
        this.zCoord.func_146193_g(-1);
        this.zCoord.func_146204_h(-1);
        this.zCoord.func_146185_a(false);
        this.zCoord.func_146203_f(8);
    }

    private void sendLaunch() {
        if (this.player.field_71071_by.func_146028_b(SLBMHandler.getMissileFromClient())) {
            try {
                Integer posX = Integer.valueOf(this.xCoord.func_146179_b());
                Integer posZ = Integer.valueOf(this.zCoord.func_146179_b());
                PacketDispatcher.wrapper.sendToServer((IMessage)new SLBMCommandPacket(posX, posZ));
                this.field_146297_k.field_71439_g.func_71053_j();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    protected void func_73864_a(int x, int y, int i) {
        if (this.guiLeft + 124 <= x && this.guiLeft + 124 + 18 > x && this.guiTop + 34 < y && this.guiTop + 34 + 18 >= y) {
            this.sendLaunch();
        }
        this.xCoord.func_146192_a(x, y, i);
        this.zCoord.func_146192_a(x, y, i);
    }

    protected void drawGuiContainerForegroundLayer(int i, int j) {
        GL11.glDisable((int)3042);
        GL11.glEnable((int)32826);
        RenderHelper.func_74520_c();
        itemRenderer.func_82406_b(this.field_146297_k.field_71466_p, this.field_146297_k.func_110434_K(), new ItemStack(SLBMHandler.getMissileFromClient()), this.guiLeft + 35, this.guiTop + 35);
        RenderHelper.func_74518_a();
        GL11.glDisable((int)32826);
    }

    protected void drawGuiContainerBackgroundLayer(float f, int i, int j) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        if (this.player.field_71071_by.func_146028_b(SLBMHandler.getMissileFromClient())) {
            this.func_73729_b(this.guiLeft + 34, this.guiTop + 34, 176, 18, 18, 18);
        }
    }

    protected void func_73869_a(char character, int key) {
        this.xCoord.func_146201_a(character, key);
        this.zCoord.func_146201_a(character, key);
        if (key == 1) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        if (key == 15) {
            if (this.xCoord.func_146206_l()) {
                this.zCoord.func_146195_b(true);
                this.xCoord.func_146195_b(false);
            } else if (this.zCoord.func_146206_l()) {
                this.zCoord.func_146195_b(false);
                this.xCoord.func_146195_b(false);
            } else {
                this.xCoord.func_146195_b(true);
                this.zCoord.func_146195_b(false);
            }
        }
        if (key == 28) {
            if (this.xCoord.func_146206_l() || this.zCoord.func_146206_l()) {
                this.zCoord.func_146195_b(false);
                this.xCoord.func_146195_b(false);
            } else {
                this.sendLaunch();
            }
        }
    }

    public boolean func_73868_f() {
        return false;
    }
}

