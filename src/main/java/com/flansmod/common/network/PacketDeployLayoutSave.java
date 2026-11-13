/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.DeployLayoutEntry;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TeamsMap;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

public class PacketDeployLayoutSave
extends PacketBase {
    public String mapShortName;
    public List<DeployLayoutEntry> entries = new ArrayList<DeployLayoutEntry>();
    public float imageMinU = 0.0f;
    public float imageMinV = 0.0f;
    public float imageMaxU = 1.0f;
    public float imageMaxV = 1.0f;

    public PacketDeployLayoutSave() {
    }

    public PacketDeployLayoutSave(String mapShortName, List<DeployLayoutEntry> entries, float imageMinU, float imageMinV, float imageMaxU, float imageMaxV) {
        this.mapShortName = mapShortName;
        if (entries != null) {
            this.entries.addAll(entries);
        }
        this.imageMinU = imageMinU;
        this.imageMinV = imageMinV;
        this.imageMaxU = imageMaxU;
        this.imageMaxV = imageMaxV;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.writeUTF(data, this.mapShortName == null ? "" : this.mapShortName);
        data.writeFloat(this.imageMinU);
        data.writeFloat(this.imageMinV);
        data.writeFloat(this.imageMaxU);
        data.writeFloat(this.imageMaxV);
        data.writeInt(this.entries.size());
        for (DeployLayoutEntry entry : this.entries) {
            this.writeUTF(data, entry.key);
            data.writeFloat(entry.x);
            data.writeFloat(entry.y);
        }
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.mapShortName = this.readUTF(data);
        this.imageMinU = data.readFloat();
        this.imageMinV = data.readFloat();
        this.imageMaxU = data.readFloat();
        this.imageMaxV = data.readFloat();
        this.entries.clear();
        int count = Math.min(64, data.readInt());
        for (int i = 0; i < count; ++i) {
            this.entries.add(new DeployLayoutEntry(this.readUTF(data), data.readFloat(), data.readFloat()));
        }
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        if (!MinecraftServer.func_71276_C().func_71203_ab().func_152596_g(playerEntity.func_146103_bH())) {
            return;
        }
        TeamsManager manager = TeamsManager.getInstance();
        if (manager == null || manager.maps == null) {
            return;
        }
        TeamsMap map = manager.maps.get(this.mapShortName);
        if (map == null) {
            return;
        }
        map.replaceDeployLayout(this.entries);
        map.setDeployImageUVs(this.imageMinU, this.imageMinV, this.imageMaxU, this.imageMaxV);
        FlansMod.getPacketHandler().sendToAll(new PacketTeamInfo());
        FlansMod.log(playerEntity.func_70005_c_() + " updated deploy layout for map " + map.shortName);
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
    }
}

