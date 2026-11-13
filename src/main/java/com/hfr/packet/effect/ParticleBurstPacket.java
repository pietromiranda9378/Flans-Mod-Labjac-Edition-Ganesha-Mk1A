/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 */
package com.hfr.packet.effect;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;

public class ParticleBurstPacket
implements IMessage {
    int x;
    int y;
    int z;
    int block;
    int meta;

    public ParticleBurstPacket() {
    }

    public ParticleBurstPacket(int x, int y, int z, int block, int meta) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.block = block;
        this.meta = meta;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.block = buf.readInt();
        this.meta = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.block);
        buf.writeInt(this.meta);
    }

    public static class Handler
    implements IMessageHandler<ParticleBurstPacket, IMessage> {
        public IMessage onMessage(ParticleBurstPacket m, MessageContext ctx) {
            Minecraft.func_71410_x().field_71452_i.func_147215_a(m.x, m.y, m.z, Block.func_149729_e((int)m.block), m.meta);
            return null;
        }
    }
}

