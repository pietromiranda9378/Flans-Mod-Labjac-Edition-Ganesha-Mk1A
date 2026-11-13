/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketRemoteDroneAction
extends PacketBase {
    private int entityId;
    private long uuidMost;
    private long uuidLeast;
    private int key;
    private int sequence;

    public PacketRemoteDroneAction() {
    }

    public PacketRemoteDroneAction(int entityId, UUID id, int key, int sequence) {
        this.entityId = entityId;
        this.uuidMost = id.getMostSignificantBits();
        this.uuidLeast = id.getLeastSignificantBits();
        this.key = key;
        this.sequence = sequence;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        data.writeLong(this.uuidMost);
        data.writeLong(this.uuidLeast);
        data.writeByte(this.key);
        data.writeInt(this.sequence);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        this.uuidMost = data.readLong();
        this.uuidLeast = data.readLong();
        this.key = data.readUnsignedByte();
        this.sequence = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        if (player == null || player.field_70170_p == null) {
            return;
        }
        Entity entity = player.field_70170_p.func_73045_a(this.entityId);
        if (!(entity instanceof EntityPlane)) {
            return;
        }
        UUID id = new UUID(this.uuidMost, this.uuidLeast);
        EntityPlane plane = (EntityPlane)entity;
        if (!id.equals(plane.getPersistentID()) || !plane.isRemoteControlledBy((EntityPlayer)player)) {
            return;
        }
        plane.handleRemoteDroneAction((EntityPlayer)player, this.key, this.sequence);
    }

    @Override
    public void handleClientSide(EntityPlayer player) {
        FlansMod.log("Incorrect packet received on client side (PacketRemoteDroneAction)");
    }
}

