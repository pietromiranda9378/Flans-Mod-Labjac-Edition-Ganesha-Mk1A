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

import com.hfr.main.MainRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class ExplosionSoundPacket
implements IMessage {
    int x;
    int y;
    int z;
    float pow;

    public ExplosionSoundPacket() {
    }

    public ExplosionSoundPacket(int x, int y, int z, float pow) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.pow = pow;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.pow = buf.readFloat();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeFloat(this.pow);
    }

    public static class Handler
    implements IMessageHandler<ExplosionSoundPacket, IMessage> {
        public IMessage onMessage(ExplosionSoundPacket m, MessageContext ctx) {
            MainRegistry.proxy.spawnEFX(m.x, m.y, m.z, m.pow);
            return null;
        }
    }
}

