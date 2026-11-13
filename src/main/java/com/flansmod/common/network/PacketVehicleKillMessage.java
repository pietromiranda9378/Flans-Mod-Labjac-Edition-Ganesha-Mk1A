/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.TickHandlerClient;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.types.InfoType;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketVehicleKillMessage
extends PacketBase {
    public static final byte ICON_PLANE = 1;
    public static final byte ICON_HELICOPTER = 2;
    public static final byte ICON_TANK = 3;
    public static final byte ICON_SHIP = 4;
    public String killerName;
    public String killedName;
    public String weaponShortName;
    public InfoType weapon;
    public int itemDamage;
    public byte vehicleIcon;

    public PacketVehicleKillMessage() {
    }

    public PacketVehicleKillMessage(String killer, String victim, InfoType source, int sourceDamage, byte fallbackIcon) {
        this.killerName = killer;
        this.killedName = victim;
        this.weapon = source;
        this.weaponShortName = source == null ? "" : source.shortName;
        this.itemDamage = sourceDamage;
        this.vehicleIcon = fallbackIcon;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.writeUTF(data, this.killerName == null ? "" : this.killerName);
        this.writeUTF(data, this.killedName == null ? "" : this.killedName);
        this.writeUTF(data, this.weaponShortName == null ? "" : this.weaponShortName);
        data.writeInt(this.itemDamage);
        data.writeByte((int)this.vehicleIcon);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.killerName = this.readUTF(data);
        this.killedName = this.readUTF(data);
        this.weaponShortName = this.readUTF(data);
        this.weapon = this.weaponShortName.isEmpty() ? null : InfoType.getType(this.weaponShortName);
        this.itemDamage = data.readInt();
        this.vehicleIcon = data.readByte();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        TickHandlerClient.addVehicleKillMessage(this.weapon, this.itemDamage, this.killerName, this.killedName, this.vehicleIcon);
    }
}

