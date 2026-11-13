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

public class VRadarDestructorPacket
implements IMessage {
    boolean sufficient;

    public VRadarDestructorPacket() {
    }

    public VRadarDestructorPacket(boolean sufficient) {
        this.sufficient = sufficient;
    }

    public void fromBytes(ByteBuf buf) {
        this.sufficient = buf.readBoolean();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeBoolean(this.sufficient);
    }

    public static class Handler
    implements IMessageHandler<VRadarDestructorPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(VRadarDestructorPacket m, MessageContext ctx) {
            MainRegistry.proxy.clearBlips(m.sufficient, true, 0, 250);
            return null;
        }
    }
}

