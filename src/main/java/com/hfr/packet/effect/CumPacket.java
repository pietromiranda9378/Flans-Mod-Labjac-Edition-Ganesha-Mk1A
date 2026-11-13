/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 */
package com.hfr.packet.effect;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;

public class CumPacket
implements IMessage {
    String url;

    public CumPacket() {
    }

    public CumPacket(String url) {
        this.url = url;
    }

    public void fromBytes(ByteBuf buf) {
        this.url = ByteBufUtils.readUTF8String((ByteBuf)buf);
    }

    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.url);
    }

    public static class Handler
    implements IMessageHandler<CumPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(CumPacket m, MessageContext ctx) {
            MainRegistry.proxy.openURL(m.url);
            return null;
        }
    }
}

