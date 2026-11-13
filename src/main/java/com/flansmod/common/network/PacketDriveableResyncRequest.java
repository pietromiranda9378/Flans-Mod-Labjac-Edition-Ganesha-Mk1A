/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.internal.FMLNetworkHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.S1BPacketEntityAttach
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketDriveableDamage;
import com.flansmod.common.network.PacketPlaneControl;
import com.flansmod.common.network.PacketSeatUpdates;
import com.flansmod.common.network.PacketVehicleControl;
import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S1BPacketEntityAttach;

public class PacketDriveableResyncRequest
extends PacketBase {
    public static final double RESYNC_RANGE = 220.0;
    private static final double WHEEL_RESYNC_RANGE = 60.0;
    private static final long SERVER_REQUEST_COOLDOWN_MS = 2000L;
    private static final Map<String, Long> lastServerRequest = new HashMap<String, Long>();
    private int seatId = -1;
    private int driveableId;
    private boolean authoritativeMissing;

    public PacketDriveableResyncRequest() {
    }

    public PacketDriveableResyncRequest(int id) {
        this.driveableId = id;
    }

    public PacketDriveableResyncRequest(int seatEntityId, int driveableEntityId) {
        this.seatId = seatEntityId;
        this.driveableId = driveableEntityId;
    }

    private PacketDriveableResyncRequest(int seatEntityId, int driveableEntityId, boolean missing) {
        this.seatId = seatEntityId;
        this.driveableId = driveableEntityId;
        this.authoritativeMissing = missing;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.seatId);
        data.writeInt(this.driveableId);
        data.writeBoolean(this.authoritativeMissing);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.seatId = data.readInt();
        this.driveableId = data.readInt();
        this.authoritativeMissing = data.readBoolean();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void handleServerSide(EntityPlayerMP player) {
        boolean requesterOwnsSeat;
        EntityDriveable mountedDriveable;
        if (this.authoritativeMissing) {
            return;
        }
        Entity entity = player.field_70170_p.func_73045_a(this.driveableId);
        EntitySeat mountedSeat = player.field_70154_o instanceof EntitySeat ? (EntitySeat)player.field_70154_o : null;
        EntityDriveable entityDriveable = mountedDriveable = mountedSeat != null ? mountedSeat.driveable : null;
        if (!(entity instanceof EntityDriveable) && mountedDriveable != null && !mountedDriveable.field_70128_L && mountedDriveable.func_145782_y() == this.driveableId) {
            entity = mountedDriveable;
        }
        if (!(entity instanceof EntityDriveable)) {
            FlansMod.getPacketHandler().sendTo(new PacketDriveableResyncRequest(this.seatId, this.driveableId, true), player);
            return;
        }
        EntityDriveable driveable = (EntityDriveable)entity;
        boolean bl = requesterOwnsSeat = mountedSeat != null && mountedSeat.field_70153_n == player && mountedSeat.driveable == driveable;
        if (driveable.field_70128_L || driveable.legitimateDeathInProgress) {
            FlansMod.getPacketHandler().sendTo(new PacketDriveableResyncRequest(this.seatId, this.driveableId, true), player);
            return;
        }
        if (!requesterOwnsSeat) {
            return;
        }
        if (player.func_70068_e((Entity)driveable) > 48400.0) {
            return;
        }
        long now = System.currentTimeMillis();
        String requestKey = player.func_70005_c_() + ":" + this.driveableId;
        Entity[] entityArray = lastServerRequest;
        synchronized (lastServerRequest) {
            Long lastRequest = lastServerRequest.get(requestKey);
            if (lastRequest != null && now - lastRequest < 2000L) {
                // ** MonitorExit[entityArray] (shouldn't be in output)
                return;
            }
            lastServerRequest.put(requestKey, now);
            if (lastServerRequest.size() > 512) {
                lastServerRequest.clear();
            }
            // ** MonitorExit[entityArray] (shouldn't be in output)
            if (driveable instanceof EntityPlane) {
                ((EntityPlane)driveable).restoreFlightAfterSeatRecovery();
            } else if (driveable instanceof EntityVehicle) {
                driveable.throttle = 1.0f;
            }
            FlansMod.log("Resyncing occupied driveable for observer. player=" + player.func_70005_c_() + " driveable=" + this.driveableId);
            PacketDriveableResyncRequest.sendSpawnPacket(driveable, player);
            if (driveable.seats != null) {
                for (EntitySeat entitySeat : driveable.seats) {
                    if (entitySeat == null || entitySeat.field_70128_L) continue;
                    PacketDriveableResyncRequest.sendSpawnPacket(entitySeat, player);
                }
            }
            if (driveable.wheels != null && player.func_70068_e((Entity)driveable) <= 3600.0) {
                for (Entity entity2 : driveable.wheels) {
                    if (entity2 == null || entity2.field_70128_L) continue;
                    PacketDriveableResyncRequest.sendSpawnPacket(entity2, player);
                }
            }
            FlansMod.getPacketHandler().sendTo(new PacketDriveableDamage(driveable), player);
            if (driveable instanceof EntityPlane) {
                FlansMod.getPacketHandler().sendTo(new PacketPlaneControl(driveable), player);
            } else if (driveable instanceof EntityVehicle) {
                FlansMod.getPacketHandler().sendTo(new PacketVehicleControl(driveable), player);
            }
            if (driveable.seats != null) {
                for (Entity entity3 : driveable.seats) {
                    if (entity3 == null || entity3.field_70128_L) continue;
                    FlansMod.getPacketHandler().sendTo(new PacketSeatUpdates((EntitySeat)entity3), player);
                    if (entity3.field_70153_n == null) continue;
                    player.field_71135_a.func_147359_a((Packet)new S1BPacketEntityAttach(0, entity3.field_70153_n, entity3));
                }
            }
            return;
        }
    }

    private static void sendSpawnPacket(Entity entity, EntityPlayerMP player) {
        Packet packet = FMLNetworkHandler.getEntitySpawningPacket((Entity)entity);
        if (packet != null) {
            player.field_71135_a.func_147359_a(packet);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer player) {
        EntitySeat seat;
        if (!this.authoritativeMissing) {
            return;
        }
        Entity parent = player.field_70170_p.func_73045_a(this.driveableId);
        if (parent instanceof EntityDriveable && !parent.field_70128_L) {
            return;
        }
        Entity entity = player.field_70170_p.func_73045_a(this.seatId);
        EntitySeat entitySeat = seat = entity instanceof EntitySeat ? (EntitySeat)entity : null;
        if (seat == null && player.field_70154_o instanceof EntitySeat && player.field_70154_o.func_145782_y() == this.seatId) {
            seat = (EntitySeat)player.field_70154_o;
        }
        if (seat == null) {
            return;
        }
        if (seat.driveable != null && !seat.driveable.field_70128_L) {
            return;
        }
        FlansMod.log("CLIENT removing orphaned seat after authoritative server response. seat=" + this.seatId + " driveable=" + this.driveableId);
        if (player.field_70154_o == seat) {
            player.func_70078_a(null);
        }
        seat.func_70106_y();
    }
}

