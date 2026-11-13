/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bariss26.remastered.alet.BarisTechTreeHandler
 *  bariss26.remastered.alet.BarisTechTreeHandler$BarisPacket
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import bariss26.remastered.alet.BarisTechTreeHandler;
import com.flansmod.client.CustomSoundLoop;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.animation.AnimationController;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityRemoteDronePlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EntityWheel;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.EnumRemoteDroneFlightMode;
import com.flansmod.common.driveables.FlightController;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.ItemRemoteDroneController;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.Propeller;
import com.flansmod.common.driveables.QuadcopterPhysics;
import com.flansmod.common.driveables.RemoteDroneChunkManager;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.FlansModExplosion;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.DriveableHit;
import com.flansmod.common.network.PacketCurrentMissile;
import com.flansmod.common.network.PacketDriveableControl;
import com.flansmod.common.network.PacketDriveableDamage;
import com.flansmod.common.network.PacketDriveableKey;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketPlaneAnimator;
import com.flansmod.common.network.PacketPlaneControl;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketTargetSwitch;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.tools.ItemTool;
import com.flansmod.common.vector.Matrix4f;
import com.flansmod.common.vector.Vector3f;
import com.hfr.faction.Factions;
import com.hfr.faction.IFaction;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityPlane
extends EntityDriveable {
    public float flapsYaw;
    public float flapsPitchLeft;
    public float flapsPitchRight;
    public int soundPosition;
    public int bombDelay;
    public int gunDelay;
    public int ticksSinceUsed = 0;
    public boolean varGear = true;
    public boolean varDoor = false;
    public boolean varWing = false;
    public boolean varFlap = false;
    public boolean doorsHaveShut = false;
    public int toggleTimer = 0;
    public int carrierTimer = 0;
    public EnumPlaneMode mode;
    public boolean combatRadar = false;
    public int exitTimer = 5;
    public int accidentRange = 2;
    public float oilNeedleAngle = 0.0f;
    public float oilAfterburnInfluence = 0.0f;
    public float RPMBoostMultiplier = 0.9f;
    public float waterNeedleAngle = 0.0f;
    public float waterAfterburnInfluence = 0.0f;
    public Vector3f wingPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wheelCoverRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingWheelRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f coreWheelPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f coreWheelRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f tailWheelRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f wingFlapRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWingPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWingRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWheelCoverPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWheelCoverRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWingWheelPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWingWheelRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevCoreWheelPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevCoreWheelRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevTailWheelPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevTailWheelRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWingFlapPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevWingFlapRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevDoorPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevDoorRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public float xSpeed = 0.0f;
    public float ySpeed = 0.0f;
    public float zSpeed = 0.0f;
    public float rollSpeed = 0.0f;
    public FlightController control = new FlightController();
    public final QuadcopterPhysics quadcopterPhysics = new QuadcopterPhysics();
    private static final float HELICOPTER_TAKEOFF_ROTOR_THRESHOLD = 0.7f;
    private static final float HELICOPTER_ROTOR_SPOOL_UP = 0.03f;
    private static final float HELICOPTER_ROTOR_SPOOL_DOWN = 0.026f;
    private static final float SEAT_RECOVERY_MPH_TO_METERS_PER_SECOND = 0.44704f;
    private static final float SEAT_RECOVERY_WORLD_SPEED_DIVISOR = 45.0f;
    private static final float SEAT_RECOVERY_WORLD_SPEED_CAP = 1.45f;
    private float legacyHelicopterRotorPower;
    private long helicopterGroundContactTick = Long.MIN_VALUE;
    private boolean helicopterGroundContact;
    public AnimationController anim = new AnimationController();
    public boolean initiatedAnim = false;
    public boolean radarVisible;
    public boolean hasPlaneRadar;
    public float radarRange;
    public int radarPositionOffset;
    public int radarRefreshDelay;
    public boolean digitalRadar = false;
    public boolean isHeli = false;
    public boolean heliHoverMode = false;
    public float heliHoverTargetY = 0.0f;
    public boolean landPlace = true;
    public int slbmFlightType;
    public int slbmDelay;
    public int slbmRange;
    public int slbmStrength;
    public int slbmWarheadType;
    private float radarDetectionRangeMultiplier = 1.0f;
    private int poopooTimer;
    private int testerino = 0;
    private int stukaSoundDelay = 0;
    private boolean crashSequenceSoundPlayed = false;
    private int crashSequenceTicks = 0;
    private boolean fatalCrashImpactHandled = false;
    private UUID remoteDroneOwner;
    private UUID remoteDroneSession;
    private long remoteDroneLastInputTick;
    private static final long REMOTE_DRONE_INPUT_GRACE_TICKS = 400L;
    private boolean remoteDroneForward;
    private boolean remoteDroneBackward;
    private boolean remoteDroneLeft;
    private boolean remoteDroneRight;
    private boolean remoteDroneAscend;
    private boolean remoteDroneDescend;
    private float remoteDroneMouseX;
    private float remoteDroneMouseY;
    private float remoteDroneForwardCommand;
    private float remoteDroneStrafeCommand;
    private float remoteDroneVerticalCommand;
    private float remoteDroneYawCommand;
    private float remoteDronePitchCommand;
    private boolean remoteDroneClientControlled;
    private boolean remoteDroneOperatorCreative;
    private int remoteDroneLastActionSequence;
    private boolean kamikazeDetonated;

    public EntityPlane(World world) {
        super(world);
    }

    public EntityPlane(World world, double x, double y, double z, PlaneType type, DriveableData data) {
        super(world, type, data);
        this.func_70107_b(x, y, z);
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
        this.initType(type, false);
    }

    public EntityPlane(World world, double x, double y, double z, float yaw, float pitch, float roll, PlaneType type, DriveableData data) {
        super(world, type, data);
        this.rotateYaw(yaw + 90.0f);
        this.rotatePitch(pitch);
        this.rotateRoll(roll);
        this.func_70107_b(x, y, z);
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
        this.initType(type, false);
    }

    public EntityPlane(World world, double x, double y, double z, EntityPlayer placer, PlaneType type, DriveableData data) {
        this(world, x, y + 5.625, z, type, data);
        this.rotateYaw(placer.field_70177_z + 90.0f);
        this.rotatePitch(type.restingPitch);
    }

    public EntityPlane(World world, double x, double y, double z, EntityPlayer placer, PlaneType type, DriveableData data, Boolean landPlaced) {
        this(world, x, y + 5.625, z, type, data);
        this.rotateYaw(placer.field_70177_z + 90.0f);
        this.rotatePitch(type.restingPitch);
        this.landPlace = landPlaced;
    }

    public static EntityPlane create(World world, double x, double y, double z, PlaneType type, DriveableData data) {
        return type != null && type.remoteDrone ? new EntityRemoteDronePlane(world, x, y, z, type, data) : new EntityPlane(world, x, y, z, type, data);
    }

    public static EntityPlane create(World world, double x, double y, double z, float yaw, float pitch, float roll, PlaneType type, DriveableData data) {
        return type != null && type.remoteDrone ? new EntityRemoteDronePlane(world, x, y, z, yaw, pitch, roll, type, data) : new EntityPlane(world, x, y, z, yaw, pitch, roll, type, data);
    }

    public static EntityPlane create(World world, double x, double y, double z, EntityPlayer placer, PlaneType type, DriveableData data) {
        return type != null && type.remoteDrone ? new EntityRemoteDronePlane(world, x, y, z, placer, type, data) : new EntityPlane(world, x, y, z, placer, type, data);
    }

    public static EntityPlane create(World world, double x, double y, double z, EntityPlayer placer, PlaneType type, DriveableData data, Boolean landPlaced) {
        return type != null && type.remoteDrone ? new EntityRemoteDronePlane(world, x, y, z, placer, type, data, landPlaced) : new EntityPlane(world, x, y, z, placer, type, data, landPlaced);
    }

    public EntityPlane setOwner(IFaction to) {
        this.owner = to;
        return this;
    }

    @Override
    public void initType(DriveableType type, boolean clientSide) {
        this.fuelTimer = type.fuelTimer;
        this.labjacFuel = type.labjacFuel;
        this.radarVisible = type.radarVisible;
        this.hasPlaneRadar = type.hasPlaneRadar;
        this.digitalRadar = type.digitalRadar;
        this.radarDetectionRangeMultiplier = type.radarDetectionRangeMultiplier;
        this.radarRange = type.radarRange;
        this.radarPositionOffset = type.radarPositionOffset;
        this.radarRefreshDelay = type.radarRefreshDelay;
        this.slbmFlightType = type.slbmFlightType;
        this.slbmDelay = type.slbmDelay;
        this.slbmRange = type.slbmRange;
        this.slbmStrength = type.slbmStrength;
        this.slbmWarheadType = type.slbmWarheadType;
        super.initType(type, clientSide);
        PlaneType planeType = (PlaneType)type;
        EnumPlaneMode enumPlaneMode = this.mode = planeType.mode == EnumPlaneMode.HELI ? EnumPlaneMode.HELI : EnumPlaneMode.PLANE;
        if (planeType.remoteDrone && planeType.remoteDroneFlightMode == EnumRemoteDroneFlightMode.PLANE) {
            this.mode = EnumPlaneMode.PLANE;
        } else if (planeType.remoteDrone && (planeType.remoteDroneFlightMode == EnumRemoteDroneFlightMode.HELICOPTER || planeType.remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER)) {
            this.mode = EnumPlaneMode.HELI;
        }
        if (planeType.mode == EnumPlaneMode.VTOL && planeType.remoteDroneFlightMode == EnumRemoteDroneFlightMode.INHERIT) {
            this.mode = EnumPlaneMode.HELI;
            this.isHeli = true;
        } else {
            this.isHeli = false;
        }
    }

    @Override
    protected void func_70014_b(NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74782_a("Pos", (NBTBase)this.func_70087_a(new double[]{this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v}));
        tag.func_74757_a("VarGear", this.varGear);
        tag.func_74757_a("VarDoor", this.varDoor);
        tag.func_74757_a("VarWing", this.varWing);
        if (this.remoteDroneOwner != null) {
            tag.func_74772_a("RemoteDroneOwnerMost", this.remoteDroneOwner.getMostSignificantBits());
            tag.func_74772_a("RemoteDroneOwnerLeast", this.remoteDroneOwner.getLeastSignificantBits());
        }
    }

    @Override
    protected void func_70037_a(NBTTagCompound tag) {
        super.func_70037_a(tag);
        this.varGear = tag.func_74767_n("VarGear");
        this.varDoor = tag.func_74767_n("VarDoor");
        this.varWing = tag.func_74767_n("VarWing");
        if (tag.func_74764_b("RemoteDroneOwnerMost") && tag.func_74764_b("RemoteDroneOwnerLeast")) {
            this.remoteDroneOwner = new UUID(tag.func_74763_f("RemoteDroneOwnerMost"), tag.func_74763_f("RemoteDroneOwnerLeast"));
        }
    }

    public boolean isRemoteDrone() {
        PlaneType planeType = this.getPlaneType();
        return planeType != null && planeType.remoteDrone;
    }

    @SideOnly(value=Side.CLIENT)
    public void setRemoteDroneClientSessionActive(boolean active) {
        this.remoteDroneClientControlled = active;
        if (active && this.field_70170_p != null) {
            this.remoteDroneLastInputTick = this.field_70170_p.func_82737_E();
        }
        if (!active) {
            this.clearRemoteDroneClientControl();
        }
    }

    public boolean isRemoteControlActive() {
        if (this.field_70170_p.field_72995_K) {
            return this.remoteDroneClientControlled;
        }
        return this.remoteDroneSession != null;
    }

    boolean hasRecentRemoteDroneInput() {
        return this.field_70170_p != null && this.field_70170_p.func_82737_E() - this.remoteDroneLastInputTick <= 400L;
    }

    public boolean bindRemoteDroneController(EntityPlayer player) {
        if (!this.isRemoteDrone() || player == null) {
            return false;
        }
        this.remoteDroneOwner = player.func_110124_au();
        this.remoteDroneSession = null;
        return true;
    }

    public boolean toggleRemoteDroneControl(EntityPlayer player) {
        return this.setRemoteDroneControl(player, !this.isRemoteControlledBy(player));
    }

    public boolean setRemoteDroneControl(EntityPlayer player, boolean active) {
        if (!this.isRemoteDrone() || player == null || this.remoteDroneOwner == null || !this.remoteDroneOwner.equals(player.func_110124_au())) {
            return false;
        }
        if (!active) {
            if (player.func_110124_au().equals(this.remoteDroneSession)) {
                this.remoteDroneSession = null;
            }
            this.remoteDroneRight = false;
            this.remoteDroneLeft = false;
            this.remoteDroneBackward = false;
            this.remoteDroneForward = false;
            this.remoteDroneDescend = false;
            this.remoteDroneAscend = false;
            this.remoteDroneMouseY = 0.0f;
            this.remoteDroneMouseX = 0.0f;
            this.remoteDronePitchCommand = 0.0f;
            this.remoteDroneYawCommand = 0.0f;
            this.remoteDroneVerticalCommand = 0.0f;
            this.remoteDroneStrafeCommand = 0.0f;
            this.remoteDroneForwardCommand = 0.0f;
            this.remoteDroneOperatorCreative = false;
            this.rightMouseHeld = false;
            this.leftMouseHeld = false;
            return false;
        }
        this.remoteDroneSession = player.func_110124_au();
        this.remoteDroneOperatorCreative = player.field_71075_bZ.field_75098_d;
        this.remoteDroneLastInputTick = this.field_70170_p.func_82737_E();
        this.remoteDroneLastActionSequence = 0;
        return true;
    }

    public boolean isRemoteControlledBy(EntityPlayer player) {
        return player != null && this.remoteDroneSession != null && this.remoteDroneSession.equals(player.func_110124_au()) && this.isRemoteControlActive();
    }

    public boolean hasRemoteDroneCreativeOperator() {
        return this.isRemoteControlActive() && this.remoteDroneOperatorCreative;
    }

    public EntityPlayerMP getRemoteDroneOperator() {
        if (this.field_70170_p == null || this.field_70170_p.field_72995_K || !this.isRemoteControlActive() || this.remoteDroneSession == null) {
            return null;
        }
        for (Object candidate : this.field_70170_p.field_73010_i) {
            if (!(candidate instanceof EntityPlayerMP) || !this.remoteDroneSession.equals(((EntityPlayerMP)candidate).func_110124_au())) continue;
            return (EntityPlayerMP)candidate;
        }
        return null;
    }

    public boolean updateRemoteDroneControl(EntityPlayer player, boolean forward, boolean backward, boolean left, boolean right, boolean ascend, boolean descend, float mouseX, float mouseY) {
        if (!(this.isRemoteDrone() && player != null && this.remoteDroneOwner != null && this.remoteDroneOwner.equals(player.func_110124_au()) && this.remoteDroneSession != null && this.remoteDroneSession.equals(player.func_110124_au()))) {
            return false;
        }
        this.remoteDroneForward = forward;
        this.remoteDroneBackward = backward;
        this.remoteDroneLeft = left;
        this.remoteDroneRight = right;
        this.remoteDroneAscend = ascend;
        this.remoteDroneDescend = descend;
        this.remoteDroneOperatorCreative = player.field_71075_bZ.field_75098_d;
        this.remoteDroneMouseX += Math.max(-40.0f, Math.min(40.0f, mouseX));
        this.remoteDroneMouseY += Math.max(-40.0f, Math.min(40.0f, mouseY));
        this.remoteDroneLastInputTick = this.field_70170_p.func_82737_E();
        return true;
    }

    public boolean updateRemoteDroneWeaponState(EntityPlayer player, boolean primaryHeld, boolean secondaryHeld, boolean primaryPressed, boolean secondaryPressed) {
        if (!this.isRemoteControlledBy(player) || this.remoteDroneOwner == null || !this.remoteDroneOwner.equals(player.func_110124_au())) {
            return false;
        }
        this.remoteDroneLastInputTick = this.field_70170_p.func_82737_E();
        this.leftMouseHeld = primaryHeld;
        this.rightMouseHeld = secondaryHeld;
        PlaneType planeType = this.getPlaneType();
        if (primaryPressed && planeType != null && planeType.kamikaze && planeType.kamikazeManualDetonation && this.field_70173_aa >= planeType.kamikazeArmDelay) {
            this.detonateKamikaze(planeType, this.field_70165_t, this.field_70163_u, this.field_70161_v);
            return true;
        }
        DriveableType type = this.getDriveableType();
        if (primaryPressed && type.modePrimary == EnumFireMode.SEMIAUTO) {
            this.shoot(false, false);
        }
        if (secondaryPressed && type.modeSecondary == EnumFireMode.SEMIAUTO) {
            this.shoot(true, false);
        }
        return true;
    }

    public boolean handleRemoteDroneAction(EntityPlayer player, int key, int sequence) {
        if (this.field_70170_p.field_72995_K || !this.isRemoteControlledBy(player) || sequence <= this.remoteDroneLastActionSequence) {
            return false;
        }
        this.remoteDroneLastActionSequence = sequence;
        this.remoteDroneLastInputTick = this.field_70170_p.func_82737_E();
        PlaneType type = this.getPlaneType();
        if (type == null) {
            return false;
        }
        switch (key) {
            case 13: {
                if (this.toggleTimer <= 0 && this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u - 3.0), (int)this.field_70161_v) && type.needsGear) {
                    this.varGear = !this.varGear;
                    this.toggleTimer = 10;
                    player.func_145747_a((IChatComponent)new ChatComponentText("Landing gear " + (this.varGear ? "down" : "up")));
                }
                return true;
            }
            case 14: {
                if (this.toggleTimer <= 0) {
                    this.varDoor = !this.varDoor;
                    this.toggleTimer = 10;
                    if (type.hasDoor) {
                        player.func_145747_a((IChatComponent)new ChatComponentText("Doors " + (this.varDoor ? "open" : "closed")));
                    }
                }
                return true;
            }
            case 15: {
                if (this.toggleTimer <= 0) {
                    if (type.mode == EnumPlaneMode.VTOL) {
                        this.mode = this.mode == EnumPlaneMode.HELI ? EnumPlaneMode.PLANE : EnumPlaneMode.HELI;
                        player.func_145747_a((IChatComponent)new ChatComponentText(this.mode == EnumPlaneMode.HELI ? "Entering hover mode" : "Entering plane mode"));
                    } else if (type.mode == EnumPlaneMode.HELI) {
                        this.heliHoverMode = !this.heliHoverMode;
                        this.heliHoverTargetY = (float)this.field_70163_u;
                        player.func_145747_a((IChatComponent)new ChatComponentText(this.heliHoverMode ? "Hover hold enabled" : "Hover hold disabled"));
                    } else {
                        this.varFlap = !this.varFlap;
                        player.func_145747_a((IChatComponent)new ChatComponentText(this.varFlap ? "Landing flaps deployed" : "Landing flaps retracted"));
                    }
                    this.toggleTimer = 10;
                }
                return true;
            }
            case 16: {
                if (this.toggleTimer <= 0 && type.hasAfterBurner) {
                    this.afterBurning = !this.afterBurning;
                    this.toggleTimer = 10;
                    player.func_145747_a((IChatComponent)new ChatComponentText(type.afterBurnName + (this.afterBurning ? " activated" : " deactivated")));
                    if (type.AfterburnWing || type.AfterburnWingFlipped) {
                        this.varWing = type.AfterburnWing ? this.afterBurning : !this.afterBurning;
                        this.anim.changeState(this.varWing ? 0 : 1);
                    }
                }
                return true;
            }
            case 18: 
            case 33: 
            case 34: {
                return this.pressKey(key, player);
            }
            case 35: {
                if (this.toggleTimer <= 0 && type.hasPlaneRadar) {
                    this.activeRadar = !this.activeRadar;
                    this.toggleTimer = 10;
                    player.func_145747_a((IChatComponent)new ChatComponentText("Radar Mode : " + (this.activeRadar ? "active" : "passive")));
                }
                return true;
            }
            case 36: {
                return this.cycleRemoteDroneMissile();
            }
            case 41: {
                return this.switchRemoteDroneTarget(player);
            }
            case 32: 
            case 42: {
                return this.seats != null && this.seats.length > 0 && this.seats[0] != null && this.seats[0].pressKey(key, player);
            }
        }
        return false;
    }

    private boolean cycleRemoteDroneMissile() {
        if (System.currentTimeMillis() - this.lastshellswitchedat <= 500L) {
            return false;
        }
        this.lastshellswitchedat = System.currentTimeMillis();
        ArrayList<ItemStack> loaded = new ArrayList<ItemStack>();
        for (ItemStack stack : this.driveableData.missiles) {
            if (stack == null) continue;
            loaded.add(stack);
        }
        if (loaded.size() < 2) {
            return loaded.size() == 1;
        }
        ItemStack[] rotated = new ItemStack[this.type.numMissileSlots];
        for (int i = 1; i < loaded.size(); ++i) {
            rotated[i - 1] = (ItemStack)loaded.get(i);
        }
        rotated[loaded.size() - 1] = (ItemStack)loaded.get(0);
        this.driveableData.missiles = rotated;
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0, this.field_71093_bK, "AnalogComputerSound", false);
        PacketPlaySound.sendSoundPacketToListener(this.getRemoteDroneOperator(), this.field_70165_t, this.field_70163_u, this.field_70161_v, "AnalogComputerSound", false, false, 0, 4.0f, "");
        return true;
    }

    private boolean switchRemoteDroneTarget(EntityPlayer player) {
        if (this.driveableData.targetSwitchTimer > 0) {
            return false;
        }
        if (!(this.type.lockOnToPlanes || this.type.lockOnToVehicles || this.type.lockOnToMechas || this.type.lockOnToLivings || this.type.lockOnToPlayers)) {
            return false;
        }
        if (this.LockedTarget != null && this.ToggleLocked != null) {
            Entity temporary = this.ToggleLocked;
            this.ToggleLocked = this.LockedTarget;
            this.LockedTarget = temporary;
            player.func_145747_a((IChatComponent)new ChatComponentText("Switching Target"));
        } else if (this.LockedTarget != null) {
            this.ToggleLocked = this.LockedTarget;
            this.LockedTarget = null;
            player.func_145747_a((IChatComponent)new ChatComponentText("Acquiring Target to Switch to"));
        } else if (this.ToggleLocked != null) {
            this.LockedTarget = this.ToggleLocked;
            player.func_145747_a((IChatComponent)new ChatComponentText("Switching Target"));
        } else {
            player.func_145747_a((IChatComponent)new ChatComponentText("No Valid Targets to Switch to"));
        }
        this.driveableData.targetSwitchTimer = 10;
        return true;
    }

    @Override
    protected boolean hasVirtualPilotWeaponControl() {
        return this.isRemoteDrone() && this.isRemoteControlActive();
    }

    @Override
    protected EntityLivingBase getPilotWeaponShooter() {
        EntityLivingBase mounted = super.getPilotWeaponShooter();
        if (mounted != null) {
            return mounted;
        }
        return this.getRemoteDroneOperator();
    }

    @SideOnly(value=Side.CLIENT)
    public void updateRemoteDroneClientControl(boolean forward, boolean backward, boolean left, boolean right, boolean ascend, boolean descend, float mouseX, float mouseY, boolean creativeOperator) {
        if (!this.isRemoteDrone()) {
            return;
        }
        this.remoteDroneClientControlled = true;
        this.remoteDroneForward = forward;
        this.remoteDroneBackward = backward;
        this.remoteDroneLeft = left;
        this.remoteDroneRight = right;
        this.remoteDroneAscend = ascend;
        this.remoteDroneDescend = descend;
        this.remoteDroneOperatorCreative = creativeOperator;
        this.remoteDroneMouseX += Math.max(-40.0f, Math.min(40.0f, mouseX));
        this.remoteDroneMouseY += Math.max(-40.0f, Math.min(40.0f, mouseY));
        this.remoteDroneLastInputTick = this.field_70170_p.func_82737_E();
    }

    @SideOnly(value=Side.CLIENT)
    public void clearRemoteDroneClientControl() {
        this.remoteDroneClientControlled = false;
        this.remoteDroneRight = false;
        this.remoteDroneLeft = false;
        this.remoteDroneBackward = false;
        this.remoteDroneForward = false;
        this.remoteDroneDescend = false;
        this.remoteDroneAscend = false;
        this.remoteDroneMouseY = 0.0f;
        this.remoteDroneMouseX = 0.0f;
        this.remoteDroneOperatorCreative = false;
    }

    private void tickRemoteDroneControl() {
        float collectiveRate;
        if (!this.isRemoteDrone()) {
            return;
        }
        if (!this.isRemoteControlActive()) {
            if (!this.field_70170_p.field_72995_K) {
                this.remoteDroneSession = null;
            } else {
                this.remoteDroneClientControlled = false;
            }
            this.remoteDroneRight = false;
            this.remoteDroneLeft = false;
            this.remoteDroneBackward = false;
            this.remoteDroneForward = false;
            this.remoteDroneDescend = false;
            this.remoteDroneAscend = false;
            this.remoteDroneMouseY = 0.0f;
            this.remoteDroneMouseX = 0.0f;
            this.remoteDronePitchCommand = 0.0f;
            this.remoteDroneYawCommand = 0.0f;
            this.remoteDroneVerticalCommand = 0.0f;
            this.remoteDroneStrafeCommand = 0.0f;
            this.remoteDroneForwardCommand = 0.0f;
            this.remoteDroneOperatorCreative = false;
            this.rightMouseHeld = false;
            this.leftMouseHeld = false;
            return;
        }
        if (!this.hasRecentRemoteDroneInput()) {
            this.remoteDroneRight = false;
            this.remoteDroneLeft = false;
            this.remoteDroneBackward = false;
            this.remoteDroneForward = false;
            this.remoteDroneDescend = false;
            this.remoteDroneAscend = false;
            this.remoteDroneMouseY = 0.0f;
            this.remoteDroneMouseX = 0.0f;
            this.remoteDronePitchCommand = 0.0f;
            this.remoteDroneYawCommand = 0.0f;
            this.remoteDroneVerticalCommand = 0.0f;
            this.remoteDroneStrafeCommand = 0.0f;
            this.remoteDroneForwardCommand = 0.0f;
            this.remoteDroneOperatorCreative = false;
            this.rightMouseHeld = false;
            this.leftMouseHeld = false;
            return;
        }
        PlaneType planeType = this.getPlaneType();
        if (planeType.remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER) {
            this.remoteDroneForwardCommand = (this.remoteDroneForward ? 1.0f : 0.0f) - (this.remoteDroneBackward ? 1.0f : 0.0f);
            this.remoteDroneStrafeCommand = (this.remoteDroneLeft ? 1.0f : 0.0f) - (this.remoteDroneRight ? 1.0f : 0.0f);
            this.remoteDroneVerticalCommand = (this.remoteDroneAscend ? 1.0f : 0.0f) - (this.remoteDroneDescend ? 1.0f : 0.0f);
            this.remoteDroneYawCommand = Math.max(-planeType.quadcopterYawRate, Math.min(planeType.quadcopterYawRate, this.remoteDroneMouseX * 0.5f));
            this.remoteDronePitchCommand = Math.max(-planeType.quadcopterYawRate, Math.min(planeType.quadcopterYawRate, -this.remoteDroneMouseY * 0.5f));
            this.remoteDroneMouseY = 0.0f;
            this.remoteDroneMouseX = 0.0f;
            return;
        }
        boolean helicopter = this.mode == EnumPlaneMode.HELI || this.mode == EnumPlaneMode.VTOL;
        float f = collectiveRate = helicopter ? 0.002f : 0.02f;
        if (this.remoteDroneForward) {
            this.throttle = Math.min(1.0f, this.throttle + collectiveRate);
        }
        if (this.remoteDroneBackward) {
            this.throttle = Math.max(planeType.maxNegativeThrottle == 0.0f ? 0.0f : -1.0f, this.throttle - (helicopter ? 0.005f : 0.02f));
        }
        if (this.remoteDroneLeft) {
            this.flapsYaw -= 1.0f;
        }
        if (this.remoteDroneRight) {
            this.flapsYaw += 1.0f;
        }
        if (this.remoteDroneAscend) {
            this.flapsPitchLeft += 1.0f;
            this.flapsPitchRight += 1.0f;
            this.ySpeed += 1.0f;
        }
        if (this.remoteDroneDescend) {
            this.flapsPitchLeft -= 1.0f;
            this.flapsPitchRight -= 1.0f;
            this.ySpeed -= 1.0f;
        }
        this.flapsPitchLeft -= 0.01f * this.remoteDroneMouseY;
        this.flapsPitchRight -= 0.01f * this.remoteDroneMouseY;
        this.flapsPitchLeft -= 0.01f * this.remoteDroneMouseX;
        this.flapsPitchRight += 0.01f * this.remoteDroneMouseX;
        this.remoteDroneMouseX = 0.0f;
        this.remoteDroneMouseY = 0.0f;
    }

    float getRemoteDroneForwardCommand() {
        return this.remoteDroneForwardCommand;
    }

    float getRemoteDroneStrafeCommand() {
        return this.remoteDroneStrafeCommand;
    }

    float getRemoteDroneVerticalCommand() {
        return this.remoteDroneVerticalCommand;
    }

    float getRemoteDroneYawCommand() {
        return this.remoteDroneYawCommand;
    }

    float getRemoteDronePitchCommand() {
        return this.remoteDronePitchCommand;
    }

    @Override
    public boolean func_70112_a(double d) {
        return super.func_70112_a(d);
    }

    private float getPartHealthRatio(EnumDriveablePart partType) {
        if (this.getDriveableData() == null || this.getDriveableData().parts == null) {
            return 1.0f;
        }
        DriveablePart part = this.getDriveableData().parts.get((Object)partType);
        if (part == null || part.maxHealth <= 0) {
            return 1.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, (float)part.health / (float)part.maxHealth));
    }

    private boolean isHeliCrashSoundTriggered() {
        return !this.isPartIntact(EnumDriveablePart.core) || !this.isPartIntact(EnumDriveablePart.airframe) || !this.isPartIntact(EnumDriveablePart.tail) || !this.isPartIntact(EnumDriveablePart.blades) || this.getPartHealthRatio(EnumDriveablePart.engine) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.engine2) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.engine3) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.engine4) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.engine5) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.engine6) <= 0.0f;
    }

    private boolean isPlaneCrashSoundTriggered() {
        return this.control.doomsday > 0.0f || !this.isPartIntact(EnumDriveablePart.core) || !this.isPartIntact(EnumDriveablePart.airframe) || !this.isPartIntact(EnumDriveablePart.tail) || !this.isPartIntact(EnumDriveablePart.leftWing) || !this.isPartIntact(EnumDriveablePart.rightWing);
    }

    private void updateCrashSequenceSound() {
        String sound;
        boolean helicopter;
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        if (this.crashSequenceSoundPlayed) {
            if (this.crashSequenceTicks < Integer.MAX_VALUE) {
                ++this.crashSequenceTicks;
            }
            return;
        }
        PlaneType planeType = this.getPlaneType();
        if (planeType == null) {
            return;
        }
        boolean bl = helicopter = this.mode == EnumPlaneMode.HELI;
        if (!(!helicopter ? this.isPlaneCrashSoundTriggered() : this.isHeliCrashSoundTriggered())) {
            return;
        }
        this.crashSequenceSoundPlayed = true;
        this.crashSequenceTicks = 1;
        String string = sound = helicopter ? planeType.heliCrashSound : planeType.planeCrashSound;
        if (sound != null && !sound.isEmpty()) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, planeType.crashSoundRange, this.field_71093_bK, sound, false, false, 0, this.getCrashSoundCause());
            PacketPlaySound.sendSoundPacketToListener(this.getRemoteDroneOperator(), this.field_70165_t, this.field_70163_u, this.field_70161_v, sound, false, false, 0, planeType.crashSoundRange, this.getCrashSoundCause());
        }
    }

    private String getCrashSoundCause() {
        return "aircraftCrash:" + this.func_145782_y();
    }

    private boolean hasFatalCrashGroundContact() {
        if (this.field_70181_x > 0.05) {
            return false;
        }
        AxisAlignedBB impactBox = this.field_70121_D.func_72314_b(1.25, 0.05, 1.25).func_72317_d(0.0, -0.12, 0.0);
        ArrayList<AxisAlignedBB> terrainCollisions = new ArrayList<AxisAlignedBB>();
        return this.hasTerrainCollision(impactBox, terrainCollisions);
    }

    private boolean hasTerrainCollision(AxisAlignedBB probe, List<AxisAlignedBB> terrainCollisions) {
        terrainCollisions.clear();
        int minX = MathHelper.func_76128_c((double)probe.field_72340_a);
        int maxX = MathHelper.func_76128_c((double)(probe.field_72336_d + 1.0));
        int minY = MathHelper.func_76128_c((double)probe.field_72338_b);
        int maxY = MathHelper.func_76128_c((double)(probe.field_72337_e + 1.0));
        int minZ = MathHelper.func_76128_c((double)probe.field_72339_c);
        int maxZ = MathHelper.func_76128_c((double)(probe.field_72334_f + 1.0));
        for (int x = minX; x < maxX; ++x) {
            for (int y = minY; y < maxY; ++y) {
                for (int z = minZ; z < maxZ; ++z) {
                    Block block = this.field_70170_p.func_147439_a(x, y, z);
                    block.func_149743_a(this.field_70170_p, x, y, z, probe, terrainCollisions, (Entity)this);
                    if (terrainCollisions.isEmpty()) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasHelicopterGroundContact() {
        long tick;
        if (this.mounted || this.onDeck) {
            return true;
        }
        long l = tick = this.field_70170_p == null ? (long)this.field_70173_aa : this.field_70170_p.func_82737_E();
        if (this.helicopterGroundContactTick == tick) {
            return this.helicopterGroundContact;
        }
        this.helicopterGroundContactTick = tick;
        this.helicopterGroundContact = false;
        ArrayList<AxisAlignedBB> terrainCollisions = new ArrayList<AxisAlignedBB>();
        if (this.wheels != null) {
            for (EntityWheel wheel : this.wheels) {
                AxisAlignedBB wheelProbe;
                if (wheel == null || wheel.field_70121_D == null || !this.hasTerrainCollision(wheelProbe = wheel.field_70121_D.func_72314_b(0.08, 0.04, 0.08).func_72317_d(0.0, -0.18, 0.0), terrainCollisions)) continue;
                this.helicopterGroundContact = true;
                return true;
            }
        }
        AxisAlignedBB bodyProbe = this.field_70121_D.func_72314_b(0.2, 0.04, 0.2).func_72317_d(0.0, -0.18, 0.0);
        this.helicopterGroundContact = this.hasTerrainCollision(bodyProbe, terrainCollisions);
        return this.helicopterGroundContact;
    }

    public float getHelicopterRotorPower() {
        return this.legacyHelicopterRotorPower;
    }

    public boolean isHelicopterGroundControlLocked() {
        return this.mode == EnumPlaneMode.HELI && this.hasHelicopterGroundContact() && this.getHelicopterRotorPower() < 0.7f;
    }

    public boolean isHelicopterTakeoffLocked() {
        return this.mode == EnumPlaneMode.HELI && this.hasHelicopterGroundContact() && this.getHelicopterRotorPower() < 0.7f;
    }

    private void updateLegacyHelicopterRotorPower(PlaneType planeType, boolean canThrust) {
        float rate;
        if (this.mode != EnumPlaneMode.HELI || planeType == null || planeType.remoteDrone && planeType.remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER) {
            return;
        }
        boolean occupied = this.seats != null && this.seats.length > 0 && this.seats[0] != null && this.seats[0].field_70153_n != null || this.isRemoteControlActive();
        boolean intact = this.isPartIntact(EnumDriveablePart.core) && this.isPartIntact(EnumDriveablePart.airframe) && this.isPartIntact(EnumDriveablePart.blades);
        float target = occupied && canThrust && intact && this.throttle > 0.01f ? 1.0f : 0.0f;
        float f = rate = target > this.legacyHelicopterRotorPower ? 0.03f : 0.026f;
        if (this.legacyHelicopterRotorPower < target) {
            this.legacyHelicopterRotorPower = Math.min(target, this.legacyHelicopterRotorPower + Math.max(0.0f, rate));
        } else if (this.legacyHelicopterRotorPower > target) {
            this.legacyHelicopterRotorPower = Math.max(target, this.legacyHelicopterRotorPower - Math.max(0.0f, rate));
        }
    }

    public void applyHelicopterRotorPowerNetworkState(float rotorPower) {
        if (!Float.isNaN(rotorPower) && !Float.isInfinite(rotorPower)) {
            this.legacyHelicopterRotorPower = Math.max(0.0f, Math.min(1.0f, rotorPower));
        }
    }

    public void restoreFlightAfterSeatRecovery() {
        PlaneType planeType = this.getPlaneType();
        if (planeType == null || this.control == null || this.field_70128_L || this.legitimateDeathInProgress || this.isRemoteDrone()) {
            return;
        }
        this.throttle = 1.0f;
        this.control.throttle = 1.0f;
        if (this.mode == EnumPlaneMode.HELI) {
            return;
        }
        float minimumTakeoffMPH = Math.max(0.0f, planeType.takeoffSpeed);
        if (!Float.isNaN(this.control.nuTakeoffMPH) && !Float.isInfinite(this.control.nuTakeoffMPH)) {
            minimumTakeoffMPH = Math.max(minimumTakeoffMPH, this.control.nuTakeoffMPH);
        }
        float minimumAirSpeed = minimumTakeoffMPH * 0.44704f;
        if (Float.isNaN(this.control.V) || Float.isInfinite(this.control.V) || this.control.V < minimumAirSpeed) {
            this.control.V = minimumAirSpeed;
        }
        this.control.acceleration = 1.0f;
        if (this.mounted || this.axes == null || minimumAirSpeed <= 0.0f) {
            return;
        }
        Vector3f forward = (Vector3f)this.axes.getXAxis().normalise();
        if (Float.isNaN(forward.x) || Float.isNaN(forward.y) || Float.isNaN(forward.z) || Float.isInfinite(forward.x) || Float.isInfinite(forward.y) || Float.isInfinite(forward.z)) {
            return;
        }
        double minimumWorldSpeed = Math.min(1.45f, minimumAirSpeed / 45.0f);
        double forwardSpeed = this.field_70159_w * (double)forward.x + this.field_70181_x * (double)forward.y + this.field_70179_y * (double)forward.z;
        if (Double.isNaN(forwardSpeed) || Double.isInfinite(forwardSpeed)) {
            this.field_70179_y = 0.0;
            this.field_70181_x = 0.0;
            this.field_70159_w = 0.0;
            forwardSpeed = 0.0;
        }
        if (forwardSpeed < minimumWorldSpeed) {
            double recoveryBoost = minimumWorldSpeed - forwardSpeed;
            this.field_70159_w += (double)forward.x * recoveryBoost;
            this.field_70181_x += (double)forward.y * recoveryBoost;
            this.field_70179_y += (double)forward.z * recoveryBoost;
            this.lastPos = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        }
    }

    private void updateKamikazeImpact() {
        DamageSource source;
        MovingObjectPosition blockHit;
        PlaneType type = this.getPlaneType();
        if (this.field_70170_p.field_72995_K || this.kamikazeDetonated || type == null || !type.kamikaze || this.field_70173_aa < type.kamikazeArmDelay) {
            return;
        }
        double dx = this.field_70165_t - this.field_70169_q;
        double dy = this.field_70163_u - this.field_70167_r;
        double dz = this.field_70161_v - this.field_70166_s;
        double travelSq = dx * dx + dy * dy + dz * dz;
        double speed = Math.max(Math.sqrt(travelSq), Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y));
        if (speed < (double)type.kamikazeImpactSpeed || travelSq < 1.0E-8) {
            return;
        }
        Vec3 start = Vec3.func_72443_a((double)this.field_70169_q, (double)this.field_70167_r, (double)this.field_70166_s);
        Vec3 end = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v);
        float closest = Float.POSITIVE_INFINITY;
        Object driveableHit = null;
        EnumDriveablePart driveablePart = null;
        EntityLivingBase livingHit = null;
        if (type.kamikazeDetonateOnBlockImpact && (blockHit = this.field_70170_p.func_72901_a(start, end, false)) != null && blockHit.field_72307_f != null) {
            closest = (float)(start.func_72438_d(blockHit.field_72307_f) / Math.sqrt(travelSq));
        }
        AxisAlignedBB swept = AxisAlignedBB.func_72330_a((double)(Math.min(this.field_70169_q, this.field_70165_t) - 16.0), (double)(Math.min(this.field_70167_r, this.field_70163_u) - 16.0), (double)(Math.min(this.field_70166_s, this.field_70161_v) - 16.0), (double)(Math.max(this.field_70169_q, this.field_70165_t) + 16.0), (double)(Math.max(this.field_70167_r, this.field_70163_u) + 16.0), (double)(Math.max(this.field_70166_s, this.field_70161_v) + 16.0));
        Vector3f origin = new Vector3f((float)this.field_70169_q, (float)this.field_70167_r, (float)this.field_70166_s);
        Vector3f travel = new Vector3f((float)dx, (float)dy, (float)dz);
        if (type.kamikazeDetonateOnDriveableImpact) {
            List driveables = this.field_70170_p.func_72872_a(EntityDriveable.class, swept);
            for (Object candidate : driveables) {
                float broadHit;
                if (candidate == null || candidate == this || ((EntityDriveable)candidate).field_70128_L) continue;
                ArrayList<BulletHit> hits = ((EntityDriveable)candidate).attackFromBulletClassic(origin, travel, false);
                boolean preciseHit = false;
                for (BulletHit hit : hits) {
                    if (!(hit instanceof DriveableHit) || !(hit.intersectTime >= 0.0f) || !(hit.intersectTime <= 1.0f)) continue;
                    preciseHit = true;
                    if (!(hit.intersectTime < closest)) continue;
                    closest = hit.intersectTime;
                    driveableHit = candidate;
                    driveablePart = ((DriveableHit)hit).part;
                    livingHit = null;
                }
                if (preciseHit || !((broadHit = EntityPlane.getKamikazeBroadImpactTime((EntityDriveable)candidate, start, end)) >= 0.0f) || !(broadHit <= 1.0f) || !(broadHit < closest)) continue;
                closest = broadHit;
                driveableHit = candidate;
                driveablePart = null;
                livingHit = null;
            }
        }
        if (type.kamikazeDetonateOnEntityImpact) {
            AxisAlignedBB livingSweep = AxisAlignedBB.func_72330_a((double)(Math.min(this.field_70169_q, this.field_70165_t) - 0.75), (double)(Math.min(this.field_70167_r, this.field_70163_u) - 0.75), (double)(Math.min(this.field_70166_s, this.field_70161_v) - 0.75), (double)(Math.max(this.field_70169_q, this.field_70165_t) + 0.75), (double)(Math.max(this.field_70167_r, this.field_70163_u) + 0.75), (double)(Math.max(this.field_70166_s, this.field_70161_v) + 0.75));
            List livingEntities = this.field_70170_p.func_72872_a(EntityLivingBase.class, livingSweep);
            for (EntityLivingBase candidate : livingEntities) {
                if (candidate == null || candidate.field_70128_L || this.isMountedEntity((Entity)candidate)) continue;
                AxisAlignedBB box = candidate.field_70121_D.func_72314_b(0.35, 0.35, 0.35);
                MovingObjectPosition intercept = box.func_72327_a(start, end);
                float time = Float.POSITIVE_INFINITY;
                if (box.func_72318_a(start)) {
                    time = 0.0f;
                } else if (intercept != null && intercept.field_72307_f != null) {
                    time = (float)(start.func_72438_d(intercept.field_72307_f) / Math.sqrt(travelSq));
                }
                if (!(time >= 0.0f) || !(time <= 1.0f) || !(time < closest)) continue;
                closest = time;
                livingHit = candidate;
                driveableHit = null;
                driveablePart = null;
            }
        }
        if (closest == Float.POSITIVE_INFINITY) {
            return;
        }
        double impactX = this.field_70169_q + dx * (double)closest;
        double impactY = this.field_70167_r + dy * (double)closest;
        double impactZ = this.field_70166_s + dz * (double)closest;
        EntityPlayerMP operator = this.getRemoteDroneOperator();
        DamageSource damageSource = source = operator == null ? DamageSource.field_76377_j : DamageSource.func_76365_a((EntityPlayer)operator);
        if (driveableHit != null && driveablePart != null) {
            float damage = driveableHit instanceof EntityPlane ? type.kamikazeDamageVsPlanes : type.kamikazeDamageVsVehicles;
            DriveablePart hitPart = ((EntityDriveable)driveableHit).getDriveableData().parts.get((Object)driveablePart);
            if (hitPart != null) {
                int armor;
                int n = armor = type.kamikazeHEAT ? hitPart.compArmor : hitPart.armor;
                if (armor > 0 && (float)type.kamikazeArmorPen <= (float)armor * 0.9f) {
                    damage = 0.0f;
                } else if (armor > 0 && type.kamikazeArmorPen <= armor) {
                    damage *= 0.5f;
                }
            }
            if (damage > 0.0f) {
                ((EntityDriveable)driveableHit).lastAtkEntity = operator;
                ((EntityDriveable)driveableHit).recordVehicleKillAttribution((Entity)operator, null, 0);
                ((EntityDriveable)driveableHit).attackPart(driveablePart, source, damage);
                ((EntityDriveable)driveableHit).checkPartsWhenAttacked();
                FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage((EntityDriveable)driveableHit), ((EntityDriveable)driveableHit).field_70165_t, ((EntityDriveable)driveableHit).field_70163_u, ((EntityDriveable)driveableHit).field_70161_v, 256.0f, ((EntityDriveable)driveableHit).field_71093_bK);
            }
        }
        this.func_70107_b(impactX, impactY, impactZ);
        this.detonateKamikaze(type, impactX, impactY, impactZ, livingHit);
    }

    private static float getKamikazeBroadImpactTime(EntityDriveable target, Vec3 start, Vec3 end) {
        if (target == null || target.getDriveableType() == null || start == null || end == null) {
            return Float.POSITIVE_INFINITY;
        }
        double radius = Math.max(1.5, (double)target.getDriveableType().getRenderBoundsRadius() + 0.35);
        double vx = end.field_72450_a - start.field_72450_a;
        double vy = end.field_72448_b - start.field_72448_b;
        double vz = end.field_72449_c - start.field_72449_c;
        double ox = start.field_72450_a - target.field_70165_t;
        double oy = start.field_72448_b - target.field_70163_u;
        double oz = start.field_72449_c - target.field_70161_v;
        double a = vx * vx + vy * vy + vz * vz;
        if (a < 1.0E-8) {
            return ox * ox + oy * oy + oz * oz <= radius * radius ? 0.0f : Float.POSITIVE_INFINITY;
        }
        double c = ox * ox + oy * oy + oz * oz - radius * radius;
        if (c <= 0.0) {
            return 0.0f;
        }
        double b = 2.0 * (ox * vx + oy * vy + oz * vz);
        double discriminant = b * b - 4.0 * a * c;
        if (discriminant < 0.0) {
            return Float.POSITIVE_INFINITY;
        }
        return (float)((-b - Math.sqrt(discriminant)) / (2.0 * a));
    }

    @Override
    protected boolean canBreakBlocksOnCollision() {
        PlaneType type = this.getPlaneType();
        return !this.isRemoteDrone() || type == null || type.remoteDroneBreakBlocks;
    }

    private void detonateKamikaze(PlaneType type, double explosionX, double explosionY, double explosionZ) {
        this.detonateKamikaze(type, explosionX, explosionY, explosionZ, null);
    }

    private void detonateKamikaze(PlaneType type, double explosionX, double explosionY, double explosionZ, EntityLivingBase directLivingHit) {
        if (this.kamikazeDetonated || type == null) {
            return;
        }
        this.kamikazeDetonated = true;
        EntityPlayerMP operator = this.getRemoteDroneOperator();
        if (type.kamikazeExplosionRadius > 0.0f) {
            new FlansModExplosion(this.field_70170_p, this, (EntityPlayer)operator, type, explosionX, explosionY, explosionZ, type.kamikazeExplosionRadius, TeamsManager.explosions && type.kamikazeExplosionBreaksBlocks, type.kamikazeExplosionDamageVsLiving, type.kamikazeExplosionDamageVsPlayer, type.kamikazeExplosionDamageVsPlane, type.kamikazeExplosionDamageVsVehicle, 8, 8);
        }
        if (directLivingHit != null && !directLivingHit.field_70128_L && type.kamikazeDamageVsLiving > 0.0f) {
            directLivingHit.field_70172_ad = 0;
            directLivingHit.func_70097_a(operator == null ? DamageSource.field_76377_j : DamageSource.func_76365_a((EntityPlayer)operator), type.kamikazeDamageVsLiving);
        }
        this.func_70106_y();
    }

    private void updateFatalCrashGroundImpact() {
        if (this.field_70170_p.field_72995_K || this.fatalCrashImpactHandled || !this.crashSequenceSoundPlayed || this.crashSequenceTicks < 12 || !this.hasFatalCrashGroundContact()) {
            return;
        }
        PlaneType planeType = this.getPlaneType();
        if (planeType == null) {
            return;
        }
        this.fatalCrashImpactHandled = true;
        PacketPlaySound.sendStopSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, planeType.crashSoundRange, this.field_71093_bK, this.getCrashSoundCause());
        DriveablePart core = this.getDriveableData().parts.get((Object)EnumDriveablePart.core);
        if (core != null && !core.dead && core.maxHealth > 0) {
            Entity previousAttacker = this.lastAtkEntity;
            core.attack(Math.max(1.0f, (float)core.health + 1.0f), false);
            this.lastAtkEntity = previousAttacker;
            this.checkPartsWhenAttacked();
            this.checkParts();
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
        }
    }

    @Override
    protected boolean shouldDeferCoreDestruction() {
        PlaneType planeType = this.getPlaneType();
        return !this.fatalCrashImpactHandled && planeType != null && this.mode == EnumPlaneMode.HELI && planeType.heliCrashEffects;
    }

    private DriveablePart getHeliCrashPart(EnumDriveablePart partType) {
        if (this.getDriveableData() == null || this.getDriveableData().parts == null) {
            return null;
        }
        DriveablePart part = this.getDriveableData().parts.get((Object)partType);
        return part != null && part.box != null && part.maxHealth > 0 ? part : null;
    }

    private boolean isHeliCrashPartDamaged(EnumDriveablePart partType, float smokeHealth) {
        DriveablePart part = this.getHeliCrashPart(partType);
        float threshold = Math.max(0.0f, Math.min(0.5f, smokeHealth));
        return part != null && (part.onFire || part.health <= 0 || part.health > 0 && part.health < part.maxHealth && (float)part.health < (float)part.maxHealth * threshold);
    }

    private boolean isHeliCrashDamaged(PlaneType type) {
        if (type == null || this.mode != EnumPlaneMode.HELI) {
            return false;
        }
        return !this.isPartIntact(EnumDriveablePart.tail) || this.isHeliCrashPartDamaged(EnumDriveablePart.engine, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.engine2, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.engine3, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.engine4, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.engine5, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.engine6, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.tail, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.core, type.heliCrashSmokeHealth) || this.isHeliCrashPartDamaged(EnumDriveablePart.airframe, type.heliCrashSmokeHealth);
    }

    private boolean shouldHeliSpinOut() {
        return this.mode == EnumPlaneMode.HELI && (!this.isPartIntact(EnumDriveablePart.tail) || this.getPartHealthRatio(EnumDriveablePart.core) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.airframe) <= 0.0f);
    }

    private void spawnHeliCrashParticleAt(Vector3f localPos, String particleName, float speed) {
        Vector3f pos = this.axes.findLocalVectorGlobally(localPos);
        Vector3f drift = this.axes.findLocalVectorGlobally(new Vector3f((this.field_70146_Z.nextFloat() - 0.5f) * speed, -speed, (this.field_70146_Z.nextFloat() - 0.5f) * speed));
        FlansMod.proxy.spawnParticle(particleName, this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, drift.x, drift.y, drift.z);
    }

    private void spawnHeliCrashParticleInPart(EnumDriveablePart partType, PlaneType type) {
        DriveablePart part = this.getHeliCrashPart(partType);
        float threshold = Math.max(0.0f, Math.min(0.5f, type.heliCrashSmokeHealth));
        if (part == null || !part.onFire && (part.health >= part.maxHealth || (float)part.health >= (float)part.maxHealth * threshold)) {
            return;
        }
        Vector3f localPos = new Vector3f(part.box.x + this.field_70146_Z.nextFloat() * part.box.w, part.box.y + this.field_70146_Z.nextFloat() * part.box.h, part.box.z + this.field_70146_Z.nextFloat() * part.box.d);
        Vector3f pos = this.axes.findLocalVectorGlobally(localPos);
        String particle = part.onFire || part.health <= 0 || part.health < part.maxHealth / 4 ? "flansmod.fmflame" : "flansmod.fmsmoke";
        FlansMod.proxy.spawnParticle(particle, this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, this.field_70159_w * 0.2, 0.03 + this.field_70146_Z.nextDouble() * 0.05, this.field_70179_y * 0.2);
        if ((part.onFire || part.health <= 0) && this.field_70146_Z.nextBoolean()) {
            FlansMod.proxy.spawnParticle("flansmod.fmsmoke", this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, this.field_70159_w * 0.15, 0.05, this.field_70179_y * 0.15);
        }
    }

    private void updateHeliCrashHitboxEffects(PlaneType type) {
        if (this.field_70173_aa % 2 != 0) {
            return;
        }
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.engine, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.engine2, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.engine3, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.engine4, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.engine5, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.engine6, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.airframe, type);
        this.spawnHeliCrashParticleInPart(EnumDriveablePart.core, type);
    }

    private void updateHeliCrashEffects(PlaneType type) {
        String particle;
        if (!(type != null && this.mode == EnumPlaneMode.HELI && type.heliCrashEffects && this.field_70170_p.field_72995_K && this.isHeliCrashDamaged(type))) {
            return;
        }
        this.updateHeliCrashHitboxEffects(type);
        String string = particle = this.getPartHealthRatio(EnumDriveablePart.core) <= 0.25f || !this.isPartIntact(EnumDriveablePart.tail) ? "flansmod.fmflame" : "flansmod.fmsmoke";
        if (this.field_70173_aa % 2 == 0) {
            if (type.heliPropellers.isEmpty()) {
                this.spawnHeliCrashParticleAt(new Vector3f(0.0f, 1.5f, 0.0f), particle, 0.08f);
            } else {
                for (Propeller propeller : type.heliPropellers) {
                    this.spawnHeliCrashParticleAt(propeller.getPosition(), particle, 0.08f);
                }
            }
        }
        if (this.field_70173_aa % 3 == 0) {
            if (type.heliTailPropellers.isEmpty()) {
                this.spawnHeliCrashParticleAt(new Vector3f(-3.0f, 0.5f, 0.0f), "flansmod.fmsmoke", 0.05f);
            } else {
                for (Propeller propeller : type.heliTailPropellers) {
                    this.spawnHeliCrashParticleAt(propeller.getPosition(), "flansmod.fmsmoke", 0.05f);
                }
            }
        }
    }

    private void applyHeliCrashSpin(PlaneType type) {
        if (type == null || !type.heliCrashSpin || !this.shouldHeliSpinOut()) {
            return;
        }
        float strength = Math.max(0.0f, type.heliCrashSpinStrength);
        float damage = 1.0f - Math.min(this.getPartHealthRatio(EnumDriveablePart.core), this.getPartHealthRatio(EnumDriveablePart.airframe));
        if (!this.isPartIntact(EnumDriveablePart.tail) || this.getPartHealthRatio(EnumDriveablePart.core) <= 0.0f || this.getPartHealthRatio(EnumDriveablePart.airframe) <= 0.0f) {
            damage = Math.max(damage, 1.0f);
        }
        float spin = strength * (1.0f + damage * 1.75f);
        this.flapsYaw += 5.5f * spin;
        this.flapsPitchLeft += 1.3f * spin;
        this.flapsPitchRight -= 1.3f * spin;
        float yawSpin = Math.min(14.0f, spin * 1.35f);
        float rollSpin = Math.min(8.0f, spin * 0.8f);
        float pitchWobble = (float)Math.sin((float)this.field_70173_aa * 0.27f) * Math.min(4.0f, spin * 0.35f);
        this.rotateYaw(yawSpin);
        this.rotateRoll(rollSpin);
        this.rotatePitch(pitchWobble);
        if (!this.field_70170_p.field_72995_K) {
            this.throttle = Math.max(0.45f, Math.min(this.throttle, 0.65f));
        }
    }

    public int func_70070_b(float par1) {
        int j;
        if (FlansModClient.isThermalVisionActive()) {
            return 0xF000F0;
        }
        int i = MathHelper.func_76128_c((double)this.field_70165_t);
        if (this.field_70170_p.func_72899_e(i, 0, j = MathHelper.func_76128_c((double)this.field_70161_v))) {
            double d0 = (this.field_70121_D.field_72337_e - this.field_70121_D.field_72338_b) * 0.66;
            int k = MathHelper.func_76128_c((double)(this.field_70163_u - (double)this.field_70129_M + d0));
            return this.field_70170_p.func_72802_i(i, k, j, 0);
        }
        return 0;
    }

    @Override
    public void onMouseMoved(int deltaX, int deltaY) {
        if (!FMLCommonHandler.instance().getSide().isClient()) {
            return;
        }
        if (!FlansMod.proxy.mouseControlEnabled()) {
            return;
        }
        float sensitivity = 0.01f;
        this.flapsPitchLeft -= sensitivity * (float)deltaY;
        this.flapsPitchRight -= sensitivity * (float)deltaY;
        if (this.mode != EnumPlaneMode.SIXDOF) {
            this.flapsPitchLeft -= sensitivity * (float)deltaX;
            this.flapsPitchRight += sensitivity * (float)deltaX;
        } else {
            this.flapsPitchLeft -= sensitivity * (float)deltaX;
            this.flapsPitchRight += sensitivity * (float)deltaX;
        }
    }

    @Override
    public void setPositionRotationAndMotion(double x, double y, double z, float yaw, float pitch, float roll, double motX, double motY, double motZ, float velYaw, float velPitch, float velRoll, float throt, float steeringYaw, float throtPP) {
        super.setPositionRotationAndMotion(x, y, z, yaw, pitch, roll, motX, motY, motZ, velYaw, velPitch, velRoll, throt, steeringYaw, throtPP);
        this.flapsYaw = steeringYaw;
    }

    public void setRotorPosition(float current, float previous) {
        this.rotorAngle = current;
        this.prevRotorAngle = previous;
    }

    public void rebirth() {
        PlaneType typo = this.getPlaneType();
        ItemStack vehicleStack = new ItemStack(typo.item, 1, this.driveableData.paintjobID);
        for (EntitySeat entitySeat : this.seats) {
            if (entitySeat == null || entitySeat.field_70153_n == null || !(entitySeat.field_70153_n instanceof EntityPlayerMP)) continue;
            entitySeat.func_70078_a(null);
        }
        vehicleStack.field_77990_d = new NBTTagCompound();
        this.driveableData.writeToNBT(vehicleStack.field_77990_d);
        ((ItemPlane)vehicleStack.func_77973_b()).spawnPlaneAngled(this.field_70170_p, this.field_70165_t + 0.0, this.field_70163_u + 0.0, this.field_70161_v + 0.0, this.axes.getYaw() - 90.0f, -1.0f * this.axes.getPitch(), this.axes.getRoll(), vehicleStack);
        for (EntitySeat entitySeat : this.seats) {
            if (entitySeat == null) continue;
            entitySeat.func_70106_y();
        }
        for (Entity entity : this.wheels) {
            if (entity == null) continue;
            entity.func_70106_y();
        }
        this.func_70106_y();
    }

    public void reset(EntityPlayer master) {
        if (!this.field_70170_p.field_72995_K) {
            this.legitimateDeathInProgress = true;
            this.clearSeatKickEmergencyAll();
            this.driveableData.seatBelt = "null";
            PlaneType typo = this.getPlaneType();
            ItemStack vehicleStack = new ItemStack(typo.item, 1, this.driveableData.paintjobID);
            vehicleStack.field_77990_d = new NBTTagCompound();
            this.driveableData.writeToNBT(vehicleStack.field_77990_d);
            boolean used = false;
            if (master.field_71071_by.func_70441_a(vehicleStack)) {
                used = true;
            }
            if (used && master != null) {
                MinecraftServer.func_71276_C().func_71187_D().func_71556_a((ICommandSender)MinecraftServer.func_71276_C(), "tp " + master.getDisplayName() + " " + PlayerHandler.getPlayerData((EntityPlayer)master).originX + " " + PlayerHandler.getPlayerData((EntityPlayer)master).originY + " " + PlayerHandler.getPlayerData((EntityPlayer)master).originZ);
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "tankkuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0f, this.field_71093_bK);
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0, this.field_71093_bK, "Crash", false);
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0, this.field_71093_bK, "explcls6", false);
                master.func_70690_d(new PotionEffect(Potion.field_76429_m.field_76415_H, 200, 9000));
                master.func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 200, 9000));
                master.func_70690_d(new PotionEffect(Potion.field_76440_q.field_76415_H, 100, 9000));
                for (EntitySeat entitySeat : this.seats) {
                    if (entitySeat == null) continue;
                    if (entitySeat.field_70153_n != null && entitySeat.field_70153_n instanceof EntityPlayerMP) {
                        EntityPlayerMP victim = (EntityPlayerMP)entitySeat.field_70153_n;
                        victim.func_70078_a(null);
                        MinecraftServer.func_71276_C().func_71187_D().func_71556_a((ICommandSender)MinecraftServer.func_71276_C(), "tp " + victim.getDisplayName() + " " + PlayerHandler.getPlayerData((EntityPlayer)victim).originX + " " + PlayerHandler.getPlayerData((EntityPlayer)victim).originY + " " + PlayerHandler.getPlayerData((EntityPlayer)victim).originZ);
                        victim.func_145747_a((IChatComponent)new ChatComponentText("Pilot got seatkicked! Attempting to save crew members too!"));
                        victim.func_145747_a((IChatComponent)new ChatComponentText("Potion Effects will help you survive if teleport drops you from too high!"));
                        victim.func_145747_a((IChatComponent)new ChatComponentText("However, you are also blinded and slowed so you cant abuse this in combat!"));
                        victim.func_70690_d(new PotionEffect(Potion.field_76429_m.field_76415_H, 200, 9000));
                        victim.func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 200, 9000));
                        victim.func_70690_d(new PotionEffect(Potion.field_76440_q.field_76415_H, 100, 9000));
                        MinecraftServer.func_71276_C().func_71187_D().func_71556_a((ICommandSender)MinecraftServer.func_71276_C(), "tp " + victim.getDisplayName() + " " + master);
                    }
                    entitySeat.func_70106_y();
                }
                for (Entity entity : this.wheels) {
                    if (entity == null) continue;
                    entity.func_70106_y();
                }
                this.func_70106_y();
            }
        }
    }

    public void setPropPosition(float current, float previous) {
        this.propAngle = current;
        this.prevPropAngle = previous;
    }

    public boolean func_130002_c(EntityPlayer entityplayer) {
        if (this.field_70128_L) {
            return false;
        }
        ItemStack heldItem = entityplayer.func_71045_bC();
        if (this.isRemoteDrone() && ItemRemoteDroneController.isController(heldItem)) {
            ItemRemoteDroneController.linkTo(heldItem, this);
            if (!this.field_70170_p.field_72995_K && this.bindRemoteDroneController(entityplayer)) {
                entityplayer.func_145747_a((IChatComponent)new ChatComponentText("Remote controller linked to " + this.getPlaneType().name));
            }
            return true;
        }
        if (this.isRemoteDrone()) {
            return true;
        }
        if (this.field_70170_p.field_72995_K) {
            return false;
        }
        PlayerHandler.getPlayerData((EntityPlayer)entityplayer).originX = (int)this.field_70165_t;
        PlayerHandler.getPlayerData((EntityPlayer)entityplayer).originY = (int)this.field_70163_u + 2;
        PlayerHandler.getPlayerData((EntityPlayer)entityplayer).originZ = (int)this.field_70161_v;
        ItemStack currentItem = entityplayer.func_71045_bC();
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemTool && ((ItemTool)currentItem.func_77973_b()).type.healDriveables) {
            return true;
        }
        PlaneType type = this.getPlaneType();
        for (int i = 0; i <= type.numPassengers; ++i) {
            if (!this.seats[i].func_130002_c(entityplayer)) continue;
            if (i == 0) {
                this.bombDelay = type.planeBombDelay;
                FlansMod.proxy.doTutorialStuff(entityplayer, this);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean pressKey(int key, EntityPlayer player) {
        boolean canThrust;
        PlaneType type = this.getPlaneType();
        if (key == 36 && System.currentTimeMillis() - this.lastshellswitchedat > 500L && this.seats != null && this.seats[0] != null) {
            this.lastshellswitchedat = System.currentTimeMillis();
            FlansMod.getPacketHandler().sendToServer(new PacketCurrentMissile(this.func_145782_y(), this.driveableData.func_70301_a(1)));
        }
        if (this.field_70170_p.field_72995_K && (key == 6 || key == 8 || key == 9)) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
            return true;
        }
        boolean bl = canThrust = this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayer && ((EntityPlayer)this.seats[0].field_70153_n).field_71075_bZ.field_75098_d || this.getDriveableData().fuelInTank > 0.0f;
        if ((key == 5 || key == 32) && this.seats[0] != null && this.seats[0].seatInfo != null && this.seats[0].seatInfo.opticsModeSeat) {
            return this.seats[0].pressKey(key, player);
        }
        switch (key) {
            case 0: {
                if (canThrust || this.throttle < 0.0f) {
                    if (this.mode == EnumPlaneMode.HELI || this.mode == EnumPlaneMode.VTOL) {
                        this.throttle += 0.002f;
                        if (this.throttle > 1.0f) {
                            this.throttle = 1.0f;
                        }
                        this.xSpeed += 0.5f;
                    } else {
                        this.throttle += 0.02f;
                        if (this.throttle > 1.0f) {
                            this.throttle = 1.0f;
                        }
                    }
                }
                return true;
            }
            case 1: {
                if (canThrust || this.throttle > 0.0f) {
                    if (this.mode == EnumPlaneMode.HELI || this.mode == EnumPlaneMode.VTOL) {
                        this.throttle -= 0.005f;
                        if (this.throttle < -1.0f) {
                            this.throttle = -1.0f;
                        }
                        if (this.throttle < 0.0f && type.maxNegativeThrottle == 0.0f) {
                            this.throttle = 0.0f;
                        }
                        this.xSpeed -= 0.5f;
                    } else {
                        this.throttle -= 0.02f;
                        if (this.throttle < -1.0f) {
                            this.throttle = -1.0f;
                        }
                        if (this.throttle < 0.0f && type.maxNegativeThrottle == 0.0f) {
                            this.throttle = 0.0f;
                            if (this.driveableData.landBrake < 20 && (this.varGear || !type.needsGear)) {
                                this.driveableData.landBrake += 2;
                            }
                        }
                    }
                }
                return true;
            }
            case 2: {
                if (this.mode != EnumPlaneMode.SIXDOF) {
                    this.flapsYaw -= 1.0f;
                }
                this.zSpeed -= 1.0f;
                return true;
            }
            case 3: {
                if (this.mode != EnumPlaneMode.SIXDOF) {
                    this.flapsYaw += 1.0f;
                }
                this.zSpeed += 1.0f;
                return true;
            }
            case 4: {
                if (this.mode != EnumPlaneMode.SIXDOF) {
                    this.flapsPitchLeft += 1.0f;
                    this.flapsPitchRight += 1.0f;
                }
                this.ySpeed += 1.0f;
                return true;
            }
            case 5: {
                if (this.mode != EnumPlaneMode.SIXDOF) {
                    this.flapsPitchLeft -= 1.0f;
                    this.flapsPitchRight -= 1.0f;
                }
                this.ySpeed -= 1.0f;
                return true;
            }
            case 6: {
                --this.exitTimer;
                --this.exitTimer;
                if (this.exitTimer > 20) {
                    return true;
                }
            }
            case 7: {
                if (this.field_70170_p.field_72995_K && (type.invInflight || Math.abs(this.throttle) < 0.1f && this.field_70122_E)) {
                    FlansMod.proxy.openDriveableMenu((EntityPlayer)this.seats[0].field_70153_n, this.field_70170_p, this);
                }
                return true;
            }
            case 9: {
                if (this.field_70154_o != null && this.field_70154_o instanceof EntitySeat) {
                    EntitySeat seat = (EntitySeat)this.field_70154_o;
                    if (seat.driveable != null && seat.driveable instanceof EntityPlane) {
                        EntityPlane Mothership = (EntityPlane)seat.driveable;
                        Mothership.accidentDelay = 100;
                    }
                }
                this.func_70078_a(null);
                return true;
            }
            case 8: {
                double checkCarrierRange = 20.0;
                List carrier = this.field_70170_p.func_72872_a(EntitySeat.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - checkCarrierRange), (double)(this.field_70163_u - checkCarrierRange), (double)(this.field_70161_v - checkCarrierRange), (double)(this.field_70165_t + checkCarrierRange), (double)(this.field_70163_u + checkCarrierRange), (double)(this.field_70161_v + checkCarrierRange)));
                if (type.carrierLandable || type.helipadLandable || type.parasitePlane) {
                    if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlane && !(this.field_70153_n instanceof EntityPlayer)) {
                        this.field_70153_n.func_70078_a(null);
                        return true;
                    }
                    for (Object obj : carrier) {
                        EntitySeat carrierSpot = (EntitySeat)obj;
                        if (!(carrierSpot.field_70153_n == null && carrierSpot.seatInfo.hardpoint && type.parasitePlane || carrierSpot.field_70153_n == null && carrierSpot.seatInfo.carrier) && (carrierSpot.field_70153_n != null || !carrierSpot.seatInfo.helipad || !type.helipadLandable)) continue;
                        if (carrierSpot.driveable != null && type.mass <= (float)carrierSpot.driveable.getDriveableType().weightLimit) {
                            this.func_70078_a(carrierSpot);
                            continue;
                        }
                        player.func_145747_a((IChatComponent)new ChatComponentText("Your aircraft (" + type.mass + " kg) is too heavy to dock! Weight limit: " + carrierSpot.driveable.getDriveableType().weightLimit + " kg"));
                    }
                }
                return true;
            }
            case 10: {
                FlansMod.proxy.changeControlMode((EntityPlayer)this.seats[0].field_70153_n);
                this.seats[0].playerLooking = new RotatedAxes(0.0f, 0.0f, 0.0f);
                return true;
            }
            case 11: {
                if (this.mode != EnumPlaneMode.SIXDOF) {
                    this.flapsPitchLeft += 2.0f;
                    this.flapsPitchRight -= 2.0f;
                } else {
                    this.flapsYaw -= 0.5f;
                }
                return true;
            }
            case 12: {
                if (this.mode != EnumPlaneMode.SIXDOF) {
                    this.flapsPitchLeft -= 2.0f;
                    this.flapsPitchRight += 2.0f;
                } else {
                    this.flapsYaw += 0.5f;
                }
                return true;
            }
            case 13: {
                if (this.toggleTimer <= 0 && this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u - 3.0), (int)this.field_70161_v) && type.needsGear) {
                    this.varGear = !this.varGear;
                    player.func_145747_a((IChatComponent)new ChatComponentText("Landing gear " + (this.varGear ? "down" : "up")));
                    this.toggleTimer = 10;
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableControl(this));
                }
                return true;
            }
            case 14: {
                if (this.toggleTimer <= 0) {
                    boolean bl2 = this.varDoor = !this.varDoor;
                    if (type.hasDoor) {
                        player.func_145747_a((IChatComponent)new ChatComponentText("Doors " + (this.varDoor ? "open" : "closed")));
                    }
                    this.toggleTimer = 10;
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableControl(this));
                }
                return true;
            }
            case 15: {
                if (this.toggleTimer <= 0) {
                    if (type.mode == EnumPlaneMode.VTOL) {
                        this.mode = this.mode == EnumPlaneMode.HELI ? EnumPlaneMode.PLANE : EnumPlaneMode.HELI;
                        this.toggleTimer = 10;
                        player.func_145747_a((IChatComponent)new ChatComponentText(this.mode == EnumPlaneMode.HELI ? "Entering hover mode" : "Entering plane mode"));
                    } else if (type.mode == EnumPlaneMode.HELI) {
                        this.heliHoverMode = !this.heliHoverMode;
                        this.heliHoverTargetY = (float)this.field_70163_u;
                        player.func_145747_a((IChatComponent)new ChatComponentText(this.heliHoverMode ? "Hover hold enabled" : "Hover hold disabled"));
                        this.toggleTimer = 10;
                        FlansMod.getPacketHandler().sendToServer(new PacketPlaneControl(this));
                    } else if (type.mode != EnumPlaneMode.HELI) {
                        player.func_145747_a((IChatComponent)new ChatComponentText(!this.varFlap ? "Landing flaps deployed" : "Landing flaps retracted"));
                        this.varFlap = !this.varFlap;
                        this.toggleTimer = 10;
                        FlansMod.getPacketHandler().sendToServer(new PacketDriveableControl(this));
                    }
                }
                return true;
            }
            case 19: {
                if (this.nintendoSwitchLite > 0) {
                    --this.nintendoSwitchLite;
                    --this.nintendoSwitchLite;
                }
                if (PlayerHandler.getPlayerData(player) != null && this.nintendoSwitchLite <= 0 && type.numPassengers > 0 && this.seats[1].field_70153_n == null) {
                    PlayerHandler.getPlayerData((EntityPlayer)player).nintendoSwitch = 10;
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 21: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 1 && this.seats[1].field_70153_n == null && this.seats[2].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 22: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 2 && this.seats[1].field_70153_n == null && this.seats[3].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 23: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 3 && this.seats[1].field_70153_n == null && this.seats[4].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 24: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 4 && this.seats[1].field_70153_n == null && this.seats[5].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 25: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 5 && this.seats[1].field_70153_n == null && this.seats[6].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 26: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 6 && this.seats[1].field_70153_n == null && this.seats[7].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 27: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 7 && this.seats[1].field_70153_n == null && this.seats[8].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 28: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 8 && this.seats[1].field_70153_n == null && this.seats[9].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 29: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 9 && this.seats[1].field_70153_n == null && this.seats[10].field_70153_n == null) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 34: {
                if (this.ticksRepairing > 0 || !((double)this.throttle <= 0.05) || this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u - 5.0), (int)this.field_70161_v) || !(25843.0f > type.repairCost)) break;
                this.ticksRepairing = type.ticksRepairing;
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "Repair", false);
                if (!TeamsManager.enabled) {
                    BarisTechTreeHandler.BarisPacket packet = new BarisTechTreeHandler.BarisPacket();
                    packet.add("method", (Object)"addXP");
                    packet.add("type", (Object)"money");
                    packet.add("amount", (Object)Float.valueOf(-type.repairCost));
                    packet.add("player", (Object)player.getDisplayName());
                    BarisTechTreeHandler.sendMessage((BarisTechTreeHandler.BarisPacket)packet);
                }
                if (this.field_70170_p.field_72995_K) {
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
                } else if (!type.flareSound.isEmpty()) {
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.flareSound, false);
                    PacketPlaySound.sendSoundPacketToListener(this.getRemoteDroneOperator(), this.field_70165_t, this.field_70163_u, this.field_70161_v, type.flareSound, false, false, 0, 50.0f, "");
                }
                return true;
            }
            case 35: {
                if (this.toggleTimer <= 0 && type.hasPlaneRadar) {
                    this.activeRadar = !this.activeRadar;
                    this.toggleTimer = 10;
                    player.func_145747_a((IChatComponent)new ChatComponentText("Radar Mode : " + (this.activeRadar ? "active" : "passive")));
                }
                return true;
            }
            case 16: {
                if (this.toggleTimer <= 0 && type.hasAfterBurner) {
                    this.afterBurning = !this.afterBurning;
                    player.func_145747_a((IChatComponent)new ChatComponentText(type.afterBurnName + (this.afterBurning ? " activated" : " deactivated")));
                    this.toggleTimer = 10;
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableControl(this));
                    if (type.AfterburnWing) {
                        this.varWing = this.afterBurning;
                        this.anim.changeState(this.varWing ? 0 : 1);
                    } else if (type.AfterburnWingFlipped) {
                        this.varWing = !this.afterBurning;
                        this.anim.changeState(this.varWing ? 0 : 1);
                    }
                }
                return true;
            }
            case 17: {
                break;
            }
            case 18: {
                if (!type.hasFlare || this.ticksFlareUsing > 0 || this.flareDelay > 0 || type.autoSmoke) break;
                this.ticksFlareUsing = type.timeFlareUsing * 20;
                this.flareDelay = type.flareDelay;
                if (this.field_70170_p.field_72995_K) {
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
                } else if (!type.flareSound.isEmpty()) {
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.flareSound, false);
                }
                return true;
            }
            case 33: {
                if (this.driveableData.thermalTimer <= 0 && type.hasMagicArtilleryMode) {
                    this.artilleryMode = !this.artilleryMode;
                    this.driveableData.thermalTimer = 10;
                }
                return true;
            }
            case 41: {
                if (this.driveableData.targetSwitchTimer <= 0 && (type.lockOnToPlanes || type.lockOnToVehicles || type.lockOnToMechas || type.lockOnToLivings || type.lockOnToPlayers)) {
                    int id1 = 25843;
                    int id2 = 25843;
                    int idMe = 25843;
                    if (this.LockedTarget != null) {
                        id1 = this.LockedTarget.func_145782_y();
                    }
                    if (this.ToggleLocked != null) {
                        id2 = this.ToggleLocked.func_145782_y();
                    }
                    if (this != null) {
                        idMe = this.func_145782_y();
                    }
                    FlansMod.getPacketHandler().sendToServer(new PacketTargetSwitch(id1, id2, idMe));
                    this.driveableData.targetSwitchTimer = 10;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateKeyHeldState(int key, boolean held) {
        super.updateKeyHeldState(key, held);
        if (!this.field_70170_p.field_72995_K) {
            switch (key) {
                default: 
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void updateEngineLoopClient() {
        float throttle = this.throttle;
        boolean hasFuel = this.hasEnoughFuel();
        CustomSoundLoop css = CustomSoundLoop.get();
        String engineSnd = this.getDriveableType().engineSound;
        float engineRange = this.getDriveableType().engineSoundRange;
        if (Math.abs(throttle) > 0.01f) {
            if (!css.isPlaying(this)) {
                css.startLoopingSound(this, engineSnd, engineRange);
            }
        } else if (css.isPlaying(this)) {
            css.stopLoopingSound(this);
        }
    }

    private void playLegacyEngineSoundForWorldAndRemoteOperator(String sound, float range) {
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, range, this.field_71093_bK, sound, false);
        EntityPlayerMP remoteOperator = this.getRemoteDroneOperator();
        if (remoteOperator != null && remoteOperator.field_71093_bK == this.field_71093_bK && remoteOperator.func_70092_e(this.field_70165_t, this.field_70163_u, this.field_70161_v) > (double)(range * range)) {
            PacketPlaySound.sendSoundPacketToListener(remoteOperator, this.field_70165_t, this.field_70163_u, this.field_70161_v, sound, false, false, 0, range, "");
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void func_70071_h_() {
        EntityPlayerMP remoteOperator;
        double motion;
        boolean remoteClientReplica;
        EntitySeat carrierSpot;
        EntitySeat[] carrierLanding;
        boolean isDivisibleBy10;
        super.func_70071_h_();
        this.tickRemoteDroneControl();
        if (!this.field_70170_p.field_72995_K) {
            RemoteDroneChunkManager.INSTANCE.update(this, this.getRemoteDroneOperator());
        }
        this.updateCrashSequenceSound();
        this.prevWingPos = this.wingPos;
        this.prevWingRot = this.wingRot;
        this.prevWheelCoverPos = this.wheelCoverPos;
        this.prevWheelCoverRot = this.wheelCoverRot;
        this.prevWingWheelPos = this.wingWheelPos;
        this.prevWingWheelRot = this.wingWheelRot;
        this.prevCoreWheelPos = this.coreWheelPos;
        this.prevCoreWheelRot = this.coreWheelRot;
        this.prevTailWheelPos = this.tailWheelPos;
        this.prevTailWheelRot = this.tailWheelRot;
        this.prevWingFlapPos = this.wingFlapPos;
        this.prevWingFlapRot = this.wingFlapRot;
        this.prevDoorPos = this.doorPos;
        this.prevDoorRot = this.doorRot;
        if (this.getPlaneType().valkyrie) {
            if (!this.initiatedAnim) {
                this.anim.initPoses();
                this.anim.initAnim();
                this.initiatedAnim = true;
                this.anim.changeState(this.varWing ? 0 : 1);
            }
            if (this.initiatedAnim) {
                int i = this.varWing ? 0 : 1;
                this.anim.UpdateAnim(i);
            }
        }
        if (this.field_70170_p.field_72995_K) {
            PlaneType type = this.getPlaneType();
            if (!type.legacyEngineSounds || CustomSoundLoop.isLocalRemoteDrone(this)) {
                this.updateEngineLoopClient();
            }
        }
        if (this.func_70115_ae() || this.throttle > 0.5f) {
            this.func_70105_a(0.05f, 0.05f);
        } else {
            this.func_70105_a(1.5f, 1.5f);
        }
        if (this.accidentDelay > 0) {
            --this.accidentDelay;
        }
        if (this.type != null && this.leftMouseHeld && this.type.primaryDoor) {
            this.varDoor = true;
            System.out.println("primary door");
        }
        if (this.type != null && this.rightMouseHeld && this.type.secondaryDoor) {
            this.varDoor = true;
            System.out.println("secondary door");
        }
        float mph = this.control.V * 2.23694f;
        Vector3f protoVec = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        Vector3f motionVecerino = (Vector3f)protoVec.normalise();
        Object closestEntity = null;
        if (!(this.field_70170_p.field_72995_K || this.getPlaneType().kamikaze || !(mph > 20.0f) || this.accidentDelay > 0 || this.driveableData.catapult > 0 || this.getPlaneType().carrierLandable && this.throttle < 0.2f && (this.varGear || !this.getPlaneType().needsGear))) {
            List hits = this.field_70170_p.func_72839_b((Entity)this, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - (double)this.accidentRange), (double)(this.field_70163_u - (double)this.accidentRange), (double)(this.field_70161_v - (double)this.accidentRange), (double)(this.field_70165_t + (double)this.accidentRange), (double)(this.field_70163_u + (double)this.accidentRange), (double)(this.field_70161_v + (double)this.accidentRange)));
            for (Entity stuff : hits) {
                float damageVship;
                float megaJoules;
                if (!(stuff instanceof EntitySeat)) continue;
                EntityDriveable victim = ((EntitySeat)stuff).driveable;
                if (this.seats[0] == null || this.seats[0].driveable == null || victim == null || victim == this.seats[0].driveable || this.getDriveableData() == null || victim.mounted || victim.accidentDelay > 1) continue;
                Vector3f protoVictim = new Vector3f(victim.field_70159_w, victim.field_70181_x, victim.field_70179_y);
                Vector3f victimMotion = (Vector3f)protoVictim.normalise();
                this.accidentDelay = 40;
                float f = mph / 2.24f;
                if (!(victim instanceof EntityVehicle)) continue;
                EntityVehicle VehicleVictim = (EntityVehicle)victim;
                this.field_70181_x += (double)(((float)Math.random() - 0.25f) * 9.0f * (mph / this.getPlaneType().maxSpeed));
                if (VehicleVictim.getVehicleType().epicShip) {
                    megaJoules = f * f * 0.5f * (this.getPlaneType().mass / 1000.0f);
                    damageVship = 0.0f;
                    damageVship = megaJoules / 40.0f + (float)this.getPlaneType().kamikazeBonus > 31999.0f ? 31999.0f : megaJoules / 40.0f + (float)this.getPlaneType().kamikazeBonus;
                    if (victim.getDriveableData().parts != null && victim.getDriveableData().parts.get((Object)EnumDriveablePart.bow) != null && victim.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).maxHealth > 0) {
                        VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.bow))).health = (int)((float)VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.bow))).health - damageVship);
                    } else if (victim.getDriveableData().parts != null && victim.getDriveableData().parts.get((Object)EnumDriveablePart.stern) != null && victim.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).maxHealth > 0) {
                        VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.stern))).health = (int)((float)VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.stern))).health - damageVship);
                    } else if (victim.getDriveableData().parts != null && victim.getDriveableData().parts.get((Object)EnumDriveablePart.left) != null && victim.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).maxHealth > 0) {
                        VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.left))).health = (int)((float)VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.left))).health - damageVship);
                    } else if (victim.getDriveableData().parts != null && victim.getDriveableData().parts.get((Object)EnumDriveablePart.right) != null && victim.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).maxHealth > 0) {
                        VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.right))).health = (int)((float)VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.right))).health - damageVship);
                    }
                    if (damageVship > 10000.0f) {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "tankkuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "Crash", false);
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "explcls6", false);
                    } else if (damageVship > 250.0f) {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "hugeexplosion"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "Crash", false);
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "explcls6", false);
                    } else {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "largeexplode"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "Crash", false);
                    }
                    if (this.getDriveableData().parts == null || this.getDriveableData().parts.get((Object)EnumDriveablePart.core) == null || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxHealth <= 0) continue;
                    this.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.core))).health = (int)((float)this.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.core))).health - damageVship);
                    continue;
                }
                megaJoules = f * f * 0.05f * (this.getPlaneType().mass / 1000.0f);
                damageVship = 0.0f;
                damageVship = megaJoules / 200.0f + (float)this.getPlaneType().kamikazeBonus > 31999.0f ? 31999.0f : megaJoules / 200.0f + (float)this.getPlaneType().kamikazeBonus;
                if (victim.getDriveableData().parts != null && victim.getDriveableData().parts.get((Object)EnumDriveablePart.core) != null && victim.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxHealth > 0) {
                    VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.core))).health = (int)((float)VehicleVictim.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.core))).health - damageVship);
                }
                if (damageVship > 10000.0f) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "tankkuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "Crash", false);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "explcls6", false);
                } else if (damageVship > 250.0f) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "hugeexplosion"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "Crash", false);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "explcls6", false);
                } else {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "largeexplode"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "Crash", false);
                }
                if (this.getDriveableData().parts != null && this.getDriveableData().parts.get((Object)EnumDriveablePart.airframe) != null && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).maxHealth > 0) {
                    this.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.airframe))).health = (int)((float)this.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.airframe))).health - damageVship);
                    continue;
                }
                if (this.getDriveableData().parts == null || this.getDriveableData().parts.get((Object)EnumDriveablePart.core) == null || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxHealth <= 0) continue;
                this.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.core))).health = (int)((float)this.getDriveableData().parts.get((Object)((Object)((Object)EnumDriveablePart.core))).health - damageVship);
            }
        }
        if ((double)this.control.V * 2.23694 > (double)this.getPlaneType().stukaSpeed && this.stukaSoundDelay <= 0 && !this.field_70170_p.field_72995_K) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.getPlaneType().stukaSoundRange, this.field_71093_bK, this.getPlaneType().stukaSound, false);
            this.stukaSoundDelay = this.getPlaneType().stukaSoundLength;
        }
        if (this.driveableData.catapult > 0) {
            --this.driveableData.catapult;
        }
        if (this.field_70173_aa == 19 && (this.getDriveableData().seatBelt == null || this.getDriveableData().seatBelt.length() == 0)) {
            this.getDriveableData().seatBelt = "null";
        }
        if (this.field_70173_aa > 20 && this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer) {
            EntityPlayer Master = (EntityPlayer)this.seats[0].field_70153_n;
            this.getDriveableData().seatBelt = Master.getDisplayName();
        }
        boolean bl = isDivisibleBy10 = this.field_70173_aa % 5 == 0;
        if (TeamsManager.movieProp) {
            this.varGear = false;
        }
        if (this.driveableData.landBrake > 0) {
            --this.driveableData.landBrake;
        }
        if (this.initiatedAnim && this.throttle > 0.2f) {
            Vector3f v = this.anim.getFullPosition(new Vector3f(151.0f, -25.0f, -24.0f), this.anim.parts.get(5));
            v = this.axes.findLocalVectorGlobally(new Vector3f(-v.x, -v.y, v.z));
            Vector3f v2 = this.anim.getFullPosition(new Vector3f(151.0f, -25.0f, 24.0f), this.anim.parts.get(8));
            v2 = this.axes.findLocalVectorGlobally(new Vector3f(-v2.x, -v2.y, v2.z));
            for (int i = 0; i < 4; ++i) {
                if (!Float.isNaN(v.x)) {
                    this.sendDriveableParticle("flansmod.afterburn", this.field_70165_t + (double)(v2.x / 16.0f), this.field_70163_u + (double)(v2.y / 16.0f), this.field_70161_v + (double)(v2.z / 16.0f), 0.0, 0.0, 0.0, 150.0f);
                }
                if (Float.isNaN(v.x)) continue;
                this.sendDriveableParticle("flansmod.afterburn", this.field_70165_t + (double)(v.x / 16.0f), this.field_70163_u + (double)(v.y / 16.0f), this.field_70161_v + (double)(v.z / 16.0f), 0.0, 0.0, 0.0, 150.0f);
            }
        }
        PlaneType type = this.getPlaneType();
        DriveableData data = this.getDriveableData();
        if (type == null) {
            FlansMod.log("Plane type null. Not ticking plane");
            return;
        }
        this.updateHeliCrashEffects(type);
        if (this.field_70173_aa == 10) {
            double checkCarrierRange = 20.0;
            if (type.carrierLandable || type.parasitePlane || type.helipadLandable) {
                checkCarrierRange = 3.0;
            }
            List carrier = this.field_70170_p.func_72872_a(EntitySeat.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - checkCarrierRange), (double)(this.field_70163_u - checkCarrierRange), (double)(this.field_70161_v - checkCarrierRange), (double)(this.field_70165_t + checkCarrierRange), (double)(this.field_70163_u + checkCarrierRange), (double)(this.field_70161_v + checkCarrierRange)));
            if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlane && !(this.field_70153_n instanceof EntityPlayer)) {
                this.field_70153_n.func_70078_a(null);
            }
            Iterator iterator = carrier.iterator();
            while (iterator.hasNext()) {
                Object obj = iterator.next();
                EntitySeat carrierSpot2 = (EntitySeat)obj;
                if (obj == null || carrierSpot2 == null || carrierSpot2.seatInfo == null || !(carrierSpot2.field_70153_n == null && carrierSpot2.seatInfo.carrier || carrierSpot2.field_70153_n == null && carrierSpot2.seatInfo.helipad && type.helipadLandable) && (carrierSpot2.field_70153_n != null || !carrierSpot2.seatInfo.hardpoint || !type.parasitePlane)) continue;
                if (carrierSpot2.driveable != null && type.mass <= (float)carrierSpot2.driveable.getDriveableType().weightLimit && (type.carrierLandable || type.parasitePlane && carrierSpot2.seatInfo.hardpoint || type.helipadLandable && carrierSpot2.seatInfo.helipad)) {
                    this.func_70078_a(carrierSpot2);
                    continue;
                }
                if (!(type.mass <= 1.5f * (float)carrierSpot2.driveable.getDriveableType().weightLimit)) continue;
                this.func_70078_a(carrierSpot2);
            }
        }
        if (type.swapInitialWing && this.field_70173_aa == 30) {
            this.anim.changeState(!this.afterBurning ? 0 : 1);
        }
        boolean thePlayerIsDrivingThis = this.field_70170_p.field_72995_K && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayer && FlansMod.proxy.isThePlayer((EntityPlayer)this.seats[0].field_70153_n);
        ++this.ticksSinceUsed;
        if (!this.field_70170_p.field_72995_K && this.seats[0].field_70153_n != null) {
            this.ticksSinceUsed = 0;
        }
        if (!this.field_70170_p.field_72995_K && TeamsManager.planeLife > 0 && this.ticksSinceUsed > TeamsManager.planeLife * 20) {
            this.func_70106_y();
        }
        if (this.field_70170_p.field_72995_K && (this.varFlare || this.ticksFlareUsing > 0) && this.field_70173_aa % 5 == 0) {
            Vector3f dir = this.axes.findLocalVectorGlobally(new Vector3f(0.0f, -0.5f, 0.0f));
            FlansMod.proxy.spawnParticle("flansmod.flare", this.field_70165_t, this.field_70163_u, this.field_70161_v, dir.x, dir.y, dir.z);
        }
        if (this.ticksFlareUsing > 0) {
            --this.ticksFlareUsing;
        }
        if (this.flareDelay > 0) {
            --this.flareDelay;
        }
        if (this.mode == EnumPlaneMode.PLANE && type.carrierLandable && this.throttle < 0.2f && (this.varGear || !type.needsGear) && this.driveableData.catapult == 0) {
            carrierLanding = this.field_70170_p.func_72872_a(EntitySeat.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - 3.0), (double)(this.field_70163_u - 1.0), (double)(this.field_70161_v - 3.0), (double)(this.field_70165_t + 3.0), (double)(this.field_70163_u + 1.0), (double)(this.field_70161_v + 3.0)));
            if (type.carrierLandable || type.helipadLandable || type.parasitePlane) {
                if (this.field_70153_n != null && this.field_70153_n instanceof EntityPlane && !(this.field_70153_n instanceof EntityPlayer)) {
                    this.field_70153_n.func_70078_a(null);
                }
                for (Object e : carrierLanding) {
                    carrierSpot = (EntitySeat)e;
                    if (e == null || carrierSpot == null || carrierSpot.seatInfo == null || !(carrierSpot.field_70153_n == null && carrierSpot.seatInfo.carrier || carrierSpot.field_70153_n == null && carrierSpot.seatInfo.helipad && type.helipadLandable) && (carrierSpot.field_70153_n != null || !carrierSpot.seatInfo.hardpoint || !type.parasitePlane)) continue;
                    if (carrierSpot.driveable != null && type.mass <= (float)carrierSpot.driveable.getDriveableType().weightLimit) {
                        this.func_70078_a(carrierSpot);
                        continue;
                    }
                    if ((EntityPlayer)this.seats[0].field_70153_n == null) continue;
                    ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Your aircraft (" + type.mass + " kg) is too heavy to dock! Weight limit: " + carrierSpot.driveable.getDriveableType().weightLimit + " kg"));
                }
            }
        }
        if (this.nintendoSwitchLite < 10) {
            ++this.nintendoSwitchLite;
        }
        if (this.exitTimer < type.exitTimer) {
            ++this.exitTimer;
        }
        if (this.driveableData.thermalTimer > 0) {
            --this.driveableData.thermalTimer;
        }
        if (this.driveableData.scopeTimer > 0) {
            --this.driveableData.scopeTimer;
        }
        if (this.driveableData.targetSwitchTimer > 0) {
            --this.driveableData.targetSwitchTimer;
        }
        if (this.ticksRepairing > 0) {
            --this.ticksRepairing;
        }
        if (this.exitTimer < 0 && this.seats[0] != null && this.seats[0] != null && this.seats[0].field_70153_n != null) {
            this.seats[0].field_70153_n.func_70078_a(null);
            this.exitTimer = type.exitTimer;
        }
        if (this.testerino > 5 && this.seats[0] != null && this.field_70170_p.field_72995_K) {
            this.seats[0].field_70153_n = null;
        }
        if (!(this.afterBurning && type.hasAfterBurner || this.afterBurning || !type.hasAfterBurner || this.afterburnTicks <= 0)) {
            --this.afterburnTicks;
        }
        if (this.afterburnTicks < 0) {
            this.afterburnTicks = 0;
        }
        if (this.afterburnTicks > type.oilCookTime) {
            this.afterburnTicks = type.oilCookTime;
        }
        if (this.afterBurning && (double)this.throttle > 0.5 && this.poopooTimer == 0 && this.getSpeedXYZ() > (double)1.7f) {
            FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.sonicBoomSound, 120.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, 15.0f, 120.0f, this.field_71093_bK);
            this.poopooTimer = 140;
        }
        if (this.bombDelay > 0) {
            --this.bombDelay;
        }
        if (this.gunDelay > 0) {
            --this.gunDelay;
        }
        if (this.toggleTimer > 0) {
            --this.toggleTimer;
        }
        if (this.carrierTimer < 0) {
            ++this.carrierTimer;
        }
        if (this.poopooTimer > 0) {
            --this.poopooTimer;
        }
        if (!this.varDoor) {
            this.doorPos = this.transformPart(this.doorPos, type.doorPos1, type.doorRate);
            this.doorRot = this.transformPart(this.doorRot, type.doorRot1, type.doorRotRate);
        } else {
            this.doorPos = this.transformPart(this.doorPos, type.doorPos2, type.doorRate);
            this.doorRot = this.transformPart(this.doorRot, type.doorRot2, type.doorRotRate);
        }
        if (!this.varWing) {
            this.wingPos = this.transformPart(this.wingPos, type.wingPos1, type.wingRate);
            this.wingRot = this.transformPart(this.wingRot, type.wingRot1, type.wingRotRate);
        } else {
            this.wingPos = this.transformPart(this.wingPos, type.wingPos2, type.wingRate);
            this.wingRot = this.transformPart(this.wingRot, type.wingRot2, type.wingRotRate);
        }
        if (this.varGear) {
            this.wheelCoverPos = this.transformPart(this.wheelCoverPos, type.wheelCoverPos1, type.wheelCoverRate);
            this.wheelCoverRot = this.transformPart(this.wheelCoverRot, type.wheelCoverRot1, type.wheelCoverRotRate);
            if (type.gearCoverPriority) {
                if (this.wheelCoverPos.equals(type.wheelCoverPos1) && this.wheelCoverRot.equals(type.wheelCoverRot1)) {
                    this.wingWheelPos = this.transformPart(this.wingWheelPos, type.wingWheelPos1, type.wingWheelRate);
                    this.wingWheelRot = this.transformPart(this.wingWheelRot, type.wingWheelRot1, type.wingWheelRotRate);
                }
            } else {
                this.wingWheelPos = this.transformPart(this.wingWheelPos, type.wingWheelPos1, type.wingWheelRate);
                this.wingWheelRot = this.transformPart(this.wingWheelRot, type.wingWheelRot1, type.wingWheelRotRate);
            }
            this.coreWheelPos = this.transformPart(this.coreWheelPos, type.bodyWheelPos1, type.bodyWheelRate);
            this.coreWheelRot = this.transformPart(this.coreWheelRot, type.bodyWheelRot1, type.bodyWheelRotRate);
            this.tailWheelPos = this.transformPart(this.tailWheelPos, type.tailWheelPos1, type.tailWheelRate);
            this.tailWheelRot = this.transformPart(this.tailWheelRot, type.tailWheelRot1, type.tailWheelRotRate);
        } else {
            this.wingWheelPos = this.transformPart(this.wingWheelPos, type.wingWheelPos2, type.wingWheelRate);
            this.wingWheelRot = this.transformPart(this.wingWheelRot, type.wingWheelRot2, type.wingWheelRotRate);
            if (type.gearCoverPriority) {
                if (this.wingWheelPos.equals(type.wingWheelPos2) && this.wingWheelRot.equals(type.wingWheelRot2)) {
                    this.wheelCoverPos = this.transformPart(this.wheelCoverPos, type.wheelCoverPos2, type.wheelCoverRate);
                    this.wheelCoverRot = this.transformPart(this.wheelCoverRot, type.wheelCoverRot2, type.wheelCoverRotRate);
                }
            } else {
                this.wheelCoverPos = this.transformPart(this.wheelCoverPos, type.wheelCoverPos2, type.wheelCoverRate);
                this.wheelCoverRot = this.transformPart(this.wheelCoverRot, type.wheelCoverRot2, type.wheelCoverRotRate);
            }
            this.coreWheelPos = this.transformPart(this.coreWheelPos, type.bodyWheelPos2, type.bodyWheelRate);
            this.coreWheelRot = this.transformPart(this.coreWheelRot, type.bodyWheelRot2, type.bodyWheelRotRate);
            this.tailWheelPos = this.transformPart(this.tailWheelPos, type.tailWheelPos2, type.tailWheelRate);
            this.tailWheelRot = this.transformPart(this.tailWheelRot, type.tailWheelRot2, type.tailWheelRotRate);
        }
        if (!this.varFlap) {
            this.wingFlapPos = this.transformPart(this.wingFlapPos, type.wingFlapPos1, type.wingFlapRate);
            this.wingFlapRot = this.transformPart(this.wingFlapRot, type.wingFlapRot1, type.wingFlapRotRate);
        } else {
            this.wingFlapPos = this.transformPart(this.wingFlapPos, type.wingFlapPos2, type.wingFlapRate);
            this.wingFlapRot = this.transformPart(this.wingFlapRot, type.wingFlapRot2, type.wingFlapRotRate);
        }
        if (!this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u - 10.0), (int)this.field_70161_v) && (double)this.throttle <= 0.2) {
            void var11_30;
            carrierLanding = this.seats;
            int carrier = carrierLanding.length;
            boolean bl2 = false;
            while (var11_30 < carrier) {
                EntitySeat seat = carrierLanding[var11_30];
                if (seat != null && !this.varGear && type.needsGear && this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n != null && (EntityPlayer)this.seats[0].field_70153_n != null && this.poopooTimer == 0 && !this.mounted) {
                    if (this.field_70170_p.field_72995_K) {
                        ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Low Altitude! Deploy Landing Gear!"));
                    } else {
                        ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Low Altitude! Deploy Landing Gear!"));
                    }
                    this.poopooTimer = 60;
                }
                ++var11_30;
            }
            if (type.foldWingForLand) {
                if (this.varWing && (EntityPlayer)this.seats[0].field_70153_n != null) {
                    ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Extending wings"));
                }
                this.varWing = false;
            }
        }
        if (!type.flyWithOpenDoor) {
            if (!this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u - 3.0), (int)this.field_70161_v) && (double)this.throttle <= 0.05) {
                if (!this.doorsHaveShut) {
                    this.varDoor = true;
                }
                this.doorsHaveShut = true;
            } else {
                this.varDoor = false;
                this.doorsHaveShut = false;
            }
        }
        if (!this.isPartIntact(EnumDriveablePart.tail) && type.spinWithoutTail) {
            this.flapsYaw = 15.0f;
            if (this.func_70090_H()) {
                this.attackPart(EnumDriveablePart.core, DamageSource.field_76367_g, 10.0f);
            }
        }
        this.applyHeliCrashSpin(type);
        this.flapsYaw *= 0.9f;
        this.flapsPitchLeft *= 0.9f;
        this.flapsPitchRight *= 0.9f;
        if (this.flapsYaw > 20.0f) {
            this.flapsYaw = 20.0f;
        }
        if (this.flapsYaw < -20.0f) {
            this.flapsYaw = -20.0f;
        }
        if (this.flapsPitchRight > 20.0f) {
            this.flapsPitchRight = 20.0f;
        }
        if (this.flapsPitchRight < -20.0f) {
            this.flapsPitchRight = -20.0f;
        }
        if (this.flapsPitchLeft > 20.0f) {
            this.flapsPitchLeft = 20.0f;
        }
        if (this.flapsPitchLeft < -20.0f) {
            this.flapsPitchLeft = -20.0f;
        }
        if (this.field_70170_p.field_72995_K && !thePlayerIsDrivingThis && this.serverPositionTransitionTicker > 0) {
            double x = this.field_70165_t + (this.field_70118_ct - this.field_70165_t) / (double)this.serverPositionTransitionTicker;
            double d = this.field_70163_u + (this.field_70117_cu - this.field_70163_u) / (double)this.serverPositionTransitionTicker;
            double z = this.field_70161_v + (this.field_70116_cv - this.field_70161_v) / (double)this.serverPositionTransitionTicker;
            double dYaw = MathHelper.func_76138_g((double)(this.serverYaw - (double)this.axes.getYaw()));
            double dPitch = MathHelper.func_76138_g((double)(this.serverPitch - (double)this.axes.getPitch()));
            double dRoll = MathHelper.func_76138_g((double)(this.serverRoll - (double)this.axes.getRoll()));
            this.field_70177_z = (float)((double)this.axes.getYaw() + dYaw / (double)this.serverPositionTransitionTicker);
            this.field_70125_A = (float)((double)this.axes.getPitch() + dPitch / (double)this.serverPositionTransitionTicker);
            float rotationRoll = (float)((double)this.axes.getRoll() + dRoll / (double)this.serverPositionTransitionTicker);
            --this.serverPositionTransitionTicker;
            this.func_70107_b(x, d, z);
            this.setRotation(this.field_70177_z, this.field_70125_A, rotationRoll);
        }
        if (type.labjacFuel > 15.0f) {
            if (this.labjacFuel <= 0.0f) {
                this.throttle = 0.0f;
                this.afterBurning = false;
            }
            if (this.mounted && this.labjacFuel < type.labjacFuel) {
                this.labjacFuel += 50.0f;
            }
            if (type.parasitePlane && this.mounted && this.field_70154_o != null && this.field_70154_o instanceof EntitySeat && ((EntitySeat)this.field_70154_o).driveable instanceof EntityPlane) {
                EntityDriveable Mothership = ((EntitySeat)this.field_70154_o).driveable;
                this.field_70125_A = Mothership.field_70125_A;
                this.field_70177_z = Mothership.field_70177_z;
                this.varGear = false;
            }
            if (this.labjacFuel < type.labjacFuel && (double)this.throttle <= 0.1 && (double)this.throttle > -0.1 && this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u + 1.0), (int)this.field_70161_v) && !this.field_70170_p.func_147437_c((int)this.field_70165_t, (int)(this.field_70163_u - 10.0), (int)this.field_70161_v)) {
                this.labjacFuel += 30.0f;
            }
            if (this.labjacFuel > type.labjacFuel) {
                this.labjacFuel = type.labjacFuel;
            }
            if (this.throttle > 0.05f && this.afterBurning) {
                this.labjacFuel -= 10.0f * this.throttle * type.afterBurnFuelPenalty;
            } else if (this.throttle > 0.05f && !this.afterBurning) {
                this.labjacFuel -= 10.0f * this.throttle;
            }
        }
        if (this.mounted) {
            EntitySeat Seat2;
            if (this.mode != EnumPlaneMode.HELI && this.driveableData.catapult < 44) {
                this.driveableData.catapult += 2;
            }
            this.varGear = true;
            this.field_70125_A *= 0.9f;
            this.accidentDelay = 100;
            if (this.mode != EnumPlaneMode.HELI || this.throttle > 0.5f) {
                this.throttle *= 0.97f;
            }
            if (!type.parasitePlane) {
                this.control.V *= 0.95f;
            }
            if (this.field_70154_o != null && this.field_70154_o instanceof EntitySeat && type.parasitePlane && (Seat2 = (EntitySeat)this.field_70154_o) != null && Seat2.driveable != null) {
                EntityDriveable Mothership = Seat2.driveable;
                this.field_70159_w = Mothership.field_70159_w;
                this.field_70181_x = Mothership.field_70181_x;
                this.field_70179_y = Mothership.field_70179_y;
                if (Mothership instanceof EntityPlane) {
                    EntityPlane entityPlane = (EntityPlane)Mothership;
                    if (entityPlane.control != null && this.control != null) {
                        this.control.V = entityPlane.control.V;
                    }
                }
            }
            if (this.throttle <= 0.05f && this.field_70173_aa % 10 == 0) {
                this.varWing = type.carrierWingFlip;
                this.anim.changeState(this.varWing ? 0 : 1);
            }
        }
        if (this.throttle > 0.05f && this.field_70173_aa % 10 == 0 && !type.AfterburnWing) {
            this.varWing = !type.carrierWingFlip;
            this.anim.changeState(this.varWing ? 0 : 1);
        }
        if (this.driveableData.catapult < 44 && this.driveableData.catapult > 0) {
            this.throttle += 0.025f;
            this.sendDriveableParticle("cloud", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, 150.0f);
        }
        if (this.field_70170_p != null && (type.carrierLandable && this.field_70173_aa > 40 || type.helipadLandable && this.field_70173_aa > 40)) {
            List carrier = this.field_70170_p.func_72872_a(EntitySeat.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - 20.0), (double)(this.field_70163_u - 20.0), (double)(this.field_70161_v - 20.0), (double)(this.field_70165_t + 20.0), (double)(this.field_70163_u + 20.0), (double)(this.field_70161_v + 20.0)));
            for (Object e : carrier) {
                if (!(e instanceof EntitySeat) || !(e instanceof EntitySeat)) continue;
                carrierSpot = (EntitySeat)e;
                if (carrierSpot.seatInfo == null || (carrierSpot.field_70153_n != null || !carrierSpot.seatInfo.carrier) && (carrierSpot.field_70153_n != null || !carrierSpot.seatInfo.helipad || !type.helipadLandable)) continue;
                ++data.carrierTip;
                ++data.carrierTip;
            }
        }
        if (data.carrierTip > 0) {
            --data.carrierTip;
        }
        if (data.carrierTip > 5) {
            data.carrierTip = 5;
        }
        boolean creative = this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayer && ((EntityPlayer)this.seats[0].field_70153_n).field_71075_bZ.field_75098_d || this.hasRemoteDroneCreativeOperator();
        boolean canThrust = creative || data.fuelInTank > 0.0f;
        this.flying = !creative && (this.mode == EnumPlaneMode.PLANE || this.mode == EnumPlaneMode.VTOL) && this.control.V > 0.2f * type.takeoffSpeed;
        float f = 0.99f;
        if (this.seats[0] != null && this.seats[0].field_70153_n != null && this.mode == EnumPlaneMode.HELI && canThrust) {
            if (type.rocketThrottle && this.throttle > 0.1f && this.fuelTimer > 0) {
                this.throttle = 1.0f;
                --this.fuelTimer;
            } else if (this.fuelTimer <= 0) {
                this.throttle = 0.0f;
            } else if (this.throttle > 0.01f) {
                this.throttle = (this.throttle - 0.5f) * f + 0.5f;
            }
        }
        this.updateLegacyHelicopterRotorPower(type, canThrust);
        boolean bl3 = remoteClientReplica = this.field_70170_p.field_72995_K && this.isRemoteDrone();
        if (!remoteClientReplica) {
            this.control.fly(this);
        }
        if ((motion = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y)) > 10.0) {
            this.field_70159_w *= 10.0 / motion;
            this.field_70181_x *= 10.0 / motion;
            this.field_70179_y *= 10.0 / motion;
        }
        for (EntityWheel wheel : this.wheels) {
            if (wheel == null || this.field_70170_p == null) continue;
            if (type.floatOnWater && this.field_70170_p.func_72953_d(this.field_70121_D)) {
                this.field_70181_x = type.buoyancy;
            }
            if (type.floatOnWater || !this.field_70170_p.func_72953_d(this.field_70121_D)) continue;
            this.throttle = 0.0f;
        }
        if (this.field_70170_p.field_72995_K && this.isRemoteDrone()) {
            this.field_70145_X = false;
            for (EntityWheel wheel : this.wheels) {
                if (wheel == null) continue;
                wheel.field_70145_X = false;
            }
        }
        if (!remoteClientReplica) {
            for (EntityWheel wheel : this.wheels) {
                if (wheel == null) continue;
                wheel.field_70167_r = wheel.field_70163_u;
                wheel.func_70091_d(this.field_70159_w, this.onDeck ? 0.0 : this.field_70181_x, this.field_70179_y);
            }
        }
        if (!remoteClientReplica) {
            this.correctWheelPos();
        }
        for (int i = 0; !remoteClientReplica && i < 2; ++i) {
            Vector3f amountToMoveCar = new Vector3f(this.field_70159_w / 2.0, this.onDeck ? 0.0 : this.field_70181_x / 2.0, this.field_70179_y / 2.0);
            for (EntityWheel wheel : this.wheels) {
                if (wheel == null) continue;
                this.field_70122_E = true;
                wheel.field_70122_E = true;
                wheel.field_70177_z = this.axes.getYaw();
                Vector3f wPos = this.getPlaneType().wheelPositions[wheel.ID].position;
                if (type.valkyrie && this.varWing) {
                    wPos = new Vector3f(wPos.x, wPos.y + 5.625f, wPos.z);
                }
                Vector3f targetWheelPos = this.axes.findLocalVectorGlobally(wPos);
                Vector3f currentWheelPos = new Vector3f(wheel.field_70165_t - this.field_70165_t, wheel.field_70163_u - this.field_70163_u, wheel.field_70161_v - this.field_70161_v);
                float targetWheelLength = targetWheelPos.length();
                float currentWheelLength = currentWheelPos.length();
                float dLength = targetWheelLength - currentWheelLength;
                float dAngle = Vector3f.angle(targetWheelPos, currentWheelPos);
                float newLength = currentWheelLength + dLength * type.wheelSpringStrength;
                Vector3f rotateAround = Vector3f.cross(targetWheelPos, currentWheelPos, null);
                Matrix4f mat = new Matrix4f();
                mat.m00 = currentWheelPos.x;
                mat.m10 = currentWheelPos.y;
                mat.m20 = currentWheelPos.z;
                mat.rotate(dAngle * type.wheelSpringStrength, rotateAround);
                if (!(this.field_70173_aa <= 5 || type.remoteDrone && type.remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER || type.valkyrie && this.anim.timeSinceSwitch < 10)) {
                    this.axes.rotateGlobal(-dAngle * type.wheelSpringStrength, rotateAround);
                }
                Vector3f newWheelPos = new Vector3f(mat.m00, mat.m10, mat.m20);
                newWheelPos.normalise().scale(newLength);
                float wheelProportion = 0.75f;
                Vector3f amountToMoveWheel = new Vector3f();
                amountToMoveWheel.x = (newWheelPos.x - currentWheelPos.x) * (1.0f - wheelProportion);
                amountToMoveWheel.y = (newWheelPos.y - currentWheelPos.y) * (1.0f - wheelProportion);
                amountToMoveWheel.z = (newWheelPos.z - currentWheelPos.z) * (1.0f - wheelProportion);
                amountToMoveCar.x -= (newWheelPos.x - currentWheelPos.x) * (1.0f - wheelProportion);
                amountToMoveCar.y -= (newWheelPos.y - currentWheelPos.y) * (1.0f - wheelProportion);
                amountToMoveCar.z -= (newWheelPos.z - currentWheelPos.z) * (1.0f - wheelProportion);
                amountToMoveCar.y = (float)((double)amountToMoveCar.y + (wheel.field_70163_u - wheel.field_70167_r - (this.onDeck ? 0.0 : this.field_70181_x)) * 0.5 / (double)this.wheels.length);
                wheel.func_70091_d(amountToMoveWheel.x, amountToMoveWheel.y, amountToMoveWheel.z);
            }
            this.func_70091_d(amountToMoveCar.x, amountToMoveCar.y, amountToMoveCar.z);
        }
        if (!remoteClientReplica && type.remoteDrone && type.remoteDroneFlightMode == EnumRemoteDroneFlightMode.QUADCOPTER) {
            this.quadcopterPhysics.reconcileAfterMovement(this);
        }
        this.updateKamikazeImpact();
        if (this.field_70128_L) {
            return;
        }
        if (this.field_70154_o != null && this.field_70154_o.getClass().toString().indexOf("mcheli.aircraft.MCH_EntitySeat") > 0) {
            this.axes.setAngles(this.field_70154_o.field_70177_z + 90.0f, 0.0f, 0.0f);
        }
        this.checkForCollisions();
        this.updateFatalCrashGroundImpact();
        if (!this.field_70170_p.field_72995_K && type.legacyEngineSounds) {
            if (this.throttle > 0.01f && this.throttle < 0.2f && this.soundPosition == 0) {
                this.playLegacyEngineSoundForWorldAndRemoteOperator(type.startSound, 50.0f);
                this.soundPosition = type.startSoundLength;
            }
            if (this.throttle > 0.2f && this.soundPosition == 0) {
                this.playLegacyEngineSoundForWorldAndRemoteOperator(type.engineSound, type.engineSoundRange);
                this.soundPosition = type.engineSoundLength;
            }
        }
        if (this.soundPosition > 0) {
            --this.soundPosition;
        }
        if (this.stukaSoundDelay > 0) {
            --this.stukaSoundDelay;
        }
        for (EntitySeat seat : this.seats) {
            boolean localOccupiedSeat;
            boolean remotePilotSeat = seat != null && seat == this.seats[0] && this.isRemoteDrone() && this.isRemoteControlActive();
            boolean bl4 = localOccupiedSeat = this.field_70170_p.field_72995_K && seat != null && seat.field_70153_n != null && seat.field_70153_n == FlansMod.proxy.getThePlayer();
            if (!remotePilotSeat && !localOccupiedSeat && (seat == null || seat.field_70153_n == null || this.field_70173_aa % TeamsManager.seatRate != 0) && (seat == null || seat.field_70153_n != null || this.field_70173_aa % 30 != 0)) continue;
            seat.updatePosition();
        }
        boolean packetRate = true;
        if (thePlayerIsDrivingThis && this.field_70173_aa % TeamsManager.planeRate == 0) {
            FlansMod.getPacketHandler().sendToServer(new PacketPlaneControl(this));
            FlansMod.getPacketHandler().sendToServer(new PacketPlaneAnimator(this));
            this.field_70118_ct = this.field_70165_t;
            this.field_70117_cu = this.field_70163_u;
            this.field_70116_cv = this.field_70161_v;
            this.serverYaw = this.axes.getYaw();
        }
        float updateSpeed = 0.01f;
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa % TeamsManager.planeRate == 0) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaneControl(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, FlansMod.driveableUpdateRange, this.field_71093_bK);
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaneAnimator(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, FlansMod.driveableUpdateRange, this.field_71093_bK);
            EntityPlayerMP remoteOperator2 = this.getRemoteDroneOperator();
            if (remoteOperator2 != null && this.func_70068_e((Entity)remoteOperator2) > (double)(FlansMod.driveableUpdateRange * FlansMod.driveableUpdateRange)) {
                FlansMod.getPacketHandler().sendTo(new PacketPlaneControl(this), remoteOperator2);
                FlansMod.getPacketHandler().sendTo(new PacketPlaneAnimator(this), remoteOperator2);
            }
        } else if (!this.field_70170_p.field_72995_K && this.isRemoteDrone() && (remoteOperator = this.getRemoteDroneOperator()) != null) {
            FlansMod.getPacketHandler().sendTo(new PacketPlaneControl(this), remoteOperator);
        }
    }

    @Override
    public void func_70106_y() {
        if (this.field_70170_p != null && !this.field_70170_p.field_72995_K) {
            RemoteDroneChunkManager.INSTANCE.release(this);
        }
        super.func_70106_y();
        for (EntityWheel wheel : this.wheels) {
            if (wheel == null) continue;
            wheel.func_70106_y();
        }
    }

    @Override
    public boolean gearDown() {
        return this.varGear;
    }

    public boolean attackEntityFrom(DamageSource damagesource, float i, boolean doDamage) {
        PlaneType type = PlaneType.getPlane(this.driveableType);
        if (this.field_70170_p.field_72995_K || this.field_70128_L || damagesource.field_76373_n.equals("arrow") || !type.vanillaDamage && damagesource.field_76373_n.equals("player") && this.seats[0] != null && this.seats[0].field_70153_n != null && !type.evilGolem) {
            return true;
        }
        if (damagesource.field_76373_n.equals("player") && damagesource.func_76346_g().field_70122_E && (this.seats[0] == null || this.seats[0].field_70153_n == null) && this.owner == Factions.getFactionFromPlayer((EntityPlayer)damagesource.func_76346_g()) && !type.unpunchable) {
            this.driveableData.seatBelt = "null";
            ItemStack planeStack = new ItemStack(type.item, 1, this.driveableData.paintjobID);
            planeStack.field_77990_d = new NBTTagCompound();
            this.driveableData.writeToNBT(planeStack.field_77990_d);
            this.func_70099_a(planeStack, 0.5f);
            this.func_70106_y();
        }
        return super.func_70097_a(damagesource, i);
    }

    @Override
    public boolean canHitPart(EnumDriveablePart part) {
        return this.varGear || part != EnumDriveablePart.coreWheel && part != EnumDriveablePart.leftWingWheel && part != EnumDriveablePart.rightWingWheel && part != EnumDriveablePart.tailWheel;
    }

    @Override
    public boolean func_70097_a(DamageSource damagesource, float i) {
        return this.attackEntityFrom(damagesource, i, true);
    }

    public PlaneType getPlaneType() {
        return PlaneType.getPlane(this.driveableType);
    }

    @Override
    protected void dropItemsOnPartDeath(Vector3f midpoint, DriveablePart part) {
    }

    public Vector3f transformPart(Vector3f current, Vector3f target, Vector3f rate) {
        Vector3f newPos = current;
        if (Math.sqrt((current.x - target.x) * (current.x - target.x)) > (double)(rate.x / 2.0f)) {
            if (current.x > target.x) {
                current.x -= rate.x;
            } else if (current.x < target.x) {
                current.x += rate.x;
            }
        } else {
            current.x = target.x;
        }
        if (Math.sqrt((current.y - target.y) * (current.y - target.y)) > (double)(rate.y / 2.0f)) {
            if (current.y > target.y) {
                current.y -= rate.y;
            } else if (current.y < target.y) {
                current.y += rate.y;
            }
        } else {
            current.y = target.y;
        }
        if (Math.sqrt((current.z - target.z) * (current.z - target.z)) > (double)(rate.z / 2.0f)) {
            if (current.z > target.z) {
                current.z -= rate.z;
            } else if (current.z < target.z) {
                current.z += rate.z;
            }
        } else {
            current.z = target.z;
        }
        return newPos;
    }

    @Override
    public String getBombInventoryName() {
        return "Bombs";
    }

    @Override
    public String getMissileInventoryName() {
        return "Missiles";
    }

    @Override
    public boolean hasMouseControlMode() {
        return true;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getScopeCamera() {
        return null;
    }
}

