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
import com.hfr.rvi.RVICommon;
import com.hfr.rvi.RVIDeathEffect;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;

public class RVIDeathPacket
implements IMessage {
    private RVICommon.DeathTransition transition;

    public RVIDeathPacket() {
    }

    public RVIDeathPacket(RVICommon.DeathTransition transition) {
        this.transition = transition;
    }

    public void fromBytes(ByteBuf buf) {
        this.transition = new RVICommon.DeathTransition();
        this.transition.targetUuidMost = buf.readLong();
        this.transition.targetUuidLeast = buf.readLong();
        this.transition.targetEntityId = buf.readInt();
        this.transition.dimension = buf.readInt();
        this.transition.sequence = buf.readLong();
        this.transition.vehicleName = ByteBufUtils.readUTF8String((ByteBuf)buf);
        this.transition.x = buf.readDouble();
        this.transition.y = buf.readDouble();
        this.transition.z = buf.readDouble();
        this.transition.rx = buf.readDouble();
        this.transition.ry = buf.readDouble();
        this.transition.rz = buf.readDouble();
        this.transition.mx = buf.readDouble();
        this.transition.my = buf.readDouble();
        this.transition.mz = buf.readDouble();
        short effect = buf.readUnsignedByte();
        this.transition.effect = effect < RVIDeathEffect.values().length ? RVIDeathEffect.values()[effect] : RVIDeathEffect.GENERIC;
    }

    public void toBytes(ByteBuf buf) {
        buf.writeLong(this.transition.targetUuidMost);
        buf.writeLong(this.transition.targetUuidLeast);
        buf.writeInt(this.transition.targetEntityId);
        buf.writeInt(this.transition.dimension);
        buf.writeLong(this.transition.sequence);
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)(this.transition.vehicleName == null ? "" : this.transition.vehicleName));
        buf.writeDouble(this.transition.x);
        buf.writeDouble(this.transition.y);
        buf.writeDouble(this.transition.z);
        buf.writeDouble(this.transition.rx);
        buf.writeDouble(this.transition.ry);
        buf.writeDouble(this.transition.rz);
        buf.writeDouble(this.transition.mx);
        buf.writeDouble(this.transition.my);
        buf.writeDouble(this.transition.mz);
        buf.writeByte((this.transition.effect == null ? RVIDeathEffect.GENERIC : this.transition.effect).ordinal());
    }

    public static class Handler
    implements IMessageHandler<RVIDeathPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(RVIDeathPacket message, MessageContext context) {
            MainRegistry.proxy.addRVIDeath(message.transition);
            return null;
        }
    }
}

