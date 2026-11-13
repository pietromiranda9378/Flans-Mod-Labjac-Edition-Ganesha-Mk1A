/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketHitMarker
extends PacketBase {
    public int penAmount = 0;
    public boolean headshot = false;
    public boolean explosionHit = false;

    public PacketHitMarker() {
    }

    public PacketHitMarker(boolean head, int pen, boolean explosion) {
        this.headshot = head;
        this.penAmount = pen;
        this.explosionHit = explosion;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.headshot);
        data.writeInt(this.penAmount);
        data.writeBoolean(this.explosionHit);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.headshot = data.readBoolean();
        this.penAmount = data.readInt();
        this.explosionHit = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Received unexpected PacketHitMarker on server.");
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansModClient.hitMarker = true;
        FlansModClient.hitMarkerPenAmount = this.penAmount;
        FlansModClient.hitMarkerHeadshot = this.headshot;
        FlansModClient.hitMarkerExplosion = this.explosionHit;
    }
}

