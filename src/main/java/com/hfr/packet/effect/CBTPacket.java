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

import com.hfr.main.EventHandlerClient;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;

public class CBTPacket
implements IMessage {
    boolean fps;
    boolean tilt;
    boolean shader;

    public CBTPacket() {
    }

    public CBTPacket(boolean fps, boolean tilt, boolean shader) {
        this.fps = fps;
        this.tilt = tilt;
        this.shader = shader;
    }

    public void fromBytes(ByteBuf buf) {
        this.fps = buf.readBoolean();
        this.tilt = buf.readBoolean();
        this.shader = buf.readBoolean();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeBoolean(this.fps);
        buf.writeBoolean(this.tilt);
        buf.writeBoolean(this.shader);
    }

    public static class Handler
    implements IMessageHandler<CBTPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(CBTPacket m, MessageContext ctx) {
            EventHandlerClient.fps = m.fps;
            EventHandlerClient.tilt = m.tilt;
            EventHandlerClient.shader = m.shader;
            return null;
        }
    }
}

