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

import com.hfr.tileentity.machine.TileEntityForceField;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;

public class TEFFPacket
implements IMessage {
    int x;
    int y;
    int z;
    float rad;
    int health;
    int maxHealth;
    int power;
    boolean isOn;
    int color;
    int cooldown;

    public TEFFPacket() {
    }

    public TEFFPacket(int x, int y, int z, float rad, int health, int maxHealth, int power, boolean isOn, int color, int cooldown) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.rad = rad;
        this.health = health;
        this.maxHealth = maxHealth;
        this.power = power;
        this.isOn = isOn;
        this.color = color;
        this.cooldown = cooldown;
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.rad = buf.readFloat();
        this.health = buf.readInt();
        this.maxHealth = buf.readInt();
        this.power = buf.readInt();
        this.isOn = buf.readBoolean();
        this.color = buf.readInt();
        this.cooldown = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeFloat(this.rad);
        buf.writeInt(this.health);
        buf.writeInt(this.maxHealth);
        buf.writeInt(this.power);
        buf.writeBoolean(this.isOn);
        buf.writeInt(this.color);
        buf.writeInt(this.cooldown);
    }

    public static class Handler
    implements IMessageHandler<TEFFPacket, IMessage> {
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(TEFFPacket m, MessageContext ctx) {
            TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
            try {
                if (te instanceof TileEntityForceField) {
                    TileEntityForceField ff = (TileEntityForceField)te;
                    ff.radius = m.rad;
                    ff.health = m.health;
                    ff.maxHealth = m.maxHealth;
                    ff.storage.setEnergyStored(m.power);
                    ff.isOn = m.isOn;
                    ff.color = m.color;
                    ff.cooldown = m.cooldown;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

