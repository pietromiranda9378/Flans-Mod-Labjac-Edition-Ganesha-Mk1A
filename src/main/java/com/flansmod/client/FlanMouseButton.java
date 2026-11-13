/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.StatCollector
 */
package com.flansmod.client;

import net.minecraft.util.StatCollector;

public enum FlanMouseButton {
    LEFT(0),
    RIGHT(1);

    private int buttonNumber;

    private FlanMouseButton(int button) {
        this.buttonNumber = button;
    }

    public String getName() {
        return StatCollector.func_74838_a((String)String.format("firebutton.%s.name", this.name().toLowerCase()));
    }

    public int getButton() {
        return this.buttonNumber;
    }

    public static FlanMouseButton fromString(String input) {
        for (FlanMouseButton buttonType : FlanMouseButton.values()) {
            if (!buttonType.name().equalsIgnoreCase(input)) continue;
            return buttonType;
        }
        return null;
    }

    public String toString() {
        return this.name().toLowerCase();
    }
}

