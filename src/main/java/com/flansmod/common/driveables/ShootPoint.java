/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.DriveablePosition;
import com.flansmod.common.vector.Vector3f;

public class ShootPoint {
    public DriveablePosition rootPos;
    public Vector3f offPos;
    public float convergentAngle = 0.0f;
    public boolean musik = false;

    public ShootPoint(DriveablePosition driverPos, Vector3f offsetPos, Float convergent, Boolean scrageMusik) {
        this.rootPos = driverPos;
        this.offPos = offsetPos;
        this.convergentAngle = convergent.floatValue();
        this.musik = scrageMusik;
    }
}

