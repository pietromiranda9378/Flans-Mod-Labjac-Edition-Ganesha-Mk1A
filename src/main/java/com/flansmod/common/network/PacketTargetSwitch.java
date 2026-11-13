/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.network;

import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketPlaySound;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class PacketTargetSwitch
extends PacketBase {
    public int entityidTarget;
    public int entityidTarget2;
    public int DriveableID;

    public PacketTargetSwitch() {
    }

    public PacketTargetSwitch(int entityid, int entityid2, int DriveableID) {
        this.entityidTarget = entityid;
        this.entityidTarget2 = entityid2;
        this.DriveableID = DriveableID;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityidTarget);
        data.writeInt(this.entityidTarget2);
        data.writeInt(this.DriveableID);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityidTarget = data.readInt();
        this.entityidTarget2 = data.readInt();
        this.DriveableID = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        Entity LockedTarget = null;
        Entity ToggleLocked = null;
        Entity Vehicle = null;
        if (this.DriveableID != 25843) {
            Vehicle = playerEntity.field_70170_p.func_73045_a(this.DriveableID);
        }
        if (Vehicle != null && Vehicle instanceof EntityDriveable) {
            LockedTarget = ((EntityDriveable)Vehicle).LockedTarget;
            ToggleLocked = ((EntityDriveable)Vehicle).ToggleLocked;
        } else {
            if (this.entityidTarget != 25843) {
                LockedTarget = playerEntity.field_70170_p.func_73045_a(this.entityidTarget);
            }
            if (this.entityidTarget2 != 25843) {
                ToggleLocked = playerEntity.field_70170_p.func_73045_a(this.entityidTarget2);
            }
        }
        if (LockedTarget != null) {
            this.entityidTarget = LockedTarget.func_145782_y();
        }
        if (ToggleLocked != null) {
            this.entityidTarget2 = ToggleLocked.func_145782_y();
        }
        if (Vehicle instanceof EntityDriveable) {
            if (LockedTarget != null && ToggleLocked != null) {
                PacketPlaySound.sendSoundPacket(playerEntity.field_70165_t, playerEntity.field_70163_u, playerEntity.field_70161_v, 10.0, playerEntity.field_71093_bK, "AnalogComputerSound", false);
                Entity temporary = ToggleLocked;
                ToggleLocked = LockedTarget;
                LockedTarget = temporary;
                if (playerEntity != null) {
                    if (LockedTarget != null && LockedTarget instanceof EntityDriveable && ((EntityDriveable)LockedTarget).getDriveableType() != null) {
                        playerEntity.func_145747_a((IChatComponent)new ChatComponentText("Switching Target to " + ((EntityDriveable)LockedTarget).getDriveableType().name));
                    } else {
                        playerEntity.func_145747_a((IChatComponent)new ChatComponentText("Switching Target"));
                    }
                }
            } else if (LockedTarget != null && ToggleLocked == null) {
                ToggleLocked = LockedTarget;
                LockedTarget = null;
                if (playerEntity != null) {
                    playerEntity.func_145747_a((IChatComponent)new ChatComponentText("Acquiring Target to Switch to"));
                }
            } else if (ToggleLocked != null && LockedTarget != null) {
                LockedTarget = ToggleLocked;
                if (playerEntity != null) {
                    if (LockedTarget != null && LockedTarget instanceof EntityDriveable && ((EntityDriveable)LockedTarget).getDriveableType() != null) {
                        playerEntity.func_145747_a((IChatComponent)new ChatComponentText("Switching Target to " + ((EntityDriveable)LockedTarget).getDriveableType().name));
                    } else {
                        playerEntity.func_145747_a((IChatComponent)new ChatComponentText("Switching Target"));
                    }
                }
            } else {
                playerEntity.func_145747_a((IChatComponent)new ChatComponentText("No Valid Targets to Switch to"));
            }
        }
        if (Vehicle != null && Vehicle instanceof EntityDriveable) {
            ((EntityDriveable)Vehicle).LockedTarget = LockedTarget;
            ((EntityDriveable)Vehicle).ToggleLocked = ToggleLocked;
        }
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        Entity LockedTarget = null;
        Entity ToggleLocked = null;
        Entity Vehicle = null;
        Vehicle = clientPlayer.field_70170_p.func_73045_a(this.DriveableID);
        if (this.entityidTarget != 25843) {
            LockedTarget = clientPlayer.field_70170_p.func_73045_a(this.entityidTarget);
        }
        if (this.entityidTarget2 != 25843) {
            ToggleLocked = clientPlayer.field_70170_p.func_73045_a(this.entityidTarget2);
        }
        if (Vehicle instanceof EntityDriveable) {
            EntityDriveable trueVehicle = (EntityDriveable)Vehicle;
            trueVehicle.LockedTarget = LockedTarget;
            trueVehicle.ToggleLocked = ToggleLocked;
        }
    }
}

