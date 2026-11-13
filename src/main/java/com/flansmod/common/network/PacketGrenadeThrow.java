/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.network;

import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketGrenadeThrow
extends PacketBase {
    private boolean underhand;

    public PacketGrenadeThrow() {
    }

    public PacketGrenadeThrow(boolean underhand) {
        this.underhand = underhand;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.underhand);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.underhand = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        ItemStack stack = playerEntity.func_71045_bC();
        if (stack != null && stack.func_77973_b() instanceof ItemGrenade) {
            ItemGrenade grenade = (ItemGrenade)stack.func_77973_b();
            if (grenade.type.holdToThrow) {
                ItemGrenade.setPrimed(stack, true);
                grenade.throwPrimedGrenade(stack, playerEntity.field_70170_p, (EntityPlayer)playerEntity, this.underhand);
            }
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
    }
}

