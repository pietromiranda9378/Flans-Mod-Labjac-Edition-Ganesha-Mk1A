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
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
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
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class PacketRemoteDroneControl
extends PacketBase {
    private int entityId;
    private long uuidMost;
    private long uuidLeast;
    private boolean toggle;
    private boolean active;
    private boolean forward;
    private boolean backward;
    private boolean left;
    private boolean right;
    private boolean ascend;
    private boolean descend;
    private boolean primaryHeld;
    private boolean secondaryHeld;
    private float mouseX;
    private float mouseY;

    public PacketRemoteDroneControl() {
    }

    public PacketRemoteDroneControl(int entityId, UUID id, boolean active) {
        this.entityId = entityId;
        this.uuidMost = id.getMostSignificantBits();
        this.uuidLeast = id.getLeastSignificantBits();
        this.toggle = true;
        this.active = active;
    }

    public PacketRemoteDroneControl(int entityId, UUID id, boolean forward, boolean backward, boolean left, boolean right, boolean ascend, boolean descend, float mouseX, float mouseY) {
        this(entityId, id, forward, backward, left, right, ascend, descend, false, false, mouseX, mouseY);
    }

    public PacketRemoteDroneControl(int entityId, UUID id, boolean forward, boolean backward, boolean left, boolean right, boolean ascend, boolean descend, boolean primaryHeld, boolean secondaryHeld, float mouseX, float mouseY) {
        this.entityId = entityId;
        this.uuidMost = id.getMostSignificantBits();
        this.uuidLeast = id.getLeastSignificantBits();
        this.forward = forward;
        this.backward = backward;
        this.left = left;
        this.right = right;
        this.ascend = ascend;
        this.descend = descend;
        this.primaryHeld = primaryHeld;
        this.secondaryHeld = secondaryHeld;
        this.mouseX = mouseX;
        this.mouseY = mouseY;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        data.writeLong(this.uuidMost);
        data.writeLong(this.uuidLeast);
        data.writeBoolean(this.toggle);
        data.writeBoolean(this.active);
        data.writeBoolean(this.forward);
        data.writeBoolean(this.backward);
        data.writeBoolean(this.left);
        data.writeBoolean(this.right);
        data.writeBoolean(this.ascend);
        data.writeBoolean(this.descend);
        data.writeBoolean(this.primaryHeld);
        data.writeBoolean(this.secondaryHeld);
        data.writeFloat(this.mouseX);
        data.writeFloat(this.mouseY);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        this.uuidMost = data.readLong();
        this.uuidLeast = data.readLong();
        this.toggle = data.readBoolean();
        this.active = data.readBoolean();
        this.forward = data.readBoolean();
        this.backward = data.readBoolean();
        this.left = data.readBoolean();
        this.right = data.readBoolean();
        this.ascend = data.readBoolean();
        this.descend = data.readBoolean();
        this.primaryHeld = data.readBoolean();
        this.secondaryHeld = data.readBoolean();
        this.mouseX = data.readFloat();
        this.mouseY = data.readFloat();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        EntityPlane plane;
        if (player == null || player.field_70170_p == null) {
            return;
        }
        UUID id = new UUID(this.uuidMost, this.uuidLeast);
        Entity entity = player.field_70170_p.func_73045_a(this.entityId);
        EntityPlane entityPlane = plane = entity instanceof EntityPlane ? (EntityPlane)entity : null;
        if (plane == null || !id.equals(plane.getPersistentID())) {
            return;
        }
        if (this.toggle && !this.active) {
            ItemStack linked;
            if (plane.isRemoteControlledBy((EntityPlayer)player)) {
                plane.setRemoteDroneControl((EntityPlayer)player, false);
            }
            if ((linked = PacketRemoteDroneControl.findLinkedController(player, id)) != null) {
                linked.field_77990_d.func_74757_a("RemoteDroneActive", false);
            }
            return;
        }
        ItemStack held = PacketRemoteDroneControl.findLinkedController(player, id);
        if (held == null || !ItemRemoteDroneController.isLinkedTo(held, this.entityId)) {
            return;
        }
        if (this.toggle) {
            boolean nowActive = plane.setRemoteDroneControl((EntityPlayer)player, this.active);
            held.field_77990_d.func_74757_a("RemoteDroneActive", nowActive);
            player.func_145747_a((IChatComponent)new ChatComponentText(nowActive ? "Remote drone server control enabled" : "Remote drone server control disabled"));
        } else {
            boolean primaryPressed = this.primaryHeld && !plane.leftMouseHeld;
            boolean secondaryPressed = this.secondaryHeld && !plane.rightMouseHeld;
            plane.updateRemoteDroneControl((EntityPlayer)player, this.forward, this.backward, this.left, this.right, this.ascend, this.descend, this.mouseX, this.mouseY);
            plane.updateRemoteDroneWeaponState((EntityPlayer)player, this.primaryHeld, this.secondaryHeld, primaryPressed, secondaryPressed);
        }
    }

    private static ItemStack findLinkedController(EntityPlayerMP player, UUID id) {
        for (ItemStack stack : player.field_71071_by.field_70462_a) {
            if (!ItemRemoteDroneController.isController(stack) || !ItemRemoteDroneController.isLinkedTo(stack, id)) continue;
            return stack;
        }
        return null;
    }

    @Override
    public void handleClientSide(EntityPlayer player) {
        FlansMod.log("Incorrect packet received on client side (PacketRemoteDroneControl)");
    }
}

