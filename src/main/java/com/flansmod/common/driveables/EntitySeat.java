/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemLead
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import com.flansmod.api.IControllable;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.ItemRemoteDroneController;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.Seat;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.network.PacketDriveableKey;
import com.flansmod.common.network.PacketDriveableKeyHeld;
import com.flansmod.common.network.PacketDriveableResyncRequest;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketSeatKickDetected;
import com.flansmod.common.network.PacketSeatMountConfirm;
import com.flansmod.common.network.PacketSeatUpdates;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.tools.ItemTool;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.hfr.faction.Factions;
import com.hfr.faction.IFaction;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemLead;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntitySeat
extends Entity
implements IControllable,
IEntityAdditionalSpawnData {
    @SideOnly(value=Side.CLIENT)
    public boolean foundDriveable;
    @SideOnly(value=Side.CLIENT)
    private boolean clientDriveableWasBound;
    private int driveableID;
    private int seatID;
    public EntityDriveable driveable;
    @SideOnly(value=Side.CLIENT)
    public float playerRoll;
    @SideOnly(value=Side.CLIENT)
    public float prevPlayerRoll;
    public Seat seatInfo;
    public boolean driver;
    public RotatedAxes looking;
    public RotatedAxes prevLooking;
    private RotatedAxes renderLooking;
    private RotatedAxes prevRenderLooking;
    private float debugPreviousActualYaw = Float.NaN;
    private float debugActualYawStep = 0.0f;
    private float debugRenderYawStep = 0.0f;
    public RotatedAxes playerLooking;
    public RotatedAxes playerLookingStabilized;
    public RotatedAxes prevPlayerLooking;
    public int gunDelay;
    public int nintendoSwitch = 10;
    public int exitTimer = 20;
    public int currentGunsight = 0;
    private int passengerOpticCycleCooldown = 0;
    private int passengerOpticsToggleCooldown = 0;
    private int heliStabilizerToggleCooldown = 0;
    private int turretStabilizerToggleCooldown = 0;
    private boolean passengerOpticsActive = false;
    private RotatedAxes pilotPreOpticsLook = null;
    private boolean pilotPreOpticsMouseControl = true;
    private boolean pilotMouseControlSaved = false;
    private boolean passiveAPSAimActive = false;
    private float passiveAPSTargetYaw;
    private float passiveAPSTargetPitch;
    public float minigunSpeed;
    public float minigunAngle;
    public int soundDelay;
    public int yawSoundDelay = 0;
    public int pitchSoundDelay = 0;
    public boolean playYawSound = false;
    public boolean playPitchSound = false;
    private double playerPosX;
    private double playerPosY;
    private double playerPosZ;
    private float playerYaw;
    private float playerPitch;
    private double prevPlayerPosX;
    private double prevPlayerPosY;
    private double prevPlayerPosZ;
    private float prevPlayerYaw;
    private float prevPlayerPitch;
    private boolean stabilizedRiderPositionActive = false;
    private double stabilizedRiderX;
    private double stabilizedRiderY;
    private double stabilizedRiderZ;
    private boolean shooting;
    private boolean manualMissileUpHeld;
    private boolean manualMissileDownHeld;
    private boolean manualMissileLeftHeld;
    private boolean manualMissileRightHeld;
    private boolean turretStabilization;
    private boolean turretStabilizerEnabled = true;
    private RotatedAxes stabilizedRenderView;
    private boolean stabilizedRenderViewActive = false;
    private int pendingStabilizedMouseX = 0;
    private int pendingStabilizedMouseY = 0;
    public boolean isHeliStabilizerEnabled = false;
    public Vec3 heliStabPoint = null;
    private static final double HELI_STAB_RANGE = 500.0;
    public Entity lastRiddenByEntity;
    public EntityPlayer Seatbelt = null;
    public int SeatBeltMemory = 0;
    private static final int DRIVEABLE_LOOKUP_TIMEOUT_TICKS = 600;
    private static final int DRIVEABLE_RESYNC_INTERVAL_TICKS = 40;
    public int timeLimitDriveableNull = 0;
    private boolean driveableRecoveryReportSent = false;
    public boolean calculator = false;
    public boolean walterCalculator = false;
    public boolean walterMortar = false;
    public float targetYaw = 0.0f;
    public float targetPitch = 0.0f;
    public boolean fcsBarrelActive = false;
    public float fcsBarrelPitchOffset = 0.0f;

    public EntitySeat(World world) {
        super(world);
        this.func_70105_a(1.0f, 1.0f);
        this.prevLooking = new RotatedAxes();
        this.looking = new RotatedAxes();
        this.renderLooking = new RotatedAxes();
        this.prevRenderLooking = new RotatedAxes();
        this.playerLooking = new RotatedAxes();
        this.playerLookingStabilized = null;
        this.prevPlayerLooking = new RotatedAxes();
        this.lastRiddenByEntity = null;
    }

    public EntitySeat(World world, EntityDriveable d, int id) {
        this(world);
        this.driveable = d;
        this.driveableID = d.func_145782_y();
        this.seatInfo = this.driveable.getDriveableType().seats[id];
        this.driver = id == 0;
        this.func_70107_b(d.field_70165_t, d.field_70163_u, d.field_70161_v);
        this.playerPosX = this.prevPlayerPosX = this.field_70165_t;
        this.playerPosY = this.prevPlayerPosY = this.field_70163_u;
        this.playerPosZ = this.prevPlayerPosZ = this.field_70161_v;
        this.looking.setAngles((this.seatInfo.minYaw + this.seatInfo.maxYaw) / 2.0f, 0.0f, 0.0f);
        this.playerLooking.setAngles((this.seatInfo.minYaw + this.seatInfo.maxYaw) / 2.0f, 0.0f, 0.0f);
        this.resetRenderLooking();
        if (this.driveable.getDriveableType().gunRange) {
            this.calculator = true;
        }
        if (this.driveable.getDriveableType().walterGunRange) {
            this.walterCalculator = true;
        }
        if (this.driveable.getDriveableType().walterMortar) {
            this.walterMortar = true;
        }
    }

    public void func_70056_a(double x, double y, double z, float yaw, float pitch, int i) {
    }

    private boolean hasTurretStabilization() {
        EntityPlayer clientPlayer = FlansMod.proxy.getThePlayer();
        if (!this.driver || clientPlayer == null || clientPlayer.field_70154_o != this || !(this.driveable instanceof EntityVehicle) || this.seatInfo == null) {
            return false;
        }
        EntityVehicle vehicle = (EntityVehicle)this.driveable;
        return vehicle.getVehicleType().turretStabilization && this.turretStabilizerEnabled;
    }

    private boolean hasDriveableTurretStabilization() {
        return this.driver && this.driveable instanceof EntityVehicle && ((EntityVehicle)this.driveable).getVehicleType().turretStabilization && this.turretStabilizerEnabled;
    }

    public boolean supportsTurretStabilization() {
        return this.driver && this.driveable instanceof EntityVehicle && ((EntityVehicle)this.driveable).getVehicleType().turretStabilization;
    }

    public boolean isTurretStabilizerEnabled() {
        return this.supportsTurretStabilization() && this.turretStabilizerEnabled;
    }

    private void toggleTurretStabilizer() {
        if (!this.supportsTurretStabilization() || this.turretStabilizerToggleCooldown > 0) {
            return;
        }
        this.turretStabilizerToggleCooldown = 8;
        boolean bl = this.turretStabilizerEnabled = !this.turretStabilizerEnabled;
        if (this.turretStabilizerEnabled) {
            this.syncStabilizedLookToLocalAim();
            this.resetStabilizedRenderView();
        } else {
            this.turretStabilization = false;
            this.playerLookingStabilized = null;
            this.resetStabilizedRenderView();
        }
        if (this.field_70170_p.field_72995_K && this.field_70153_n instanceof EntityPlayer) {
            ((EntityPlayer)this.field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Turret stabilizer " + (this.turretStabilizerEnabled ? "enabled" : "disabled")));
        }
    }

    public boolean needsClientTurretStabilizationUpdate() {
        return this.field_70170_p.field_72995_K && this.hasTurretStabilization();
    }

    public boolean isDecoupledStabilizedCameraActive() {
        if (!(this.field_70170_p != null && this.field_70170_p.field_72995_K && this.foundDriveable && this.driver && this.driveable instanceof EntityVehicle && this.seatInfo != null)) {
            return false;
        }
        EntityVehicle vehicle = (EntityVehicle)this.driveable;
        return vehicle.getVehicleType() != null && vehicle.getVehicleType().turretStabilization && this.turretStabilizerEnabled && !this.isOpticsModeActive() && FlansMod.proxy.getThirdPersonView() == 0 && FlansMod.proxy.mouseControlEnabled() && FlansMod.proxy.getThePlayer() != null && FlansMod.proxy.getThePlayer().field_70154_o == this;
    }

    private void initialiseStabilizedRenderView() {
        if (this.stabilizedRenderViewActive) {
            return;
        }
        if (this.playerLookingStabilized == null && this.driveable != null && this.driveable.axes != null && this.playerLooking != null) {
            this.playerLookingStabilized = this.createWorldLookFromLocalAim(this.playerLooking.getYaw(), this.playerLooking.getPitch(), null);
        }
        if (this.playerLookingStabilized == null) {
            return;
        }
        this.stabilizedRenderView = this.playerLookingStabilized.clone();
        this.stabilizedRenderViewActive = true;
    }

    public void captureStabilizedRenderMouse(int deltaX, int deltaY) {
        float newLocalPitch;
        if (!this.isDecoupledStabilizedCameraActive()) {
            this.resetStabilizedRenderView();
            return;
        }
        this.initialiseStabilizedRenderView();
        if (!this.stabilizedRenderViewActive) {
            return;
        }
        this.pendingStabilizedMouseX += deltaX;
        this.pendingStabilizedMouseY += deltaY;
        if (deltaX == 0 && deltaY == 0) {
            return;
        }
        Vector3f localLook = this.driveable.axes.findGlobalVectorLocally(this.stabilizedRenderView.getXAxis());
        float horizontalLength = (float)Math.sqrt(localLook.x * localLook.x + localLook.z * localLook.z);
        if (horizontalLength < 1.0E-4f) {
            return;
        }
        float localYaw = (float)Math.atan2(localLook.z, localLook.x) * 180.0f / 3.14159f;
        float localPitch = -((float)Math.atan2(localLook.y, horizontalLength)) * 180.0f / 3.14159f;
        float sensitivity = this.getZoomAdjustedMouseSensitivity();
        float newLocalYaw = this.clampSeatYaw(localYaw + (float)deltaX / 4.0f * sensitivity);
        RotatedAxes updatedWorldView = this.createWorldLookFromLocalAim(newLocalYaw, newLocalPitch = this.clampSeatPitch(localPitch - (float)deltaY / 4.0f * sensitivity), this.stabilizedRenderView);
        if (updatedWorldView != null) {
            this.stabilizedRenderView = updatedWorldView;
        }
    }

    public void flushStabilizedMouseToSimulation() {
        int deltaX = this.pendingStabilizedMouseX;
        int deltaY = this.pendingStabilizedMouseY;
        this.pendingStabilizedMouseX = 0;
        this.pendingStabilizedMouseY = 0;
        this.onMouseMoved(deltaX, deltaY);
        if (this.isDecoupledStabilizedCameraActive() && this.playerLookingStabilized != null) {
            if (!this.stabilizedRenderViewActive) {
                this.stabilizedRenderView = this.playerLookingStabilized.clone();
                this.stabilizedRenderViewActive = true;
            }
        } else {
            this.resetStabilizedRenderView();
        }
    }

    public RotatedAxes getStabilizedRenderView() {
        if (!this.isDecoupledStabilizedCameraActive()) {
            return null;
        }
        this.initialiseStabilizedRenderView();
        return this.stabilizedRenderView;
    }

    public void applyStabilizedRenderViewToPlayer() {
        RotatedAxes renderView = this.getStabilizedRenderView();
        EntityPlayer player = FlansMod.proxy.getThePlayer();
        if (renderView == null || player == null || player.field_70154_o != this) {
            return;
        }
        float renderYaw = -90.0f + renderView.getYaw();
        float renderPitch = renderView.getPitch();
        player.field_70177_z = renderYaw;
        player.field_70126_B = renderYaw;
        player.field_70125_A = renderPitch;
        player.field_70127_C = renderPitch;
        player.field_70759_as = renderYaw;
        player.field_70758_at = renderYaw;
    }

    public void resetStabilizedRenderView() {
        this.stabilizedRenderView = null;
        this.stabilizedRenderViewActive = false;
        this.pendingStabilizedMouseX = 0;
        this.pendingStabilizedMouseY = 0;
    }

    private void applyTurretStabilization() {
        boolean bl = this.turretStabilization = this.field_70170_p.field_72995_K ? this.hasTurretStabilization() : this.hasDriveableTurretStabilization();
        if (!this.turretStabilization) {
            this.playerLookingStabilized = null;
            this.resetStabilizedRiderPosition();
            return;
        }
        if (this.driveable == null || this.driveable.axes == null || this.playerLooking == null || this.seatInfo == null) {
            return;
        }
        if (this.playerLookingStabilized == null) {
            this.playerLookingStabilized = this.createWorldLookFromLocalAim(this.playerLooking.getYaw(), this.playerLooking.getPitch(), null);
        }
        Vector3f localLook = this.driveable.axes.findGlobalVectorLocally(this.playerLookingStabilized.getXAxis());
        float dxz = (float)Math.sqrt(localLook.x * localLook.x + localLook.z * localLook.z);
        if (dxz < 1.0E-4f) {
            return;
        }
        float rawYaw = (float)Math.atan2(localLook.z, localLook.x) * 180.0f / 3.14159f;
        float yaw = this.clampSeatYaw(rawYaw);
        float rawPitch = -((float)Math.atan2(localLook.y, dxz)) * 180.0f / 3.14159f;
        float pitch = rawPitch;
        if (pitch > -this.seatInfo.minPitch) {
            pitch = -this.seatInfo.minPitch;
        }
        if (pitch < -this.seatInfo.maxPitch) {
            pitch = -this.seatInfo.maxPitch;
        }
        if (Math.abs(this.wrapYaw(yaw - rawYaw)) > 0.001f || Math.abs(pitch - rawPitch) > 0.001f) {
            this.playerLookingStabilized = this.createWorldLookFromLocalAim(yaw, pitch, this.playerLookingStabilized);
        }
        this.playerLooking.setAngles(yaw, pitch, 0.0f);
    }

    public void syncStabilizedLookToLocalAim() {
        boolean bl = this.turretStabilization = this.field_70170_p.field_72995_K ? this.hasTurretStabilization() : this.hasDriveableTurretStabilization();
        if (this.turretStabilization && this.driveable != null && this.driveable.axes != null && this.playerLooking != null) {
            this.playerLookingStabilized = this.createWorldLookFromLocalAim(this.playerLooking.getYaw(), this.playerLooking.getPitch(), this.playerLookingStabilized);
        }
    }

    private void syncStabilizedLookAfterMouseInput() {
        if (!this.turretStabilization || this.driveable == null || this.driveable.axes == null || this.playerLooking == null) {
            return;
        }
        this.playerLookingStabilized = this.createWorldLookFromLocalAim(this.playerLooking.getYaw(), this.playerLooking.getPitch(), this.playerLookingStabilized);
    }

    private RotatedAxes createWorldLookFromLocalAim(float localYaw, float localPitch, RotatedAxes fallback) {
        if (this.driveable == null || this.driveable.axes == null) {
            return fallback;
        }
        Vector3f localLook = new RotatedAxes(localYaw, localPitch, 0.0f).getXAxis();
        Vector3f worldLook = this.driveable.axes.findLocalVectorGlobally(localLook);
        float horizontalLength = (float)Math.sqrt(worldLook.x * worldLook.x + worldLook.z * worldLook.z);
        if (horizontalLength < 1.0E-4f) {
            return fallback;
        }
        float worldYaw = (float)Math.atan2(worldLook.z, worldLook.x) * 180.0f / 3.14159f;
        float worldPitch = -((float)Math.atan2(worldLook.y, horizontalLength)) * 180.0f / 3.14159f;
        return new RotatedAxes(worldYaw, worldPitch, 0.0f);
    }

    private float clampSeatYaw(float yaw) {
        float otherYawDistFromRange;
        float otherYaw = yaw - 360.0f;
        if (yaw < 0.0f) {
            otherYaw = yaw + 360.0f;
        }
        if (yaw >= this.seatInfo.minYaw && yaw <= this.seatInfo.maxYaw || otherYaw >= this.seatInfo.minYaw && otherYaw <= this.seatInfo.maxYaw) {
            return yaw;
        }
        float yawDistFromRange = Math.min(Math.abs(yaw - this.seatInfo.minYaw), Math.abs(yaw - this.seatInfo.maxYaw));
        if (yawDistFromRange <= (otherYawDistFromRange = Math.min(Math.abs(otherYaw - this.seatInfo.minYaw), Math.abs(otherYaw - this.seatInfo.maxYaw)))) {
            if (yaw > this.seatInfo.maxYaw) {
                return this.seatInfo.maxYaw;
            }
            if (yaw < this.seatInfo.minYaw) {
                return this.seatInfo.minYaw;
            }
            return yaw;
        }
        if (otherYaw > this.seatInfo.maxYaw) {
            otherYaw = this.seatInfo.maxYaw;
        }
        if (otherYaw < this.seatInfo.minYaw) {
            otherYaw = this.seatInfo.minYaw;
        }
        return yaw < 0.0f ? otherYaw - 360.0f : otherYaw + 360.0f;
    }

    private float clampSeatPitch(float pitch) {
        if (pitch > -this.seatInfo.minPitch) {
            return -this.seatInfo.minPitch;
        }
        if (pitch < -this.seatInfo.maxPitch) {
            return -this.seatInfo.maxPitch;
        }
        return pitch;
    }

    private Vector3f getSeatRelativePosition() {
        EntitySeat turretSeat;
        Vector3f localPosition = new Vector3f((float)this.seatInfo.x / 16.0f, (float)this.seatInfo.y / 16.0f, (float)this.seatInfo.z / 16.0f);
        EntitySeat entitySeat = turretSeat = this.driveable == null || this.driveable.seats == null ? null : this.driveable.seats[0];
        if (turretSeat == null || turretSeat.looking == null) {
            return this.driveable.axes.findLocalVectorGlobally(localPosition);
        }
        boolean barrelSeat = turretSeat.seatInfo.part == EnumDriveablePart.barrel;
        RotatedAxes localOffsetAxes = new RotatedAxes(turretSeat.looking.getYaw(), barrelSeat ? turretSeat.looking.getPitch() : 0.0f, 0.0f);
        Vector3f rotatedOffset = localOffsetAxes.findLocalVectorGlobally(this.seatInfo.rotatedOffset);
        Vector3f.add(localPosition, new Vector3f(rotatedOffset.x, barrelSeat ? rotatedOffset.y : 0.0f, rotatedOffset.z), localPosition);
        return this.driveable.axes.findLocalVectorGlobally(localPosition);
    }

    private float getAimDeadzone(float aimingSpeed) {
        return Math.max(0.001f, aimingSpeed / 200.0f);
    }

    private boolean isYawSettledForPitch(float yawToMove) {
        return Math.abs(yawToMove) < 0.25f;
    }

    private boolean shouldUseStabilizedRiderPosition() {
        return false;
    }

    private RotatedAxes getFiringLookAxes() {
        if (this.isHeliStabilizerOn()) {
            return this.driveable.axes.findLocalAxesGlobally(this.looking);
        }
        if (this.fcsBarrelActive) {
            return this.driveable.axes.findLocalAxesGlobally(new RotatedAxes(this.looking.getYaw(), this.getFcsAdjustedTargetPitch(this.playerLooking.getPitch()), 0.0f));
        }
        if (this.hasDriveableTurretStabilization()) {
            return this.driveable.axes.findLocalAxesGlobally(this.playerLooking);
        }
        return this.driveable.axes.findLocalAxesGlobally(this.looking);
    }

    private void detachSharedDriverLook() {
        if (this.driveable == null || this.driveable.seats == null || this.driveable.seats.length == 0 || this.driveable.seats[0] == null) {
            return;
        }
        EntitySeat driverSeat = this.driveable.seats[0];
        if (this == driverSeat) {
            return;
        }
        if (this.playerLooking != null && this.playerLooking == driverSeat.playerLooking) {
            this.playerLooking = this.playerLooking.clone();
        }
        if (this.prevPlayerLooking != null && this.prevPlayerLooking == driverSeat.prevPlayerLooking) {
            this.prevPlayerLooking = this.prevPlayerLooking.clone();
        }
        if (this.looking != null && this.looking == driverSeat.looking) {
            this.looking = this.looking.clone();
        }
        if (this.prevLooking != null && this.prevLooking == driverSeat.prevLooking) {
            this.prevLooking = this.prevLooking.clone();
        }
    }

    private void syncEmptyCentralControlSeat() {
        if (this.field_70170_p.field_72995_K || this.driveable == null) {
            return;
        }
        if (Math.abs(this.looking.getYaw() - this.prevLooking.getYaw()) < 0.01f && Math.abs(this.looking.getPitch() - this.prevLooking.getPitch()) < 0.01f) {
            return;
        }
        FlansMod.getPacketHandler().sendToAllAround(new PacketSeatUpdates(this), this.driveable.field_70165_t, this.driveable.field_70163_u, this.driveable.field_70161_v, FlansMod.driveableUpdateRange, this.driveable.field_71093_bK);
    }

    public boolean isHeliStabilizerOn() {
        return this.seatInfo != null && this.seatInfo.hasHeliStabilizer && this.isHeliStabilizerEnabled && (!this.driver || this.isOpticsModeActive());
    }

    public void toggleHeliStabilizer() {
        if (this.seatInfo == null || !this.seatInfo.hasHeliStabilizer || this.driver && !this.isOpticsModeActive()) {
            return;
        }
        if (this.heliStabilizerToggleCooldown > 0) {
            return;
        }
        this.heliStabilizerToggleCooldown = 8;
        this.isHeliStabilizerEnabled = !this.isHeliStabilizerEnabled;
        this.clearHeliStabilizerDirection();
        if (this.isHeliStabilizerEnabled) {
            this.initialiseHeliStabilizerDirection();
        }
        if (this.field_70170_p.field_72995_K && this.field_70153_n instanceof EntityPlayer) {
            ((EntityPlayer)this.field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Sight stabilizer " + (this.isHeliStabilizerEnabled ? "enabled" : "disabled")));
        }
    }

    private boolean isHeliStabilizerActive() {
        return this.isHeliStabilizerOn() && this.heliStabPoint != null;
    }

    private float getCurrentPassengerZoom() {
        if (this.seatInfo == null) {
            return 1.0f;
        }
        if (this.seatInfo.getGunsightCount() > 0) {
            return Math.max(1.0f, this.seatInfo.getGunsightZoom(this.currentGunsight));
        }
        return Math.max(1.0f, this.seatInfo.passengerZoom);
    }

    private float getCurrentAimZoom() {
        if (this.driveable == null || !this.driveable.aiming) {
            return 1.0f;
        }
        if (!this.driver || this.isOpticsModeActive()) {
            return this.getCurrentPassengerZoom();
        }
        DriveableType type = this.driveable.getDriveableType();
        return type == null ? 1.0f : Math.max(1.0f, type.getGunsightZoom(this.driveable.currentGunsight));
    }

    private float getZoomAdjustedMouseSensitivity() {
        return FlansMod.proxy.getMouseSensitivity() / this.getCurrentAimZoom();
    }

    private Vec3 getHeliStabEyePosition() {
        if (this.shouldForcePassengerOptics() && this.driveable != null) {
            Vector3f offset = this.getSeatOpticsCameraPosition();
            return Vec3.func_72443_a((double)(this.driveable.field_70165_t + (double)offset.x), (double)(this.driveable.field_70163_u + (double)offset.y), (double)(this.driveable.field_70161_v + (double)offset.z));
        }
        return Vec3.func_72443_a((double)this.field_70165_t, (double)(this.field_70163_u + (double)this.func_70047_e()), (double)this.field_70161_v);
    }

    private void setHeliStabilizerPointFromCurrentView() {
        if (!this.field_70170_p.field_72995_K || !this.isHeliStabilizerOn() || this.driveable == null || this.driveable.axes == null || this.playerLooking == null) {
            return;
        }
        Vec3 eyePos = this.getHeliStabEyePosition();
        Vector3f forward = this.driveable.axes.findLocalAxesGlobally(this.playerLooking).getXAxis();
        Vec3 lookVec = Vec3.func_72443_a((double)forward.x, (double)forward.y, (double)forward.z).func_72432_b();
        if (Double.isNaN(lookVec.field_72450_a) || Double.isNaN(lookVec.field_72448_b) || Double.isNaN(lookVec.field_72449_c)) {
            return;
        }
        this.heliStabPoint = EntitySeat.rayTraceWorld(eyePos, lookVec, 500.0, this.field_70170_p);
    }

    public void clearHeliStabilizerDirection() {
        this.heliStabPoint = null;
    }

    private void releasePilotOpticsStabilizer(boolean restoreCamera) {
        this.isHeliStabilizerEnabled = false;
        this.clearHeliStabilizerDirection();
        this.playerLookingStabilized = null;
        if (restoreCamera && this.pilotPreOpticsLook != null) {
            this.playerLooking = this.pilotPreOpticsLook.clone();
            this.prevPlayerLooking = this.playerLooking.clone();
        }
        this.pilotPreOpticsLook = null;
    }

    private void enterPilotOpticsMouseMode() {
        if (!this.pilotMouseControlSaved) {
            this.pilotPreOpticsMouseControl = FlansMod.proxy.mouseControlEnabled();
            this.pilotMouseControlSaved = true;
        }
        FlansMod.proxy.setMouseControlEnabled(true);
    }

    private void restorePilotOpticsMouseMode() {
        if (!this.pilotMouseControlSaved) {
            return;
        }
        FlansMod.proxy.setMouseControlEnabled(this.pilotPreOpticsMouseControl);
        this.pilotMouseControlSaved = false;
    }

    private void initialiseHeliStabilizerDirection() {
        if (this.driveable == null || this.driveable.axes == null || this.playerLooking == null) {
            return;
        }
        this.setHeliStabilizerPointFromCurrentView();
    }

    private boolean applyHeliStabilizerDirection() {
        if (!this.field_70170_p.field_72995_K || !this.isHeliStabilizerOn() || this.driveable == null || this.driveable.axes == null || this.heliStabPoint == null) {
            return false;
        }
        Vec3 eyePos = this.getHeliStabEyePosition();
        Vec3 dirGlobal = Vec3.func_72443_a((double)(this.heliStabPoint.field_72450_a - eyePos.field_72450_a), (double)(this.heliStabPoint.field_72448_b - eyePos.field_72448_b), (double)(this.heliStabPoint.field_72449_c - eyePos.field_72449_c)).func_72432_b();
        if (Double.isNaN(dirGlobal.field_72450_a) || Double.isNaN(dirGlobal.field_72448_b) || Double.isNaN(dirGlobal.field_72449_c)) {
            return false;
        }
        Vector3f localLook = this.driveable.axes.findGlobalVectorLocally(new Vector3f((float)dirGlobal.field_72450_a, (float)dirGlobal.field_72448_b, (float)dirGlobal.field_72449_c)).normalise(null);
        float dxz = (float)Math.sqrt(localLook.x * localLook.x + localLook.z * localLook.z);
        float yaw = dxz < 0.001f ? this.playerLooking.getYaw() : (float)Math.toDegrees(Math.atan2(localLook.z, localLook.x));
        float clampedYaw = this.clampSeatYaw(yaw);
        float pitch = -((float)Math.toDegrees(Math.atan2(localLook.y, dxz)));
        float clampedPitch = this.clampSeatPitch(pitch);
        if (Float.isNaN(clampedYaw) || Float.isInfinite(clampedYaw) || Float.isNaN(clampedPitch) || Float.isInfinite(clampedPitch)) {
            this.clearHeliStabilizerDirection();
            return false;
        }
        this.playerLooking.setAngles(clampedYaw, clampedPitch, 0.0f);
        this.looking.setAngles(clampedYaw, clampedPitch, 0.0f);
        return true;
    }

    private RotatedAxes getViewGlobalLookAxes() {
        if (this.turretStabilization && this.playerLookingStabilized != null) {
            return this.playerLookingStabilized;
        }
        if (this.isHeliStabilizerActive()) {
            return this.driveable.axes.findLocalAxesGlobally(this.playerLooking);
        }
        return this.driveable.axes.findLocalAxesGlobally(this.playerLooking);
    }

    public Vector3f getGuidanceLookVector() {
        return this.getViewGlobalLookAxes().getXAxis();
    }

    public Vector3f getRangefinderLookVector() {
        RotatedAxes renderView = this.getStabilizedRenderView();
        return renderView == null ? this.getGuidanceLookVector() : renderView.getXAxis();
    }

    private static Vec3 rayTraceWorld(Vec3 start, Vec3 direction, double maxDistance, World world) {
        Vec3 end = start.func_72441_c(direction.field_72450_a * maxDistance, direction.field_72448_b * maxDistance, direction.field_72449_c * maxDistance);
        MovingObjectPosition mop = world.func_72901_a(start, end, true);
        return mop != null && mop.field_72307_f != null ? mop.field_72307_f : end;
    }

    private float getSmoothAimStep(float angleToMove, float aimingSpeed) {
        float smoothStep;
        if (Math.abs(angleToMove) < 0.001f) {
            return angleToMove;
        }
        float maxStep = Math.max(0.05f, aimingSpeed);
        if (this.getCurrentAimZoom() > 1.0f && Math.abs(angleToMove) < 2.0f) {
            maxStep = Math.max(0.005f, maxStep * 0.1f);
        }
        if ((smoothStep = angleToMove * 0.5f) > maxStep) {
            return maxStep;
        }
        if (smoothStep < -maxStep) {
            return -maxStep;
        }
        return smoothStep;
    }

    private void resetRenderLooking() {
        this.renderLooking = this.looking.clone();
        this.prevRenderLooking = this.looking.clone();
    }

    private void updateRenderLooking() {
        if (!this.field_70170_p.field_72995_K) {
            return;
        }
        if (!Float.isNaN(this.debugPreviousActualYaw)) {
            this.debugActualYawStep = this.wrapYaw(this.looking.getYaw() - this.debugPreviousActualYaw);
        }
        this.debugPreviousActualYaw = this.looking.getYaw();
        this.prevRenderLooking = this.renderLooking.clone();
        this.renderLooking = this.looking.clone();
        this.debugRenderYawStep = this.wrapYaw(this.renderLooking.getYaw() - this.prevRenderLooking.getYaw());
    }

    private float wrapYaw(float yaw) {
        while (yaw > 180.0f) {
            yaw -= 360.0f;
        }
        while (yaw <= -180.0f) {
            yaw += 360.0f;
        }
        return yaw;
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

    public float getTurretTargetYaw() {
        return this.playerLooking == null ? 0.0f : this.playerLooking.getYaw();
    }

    public float getTurretYawError() {
        return this.playerLooking == null || this.looking == null ? 0.0f : this.wrapYaw(this.playerLooking.getYaw() - this.looking.getYaw());
    }

    public float getTurretActualYawStep() {
        return this.debugActualYawStep;
    }

    public float getTurretRenderYawStep() {
        return this.debugRenderYawStep;
    }

    public float getRenderTurretYaw(float partialTicks) {
        float yawDelta;
        for (yawDelta = this.looking.getYaw() - this.prevLooking.getYaw(); yawDelta > 180.0f; yawDelta -= 360.0f) {
        }
        while (yawDelta <= -180.0f) {
            yawDelta += 360.0f;
        }
        return this.prevLooking.getYaw() + yawDelta * partialTicks;
    }

    public float getRenderTurretPitch(float partialTicks) {
        return this.prevLooking.getPitch() + (this.looking.getPitch() - this.prevLooking.getPitch()) * partialTicks;
    }

    public void setFcsBarrelPitchOffset(float pitchOffset) {
        this.fcsBarrelActive = true;
        this.fcsBarrelPitchOffset = pitchOffset;
    }

    public void clearFcsBarrelPitchOffset() {
        this.fcsBarrelActive = false;
        this.fcsBarrelPitchOffset = 0.0f;
    }

    private float getFcsAdjustedTargetPitch(float targetPitch) {
        return this.fcsBarrelActive ? targetPitch + this.fcsBarrelPitchOffset : targetPitch;
    }

    public float getFcsBarrelTargetPitch() {
        if (this.playerLooking == null || this.seatInfo == null) {
            return this.looking == null ? 0.0f : this.looking.getPitch();
        }
        float targetPitch = this.getFcsAdjustedTargetPitch(this.playerLooking.getPitch());
        if (targetPitch > -this.seatInfo.minPitch) {
            targetPitch = -this.seatInfo.minPitch;
        }
        if (targetPitch < -this.seatInfo.maxPitch) {
            targetPitch = -this.seatInfo.maxPitch;
        }
        return targetPitch;
    }

    public boolean applyFcsBarrelAim() {
        float pitchToMove;
        if (!this.fcsBarrelActive || this.driveable == null || this.seatInfo == null || this.driveable.disabled) {
            return false;
        }
        float targetPitch = this.getFcsBarrelTargetPitch();
        for (pitchToMove = targetPitch - this.looking.getPitch(); pitchToMove > 180.0f; pitchToMove -= 360.0f) {
        }
        while (pitchToMove <= -180.0f) {
            pitchToMove += 360.0f;
        }
        float newPitch = this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y);
        if (Math.abs(newPitch - this.looking.getPitch()) < 0.001f) {
            this.playPitchSound = false;
            return false;
        }
        this.prevLooking = this.looking.clone();
        this.looking.setAngles(this.looking.getYaw(), newPitch, 0.0f);
        this.playPitchSound = this.seatInfo.traverseSounds;
        return true;
    }

    private void resetStabilizedRiderPosition() {
        this.stabilizedRiderPositionActive = false;
    }

    private boolean updateStabilizedRiderPosition() {
        if (!this.shouldUseStabilizedRiderPosition()) {
            this.resetStabilizedRiderPosition();
            return false;
        }
        double prevStabilizedX = this.stabilizedRiderX;
        double prevStabilizedY = this.stabilizedRiderY;
        double prevStabilizedZ = this.stabilizedRiderZ;
        if (!this.stabilizedRiderPositionActive) {
            this.stabilizedRiderX = prevStabilizedX = this.playerPosX;
            this.stabilizedRiderY = prevStabilizedY = this.playerPosY;
            this.stabilizedRiderZ = prevStabilizedZ = this.playerPosZ;
            this.stabilizedRiderPositionActive = true;
        } else {
            this.stabilizedRiderX = Math.abs(this.playerPosX - this.stabilizedRiderX) > 2.5 ? this.playerPosX : (this.stabilizedRiderX += (this.playerPosX - this.stabilizedRiderX) * 0.35);
            this.stabilizedRiderY = Math.abs(this.playerPosY - this.stabilizedRiderY) > 1.25 ? this.playerPosY : (this.stabilizedRiderY += (this.playerPosY - this.stabilizedRiderY) * 0.16);
            this.stabilizedRiderZ = Math.abs(this.playerPosZ - this.stabilizedRiderZ) > 2.5 ? this.playerPosZ : (this.stabilizedRiderZ += (this.playerPosZ - this.stabilizedRiderZ) * 0.35);
        }
        this.field_70153_n.field_70142_S = this.field_70153_n.field_70169_q = prevStabilizedX;
        this.field_70153_n.field_70137_T = this.field_70153_n.field_70167_r = prevStabilizedY;
        this.field_70153_n.field_70136_U = this.field_70153_n.field_70166_s = prevStabilizedZ;
        this.field_70153_n.func_70107_b(this.stabilizedRiderX, this.stabilizedRiderY, this.stabilizedRiderZ);
        if (this.isHeliStabilizerActive()) {
            this.field_70153_n.field_70142_S = this.field_70153_n.field_70169_q = this.stabilizedRiderX;
            this.field_70153_n.field_70137_T = this.field_70153_n.field_70167_r = this.stabilizedRiderY;
            this.field_70153_n.field_70136_U = this.field_70153_n.field_70166_s = this.stabilizedRiderZ;
        }
        return true;
    }

    private void updateStabilizedPlayerRotation() {
        if (!this.field_70170_p.field_72995_K || this.driveable == null || this.playerLooking == null || !this.turretStabilization) {
            return;
        }
        this.applyTurretStabilization();
        RotatedAxes globalLookAxes = this.getViewGlobalLookAxes();
        this.playerYaw = -90.0f + globalLookAxes.getYaw();
        this.playerPitch = globalLookAxes.getPitch();
        this.playerRoll = 0.0f;
    }

    private boolean hasPassengerScope() {
        return this.canUseSeatOptics() && this.driveable != null && this.driveable.getDriveableType() != null && (this.seatInfo.hasScope || this.seatInfo.heliGuiSeat || this.seatInfo.getGunsightCount() > 0);
    }

    private boolean canUseSeatOptics() {
        return this.seatInfo != null && (!this.driver || this.seatInfo.opticsModeSeat);
    }

    private boolean shouldForcePassengerOptics() {
        return this.seatInfo != null && (this.seatInfo.heliGuiSeat || this.seatInfo.autoScope || this.seatInfo.opticsModeSeat && this.passengerOpticsActive);
    }

    public boolean isOpticsModeActive() {
        return this.seatInfo != null && this.seatInfo.opticsModeSeat && this.passengerOpticsActive;
    }

    public boolean isThermalOpticsActive() {
        return this.driveable != null && this.seatInfo != null && this.shouldForcePassengerOptics() && this.isPassengerThermalGunsight(this.driveable.getDriveableType(), this.currentGunsight);
    }

    private boolean shouldHidePassengerForOptics() {
        if (this.seatInfo != null && this.seatInfo.invisiblePassenger) {
            return true;
        }
        if (!this.driver || this.driveable == null || this.driveable.getDriveableType() == null) {
            return false;
        }
        DriveableType type = this.driveable.getDriveableType();
        if (type.setPlayerInvisible) {
            return true;
        }
        if (this.driveable instanceof EntityVehicle) {
            EntityVehicle vehicle = (EntityVehicle)this.driveable;
            if (type.setPlayerInvisibleDoorOpen && vehicle.varDoor) {
                return true;
            }
            if (type.setPlayerInvisibleDoorClose && !vehicle.varDoor) {
                return true;
            }
        }
        return false;
    }

    private void refreshClientRiderVisibility() {
        if (!this.field_70170_p.field_72995_K) {
            return;
        }
        if (this.lastRiddenByEntity instanceof EntityPlayer && this.lastRiddenByEntity != this.field_70153_n) {
            boolean hiddenByAnotherSeat;
            EntityPlayer previousRider = (EntityPlayer)this.lastRiddenByEntity;
            boolean bl = hiddenByAnotherSeat = previousRider.field_70154_o instanceof EntitySeat && ((EntitySeat)previousRider.field_70154_o).shouldHidePassengerForOptics();
            if (!hiddenByAnotherSeat) {
                previousRider.func_82142_c(false);
            }
        }
        if (this.field_70153_n instanceof EntityPlayer) {
            this.field_70153_n.func_82142_c(this.shouldHidePassengerForOptics());
        }
    }

    @SideOnly(value=Side.CLIENT)
    private void recordDriveableLookupFailureClient() {
        EntityPlayer localPlayer;
        boolean localRider;
        if (this.timeLimitDriveableNull < 600) {
            ++this.timeLimitDriveableNull;
        }
        boolean bl = localRider = (localPlayer = FlansMod.proxy.getThePlayer()) != null && (this.field_70153_n == localPlayer || localPlayer.field_70154_o == this);
        if (localRider && this.driveableID >= 0 && (this.timeLimitDriveableNull == 1 || this.timeLimitDriveableNull % 40 == 0)) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableResyncRequest(this.func_145782_y(), this.driveableID));
        }
        if (localRider && this.timeLimitDriveableNull >= 600 && !this.driveableRecoveryReportSent) {
            this.driveableRecoveryReportSent = true;
            FlansMod.log("CLIENT could not reconnect seat to driveable after 30 seconds. seat=" + this.func_145782_y() + " driveable=" + this.driveableID);
            FlansMod.getPacketHandler().sendToServer(new PacketSeatKickDetected(this.func_145782_y(), this.driveableID));
        }
    }

    @SideOnly(value=Side.CLIENT)
    private boolean resolveDriveableClient() {
        boolean recoveredAfterLookupFailure = this.timeLimitDriveableNull > 0;
        Entity parent = this.field_70170_p.func_73045_a(this.driveableID);
        if (!(parent instanceof EntityDriveable) && this.timeLimitDriveableNull % 20 == 0) {
            double rangeSq = 62500.0;
            for (Object loaded : this.field_70170_p.field_72996_f) {
                double dz;
                double dy;
                double dx;
                EntityDriveable candidate;
                if (!(loaded instanceof EntityDriveable) || (candidate = (EntityDriveable)loaded) == null || candidate.field_70128_L || candidate.func_145782_y() != this.driveableID || !((dx = candidate.field_70165_t - this.field_70165_t) * dx + (dy = candidate.field_70163_u - this.field_70163_u) * dy + (dz = candidate.field_70161_v - this.field_70161_v) * dz <= rangeSq)) continue;
                parent = candidate;
                break;
            }
        }
        if (!(parent instanceof EntityDriveable) || parent.field_70128_L) {
            this.driveable = null;
            this.foundDriveable = false;
            this.recordDriveableLookupFailureClient();
            return false;
        }
        EntityDriveable parentDriveable = (EntityDriveable)parent;
        DriveableType parentType = parentDriveable.getDriveableType();
        if (parentType == null || parentType.seats == null || parentDriveable.seats == null || this.seatID < 0 || this.seatID >= parentType.seats.length || this.seatID >= parentDriveable.seats.length) {
            this.driveable = null;
            this.foundDriveable = false;
            this.recordDriveableLookupFailureClient();
            return false;
        }
        boolean needsBinding = !this.foundDriveable || this.driveable != parentDriveable;
        this.driveable = parentDriveable;
        if (needsBinding) {
            if (this.driveable.seats != null && this.seatID < this.driveable.seats.length) {
                this.driveable.seats[this.seatID] = this;
            }
            this.seatInfo = parentType.seats[this.seatID];
            if (this.seatInfo == null) {
                this.driveable = null;
                this.foundDriveable = false;
                this.recordDriveableLookupFailureClient();
                return false;
            }
            if (!this.clientDriveableWasBound) {
                this.looking.setAngles((this.seatInfo.minYaw + this.seatInfo.maxYaw) / 2.0f, 0.0f, 0.0f);
                this.playerLooking.setAngles((this.seatInfo.minYaw + this.seatInfo.maxYaw) / 2.0f, 0.0f, 0.0f);
            }
            this.prevLooking = this.looking.clone();
            this.prevPlayerLooking = this.playerLooking.clone();
            this.resetRenderLooking();
            this.prevPlayerPosX = this.field_70165_t = this.driveable.field_70165_t;
            this.playerPosX = this.field_70165_t;
            this.prevPlayerPosY = this.field_70163_u = this.driveable.field_70163_u;
            this.playerPosY = this.field_70163_u;
            this.prevPlayerPosZ = this.field_70161_v = this.driveable.field_70161_v;
            this.playerPosZ = this.field_70161_v;
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
        this.foundDriveable = true;
        this.clientDriveableWasBound = true;
        EntityPlayer localPlayer = FlansMod.proxy.getThePlayer();
        if (recoveredAfterLookupFailure && this.driver && localPlayer != null && localPlayer.field_70154_o == this) {
            this.field_70153_n = localPlayer;
            if (this.driveable instanceof EntityPlane) {
                ((EntityPlane)this.driveable).restoreFlightAfterSeatRecovery();
            }
            FlansMod.getPacketHandler().sendToServer(new PacketSeatMountConfirm(this.func_145782_y(), this.driveableID));
            FlansMod.log("CLIENT restored pilot seat parent. seat=" + this.func_145782_y() + " driveable=" + this.driveableID + " missingTicks=" + this.timeLimitDriveableNull);
        }
        this.timeLimitDriveableNull = 0;
        this.driveableRecoveryReportSent = false;
        return true;
    }

    private Vector3f getSeatOpticsCameraLocalPosition() {
        return this.seatInfo.hasOpticsCamera ? new Vector3f(this.seatInfo.opticsCameraOffset) : new Vector3f((float)this.seatInfo.x / 16.0f, (float)this.seatInfo.y / 16.0f, (float)this.seatInfo.z / 16.0f);
    }

    private Vector3f getSeatOpticsCameraPosition() {
        return this.driveable.axes.findLocalVectorGlobally(this.getSeatOpticsCameraLocalPosition());
    }

    private RotatedAxes getRenderBodyAxes(float frame) {
        RotatedAxes previous = this.driveable.prevAxes == null ? this.driveable.axes : this.driveable.prevAxes;
        return new RotatedAxes(this.interpolateAngle(previous.getYaw(), this.driveable.axes.getYaw(), frame), this.interpolateAngle(previous.getPitch(), this.driveable.axes.getPitch(), frame), this.interpolateAngle(previous.getRoll(), this.driveable.axes.getRoll(), frame));
    }

    @SideOnly(value=Side.CLIENT)
    public void captureOpticsRenderMouse(int deltaX, int deltaY, float partialTicks) {
        if (!this.isOpticsCameraActive() || this.playerLooking == null || deltaX == 0 && deltaY == 0) {
            return;
        }
        this.passiveAPSAimActive = false;
        float frame = Math.max(0.0f, Math.min(1.0f, partialTicks));
        RotatedAxes body = this.getRenderBodyAxes(frame);
        Vector3f offset = body.findLocalVectorGlobally(this.getSeatOpticsCameraLocalPosition());
        Vec3 eye = Vec3.func_72443_a((double)(this.driveable.field_70169_q + (this.driveable.field_70165_t - this.driveable.field_70169_q) * (double)frame + (double)offset.x), (double)(this.driveable.field_70167_r + (this.driveable.field_70163_u - this.driveable.field_70167_r) * (double)frame + (double)offset.y), (double)(this.driveable.field_70166_s + (this.driveable.field_70161_v - this.driveable.field_70166_s) * (double)frame + (double)offset.z));
        float yaw = this.playerLooking.getYaw();
        float pitch = this.playerLooking.getPitch();
        if (this.isHeliStabilizerActive()) {
            Vector3f local = body.findGlobalVectorLocally(new Vector3f((float)(this.heliStabPoint.field_72450_a - eye.field_72450_a), (float)(this.heliStabPoint.field_72448_b - eye.field_72448_b), (float)(this.heliStabPoint.field_72449_c - eye.field_72449_c)));
            float horizontal = (float)Math.sqrt(local.x * local.x + local.z * local.z);
            if (horizontal > 1.0E-4f) {
                yaw = (float)Math.toDegrees(Math.atan2(local.z, local.x));
            }
            pitch = -((float)Math.toDegrees(Math.atan2(local.y, horizontal)));
        }
        float sensitivity = this.getZoomAdjustedMouseSensitivity();
        yaw = this.clampSeatYaw(yaw + (float)deltaX / 4.0f * sensitivity);
        pitch = this.clampSeatPitch(pitch - (float)deltaY / 4.0f * sensitivity);
        this.playerLooking.setAngles(yaw, pitch, 0.0f);
        if (this.isHeliStabilizerOn()) {
            Vector3f direction = body.findLocalAxesGlobally(this.playerLooking).getXAxis();
            this.heliStabPoint = EntitySeat.rayTraceWorld(eye, Vec3.func_72443_a((double)direction.x, (double)direction.y, (double)direction.z), 500.0, this.field_70170_p);
        }
    }

    private void updateSeatOpticsCamera() {
        if (!this.field_70170_p.field_72995_K || this.driveable == null || this.driveable.camera == null || this.seatInfo == null || !this.shouldForcePassengerOptics()) {
            return;
        }
        Vector3f cameraPosition = this.getSeatOpticsCameraPosition();
        double targetX = this.driveable.field_70165_t + (double)cameraPosition.x;
        double targetY = this.driveable.field_70163_u + (double)cameraPosition.y;
        double targetZ = this.driveable.field_70161_v + (double)cameraPosition.z;
        if (Math.abs(this.driveable.camera.field_70165_t - targetX) > 1.0E-4 || Math.abs(this.driveable.camera.field_70163_u - targetY) > 1.0E-4 || Math.abs(this.driveable.camera.field_70161_v - targetZ) > 1.0E-4) {
            this.driveable.camera.field_70169_q = this.driveable.camera.field_70165_t;
            this.driveable.camera.field_70167_r = this.driveable.camera.field_70163_u;
            this.driveable.camera.field_70166_s = this.driveable.camera.field_70161_v;
            this.driveable.camera.func_70107_b(targetX, targetY, targetZ);
        }
        if (Math.abs(this.driveable.camera.field_70177_z - this.playerYaw) > 0.001f || Math.abs(this.driveable.camera.field_70125_A - this.playerPitch) > 0.001f) {
            this.driveable.camera.field_70177_z = this.playerYaw;
            this.driveable.camera.field_70125_A = this.playerPitch;
            this.driveable.camera.field_70126_B = this.prevPlayerYaw;
            this.driveable.camera.field_70127_C = this.prevPlayerPitch;
        }
    }

    @SideOnly(value=Side.CLIENT)
    public boolean updateOpticsCameraRenderPose(float partialTicks) {
        RotatedAxes currentAim;
        if (!this.isOpticsCameraActive()) {
            return false;
        }
        float frame = Math.max(0.0f, Math.min(1.0f, partialTicks));
        RotatedAxes renderBodyAxes = this.getRenderBodyAxes(frame);
        Vector3f cameraPosition = renderBodyAxes.findLocalVectorGlobally(this.getSeatOpticsCameraLocalPosition());
        double targetX = this.driveable.field_70169_q + (this.driveable.field_70165_t - this.driveable.field_70169_q) * (double)frame + (double)cameraPosition.x;
        double targetY = this.driveable.field_70167_r + (this.driveable.field_70163_u - this.driveable.field_70167_r) * (double)frame + (double)cameraPosition.y;
        double targetZ = this.driveable.field_70166_s + (this.driveable.field_70161_v - this.driveable.field_70166_s) * (double)frame + (double)cameraPosition.z;
        this.driveable.camera.func_70107_b(targetX, targetY, targetZ);
        this.driveable.camera.field_70142_S = this.driveable.camera.field_70169_q = targetX;
        this.driveable.camera.field_70137_T = this.driveable.camera.field_70167_r = targetY;
        this.driveable.camera.field_70136_U = this.driveable.camera.field_70166_s = targetZ;
        if (this.isHeliStabilizerActive()) {
            double dx = this.heliStabPoint.field_72450_a - targetX;
            double dy = this.heliStabPoint.field_72448_b - targetY;
            double dz = this.heliStabPoint.field_72449_c - targetZ;
            double horizontal = Math.sqrt(dx * dx + dz * dz);
            if (horizontal > 1.0E-4) {
                float yaw = -90.0f + (float)Math.toDegrees(Math.atan2(dz, dx));
                float pitch = -((float)Math.toDegrees(Math.atan2(dy, horizontal)));
                this.driveable.camera.field_70177_z = this.driveable.camera.field_70126_B = yaw;
                this.driveable.camera.field_70125_A = this.driveable.camera.field_70127_C = pitch;
                return true;
            }
        }
        RotatedAxes previousAim = this.prevPlayerLooking == null ? this.playerLooking : this.prevPlayerLooking;
        RotatedAxes rotatedAxes = currentAim = this.playerLooking == null ? previousAim : this.playerLooking;
        if (previousAim != null && currentAim != null) {
            RotatedAxes renderAim = currentAim;
            RotatedAxes globalLookAxes = renderBodyAxes.findLocalAxesGlobally(renderAim);
            this.driveable.camera.field_70177_z = this.driveable.camera.field_70126_B = -90.0f + globalLookAxes.getYaw();
            this.driveable.camera.field_70125_A = this.driveable.camera.field_70127_C = globalLookAxes.getPitch();
        } else {
            this.driveable.camera.field_70177_z = this.driveable.camera.field_70126_B = this.interpolateAngle(this.prevPlayerYaw, this.playerYaw, frame);
            this.driveable.camera.field_70125_A = this.driveable.camera.field_70127_C = this.prevPlayerPitch + (this.playerPitch - this.prevPlayerPitch) * frame;
        }
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean isOpticsCameraActive() {
        EntityPlayer localPlayer = FlansMod.proxy.getThePlayer();
        boolean localRider = localPlayer != null && (this.field_70153_n == localPlayer || localPlayer.field_70154_o == this);
        return this.field_70170_p != null && this.field_70170_p.field_72995_K && localRider && this.driveable != null && this.driveable.camera != null && this.seatInfo != null && this.shouldForcePassengerOptics();
    }

    @SideOnly(value=Side.CLIENT)
    public boolean updateOpticsCameraPose() {
        if (!this.isOpticsCameraActive()) {
            return false;
        }
        this.updateSeatOpticsCamera();
        return true;
    }

    private int getPassengerGunsightCount(DriveableType type) {
        return this.seatInfo.getGunsightCount();
    }

    private boolean isPassengerThermalGunsight(DriveableType type, int sight) {
        return this.seatInfo.isThermalGunsight(sight);
    }

    private boolean handlePassengerScopeKey(int key) {
        if (!this.hasPassengerScope()) {
            return false;
        }
        DriveableType type = this.driveable.getDriveableType();
        if (this.shouldForcePassengerOptics()) {
            this.driveable.aiming = true;
        }
        if (key == 5) {
            if (this.seatInfo.opticsModeSeat) {
                if (this.passengerOpticsToggleCooldown <= 0) {
                    boolean wasActive = this.passengerOpticsActive;
                    if (this.driver && !wasActive) {
                        this.pilotPreOpticsLook = this.playerLooking == null ? null : this.playerLooking.clone();
                    }
                    this.driveable.aiming = this.passengerOpticsActive = !this.passengerOpticsActive;
                    this.driveable.thermalScoping = this.driveable.aiming && this.isPassengerThermalGunsight(type, this.currentGunsight);
                    this.passengerOpticsToggleCooldown = 4;
                    if (this.driver && wasActive && !this.passengerOpticsActive) {
                        boolean restoreCamera = this.isHeliStabilizerEnabled;
                        this.releasePilotOpticsStabilizer(restoreCamera);
                    }
                    if (this.driver && this.field_70170_p.field_72995_K && wasActive != this.passengerOpticsActive) {
                        if (this.passengerOpticsActive) {
                            this.enterPilotOpticsMouseMode();
                        } else {
                            this.restorePilotOpticsMouseMode();
                        }
                    }
                    if (!this.field_70170_p.field_72995_K) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "tankSight", false);
                    }
                }
                return true;
            }
            if (this.seatInfo.heliGuiSeat || this.seatInfo.autoScope) {
                return true;
            }
            if (this.driveable.driveableData.scopeTimer <= 0) {
                this.driveable.aiming = !this.driveable.aiming;
                this.driveable.thermalScoping = this.driveable.aiming && this.isPassengerThermalGunsight(type, this.currentGunsight);
                this.driveable.driveableData.scopeTimer = 10;
                if (!this.field_70170_p.field_72995_K) {
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "tankSight", false);
                }
            }
            return true;
        }
        if (key == 32) {
            int sightCount = this.getPassengerGunsightCount(type);
            if (this.passengerOpticCycleCooldown <= 0 && (sightCount > 1 || this.isPassengerThermalGunsight(type, this.currentGunsight))) {
                if (sightCount > 1) {
                    this.driveable.currentGunsight = this.currentGunsight = (this.currentGunsight + 1) % sightCount;
                    this.driveable.thermalScoping = this.driveable.aiming && this.isPassengerThermalGunsight(type, this.currentGunsight);
                } else {
                    this.driveable.thermalScoping = this.driveable.aiming && !this.driveable.thermalScoping;
                }
                this.passengerOpticCycleCooldown = 3;
            }
            return true;
        }
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean applyRemoteOpticsKey(int key) {
        return this.field_70170_p != null && this.field_70170_p.field_72995_K && (key == 5 || key == 32) && this.handlePassengerScopeKey(key);
    }

    private void spawnShootableEntity(ItemStack ammoStack, EntityShootable shootable) {
        ShootableType shootableType;
        if (shootable instanceof EntityBullet && ammoStack != null && ammoStack.func_77973_b() instanceof ItemShootable && (shootableType = ((ItemShootable)ammoStack.func_77973_b()).type) instanceof BulletType) {
            ((EntityBullet)shootable).useAlternateModel = this.shouldUseDriveableAlternateModel(ammoStack, (BulletType)shootableType);
        }
        this.field_70170_p.func_72838_d((Entity)shootable);
    }

    private boolean shouldUseDriveableAlternateModel(ItemStack ammoStack, BulletType bulletType) {
        if (!bulletType.hasAlternateModel || bulletType.alternateBulletLoad <= 1) {
            return false;
        }
        if (ammoStack.field_77990_d == null) {
            ammoStack.field_77990_d = new NBTTagCompound();
        }
        int shot = ammoStack.field_77990_d.func_74762_e("flansAlternateShotCounter") + 1;
        ammoStack.field_77990_d.func_74768_a("flansAlternateShotCounter", shot);
        return shot % bulletType.alternateBulletLoad == 0;
    }

    private int getPassengerBarrelCount() {
        return Math.max(1, this.seatInfo == null ? 1 : this.seatInfo.barrels);
    }

    private Vector3f getPassengerGunMuzzleBase(float mountedYOffset) {
        Vector3f localGunOrigin = this.getPassengerGunLocalOrigin();
        Vector3f gunOrigin = Vector3f.add(this.driveable.axes.findLocalVectorGlobally(localGunOrigin), new Vector3f(this.driveable.field_70165_t, this.driveable.field_70163_u, this.driveable.field_70161_v), null);
        Vector3f yOffset = this.driveable.axes.findLocalVectorGlobally(new Vector3f(0.0f, mountedYOffset, 0.0f));
        return Vector3f.add(gunOrigin, yOffset, null);
    }

    private Vector3f getPassengerGunLocalOrigin() {
        Vector3f gunOrigin = new Vector3f(this.seatInfo.gunOrigin.x, this.seatInfo.gunOrigin.y, this.seatInfo.gunOrigin.z);
        if (!this.shouldRotatePassengerGunOriginWithTurret()) {
            return gunOrigin;
        }
        DriveableType type = this.driveable.getDriveableType();
        EntitySeat turretSeat = this.driveable.seats[0];
        Vector3f turretOrigin = type.turretOrigin == null ? new Vector3f() : type.turretOrigin;
        Vector3f relativeOrigin = Vector3f.sub(gunOrigin, turretOrigin, null);
        boolean barrelMounted = this.seatInfo.part == EnumDriveablePart.barrel;
        RotatedAxes turretAxes = new RotatedAxes(turretSeat.looking.getYaw(), barrelMounted ? turretSeat.looking.getPitch() : 0.0f, 0.0f);
        Vector3f rotatedOrigin = turretAxes.findLocalVectorGlobally(relativeOrigin);
        return Vector3f.add(turretOrigin, rotatedOrigin, null);
    }

    private boolean shouldRotatePassengerGunOriginWithTurret() {
        return this.seatInfo != null && this.driveable != null && this.driveable.seats != null && this.driveable.seats.length > 0 && this.driveable.seats[0] != null && this.driveable.seats[0].looking != null && (this.seatInfo.part == EnumDriveablePart.turret || this.seatInfo.part == EnumDriveablePart.barrel);
    }

    private Vector3f getPassengerBarrelMuzzle(Vector3f muzzleBase, RotatedAxes globalLookAxes, int barrelIndex, int barrelCount) {
        float horizontalOffset = barrelCount <= 1 ? 0.0f : ((float)barrelIndex - ((float)barrelCount - 1.0f) / 2.0f) * this.seatInfo.barrelSpread;
        Vector3f right = globalLookAxes.getZAxis();
        return Vector3f.add(muzzleBase, new Vector3f(right.x * horizontalOffset, right.y * horizontalOffset, right.z * horizontalOffset), null);
    }

    private void spawnPassengerGunDebug(Vector3f muzzleBase, RotatedAxes globalLookAxes) {
        if (!this.field_70170_p.field_72995_K || !FlansMod.DEBUG || this.field_70173_aa % 10 != 0) {
            return;
        }
        Vector3f forward = globalLookAxes.getXAxis();
        Vector3f debugForward = new Vector3f(forward.x * 2.0f, forward.y * 2.0f, forward.z * 2.0f);
        FlansMod.proxy.spawnSeatDebug(this.field_70170_p, muzzleBase, debugForward);
    }

    private void spawnPassengerGunShots(ItemStack bulletItemStack, EntityLivingBase shooter, GunType gun, int itemDamage, boolean useEvilGolemOverload) {
        RotatedAxes globalLookAxes = this.getFiringLookAxes();
        Vector3f shootVec = globalLookAxes.getXAxis();
        float mountedYOffset = shooter == null ? (float)this.func_70042_X() : (float)shooter.func_70042_X();
        Vector3f muzzleBase = this.getPassengerGunMuzzleBase(mountedYOffset);
        int barrelCount = this.getPassengerBarrelCount();
        ItemShootable shootableItem = (ItemShootable)bulletItemStack.func_77973_b();
        for (int barrel = 0; barrel < barrelCount; ++barrel) {
            Vector3f muzzle = this.getPassengerBarrelMuzzle(muzzleBase, globalLookAxes, barrel, barrelCount);
            EntityShootable shootable = useEvilGolemOverload ? shootableItem.getEntity(this.field_70170_p, muzzle, shootVec, shooter, gun.bulletSpread, gun.damage, gun.bulletSpeed, itemDamage, this.driveable.getDriveableType(), this.driveable.getDriveableType().evilGolem) : shootableItem.getEntity(this.field_70170_p, muzzle, shootVec, shooter, gun.bulletSpread, gun.damage, gun.bulletSpeed, itemDamage, (InfoType)this.driveable.getDriveableType());
            this.spawnShootableEntity(bulletItemStack, shootable);
        }
        if (this.seatInfo.passengerHasParticles) {
            this.spawnParticle(this.seatInfo.passengerShootParticles, muzzleBase, shootVec, globalLookAxes);
        }
        this.spawnPassengerGunDebug(muzzleBase, globalLookAxes);
    }

    private void consumePassengerGunAmmo(ItemStack bulletItemStack, boolean consumeAmmo) {
        if (bulletItemStack == null || this.driveable == null || this.seatInfo == null || this.seatInfo.gunnerID < 0) {
            return;
        }
        if (!consumeAmmo) {
            return;
        }
        int slot = this.seatInfo.gunnerID;
        int maxDamage = bulletItemStack.func_77958_k();
        if (maxDamage <= 0) {
            --bulletItemStack.field_77994_a;
            this.driveable.getDriveableData().func_70299_a(slot, bulletItemStack.field_77994_a <= 0 ? null : bulletItemStack);
            return;
        }
        int newDamage = bulletItemStack.func_77960_j() + 1;
        if (newDamage >= maxDamage) {
            bulletItemStack.func_77964_b(0);
            --bulletItemStack.field_77994_a;
            this.driveable.getDriveableData().func_70299_a(slot, bulletItemStack.field_77994_a <= 0 ? null : bulletItemStack);
        } else {
            bulletItemStack.func_77964_b(newDamage);
            this.driveable.getDriveableData().func_70299_a(slot, bulletItemStack);
        }
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        this.updateRenderLooking();
        if (this.driver && this.field_70153_n == null && this.driveable != null && this.driveable.type != null && !this.driveable.type.evilGolem) {
            this.prevLooking = this.looking.clone();
            this.prevPlayerLooking = this.playerLooking.clone();
        }
        if (this.seatInfo != null && (this.seatInfo.helipad || this.seatInfo.carrier || this.seatInfo.hardpoint) && this.field_70153_n == null) {
            this.func_70105_a(5.0f, 5.0f);
        } else if (this.seatInfo != null && (this.seatInfo.helipad || this.seatInfo.carrier || this.seatInfo.hardpoint) && this.field_70153_n != null) {
            this.func_70105_a(0.1f, 0.1f);
        }
        if (this.field_70170_p.field_72995_K && !this.resolveDriveableClient()) {
            return;
        }
        if (this.driveable == null) {
            return;
        }
        if (this.updatePassiveAPSAim() && !this.field_70170_p.field_72995_K && (this.field_70173_aa & 1) == 0) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketSeatUpdates(this), this.driveable.field_70165_t, this.driveable.field_70163_u, this.driveable.field_70161_v, FlansMod.driveableUpdateRange, this.driveable.field_71093_bK);
        }
        if (this.field_70170_p.field_72995_K && !this.isDecoupledStabilizedCameraActive()) {
            this.resetStabilizedRenderView();
        }
        if (this.canUseSeatOptics() && this.field_70153_n != null && this.seatInfo != null && this.shouldForcePassengerOptics()) {
            this.driveable.aiming = true;
            this.driveable.thermalScoping = this.isPassengerThermalGunsight(this.driveable.getDriveableType(), this.currentGunsight);
        } else if (this.canUseSeatOptics() && this.seatInfo != null && this.seatInfo.opticsModeSeat && this.field_70153_n == null) {
            boolean wasOpticsActive = this.passengerOpticsActive;
            this.passengerOpticsActive = false;
            if (this.driver) {
                this.releasePilotOpticsStabilizer(false);
            }
            if (this.driver && this.field_70170_p.field_72995_K) {
                this.restorePilotOpticsMouseMode();
            }
            if (wasOpticsActive) {
                this.driveable.aiming = false;
                this.driveable.thermalScoping = false;
            }
        }
        if (this.field_70170_p.field_72995_K && this.isHeliStabilizerOn()) {
            if (this.heliStabPoint == null) {
                this.initialiseHeliStabilizerDirection();
            }
            this.prevLooking = this.looking.clone();
            this.prevPlayerLooking = this.playerLooking.clone();
            if (this.applyHeliStabilizerDirection() && this.field_70173_aa % 2 == 0) {
                FlansMod.getPacketHandler().sendToServer(new PacketSeatUpdates(this));
            }
        }
        if (this.gunDelay > 0) {
            --this.gunDelay;
        }
        if (this.passengerOpticCycleCooldown > 0) {
            --this.passengerOpticCycleCooldown;
        }
        if (this.passengerOpticsToggleCooldown > 0) {
            --this.passengerOpticsToggleCooldown;
        }
        if (this.heliStabilizerToggleCooldown > 0) {
            --this.heliStabilizerToggleCooldown;
        }
        if (this.turretStabilizerToggleCooldown > 0) {
            --this.turretStabilizerToggleCooldown;
        }
        if (this.soundDelay > 0) {
            --this.soundDelay;
        }
        if (this.yawSoundDelay > 0) {
            --this.yawSoundDelay;
        }
        if (this.pitchSoundDelay > 0) {
            --this.pitchSoundDelay;
        }
        if (this.nintendoSwitch > 0) {
            --this.nintendoSwitch;
        }
        if (!this.field_70170_p.field_72995_K && this.field_70153_n != null && this.field_70153_n.field_70154_o != this) {
            FlansMod.log("Attemping to repair server mount invariant. seat=" + this.func_145782_y() + " rider=" + this.field_70153_n + " riderWasRiding=" + this.field_70153_n.field_70154_o);
            this.field_70153_n.field_70154_o = this;
        }
        if (this.exitTimer < 20) {
            ++this.exitTimer;
        }
        if (this.exitTimer < 0 || this.driveable.gtfo && this.field_70153_n != null && !this.driver) {
            if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlane && this.driveable != null && this.driveable instanceof EntityPlane) {
                EntityPlane Mothership = (EntityPlane)this.driveable;
                Mothership.accidentDelay = 100;
            }
            if (this.field_70153_n != null) {
                this.field_70153_n.func_70078_a(null);
            }
            this.exitTimer = 20;
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlayer) {
                EntityPlayerMP mp = (EntityPlayerMP)((EntityPlayer)this.field_70153_n);
                if (this.Seatbelt != mp) {
                    this.Seatbelt = (EntityPlayer)this.field_70153_n;
                    this.SeatBeltMemory = 1200;
                }
            } else if (this.Seatbelt != null && this.SeatBeltMemory > 0) {
                --this.SeatBeltMemory;
            }
            boolean testerino = false;
            if (!this.field_70170_p.field_73010_i.contains(this.Seatbelt) && this.Seatbelt != null) {
                this.func_70078_a(null);
            }
            if (this.Seatbelt != null && this.SeatBeltMemory == 0) {
                this.Seatbelt = null;
            }
        }
        if (this.playYawSound && this.yawSoundDelay == 0 && this.seatInfo.traverseSounds) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.seatInfo.yawSound, false);
            this.yawSoundDelay = this.seatInfo.yawSoundLength;
        }
        if (this.playPitchSound && this.pitchSoundDelay == 0 && this.seatInfo.traverseSounds) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.seatInfo.pitchSound, false);
            this.pitchSoundDelay = this.seatInfo.pitchSoundLength;
        }
        if (!(this.field_70153_n instanceof EntityPlayer) || !FlansMod.proxy.isThePlayer((EntityPlayer)this.field_70153_n)) {
            this.playYawSound = false;
            this.playPitchSound = false;
            this.yawSoundDelay = 0;
            this.pitchSoundDelay = 0;
        }
        if (this.field_70170_p.field_72995_K) {
            this.turretStabilization = this.hasTurretStabilization();
            if (this.driver && this.field_70153_n instanceof EntityPlayer && FlansMod.proxy.isThePlayer((EntityPlayer)this.field_70153_n) && FlansMod.proxy.mouseControlEnabled() && this.driveable.hasMouseControlMode() && !this.turretStabilization && !this.isOpticsModeActive() && !this.passiveAPSAimActive) {
                this.looking = new RotatedAxes();
                this.playerLooking = new RotatedAxes();
            }
            this.refreshClientRiderVisibility();
            if (FlansMod.DEBUG && this.seatInfo.gunType != null && this.driveable != null && this.driveable.axes != null) {
                this.spawnPassengerGunDebug(this.getPassengerGunMuzzleBase(this.field_70153_n == null ? (float)this.func_70042_X() : (float)this.field_70153_n.func_70042_X()), this.getFiringLookAxes());
            }
            Vector3f xAxis = this.driveable.axes.findLocalAxesGlobally(this.looking).getXAxis();
            Vector3f yAxis = this.driveable.axes.findLocalAxesGlobally(this.looking).getYAxis();
            Vector3f zAxis = this.driveable.axes.findLocalAxesGlobally(this.looking).getZAxis();
            Vector3f yOffset = this.driveable.axes.findLocalVectorGlobally(new Vector3f(0.0f, this.field_70153_n == null ? 0.0f : (float)this.field_70153_n.func_70033_W(), 0.0f));
            for (int i = 0; i < 10; ++i) {
            }
            if (this.lastRiddenByEntity instanceof EntityPlayer && this.field_70153_n == null && FlansMod.proxy.isThePlayer((EntityPlayer)this.lastRiddenByEntity) || this.driveable == null || this.driveable.type == null || this.driveable.type.evilGolem) {
                // empty if block
            }
        }
        if (this.driveable.gtfo && this.field_70153_n == null && this.seatInfo.id > 0 && this.driveable.seats[0] != null && this.driveable.seats[0].field_70153_n != null || this.driveable.seats[0] != null && this.driveable instanceof EntityVehicle && this.driveable.getDriveableType().evilGolem && ((EntityVehicle)this.driveable).target != null && ((EntityVehicle)this.driveable).humanTarget != null) {
            if (this.driveable.getDriveableType().evilGolem) {
                float evilYaw = ((EntityVehicle)this.driveable).aimYaw;
                float evilPitch = ((EntityVehicle)this.driveable).aimPitch;
                float evilAAYaw = ((EntityVehicle)this.driveable).aimYawAA;
                float evilAAPitch = ((EntityVehicle)this.driveable).aimPitchAA;
                this.playerLooking.setAngles(evilYaw, evilPitch, 0.0f);
            } else {
                float pitchToMove;
                float yawToMove;
                if (!this.driver && this.field_70153_n == null) {
                    this.playerLooking = this.driveable.seats[0].playerLooking.clone();
                }
                this.prevLooking = this.looking.clone();
                float targetX = this.playerLooking.getYaw();
                for (yawToMove = targetX - this.looking.getYaw(); yawToMove > 180.0f; yawToMove -= 360.0f) {
                }
                while (yawToMove <= -180.0f) {
                    yawToMove += 360.0f;
                }
                float signDeltaX = 0.0f;
                signDeltaX = yawToMove > this.getAimDeadzone(this.seatInfo.aimingSpeed.x) && !this.seatInfo.legacyAiming ? 0.1f : (yawToMove < -this.getAimDeadzone(this.seatInfo.aimingSpeed.x) && !this.seatInfo.legacyAiming ? -0.1f : 0.0f);
                float newYaw = 0.0f;
                newYaw = signDeltaX == 0.0f ? this.playerLooking.getYaw() : (Math.abs(yawToMove) < 2.0f ? this.looking.getYaw() + this.getSmoothAimStep(yawToMove, this.seatInfo.aimingSpeed.x) : this.looking.getYaw() + this.getSmoothAimStep(yawToMove, this.seatInfo.aimingSpeed.x));
                float otherNewYaw = newYaw - 360.0f;
                if (newYaw < 0.0f) {
                    otherNewYaw = newYaw + 360.0f;
                }
                if (!(newYaw >= this.seatInfo.minYaw && newYaw <= this.seatInfo.maxYaw || otherNewYaw >= this.seatInfo.minYaw && otherNewYaw <= this.seatInfo.maxYaw)) {
                    float otherNewYawDistFromRange;
                    float newYawDistFromRange = Math.min(Math.abs(newYaw - this.seatInfo.minYaw), Math.abs(newYaw - this.seatInfo.maxYaw));
                    if (newYawDistFromRange <= (otherNewYawDistFromRange = Math.min(Math.abs(otherNewYaw - this.seatInfo.minYaw), Math.abs(otherNewYaw - this.seatInfo.maxYaw)))) {
                        if (newYaw > this.seatInfo.maxYaw) {
                            newYaw = this.seatInfo.maxYaw;
                        }
                        if (newYaw < this.seatInfo.minYaw) {
                            newYaw = this.seatInfo.minYaw;
                        }
                    } else {
                        if (otherNewYaw > this.seatInfo.maxYaw) {
                            otherNewYaw = this.seatInfo.maxYaw;
                        }
                        if (otherNewYaw < this.seatInfo.minYaw) {
                            otherNewYaw = this.seatInfo.minYaw;
                        }
                        newYaw = newYaw < 0.0f ? otherNewYaw - 360.0f : otherNewYaw + 360.0f;
                    }
                }
                float targetY = this.getFcsAdjustedTargetPitch(this.playerLooking.getPitch());
                for (pitchToMove = targetY - this.looking.getPitch(); pitchToMove > 180.0f; pitchToMove -= 360.0f) {
                }
                while (pitchToMove <= -180.0f) {
                    pitchToMove += 360.0f;
                }
                float signDeltaY = 0.0f;
                signDeltaY = pitchToMove > this.getAimDeadzone(this.seatInfo.aimingSpeed.y) && !this.seatInfo.legacyAiming ? 0.1f : (pitchToMove < -this.getAimDeadzone(this.seatInfo.aimingSpeed.y) && !this.seatInfo.legacyAiming ? -0.1f : 0.0f);
                float newPitch = 0.0f;
                float minYawToMove = 0.0f;
                float currentYawToMove = 0.0f;
                minYawToMove = this.seatInfo.latePitch ? (float)Math.sqrt(pitchToMove / this.seatInfo.aimingSpeed.y * (pitchToMove / this.seatInfo.aimingSpeed.y)) * this.seatInfo.aimingSpeed.x : 360.0f;
                currentYawToMove = (float)Math.sqrt(yawToMove * yawToMove);
                newPitch = Math.abs(pitchToMove) < 2.0f && !this.seatInfo.yawBeforePitch && currentYawToMove < minYawToMove ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (Math.abs(pitchToMove) < 2.0f && this.seatInfo.yawBeforePitch && this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (Math.abs(pitchToMove) < 2.0f && this.seatInfo.yawBeforePitch && !this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() : (!this.seatInfo.yawBeforePitch && currentYawToMove < minYawToMove ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (this.seatInfo.yawBeforePitch && this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (this.seatInfo.yawBeforePitch && !this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() : this.looking.getPitch())))));
                if (newPitch > -this.seatInfo.minPitch) {
                    newPitch = -this.seatInfo.minPitch;
                }
                if (newPitch < -this.seatInfo.maxPitch) {
                    newPitch = -this.seatInfo.maxPitch;
                }
                this.looking.setAngles(newYaw, newPitch, 0.0f);
                this.syncEmptyCentralControlSeat();
            }
        }
        if (this.driveable.gtfo && this.field_70153_n == null && this.driveable.shootingTertiary && this.driveable.seats[0] != null && this.driveable.seats[0].field_70153_n != null && this.driveable.seats[0].field_70153_n instanceof EntityPlayer && this.driveable.getDriveableData().parts.get((Object)((Object)this.seatInfo.part)).health > 0 && this.driveable.seats[0].playerLooking.getYaw() + 8.0f >= this.looking.getYaw() && this.driveable.seats[0].playerLooking.getYaw() - 8.0f <= this.looking.getYaw() && this.driveable.seats[0].playerLooking.getPitch() + 8.0f >= this.looking.getPitch() && this.driveable.seats[0].playerLooking.getPitch() - 8.0f <= this.looking.getPitch() || this.driveable instanceof EntityVehicle && this.driveable.getDriveableType().evilGolem && this.driveable.shootingTertiary && ((EntityVehicle)this.driveable).target != null && ((EntityVehicle)this.driveable).humanTarget != null && this.driveable.getDriveableData().parts.get((Object)((Object)this.seatInfo.part)).health > 0 && this.field_70153_n == null && this.driveable.seats[0].playerLooking.getYaw() + 8.0f >= this.looking.getYaw() && this.driveable.seats[0].playerLooking.getYaw() - 8.0f <= this.looking.getYaw() && this.driveable.seats[0].playerLooking.getPitch() + 8.0f >= this.looking.getPitch() && this.driveable.seats[0].playerLooking.getPitch() - 8.0f <= this.looking.getPitch()) {
            EntityPlayer player = (EntityPlayer)this.driveable.seats[0].field_70153_n;
            if (this.driveable instanceof EntityVehicle && this.driveable.getDriveableType().evilGolem) {
                player = ((EntityVehicle)this.driveable).humanTarget;
            }
            GunType gun = this.seatInfo.gunType;
            if ((this.driveable != null && this.driveable.atSea && gun != null && gun.mode != EnumFireMode.MINIGUN || this.minigunSpeed > 2.0f) && this.gunDelay <= 0 && TeamsManager.bulletsEnabled && this.driveable.getDriveableData().ammo[this.seatInfo.gunnerID] != null) {
                ShootableType bullet;
                ItemStack bulletItemStack = this.driveable.getDriveableData().ammo[this.seatInfo.gunnerID];
                if (gun != null && bulletItemStack != null && bulletItemStack.func_77973_b() instanceof ItemShootable && !TeamsManager.violence && gun.isAmmo(bullet = ((ItemShootable)bulletItemStack.func_77973_b()).type)) {
                    this.spawnPassengerGunShots(bulletItemStack, (EntityLivingBase)player, gun, bulletItemStack.func_77960_j(), true);
                    if (this.soundDelay <= 0) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0, this.field_71093_bK, gun.shootSound, false);
                        this.soundDelay = gun.shootSoundLength;
                    }
                    this.consumePassengerGunAmmo(bulletItemStack, !(this.driveable.type != null && this.driveable.type.evilGolem || player != null && player.field_71075_bZ != null && player.field_71075_bZ.field_75098_d));
                    this.gunDelay = (int)gun.shootDelay;
                }
            }
        }
        if (this.field_70153_n instanceof EntityPlayer && this.shooting) {
            this.pressKey(9, (EntityPlayer)this.field_70153_n);
        }
        this.minigunSpeed *= 0.95f;
        this.minigunAngle += this.minigunSpeed;
        this.lastRiddenByEntity = this.field_70153_n;
    }

    public void spawnParticle(ArrayList<DriveableType.SeatShootParticle> list, Vector3f gunOrigin, Vector3f shootVec, RotatedAxes globalLookAxes) {
        Vector3f worldRight = globalLookAxes.getZAxis();
        Vector3f worldUp = globalLookAxes.getYAxis();
        Vector3f worldForward = globalLookAxes.getXAxis();
        for (DriveableType.SeatShootParticle s : list) {
            Vector3f muzzle = new Vector3f(gunOrigin.x + worldForward.x * s.offset + worldUp.x * s.yPos, gunOrigin.y + worldForward.y * s.offset + worldUp.y * s.yPos, gunOrigin.z + worldForward.z * s.offset + worldUp.z * s.yPos);
            Vector3f worldVel = new Vector3f(worldForward.x * s.velocity.x + worldUp.x * s.velocity.y + worldRight.x * s.velocity.z, worldForward.y * s.velocity.x + worldUp.y * s.velocity.y + worldRight.y * s.velocity.z, worldForward.z * s.velocity.x + worldUp.z * s.velocity.y + worldRight.z * s.velocity.z);
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle(s.name, muzzle.x, muzzle.y, muzzle.z, worldVel.x, worldVel.y, worldVel.z), muzzle.x, muzzle.y, muzzle.z, FlansMod.driveableUpdateRange, this.field_71093_bK);
        }
    }

    public void updatePosition() {
        if (this.field_70170_p.field_72995_K && !this.foundDriveable || this.driveable == null) {
            return;
        }
        this.prevPlayerPosX = this.playerPosX;
        this.prevPlayerPosY = this.playerPosY;
        this.prevPlayerPosZ = this.playerPosZ;
        this.prevPlayerYaw = this.playerYaw;
        this.prevPlayerPitch = this.playerPitch;
        Vector3f relativePosition = this.getSeatRelativePosition();
        this.func_70107_b(this.driveable.field_70165_t + (double)relativePosition.x, this.driveable.field_70163_u + (double)relativePosition.y, this.driveable.field_70161_v + (double)relativePosition.z);
        if (this.field_70153_n != null) {
            DriveableType type = this.driveable.getDriveableType();
            Vec3 yOffset = this.driveable.rotate(0.0, this.field_70153_n.func_70033_W(), 0.0).toVec3();
            this.playerPosX = this.field_70165_t + yOffset.field_72450_a;
            this.playerPosY = this.field_70163_u + yOffset.field_72448_b;
            this.playerPosZ = this.field_70161_v + yOffset.field_72449_c;
            if (!this.shouldUseStabilizedRiderPosition()) {
                this.field_70153_n.field_70142_S = this.field_70153_n.field_70169_q = this.prevPlayerPosX;
                this.field_70153_n.field_70137_T = this.field_70153_n.field_70167_r = this.prevPlayerPosY;
                this.field_70153_n.field_70136_U = this.field_70153_n.field_70166_s = this.prevPlayerPosZ;
                this.field_70153_n.func_70107_b(this.playerPosX, this.playerPosY, this.playerPosZ);
            }
            this.applyTurretStabilization();
            RotatedAxes globalLookAxes = this.getViewGlobalLookAxes();
            this.playerYaw = -90.0f + globalLookAxes.getYaw();
            this.playerPitch = globalLookAxes.getPitch();
            double dYaw = this.playerYaw - this.prevPlayerYaw;
            if (dYaw > 180.0) {
                this.prevPlayerYaw += 360.0f;
            }
            if (dYaw < -180.0) {
                this.prevPlayerYaw -= 360.0f;
            }
            if (this.field_70153_n instanceof EntityPlayer) {
                this.field_70153_n.field_70126_B = this.prevPlayerYaw;
                this.field_70153_n.field_70127_C = this.prevPlayerPitch;
                this.field_70153_n.field_70177_z = this.playerYaw;
                this.field_70153_n.field_70125_A = this.playerPitch;
                ((EntityPlayer)this.field_70153_n).field_70759_as = this.playerYaw;
            }
            if (this.field_70170_p.field_72995_K) {
                this.prevPlayerRoll = this.playerRoll;
                this.playerRoll = this.turretStabilization || this.isHeliStabilizerActive() ? 0.0f : -globalLookAxes.getRoll();
            }
            this.updateSeatOpticsCamera();
        }
    }

    public void updatePositionClient() {
        if (this.field_70170_p.field_72995_K && !this.foundDriveable || this.driveable == null) {
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            this.prevPlayerPosX = this.playerPosX;
            this.prevPlayerPosY = this.playerPosY;
            this.prevPlayerPosZ = this.playerPosZ;
            this.prevPlayerYaw = this.playerYaw;
            this.prevPlayerPitch = this.playerPitch;
            Vector3f relativePosition = this.getSeatRelativePosition();
            this.func_70107_b(this.driveable.field_70165_t + (double)relativePosition.x, this.driveable.field_70163_u + (double)relativePosition.y, this.driveable.field_70161_v + (double)relativePosition.z);
            if (this.field_70153_n != null) {
                DriveableType type = this.driveable.getDriveableType();
                Vec3 yOffset = this.driveable.rotate(0.0, this.field_70153_n.func_70033_W(), 0.0).toVec3();
                this.playerPosX = this.field_70165_t + yOffset.field_72450_a;
                this.playerPosY = this.field_70163_u + yOffset.field_72448_b;
                this.playerPosZ = this.field_70161_v + yOffset.field_72449_c;
                if (!this.shouldUseStabilizedRiderPosition()) {
                    this.field_70153_n.field_70142_S = this.field_70153_n.field_70169_q = this.prevPlayerPosX;
                    this.field_70153_n.field_70137_T = this.field_70153_n.field_70167_r = this.prevPlayerPosY;
                    this.field_70153_n.field_70136_U = this.field_70153_n.field_70166_s = this.prevPlayerPosZ;
                    this.field_70153_n.func_70107_b(this.playerPosX, this.playerPosY, this.playerPosZ);
                }
                this.applyTurretStabilization();
                RotatedAxes globalLookAxes = this.getViewGlobalLookAxes();
                this.playerYaw = -90.0f + globalLookAxes.getYaw();
                this.playerPitch = globalLookAxes.getPitch();
                double dYaw = this.playerYaw - this.prevPlayerYaw;
                if (dYaw > 180.0) {
                    this.prevPlayerYaw += 360.0f;
                }
                if (dYaw < -180.0) {
                    this.prevPlayerYaw -= 360.0f;
                }
                if (this.field_70153_n instanceof EntityPlayer) {
                    this.field_70153_n.field_70126_B = this.prevPlayerYaw;
                    this.field_70153_n.field_70127_C = this.prevPlayerPitch;
                    this.field_70153_n.field_70177_z = this.playerYaw;
                    this.field_70153_n.field_70125_A = this.playerPitch;
                    ((EntityPlayer)this.field_70153_n).field_70759_as = this.playerYaw;
                }
                if (this.field_70170_p.field_72995_K) {
                    this.prevPlayerRoll = this.playerRoll;
                    this.playerRoll = this.turretStabilization || this.isHeliStabilizerActive() ? 0.0f : -globalLookAxes.getRoll();
                }
                this.updateSeatOpticsCamera();
            }
        }
    }

    public void func_70043_V() {
        this.updateStabilizedPlayerRotation();
        if (this.field_70153_n instanceof EntityPlayer) {
            this.field_70153_n.field_70177_z = this.playerYaw;
            this.field_70153_n.field_70125_A = this.playerPitch;
            this.field_70153_n.field_70126_B = this.prevPlayerYaw;
            this.field_70153_n.field_70127_C = this.prevPlayerPitch;
            ((EntityPlayer)this.field_70153_n).field_70759_as = this.playerYaw;
        }
        if (this.updateStabilizedRiderPosition()) {
            return;
        }
        this.field_70153_n.field_70142_S = this.field_70153_n.field_70169_q = this.prevPlayerPosX;
        this.field_70153_n.field_70137_T = this.field_70153_n.field_70167_r = this.prevPlayerPosY;
        this.field_70153_n.field_70136_U = this.field_70153_n.field_70166_s = this.prevPlayerPosZ;
        this.field_70153_n.func_70107_b(this.playerPosX, this.playerPosY, this.playerPosZ);
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getCamera() {
        return this.driveable != null ? this.driveable.getCamera() : FlansMod.proxy.getThePlayer();
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getScopeCamera() {
        if (this.seatInfo != null && this.shouldForcePassengerOptics() && this.driveable != null && this.driveable.camera != null) {
            this.updateSeatOpticsCamera();
            return this.driveable.camera;
        }
        return this.driveable != null ? this.driveable.getScopeCamera() : FlansMod.proxy.getThePlayer();
    }

    public boolean func_70067_L() {
        return !this.field_70128_L;
    }

    protected void func_70088_a() {
    }

    public float func_70053_R() {
        return 4.0f;
    }

    protected void func_70037_a(NBTTagCompound tags) {
    }

    protected void func_70014_b(NBTTagCompound tags) {
    }

    public boolean func_70039_c(NBTTagCompound tags) {
        return false;
    }

    public boolean func_98035_c(NBTTagCompound tags) {
        return false;
    }

    @Override
    public void onMouseMoved(int deltaX, int deltaY) {
        if (!this.foundDriveable || this.driveable == null || this.seatInfo == null) {
            return;
        }
        if (this.field_70170_p.field_72995_K && this.isOpticsCameraActive()) {
            this.captureOpticsRenderMouse(deltaX, deltaY, 1.0f);
            deltaY = 0;
            deltaX = 0;
        }
        if (deltaX != 0 || deltaY != 0) {
            this.passiveAPSAimActive = false;
        }
        if (this.isHeliStabilizerOn()) {
            this.applyHeliStabilizerDirection();
        }
        this.prevLooking = this.looking.clone();
        this.prevPlayerLooking = this.playerLooking.clone();
        if (this.driver && !this.isOpticsModeActive()) {
            this.driveable.onMouseMoved(deltaX, deltaY);
        }
        if (!this.driver || this.turretStabilization || this.isOpticsModeActive() || !FlansMod.proxy.mouseControlEnabled() || !this.driveable.hasMouseControlMode() || !this.driver && this.driveable.gtfo) {
            float pitchToMove;
            float targetY;
            float yawToMove;
            float lookSpeed = 4.0f;
            float aimSensitivity = this.getZoomAdjustedMouseSensitivity();
            float newPlayerPitch = this.playerLooking.getPitch() - (float)deltaY / lookSpeed * aimSensitivity;
            if (newPlayerPitch > -this.seatInfo.minPitch) {
                newPlayerPitch = -this.seatInfo.minPitch;
            }
            if (newPlayerPitch < -this.seatInfo.maxPitch) {
                newPlayerPitch = -this.seatInfo.maxPitch;
            }
            float newPlayerYaw = this.playerLooking.getYaw() + (float)deltaX / lookSpeed * aimSensitivity;
            float otherNewPlayerYaw = newPlayerYaw - 360.0f;
            if (newPlayerYaw < 0.0f) {
                otherNewPlayerYaw = newPlayerYaw + 360.0f;
            }
            if (!(newPlayerYaw >= this.seatInfo.minYaw && newPlayerYaw <= this.seatInfo.maxYaw || otherNewPlayerYaw >= this.seatInfo.minYaw && otherNewPlayerYaw <= this.seatInfo.maxYaw)) {
                float otherPlayerNewYawDistFromRange;
                float newPlayerYawDistFromRange = Math.min(Math.abs(newPlayerYaw - this.seatInfo.minYaw), Math.abs(newPlayerYaw - this.seatInfo.maxYaw));
                if (newPlayerYawDistFromRange <= (otherPlayerNewYawDistFromRange = Math.min(Math.abs(otherNewPlayerYaw - this.seatInfo.minYaw), Math.abs(otherNewPlayerYaw - this.seatInfo.maxYaw)))) {
                    if (newPlayerYaw > this.seatInfo.maxYaw) {
                        newPlayerYaw = this.seatInfo.maxYaw;
                    }
                    if (newPlayerYaw < this.seatInfo.minYaw) {
                        newPlayerYaw = this.seatInfo.minYaw;
                    }
                } else {
                    if (otherNewPlayerYaw > this.seatInfo.maxYaw) {
                        otherNewPlayerYaw = this.seatInfo.maxYaw;
                    }
                    if (otherNewPlayerYaw < this.seatInfo.minYaw) {
                        otherNewPlayerYaw = this.seatInfo.minYaw;
                    }
                    newPlayerYaw = newPlayerYaw < 0.0f ? otherNewPlayerYaw - 360.0f : otherNewPlayerYaw + 360.0f;
                }
            }
            if (this.field_70170_p.field_72995_K) {
                this.turretStabilization = this.hasTurretStabilization();
            }
            if (this.turretStabilization && this.playerLookingStabilized == null) {
                this.playerLookingStabilized = this.createWorldLookFromLocalAim(this.playerLooking.getYaw(), this.playerLooking.getPitch(), null);
            }
            this.playerLooking.setAngles(newPlayerYaw, newPlayerPitch, 0.0f);
            if (this.isHeliStabilizerOn() && (deltaX != 0 || deltaY != 0)) {
                this.setHeliStabilizerPointFromCurrentView();
            }
            if (this.turretStabilization) {
                this.syncStabilizedLookAfterMouseInput();
            } else if (!this.turretStabilization) {
                this.playerLookingStabilized = null;
            }
            if (this.driveable.disabled) {
                return;
            }
            float targetX = this.playerLooking.getYaw();
            if (!FlansMod.proxy.mouseControlEnabled() && this.driver && !(this.driveable instanceof EntityPlane)) {
                targetX = this.targetYaw;
            }
            for (yawToMove = targetX - this.looking.getYaw(); yawToMove > 180.0f; yawToMove -= 360.0f) {
            }
            while (yawToMove <= -180.0f) {
                yawToMove += 360.0f;
            }
            float signDeltaX = 0.0f;
            if (this.isHeliStabilizerOn()) {
                if (yawToMove > this.seatInfo.aimingSpeed.x / 2.0f && !this.seatInfo.legacyAiming) {
                    signDeltaX = 1.0f;
                } else if (yawToMove < -(this.seatInfo.aimingSpeed.x / 2.0f) && !this.seatInfo.legacyAiming) {
                    signDeltaX = -1.0f;
                }
            } else {
                signDeltaX = yawToMove > this.getAimDeadzone(this.seatInfo.aimingSpeed.x) && !this.seatInfo.legacyAiming ? 0.1f : (yawToMove < -this.getAimDeadzone(this.seatInfo.aimingSpeed.x) && !this.seatInfo.legacyAiming ? -0.1f : 0.0f);
            }
            float newYaw = 0.0f;
            newYaw = this.isHeliStabilizerOn() ? (this.seatInfo.legacyAiming || signDeltaX == 0.0f && deltaX == 0 ? this.playerLooking.getYaw() : this.looking.getYaw() + this.getSmoothAimStep(yawToMove, this.seatInfo.aimingSpeed.x)) : (FlansMod.proxy.mouseControlEnabled() ? (signDeltaX == 0.0f ? this.playerLooking.getYaw() : (Math.abs(yawToMove) < 2.0f ? this.looking.getYaw() + this.getSmoothAimStep(yawToMove, this.seatInfo.aimingSpeed.x) : this.looking.getYaw() + this.getSmoothAimStep(yawToMove, this.seatInfo.aimingSpeed.x))) : this.targetYaw);
            float otherNewYaw = newYaw - 360.0f;
            if (newYaw < 0.0f) {
                otherNewYaw = newYaw + 360.0f;
            }
            if (!(newYaw >= this.seatInfo.minYaw && newYaw <= this.seatInfo.maxYaw || otherNewYaw >= this.seatInfo.minYaw && otherNewYaw <= this.seatInfo.maxYaw)) {
                float otherNewYawDistFromRange;
                float newYawDistFromRange = Math.min(Math.abs(newYaw - this.seatInfo.minYaw), Math.abs(newYaw - this.seatInfo.maxYaw));
                if (newYawDistFromRange <= (otherNewYawDistFromRange = Math.min(Math.abs(otherNewYaw - this.seatInfo.minYaw), Math.abs(otherNewYaw - this.seatInfo.maxYaw)))) {
                    if (newYaw > this.seatInfo.maxYaw) {
                        newYaw = this.seatInfo.maxYaw;
                    }
                    if (newYaw < this.seatInfo.minYaw) {
                        newYaw = this.seatInfo.minYaw;
                    }
                } else {
                    if (otherNewYaw > this.seatInfo.maxYaw) {
                        otherNewYaw = this.seatInfo.maxYaw;
                    }
                    if (otherNewYaw < this.seatInfo.minYaw) {
                        otherNewYaw = this.seatInfo.minYaw;
                    }
                    newYaw = newYaw < 0.0f ? otherNewYaw - 360.0f : otherNewYaw + 360.0f;
                }
            }
            float f = targetY = this.isHeliStabilizerOn() ? this.playerLooking.getPitch() : this.getFcsAdjustedTargetPitch(this.playerLooking.getPitch());
            if (!FlansMod.proxy.mouseControlEnabled() && this.driver && !(this.driveable instanceof EntityPlane)) {
                targetY = this.getFcsAdjustedTargetPitch(this.targetPitch);
            }
            for (pitchToMove = targetY - this.looking.getPitch(); pitchToMove > 180.0f; pitchToMove -= 360.0f) {
            }
            while (pitchToMove <= -180.0f) {
                pitchToMove += 360.0f;
            }
            float signDeltaY = 0.0f;
            if (this.isHeliStabilizerOn()) {
                if (pitchToMove > this.seatInfo.aimingSpeed.y / 2.0f && !this.seatInfo.legacyAiming) {
                    signDeltaY = 1.0f;
                } else if (pitchToMove < -(this.seatInfo.aimingSpeed.y / 2.0f) && !this.seatInfo.legacyAiming) {
                    signDeltaY = -1.0f;
                }
            } else {
                signDeltaY = pitchToMove > this.getAimDeadzone(this.seatInfo.aimingSpeed.y) && !this.seatInfo.legacyAiming ? 0.1f : (pitchToMove < -this.getAimDeadzone(this.seatInfo.aimingSpeed.y) && !this.seatInfo.legacyAiming ? -0.1f : 0.0f);
            }
            float newPitch = 0.0f;
            float minYawToMove = 0.0f;
            float currentYawToMove = 0.0f;
            minYawToMove = this.seatInfo.latePitch ? (float)Math.sqrt(pitchToMove / this.seatInfo.aimingSpeed.y * (pitchToMove / this.seatInfo.aimingSpeed.y)) * this.seatInfo.aimingSpeed.x : 360.0f;
            currentYawToMove = (float)Math.sqrt(yawToMove * yawToMove);
            newPitch = this.isHeliStabilizerOn() ? (this.seatInfo.legacyAiming || signDeltaY == 0.0f && deltaY == 0 ? targetY : (!this.seatInfo.yawBeforePitch && currentYawToMove < minYawToMove ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (this.seatInfo.yawBeforePitch && signDeltaX == 0.0f ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (this.seatInfo.yawBeforePitch && signDeltaX != 0.0f ? this.looking.getPitch() : this.looking.getPitch())))) : (FlansMod.proxy.mouseControlEnabled() && this.driveable.hasMouseControlMode() && (this.seatInfo.legacyAiming || signDeltaY == 0.0f) ? targetY : (Math.abs(pitchToMove) < 2.0f && !this.seatInfo.yawBeforePitch && currentYawToMove < minYawToMove ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (Math.abs(pitchToMove) < 2.0f && this.seatInfo.yawBeforePitch && this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (Math.abs(pitchToMove) < 2.0f && this.seatInfo.yawBeforePitch && !this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() : (!this.seatInfo.yawBeforePitch && currentYawToMove < minYawToMove ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (this.seatInfo.yawBeforePitch && this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y) : (this.seatInfo.yawBeforePitch && !this.isYawSettledForPitch(yawToMove) ? this.looking.getPitch() : this.looking.getPitch())))))));
            if (newPitch > -this.seatInfo.minPitch) {
                newPitch = -this.seatInfo.minPitch;
            }
            if (newPitch < -this.seatInfo.maxPitch) {
                newPitch = -this.seatInfo.maxPitch;
            }
            this.looking.setAngles(newYaw, newPitch, 0.0f);
            this.playYawSound = signDeltaX != 0.0f && this.seatInfo.traverseSounds;
            this.playPitchSound = signDeltaY != 0.0f && !this.seatInfo.yawBeforePitch && currentYawToMove < minYawToMove ? true : signDeltaY != 0.0f && this.seatInfo.yawBeforePitch && this.isYawSettledForPitch(yawToMove);
            FlansMod.getPacketHandler().sendToServer(new PacketSeatUpdates(this));
            if (this.turretStabilization) {
                this.updateStabilizedPlayerRotation();
            }
        }
    }

    public void aimAtPassiveAPSTarget(Vector3f worldTarget) {
        if (worldTarget == null || this.driveable == null || this.driveable.axes == null || this.playerLooking == null || this.seatInfo == null) {
            return;
        }
        Vector3f globalLook = Vector3f.sub(worldTarget, new Vector3f((float)this.driveable.field_70165_t, (float)this.driveable.field_70163_u, (float)this.driveable.field_70161_v), null);
        if (globalLook.lengthSquared() < 1.0E-4f) {
            return;
        }
        Vector3f localLook = this.driveable.axes.findGlobalVectorLocally(globalLook).normalise(null);
        float horizontal = (float)Math.sqrt(localLook.x * localLook.x + localLook.z * localLook.z);
        float yaw = horizontal < 0.001f ? this.playerLooking.getYaw() : (float)Math.toDegrees(Math.atan2(localLook.z, localLook.x));
        float pitch = -((float)Math.toDegrees(Math.atan2(localLook.y, horizontal)));
        yaw = this.clampSeatYaw(yaw);
        pitch = this.clampSeatPitch(pitch);
        this.prevPlayerLooking = this.playerLooking.clone();
        this.playerLooking.setAngles(yaw, pitch, 0.0f);
        this.targetYaw = yaw;
        this.targetPitch = pitch;
        this.passiveAPSTargetYaw = yaw;
        this.passiveAPSTargetPitch = pitch;
        this.passiveAPSAimActive = true;
        if (this.turretStabilization) {
            this.playerLookingStabilized = this.createWorldLookFromLocalAim(yaw, pitch, this.playerLookingStabilized);
        }
    }

    public boolean isPassiveAPSTargetFacing(Vector3f worldTarget) {
        if (worldTarget == null || this.driveable == null || this.driveable.axes == null || this.looking == null || this.seatInfo == null) {
            return false;
        }
        float[] targetAngles = this.getPassiveAPSTargetAngles(worldTarget);
        if (targetAngles == null) {
            return false;
        }
        return Math.abs(this.wrapYaw(targetAngles[0] - this.looking.getYaw())) <= 8.0f && Math.abs(targetAngles[1] - this.looking.getPitch()) <= 8.0f;
    }

    private float[] getPassiveAPSTargetAngles(Vector3f worldTarget) {
        Vector3f globalLook = Vector3f.sub(worldTarget, new Vector3f((float)this.driveable.field_70165_t, (float)this.driveable.field_70163_u, (float)this.driveable.field_70161_v), null);
        if (globalLook.lengthSquared() < 1.0E-4f) {
            return null;
        }
        Vector3f localLook = this.driveable.axes.findGlobalVectorLocally(globalLook).normalise(null);
        float horizontal = (float)Math.sqrt(localLook.x * localLook.x + localLook.z * localLook.z);
        float yaw = horizontal < 0.001f ? this.playerLooking.getYaw() : (float)Math.toDegrees(Math.atan2(localLook.z, localLook.x));
        float pitch = -((float)Math.toDegrees(Math.atan2(localLook.y, horizontal)));
        return new float[]{this.clampSeatYaw(yaw), this.clampSeatPitch(pitch)};
    }

    private boolean updatePassiveAPSAim() {
        if (!this.passiveAPSAimActive || this.driveable == null || this.seatInfo == null || this.looking == null) {
            return false;
        }
        float yawToMove = this.wrapYaw(this.passiveAPSTargetYaw - this.looking.getYaw());
        float pitchToMove = this.passiveAPSTargetPitch - this.looking.getPitch();
        if (Math.abs(yawToMove) < 0.05f && Math.abs(pitchToMove) < 0.05f) {
            return false;
        }
        this.prevLooking = this.looking.clone();
        float newYaw = this.looking.getYaw() + this.getSmoothAimStep(yawToMove, this.seatInfo.aimingSpeed.x);
        float newPitch = this.looking.getPitch() + this.getSmoothAimStep(pitchToMove, this.seatInfo.aimingSpeed.y);
        newYaw = this.clampSeatYaw(newYaw);
        newPitch = this.clampSeatPitch(newPitch);
        this.looking.setAngles(newYaw, newPitch, 0.0f);
        this.playYawSound = Math.abs(yawToMove) >= 0.05f && this.seatInfo.traverseSounds;
        this.playPitchSound = Math.abs(pitchToMove) >= 0.05f && this.seatInfo.traverseSounds;
        return true;
    }

    public void clearPassiveAPSAim() {
        this.passiveAPSAimActive = false;
    }

    @Override
    public void updateKeyHeldState(int key, boolean held) {
        if (key >= 37 && key <= 40) {
            this.setManualMissileControlHeld(key, held);
            if (this.driver && this.driveable != null) {
                this.driveable.setManualMissileControlHeld(key, held);
            }
            if (this.field_70170_p.field_72995_K && this.foundDriveable) {
                FlansMod.getPacketHandler().sendToServer(new PacketDriveableKeyHeld(key, held));
            }
            return;
        }
        if (this.field_70170_p.field_72995_K && this.foundDriveable && this.driveable != null) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableKeyHeld(key, held));
        }
        if (this.driver && this.driveable != null) {
            this.driveable.updateKeyHeldState(key, held);
        } else if (key == 9) {
            this.shooting = held;
        }
    }

    private void setManualMissileControlHeld(int key, boolean held) {
        switch (key) {
            case 37: {
                this.manualMissileUpHeld = held;
                break;
            }
            case 38: {
                this.manualMissileDownHeld = held;
                break;
            }
            case 39: {
                this.manualMissileLeftHeld = held;
                break;
            }
            case 40: {
                this.manualMissileRightHeld = held;
                break;
            }
        }
    }

    public float getManualMissilePitchInput() {
        return (this.manualMissileUpHeld ? 1.0f : 0.0f) - (this.manualMissileDownHeld ? 1.0f : 0.0f);
    }

    public float getManualMissileYawInput() {
        return (this.manualMissileLeftHeld ? 1.0f : 0.0f) - (this.manualMissileRightHeld ? 1.0f : 0.0f);
    }

    @Override
    public boolean pressKey(int key, EntityPlayer player) {
        if (this.driver && key == 42 && this.supportsTurretStabilization()) {
            this.toggleTurretStabilizer();
            if (this.field_70170_p.field_72995_K) {
                FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
            }
            return !this.field_70170_p.field_72995_K;
        }
        if (this.driver && this.driveable != null && this.seatInfo != null && this.seatInfo.opticsModeSeat && (key == 5 || key == 32)) {
            this.handlePassengerScopeKey(key);
            if (this.field_70170_p.field_72995_K) {
                FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
            }
            return !this.field_70170_p.field_72995_K;
        }
        if (this.driver && this.driveable != null && key == 42 && this.seatInfo != null && this.seatInfo.hasHeliStabilizer) {
            this.toggleHeliStabilizer();
            if (this.field_70170_p.field_72995_K) {
                FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
            }
            return !this.field_70170_p.field_72995_K;
        }
        if (this.driver && this.driveable != null && (!this.field_70170_p.field_72995_K || this.foundDriveable)) {
            return this.driveable.pressKey(key, player);
        }
        if (this.field_70170_p.field_72995_K) {
            if (this.foundDriveable) {
                if (key == 42 && this.seatInfo != null && this.seatInfo.hasHeliStabilizer) {
                    this.toggleHeliStabilizer();
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
                    return false;
                }
                this.handlePassengerScopeKey(key);
                FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
                if (key == 9) {
                    this.minigunSpeed += 0.1f;
                }
            }
            return false;
        }
        if (this.handlePassengerScopeKey(key)) {
            return true;
        }
        if (key == 42 && this.seatInfo != null && this.seatInfo.hasHeliStabilizer) {
            this.toggleHeliStabilizer();
            return true;
        }
        if (key == 6 && this.field_70153_n != null) {
            --this.exitTimer;
            --this.exitTimer;
            if (this.exitTimer > 20) {
                return true;
            }
        }
        if (key == 20 && this.field_70153_n != null && this.driveable.seats[0].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s0 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s0 = 5;
            player.func_70078_a((Entity)this.driveable.seats[0]);
        }
        if (key == 21 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 1 && this.driveable.seats[2].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s1 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s1 = 5;
            player.func_70078_a((Entity)this.driveable.seats[2]);
        }
        if (key == 22 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 2 && this.driveable.seats[3].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s2 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s2 = 5;
            player.func_70078_a((Entity)this.driveable.seats[3]);
        }
        if (key == 23 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 3 && this.driveable.seats[4].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s3 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s3 = 5;
            player.func_70078_a((Entity)this.driveable.seats[4]);
        }
        if (key == 24 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 4 && this.driveable.seats[5].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s4 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s4 = 5;
            player.func_70078_a((Entity)this.driveable.seats[5]);
        }
        if (key == 25 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 5 && this.driveable.seats[6].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s5 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s5 = 5;
            player.func_70078_a((Entity)this.driveable.seats[6]);
        }
        if (key == 26 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 6 && this.driveable.seats[7].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s6 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s6 = 5;
            player.func_70078_a((Entity)this.driveable.seats[7]);
        }
        if (key == 27 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 7 && this.driveable.seats[8].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s7 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s7 = 5;
            player.func_70078_a((Entity)this.driveable.seats[8]);
        }
        if (key == 28 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 8 && this.driveable.seats[9].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s8 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s8 = 5;
            player.func_70078_a((Entity)this.driveable.seats[9]);
        }
        if (key == 29 && this.field_70153_n != null && this.driveable.getDriveableType().numPassengers > 9 && this.driveable.seats[10].field_70153_n == null && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).s9 <= 0) {
            PlayerHandler.getPlayerData((EntityPlayer)player).s9 = 5;
            player.func_70078_a((Entity)this.driveable.seats[10]);
        }
        if (key == 19 && this.field_70153_n != null && (this.driveable.seats[0].field_70153_n == player || this.driveable.seats[0].field_70153_n == null) && PlayerHandler.getPlayerData(player) != null && PlayerHandler.getPlayerData((EntityPlayer)player).nintendoSwitch <= 0 && this.driveable.seats[0].field_70153_n == null) {
            PlayerHandler.getPlayerData((EntityPlayer)player).nintendoSwitch = 10;
            player.func_70078_a((Entity)this.driveable.seats[0]);
            this.driveable.nintendoSwitchLite = 10;
        }
        if (key == 9) {
            GunType gun = this.seatInfo.gunType;
            this.minigunSpeed += 0.1f;
            if ((gun != null && gun.mode != EnumFireMode.MINIGUN || this.minigunSpeed > 2.0f) && this.gunDelay <= 0 && TeamsManager.bulletsEnabled && this.driveable.getDriveableData().ammo[this.seatInfo.gunnerID] != null) {
                ShootableType bullet;
                ItemStack bulletItemStack = this.driveable.getDriveableData().ammo[this.seatInfo.gunnerID];
                if (gun != null && this.driveable.atSea && bulletItemStack != null && bulletItemStack.func_77973_b() instanceof ItemShootable && !TeamsManager.violence && gun.isAmmo(bullet = ((ItemShootable)bulletItemStack.func_77973_b()).type)) {
                    this.spawnPassengerGunShots(bulletItemStack, (EntityLivingBase)this.field_70153_n, gun, bulletItemStack.func_77960_j(), false);
                    if (this.soundDelay <= 0) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0, this.field_71093_bK, gun.shootSound, false);
                        this.soundDelay = gun.shootSoundLength;
                    }
                    this.consumePassengerGunAmmo(bulletItemStack, !((EntityPlayer)this.field_70153_n).field_71075_bZ.field_75098_d);
                    this.gunDelay = (int)gun.shootDelay;
                }
            }
        }
        return false;
    }

    public boolean func_130002_c(EntityPlayer entityplayer) {
        if (this.field_70128_L) {
            return false;
        }
        if (this.driveable instanceof EntityPlane && ((EntityPlane)this.driveable).isRemoteDrone()) {
            ItemStack remoteItem = entityplayer.func_71045_bC();
            if (ItemRemoteDroneController.isController(remoteItem)) {
                ItemRemoteDroneController.linkTo(remoteItem, (EntityPlane)this.driveable);
                if (!this.field_70170_p.field_72995_K && ((EntityPlane)this.driveable).bindRemoteDroneController(entityplayer)) {
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("Remote controller linked to " + ((EntityPlane)this.driveable).getPlaneType().name));
                }
            }
            return true;
        }
        if (this.field_70170_p.field_72995_K) {
            return false;
        }
        if (this.seatID == 0) {
            FlansMod.proxy.doTutorialStuff(entityplayer, this.driveable);
        }
        PlayerHandler.getPlayerData((EntityPlayer)entityplayer).originX = (int)this.field_70165_t;
        PlayerHandler.getPlayerData((EntityPlayer)entityplayer).originY = (int)this.field_70163_u + 2;
        PlayerHandler.getPlayerData((EntityPlayer)entityplayer).originZ = (int)this.field_70161_v;
        ItemStack currentItem = entityplayer.func_71045_bC();
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemTool && ((ItemTool)currentItem.func_77973_b()).type.healDriveables) {
            return true;
        }
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemTool && ((ItemTool)currentItem.func_77973_b()).type.key) {
            return true;
        }
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemGun && ((ItemGun)currentItem.func_77973_b()).type.shootMelee) {
            return true;
        }
        if (!this.seatInfo.enterable) {
            return true;
        }
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemPlane && (this.seatInfo.carrier || this.seatInfo.helipad || this.seatInfo.hardpoint)) {
            if (currentItem.func_77973_b() instanceof ItemPlane) {
                ItemPlane plane = (ItemPlane)currentItem.func_77973_b();
                PlaneType type = plane.type;
                if (type.mass < (float)this.driveable.getDriveableType().weightLimit) {
                    if (type.helipadLandable || type.carrierLandable && this.seatInfo.carrier || type.parasitePlane && this.seatInfo.hardpoint) {
                        DriveableData data;
                        if (!this.field_70170_p.field_72995_K && (data = plane.getPlaneData(currentItem, this.field_70170_p)) != null) {
                            this.field_70170_p.func_72838_d((Entity)EntityPlane.create(this.field_70170_p, this.field_70165_t + 0.5, this.field_70163_u + 2.5, this.field_70161_v + 0.5, entityplayer, type, data, false));
                        }
                        if (!entityplayer.field_71075_bZ.field_75098_d) {
                            --currentItem.field_77994_a;
                        }
                    } else if (type.carrierLandable && this.seatInfo.helipad) {
                        entityplayer.func_145747_a((IChatComponent)new ChatComponentText("This carrier slot can only handle Helicopters, VTOL Planes or Seaplanes"));
                    } else if (type.carrierLandable || type.helipadLandable && this.seatInfo.hardpoint) {
                        entityplayer.func_145747_a((IChatComponent)new ChatComponentText("This slot can only handle parasite aircraft"));
                    }
                } else if ((type.carrierLandable || type.helipadLandable) && type.mass < 1.5f * (float)this.driveable.getDriveableType().weightLimit) {
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("This plane (" + type.mass + " kg) is too heavy to properly operate on this carrier! (" + this.driveable.getDriveableType().weightLimit + " kg Weight Limit)"));
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("However, you CAN launch it: Park the carrier near land and place the plane nearby to load it onto the deck"));
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("Also, you will not be able to land back on the carrier after takeoff"));
                } else if (!type.carrierLandable && !type.helipadLandable && this.seatInfo.carrier && type.mass < 1.5f * (float)this.driveable.getDriveableType().weightLimit) {
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("This aircraft is not meant to operate on carriers, however it CAN take off for a one-way trip!"));
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("Park the carrier near land and place the aircraft nearby to load it onto the deck"));
                } else {
                    entityplayer.func_145747_a((IChatComponent)new ChatComponentText("This plane (" + type.mass + " kg) is way too heavy for this carrier (" + this.driveable.getDriveableType().weightLimit + " kg Weight Limit)"));
                }
            }
            return true;
        }
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemLead) {
            if (this.field_70153_n != null && this.field_70153_n instanceof EntityLiving && !(this.field_70153_n instanceof EntityPlayer)) {
                EntityLiving mob = (EntityLiving)this.field_70153_n;
                this.field_70153_n.func_70078_a(null);
                mob.func_110162_b((Entity)entityplayer, true);
                return true;
            }
            double checkRange = 10.0;
            List nearbyMobs = this.field_70170_p.func_72872_a(EntityLiving.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - checkRange), (double)(this.field_70163_u - checkRange), (double)(this.field_70161_v - checkRange), (double)(this.field_70165_t + checkRange), (double)(this.field_70163_u + checkRange), (double)(this.field_70161_v + checkRange)));
            for (Object obj : nearbyMobs) {
                EntityLiving entity = (EntityLiving)obj;
                if (!entity.func_110167_bD() || entity.func_110166_bE() != entityplayer) continue;
                entity.func_70078_a((Entity)this);
                this.looking.setAngles(-entity.field_70177_z, entity.field_70125_A, 0.0f);
                entity.func_110160_i(true, !entityplayer.field_71075_bZ.field_75098_d);
            }
            return true;
        }
        if (this.field_70153_n == null && (this.driveable.owner == null || this.driveable.owner.getMembersOfRankAndAbove(IFaction.PermLevel.PLEBEIAN).contains(entityplayer.getDisplayName()))) {
            this.detachSharedDriverLook();
            entityplayer.func_70078_a((Entity)this);
            if (PlayerHandler.getPlayerData(entityplayer) != null) {
                PlayerHandler.getPlayerData((EntityPlayer)entityplayer).lastVehicle = this.driveable.getDriveableType().shortName;
            }
            if (this.driveable.owner == null) {
                this.driveable.owner = Factions.getFactionFromPlayer(entityplayer);
            }
            return true;
        }
        return false;
    }

    @Override
    public Entity getControllingEntity() {
        return this.field_70153_n;
    }

    @Override
    public boolean isDead() {
        return this.field_70128_L;
    }

    public boolean getInvincible() {
        return this.seatInfo.invincible;
    }

    public void func_70106_y() {
        this.resetStabilizedRenderView();
        if (this.field_70170_p.field_72995_K) {
            if (this.field_70153_n instanceof EntityPlayer && this.field_70153_n.field_70154_o == this) {
                ((EntityPlayer)this.field_70153_n).func_82142_c(false);
            }
            if (this.lastRiddenByEntity instanceof EntityPlayer && this.lastRiddenByEntity != this.field_70153_n) {
                ((EntityPlayer)this.lastRiddenByEntity).func_82142_c(false);
            }
        }
        if (!this.field_70170_p.field_72995_K && this.field_70153_n != null) {
            this.field_70153_n.func_70078_a(null);
        }
        super.func_70106_y();
    }

    public ItemStack getPickedResult(MovingObjectPosition target) {
        if (this.field_70170_p.field_72995_K && !this.foundDriveable || this.driveable == null) {
            return null;
        }
        return this.driveable.getPickedResult(target);
    }

    @Override
    public float getPlayerRoll() {
        while (this.playerRoll - this.prevPlayerRoll > 180.0f) {
            this.playerRoll -= 360.0f;
        }
        while (this.playerRoll - this.prevPlayerRoll < -180.0f) {
            this.playerRoll += 360.0f;
        }
        return this.playerRoll;
    }

    @Override
    public float getCameraDistance() {
        return this.foundDriveable && this.driveable != null && this.seatID == 0 && this.driveable.getDriveableType() != null ? this.driveable.getDriveableType().cameraDistance : 5.0f;
    }

    public boolean func_70097_a(DamageSource source, float f) {
        if (this.seatInfo == null || this.driveable == null || this.driveable.getDriveableType() == null) {
            return false;
        }
        if (!(this.seatInfo.hardpoint || this.seatInfo.helipad || this.seatInfo.carrier || this.seatInfo.id == 0 && !this.driveable.getDriveableType().hijackablePilot)) {
            if (this.field_70153_n != null) {
                if (this.exitTimer > 0) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, "woodHit", 25.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0f, this.field_71093_bK);
                } else if (this.exitTimer <= 5) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, "woodBreak", 25.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0f, this.field_71093_bK);
                }
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("crit", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0), this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0f, this.field_71093_bK);
                this.exitTimer -= 5;
                FlansMod.getPacketHandler().sendToServer(new PacketSeatUpdates(this));
                return false;
            }
            return false;
        }
        return false;
    }

    public void writeSpawnData(ByteBuf data) {
        data.writeInt(this.driveableID);
        data.writeInt(this.seatInfo.id);
    }

    public void readSpawnData(ByteBuf data) {
        this.driveableID = data.readInt();
        this.seatID = data.readInt();
        this.driver = this.seatID == 0;
        Entity parent = this.field_70170_p.func_73045_a(this.driveableID);
        this.driveable = parent instanceof EntityDriveable ? (EntityDriveable)parent : null;
        this.foundDriveable = false;
        this.clientDriveableWasBound = false;
        if (this.driveable != null) {
            this.seatInfo = this.driveable.getDriveableType().seats[this.seatID];
            this.looking.setAngles((this.seatInfo.minYaw + this.seatInfo.maxYaw) / 2.0f, 0.0f, 0.0f);
            this.prevPlayerPosX = this.field_70165_t = this.driveable.field_70165_t;
            this.playerPosX = this.field_70165_t;
            this.prevPlayerPosY = this.field_70163_u = this.driveable.field_70163_u;
            this.playerPosY = this.field_70163_u;
            this.prevPlayerPosZ = this.field_70161_v = this.driveable.field_70161_v;
            this.playerPosZ = this.field_70161_v;
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
    }

    public float getMinigunSpeed() {
        return this.minigunSpeed;
    }
}

