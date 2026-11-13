/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.vector.Vector3f;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketManualGuidance
extends PacketBase {
    private int BulletEntityId;
    private float OriginX;
    private float OriginY;
    private float OriginZ;
    private float LookX;
    private float LookY;
    private float LookZ;
    private boolean HoverCommand;
    private float CollectiveCommand;
    private float YawCommand;

    public PacketManualGuidance() {
    }

    public PacketManualGuidance(int entityId, float originX, float originY, float originZ, float lookX, float lookY, float lookZ, boolean hoverCommand, float collectiveCommand, float yawCommand) {
        this.BulletEntityId = entityId;
        this.OriginX = originX;
        this.OriginY = originY;
        this.OriginZ = originZ;
        this.LookX = lookX;
        this.LookY = lookY;
        this.LookZ = lookZ;
        this.HoverCommand = hoverCommand;
        this.CollectiveCommand = collectiveCommand;
        this.YawCommand = yawCommand;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.BulletEntityId);
        data.writeFloat(this.OriginX);
        data.writeFloat(this.OriginY);
        data.writeFloat(this.OriginZ);
        data.writeFloat(this.LookX);
        data.writeFloat(this.LookY);
        data.writeFloat(this.LookZ);
        data.writeBoolean(this.HoverCommand);
        data.writeFloat(this.CollectiveCommand);
        data.writeFloat(this.YawCommand);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.BulletEntityId = data.readInt();
        this.OriginX = data.readFloat();
        this.OriginY = data.readFloat();
        this.OriginZ = data.readFloat();
        this.LookX = data.readFloat();
        this.LookY = data.readFloat();
        this.LookZ = data.readFloat();
        this.HoverCommand = data.readBoolean();
        this.CollectiveCommand = data.readFloat();
        this.YawCommand = data.readFloat();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        if (playerEntity == null || playerEntity.field_70170_p == null) {
            return;
        }
        Entity entity = playerEntity.field_70170_p.func_73045_a(this.BulletEntityId);
        if (entity instanceof EntityBullet) {
            EntityBullet bullet = (EntityBullet)entity;
            if (bullet.owner == playerEntity && bullet.type != null && bullet.type.manualGuidance && !bullet.type.trueManual && !bullet.isPassiveAPSDisrupted()) {
                bullet.updateManualGuidanceInput(new Vector3f(this.OriginX, this.OriginY, this.OriginZ), new Vector3f(this.LookX, this.LookY, this.LookZ), this.HoverCommand, this.CollectiveCommand, this.YawCommand);
            }
        }
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansMod.log("Incorrect packet received on client side (PacketManualGuidance)");
    }
}

