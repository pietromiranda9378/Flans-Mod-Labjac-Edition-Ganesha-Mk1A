/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 */
package com.hfr.rvi;

import com.hfr.rvi.RVIDeathEffect;
import net.minecraft.util.ResourceLocation;

public class RVICommon {
    private static final ResourceLocation hudVehicle = new ResourceLocation("hfr:textures/hud/hudVehicle.png");
    private static final ResourceLocation hudShip = new ResourceLocation("hfr:textures/hud/hudShip.png");
    private static final ResourceLocation hudPlane = new ResourceLocation("hfr:textures/hud/hudPlane.png");
    private static final ResourceLocation hudHeli = new ResourceLocation("hfr:textures/hud/hudHeli.png");
    private static final ResourceLocation hudFriend = new ResourceLocation("hfr:textures/hud/hudSquareFriend.png");
    private static final ResourceLocation hudEnemy = new ResourceLocation("hfr:textures/hud/hudSquareEnemy.png");

    static /* synthetic */ ResourceLocation access$000() {
        return hudVehicle;
    }

    static /* synthetic */ ResourceLocation access$100() {
        return hudShip;
    }

    static /* synthetic */ ResourceLocation access$200() {
        return hudPlane;
    }

    static /* synthetic */ ResourceLocation access$300() {
        return hudHeli;
    }

    static /* synthetic */ ResourceLocation access$400() {
        return hudFriend;
    }

    static /* synthetic */ ResourceLocation access$500() {
        return hudEnemy;
    }

    public static enum RVIType {
        GENERIC(new ResourceLocation("hfr:textures/hud/toaster.png")),
        VEHICLE(RVICommon.access$000()),
        SHIP(RVICommon.access$100()),
        PLANE(RVICommon.access$200()),
        HELI(RVICommon.access$300()),
        FRIEND(RVICommon.access$400()),
        ENEMY(RVICommon.access$500());

        public ResourceLocation texture;

        private RVIType(ResourceLocation texture) {
            this.texture = texture;
        }
    }

    public static class DeathTransition {
        public long targetUuidMost;
        public long targetUuidLeast;
        public int targetEntityId;
        public int dimension;
        public long sequence;
        public String vehicleName;
        public double x;
        public double y;
        public double z;
        public double rx;
        public double ry;
        public double rz;
        public double mx;
        public double my;
        public double mz;
        public RVIDeathEffect effect;

        public String targetKey() {
            return this.dimension + ":" + this.targetUuidMost + ":" + this.targetUuidLeast;
        }
    }

    public static class Indicator {
        public long targetUuidMost;
        public long targetUuidLeast;
        public int targetEntityId;
        public int dimension;
        public String vehicleName;
        public String ownerName;
        public RVIType type;
        public double x;
        public double y;
        public double z;
        public double rx;
        public double ry;
        public double rz;
        public double mx;
        public double my;
        public double mz;
        public long lastUpdate;
        public float turretYaw;
        public float turretPitch;
        public float wheelAngle;
        public float leftTrackAngle;
        public float rightTrackAngle;
        public float propellerAngle;
        public float rotorAngle;
        public float throttle;
        public float previousTurretYaw;
        public float previousTurretPitch;
        public float previousWheelAngle;
        public float previousLeftTrackAngle;
        public float previousRightTrackAngle;
        public float previousPropellerAngle;
        public float previousRotorAngle;
        public long animationUpdate;
        public double previousX;
        public double previousY;
        public double previousZ;
        public double previousMx;
        public double previousMy;
        public double previousMz;
        public double previousRx;
        public double previousRy;
        public double previousRz;
        public long sampleReceivedAt;
        public long sampleDurationMillis = 50L;

        public Indicator(long targetUuidMost, long targetUuidLeast, int targetEntityId, int dimension, String vehicleName, String ownerName, RVIType type, double x, double y, double z, double rx, double ry, double rz, double mx, double my, double mz, long l, float turretYaw, float turretPitch, float wheelAngle, float leftTrackAngle, float rightTrackAngle, float propellerAngle, float rotorAngle, float throttle) {
            this.targetUuidMost = targetUuidMost;
            this.targetUuidLeast = targetUuidLeast;
            this.targetEntityId = targetEntityId;
            this.dimension = dimension;
            this.vehicleName = vehicleName;
            this.ownerName = ownerName;
            this.type = type;
            this.x = x;
            this.y = y;
            this.z = z;
            this.rx = rx;
            this.ry = ry;
            this.rz = rz;
            this.mx = mx;
            this.my = my;
            this.mz = mz;
            this.lastUpdate = l;
            this.turretYaw = this.previousTurretYaw = turretYaw;
            this.turretPitch = this.previousTurretPitch = turretPitch;
            this.wheelAngle = this.previousWheelAngle = wheelAngle;
            this.leftTrackAngle = this.previousLeftTrackAngle = leftTrackAngle;
            this.rightTrackAngle = this.previousRightTrackAngle = rightTrackAngle;
            this.propellerAngle = this.previousPropellerAngle = propellerAngle;
            this.rotorAngle = this.previousRotorAngle = rotorAngle;
            this.throttle = throttle;
            this.animationUpdate = System.currentTimeMillis();
            this.previousX = x;
            this.previousY = y;
            this.previousZ = z;
            this.previousMx = mx;
            this.previousMy = my;
            this.previousMz = mz;
            this.previousRx = rx;
            this.previousRy = ry;
            this.previousRz = rz;
            this.sampleReceivedAt = this.animationUpdate;
        }

        public String targetKey() {
            return this.dimension + ":" + this.targetUuidMost + ":" + this.targetUuidLeast;
        }
    }
}

