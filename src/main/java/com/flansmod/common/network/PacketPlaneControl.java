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
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.network.PacketDriveableControl;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;

public class PacketPlaneControl
extends PacketDriveableControl {
    public boolean gear;
    public boolean doors;
    public boolean wings;
    public boolean flare;
    public boolean flaps;
    public boolean heliHoverMode;
    public float heliHoverTargetY;
    public float helicopterRotorPower;
    public int state;
    private static int clientPlaneSkipTicks = 0;
    private static Field planeFpsField;

    public PacketPlaneControl() {
    }

    public PacketPlaneControl(EntityDriveable driveable) {
        super(driveable);
        EntityPlane plane = (EntityPlane)driveable;
        this.gear = plane.varGear;
        this.doors = plane.varDoor;
        this.wings = plane.varWing;
        this.state = plane.anim.state;
        this.flaps = plane.varFlap;
        this.heliHoverMode = plane.heliHoverMode;
        this.heliHoverTargetY = plane.heliHoverTargetY;
        this.helicopterRotorPower = plane.getHelicopterRotorPower();
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        super.encodeInto(ctx, data);
        data.writeBoolean(this.gear);
        data.writeBoolean(this.doors);
        data.writeBoolean(this.wings);
        data.writeBoolean(this.flaps);
        data.writeBoolean(this.heliHoverMode);
        data.writeFloat(this.heliHoverTargetY);
        data.writeFloat(this.helicopterRotorPower);
        data.writeInt(this.state);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        super.decodeInto(ctx, data);
        this.gear = data.readBoolean();
        this.doors = data.readBoolean();
        this.wings = data.readBoolean();
        this.flaps = data.readBoolean();
        this.heliHoverMode = data.readBoolean();
        this.heliHoverTargetY = data.readFloat();
        this.helicopterRotorPower = data.readFloat();
        this.state = data.readInt();
    }

    @Override
    protected void updateDriveable(EntityDriveable driveable, boolean clientSide) {
        if (clientSide) {
            int currentFps = 60;
            int targetFloor = FlansMod.optimizationFpsFloor;
            try {
                if (planeFpsField == null) {
                    try {
                        planeFpsField = Minecraft.class.getDeclaredField("debugFPS");
                    }
                    catch (NoSuchFieldException e) {
                        planeFpsField = Minecraft.class.getDeclaredField("field_71470_ab");
                    }
                    planeFpsField.setAccessible(true);
                }
                currentFps = planeFpsField.getInt(Minecraft.func_71410_x());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (currentFps < targetFloor + 10) {
                if (++clientPlaneSkipTicks % 3 != 0) {
                    return;
                }
            } else {
                clientPlaneSkipTicks = 0;
            }
        }
        super.updateDriveable(driveable, clientSide);
        EntityPlane plane = (EntityPlane)driveable;
        plane.varDoor = this.doors;
        plane.varGear = this.gear;
        plane.varWing = this.wings;
        plane.varFlap = this.flaps;
        plane.heliHoverMode = this.heliHoverMode;
        plane.heliHoverTargetY = this.heliHoverTargetY;
        if (clientSide) {
            plane.applyHelicopterRotorPowerNetworkState(this.helicopterRotorPower);
        }
        plane.anim.state = this.state;
    }
}

