/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.teams;

public class TeamObjectiveSnapshot {
    public final int id;
    public final String name;
    public final int ownerTeamId;
    public final int capturingTeamId;
    public final float captureProgress;
    public final boolean contested;
    public final boolean spawnPoint;
    public final int captureRadius;
    public final double x;
    public final double y;
    public final double z;

    public TeamObjectiveSnapshot(int id, String name, int ownerTeamId, int capturingTeamId, float captureProgress, boolean contested, boolean spawnPoint, double x, double y, double z) {
        this(id, name, ownerTeamId, capturingTeamId, captureProgress, contested, spawnPoint, 16, x, y, z);
    }

    public TeamObjectiveSnapshot(int id, String name, int ownerTeamId, int capturingTeamId, float captureProgress, boolean contested, boolean spawnPoint, int captureRadius, double x, double y, double z) {
        this.id = id;
        this.name = name == null ? "" : name;
        this.ownerTeamId = ownerTeamId;
        this.capturingTeamId = capturingTeamId;
        this.captureProgress = TeamObjectiveSnapshot.clamp01(captureProgress);
        this.contested = contested;
        this.spawnPoint = spawnPoint;
        this.captureRadius = captureRadius < 1 ? 1 : captureRadius;
        this.x = x;
        this.y = y;
        this.z = z;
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

