/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.inventory.gui;

import com.hfr.blocks.machine.MachineMarket;
import com.hfr.data.MarketData;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.client.AuxButtonPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GUIMachineMarket
extends GuiScreen {
    public static ResourceLocation texture = new ResourceLocation("hfr:textures/gui/gui_shop.png");
    private final EntityPlayer player;
    protected int guiLeft;
    protected int guiTop;
    protected int xSize = 176;
    protected int ySize = 194;
    public static List<MarketData.Offer> offers = new ArrayList<MarketData.Offer>();
    int page;
    MachineMarket.TileEntityMarket market;
    ItemStack last = null;

    public GUIMachineMarket(EntityPlayer player, MachineMarket.TileEntityMarket market) {
        this.market = market;
        this.player = player;
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        this.page = 1;
    }

    protected void func_73864_a(int x, int y, int i) {
        if (this.guiLeft + 25 <= x && this.guiLeft + 25 + 18 > x && this.guiTop + 7 < y && this.guiTop + 7 + 18 >= y) {
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
            if (this.page > 1) {
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
                --this.page;
            }
            return;
        }
        if (this.guiLeft + 113 + 18 <= x && this.guiLeft + 113 + 36 > x && this.guiTop + 7 < y && this.guiTop + 7 + 18 >= y) {
            if (this.page < this.pagecount()) {
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)new ResourceLocation("gui.button.press"), (float)1.0f));
                ++this.page;
            }
            return;
        }
        for (int j = 0; j < 6; ++j) {
            if (this.guiLeft + 133 > x || this.guiLeft + 133 + 18 <= x || this.guiTop + 34 + 27 * j >= y || this.guiTop + 34 + 27 * j + 18 < y) continue;
            ItemStack[] offer = this.getOffer(j);
            if (offer != null) {
                PacketDispatcher.wrapper.sendToServer((IMessage)new AuxButtonPacket(this.market.field_145851_c, this.market.field_145848_d, this.market.field_145849_e, (this.page - 1) * 6 + j, 999));
            }
            return;
        }
    }

    public ItemStack[] getOffer(int index) {
        int i = (this.page - 1) * 6 + index;
        if (i < offers.size()) {
            ItemStack[] offer = GUIMachineMarket.offers.get((int)i).offer;
            return offer;
        }
        return null;
    }

    public void func_73863_a(int mouseX, int mouseY, float f) {
        this.func_146276_q_();
        this.drawGuiContainerBackgroundLayer(f, mouseX, mouseY);
        GL11.glDisable((int)2896);
        this.drawGuiContainerForegroundLayer(mouseX, mouseY);
        GL11.glEnable((int)2896);
        if (this.market == null || this.market.func_145837_r()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
    }

    protected void drawGuiContainerForegroundLayer(int i, int j) {
        String s = MachineMarket.name + " " + this.page + "/" + this.pagecount();
        this.field_146289_q.func_78276_b(s, this.guiLeft + this.xSize / 2 - this.field_146289_q.func_78256_a(s) / 2, this.guiTop + 10, 0x404040);
        for (int k = 0; k < 6; ++k) {
            ItemStack[] offer = this.getOffer(k);
            if (offer == null) continue;
            int index = offers.indexOf(offer);
            this.field_146289_q.func_78276_b("#" + k, this.guiLeft + 6, this.guiTop + 40 + 27 * k, 0x404040);
        }
        if (this.last != null) {
            this.func_146285_a(this.last, i, j);
        }
    }

    protected void drawGuiContainerBackgroundLayer(float f, int x, int y) {
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        this.last = null;
        int short1 = 240;
        int short2 = 240;
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)((float)short1 / 1.0f), (float)((float)short2 / 1.0f));
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        for (int k = 0; k < 6; ++k) {
            ItemStack[] offer = this.getOffer(k);
            if (offer == null) continue;
            for (int l = 1; l < 4; ++l) {
                if (offer[l] == null) continue;
                int posX = this.guiLeft + 8 + 18 * l;
                int posY = this.guiTop + 35 + 27 * k;
                if (posX < x && posX + 16 > x && posY < y && posY + 16 > y) {
                    this.last = offer[l];
                }
                RenderHelper.func_74518_a();
                field_146296_j.func_82406_b(this.field_146289_q, this.field_146297_k.func_110434_K(), offer[l], posX, posY);
                field_146296_j.func_77021_b(this.field_146289_q, this.field_146297_k.func_110434_K(), offer[l], posX, posY);
            }
            int posX = this.guiLeft + 98;
            int posY = this.guiTop + 35 + 27 * k;
            RenderHelper.func_74518_a();
            field_146296_j.func_82406_b(this.field_146289_q, this.field_146297_k.func_110434_K(), offer[0], posX, posY);
            field_146296_j.func_77021_b(this.field_146289_q, this.field_146297_k.func_110434_K(), offer[0], posX, posY);
            if (posX >= x || posX + 16 <= x || posY >= y || posY + 16 <= y) continue;
            this.last = offer[0];
        }
    }

    public int pagecount() {
        return (int)Math.ceil((double)offers.size() / 6.0);
    }

    protected void func_73869_a(char p_73869_1_, int p_73869_2_) {
        if (p_73869_2_ == 1 || p_73869_2_ == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
    }

    public boolean func_73868_f() {
        return false;
    }
}

