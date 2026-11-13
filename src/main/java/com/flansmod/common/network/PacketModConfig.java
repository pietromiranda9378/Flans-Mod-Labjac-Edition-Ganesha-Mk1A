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
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketModConfig
extends PacketBase {
    public boolean enableKillMessages = FlansMod.enableKillMessages;
    public boolean hashKick = FlansMod.kickNonMatchingHashes;
    public boolean showDistanceInKillMessage = FlansMod.showDistanceInKillMessage;
    public boolean hitCrossHairEnable = FlansMod.hitCrossHairEnable;
    public boolean bulletGuiEnable = FlansMod.bulletGuiEnable;
    public boolean enableDriveableWrecks = FlansMod.enableDriveableWrecks;
    public boolean gunCarryLimitEnable = FlansMod.gunCarryLimitEnable;
    public int gunCarryLimit = FlansMod.gunCarryLimit;
    public float driveableUpdateRange = FlansMod.driveableUpdateRange;

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(this.enableKillMessages);
        data.writeBoolean(this.hashKick);
        data.writeBoolean(this.showDistanceInKillMessage);
        data.writeBoolean(this.hitCrossHairEnable);
        data.writeBoolean(this.bulletGuiEnable);
        data.writeBoolean(this.enableDriveableWrecks);
        data.writeBoolean(this.gunCarryLimitEnable);
        data.writeInt(this.gunCarryLimit);
        data.writeFloat(this.driveableUpdateRange);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.enableKillMessages = data.readBoolean();
        this.hashKick = data.readBoolean();
        this.showDistanceInKillMessage = data.readBoolean();
        this.hitCrossHairEnable = data.readBoolean();
        this.bulletGuiEnable = data.readBoolean();
        this.enableDriveableWrecks = data.readBoolean();
        this.gunCarryLimitEnable = data.readBoolean();
        this.gunCarryLimit = data.readInt();
        this.driveableUpdateRange = data.readFloat();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansMod.enableKillMessages = this.enableKillMessages;
        FlansMod.kickNonMatchingHashes = this.hashKick;
        FlansMod.showDistanceInKillMessage = this.showDistanceInKillMessage;
        FlansMod.hitCrossHairEnable = this.hitCrossHairEnable;
        FlansMod.bulletGuiEnable = this.bulletGuiEnable;
        FlansMod.enableDriveableWrecks = this.enableDriveableWrecks;
        FlansMod.gunCarryLimitEnable = this.gunCarryLimitEnable;
        FlansMod.gunCarryLimit = this.gunCarryLimit;
        FlansMod.driveableUpdateRange = this.driveableUpdateRange;
        FlansMod.log("Config synced successfully");
    }
}

