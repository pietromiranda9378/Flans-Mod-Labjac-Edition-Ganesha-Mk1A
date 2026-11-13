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
 *  io.netty.buffer.Unpooled
 *  net.minecraft.client.Minecraft
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.PacketBuffer
 *  net.minecraft.world.World
 */
package com.hfr.packet.tile;

import com.hfr.blocks.machine.MachineMarket;
import com.hfr.data.MarketData;
import com.hfr.inventory.gui.GUIMachineMarket;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketBuffer;
import net.minecraft.world.World;

public class OfferPacket
implements IMessage {
    String name;
    PacketBuffer buffer;

    public OfferPacket() {
    }

    public OfferPacket(String name, NBTTagCompound nbt) {
        this.name = name;
        this.buffer = new PacketBuffer(Unpooled.buffer());
        try {
            this.buffer.func_150786_a(nbt);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void fromBytes(ByteBuf buf) {
        this.name = ByteBufUtils.readUTF8String((ByteBuf)buf);
        if (this.buffer == null) {
            this.buffer = new PacketBuffer(Unpooled.buffer());
        }
        this.buffer.writeBytes(buf);
    }

    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.name);
        if (this.buffer == null) {
            this.buffer = new PacketBuffer(Unpooled.buffer());
        }
        buf.writeBytes((ByteBuf)this.buffer);
    }

    public static class Handler
    implements IMessageHandler<OfferPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(OfferPacket m, MessageContext ctx) {
            try {
                MarketData data = MarketData.getData((World)Minecraft.func_71410_x().field_71441_e);
                NBTTagCompound nbt = m.buffer.func_150793_b();
                data.offers.clear();
                data.readMarketFromPacket(nbt);
                MachineMarket.name = m.name;
                List<MarketData.Offer> offers = data.offers.get(m.name);
                if (offers == null) {
                    offers = new ArrayList<MarketData.Offer>();
                }
                GUIMachineMarket.offers = offers;
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        }
    }
}

