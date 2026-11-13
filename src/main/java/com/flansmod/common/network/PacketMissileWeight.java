/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.network;

import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketMissileWeight
extends PacketBase {
    public int entityid;
    public ItemStack ammo;
    public int bodyfat = 0;

    public PacketMissileWeight() {
    }

    public PacketMissileWeight(int entityid, int bodyfat) {
        this.entityid = entityid;
        this.bodyfat = bodyfat;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityid);
        data.writeInt(this.bodyfat);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityid = data.readInt();
        this.bodyfat = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        EntityDriveable v;
        Entity e = playerEntity.field_70170_p.func_73045_a(this.entityid);
        if (e != null && e instanceof EntityDriveable && (v = (EntityDriveable)e) instanceof EntityPlane) {
            DriveableData dd = v.getDriveableData();
            dd.addedWeight = this.bodyfat;
        }
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        Entity e = clientPlayer.field_70170_p.func_73045_a(this.entityid);
        if (e != null && e instanceof EntityDriveable && e instanceof EntityPlane) {
            DriveableData dd = ((EntityDriveable)e).getDriveableData();
            dd.addedWeight = this.bodyfat;
        }
    }
}

