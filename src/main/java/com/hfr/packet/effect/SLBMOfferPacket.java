/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 */
package com.hfr.packet.effect;

import com.hfr.handler.SLBMHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class SLBMOfferPacket
implements IMessage {
    int type;
    int warhead;

    public SLBMOfferPacket() {
    }

    public SLBMOfferPacket(int type, int warhead) {
        this.type = type;
        this.warhead = warhead;
    }

    public void fromBytes(ByteBuf buf) {
        this.type = buf.readInt();
        this.warhead = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.type);
        buf.writeInt(this.warhead);
    }

    public static class Handler
    implements IMessageHandler<SLBMOfferPacket, IMessage> {
        public IMessage onMessage(SLBMOfferPacket m, MessageContext ctx) {
            SLBMHandler.flight = m.type;
            SLBMHandler.warhead = m.warhead;
            return null;
        }
    }
}

