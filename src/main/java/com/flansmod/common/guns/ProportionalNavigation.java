/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.guns;

public final class ProportionalNavigation {
    private static final double EPSILON = 1.0E-12;

    private ProportionalNavigation() {
    }

    public static void steer(double[] velocity, double rx, double ry, double rz, double targetVX, double targetVY, double targetVZ, double gain, double maxTurnDegrees) {
        double az;
        double ay;
        double vx = velocity[0];
        double vy = velocity[1];
        double vz = velocity[2];
        double rangeSq = rx * rx + ry * ry + rz * rz;
        double speedSq = vx * vx + vy * vy + vz * vz;
        if (!Double.isFinite(rangeSq) || !Double.isFinite(speedSq) || rangeSq < 1.0E-12 || speedSq < 1.0E-12 || !Double.isFinite(gain) || !Double.isFinite(maxTurnDegrees) || gain <= 0.0 || maxTurnDegrees <= 0.0) {
            return;
        }
        double rvx = targetVX - vx;
        double rvy = targetVY - vy;
        double rvz = targetVZ - vz;
        double closingSpeed = -(rx * rvx + ry * rvy + rz * rvz) / Math.sqrt(rangeSq);
        if (!Double.isFinite(closingSpeed) || closingSpeed <= 0.0) {
            return;
        }
        double wx = (ry * rvz - rz * rvy) / rangeSq;
        double wy = (rz * rvx - rx * rvz) / rangeSq;
        double wz = (rx * rvy - ry * rvx) / rangeSq;
        double speed = Math.sqrt(speedSq);
        double ux = vx / speed;
        double uy = vy / speed;
        double uz = vz / speed;
        double factor = Math.min(10.0, gain) * closingSpeed;
        double ax = factor * (wy * uz - wz * uy);
        double acceleration = Math.sqrt(ax * ax + (ay = factor * (wz * ux - wx * uz)) * ay + (az = factor * (wx * uy - wy * ux)) * az);
        if (!Double.isFinite(acceleration) || acceleration < 1.0E-12) {
            return;
        }
        double turn = Math.min(Math.atan2(acceleration, speed), Math.toRadians(Math.min(90.0, maxTurnDegrees)));
        double forward = Math.cos(turn) * speed;
        double lateral = Math.sin(turn) * speed / acceleration;
        velocity[0] = ux * forward + ax * lateral;
        velocity[1] = uy * forward + ay * lateral;
        velocity[2] = uz * forward + az * lateral;
    }

    public static double gainAtRange(double range, double cruiseGain, double terminalRange, double terminalGain) {
        if (terminalRange <= 0.0 || range >= terminalRange) {
            return cruiseGain;
        }
        double blend = Math.max(0.0, Math.min(1.0, (terminalRange - range) / Math.max(1.0, terminalRange * 0.2)));
        return cruiseGain + (terminalGain - cruiseGain) * blend;
    }
}

