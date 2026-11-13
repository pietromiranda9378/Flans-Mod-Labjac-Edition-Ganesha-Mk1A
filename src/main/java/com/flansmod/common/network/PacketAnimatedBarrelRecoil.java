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
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketAnimatedBarrelRecoil
extends PacketBase {
    private int entityId;
    private int duration;

    public PacketAnimatedBarrelRecoil() {
    }

    public PacketAnimatedBarrelRecoil(EntityDriveable driveable, int duration) {
        this.entityId = driveable.func_145782_y();
        this.duration = duration;
    }

    public static void send(EntityDriveable driveable, int duration) {
        FlansMod.getPacketHandler().sendToAllAround(new PacketAnimatedBarrelRecoil(driveable, duration), driveable.field_70165_t, driveable.field_70163_u, driveable.field_70161_v, 200.0f, driveable.field_71093_bK);
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        data.writeInt(this.duration);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        this.duration = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Received animated barrel recoil packet on server. Skipping.");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (clientPlayer == null || clientPlayer.field_70170_p == null) {
            return;
        }
        Entity entity = clientPlayer.field_70170_p.func_73045_a(this.entityId);
        if (entity instanceof EntityDriveable) {
            ((EntityDriveable)entity).applyAnimatedBarrelRecoil(this.duration);
        }
    }
}

