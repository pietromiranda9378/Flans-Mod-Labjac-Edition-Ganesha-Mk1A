/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.driveables;

import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.FlightController;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.vector.Vector3f;

public final class QuadcopterPhysics {
    private float forwardThrust;
    private float strafeThrust;
    private int forwardTicks;
    private int strafeTicks;
    private int verticalTicks;
    private boolean movementPending;
    private double beforeX;
    private double beforeY;
    private double beforeZ;
    private double requestedX;
    private double requestedY;
    private double requestedZ;

    public void step(EntityPlane plane, FlightController control) {
        PlaneType type = plane.getPlaneType();
        DriveableData data = plane.getDriveableData();
        if (type == null || data == null) {
            return;
        }
        boolean controlled = plane.isRemoteControlActive() && plane.hasRecentRemoteDroneInput();
        boolean powered = controlled && (plane.hasRemoteDroneCreativeOperator() || data.fuelInTank > 0.0f) && plane.isPartIntact(EnumDriveablePart.core) && plane.isPartIntact(EnumDriveablePart.airframe);
        float forward = powered ? plane.getRemoteDroneForwardCommand() : 0.0f;
        float strafe = powered ? plane.getRemoteDroneStrafeCommand() : 0.0f;
        float vertical = powered ? plane.getRemoteDroneVerticalCommand() : 0.0f;
        float pitch = QuadcopterPhysics.clamp(plane.axes.getPitch() + (powered ? plane.getRemoteDronePitchCommand() : 0.0f), -80.0f, 80.0f);
        double pitchRadians = Math.toRadians(pitch);
        boolean airborne = !plane.field_70122_E;
        this.forwardTicks = airborne && forward != 0.0f ? Math.min(this.forwardTicks + 1, 5) : 0;
        this.strafeTicks = airborne && strafe != 0.0f ? Math.min(this.strafeTicks + 1, 5) : 0;
        this.forwardThrust = (this.forwardThrust + 0.3f * (float)this.forwardTicks * forward) * 0.7f;
        this.strafeThrust = (this.strafeThrust + 0.3f * (float)this.strafeTicks * strafe) * 0.7f;
        plane.field_70159_w = plane.field_70159_w * (airborne ? 0.965 : 0.8);
        plane.field_70179_y = plane.field_70179_y * (airborne ? 0.965 : 0.8);
        this.verticalTicks = vertical == 0.0f ? 0 : Math.min(this.verticalTicks + 1, 5);
        if (powered) {
            double maxVertical = Math.max(0.05, (double)type.quadcopterMaxClimbMps / 20.0);
            double targetVertical = (double)vertical * maxVertical * (double)this.verticalTicks / 5.0 - Math.sin(pitchRadians) * (double)this.forwardThrust / 3.5 * maxVertical;
            targetVertical = Math.max(-maxVertical, Math.min(maxVertical, targetVertical));
            if (!airborne && vertical <= 0.0f) {
                targetVertical = 0.0;
            }
            plane.field_70181_x = QuadcopterPhysics.approach(plane.field_70181_x, targetVertical, Math.max(0.025, maxVertical * 0.2));
        } else {
            plane.field_70181_x -= 0.06;
        }
        float maxTilt = Math.min(30.0f, type.quadcopterMaxTiltDegrees);
        float leveling = airborne ? 0.9f : 0.63f;
        float roll = QuadcopterPhysics.clamp(plane.axes.getRoll() * leveling + this.strafeThrust, -maxTilt, maxTilt);
        double yawRadians = Math.toRadians(plane.axes.getYaw());
        double cos = Math.cos(yawRadians);
        double sin = Math.sin(yawRadians);
        if (powered) {
            plane.field_70159_w += (cos * Math.cos(pitchRadians) * (double)this.forwardThrust + sin * (double)this.strafeThrust) * 0.017;
            plane.field_70179_y += (sin * Math.cos(pitchRadians) * (double)this.forwardThrust - cos * (double)this.strafeThrust) * 0.017;
        }
        float yaw = plane.axes.getYaw() + (powered ? plane.getRemoteDroneYawCommand() : 0.0f);
        plane.axes.setAngles(yaw, pitch, roll);
        QuadcopterPhysics.limitVelocity(plane, type);
        plane.throttle = powered ? 1.0f : 0.0f;
        control.V = (float)Math.sqrt(plane.field_70159_w * plane.field_70159_w + plane.field_70179_y * plane.field_70179_y) * 20.0f;
        control.Vh = (float)plane.field_70181_x * 20.0f;
        plane.lastPos = new Vector3f(plane.field_70159_w, plane.field_70181_x, plane.field_70179_y);
        this.beginMovement(plane);
    }

    private static void limitVelocity(EntityPlane plane, PlaneType type) {
        double maxHorizontal = Math.max(0.05, (double)type.quadcopterMaxSpeedKmh / 72.0);
        double horizontal = Math.sqrt(plane.field_70159_w * plane.field_70159_w + plane.field_70179_y * plane.field_70179_y);
        if (horizontal > maxHorizontal) {
            double scale = maxHorizontal / horizontal;
            plane.field_70159_w *= scale;
            plane.field_70179_y *= scale;
        }
        double maxVertical = Math.max(0.05, (double)type.quadcopterMaxClimbMps / 20.0);
        plane.field_70181_x = Math.max(-maxVertical, Math.min(maxVertical, plane.field_70181_x));
    }

    public void reconcileAfterMovement(EntityPlane plane) {
        if (!this.movementPending) {
            return;
        }
        this.movementPending = false;
        plane.field_70159_w = QuadcopterPhysics.reconcile(this.requestedX, plane.field_70165_t - this.beforeX, plane.field_70159_w);
        plane.field_70181_x = QuadcopterPhysics.reconcile(this.requestedY, plane.field_70163_u - this.beforeY, plane.field_70181_x);
        plane.field_70179_y = QuadcopterPhysics.reconcile(this.requestedZ, plane.field_70161_v - this.beforeZ, plane.field_70179_y);
    }

    private void beginMovement(EntityPlane plane) {
        this.movementPending = true;
        this.beforeX = plane.field_70165_t;
        this.beforeY = plane.field_70163_u;
        this.beforeZ = plane.field_70161_v;
        this.requestedX = plane.field_70159_w;
        this.requestedY = plane.field_70181_x;
        this.requestedZ = plane.field_70179_y;
    }

    private static double reconcile(double requested, double actual, double current) {
        return Math.abs(requested - actual) > 0.05 && Math.abs(actual) + 0.02 < Math.abs(requested) ? actual : current;
    }

    private static float clamp(float value, float minimum, float maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }

    private static double approach(double current, double target, double maxStep) {
        double delta = target - current;
        if (delta > maxStep) {
            return current + maxStep;
        }
        if (delta < -maxStep) {
            return current - maxStep;
        }
        return target;
    }
}

