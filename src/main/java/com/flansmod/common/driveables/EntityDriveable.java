/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import cofh.api.energy.IEnergyContainerItem;
import com.flansmod.api.IControllable;
import com.flansmod.api.IExplodeable;
import com.flansmod.client.EntityCamera;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.debug.EntityDebugVector;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.CollisionBox;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveablePosition;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EntityWheel;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumPlaneMode;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.driveables.PilotGun;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.Seat;
import com.flansmod.common.driveables.ShootPoint;
import com.flansmod.common.driveables.collisions.CollisionPlane;
import com.flansmod.common.driveables.collisions.CollisionShapeBox;
import com.flansmod.common.driveables.collisions.CollisionTest;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.entity.ItemFlansBot;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityDamageSourceFlans;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.DriveableHit;
import com.flansmod.common.network.PacketAnimatedBarrelRecoil;
import com.flansmod.common.network.PacketCurrentMissile;
import com.flansmod.common.network.PacketDriveableDamage;
import com.flansmod.common.network.PacketDriveableDestroy;
import com.flansmod.common.network.PacketDriveableKeyHeld;
import com.flansmod.common.network.PacketFancyScreenShake;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketForceSeatMount;
import com.flansmod.common.network.PacketMissileWeight;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketShakeRecoil;
import com.flansmod.common.network.PacketVehicleKillMessage;
import com.flansmod.common.parts.ItemPart;
import com.flansmod.common.parts.PartType;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.GameTypeTDM;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.hfr.faction.Factions;
import com.hfr.faction.IFaction;
import com.hfr.rvi.RVIDeathTracker;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public abstract class EntityDriveable
extends Entity
implements IControllable,
IExplodeable,
IEntityAdditionalSpawnData {
    public boolean syncFromServer = true;
    public boolean crushed = false;
    public int crushTimer = 40;
    public boolean Evolving = false;
    public boolean isShip = false;
    public boolean atSea = true;
    public boolean aiming = false;
    public int currentGunsight = 0;
    public int seatKickEmergencyMode = 0;
    public int seatKickEmergencyTicks = 0;
    public int seatKickEmergencyAttempts = 0;
    public String seatKickEmergencyPlayer = "";
    public int seatKickEmergencySeatId = -1;
    public long seatKickEmergencyStarted = 0L;
    public int seatKickConfirmedEvents = 0;
    public long seatKickFirstConfirmedTime = 0L;
    public boolean legitimateDeathInProgress = false;
    private boolean rviDeathTransitionArmed = false;
    private boolean rviDeathPublished = false;
    private boolean wreckSpawned = false;
    private boolean[] wreckPartSnapshot = null;
    private boolean tdmFatalOutcomeHandled = false;
    private boolean destructionRewardIssued = false;
    private EntityPlayerMP destructionVictim = null;
    private EntityPlayerMP vehicleKillAttacker = null;
    private InfoType vehicleKillWeapon = null;
    private int vehicleKillItemDamage = 0;
    private boolean vehicleKillDestructionArmed = false;
    private boolean vehicleKillFeedPublished = false;
    public int serverPositionTransitionTicker;
    public double field_70118_ct;
    public double field_70117_cu;
    public double field_70116_cv;
    public double serverYaw;
    public double serverPitch;
    public double serverRoll;
    public DriveableData driveableData;
    public String driveableType;
    public float throttle;
    public float throttlePeepee;
    public float oxygenMeter;
    public float divingFactor = 0.0f;
    public float energy = 0.0f;
    public float maxEnergy = 100.0f;
    public float minEnergy = -100.0f;
    public int crewTotal = 1;
    public boolean flying = false;
    public int doorTimer = 0;
    ItemFlansBot troops = null;
    public float planeRecoil = 0.0f;
    public float pitchSignal = 0.0f;
    public float yawSignal = 0.0f;
    private boolean manualMissileUpHeld;
    private boolean manualMissileDownHeld;
    private boolean manualMissileLeftHeld;
    private boolean manualMissileRightHeld;
    public String currentAmmo;
    public int warpTimer = 3600;
    public int lockLife = 0;
    public EntityWheel[] wheels;
    public boolean gtfo = false;
    public int toggleTimer = 0;
    public boolean shootingTertiary = false;
    public int tertiaryTimer = 0;
    public boolean fuelling;
    public float prevRotationRoll;
    public Vector3f angularVelocity = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean leftMouseHeld = false;
    public boolean rightMouseHeld = false;
    private boolean suicide = false;
    public float shootDelayPrimary;
    public float shootDelaySecondary;
    private int pendingLaunchDelayPrimary;
    private int pendingLaunchDelaySecondary;
    private boolean pendingLaunchPrimary;
    private boolean pendingLaunchSecondary;
    private boolean pendingLaunchEvilPrimary;
    private boolean pendingLaunchEvilSecondary;
    private boolean pendingLaunchSoundPrimary;
    private boolean pendingLaunchSoundSecondary;
    private boolean processingPendingLaunch;
    private boolean suppressShootSound;
    public float minigunSpeedPrimary;
    public float minigunSpeedSecondary;
    public int currentGunPrimary;
    public int currentGunSecondary;
    public float harvesterAngle;
    public RotatedAxes prevAxes;
    public RotatedAxes axes;
    public EntitySeat[] seats;
    private int foundFuel = -1;
    public boolean couldNotFindFuel = false;
    public boolean isAmmoPlaced = false;
    public int lockOnSoundDelay;
    private int[] emitterTimers;
    public int animCountLeft = 0;
    public int animFrameLeft = 0;
    public int animCountRight = 0;
    public int animFrameRight = 0;
    public boolean leftTurnHeld = false;
    public boolean rightTurnHeld = false;
    public boolean isShowedPosition = false;
    public int tickCount = 0;
    public int impactX;
    public int impactY;
    public int impactZ;
    public boolean neverLocked = true;
    private String lastKey;
    public IFaction owner = null;
    public HashMap<String, Integer> unlocks = new HashMap();
    public int timeToUnlock = 100;
    public String ownerName = "None";
    public boolean isRecoil = false;
    public float recoilPos = 0.0f;
    public float lastRecoilPos = 0.0f;
    public float recoilTimer = 0.0f;
    public float primaryRecoilHeight = 0.0f;
    public float secondaryRecoilHeight = 0.0f;
    public int backwardsTimer = 0;
    public float recoilEnergy = 0.0f;
    public float barrelRecoilEnergy = 0.0f;
    public int animatedBarrelRecoilTimer = 0;
    public float prevAnimatedBarrelRecoilEnergy = 0.0f;
    public float animatedBarrelRecoilEnergy = 0.0f;
    public int simpleRecoil = 0;
    public Vector3f lastPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean hugeBoat = false;
    public boolean onDeck = false;
    public double deckHeight = 0.0;
    public int deckCheck = 0;
    public int prevDeckCheck = 0;
    public boolean isMecha = false;
    public boolean disabled = false;
    public int accidentDelay = 0;
    public float propAngle = 0.0f;
    public float prevPropAngle = 0.0f;
    public float rotorAngle = 0.0f;
    public float prevRotorAngle = 0.0f;
    public EntityPlayer humanTarget = null;
    public EntityPlayer softTarget = null;
    public EntityPlane airTarget = null;
    public static final float targetAcquireInterval = 10.0f;
    public float aimYawAA = 0.0f;
    public float aimPitchAA = 0.0f;
    public boolean shootingAA = false;
    public int AATimer = 0;
    public Vector3f evilVector = new Vector3f(0.0f, 0.0f, 0.0f);
    public int flareDelay = 0;
    public int ticksFlareUsing = 0;
    public boolean varFlare;
    public int ticksRepairing = 0;
    public int repairDelay = 0;
    public boolean varRepair;
    public int ramDelay = 0;
    public int nintendoSwitchLite = 10;
    public int fuelTimer = 300;
    public float labjacFuel = 10.0f;
    public int APSdelay = 0;
    public int APSchecker = 5;
    public int APSmax = 295;
    public int shieldHitTimer = 0;
    public float drakonDoorAngle = 0.0f;
    public float drakonArmAngle = 0.0f;
    public float drakonRailAngle = 0.0f;
    public float prevDrakonDoorAngle = 0.0f;
    public float prevDrakonArmAngle = 0.0f;
    public float prevDrakonRailAngle = 0.0f;
    public boolean reloadingDrakon = false;
    public boolean canFireIT1 = true;
    public int stage = 1;
    public int reloadAnimTime = 0;
    public boolean toDeactivate = false;
    public int timeTillDeactivate = 0;
    public Entity LockedTarget = null;
    public Entity ToggleLocked = null;
    public long lastshellswitchedat;
    public boolean canFire = true;
    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase camera;
    protected int invulnerableUnmountCount;
    private ItemStack[][] prevInventoryItems = new ItemStack[][]{null, null};
    public Entity lastAtkEntity = null;
    public boolean ugly = false;
    DriveableType type = this.getDriveableType();
    public boolean epicShip;
    public int maximumCrew;
    public float damageVsCrew = 0.5f;
    public boolean afterBurning = true;
    public int afterburnTicks = 0;
    public boolean thermalScoping = false;
    public boolean mounted = false;
    public boolean carrierTip = false;
    public boolean artilleryMode = false;
    public boolean activeRadar = true;
    public int deployingTroops = 0;
    public int suckingTroops = 0;

    public EntityDriveable(World world) {
        super(world);
        this.axes = new RotatedAxes();
        this.prevAxes = new RotatedAxes();
        this.field_70156_m = true;
        this.func_70105_a(1.5f, 1.5f);
        this.field_70129_M = 0.375f;
        this.field_70158_ak = false;
        this.field_70155_l = 20000.0;
    }

    public EntityDriveable(World world, DriveableType t, DriveableData d) {
        this(world);
        this.driveableType = t.shortName;
        this.driveableData = d;
    }

    @SideOnly(value=Side.CLIENT)
    private void updateLocalVehicleFrustumOverride() {
        boolean localPlayerInside = false;
        boolean occupiedDriveable = false;
        EntityPlayer localPlayer = FlansMod.proxy.getThePlayer();
        if (this.seats != null) {
            for (EntitySeat seat : this.seats) {
                if (seat == null || !(seat.field_70153_n instanceof EntityPlayer)) continue;
                occupiedDriveable = true;
                break;
            }
        }
        if (localPlayer != null) {
            Entity ridden = localPlayer.field_70154_o;
            if (ridden instanceof EntitySeat) {
                EntitySeat localSeat = (EntitySeat)ridden;
                if (localSeat.driveable == this) {
                    localPlayerInside = true;
                } else if (this.seats != null) {
                    for (EntitySeat seat : this.seats) {
                        if (seat != localSeat && (seat == null || seat.field_70153_n != localPlayer)) continue;
                        localPlayerInside = true;
                        break;
                    }
                }
            } else if (this.seats != null) {
                for (EntitySeat seat : this.seats) {
                    if (seat == null || seat.field_70153_n != localPlayer) continue;
                    localPlayerInside = true;
                    break;
                }
            }
        }
        this.field_70158_ak = localPlayerInside || this.isOccupiedDriveableCullingProtected(localPlayer, occupiedDriveable) || this.isWithinExpandedClientView(localPlayer, occupiedDriveable);
    }

    @SideOnly(value=Side.CLIENT)
    private boolean isOccupiedDriveableCullingProtected(EntityPlayer player, boolean occupiedDriveable) {
        if (!occupiedDriveable || player == null) {
            return false;
        }
        double dx = this.field_70165_t - player.field_70165_t;
        double dy = this.field_70163_u - player.field_70163_u;
        double dz = this.field_70161_v - player.field_70161_v;
        return dx * dx + dy * dy + dz * dz <= 65536.0;
    }

    @SideOnly(value=Side.CLIENT)
    private boolean isWithinExpandedClientView(EntityPlayer player, boolean occupiedDriveable) {
        double renderRadius;
        double dz;
        if (player == null || Minecraft.func_71410_x().field_71474_y == null) {
            return false;
        }
        double dx = this.field_70165_t - player.field_70165_t;
        double dy = this.field_70163_u + (double)this.field_70131_O * 0.5 - (player.field_70163_u + (double)player.func_70047_e());
        double distanceSq = dx * dx + dy * dy + (dz = this.field_70161_v - player.field_70161_v) * dz;
        if (distanceSq < 0.01 || distanceSq > 1048576.0) {
            return false;
        }
        double distance = Math.sqrt(distanceSq);
        DriveableType type = this.getDriveableType();
        double d = renderRadius = type == null ? 6.0 : (double)type.getRenderBoundsRadius();
        if (distance <= Math.max(18.0, renderRadius * 2.5)) {
            return true;
        }
        float yaw = player.field_70177_z * (float)Math.PI / 180.0f;
        float pitch = player.field_70125_A * (float)Math.PI / 180.0f;
        float cosPitch = MathHelper.func_76134_b((float)pitch);
        double forwardX = -MathHelper.func_76126_a((float)yaw) * cosPitch;
        double forwardY = -MathHelper.func_76126_a((float)pitch);
        double forwardZ = MathHelper.func_76134_b((float)yaw) * cosPitch;
        double viewDot = (dx * forwardX + dy * forwardY + dz * forwardZ) / distance;
        double angularRadius = Math.toDegrees(Math.asin(Math.min(0.98, renderRadius / distance)));
        float halfAngle = MathHelper.func_76131_a((float)(Minecraft.func_71410_x().field_71474_y.field_74334_X * 0.5f + (float)angularRadius + (occupiedDriveable ? 18.0f : 10.0f)), (float)(occupiedDriveable ? 68.0f : 52.0f), (float)(occupiedDriveable ? 112.0f : 100.0f));
        return viewDot >= Math.cos(Math.toRadians(halfAngle));
    }

    protected void initType(DriveableType type, boolean clientSide) {
        int i;
        this.seats = new EntitySeat[type.numPassengers + 1];
        for (i = 0; i < type.numPassengers + 1; ++i) {
            if (clientSide) continue;
            this.seats[i] = new EntitySeat(this.field_70170_p, this, i);
            this.field_70170_p.func_72838_d((Entity)this.seats[i]);
        }
        this.wheels = new EntityWheel[type.wheelPositions.length];
        for (i = 0; i < this.wheels.length; ++i) {
            if (clientSide) continue;
            this.wheels[i] = new EntityWheel(this.field_70170_p, this, i);
            this.field_70170_p.func_72838_d((Entity)this.wheels[i]);
        }
        this.field_70138_W = type.wheelStepHeight;
        this.field_70129_M = type.yOffset;
        this.emitterTimers = new int[type.emitters.size()];
        for (i = 0; i < type.emitters.size(); ++i) {
            this.emitterTimers[i] = this.field_70146_Z.nextInt(type.emitters.get((int)i).emitRate);
        }
        this.getEntityData().func_74757_a("CanMountEntity", type.canMountEntity);
        this.isShip = type.epicShip;
        for (int ps = 0; ps < 2; ++ps) {
            int istart;
            EnumWeaponType weaponType;
            EnumWeaponType enumWeaponType = weaponType = ps == 0 ? type.primary : type.secondary;
            if (weaponType == EnumWeaponType.GUN) {
                weaponType = EnumWeaponType.NONE;
            }
            if ((istart = this.getInventoryStart(weaponType)) == this.driveableData.getAmmoInventoryStart()) {
                istart += type.numPassengerGunners;
            }
            int isize = this.getInventorySize(weaponType);
            if (istart < 0 && isize <= 0) continue;
            this.prevInventoryItems[ps] = new ItemStack[isize];
            for (int i2 = 0; i2 < isize; ++i2) {
                this.prevInventoryItems[ps][i2] = this.driveableData.func_70301_a(istart + i2);
            }
        }
    }

    protected void func_70014_b(NBTTagCompound tag) {
        this.driveableData.writeToNBT(tag);
        tag.func_74778_a("Type", this.driveableType);
        tag.func_74776_a("RotationYaw", this.axes.getYaw());
        tag.func_74776_a("RotationPitch", this.axes.getPitch());
        tag.func_74776_a("RotationRoll", this.axes.getRoll());
        if (this.owner != null) {
            tag.func_74778_a("owner", this.owner.getName());
        }
        tag.func_74757_a("TDMFatalOutcomeHandled", this.tdmFatalOutcomeHandled);
        tag.func_74757_a("DestructionRewardIssued", this.destructionRewardIssued);
    }

    protected void func_70037_a(NBTTagCompound tag) {
        this.driveableType = tag.func_74779_i("Type");
        this.driveableData = new DriveableData(tag);
        this.initType(DriveableType.getDriveable(this.driveableType), false);
        this.field_70126_B = tag.func_74760_g("RotationYaw");
        this.field_70127_C = tag.func_74760_g("RotationPitch");
        this.prevRotationRoll = tag.func_74760_g("RotationRoll");
        this.axes = new RotatedAxes(this.field_70126_B, this.field_70127_C, this.prevRotationRoll);
        if (tag.func_74764_b("owner")) {
            this.owner = Factions.getFactionFromName(tag.func_74779_i("owner"));
        }
        this.tdmFatalOutcomeHandled = tag.func_74767_n("TDMFatalOutcomeHandled");
        this.destructionRewardIssued = tag.func_74767_n("DestructionRewardIssued");
    }

    public void writeSpawnData(ByteBuf data) {
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)this.driveableType);
        NBTTagCompound tag = new NBTTagCompound();
        this.driveableData.writeToNBT(tag);
        ByteBufUtils.writeTag((ByteBuf)data, (NBTTagCompound)tag);
        data.writeFloat(this.axes.getYaw());
        data.writeFloat(this.axes.getPitch());
        data.writeFloat(this.axes.getRoll());
        for (EnumDriveablePart ep : EnumDriveablePart.values()) {
            DriveablePart part = this.getDriveableData().parts.get((Object)ep);
            data.writeShort((int)((short)part.health));
            data.writeShort((int)((short)part.crew));
            data.writeBoolean(part.onFire);
        }
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)(this.owner == null ? "" : this.owner.getName()));
        data.writeInt(this.unlocks.size());
        for (Map.Entry entry : this.unlocks.entrySet()) {
            ByteBufUtils.writeUTF8String((ByteBuf)data, (String)((String)entry.getKey()));
            data.writeInt(((Integer)entry.getValue()).intValue());
        }
    }

    public void readSpawnData(ByteBuf data) {
        try {
            this.driveableType = ByteBufUtils.readUTF8String((ByteBuf)data);
            this.driveableData = new DriveableData(ByteBufUtils.readTag((ByteBuf)data));
            this.initType(this.getDriveableType(), true);
            this.axes.setAngles(data.readFloat(), data.readFloat(), data.readFloat());
            this.field_70126_B = this.axes.getYaw();
            this.field_70127_C = this.axes.getPitch();
            this.prevRotationRoll = this.axes.getRoll();
            for (EnumDriveablePart ep : EnumDriveablePart.values()) {
                DriveablePart part = this.getDriveableData().parts.get((Object)ep);
                part.health = data.readShort();
                part.crew = data.readShort();
                part.onFire = data.readBoolean();
            }
            this.ownerName = ByteBufUtils.readUTF8String((ByteBuf)data);
            int count = data.readInt();
            this.unlocks.clear();
            for (int i = 0; i < count; ++i) {
                String key = ByteBufUtils.readUTF8String((ByteBuf)data);
                int value = data.readInt();
                this.unlocks.put(key, value);
            }
        }
        catch (Exception e) {
            FlansMod.log("Failed to retreive plane type from server.");
            super.func_70106_y();
            e.printStackTrace();
        }
        this.camera = new EntityCamera(this.field_70170_p, this);
        this.field_70170_p.func_72838_d((Entity)this.camera);
    }

    @Override
    public abstract void onMouseMoved(int var1, int var2);

    @Override
    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getCamera() {
        return this.camera;
    }

    protected boolean canSit(int seat) {
        return this.getDriveableType().numPassengers >= seat && this.seats[seat].field_70153_n == null;
    }

    protected boolean func_70041_e_() {
        return false;
    }

    protected void func_70088_a() {
    }

    public AxisAlignedBB func_70114_g(Entity entity) {
        if (this.seats[0] != null && this.getDriveableType().collisionDamageEnable && this.seats[0].field_70153_n != null && this.throttle > this.getDriveableType().collisionDamageThrottle && entity.field_70173_aa > 100) {
            if (entity instanceof EntityLiving && !entity.func_70115_ae() && !entity.field_70128_L) {
                entity.func_70097_a(DamageSource.field_76367_g, this.throttle * this.throttle * this.getDriveableType().collisionDamageTimes);
                if (this.throttle * this.throttle * this.getDriveableType().collisionDamageTimes > 23.0f && ((EntityLiving)entity).func_110143_aJ() > 0.0f) {
                    FlansMod.proxy.spawnParticle("flansmod.overkill", entity.field_70165_t, entity.field_70163_u - 4.0, entity.field_70161_v, 0.0, 0.1f, 0.0);
                    PacketPlaySound.sendSoundPacket(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 15.0, entity.field_71093_bK, "goreDeath", true);
                    FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", entity.field_70165_t, entity.field_70163_u - 4.0, entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 150.0f, entity.field_71093_bK);
                }
            } else if (entity instanceof EntityPlayer && !entity.func_70115_ae() && !entity.field_70128_L) {
                boolean isFriendly = false;
                if (TeamsManager.getInstance().currentRound != null) {
                    EntityPlayerMP driver = null;
                    for (EntitySeat seat : this.seats) {
                        if (seat.field_70153_n == null || !(seat.field_70153_n instanceof EntityPlayerMP)) continue;
                        driver = (EntityPlayerMP)seat.field_70153_n;
                    }
                    if (driver != null) {
                        EntityPlayerMP victim = (EntityPlayerMP)entity;
                        PlayerData victimData = PlayerHandler.getPlayerData((EntityPlayer)victim);
                        PlayerData driverData = PlayerHandler.getPlayerData(driver);
                        if (victimData.team != null && driverData.team != null && driverData.team.shortName.equals(victimData.team.shortName) && TeamsManager.getInstance().currentRound.gametype.sortScoreboardByTeam()) {
                            isFriendly = true;
                        }
                    }
                    if ((!isFriendly || TeamsManager.getInstance().currentRound.gametype.getFriendlyFire()) && entity != null && driver != null) {
                        if (this.throttle * this.getDriveableType().collisionDamageTimes > 40.0f && ((EntityPlayer)entity).func_110143_aJ() > 0.0f) {
                            FlansMod.proxy.spawnParticle("flansmod.overkill", entity.field_70165_t, entity.field_70163_u - 4.0, entity.field_70161_v, 0.0, 0.1f, 0.0);
                            PacketPlaySound.sendSoundPacket(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 15.0, entity.field_71093_bK, "goreDeath", true);
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", entity.field_70165_t, entity.field_70163_u - 4.0, entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 150.0f, entity.field_71093_bK);
                        }
                        entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)driver), this.throttle * this.getDriveableType().collisionDamageTimes);
                    }
                } else {
                    entity.func_70097_a(DamageSource.field_76367_g, this.throttle * this.throttle * this.getDriveableType().collisionDamageTimes);
                    if (this.throttle * this.throttle * this.getDriveableType().collisionDamageTimes > 23.0f && ((EntityPlayer)entity).func_110143_aJ() > 0.0f) {
                        FlansMod.proxy.spawnParticle("flansmod.overkill", entity.field_70165_t, entity.field_70163_u - 4.0, entity.field_70161_v, 0.0, 0.1f, 0.0);
                        PacketPlaySound.sendSoundPacket(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 15.0, entity.field_71093_bK, "goreDeath", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", entity.field_70165_t, entity.field_70163_u - 4.0, entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 150.0f, entity.field_71093_bK);
                    }
                }
            }
        }
        return this.field_70121_D;
    }

    public AxisAlignedBB func_70046_E() {
        return this.field_70121_D;
    }

    public boolean func_70104_M() {
        return false;
    }

    public double func_70042_X() {
        return -0.3;
    }

    public boolean func_70097_a(DamageSource damagesource, float i) {
        if (this.field_70170_p.field_72995_K || this.field_70128_L) {
            return true;
        }
        if (this.isMountedEntity(damagesource.func_76346_g())) {
            return false;
        }
        boolean broken = this.attackPart(EnumDriveablePart.core, damagesource, i);
        if (i > 0.0f) {
            this.checkPartsWhenAttacked();
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
        }
        return true;
    }

    public boolean attackAllPartsFromExplosion(DamageSource source, float damage) {
        if (this.field_70170_p.field_72995_K || this.field_70128_L || source == null || damage <= 0.0f || this.getDriveableData() == null || this.getDriveableData().parts == null) {
            return false;
        }
        boolean affected = false;
        for (DriveablePart part : this.getDriveableData().parts.values()) {
            if (part == null || part.type == null || part.maxHealth <= 0 || part.health <= 0) continue;
            this.attackPart(part.type, source, damage);
            affected = true;
        }
        if (affected) {
            this.checkPartsWhenAttacked();
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
        }
        return affected;
    }

    public boolean isMountedEntity(Entity entity) {
        if (entity != null) {
            Entity entity2 = this.field_70170_p.func_73045_a(entity.func_145782_y());
            for (EntitySeat seat : this.seats) {
                if (seat.field_70153_n == null || seat.field_70153_n != entity && seat.field_70153_n != entity2) continue;
                return true;
            }
        }
        return false;
    }

    public void func_70106_y() {
        if (!this.field_70170_p.field_72995_K) {
            this.publishVehicleKillFeed();
            this.publishArmedRVIDeath();
            this.legitimateDeathInProgress = true;
            this.clearSeatKickEmergencyAll();
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDestroy(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 4096.0f, this.field_71093_bK);
            if (this.seats != null) {
                for (EntitySeat seat : this.seats) {
                    if (seat == null || seat.field_70153_n == null) continue;
                    seat.field_70153_n.func_70078_a(null);
                }
            }
        }
        super.func_70106_y();
        if (this.field_70170_p.field_72995_K) {
            if (this.camera != null) {
                this.camera.func_70106_y();
            }
            return;
        }
        if (this.seats != null) {
            for (EntitySeat seat : this.seats) {
                if (seat == null) continue;
                seat.func_70106_y();
            }
        }
    }

    public void func_70100_b_(EntityPlayer par1EntityPlayer) {
    }

    public boolean func_70067_L() {
        return true;
    }

    public void func_70108_f(Entity entity) {
    }

    public void func_70056_a(double d, double d1, double d2, float f, float f1, int i) {
        if (this.field_70173_aa > 1) {
            return;
        }
        if (!(this.field_70153_n instanceof EntityPlayer) || !FlansMod.proxy.isThePlayer((EntityPlayer)this.field_70153_n)) {
            if (this.syncFromServer) {
                this.serverPositionTransitionTicker = i + 5;
            } else {
                double var10 = d - this.field_70165_t;
                double var12 = d1 - this.field_70163_u;
                double var14 = d2 - this.field_70161_v;
                double var16 = var10 * var10 + var12 * var12 + var14 * var14;
                if (var16 <= 1.0) {
                    return;
                }
                this.serverPositionTransitionTicker = 3;
            }
            this.field_70118_ct = d;
            this.field_70117_cu = d1;
            this.field_70116_cv = d2;
            this.serverYaw = f;
            this.serverPitch = f1;
        }
    }

    public void setIT1(boolean canFire, boolean reloading, int stag, int stageTime) {
        if (this.field_70170_p.field_72995_K && this.field_70173_aa % 5 == 0) {
            this.canFireIT1 = canFire;
            this.reloadingDrakon = reloading;
            this.stage = stag;
            this.reloadAnimTime = stageTime;
        }
    }

    public void setPositionRotationAndMotion(double x, double y, double z, float yaw, float pitch, float roll, double motX, double motY, double motZ, float velYaw, float velPitch, float velRoll, float throt, float steeringYaw, float throtPP) {
        if (this.field_70170_p.field_72995_K) {
            this.field_70118_ct = x;
            this.field_70117_cu = y;
            this.field_70116_cv = z;
            this.serverYaw = yaw;
            this.serverPitch = pitch;
            this.serverRoll = roll;
            this.serverPositionTransitionTicker = 5;
        } else {
            this.func_70107_b(x, y, z);
            this.field_70126_B = yaw;
            this.field_70127_C = pitch;
            this.prevRotationRoll = roll;
            this.setRotation(yaw, pitch, roll);
        }
        this.field_70159_w = motX;
        this.field_70181_x = motY;
        this.field_70179_y = motZ;
        this.angularVelocity = new Vector3f(velYaw, velPitch, velRoll);
        this.throttle = throt;
        this.throttlePeepee = throtPP;
    }

    public void func_70016_h(double d, double d1, double d2) {
        this.field_70159_w = d;
        this.field_70181_x = d1;
        this.field_70179_y = d2;
    }

    @Override
    public boolean pressKey(int key, EntityPlayer player) {
        if (this.type.epicShip && !this.atSea) {
            return false;
        }
        if (!this.field_70170_p.field_72995_K && key == 9 && this.getDriveableType().modePrimary == EnumFireMode.SEMIAUTO) {
            this.shoot(false, false);
            return true;
        }
        if (!this.field_70170_p.field_72995_K && key == 8 && this.getDriveableType().modeSecondary == EnumFireMode.SEMIAUTO) {
            this.shoot(true, false);
            return true;
        }
        return false;
    }

    @Override
    public void updateKeyHeldState(int key, boolean held) {
        if (this.field_70170_p.field_72995_K) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableKeyHeld(key, held));
            if (key == 2) {
                this.leftTurnHeld = true;
                this.rightTurnHeld = false;
            } else if (key == 3) {
                this.rightTurnHeld = true;
                this.leftTurnHeld = false;
            } else {
                this.leftTurnHeld = false;
                this.rightTurnHeld = false;
            }
        }
        this.setManualMissileControlHeld(key, held);
        switch (key) {
            case 9: {
                if (TeamsManager.violence) break;
                this.leftMouseHeld = held;
                break;
            }
            case 8: {
                if (!TeamsManager.violence) {
                    this.rightMouseHeld = held;
                }
                this.suicide = true;
                break;
            }
            case 30: {
                if (this.seats == null || this.tertiaryTimer >= 4) break;
                this.tertiaryTimer += 2;
                break;
            }
            case 31: {
                if (this.seats == null || this.toggleTimer > 0) break;
                this.gtfo = !this.gtfo;
                ((ICommandSender)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText("Passengers are now " + (this.gtfo ? "banned" : "allowed")));
                this.toggleTimer = 20;
            }
        }
    }

    public void setManualMissileControlHeld(int key, boolean held) {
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

    public void shoot(boolean secondary, boolean evil) {
        DriveableType type = this.getDriveableType();
        if (this.seats[0] == null) {
            return;
        }
        if (!this.processingPendingLaunch && this.hasPendingLaunch(secondary)) {
            return;
        }
        if (type.IT1 && !this.canFireIT1 && type.weaponType(secondary) == EnumWeaponType.MISSILE) {
            return;
        }
        if (!this.canFire) {
            return;
        }
        if (this.getShootDelay(secondary) <= 0.0f && (!type.epicShip || this.atSea)) {
            int launchDelay;
            if (!this.processingPendingLaunch && (launchDelay = this.getConfiguredLaunchDelay(secondary)) > 0) {
                this.queuePendingLaunch(secondary, evil, launchDelay);
                return;
            }
            if (type.secondaryRecoil && this.rightMouseHeld) {
                this.ramDelay = 30;
            }
            if (type.primaryRecoil && this.leftMouseHeld) {
                this.ramDelay = 30;
            }
            ArrayList<ShootPoint> shootPoints = type.shootPoints(secondary);
            EnumWeaponType weaponType = type.weaponType(secondary);
            if (shootPoints.size() == 0) {
                return;
            }
            int currentGun = this.getCurrentGun(secondary);
            if (type.alternate(secondary)) {
                currentGun = (currentGun + 1) % shootPoints.size();
                this.setCurrentGun(currentGun, secondary);
                this.shootEach(type, shootPoints.get(currentGun), currentGun, secondary, weaponType, evil);
            } else {
                for (int i = 0; i < shootPoints.size(); ++i) {
                    this.shootEach(type, shootPoints.get(i), i, secondary, weaponType, evil);
                }
            }
        }
    }

    private boolean hasPendingLaunch(boolean secondary) {
        return secondary ? this.pendingLaunchSecondary : this.pendingLaunchPrimary;
    }

    private void queuePendingLaunch(boolean secondary, boolean evil, int delay) {
        int countdown = Math.max(1, delay + 1);
        if (secondary) {
            this.pendingLaunchSecondary = true;
            this.pendingLaunchEvilSecondary = evil;
            this.pendingLaunchDelaySecondary = countdown;
            this.pendingLaunchSoundSecondary = this.playPendingLaunchSound(true);
        } else {
            this.pendingLaunchPrimary = true;
            this.pendingLaunchEvilPrimary = evil;
            this.pendingLaunchDelayPrimary = countdown;
            this.pendingLaunchSoundPrimary = this.playPendingLaunchSound(false);
        }
    }

    private boolean playPendingLaunchSound(boolean secondary) {
        DriveableType activeType = this.getDriveableType();
        if (activeType == null) {
            return false;
        }
        String sound = activeType.shootSound(secondary);
        if (sound == null || sound.length() == 0) {
            return false;
        }
        EnumWeaponType weaponType = activeType.weaponType(secondary);
        float range = weaponType == EnumWeaponType.MISSILE || weaponType == EnumWeaponType.SHELL ? (float)activeType.gunSoundRange : 50.0f;
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, range, this.field_71093_bK, sound, false);
        if (this instanceof EntityPlane) {
            EntityPlayerMP remoteOperator = ((EntityPlane)this).getRemoteDroneOperator();
            PacketPlaySound.sendSoundPacketToListener(remoteOperator, this.field_70165_t, this.field_70163_u, this.field_70161_v, sound, false, false, 0, range, "");
        }
        return true;
    }

    private void updatePendingLaunches() {
        boolean soundAlreadyPlaying;
        boolean evil;
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        if (this.pendingLaunchPrimary && --this.pendingLaunchDelayPrimary <= 0) {
            evil = this.pendingLaunchEvilPrimary;
            soundAlreadyPlaying = this.pendingLaunchSoundPrimary;
            this.pendingLaunchPrimary = false;
            this.pendingLaunchEvilPrimary = false;
            this.pendingLaunchSoundPrimary = false;
            this.firePendingLaunch(false, evil, soundAlreadyPlaying);
        }
        if (this.pendingLaunchSecondary && --this.pendingLaunchDelaySecondary <= 0) {
            evil = this.pendingLaunchEvilSecondary;
            soundAlreadyPlaying = this.pendingLaunchSoundSecondary;
            this.pendingLaunchSecondary = false;
            this.pendingLaunchEvilSecondary = false;
            this.pendingLaunchSoundSecondary = false;
            this.firePendingLaunch(true, evil, soundAlreadyPlaying);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void firePendingLaunch(boolean secondary, boolean evil, boolean soundAlreadyPlaying) {
        this.processingPendingLaunch = true;
        this.suppressShootSound = soundAlreadyPlaying;
        try {
            this.shoot(secondary, evil);
        }
        finally {
            this.suppressShootSound = false;
            this.processingPendingLaunch = false;
        }
    }

    private int getConfiguredLaunchDelay(boolean secondary) {
        DriveableType activeType = this.getDriveableType();
        if (activeType == null) {
            return 0;
        }
        return Math.max(0, secondary ? activeType.launchDelaySecondary : activeType.launchDelayPrimary);
    }

    private boolean driverIsCreative() {
        EntityLivingBase pilot = this.getPilotWeaponShooter();
        return pilot instanceof EntityPlayer && ((EntityPlayer)pilot).field_71075_bZ.field_75098_d;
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

    public void spawnParticle(ArrayList<DriveableType.ShootParticle> list, ShootPoint shootPoint, Vector3f v) {
        for (DriveableType.ShootParticle s : list) {
            float bkx = shootPoint.rootPos.position.x;
            float bky = shootPoint.rootPos.position.y;
            float bkz = shootPoint.rootPos.position.z;
            Vector3f velocity = new Vector3f(s.x, s.y, s.z);
            Vector3f vv = this.lastPos;
            velocity = this.getDirection(shootPoint, velocity);
            if (shootPoint.rootPos.part == EnumDriveablePart.core) {
                Vector3f v2 = this.axes.findLocalVectorGlobally(shootPoint.rootPos.position);
                Vector3f v3 = this.rotate(this.seats[0].looking.findLocalVectorGlobally(shootPoint.offPos));
                Vector3f.add(v2, v3, v);
            }
            this.sendDriveableParticle(s.name, this.field_70165_t + (double)v.x, this.field_70163_u + (double)v.y, this.field_70161_v + (double)v.z, velocity.x, velocity.y, velocity.z, 150.0f);
            shootPoint.rootPos.position.x = bkx;
            shootPoint.rootPos.position.y = bky;
            shootPoint.rootPos.position.z = bkz;
        }
    }

    public void shootEach(DriveableType type, ShootPoint shootPoint, int currentGun, boolean secondary, EnumWeaponType weaponType, boolean evil) {
        Vector3f gunVec = this.getFiringPosition(shootPoint);
        Vector3f lookVectorClassic = this.getLookVector(shootPoint);
        Vector3f lookVector = this.axes.findLocalVectorGlobally(new Vector3f(1.0f, 0.0f, shootPoint.convergentAngle));
        EntityPlayer fakePlayer = null;
        if (evil && this.humanTarget != null) {
            fakePlayer = this.humanTarget;
        }
        if (shootPoint.musik) {
            lookVector = this.axes.findLocalVectorGlobally(new Vector3f(1.0f, shootPoint.convergentAngle, 0.0f));
        }
        if (shootPoint.convergentAngle == 0.0f) {
            lookVector = lookVectorClassic;
        }
        Vector3f evilTarget = new Vector3f(this.aimYawAA, this.aimPitchAA, 0.0f);
        if (evil && this.seats != null && this.seats[1] != null) {
            Vector3f evilTargetAdvanced;
            float evilX = (float)Math.cos(this.seats[1].looking.getYaw());
            float evilY = (float)Math.sin(this.seats[1].looking.getPitch());
            float evilZ = (float)(-Math.sin(this.seats[1].looking.getYaw()));
            lookVector = evilTargetAdvanced = new Vector3f((double)evilX + (double)(type.evilSpread * 0.1f) * (1.0 - Math.random()), (double)evilY + (double)(type.evilSpread * 0.1f) * (1.0 - Math.random()), (double)evilZ + (double)(type.evilSpread * 0.1f) * (1.0 - Math.random()));
        }
        if (evil) {
            Vector3f evilTargetConverted;
            lookVector = evilTargetConverted = new Vector3f((double)this.evilVector.x + (double)(type.evilSpread * 0.1f) * (1.0 - Math.random()), (double)this.evilVector.y + (double)(type.evilSpread * 0.1f) * (1.0 - Math.random()), (double)this.evilVector.z + (double)(type.evilSpread * 0.1f) * (1.0 - Math.random()));
        }
        Vector3f freeLookVec = lookVector;
        EntityLivingBase pilotWeaponShooter = this.getPilotWeaponShooter();
        if ((type.planeCoaxPrimary || type.planeCoaxSecondary) && pilotWeaponShooter instanceof EntityPlayer && (!this.hasVirtualPilotWeaponControl() || this.seats[0] != null && this.seats[0].field_70153_n != null)) {
            EntityPlayer owner = (EntityPlayer)pilotWeaponShooter;
            if (evil) {
                owner = fakePlayer;
            }
            freeLookVec = new Vector3f((float)owner.func_70040_Z().field_72450_a, (float)owner.func_70040_Z().field_72448_b, (float)owner.func_70040_Z().field_72449_c);
            if (!secondary && type.planeCoaxPrimary || secondary && type.planeCoaxSecondary) {
                lookVector = freeLookVec;
            }
        }
        if (this.seats[0] != null && shootPoint.rootPos.part == EnumDriveablePart.barrel) {
            lookVector = this.getBarrelDirection(shootPoint);
        }
        Vector3f gunVecFake = this.getFakeFiringPosition(shootPoint);
        if (!secondary && type.fixedPrimaryFire) {
            lookVector = this.axes.findLocalVectorGlobally(type.primaryFireAngle);
            if (shootPoint.rootPos.part == EnumDriveablePart.turret) {
                lookVector = this.getPositionOnTurret(type.primaryFireAngle, false);
            }
            if (shootPoint.rootPos.part == EnumDriveablePart.barrel) {
                Vector3f vector3f = lookVector = type.hasAdjustingBarrelFCS() && this.seats[0] != null ? this.getBarrelDirection(shootPoint) : this.getPositionOnTurret(type.primaryFireAngle, true);
            }
        }
        if (secondary && type.fixedSecondaryFire) {
            lookVector = this.axes.findLocalVectorGlobally(type.secondaryFireAngle);
            if (shootPoint.rootPos.part == EnumDriveablePart.turret) {
                lookVector = this.getPositionOnTurret(type.secondaryFireAngle, false);
            }
            if (shootPoint.rootPos.part == EnumDriveablePart.barrel) {
                Vector3f vector3f = lookVector = type.hasAdjustingBarrelFCS() && this.seats[0] != null ? this.getBarrelDirection(shootPoint) : this.getPositionOnTurret(type.secondaryFireAngle, true);
            }
        }
        if (weaponType == EnumWeaponType.SHELL || weaponType == EnumWeaponType.BOMB && (type.secondaryDoor || type.primaryDoor)) {
            this.isRecoil = true;
        }
        if (shootPoint.rootPos.part == null) {
            return;
        }
        if (!this.isPartIntact(shootPoint.rootPos.part)) {
            return;
        }
        if (shootPoint.rootPos instanceof PilotGun) {
            ItemStack bulletItemStack = this.driveableData.ammo[this.getDriveableType().numPassengerGunners + currentGun];
            PilotGun pilotGun = (PilotGun)shootPoint.rootPos;
            GunType gunType = pilotGun.type;
            if (gunType != null) {
                ShootableType bullet;
                float shellSpeed = gunType.bulletSpeed;
                if (type.rangingGun) {
                    shellSpeed = type.bulletSpeed;
                }
                if (bulletItemStack != null && bulletItemStack.func_77973_b() instanceof ItemShootable && TeamsManager.bulletsEnabled && this.driveableData.overheatSuffer < 1 && (gunType.isAmmo(bullet = ((ItemShootable)bulletItemStack.func_77973_b()).type) && !type.epicShip && this.ticksRepairing == 0 || type.epicShip && gunType.isAmmo(bullet) && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).health > 3 && this.ticksFlareUsing <= 0)) {
                    if (type.coaxRecoil) {
                        this.isRecoil = true;
                    }
                    this.spawnParticle(type.shootParticle(secondary), shootPoint, gunVec);
                    this.driveableData.overheat += 5;
                    Object human = null;
                    human = evil ? this.humanTarget : this.getPilotWeaponShooter();
                    this.spawnShootableEntity(bulletItemStack, ((ItemShootable)bulletItemStack.func_77973_b()).getEntity(this.field_70170_p, Vector3f.add(new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v), gunVec, null), lookVector, (EntityLivingBase)human, gunType.bulletSpread / 2.0f, gunType.damage, gunType.bulletSpeed, bulletItemStack.func_77960_j(), type, type.evilGolem));
                    this.triggerAnimatedBarrelRecoil(secondary, weaponType);
                    this.triggerPrimaryGunCannonRecoil(secondary, weaponType, (EntityLivingBase)human);
                    int one = 1;
                    if (evil || this.driverIsCreative()) {
                        one = 0;
                    }
                    int damage = bulletItemStack.func_77960_j();
                    bulletItemStack.func_77964_b(damage + one);
                    if (damage + 1 == bulletItemStack.func_77958_k()) {
                        bulletItemStack.func_77964_b(0);
                        if (!(type.evilGolem && this.driverIsCreative() && evil)) {
                            --bulletItemStack.field_77994_a;
                            if (bulletItemStack.field_77994_a <= 0) {
                                this.onWeaponInventoryChanged(secondary);
                                bulletItemStack = null;
                            }
                            this.driveableData.func_70299_a(this.getDriveableType().numPassengerGunners + currentGun, bulletItemStack);
                        }
                    }
                    if (this.epicShip) {
                        this.setShootDelay((int)((double)type.shootDelay(secondary) / (((double)(this.driveableData.totalCrew * this.driveableData.totalCrew) + (double)this.driveableData.maximumCrew * 0.1) / ((double)(this.driveableData.maximumCrew * this.driveableData.maximumCrew) * 0.9))), secondary);
                    }
                    if (!this.epicShip) {
                        this.setShootDelay(type.shootDelay(secondary), secondary);
                    }
                    if (type.secondaryRecoil && this.rightMouseHeld) {
                        this.ramDelay = 30;
                    }
                    if (type.primaryRecoil && this.leftMouseHeld) {
                        this.ramDelay = 30;
                    }
                    String shootSound = type.shootSound(secondary);
                    if (!this.suppressShootSound) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, shootSound, false, false, this.simpleRecoil, "");
                        if (this instanceof EntityPlane) {
                            EntityPlayerMP remoteOperator = ((EntityPlane)this).getRemoteDroneOperator();
                            PacketPlaySound.sendSoundPacketToListener(remoteOperator, this.field_70165_t, this.field_70163_u, this.field_70161_v, shootSound, false, false, this.simpleRecoil, 50.0f, "");
                        }
                    }
                    this.simpleRecoil = 0;
                }
            }
        } else {
            switch (weaponType) {
                case BOMB: {
                    if (!TeamsManager.bombsEnabled) break;
                    int slot = -1;
                    for (int i = this.driveableData.getBombInventoryStart(); i < this.driveableData.getBombInventoryStart() + type.numBombSlots; ++i) {
                        ItemStack bomb = this.driveableData.func_70301_a(i);
                        if (bomb == null || !(bomb.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(((ItemBullet)bomb.func_77973_b()).type, weaponType)) continue;
                        slot = i;
                    }
                    if (slot == -1) break;
                    boolean spread = false;
                    boolean damageMultiplier = true;
                    float shellSpeed = 0.0f;
                    ItemStack bulletStack = this.driveableData.func_70301_a(slot);
                    ItemBullet bulletItem = (ItemBullet)bulletStack.func_77973_b();
                    if (shootPoint.rootPos instanceof PilotGun) {
                        PilotGun pilotGun = (PilotGun)shootPoint.rootPos;
                        GunType damage = pilotGun.type;
                    }
                    EntityShootable bulletEntity = bulletItem.getEntity(this.field_70170_p, Vec3.func_72443_a((double)((double)gunVec.x + this.field_70165_t), (double)((double)gunVec.y + this.field_70163_u), (double)((double)gunVec.z + this.field_70161_v)), this.axes.getYaw(), this.axes.getPitch(), this.field_70159_w, this.field_70181_x, this.field_70179_y, this.getPilotWeaponShooter(), (float)damageMultiplier, this.driveableData.func_70301_a(slot).func_77960_j(), type);
                    this.spawnShootableEntity(bulletStack, bulletEntity);
                    this.spawnParticle(type.shootParticle(secondary), shootPoint, gunVec);
                    if (type.secondaryDoor || type.primaryDoor) {
                        this.isRecoil = true;
                    }
                    if (!(type.evilGolem || this.driverIsCreative() || evil)) {
                        bulletStack.func_77964_b(bulletStack.func_77960_j() + 1);
                        if (bulletStack.func_77960_j() == bulletStack.func_77958_k()) {
                            bulletStack.func_77964_b(0);
                            --bulletStack.field_77994_a;
                            if (bulletStack.field_77994_a == 0) {
                                this.onWeaponInventoryChanged(secondary);
                                bulletStack = null;
                            }
                        }
                        this.driveableData.func_70299_a(slot, bulletStack);
                    }
                    if (this.epicShip) {
                        this.setShootDelay((int)((double)type.shootDelay(secondary) / (((double)(this.driveableData.totalCrew * this.driveableData.totalCrew) + (double)this.driveableData.maximumCrew * 0.1) / ((double)(this.driveableData.maximumCrew * this.driveableData.maximumCrew) * 0.9))), secondary);
                    }
                    if (!this.epicShip) {
                        this.setShootDelay(type.shootDelay(secondary), secondary);
                    }
                    if (type.secondaryRecoil && this.rightMouseHeld) {
                        this.ramDelay = 30;
                    }
                    if (type.primaryRecoil && this.leftMouseHeld) {
                        this.ramDelay = 30;
                    }
                    if (!this.suppressShootSound && type.shootSound(secondary) != null) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.shootSound(secondary), false, false, this.simpleRecoil, "");
                    }
                    this.simpleRecoil = 0;
                    break;
                }
                case MISSILE: 
                case SHELL: {
                    this.tryRecoil();
                    if ((!TeamsManager.shellsEnabled || type.epicShip || this.ticksRepairing != 0 || this.driveableData.overheatSuffer >= 1) && (!type.epicShip || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).health <= 3 || this.ticksFlareUsing > 0)) break;
                    int slot = -1;
                    for (int i = this.driveableData.getMissileInventoryStart(); i < this.driveableData.getMissileInventoryStart() + type.numMissileSlots; ++i) {
                        ItemStack shell = this.driveableData.func_70301_a(i);
                        if (shell == null || !(shell.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(((ItemBullet)shell.func_77973_b()).type, weaponType)) continue;
                        slot = i;
                    }
                    if (slot == -1) break;
                    boolean damageMultiplier = true;
                    float spread = type.bulletSpread;
                    float shellSpeed = type.bulletSpeed;
                    ItemStack bulletStack = this.driveableData.func_70301_a(slot);
                    ItemBullet bulletItem = (ItemBullet)bulletStack.func_77973_b();
                    float pupperinoSpeed = 1.0f;
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).maxHealth > 5) {
                        pupperinoSpeed = 1.3f;
                    }
                    Object human = null;
                    human = evil ? this.humanTarget : this.getPilotWeaponShooter();
                    EntityShootable bulletEntity = bulletItem.getEntity(this.field_70170_p, Vector3f.add(gunVecFake, new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v), null), lookVector, (EntityLivingBase)human, spread, (float)damageMultiplier, pupperinoSpeed * shellSpeed * bulletItem.type.speedMultiplier, this.driveableData.func_70301_a(slot).func_77960_j(), type, type.evilGolem);
                    this.spawnShootableEntity(this.driveableData.func_70301_a(slot), bulletEntity);
                    this.spawnParticle(type.shootParticle(secondary), shootPoint, gunVec);
                    this.isRecoil = true;
                    if (type.fancyScreenShake && human != null) {
                        PacketFancyScreenShake.send(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.fancyScreenShakePrimaryIntensity, type.fancyScreenShakePrimaryDuration, type.fancyScreenShakeRange, this.field_71093_bK);
                    } else if (type.cannonRecoil > 1 && human != null) {
                        PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.cannonRecoil, 10.0f, this.field_71093_bK);
                    }
                    this.driveableData.overheat += 5;
                    if (type.distantShootSound(secondary) != null) {
                        FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.distantShootSound(secondary), type.distantSoundRange), this.field_70165_t, this.field_70163_u, this.field_70161_v, type.gunSoundRange, type.distantSoundRange, this.field_71093_bK);
                    }
                    if (!(type.evilGolem || this.driverIsCreative() || evil)) {
                        bulletStack.func_77964_b(bulletStack.func_77960_j() + 1);
                        if (bulletStack.func_77960_j() == bulletStack.func_77958_k()) {
                            bulletStack.func_77964_b(0);
                            --bulletStack.field_77994_a;
                            if (bulletStack.field_77994_a == 0) {
                                this.onWeaponInventoryChanged(secondary);
                                bulletStack = null;
                            }
                        }
                        this.driveableData.func_70299_a(slot, bulletStack);
                    }
                    if (this.epicShip) {
                        this.setShootDelay((int)((double)type.shootDelay(secondary) / (((double)(this.driveableData.totalCrew * this.driveableData.totalCrew) + (double)this.driveableData.maximumCrew * 0.1) / ((double)(this.driveableData.maximumCrew * this.driveableData.maximumCrew) * 0.9))), secondary);
                    }
                    if (!this.epicShip) {
                        this.setShootDelay(type.shootDelay(secondary), secondary);
                    }
                    if (type.secondaryRecoil && this.rightMouseHeld) {
                        this.ramDelay = 30;
                    }
                    if (type.primaryRecoil && this.leftMouseHeld) {
                        this.ramDelay = 30;
                    }
                    if (!this.suppressShootSound && type.shootSound(secondary) != null) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.gunSoundRange, this.field_71093_bK, type.shootSound(secondary), false, false, this.simpleRecoil, "");
                        if (this.getDriveableType().shootDelayPrimary > 60.0f || this.getDriveableType().loudCannon || this.getDriveableType().earRape) {
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.gunSoundRange + 5, this.field_71093_bK, type.shootSound(secondary), false);
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.gunSoundRange + 10, this.field_71093_bK, type.shootSound(secondary), false);
                        }
                        if (this.getDriveableType().earRape) {
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.gunSoundRange + 15, this.field_71093_bK, type.shootSound(secondary), false);
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.gunSoundRange + 20, this.field_71093_bK, type.shootSound(secondary), false);
                        }
                    }
                    this.simpleRecoil = 0;
                    this.canFireIT1 = false;
                    break;
                }
                case GUN: {
                    break;
                }
                case MINE: {
                    break;
                }
            }
        }
    }

    public Vector3f getOrigin(ShootPoint dp) {
        Vector3f localGunVec = new Vector3f(dp.rootPos.position);
        if (dp.rootPos.part == EnumDriveablePart.turret || dp.rootPos.part == EnumDriveablePart.barrel) {
            RotatedAxes rootAxes = dp.rootPos.part == EnumDriveablePart.barrel ? new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f) : this.seats[0].looking;
            Vector3f.sub(localGunVec, this.getDriveableType().turretOrigin, localGunVec);
            localGunVec = rootAxes.findLocalVectorGlobally(localGunVec);
            Vector3f.add(localGunVec, this.getDriveableType().turretOrigin, localGunVec);
        }
        return this.rotate(localGunVec);
    }

    public Vector3f getPositionOnTurret(Vector3f vecIn, boolean barrel) {
        Vector3f transform = vecIn;
        RotatedAxes yawOnlyLooking = new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f);
        if (barrel) {
            yawOnlyLooking = this.seats[0].looking;
        }
        Vector3f.sub(transform, this.getDriveableType().turretOrigin, transform);
        transform = yawOnlyLooking.findLocalVectorGlobally(transform);
        Vector3f.add(transform, this.getDriveableType().turretOrigin, transform);
        Vector3f turretOriginOffset = new Vector3f(this.getDriveableType().turretOriginOffset);
        turretOriginOffset = yawOnlyLooking.findLocalVectorGloballyYaw(turretOriginOffset);
        Vector3f.add(transform, turretOriginOffset, transform);
        return this.rotate(transform);
    }

    public Vector3f getFlyOverTopAttackPoint(float clearance) {
        boolean useTurretTransform;
        DriveablePart turret = this.driveableData == null ? null : this.driveableData.parts.get((Object)EnumDriveablePart.turret);
        CollisionBox box = turret == null ? null : turret.box;
        boolean bl = useTurretTransform = box != null && this.seats != null && this.seats.length > 0 && this.seats[0] != null;
        if (box == null && this.driveableData != null) {
            float highest = Float.NEGATIVE_INFINITY;
            for (DriveablePart part : this.driveableData.parts.values()) {
                float top;
                if (part == null || part.box == null || part.dead || !((top = part.box.y + part.box.h) > highest)) continue;
                highest = top;
                box = part.box;
            }
        }
        Vector3f local = box != null ? new Vector3f(box.x + box.w * 0.5f, box.y + box.h, box.z + box.d * 0.5f) : new Vector3f(0.0f, Math.max(1.0f, this.field_70131_O), 0.0f);
        Vector3f offset = useTurretTransform ? this.getPositionOnTurret(local, false) : this.rotate(local);
        return new Vector3f((float)this.field_70165_t + offset.x, (float)this.field_70163_u + offset.y + Math.max(0.25f, clearance), (float)this.field_70161_v + offset.z);
    }

    public Vector3f getVelocityOnTurret(Vector3f vecIn, boolean barrel) {
        Vector3f transform = new Vector3f(vecIn);
        RotatedAxes yawOnlyLooking = new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f);
        if (barrel) {
            yawOnlyLooking = this.seats[0].looking;
        }
        return this.rotate(yawOnlyLooking.findLocalVectorGlobally(transform));
    }

    public Vector3f getDirection(ShootPoint dp, Vector3f vIn) {
        Vector3f localGunVec = new Vector3f(vIn);
        localGunVec = this.seats[0].looking.findLocalVectorGlobally(localGunVec);
        return this.rotate(localGunVec);
    }

    public Vector3f getBarrelDirection(ShootPoint dp) {
        Vector3f direction = this.getDirection(dp, new Vector3f(1.0f, 0.0f, dp.convergentAngle));
        float lengthSq = direction.lengthSquared();
        if (lengthSq > 1.0E-4f) {
            float length = (float)Math.sqrt(lengthSq);
            direction.x /= length;
            direction.y /= length;
            direction.z /= length;
        }
        return direction;
    }

    public Vector3f getLookVector(ShootPoint dp) {
        return this.axes.getXAxis();
    }

    public Vector3f getFiringPosition(ShootPoint dp) {
        Vector3f rootVector = new Vector3f(dp.rootPos.position);
        Vector3f offsetVector = new Vector3f(dp.offPos);
        Vector3f localGunVec = new Vector3f(dp.rootPos.position);
        if (dp.rootPos.part == EnumDriveablePart.turret || dp.rootPos.part == EnumDriveablePart.barrel) {
            if (offsetVector.x == 0.0f && offsetVector.y == 0.0f && offsetVector.z == 0.0f) {
                RotatedAxes rootAxes = dp.rootPos.part == EnumDriveablePart.barrel ? new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f) : this.seats[0].looking;
                Vector3f.sub(localGunVec, this.getDriveableType().turretOrigin, localGunVec);
                localGunVec = rootAxes.findLocalVectorGlobally(localGunVec);
                Vector3f.add(localGunVec, this.getDriveableType().turretOrigin, localGunVec);
            } else {
                RotatedAxes yawOnlyLooking = new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f);
                Vector3f.sub(rootVector, this.getDriveableType().turretOrigin, rootVector);
                rootVector = yawOnlyLooking.findLocalVectorGlobally(rootVector);
                Vector3f.add(rootVector, this.getDriveableType().turretOrigin, rootVector);
                Vector3f.sub(offsetVector, this.getDriveableType().turretOrigin, offsetVector);
                offsetVector = this.seats[0].looking.findLocalVectorGlobally(offsetVector);
                Vector3f.add(rootVector, offsetVector, localGunVec);
            }
        }
        return this.rotate(localGunVec);
    }

    public Vector3f getFakeFiringPosition(ShootPoint dp) {
        Vector3f rootVector = new Vector3f(dp.rootPos.position);
        Vector3f offsetVector = new Vector3f(dp.offPos);
        Vector3f localGunVec = new Vector3f(dp.rootPos.position);
        Vector3f dumbOffset = new Vector3f(0.0f, offsetVector.y, offsetVector.z);
        Vector3f Xoffset = new Vector3f(offsetVector.x, 0.0f, 0.0f);
        if (dp.rootPos.part == EnumDriveablePart.turret || dp.rootPos.part == EnumDriveablePart.barrel) {
            if (offsetVector.x == 0.0f && offsetVector.y == 0.0f && offsetVector.z == 0.0f) {
                RotatedAxes rootAxes = dp.rootPos.part == EnumDriveablePart.barrel ? new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f) : this.seats[0].looking;
                Vector3f.sub(localGunVec, this.getDriveableType().turretOrigin, localGunVec);
                localGunVec = rootAxes.findLocalVectorGlobally(localGunVec);
                Vector3f.add(localGunVec, this.getDriveableType().turretOrigin, localGunVec);
            } else {
                RotatedAxes yawOnlyLooking = new RotatedAxes(this.seats[0].looking.getYaw(), 0.0f, 0.0f);
                Vector3f.sub(rootVector, this.getDriveableType().turretOrigin, rootVector);
                rootVector = yawOnlyLooking.findLocalVectorGlobally(rootVector);
                Vector3f.add(rootVector, this.getDriveableType().turretOrigin, rootVector);
                Vector3f.sub(offsetVector, this.getDriveableType().turretOrigin, offsetVector);
                offsetVector = this.seats[0].looking.findLocalVectorGlobally(offsetVector);
                Vector3f.add(rootVector, dumbOffset, localGunVec);
            }
        }
        return this.rotate(localGunVec);
    }

    public void correctWheelPos() {
        if (this.field_70173_aa % 200 == 0) {
            for (EntityWheel wheel : this.wheels) {
                if (wheel == null) continue;
                Vector3f target = this.axes.findLocalVectorGlobally(this.getDriveableType().wheelPositions[wheel.ID].position);
                target.x = (float)((double)target.x + this.field_70165_t);
                target.y = (float)((double)target.y + this.field_70163_u);
                target.z = (float)((double)target.z + this.field_70161_v);
                int tf = 1;
                int cf = 1;
                int range = 5;
                if (MathHelper.func_76135_e((float)(target.x - (float)wheel.field_70165_t)) > (float)range) {
                    wheel.field_70165_t = (target.x * (float)tf + (float)wheel.field_70165_t * (float)cf) / (float)(tf + cf);
                }
                if (MathHelper.func_76135_e((float)(target.y - (float)wheel.field_70163_u)) > (float)range) {
                    wheel.field_70163_u = (target.y * (float)tf + (float)wheel.field_70163_u * (float)cf) / (float)(tf + cf);
                }
                if (!(MathHelper.func_76135_e((float)(target.z - (float)wheel.field_70161_v)) > (float)range)) continue;
                wheel.field_70161_v = (target.z * (float)tf + (float)wheel.field_70161_v * (float)cf) / (float)(tf + cf);
            }
        }
    }

    public void func_70071_h_() {
        boolean canThrust;
        DriveablePart part;
        Iterator emitter;
        int i;
        if (this.field_70170_p != null && this.field_70170_p.field_72995_K) {
            this.updateLocalVehicleFrustumOverride();
        }
        this.epicShip = this.getDriveableType().epicShip;
        super.func_70071_h_();
        DriveableType type = this.getDriveableType();
        DriveableData data = this.getDriveableData();
        boolean bl = this.hugeBoat = this.getDriveableType().floatOnWater && this.getDriveableType().wheelStepHeight == 0.0f || this.getDriveableType().solid;
        if (this.toggleTimer > 0) {
            --this.toggleTimer;
        }
        if (this.tertiaryTimer > 0) {
            --this.tertiaryTimer;
            this.shootingTertiary = true;
        } else {
            this.shootingTertiary = false;
        }
        if (this.AATimer > 0) {
            --this.AATimer;
            this.shootingAA = true;
        } else {
            this.shootingAA = false;
        }
        this.mounted = this.func_70115_ae();
        if (this.driveableData.overheat > 0) {
            --this.driveableData.overheat;
        }
        if (this.driveableData.overheat < 0) {
            this.driveableData.overheat = 0;
        }
        if (this.driveableData.overheat > type.overheatLimit) {
            this.driveableData.overheatSuffer = type.overheatPenalty;
            PacketPlaySound.sendSoundPacket(this.seats[0].field_70165_t, this.seats[0].field_70163_u, this.seats[0].field_70161_v, 15.0, this.field_71093_bK, type.overheatSound, false);
        }
        if (this.driveableData.overheat > 0) {
            this.driveableData.overheat -= type.coolingBonus;
        }
        if (this.driveableData.overheatSuffer > 0) {
            --this.driveableData.overheatSuffer;
        }
        if (this.field_70173_aa % 5 == 0 && (type.lockOnToPlanes || type.lockOnToVehicles || type.lockOnToMechas || type.lockOnToLivings || type.lockOnToPlayers)) {
            EntityPlayer Pilot = null;
            if (this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayer) {
                Pilot = (EntityPlayer)this.seats[0].field_70153_n;
            }
            if (this.LockedTarget != null && Pilot != null && Pilot instanceof EntityPlayerMP) {
                FlansMod.getPacketHandler().sendTo(new PacketFlak(this.LockedTarget.field_70165_t, this.LockedTarget.field_70163_u + 1.0, this.LockedTarget.field_70161_v, 1, "lockederino"), (EntityPlayerMP)Pilot);
            }
            float fakeMotionX = 0.0f;
            float fakeMotionY = -1.0f * this.axes.getPitch() / 50.0f;
            float fakeMotionZ = 0.0f;
            if ((double)this.axes.getYaw() < 22.5 && (double)this.axes.getYaw() >= -22.5) {
                fakeMotionX = 1.2f;
                fakeMotionZ = 0.0f;
            }
            if ((double)this.axes.getYaw() < 67.5 && (double)this.axes.getYaw() >= 22.5) {
                fakeMotionX = 0.6f;
                fakeMotionZ = 0.6f;
            }
            if ((double)this.axes.getYaw() >= 67.5 && (double)this.axes.getYaw() < 112.5) {
                fakeMotionX = 0.0f;
                fakeMotionZ = 1.2f;
            }
            if ((double)this.axes.getYaw() >= 112.5 && (double)this.axes.getYaw() < 157.5) {
                fakeMotionX = -0.6f;
                fakeMotionZ = 0.6f;
            }
            if ((double)this.axes.getYaw() < -157.5 || (double)this.axes.getYaw() >= 157.5) {
                fakeMotionX = -1.2f;
                fakeMotionZ = 0.0f;
            }
            if ((double)this.axes.getYaw() < -112.5 && (double)this.axes.getYaw() >= -157.5) {
                fakeMotionX = -0.6f;
                fakeMotionZ = -0.6f;
            }
            if ((double)this.axes.getYaw() > -112.5 && (double)this.axes.getYaw() <= -67.5) {
                fakeMotionX = 0.0f;
                fakeMotionZ = -1.2f;
            }
            if ((double)this.axes.getYaw() > -67.5 && (double)this.axes.getYaw() <= -22.5) {
                fakeMotionX = 0.6f;
                fakeMotionZ = -0.6f;
            }
            Vector3f motionVec = new Vector3f(fakeMotionX, fakeMotionY, fakeMotionZ);
            Entity closestEntity = null;
            float closestAngle = type.maxLockOnAngle * (float)Math.PI / 180.0f;
            for (Object obj : this.field_70170_p.field_72996_f) {
                Entity entity = (Entity)obj;
                String etype = entity.getEntityData().func_74779_i("EntityType");
                if (entity instanceof EntityLivingBase || !(type.lockOnToMechas && entity instanceof EntityMecha || type.lockOnToVehicles && entity instanceof EntityVehicle || type.lockOnToVehicles && etype.equals("Vehicle") || type.lockOnToPlanes && entity instanceof EntityPlane || type.lockOnToPlanes && etype.equals("Plane")) && (!type.lockOnToPlayers || !(entity instanceof EntityPlayer))) continue;
                Vector3f relPosVec = new Vector3f(entity.field_70165_t - this.field_70165_t, entity.field_70163_u - this.field_70163_u, entity.field_70161_v - this.field_70161_v);
                float angle = Math.abs(Vector3f.angle(motionVec, relPosVec));
                Vector3f missileDirection = (Vector3f)motionVec.normalise();
                Vector3f targetDirection = (Vector3f)new Vector3f(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y).normalise();
                boolean rearLock = false;
                if (Math.abs(missileDirection.x - targetDirection.x) < 0.5f && Math.abs(missileDirection.y - targetDirection.y) < 0.5f && Math.abs(missileDirection.z - targetDirection.z) < 0.5f) {
                    rearLock = true;
                }
                BulletType currentMissile = null;
                boolean earlyinfrared = false;
                boolean antiRadiation = false;
                currentMissile = BulletType.getBullet(this.currentAmmo);
                if (currentMissile != null && currentMissile.earlyInfrared) {
                    earlyinfrared = true;
                }
                if (currentMissile != null && currentMissile.antiRadiation) {
                    antiRadiation = true;
                }
                if (entity != this.LockedTarget && (angle < closestAngle && !earlyinfrared || angle < closestAngle && earlyinfrared && rearLock)) {
                    closestEntity = entity;
                    closestAngle = angle;
                }
                if (this.lockLife >= 5 || this.LockedTarget == null || this.LockedTarget != entity || !(angle > closestAngle && !earlyinfrared || angle > closestAngle && earlyinfrared) && rearLock) continue;
                if (Pilot != null) {
                    Pilot.func_145747_a((IChatComponent)new ChatComponentText("Primary Target Lost"));
                }
                this.LockedTarget = this.ToggleLocked;
            }
            if (closestEntity != null) {
                this.ToggleLocked = closestEntity;
                if (closestEntity instanceof EntityDriveable && !this.field_70170_p.field_72995_K && Pilot != null && closestEntity != this.LockedTarget && this.ToggleLocked != null && this.LockedTarget == null) {
                    EntityDriveable target = (EntityDriveable)closestEntity;
                    Pilot.func_145747_a((IChatComponent)new ChatComponentText("Successfully Locked Onto Target: " + target.getDriveableType().name));
                    this.LockedTarget = this.ToggleLocked;
                    this.ToggleLocked = closestEntity;
                }
                this.lockLife += 15;
            }
            if (this.LockedTarget == this.ToggleLocked) {
                this.ToggleLocked = null;
            }
        }
        if (this.lockLife > 80) {
            this.lockLife = 80;
        } else if (this.lockLife > 0 && this.driveableData.targetSwitchTimer < 6) {
            --this.lockLife;
        }
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 5 == 0 && this instanceof EntityPlane) {
            ItemBullet ammo;
            ItemStack stack;
            int bodyfat = 0;
            if (type.numBombSlots > 0) {
                int bombEnd;
                int bombStart = this.driveableData.getBombInventoryStart();
                for (int i2 = bombEnd = bombStart + type.numBombSlots - 1; i2 >= bombStart; --i2) {
                    stack = this.driveableData.func_70301_a(i2);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemBullet) || stack.field_77994_a <= 0) continue;
                    ammo = (ItemBullet)stack.func_77973_b();
                    if (!this.getDriveableType().ammo.contains(ammo.type)) continue;
                    bodyfat += ammo.type.missileWeight * stack.field_77994_a;
                }
            }
            if (type.numMissileSlots > 0) {
                int missileEnd;
                int missileStart = this.driveableData.getMissileInventoryStart();
                for (int i3 = missileEnd = missileStart + type.numMissileSlots - 1; i3 >= missileStart; --i3) {
                    stack = this.driveableData.func_70301_a(i3);
                    if (stack == null || !(stack.func_77973_b() instanceof ItemBullet) || stack.field_77994_a <= 0) continue;
                    ammo = (ItemBullet)stack.func_77973_b();
                    if (!this.getDriveableType().ammo.contains(ammo.type)) continue;
                    bodyfat += ammo.type.missileWeight * stack.field_77994_a;
                }
            }
            this.driveableData.addedWeight = bodyfat;
            if (this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayerMP) {
                FlansMod.getPacketHandler().sendTo(new PacketMissileWeight(this.func_145782_y(), bodyfat), (EntityPlayerMP)this.seats[0].field_70153_n);
            }
        }
        if (!this.field_70170_p.field_72995_K && type.numMissileSlots > 0 && this.field_70173_aa % 5 == 0) {
            int missileSlotEnd;
            int slot = -1;
            int missileSlotStart = this.driveableData.getMissileInventoryStart();
            for (int i4 = missileSlotEnd = missileSlotStart + type.numMissileSlots - 1; i4 >= missileSlotStart; --i4) {
                ItemStack shellCurrent = this.driveableData.func_70301_a(i4);
                if (shellCurrent == null || !(shellCurrent.func_77973_b() instanceof ItemBullet) || !this.getDriveableType().ammo.contains(((ItemBullet)shellCurrent.func_77973_b()).type)) continue;
                slot = i4;
                break;
            }
            if (slot != -1 && this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayerMP) {
                FlansMod.getPacketHandler().sendTo(new PacketCurrentMissile(this.func_145782_y(), this.driveableData.func_70301_a(slot)), (EntityPlayerMP)this.seats[0].field_70153_n);
            }
        }
        if (this.driveableData.WarpLimit < type.numPassengers) {
            --this.warpTimer;
            if (this.warpTimer == 1) {
                ++this.driveableData.WarpLimit;
            }
            if (this.warpTimer <= 0) {
                this.warpTimer = 1200;
            }
        } else {
            this.warpTimer = 1200;
        }
        if (this.hugeBoat) {
            for (int i5 = 0; i5 < this.field_70170_p.field_72996_f.size(); ++i5) {
                Object obj = this.field_70170_p.field_72996_f.get(i5);
                if (obj instanceof EntityPlayer && !this.isPartOfThis((Entity)obj)) {
                    this.moveRiders((Entity)obj);
                }
                if (!(obj instanceof EntityWheel) || this.isPartOfThis((Entity)obj) || this.func_70032_d((Entity)obj) <= this.getDriveableType().bulletDetectionRadius) {
                    // empty if block
                }
                if (obj instanceof EntityDriveable && !this.isPartOfThis((Entity)obj) && !(this.func_70032_d((Entity)obj) <= this.getDriveableType().bulletDetectionRadius)) continue;
            }
        }
        if (this.aiming && !this.field_70170_p.field_72995_K && this.seats != null) {
            for (EntitySeat seat : this.seats) {
                if (seat == null || !type.nightScope && !seat.seatInfo.nightScope || !(seat.field_70153_n instanceof EntityLivingBase)) continue;
                ((EntityLivingBase)seat.field_70153_n).func_70690_d(new PotionEffect(Potion.field_76439_r.field_76415_H, 60));
            }
        }
        this.onDeck = this.deckCheck != this.prevDeckCheck;
        float e = (float)Math.E;
        float power = (float)(-0.5 * (double)this.backwardsTimer);
        if (this.backwardsTimer > 0) {
            this.recoilEnergy = (float)(((double)this.getDriveableType().primaryRecoilHeight - (double)this.getDriveableType().primaryRecoilHeight * Math.pow(e, power)) * Math.pow(0.9f, this.backwardsTimer));
            float barrelRecoilHeight = Math.max(1.0f, this.getDriveableType().primaryRecoilHeight);
            this.barrelRecoilEnergy = (float)(((double)barrelRecoilHeight - (double)barrelRecoilHeight * Math.pow(e, power)) * Math.pow(0.9f, this.backwardsTimer));
        } else {
            this.recoilEnergy = 0.0f;
            this.barrelRecoilEnergy = 0.0f;
        }
        this.prevAnimatedBarrelRecoilEnergy = this.animatedBarrelRecoilEnergy;
        if (this.animatedBarrelRecoilTimer > 0) {
            float returnTicks = Math.max(2.0f, this.getDriveableType().recoilTime);
            float returnDecay = (float)Math.pow(0.02, 1.0 / (double)returnTicks);
            this.animatedBarrelRecoilEnergy *= returnDecay;
            --this.animatedBarrelRecoilTimer;
        } else {
            this.animatedBarrelRecoilEnergy = 0.0f;
        }
        float engineSum = 0.0f;
        float engineTotal = 0.0f;
        float engine1 = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).health;
        float engine2 = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine2)).health;
        float engine3 = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine3)).health;
        float engine4 = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine4)).health;
        float engine5 = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine5)).health;
        float engine6 = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine6)).health;
        float engine1m = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).maxHealth;
        float engine2m = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine2)).maxHealth;
        float engine3m = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine3)).maxHealth;
        float engine4m = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine4)).maxHealth;
        float engine5m = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine5)).maxHealth;
        float engine6m = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine6)).maxHealth;
        engineSum = engine1 + engine2 + engine3 + engine4 + engine5 + engine6;
        engineTotal = engine1m + engine2m + engine3m + engine4m + engine5m + engine6m;
        float engineRatio = (engineSum + 1.0f) / engineTotal;
        if (this.throttle > engineRatio) {
            this.throttle = engineRatio;
        }
        if (type.IT1 && !this.disabled) {
            boolean fireButtonheld = false;
            if (type.weaponType(false) == EnumWeaponType.MISSILE) {
                fireButtonheld = this.leftMouseHeld;
            }
            if (type.weaponType(true) == EnumWeaponType.MISSILE) {
                fireButtonheld = this.rightMouseHeld;
            }
            this.prevDrakonDoorAngle = this.drakonDoorAngle;
            this.prevDrakonArmAngle = this.drakonArmAngle;
            this.prevDrakonRailAngle = this.drakonRailAngle;
            if (this.canFireIT1) {
                this.reloadingDrakon = false;
            }
            if (this.stage == 0) {
                this.stage = 1;
            }
            if (this.stage == 8 && fireButtonheld) {
                this.stage = 1;
                this.timeTillDeactivate = 5;
                this.toDeactivate = true;
            }
            if (this.timeTillDeactivate <= 0 && this.toDeactivate) {
                this.canFireIT1 = false;
                this.toDeactivate = false;
            }
            if (this.reloadAnimTime <= 0) {
                this.IT1Reload();
            }
            --this.reloadAnimTime;
            --this.timeTillDeactivate;
        }
        if (this.shieldHitTimer > 0) {
            --this.shieldHitTimer;
        }
        this.prevPropAngle = this.propAngle;
        this.prevRotorAngle = this.rotorAngle;
        if (this.throttle != 0.0f) {
            this.propAngle = (float)((double)this.propAngle + Math.pow(this.throttle, 0.4) * 1.5);
            this.rotorAngle += this.throttle / 7.0f;
        }
        if (this.leftMouseHeld && !this.disabled || this.ticksRepairing > 1) {
            this.tryRecoil();
            this.setRecoilTimer();
        }
        if (this.rightMouseHeld && (type.secondaryDoor || type.coaxRecoil) && !this.disabled) {
            this.tryRecoil();
            this.setRecoilTimer();
        }
        this.lastRecoilPos = this.recoilPos;
        if (this.recoilPos > 180.0f - 180.0f / type.recoilTime) {
            this.recoilPos = 0.0f;
        }
        if (this.recoilTimer <= 0.0f) {
            this.isRecoil = false;
        }
        if (this.isRecoil) {
            this.recoilPos += 180.0f / type.recoilTime;
        }
        if (this.recoilTimer >= 0.0f) {
            this.recoilTimer -= 1.0f;
            ++this.backwardsTimer;
        } else {
            this.backwardsTimer = 0;
        }
        if (this.recoilTimer < 0.1f * this.getDriveableType().shootDelayPrimary) {
            this.backwardsTimer = 0;
        }
        this.checkInventoryChanged();
        if (this.field_70170_p.func_72953_d(this.field_70121_D) && !this.hugeBoat) {
            if (this.throttle >= type.maxThrottleInWater) {
                this.throttle = type.maxThrottleInWater;
            }
            if (this.throttle <= -type.maxThrottleInWater) {
                this.throttle = -type.maxThrottleInWater;
            }
            if (this.field_70170_p.func_72953_d(this.field_70121_D.func_72329_c().func_72317_d(0.0, (double)type.maxDepth, 0.0))) {
                this.throttle = 0.0f;
                this.disabled = true;
            }
        } else {
            this.disabled = false;
        }
        if (TeamsManager.violence) {
            this.throttle = 0.0f;
        }
        if (TeamsManager.movieProp) {
            this.throttle = 1.0f;
        }
        if (this.isShowedPosition) {
            for (Object obj : this.field_70170_p.field_72996_f) {
                Entity entityy = (Entity)obj;
                if (!(entityy instanceof EntityPlayer)) continue;
                ((EntityPlayer)entityy).func_145747_a((IChatComponent)new ChatComponentText("Position is " + this.field_70165_t + this.field_70161_v + " Distance is " + this.func_70032_d(entityy)));
            }
        }
        DriveablePart bow = this.getDriveableData().parts.get((Object)EnumDriveablePart.bow);
        DriveablePart stern = this.getDriveableData().parts.get((Object)EnumDriveablePart.stern);
        DriveablePart leftShip = this.getDriveableData().parts.get((Object)EnumDriveablePart.left);
        DriveablePart right = this.getDriveableData().parts.get((Object)EnumDriveablePart.right);
        DriveablePart midsection = this.getDriveableData().parts.get((Object)EnumDriveablePart.midsection);
        if (type.epicShip && (this.ticksFlareUsing > 0 || bow.health <= 0 && bow.maxHealth > 0 || stern.health <= 0 && stern.maxHealth > 0 || leftShip.health <= 0 && leftShip.maxHealth > 0 || right.health <= 0 && right.maxHealth > 0 || midsection.health <= 0 && midsection.maxHealth > 0) || this.ticksRepairing > 0) {
            this.throttle = 0.0f;
        }
        if (type.crewEngine && (double)this.throttle > 0.01 && this.throttle > (float)this.driveableData.totalCrew / (float)this.driveableData.maximumCrew) {
            this.throttle = (float)this.driveableData.totalCrew / (float)this.driveableData.maximumCrew;
        }
        if (type.crewEngine && (double)this.throttle < -0.01 && this.throttle < -1.0f * (float)this.driveableData.totalCrew / (float)this.driveableData.maximumCrew) {
            this.throttle = -1.0f * (float)this.driveableData.totalCrew / (float)this.driveableData.maximumCrew;
        }
        if (this.field_70154_o != null) {
            this.invulnerableUnmountCount = 80;
        } else if (this.invulnerableUnmountCount > 0) {
            --this.invulnerableUnmountCount;
        }
        if (!this.field_70170_p.field_72995_K) {
            int i6;
            for (i6 = 0; i6 < this.getDriveableType().numPassengers + 1; ++i6) {
                if (this.seats[i6] != null && this.seats[i6].field_70175_ag) continue;
                this.seats[i6] = new EntitySeat(this.field_70170_p, this, i6);
                this.field_70170_p.func_72838_d((Entity)this.seats[i6]);
            }
            for (i6 = 0; i6 < type.wheelPositions.length; ++i6) {
                if (this.wheels[i6] != null && this.wheels[i6].field_70175_ag) continue;
                this.wheels[i6] = new EntityWheel(this.field_70170_p, this, i6);
                this.field_70170_p.func_72838_d((Entity)this.wheels[i6]);
            }
        }
        if (this.hasEnoughFuel()) {
            this.harvesterAngle += this.throttle / 5.0f;
        }
        for (DriveablePart part2 : this.getDriveableData().parts.values()) {
            Vector3f pos;
            if (part2.box == null) continue;
            part2.update(this);
            if (this.field_70170_p.field_72995_K) {
                Vector3f posturret;
                if (part2.onFire) {
                    pos = this.axes.findLocalVectorGlobally(new Vector3f(part2.box.x + this.field_70146_Z.nextFloat() * part2.box.w, part2.box.y + this.field_70146_Z.nextFloat() * part2.box.h, part2.box.z + this.field_70146_Z.nextFloat() * part2.box.d));
                    this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, 0.0, 0.0, 0.0);
                }
                if (part2.health > 0 && part2.health < part2.maxHealth / 2) {
                    pos = this.axes.findLocalVectorGlobally(new Vector3f(part2.box.x + this.field_70146_Z.nextFloat() * part2.box.w, part2.box.y + this.field_70146_Z.nextFloat() * part2.box.h, part2.box.z + this.field_70146_Z.nextFloat() * part2.box.d));
                    this.field_70170_p.func_72869_a(part2.health < part2.maxHealth / 4 ? "largesmoke" : "smoke", this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, 0.0, 0.0, 0.0);
                }
                if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).health == 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).health > 0) {
                    pos = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).box.d));
                    this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, 0.0, 0.0, 0.0);
                    posturret = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.d));
                    this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)posturret.x, this.field_70163_u + (double)posturret.y, this.field_70161_v + (double)posturret.z, 0.0, 0.0, 0.0);
                }
                if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).health == 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).health > 0) {
                    pos = this.axes.findLocalVectorGlobally(new Vector3f(part2.box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).box.d));
                    this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, 0.0, 0.0, 0.0);
                    posturret = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.d));
                    this.field_70170_p.func_72869_a("flame", this.field_70165_t + (double)posturret.x, this.field_70163_u + (double)posturret.y, this.field_70161_v + (double)posturret.z, 0.0, 0.0, 0.0);
                }
                if (type.epicShip && this.ticksFlareUsing > 0 || this.ticksRepairing > 0) {
                    Vector3f posleft;
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).maxHealth > 0) {
                        posleft = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posleft.x, this.field_70163_u + (double)posleft.y, this.field_70161_v + (double)posleft.z, 1, "heart"), this.field_70165_t + (double)posleft.x, this.field_70163_u + (double)posleft.y, this.field_70161_v + (double)posleft.z, 200.0f, this.field_71093_bK);
                    }
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxHealth > 0) {
                        posleft = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posleft.x, this.field_70163_u + (double)posleft.y, this.field_70161_v + (double)posleft.z, 1, "heart"), this.field_70165_t + (double)posleft.x, this.field_70163_u + (double)posleft.y, this.field_70161_v + (double)posleft.z, 200.0f, this.field_71093_bK);
                    }
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).maxHealth > 0) {
                        posleft = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posleft.x, this.field_70163_u + (double)posleft.y, this.field_70161_v + (double)posleft.z, 1, "heart"), this.field_70165_t + (double)posleft.x, this.field_70163_u + (double)posleft.y, this.field_70161_v + (double)posleft.z, 200.0f, this.field_71093_bK);
                    }
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).maxHealth > 0) {
                        Vector3f posright = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posright.x, this.field_70163_u + (double)posright.y, this.field_70161_v + (double)posright.z, 1, "heart"), this.field_70165_t + (double)posright.x, this.field_70163_u + (double)posright.y, this.field_70161_v + (double)posright.z, 200.0f, this.field_71093_bK);
                    }
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).maxHealth > 0) {
                        Vector3f posbow = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posbow.x, this.field_70163_u + (double)posbow.y, this.field_70161_v + (double)posbow.z, 1, "heart"), this.field_70165_t + (double)posbow.x, this.field_70163_u + (double)posbow.y, this.field_70161_v + (double)posbow.z, 200.0f, this.field_71093_bK);
                    }
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).maxHealth > 0) {
                        Vector3f posstern = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posstern.x, this.field_70163_u + (double)posstern.y, this.field_70161_v + (double)posstern.z, 1, "heart"), this.field_70165_t + (double)posstern.x, this.field_70163_u + (double)posstern.y, this.field_70161_v + (double)posstern.z, 200.0f, this.field_71093_bK);
                    }
                    if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).maxHealth > 0) {
                        Vector3f posmid = this.axes.findLocalVectorGlobally(new Vector3f(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).box.x + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).box.w, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).box.y + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).box.h, this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).box.z + this.field_70146_Z.nextFloat() * this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).box.d));
                        FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t + (double)posmid.x, this.field_70163_u + (double)posmid.y, this.field_70161_v + (double)posmid.z, 1, "heart"), this.field_70165_t + (double)posmid.x, this.field_70163_u + (double)posmid.y, this.field_70161_v + (double)posmid.z, 200.0f, this.field_71093_bK);
                    }
                }
            }
            if (part2.onFire) {
                if (this.field_70170_p.func_72896_J() && this.field_70146_Z.nextInt(40) == 0) {
                    part2.onFire = false;
                }
                pos = this.axes.findLocalVectorGlobally(new Vector3f(part2.box.x + part2.box.w / 2.0f, part2.box.y + part2.box.h / 2.0f, part2.box.z + part2.box.d / 2.0f));
                if (this.field_70170_p.func_147439_a(MathHelper.func_76128_c((double)(this.field_70165_t + (double)pos.x)), MathHelper.func_76128_c((double)(this.field_70163_u + (double)pos.y)), MathHelper.func_76128_c((double)(this.field_70161_v + (double)pos.z))).func_149688_o() != Material.field_151586_h) continue;
                part2.onFire = false;
                continue;
            }
            pos = this.axes.findLocalVectorGlobally(new Vector3f(part2.box.x / 16.0f + part2.box.w / 32.0f, part2.box.y / 16.0f + part2.box.h / 32.0f, part2.box.z / 16.0f + part2.box.d / 32.0f));
        }
        for (i = 0; i < type.emitters.size(); ++i) {
            emitter = type.emitters.get(i);
            int n = i;
            this.emitterTimers[n] = this.emitterTimers[n] - 1;
            boolean canEmit = false;
            boolean inThrottle = false;
            part = this.getDriveableData().parts.get((Object)EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part));
            float healthPercentage = (float)part.health / (float)part.maxHealth;
            canEmit = this.isPartIntact(EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part)) && healthPercentage >= ((DriveableType.ParticleEmitter)((Object)emitter)).minHealth && healthPercentage <= ((DriveableType.ParticleEmitter)((Object)emitter)).maxHealth;
            if (this.throttle >= ((DriveableType.ParticleEmitter)((Object)emitter)).minThrottle && this.throttle <= ((DriveableType.ParticleEmitter)((Object)emitter)).maxThrottle) {
                inThrottle = true;
            }
            if (this.isMecha) {
                inThrottle = true;
            }
            if (this.emitterTimers[i] > 0) continue;
            if (inThrottle && canEmit) {
                Vector3f velocity = new Vector3f(0.0f, 0.0f, 0.0f);
                Vector3f pos = new Vector3f(0.0f, 0.0f, 0.0f);
                if (this.seats != null && this.seats[0] != null) {
                    Vector3f localPosition2;
                    if (EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part) != EnumDriveablePart.turret && EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part) != EnumDriveablePart.barrel) {
                        Vector3f localPosition = new Vector3f(((DriveableType.ParticleEmitter)((Object)emitter)).origin.x + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.x - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.x * 0.5f, ((DriveableType.ParticleEmitter)((Object)emitter)).origin.y + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.y - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.y * 0.5f, ((DriveableType.ParticleEmitter)((Object)emitter)).origin.z + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.z - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.z * 0.5f);
                        pos = this.axes.findLocalVectorGlobally(localPosition);
                        velocity = this.axes.findLocalVectorGlobally(((DriveableType.ParticleEmitter)((Object)emitter)).velocity);
                    } else if (EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part) == EnumDriveablePart.turret || EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part) == EnumDriveablePart.head && ((DriveableType.ParticleEmitter)((Object)emitter)).part != "barrel") {
                        localPosition2 = new Vector3f(((DriveableType.ParticleEmitter)((Object)emitter)).origin.x + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.x - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.x * 0.5f, ((DriveableType.ParticleEmitter)((Object)emitter)).origin.y + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.y - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.y * 0.5f, ((DriveableType.ParticleEmitter)((Object)emitter)).origin.z + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.z - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.z * 0.5f);
                        pos = this.getPositionOnTurret(localPosition2, false);
                        velocity = this.getVelocityOnTurret(((DriveableType.ParticleEmitter)((Object)emitter)).velocity, false);
                    } else if (EnumDriveablePart.getPart(((DriveableType.ParticleEmitter)((Object)emitter)).part) == EnumDriveablePart.barrel) {
                        localPosition2 = new Vector3f(((DriveableType.ParticleEmitter)((Object)emitter)).origin.x + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.x - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.x * 0.5f, ((DriveableType.ParticleEmitter)((Object)emitter)).origin.y + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.y - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.y * 0.5f, ((DriveableType.ParticleEmitter)((Object)emitter)).origin.z + this.field_70146_Z.nextFloat() * ((DriveableType.ParticleEmitter)((Object)emitter)).extents.z - ((DriveableType.ParticleEmitter)((Object)emitter)).extents.z * 0.5f);
                        pos = this.getPositionOnTurret(localPosition2, true);
                        velocity = this.getVelocityOnTurret(((DriveableType.ParticleEmitter)((Object)emitter)).velocity, true);
                    }
                    FlansMod.getPacketHandler().sendToAllAround(new PacketParticle(((DriveableType.ParticleEmitter)((Object)emitter)).effectType, this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, velocity.x, velocity.y, velocity.z), this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, 150.0f, this.field_71093_bK);
                }
            }
            this.emitterTimers[i] = ((DriveableType.ParticleEmitter)((Object)emitter)).emitRate;
        }
        for (i = 0; i < type.afterBurns.size(); ++i) {
            Vector3f localPosition2;
            emitter = type.afterBurns.get(i);
            boolean canEmit = false;
            boolean inThrottle = false;
            part = this.getDriveableData().parts.get((Object)EnumDriveablePart.getPart(((DriveableType.AfterBurnEmitter)((Object)emitter)).part));
            canEmit = this.afterBurning;
            if (!canEmit) continue;
            Vector3f velocity = new Vector3f(0.0f, 0.0f, 0.0f);
            Vector3f pos = new Vector3f(0.0f, 0.0f, 0.0f);
            if (this.seats == null || this.seats[0] == null) continue;
            if (EnumDriveablePart.getPart(((DriveableType.AfterBurnEmitter)((Object)emitter)).part) != EnumDriveablePart.turret && EnumDriveablePart.getPart(((DriveableType.AfterBurnEmitter)((Object)emitter)).part) != EnumDriveablePart.barrel) {
                Vector3f localPosition = new Vector3f(((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.x + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.x - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.x * 0.5f, ((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.y + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.y - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.y * 0.5f, ((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.z + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.z - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.z * 0.5f);
                pos = this.axes.findLocalVectorGlobally(localPosition);
                velocity = this.axes.findLocalVectorGlobally(((DriveableType.AfterBurnEmitter)((Object)emitter)).velocity);
            } else if (EnumDriveablePart.getPart(((DriveableType.AfterBurnEmitter)((Object)emitter)).part) == EnumDriveablePart.turret || EnumDriveablePart.getPart(((DriveableType.AfterBurnEmitter)((Object)emitter)).part) == EnumDriveablePart.head && ((DriveableType.AfterBurnEmitter)((Object)emitter)).part != "barrel") {
                localPosition2 = new Vector3f(((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.x + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.x - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.x * 0.5f, ((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.y + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.y - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.y * 0.5f, ((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.z + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.z - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.z * 0.5f);
                pos = this.getPositionOnTurret(localPosition2, false);
                velocity = this.getVelocityOnTurret(((DriveableType.AfterBurnEmitter)((Object)emitter)).velocity, false);
            } else if (EnumDriveablePart.getPart(((DriveableType.AfterBurnEmitter)((Object)emitter)).part) == EnumDriveablePart.barrel) {
                localPosition2 = new Vector3f(((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.x + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.x - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.x * 0.5f, ((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.y + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.y - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.y * 0.5f, ((DriveableType.AfterBurnEmitter)((Object)emitter)).origin.z + this.field_70146_Z.nextFloat() * ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.z - ((DriveableType.AfterBurnEmitter)((Object)emitter)).extents.z * 0.5f);
                pos = this.getPositionOnTurret(localPosition2, true);
                velocity = this.getVelocityOnTurret(((DriveableType.AfterBurnEmitter)((Object)emitter)).velocity, true);
            }
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle(((DriveableType.AfterBurnEmitter)((Object)emitter)).effectType, this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, velocity.x, velocity.y, velocity.z), this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, 150.0f, this.field_71093_bK);
        }
        this.checkParts();
        this.field_70126_B = this.axes.getYaw();
        this.field_70127_C = this.axes.getPitch();
        this.prevRotationRoll = this.axes.getRoll();
        this.prevAxes = this.axes.clone();
        if (this.field_70153_n != null && this.field_70153_n.field_70128_L) {
            this.field_70153_n = null;
        }
        if (this.field_70153_n != null && this.field_70128_L) {
            this.field_70153_n.func_70078_a(null);
        }
        if (this.field_70153_n != null) {
            this.field_70153_n.field_70143_R = 0.0f;
        }
        boolean bl2 = canThrust = this.driverIsCreative() || this.driveableData.fuelInTank > 0.0f;
        if (this.seats[0] != null && this.seats[0].field_70153_n == null || !canThrust && this.getDriveableType().maxThrottle != 0.0f && this.getDriveableType().maxNegativeThrottle != 0.0f) {
            this.throttle *= 0.9995f;
        }
        if (this.seats[0] != null && this.seats[0].field_70153_n == null && !this.hasVirtualPilotWeaponControl()) {
            this.leftMouseHeld = false;
            this.rightMouseHeld = false;
        }
        if (this.shootDelayPrimary > 0.0f) {
            this.shootDelayPrimary -= 1.0f;
        }
        if (this.shootDelaySecondary > 0.0f) {
            this.shootDelaySecondary -= 1.0f;
        }
        if (data.fakeReloadShell > 0.0f) {
            // empty if block
        }
        data.fakeReloadShell -= 1.0f;
        if (data.fakeReloadMissile > 0.0f) {
            // empty if block
        }
        data.fakeReloadMissile -= 1.0f;
        if (this.getDriveableType().reloadSoundTick != 15214541 && this.shootDelayPrimary == (float)this.getDriveableType().reloadSoundTick) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.shootReloadSound, false);
        }
        if (this.field_70173_aa == 1) {
            if (type.hasAPS) {
                this.APSchecker = 1;
            }
            this.APSmax = type.APSdelayMax;
            this.damageVsCrew = type.damageVsCrew;
            this.setShootDelay(this.getDriveableType().placeTimePrimary, false);
            this.setShootDelay(this.getDriveableType().placeTimeSecondary, true);
            data.fakeReloadShell = this.getDriveableType().placeTimePrimary;
            data.fakeReloadMissile = this.getDriveableType().placeTimeSecondary;
            if (!this.field_70170_p.field_72995_K) {
                if (!this.getDriveableType().placeSoundPrimary.isEmpty()) {
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.getDriveableType().placeSoundPrimary, false);
                }
                if (!this.getDriveableType().placeSoundSecondary.isEmpty()) {
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.getDriveableType().placeSoundSecondary, false);
                }
            }
        }
        if (type.evilGolem) {
            if (this.softTarget != null && (this.softTarget.field_70128_L || this.softTarget.func_70115_ae() && this.softTarget.field_70154_o != null && this.softTarget.field_70154_o instanceof EntitySeat && ((EntitySeat)this.softTarget.field_70154_o).driveable != null && ((EntitySeat)this.softTarget.field_70154_o).driveable instanceof EntityVehicle)) {
                this.softTarget = null;
            }
            if (this.airTarget != null && this.airTarget.field_70128_L) {
                this.airTarget = null;
            }
            if (this.softTarget == null && this.airTarget == null && (float)this.field_70173_aa % 10.0f == 0.0f && !this.field_70170_p.field_72995_K) {
                if (this.field_70170_p.field_72995_K) {
                    this.softTarget = null;
                    this.airTarget = null;
                }
                for (Object obj : this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D.func_72314_b((double)type.evilRange, (double)type.evilRange, (double)type.evilRange))) {
                    Entity candidateEntity = (Entity)obj;
                    if (candidateEntity == null || candidateEntity == this || !(candidateEntity instanceof EntityPlayer) && !(candidateEntity instanceof EntityPlane) || !(candidateEntity.func_70032_d((Entity)this) < (float)type.evilRange)) continue;
                    if (!(candidateEntity == null || !(candidateEntity instanceof EntityPlayer) || candidateEntity.func_70115_ae() && candidateEntity.field_70154_o != null && candidateEntity.field_70154_o instanceof EntitySeat && ((EntitySeat)candidateEntity.field_70154_o).driveable != null && ((EntitySeat)candidateEntity.field_70154_o).driveable instanceof EntityVehicle)) {
                        this.softTarget = (EntityPlayer)candidateEntity;
                        continue;
                    }
                    if (candidateEntity == null || !(candidateEntity instanceof EntityPlane) || ((EntityPlane)candidateEntity).type == null || ((EntityPlane)candidateEntity).type.evilGolem) continue;
                    this.airTarget = (EntityPlane)candidateEntity;
                }
            }
            if (this.softTarget != null || this.airTarget != null) {
                double dX = 0.0;
                double dY = 0.0;
                double dZ = 0.0;
                float dx2 = 0.0f;
                float dy2 = 0.0f;
                float dz2 = 0.0f;
                if (this.softTarget != null && this.seats != null && this.seats[0] != null) {
                    dX = this.softTarget.field_70165_t - this.seats[0].field_70165_t;
                    dY = this.softTarget.field_70163_u - (this.seats[0].field_70163_u + 0.5);
                    dZ = this.softTarget.field_70161_v - this.seats[0].field_70161_v;
                }
                if (this.airTarget != null && this.seats != null && this.seats[0] != null) {
                    dX = this.airTarget.field_70165_t - this.seats[0].field_70165_t;
                    dY = this.airTarget.field_70163_u - (this.seats[0].field_70163_u + 1.5);
                    dZ = this.airTarget.field_70161_v - this.seats[0].field_70161_v;
                }
                double distanceToSoftTarget = Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                dx2 = (float)(dX / distanceToSoftTarget);
                dy2 = (float)(dY / distanceToSoftTarget);
                dz2 = (float)(dZ / distanceToSoftTarget);
                this.evilVector = new Vector3f(dx2, dy2, dz2);
                if (distanceToSoftTarget > (double)type.evilRange) {
                    this.softTarget = null;
                    this.humanTarget = null;
                }
                this.aimYawAA = 360.0f + (float)Math.atan2(dZ, dX) * 180.0f / 3.14159f - this.axes.getYaw();
                this.aimPitchAA = -((float)Math.atan2(dY, Math.sqrt(dX * dX + dZ * dZ))) * 180.0f / 3.14159f;
                if (this.seats != null && this.AATimer < 4 && this.driveableData.overheatSuffer < 1) {
                    this.AATimer += 2;
                }
            }
        }
        if (!this.field_70170_p.field_72995_K) {
            if (type != null && type.evilGolem && this.getDriveableType().modePrimary == EnumFireMode.FULLAUTO && this.shootingAA) {
                this.shoot(false, true);
                this.shoot(true, true);
            }
            if (this.leftMouseHeld && this.getDriveableType().modePrimary == EnumFireMode.FULLAUTO && !this.getDriveableType().needsThrottle) {
                this.shoot(false, false);
            }
            if (this.leftMouseHeld && this.getDriveableType().modePrimary == EnumFireMode.FULLAUTO && this.getDriveableType().needsThrottle && (double)this.throttle > 0.7) {
                this.shoot(false, false);
            }
            if (this.rightMouseHeld && this.getDriveableType().modeSecondary == EnumFireMode.FULLAUTO) {
                this.shoot(true, false);
                if (type.secondaryRecoil && this.rightMouseHeld) {
                    this.ramDelay = 20;
                }
            }
            this.minigunSpeedPrimary *= 0.9f;
            this.minigunSpeedSecondary *= 0.9f;
            if (this.leftMouseHeld && this.getDriveableType().modePrimary == EnumFireMode.MINIGUN) {
                this.minigunSpeedPrimary += 0.1f;
                if (this.minigunSpeedPrimary > 1.0f) {
                    this.shoot(false, false);
                }
            }
            if (this.rightMouseHeld && this.getDriveableType().modeSecondary == EnumFireMode.MINIGUN) {
                this.minigunSpeedSecondary += 0.1f;
                if (this.minigunSpeedSecondary > 1.0f) {
                    this.shoot(true, false);
                }
            }
            this.updatePendingLaunches();
        }
        this.prevDeckCheck = this.deckCheck;
        if (!this.field_70170_p.field_72995_K) {
            this.handleSeatKickEmergency();
        }
        int fuelMultiplier = 2;
        if (data.fuelInTank >= (float)type.fuelTankSize) {
            return;
        }
        for (int i7 = 0; i7 < data.func_70302_i_(); ++i7) {
            ItemStack stack = data.func_70301_a(i7);
            if (stack == null || stack.field_77994_a <= 0) continue;
            Item item = stack.func_77973_b();
            if (data.engine.useRFPower) {
                if (!(item instanceof IEnergyContainerItem)) continue;
                IEnergyContainerItem energy = (IEnergyContainerItem)item;
                data.fuelInTank += (float)(fuelMultiplier * energy.extractEnergy(stack, data.engine.RFDrawRate, false) / data.engine.RFDrawRate);
                continue;
            }
            if (item instanceof ItemPart) {
                PartType part3 = ((ItemPart)item).type;
                if (part3.category == 9) {
                    data.fuelInTank += (float)fuelMultiplier;
                    int damage = stack.func_77960_j();
                    stack.func_77964_b(damage + 1);
                    if (damage < stack.func_77958_k()) break;
                    stack.func_77964_b(0);
                    --stack.field_77994_a;
                    if (stack.field_77994_a > 0) break;
                    data.func_70299_a(i7, null);
                    break;
                }
            } else if (FlansMod.hooks.BuildCraftLoaded && stack.func_77969_a(FlansMod.hooks.BuildCraftOilBucket) && data.fuelInTank + (float)(1000 * fuelMultiplier) <= (float)type.fuelTankSize) {
                data.fuelInTank += (float)(1000 * fuelMultiplier);
                data.func_70299_a(i7, new ItemStack(Items.field_151133_ar));
            } else if (FlansMod.hooks.BuildCraftLoaded && stack.func_77969_a(FlansMod.hooks.BuildCraftFuelBucket) && data.fuelInTank + (float)(2000 * fuelMultiplier) <= (float)type.fuelTankSize) {
                data.fuelInTank += (float)(2000 * fuelMultiplier);
                data.func_70299_a(i7, new ItemStack(Items.field_151133_ar));
            }
            this.field_70169_q = this.field_70165_t;
            this.field_70167_r = this.field_70163_u;
            this.field_70166_s = this.field_70161_v;
        }
        HashSet<String> remove = new HashSet<String>();
        for (Map.Entry<String, Integer> entry : this.unlocks.entrySet()) {
            entry.setValue(entry.getValue() - 1);
            if (entry.getValue() > 0) continue;
            remove.add(entry.getKey());
        }
        for (String a : remove) {
            this.unlocks.remove(a);
        }
    }

    public void checkInventoryChanged() {
        DriveableType type = this.getDriveableType();
        if (type == null) {
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        if (!this.driveableData.inventoryChanged) {
            return;
        }
        this.driveableData.inventoryChanged = false;
        try {
            for (int ps = 0; ps < 2; ++ps) {
                int i;
                int istart;
                EnumWeaponType weaponType;
                EnumWeaponType enumWeaponType = weaponType = ps == 0 ? type.primary : type.secondary;
                if (weaponType == EnumWeaponType.GUN) {
                    weaponType = EnumWeaponType.NONE;
                }
                if ((istart = this.getInventoryStart(weaponType)) == this.driveableData.getAmmoInventoryStart()) {
                    istart += type.numPassengerGunners;
                }
                int isize = this.getInventorySize(weaponType);
                if (istart < 0 && isize <= 0) continue;
                if (this.prevInventoryItems[ps] == null) {
                    this.prevInventoryItems[ps] = new ItemStack[isize];
                }
                for (i = 0; i < isize; ++i) {
                    ItemStack itemStack = this.driveableData.func_70301_a(istart + i);
                    if (itemStack == null || !(itemStack.func_77973_b() instanceof ItemBullet) || this.prevInventoryItems[ps][i] != null && ItemStack.func_77989_b((ItemStack)itemStack, (ItemStack)this.prevInventoryItems[ps][i]) || !type.isValidAmmo(((ItemBullet)itemStack.func_77973_b()).type, weaponType)) continue;
                    this.onWeaponInventoryChanged(ps == 1);
                    break;
                }
                for (i = 0; i < isize; ++i) {
                    this.prevInventoryItems[ps][i] = this.driveableData.func_70301_a(istart + i);
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onWeaponInventoryChanged(boolean secondary) {
        DriveableType type = this.getDriveableType();
        if (!secondary) {
            if (type.reloadTimePrimary > 0 && this.getShootDelay(secondary) <= 0.0f) {
                FlansMod.log("EntityDriveable Reload Primary " + type.reloadTimePrimary + " tick");
                this.setShootDelay(type.reloadTimePrimary, secondary);
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.getDriveableType().reloadSoundPrimary, false);
            }
        } else if (type.reloadTimeSecondary > 0 && this.getShootDelay(secondary) <= 0.0f) {
            FlansMod.log("EntityDriveable Reload Secondary " + type.reloadTimeSecondary + " tick");
            this.setShootDelay(type.reloadTimeSecondary, secondary);
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.getDriveableType().reloadSoundSecondary, false);
        }
    }

    public int getInventoryStart(EnumWeaponType wt) {
        switch (wt) {
            case GUN: 
            case NONE: {
                return this.driveableData.getAmmoInventoryStart();
            }
            case MISSILE: 
            case SHELL: {
                return this.driveableData.getMissileInventoryStart();
            }
            case BOMB: 
            case MINE: {
                return this.driveableData.getBombInventoryStart();
            }
        }
        return -1;
    }

    public int getInventorySize(EnumWeaponType wt) {
        switch (wt) {
            case GUN: 
            case NONE: {
                return this.driveableData.ammo.length;
            }
            case MISSILE: 
            case SHELL: {
                return this.driveableData.missiles.length;
            }
            case BOMB: 
            case MINE: {
                return this.driveableData.bombs.length;
            }
        }
        return -1;
    }

    public void checkForCollisions() {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        boolean damagePart = false;
        boolean crashInWater = false;
        double speed = this.getSpeedXYZ();
        for (DriveablePosition p : this.getDriveableType().collisionPoints) {
            MovingObjectPosition hit;
            if (this.driveableData.parts.get((Object)((Object)p.part)).dead) continue;
            Vector3f lastRelPos = this.prevAxes.findLocalVectorGlobally(p.position);
            Vec3 lastPos = Vec3.func_72443_a((double)(this.field_70169_q + (double)lastRelPos.x), (double)(this.field_70167_r + (double)lastRelPos.y), (double)(this.field_70166_s + (double)lastRelPos.z));
            Vector3f currentRelPos = this.axes.findLocalVectorGlobally(p.position);
            Vec3 currentPos = Vec3.func_72443_a((double)(this.field_70165_t + (double)currentRelPos.x), (double)(this.field_70163_u + (double)currentRelPos.y), (double)(this.field_70161_v + (double)currentRelPos.z));
            if (FlansMod.DEBUG && this.field_70170_p.field_72995_K) {
                this.field_70170_p.func_72838_d((Entity)new EntityDebugVector(this.field_70170_p, new Vector3f(lastPos), Vector3f.sub(currentRelPos, lastRelPos, null), 10, 1.0f, 0.0f, 0.0f));
            }
            if ((hit = this.field_70170_p.func_72901_a(lastPos, currentPos, crashInWater)) == null || hit.field_72313_a != MovingObjectPosition.MovingObjectType.BLOCK) continue;
            int x = hit.field_72311_b;
            int y = hit.field_72312_c;
            int z = hit.field_72309_d;
            Block blockHit = this.field_70170_p.func_147439_a(x, y, z);
            int meta = this.field_70170_p.func_72805_g(x, y, z);
            float blockHardness = blockHit.func_149712_f(this.field_70170_p, x, y, z);
            float damage = 1.0f + blockHardness * blockHardness * (float)speed;
            if (null == blockHit.func_149668_a(this.field_70170_p, x, y, z)) {
                damage = 0.0f;
            }
            if (damage > 0.0f) {
                damagePart = true;
                this.getDriveableData().parts.get((Object)((Object)p.part)).health -= (int)damage;
            }
            if (!this.attackPart(p.part, DamageSource.field_76368_d, damage) && TeamsManager.driveablesBreakBlocks && this.canBreakBlocksOnCollision()) {
                this.field_70170_p.func_72889_a(null, 2001, x, y, z, Block.func_149682_b((Block)blockHit) + (meta << 12));
                this.getDriveableData().parts.get((Object)((Object)p.part)).health -= (int)damage + 1;
                if (this.field_70170_p.field_72995_K) continue;
                blockHit.func_149697_b(this.field_70170_p, x, y, z, meta, 1);
                this.field_70170_p.func_147468_f(x, y, z);
                continue;
            }
            this.getDriveableData().parts.get((Object)((Object)p.part)).health -= (int)damage;
            this.field_70170_p.func_72876_a((Entity)this, currentPos.field_72450_a, currentPos.field_72448_b, currentPos.field_72449_c, 1.0f, false);
        }
        if (damagePart && !this.field_70170_p.field_72995_K) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
        }
    }

    protected void func_70069_a(float k) {
        double fallDist = (this.field_70163_u - this.field_70167_r + this.field_70181_x) / 2.0;
        float damage = (float)(fallDist < -0.3 ? -fallDist * 50.0 : 0.0);
        boolean no_damage = true;
        if (damage > 0.0f && this.invulnerableUnmountCount == 0 && this.field_70173_aa > 20 && !no_damage) {
            DriveableType type = this.getDriveableType();
            damage = (float)((int)(damage * type.fallDamageFactor)) * 0.5f;
            this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).health -= (int)damage + 1;
            if (type.wheelPositions.length > 0) {
                this.attackPart(type.wheelPositions[0].part, DamageSource.field_76379_h, damage / 5.0f);
            }
            no_damage = false;
        }
    }

    public boolean func_70112_a(double d) {
        double d1 = this.field_70155_l;
        return d < d1 * d1;
    }

    public boolean attackPart(EnumDriveablePart ep, DamageSource source, float damage) {
        Entity attacker;
        boolean isFriendly = false;
        if (TeamsManager.getInstance().currentRound != null && source instanceof EntityDamageSourceFlans) {
            EntityPlayerMP driver = null;
            for (EntitySeat seat : this.seats) {
                if (seat.field_70153_n == null || !(seat.field_70153_n instanceof EntityPlayerMP)) continue;
                driver = (EntityPlayerMP)seat.field_70153_n;
            }
            if (driver != null) {
                EntityDamageSourceFlans dsf = (EntityDamageSourceFlans)source;
                EntityPlayerMP attacker2 = (EntityPlayerMP)dsf.shooter;
                PlayerData attackerData = PlayerHandler.getPlayerData((EntityPlayer)attacker2);
                PlayerData driverData = PlayerHandler.getPlayerData(driver);
                if (attackerData.team != null && driverData.team != null && attackerData.team.shortName.equals(driverData.team.shortName)) {
                    isFriendly = true;
                    damage = 0.0f;
                }
            }
        }
        if (!((attacker = source.func_76364_f()) instanceof EntityLivingBase)) {
            attacker = source.func_76346_g();
        }
        if (attacker instanceof EntityLivingBase) {
            this.lastAtkEntity = attacker;
            if (attacker instanceof EntityPlayerMP) {
                this.recordVehicleKillAttribution(attacker, null, 0);
            }
        } else if (ep == EnumDriveablePart.core) {
            this.lastAtkEntity = null;
        }
        this.recordVehicleKillAttributionFromDamageSource(source);
        DriveablePart part = this.driveableData.parts.get((Object)ep);
        boolean broken = part.attack(damage, source.func_76347_k());
        if (broken) {
            this.armVehicleKillDestruction(ep);
        }
        return broken;
    }

    public Vector3f rotate(Vector3f inVec) {
        return this.axes.findLocalVectorGlobally(inVec);
    }

    public Vector3f rotate(Vec3 inVec) {
        return this.rotate(inVec.field_72450_a, inVec.field_72448_b, inVec.field_72449_c);
    }

    public Vector3f rotate(double x, double y, double z) {
        return this.rotate(new Vector3f((float)x, (float)y, (float)z));
    }

    public void rotateYaw(float rotateBy) {
        if (Math.abs(rotateBy) < 0.01f) {
            return;
        }
        this.axes.rotateLocalYaw(rotateBy);
        this.updatePrevAngles();
    }

    public void rotatePitch(float rotateBy) {
        if (Math.abs(rotateBy) < 0.01f) {
            return;
        }
        this.axes.rotateLocalPitch(rotateBy);
        this.updatePrevAngles();
    }

    public void rotateRoll(float rotateBy) {
        if (Math.abs(rotateBy) < 0.01f) {
            return;
        }
        this.axes.rotateLocalRoll(rotateBy);
        this.updatePrevAngles();
    }

    public void updatePrevAngles() {
        double dRoll;
        double dPitch;
        double dYaw = this.axes.getYaw() - this.field_70126_B;
        if (dYaw > 180.0) {
            this.field_70126_B += 360.0f;
        }
        if (dYaw < -180.0) {
            this.field_70126_B -= 360.0f;
        }
        if ((dPitch = (double)(this.axes.getPitch() - this.field_70127_C)) > 180.0) {
            this.field_70127_C += 360.0f;
        }
        if (dPitch < -180.0) {
            this.field_70127_C -= 360.0f;
        }
        if ((dRoll = (double)(this.axes.getRoll() - this.prevRotationRoll)) > 180.0) {
            this.prevRotationRoll += 360.0f;
        }
        if (dRoll < -180.0) {
            this.prevRotationRoll -= 360.0f;
        }
    }

    public void setRotation(float rotYaw, float rotPitch, float rotRoll) {
        this.axes.setAngles(rotYaw, rotPitch, rotRoll);
    }

    public boolean isPartOfThis(Entity ent) {
        for (EntitySeat seat : this.seats) {
            if (seat == null) continue;
            if (ent == seat) {
                return true;
            }
            if (seat.field_70153_n != ent) continue;
            return true;
        }
        return ent == this;
    }

    public boolean hitboxPartOfThis(Entity ent) {
        if (this.seats[0] != null && this.seats[0].field_70153_n != null && ent != null && ent instanceof EntityPlayer && this.seats[0].field_70153_n instanceof EntityPlayer) {
            return ent == (EntityPlayer)this.seats[0].field_70153_n;
        }
        return false;
    }

    public float func_70053_R() {
        return 0.0f;
    }

    public DriveableType getDriveableType() {
        return DriveableType.getDriveable(this.driveableType);
    }

    public DriveableData getDriveableData() {
        return this.driveableData;
    }

    @Override
    public boolean isDead() {
        return this.field_70128_L;
    }

    @Override
    public Entity getControllingEntity() {
        return this.seats[0].getControllingEntity();
    }

    public ItemStack getPickedResult(MovingObjectPosition target) {
        ItemStack stack = new ItemStack(this.getDriveableType().item, 1, 0);
        stack.field_77990_d = new NBTTagCompound();
        this.driveableData.writeToNBT(stack.field_77990_d);
        return stack;
    }

    public boolean hasFuel() {
        if (this.seats == null || this.seats[0] == null || this.seats[0].field_70153_n == null) {
            return false;
        }
        return this.driverIsCreative() || this.driveableData.fuelInTank > 0.0f;
    }

    public boolean hasEnoughFuel() {
        return this.driverIsCreative() || this.driveableData.fuelInTank > this.driveableData.engine.fuelConsumption * this.throttle;
    }

    public double getSpeedXYZ() {
        return Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
    }

    public double getMPH() {
        float advancedSpeed = (float)Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if ((double)advancedSpeed >= 1.05 && (Math.abs(this.field_70159_w) > 0.2 || Math.abs(this.field_70179_y) > 0.2)) {
            return 1572.6646f * (float)Math.log(advancedSpeed);
        }
        if (Math.abs(this.field_70159_w) > 0.2 || Math.abs(this.field_70179_y) > 0.2) {
            return 0.0f + advancedSpeed * 74.0f;
        }
        return 0.0;
    }

    public double getSpeedXZ() {
        return Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
    }

    public boolean landVehicle() {
        return false;
    }

    public boolean gearDown() {
        return true;
    }

    public boolean onGround() {
        return this.field_70122_E;
    }

    public void moveRiders(Entity rider) {
        if (this.isPartOfThis(rider)) {
            return;
        }
        boolean isHuman = false;
        boolean isDriveable = false;
        if (!(rider instanceof EntityPlayer)) {
            return;
        }
        Vector3f riderPos = new Vector3f(rider.field_70165_t, rider.field_70163_u, rider.field_70161_v);
        Vector3f riderMotion = new Vector3f(rider.field_70159_w, rider.field_70181_x, rider.field_70181_x);
        Vector3f vehicleMotion = new Vector3f(this.field_70165_t - (double)this.lastPos.x, this.field_70163_u - (double)this.lastPos.y, this.field_70161_v - (double)this.lastPos.z);
        if (rider instanceof EntityVehicle) {
            vehicleMotion = ((EntityVehicle)rider).lastPos;
        }
        Vector3f vehiclePos = new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vector3f relativePos = Vector3f.sub(riderPos, vehiclePos, null);
        if (rider instanceof EntityPlayer) {
            isHuman = true;
        }
        if (rider instanceof EntityDriveable) {
            isDriveable = true;
        }
        relativePos = new Vector3f(relativePos.x, relativePos.y - (isHuman ? 0.55f : 0.0f), relativePos.z);
        Vector3f rotatedPosVector = this.axes.findGlobalVectorLocally(relativePos);
        Vector3f rotatedMotionVector = this.axes.findGlobalVectorLocally(riderMotion);
        Vector3f ellipsoid = new Vector3f(rider.field_70130_N / 2.0f, rider.field_70131_O, rider.field_70130_N / 2.0f);
        CollisionTest test = new CollisionTest(ellipsoid, new Vector3f(relativePos.x, relativePos.y, relativePos.z), riderMotion);
        test.collisionRecursiveDepth = 0;
        Vector3f eSpacePosition = test.ConvertR3ToESpace(test.R3Position);
        Vector3f eSpaceVelocity = test.velocity;
        DriveableType type = this.getDriveableType();
        if (type.fancyCollision) {
            for (CollisionShapeBox sbox : type.collisionBox) {
                this.checkCollision(test, sbox);
            }
        } else {
            for (DriveablePart part : this.getDriveableData().parts.values()) {
                part.rayTraceRider(this, test, false);
            }
        }
        if (test.didCollide) {
            boolean onTop;
            Vector3f finalPos = this.collideWithDriveable(test, eSpacePosition, eSpaceVelocity);
            if (finalPos == null) {
                finalPos = new Vector3f(0.0f, 0.0f, 0.0f);
                if (FlansMod.debugMode) {
                    FlansMod.log("EntityDriveable.java moveRiders> finalPos is null [1]");
                }
            }
            if (rider instanceof EntityAnimal) {
                return;
            }
            Vector3f velocity = Vector3f.sub(finalPos, test.basePoint, null);
            test.ConvertESpaceToR3(velocity);
            finalPos = new Vector3f(finalPos.x * test.eRad.x, finalPos.y * test.eRad.y, finalPos.z * test.eRad.z);
            Vector3f diff = Vector3f.sub(finalPos, vehiclePos, null);
            if (!rider.field_70122_E || this.field_70163_u + (double)finalPos.y + 0.625 < (double)riderPos.y) {
                // empty if block
            }
            boolean stationary = this.throttle == 0.0f;
            test.ConvertESpaceToR3(finalPos);
            boolean bl = onTop = test.collisionPlaneNormal.y >= 0.5f;
            if (this.field_70163_u + (double)finalPos.y + 0.625 < (double)riderPos.y) {
                finalPos.y = riderPos.y - (float)this.field_70163_u - 0.625f;
            }
            if (!this.hugeBoat) {
                rider.func_70107_b(!onTop ? (double)(riderPos.x + finalPos.x / (48.0f * Math.abs(relativePos.x))) : (double)riderPos.x, onTop ? this.field_70163_u + (double)finalPos.y + 0.625 : (double)riderPos.y, !onTop ? (double)(riderPos.z + finalPos.z / (48.0f * Math.abs(relativePos.z))) : (double)riderPos.z);
            }
            if (this.hugeBoat && !stationary) {
                rider.func_70107_b((double)riderPos.x, this.field_70163_u + (double)finalPos.y + 0.59375, (double)riderPos.z);
            } else if (this.hugeBoat && stationary) {
                rider.func_70107_b((double)riderPos.x, this.field_70163_u + (double)finalPos.y + 0.625, (double)riderPos.z);
            }
            finalPos = Vector3f.sub(finalPos, riderPos, null);
            finalPos.normalise();
            rider.field_70181_x = 0.0;
            this.updateRiderPos(rider, test, finalPos, riderMotion);
            for (EntitySeat seat : this.seats) {
                EntityPlayerMP attacker;
                if (!this.getDriveableType().collisionDamageEnable || test.isOnTop || !(this.throttle > this.getDriveableType().collisionDamageThrottle) && (!type.mechStomp || !(this.throttle > this.getDriveableType().collisionDamageThrottle))) continue;
                boolean canDamage = true;
                if (seat != null && TeamsManager.getInstance() != null && TeamsManager.getInstance().currentRound != null && rider instanceof EntityPlayerMP && this.seats[0].field_70153_n instanceof EntityPlayer) {
                    attacker = (EntityPlayerMP)this.seats[0].field_70153_n;
                    EntityPlayerMP player = (EntityPlayerMP)rider;
                    GameType cfr_ignored_0 = TeamsManager.getInstance().currentRound.gametype;
                    if (GameType.getPlayerData(attacker) != null) {
                        GameType cfr_ignored_1 = TeamsManager.getInstance().currentRound.gametype;
                        if (GameType.getPlayerData((EntityPlayerMP)attacker).team != null) {
                            GameType cfr_ignored_2 = TeamsManager.getInstance().currentRound.gametype;
                            if (GameType.getPlayerData(player) != null) {
                                GameType cfr_ignored_3 = TeamsManager.getInstance().currentRound.gametype;
                                if (GameType.getPlayerData((EntityPlayerMP)player).team != null) {
                                    GameType cfr_ignored_4 = TeamsManager.getInstance().currentRound.gametype;
                                    GameType cfr_ignored_5 = TeamsManager.getInstance().currentRound.gametype;
                                    if (GameType.getPlayerData((EntityPlayerMP)player).team == GameType.getPlayerData((EntityPlayerMP)attacker).team) {
                                        canDamage = false;
                                    }
                                }
                            }
                        }
                    }
                }
                if ((EntityLivingBase)this.seats[0].field_70153_n == null || (!canDamage || rider == (EntityLivingBase)this.seats[0].field_70153_n) && (this.ticksFlareUsing <= 0 || rider == (EntityLivingBase)this.seats[0].field_70153_n)) continue;
                if (rider instanceof EntityLiving) {
                    ((EntityLivingBase)rider).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    if (!type.panic) continue;
                    ((EntityLivingBase)rider).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    continue;
                }
                if (!(rider instanceof EntityPlayer)) continue;
                attacker = (EntityPlayer)this.seats[0].field_70153_n;
                if (rider != null && attacker != null) {
                    if (this.throttle * this.getDriveableType().collisionDamageTimes > 20.0f && ((EntityPlayer)rider).func_110143_aJ() > 0.0f) {
                        FlansMod.proxy.spawnParticle("flansmod.overkill", rider.field_70165_t, rider.field_70163_u - 4.0, rider.field_70161_v, 0.0, 0.1f, 0.0);
                        PacketPlaySound.sendSoundPacket(rider.field_70165_t, rider.field_70163_u, rider.field_70161_v, 15.0, rider.field_71093_bK, "goreDeath", true);
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", rider.field_70165_t, rider.field_70163_u - 4.0, rider.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), rider.field_70165_t, rider.field_70163_u, rider.field_70161_v, 150.0f, rider.field_71093_bK);
                    }
                    rider.func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacker), this.throttle * this.getDriveableType().collisionDamageTimes);
                }
                if (!type.panic) continue;
                ((EntityLivingBase)rider).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
            }
            if (rider instanceof EntityPlayer) {
                EntityPlayer player = (EntityPlayer)rider;
                player.field_70122_E = true;
                player.field_70160_al = false;
                player.field_70143_R = 0.0f;
            }
        } else if (rider instanceof EntityDriveable) {
            ((EntityDriveable)rider).deckHeight = 0.0;
        }
    }

    public DamageSource getBulletDamage(boolean headshot) {
        DriveableType type = this.getDriveableType();
        EntityLivingBase owner = (EntityLivingBase)this.seats[0].field_70153_n;
        if (owner instanceof EntityPlayer) {
            return new EntityDamageSourceFlans(this.getDriveableType().shortName, this, (EntityPlayer)owner, type, headshot, false).func_76349_b();
        }
        return new EntityDamageSourceIndirect(type.shortName, (Entity)this, (Entity)owner).func_76349_b();
    }

    public void checkCollision(CollisionTest tester, CollisionShapeBox box) {
        double distance = tester.nearestDistance;
        Vector3f collisionPoint = new Vector3f(0.0f, 0.0f, 0.0f);
        int surface = 0;
        Vector3f pos = new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        RotatedAxes shift = this.axes;
        float f4 = box.pos.x + box.size.x;
        float f5 = -box.pos.y + box.size.y;
        float f6 = box.pos.z + box.size.z;
        box.pos = new Vector3f(box.pos.x, box.pos.y, box.pos.z);
        Vector3f p1 = new Vector3f(box.pos.x - box.p1.x, box.pos.y + box.size.y + box.p1.y - box.size.y + 0.625f, box.pos.z - box.p1.z);
        Vector3f p2 = new Vector3f(box.pos.x + box.size.x + box.p2.x, box.pos.y + box.size.y + box.p2.y - box.size.y + 0.625f, box.pos.z - box.p2.z);
        Vector3f p3 = new Vector3f(box.pos.x + box.size.x + box.p3.x, box.pos.y + box.size.y + box.p3.y - box.size.y + 0.625f, box.pos.z + box.size.z + box.p3.z);
        Vector3f p4 = new Vector3f(box.pos.x - box.p4.x, box.pos.y + box.size.y + box.p4.y - box.size.y + 0.625f, box.pos.z + box.size.z + box.p4.z);
        Vector3f p5 = new Vector3f(box.pos.x - box.p5.x, box.pos.y - box.p5.y - box.size.y + 0.625f, box.pos.z - box.p5.z);
        Vector3f p6 = new Vector3f(box.pos.x + box.size.x + box.p6.x, box.pos.y - box.p6.y - box.size.y + 0.625f, box.pos.z - box.p6.z);
        Vector3f p7 = new Vector3f(box.pos.x + box.size.x + box.p7.x, box.pos.y - box.p7.y - box.size.y + 0.625f, box.pos.z + box.size.z + box.p7.z);
        Vector3f p8 = new Vector3f(box.pos.x - box.p8.x, box.pos.y - box.p8.y - box.size.y + 0.625f, box.pos.z + box.size.z + box.p8.z);
        if (EnumDriveablePart.getPart(box.part) == EnumDriveablePart.turret && this.seats[0] != null) {
            p1 = this.getPositionOnTurret(p1, false);
            p2 = this.getPositionOnTurret(p2, false);
            p3 = this.getPositionOnTurret(p3, false);
            p4 = this.getPositionOnTurret(p4, false);
            p5 = this.getPositionOnTurret(p5, false);
            p6 = this.getPositionOnTurret(p6, false);
            p7 = this.getPositionOnTurret(p7, false);
            p8 = this.getPositionOnTurret(p8, false);
        } else {
            p1 = shift.findLocalVectorGlobally(p1);
            p2 = shift.findLocalVectorGlobally(p2);
            p3 = shift.findLocalVectorGlobally(p3);
            p4 = shift.findLocalVectorGlobally(p4);
            p5 = shift.findLocalVectorGlobally(p5);
            p6 = shift.findLocalVectorGlobally(p6);
            p7 = shift.findLocalVectorGlobally(p7);
            p8 = shift.findLocalVectorGlobally(p8);
        }
        double topFaceDist = 100.0;
        tester.checkTriangle(tester, p3, p2, p1);
        if (tester.didCollide && tester.nearestDistance < distance) {
            collisionPoint = tester.intersectionPoint;
            surface = 1;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p4, p3, p1);
        if (tester.didCollide && tester.nearestDistance < distance) {
            collisionPoint = tester.intersectionPoint;
            surface = 1;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        if (tester.didCollide) {
            tester.isOnTop = true;
            topFaceDist = tester.nearestDistance;
        }
        tester.checkTriangle(tester, p6, p7, p3);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 2;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p3, p2, p6);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 2;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p4, p1, p5);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 3;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p5, p8, p4);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 3;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p6, p5, p1);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 4;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p1, p2, p6);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 4;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p8, p7, p3);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 5;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p3, p4, p8);
        if (tester.didCollide && tester.nearestDistance < distance) {
            distance = tester.nearestDistance;
            collisionPoint = tester.intersectionPoint;
            surface = 5;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p5, p6, p7);
        if (tester.didCollide && tester.nearestDistance < distance) {
            collisionPoint = tester.intersectionPoint;
            surface = 1;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        tester.checkTriangle(tester, p8, p7, p5);
        if (tester.didCollide && tester.nearestDistance < distance) {
            collisionPoint = tester.intersectionPoint;
            surface = 1;
            tester.part = EnumDriveablePart.getPart(box.part);
        }
        if (tester.didCollide) {
            tester.isOnTop = true;
            topFaceDist = tester.nearestDistance;
        }
        Vector3f.add(p1, pos, p1);
        Vector3f.add(p2, pos, p2);
        Vector3f.add(p3, pos, p3);
        Vector3f.add(p4, pos, p4);
        Vector3f.add(p5, pos, p5);
        Vector3f.add(p6, pos, p6);
        Vector3f.add(p7, pos, p7);
        Vector3f.add(p8, pos, p8);
        boolean muff = true;
        String wank = "crit";
        if (tester.nearestDistance < topFaceDist) {
            tester.isOnTop = false;
        }
        if (surface == 1) {
            tester.isOnTop = true;
        }
    }

    public void renderTri(Vector3f p1, Vector3f p2, Vector3f p3) {
        Vector3f pos = new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vector3f p1a = Vector3f.add(p1, pos, null);
        Vector3f p2a = Vector3f.add(p2, pos, null);
        Vector3f p3a = Vector3f.add(p3, pos, null);
        this.renderLine(p1a, p2a);
        this.renderLine(p2a, p3a);
        this.renderLine(p3a, p1a);
    }

    public void renderLine(Vector3f in, Vector3f out) {
        float dx = out.x - in.x;
        float dy = out.y - in.y;
        float dz = out.z - in.z;
        Vector3f diff = Vector3f.sub(out, in, null);
        diff.normalise();
        float distance = (float)Math.sqrt(dx * dx + dy * dy + dz * dz);
        for (int i = 0; i < 10; ++i) {
            float dist2 = distance / 10.0f * (float)i;
            Vector3f newVec = new Vector3f(in.x + dist2 * diff.x, in.y + dist2 * diff.y, in.z + dist2 * diff.z);
            FlansMod.proxy.spawnParticle("reddust", newVec.x, newVec.y, newVec.z, 0.0, 0.0, 0.0);
        }
    }

    public Vector3f collideWithDriveable(CollisionTest tester, Vector3f Pos2, Vector3f vel) {
        float unitScale = 0.0625f;
        float veryCloseDistance = 0.005f * unitScale;
        if (tester.collisionRecursiveDepth > 2) {
            return Pos2;
        }
        tester.basePoint = Pos2;
        tester.didCollide = false;
        if (this.getDriveableType().fancyCollision) {
            for (CollisionShapeBox sbox : this.getDriveableType().collisionBox) {
                this.checkCollision(tester, sbox);
            }
        } else {
            for (DriveablePart ppart : this.getDriveableData().parts.values()) {
                ppart.rayTraceRider(this, tester, false);
            }
        }
        tester.didCollide = false;
        if (false) {
            return Vector3f.add(Pos2, vel, null);
        }
        Vector3f destinationPoint = Vector3f.add(Pos2, vel, null);
        Vector3f newBasePoint = Pos2;
        if (tester.nearestDistance >= (double)veryCloseDistance) {
            Vector3f V = vel;
            V.normalise();
            V.scale((float)(tester.nearestDistance - (double)veryCloseDistance));
            newBasePoint = Vector3f.add(tester.basePoint, V, null);
            if (V.normalise() == new Vector3f(0.0f, 0.0f, 0.0f)) {
                return Vector3f.add(Pos2, vel, null);
            }
            V.normalise();
            Vector3f.sub(tester.intersectionPoint, new Vector3f(V.x * veryCloseDistance, V.y * veryCloseDistance, V.z * veryCloseDistance), tester.intersectionPoint);
        }
        Vector3f slidePlaneOrigin = tester.intersectionPoint;
        if (tester.intersectionPoint == null) {
            return Vector3f.add(Pos2, vel, null);
        }
        Vector3f slidePlaneNormal = Vector3f.sub(newBasePoint, tester.intersectionPoint, null);
        slidePlaneNormal.normalise();
        tester.collisionPlaneNormal = slidePlaneNormal;
        CollisionPlane plane = new CollisionPlane(slidePlaneOrigin, slidePlaneNormal);
        double sDV = plane.signedDistanceTo(destinationPoint);
        Vector3f scaledNormal = new Vector3f((double)slidePlaneNormal.x * sDV, (double)slidePlaneNormal.y * sDV, (double)slidePlaneNormal.z * sDV);
        Vector3f newDestPoint = Vector3f.sub(destinationPoint, scaledNormal, null);
        Vector3f newVelocityVector = Vector3f.sub(newDestPoint, tester.intersectionPoint, null);
        if (newVelocityVector.length() < veryCloseDistance) {
            return newBasePoint;
        }
        ++tester.collisionRecursiveDepth;
        return this.collideWithDriveable(tester, newBasePoint, newVelocityVector);
    }

    public void updateRiderPos(Entity rider, CollisionTest test, Vector3f pos, Vector3f motion) {
        boolean isDriveable = false;
        if (rider instanceof EntityDriveable) {
            isDriveable = true;
        }
        Vector3f vehicleMotion = this.lastPos;
        Vector3f riderMountPoint = new Vector3f(rider.field_70165_t - this.field_70165_t, rider.field_70163_u - this.field_70163_u, rider.field_70161_v - this.field_70161_v);
        float yawDiff = this.axes.getYaw() - this.prevAxes.getYaw();
        float pitchDiff = this.axes.getPitch() - this.prevAxes.getPitch();
        float rollDiff = this.axes.getRoll() - this.prevAxes.getRoll();
        RotatedAxes velAxes = new RotatedAxes(this.axes.getYaw() + yawDiff, this.axes.getPitch() + pitchDiff, this.axes.getRoll() + rollDiff);
        Vector3f currentLocalPos = this.axes.findGlobalVectorLocally(riderMountPoint);
        Vector3f nextGlobalPos = velAxes.findLocalVectorGlobally(currentLocalPos);
        Vector3f diff = new Vector3f(0.0f, 0.0f, 0.0f);
        if (nextGlobalPos == null) {
            nextGlobalPos = new Vector3f(0.0f, 0.0f, 0.0f);
        }
        Vector3f.add(vehicleMotion, diff, diff);
        rider.func_70107_b((double)nextGlobalPos.x + this.field_70165_t + (this.hugeBoat ? (double)diff.x / 1.5 : 0.0), !isDriveable ? rider.field_70163_u : ((EntityDriveable)rider).deckHeight, (double)nextGlobalPos.z + this.field_70161_v + (this.hugeBoat ? (double)diff.z / 1.5 : 0.0));
        if (this.hugeBoat) {
            if (this.lastPos.x == 0.0f && this.lastPos.y == 0.0f && this.lastPos.z == 0.0f) {
                rider.field_70159_w = rider.field_70159_w;
                rider.field_70181_x = rider.field_70181_x;
                rider.field_70179_y = rider.field_70179_y;
                if (rider.field_70181_x < 0.0) {
                    rider.field_70181_x = 0.0;
                }
            }
        } else if (this.lastPos.x == 0.0f && this.lastPos.y == 0.0f && this.lastPos.z == 0.0f) {
            rider.field_70159_w = rider.field_70159_w;
            rider.field_70181_x = rider.field_70181_x;
            rider.field_70179_y = rider.field_70179_y;
        } else {
            rider.field_70159_w = diff.x;
            rider.field_70181_x = diff.y;
            rider.field_70179_y = diff.z;
        }
    }

    public void handleVehicleCollision(EntityDriveable collided, CollisionTest test, Vector3f finalPos, boolean hugeBoat) {
    }

    public ArrayList<BulletHit> attackFromBulletClassic(Vector3f origin, Vector3f motion, boolean evilBullet) {
        ArrayList<BulletHit> hits = new ArrayList<BulletHit>();
        Vector3f relativePosVector = Vector3f.sub(origin, new Vector3f((float)this.field_70165_t, (float)this.field_70163_u, (float)this.field_70161_v), null);
        Vector3f rotatedPosVector = this.axes.findGlobalVectorLocally(relativePosVector);
        Vector3f rotatedMotVector = this.axes.findGlobalVectorLocally(motion);
        for (DriveablePart part : this.getDriveableData().parts.values()) {
            DriveableHit hit = part.rayTrace(this, rotatedPosVector, rotatedMotVector, evilBullet);
            if (hit == null) continue;
            hits.add(hit);
        }
        return hits;
    }

    public ArrayList<BulletHit> attackFromBullet(Vector3f origin, Vector3f motion, boolean evil) {
        ArrayList<BulletHit> hits = new ArrayList<BulletHit>();
        Vector3f vehicleMotion = new Vector3f(this.field_70165_t - (double)this.lastPos.x, this.field_70163_u - (double)this.lastPos.y, this.field_70161_v - (double)this.lastPos.z);
        Vector3f vehiclePos = new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vector3f relativePos = Vector3f.sub(origin, vehiclePos, null);
        Vector3f rotatedPosVector = this.axes.findGlobalVectorLocally(relativePos);
        Vector3f rotatedMotionVector = this.axes.findGlobalVectorLocally(motion);
        Vector3f ellipsoid = new Vector3f(50.0f, 50.0f, 50.0f);
        CollisionTest testudo = new CollisionTest(ellipsoid, new Vector3f(relativePos.x, relativePos.y, relativePos.z), motion);
        testudo.collisionRecursiveDepth = 0;
        Vector3f eSpacePosition = testudo.ConvertR3ToESpace(testudo.R3Position);
        Vector3f eSpaceVelocity = testudo.velocity;
        for (DriveablePart ppart : this.getDriveableData().parts.values()) {
            ppart.rayTraceRider(this, testudo, evil);
        }
        if (testudo.didCollide) {
            Vector3f hitPos = new Vector3f(0.0f, 0.0f, 0.0f);
            Vector3f intersect2 = new Vector3f(testudo.ConvertESpaceToR3(testudo.intersectionPoint));
            Vector3f.sub(origin, intersect2, hitPos);
            float f = hitPos.length() / motion.length();
            DriveableHit hit = new DriveableHit(this, testudo.part, f);
            hits.add(hit);
        }
        return hits;
    }

    public float bulletHit(EntityBullet bullet, DriveableHit hit, float penetratingPower) {
        DriveablePart part = this.getDriveableData().parts.get((Object)hit.part);
        if (!this.field_70170_p.field_72995_K) {
            if (bullet != null) {
                part.hitByBullet(bullet, hit);
            }
            this.checkParts();
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
        }
        EntitySeat parkingSeat = null;
        EntitySeat shooterSeat = null;
        if (bullet.owner != null && bullet.owner.func_70115_ae() && bullet.owner.field_70154_o != null && bullet.owner.field_70154_o instanceof EntitySeat) {
            shooterSeat = (EntitySeat)bullet.owner.field_70154_o;
        }
        if (this.func_70115_ae() && this.field_70154_o != null && this.field_70154_o instanceof EntitySeat) {
            parkingSeat = (EntitySeat)this.field_70154_o;
        }
        if (shooterSeat != null && parkingSeat != null && shooterSeat.driveable != null && parkingSeat.driveable != null && (parkingSeat.driveable == shooterSeat.driveable || this == shooterSeat.driveable)) {
            return penetratingPower - 0.0f;
        }
        if (this.type != null && this.type.evilGolem && bullet != null && bullet.evilBullet) {
            return penetratingPower - 0.0f;
        }
        if (part.type == EnumDriveablePart.rightsideArmor || part.type == EnumDriveablePart.frontalArmor || part.type == EnumDriveablePart.leftsideArmor || part.type == EnumDriveablePart.additionalArmor || part.type == EnumDriveablePart.composite || part.type == EnumDriveablePart.composite2 || part.type == EnumDriveablePart.compositeL || part.type == EnumDriveablePart.compositeR || part.type == EnumDriveablePart.beltl || part.type == EnumDriveablePart.beltr || part.type == EnumDriveablePart.turretarmor || part.type == EnumDriveablePart.moreturretarmor || part.type == EnumDriveablePart.turretside) {
            if (bullet.truePen > (float)part.armor) {
                if (hit.driveable.getDriveableType().lessOverpen) {
                    bullet.truePen -= (float)part.armor * 0.9f;
                }
                return penetratingPower - 0.0f;
            }
            return penetratingPower - 5.0f;
        }
        if (part.type == EnumDriveablePart.ERA || part.type == EnumDriveablePart.ERA2 || part.type == EnumDriveablePart.ERA3 || part.type == EnumDriveablePart.spaced || part.type == EnumDriveablePart.trailer || part.type == EnumDriveablePart.rightSkirt || part.type == EnumDriveablePart.leftSkirt || part.type == EnumDriveablePart.turretSkirt || part.type == EnumDriveablePart.superstructure || part.type == EnumDriveablePart.leftTrack || part.type == EnumDriveablePart.rightTrack) {
            if (bullet.truePen > (float)part.armor && !bullet.type.HEAT && !bullet.type.Hesh) {
                bullet.truePen -= (float)part.armor;
                return penetratingPower - 0.0f;
            }
            return penetratingPower - 5.0f;
        }
        return penetratingPower - 5.0f;
    }

    public float grenadeHit(EntityGrenade grenade, DriveableHit hit, float penetratingPower) {
        boolean armorStopped;
        if (grenade == null || grenade.type == null || hit == null || hit.driveable != this) {
            return 0.0f;
        }
        DriveablePart part = this.getDriveableData().parts.get((Object)hit.part);
        if (part == null || part.dead || part.health <= 0 || part.maxHealth <= 0) {
            return penetratingPower;
        }
        float damage = this instanceof EntityPlane ? grenade.type.damageVsPlanes : grenade.type.damageVsVehicles;
        int armor = grenade.type.HEAT ? part.compArmor : part.armor;
        boolean bl = armorStopped = armor > 0 && grenade.type.armorPen <= (float)armor;
        if (armor > 0 && grenade.type.armorPen <= (float)armor * 0.9f) {
            damage = 0.0f;
        } else if (armorStopped) {
            damage *= 0.5f;
        }
        if (damage > 0.0f && !this.field_70170_p.field_72995_K) {
            this.attackPart(part.type, grenade.getGrenadeDamage(), damage);
            this.checkPartsWhenAttacked();
            FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
        }
        return armorStopped ? 0.0f : penetratingPower - 1.0f;
    }

    public DriveablePart raytraceParts(Vector3f origin, Vector3f motion) {
        Vector3f relativePosVector = Vector3f.sub(origin, new Vector3f((float)this.field_70165_t, (float)this.field_70163_u, (float)this.field_70161_v), null);
        Vector3f rotatedPosVector = this.axes.findGlobalVectorLocally(relativePosVector);
        Vector3f rotatedMotVector = this.axes.findGlobalVectorLocally(motion);
        for (DriveablePart part : this.getDriveableData().parts.values()) {
            if (part.rayTrace(this, rotatedPosVector, rotatedMotVector, false) == null) continue;
            return part;
        }
        return null;
    }

    public boolean canHitPart(EnumDriveablePart part) {
        return true;
    }

    private boolean isPartDeadForTDM(EnumDriveablePart partType) {
        DriveablePart part = this.getDriveableData().parts.get((Object)partType);
        return part != null && part.dead && part.maxHealth > 0;
    }

    private boolean isTDMFatalPartDestroyed() {
        EnumDriveablePart[] fatalParts;
        for (EnumDriveablePart partType : fatalParts = new EnumDriveablePart[]{EnumDriveablePart.leftWing, EnumDriveablePart.rightWing, EnumDriveablePart.tail, EnumDriveablePart.airframe, EnumDriveablePart.turret, EnumDriveablePart.turret1, EnumDriveablePart.turret2, EnumDriveablePart.turret3, EnumDriveablePart.turret4, EnumDriveablePart.turret5, EnumDriveablePart.turret6, EnumDriveablePart.turret7, EnumDriveablePart.turret8, EnumDriveablePart.turret9, EnumDriveablePart.superstructure, EnumDriveablePart.citadel, EnumDriveablePart.bow, EnumDriveablePart.midsection, EnumDriveablePart.stern, EnumDriveablePart.left, EnumDriveablePart.right, EnumDriveablePart.weakSpot, EnumDriveablePart.weakSpot2, EnumDriveablePart.weakSpot3}) {
            if (!this.isPartDeadForTDM(partType)) continue;
            return true;
        }
        return false;
    }

    private boolean isVehicleKillFatalPart(EnumDriveablePart partType) {
        switch (partType) {
            case core: 
            case leftWing: 
            case rightWing: 
            case tail: 
            case airframe: 
            case blades: 
            case engine: 
            case engine2: 
            case engine3: 
            case engine4: 
            case engine5: 
            case engine6: 
            case turret: 
            case turret1: 
            case turret2: 
            case turret3: 
            case turret4: 
            case turret5: 
            case turret6: 
            case turret7: 
            case turret8: 
            case turret9: 
            case superstructure: 
            case citadel: 
            case bow: 
            case midsection: 
            case stern: 
            case left: 
            case right: 
            case buoyancy: 
            case turretWeak: 
            case turretWeak2: 
            case weakSpot: 
            case weakSpot2: 
            case weakSpot3: {
                return true;
            }
        }
        return false;
    }

    private void armVehicleKillDestruction(EnumDriveablePart partType) {
        if (!this.field_70170_p.field_72995_K && this.isVehicleKillFatalPart(partType)) {
            this.vehicleKillDestructionArmed = true;
            this.rememberDestructionVictim();
        }
    }

    private boolean isActiveTDM() {
        return !this.field_70170_p.field_72995_K && TeamsManager.instance != null && TeamsManager.instance.currentRound != null && TeamsManager.instance.currentRound.gametype instanceof GameTypeTDM;
    }

    private boolean claimTDMFatalOutcome() {
        if (this.tdmFatalOutcomeHandled) {
            return false;
        }
        this.tdmFatalOutcomeHandled = true;
        return true;
    }

    private void rememberDestructionVictim() {
        if (this.destructionVictim == null && this.seats != null && this.seats.length > 0 && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayerMP) {
            this.destructionVictim = (EntityPlayerMP)this.seats[0].field_70153_n;
        }
    }

    public void recordVehicleKillAttribution(Entity attacker, InfoType source, int itemDamage) {
        if (this.field_70170_p == null || this.field_70170_p.field_72995_K) {
            return;
        }
        EntityPlayerMP player = this.resolveVehicleKillAttacker(attacker);
        if (player == null) {
            return;
        }
        boolean newAttacker = this.vehicleKillAttacker == null || !this.vehicleKillAttacker.func_110124_au().equals(player.func_110124_au());
        this.vehicleKillAttacker = player;
        if (newAttacker || source != null) {
            this.vehicleKillWeapon = source;
            this.vehicleKillItemDamage = Math.max(0, itemDamage);
        }
    }

    private EntityPlayerMP resolveVehicleKillAttacker(Entity attacker) {
        if (attacker instanceof EntityPlayerMP) {
            return (EntityPlayerMP)attacker;
        }
        if (attacker instanceof EntityBullet) {
            return this.resolveVehicleKillAttacker(((EntityBullet)attacker).owner);
        }
        if (attacker instanceof EntityGrenade) {
            return this.resolveVehicleKillAttacker((Entity)((EntityGrenade)attacker).thrower);
        }
        if (attacker instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)attacker;
            EntityPlayerMP occupant = this.resolveVehicleKillAttacker(seat.field_70153_n);
            return occupant != null ? occupant : this.resolveVehicleKillAttacker(seat.driveable);
        }
        if (attacker instanceof EntityDriveable) {
            EntityDriveable driveable = (EntityDriveable)attacker;
            if (driveable.seats != null) {
                for (EntitySeat seat : driveable.seats) {
                    if (seat == null || !(seat.field_70153_n instanceof EntityPlayerMP)) continue;
                    return (EntityPlayerMP)seat.field_70153_n;
                }
            }
        }
        return null;
    }

    private void recordVehicleKillAttributionFromDamageSource(DamageSource source) {
        if (source instanceof EntityDamageSourceFlans) {
            EntityDamageSourceFlans flansSource = (EntityDamageSourceFlans)source;
            int itemDamage = flansSource.shooter != null && flansSource.shooter.func_70694_bm() != null ? flansSource.shooter.func_70694_bm().func_77960_j() : 0;
            this.recordVehicleKillAttribution((Entity)flansSource.shooter, flansSource.weapon, itemDamage);
        }
    }

    private void publishVehicleKillFeed() {
        if (this.vehicleKillFeedPublished || this.field_70170_p == null || this.field_70170_p.field_72995_K) {
            return;
        }
        if (!this.vehicleKillDestructionArmed) {
            return;
        }
        this.rememberDestructionVictim();
        if (this.vehicleKillAttacker == null || this.destructionVictim == null || this.vehicleKillAttacker == this.destructionVictim || this.vehicleKillAttacker.func_110124_au().equals(this.destructionVictim.func_110124_au()) || !this.isEnemyVehicleKill(this.vehicleKillAttacker, this.destructionVictim)) {
            return;
        }
        this.vehicleKillFeedPublished = true;
        String killer = this.getVehicleKillFeedName(this.vehicleKillAttacker);
        String victim = this.getVehicleKillFeedName(this.destructionVictim);
        FlansMod.getPacketHandler().sendToDimension(new PacketVehicleKillMessage(killer, victim, this.vehicleKillWeapon, this.vehicleKillItemDamage, this.getVehicleKillIconType()), this.field_71093_bK);
    }

    private boolean isEnemyVehicleKill(EntityPlayerMP attacker, EntityPlayerMP victim) {
        if (TeamsManager.instance == null || TeamsManager.instance.currentRound == null) {
            return true;
        }
        PlayerData attackerData = PlayerHandler.getPlayerData((EntityPlayer)attacker);
        PlayerData victimData = PlayerHandler.getPlayerData((EntityPlayer)victim);
        if (attackerData == null || victimData == null || attackerData.team == null || victimData.team == null) {
            return false;
        }
        String attackerTeam = attackerData.team.shortName;
        String victimTeam = victimData.team.shortName;
        return attackerTeam != null && victimTeam != null && !attackerTeam.equals(victimTeam);
    }

    private String getVehicleKillFeedName(EntityPlayerMP player) {
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
        String colour = data != null && data.team != null ? String.valueOf(data.team.textColour) : "f";
        return colour + player.func_70005_c_();
    }

    private byte getVehicleKillIconType() {
        if (this instanceof EntityPlane) {
            PlaneType planeType = ((EntityPlane)this).getPlaneType();
            return (byte)(planeType != null && planeType.mode == EnumPlaneMode.HELI ? 2 : 1);
        }
        return (byte)(this.type != null && this.type.epicShip ? 4 : 3);
    }

    protected boolean killDriverFromAmmoRack() {
        if (this.field_70170_p.field_72995_K || this.seats == null || this.seats.length == 0 || this.seats[0] == null || !(this.seats[0].field_70153_n instanceof EntityPlayer)) {
            return false;
        }
        EntityPlayer pilot = (EntityPlayer)this.seats[0].field_70153_n;
        if (pilot instanceof EntityPlayerMP) {
            this.destructionVictim = (EntityPlayerMP)pilot;
        }
        this.clearSeatKickEmergencyAll();
        pilot.func_70078_a(null);
        if (this.lastAtkEntity instanceof EntityPlayer) {
            pilot.func_70097_a(DamageSource.func_76365_a((EntityPlayer)((EntityPlayer)this.lastAtkEntity)), 1.0E7f);
        } else if (this.lastAtkEntity instanceof EntityLivingBase) {
            pilot.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)((EntityLivingBase)this.lastAtkEntity)), 1.0E7f);
        } else {
            pilot.func_70097_a(DamageSource.field_76377_j, 1.0E7f);
        }
        return true;
    }

    private void handleTDMFatalPilotDeath() {
        if (this.seats == null || this.seats.length == 0 || this.seats[0] == null || !(this.seats[0].field_70153_n instanceof EntityPlayer)) {
            return;
        }
        EntityPlayer pilot = (EntityPlayer)this.seats[0].field_70153_n;
        if (pilot instanceof EntityPlayerMP) {
            this.destructionVictim = (EntityPlayerMP)pilot;
        }
        this.clearSeatKickEmergencyAll();
        pilot.func_70078_a(null);
        if (this.lastAtkEntity instanceof EntityPlayer) {
            pilot.func_70097_a(DamageSource.func_76365_a((EntityPlayer)((EntityPlayer)this.lastAtkEntity)), 1.0E7f);
        } else {
            pilot.func_70097_a(DamageSource.field_76377_j, 1.0E7f);
        }
    }

    public boolean claimDestructionReward() {
        if (this.destructionRewardIssued) {
            return false;
        }
        this.destructionRewardIssued = true;
        return true;
    }

    private void killRemainingPartsBeforeDestructionEffects() {
        DriveablePart turret = this.driveableData.parts.get((Object)EnumDriveablePart.turret);
        if (turret != null && turret.maxHealth > 0 && !turret.dead) {
            this.killPart(turret);
        }
        for (DriveablePart part : this.driveableData.parts.values()) {
            if (part.type == EnumDriveablePart.turret || part.maxHealth <= 0 || part.dead) continue;
            this.killPart(part);
        }
    }

    protected void spawnWreckIfConfigured() {
        DriveableType type = this.getDriveableType();
        if (this.wreckSpawned || this.field_70170_p == null || this.field_70170_p.field_72995_K || type == null || !FlansMod.enableDriveableWrecks || !type.leaveWreck) {
            return;
        }
        this.wreckSpawned = true;
        this.field_70170_p.func_72838_d((Entity)new EntityDriveableWreck(this));
    }

    boolean[] getWreckPartSnapshot() {
        return this.wreckPartSnapshot;
    }

    private void captureWreckPartSnapshot() {
        if (this.wreckPartSnapshot != null) {
            return;
        }
        this.wreckPartSnapshot = new boolean[EnumDriveablePart.values().length];
        for (EnumDriveablePart ep : EnumDriveablePart.values()) {
            DriveablePart part = this.getDriveableData() == null ? null : this.getDriveableData().parts.get((Object)ep);
            this.wreckPartSnapshot[ep.ordinal()] = ep == EnumDriveablePart.core || part == null || part.maxHealth == 0 || !part.dead && part.health > 0;
        }
    }

    protected boolean shouldDeferCoreDestruction() {
        return false;
    }

    protected boolean canBreakBlocksOnCollision() {
        return true;
    }

    protected void sendDriveableParticle(String name, double x, double y, double z, double motionX, double motionY, double motionZ, float range) {
        EntityPlayerMP remoteOperator;
        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle(name, x, y, z, motionX, motionY, motionZ), x, y, z, range, this.field_71093_bK);
        if (this instanceof EntityPlane && (remoteOperator = ((EntityPlane)this).getRemoteDroneOperator()) != null && remoteOperator.func_70092_e(x, y, z) > (double)(range * range)) {
            FlansMod.getPacketHandler().sendTo(new PacketParticle(name, x, y, z, motionX, motionY, motionZ), remoteOperator);
        }
    }

    private void armRVIDeathTransition() {
        this.rviDeathTransitionArmed = true;
    }

    private void publishArmedRVIDeath() {
        if (this.rviDeathTransitionArmed && !this.rviDeathPublished) {
            this.rviDeathPublished = true;
            RVIDeathTracker.publishDeath(this);
        }
    }

    public void checkParts() {
        boolean coreDestroyed;
        for (DriveablePart driveablePart : this.getDriveableData().parts.values()) {
            DriveableData data = this.getDriveableData();
            if (driveablePart != null && !driveablePart.dead) {
                data.notFlooding = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).health + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).health + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.steering)).health + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).health + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).health + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).health;
                data.notFloodingMax = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).maxHealth + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).maxHealth + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.steering)).maxHealth + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).maxHealth + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).maxHealth + this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).maxHealth;
            }
            if (driveablePart == null || driveablePart.dead || driveablePart.health > 0 || driveablePart.maxHealth <= 0) continue;
            this.armVehicleKillDestruction(driveablePart.type);
            if (driveablePart.type == EnumDriveablePart.core && this.shouldDeferCoreDestruction()) continue;
            if (driveablePart.type == EnumDriveablePart.core) {
                this.captureWreckPartSnapshot();
            }
            this.killPart(driveablePart);
            driveablePart.crew = 0;
        }
        DriveableData data = this.getDriveableData();
        data.recalculateCrewTotals(this.type);
        if (this.type != null && this.type.mobileInfantry && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxCrew > 1) {
            this.damageVsCrew = 0.0f;
        }
        for (EntitySeat entitySeat : this.seats) {
        }
        DriveablePart driveablePart = this.getDriveableData().parts.get((Object)EnumDriveablePart.buoyancy);
        if (data.notFloodingMax > 0 && data.notFlooding < data.notFloodingMax) {
            ++this.driveableData.sinkingTimer;
            this.driveableData.sinkLimit = (int)(40.0f + 360.0f * ((float)data.notFlooding * (float)data.notFlooding * (float)data.notFlooding / ((float)data.notFloodingMax * (float)data.notFloodingMax * (float)data.notFloodingMax)));
            if (this.driveableData.sinkingTimer >= this.driveableData.sinkLimit) {
                this.driveableData.sinkingTimer = 0;
            }
            if (this.driveableData.sinkingTimer == 15 && driveablePart.health > 0) {
                --driveablePart.health;
                --driveablePart.health;
                --driveablePart.health;
                --driveablePart.health;
                --driveablePart.health;
            }
        }
        if (driveablePart.health < driveablePart.maxHealth) {
            ++this.driveableData.repairingTimer;
            if (this.driveableData.repairingTimer >= this.driveableData.repairLimit) {
                this.driveableData.repairingTimer = 0;
            }
            data.repairLimit = (int)(400.0f - 380.0f * ((float)this.getDriveableData().totalCrew / (float)this.getDriveableData().maximumCrew));
            if (this.driveableData.repairingTimer == 10) {
                ++driveablePart.health;
            }
        }
        DriveableType type = this.getDriveableType();
        if (data.depth / -type.maxDepth > 1.0f) {
            this.crushed = true;
        }
        int seatNum = this.seats.length;
        if (!this.field_70170_p.field_72995_K) {
            for (int i = 0; i < this.seats.length; ++i) {
                if (this.seats[i].field_70153_n == null || !(this.seats[i].field_70153_n instanceof EntityPlayer)) continue;
                Entity entity = this.seats[i].field_70153_n;
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret1)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret1)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret1) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret2)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret2)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret2) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret3)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret3)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret3) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret4)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret4)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret4) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret5)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret5)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret5) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret6)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret6)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret6) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret7)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret7)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret7) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret8)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret8)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret8) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret9)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret9)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.turret9) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.airframe)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.airframe) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.superstructure)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.superstructure)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.superstructure) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.deck)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.deck)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.deck) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.citadel)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.citadel)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.citadel) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bow)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.bow) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.midsection)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.midsection) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.stern)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.stern) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.tail)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.tail)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.tail) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bay)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.bay)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.bay) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if ((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).health <= 0.0f && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.left)).maxHealth > 0.0f && this.seats[i].seatInfo.part == EnumDriveablePart.left) {
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
                    }
                }
                if (!((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).health <= 0.0f) || !((float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.right)).maxHealth > 0.0f) || this.seats[i].seatInfo.part != EnumDriveablePart.right) continue;
                this.seats[i].field_70153_n.func_70078_a(null);
                if (!(this.lastAtkEntity instanceof EntityPlayer)) continue;
                ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 10, 5));
            }
        }
        boolean tdmFatal = this.isActiveTDM() && this.isTDMFatalPartDestroyed();
        boolean bl = coreDestroyed = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).dead && !type.inshallah && !this.shouldDeferCoreDestruction();
        if (coreDestroyed || tdmFatal) {
            if (tdmFatal && !coreDestroyed && this.claimTDMFatalOutcome()) {
                this.handleTDMFatalPilotDeath();
            }
            if (!this.field_70170_p.field_72995_K && coreDestroyed) {
                this.armRVIDeathTransition();
                this.rememberDestructionVictim();
                this.spawnWreckIfConfigured();
                for (int i = 0; i < seatNum; ++i) {
                    if (this.seats[i].field_70153_n == null || !(this.seats[i].field_70153_n instanceof EntityPlayer)) continue;
                    Entity entity = this.seats[i].field_70153_n;
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 100, 50));
                        entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)((EntityPlayer)this.lastAtkEntity)), 1.0E7f);
                        continue;
                    }
                    if (!(this.lastAtkEntity instanceof EntityLivingBase)) continue;
                    ((EntityLivingBase)entity).func_70690_d(new PotionEffect(Potion.field_76433_i.field_76415_H, 100, 50));
                    entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)((EntityLivingBase)this.lastAtkEntity)), 1.0E7f);
                }
                this.killRemainingPartsBeforeDestructionEffects();
                if (type.isExplosionWhenDestroyed && type.isExplosionWhenDestroyedRadius == 0.0f) {
                    this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0f, false);
                } else if (type.isExplosionWhenDestroyedRadius > 0.0f) {
                    this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, type.isExplosionWhenDestroyedRadius, false);
                }
                if (type.nuclearDeath) {
                    FlansMod.proxy.spawnParticle("flansmod.FMNuke", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "YamatoGun", false);
                }
                if (type.bigDeath) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "shippuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "BattleshipGun", false);
                }
                if (type.Death) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "tankkuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "explcls6", false);
                }
            }
            if (coreDestroyed && !this.field_70170_p.field_72995_K) {
                EntityPlayerMP deadPilot = this.destructionVictim;
                if (this.seats != null && this.seats.length > 0 && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayerMP) {
                    deadPilot = (EntityPlayerMP)this.seats[0].field_70153_n;
                }
                if (!this.isActiveTDM() && TeamsManager.instance != null && TeamsManager.instance.currentRound != null && this.lastAtkEntity instanceof EntityPlayerMP && deadPilot != null) {
                    TeamsManager.instance.currentRound.gametype.vehicleDestroyed(this, (EntityPlayerMP)this.lastAtkEntity, deadPilot);
                }
                data.depth = -9000.0f;
                this.func_70106_y();
            }
        }
        for (EntitySeat seat : this.seats) {
            if (!(this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).dead && seat != null && type.inshallah || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).dead && seat != null && type.canDive) && (!this.suicide || seat == null || !type.inshallah)) continue;
            if (seat == null || this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer && type.inshallah || this.seats[0].field_70153_n == null || !(this.seats[0].field_70153_n instanceof EntityPlayer) || type.canDive) {
                // empty if block
            }
            if (!this.field_70170_p.field_72995_K) {
                if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).dead && !this.suicide) {
                    this.armRVIDeathTransition();
                }
                this.rememberDestructionVictim();
                this.spawnWreckIfConfigured();
                for (int i = 0; i < seatNum; ++i) {
                    if (this.seats[i].field_70153_n == null || !(this.seats[i].field_70153_n instanceof EntityPlayer)) continue;
                    Entity entity = this.seats[i].field_70153_n;
                    this.seats[i].field_70153_n.func_70078_a(null);
                    if (this.lastAtkEntity instanceof EntityPlayer) {
                        entity.func_70097_a(DamageSource.func_76365_a((EntityPlayer)((EntityPlayer)this.lastAtkEntity)), 1.0E7f);
                        continue;
                    }
                    if (!(this.lastAtkEntity instanceof EntityLivingBase)) continue;
                    entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)((EntityLivingBase)this.lastAtkEntity)), 1.0E7f);
                }
                this.killRemainingPartsBeforeDestructionEffects();
                if (type.isExplosionWhenDestroyed && type.isExplosionWhenDestroyedRadius == 0.0f) {
                    this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0f, false);
                } else if (type.isExplosionWhenDestroyedRadius > 0.0f) {
                    this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, type.isExplosionWhenDestroyedRadius, false);
                }
                if (type.nuclearDeath) {
                    FlansMod.proxy.spawnParticle("flansmod.FMNuke", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "YamatoGun", false);
                    PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250, 120.0f, this.field_71093_bK);
                }
                if (type.bigDeath) {
                    FlansMod.proxy.spawnParticle("flansmod.shipDeath", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "BattleshipGun", false);
                    PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 120, 80.0f, this.field_71093_bK);
                }
                if (type.Death) {
                    FlansMod.proxy.spawnParticle("flansmod.tankDeath", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0, this.field_71093_bK, "explcls6", false);
                    PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 88, 69.0f, this.field_71093_bK);
                }
            }
            data.depth = -9000.0f;
            if (this.field_70170_p.field_72995_K || seat == null) continue;
            this.func_70106_y();
        }
    }

    public void checkPartsWhenAttacked() {
        for (DriveablePart part : this.getDriveableData().parts.values()) {
            if (part == null || part.dead || part.health > 0 || part.maxHealth <= 0) continue;
            this.armVehicleKillDestruction(part.type);
            if (part.type == EnumDriveablePart.core && this.shouldDeferCoreDestruction()) continue;
            if (part.type == EnumDriveablePart.core) {
                this.captureWreckPartSnapshot();
            }
            this.killPart(part);
        }
    }

    private void killPart(DriveablePart part) {
        if (part.dead) {
            return;
        }
        part.health = 0;
        part.crew = 0;
        part.dead = true;
        FlansMod.proxy.spawnParticle("largeexplode", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
        DriveableType type = this.getDriveableType();
        if (!this.field_70170_p.field_72995_K) {
            ArrayList<ItemStack> drops;
            Vector3f pos = new Vector3f(0.0f, 0.0f, 0.0f);
            if (part.box != null) {
                pos = this.axes.findLocalVectorGlobally(new Vector3f(part.box.x / 16.0f + part.box.w / 32.0f, part.box.y / 16.0f + part.box.h / 32.0f, part.box.z / 16.0f + part.box.d / 32.0f));
            }
            if ((drops = type.getItemsRequired(part, this.getDriveableData().engine)) != null) {
                for (ItemStack itemStack : drops) {
                }
            }
            this.dropItemsOnPartDeath(pos, part);
            String grenadeName = null;
            if (this instanceof EntityPlane) {
                if (type.wingLoss) {
                    grenadeName = "wingGore";
                }
            } else {
                grenadeName = type.turretGrenade;
            }
            ItemStack grenadeStack = null;
            if (type.turretTossTrue || type.wingLoss || type.tailLoss || type.engineLoss) {
                grenadeStack = InfoType.getRecipeElement(grenadeName, 1);
            }
            Item corpse = null;
            if (grenadeStack != null) {
                corpse = grenadeStack.func_77973_b();
            }
            EntityPlayer Master = null;
            if (this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer) {
                Master = (EntityPlayer)this.seats[0].field_70153_n;
            }
            EntityGrenade grenade = null;
            if (corpse != null) {
                grenade = new EntityGrenade(this.field_70170_p, ((ItemGrenade)corpse).type, (EntityLivingBase)Master, this, 16.0f * pos.x, 16.0f * pos.y, 16.0f * pos.z);
            }
            if ((type.turretTossTrue && grenade != null && part.type == EnumDriveablePart.turret && (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).dead || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).dead) || type.wingLoss && this.isPartIntact(EnumDriveablePart.core) && (part.type == EnumDriveablePart.leftWing || part.type == EnumDriveablePart.rightWing)) && !this.field_70170_p.field_72995_K) {
                FlansMod.proxy.spawnParticle("flansmod.tankDeath", pos.x, pos.y, pos.z, 0.0, 0.0, 0.0);
                PacketPlaySound.sendSoundPacket(pos.x, pos.y, pos.z, 250.0, this.field_71093_bK, "explcls6", false);
                if (grenade != null) {
                    this.field_70170_p.func_72838_d((Entity)grenade);
                }
                PacketShakeRecoil.sendShakePacket(pos.x, pos.y, pos.z, 88, 69.0f, this.field_71093_bK);
            }
            if (part.type == EnumDriveablePart.core) {
                for (int i = 0; i < this.getDriveableData().func_70302_i_(); ++i) {
                    ItemStack stack = this.getDriveableData().func_70301_a(i);
                    if (stack == null) continue;
                    this.field_70170_p.func_72838_d((Entity)new EntityItem(this.field_70170_p, this.field_70165_t + this.field_70146_Z.nextGaussian(), this.field_70163_u + this.field_70146_Z.nextGaussian(), this.field_70161_v + this.field_70146_Z.nextGaussian(), stack));
                }
            }
        }
        for (EnumDriveablePart child : part.type.getChildren()) {
            this.killPart(this.getDriveableData().parts.get((Object)child));
        }
    }

    protected abstract void dropItemsOnPartDeath(Vector3f var1, DriveablePart var2);

    @Override
    public float getPlayerRoll() {
        return this.axes.getRoll();
    }

    @Override
    public void explode() {
    }

    @Override
    public float getCameraDistance() {
        return this.getDriveableType().cameraDistance;
    }

    public boolean isPartIntact(EnumDriveablePart part) {
        DriveablePart thisPart = this.getDriveableData().parts.get((Object)part);
        return thisPart.maxHealth == 0 || thisPart.health > 0;
    }

    public boolean isPartHealthy(EnumDriveablePart part) {
        DriveablePart thisPart = this.getDriveableData().parts.get((Object)part);
        return thisPart.maxHealth == 0 || (float)thisPart.health > 0.25f * (float)thisPart.maxHealth;
    }

    public boolean hudMode() {
        EntityPlayer driver = (EntityPlayer)this.seats[0].field_70153_n;
        return Minecraft.func_71410_x().field_71474_y.field_74320_O == 0 && driver != null;
    }

    public float healthPercent(EnumDriveablePart part) {
        DriveablePart thisPart = this.getDriveableData().parts.get((Object)part);
        if (thisPart.maxHealth == 0) {
            return 1.0f;
        }
        return thisPart.health / thisPart.maxHealth;
    }

    public abstract boolean hasMouseControlMode();

    protected boolean hasVirtualPilotWeaponControl() {
        return false;
    }

    protected EntityLivingBase getPilotWeaponShooter() {
        return this.seats != null && this.seats.length > 0 && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityLivingBase ? (EntityLivingBase)this.seats[0].field_70153_n : null;
    }

    public abstract String getBombInventoryName();

    public abstract String getMissileInventoryName();

    public boolean rotateWithTurret(Seat seat) {
        return seat.part == EnumDriveablePart.turret;
    }

    public String func_70005_c_() {
        return this.getDriveableType().name;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean showInventory(int seat) {
        return seat != 0 || !FlansModClient.controlModeMouse;
    }

    public float getShootDelay(boolean secondary) {
        return secondary ? this.shootDelaySecondary : this.shootDelayPrimary;
    }

    public boolean canLaunchIT1() {
        return this.canFireIT1;
    }

    public float getMinigunSpeed(boolean secondary) {
        return secondary ? this.minigunSpeedSecondary : this.minigunSpeedPrimary;
    }

    public int getCurrentGun(boolean secondary) {
        return secondary ? this.currentGunSecondary : this.currentGunPrimary;
    }

    public void setShootDelay(float i, boolean secondary) {
        this.setRecoilTimer();
        if (secondary) {
            this.setRecoilHeightSecondary();
            if (this.simpleRecoil > -450 && this.getDriveableType() != null && this.field_70173_aa > 100) {
                this.simpleRecoil -= this.getDriveableType().secondaryScreenShake;
            }
        } else {
            this.setRecoilHeightPrimary();
            if (this.simpleRecoil > -450 && this.getDriveableType() != null && this.field_70173_aa > 100) {
                this.simpleRecoil -= this.getDriveableType().primaryScreenShake;
            }
        }
        if (secondary) {
            this.shootDelaySecondary = i > this.shootDelaySecondary ? i : this.shootDelaySecondary;
        } else {
            this.shootDelayPrimary = i > this.shootDelayPrimary ? i : this.shootDelayPrimary;
        }
    }

    public void setMinigunSpeed(float f, boolean secondary) {
        if (secondary) {
            this.minigunSpeedSecondary = f;
        } else {
            this.minigunSpeedPrimary = f;
        }
    }

    public void setCurrentGun(int i, boolean secondary) {
        if (secondary) {
            this.currentGunSecondary = i;
        } else {
            this.currentGunPrimary = i;
        }
    }

    public void setEntityMarker(int tick) {
        this.isShowedPosition = true;
        this.tickCount = tick;
    }

    public void IT1Reload() {
        DriveableType type = this.getDriveableType();
        if (this.stage == 1) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, 0.0f, 5.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 0.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -10.0f, 5.0f);
            if (this.drakonRailAngle == -10.0f) {
                ++this.stage;
            }
        }
        if (this.stage == 2) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, -90.0f, 5.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 0.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -10.0f, 1.0f);
            if (this.drakonDoorAngle == -90.0f) {
                ++this.stage;
            }
        }
        if (this.stage == 3) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, -90.0f, 5.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 179.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -10.0f, 1.0f);
            if (this.drakonArmAngle == 179.0f) {
                ++this.stage;
            }
        }
        if (this.stage == 4) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, 0.0f, 10.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 180.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -10.0f, 1.0f);
            if (this.drakonDoorAngle == 0.0f && this.IT1Loaded()) {
                ++this.stage;
                this.reloadAnimTime = 60;
            }
        }
        if (this.stage == 5) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, -90.0f, 10.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 180.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -10.0f, 1.0f);
            this.reloadingDrakon = true;
            if (this.drakonDoorAngle == -90.0f) {
                ++this.stage;
            }
        }
        if (this.stage == 6) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, -90.0f, 5.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 0.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -10.0f, 1.0f);
            if (this.drakonArmAngle == 0.0f) {
                ++this.stage;
            }
        }
        if (this.stage == 7) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, 0.0f, 10.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 0.0f, 3.0f);
            this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, 0.0f, 1.0f);
            if (this.drakonRailAngle == 0.0f && this.drakonDoorAngle == 0.0f) {
                ++this.stage;
                this.canFireIT1 = true;
                this.reloadingDrakon = false;
            }
        }
        if (this.stage == 8) {
            this.drakonDoorAngle = this.moveToTarget(this.drakonDoorAngle, 0.0f, 10.0f);
            this.drakonArmAngle = this.moveToTarget(this.drakonArmAngle, 0.0f, 3.0f);
            if (this.field_70170_p.field_72995_K && this.field_70173_aa > 2) {
                this.drakonRailAngle = this.moveToTarget(this.drakonRailAngle, -this.seats[0].looking.getPitch(), this.seats[0].seatInfo.aimingSpeed.y);
            }
            if (!this.IT1Loaded()) {
                this.stage = 1;
                this.canFireIT1 = false;
            }
        }
    }

    public float moveToTarget(float current, float target, float speed) {
        float pitchToMove;
        for (pitchToMove = (float)(Math.sqrt(target * target) - Math.sqrt(current * current)); pitchToMove > 180.0f; pitchToMove -= 360.0f) {
        }
        while (pitchToMove <= -180.0f) {
            pitchToMove += 360.0f;
        }
        float signDeltaY = 0.0f;
        if (pitchToMove > speed) {
            signDeltaY = 1.0f;
        } else if (pitchToMove < -speed) {
            signDeltaY = -1.0f;
        } else {
            signDeltaY = 0.0f;
            return target;
        }
        if (current > target) {
            current -= speed;
        } else if (current < target) {
            current += speed;
        }
        return current;
    }

    public boolean IT1Loaded() {
        DriveableType type = this.getDriveableType();
        boolean loaded = false;
        for (int i = this.driveableData.getMissileInventoryStart(); i < this.driveableData.getMissileInventoryStart() + type.numMissileSlots; ++i) {
            ItemStack shell = this.driveableData.func_70301_a(i);
            if (shell == null || !(shell.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(((ItemBullet)shell.func_77973_b()).type, EnumWeaponType.MISSILE)) continue;
            loaded = true;
        }
        return loaded;
    }

    public void tryRecoil() {
        int slot = -1;
        DriveableType type = this.getDriveableType();
        for (int i = this.driveableData.getMissileInventoryStart(); i < this.driveableData.getMissileInventoryStart() + type.numMissileSlots; ++i) {
            ItemStack shell = this.driveableData.func_70301_a(i);
            if (shell == null || !(shell.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(((ItemBullet)shell.func_77973_b()).type, EnumWeaponType.SHELL)) continue;
            slot = i;
        }
        if (this.recoilTimer <= 0.0f && (slot != -1 || type.secondaryDoor || type.primaryDoor)) {
            this.isRecoil = true;
            if (type.fancyScreenShake && type.coaxRecoil) {
                PacketFancyScreenShake.send(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.fancyScreenShakeCoaxIntensity, type.fancyScreenShakeCoaxDuration, type.fancyScreenShakeRange, this.field_71093_bK);
            } else if (type.cannonRecoilCoax > 1 && type.coaxRecoil) {
                PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.cannonRecoilCoax, 10.0f, this.field_71093_bK);
            }
        }
    }

    public void triggerAnimatedBarrelRecoil(boolean secondary, EnumWeaponType weaponType) {
        if (secondary || weaponType != EnumWeaponType.GUN) {
            return;
        }
        int duration = Math.max(2, MathHelper.func_76123_f((float)this.getDriveableType().recoilTime));
        this.applyAnimatedBarrelRecoil(duration);
        if (!this.field_70170_p.field_72995_K) {
            PacketAnimatedBarrelRecoil.send(this, duration);
        }
    }

    protected void triggerPrimaryGunCannonRecoil(boolean secondary, EnumWeaponType weaponType, EntityLivingBase shooter) {
        if (this.field_70170_p.field_72995_K || secondary || weaponType != EnumWeaponType.GUN || shooter == null) {
            return;
        }
        DriveableType type = this.getDriveableType();
        if (type.fancyScreenShake) {
            PacketFancyScreenShake.send(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.fancyScreenShakePrimaryIntensity, type.fancyScreenShakePrimaryDuration, type.fancyScreenShakeRange, this.field_71093_bK);
        } else if (type.cannonRecoil > 1) {
            PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.cannonRecoil, 10.0f, this.field_71093_bK);
        }
    }

    public void applyAnimatedBarrelRecoil(int duration) {
        this.prevAnimatedBarrelRecoilEnergy = this.animatedBarrelRecoilEnergy;
        float recoilTravel = Math.max(1.0f, this.getDriveableType().primaryRecoilHeight) * 0.55f;
        this.animatedBarrelRecoilEnergy = Math.max(this.animatedBarrelRecoilEnergy, recoilTravel);
        this.animatedBarrelRecoilTimer = Math.max(2, duration);
    }

    public void setRecoilTimer() {
        int slot = -1;
        DriveableType type = this.getDriveableType();
        for (int i = this.driveableData.getMissileInventoryStart(); i < this.driveableData.getMissileInventoryStart() + type.numMissileSlots; ++i) {
            ItemStack shell = this.driveableData.func_70301_a(i);
            if (shell == null || !(shell.func_77973_b() instanceof ItemBullet) || !type.isValidAmmo(((ItemBullet)shell.func_77973_b()).type, EnumWeaponType.SHELL)) continue;
            slot = i;
        }
        if (this.recoilTimer <= 0.0f && (slot != -1 || type.secondaryDoor || type.primaryDoor)) {
            this.recoilTimer = this.getDriveableType().shootDelayPrimary;
            if (this.getDriveableType().secondaryDoor) {
                this.recoilTimer = this.getDriveableType().shootDelaySecondary + 20.0f;
            }
            if (this.getDriveableType().primaryDoor) {
                this.recoilTimer = this.getDriveableType().shootDelayPrimary + 20.0f;
            }
            this.planeRecoil += type.projectileMass * type.muzzleVelocity;
        }
    }

    public void setRecoilHeightPrimary() {
        this.primaryRecoilHeight = this.getDriveableType().primaryRecoilHeight;
    }

    public void setRecoilHeightSecondary() {
        this.secondaryRecoilHeight = this.getDriveableType().secondaryRecoilHeight;
    }

    public void triggerSeatKickEmergencyReset(EntityPlayerMP player) {
        if (player == null) {
            this.clearSeatKickEmergency();
            return;
        }
        this.seatKickEmergencyMode = 3;
        player.func_145747_a((IChatComponent)new ChatComponentText("Seatkick glitch tried to attack " + player.getDisplayName() + "!"));
        player.func_145747_a((IChatComponent)new ChatComponentText("Seatkick reset TM will try to refund the vehicle and bring you back to where you first entered it!"));
        FlansMod.log("SEATKICK EMERGENCY MODE 3. Resetting driveable. player=" + player.func_70005_c_() + " driveable=" + this.func_145782_y() + " type=" + this.getDriveableType().shortName);
        if (this instanceof EntityPlane) {
            ((EntityPlane)this).reset((EntityPlayer)player);
        } else if (this instanceof EntityVehicle) {
            ((EntityVehicle)this).reset((EntityPlayer)player);
        }
        if (PlayerHandler.getPlayerData((EntityPlayer)player) != null) {
            player.field_71135_a.func_147364_a((double)PlayerHandler.getPlayerData((EntityPlayer)player).originX + 0.5, (double)PlayerHandler.getPlayerData((EntityPlayer)player).originY + 1.0, (double)PlayerHandler.getPlayerData((EntityPlayer)player).originZ + 0.5, player.field_70177_z, player.field_70125_A);
        }
        player.func_145747_a((IChatComponent)new ChatComponentText("Potion Effects will help you survive if teleport drops you from too high!"));
        player.func_145747_a((IChatComponent)new ChatComponentText("However, you are also blinded and slowed so you cant abuse this in combat!"));
        this.clearSeatKickEmergencyAll();
    }

    public void handleSeatKickEmergency() {
        if (this.seatKickEmergencyMode != 2) {
            return;
        }
        ++this.seatKickEmergencyTicks;
        if (this.seatKickEmergencyPlayer == null || this.seatKickEmergencyPlayer.length() == 0) {
            this.clearSeatKickEmergency();
            return;
        }
        EntityPlayerMP player = null;
        for (Object obj : this.field_70170_p.field_73010_i) {
            EntityPlayerMP candidate;
            if (!(obj instanceof EntityPlayerMP) || !(candidate = (EntityPlayerMP)obj).func_70005_c_().equals(this.seatKickEmergencyPlayer)) continue;
            player = candidate;
            break;
        }
        if (player == null) {
            this.clearSeatKickEmergency();
            return;
        }
        if (this.field_70128_L || this.legitimateDeathInProgress) {
            this.clearSeatKickEmergency();
            return;
        }
        if (!(player.field_70154_o instanceof EntitySeat)) {
            this.clearSeatKickEmergency();
            return;
        }
        EntitySeat seat = (EntitySeat)player.field_70154_o;
        if (seat.driveable != this || seat.field_70153_n != player) {
            this.clearSeatKickEmergency();
            return;
        }
        if (this.seatKickEmergencyTicks > 80 || this.seatKickEmergencyAttempts >= 6) {
            this.triggerSeatKickEmergencyReset(player);
            return;
        }
        if (this.seatKickEmergencyTicks % 10 == 0) {
            ++this.seatKickEmergencyAttempts;
            FlansMod.log("SERVER retrying force seat mount. attempt=" + this.seatKickEmergencyAttempts + " player=" + player.func_70005_c_() + " seat=" + seat.func_145782_y() + " driveable=" + this.func_145782_y());
            FlansMod.getPacketHandler().sendTo(new PacketForceSeatMount(seat.func_145782_y(), this.func_145782_y()), player);
        }
    }

    public void clearSeatKickEmergency() {
        this.seatKickEmergencyMode = 0;
        this.seatKickEmergencyTicks = 0;
        this.seatKickEmergencyAttempts = 0;
        this.seatKickEmergencyPlayer = "";
        this.seatKickEmergencySeatId = -1;
        this.seatKickEmergencyStarted = 0L;
    }

    public void clearSeatKickEmergencyAll() {
        this.clearSeatKickEmergency();
        this.seatKickConfirmedEvents = 0;
        this.seatKickFirstConfirmedTime = 0L;
    }
}

