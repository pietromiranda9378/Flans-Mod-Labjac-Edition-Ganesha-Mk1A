/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 */
package com.hfr.packet.effect;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;

public class VRadarPacket
implements IMessage {
    float x;
    float y;
    float z;
    float posX;
    float posZ;
    float Distance;

    public VRadarPacket() {
    }

    public VRadarPacket(float x, float y, float z, float posX, float posZ, float Distance) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.posX = posX;
        this.posZ = posZ;
        this.Distance = Distance;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readFloat();
        this.y = buf.readFloat();
        this.z = buf.readFloat();
        this.posX = buf.readFloat();
        this.posZ = buf.readFloat();
        this.Distance = buf.readFloat();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeFloat(this.x);
        buf.writeFloat(this.y);
        buf.writeFloat(this.z);
        buf.writeFloat(this.posX);
        buf.writeFloat(this.posZ);
        buf.writeFloat(this.Distance);
    }

    public static class Handler
    implements IMessageHandler<VRadarPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(VRadarPacket m, MessageContext ctx) {
            MainRegistry.proxy.addBlip(m.x, m.y, m.z, m.posX, m.posZ, 0, m.Distance);
            return null;
        }
    }
}

