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
 *  net.minecraft.server.MinecraftServer
 */
package com.flansmod.common.network;

import com.flansmod.client.gui.teams.GuiCapturePointEditor;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

public class PacketCapturePointEdit
extends PacketBase {
    public int baseID;
    public String pointName;
    public String symbol;
    public int captureRadius;
    public String[] maps;
    public int mapID;

    public PacketCapturePointEdit() {
    }

    public PacketCapturePointEdit(int baseID, String pointName, char symbol, int captureRadius, String[] maps, int mapID) {
        this.baseID = baseID;
        this.pointName = pointName;
        this.symbol = String.valueOf(symbol);
        this.captureRadius = captureRadius;
        this.maps = maps;
        this.mapID = mapID;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.baseID);
        this.writeUTF(data, this.pointName);
        this.writeUTF(data, this.symbol);
        data.writeInt(this.captureRadius);
        data.writeInt(this.maps.length);
        for (String map : this.maps) {
            this.writeUTF(data, map);
        }
        data.writeInt(this.mapID);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.baseID = data.readInt();
        this.pointName = this.readUTF(data);
        this.symbol = this.readUTF(data);
        this.captureRadius = data.readInt();
        int mapsLength = data.readInt();
        this.maps = new String[mapsLength];
        for (int i = 0; i < mapsLength; ++i) {
            this.maps[i] = this.readUTF(data);
        }
        this.mapID = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        if (!MinecraftServer.func_71276_C().func_71203_ab().func_152596_g(player.func_146103_bH())) {
            return;
        }
        ITeamBase base = TeamsManager.getInstance().getBase(this.baseID);
        if (!(base instanceof TileEntityCapturePoint)) {
            return;
        }
        TileEntityCapturePoint point = (TileEntityCapturePoint)base;
        point.setName(this.pointName);
        point.setSymbol(this.symbol == null || this.symbol.length() == 0 ? (char)'A' : this.symbol.charAt(0));
        point.setCaptureRadius(this.captureRadius);
        if (this.mapID >= 0 && this.mapID < this.maps.length) {
            point.setMapFirstTime(TeamsManager.getInstance().getMapFromFullName(this.maps[this.mapID]));
        }
        point.markSettingsChanged();
        FlansMod.log(player.func_70005_c_() + " modified capture point " + this.baseID);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiCapturePointEditor(this));
    }
}

