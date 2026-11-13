/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.guns;

public enum EnumSecondaryFunction {
    ZOOM,
    ADS_ZOOM,
    MELEE,
    CUSTOM_MELEE;


    public static EnumSecondaryFunction get(String s) {
        if ((s = s.toLowerCase()).equals("zoom")) {
            return ZOOM;
        }
        if (s.equals("melee")) {
            return MELEE;
        }
        if (s.equals("custommelee")) {
            return CUSTOM_MELEE;
        }
        return ADS_ZOOM;
    }
}

