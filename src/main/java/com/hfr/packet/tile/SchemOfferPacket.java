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
package com.hfr.packet.tile;

import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;

public class SchemOfferPacket
implements IMessage {
    String[] offers;

    public SchemOfferPacket() {
    }

    public SchemOfferPacket(String[] offers) {
        this.offers = offers;
    }

    public void fromBytes(ByteBuf buf) {
        int count = buf.readInt();
        this.offers = new String[count];
        for (int i = 0; i < count; ++i) {
            this.offers[i] = ByteBufUtils.readUTF8String((ByteBuf)buf);
        }
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.offers.length);
        for (int i = 0; i < this.offers.length; ++i) {
            ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.offers[i]);
        }
    }

    public static class Handler
    implements IMessageHandler<SchemOfferPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(SchemOfferPacket m, MessageContext ctx) {
            try {
                TileEntityMachineBuilder.offers.clear();
                for (String s : m.offers) {
                    String name = s.split("_")[0];
                    int value = Integer.parseInt(s.split("_")[1]);
                    TileEntityMachineBuilder.offers.add(new TileEntityMachineBuilder.SchemOffer(name, value));
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

