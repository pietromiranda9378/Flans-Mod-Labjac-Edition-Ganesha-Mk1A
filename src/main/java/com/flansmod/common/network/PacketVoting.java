/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.gui.teams.GuiVoting;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TeamsRound;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketVoting
extends PacketBase {
    @SideOnly(value=Side.CLIENT)
    public ClientTeamsRound[] clientOptions;
    public TeamsRound[] options;
    public int[] numVotes;
    public int timeLeft;

    public PacketVoting() {
    }

    public PacketVoting(TeamsManager tm) {
        this.options = tm.voteOptions;
        this.numVotes = new int[this.options.length];
        for (PlayerData data : PlayerHandler.serverSideData.values()) {
            if (data.vote <= 0) continue;
            int n = data.vote - 1;
            this.numVotes[n] = this.numVotes[n] + 1;
        }
        this.timeLeft = tm.interRoundTimeLeft;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeByte(this.options.length);
        for (int i = 0; i < this.options.length; ++i) {
            this.writeUTF(data, this.options[i].gametype.shortName);
            this.writeUTF(data, this.options[i].map.name);
            this.writeUTF(data, this.options[i].teams[0].textColour + this.options[i].teams[0].name);
            this.writeUTF(data, this.options[i].teams[1].textColour + this.options[i].teams[1].name);
            data.writeByte(this.numVotes[i]);
        }
        data.writeInt(this.timeLeft);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        int numOptions = data.readByte();
        this.clientOptions = new ClientTeamsRound[numOptions];
        this.numVotes = new int[numOptions];
        for (int i = 0; i < numOptions; ++i) {
            this.clientOptions[i] = new ClientTeamsRound(this.readUTF(data), this.readUTF(data), this.readUTF(data), this.readUTF(data));
            this.numVotes[i] = data.readByte();
        }
        this.timeLeft = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Received vote info packet on server. Rejecting.");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (!(Minecraft.func_71410_x().field_71462_r instanceof GuiVoting)) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiVoting(this));
        } else {
            GuiVoting.packet = this;
        }
    }

    public class ClientTeamsRound {
        public String mapName;
        public String gametype;
        public String[] teamNames;

        public ClientTeamsRound(String s, String s1, String s2, String s3) {
            this.gametype = s;
            this.mapName = s1;
            this.teamNames = new String[2];
            this.teamNames[0] = s2;
            this.teamNames[1] = s3;
        }
    }
}

