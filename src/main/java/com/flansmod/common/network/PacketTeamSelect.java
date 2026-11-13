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

import com.flansmod.client.gui.teams.GuiTeamSelect;
import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketTeamSelect
extends PacketBase {
    public boolean selectionPacket = false;
    public String selection;
    public boolean classChoicesPacket = false;
    public Team[] teams;
    public PlayerClass[] playerClasses;
    public int playerLvl;
    public int playerPrestige;
    public boolean info = false;

    public PacketTeamSelect() {
    }

    public PacketTeamSelect(Team[] t, boolean i) {
        this.selectionPacket = false;
        this.classChoicesPacket = false;
        this.teams = t;
        this.info = i;
    }

    public PacketTeamSelect(Team[] t) {
        this(t, false);
    }

    public PacketTeamSelect(PlayerClass[] c, int lvl, int prestige) {
        this.selectionPacket = false;
        this.classChoicesPacket = true;
        this.playerClasses = c;
        this.playerLvl = lvl;
        this.playerPrestige = prestige;
    }

    public PacketTeamSelect(String shortName, boolean classPacket) {
        this.selectionPacket = true;
        this.classChoicesPacket = classPacket;
        this.selection = shortName;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.selectionPacket);
        data.writeBoolean(this.classChoicesPacket);
        data.writeBoolean(this.info);
        data.writeInt(this.playerLvl);
        data.writeInt(this.playerPrestige);
        if (this.selectionPacket) {
            this.writeUTF(data, this.selection);
        } else if (this.classChoicesPacket) {
            data.writeByte(this.playerClasses.length);
            for (PlayerClass playerClass : this.playerClasses) {
                this.writeUTF(data, playerClass.shortName);
            }
        } else {
            data.writeByte(this.teams.length);
            for (Team team : this.teams) {
                this.writeUTF(data, team == null ? "null" : team.shortName);
            }
        }
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.selectionPacket = data.readBoolean();
        this.classChoicesPacket = data.readBoolean();
        this.info = data.readBoolean();
        this.playerLvl = data.readInt();
        this.playerPrestige = data.readInt();
        if (this.selectionPacket) {
            this.selection = this.readUTF(data);
        } else if (this.classChoicesPacket) {
            int numClasses = data.readByte();
            this.playerClasses = new PlayerClass[numClasses];
            for (int i = 0; i < numClasses; ++i) {
                this.playerClasses[i] = PlayerClass.getClass(this.readUTF(data));
            }
        } else {
            int numTeams = data.readByte();
            this.teams = new Team[numTeams];
            for (int i = 0; i < numTeams; ++i) {
                this.teams[i] = Team.getTeam(this.readUTF(data));
            }
        }
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        if (!this.selectionPacket) {
            FlansMod.log("Class / Team listing packet received on server. Rejecting.");
            return;
        }
        if (this.classChoicesPacket) {
            TeamsManager.getInstance().playerSelectedClass(playerEntity, this.selection);
        } else {
            TeamsManager.getInstance().playerSelectedTeam(playerEntity, this.selection);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (this.selectionPacket) {
            FlansMod.log("Class / Team selection packet received on client. Rejecting.");
            return;
        }
        if (this.classChoicesPacket) {
            ClientTeamsData.UpdateClassChoices(this.playerClasses, this.playerLvl, this.playerPrestige);
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiTeamSelect(this.playerClasses));
        } else if (this.info) {
            ClientTeamsData.UpdateTeamChoices(this.teams);
            GuiTeamSelect.teamChoices = this.teams;
        } else {
            ClientTeamsData.UpdateTeamChoices(this.teams);
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiTeamSelect(this.teams));
        }
    }
}

