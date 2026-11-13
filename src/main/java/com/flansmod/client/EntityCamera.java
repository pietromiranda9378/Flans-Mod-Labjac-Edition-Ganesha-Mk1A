/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.world.World
 */
package com.flansmod.client;

import com.flansmod.common.FlansMod;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.vector.Vector3f;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class EntityCamera
extends EntityLivingBase {
    public EntityDriveable driveable;
    private boolean stabilizedRenderPoseActive = false;
    private double stabilizedRenderX;
    private double stabilizedRenderY;
    private double stabilizedRenderZ;
    private long stabilizedRenderTimeNanos = 0L;
    private EntityBullet guidedCameraTarget;
    private boolean guidedPerspectiveOverride;
    private int guidedPreviousPerspective;

    public EntityCamera(World world) {
        super(world);
        this.func_70105_a(0.0f, 0.0f);
    }

    public EntityCamera(World world, EntityDriveable d) {
        this(world);
        this.driveable = d;
        this.func_70107_b(d.field_70165_t, d.field_70163_u, d.field_70161_v);
    }

    public void func_70071_h_() {
        EntityBullet target;
        if (this.driveable == null || this.driveable.field_70128_L) {
            this.clearGuidedCameraTarget();
            return;
        }
        if (!this.hasActiveStabilizedTankScope()) {
            this.resetStabilizedRenderPose();
        }
        if ((target = this.findGuidedCameraTarget()) != null) {
            this.guidedCameraTarget = target;
            this.maintainGuidedPerspective(target);
            if (this.field_70154_o != null) {
                this.func_70078_a(null);
            }
            this.updateGuidedCameraTickPose(target);
            return;
        }
        this.clearGuidedCameraTarget();
        EntitySeat opticsSeat = this.findActiveOpticsSeat();
        if (opticsSeat != null && opticsSeat.updateOpticsCameraPose()) {
            return;
        }
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
        Vector3f cameraPosition = new Vector3f();
        float targetYaw = this.driveable.axes.getYaw() - 90.0f;
        float targetPitch = this.driveable.axes.getPitch();
        if (this.driveable instanceof EntityVehicle && this.driveable.getDriveableType().hasGunsightPos && this.driveable.aiming) {
            boolean aiming;
            cameraPosition = this.getPositionOnTurret(this.driveable.getDriveableType().scopeCameraOffset, false);
            EntityPlayer player = FlansMod.proxy.getThePlayer();
            if (player != null) {
                targetYaw = player.field_70177_z;
                targetPitch = player.field_70125_A;
            }
            double motionX = this.driveable.field_70165_t - this.driveable.field_70169_q;
            double motionY = this.driveable.field_70163_u - this.driveable.field_70167_r;
            double motionZ = this.driveable.field_70161_v - this.driveable.field_70166_s;
            double predictionFactor = this.hasActiveStabilizedTankScope() ? 0.0 : 0.75;
            double predictedX = this.driveable.field_70165_t + (double)cameraPosition.x + motionX * predictionFactor;
            double predictedY = this.driveable.field_70163_u + (double)cameraPosition.y - 1.5 + motionY * predictionFactor;
            double predictedZ = this.driveable.field_70161_v + (double)cameraPosition.z + motionZ * predictionFactor;
            this.func_70107_b(predictedX, predictedY, predictedZ);
            EntityPlayer player2 = FlansMod.proxy.getThePlayer();
            boolean mouseControl = FlansMod.proxy.mouseControlEnabled();
            boolean isVehicle = this.driveable instanceof EntityVehicle;
            boolean bl = aiming = isVehicle && ((EntityVehicle)this.driveable).aiming;
            if (!(isVehicle && aiming || mouseControl || player2 == null)) {
                targetYaw = player2.field_70177_z;
                targetPitch = player2.field_70125_A;
            }
            if (mouseControl && !isVehicle) {
                this.field_70177_z = this.driveable.axes.getYaw() - 90.0f;
                this.field_70125_A = this.driveable.axes.getPitch();
            } else if (player2 != null) {
                this.field_70177_z = player2.field_70177_z;
                this.field_70125_A = player2.field_70125_A;
            }
            this.field_70177_z = targetYaw;
            this.field_70125_A = targetPitch;
            while (this.field_70177_z - this.field_70126_B >= 180.0f) {
                this.field_70177_z -= 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B < -180.0f) {
                this.field_70177_z += 360.0f;
            }
        } else {
            this.field_70169_q = this.field_70165_t;
            this.field_70167_r = this.field_70163_u;
            this.field_70166_s = this.field_70161_v;
            cameraPosition = this.driveable.axes.findLocalVectorGlobally(cameraPosition);
            double dX = this.driveable.field_70165_t + (double)cameraPosition.x - this.field_70165_t;
            double dY = this.driveable.field_70163_u + (double)cameraPosition.y - this.field_70163_u;
            double dZ = this.driveable.field_70161_v + (double)cameraPosition.z - this.field_70161_v;
            float lerpAmount = this.driveable.getDriveableType().cameraLerp ? 0.1f : 1.0f;
            this.func_70107_b(this.field_70165_t + dX * (double)lerpAmount, this.field_70163_u + dY * (double)lerpAmount, this.field_70161_v + dZ * (double)lerpAmount);
            if (FlansMod.proxy.mouseControlEnabled() && !(this.driveable instanceof EntityVehicle)) {
                this.field_70177_z = this.driveable.axes.getYaw() - 90.0f;
                this.field_70125_A = this.driveable.axes.getPitch();
            } else {
                EntityPlayer player = FlansMod.proxy.getThePlayer();
                if (player != null) {
                    this.field_70177_z = player.field_70177_z;
                    this.field_70125_A = player.field_70125_A;
                }
            }
            while (this.field_70177_z - this.field_70126_B >= 180.0f) {
                this.field_70177_z -= 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B < -180.0f) {
                this.field_70177_z += 360.0f;
            }
        }
    }

    private EntitySeat findActiveOpticsSeat() {
        if (this.driveable == null || this.driveable.seats == null) {
            return null;
        }
        for (EntitySeat seat : this.driveable.seats) {
            if (seat == null || !seat.isOpticsCameraActive()) continue;
            return seat;
        }
        return null;
    }

    public boolean isGuidedCameraActive() {
        return this.guidedCameraTarget != null && !this.guidedCameraTarget.field_70128_L && this.guidedCameraTarget.type != null;
    }

    private EntityBullet findGuidedCameraTarget() {
        if (this.driveable == null || this.driveable.field_70170_p == null || this.driveable.seats == null) {
            return null;
        }
        if (this.isValidGuidedCameraTarget(this.guidedCameraTarget)) {
            return this.guidedCameraTarget;
        }
        AxisAlignedBB searchBox = AxisAlignedBB.func_72330_a((double)(this.driveable.field_70165_t - 200.0), (double)(this.driveable.field_70163_u - 500.0), (double)(this.driveable.field_70161_v - 200.0), (double)(this.driveable.field_70165_t + 200.0), (double)(this.driveable.field_70163_u + 500.0), (double)(this.driveable.field_70161_v + 200.0));
        List candidates = this.driveable.field_70170_p.func_72839_b((Entity)this.driveable, searchBox);
        EntityBullet fallback = null;
        int fallbackAge = Integer.MAX_VALUE;
        for (Entity candidate : candidates) {
            EntityBullet bullet;
            if (!(candidate instanceof EntityBullet) || !this.isValidGuidedCameraTarget(bullet = (EntityBullet)candidate)) continue;
            if (bullet == this.guidedCameraTarget) {
                return bullet;
            }
            if (bullet.field_70173_aa >= fallbackAge) continue;
            fallback = bullet;
            fallbackAge = bullet.field_70173_aa;
        }
        return fallback;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isValidGuidedCameraTarget(EntityBullet bullet) {
        if (bullet == null) return false;
        if (bullet.field_70128_L) return false;
        if (bullet.type == null) return false;
        if (bullet.owner == null) {
            return false;
        }
        if (!this.isDriveablePassenger(bullet.owner)) {
            return false;
        }
        if (bullet.type.TVguided) {
            return true;
        }
        if (!this.driveable.artilleryMode) {
            return false;
        }
        if (bullet.type.starShell) {
            return true;
        }
        if (bullet.type.weaponType == null) {
            return false;
        }
        EnumWeaponType cfr_ignored_0 = bullet.type.weaponType;
        if (bullet.type.weaponType.equals((Object)EnumWeaponType.MISSILE)) return true;
        EnumWeaponType cfr_ignored_1 = bullet.type.weaponType;
        if (bullet.type.weaponType.equals((Object)EnumWeaponType.SHELL)) return true;
        EnumWeaponType cfr_ignored_2 = bullet.type.weaponType;
        if (!bullet.type.weaponType.equals((Object)EnumWeaponType.BOMB)) return false;
        return true;
    }

    private boolean isDriveablePassenger(Entity owner) {
        for (EntitySeat seat : this.driveable.seats) {
            if (seat == null || seat.field_70153_n == null || seat.field_70153_n != owner) continue;
            return true;
        }
        return false;
    }

    private void updateGuidedCameraTickPose(EntityBullet target) {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
        this.func_70107_b(target.field_70165_t, target.field_70163_u, target.field_70161_v);
        this.field_70177_z = this.getProjectileViewYaw(target);
        this.field_70125_A = this.getProjectileViewPitch(target);
        while (this.field_70177_z - this.field_70126_B >= 180.0f) {
            this.field_70177_z -= 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B < -180.0f) {
            this.field_70177_z += 360.0f;
        }
    }

    private float getProjectileViewYaw(EntityBullet target) {
        double horizontalSpeed = Math.sqrt(target.field_70159_w * target.field_70159_w + target.field_70179_y * target.field_70179_y);
        if (horizontalSpeed < 1.0E-4 && Math.abs(target.field_70181_x) < 1.0E-4) {
            return target.field_70177_z;
        }
        return (float)(Math.atan2(target.field_70159_w, target.field_70179_y) * 180.0 / Math.PI);
    }

    private float getProjectileViewPitch(EntityBullet target) {
        double horizontalSpeed = Math.sqrt(target.field_70159_w * target.field_70159_w + target.field_70179_y * target.field_70179_y);
        if (horizontalSpeed < 1.0E-4 && Math.abs(target.field_70181_x) < 1.0E-4) {
            return target.field_70125_A;
        }
        return (float)(Math.atan2(target.field_70181_x, horizontalSpeed) * 180.0 / Math.PI);
    }

    private void clearGuidedCameraTarget() {
        this.restoreGuidedPerspective();
        this.guidedCameraTarget = null;
        if (this.field_70154_o instanceof EntityBullet) {
            this.func_70078_a(null);
        }
    }

    private void maintainGuidedPerspective(EntityBullet target) {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g == null || target == null || target.owner != mc.field_71439_g) {
            return;
        }
        if (!this.guidedPerspectiveOverride) {
            this.guidedPreviousPerspective = mc.field_71474_y.field_74320_O;
            this.guidedPerspectiveOverride = true;
        }
        mc.field_71474_y.field_74320_O = 1;
    }

    private void restoreGuidedPerspective() {
        if (!this.guidedPerspectiveOverride) {
            return;
        }
        Minecraft.func_71410_x().field_71474_y.field_74320_O = this.guidedPreviousPerspective;
        this.guidedPerspectiveOverride = false;
    }

    public void func_70106_y() {
        this.clearGuidedCameraTarget();
        super.func_70106_y();
    }

    public ItemStack func_70694_bm() {
        return null;
    }

    public ItemStack func_71124_b(int p_71124_1_) {
        return null;
    }

    public void func_70062_b(int p_70062_1_, ItemStack p_70062_2_) {
    }

    public ItemStack[] func_70035_c() {
        return null;
    }

    private boolean hasActiveStabilizedTankScope() {
        return this.driveable instanceof EntityVehicle && this.driveable.getDriveableType() != null && this.driveable.getDriveableType().hasGunsightPos && this.driveable.aiming && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0 && this.driveable.seats != null && this.driveable.seats.length > 0 && this.driveable.seats[0] != null && this.driveable.seats[0].isDecoupledStabilizedCameraActive();
    }

    private void resetStabilizedRenderPose() {
        this.stabilizedRenderPoseActive = false;
        this.stabilizedRenderTimeNanos = 0L;
    }

    public void updateRenderPose(float partialTicks) {
        if (this.updateGuidedCameraRenderPose(partialTicks)) {
            return;
        }
        if (!this.hasActiveStabilizedTankScope() || this.driveable.getDriveableType() == null) {
            EntitySeat opticsSeat = this.findActiveOpticsSeat();
            if (opticsSeat != null && opticsSeat.updateOpticsCameraRenderPose(partialTicks)) {
                return;
            }
            this.resetStabilizedRenderPose();
            return;
        }
        EntitySeat seat = this.driveable.seats[0];
        RotatedAxes renderView = seat.getStabilizedRenderView();
        if (renderView == null) {
            this.resetStabilizedRenderPose();
            return;
        }
        float frameTime = Math.max(0.0f, Math.min(1.0f, partialTicks));
        RotatedAxes previousBodyAxes = this.driveable.prevAxes == null ? this.driveable.axes : this.driveable.prevAxes;
        RotatedAxes renderBodyAxes = new RotatedAxes(this.interpolateAngle(previousBodyAxes.getYaw(), this.driveable.axes.getYaw(), frameTime), this.interpolateAngle(previousBodyAxes.getPitch(), this.driveable.axes.getPitch(), frameTime), this.interpolateAngle(previousBodyAxes.getRoll(), this.driveable.axes.getRoll(), frameTime));
        Vector3f localRenderLook = renderBodyAxes.findGlobalVectorLocally(renderView.getXAxis());
        float horizontalLength = (float)Math.sqrt(localRenderLook.x * localRenderLook.x + localRenderLook.z * localRenderLook.z);
        float renderTurretYaw = horizontalLength < 1.0E-4f ? seat.getRenderTurretYaw(frameTime) : (float)Math.atan2(localRenderLook.z, localRenderLook.x) * 180.0f / 3.14159f;
        float renderTurretPitch = horizontalLength < 1.0E-4f ? seat.getRenderTurretPitch(frameTime) : -((float)Math.atan2(localRenderLook.y, horizontalLength)) * 180.0f / 3.14159f;
        Vector3f cameraPosition = this.getPositionOnTurret(this.driveable.getDriveableType().scopeCameraOffset, false, renderBodyAxes, renderTurretYaw, renderTurretPitch);
        double targetX = this.driveable.field_70169_q + (this.driveable.field_70165_t - this.driveable.field_70169_q) * (double)frameTime + (double)cameraPosition.x;
        double targetY = this.driveable.field_70167_r + (this.driveable.field_70163_u - this.driveable.field_70167_r) * (double)frameTime + (double)cameraPosition.y - 1.5;
        double targetZ = this.driveable.field_70166_s + (this.driveable.field_70161_v - this.driveable.field_70166_s) * (double)frameTime + (double)cameraPosition.z;
        long now = System.nanoTime();
        double distanceX = targetX - this.stabilizedRenderX;
        double distanceY = targetY - this.stabilizedRenderY;
        double distanceZ = targetZ - this.stabilizedRenderZ;
        double distanceSquared = distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ;
        if (!this.stabilizedRenderPoseActive || this.stabilizedRenderTimeNanos == 0L || distanceSquared > 16.0) {
            this.stabilizedRenderX = targetX;
            this.stabilizedRenderY = targetY;
            this.stabilizedRenderZ = targetZ;
            this.stabilizedRenderPoseActive = true;
        } else {
            double elapsedSeconds = Math.min(0.1, Math.max(0.0, (double)(now - this.stabilizedRenderTimeNanos) / 1.0E9));
            double horizontalAlpha = 1.0 - Math.exp(-elapsedSeconds / 0.045);
            double verticalAlpha = 1.0 - Math.exp(-elapsedSeconds / 0.075);
            this.stabilizedRenderX += distanceX * horizontalAlpha;
            this.stabilizedRenderY += distanceY * verticalAlpha;
            this.stabilizedRenderZ += distanceZ * horizontalAlpha;
        }
        this.stabilizedRenderTimeNanos = now;
        this.func_70107_b(this.stabilizedRenderX, this.stabilizedRenderY, this.stabilizedRenderZ);
        this.field_70142_S = this.field_70169_q = this.field_70165_t;
        this.field_70137_T = this.field_70167_r = this.field_70163_u;
        this.field_70136_U = this.field_70166_s = this.field_70161_v;
        this.field_70177_z = -90.0f + renderView.getYaw();
        this.field_70125_A = renderView.getPitch();
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
    }

    private boolean updateGuidedCameraRenderPose(float partialTicks) {
        if (!this.isValidGuidedCameraTarget(this.guidedCameraTarget)) {
            if (this.guidedCameraTarget != null) {
                this.clearGuidedCameraTarget();
            }
            return false;
        }
        float frameTime = Math.max(0.0f, Math.min(1.0f, partialTicks));
        double targetX = this.guidedCameraTarget.field_70169_q + (this.guidedCameraTarget.field_70165_t - this.guidedCameraTarget.field_70169_q) * (double)frameTime;
        double targetY = this.guidedCameraTarget.field_70167_r + (this.guidedCameraTarget.field_70163_u - this.guidedCameraTarget.field_70167_r) * (double)frameTime;
        double targetZ = this.guidedCameraTarget.field_70166_s + (this.guidedCameraTarget.field_70161_v - this.guidedCameraTarget.field_70166_s) * (double)frameTime;
        float targetYaw = this.getProjectileViewYaw(this.guidedCameraTarget);
        float targetPitch = this.getProjectileViewPitch(this.guidedCameraTarget);
        this.func_70107_b(targetX, targetY, targetZ);
        this.field_70142_S = this.field_70169_q = this.field_70165_t;
        this.field_70137_T = this.field_70167_r = this.field_70163_u;
        this.field_70136_U = this.field_70166_s = this.field_70161_v;
        this.field_70177_z = this.field_70126_B = targetYaw;
        this.field_70125_A = this.field_70127_C = targetPitch;
        return true;
    }

    private float interpolateAngle(float previous, float current, float partialTicks) {
        float delta;
        for (delta = current - previous; delta > 180.0f; delta -= 360.0f) {
        }
        while (delta <= -180.0f) {
            delta += 360.0f;
        }
        return previous + delta * partialTicks;
    }

    public Vector3f getPositionOnTurret(Vector3f vecIn, boolean barrel) {
        return this.getPositionOnTurret(vecIn, barrel, this.driveable.axes, this.driveable.seats[0].looking.getYaw(), this.driveable.seats[0].looking.getPitch());
    }

    private Vector3f getPositionOnTurret(Vector3f vecIn, boolean barrel, RotatedAxes bodyAxes, float turretYaw, float turretPitch) {
        Vector3f transform = new Vector3f(vecIn);
        RotatedAxes yawOnlyLooking = new RotatedAxes(turretYaw, 0.0f, 0.0f);
        if (barrel) {
            yawOnlyLooking = new RotatedAxes(turretYaw, turretPitch, 0.0f);
        }
        Vector3f.sub(transform, this.driveable.getDriveableType().turretOrigin, transform);
        transform = yawOnlyLooking.findLocalVectorGlobally(transform);
        Vector3f.add(transform, this.driveable.getDriveableType().turretOrigin, transform);
        Vector3f turretOriginOffset = new Vector3f(this.driveable.getDriveableType().turretOriginOffset);
        turretOriginOffset = yawOnlyLooking.findLocalVectorGloballyYaw(turretOriginOffset);
        Vector3f.add(transform, turretOriginOffset, transform);
        return bodyAxes.findLocalVectorGlobally(transform);
    }
}

