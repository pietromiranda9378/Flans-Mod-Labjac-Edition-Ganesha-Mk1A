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

import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketPlaneAnimator
extends PacketBase {
    public int entityId;
    public float wingPosx;
    public float wingPosy;
    public float wingPosz;
    public float wingRotx;
    public float wingRoty;
    public float wingRotz;
    public float wingWheelPosx;
    public float wingWheelPosy;
    public float wingWheelPosz;
    public float wingWheelRotx;
    public float wingWheelRoty;
    public float wingWheelRotz;
    public float wheelCoverPosx;
    public float wheelCoverPosy;
    public float wheelCoverPosz;
    public float wheelCoverRotx;
    public float wheelCoverRoty;
    public float wheelCoverRotz;
    public float coreWheelPosx;
    public float coreWheelPosy;
    public float coreWheelPosz;
    public float coreWheelRotx;
    public float coreWheelRoty;
    public float coreWheelRotz;
    public float tailWheelPosx;
    public float tailWheelPosy;
    public float tailWheelPosz;
    public float tailWheelRotx;
    public float tailWheelRoty;
    public float tailWheelRotz;
    public float wingFlapPosx;
    public float wingFlapPosy;
    public float wingFlapPosz;
    public float wingFlapRotx;
    public float wingFlapRoty;
    public float wingFlapRotz;
    public float doorPosx;
    public float doorPosy;
    public float doorPosz;
    public float doorRotx;
    public float doorRoty;
    public float doorRotz;

    public PacketPlaneAnimator() {
    }

    public PacketPlaneAnimator(EntityPlane plane) {
        this.entityId = plane.func_145782_y();
        this.wingPosx = plane.wingPos.x;
        this.wingRotx = plane.wingRot.x;
        this.wingWheelPosx = plane.wingWheelPos.x;
        this.wingWheelRotx = plane.wingWheelRot.x;
        this.wheelCoverPosx = plane.wheelCoverPos.x;
        this.wheelCoverRotx = plane.wheelCoverRot.x;
        this.coreWheelPosx = plane.coreWheelPos.x;
        this.coreWheelRotx = plane.coreWheelRot.x;
        this.tailWheelPosx = plane.tailWheelPos.x;
        this.tailWheelRotx = plane.tailWheelRot.x;
        this.wingFlapPosx = plane.wingFlapPos.x;
        this.wingFlapRotx = plane.wingFlapRot.x;
        this.doorPosx = plane.doorPos.x;
        this.doorRotx = plane.doorRot.x;
        this.wingPosy = plane.wingPos.y;
        this.wingRoty = plane.wingRot.y;
        this.wingWheelPosy = plane.wingWheelPos.y;
        this.wingWheelRoty = plane.wingWheelRot.y;
        this.wheelCoverPosx = plane.wheelCoverPos.y;
        this.wheelCoverRotx = plane.wheelCoverRot.y;
        this.coreWheelPosy = plane.coreWheelPos.y;
        this.coreWheelRoty = plane.coreWheelRot.y;
        this.tailWheelPosy = plane.tailWheelPos.y;
        this.tailWheelRoty = plane.tailWheelRot.y;
        this.wingFlapPosy = plane.wingFlapPos.y;
        this.wingFlapRoty = plane.wingFlapRot.y;
        this.doorPosy = plane.doorPos.y;
        this.doorRoty = plane.doorRot.y;
        this.wingPosz = plane.wingPos.z;
        this.wingRotz = plane.wingRot.z;
        this.wingWheelPosz = plane.wingWheelPos.z;
        this.wingWheelRotz = plane.wingWheelRot.z;
        this.wheelCoverPosx = plane.wheelCoverPos.z;
        this.wheelCoverRotx = plane.wheelCoverRot.z;
        this.coreWheelPosz = plane.coreWheelPos.z;
        this.coreWheelRotz = plane.coreWheelRot.z;
        this.tailWheelPosz = plane.tailWheelPos.z;
        this.tailWheelRotz = plane.tailWheelRot.z;
        this.wingFlapPosz = plane.wingFlapPos.z;
        this.wingFlapRotz = plane.wingFlapRot.z;
        this.doorPosz = plane.doorPos.z;
        this.doorRotz = plane.doorRot.z;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        data.writeFloat(this.wingPosx);
        data.writeFloat(this.wingPosy);
        data.writeFloat(this.wingPosz);
        data.writeFloat(this.wingRotx);
        data.writeFloat(this.wingRoty);
        data.writeFloat(this.wingRotz);
        data.writeFloat(this.wingWheelPosx);
        data.writeFloat(this.wingWheelPosy);
        data.writeFloat(this.wingWheelPosz);
        data.writeFloat(this.wingWheelRotx);
        data.writeFloat(this.wingWheelRoty);
        data.writeFloat(this.wingWheelRotz);
        data.writeFloat(this.wheelCoverPosx);
        data.writeFloat(this.wheelCoverPosy);
        data.writeFloat(this.wheelCoverPosz);
        data.writeFloat(this.wheelCoverRotx);
        data.writeFloat(this.wheelCoverRoty);
        data.writeFloat(this.wheelCoverRotz);
        data.writeFloat(this.coreWheelPosx);
        data.writeFloat(this.coreWheelPosy);
        data.writeFloat(this.coreWheelPosz);
        data.writeFloat(this.coreWheelRotx);
        data.writeFloat(this.coreWheelRoty);
        data.writeFloat(this.coreWheelRotz);
        data.writeFloat(this.tailWheelPosx);
        data.writeFloat(this.tailWheelPosy);
        data.writeFloat(this.tailWheelPosz);
        data.writeFloat(this.tailWheelRotx);
        data.writeFloat(this.tailWheelRoty);
        data.writeFloat(this.tailWheelRotz);
        data.writeFloat(this.wingFlapPosx);
        data.writeFloat(this.wingFlapPosy);
        data.writeFloat(this.wingFlapPosz);
        data.writeFloat(this.wingFlapRotx);
        data.writeFloat(this.wingFlapRoty);
        data.writeFloat(this.wingFlapRotz);
        data.writeFloat(this.doorPosx);
        data.writeFloat(this.doorPosy);
        data.writeFloat(this.doorPosz);
        data.writeFloat(this.doorRotx);
        data.writeFloat(this.doorRoty);
        data.writeFloat(this.doorRotz);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        this.wingPosx = data.readFloat();
        this.wingPosy = data.readFloat();
        this.wingPosz = data.readFloat();
        this.wingRotx = data.readFloat();
        this.wingRoty = data.readFloat();
        this.wingRotz = data.readFloat();
        this.wingWheelPosx = data.readFloat();
        this.wingWheelPosy = data.readFloat();
        this.wingWheelPosz = data.readFloat();
        this.wingWheelRotx = data.readFloat();
        this.wingWheelRoty = data.readFloat();
        this.wingWheelRotz = data.readFloat();
        this.wheelCoverPosx = data.readFloat();
        this.wheelCoverPosy = data.readFloat();
        this.wheelCoverPosz = data.readFloat();
        this.wheelCoverRotx = data.readFloat();
        this.wheelCoverRoty = data.readFloat();
        this.wheelCoverRotz = data.readFloat();
        this.coreWheelPosx = data.readFloat();
        this.coreWheelPosy = data.readFloat();
        this.coreWheelPosz = data.readFloat();
        this.coreWheelRotx = data.readFloat();
        this.coreWheelRoty = data.readFloat();
        this.coreWheelRotz = data.readFloat();
        this.tailWheelPosx = data.readFloat();
        this.tailWheelPosy = data.readFloat();
        this.tailWheelPosz = data.readFloat();
        this.tailWheelRotx = data.readFloat();
        this.tailWheelRoty = data.readFloat();
        this.tailWheelRotz = data.readFloat();
        this.wingFlapPosx = data.readFloat();
        this.wingFlapPosy = data.readFloat();
        this.wingFlapPosz = data.readFloat();
        this.wingFlapRotx = data.readFloat();
        this.wingFlapRoty = data.readFloat();
        this.wingFlapRotz = data.readFloat();
        this.doorPosx = data.readFloat();
        this.doorPosy = data.readFloat();
        this.doorPosz = data.readFloat();
        this.doorRotx = data.readFloat();
        this.doorRoty = data.readFloat();
        this.doorRotz = data.readFloat();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        EntityPlane plane = null;
        for (Object obj : playerEntity.field_70170_p.field_72996_f) {
            if (!(obj instanceof EntityPlane) || ((Entity)obj).func_145782_y() != this.entityId) continue;
            plane = (EntityPlane)obj;
            break;
        }
        if (plane != null) {
            this.updateDriveable(plane, false);
        }
    }

    protected void updateDriveable(EntityPlane plane, boolean clientSide) {
        plane.wingPos = new Vector3f(this.wingPosx, this.wingPosy, this.wingPosz);
        plane.wingRot = new Vector3f(this.wingRotx, this.wingRoty, this.wingRotz);
        plane.wingWheelPos = new Vector3f(this.wingWheelPosx, this.wingWheelPosy, this.wingWheelPosz);
        plane.wingWheelRot = new Vector3f(this.wingWheelRotx, this.wingWheelRoty, this.wingWheelRotz);
        plane.wheelCoverPos = new Vector3f(this.wheelCoverPosx, this.wheelCoverPosy, this.wheelCoverPosz);
        plane.wheelCoverRot = new Vector3f(this.wheelCoverRotx, this.wheelCoverRoty, this.wheelCoverRotz);
        plane.coreWheelPos = new Vector3f(this.coreWheelPosx, this.coreWheelPosy, this.coreWheelPosz);
        plane.coreWheelRot = new Vector3f(this.coreWheelRotx, this.coreWheelRoty, this.coreWheelRotz);
        plane.tailWheelPos = new Vector3f(this.tailWheelPosx, this.tailWheelPosy, this.tailWheelPosz);
        plane.tailWheelRot = new Vector3f(this.tailWheelRotx, this.tailWheelRoty, this.tailWheelRotz);
        plane.wingFlapPos = new Vector3f(this.wingFlapPosx, this.wingFlapPosy, this.wingFlapPosz);
        plane.wingFlapRot = new Vector3f(this.wingFlapRotx, this.wingFlapRoty, this.wingFlapRotz);
        plane.doorPos = new Vector3f(this.doorPosx, this.doorPosy, this.doorPosz);
        plane.doorRot = new Vector3f(this.doorRotx, this.doorRoty, this.doorRotz);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (clientPlayer == null || clientPlayer.field_70170_p == null) {
            return;
        }
        EntityPlane plane = null;
        for (Object obj : clientPlayer.field_70170_p.field_72996_f) {
            if (!(obj instanceof EntityPlane) || ((Entity)obj).func_145782_y() != this.entityId) continue;
            plane = (EntityPlane)obj;
            if (plane.seats[0] == null || plane.seats[0].field_70153_n != clientPlayer) break;
            return;
        }
        if (plane != null) {
            this.updateDriveable(plane, true);
        }
    }
}

