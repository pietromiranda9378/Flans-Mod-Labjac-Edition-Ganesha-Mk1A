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

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketRepairDriveable
extends PacketBase {
    public String shortName;
    public int driveableEntityId = -1;

    public PacketRepairDriveable() {
    }

    public PacketRepairDriveable(EnumDriveablePart part) {
        this.shortName = part.getShortName();
    }

    public PacketRepairDriveable(EnumDriveablePart part, int entityId) {
        this.shortName = part.getShortName();
        this.driveableEntityId = entityId;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.writeUTF(data, this.shortName);
        data.writeInt(this.driveableEntityId);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.shortName = this.readUTF(data);
        this.driveableEntityId = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        EntityPlane plane;
        EnumDriveablePart part = EnumDriveablePart.getPart(this.shortName);
        EntityDriveable driveable = null;
        if (playerEntity.field_70154_o instanceof EntitySeat) {
            driveable = ((EntitySeat)playerEntity.field_70154_o).driveable;
        } else if (this.driveableEntityId >= 0 && playerEntity.field_70170_p.func_73045_a(this.driveableEntityId) instanceof EntityPlane && (plane = (EntityPlane)playerEntity.field_70170_p.func_73045_a(this.driveableEntityId)).isRemoteControlledBy((EntityPlayer)playerEntity)) {
            driveable = plane;
        }
        if (driveable == null || part == null || driveable.getDriveableData() == null) {
            return;
        }
        DriveablePart driveablePart = driveable.getDriveableData().parts.get((Object)part);
        if (driveablePart != null) {
            FlansMod.proxy.repairDriveable((EntityPlayer)playerEntity, driveable, driveablePart);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansMod.log("Received driveable repair packet on client side. Skipping.");
    }
}

