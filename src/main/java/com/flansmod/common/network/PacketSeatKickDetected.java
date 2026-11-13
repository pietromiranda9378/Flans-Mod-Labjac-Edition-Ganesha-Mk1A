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
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketForceSeatMount;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketSeatKickDetected
extends PacketBase {
    private int clientSeatId;
    private int clientDriveableId;

    public PacketSeatKickDetected() {
    }

    public PacketSeatKickDetected(int seatId, int driveableId) {
        this.clientSeatId = seatId;
        this.clientDriveableId = driveableId;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.clientSeatId);
        data.writeInt(this.clientDriveableId);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.clientSeatId = data.readInt();
        this.clientDriveableId = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        Entity riding = player.field_70154_o;
        if (riding instanceof EntitySeat) {
            boolean valid;
            EntitySeat seat = (EntitySeat)riding;
            boolean bl = valid = seat.field_70153_n == player && seat.driveable != null && !seat.driveable.field_70128_L && !seat.driveable.legitimateDeathInProgress;
            if (valid) {
                if (seat.driveable.seatKickEmergencyMode == 3) {
                    FlansMod.log("Ignoring seatkick report; driveable already in emergency mode 3. player=" + player.func_70005_c_() + " driveable=" + seat.driveable.func_145782_y());
                    return;
                }
                long now = System.currentTimeMillis();
                if (seat.driveable.seatKickFirstConfirmedTime == 0L || now - seat.driveable.seatKickFirstConfirmedTime > 15000L) {
                    seat.driveable.seatKickFirstConfirmedTime = now;
                    seat.driveable.seatKickConfirmedEvents = 0;
                }
                ++seat.driveable.seatKickConfirmedEvents;
                if (seat.driveable.seatKickEmergencyMode != 2) {
                    seat.driveable.seatKickEmergencyMode = 2;
                    seat.driveable.seatKickEmergencyTicks = 0;
                    seat.driveable.seatKickEmergencyAttempts = 0;
                    seat.driveable.seatKickEmergencyPlayer = player.func_70005_c_();
                    seat.driveable.seatKickEmergencySeatId = seat.func_145782_y();
                    seat.driveable.seatKickEmergencyStarted = System.currentTimeMillis();
                }
                FlansMod.log("SERVER CONFIRMED SEATKICK. player=" + player.func_70005_c_() + " clientSeat=" + this.clientSeatId + " clientDriveable=" + this.clientDriveableId + " serverSeat=" + seat.func_145782_y() + " serverDriveable=" + seat.driveable.func_145782_y());
                FlansMod.getPacketHandler().sendTo(new PacketForceSeatMount(seat.func_145782_y(), seat.driveable.func_145782_y()), player);
            } else {
                FlansMod.log("SERVER rejected seatkick report; mount invalid/dead. player=" + player.func_70005_c_() + " clientSeat=" + this.clientSeatId + " clientDriveable=" + this.clientDriveableId + " riding=" + riding);
            }
        } else {
            FlansMod.log("SERVER rejected seatkick report; player not riding seat. player=" + player.func_70005_c_() + " clientSeat=" + this.clientSeatId + " clientDriveable=" + this.clientDriveableId + " riding=" + riding);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
    }
}

