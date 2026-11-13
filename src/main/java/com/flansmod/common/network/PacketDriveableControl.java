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
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketDriveableResyncRequest;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketDriveableControl
extends PacketBase {
    private static final int MISSING_UPDATES_BEFORE_REQUEST = 3;
    private static final long CLIENT_REQUEST_COOLDOWN_MS = 4000L;
    private static final Map<Integer, Integer> clientMissingUpdates = new HashMap<Integer, Integer>();
    private static final Map<Integer, Long> clientLastRequest = new HashMap<Integer, Long>();
    public int entityId;
    public double posX;
    public double posY;
    public double posZ;
    public double prevPosX;
    public double prevPosY;
    public double prevPosZ;
    public float yaw;
    public float pitch;
    public float roll;
    public double motX;
    public double motY;
    public double motZ;
    public float avelx;
    public float avely;
    public float avelz;
    public float throttle;
    public float throttlePeepee;
    public float pitchSignal;
    public float yawSignal;
    public int bouyancy;
    public int morale;
    public int landBrake;
    public int catapult;
    public int thermalTimer;
    public int scopeTimer;
    public float fuelInTank;
    public int sinkLimit;
    public int sinkingTimer;
    public int repairLimit;
    public int repairingTimer;
    public float steeringYaw;
    public float recoilPos;
    public float lastRecoilPos;
    public float propAngle;
    public float prevPropAngle;
    public float rotorAngle;
    public float prevRotorAngle;
    public boolean flare;
    public boolean activeRadar;
    public boolean repairerino;
    public boolean afterBurning;
    public boolean mounted;
    public boolean canFire;
    public boolean reload;
    public int stage;
    public int stageDelay;
    public int deployingTroops;
    public int suckingTroops;

    public PacketDriveableControl() {
    }

    public PacketDriveableControl(EntityDriveable driveable) {
        this.entityId = driveable.func_145782_y();
        this.posX = driveable.field_70165_t;
        this.posY = driveable.field_70163_u;
        this.posZ = driveable.field_70161_v;
        this.prevPosX = driveable.field_70169_q;
        this.prevPosY = driveable.field_70167_r;
        this.prevPosZ = driveable.field_70166_s;
        this.yaw = driveable.axes.getYaw();
        this.pitch = driveable.axes.getPitch();
        this.roll = driveable.axes.getRoll();
        this.motX = driveable.field_70159_w;
        this.motY = driveable.field_70181_x;
        this.motZ = driveable.field_70179_y;
        this.avelx = driveable.angularVelocity.x;
        this.avely = driveable.angularVelocity.y;
        this.avelz = driveable.angularVelocity.z;
        this.throttle = driveable.throttle;
        this.throttlePeepee = driveable.throttlePeepee;
        this.pitchSignal = driveable.pitchSignal;
        this.yawSignal = driveable.yawSignal;
        this.morale = driveable.driveableData.morale;
        this.landBrake = driveable.driveableData.landBrake;
        this.catapult = driveable.driveableData.catapult;
        this.thermalTimer = driveable.driveableData.thermalTimer;
        this.scopeTimer = driveable.driveableData.scopeTimer;
        this.fuelInTank = driveable.driveableData.fuelInTank;
        this.sinkingTimer = driveable.driveableData.sinkingTimer;
        this.sinkLimit = driveable.driveableData.sinkLimit;
        this.repairingTimer = driveable.driveableData.repairingTimer;
        this.repairLimit = driveable.driveableData.repairLimit;
        this.recoilPos = driveable.recoilPos;
        this.lastRecoilPos = driveable.lastRecoilPos;
        this.flare = driveable.ticksFlareUsing > 0;
        this.activeRadar = driveable.activeRadar;
        this.deployingTroops = driveable.deployingTroops;
        this.suckingTroops = driveable.suckingTroops;
        this.repairerino = driveable.ticksRepairing > 0;
        this.afterBurning = driveable.afterBurning;
        this.mounted = driveable.mounted;
        if (driveable instanceof EntityVehicle) {
            EntityVehicle veh = (EntityVehicle)driveable;
            this.steeringYaw = veh.wheelsYaw;
        } else if (driveable instanceof EntityPlane) {
            EntityPlane plane = (EntityPlane)driveable;
            this.steeringYaw = plane.flapsYaw;
        }
        this.propAngle = driveable.propAngle;
        this.prevPropAngle = driveable.prevPropAngle;
        this.rotorAngle = driveable.rotorAngle;
        this.prevRotorAngle = driveable.prevRotorAngle;
        this.stage = driveable.stage;
        this.stageDelay = driveable.reloadAnimTime;
        this.canFire = driveable.canFireIT1;
        this.reload = driveable.reloadingDrakon;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityId);
        data.writeDouble(this.posX);
        data.writeDouble(this.posY);
        data.writeDouble(this.posZ);
        data.writeDouble(this.prevPosX);
        data.writeDouble(this.prevPosY);
        data.writeDouble(this.prevPosZ);
        data.writeFloat(this.yaw);
        data.writeFloat(this.pitch);
        data.writeFloat(this.roll);
        data.writeDouble(this.motX);
        data.writeDouble(this.motY);
        data.writeDouble(this.motZ);
        data.writeFloat(this.avelx);
        data.writeFloat(this.avely);
        data.writeFloat(this.avelz);
        data.writeFloat(this.throttle);
        data.writeFloat(this.throttlePeepee);
        data.writeFloat(this.pitchSignal);
        data.writeFloat(this.yawSignal);
        data.writeInt(this.morale);
        data.writeInt(this.landBrake);
        data.writeInt(this.catapult);
        data.writeInt(this.thermalTimer);
        data.writeInt(this.scopeTimer);
        data.writeInt(this.bouyancy);
        data.writeFloat(this.fuelInTank);
        data.writeInt(this.sinkingTimer);
        data.writeInt(this.sinkLimit);
        data.writeInt(this.repairingTimer);
        data.writeInt(this.repairLimit);
        data.writeFloat(this.steeringYaw);
        data.writeFloat(this.recoilPos);
        data.writeFloat(this.lastRecoilPos);
        data.writeFloat(this.propAngle);
        data.writeFloat(this.prevPropAngle);
        data.writeFloat(this.rotorAngle);
        data.writeFloat(this.prevRotorAngle);
        data.writeBoolean(this.flare);
        data.writeBoolean(this.activeRadar);
        data.writeInt(this.deployingTroops);
        data.writeInt(this.suckingTroops);
        data.writeBoolean(this.repairerino);
        data.writeBoolean(this.afterBurning);
        data.writeBoolean(this.mounted);
        data.writeInt(this.stage);
        data.writeInt(this.stageDelay);
        data.writeBoolean(this.canFire);
        data.writeBoolean(this.reload);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityId = data.readInt();
        this.posX = data.readDouble();
        this.posY = data.readDouble();
        this.posZ = data.readDouble();
        this.prevPosX = data.readDouble();
        this.prevPosY = data.readDouble();
        this.prevPosZ = data.readDouble();
        this.yaw = data.readFloat();
        this.pitch = data.readFloat();
        this.roll = data.readFloat();
        this.motX = data.readDouble();
        this.motY = data.readDouble();
        this.motZ = data.readDouble();
        this.avelx = data.readFloat();
        this.avely = data.readFloat();
        this.avelz = data.readFloat();
        this.throttle = data.readFloat();
        this.throttlePeepee = data.readFloat();
        this.pitchSignal = data.readFloat();
        this.yawSignal = data.readFloat();
        this.morale = data.readInt();
        this.landBrake = data.readInt();
        this.catapult = data.readInt();
        this.thermalTimer = data.readInt();
        this.scopeTimer = data.readInt();
        this.bouyancy = data.readInt();
        this.fuelInTank = data.readFloat();
        this.sinkingTimer = data.readInt();
        this.sinkLimit = data.readInt();
        this.repairingTimer = data.readInt();
        this.repairLimit = data.readInt();
        this.steeringYaw = data.readFloat();
        this.recoilPos = data.readFloat();
        this.lastRecoilPos = data.readFloat();
        this.propAngle = data.readFloat();
        this.prevPropAngle = data.readFloat();
        this.rotorAngle = data.readFloat();
        this.prevRotorAngle = data.readFloat();
        this.flare = data.readBoolean();
        this.activeRadar = data.readBoolean();
        this.deployingTroops = data.readInt();
        this.suckingTroops = data.readInt();
        this.repairerino = data.readBoolean();
        this.afterBurning = data.readBoolean();
        this.mounted = data.readBoolean();
        this.stage = data.readInt();
        this.stageDelay = data.readInt();
        this.canFire = data.readBoolean();
        this.reload = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        EntityDriveable driveable = null;
        for (Object obj : playerEntity.field_70170_p.field_72996_f) {
            if (!(obj instanceof EntityDriveable) || ((Entity)obj).func_145782_y() != this.entityId) continue;
            driveable = (EntityDriveable)obj;
            break;
        }
        if (driveable instanceof EntityPlane && ((EntityPlane)driveable).isRemoteDrone()) {
            return;
        }
        if (driveable != null) {
            this.updateDriveable(driveable, false);
        }
    }

    protected void updateDriveable(EntityDriveable driveable, boolean clientSide) {
        driveable.setPositionRotationAndMotion(this.posX, this.posY, this.posZ, this.yaw, this.pitch, this.roll, this.motX, this.motY, this.motZ, this.avelx, this.avely, this.avelz, this.throttle, this.steeringYaw, this.throttlePeepee);
        driveable.pitchSignal = this.pitchSignal;
        driveable.yawSignal = this.yawSignal;
        if (!(clientSide && driveable instanceof EntityPlane && ((EntityPlane)driveable).isRemoteDrone())) {
            driveable.field_70169_q = this.prevPosX;
            driveable.field_70167_r = this.prevPosY;
            driveable.field_70166_s = this.prevPosZ;
        }
        driveable.driveableData.fuelInTank = this.fuelInTank;
        driveable.driveableData.sinkingTimer = this.sinkingTimer;
        driveable.driveableData.repairingTimer = this.repairingTimer;
        driveable.recoilPos = this.recoilPos;
        driveable.lastRecoilPos = this.lastRecoilPos;
        driveable.propAngle = this.propAngle;
        driveable.prevPropAngle = this.propAngle;
        driveable.rotorAngle = this.rotorAngle;
        driveable.prevRotorAngle = this.prevRotorAngle;
        driveable.varFlare = this.flare;
        driveable.activeRadar = this.activeRadar;
        driveable.deployingTroops = this.deployingTroops;
        driveable.suckingTroops = this.suckingTroops;
        driveable.varRepair = this.repairerino;
        driveable.afterBurning = this.afterBurning;
        driveable.mounted = this.mounted;
        driveable.driveableData.morale = this.morale;
        driveable.driveableData.landBrake = this.landBrake;
        driveable.driveableData.catapult = this.catapult;
        driveable.driveableData.sinkLimit = this.sinkLimit;
        driveable.driveableData.repairLimit = this.repairLimit;
        driveable.driveableData.thermalTimer = this.thermalTimer;
        driveable.driveableData.scopeTimer = this.scopeTimer;
        if (driveable.getDriveableType().IT1) {
            driveable.setIT1(this.canFire, this.reload, this.stage, this.stageDelay);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (clientPlayer == null || clientPlayer.field_70170_p == null) {
            return;
        }
        EntityDriveable driveable = null;
        for (Object obj : clientPlayer.field_70170_p.field_72996_f) {
            if (!(obj instanceof EntityDriveable) || ((Entity)obj).func_145782_y() != this.entityId) continue;
            driveable = (EntityDriveable)obj;
            driveable.driveableData.fuelInTank = this.fuelInTank;
            driveable.driveableData.sinkLimit = this.sinkLimit;
            driveable.driveableData.sinkingTimer = this.sinkingTimer;
            driveable.driveableData.repairLimit = this.repairLimit;
            driveable.driveableData.repairingTimer = this.repairingTimer;
            if (driveable.seats[0] == null || driveable.seats[0].field_70153_n != clientPlayer) break;
            return;
        }
        if (driveable != null) {
            DriveablePart core = driveable.getDriveableData().parts.get((Object)EnumDriveablePart.core);
            if (driveable.field_70128_L || core != null && core.maxHealth > 0 && core.health <= 0) {
                this.requestMissingOccupiedDriveable(clientPlayer);
            } else {
                clientMissingUpdates.remove(this.entityId);
            }
            this.updateDriveable(driveable, true);
        } else {
            this.requestMissingOccupiedDriveable(clientPlayer);
        }
    }

    @SideOnly(value=Side.CLIENT)
    private void requestMissingOccupiedDriveable(EntityPlayer clientPlayer) {
        int chunkX = (int)Math.floor(this.posX) >> 4;
        int chunkZ = (int)Math.floor(this.posZ) >> 4;
        if (!clientPlayer.field_70170_p.func_72863_F().func_73149_a(chunkX, chunkZ)) {
            return;
        }
        double dx = clientPlayer.field_70165_t - this.posX;
        double dy = clientPlayer.field_70163_u - this.posY;
        double dz = clientPlayer.field_70161_v - this.posZ;
        if (dx * dx + dy * dy + dz * dz > 48400.0) {
            return;
        }
        Integer key = this.entityId;
        Integer previous = clientMissingUpdates.get(key);
        int missingUpdates = previous == null ? 1 : previous + 1;
        clientMissingUpdates.put(key, missingUpdates);
        if (missingUpdates < 3) {
            return;
        }
        long now = System.currentTimeMillis();
        Long lastRequest = clientLastRequest.get(key);
        if (lastRequest != null && now - lastRequest < 4000L) {
            return;
        }
        clientLastRequest.put(key, now);
        if (clientLastRequest.size() > 256) {
            clientLastRequest.clear();
            clientMissingUpdates.clear();
        }
        FlansMod.getPacketHandler().sendToServer(new PacketDriveableResyncRequest(this.entityId));
    }
}

