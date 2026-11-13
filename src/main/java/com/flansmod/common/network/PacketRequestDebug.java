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

import com.flansmod.client.ProNavDebugTrailRenderer;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

public class PacketRequestDebug
extends PacketBase {
    private boolean debug;

    public PacketRequestDebug() {
    }

    public PacketRequestDebug(boolean debug) {
        this.debug = debug;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeByte(this.debug ? 1 : 0);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.debug = data.readByte() != 0;
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        boolean allowed = this.debug && MinecraftServer.func_71276_C().func_71203_ab().func_152596_g(playerEntity.func_146103_bH());
        playerEntity.getEntityData().func_74757_a("FlansDebug", allowed);
        FlansMod.packetHandler.sendTo(new PacketRequestDebug(allowed), playerEntity);
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansMod.DEBUG = this.debug;
        if (!this.debug) {
            ProNavDebugTrailRenderer.clearF10Trails();
        }
    }
}

