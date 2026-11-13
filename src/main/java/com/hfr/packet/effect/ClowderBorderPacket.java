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
 *  net.minecraft.world.World
 */
package com.hfr.packet.effect;

import com.hfr.main.MainRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;

public class ClowderBorderPacket
implements IMessage {
    int x1;
    int z1;
    int x2;
    int z2;
    int color;

    public ClowderBorderPacket() {
    }

    public ClowderBorderPacket(int x1, int z1, int x2, int z2, int color) {
        this.x1 = x1;
        this.z1 = z1;
        this.x2 = x2;
        this.z2 = z2;
        this.color = color;
    }

    public void fromBytes(ByteBuf buf) {
        this.x1 = buf.readInt();
        this.z1 = buf.readInt();
        this.x2 = buf.readInt();
        this.z2 = buf.readInt();
        this.color = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x1);
        buf.writeInt(this.z1);
        buf.writeInt(this.x2);
        buf.writeInt(this.z2);
        buf.writeInt(this.color);
    }

    public static class Handler
    implements IMessageHandler<ClowderBorderPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(ClowderBorderPacket m, MessageContext ctx) {
            MainRegistry.proxy.spawnSFX((World)Minecraft.func_71410_x().field_71441_e, 0.0, 0.0, 0.0, 1, new int[]{m.x1, m.z1, m.x2, m.z2, m.color});
            return null;
        }
    }
}

