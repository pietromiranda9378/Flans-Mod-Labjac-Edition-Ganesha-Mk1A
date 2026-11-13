/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.Mod$EventHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPromise
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.S13PacketDestroyEntities
 *  net.minecraft.network.play.server.S1BPacketEntityAttach
 */
package com.flansmod.common.eventhandlers;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.network.PacketModConfig;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import java.lang.reflect.Field;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S1BPacketEntityAttach;

public class PlayerLoginEventListener {
    public PlayerLoginEventListener() {
        FMLCommonHandler.instance().bus().register((Object)this);
    }

    @Mod.EventHandler
    @SubscribeEvent
    public void OnPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        FlansMod.packetHandler.sendTo(new PacketModConfig(), player);
        this.installSeatkickFilter(player);
    }

    private void installSeatkickFilter(EntityPlayerMP player) {
        try {
            NetworkManager manager = player.field_71135_a.field_147371_a;
            Channel channel = this.getChannel(manager);
            if (channel == null) {
                FlansMod.log("Failed to install Icarus V2 filter for " + player.func_70005_c_() + ": NetworkManager channel was null");
                return;
            }
            String handlerName = "flans_seatkick_filter";
            if (channel.pipeline().get(handlerName) == null) {
                channel.pipeline().addBefore("packet_handler", handlerName, (ChannelHandler)new SeatkickFilter(player));
                FlansMod.log("Installed Icarus V2 filter for " + player.func_70005_c_());
            }
        }
        catch (Throwable t) {
            FlansMod.log("Failed to install Icarus V2 filter for " + player.func_70005_c_());
            t.printStackTrace();
        }
    }

    private Channel getChannel(NetworkManager manager) {
        try {
            Field field = NetworkManager.class.getDeclaredField("channel");
            field.setAccessible(true);
            return (Channel)field.get(manager);
        }
        catch (Throwable field) {
            try {
                Field[] fields;
                for (Field field2 : fields = NetworkManager.class.getDeclaredFields()) {
                    if (!Channel.class.isAssignableFrom(field2.getType())) continue;
                    field2.setAccessible(true);
                    return (Channel)field2.get(manager);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return null;
        }
    }

    private static class SeatkickFilter
    extends ChannelDuplexHandler {
        private final EntityPlayerMP player;

        public SeatkickFilter(EntityPlayerMP player) {
            this.player = player;
        }

        public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
            S1BPacketEntityAttach packet;
            if (msg instanceof S1BPacketEntityAttach) {
                Entity riding;
                packet = (S1BPacketEntityAttach)msg;
                int attachType = this.getAttachType(packet);
                int attachedEntityId = this.getAttachEntityId(packet);
                int vehicleEntityId = this.getAttachVehicleId(packet);
                if (attachedEntityId == this.player.func_145782_y() && (riding = this.player.field_70154_o) instanceof EntitySeat) {
                    int isWrongVehicle;
                    EntitySeat seat = (EntitySeat)riding;
                    if (this.isSeatInLegitimateDeath(seat)) {
                        super.write(ctx, msg, promise);
                        return;
                    }
                    int realSeatId = seat.func_145782_y();
                    boolean isDetach = vehicleEntityId == -1;
                    int n = isWrongVehicle = vehicleEntityId != realSeatId ? 1 : 0;
                    if (isDetach || isWrongVehicle != 0) {
                        FlansMod.log("Blocked invalid attach/detach packet. Server still has player mounted. player=" + this.player.func_70005_c_() + " packetType=" + attachType + " packetPlayer=" + attachedEntityId + " packetVehicle=" + vehicleEntityId + " realSeat=" + realSeatId + " currentRiding=" + this.player.field_70154_o);
                        promise.setSuccess();
                        return;
                    }
                }
            }
            if (msg instanceof S1BPacketEntityAttach) {
                EntitySeat realSeat;
                packet = (S1BPacketEntityAttach)msg;
                int attachedEntityId = this.getAttachEntityId(packet);
                int vehicleEntityId = this.getAttachVehicleId(packet);
                Entity attached = this.player.field_70170_p.func_73045_a(attachedEntityId);
                if (attached != null && attached.field_70154_o instanceof EntitySeat && !this.isSeatInLegitimateDeath(realSeat = (EntitySeat)attached.field_70154_o) && this.isNearbyOccupiedDriveable(realSeat.driveable) && vehicleEntityId != realSeat.func_145782_y()) {
                    FlansMod.log("Blocked false observer detach packet. observer=" + this.player.func_70005_c_() + " rider=" + attachedEntityId + " packetSeat=" + vehicleEntityId + " realSeat=" + realSeat.func_145782_y());
                    promise.setSuccess();
                    return;
                }
            }
            if (msg instanceof S13PacketDestroyEntities) {
                EntitySeat seat;
                packet = (S13PacketDestroyEntities)msg;
                int[] ids = this.getDestroyEntityIds((S13PacketDestroyEntities)packet);
                Entity riding = this.player.field_70154_o;
                if (riding instanceof EntitySeat && !this.isSeatInLegitimateDeath(seat = (EntitySeat)riding) && seat.driveable != null && !seat.driveable.field_70128_L && seat.field_70153_n == this.player) {
                    int protectedSeatId = seat.func_145782_y();
                    int protectedDriveableId = seat.driveable.func_145782_y();
                    boolean containsProtected = false;
                    for (int id : ids) {
                        if (id != protectedSeatId && id != protectedDriveableId) continue;
                        containsProtected = true;
                        break;
                    }
                    if (containsProtected) {
                        ArrayList<Integer> filtered = new ArrayList<Integer>();
                        boolean blockedSeat = false;
                        boolean blockedDriveable = false;
                        for (int id : ids) {
                            if (id == protectedSeatId) {
                                blockedSeat = true;
                                continue;
                            }
                            if (id == protectedDriveableId) {
                                blockedDriveable = true;
                                continue;
                            }
                            filtered.add(id);
                        }
                        FlansMod.log("Blocked destroy packet for current mounted seat/driveable. player=" + this.player.func_70005_c_() + " seat=" + protectedSeatId + " driveable=" + protectedDriveableId + " blockedSeat=" + blockedSeat + " blockedDriveable=" + blockedDriveable + " originalCount=" + ids.length + " remainingCount=" + filtered.size());
                        if (filtered.isEmpty()) {
                            promise.setSuccess();
                            return;
                        }
                        int[] newIds = new int[filtered.size()];
                        for (int i = 0; i < filtered.size(); ++i) {
                            newIds[i] = (Integer)filtered.get(i);
                        }
                        msg = new S13PacketDestroyEntities(newIds);
                    }
                }
            }
            if (msg instanceof S13PacketDestroyEntities) {
                packet = (S13PacketDestroyEntities)msg;
                int[] ids = this.getDestroyEntityIds((S13PacketDestroyEntities)packet);
                ArrayList<Integer> filtered = new ArrayList<Integer>();
                int blocked = 0;
                for (int id : ids) {
                    if (this.isNearbyOccupiedDriveableEntity(id)) {
                        ++blocked;
                        continue;
                    }
                    filtered.add(id);
                }
                if (blocked > 0) {
                    FlansMod.log("Blocked false observer destroy packet. player=" + this.player.func_70005_c_() + " blocked=" + blocked);
                    if (filtered.isEmpty()) {
                        promise.setSuccess();
                        return;
                    }
                    int[] remaining = new int[filtered.size()];
                    for (int i = 0; i < filtered.size(); ++i) {
                        remaining[i] = (Integer)filtered.get(i);
                    }
                    msg = new S13PacketDestroyEntities(remaining);
                }
            }
            super.write(ctx, msg, promise);
        }

        private boolean isNearbyOccupiedDriveableEntity(int entityId) {
            Entity entity = this.player.field_70170_p.func_73045_a(entityId);
            EntityDriveable driveable = null;
            if (entity instanceof EntityDriveable) {
                driveable = (EntityDriveable)entity;
            } else if (entity instanceof EntitySeat) {
                driveable = ((EntitySeat)entity).driveable;
            }
            return this.isNearbyOccupiedDriveable(driveable);
        }

        private boolean isNearbyOccupiedDriveable(EntityDriveable driveable) {
            if (driveable == null || driveable.field_70128_L || driveable.legitimateDeathInProgress || driveable.seats == null) {
                return false;
            }
            if (this.player.func_70068_e((Entity)driveable) > 48400.0) {
                return false;
            }
            if (!this.player.func_71121_q().func_73040_p().func_72694_a(this.player, driveable.field_70176_ah, driveable.field_70164_aj)) {
                return false;
            }
            for (EntitySeat seat : driveable.seats) {
                if (seat == null || !(seat.field_70153_n instanceof EntityPlayer)) continue;
                return true;
            }
            return false;
        }

        private boolean isSeatInLegitimateDeath(EntitySeat seat) {
            if (seat == null) {
                return true;
            }
            if (seat.field_70128_L) {
                return true;
            }
            EntityDriveable driveable = seat.driveable;
            if (driveable == null) {
                return true;
            }
            if (driveable.field_70128_L) {
                return true;
            }
            return driveable.legitimateDeathInProgress;
        }

        private int getAttachType(S1BPacketEntityAttach packet) {
            return this.getIntField(packet, "field_149408_a", 0);
        }

        private int getAttachEntityId(S1BPacketEntityAttach packet) {
            return this.getIntField(packet, "field_149406_b", 1);
        }

        private int getAttachVehicleId(S1BPacketEntityAttach packet) {
            return this.getIntField(packet, "field_149407_c", 2);
        }

        private int getIntField(Object obj, String preferredName, int fallbackIndex) {
            try {
                Field field = obj.getClass().getDeclaredField(preferredName);
                field.setAccessible(true);
                return field.getInt(obj);
            }
            catch (Throwable field) {
                try {
                    Field[] fields = obj.getClass().getDeclaredFields();
                    int seen = 0;
                    for (Field field2 : fields) {
                        if (field2.getType() != Integer.TYPE) continue;
                        if (seen == fallbackIndex) {
                            field2.setAccessible(true);
                            return field2.getInt(obj);
                        }
                        ++seen;
                    }
                }
                catch (Throwable t) {
                    FlansMod.log("Failed to read int field from " + obj.getClass().getName());
                    t.printStackTrace();
                }
                return -999999;
            }
        }

        private int[] getDestroyEntityIds(S13PacketDestroyEntities packet) {
            try {
                Field field = S13PacketDestroyEntities.class.getDeclaredField("field_149100_a");
                field.setAccessible(true);
                return (int[])field.get(packet);
            }
            catch (Throwable t) {
                FlansMod.log("Failed to read S13PacketDestroyEntities.field_149100_a");
                t.printStackTrace();
                return new int[0];
            }
        }
    }
}

