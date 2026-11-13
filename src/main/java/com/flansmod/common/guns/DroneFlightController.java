/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.MathHelper
 */
package com.flansmod.common.guns;

import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.util.MathHelper;

public final class DroneFlightController {
    private float rotorPower;
    private float collective;
    private float headingX;
    private float headingZ = 1.0f;
    private float droneYaw;
    private float dronePitch;
    private float droneRoll;
    private boolean attitudeInitialized;
    private boolean hoverLatched;
    private boolean hoverKeyDown;
    private double hoverX;
    private double hoverY;
    private double hoverZ;
    private int controllerLossTicks;

    public void update(EntityBullet bullet) {
        boolean descend;
        boolean failsafeHover;
        boolean hoverPressed;
        BulletType type = bullet.type;
        this.initializeAttitude(bullet);
        bullet.prevDroneRenderRoll = bullet.droneRenderRoll;
        boolean controllerValid = bullet.hasValidDroneController();
        this.controllerLossTicks = controllerValid ? 0 : ++this.controllerLossTicks;
        boolean useLastCommand = controllerValid || this.controllerLossTicks <= type.droneControllerGraceTicks;
        boolean bl = hoverPressed = controllerValid && bullet.getDroneHoverCommand();
        if (hoverPressed && !this.hoverKeyDown) {
            this.setHover(!this.hoverLatched, bullet);
        }
        this.hoverKeyDown = hoverPressed;
        boolean bl2 = failsafeHover = !useLastCommand && this.controllerLossTicks <= type.droneControllerGraceTicks + type.droneControllerLossHoverTicks;
        if (failsafeHover && !this.hoverLatched) {
            this.setHover(true, bullet);
        }
        String lossBehavior = type.droneControllerLossBehavior;
        boolean ballistic = !useLastCommand && !failsafeHover && "ballistic".equals(lossBehavior);
        boolean bl3 = descend = !useLastCommand && !failsafeHover && !ballistic;
        if (ballistic || descend) {
            this.hoverLatched = false;
        }
        if (!useLastCommand && !failsafeHover && "selfdestruct".equals(lossBehavior) && this.controllerLossTicks >= type.droneControllerLossSelfDestructTicks) {
            if (!bullet.field_70170_p.field_72995_K) {
                bullet.func_70106_y();
            }
            return;
        }
        float rotorTarget = ballistic ? 0.0f : (descend ? 0.55f : 1.0f);
        float spoolRate = rotorTarget > this.rotorPower ? type.droneRotorSpoolUp : type.droneRotorSpoolDown;
        this.rotorPower += DroneFlightController.clamp(rotorTarget - this.rotorPower, -spoolRate, spoolRate);
        this.rotorPower = DroneFlightController.clamp(this.rotorPower, 0.0f, 1.0f);
        if (ballistic) {
            bullet.field_70159_w *= (double)type.dragInAir;
            bullet.field_70181_x = bullet.field_70181_x * (double)type.dragInAir - (double)type.droneGravity;
            bullet.field_70179_y *= (double)type.dragInAir;
            this.updateAttitude(bullet, 0.0f, 0.0f);
            DroneFlightController.finiteOrStop(bullet);
            return;
        }
        Vector3f look = bullet.getDroneAimVector();
        float desiredPitch = DroneFlightController.clamp((float)(-Math.asin(DroneFlightController.clamp(look.y, -1.0f, 1.0f)) * 180.0 / Math.PI), -type.droneMaxPitch, type.droneMaxPitch);
        float horizontalLook = (float)Math.sqrt(look.x * look.x + look.z * look.z);
        float desiredRoll = 0.0f;
        float mouseYawStep = 0.0f;
        if (horizontalLook > 0.001f) {
            float lookYaw = (float)(Math.atan2(look.x, look.z) * 180.0 / Math.PI);
            float headingError = MathHelper.func_76142_g((float)(lookYaw - this.droneYaw));
            mouseYawStep = DroneFlightController.clamp(headingError * type.droneYawResponse, -type.droneMaxYawRate, type.droneMaxYawRate);
            desiredRoll = DroneFlightController.clamp(headingError, -type.droneMaxRoll, type.droneMaxRoll);
        }
        if (this.hoverLatched || failsafeHover || descend) {
            desiredPitch = 0.0f;
            desiredRoll = 0.0f;
        }
        float yawStep = DroneFlightController.clamp(mouseYawStep + bullet.getDroneYawInput() * type.droneMaxYawRate, -type.droneMaxYawRate, type.droneMaxYawRate);
        bullet.field_70177_z = this.droneYaw = MathHelper.func_76142_g((float)(this.droneYaw + yawStep));
        this.headingX = (float)Math.sin((double)this.droneYaw * Math.PI / 180.0);
        this.headingZ = (float)Math.cos((double)this.droneYaw * Math.PI / 180.0);
        this.updateAttitude(bullet, desiredPitch, desiredRoll);
        float collectiveTarget = this.hoverLatched || failsafeHover ? 0.5f : (descend ? 0.25f : bullet.getDroneCollectiveInput());
        this.collective += DroneFlightController.clamp(collectiveTarget - this.collective, -type.droneCollectiveRate, type.droneCollectiveRate);
        this.collective = DroneFlightController.clamp(this.collective, 0.0f, 1.0f);
        double gravity = 0.05;
        double pitchRadians = (double)this.dronePitch * Math.PI / 180.0;
        double rollRadians = (double)this.droneRoll * Math.PI / 180.0;
        double forwardTilt = Math.sin(pitchRadians);
        double sideTilt = Math.sin(rollRadians);
        double verticalLift = Math.cos(pitchRadians) * Math.cos(rollRadians);
        double thrust = 0.067 * ((double)type.droneLiftMultiplier / 2.15) * (double)this.rotorPower;
        double upwardsForce = (double)this.collective * thrust + (gravity - thrust / 2.0);
        if (this.collective < 0.5f) {
            upwardsForce = gravity * (double)this.collective * 2.0;
        }
        double rightX = this.headingZ;
        double rightZ = -this.headingX;
        bullet.field_70159_w += upwardsForce * ((double)this.headingX * forwardTilt + rightX * sideTilt) * 0.5;
        bullet.field_70181_x += upwardsForce * verticalLift - gravity;
        bullet.field_70179_y += upwardsForce * ((double)this.headingZ * forwardTilt + rightZ * sideTilt) * 0.5;
        if (this.hoverLatched || failsafeHover) {
            this.applyHoverCorrection(bullet, type, this.rotorPower);
        }
        double heliDrag = DroneFlightController.clamp(1.0 - 5.0 * (double)type.droneForwardDrag, 0.5, 1.0);
        bullet.field_70159_w *= 1.0 - (1.0 - heliDrag) / 5.0;
        bullet.field_70181_x *= heliDrag;
        bullet.field_70179_y *= 1.0 - (1.0 - heliDrag) / 5.0;
        double horizontalSpeed = Math.sqrt(bullet.field_70159_w * bullet.field_70159_w + bullet.field_70179_y * bullet.field_70179_y);
        if (horizontalSpeed > (double)type.droneMaxHorizontalSpeed) {
            double scale = (double)type.droneMaxHorizontalSpeed / horizontalSpeed;
            bullet.field_70159_w *= scale;
            bullet.field_70179_y *= scale;
        }
        bullet.field_70181_x = DroneFlightController.clamp(bullet.field_70181_x, (double)(-type.droneMaxDescentSpeed), (double)type.droneMaxClimbSpeed);
        DroneFlightController.finiteOrStop(bullet);
    }

    private void applyHoverCorrection(EntityBullet bullet, BulletType type, float authority) {
        double desiredX = DroneFlightController.clamp((this.hoverX - bullet.field_70165_t) * (double)type.droneHoverHorizontalGain, (double)(-type.droneMaxHorizontalSpeed), (double)type.droneMaxHorizontalSpeed);
        double desiredZ = DroneFlightController.clamp((this.hoverZ - bullet.field_70161_v) * (double)type.droneHoverHorizontalGain, (double)(-type.droneMaxHorizontalSpeed), (double)type.droneMaxHorizontalSpeed);
        double desiredY = DroneFlightController.clamp((this.hoverY - bullet.field_70163_u) * (double)type.droneHoverAltitudeGain, (double)(-type.droneMaxDescentSpeed), (double)type.droneMaxClimbSpeed);
        double response = type.droneVerticalResponse * authority;
        bullet.field_70159_w += DroneFlightController.clamp(desiredX - bullet.field_70159_w, (double)(-type.droneHorizontalAcceleration), (double)type.droneHorizontalAcceleration) * (double)authority;
        bullet.field_70179_y += DroneFlightController.clamp(desiredZ - bullet.field_70179_y, (double)(-type.droneHorizontalAcceleration), (double)type.droneHorizontalAcceleration) * (double)authority;
        bullet.field_70181_x += (desiredY - bullet.field_70181_x) * response;
    }

    private void setHover(boolean enabled, EntityBullet bullet) {
        this.hoverLatched = enabled;
        if (enabled) {
            this.hoverX = bullet.field_70165_t;
            this.hoverY = bullet.field_70163_u;
            this.hoverZ = bullet.field_70161_v;
        }
    }

    private void initializeAttitude(EntityBullet bullet) {
        if (this.attitudeInitialized) {
            return;
        }
        double horizontalSpeed = Math.sqrt(bullet.field_70159_w * bullet.field_70159_w + bullet.field_70179_y * bullet.field_70179_y);
        if (horizontalSpeed > 1.0E-4) {
            this.headingX = (float)(bullet.field_70159_w / horizontalSpeed);
            this.headingZ = (float)(bullet.field_70179_y / horizontalSpeed);
            this.droneYaw = (float)(Math.atan2(this.headingX, this.headingZ) * 180.0 / Math.PI);
        } else {
            this.droneYaw = bullet.field_70177_z;
            this.headingX = (float)Math.sin((double)this.droneYaw * Math.PI / 180.0);
            this.headingZ = (float)Math.cos((double)this.droneYaw * Math.PI / 180.0);
        }
        bullet.field_70177_z = this.droneYaw;
        bullet.field_70125_A = this.dronePitch = DroneFlightController.clamp(bullet.field_70125_A, -bullet.type.droneMaxPitch, bullet.type.droneMaxPitch);
        bullet.prevDroneRenderRoll = 0.0f;
        bullet.droneRenderRoll = 0.0f;
        this.rotorPower = 0.8f;
        this.collective = 0.5f;
        this.attitudeInitialized = true;
    }

    private void updateAttitude(EntityBullet bullet, float desiredPitch, float desiredRoll) {
        BulletType type = bullet.type;
        float pitchStep = (desiredPitch - this.dronePitch) * type.dronePitchResponse;
        float rollStep = (desiredRoll - this.droneRoll) * type.droneRollResponse;
        this.dronePitch += pitchStep;
        this.droneRoll += rollStep;
        bullet.field_70125_A = this.dronePitch;
        bullet.droneRenderRoll = this.droneRoll;
    }

    private static void finiteOrStop(EntityBullet bullet) {
        if (Double.isNaN(bullet.field_70159_w) || Double.isInfinite(bullet.field_70159_w) || Double.isNaN(bullet.field_70181_x) || Double.isInfinite(bullet.field_70181_x) || Double.isNaN(bullet.field_70179_y) || Double.isInfinite(bullet.field_70179_y)) {
            bullet.field_70179_y = 0.0;
            bullet.field_70181_x = 0.0;
            bullet.field_70159_w = 0.0;
        }
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}

