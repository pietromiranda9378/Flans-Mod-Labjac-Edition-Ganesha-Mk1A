/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  net.minecraft.client.Minecraft
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.PacketBuffer
 */
package com.hfr.packet.effect;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketBuffer;

public class AuxParticlePacketNT
implements IMessage {
    PacketBuffer buffer;

    public AuxParticlePacketNT() {
    }

    public AuxParticlePacketNT(NBTTagCompound nbt, double x, double y, double z) {
        this.buffer = new PacketBuffer(Unpooled.buffer());
        nbt.func_74780_a("posX", x);
        nbt.func_74780_a("posY", y);
        nbt.func_74780_a("posZ", z);
        try {
            this.buffer.func_150786_a(nbt);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void fromBytes(ByteBuf buf) {
        if (this.buffer == null) {
            this.buffer = new PacketBuffer(Unpooled.buffer());
        }
        this.buffer.writeBytes(buf);
    }

    public void toBytes(ByteBuf buf) {
        if (this.buffer == null) {
            this.buffer = new PacketBuffer(Unpooled.buffer());
        }
        buf.writeBytes((ByteBuf)this.buffer);
    }

    public static class Handler
    implements IMessageHandler<AuxParticlePacketNT, IMessage> {
        public IMessage onMessage(AuxParticlePacketNT m, MessageContext ctx) {
            if (Minecraft.func_71410_x().field_71441_e == null) {
                return null;
            }
            try {
                NBTTagCompound nbt = m.buffer.func_150793_b();
                if (nbt != null) {
                    MainRegistry.proxy.effectNT(nbt);
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        }
    }
}

