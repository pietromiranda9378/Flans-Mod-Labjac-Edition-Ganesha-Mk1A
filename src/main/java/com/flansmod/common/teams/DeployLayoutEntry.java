/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.teams;

public class DeployLayoutEntry {
    public final String key;
    public final float x;
    public final float y;

    public DeployLayoutEntry(String key, float x, float y) {
        this.key = key == null ? "" : key;
        this.x = DeployLayoutEntry.clamp01(x);
        this.y = DeployLayoutEntry.clamp01(y);
    }

    private static float clamp01(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1.0f) {
            return 1.0f;
        }
        return value;
    }
}

