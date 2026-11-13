/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

public enum EnumRemoteDroneFlightMode {
    INHERIT,
    PLANE,
    HELICOPTER,
    QUADCOPTER;


    public static EnumRemoteDroneFlightMode fromString(String value) {
        if (value == null) {
            return INHERIT;
        }
        if (value.equalsIgnoreCase("plane") || value.equalsIgnoreCase("fixedwing") || value.equalsIgnoreCase("fixed-wing")) {
            return PLANE;
        }
        if (value.equalsIgnoreCase("helicopter") || value.equalsIgnoreCase("heli")) {
            return HELICOPTER;
        }
        if (value.equalsIgnoreCase("quadcopter") || value.equalsIgnoreCase("quad") || value.equalsIgnoreCase("multirotor")) {
            return QUADCOPTER;
        }
        return INHERIT;
    }
}

