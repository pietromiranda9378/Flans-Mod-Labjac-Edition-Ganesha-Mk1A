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
 *  net.minecraft.client.entity.EntityClientPlayerMP
 */
package com.hfr.packet.effect;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;

public class PlayerDataPacket
implements IMessage {
    public static HashMap<String, Integer> vals = new HashMap();
    String key;
    int value;

    public PlayerDataPacket() {
    }

    public PlayerDataPacket(String key, int value) {
        this.key = key;
        this.value = value;
    }

    public void fromBytes(ByteBuf buf) {
        this.key = ByteBufUtils.readUTF8String((ByteBuf)buf);
        this.value = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.key);
        buf.writeInt(this.value);
    }

    public static class Handler
    implements IMessageHandler<PlayerDataPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(PlayerDataPacket m, MessageContext ctx) {
            EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
            vals.put(m.key, m.value);
            return null;
        }
    }
}

