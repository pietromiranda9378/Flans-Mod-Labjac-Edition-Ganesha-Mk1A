/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.DamageSource
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import com.flansmod.common.FlansMod;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class EntityDriveableWreck
extends Entity
implements IEntityAdditionalSpawnData {
    private static final float WRECK_HEALTH = 50.0f;
    private static final double SETTLE_SPEED_SQ = 4.0E-4;
    private static final int SETTLE_GRACE_TICKS = 8;
    private static final int AIRCRAFT_SETTLE_GRACE_TICKS = 30;
    private static final int AIRCRAFT_FORCED_GROUND_SETTLE_TICKS = 80;
    private static final int SUPPORT_CHECK_INTERVAL_TICKS = 4;
    private static final int STABLE_SETTLE_TICKS = 20;
    private static final int FORCED_GROUND_SETTLE_TICKS = 100;
    private static final int BULLET_COLLISION_GRACE_TICKS = 8;
    private static final int PERMANENT_WRECK_PARTICLE_STOP_TICKS = 3600;
    private static final int PERMANENT_WRECK_INTENSE_PARTICLE_TICKS = 600;
    private static final double STATIONARY_SPAWN_SPEED_SQ = 0.0036;
    private static final double SETTLE_Y_DELTA = 0.015;
    private static final double FORCED_SETTLE_Y_DELTA = 0.08;
    public String driveableType = "";
    public int paintjobID;
    public RotatedAxes axes = new RotatedAxes();
    public float field_70126_B;
    public float field_70127_C;
    public float prevRotationRoll;
    public float turretYaw;
    public float turretPitch;
    public boolean[] intactParts = new boolean[EnumDriveablePart.values().length];
    public int wreckLifetime = 1200;
    public boolean wreckSmoke = true;
    public boolean wreckRendersFancyTracks = false;
    public boolean settled = false;
    public boolean landingGearDown = true;
    private boolean aircraftImpactEffectPlayed = false;
    private boolean wreckEffectStopped = false;
    private int aircraftGroundSupportTicks = 0;
    private double aircraftLowestGroundedY = Double.NaN;
    private boolean cachedGroundSupport = false;
    private int stableSettleTicks = 0;
    private int groundedSettleTicks = 0;
    private double bestSupportedY = Double.NaN;
    private double lastSettleCheckY = Double.NaN;
    private float health = 50.0f;

    public EntityDriveableWreck(World world) {
        super(world);
        this.field_70156_m = true;
        this.func_70105_a(3.25f, 1.75f);
    }

    public EntityDriveableWreck(EntityDriveable driveable) {
        this(driveable.field_70170_p);
        boolean[] snapshot;
        DriveableType type = driveable.getDriveableType();
        this.driveableType = type.shortName;
        this.paintjobID = driveable.getDriveableData() == null ? 0 : driveable.getDriveableData().paintjobID;
        this.wreckLifetime = type.wreckLifetime;
        this.wreckSmoke = type.wreckSmoke;
        this.wreckRendersFancyTracks = type.wreckRendersFancyTracks;
        this.landingGearDown = !(driveable instanceof EntityPlane) || ((EntityPlane)driveable).gearDown();
        this.func_70107_b(driveable.field_70165_t, driveable.field_70163_u, driveable.field_70161_v);
        this.inheritDriveableMotion(driveable, type);
        if (driveable.field_70122_E && this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y < 0.0036 && Math.abs(this.field_70181_x) < 0.08) {
            this.field_70179_y = 0.0;
            this.field_70181_x = 0.0;
            this.field_70159_w = 0.0;
            this.settled = true;
        }
        this.axes = driveable.axes == null ? new RotatedAxes() : driveable.axes.clone();
        this.field_70126_B = this.axes.getYaw();
        this.field_70127_C = this.axes.getPitch();
        this.prevRotationRoll = this.axes.getRoll();
        if (driveable.seats != null && driveable.seats.length > 0 && driveable.seats[0] != null) {
            this.turretYaw = driveable.seats[0].looking.getYaw();
            this.turretPitch = driveable.seats[0].looking.getPitch();
        }
        if ((snapshot = driveable.getWreckPartSnapshot()) != null && snapshot.length == this.intactParts.length) {
            System.arraycopy(snapshot, 0, this.intactParts, 0, this.intactParts.length);
        } else {
            this.capturePartState(driveable);
        }
    }

    private void inheritDriveableMotion(EntityDriveable driveable, DriveableType type) {
        this.field_70159_w = driveable.field_70159_w;
        this.field_70181_x = driveable instanceof EntityPlane ? driveable.field_70181_x : Math.min(driveable.field_70181_x, 0.05);
        this.field_70179_y = driveable.field_70179_y;
        if (!(driveable instanceof EntityPlane)) {
            return;
        }
        EntityPlane plane = (EntityPlane)driveable;
        double travelX = driveable.field_70165_t - driveable.field_70169_q;
        double travelY = driveable.field_70163_u - driveable.field_70167_r;
        double travelZ = driveable.field_70161_v - driveable.field_70166_s;
        double travelSq = travelX * travelX + travelY * travelY + travelZ * travelZ;
        double motionSq = this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y;
        if (travelSq > motionSq && travelSq < 16.0) {
            this.field_70159_w = travelX;
            this.field_70181_x = travelY;
            this.field_70179_y = travelZ;
            motionSq = travelSq;
        }
        if (plane.control != null && driveable.axes != null) {
            double horizontalTravelSq = travelX * travelX + travelZ * travelZ;
            double horizontalMotion = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
            Vector3f forward = driveable.axes.getXAxis();
            double forwardHorizontal = Math.sqrt(forward.x * forward.x + forward.z * forward.z);
            if (horizontalTravelSq > 0.0064 && forwardHorizontal > 1.0E-5) {
                double travelHorizontal = Math.sqrt(horizontalTravelSq);
                double dot = (travelX * (double)forward.x + travelZ * (double)forward.z) / (travelHorizontal * forwardHorizontal);
                double controlSpeed = Math.min(1.45, Math.max(0.0, (double)plane.control.V) / 45.0);
                double boostedSpeed = Math.min(controlSpeed, travelHorizontal * 1.65 + 0.12);
                if (dot > 0.45 && boostedSpeed > horizontalMotion) {
                    double scale = boostedSpeed / travelHorizontal;
                    this.field_70159_w = travelX * scale;
                    this.field_70179_y = travelZ * scale;
                    motionSq = this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y;
                }
            }
        }
        if (motionSq < 0.01 && driveable.axes != null && Math.abs(driveable.throttle) > 0.05f) {
            PlaneType planeType = ((EntityPlane)driveable).getPlaneType();
            double speed = Math.min(1.6, Math.max(0.18, (double)((planeType == null ? 220.0f : planeType.maxSpeed) / 420.0f)) * (double)Math.abs(driveable.throttle));
            Vector3f forward = driveable.axes.getXAxis();
            double direction = driveable.throttle < 0.0f ? -1.0 : 1.0;
            this.field_70159_w = (double)forward.x * speed * direction;
            this.field_70181_x = (double)forward.y * speed * direction;
            this.field_70179_y = (double)forward.z * speed * direction;
        }
        this.field_70181_x = Math.min(this.field_70181_x, 0.6);
    }

    private boolean isAircraftWreck() {
        return this.getDriveableType() instanceof PlaneType;
    }

    private void capturePartState(EntityDriveable driveable) {
        for (EnumDriveablePart ep : EnumDriveablePart.values()) {
            DriveablePart part = driveable.getDriveableData() == null ? null : driveable.getDriveableData().parts.get((Object)ep);
            this.intactParts[ep.ordinal()] = ep == EnumDriveablePart.core || part == null || !part.dead;
        }
    }

    public DriveableType getDriveableType() {
        return DriveableType.getDriveable(this.driveableType);
    }

    public VehicleType getVehicleType() {
        return VehicleType.getVehicle(this.driveableType);
    }

    public boolean ignoresBulletCollision() {
        return this.field_70173_aa < 8;
    }

    public boolean isPartIntact(EnumDriveablePart part) {
        return part == EnumDriveablePart.core || part.ordinal() < this.intactParts.length && this.intactParts[part.ordinal()];
    }

    public boolean shouldRenderLandingGear() {
        return this.landingGearDown;
    }

    public boolean func_70067_L() {
        return !this.field_70128_L;
    }

    public boolean func_70104_M() {
        return !this.field_70128_L;
    }

    public AxisAlignedBB func_70114_g(Entity entity) {
        return entity == null ? null : entity.field_70121_D;
    }

    public AxisAlignedBB func_70046_E() {
        return this.field_70121_D;
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        this.field_70126_B = this.axes.getYaw();
        this.field_70127_C = this.axes.getPitch();
        this.prevRotationRoll = this.axes.getRoll();
        if (!this.field_70170_p.field_72995_K && this.wreckLifetime > 0 && this.field_70173_aa >= this.wreckLifetime) {
            this.func_70106_y();
            return;
        }
        if (!this.settled) {
            boolean forceAircraftGroundSettle;
            boolean aircraft = this.isAircraftWreck();
            this.field_70181_x -= aircraft ? 0.025 : 0.04;
            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            boolean supported = this.updateCachedGroundSupport();
            if (aircraft && (this.field_70122_E || supported)) {
                ++this.aircraftGroundSupportTicks;
                if (Double.isNaN(this.aircraftLowestGroundedY) || this.field_70163_u < this.aircraftLowestGroundedY) {
                    this.aircraftLowestGroundedY = this.field_70163_u;
                }
            } else if (aircraft) {
                this.aircraftGroundSupportTicks = 0;
                this.aircraftLowestGroundedY = Double.NaN;
            }
            this.field_70159_w *= this.field_70122_E ? (aircraft ? 0.82 : 0.65) : (aircraft ? 0.995 : 0.98);
            this.field_70181_x *= 0.98;
            this.field_70179_y *= this.field_70122_E ? (aircraft ? 0.82 : 0.65) : (aircraft ? 0.995 : 0.98);
            double settleSpeedSq = aircraft ? 1.0E-4 : 4.0E-4;
            int settleGraceTicks = aircraft ? 30 : 8;
            double motionSq = this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y;
            boolean bl = forceAircraftGroundSettle = aircraft && this.aircraftGroundSupportTicks > 80;
            if (this.shouldSettleWreck(aircraft, supported, motionSq, settleSpeedSq, settleGraceTicks, forceAircraftGroundSettle)) {
                this.settleWreck(aircraft, forceAircraftGroundSettle);
            }
        }
        this.spawnWreckParticles();
    }

    private boolean updateCachedGroundSupport() {
        if ((this.field_70173_aa & 3) == 0) {
            this.cachedGroundSupport = this.hasCenterGroundSupport();
        }
        return this.cachedGroundSupport;
    }

    private boolean shouldSettleWreck(boolean aircraft, boolean supported, double motionSq, double settleSpeedSq, int settleGraceTicks, boolean forceAircraftGroundSettle) {
        if (this.field_70173_aa <= settleGraceTicks) {
            return false;
        }
        boolean grounded = this.field_70122_E || supported;
        double yDelta = Double.isNaN(this.lastSettleCheckY) ? 0.0 : Math.abs(this.field_70163_u - this.lastSettleCheckY);
        this.lastSettleCheckY = this.field_70163_u;
        if (grounded) {
            ++this.groundedSettleTicks;
            if (Double.isNaN(this.bestSupportedY) || this.field_70163_u < this.bestSupportedY) {
                this.bestSupportedY = this.field_70163_u;
            }
        } else {
            this.groundedSettleTicks = 0;
            this.stableSettleTicks = 0;
            this.bestSupportedY = Double.NaN;
            return false;
        }
        this.stableSettleTicks = (this.field_70122_E || supported) && motionSq < settleSpeedSq && yDelta <= 0.015 ? ++this.stableSettleTicks : 0;
        boolean stableEnough = this.stableSettleTicks >= 20;
        boolean groundedTooLong = this.groundedSettleTicks >= 100 && yDelta <= 0.08;
        return stableEnough || groundedTooLong || forceAircraftGroundSettle;
    }

    private void settleWreck(boolean aircraft, boolean forceAircraftGroundSettle) {
        this.field_70179_y = 0.0;
        this.field_70181_x = 0.0;
        this.field_70159_w = 0.0;
        if (!Double.isNaN(this.bestSupportedY) && this.field_70163_u > this.bestSupportedY) {
            this.func_70107_b(this.field_70165_t, this.bestSupportedY, this.field_70161_v);
        } else if (forceAircraftGroundSettle && !Double.isNaN(this.aircraftLowestGroundedY) && this.field_70163_u > this.aircraftLowestGroundedY) {
            this.func_70107_b(this.field_70165_t, this.aircraftLowestGroundedY, this.field_70161_v);
        }
        this.field_70122_E = true;
        this.field_70133_I = true;
        this.settled = true;
        this.stableSettleTicks = 0;
        this.groundedSettleTicks = 0;
        if (aircraft) {
            this.playAircraftImpactEffect();
        }
    }

    private void playAircraftImpactEffect() {
        if (this.field_70170_p.field_72995_K || this.aircraftImpactEffectPlayed) {
            return;
        }
        this.aircraftImpactEffectPlayed = true;
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 180.0, this.field_71093_bK, "Crash", false);
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 180.0, this.field_71093_bK, "hfr:explosion.medium", false);
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 180.0, this.field_71093_bK, "random.explode", false);
        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u + 0.75, this.field_70161_v, 3, "wreckImpact"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u + 0.75, this.field_70161_v, 1, "hugeexplosion"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
    }

    private void spawnWreckParticles() {
        if (!this.field_70170_p.field_72995_K || !this.wreckSmoke) {
            return;
        }
        if (this.hasWreckEffectStopped()) {
            return;
        }
        if (this.isInIntenseEffectPhase()) {
            if (this.field_70173_aa % 2 == 0) {
                this.spawnParticleAroundWreck("smoke", 1.65, 0.12, 0.025 + this.field_70146_Z.nextDouble() * 0.025);
                this.spawnParticleAroundWreck("largesmoke", 1.25, 0.42, 0.04 + this.field_70146_Z.nextDouble() * 0.025);
                this.spawnParticleAroundWreck("flame", 1.2, 0.45, 0.035 + this.field_70146_Z.nextDouble() * 0.03);
                this.spawnParticleAroundWreck("flame", 0.8, 0.75, 0.025 + this.field_70146_Z.nextDouble() * 0.025);
            }
            if (this.field_70173_aa % 4 == 0) {
                this.spawnParticleAroundWreck("largesmoke", 1.85, 0.05, 0.025 + this.field_70146_Z.nextDouble() * 0.02);
                this.spawnParticleAroundWreck("flame", 1.65, 0.3, 0.025 + this.field_70146_Z.nextDouble() * 0.025);
                this.spawnParticleAroundWreck("smoke", 2.0, 0.05, 0.018 + this.field_70146_Z.nextDouble() * 0.02);
            }
            if (this.field_70173_aa % 8 == 0) {
                this.spawnParticleAroundWreck("lava", 1.35, 0.35, 0.055 + this.field_70146_Z.nextDouble() * 0.045);
            }
            if (this.field_70173_aa % 16 == 0) {
                this.spawnParticleAroundWreck("lava", 1.85, 0.55, 0.06 + this.field_70146_Z.nextDouble() * 0.055);
            }
        } else if (this.field_70173_aa % 9 == 0) {
            this.spawnParticleAroundWreck("largesmoke", 1.0, 0.35, 0.032 + this.field_70146_Z.nextDouble() * 0.018);
        }
    }

    private boolean isInIntenseEffectPhase() {
        return this.wreckSmoke && !this.hasWreckEffectStopped() && this.field_70173_aa < this.getIntenseParticleTicks();
    }

    private boolean hasWreckEffectStopped() {
        return this.wreckEffectStopped || this.field_70173_aa >= this.getWreckEffectStopTicks();
    }

    private boolean latchWreckEffectStoppedForSave() {
        if (!this.wreckEffectStopped && this.field_70173_aa >= this.getWreckEffectStopTicks()) {
            this.wreckEffectStopped = true;
        }
        return this.wreckEffectStopped;
    }

    private int getWreckEffectStopTicks() {
        return this.wreckLifetime > 0 ? this.wreckLifetime : 3600;
    }

    private int getIntenseParticleTicks() {
        if (this.wreckLifetime <= 0) {
            return 600;
        }
        return Math.max(240, Math.min(600, this.wreckLifetime * 65 / 100));
    }

    private boolean hasCenterGroundSupport() {
        if (this.field_70121_D == null) {
            return false;
        }
        AxisAlignedBB supportBox = AxisAlignedBB.func_72330_a((double)(this.field_70165_t - 0.45), (double)(this.field_70121_D.field_72338_b - 0.12), (double)(this.field_70161_v - 0.45), (double)(this.field_70165_t + 0.45), (double)this.field_70121_D.field_72338_b, (double)(this.field_70161_v + 0.45));
        return !this.field_70170_p.func_72945_a((Entity)this, supportBox).isEmpty();
    }

    private void spawnParticleAroundWreck(String particle, double spread, double heightOffset, double upwardMotion) {
        FlansMod.proxy.spawnParticle(particle, this.field_70165_t + (this.field_70146_Z.nextDouble() - 0.5) * spread, this.field_70163_u + heightOffset + this.field_70146_Z.nextDouble() * 0.55, this.field_70161_v + (this.field_70146_Z.nextDouble() - 0.5) * spread, (this.field_70146_Z.nextDouble() - 0.5) * 0.02, upwardMotion, (this.field_70146_Z.nextDouble() - 0.5) * 0.02);
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        Entity attacker;
        if (this.field_70170_p.field_72995_K) {
            return true;
        }
        if (source != null && source.func_76364_f() instanceof EntityBullet && this.ignoresBulletCollision()) {
            return false;
        }
        Entity entity = attacker = source == null ? null : source.func_76346_g();
        if (attacker instanceof EntityPlayer && "player".equals(source.field_76373_n)) {
            if (((EntityPlayer)attacker).field_71075_bZ.field_75098_d) {
                this.func_70106_y();
                return true;
            }
            return false;
        }
        this.health -= amount;
        if (this.health <= 0.0f) {
            this.func_70106_y();
        }
        return true;
    }

    protected void func_70088_a() {
    }

    protected void func_70037_a(NBTTagCompound tag) {
        this.driveableType = tag.func_74779_i("DriveableType");
        if (this.driveableType == null || this.driveableType.length() == 0 || DriveableType.getDriveable(this.driveableType) == null) {
            this.func_70106_y();
            return;
        }
        this.paintjobID = tag.func_74762_e("PaintjobID");
        this.axes.setAngles(tag.func_74760_g("Yaw"), tag.func_74760_g("Pitch"), tag.func_74760_g("Roll"));
        this.field_70126_B = this.axes.getYaw();
        this.field_70127_C = this.axes.getPitch();
        this.prevRotationRoll = this.axes.getRoll();
        this.turretYaw = tag.func_74760_g("TurretYaw");
        this.turretPitch = tag.func_74760_g("TurretPitch");
        this.wreckLifetime = tag.func_74762_e("WreckLifetime");
        this.wreckSmoke = !tag.func_74764_b("WreckSmoke") || tag.func_74767_n("WreckSmoke");
        this.wreckRendersFancyTracks = tag.func_74767_n("WreckRendersFancyTracks");
        this.settled = tag.func_74767_n("Settled");
        this.landingGearDown = !tag.func_74764_b("LandingGearDown") || tag.func_74767_n("LandingGearDown");
        this.aircraftImpactEffectPlayed = tag.func_74764_b("AircraftImpactEffectPlayed") ? tag.func_74767_n("AircraftImpactEffectPlayed") : this.settled;
        this.health = tag.func_74764_b("Health") ? tag.func_74760_g("Health") : 50.0f;
        this.field_70173_aa = tag.func_74762_e("WreckAge");
        this.wreckEffectStopped = tag.func_74764_b("WreckEffectStopped") ? tag.func_74767_n("WreckEffectStopped") : this.field_70173_aa >= this.getWreckEffectStopTicks();
        byte[] savedParts = tag.func_74770_j("IntactParts");
        for (EnumDriveablePart part : EnumDriveablePart.values()) {
            this.intactParts[part.ordinal()] = savedParts.length > part.ordinal() && savedParts[part.ordinal()] != 0;
        }
    }

    protected void func_70014_b(NBTTagCompound tag) {
        tag.func_74778_a("DriveableType", this.driveableType == null ? "" : this.driveableType);
        tag.func_74768_a("PaintjobID", this.paintjobID);
        tag.func_74776_a("Yaw", this.axes.getYaw());
        tag.func_74776_a("Pitch", this.axes.getPitch());
        tag.func_74776_a("Roll", this.axes.getRoll());
        tag.func_74776_a("TurretYaw", this.turretYaw);
        tag.func_74776_a("TurretPitch", this.turretPitch);
        tag.func_74768_a("WreckLifetime", this.wreckLifetime);
        tag.func_74757_a("WreckSmoke", this.wreckSmoke);
        tag.func_74757_a("WreckRendersFancyTracks", this.wreckRendersFancyTracks);
        tag.func_74757_a("Settled", this.settled);
        tag.func_74757_a("LandingGearDown", this.landingGearDown);
        tag.func_74757_a("AircraftImpactEffectPlayed", this.aircraftImpactEffectPlayed);
        tag.func_74757_a("WreckEffectStopped", this.latchWreckEffectStoppedForSave());
        tag.func_74776_a("Health", this.health);
        tag.func_74768_a("WreckAge", this.field_70173_aa);
        byte[] savedParts = new byte[this.intactParts.length];
        for (int i = 0; i < this.intactParts.length; ++i) {
            savedParts[i] = (byte)(this.intactParts[i] ? 1 : 0);
        }
        tag.func_74773_a("IntactParts", savedParts);
    }

    public void writeSpawnData(ByteBuf data) {
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)(this.driveableType == null ? "" : this.driveableType));
        data.writeInt(this.paintjobID);
        data.writeFloat(this.axes.getYaw());
        data.writeFloat(this.axes.getPitch());
        data.writeFloat(this.axes.getRoll());
        data.writeFloat(this.turretYaw);
        data.writeFloat(this.turretPitch);
        data.writeInt(this.wreckLifetime);
        data.writeBoolean(this.wreckSmoke);
        data.writeBoolean(this.wreckRendersFancyTracks);
        data.writeBoolean(this.settled);
        data.writeBoolean(this.landingGearDown);
        data.writeInt(this.field_70173_aa);
        data.writeBoolean(this.latchWreckEffectStoppedForSave());
        for (EnumDriveablePart part : EnumDriveablePart.values()) {
            data.writeBoolean(this.isPartIntact(part));
        }
    }

    public void readSpawnData(ByteBuf data) {
        try {
            this.driveableType = ByteBufUtils.readUTF8String((ByteBuf)data);
            this.paintjobID = data.readInt();
            this.axes.setAngles(data.readFloat(), data.readFloat(), data.readFloat());
            this.field_70126_B = this.axes.getYaw();
            this.field_70127_C = this.axes.getPitch();
            this.prevRotationRoll = this.axes.getRoll();
            this.turretYaw = data.readFloat();
            this.turretPitch = data.readFloat();
            this.wreckLifetime = data.readInt();
            this.wreckSmoke = data.readBoolean();
            this.wreckRendersFancyTracks = data.readBoolean();
            this.settled = data.readBoolean();
            this.landingGearDown = data.readBoolean();
            this.field_70173_aa = data.readInt();
            this.wreckEffectStopped = data.readBoolean();
            for (EnumDriveablePart part : EnumDriveablePart.values()) {
                this.intactParts[part.ordinal()] = data.readBoolean();
            }
        }
        catch (Exception e) {
            FlansMod.log("Failed to read driveable wreck spawn data.");
        }
    }
}

