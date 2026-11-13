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

public class PacketTopAttackState
extends PacketBase {
    private int bulletId;
    private int targetId;
    private float aimX;
    private float aimY;
    private float aimZ;
    private double motionX;
    private double motionY;
    private double motionZ;
    private boolean clearTerminal;

    public PacketTopAttackState() {
    }

    private PacketTopAttackState(EntityBullet bullet, EntityDriveable target, Vector3f aim) {
        this.bulletId = bullet.func_145782_y();
        this.targetId = target == null ? -1 : target.func_145782_y();
        this.aimX = aim.x;
        this.aimY = aim.y;
        this.aimZ = aim.z;
        this.motionX = bullet.field_70159_w;
        this.motionY = bullet.field_70181_x;
        this.motionZ = bullet.field_70179_y;
    }

    private PacketTopAttackState(EntityBullet bullet, boolean clearTerminal) {
        this.bulletId = bullet.func_145782_y();
        this.targetId = -1;
        this.motionX = bullet.field_70159_w;
        this.motionY = bullet.field_70181_x;
        this.motionZ = bullet.field_70179_y;
        this.clearTerminal = clearTerminal;
    }

    public static void send(EntityBullet bullet, EntityDriveable target, Vector3f aim) {
        FlansMod.getPacketHandler().sendToAllAround(new PacketTopAttackState(bullet, target, aim), bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 512.0f, bullet.field_71093_bK);
    }

    public static void sendRelease(EntityBullet bullet) {
        FlansMod.getPacketHandler().sendToAllAround(new PacketTopAttackState(bullet, true), bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 512.0f, bullet.field_71093_bK);
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.bulletId);
        data.writeInt(this.targetId);
        data.writeFloat(this.aimX);
        data.writeFloat(this.aimY);
        data.writeFloat(this.aimZ);
        data.writeDouble(this.motionX);
        data.writeDouble(this.motionY);
        data.writeDouble(this.motionZ);
        data.writeBoolean(this.clearTerminal);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.bulletId = data.readInt();
        this.targetId = data.readInt();
        this.aimX = data.readFloat();
        this.aimY = data.readFloat();
        this.aimZ = data.readFloat();
        this.motionX = data.readDouble();
        this.motionY = data.readDouble();
        this.motionZ = data.readDouble();
        this.clearTerminal = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer player) {
        Entity target;
        if (player == null || player.field_70170_p == null) {
            return;
        }
        Entity bullet = player.field_70170_p.func_73045_a(this.bulletId);
        Entity entity = target = this.targetId < 0 ? null : player.field_70170_p.func_73045_a(this.targetId);
        if (bullet instanceof EntityBullet) {
            if (this.clearTerminal) {
                ((EntityBullet)bullet).clearFlyOverTopAttack(this.motionX, this.motionY, this.motionZ);
            } else {
                ((EntityBullet)bullet).syncFlyOverTopAttack(target instanceof EntityDriveable ? (EntityDriveable)target : null, new Vector3f(this.aimX, this.aimY, this.aimZ), this.motionX, this.motionY, this.motionZ);
            }
        }
    }
}

