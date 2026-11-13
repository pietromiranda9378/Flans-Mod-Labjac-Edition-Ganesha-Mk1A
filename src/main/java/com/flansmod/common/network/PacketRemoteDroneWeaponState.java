/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.ItemRemoteDroneController;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketRemoteDroneWeaponState
extends PacketBase {
    private int entityId;
    private long uuidMost;
    private long uuidLeast;
    private boolean primaryHeld;
    private boolean secondaryHeld;
    private boolean primaryPressed;
    private boolean secondaryPressed;

    public PacketRemoteDroneWeaponState() {
    }

    public PacketRemoteDroneWeaponState(int entityId, UUID id, boolean primaryHeld, boolean secondaryHeld, boolean primaryPressed, boolean secondaryPressed) {
        this.entityId = entityId;
        this.uuidMost = id.getMostSignificantBits();
        this.uuidLeast = id.getLeastSignificantBits();
        this.primaryHeld = primaryHeld;
        this.secondaryHeld = secondaryHeld;
        this.primaryPressed = primaryPressed;
        this.secondaryPressed = secondaryPressed;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        data.writeLong(this.uuidMost);
        data.writeLong(this.uuidLeast);
        data.writeBoolean(this.primaryHeld);
        data.writeBoolean(this.secondaryHeld);
        data.writeBoolean(this.primaryPressed);
        data.writeBoolean(this.secondaryPressed);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        this.uuidMost = data.readLong();
        this.uuidLeast = data.readLong();
        this.primaryHeld = data.readBoolean();
        this.secondaryHeld = data.readBoolean();
        this.primaryPressed = data.readBoolean();
        this.secondaryPressed = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        if (player == null || player.field_70170_p == null) {
            return;
        }
        UUID id = new UUID(this.uuidMost, this.uuidLeast);
        Entity entity = player.field_70170_p.func_73045_a(this.entityId);
        if (!(entity instanceof EntityPlane) || !id.equals(entity.getPersistentID())) {
            return;
        }
        EntityPlane plane = (EntityPlane)entity;
        if (!plane.isRemoteControlledBy((EntityPlayer)player) || !this.hasLinkedController((EntityPlayer)player, this.entityId, id)) {
            return;
        }
        plane.updateRemoteDroneWeaponState((EntityPlayer)player, this.primaryHeld, this.secondaryHeld, this.primaryPressed, this.secondaryPressed);
    }

    private boolean hasLinkedController(EntityPlayer player, int linkedEntityId, UUID linkedId) {
        for (int slot = 0; slot < player.field_71071_by.func_70302_i_(); ++slot) {
            ItemStack stack = player.field_71071_by.func_70301_a(slot);
            if (!ItemRemoteDroneController.isController(stack) || !ItemRemoteDroneController.isLinkedTo(stack, linkedEntityId) || !ItemRemoteDroneController.isLinkedTo(stack, linkedId)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void handleClientSide(EntityPlayer player) {
        FlansMod.log("Incorrect packet received on client side (PacketRemoteDroneWeaponState)");
    }
}

