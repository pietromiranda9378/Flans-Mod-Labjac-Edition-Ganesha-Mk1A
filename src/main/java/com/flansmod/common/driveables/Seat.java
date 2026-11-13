/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.vector.Vector3f;
import java.util.ArrayList;
import java.util.HashMap;

public class Seat {
    public static final int OPTICS_HUD_RANGE = 0;
    public static final int OPTICS_HUD_SPEED = 1;
    public static final int OPTICS_HUD_TRAVERSE = 2;
    public static final int OPTICS_HUD_COMPASS = 3;
    public static final int OPTICS_HUD_ELEVATION = 4;
    public static final int OPTICS_HUD_ELEMENTS = 5;
    public int x;
    public int y;
    public int z;
    public int id;
    public float minYaw = -360.0f;
    public float maxYaw = 360.0f;
    public float minPitch = -89.0f;
    public float maxPitch = 89.0f;
    public GunType gunType;
    public String gunName;
    public EnumDriveablePart part;
    public int gunnerID;
    public Vector3f rotatedOffset = new Vector3f();
    public Vector3f gunOrigin = new Vector3f();
    public Vector3f aimingSpeed = new Vector3f(2.0f, 2.0f, 0.0f);
    public boolean legacyAiming = false;
    public float barrelOffset = 0.0f;
    public boolean carrier = false;
    public boolean helipad = false;
    public boolean hardpoint = false;
    public boolean invisiblePassenger = false;
    public boolean parkingSpot = false;
    public boolean invincible = true;
    public boolean enterable = true;
    public boolean canSmallArms = false;
    public boolean heliGuiSeat = false;
    public boolean hasHeliStabilizer = false;
    public boolean opticsModeSeat = false;
    public boolean hasOpticsCamera = false;
    public Vector3f opticsCameraOffset = new Vector3f();
    public float passengerZoom = 1.0f;
    public boolean hasScope = false;
    public boolean nightScope = false;
    public boolean autoScope = false;
    public String[] gunsightOverlays = new String[0];
    public float[] gunsightZooms = new float[0];
    public ArrayList<Integer> thermalGuis = new ArrayList();
    public boolean opticsHud = false;
    public boolean opticsHudEdit = false;
    public int opticsHudInheritSeat = -2;
    public boolean opticsHudOverridePilotDefaults = false;
    public boolean opticsHudRequireRangeKey = true;
    public boolean opticsHudElevationIndicator = false;
    public float opticsHudMaxRange = 5000.0f;
    public float opticsHudUniformScale = 1.0f;
    public int opticsHudColor = 0x55FF55;
    public int[] opticsHudX = new int[]{-120, -120, 0, 0, 105};
    public int[] opticsHudY = new int[]{70, 88, 70, -85, 0};
    public float[] opticsHudScale = new float[]{1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    public String[] opticsHudTexture = new String[5];
    public int[] opticsHudTextureWidth = new int[]{80, 96, 120, 220, 36};
    public int[] opticsHudTextureHeight = new int[]{24, 32, 48, 36, 120};
    public String opticsHudCompassMarker = null;
    public int opticsHudCompassMarkerWidth = 18;
    public int opticsHudCompassMarkerHeight = 24;
    public int opticsHudCompassMarkerX = 0;
    public int opticsHudCompassMarkerY = 10;
    public HashMap<Integer, Integer> opticsHudColorBySight = new HashMap();
    public HashMap<Integer, Float> opticsHudUniformScaleBySight = new HashMap();
    public HashMap<Integer, int[]>[] opticsHudPosBySight = new HashMap[5];
    public HashMap<Integer, Float>[] opticsHudScaleBySight = new HashMap[5];
    public HashMap<Integer, String>[] opticsHudTextureBySight = new HashMap[5];
    public HashMap<Integer, String> opticsHudCompassMarkerBySight = new HashMap();
    public boolean yawBeforePitch = false;
    public boolean traverseSounds = false;
    public boolean latePitch = true;
    public String yawSound;
    public int yawSoundLength;
    public String pitchSound;
    public int pitchSoundLength;
    public Vector3f aimingSpeedBackup = new Vector3f(2.0f, 2.0f, 0.0f);
    public int barrels = 1;
    public float barrelSpread = 2.0f;
    public boolean passengerHasParticles = false;
    public ArrayList<DriveableType.SeatShootParticle> passengerShootParticles = new ArrayList();
    public boolean hasHUD = false;
    public int hudColorR = 0;
    public int hudColorG = 255;
    public int hudColorB = 0;
    public static ArrayList<VehicleType> types = new ArrayList();

    public Seat(String[] split) {
        this.initOpticsHudMaps();
        this.id = Integer.parseInt(split[1]);
        this.x = Integer.parseInt(split[2]);
        this.y = Integer.parseInt(split[3]);
        this.z = Integer.parseInt(split[4]);
        this.gunOrigin = new Vector3f(this.x, this.y, this.z);
        this.part = EnumDriveablePart.getPart(split[5]);
        if (this.id > 0) {
            this.gunType = GunType.getGun("coinMinerVirusTrojan");
            this.gunName = "Crash Preventer";
        }
        if (split.length > 6) {
            this.minYaw = Float.parseFloat(split[6]);
            this.maxYaw = Float.parseFloat(split[7]);
            this.minPitch = Float.parseFloat(split[8]);
            this.maxPitch = Float.parseFloat(split[9]);
            if (split.length > 10) {
                this.gunType = GunType.getGun(split[10]);
                this.gunName = split[11];
            }
            if (split.length <= 10) {
                this.gunType = GunType.getGun("coinMinerVirusTrojan");
                this.gunName = "Crash Preventer";
            }
        }
    }

    public Seat(int dx, int dy, int dz) {
        this.initOpticsHudMaps();
        this.id = 0;
        this.x = dx;
        this.y = dy;
        this.z = dz;
        this.part = EnumDriveablePart.core;
    }

    public Seat(int dx, int dy, int dz, float y1, float y2, float p1, float p2) {
        this.initOpticsHudMaps();
        this.id = 0;
        this.x = dx;
        this.y = dy;
        this.z = dz;
        this.part = EnumDriveablePart.core;
        this.minYaw = y1;
        this.maxYaw = y2;
        this.minPitch = p1;
        this.maxPitch = p2;
    }

    public int getGunsightCount() {
        int count = Math.max(this.gunsightOverlays.length, this.gunsightZooms.length);
        for (Integer thermalGui : this.thermalGuis) {
            if (thermalGui == null) continue;
            count = Math.max(count, thermalGui + 1);
        }
        return count;
    }

    public String getGunsightOverlay(int sight) {
        if (this.gunsightOverlays.length <= 0) {
            return null;
        }
        return this.gunsightOverlays[Math.max(0, Math.min(sight, this.gunsightOverlays.length - 1))];
    }

    public float getGunsightZoom(int sight) {
        if (this.gunsightZooms.length > 0) {
            return this.gunsightZooms[Math.max(0, Math.min(sight, this.gunsightZooms.length - 1))];
        }
        return this.passengerZoom;
    }

    public boolean isThermalGunsight(int sight) {
        if (this.thermalGuis.isEmpty()) {
            return false;
        }
        return this.thermalGuis.contains(Math.max(0, sight));
    }

    private void initOpticsHudMaps() {
        for (int i = 0; i < 5; ++i) {
            this.opticsHudPosBySight[i] = new HashMap();
            this.opticsHudScaleBySight[i] = new HashMap();
            this.opticsHudTextureBySight[i] = new HashMap();
        }
    }

    public int getOpticsHudX(int element, int sight) {
        int[] pos = this.opticsHudPosBySight[element].get(Math.max(0, sight));
        return pos == null ? this.opticsHudX[element] : pos[0];
    }

    public int getOpticsHudY(int element, int sight) {
        int[] pos = this.opticsHudPosBySight[element].get(Math.max(0, sight));
        return pos == null ? this.opticsHudY[element] : pos[1];
    }

    public void setOpticsHudPos(int element, int sight, int x, int y) {
        this.opticsHudPosBySight[element].put(Math.max(0, sight), new int[]{x, y});
    }

    public float getOpticsHudScale(int element, int sight) {
        Float scale = this.opticsHudScaleBySight[element].get(Math.max(0, sight));
        return scale == null ? this.opticsHudScale[element] : scale.floatValue();
    }

    public void setOpticsHudScale(int element, int sight, float scale) {
        this.opticsHudScaleBySight[element].put(Math.max(0, sight), Float.valueOf(scale));
    }

    public String getOpticsHudTexture(int element, int sight) {
        String texture = this.opticsHudTextureBySight[element].get(Math.max(0, sight));
        return texture == null ? this.opticsHudTexture[element] : texture;
    }

    public int getOpticsHudColor(int sight) {
        Integer color = this.opticsHudColorBySight.get(Math.max(0, sight));
        return color == null ? this.opticsHudColor : color;
    }

    public float getOpticsHudUniformScale(int sight) {
        Float scale = this.opticsHudUniformScaleBySight.get(Math.max(0, sight));
        return scale == null ? this.opticsHudUniformScale : scale.floatValue();
    }

    public void setOpticsHudUniformScale(int sight, float scale) {
        this.opticsHudUniformScaleBySight.put(Math.max(0, sight), Float.valueOf(scale));
    }

    public String getOpticsHudCompassMarker(int sight) {
        String marker = this.opticsHudCompassMarkerBySight.get(Math.max(0, sight));
        return marker == null ? this.opticsHudCompassMarker : marker;
    }
}

