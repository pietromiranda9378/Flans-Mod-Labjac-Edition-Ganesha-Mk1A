/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.TickHandlerClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketForceSeatMount
extends PacketBase {
    private int seatId;
    private int driveableId;

    public PacketForceSeatMount() {
    }

    public PacketForceSeatMount(int seatId, int driveableId) {
        this.seatId = seatId;
        this.driveableId = driveableId;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.seatId);
        data.writeInt(this.driveableId);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.seatId = data.readInt();
        this.driveableId = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        TickHandlerClient.pendingForceSeatId = this.seatId;
        TickHandlerClient.pendingForceDriveableId = this.driveableId;
        TickHandlerClient.pendingForceMountTime = System.currentTimeMillis();
        FlansMod.log("CLIENT received force seat mount. seat=" + this.seatId + " driveable=" + this.driveableId);
    }
}

