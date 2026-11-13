/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketSeatMountConfirm
extends PacketBase {
    private int seatId;
    private int driveableId;

    public PacketSeatMountConfirm() {
    }

    public PacketSeatMountConfirm(int seatId, int driveableId) {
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
        EntitySeat seat;
        Entity riding = player.field_70154_o;
        if (riding instanceof EntitySeat && (seat = (EntitySeat)riding).func_145782_y() == this.seatId && seat.driveable != null && seat.driveable.func_145782_y() == this.driveableId && seat.field_70153_n == player) {
            if (seat.driver && seat.driveable instanceof EntityPlane) {
                ((EntityPlane)seat.driveable).restoreFlightAfterSeatRecovery();
            }
            seat.driveable.seatKickEmergencyMode = 0;
            seat.driveable.seatKickEmergencyTicks = 0;
            seat.driveable.seatKickEmergencyAttempts = 0;
            seat.driveable.seatKickEmergencyPlayer = "";
            seat.driveable.seatKickEmergencySeatId = -1;
            seat.driveable.seatKickEmergencyStarted = 0L;
            FlansMod.log("SERVER seatkick remount confirmed. player=" + player.func_70005_c_() + " seat=" + this.seatId + " driveable=" + this.driveableId);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
    }
}

