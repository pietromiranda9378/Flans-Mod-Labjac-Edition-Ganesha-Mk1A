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
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 */
package com.flansmod.common.network;

import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.eventhandlers.ServerTickEvent;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.EnumSecondaryFunction;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class PacketGunState
extends PacketBase {
    boolean isScoped;

    public PacketGunState() {
    }

    public PacketGunState(boolean isScoped) {
        this.isScoped = isScoped;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.isScoped);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.isScoped = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        PlayerData playerData = PlayerHandler.getPlayerData((EntityPlayer)player);
        ItemStack itemstack = player.func_71045_bC();
        if (itemstack != null && itemstack.func_77973_b() instanceof ItemGun) {
            AttachmentType scope;
            boolean scoped;
            ItemGun itemGun = (ItemGun)itemstack.func_77973_b();
            boolean canAim = itemGun.type.secondaryFunction == EnumSecondaryFunction.ADS_ZOOM || itemGun.type.secondaryFunction == EnumSecondaryFunction.ZOOM;
            boolean bl = scoped = this.isScoped && canAim;
            if (playerData != null) {
                playerData.setScopedGun((EntityPlayer)player, scoped);
            }
            if ((scope = itemGun.type.getScope(itemstack)) != null && scope.hasNightVision && scoped) {
                player.func_70690_d(new PotionEffect(Potion.field_76439_r.field_76415_H, 2400, 0));
                if (!ServerTickEvent.nightVisionPlayers.contains(player)) {
                    ServerTickEvent.nightVisionPlayers.add(player);
                }
            } else if (scope != null && scope.hasNightVision && !scoped) {
                player.func_82170_o(Potion.field_76439_r.field_76415_H);
                ServerTickEvent.nightVisionPlayers.remove(player);
            }
        } else if (playerData != null) {
            playerData.setScopedGun((EntityPlayer)player, false);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
    }
}

