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

import com.hfr.tileentity.weapon.TileEntityNaval;
import com.hfr.tileentity.weapon.TileEntityRailgun;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

public class RailgunCallbackPacket
implements IMessage {
    int x;
    int y;
    int z;
    float pitch;
    float yaw;

    public RailgunCallbackPacket() {
    }

    public RailgunCallbackPacket(int x, int y, int z, float pitch, float yaw) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = pitch;
        this.yaw = yaw;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.pitch = buf.readFloat();
        this.yaw = buf.readFloat();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeFloat(this.pitch);
        buf.writeFloat(this.yaw);
    }

    public static class Handler
    implements IMessageHandler<RailgunCallbackPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(RailgunCallbackPacket m, MessageContext ctx) {
            try {
                TileEntity gun;
                TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
                if (te != null && te instanceof TileEntityRailgun) {
                    gun = (TileEntityRailgun)te;
                    gun.startTime = System.currentTimeMillis();
                    gun.lastPitch = gun.pitch;
                    gun.lastYaw = gun.yaw;
                    gun.pitch = m.pitch;
                    gun.yaw = m.yaw;
                }
                if (te != null && te instanceof TileEntityNaval) {
                    gun = (TileEntityNaval)te;
                    ((TileEntityNaval)gun).startTime = System.currentTimeMillis();
                    ((TileEntityNaval)gun).lastPitch = ((TileEntityNaval)gun).pitch;
                    ((TileEntityNaval)gun).lastYaw = ((TileEntityNaval)gun).yaw;
                    ((TileEntityNaval)gun).pitch = m.pitch;
                    ((TileEntityNaval)gun).yaw = m.yaw;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

