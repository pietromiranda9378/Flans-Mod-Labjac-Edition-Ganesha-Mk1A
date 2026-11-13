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

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketChangeZoom
extends PacketBase {
    public boolean isPositive;
    private boolean serverResponse;
    private float authoritativeZoom;
    private int inventorySlot;

    public PacketChangeZoom() {
        this.inventorySlot = -1;
    }

    public PacketChangeZoom(boolean isPositive) {
        this.isPositive = isPositive;
        this.inventorySlot = -1;
    }

    private PacketChangeZoom(float authoritativeZoom, int inventorySlot) {
        this.serverResponse = true;
        this.authoritativeZoom = authoritativeZoom;
        this.inventorySlot = inventorySlot;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.isPositive);
        data.writeBoolean(this.serverResponse);
        if (this.serverResponse) {
            data.writeFloat(this.authoritativeZoom);
            data.writeByte(this.inventorySlot);
        }
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.isPositive = data.readBoolean();
        this.serverResponse = data.readBoolean();
        if (this.serverResponse) {
            this.authoritativeZoom = data.readFloat();
            this.inventorySlot = data.readByte();
        }
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        if (this.serverResponse) {
            return;
        }
        ItemStack currentItem = playerEntity.field_71071_by.func_70448_g();
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemGun) {
            ItemGun itemGun = (ItemGun)currentItem.func_77973_b();
            IScope scope = itemGun.type.getCurrentScope(currentItem);
            if (scope == null || !scope.hasVariableZoom()) {
                return;
            }
            if (this.isPositive) {
                itemGun.increaseZoom(currentItem);
            } else {
                itemGun.decreaseZoom(currentItem);
            }
            FlansMod.getPacketHandler().sendTo(new PacketChangeZoom(itemGun.getCurrentVariableZoom(currentItem), playerEntity.field_71071_by.field_70461_c), playerEntity);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (!this.serverResponse || clientPlayer == null || clientPlayer.field_71071_by.field_70461_c != this.inventorySlot) {
            return;
        }
        ItemStack currentItem = clientPlayer.field_71071_by.func_70448_g();
        if (currentItem == null || !(currentItem.func_77973_b() instanceof ItemGun)) {
            return;
        }
        ItemGun itemGun = (ItemGun)currentItem.func_77973_b();
        IScope scope = itemGun.type.getCurrentScope(currentItem);
        if (scope == null || !scope.hasVariableZoom()) {
            return;
        }
        float zoom = Math.max(scope.getMinZoom(), Math.min(scope.getMaxZoom(), this.authoritativeZoom));
        itemGun.setVariableZoom(currentItem, zoom);
        FlansModClient.lastZoomLevel = zoom;
    }
}

