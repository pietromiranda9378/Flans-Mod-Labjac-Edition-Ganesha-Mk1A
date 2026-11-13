/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.StatCollector
 */
package com.flansmod.client;

import net.minecraft.util.StatCollector;

public enum AimType {
    HOLD,
    TOGGLE;


    public String getName() {
        return StatCollector.func_74838_a((String)String.format("aimtype.%s.name", this.name().toLowerCase()));
    }

    public static AimType fromString(String input) {
        for (AimType aimType : AimType.values()) {
            if (!aimType.name().equalsIgnoreCase(input)) continue;
            return aimType;
        }
        return null;
    }

    public String toString() {
        return this.name().toLowerCase();
    }
}

