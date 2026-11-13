/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.common.network.simpleimpl.IMessageHandler
 *  cpw.mods.fml.common.network.simpleimpl.MessageContext
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 */
package com.hfr.packet.client;

import com.hfr.items.ModItems;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class ItemDesignatorPacket
implements IMessage {
    int operator;
    int value;
    int reference;

    public ItemDesignatorPacket() {
    }

    public ItemDesignatorPacket(int operator, int value, int reference) {
        this.operator = operator;
        this.value = value;
        this.reference = reference;
    }

    public void fromBytes(ByteBuf buf) {
        this.operator = buf.readInt();
        this.value = buf.readInt();
        this.reference = buf.readInt();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.operator);
        buf.writeInt(this.value);
        buf.writeInt(this.reference);
    }

    public static class Handler
    implements IMessageHandler<ItemDesignatorPacket, IMessage> {
        public IMessage onMessage(ItemDesignatorPacket m, MessageContext ctx) {
            EntityPlayerMP p = ctx.getServerHandler().field_147369_b;
            ItemStack stack = p.func_70694_bm();
            if (stack != null && stack.func_77973_b() == ModItems.designator_manual) {
                if (!stack.func_77942_o()) {
                    stack.field_77990_d = new NBTTagCompound();
                }
                int x = stack.field_77990_d.func_74762_e("xCoord");
                int z = stack.field_77990_d.func_74762_e("zCoord");
                int result = 0;
                if (m.operator == 0) {
                    result += m.value;
                }
                if (m.operator == 1) {
                    result -= m.value;
                }
                if (m.operator == 2) {
                    if (m.reference == 0) {
                        stack.field_77990_d.func_74768_a("xCoord", (int)Math.round(p.field_70165_t));
                    } else {
                        stack.field_77990_d.func_74768_a("zCoord", (int)Math.round(p.field_70161_v));
                    }
                    return null;
                }
                if (m.reference == 0) {
                    stack.field_77990_d.func_74768_a("xCoord", x + result);
                } else {
                    stack.field_77990_d.func_74768_a("zCoord", z + result);
                }
            }
            return null;
        }
    }
}

