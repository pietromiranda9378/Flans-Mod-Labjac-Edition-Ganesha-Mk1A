/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBase
 */
package com.flansmod.common.entity;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.types.TypeFile;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;

public class PlaneTargetType
extends InfoType {
    public static final ArrayList<PlaneTargetType> types = new ArrayList();
    public String planeShortName;
    public String maneuver = "straight";
    public float throttle = 1.0f;
    public float controlStrength = 4.0f;
    public int maneuverPeriod = 240;
    public int paintjobID = 0;

    public PlaneTargetType(TypeFile file) {
        super(file);
        types.add(this);
    }

    @Override
    public void preRead(TypeFile file) {
    }

    @Override
    public void postRead(TypeFile file) {
        if (this.planeShortName == null || PlaneType.getPlane(this.planeShortName) == null) {
            FlansMod.log("Plane target " + this.shortName + " references missing plane type " + this.planeShortName);
        }
        this.throttle = PlaneTargetType.clamp(this.throttle, 0.0f, 1.0f);
        this.controlStrength = PlaneTargetType.clamp(this.controlStrength, 0.1f, 20.0f);
        this.maneuverPeriod = Math.max(20, Math.min(2400, this.maneuverPeriod));
        this.paintjobID = Math.max(0, this.paintjobID);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        block13: {
            super.read(split, file);
            try {
                if (split[0].equals("Plane") || split[0].equals("PlaneType")) {
                    this.planeShortName = split[1];
                } else if (split[0].equals("Maneuver")) {
                    this.maneuver = split[1];
                } else if (split[0].equals("Throttle") || split[0].equals("Speed")) {
                    this.throttle = Float.parseFloat(split[1]);
                } else if (split[0].equals("ControlStrength")) {
                    this.controlStrength = Float.parseFloat(split[1]);
                } else if (split[0].equals("ManeuverPeriod")) {
                    this.maneuverPeriod = Integer.parseInt(split[1]);
                } else if (split[0].equals("Paintjob") || split[0].equals("PaintjobID")) {
                    this.paintjobID = Integer.parseInt(split[1]);
                }
            }
            catch (Exception e) {
                FlansMod.log("Failed to read plane target line in " + file.name);
                if (!FlansMod.printStackTrace) break block13;
                e.printStackTrace();
            }
        }
    }

    public PlaneType getPlaneType() {
        return PlaneType.getPlane(this.planeShortName);
    }

    public static PlaneTargetType getTarget(String find) {
        if (find == null) {
            return null;
        }
        for (PlaneTargetType type : types) {
            if (type.shortName == null || !type.shortName.equalsIgnoreCase(find)) continue;
            return type;
        }
        return null;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public float GetRecommendedScale() {
        return 1.0f;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public ModelBase GetModel() {
        return null;
    }
}

