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
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;

public class RVIPacket
implements IMessage {
    RVICommon.Indicator[] indicators;

    public RVIPacket() {
    }

    public RVIPacket(RVICommon.Indicator[] indicators) {
        if (indicators == null) {
            indicators = new RVICommon.Indicator[]{};
        }
        this.indicators = indicators;
    }

    public void fromBytes(ByteBuf buf) {
        this.indicators = new RVICommon.Indicator[buf.readInt()];
        for (int i = 0; i < this.indicators.length; ++i) {
            this.indicators[i] = new RVICommon.Indicator(buf.readLong(), buf.readLong(), buf.readInt(), buf.readInt(), ByteBufUtils.readUTF8String((ByteBuf)buf), ByteBufUtils.readUTF8String((ByteBuf)buf), RVICommon.RVIType.values()[buf.readInt()], buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readLong(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat());
        }
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.indicators.length);
        for (int i = 0; i < this.indicators.length; ++i) {
            buf.writeLong(this.indicators[i].targetUuidMost);
            buf.writeLong(this.indicators[i].targetUuidLeast);
            buf.writeInt(this.indicators[i].targetEntityId);
            buf.writeInt(this.indicators[i].dimension);
            ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.indicators[i].vehicleName);
            ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.indicators[i].ownerName);
            buf.writeInt(this.indicators[i].type.ordinal());
            buf.writeDouble(this.indicators[i].x);
            buf.writeDouble(this.indicators[i].y);
            buf.writeDouble(this.indicators[i].z);
            buf.writeDouble(this.indicators[i].rx);
            buf.writeDouble(this.indicators[i].ry);
            buf.writeDouble(this.indicators[i].rz);
            buf.writeDouble(this.indicators[i].mx);
            buf.writeDouble(this.indicators[i].my);
            buf.writeDouble(this.indicators[i].mz);
            buf.writeLong(this.indicators[i].lastUpdate);
            buf.writeFloat(this.indicators[i].turretYaw);
            buf.writeFloat(this.indicators[i].turretPitch);
            buf.writeFloat(this.indicators[i].wheelAngle);
            buf.writeFloat(this.indicators[i].leftTrackAngle);
            buf.writeFloat(this.indicators[i].rightTrackAngle);
            buf.writeFloat(this.indicators[i].propellerAngle);
            buf.writeFloat(this.indicators[i].rotorAngle);
            buf.writeFloat(this.indicators[i].throttle);
        }
    }

    public static class Handler
    implements IMessageHandler<RVIPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(RVIPacket m, MessageContext ctx) {
            MainRegistry.proxy.addRVIs(Arrays.asList(m.indicators));
            return null;
        }
    }
}

