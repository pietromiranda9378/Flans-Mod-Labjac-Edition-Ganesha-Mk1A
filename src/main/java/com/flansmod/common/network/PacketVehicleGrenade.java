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

import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketVehicleGrenade
extends PacketBase {
    public int grenadeid;
    public String vehicleName;

    public PacketVehicleGrenade() {
    }

    public PacketVehicleGrenade(int grenadeid, String vehicleName) {
        this.grenadeid = grenadeid;
        this.vehicleName = vehicleName;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.grenadeid);
        this.writeUTF(data, this.vehicleName);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.grenadeid = data.readInt();
        this.vehicleName = this.readUTF(data);
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        Entity Grenade = null;
        Grenade = clientPlayer.field_70170_p.func_73045_a(this.grenadeid);
        if (Grenade != null && Grenade instanceof EntityGrenade) {
            ((EntityGrenade)Grenade).MasterVehicleClient = this.vehicleName;
        }
    }
}

