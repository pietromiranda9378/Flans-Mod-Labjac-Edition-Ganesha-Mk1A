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

import com.flansmod.common.network.PacketBase;
import com.flansmod.common.teams.GameTypeAssault;
import com.flansmod.common.teams.GameTypeConquest;
import com.flansmod.common.teams.TeamsManager;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

public class PacketConquestSpawnSelect
extends PacketBase {
    public int baseID;

    public PacketConquestSpawnSelect() {
    }

    public PacketConquestSpawnSelect(int baseID) {
        this.baseID = baseID;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.baseID);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.baseID = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        if (TeamsManager.getInstance().currentRound == null) {
            return;
        }
        if (TeamsManager.getInstance().currentRound.gametype instanceof GameTypeConquest) {
            ((GameTypeConquest)TeamsManager.getInstance().currentRound.gametype).setPreferredSpawn(playerEntity, this.baseID);
        } else if (TeamsManager.getInstance().currentRound.gametype instanceof GameTypeAssault) {
            ((GameTypeAssault)TeamsManager.getInstance().currentRound.gametype).setPreferredSpawn(playerEntity, this.baseID);
        } else {
            return;
        }
        if (playerEntity.field_70128_L || playerEntity.func_110143_aJ() <= 0.0f) {
            EntityPlayerMP respawnedPlayer;
            TeamsManager.getInstance().preparePlayerRespawn(playerEntity);
            respawnedPlayer.field_71135_a.field_147369_b = respawnedPlayer = MinecraftServer.func_71276_C().func_71203_ab().func_72368_a(playerEntity, playerEntity.field_71093_bK, false);
        }
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
    }
}

