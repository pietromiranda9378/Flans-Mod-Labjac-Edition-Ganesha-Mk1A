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
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketDriveableGUI
extends PacketBase {
    public int guiID;
    public int driveableEntityId = -1;
    public static final int REMOTE_GUI_SENTINEL = 1380208197;

    public PacketDriveableGUI() {
    }

    public PacketDriveableGUI(int i) {
        this.guiID = i;
    }

    public PacketDriveableGUI(int i, int entityId) {
        this.guiID = i;
        this.driveableEntityId = entityId;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.guiID);
        data.writeInt(this.driveableEntityId);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.guiID = data.readInt();
        this.driveableEntityId = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        EntityPlane plane;
        EntityDriveable d = null;
        boolean remote = false;
        if (playerEntity.field_70154_o instanceof EntitySeat) {
            d = ((EntitySeat)playerEntity.field_70154_o).driveable;
        } else if (this.driveableEntityId >= 0 && playerEntity.field_70170_p.func_73045_a(this.driveableEntityId) instanceof EntityPlane && (plane = (EntityPlane)playerEntity.field_70170_p.func_73045_a(this.driveableEntityId)).isRemoteControlledBy((EntityPlayer)playerEntity)) {
            d = plane;
            remote = true;
        }
        if (d != null) {
            int x = remote ? d.func_145782_y() : d.field_70176_ah;
            int y = remote ? 1380208197 : d.field_70162_ai;
            int z = remote ? 0 : d.field_70164_aj;
            switch (this.guiID) {
                case 0: {
                    playerEntity.openGui((Object)FlansMod.INSTANCE, 6, playerEntity.field_70170_p, x, y, z);
                    break;
                }
                case 1: {
                    playerEntity.openGui((Object)FlansMod.INSTANCE, 7, playerEntity.field_70170_p, x, y, z);
                    break;
                }
                case 2: {
                    playerEntity.openGui((Object)FlansMod.INSTANCE, 8, playerEntity.field_70170_p, x, y, z);
                    break;
                }
                case 3: {
                    playerEntity.openGui((Object)FlansMod.INSTANCE, 9, playerEntity.field_70170_p, x, y, z);
                    break;
                }
                case 4: {
                    playerEntity.openGui((Object)FlansMod.INSTANCE, 10, playerEntity.field_70170_p, x, y, z);
                    break;
                }
                case 5: {
                    playerEntity.openGui((Object)FlansMod.INSTANCE, 12, playerEntity.field_70170_p, x, y, z);
                }
            }
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansMod.log("Received GUI open packet on client. Skipping.");
    }
}

