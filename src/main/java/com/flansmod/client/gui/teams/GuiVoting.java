/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketVoteCast;
import com.flansmod.common.network.PacketVoting;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GuiVoting
extends GuiScreen {
    public static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/vote.png");
    public static PacketVoting packet;
    public static int myVote;
    private int guiHeight;

    public GuiVoting(PacketVoting packet) {
        myVote = 0;
        GuiVoting.packet = packet;
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.guiHeight = 29 + GuiVoting.packet.clientOptions.length * 24;
        for (int i = 0; i < GuiVoting.packet.clientOptions.length; ++i) {
            this.field_146292_n.add(new GuiButton(i, this.field_146294_l / 2 + 128 - 50, this.field_146295_m / 2 - this.guiHeight / 2 + 24 + 24 * i, 40, 20, "Vote"));
        }
    }

    protected void func_146284_a(GuiButton button) {
        myVote = button.field_146127_k + 1;
        FlansMod.getPacketHandler().sendToServer(new PacketVoteCast(myVote));
    }

    public void func_73863_a(int i, int j, float f) {
        int p;
        ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d);
        int k = scaledresolution.func_78326_a();
        int l = scaledresolution.func_78328_b();
        FontRenderer fontrenderer = this.field_146297_k.field_71466_p;
        this.func_146276_q_();
        GL11.glEnable((int)3042);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        int m = k / 2 - 128;
        int n = l / 2 - this.guiHeight / 2;
        this.func_73729_b(m, n, 0, 0, 256, 22);
        for (p = 0; p < GuiVoting.packet.clientOptions.length; ++p) {
            this.func_73729_b(m, n + 22 + 24 * p, 0, 23, 256, 24);
        }
        this.func_73729_b(m, l / 2 + this.guiHeight / 2 - 6, 0, 73, 256, 7);
        this.func_73731_b(this.field_146289_q, "Vote for the Next Round", m + 8, n + 8, 0xFFFFFF);
        this.func_73731_b(this.field_146289_q, GuiVoting.packet.timeLeft / 20 + "", m + 256 - 20, n + 8, 0xFFFFFF);
        for (p = 0; p < GuiVoting.packet.clientOptions.length; ++p) {
            this.func_73731_b(this.field_146289_q, GuiVoting.packet.clientOptions[p].mapName, m + 10, n + 25 + 24 * p, 0xFFFFFF);
            this.func_73731_b(this.field_146289_q, GuiVoting.packet.clientOptions[p].gametype + " : \u00a7" + GuiVoting.packet.clientOptions[p].teamNames[0] + ", \u00a7" + GuiVoting.packet.clientOptions[p].teamNames[1], m + 10, n + 35 + 24 * p, 0xFFFFFF);
            this.func_73732_a(this.field_146289_q, (myVote == p + 1 ? "\u00a72" : "") + GuiVoting.packet.numVotes[p], m + 196, n + 31 + 24 * p, 0xFFFFFF);
        }
        super.func_73863_a(i, j, f);
    }

    public boolean func_73868_f() {
        return false;
    }

    static {
        myVote = 0;
    }
}

