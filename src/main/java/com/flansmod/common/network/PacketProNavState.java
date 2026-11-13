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

import com.flansmod.client.ProNavDebugTrailRenderer;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketProNavState
extends PacketBase {
    private int bulletId;
    private int tick;
    private int targetId;
    private double x;
    private double y;
    private double z;
    private double vx;
    private double vy;
    private double vz;
    private boolean debugTrail;
    private boolean debugImpact;
    private boolean debugF10;
    private boolean debugProNav;
    private int debugTrailLength;
    private int debugTrailLifetime;

    public PacketProNavState() {
    }

    private PacketProNavState(EntityBullet bullet) {
        this.bulletId = bullet.func_145782_y();
        this.tick = bullet.field_70173_aa;
        this.targetId = bullet.lockedOnTo == null ? -1 : bullet.lockedOnTo.func_145782_y();
        this.x = bullet.field_70165_t;
        this.y = bullet.field_70163_u;
        this.z = bullet.field_70161_v;
        this.vx = bullet.field_70159_w;
        this.vy = bullet.field_70181_x;
        this.vz = bullet.field_70179_y;
        this.debugTrail = bullet.type != null && bullet.type.proNavDebugTrail;
        this.debugProNav = bullet.type != null && bullet.type.usesProportionalNavigation();
        this.debugTrailLength = bullet.type == null ? 256 : bullet.type.proNavDebugTrailLength;
        this.debugTrailLifetime = bullet.type == null ? 200 : bullet.type.proNavDebugTrailLifetime;
    }

    private PacketProNavState(EntityBullet bullet, double impactX, double impactY, double impactZ) {
        this(bullet);
        this.debugImpact = true;
        this.x = impactX;
        this.y = impactY;
        this.z = impactZ;
    }

    private PacketProNavState(EntityBullet bullet, boolean f10, double impactX, double impactY, double impactZ) {
        this(bullet);
        this.debugTrail = true;
        this.debugImpact = true;
        this.debugF10 = f10;
        this.x = impactX;
        this.y = impactY;
        this.z = impactZ;
    }

    private PacketProNavState(EntityBullet bullet, boolean f10) {
        this(bullet);
        this.debugTrail = true;
        this.debugF10 = f10;
    }

    public static void send(EntityBullet bullet) {
        if (!bullet.field_70170_p.field_72995_K) {
            PacketProNavState packet = new PacketProNavState(bullet);
            if (packet.debugTrail) {
                FlansMod.getPacketHandler().sendToDimension(packet, bullet.field_71093_bK);
            } else {
                FlansMod.getPacketHandler().sendToTracking(packet, bullet);
            }
        }
    }

    public static void sendImpact(EntityBullet bullet, double x, double y, double z) {
        if (bullet != null && bullet.field_70170_p != null && !bullet.field_70170_p.field_72995_K && bullet.type != null && bullet.type.proNavDebugTrail) {
            FlansMod.getPacketHandler().sendToDimension(new PacketProNavState(bullet, x, y, z), bullet.field_71093_bK);
        }
    }

    public static void sendF10Debug(EntityBullet bullet) {
        if (bullet != null && bullet.field_70170_p != null && !bullet.field_70170_p.field_72995_K && bullet.type != null && bullet.type.weaponType == EnumWeaponType.MISSILE) {
            FlansMod.getPacketHandler().sendToDebugPlayers(new PacketProNavState(bullet, true), bullet.field_71093_bK);
        }
    }

    public static void sendF10Impact(EntityBullet bullet, double x, double y, double z) {
        if (bullet != null && bullet.field_70170_p != null && !bullet.field_70170_p.field_72995_K && bullet.type != null && bullet.type.weaponType == EnumWeaponType.MISSILE) {
            FlansMod.getPacketHandler().sendToDebugPlayers(new PacketProNavState(bullet, true, x, y, z), bullet.field_71093_bK);
        }
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.bulletId);
        data.writeInt(this.tick);
        data.writeInt(this.targetId);
        data.writeDouble(this.x);
        data.writeDouble(this.y);
        data.writeDouble(this.z);
        data.writeDouble(this.vx);
        data.writeDouble(this.vy);
        data.writeDouble(this.vz);
        data.writeBoolean(this.debugTrail);
        data.writeBoolean(this.debugImpact);
        data.writeBoolean(this.debugF10);
        data.writeBoolean(this.debugProNav);
        data.writeInt(this.debugTrailLength);
        data.writeInt(this.debugTrailLifetime);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.bulletId = data.readInt();
        this.tick = data.readInt();
        this.targetId = data.readInt();
        this.x = data.readDouble();
        this.y = data.readDouble();
        this.z = data.readDouble();
        this.vx = data.readDouble();
        this.vy = data.readDouble();
        this.vz = data.readDouble();
        this.debugTrail = data.readBoolean();
        this.debugImpact = data.readBoolean();
        this.debugF10 = data.readBoolean();
        this.debugProNav = data.readBoolean();
        this.debugTrailLength = data.readInt();
        this.debugTrailLifetime = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer player) {
        if (player == null || player.field_70170_p == null) {
            return;
        }
        if (this.debugTrail) {
            if (this.debugImpact) {
                if (this.debugF10) {
                    ProNavDebugTrailRenderer.recordF10ImpactNetwork(player.field_70170_p, this.bulletId, this.x, this.y, this.z, this.debugProNav, this.debugTrailLength, this.debugTrailLifetime);
                } else {
                    ProNavDebugTrailRenderer.recordImpactNetwork(player.field_70170_p, this.bulletId, this.x, this.y, this.z, this.debugProNav, this.debugTrailLength, this.debugTrailLifetime);
                }
            } else if (this.debugF10) {
                ProNavDebugTrailRenderer.recordF10Network(player.field_70170_p, this.bulletId, this.x, this.y, this.z, this.debugProNav, this.debugTrailLength, this.debugTrailLifetime);
            } else {
                ProNavDebugTrailRenderer.recordNetwork(player.field_70170_p, this.bulletId, this.x, this.y, this.z, this.debugProNav, this.debugTrailLength, this.debugTrailLifetime);
            }
        }
        if (this.debugImpact) {
            return;
        }
        Entity entity = player.field_70170_p.func_73045_a(this.bulletId);
        if (entity instanceof EntityBullet) {
            ((EntityBullet)entity).queueProNavState(this.tick, this.targetId, this.x, this.y, this.z, this.vx, this.vy, this.vz);
        }
    }
}

