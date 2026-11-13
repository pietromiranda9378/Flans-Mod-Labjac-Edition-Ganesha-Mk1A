/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketDriveableDamage
extends PacketBase {
    public int entityId;
    public short[] health;
    public short[] crew;
    public boolean[] onFire;

    public PacketDriveableDamage() {
        this.health = new short[EnumDriveablePart.values().length];
        this.crew = new short[EnumDriveablePart.values().length];
        this.onFire = new boolean[EnumDriveablePart.values().length];
    }

    public PacketDriveableDamage(EntityDriveable driveable) {
        this.entityId = driveable.func_145782_y();
        this.health = new short[EnumDriveablePart.values().length];
        this.crew = new short[EnumDriveablePart.values().length];
        this.onFire = new boolean[EnumDriveablePart.values().length];
        for (int i = 0; i < EnumDriveablePart.values().length; ++i) {
            EnumDriveablePart ep = EnumDriveablePart.values()[i];
            DriveablePart part = driveable.getDriveableData().parts.get((Object)ep);
            this.health[i] = (short)part.health;
            this.crew[i] = (short)part.crew;
            this.onFire[i] = part.onFire;
        }
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        for (int i = 0; i < EnumDriveablePart.values().length; ++i) {
            data.writeShort((int)this.health[i]);
            data.writeShort((int)this.crew[i]);
            data.writeBoolean(this.onFire[i]);
        }
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        for (int i = 0; i < EnumDriveablePart.values().length; ++i) {
            this.health[i] = data.readShort();
            this.crew[i] = data.readShort();
            this.onFire[i] = data.readBoolean();
        }
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Driveable damage packet received on server. Skipping.");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        EntityDriveable driveable = null;
        for (Object obj : clientPlayer.field_70170_p.field_72996_f) {
            if (!(obj instanceof EntityDriveable) || ((Entity)obj).func_145782_y() != this.entityId) continue;
            driveable = (EntityDriveable)obj;
            break;
        }
        if (driveable != null) {
            for (int i = 0; i < EnumDriveablePart.values().length; ++i) {
                EnumDriveablePart ep = EnumDriveablePart.values()[i];
                DriveablePart part = driveable.getDriveableData().parts.get((Object)ep);
                part.health = this.health[i];
                part.crew = this.crew[i];
                part.onFire = this.onFire[i];
            }
        }
    }
}

