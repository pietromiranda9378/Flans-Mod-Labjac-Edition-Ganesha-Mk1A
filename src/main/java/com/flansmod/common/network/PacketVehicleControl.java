/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.Minecraft
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.network.PacketDriveableControl;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;

public class PacketVehicleControl
extends PacketDriveableControl {
    public boolean doors;
    public String seatBelt;
    private static int clientPacketSkipTicks = 0;
    private static Field packetFpsField;

    public PacketVehicleControl() {
    }

    public PacketVehicleControl(EntityDriveable driveable) {
        super(driveable);
        EntityVehicle vehicle = (EntityVehicle)driveable;
        this.doors = vehicle.varDoor;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        super.encodeInto(ctx, data);
        data.writeBoolean(this.doors);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        super.decodeInto(ctx, data);
        this.doors = data.readBoolean();
    }

    @Override
    protected void updateDriveable(EntityDriveable driveable, boolean clientSide) {
        if (clientSide) {
            int currentFps = 60;
            int targetFloor = FlansMod.optimizationFpsFloor;
            try {
                if (packetFpsField == null) {
                    try {
                        packetFpsField = Minecraft.class.getDeclaredField("debugFPS");
                    }
                    catch (NoSuchFieldException e) {
                        packetFpsField = Minecraft.class.getDeclaredField("field_71470_ab");
                    }
                    packetFpsField.setAccessible(true);
                }
                currentFps = packetFpsField.getInt(Minecraft.func_71410_x());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (currentFps < targetFloor + 10) {
                if (++clientPacketSkipTicks % 10 != 0) {
                    return;
                }
            } else {
                clientPacketSkipTicks = 0;
            }
        }
        super.updateDriveable(driveable, clientSide);
        EntityVehicle vehicle = (EntityVehicle)driveable;
        vehicle.varDoor = this.doors;
    }
}

