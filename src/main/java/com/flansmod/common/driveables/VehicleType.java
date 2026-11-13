/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

import com.flansmod.client.model.ModelVehicle;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveablePosition;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.types.TypeFile;
import com.flansmod.common.vector.Vector3f;
import java.util.ArrayList;

public class VehicleType
extends DriveableType {
    public float WeakspotCookTime = 3.0f;
    public boolean fancyAmmoRackCookoff = true;
    public float turnLeftModifier = 1.0f;
    public float boostLimit = 3.0f;
    public float decelModifier = 1.0f;
    public float accelModifier = 1.0f;
    public float brakeModifier = 1.0f;
    public float turnRightModifier = 1.0f;
    public float diveSpeed = 1.0f;
    public float surfaceSpeed = 1.0f;
    public boolean squashMobs = false;
    public boolean fourWheelDrive = false;
    public boolean rotateWheels = false;
    public boolean tank = false;
    public int vehicleShootDelay;
    public int vehicleShellDelay;
    public boolean hasDoor = false;
    public boolean canDabOnEntity = false;
    public boolean airship = false;
    public float maxAltitude = 269.0f;
    public int seaLevel = 55;
    public float throttleDecay = 0.0035f;
    public Vector3f doorPos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorPos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Pos1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Pos2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Rot1 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Rot2 = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Rate = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2RotRate = new Vector3f(0.0f, 0.0f, 0.0f);
    public float animationMultiplier = 1.0f;
    public float driftMultiplier = 0.1f;
    public boolean shootWithOpenDoor = false;
    public int trackLinkFix = 5;
    public boolean flipLinkFix = false;
    public String driftSound = "";
    public int driftSoundLength;
    public ArrayList<SmokePoint> smokers = new ArrayList();
    public float Zoom;
    public boolean raceCar;
    public boolean unpunchable = false;
    public float terrainPenalty = 0.5f;
    public boolean needsTurret = true;
    public boolean thermalSight = false;
    public String thermalVisionColor = "white";
    public int thermalVisionGeneration = 3;
    public boolean turretStabilization = false;
    public boolean hasPassiveAPS = false;
    public boolean passiveAPSCanForceAim = false;
    public boolean canRepair = true;
    public boolean shiftSides = false;
    public boolean marioKart = true;
    public static ArrayList<VehicleType> types = new ArrayList();

    public VehicleType(TypeFile file) {
        super(file);
        types.add(this);
    }

    @Override
    public void preRead(TypeFile file) {
        super.preRead(file);
        this.wheelPositions = new DriveablePosition[4];
    }

    @Override
    public void postRead(TypeFile file) {
        super.postRead(file);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        super.read(split, file);
        try {
            if (split[0].equals("canRepair") || split[0].equals("NewRepairSystem")) {
                this.canRepair = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("TurretStabilization")) {
                this.turretStabilization = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equalsIgnoreCase("HasPassiveAPS")) {
                this.hasPassiveAPS = Boolean.parseBoolean(split[1]);
            } else if (split[0].equalsIgnoreCase("PassiveAPSCanForceAim")) {
                this.passiveAPSCanForceAim = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("SquashMobs")) {
                this.squashMobs = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("nuDrivingModel") || split[0].equals("NewDrivingModel")) {
                this.marioKart = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("epicShip")) {
                this.epicShip = Boolean.parseBoolean(split[1]);
                this.explosionPush = 0.0f;
                this.overheatLimit = 3000;
                this.overheatPenalty = 100;
                this.coolingBonus = 20;
                this.animationMultiplier = 0.25f;
                this.driftMultiplier = 1.25f;
                this.centralControl = true;
            }
            if (split[0].equals("animationMultiplier")) {
                this.animationMultiplier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("driftMultiplier")) {
                this.driftMultiplier = Float.parseFloat(split[1]);
            }
            this.overheatLimit = split[0].equals("overheatLimit") || split[0].equals("OverheatLimit") ? Integer.parseInt(split[1]) : 500;
            this.overheatPenalty = split[0].equals("overheatPenalty") || split[0].equals("OverheatPenalty") ? Integer.parseInt(split[1]) : 100;
            this.coolingBonus = split[0].equals("coolingBonus") ? Integer.parseInt(split[1]) : 4;
            if (split[0].equals("ThrottleDecay")) {
                this.throttleDecay = Float.parseFloat(split[1]);
            }
            if (split[0].equals("TurnLeftSpeed")) {
                this.turnLeftModifier = Float.parseFloat(split[1]);
                if (this.epicShip) {
                    this.turnLeftModifier = 1.75f * Float.parseFloat(split[1]);
                }
            }
            if (split[0].equals("TurnRightSpeed")) {
                this.turnRightModifier = Float.parseFloat(split[1]);
                if (this.epicShip) {
                    this.turnRightModifier = 1.75f * Float.parseFloat(split[1]);
                }
            }
            if (split[0].equals("maxAltitude")) {
                this.maxAltitude = Float.parseFloat(split[1]);
            }
            if (split[0].equals("seaLevel")) {
                this.seaLevel = Integer.parseInt(split[1]);
            }
            if (split[0].equals("TurnRightSpeed")) {
                this.turnRightModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("SquashMobs")) {
                this.squashMobs = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("switchSides")) {
                this.shiftSides = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("FourWheelDrive")) {
                this.fourWheelDrive = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("Tank") || split[0].equals("TankMode")) {
                this.tank = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("AccelerationSpeed")) {
                this.accelModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("DiveSpeed")) {
                this.diveSpeed = Float.parseFloat(split[1]);
            }
            if (split[0].equals("SurfaceSpeed")) {
                this.surfaceSpeed = Float.parseFloat(split[1]);
            }
            if (split[0].equals("BrakeMultiplier")) {
                this.brakeModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("BoostLimit")) {
                this.boostLimit = Float.parseFloat(split[1]);
            }
            if (split[0].equals("DecelerationSpeed")) {
                this.decelModifier = Float.parseFloat(split[1]);
            }
            if (split[0].equals("terrainPenalty") || split[0].equals("TerrainPenalty")) {
                this.terrainPenalty = Float.parseFloat(split[1]);
            }
            if (split[0].equals("WeakspotCookTime")) {
                this.WeakspotCookTime = Float.parseFloat(split[1]);
            }
            if (split[0].equals("fancyAmmoRackCookoff")) {
                this.fancyAmmoRackCookoff = Boolean.parseBoolean(split[1]);
            }
            if (split[0].equals("unpunchable")) {
                this.unpunchable = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("thermalSight")) {
                this.thermalSight = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("ThermalVisionColor") || split[0].equals("thermalVisionColor")) {
                this.thermalVisionColor = split[1].toLowerCase();
            }
            if (split[0].equals("ThermalVisionGeneration") || split[0].equals("thermalVisionGeneration") || split[0].equals("thermalVisionGen")) {
                this.thermalVisionGeneration = Integer.parseInt(split[1]);
            }
            if (split[0].equals("canDabOnEntity")) {
                this.canDabOnEntity = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("HasDoor")) {
                this.hasDoor = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("ShootWithOpenDoor")) {
                this.shootWithOpenDoor = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("canDive")) {
                this.canDive = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("airship")) {
                this.airship = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("raceCar")) {
                this.raceCar = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("fancyShip")) {
                this.fancyShip = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("RotateWheels")) {
                this.rotateWheels = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("FixTrackLink")) {
                this.trackLinkFix = Integer.parseInt(split[1].toLowerCase());
            }
            if (split[0].equals("FlipLinkFix")) {
                this.flipLinkFix = Boolean.parseBoolean(split[1].toLowerCase());
            }
            if (split[0].equals("needsTurret")) {
                this.needsTurret = Boolean.parseBoolean(split[1].toLowerCase());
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
            if (split[0].equals("Door2Position1")) {
                this.door2Pos1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("Door2Position2")) {
                this.door2Pos2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("Door2Rotation1")) {
                this.door2Rot1 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("Door2Rotation2")) {
                this.door2Rot2 = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("Door2Rate")) {
                this.door2Rate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("Door2RotRate")) {
                this.door2RotRate = new Vector3f(split[1], this.shortName);
            }
            if (split[0].equals("ShootDelay")) {
                this.vehicleShootDelay = Integer.parseInt(split[1]);
            }
            if (split[0].equals("ShellDelay")) {
                this.vehicleShellDelay = Integer.parseInt(split[1]);
            }
            if (split[0].equals("ShootSound")) {
                this.shootSoundPrimary = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equals("ShellSound")) {
                this.shootSoundSecondary = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            } else if (split[0].equals("DriftSoundLength")) {
                this.driftSoundLength = Integer.parseInt(split[1]);
            } else if (split[0].equals("DriftSound")) {
                this.driftSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
            }
            if (split[0].equalsIgnoreCase("AddSmokePoint") || split[0].equalsIgnoreCase("AddSmokeDispenser")) {
                SmokePoint smoke = new SmokePoint();
                smoke.position = new Vector3f(split[1], this.shortName);
                smoke.direction = new Vector3f(split[2], this.shortName);
                smoke.detTime = Integer.parseInt(split[3]);
                smoke.part = split[4];
                this.smokers.add(smoke);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static VehicleType getVehicle(String find) {
        for (VehicleType type : types) {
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
        this.model = FlansMod.proxy.loadModel(this.modelString, this.shortName, ModelVehicle.class);
    }

    public class SmokePoint {
        public Vector3f position;
        public Vector3f direction;
        public int detTime;
        public String part;
    }
}

