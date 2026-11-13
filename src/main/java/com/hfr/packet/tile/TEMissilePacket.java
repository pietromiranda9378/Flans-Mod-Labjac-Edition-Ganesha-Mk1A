/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.client.Minecraft
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 */
package com.hfr.packet.tile;

import com.hfr.items.ModItems;
import com.hfr.tileentity.weapon.TileEntityLaunchPad;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

public class TEMissilePacket
implements IMessage {
    int x;
    int y;
    int z;
    int type;

    public TEMissilePacket() {
    }

    public TEMissilePacket(int x, int y, int z, ItemStack stack) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.type = 0;
        if (stack != null) {
            if (stack.func_77973_b() == ModItems.missile_he_1) {
                this.type = 1;
            }
            if (stack.func_77973_b() == ModItems.missile_he_2) {
                this.type = 2;
            }
            if (stack.func_77973_b() == ModItems.missile_he_3) {
                this.type = 3;
            }
            if (stack.func_77973_b() == ModItems.missile_incendiary_1) {
                this.type = 4;
            }
            if (stack.func_77973_b() == ModItems.missile_incendiary_2) {
                this.type = 5;
            }
            if (stack.func_77973_b() == ModItems.missile_incendiary_3) {
                this.type = 6;
            }
            if (stack.func_77973_b() == ModItems.missile_emp) {
                this.type = 7;
            }
            if (stack.func_77973_b() == ModItems.missile_ab) {
                this.type = 8;
            }
            if (stack.func_77973_b() == ModItems.missile_decoy) {
                this.type = 9;
            }
            if (stack.func_77973_b() == ModItems.missile_nuclear) {
                this.type = 10;
            }
            if (stack.func_77973_b() == ModItems.missile_devon_1) {
                this.type = 11;
            }
            if (stack.func_77973_b() == ModItems.missile_devon_2) {
                this.type = 12;
            }
            if (stack.func_77973_b() == ModItems.missile_devon_3) {
                this.type = 13;
            }
            if (stack.func_77973_b() == ModItems.missile_at_1) {
                this.type = 14;
            }
            if (stack.func_77973_b() == ModItems.missile_cruise_at_1) {
                this.type = 15;
            }
        }
    }

    public void fromBytes(ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.type = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.type);
    }

    public static class Handler
    implements IMessageHandler<TEMissilePacket, IMessage> {
        public IMessage onMessage(TEMissilePacket m, MessageContext ctx) {
            try {
                TileEntity te = Minecraft.func_71410_x().field_71441_e.func_147438_o(m.x, m.y, m.z);
                if (te != null && te instanceof TileEntityLaunchPad) {
                    TileEntityLaunchPad gen = (TileEntityLaunchPad)te;
                    gen.state = m.type;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            return null;
        }
    }
}

