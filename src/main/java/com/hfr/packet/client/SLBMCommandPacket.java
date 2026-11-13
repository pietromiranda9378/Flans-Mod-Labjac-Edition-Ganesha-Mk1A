/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.hfr.packet.client;

import com.hfr.handler.SLBMHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class SLBMCommandPacket
implements IMessage {
    int xCoord;
    int zCoord;

    public SLBMCommandPacket() {
    }

    public SLBMCommandPacket(int xCoord, int zCoord) {
        this.xCoord = xCoord;
        this.zCoord = zCoord;
    }

    public void fromBytes(ByteBuf buf) {
        this.xCoord = buf.readInt();
        this.zCoord = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.xCoord);
        buf.writeInt(this.zCoord);
    }

    public static class Handler
    implements IMessageHandler<SLBMCommandPacket, IMessage> {
        public IMessage onMessage(SLBMCommandPacket m, MessageContext ctx) {
            EntityPlayerMP p = ctx.getServerHandler().field_147369_b;
            SLBMHandler.tryLaunch(p.field_70170_p, (EntityPlayer)p, m.xCoord, m.zCoord);
            return null;
        }
    }
}

