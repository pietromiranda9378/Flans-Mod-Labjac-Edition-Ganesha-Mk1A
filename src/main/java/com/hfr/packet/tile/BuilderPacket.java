/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

import com.hfr.tileentity.machine.TileEntityMachineBuilder;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

public class BuilderPacket
implements IMessage {
    int x;
    int y;
    int z;
    int ox;
    int oz;

    public BuilderPacket() {
    }

    public BuilderPacket(int x, int y, int z, int ox, int oz) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.ox = ox;
        this.oz = oz;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.ox = buf.readInt();
        this.oz = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.ox);
        buf.writeInt(this.oz);
    }

    public static class Handler
    implements IMessageHandler<BuilderPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(BuilderPacket m, MessageContext ctx) {
            TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
            try {
                if (te != null && te instanceof TileEntityMachineBuilder) {
                    TileEntityMachineBuilder builder = (TileEntityMachineBuilder)te;
                    builder.ox = m.ox;
                    builder.oz = m.oz;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

