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
 *  net.minecraft.client.Minecraft
 *  net.minecraft.tileentity.TileEntity
 */
package com.hfr.packet.tile;

import com.hfr.tileentity.machine.TileEntityMachineRadar;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

public class TERadarPacket
implements IMessage {
    int x;
    int y;
    int z;
    int conX;
    int conY;
    int conZ;
    String d;

    public TERadarPacket() {
    }

    public TERadarPacket(int x, int y, int z, int conX, int conY, int conZ, String d) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.conX = conX;
        this.conY = conY;
        this.conZ = conZ;
        this.d = d;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.conX = buf.readInt();
        this.conY = buf.readInt();
        this.conZ = buf.readInt();
        this.d = ByteBufUtils.readUTF8String((ByteBuf)buf);
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.conX);
        buf.writeInt(this.conY);
        buf.writeInt(this.conZ);
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.d);
    }

    public static class Handler
    implements IMessageHandler<TERadarPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(TERadarPacket m, MessageContext ctx) {
            TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
            try {
                if (te != null && te instanceof TileEntityMachineRadar) {
                    TileEntityMachineRadar radar = (TileEntityMachineRadar)te;
                    radar.nearbyMissiles.add(new TileEntityMachineRadar.RadarEntry(m.conX, m.conY, m.conZ, m.d));
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

