/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bariss26.remastered.alet.BarisTechTreeHandler
 *  bariss26.remastered.alet.BarisTechTreeHandler$BarisPacket
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.driveables;

import bariss26.remastered.alet.BarisTechTreeHandler;
import com.flansmod.common.FlansMod;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.CollisionBox;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.collisions.CollisionTest;
import com.flansmod.common.driveables.collisions.RidingEntityPosition;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.raytracing.DriveableHit;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class DriveablePart {
    public EnumDriveablePart type;
    public CollisionBox box;
    public int maxHealth = 1;
    public int health = 1;
    public int fireTime;
    public boolean onFire;
    public int maxCrew = 1;
    public int crew = 1;
    public int armor;
    public int compArmor;
    public int animal;
    public int crewRegenTimer;
    public int autoRepairTimer;
    public int autoRepairLimit = 20;
    public int totalCrewFactor = 20;
    public boolean dead;
    public EntityDriveable owner;

    public DriveablePart(EnumDriveablePart e, CollisionBox b) {
        this.type = e;
        this.box = b;
        this.maxHealth = b == null ? 0 : b.health;
        this.health = this.maxHealth;
        this.maxCrew = b == null ? 0 : b.crew;
        this.crew = this.maxCrew;
        this.armor = b == null ? 0 : b.armor;
        this.compArmor = b == null ? 0 : b.compArmor;
        this.animal = b == null ? 0 : b.animal;
    }

    public void update(EntityDriveable driveable) {
        if (this.crew < 0) {
            this.crew = 0;
        }
        if (this.fireTime > 0) {
            --this.fireTime;
        }
        if (this.fireTime == 0) {
            this.onFire = false;
        }
        if (this.onFire) {
            --this.health;
        }
        if (this.health <= 0 && this.maxHealth > 0) {
            this.dead = true;
            if (this.type != EnumDriveablePart.core) {
                this.crew = 0;
            }
        }
        this.owner = driveable;
        if (this.maxCrew > 1000 && (double)this.owner.throttle > -0.1 && (double)this.owner.throttle < 0.1 && !this.dead && this.crew < this.maxCrew && this.owner.shootDelaySecondary <= 0.0f && this.owner.shootDelayPrimary <= 0.0f) {
            this.totalCrewFactor = 3;
        }
        if (this.maxCrew < 1000 && this.maxCrew > 900) {
            this.totalCrewFactor = 6;
        }
        if (this.maxCrew < 900 && this.maxCrew > 800) {
            this.totalCrewFactor = 8;
        }
        if (this.maxCrew < 800 && this.maxCrew > 700) {
            this.totalCrewFactor = 12;
        }
        if (this.maxCrew < 700 && this.maxCrew > 600) {
            this.totalCrewFactor = 20;
        }
        if (this.maxCrew < 600 && this.maxCrew > 500) {
            this.totalCrewFactor = 30;
        }
        if (this.maxCrew < 500 && this.maxCrew > 400) {
            this.totalCrewFactor = 46;
        }
        if (this.maxCrew < 400 && this.maxCrew > 300) {
            this.totalCrewFactor = 56;
        }
        if (this.maxCrew < 300 && this.maxCrew > 200) {
            this.totalCrewFactor = 72;
        }
        if (this.maxCrew < 200 && this.maxCrew > 100) {
            this.totalCrewFactor = 90;
        }
        if (this.maxCrew < 100 && this.maxCrew > 0) {
            this.totalCrewFactor = 110;
        }
        if (this.crewRegenTimer >= this.totalCrewFactor) {
            this.crewRegenTimer = 0;
        }
        if (this.crewRegenTimer < this.totalCrewFactor) {
            ++this.crewRegenTimer;
        }
        if (this.crewRegenTimer == this.totalCrewFactor - 1 && (double)this.owner.throttle > -0.1 && (double)this.owner.throttle < 0.1 && !this.dead && this.crew < this.maxCrew && this.owner.shootDelaySecondary <= 0.0f && this.owner.shootDelayPrimary <= 0.0f && this.type != EnumDriveablePart.core) {
            ++this.crew;
        }
        if (this.type != EnumDriveablePart.buoyancy && driveable.ticksFlareUsing > 0 && (double)driveable.throttle > -0.1 && (double)driveable.throttle < 0.1 && this.health < this.maxHealth) {
            ++this.autoRepairTimer;
            int globalMaximum = driveable.getDriveableData().maximumCrew;
            int globalCrew = driveable.getDriveableData().totalCrew;
            this.autoRepairLimit = (int)(566.0f - (137.0f * (float)this.crew / (float)this.maxCrew + 409.0f * (float)globalCrew / (float)globalMaximum));
            if (this.autoRepairTimer > this.autoRepairLimit) {
                this.autoRepairTimer = 0;
            }
            if (this.autoRepairTimer == 15 && !this.dead) {
                this.health = this.health + 1 + (int)((double)this.maxHealth * 0.025);
            }
        }
        if ((driveable.ticksRepairing > 0 || driveable.mounted) && (double)driveable.throttle > -0.1 && (double)driveable.throttle < 0.1 && this.health < this.maxHealth) {
            ++this.autoRepairTimer;
            if (this.autoRepairTimer > 20) {
                this.autoRepairTimer = 0;
            }
            if (this.autoRepairTimer == 15 && !this.dead && this.type != EnumDriveablePart.leftTrack && this.type != EnumDriveablePart.rightTrack && this.type != EnumDriveablePart.frontLeftWheel && this.type != EnumDriveablePart.frontRightWheel && this.type != EnumDriveablePart.backLeftWheel && this.type != EnumDriveablePart.backRightWheel && this.type != EnumDriveablePart.engine && this.type != EnumDriveablePart.engine2 && this.type != EnumDriveablePart.engine3 && this.type != EnumDriveablePart.engine4 && this.type != EnumDriveablePart.engine5 && this.type != EnumDriveablePart.engine6) {
                this.health = this.health + 1 + (int)((double)this.maxHealth * 0.005);
            }
            if (!(this.autoRepairTimer != 15 || this.dead || this.type != EnumDriveablePart.leftTrack && this.type != EnumDriveablePart.rightTrack && this.type != EnumDriveablePart.frontLeftWheel && this.type != EnumDriveablePart.frontRightWheel && this.type != EnumDriveablePart.backLeftWheel && this.type != EnumDriveablePart.backRightWheel && this.type != EnumDriveablePart.engine && this.type != EnumDriveablePart.engine5 && this.type != EnumDriveablePart.engine2 && this.type != EnumDriveablePart.engine3 && this.type != EnumDriveablePart.engine4 && this.type != EnumDriveablePart.engine6)) {
                this.health = this.health + 1 + (int)((double)this.maxHealth * 0.025);
            }
        }
        if (driveable.mounted && this.health < this.maxHealth) {
            ++this.health;
        }
        if (this.health > this.maxHealth) {
            this.health = this.maxHealth;
        }
        if (this.crew > this.maxCrew) {
            this.crew = this.maxCrew;
        }
    }

    public void applyDamage(float damage) {
    }

    public void writeToNBT(NBTTagCompound tags) {
        tags.func_74768_a(this.type.getShortName() + "_Health", this.health);
        tags.func_74768_a(this.type.getShortName() + "_Crew", this.crew);
        tags.func_74757_a(this.type.getShortName() + "_Fire", this.onFire);
    }

    public void readFromNBT(NBTTagCompound tags) {
        if (!tags.func_74764_b(this.type.getShortName() + "_Health")) {
            this.health = this.maxHealth;
            this.onFire = false;
            return;
        }
        if (!tags.func_74764_b(this.type.getShortName() + "_Crew")) {
            this.crew = this.maxCrew;
            this.onFire = false;
            return;
        }
        this.health = tags.func_74762_e(this.type.getShortName() + "_Health");
        this.crew = tags.func_74762_e(this.type.getShortName() + "_Crew");
        this.onFire = tags.func_74767_n(this.type.getShortName() + "_Fire");
    }

    public float smashIntoGround(EntityDriveable driveable, float damage) {
        if (this.box == null || this.dead) {
            return 0.0f;
        }
        if (!driveable.canHitPart(this.type)) {
            return 0.0f;
        }
        if (this.maxHealth == 0) {
            return damage;
        }
        this.health -= (int)(damage / 2.0f);
        return damage / 2.0f;
    }

    public DriveableHit rayTrace(EntityDriveable driveable, Vector3f origin, Vector3f motion, boolean evilBullet) {
        float intersectX;
        float intersectZ;
        float intersectTime;
        if (this.box == null || this.health <= 0 || this.dead) {
            return null;
        }
        if (!driveable.canHitPart(this.type)) {
            return null;
        }
        if (driveable.type != null && driveable.type.evilGolem && evilBullet) {
            return null;
        }
        if (motion.x != 0.0f) {
            float intersectY;
            if (origin.x < this.box.x) {
                intersectTime = (this.box.x - origin.x) / motion.x;
                intersectY = origin.y + motion.y * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectY >= this.box.y && intersectY <= this.box.y + this.box.h && intersectZ >= this.box.z && intersectZ <= this.box.z + this.box.d && intersectTime >= 0.0f) {
                    return new DriveableHit(driveable, this.type, intersectTime);
                }
            } else if (origin.x > this.box.x + this.box.w) {
                intersectTime = (this.box.x + this.box.w - origin.x) / motion.x;
                intersectY = origin.y + motion.y * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectY >= this.box.y && intersectY <= this.box.y + this.box.h && intersectZ >= this.box.z && intersectZ <= this.box.z + this.box.d && intersectTime >= 0.0f) {
                    return new DriveableHit(driveable, this.type, intersectTime);
                }
            }
        }
        if (motion.z != 0.0f) {
            float intersectY;
            if (origin.z < this.box.z) {
                intersectTime = (this.box.z - origin.z) / motion.z;
                intersectX = origin.x + motion.x * intersectTime;
                intersectY = origin.y + motion.y * intersectTime;
                if (intersectX >= this.box.x && intersectX <= this.box.x + this.box.w && intersectY >= this.box.y && intersectY <= this.box.y + this.box.h && intersectTime >= 0.0f) {
                    return new DriveableHit(driveable, this.type, intersectTime);
                }
            } else if (origin.z > this.box.z + this.box.d) {
                intersectTime = (this.box.z + this.box.d - origin.z) / motion.z;
                intersectX = origin.x + motion.x * intersectTime;
                intersectY = origin.y + motion.y * intersectTime;
                if (intersectX >= this.box.x && intersectX <= this.box.x + this.box.w && intersectY >= this.box.y && intersectY <= this.box.y + this.box.h && intersectTime >= 0.0f) {
                    return new DriveableHit(driveable, this.type, intersectTime);
                }
            }
        }
        if (motion.y != 0.0f) {
            if (origin.y < this.box.y) {
                intersectTime = (this.box.y - origin.y) / motion.y;
                intersectX = origin.x + motion.x * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectX >= this.box.x && intersectX <= this.box.x + this.box.w && intersectZ >= this.box.z && intersectZ <= this.box.z + this.box.d && intersectTime >= 0.0f) {
                    return new DriveableHit(driveable, this.type, intersectTime);
                }
            } else if (origin.y > this.box.y + this.box.h) {
                intersectTime = (this.box.y + this.box.h - origin.y) / motion.y;
                intersectX = origin.x + motion.x * intersectTime;
                intersectZ = origin.z + motion.z * intersectTime;
                if (intersectX >= this.box.x && intersectX <= this.box.x + this.box.w && intersectZ >= this.box.z && intersectZ <= this.box.z + this.box.d && intersectTime >= 0.0f) {
                    return new DriveableHit(driveable, this.type, intersectTime);
                }
            }
        }
        return null;
    }

    public RidingEntityPosition rayTraceRider(EntityDriveable driveable, CollisionTest tester, boolean evil) {
        if (this.box == null || this.health <= 0 || this.dead) {
            return null;
        }
        if (!driveable.canHitPart(this.type)) {
            return null;
        }
        double distance = 10.0;
        Vector3f collisionPoint = new Vector3f(40.0f, 0.0f, 0.0f);
        int surface = 0;
        if (tester.didCollide) {
            return new RidingEntityPosition(collisionPoint.x, collisionPoint.y, collisionPoint.z, 1, distance, this.type);
        }
        Vector3f pos = new Vector3f(driveable.field_70165_t, driveable.field_70163_u, driveable.field_70161_v);
        RotatedAxes shift = driveable.axes;
        Vector3f p1 = shift.findLocalVectorGlobally(new Vector3f(this.box.x + this.box.w, this.box.y + this.box.h, this.box.z));
        Vector3f p2 = shift.findLocalVectorGlobally(new Vector3f(this.box.x + this.box.w, this.box.y + this.box.h, this.box.z + this.box.d));
        Vector3f p3 = shift.findLocalVectorGlobally(new Vector3f(this.box.x, this.box.y + this.box.h, this.box.z + this.box.d));
        Vector3f p4 = shift.findLocalVectorGlobally(new Vector3f(this.box.x, this.box.y + this.box.h, this.box.z));
        Vector3f p5 = shift.findLocalVectorGlobally(new Vector3f(this.box.x + this.box.w, this.box.y, this.box.z));
        Vector3f p6 = shift.findLocalVectorGlobally(new Vector3f(this.box.x + this.box.w, this.box.y, this.box.z + this.box.d));
        Vector3f p7 = shift.findLocalVectorGlobally(new Vector3f(this.box.x, this.box.y, this.box.z + this.box.d));
        Vector3f p8 = shift.findLocalVectorGlobally(new Vector3f(this.box.x, this.box.y, this.box.z));
        if (driveable.type != null && driveable.type.evilGolem && evil) {
            p1 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p2 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p3 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p4 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p5 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p6 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p7 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
            p8 = shift.findLocalVectorGlobally(new Vector3f(0.0f, 0.0f, 0.0f));
        }
        if (this.type == EnumDriveablePart.turret && driveable.seats[0] != null) {
            p1 = driveable.getPositionOnTurret(new Vector3f(this.box.x + this.box.w, this.box.y + this.box.h, this.box.z), false);
            p2 = driveable.getPositionOnTurret(new Vector3f(this.box.x + this.box.w, this.box.y + this.box.h, this.box.z + this.box.d), false);
            p3 = driveable.getPositionOnTurret(new Vector3f(this.box.x, this.box.y + this.box.h, this.box.z + this.box.d), false);
            p4 = driveable.getPositionOnTurret(new Vector3f(this.box.x, this.box.y + this.box.h, this.box.z), false);
            p5 = driveable.getPositionOnTurret(new Vector3f(this.box.x + this.box.w, this.box.y, this.box.z), false);
            p6 = driveable.getPositionOnTurret(new Vector3f(this.box.x + this.box.w, this.box.y, this.box.z + this.box.d), false);
            p7 = driveable.getPositionOnTurret(new Vector3f(this.box.x, this.box.y, this.box.z + this.box.d), false);
            p8 = driveable.getPositionOnTurret(new Vector3f(this.box.x, this.box.y, this.box.z), false);
        }
        double topFaceDist = 100.0;
        tester.checkTriangle(tester, p3, p2, p1);
        if (tester.didCollide && tester.nearestDistance < distance) {
            collisionPoint = tester.intersectionPoint;
            surface = 1;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p4, p3, p1);
        if (tester.didCollide && tester.nearestDistance < distance) {
            collisionPoint = tester.intersectionPoint;
            surface = 1;
            tester.part = this.type;
        }
        if (tester.didCollide) {
            tester.isOnTop = true;
            topFaceDist = tester.nearestDistance;
        }
        tester.checkTriangle(tester, p1, p2, p6);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 2;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p1, p6, p5);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 2;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p3, p4, p8);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 3;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p4, p8, p7);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 3;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p4, p1, p5);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 4;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p1, p5, p8);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 4;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p2, p3, p7);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 5;
            tester.part = this.type;
        }
        tester.checkTriangle(tester, p3, p7, p6);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 5;
            tester.part = this.type;
        }
        if (tester.nearestDistance < topFaceDist) {
            tester.isOnTop = false;
        }
        if (surface == 1) {
            tester.isOnTop = true;
        }
        if (tester.part == this.type) {
            return null;
        }
        return null;
    }

    public void hitByBullet(EntityBullet bullet, DriveableHit hit) {
        if (this.type == EnumDriveablePart.shield) {
            hit.driveable.shieldHitTimer = 20;
        }
        float armorMultiplier = 1.0f;
        float penalty = 1.0f;
        float typeMultiplier = 1.0f;
        float damage = 0.0f;
        int effectiveArmor = 1;
        typeMultiplier = hit.driveable instanceof EntityPlane ? bullet.type.damageVsPlanes : (this.animal == 2 ? bullet.type.damageVsLiving : bullet.type.damageVsVehicles);
        effectiveArmor = bullet.isHEAT ? this.compArmor : this.armor;
        if (bullet.truePen > (float)(effectiveArmor * 3)) {
            bullet.lastHitPenAmount = 2;
            armorMultiplier = bullet.type.overPenPenalty;
            PacketPlaySound.sendSoundPacket(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 50.0, 0, bullet.type.overPenSound, true);
        } else if (bullet.truePen > (float)effectiveArmor) {
            bullet.lastHitPenAmount = 1;
            PacketPlaySound.sendSoundPacket(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 50.0, 0, bullet.type.penetrateSound, true);
        } else if (bullet.truePen > 0.9f * (float)effectiveArmor) {
            bullet.lastHitPenAmount = 0;
            armorMultiplier = bullet.type.barelypenPenalty;
            PacketPlaySound.sendSoundPacket(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 35.0, 0, bullet.type.minorPenSound, true);
        } else {
            bullet.lastHitPenAmount = 3;
            PacketPlaySound.sendSoundPacket(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, bullet.type.bounceSoundRange, 0, bullet.type.ricochetSound, true);
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 1, "crit"), bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 200.0f, 0);
            armorMultiplier = 0.0f;
            if (bullet.type.distantRicochetSound != null) {
                FlansMod.packetHandler.sendToDonut(new PacketPlaySound(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, bullet.type.distantRicochetSound, 250.0f), bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, bullet.type.bounceSoundRange, 450.0f, bullet.field_71093_bK);
            }
        }
        if (hit.driveable.APSdelay <= 0 && bullet.truePen > 30.0f && hit.driveable.APSchecker < 3) {
            hit.driveable.APSdelay = hit.driveable.APSmax;
            PacketPlaySound.sendSoundPacket(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 25.0, 0, bullet.type.APSsound, true);
        }
        EntitySeat parkingSeat = null;
        EntitySeat shooterSeat = null;
        if (bullet != null) {
            if (hit.driveable != null && hit.driveable.func_70115_ae() && hit.driveable.field_70154_o != null && hit.driveable.field_70154_o instanceof EntitySeat) {
                parkingSeat = (EntitySeat)hit.driveable.field_70154_o;
                if (bullet.owner != null && bullet.owner.func_70115_ae() && bullet.owner.field_70154_o != null && bullet.owner.field_70154_o instanceof EntitySeat) {
                    shooterSeat = (EntitySeat)bullet.owner.field_70154_o;
                }
            }
            if (shooterSeat != null && parkingSeat != null && shooterSeat.driveable != null && parkingSeat.driveable != null && (shooterSeat.driveable == parkingSeat.driveable || shooterSeat.driveable == this.owner)) {
                penalty = 0.0f;
            } else if (hit.driveable != null && hit.driveable.type != null && hit.driveable.type.evilGolem && bullet != null && bullet.evilBullet) {
                penalty = 0.0f;
            }
        }
        if ((damage = penalty * bullet.damage * armorMultiplier * typeMultiplier * bullet.type.overPenPenalty) > (float)(2 * this.maxHealth) && hit.driveable.epicShip && this.maxHealth > 1 && hit.driveable.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).maxHealth > 1 && hit.driveable.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).maxHealth > 1 && hit.driveable.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).maxHealth > 1 && hit.driveable.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).maxHealth > 1) {
            hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.bow))).health = (int)((double)hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.bow))).health - 0.4 * (double)damage);
            hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.left))).health = (int)((double)hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.left))).health - 0.4 * (double)damage);
            hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.right))).health = (int)((double)hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.right))).health - 0.4 * (double)damage);
            hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.stern))).health = (int)((double)hit.driveable.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.stern))).health - 0.4 * (double)damage);
            if (bullet != null) {
                FlansMod.proxy.spawnParticle("flansmod.tankDeath", bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 0.0, 0.0, 0.0);
                PacketPlaySound.sendSoundPacket(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, 250.0, bullet.field_71093_bK, "explcls6", false);
            }
        }
        if (damage > (float)this.health && this.maxHealth > 0 && (this.type == EnumDriveablePart.core || this.type == EnumDriveablePart.turret || this.type == EnumDriveablePart.airframe || this.type == EnumDriveablePart.left || this.type == EnumDriveablePart.right || this.type == EnumDriveablePart.bow || this.type == EnumDriveablePart.stern || this.type == EnumDriveablePart.turretWeak || this.type == EnumDriveablePart.turretWeak2 || this.type == EnumDriveablePart.weakSpot || this.type == EnumDriveablePart.weakSpot2 || this.type == EnumDriveablePart.weakSpot3)) {
            float bonus = 1.0f;
            DriveableType victimType = hit.driveable.getDriveableType();
            EntityPlayer winner = bullet.owner instanceof EntityPlayer ? (EntityPlayer)bullet.owner : null;
            String type = "Infantry";
            if (winner != null && !TeamsManager.enabled) {
                float tierGap = 0.0f;
                EntityDriveable Steed = null;
                if (winner.func_70115_ae() && winner.field_70154_o instanceof EntitySeat) {
                    Steed = ((EntitySeat)winner.field_70154_o).driveable;
                    type = Steed instanceof EntityPlane ? "air" : (Steed instanceof EntityVehicle && Steed.getDriveableType().Artillery ? "infantry" : (Steed instanceof EntityVehicle && ((EntityVehicle)Steed).getVehicleType().airship ? "air" : "vehicle"));
                    tierGap = hit.driveable.getDriveableType().tier - Steed.getDriveableType().tier;
                } else {
                    tierGap = hit.driveable.getDriveableType().tier - bullet.type.tier;
                }
                bonus = tierGap < 4.0f && tierGap >= 0.0f ? 1.0f + tierGap : (tierGap >= 4.0f ? 5.0f : (tierGap > -4.0f && tierGap < 0.0f ? 1.0f / (1.0f - 1.0f * tierGap) : 0.0f));
                if (bonus > 1.0f) {
                    winner.func_145747_a((IChatComponent)new ChatComponentText("You used an outdated weapon to kill a higher tier vehicle! \u00a7eX" + String.format("\u00a7e%.2f", Float.valueOf(bonus)) + " bonus exp!"));
                }
                if (bonus < 1.0f) {
                    winner.func_145747_a((IChatComponent)new ChatComponentText("You used a futuristic weapon to kill a lower tier vehicle! \u00a7cX" + String.format("\u00a7c%.2f", Float.valueOf(bonus)) + " reduced exp!"));
                }
                BarisTechTreeHandler.BarisPacket packet = new BarisTechTreeHandler.BarisPacket();
                packet.add("method", (Object)"addXP");
                packet.add("type", (Object)"vehicle");
                packet.add("amount", (Object)Float.valueOf(victimType.expValue * bonus));
                packet.add("player", (Object)bullet.owner.func_70005_c_());
                BarisTechTreeHandler.sendMessage((BarisTechTreeHandler.BarisPacket)packet);
                PacketPlaySound.sendSoundPacket(winner.field_70165_t, winner.field_70163_u, winner.field_70161_v, 3.0, winner.field_71093_bK, "killSound", false);
            }
        }
        if (this.maxCrew > 0) {
            this.crew = (int)((float)this.crew - hit.driveable.damageVsCrew * damage);
        }
        this.health = (int)((float)this.health - damage);
        if (bullet.type.setEntitiesOnFire) {
            this.fireTime = 20;
            this.onFire = true;
        }
    }

    private static boolean coordIsEntering(float start, float end, float min, float max) {
        if (start < min && end >= min) {
            return true;
        }
        return start > max && end <= max;
    }

    private static boolean coordIsIn(float start, float end, float min, float max) {
        if (start >= min && start <= max) {
            return true;
        }
        if (end >= min && end <= max) {
            return true;
        }
        if (start < min && end > max) {
            return true;
        }
        return end < min && start > max;
    }

    public boolean attack(float damage, boolean fireDamage) {
        this.health = (int)((float)this.health - damage);
        if (fireDamage) {
            this.fireTime = 0;
            this.onFire = false;
        }
        if (this.health < 0) {
            this.health = 0;
        }
        return this.health <= 0;
    }
}

