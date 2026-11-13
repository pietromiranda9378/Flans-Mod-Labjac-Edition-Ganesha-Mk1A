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
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketPassiveAPS
extends PacketBase {
    private int bulletId;
    private int vehicleId;
    private int seed;
    private float launchX;
    private float launchY;
    private float launchZ;
    private boolean forceAim;
    private boolean disrupt;

    public PacketPassiveAPS() {
    }

    private PacketPassiveAPS(EntityBullet bullet, EntityVehicle vehicle, int seed, Vector3f launchPoint, boolean forceAim, boolean disrupt) {
        this.bulletId = bullet.func_145782_y();
        this.vehicleId = vehicle.func_145782_y();
        this.seed = seed;
        this.launchX = launchPoint.x;
        this.launchY = launchPoint.y;
        this.launchZ = launchPoint.z;
        this.forceAim = forceAim;
        this.disrupt = disrupt;
    }

    public static void send(EntityBullet bullet, EntityVehicle vehicle, int seed, Vector3f launchPoint, boolean forceAim, boolean disrupt) {
        FlansMod.getPacketHandler().sendToAllAround(new PacketPassiveAPS(bullet, vehicle, seed, launchPoint, forceAim, disrupt), vehicle.field_70165_t, vehicle.field_70163_u, vehicle.field_70161_v, 256.0f, vehicle.field_71093_bK);
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.bulletId);
        data.writeInt(this.vehicleId);
        data.writeInt(this.seed);
        data.writeFloat(this.launchX);
        data.writeFloat(this.launchY);
        data.writeFloat(this.launchZ);
        data.writeBoolean(this.forceAim);
        data.writeBoolean(this.disrupt);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.bulletId = data.readInt();
        this.vehicleId = data.readInt();
        this.seed = data.readInt();
        this.launchX = data.readFloat();
        this.launchY = data.readFloat();
        this.launchZ = data.readFloat();
        this.forceAim = data.readBoolean();
        this.disrupt = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        Entity vehicle;
        if (clientPlayer == null || clientPlayer.field_70170_p == null) {
            return;
        }
        Entity bullet = clientPlayer.field_70170_p.func_73045_a(this.bulletId);
        if (this.disrupt && bullet instanceof EntityBullet) {
            ((EntityBullet)bullet).activatePassiveAPSDisruption(this.seed);
        }
        if (this.forceAim && (vehicle = clientPlayer.field_70170_p.func_73045_a(this.vehicleId)) instanceof EntityVehicle) {
            ((EntityVehicle)vehicle).applyPassiveAPSAim(new Vector3f(this.launchX, this.launchY, this.launchZ));
        }
    }
}

