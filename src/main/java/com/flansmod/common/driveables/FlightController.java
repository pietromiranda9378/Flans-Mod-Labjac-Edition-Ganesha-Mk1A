/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.DamageSource
 */
package com.flansmod.common.driveables;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.EnumRemoteDroneFlightMode;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.Propeller;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.util.DamageSource;

public class FlightController {
    public boolean leftWing = true;
    public boolean rightWing = true;
    public boolean tail = true;
    public float throttle;
    public float yawControl;
    public float pitchControl;
    public float rollControl;
    public EnumPlaneMode mode;
    public float gravity = 1.0f;
    public float drag = 0.0f;
    public float dragerino = 5.0f;
    public float thrust = 0.0f;
    public float lift = 0.0f;
    public float V = 0.0f;
    public float T = 0.0f;
    public float Vh = 0.0f;
    public float stallMS = 0.0f;
    public float nuTakeoffMPH = 0.0f;
    public float Lc = 0.0f;
    public float Lcc = 0.0f;
    public float Gfactor = 1.0f;
    public float speedBleedGrace = 0.0f;
    public Vector3f angularMomentum = new Vector3f(0.0f, 0.0f, 0.0f);
    private Object mounted;
    public float acceleration;
    public float agility = 0.0f;
    public float doomsday = 0.0f;

    private float getPartHealthRatio(EntityPlane plane, EnumDriveablePart partType) {
        if (plane == null || plane.getDriveableData() == null || plane.getDriveableData().parts == null) {
            return 1.0f;
        }
        DriveablePart part = plane.getDriveableData().parts.get((Object)partType);
        if (part == null || part.maxHealth <= 0) {
            return 1.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, (float)part.health / (float)part.maxHealth));
    }

    private boolean isHeliCrashing(EntityPlane plane, PlaneType type) {
        return plane != null && type != null && this.mode == EnumPlaneMode.HELI && (!plane.isPartIntact(EnumDriveablePart.tail) || this.getPartHealthRatio(plane, EnumDriveablePart.core) <= 0.0f || this.getPartHealthRatio(plane, EnumDriveablePart.airframe) <= 0.0f);
    }

    public void UpdateParams(EntityPlane plane) {
        this.throttle = plane.throttle;
        this.yawControl = plane.flapsYaw;
        this.pitchControl = (plane.flapsPitchLeft + plane.flapsPitchRight) / 2.0f;
        this.rollControl = (plane.flapsPitchRight - plane.flapsPitchLeft) / 2.0f;
        this.mode = plane.mode;
    }

    public void fly(EntityPlane plane) {
        PlaneType type = plane.getPlaneType();
        DriveableData data = plane.getDriveableData();
        this.UpdateParams(plane);
        if (type.remoteDrone && type.remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER) {
            this.gravity = 0.0f;
            this.angularMomentum.z = 0.0f;
            this.angularMomentum.y = 0.0f;
            this.angularMomentum.x = 0.0f;
            if (plane.field_70170_p.field_72995_K && !plane.isRemoteControlActive()) {
                return;
            }
            plane.quadcopterPhysics.step(plane, this);
            return;
        }
        this.SetAxes(plane);
        this.thrust = 0.01f * (0.85f + (data.engine == null ? 0.0f : 2.5f));
        float EffectiveMass = type.mass + Math.abs(plane.getDriveableData().addedWeight);
        this.stallMS = 0.44704f * type.takeoffSpeed;
        this.Lc = (float)(9.8 * (double)type.mass / (double)(this.stallMS * this.stallMS));
        this.Lcc = (float)(((double)(this.Lc * (0.44704f * type.maxSpeed * 0.44704f * type.maxSpeed)) - (double)type.mass * 9.8) / (double)(type.climbRate * type.climbRate));
        this.gravity = 0.098000005f;
        switch (this.mode) {
            case PLANE: {
                this.PlaneModeFly(plane);
                break;
            }
            case HELI: {
                this.HeliModeFly(plane);
                this.drag = 1.0f - 0.05f * type.drag;
                break;
            }
        }
    }

    public void SetAxes(EntityPlane plane) {
        float sensitivityAdjust;
        PlaneType type = plane.getPlaneType();
        if (this.mode == EnumPlaneMode.HELI) {
            this.setHelicopterAxes(plane, type);
            return;
        }
        float effectiveMass2 = type.mass + plane.getDriveableData().addedWeight / 2.0f + 1488.0f * plane.getDriveableData().addedWeight / type.mass * plane.getDriveableData().addedWeight / type.mass;
        float labjacTickSpeed = (float)(1.0 * Math.exp(0.487708 * (double)(this.V * 2.23694f / 767.0f)));
        float sensitivityAdjustYaw = this.V * 2.23694f / (type.maxSpeed / 1.2f) > 0.5f ? 0.5f : this.V * 2.23694f / (type.maxSpeed / 1.2f);
        float f = sensitivityAdjustYaw;
        if (plane.mounted || this.V * 2.23694f < 20.0f) {
            sensitivityAdjustYaw = 0.3f;
        }
        float authorityRange = Math.max(1.0f, (type.maxSpeed - this.nuTakeoffMPH) / 2.0f);
        float authorityCap = this.getPlaneControlAuthorityCap(type.maxSpeed);
        float calculatedAuthority = (this.V * 2.23694f - this.nuTakeoffMPH) / 3.0f / authorityRange;
        float f3 = sensitivityAdjust = Math.min(authorityCap, calculatedAuthority);
        if (this.V * 2.23694f < this.nuTakeoffMPH) {
            sensitivityAdjust = 0.0f;
        }
        if ((double)((float)plane.getSpeedXYZ()) < 0.5 && sensitivityAdjust < -0.1f) {
            sensitivityAdjust = 0.1f;
        }
        float rollerino = 0.0f;
        float pitcherino = 0.0f;
        float speedForgiveness = 1.0f;
        speedForgiveness = type.maxSpeed < 1888.0f ? 0.5f + (-5.6966144E-4f * type.maxSpeed + 1.1708984f) / 2.0f : 0.5f;
        float bullShitBuff = plane.getPlaneType().maxSpeed / plane.getPlaneType().area;
        float anotherJetBuff = 1.0f;
        anotherJetBuff = bullShitBuff > 45.0f ? 0.75f : (bullShitBuff > 30.0f ? 0.8f : (bullShitBuff > 20.0f ? 0.85f : (bullShitBuff > 10.0f ? 0.9f : (bullShitBuff > 5.0f ? 0.95f : 1.0f))));
        float wingLoad = anotherJetBuff * speedForgiveness * effectiveMass2 / plane.getPlaneType().area;
        float placeholderSpeed = plane.getPlaneType().maxSpeed;
        placeholderSpeed = type.hasAfterBurner && !plane.afterBurning ? plane.getPlaneType().cruiseSpeed : plane.getPlaneType().maxSpeed;
        float agilityU = 0.0f;
        float sneed = 7.0f / (placeholderSpeed / 1.5f);
        agilityU = this.V * 2.23694f < placeholderSpeed / 1.5f && this.V * 2.23694f > 1.0f && wingLoad < 150.0f ? (float)((double)0.3f + 0.5 * (-3.5 + 7.0 / (1.0 + Math.exp(-sneed * this.V * 2.23694f)))) : (this.V * 2.23694f >= placeholderSpeed / 1.5f && this.V * 2.23694f < placeholderSpeed / 0.75f && this.V * 2.23694f > 1.0f && wingLoad < 150.0f ? (float)((double)0.3f + 0.5 * (3.5 - 7.0 / (1.0 + Math.exp(-sneed * (this.V * 2.23694f - placeholderSpeed * 1.333f))))) : 0.3f);
        float agilityS = 0.0f;
        float feed = 0.0f;
        if (this.V > 0.0f && wingLoad >= 50.0f && wingLoad < 250.0f && this.V * 2.23694f < placeholderSpeed / 1.5f) {
            feed = 2.25f / (placeholderSpeed / 1.5f * (placeholderSpeed / 1.5f));
            agilityS = 1.345f - feed * (this.V * 2.23694f - placeholderSpeed / 1.5f) * (this.V * 2.23694f - placeholderSpeed / 1.5f);
        } else {
            agilityS = this.V * 2.23694f >= placeholderSpeed / 1.5f && this.V * 2.23694f < placeholderSpeed / 0.75f && this.V * 2.23694f > 1.0f && wingLoad < 150.0f ? (float)((double)0.22f + 0.5 * (2.25 - 7.0 / (1.0 + Math.exp(-sneed * (this.V * 2.23694f - placeholderSpeed * 1.333f))))) : 0.22f;
        }
        float agilityE = 0.0f;
        agilityE = this.V * 2.23694f < placeholderSpeed / 1.5f && this.V > 0.0f && wingLoad >= 150.0f && wingLoad < 350.0f ? 0.15f + 0.51000005f * this.V * 2.23694f / (placeholderSpeed / 1.5f) : (this.V * 2.23694f >= placeholderSpeed / 1.5f && this.V * 2.23694f < placeholderSpeed / 0.75f && wingLoad >= 150.0f && wingLoad < 350.0f ? 0.15f + 0.5f * (1.7f - 1.7f * (this.V * 2.23694f - placeholderSpeed / 1.5f) / (placeholderSpeed / 1.5f)) : 0.15f);
        float agilityR = 0.0f;
        agilityR = this.V * 2.23694f < placeholderSpeed / 1.5f && this.V > 0.0f && wingLoad >= 300.0f ? 0.1f + 0.5f * (0.7f * this.V * 2.23694f) / (placeholderSpeed / 1.5f) : (this.V * 2.23694f >= placeholderSpeed / 1.5f && this.V * 2.23694f < placeholderSpeed / 0.75f && wingLoad >= 300.0f ? 0.1f + 0.5f * (0.7f - 0.7f * (this.V * 2.23694f - placeholderSpeed / 1.5f) / (placeholderSpeed / 1.5f)) : 0.1f);
        this.agility = 0.0f;
        this.agility = wingLoad < 100.0f ? 0.59f * (agilityS * wingLoad / 100.0f + agilityU * (1.0f - wingLoad / 100.0f)) : (wingLoad >= 100.0f && wingLoad < 200.0f ? 0.59f * (agilityE * ((wingLoad - 100.0f) / 100.0f) + agilityS * (1.0f - (wingLoad - 100.0f) / 100.0f)) : (wingLoad >= 200.0f && wingLoad < 300.0f ? 0.59f * (agilityR * ((wingLoad - 200.0f) / 100.0f) + agilityE * (1.0f - (wingLoad - 200.0f) / 100.0f)) : 0.59f * agilityR));
        if (this.agility < 0.1f) {
            this.agility = 0.1f;
        }
        float lowpowerAgility = 0.0f;
        float power = placeholderSpeed * placeholderSpeed / effectiveMass2;
        if (power * this.throttle < 100.0f) {
            lowpowerAgility = this.agility * 0.75f + this.agility * 0.25f * (this.throttle * power / 100.0f);
            if (lowpowerAgility < 0.2f) {
                lowpowerAgility = 0.2f;
            }
        } else {
            lowpowerAgility = 0.0f;
        }
        float yaw = 0.0f;
        float roll = 0.0f;
        float pitch = 0.0f;
        float penalty = 3.0f - 1.5f * (power / 200.0f);
        if (Math.abs(this.yawControl) > 0.1f && this.V > 0.0f) {
            if (this.speedBleedGrace < power) {
                this.speedBleedGrace += 0.2f * (0.05f * Math.abs(this.yawControl));
            }
            if (this.speedBleedGrace > power / 4.0f) {
                this.V /= 1.0f + 7.0f * ((this.speedBleedGrace - power / 4.0f) / (power * 0.75f)) * this.V * this.V / (0.7f * effectiveMass2 * effectiveMass2);
                if (lowpowerAgility > 0.0f) {
                    lowpowerAgility *= 0.99f - 0.7f * ((this.speedBleedGrace - power / penalty) / (power * 0.75f)) * 0.55f;
                } else {
                    this.agility *= 0.99f - 0.7f * ((this.speedBleedGrace - power / penalty) / (power * 0.75f)) * 0.55f;
                }
            } else {
                this.V *= 0.999f;
            }
        } else if (Math.abs(this.pitchControl) > 0.1f && this.V > 0.0f) {
            if (this.speedBleedGrace < power) {
                this.speedBleedGrace += 0.2f * (0.05f * Math.abs(this.pitchControl));
            }
            if (this.speedBleedGrace > power / 4.0f) {
                this.V /= 1.0f + 7.0f * ((this.speedBleedGrace - power / 4.0f) / (power * 0.75f)) * this.V * this.V / (0.7f * effectiveMass2 * effectiveMass2);
                if (lowpowerAgility > 0.0f) {
                    lowpowerAgility *= 0.99f - 0.7f * ((this.speedBleedGrace - power / penalty) / (power * 0.75f)) * 0.55f;
                } else {
                    this.agility *= 0.99f - 0.7f * ((this.speedBleedGrace - power / penalty) / (power * 0.75f)) * 0.55f;
                }
            } else {
                this.V *= 0.999f;
            }
        } else if (Math.abs(this.rollControl) > 0.1f && this.V > 0.0f) {
            if (this.speedBleedGrace < power) {
                this.speedBleedGrace += 0.2f * (0.05f * Math.abs(this.rollControl));
            }
            if (this.speedBleedGrace > power / 4.0f) {
                this.V /= 1.0f + 7.0f * ((this.speedBleedGrace - power / 4.0f) / (power * 0.75f)) * this.V * this.V / (0.7f * effectiveMass2 * effectiveMass2);
                if (lowpowerAgility > 0.0f) {
                    lowpowerAgility *= 0.99f - 0.7f * ((this.speedBleedGrace - power / penalty) / (power * 0.75f)) * 0.55f;
                } else {
                    this.agility *= 0.99f - 0.7f * ((this.speedBleedGrace - power / penalty) / (power * 0.75f)) * 0.55f;
                }
            } else {
                this.V *= 0.999f;
            }
        } else if (this.speedBleedGrace > 0.0f) {
            this.speedBleedGrace -= 0.5f * this.throttle;
        }
        if (this.speedBleedGrace > 0.0f) {
            this.speedBleedGrace -= 0.01f + 0.04f * this.throttle;
        }
        if (this.Gfactor > type.maxG * 0.75f) {
            this.agility *= 0.99f;
            lowpowerAgility *= 0.99f;
        }
        if (this.Gfactor > type.maxG) {
            this.agility *= 0.98f;
            lowpowerAgility *= 0.98f;
        }
        if (this.Gfactor > type.maxG * 1.1f) {
            this.agility *= 0.9f;
            lowpowerAgility *= 0.9f;
        }
        if (this.Gfactor > type.maxG * 1.25f && plane.isPartIntact(EnumDriveablePart.airframe)) {
            this.agility *= 0.8f;
            lowpowerAgility *= 0.8f;
            float hullDamage = 1.0f + (this.Gfactor - type.maxG) * 0.003f * (float)plane.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).maxHealth;
            plane.attackPart(EnumDriveablePart.airframe, DamageSource.field_76367_g, hullDamage);
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largeexplode", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (lowpowerAgility > 0.0f) {
            yaw = this.yawControl * (this.yawControl > 0.0f ? type.yawBoost * lowpowerAgility * 1.0f : type.yawBoost * lowpowerAgility * 1.0f) * (sensitivityAdjustYaw *= 0.5f);
            roll = this.rollControl * (this.rollControl > 0.0f ? type.rollBoost * lowpowerAgility * 1.0f : type.rollBoost * lowpowerAgility * 1.0f) * sensitivityAdjust;
            pitch = this.pitchControl * (this.pitchControl > 0.0f ? type.pitchBoost * lowpowerAgility * 1.0f : type.pitchBoost * lowpowerAgility * 1.0f) * sensitivityAdjust;
        } else {
            yaw = this.yawControl * (this.yawControl > 0.0f ? type.yawBoost * this.agility * 1.0f : type.yawBoost * this.agility * 1.0f) * (sensitivityAdjustYaw *= 0.5f);
            roll = this.rollControl * (this.rollControl > 0.0f ? type.rollBoost * this.agility * 1.0f : type.rollBoost * this.agility * 1.0f) * sensitivityAdjust;
            pitch = this.pitchControl * (this.pitchControl > 0.0f ? type.pitchBoost * this.agility * 1.0f : type.pitchBoost * this.agility * 1.0f) * sensitivityAdjust;
        }
        float secretJetBuff = 1.0f;
        if (type.maxSpeed > 1200.0f) {
            secretJetBuff = 0.5f;
        } else if (type.maxSpeed > 1000.0f) {
            secretJetBuff = 0.6f;
        } else if (type.maxSpeed > 800.0f) {
            secretJetBuff = 0.7f;
        } else if (type.maxSpeed > 600.0f) {
            secretJetBuff = 0.8f;
        } else if (type.maxSpeed > 400.0f) {
            secretJetBuff = 0.9f;
        }
        float flaps = 1.0f;
        flaps = plane.varFlap ? 0.75f : 1.0f;
        float turnRate = (0.35f * Math.abs(yaw) + 0.4f * Math.abs(roll) + 0.9f * Math.abs(pitch)) / 5.0f;
        this.Gfactor = flaps * secretJetBuff * this.V * 1.1f * turnRate / 18.0f + 1.0f;
        if (plane.axes.getPitch() < 0.0f && plane.field_70163_u > (double)(type.ceiling - 10.0f)) {
            plane.axes.rotateLocalPitch(-1.0f);
        }
        if (this.mode == EnumPlaneMode.PLANE) {
            if (!plane.isPartIntact(EnumDriveablePart.tail) && plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            if (!plane.isPartIntact(EnumDriveablePart.nose) && plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            if (!plane.isPartIntact(EnumDriveablePart.tail) && plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            if (!plane.isPartIntact(EnumDriveablePart.leftWing) && plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            if (!plane.isPartIntact(EnumDriveablePart.rightWing) && plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        } else if (this.mode == EnumPlaneMode.HELI && !plane.isPartIntact(EnumDriveablePart.tail)) {
            yaw = 25.0f * this.throttle;
            roll = 5.0f * this.throttle;
            plane.field_70181_x += (double)(-this.gravity * 0.25f);
            if (plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        if (!plane.mounted) {
            this.angularMomentum.x = this.moveToTarget(this.angularMomentum.x, yaw, 1.0f);
            this.angularMomentum.y = this.moveToTarget(this.angularMomentum.y, pitch, 1.0f);
            this.angularMomentum.z = this.moveToTarget(this.angularMomentum.z, roll, 1.0f);
            this.LimitAngularMomentum(this.angularMomentum, 20.0f);
            plane.axes.rotateLocalYaw(this.angularMomentum.x);
            plane.axes.rotateLocalPitch(this.angularMomentum.y);
            plane.axes.rotateLocalRoll(-this.angularMomentum.z);
            this.angularMomentum.scale(0.99f);
        } else {
            if (this.yawControl > 0.05f) {
                plane.axes.rotateLocalYaw(0.2f * this.yawControl);
            }
            if (this.yawControl < -0.05f) {
                plane.axes.rotateLocalYaw(0.2f * this.yawControl);
            }
        }
    }

    private float getPlaneControlAuthorityCap(float maximumSpeed) {
        if (maximumSpeed <= 500.0f) {
            return 0.2f;
        }
        float modernAircraftBlend = Math.min(1.0f, (maximumSpeed - 500.0f) / 700.0f);
        return 0.2f + 0.25f * modernAircraftBlend;
    }

    private void setHelicopterAxes(EntityPlane plane, PlaneType type) {
        float rotorAuthority = Math.max(0.0f, Math.min(1.0f, plane.getHelicopterRotorPower()));
        float controlScale = 0.125f * rotorAuthority;
        float yaw = this.yawControl * (this.yawControl > 0.0f ? type.turnLeftModifier : type.turnRightModifier) * type.yawBoost * controlScale;
        float pitch = this.pitchControl * (this.pitchControl > 0.0f ? type.lookUpModifier : type.lookDownModifier) * type.pitchBoost * controlScale;
        float roll = this.rollControl * (this.rollControl > 0.0f ? type.rollLeftModifier : type.rollRightModifier) * type.rollBoost * controlScale;
        if (plane.isHelicopterGroundControlLocked()) {
            roll = 0.0f;
            pitch = 0.0f;
            yaw = 0.0f;
            this.angularMomentum.scale(0.5f);
        }
        if (!plane.isPartIntact(EnumDriveablePart.tail)) {
            yaw = 25.0f * this.throttle;
            roll = 5.0f * this.throttle;
            plane.field_70181_x -= (double)(this.gravity * 0.25f);
            if (plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        if (!plane.mounted) {
            this.angularMomentum.x = this.moveToTarget(this.angularMomentum.x, yaw, 1.0f);
            this.angularMomentum.y = this.moveToTarget(this.angularMomentum.y, pitch, 1.0f);
            this.angularMomentum.z = this.moveToTarget(this.angularMomentum.z, roll, 1.0f);
            this.LimitAngularMomentum(this.angularMomentum, 20.0f);
            plane.axes.rotateLocalYaw(this.angularMomentum.x);
            plane.axes.rotateLocalPitch(this.angularMomentum.y);
            plane.axes.rotateLocalRoll(-this.angularMomentum.z);
            this.angularMomentum.scale(0.99f);
        } else if (Math.abs(this.yawControl) > 0.05f) {
            plane.axes.rotateLocalYaw(0.2f * this.yawControl);
        }
    }

    public float moveToTarget(float current, float target, float speed) {
        float delta = target - current;
        if (Math.abs(delta) <= speed) {
            return target;
        }
        return current + Math.signum(delta) * speed;
    }

    public void LimitAngularMomentum(Vector3f vec, float angle) {
        if (vec.x > angle) {
            vec.x = angle;
        }
        if (vec.x < -angle) {
            vec.x = -angle;
        }
        if (vec.y > angle) {
            vec.y = angle;
        }
        if (vec.y < -angle) {
            vec.y = -angle;
        }
        if (vec.z > angle) {
            vec.z = angle;
        }
        if (vec.z < -angle) {
            vec.z = -angle;
        }
    }

    public void PlaneModeFly(EntityPlane plane) {
        float proportionOfMotionToCorrect;
        float VhMPH;
        float DeltaVh;
        if (plane.mode == EnumPlaneMode.HELI) {
            return;
        }
        PlaneType type = plane.getPlaneType();
        DriveableData data = plane.getDriveableData();
        int numPropsWorking = 0;
        int numProps = 0;
        float flap = this.angularMomentum.length();
        float effectiveMass3 = plane.getPlaneType().mass + plane.getDriveableData().addedWeight / 2.0f + 1488.0f * plane.getDriveableData().addedWeight / plane.getPlaneType().mass * plane.getDriveableData().addedWeight / plane.getPlaneType().mass;
        this.drag -= flap / 100.0f;
        this.throttle -= -flap / 500.0f;
        for (Propeller prop : type.propellers) {
            if (!plane.isPartIntact(prop.planePart)) continue;
            ++numPropsWorking;
        }
        numProps = type.propellers.size();
        if (numProps == 0) {
            return;
        }
        Vector3f forwards = (Vector3f)plane.axes.getXAxis().normalise();
        float lastTickSpeed = (float)plane.getSpeedXYZ();
        float currentSpeedLimit = 1.0f;
        if (lastTickSpeed < 0.0f && this.V > 0.0f) {
            lastTickSpeed = 0.0f;
        }
        if (this.V * 2.23694f > 80.0f && Math.abs(forwards.y) > 0.15f) {
            float mcSpeed = (float)(1.0 * Math.exp(0.487708 * (double)(this.V * 2.23694f / 767.0f)));
            if (lastTickSpeed < mcSpeed) {
                lastTickSpeed += 0.77f * (mcSpeed - lastTickSpeed);
            } else if (lastTickSpeed > mcSpeed) {
                lastTickSpeed -= 0.77f * (lastTickSpeed - mcSpeed);
            }
        }
        if (plane.axes.getRoll() > 0.1f || !plane.getPlaneType().parasitePlane && plane.mounted) {
            plane.axes.rotateLocalRoll(-0.15f);
        }
        if (plane.axes.getRoll() < -0.1f || !plane.getPlaneType().parasitePlane && plane.mounted) {
            plane.axes.rotateLocalRoll(0.15f);
        }
        if ((double)plane.axes.getPitch() > 0.01 && (plane.axes.getPitch() < 5.0f || !plane.getPlaneType().parasitePlane && plane.mounted)) {
            plane.axes.rotateLocalPitch(0.05f);
        }
        if (plane.axes.getPitch() < 0.0f && (plane.axes.getPitch() > -5.0f || !plane.getPlaneType().parasitePlane && plane.mounted)) {
            plane.axes.rotateLocalPitch(-0.05f);
        }
        if (plane.axes.getPitch() < -1.0f && this.V * 2.23694f < type.takeoffSpeed * 1.2f) {
            plane.axes.rotateLocalPitch(-0.4f);
        }
        float newSpeed = lastTickSpeed + this.thrust * 2.0f;
        if (this.acceleration < 1.0f && this.V > -0.1f) {
            this.acceleration += plane.throttle * 74.0f / 10.0f * effectiveMass3 - this.acceleration * 74.0f / 10.0f * effectiveMass3;
        }
        if (this.V <= -0.1f && this.V > -1.01f) {
            this.acceleration = this.V / 1.01f;
        } else if (this.V <= -1.01f) {
            this.acceleration = -1.0f;
        }
        if (this.acceleration > 1.0f) {
            this.acceleration = 1.0f;
        }
        if (plane.seats[0] != null && plane.seats[0].field_70153_n == null && plane.throttle < 0.05f || plane.field_70173_aa < 140 && this.throttle < 0.05f) {
            this.acceleration = 0.0f;
            this.V = 0.0f;
            this.T = 0.0f;
        }
        if (plane.throttle < 0.05f && this.V < 0.0f) {
            this.acceleration *= 0.95f;
        }
        float maxMS = 0.44704f * type.maxSpeed;
        float trueDrag = this.V * this.V;
        float diveAngle = 0.0f;
        float trueRoll = Math.abs(plane.axes.getRoll());
        if (plane.axes.getPitch() > 0.0f) {
            if (trueRoll <= 90.0f) {
                diveAngle = plane.axes.getPitch() / 90.0f * (1.0f - trueRoll / 90.0f);
            } else if (trueRoll > 90.0f && trueRoll < 180.0f) {
                diveAngle = plane.axes.getPitch() / 90.0f * ((trueRoll - 90.0f) / 90.0f);
            }
        }
        if (plane.func_70115_ae() && plane.field_70154_o != null && plane.field_70154_o instanceof EntitySeat && ((EntitySeat)plane.field_70154_o).driveable instanceof EntityPlane) {
            EntityPlane mothership = (EntityPlane)((EntitySeat)plane.field_70154_o).driveable;
            plane.axes.setAngles(mothership.axes.getYaw(), mothership.axes.getPitch(), mothership.axes.getRoll());
        }
        if (plane.field_70173_aa == 20 && plane.varFlap) {
            boolean bl = plane.varFlap = !plane.varFlap;
        }
        if (plane.varGear && type.needsGear) {
            trueDrag = 1.8f * this.V * this.V;
        }
        if (plane.varFlap) {
            trueDrag = 3.5f * this.V * this.V;
        }
        if (plane.varFlap && plane.varGear) {
            trueDrag = 6.0f * this.V * this.V;
        }
        float maxAccel = maxMS * maxMS;
        float catapultBonus = 0.0f;
        catapultBonus = plane.driveableData.catapult > 0 ? 3.0f : 0.0f;
        if (type.hasAfterBurner && !plane.afterBurning && type.cruiseSpeed == 610.0f) {
            maxAccel = 74529.0f;
        }
        if (type.cruiseSpeed != 610.0f && !plane.afterBurning && type.hasAfterBurner) {
            maxAccel = type.cruiseSpeed * 0.44704f * (type.cruiseSpeed * 0.44704f);
        }
        this.T = this.throttle * maxAccel - trueDrag;
        if (this.V < 0.0f) {
            this.T = this.throttle * maxAccel + trueDrag;
        }
        float WeightMultiplier = effectiveMass3 / type.mass;
        float nuTakeoffSpeed = (float)Math.sqrt(WeightMultiplier * this.stallMS * this.stallMS);
        this.nuTakeoffMPH = nuTakeoffSpeed / 0.44704f;
        this.lift = ((1.0f - Math.abs(forwards.y)) * (this.V * this.V) - nuTakeoffSpeed * nuTakeoffSpeed) / (nuTakeoffSpeed * nuTakeoffSpeed);
        if (this.lift > type.climbRate) {
            this.lift = type.climbRate;
        }
        if (this.lift < 0.0f) {
            this.agility *= 0.9f;
        }
        if (this.lift < -300.0f) {
            this.lift *= 0.95f;
        }
        if ((DeltaVh = (VhMPH = this.Vh * 2.23694f) / 74.0f) > 0.9f) {
            DeltaVh = 0.9f;
        }
        float Vmph = this.V * 2.23694f;
        float bonusFactor = 0.0f;
        if (Vmph < type.maxSpeed && Vmph > 0.0f && (plane.afterBurning || !plane.getDriveableType().hasAfterBurner)) {
            bonusFactor = type.accelBonus * (1.0f - Vmph / type.maxSpeed);
        } else if (Vmph < type.cruiseSpeed && Vmph > 0.0f && !plane.afterBurning && plane.getDriveableType().hasAfterBurner) {
            bonusFactor = type.accelBonus * (1.0f - Vmph / type.cruiseSpeed);
        }
        if (plane.planeRecoil > 0.0f || plane.driveableData.catapult > 0 && plane.driveableData.catapult < 40) {
            this.V += (this.T - plane.planeRecoil) / effectiveMass3 - forwards.y * 9.8f / 20.0f + catapultBonus / 20.0f;
            plane.planeRecoil = 0.0f;
        } else {
            this.V += (1.0f + bonusFactor) * (1.0f + bonusFactor) * this.T / (effectiveMass3 * 20.0f) - type.gravityMultiplier * forwards.y * 9.8f / 20.0f;
        }
        if (!plane.field_70170_p.func_147437_c((int)plane.field_70165_t, (int)(plane.field_70163_u - 2.0), (int)plane.field_70161_v) && (double)this.throttle <= 0.2 && plane.driveableData.landBrake > 5 && this.V < 1.75f * type.takeoffSpeed) {
            this.V *= 0.965f;
            if (this.V > -5.0f && this.V < 5.0f) {
                this.acceleration = 0.0f;
                this.V *= 0.3f;
            } else {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("cloud", plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
            }
        }
        if (!plane.field_70170_p.func_147437_c((int)plane.field_70165_t, (int)(plane.field_70163_u + 1.0), (int)plane.field_70161_v) && plane.field_70170_p.func_72953_d(plane.field_70121_D)) {
            this.V *= 0.96f;
            if (this.V > -5.0f && this.V < 5.0f) {
                this.acceleration = 0.0f;
                this.V *= 0.3f;
            }
        }
        if (!plane.field_70170_p.func_147437_c((int)plane.field_70165_t, (int)(plane.field_70163_u - 2.0), (int)plane.field_70161_v) && !plane.field_70170_p.func_147437_c((int)plane.field_70165_t, (int)(plane.field_70163_u - 2.0), (int)plane.field_70161_v) && (double)this.throttle <= 0.2 && !plane.varGear && type.needsGear && !plane.field_70170_p.func_72953_d(plane.field_70121_D)) {
            this.V *= 0.975f;
            if (this.V > -5.0f && this.V < 5.0f) {
                this.acceleration = 0.0f;
                this.V *= 0.3f;
            } else {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("cloud", plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largeexplode", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
            }
            if (this.V > 3.0f && plane.isPartIntact(EnumDriveablePart.airframe) && !plane.mounted) {
                float hullDamage = 1.0f + 2.5E-4f * (float)plane.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).maxHealth;
                plane.attackPart(EnumDriveablePart.airframe, DamageSource.field_76367_g, hullDamage);
            }
        }
        if (Vmph > type.maxSpeed) {
            plane.axes.rotateLocalPitch((Vmph - type.maxSpeed) / (type.maxSpeed / 20.0f) * ((float)Math.random() - 0.5f) / 4.0f);
            plane.axes.rotateLocalYaw((Vmph - type.maxSpeed) / (type.maxSpeed / 20.0f) * ((float)Math.random() - 0.5f) / 4.0f);
            plane.axes.rotateLocalRoll((Vmph - type.maxSpeed) / (type.maxSpeed / 20.0f) * ((float)Math.random() - 0.5f) / 4.0f);
        }
        this.dragerino = Vmph <= 76.0f && Vmph >= 0.0f ? (float)((double)5.255f - 0.088 * (double)Vmph + 5.0E-4 * (double)(Vmph * Vmph)) : (Vmph > 76.0f ? 1.508f * (float)Math.exp(-5.5E-4f * Math.abs(Vmph)) : 5.0f);
        this.drag = 1.0f - 0.05f * this.dragerino;
        if (this.mode == EnumPlaneMode.HELI) {
            this.drag = 1.0f - 0.05f * type.drag;
        }
        if ((proportionOfMotionToCorrect = 2.0f * this.acceleration) < -1.0f) {
            proportionOfMotionToCorrect = -1.0f;
        }
        if (proportionOfMotionToCorrect > 1.5f) {
            proportionOfMotionToCorrect = 1.5f;
        }
        int numWingsIntact = 0;
        if (plane.isPartIntact(EnumDriveablePart.airframe)) {
            ++numWingsIntact;
        }
        if (!plane.mounted) {
            plane.field_70159_w *= (double)(1.0f - Math.abs(proportionOfMotionToCorrect));
            plane.field_70181_x *= (double)(1.0f - Math.abs(proportionOfMotionToCorrect));
            plane.field_70179_y *= (double)(1.0f - Math.abs(proportionOfMotionToCorrect));
            if (this.V > 0.0f) {
                plane.field_70159_w += (double)(proportionOfMotionToCorrect * newSpeed * forwards.x);
                plane.field_70181_x += (double)(proportionOfMotionToCorrect * newSpeed * forwards.y);
                plane.field_70179_y += (double)(proportionOfMotionToCorrect * newSpeed * forwards.z);
            }
        }
        if (this.lift >= 0.0f && this.doomsday < 1.0f) {
            plane.field_70181_x += (double)(this.lift / 1480.0f);
        } else if (plane.field_70170_p.func_147437_c((int)plane.field_70165_t, (int)(plane.field_70163_u - 2.0), (int)plane.field_70161_v)) {
            plane.field_70181_x += (double)(this.lift / 1480.0f) + 0.13243243243243244 * (double)this.lift - (double)(this.doomsday / 300.0f);
        }
        if (plane.driveableData.catapult > 0 && plane.field_70181_x < 0.0) {
            plane.field_70181_x = 0.01f;
        }
        if (plane.field_70163_u > (double)type.ceiling) {
            plane.field_70181_x = -0.1;
        }
        if (this.V > 0.0f && plane.mounted) {
            this.V *= 0.9f;
        }
        if (!plane.isPartIntact(EnumDriveablePart.airframe)) {
            plane.field_70181_x += (double)(-this.gravity);
            this.lift = -9.8f;
            plane.throttle = 0.0f;
            if (plane.axes.getRoll() > 0.1f) {
                plane.axes.rotateLocalRoll(-5.0f);
            }
            if (plane.axes.getRoll() < -0.1f) {
                plane.axes.rotateLocalRoll(5.0f);
            }
            this.doomsday += 1.0f;
            if (plane.axes.getPitch() < 35.0f) {
                plane.axes.rotateLocalPitch(-0.05f * this.doomsday);
            }
            if (plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        plane.field_70159_w *= (double)this.drag;
        plane.field_70179_y *= (double)this.drag;
        plane.lastPos = new Vector3f(plane.field_70159_w, plane.field_70181_x, plane.field_70179_y);
        if (!plane.isPartIntact(EnumDriveablePart.tail)) {
            plane.field_70181_x += (double)(-this.gravity);
            this.lift *= 0.8f;
            this.lift = (float)((double)this.lift - 1.960000029206276);
            this.tail = false;
            if (this.doomsday < 750.0f) {
                this.doomsday += 1.0f;
            }
            if (this.doomsday >= 750.0f) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            plane.axes.rotateLocalPitch(type.lookUpModifier * this.doomsday / (this.doomsday / 2.0f));
            if (plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        if (!plane.isPartIntact(EnumDriveablePart.leftWing)) {
            plane.field_70181_x += (double)(-this.gravity);
            this.leftWing = false;
            if (this.doomsday < 750.0f) {
                this.doomsday += 1.0f;
            }
            if (this.doomsday >= 750.0f) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            plane.axes.rotateLocalRoll(type.rollRightModifier * this.doomsday / (this.doomsday / 10.0f));
            if (plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        if (!plane.isPartIntact(EnumDriveablePart.rightWing)) {
            plane.field_70181_x += (double)(-this.gravity);
            this.rightWing = false;
            if (this.doomsday < 750.0f) {
                this.doomsday += 1.0f;
            }
            if (this.doomsday >= 750.0f) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
            plane.axes.rotateLocalRoll(-type.rollLeftModifier * this.doomsday / (this.doomsday / 15.0f));
            if (plane.func_70090_H()) {
                plane.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largeexplode", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largesmoke", plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 20.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u, plane.field_70161_v + 1.0, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 20.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u + 3.0, plane.field_70161_v - 0.7, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 20.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v + 1.3, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largesmoke", plane.field_70165_t, plane.field_70163_u + 1.5, plane.field_70161_v + 0.5, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v - 0.5, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u, plane.field_70161_v + 0.5, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u - 0.5, plane.field_70161_v - 2.0, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday >= 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.fmflame", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday == 5.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("hugeexplosion", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday == 18.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largeexplode", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday == 30.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largeexplode", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (this.doomsday == 100.0f) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("hugeexplosion", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (!(this.doomsday != 700.0f || this.leftWing && this.tail && this.rightWing)) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("hugeexplosion", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (!(this.doomsday != 720.0f || this.leftWing && this.tail && this.rightWing)) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("hugeexplosion", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (!(this.doomsday != 725.0f || this.leftWing && this.tail && this.rightWing)) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("hugeexplosion", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (!(this.doomsday != 740.0f || this.leftWing && this.tail && this.rightWing)) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("hugeexplosion", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (!(this.doomsday != 748.0f || this.leftWing && this.tail && this.rightWing)) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.tankDeath", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
    }

    private boolean isHeliEngineDestroyed(EntityPlane plane, EnumDriveablePart partType) {
        if (plane.getDriveableData() == null || plane.getDriveableData().parts == null) {
            return false;
        }
        DriveablePart part = plane.getDriveableData().parts.get((Object)partType);
        return part != null && part.maxHealth > 0 && part.health <= 0;
    }

    private boolean isHeliDoomed(EntityPlane plane) {
        return !plane.isPartIntact(EnumDriveablePart.airframe) || !plane.isPartIntact(EnumDriveablePart.core) || !plane.isPartIntact(EnumDriveablePart.tail) || !plane.isPartIntact(EnumDriveablePart.blades) || this.isHeliEngineDestroyed(plane, EnumDriveablePart.engine) || this.isHeliEngineDestroyed(plane, EnumDriveablePart.engine2) || this.isHeliEngineDestroyed(plane, EnumDriveablePart.engine3) || this.isHeliEngineDestroyed(plane, EnumDriveablePart.engine4) || this.isHeliEngineDestroyed(plane, EnumDriveablePart.engine5) || this.isHeliEngineDestroyed(plane, EnumDriveablePart.engine6);
    }

    private void updateHeliDoomsday(EntityPlane plane, PlaneType type) {
        if (!type.heliCrashEffects || !this.isHeliDoomed(plane)) {
            return;
        }
        if (this.doomsday < 750.0f) {
            this.doomsday += 1.0f;
        }
        plane.throttle *= 0.97f;
        plane.field_70181_x -= (double)(this.gravity + this.doomsday / 9000.0f);
        plane.axes.rotateLocalPitch((plane.isPartIntact(EnumDriveablePart.tail) ? 0.08f : 0.18f) * Math.min(this.doomsday, 120.0f) / 30.0f);
        plane.axes.rotateLocalRoll((plane.isPartIntact(EnumDriveablePart.blades) ? 0.08f : 0.2f) * Math.min(this.doomsday, 120.0f) / 30.0f);
        int crashTick = (int)this.doomsday;
        if (crashTick >= 10 && crashTick % 2 == 0) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u + 1.0, plane.field_70161_v + 1.3, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flame", plane.field_70165_t, plane.field_70163_u + 3.0, plane.field_70161_v - 0.7, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
        if (crashTick >= 40 && crashTick % 6 == 0) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("largesmoke", plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 0.0, 0.0, 0.0), plane.field_70165_t, plane.field_70163_u, plane.field_70161_v, 150.0f, plane.field_71093_bK);
        }
    }

    public void HeliModeFly(EntityPlane plane) {
        PlaneType type = plane.getPlaneType();
        this.drag = 1.0f - 0.05f * type.drag;
        DriveableData data = plane.getDriveableData();
        int numPropsWorking = 0;
        int numProps = 0;
        for (Propeller prop : type.heliPropellers) {
            if (!plane.isPartIntact(prop.planePart)) continue;
            ++numPropsWorking;
        }
        numProps = type.heliPropellers.size();
        this.gravity = 0.05f;
        if (numProps == 0) {
            return;
        }
        Vector3f up = (Vector3f)plane.axes.getYAxis().normalise();
        this.thrust *= (float)numPropsWorking / (float)numProps * 2.0f;
        float upwardsForce = this.throttle * this.thrust + (this.gravity - this.thrust / 2.0f);
        if (this.throttle < 0.5f) {
            upwardsForce = this.gravity * this.throttle * 2.0f;
        }
        if (!plane.isPartIntact(EnumDriveablePart.blades)) {
            upwardsForce = 0.0f;
        }
        if (this.throttle < 0.52f && this.throttle > 0.48f && up.y >= 0.7f) {
            upwardsForce = this.gravity / up.y;
        }
        float rotorPower = Math.max(0.0f, Math.min(1.0f, plane.getHelicopterRotorPower()));
        upwardsForce *= rotorPower;
        if (plane.field_70159_w < 1.0) {
            plane.field_70159_w += (double)(upwardsForce * up.x * 0.5f);
        }
        if (plane.field_70181_x < 1.0) {
            plane.field_70181_x += (double)(upwardsForce * up.y - this.gravity);
        }
        if (plane.field_70179_y < 1.0) {
            plane.field_70179_y += (double)(upwardsForce * up.z * 0.5f);
        }
        if (plane.heliHoverMode && plane.isPartIntact(EnumDriveablePart.blades) && plane.seats[0] != null && plane.seats[0].field_70153_n != null && !this.isHeliCrashing(plane, type) && !plane.isHelicopterTakeoffLocked()) {
            double altitudeError = (double)plane.heliHoverTargetY - plane.field_70163_u;
            double targetVerticalSpeed = Math.max(-0.22, Math.min(0.22, altitudeError * 0.08));
            plane.field_70181_x += (targetVerticalSpeed - plane.field_70181_x) * 0.18;
            plane.field_70159_w *= 0.985;
            plane.field_70179_y *= 0.985;
        }
        if (this.isHeliCrashing(plane, type) && plane.field_70181_x < -0.16) {
            plane.field_70181_x = -0.16;
        }
        if (plane.field_70181_x >= 1.0) {
            upwardsForce = 0.04f;
        }
        if (plane.field_70159_w >= 1.0) {
            upwardsForce = 0.04f;
        }
        if (plane.field_70179_y >= 1.0) {
            upwardsForce = 0.04f;
        }
        if (plane.field_70163_u > (double)type.ceiling) {
            plane.field_70181_x = -0.1;
        }
        plane.field_70159_w *= (double)(1.0f - (1.0f - this.drag) / 5.0f);
        plane.field_70181_x *= (double)this.drag;
        plane.field_70179_y *= (double)(1.0f - (1.0f - this.drag) / 5.0f);
        if (plane.isHelicopterTakeoffLocked()) {
            plane.field_70159_w = 0.0;
            plane.field_70179_y = 0.0;
            if (plane.field_70181_x > 0.0) {
                plane.field_70181_x = 0.0;
            }
        }
        plane.lastPos = new Vector3f(plane.field_70159_w, plane.field_70181_x, plane.field_70179_y);
        this.updateHeliDoomsday(plane, type);
    }
}

