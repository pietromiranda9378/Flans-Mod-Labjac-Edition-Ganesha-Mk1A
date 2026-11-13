/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.driveables;

import com.flansmod.client.model.ModelPlane;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.CollisionBox;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveablePosition;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.EnumRemoteDroneFlightMode;
import com.flansmod.common.driveables.Propeller;
import com.flansmod.common.parts.PartType;
import com.flansmod.common.types.TypeFile;
import com.flansmod.common.vector.Vector3f;
import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.item.ItemStack;

public class PlaneType
extends DriveableType {
    public EnumPlaneMode mode = EnumPlaneMode.PLANE;
    public float lookDownModifier = 1.0f;
    public float lookUpModifier = 1.0f;
    public float rollLeftModifier = 1.0f;
    public float rollRightModifier = 1.0f;
    public float turnLeftModifier = 1.0f;
    public float turnRightModifier = 1.0f;
    public float lift = 1.0f;
    public Vector3f bombPosition;
    public int planeShootDelay;
    public int planeBombDelay;
    public float ceiling = 800.0f;
    public float speedLimit = 2.0f;
    public float speedLimitHigh = 4.0f;
    public float speedLimitDry = 1.0f;
    public float speedLimitHighDry = 1.5f;
    public boolean gearCoverPriority = false;
    public int oilCookTime = 200;
    public Vector3f wingPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f bodyWheelPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f bodyWheelPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f bodyWheelRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f bodyWheelRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f bodyWheelRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f bodyWheelRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public ArrayList<Propeller> propellers = new ArrayList();
    public ArrayList<Propeller> heliPropellers = new ArrayList();
    public ArrayList<Propeller> heliTailPropellers = new ArrayList();
    public boolean remoteDrone = false;
    public boolean remoteDronePilotHUD = true;
    public boolean remoteDroneBreakBlocks = false;
    public String remoteDroneStaticSound = "";
    public EnumRemoteDroneFlightMode remoteDroneFlightMode = EnumRemoteDroneFlightMode.INHERIT;
    public float quadcopterMassKg = 25.0f;
    public float quadcopterMaxSpeedKmh = 80.0f;
    public float quadcopterMaxClimbMps = 8.0f;
    public float quadcopterMaxTiltDegrees = 35.0f;
    public float quadcopterAttitudeResponse = 0.18f;
    public float quadcopterYawRate = 4.0f;
    public float quadcopterLinearDrag = 0.08f;
    public float quadcopterMouseYawRange = 10.0f;
    public float quadcopterControlExpo = 2.0f;
    public float quadcopterNeutralBrake = 0.12f;
    public boolean kamikaze = false;
    public boolean kamikazeManualDetonation = false;
    public int kamikazeArmDelay = 20;
    public float kamikazeImpactSpeed = 0.2f;
    public boolean kamikazeDetonateOnBlockImpact = true;
    public boolean kamikazeDetonateOnEntityImpact = true;
    public boolean kamikazeDetonateOnDriveableImpact = true;
    public boolean kamikazeHEAT = false;
    public int kamikazeArmorPen = 2;
    public float kamikazeDamageVsLiving = 0.0f;
    public float kamikazeDamageVsVehicles = 0.0f;
    public float kamikazeDamageVsPlanes = 0.0f;
    public float kamikazeExplosionRadius = 0.0f;
    public float kamikazeExplosionDamageVsLiving = 1.0f;
    public float kamikazeExplosionDamageVsPlayer = 1.0f;
    public float kamikazeExplosionDamageVsVehicle = 1.0f;
    public float kamikazeExplosionDamageVsPlane = 1.0f;
    public boolean kamikazeExplosionBreaksBlocks = false;
    public boolean hasGear = false;
    public boolean hasDoor = false;
    public boolean hasWing = false;
    public boolean foldWingForLand = false;
    public boolean flyWithOpenDoor = true;
    public float restingPitch = 0.0f;
    public boolean spinWithoutTail = false;
    public boolean heliCrashEffects = false;
    public boolean heliCrashSpin = false;
    public float heliCrashSpinStrength = 1.0f;
    public float heliCrashSmokeHealth = 0.5f;
    public String planeCrashSound = "";
    public String heliCrashSound = "";
    public float crashSoundRange = 150.0f;
    public boolean valkyrie = false;
    public boolean carrierLandable = false;
    public boolean helipadLandable = false;
    public boolean parasitePlane = false;
    public float planeDiveFactor = 0.5f;
    public float deathDiveSpeedLimit = 1.2f;
    public float stallSpeedLimit = 1.9f;
    public boolean invInflight = true;
    public float yawBonus = 1.2f;
    public float pitchBonus = 1.2f;
    public float rollBonus = 1.2f;
    public float yawStall = 0.5f;
    public float pitchStall = 0.5f;
    public float rollStall = 0.5f;
    public float afterBurnFuelPenalty = 3.0f;
    public boolean gunRecoil = true;
    public boolean swapInitialWing = false;
    public boolean unpunchable = false;
    public float noStallAngle = 15.0f;
    public boolean missileVisible = false;
    public float missileWingSpan = 4.0f;
    public float missileForward = -1.0f;
    public float missileElevation = -1.0f;
    public float afterburnOffBonus = 1.5f;
    public float mass = 4000.0f;
    public float area = 22.0f;
    public float cruiseSpeed = 362.0f;
    public float takeoffSpeed = 100.0f;
    public float climbRate = 5.0f;
    public float maxSpeed = 440.0f;
    public float turnTime = 0.0f;
    public float accelBonus = 1.0f;
    public float gravityMultiplier = 1.0f;
    public float maxG = 6.0f;
    public boolean carrierWingFlip = false;
    public boolean AfterburnWing = false;
    public boolean AfterburnWingFlipped = false;
    public boolean needsGear = true;
    public float yawBoost = 1.0f;
    public float rollBoost = 1.0f;
    public float pitchBoost = 1.0f;
    public static ArrayList<PlaneType> types = new ArrayList();

    public PlaneType(TypeFile file) {
        super(file);
        types.add(this);
    }

    @Override
    public void preRead(TypeFile file) {
        super.preRead(file);
    }

    @Override
    public void postRead(TypeFile file) {
        super.postRead(file);
        this.validateQuadcopterProfile();
        if (this.mode == EnumPlaneMode.HELI) {
            this.addAutomaticHeliCollisionPoints();
        }
    }

    private void validateQuadcopterProfile() {
        this.quadcopterMassKg = PlaneType.positiveFinite(this.quadcopterMassKg, 25.0f);
        this.quadcopterMaxSpeedKmh = PlaneType.positiveFinite(this.quadcopterMaxSpeedKmh, 80.0f);
        this.quadcopterMaxClimbMps = PlaneType.positiveFinite(this.quadcopterMaxClimbMps, 8.0f);
        this.quadcopterMaxTiltDegrees = Math.min(75.0f, PlaneType.positiveFinite(this.quadcopterMaxTiltDegrees, 35.0f));
        this.quadcopterAttitudeResponse = Math.min(1.0f, PlaneType.positiveFinite(this.quadcopterAttitudeResponse, 0.18f));
        this.quadcopterYawRate = Math.min(20.0f, PlaneType.positiveFinite(this.quadcopterYawRate, 4.0f));
        this.quadcopterLinearDrag = Math.min(1.0f, PlaneType.nonNegativeFinite(this.quadcopterLinearDrag, 0.08f));
        this.quadcopterMouseYawRange = Math.min(100.0f, PlaneType.positiveFinite(this.quadcopterMouseYawRange, 10.0f));
        this.quadcopterControlExpo = Math.max(1.0f, Math.min(4.0f, PlaneType.positiveFinite(this.quadcopterControlExpo, 2.0f)));
        this.quadcopterNeutralBrake = Math.min(0.75f, PlaneType.nonNegativeFinite(this.quadcopterNeutralBrake, 0.12f));
        this.kamikazeArmDelay = Math.max(0, Math.min(1200, this.kamikazeArmDelay));
        this.kamikazeImpactSpeed = Math.min(4.0f, PlaneType.positiveFinite(this.kamikazeImpactSpeed, 0.2f));
        this.kamikazeArmorPen = Math.max(0, Math.min(1000, this.kamikazeArmorPen));
        this.kamikazeDamageVsLiving = PlaneType.nonNegativeFinite(this.kamikazeDamageVsLiving, 0.0f);
        this.kamikazeDamageVsVehicles = PlaneType.nonNegativeFinite(this.kamikazeDamageVsVehicles, 0.0f);
        this.kamikazeDamageVsPlanes = PlaneType.nonNegativeFinite(this.kamikazeDamageVsPlanes, 0.0f);
        this.kamikazeExplosionRadius = Math.min(128.0f, PlaneType.nonNegativeFinite(this.kamikazeExplosionRadius, 0.0f));
        this.kamikazeExplosionDamageVsLiving = PlaneType.nonNegativeFinite(this.kamikazeExplosionDamageVsLiving, 1.0f);
        this.kamikazeExplosionDamageVsPlayer = PlaneType.nonNegativeFinite(this.kamikazeExplosionDamageVsPlayer, 1.0f);
        this.kamikazeExplosionDamageVsVehicle = PlaneType.nonNegativeFinite(this.kamikazeExplosionDamageVsVehicle, 1.0f);
        this.kamikazeExplosionDamageVsPlane = PlaneType.nonNegativeFinite(this.kamikazeExplosionDamageVsPlane, 1.0f);
    }

    private static float positiveFinite(float value, float fallback) {
        return Float.isNaN(value) || Float.isInfinite(value) || value <= 0.0f ? fallback : value;
    }

    private static float nonNegativeFinite(float value, float fallback) {
        return Float.isNaN(value) || Float.isInfinite(value) || value < 0.0f ? fallback : value;
    }

    private void addAutomaticHeliCollisionPoints() {
        HashSet<String> occupiedPoints = new HashSet<String>();
        for (DriveablePosition point : this.collisionPoints) {
            occupiedPoints.add(this.collisionPointKey(point.position));
        }
        for (EnumDriveablePart part : this.health.keySet()) {
            CollisionBox box = (CollisionBox)this.health.get((Object)part);
            if (box == null || box.w <= 0.0f || box.h <= 0.0f || box.d <= 0.0f) continue;
            float[] xPoints = new float[]{box.x, box.x + box.w};
            float[] yPoints = new float[]{box.y, box.y + box.h};
            float[] zPoints = new float[]{box.z, box.z + box.d};
            for (float x : xPoints) {
                for (float y : yPoints) {
                    for (float z : zPoints) {
                        Vector3f position = new Vector3f(x, y, z);
                        if (!occupiedPoints.add(this.collisionPointKey(position))) continue;
                        this.collisionPoints.add(new DriveablePosition(position, part));
                    }
                }
            }
        }
    }

    private String collisionPointKey(Vector3f position) {
        return Float.floatToIntBits(position.x) + ":" + Float.floatToIntBits(position.y) + ":" + Float.floatToIntBits(position.z);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        super.read(split, file);
        try {
            Propeller propeller;
            String warheadKey;
            if (split[0].equals("Mode")) {
                this.mode = EnumPlaneMode.getMode(split[1]);
            }
            if (split[0].equals("yawBoost")) {
                this.yawBoost = Float.parseFloat(split[1]);
            }
            if (split[0].equals("rollBoost")) {
                this.rollBoost = Float.parseFloat(split[1]);
            }
            if (split[0].equals("pitchBoost")) {
                this.pitchBoost = Float.parseFloat(split[1]);
            }
            if (split[0].equals("TurnLeftSpeed")) {
                this.turnLeftModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("TurnRightSpeed")) {
                this.turnRightModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("yawBonus")) {
                this.yawBonus = Float.parseFloat(split[1]);
            }
            if (split[0].equals("yawStall")) {
                this.yawStall = Float.parseFloat(split[1]);
            }
            if (split[0].equals("LookUpSpeed")) {
                this.lookUpModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("LookDownSpeed")) {
                this.lookDownModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("pitchBonus")) {
                this.pitchBonus = Float.parseFloat(split[1]);
            }
            if (split[0].equals("pitchStall")) {
                this.pitchStall = Float.parseFloat(split[1]);
            }
            if (split[0].equals("RollLeftSpeed")) {
                this.rollLeftModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("RollRightSpeed")) {
                this.rollRightModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("rollBonus")) {
                this.rollBonus = Float.parseFloat(split[1]);
            }
            if (split[0].equals("rollStall")) {
                this.rollStall = Float.parseFloat(split[1]);
            }
            if (split[0].equals("afterBurnFuelPenalty")) {
                this.afterBurnFuelPenalty = Float.parseFloat(split[1]);
            }
            if (split[0].equals("afterburnOffBonus")) {
                this.afterburnOffBonus = Float.parseFloat(split[1]);
            }
            if (split[0].equals("Lift")) {
                this.lift = Float.parseFloat(split[1]);
            }
            if (split[0].equals("ShootDelay")) {
                this.planeShootDelay = Integer.parseInt(split[1]);
            }
            if (split[0].equals("BombDelay")) {
                this.planeBombDelay = Integer.parseInt(split[1]);
            }
            if (split[0].equals("flightCeiling")) {
                this.ceiling = Float.parseFloat(split[1]);
            }
            if (split[0].equals("diveBonus")) {
                this.deathDiveSpeedLimit = Float.parseFloat(split[1]);
            }
            if (split[0].equals("stallSuffering")) {
                this.stallSpeedLimit = Float.parseFloat(split[1]);
            }
            if (split[0].equals("maxSpeed")) {
                this.speedLimit = Float.parseFloat(split[1]);
            }
            if (split[0].equals("accelBonus")) {
                this.accelBonus = Float.parseFloat(split[1]);
            }
            if (split[0].equals("gravityMultiplier")) {
                this.gravityMultiplier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("highAltMax")) {
                this.speedLimitHigh = Float.parseFloat(split[1]);
            }
            if (split[0].equals("maxSpeedDry")) {
                this.speedLimitDry = Float.parseFloat(split[1]);
            }
            if (split[0].equals("highAltMaxDry")) {
                this.speedLimitHighDry = Float.parseFloat(split[1]);
            }
            if (split[0].equals("planeDiveFactor")) {
                this.planeDiveFactor = Float.parseFloat(split[1]);
            }
            if (split[0].equals("carrierLandable")) {
                this.carrierLandable = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("helipadLandable")) {
                this.helipadLandable = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("gunRecoil")) {
                this.gunRecoil = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("unpunchable")) {
                this.unpunchable = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("parasitePlane")) {
                this.parasitePlane = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("mass")) {
                this.mass = Float.parseFloat(split[1]);
            }
            if (split[0].equals("area")) {
                this.area = Float.parseFloat(split[1]);
            }
            if (split[0].equals("cruiseSpeed")) {
                this.cruiseSpeed = Float.parseFloat(split[1]);
            }
            if (split[0].equals("takeoffSpeed")) {
                this.takeoffSpeed = Float.parseFloat(split[1]);
            }
            if (split[0].equals("climbRate")) {
                this.climbRate = 0.17f * Float.parseFloat(split[1]);
            }
            if (split[0].equals("maximumSpeed")) {
                this.maxSpeed = Float.parseFloat(split[1]);
                if (this.maxSpeed > 800.0f) {
                    this.maxG = 7.5f;
                }
                if (this.maxSpeed > 1000.0f) {
                    this.maxG = 9.0f;
                }
            }
            if (split[0].equals("maxG")) {
                this.maxG = Float.parseFloat(split[1]);
            }
            if (split[0].equals("turnTime")) {
                this.turnTime = 0.5f * Float.parseFloat(split[1]);
            }
            if (split[0].equals("swapInitialWing")) {
                this.swapInitialWing = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("missileVisible")) {
                this.missileVisible = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("missileWingSpan")) {
                this.missileWingSpan = Float.parseFloat(split[1]);
            }
            if (split[0].equals("missileForward")) {
                this.missileForward = Float.parseFloat(split[1]);
            }
            if (split[0].equals("missileElevation")) {
                this.missileElevation = Float.parseFloat(split[1]);
            }
            if (split[0].equals("heliSpeedLimit")) {
                this.speedLimit = Float.parseFloat(split[1]);
            }
            if (split[0].equals("RemoteDrone")) {
                this.remoteDrone = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("RemoteDronePilotHUD")) {
                this.remoteDronePilotHUD = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("RemoteDroneBreakBlocks")) {
                this.remoteDroneBreakBlocks = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("RemoteDroneStaticSound")) {
                this.remoteDroneStaticSound = split[1];
            }
            if (split[0].equals("RemoteDroneFlightMode") || split[0].equals("RemoteDroneFlightModel") || split[0].equals("DroneFlightMode")) {
                this.remoteDroneFlightMode = EnumRemoteDroneFlightMode.fromString(split[1]);
            }
            if (split[0].equals("QuadcopterMassKg")) {
                this.quadcopterMassKg = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterMaxSpeedKmh")) {
                this.quadcopterMaxSpeedKmh = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterMaxClimbMps")) {
                this.quadcopterMaxClimbMps = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterMaxTiltDegrees")) {
                this.quadcopterMaxTiltDegrees = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterAttitudeResponse")) {
                this.quadcopterAttitudeResponse = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterYawRate")) {
                this.quadcopterYawRate = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterLinearDrag")) {
                this.quadcopterLinearDrag = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterMouseYawRange")) {
                this.quadcopterMouseYawRange = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterControlExpo")) {
                this.quadcopterControlExpo = Float.parseFloat(split[1]);
            }
            if (split[0].equals("QuadcopterNeutralBrake")) {
                this.quadcopterNeutralBrake = Float.parseFloat(split[1]);
            }
            if ((warheadKey = split[0].replace("Kamakazi", "Kamikaze")).equals("Kamikaze")) {
                this.kamikaze = Boolean.parseBoolean(split[1]);
            }
            if (warheadKey.equals("KamikazeManualDetonation")) {
                this.kamikazeManualDetonation = Boolean.parseBoolean(split[1]);
            }
            if (warheadKey.equals("KamikazeArmDelay")) {
                this.kamikazeArmDelay = Integer.parseInt(split[1]);
            }
            if (warheadKey.equals("KamikazeImpactSpeed")) {
                this.kamikazeImpactSpeed = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeDetonateOnBlockImpact")) {
                this.kamikazeDetonateOnBlockImpact = Boolean.parseBoolean(split[1]);
            }
            if (warheadKey.equals("KamikazeDetonateOnEntityImpact")) {
                this.kamikazeDetonateOnEntityImpact = Boolean.parseBoolean(split[1]);
            }
            if (warheadKey.equals("KamikazeDetonateOnDriveableImpact")) {
                this.kamikazeDetonateOnDriveableImpact = Boolean.parseBoolean(split[1]);
            }
            if (warheadKey.equals("KamikazeHEAT")) {
                this.kamikazeHEAT = Boolean.parseBoolean(split[1]);
            }
            if (warheadKey.equals("KamikazeArmorPen")) {
                this.kamikazeArmorPen = Integer.parseInt(split[1]);
            }
            if (warheadKey.equals("KamikazeDamageVsLiving")) {
                this.kamikazeDamageVsLiving = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeDamageVsVehicles")) {
                this.kamikazeDamageVsVehicles = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeDamageVsPlanes")) {
                this.kamikazeDamageVsPlanes = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeExplosionRadius")) {
                this.kamikazeExplosionRadius = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeExplosionDamageVsLiving")) {
                this.kamikazeExplosionDamageVsLiving = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeExplosionDamageVsPlayer")) {
                this.kamikazeExplosionDamageVsPlayer = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeExplosionDamageVsVehicle")) {
                this.kamikazeExplosionDamageVsVehicle = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeExplosionDamageVsPlane")) {
                this.kamikazeExplosionDamageVsPlane = Float.parseFloat(split[1]);
            }
            if (warheadKey.equals("KamikazeExplosionBreaksBlocks")) {
                this.kamikazeExplosionBreaksBlocks = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("Propeller")) {
                propeller = new Propeller(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), EnumDriveablePart.getPart(split[5]), PartType.getPart(split[6]));
                this.propellers.add(propeller);
                this.driveableRecipe.add(new ItemStack(propeller.itemType.item));
            }
            if (split[0].equals("HeliPropeller")) {
                propeller = new Propeller(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), EnumDriveablePart.getPart(split[5]), PartType.getPart(split[6]));
                this.heliPropellers.add(propeller);
                this.driveableRecipe.add(new ItemStack(propeller.itemType.item));
            }
            if (split[0].equals("HeliTailPropeller")) {
                propeller = new Propeller(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), EnumDriveablePart.getPart(split[5]), PartType.getPart(split[6]));
                this.heliTailPropellers.add(propeller);
                this.driveableRecipe.add(new ItemStack(propeller.itemType.item));
            }
            if (split[0].equals("HasFlare")) {
                this.hasFlare = split[1].equals("True");
            }
            if (split[0].equals("FlareDelay")) {
                this.flareDelay = Integer.parseInt(split[1]);
                if (this.flareDelay <= 0) {
                    this.flareDelay = 1;
                }
            }
            if (split[0].equals("TimeFlareUsing")) {
                this.timeFlareUsing = Integer.parseInt(split[1]);
                if (this.timeFlareUsing <= 0) {
                    this.timeFlareUsing = 1;
                }
            }
            if (split[0].equals("PropSoundLength")) {
                this.engineSoundLength = Integer.parseInt(split[1]);
            }
            if (split[0].equals("PropSound")) {
                this.engineSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("ShootSound")) {
                this.shootSoundPrimary = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("BombSound")) {
                this.shootSoundSecondary = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("StukaSoundLength")) {
                this.stukaSoundLength = Integer.parseInt(split[1]);
            }
            if (split[0].equals("StukaSoundRange")) {
                this.stukaSoundRange = Integer.parseInt(split[1]);
            }
            if (split[0].equals("StukaSpeed")) {
                this.stukaSpeed = Integer.parseInt(split[1]);
            }
            if (split[0].equals("StukaSound")) {
                this.stukaSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("HasGear")) {
                this.hasGear = split[1].equals("True");
            }
            if (split[0].equals("HasDoor")) {
                this.hasDoor = split[1].equals("True");
            }
            if (split[0].equals("HasWing")) {
                this.hasWing = split[1].equals("True");
            }
            if (split[0].equals("FoldWingForLand")) {
                this.foldWingForLand = split[1].equals("True");
            }
            if (split[0].equals("FlyWithOpenDoor")) {
                this.flyWithOpenDoor = split[1].equals("True");
            }
            if (split[0].equals("RestingPitch")) {
                this.restingPitch = Float.parseFloat(split[1]);
            }
            if (split[0].equals("SpinWithoutTail")) {
                this.spinWithoutTail = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("HeliCrashEffects")) {
                this.heliCrashEffects = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("HeliCrashSpin")) {
                this.heliCrashSpin = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("HeliCrashSpinStrength")) {
                this.heliCrashSpinStrength = Float.parseFloat(split[1]);
            }
            if (split[0].equals("HeliCrashSmokeHealth")) {
                this.heliCrashSmokeHealth = Float.parseFloat(split[1]);
            }
            if (split[0].equals("PlaneCrashSound")) {
                this.planeCrashSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("HeliCrashSound")) {
                this.heliCrashSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("CrashSoundRange")) {
                this.crashSoundRange = Math.max(0.0f, Float.parseFloat(split[1]));
            }
            if (split[0].equals("Valkyrie")) {
                this.valkyrie = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("AfterburnWing")) {
                this.AfterburnWing = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("AfterburnWingFlipped")) {
                this.AfterburnWingFlipped = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("carrierWingFlip")) {
                this.carrierWingFlip = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("needsGear") || split[0].equals("NeedsGear")) {
                this.needsGear = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("GearCoverPriority")) {
                this.gearCoverPriority = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("OilCookTime")) {
                this.oilCookTime = Integer.parseInt(split[1]);
            }
            if (split[0].equals("WingPosition1")) {
                this.wingPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingPosition2")) {
                this.wingPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingRotation1")) {
                this.wingRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingRotation2")) {
                this.wingRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingRate")) {
                this.wingRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingRotRate")) {
                this.wingRotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WheelCoverPosition1")) {
                this.wheelCoverPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WheelCoverPosition2")) {
                this.wheelCoverPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WheelCoverRotation1")) {
                this.wheelCoverRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WheelCoverRotation2")) {
                this.wheelCoverRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WheelCoverRate")) {
                this.wheelCoverRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WheelCoverRotRate")) {
                this.wheelCoverRotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingWheelPosition1")) {
                this.wingWheelPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingWheelPosition2")) {
                this.wingWheelPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingWheelRotation1")) {
                this.wingWheelRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingWheelRotation2")) {
                this.wingWheelRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingWheelRate")) {
                this.wingWheelRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingWheelRotRate")) {
                this.wingWheelRotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("BodyWheelPosition1")) {
                this.bodyWheelPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("BodyWheelPosition2")) {
                this.bodyWheelPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("BodyWheelRotation1")) {
                this.bodyWheelRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("BodyWheelRotation2")) {
                this.bodyWheelRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("BodyWheelRate")) {
                this.bodyWheelRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("BodyWheelRotRate")) {
                this.bodyWheelRotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("TailWheelPosition1")) {
                this.tailWheelPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("TailWheelPosition2")) {
                this.tailWheelPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("TailWheelRotation1")) {
                this.tailWheelRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("TailWheelRotation2")) {
                this.tailWheelRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("TailWheelRate")) {
                this.tailWheelRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("TailWheelRotRate")) {
                this.tailWheelRotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingFlapPosition1")) {
                this.wingFlapPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingFlapPosition2")) {
                this.wingFlapPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingFlapRotation1")) {
                this.wingFlapRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingFlapRotation2")) {
                this.wingFlapRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingFlapRate")) {
                this.wingFlapRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("WingFlapRotRate")) {
                this.wingFlapRotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("DoorPosition1")) {
                this.doorPos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("DoorPosition2")) {
                this.doorPos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("DoorRotation1")) {
                this.doorRot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("DoorRotation2")) {
                this.doorRot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("DoorRate")) {
                this.doorRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("DoorRotRate")) {
                this.doorRotRate = new Vector3f(split[1], this.shortName);
            }
            this.overheatLimit = split[0].equals("overheatLimit") || split[0].equals("OverheatLimit") ? Integer.parseInt(split[1]) : 750;
            this.overheatPenalty = split[0].equals("overheatPenalty") || split[0].equals("OverheatPenalty") ? Integer.parseInt(split[1]) : 240;
            this.coolingBonus = split[0].equals("coolingBonus") ? Integer.parseInt(split[1]) : 4;
            if (split[0].equals("InflightInventory")) {
                this.invInflight = split[1].equals("False");
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public int numEngines() {
        switch (this.mode) {
            case VTOL: {
                return Math.max(this.propellers.size(), this.heliPropellers.size());
            }
            case PLANE: {
                return this.propellers.size();
            }
            case HELI: {
                return this.heliPropellers.size();
            }
        }
        return 1;
    }

    @Override
    public ArrayList<ItemStack> getItemsRequired(DriveablePart part, PartType engine) {
        ArrayList<ItemStack> stacks = super.getItemsRequired(part, engine);
        for (Propeller propeller : this.propellers) {
            if (propeller.planePart != part.type) continue;
            stacks.add(new ItemStack(propeller.itemType.item));
            stacks.add(new ItemStack(engine.item));
        }
        return stacks;
    }

    public static PlaneType getPlane(String find) {
        for (PlaneType type : types) {
            if (!type.shortName.equals(find)) continue;
            return type;
        }
        return null;
    }

    @Override
    public void reloadModel() {
        if (this.model != null) {
            this.model.clearModelCache();
        }
        this.model = FlansMod.proxy.loadModel(this.modelString, this.shortName, ModelPlane.class);
    }
}

