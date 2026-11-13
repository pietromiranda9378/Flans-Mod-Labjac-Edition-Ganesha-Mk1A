/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.material.Material
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import com.flansmod.api.IExplodeable;
import com.flansmod.client.CustomSoundLoop;
import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.AnimTankTrack;
import com.flansmod.client.model.AnimTrackLink;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveableData;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityWheel;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.driveables.ShootPoint;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.entity.EntityFlansBot;
import com.flansmod.common.entity.ItemFlansBot;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketCurrentMissile;
import com.flansmod.common.network.PacketDriveableDamage;
import com.flansmod.common.network.PacketDriveableKey;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketVehicleControl;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.tools.ItemTool;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.hfr.faction.Factions;
import com.hfr.faction.IFaction;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityVehicle
extends EntityDriveable
implements IExplodeable {
    public int shellDelay;
    public int gunDelay;
    public int soundPosition;
    public int idlePosition;
    public float wheelsYaw;
    private int ticksSinceUsed = 0;
    public boolean varDoor;
    public boolean combatRadar = false;
    public float wheelsAngle;
    public float wheelsAngleLeft;
    public float wheelsAngleRight;
    public int toggleTimer = 0;
    public boolean pupperino = false;
    private int testerino = 0;
    public int totalCrewInfo;
    public int exitTimer = 40;
    public Entity target = null;
    public float aimYaw = 0.0f;
    public float aimPitch = 0.0f;
    public float yaw = 0.0f;
    public float pitch = 0.0f;
    public float roll = 0.0f;
    public float yawSpeed = 0.0f;
    public boolean leftTurnHeld = false;
    public boolean rightTurnHeld = false;
    public boolean allWheelsOnGround;
    public boolean tooDeep = false;
    public int dynamicScale = 100;
    public String evolution = "null";
    boolean lockTurretForward = false;
    public Vector3f doorPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f doorRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Pos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f door2Rot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevDoorPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevDoorRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevDoor2Pos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f prevDoor2Rot = new Vector3f(0.0f, 0.0f, 0.0f);
    public int yawDelay = 0;
    public int pitchDelay = 0;
    public boolean turretYawing;
    public boolean turretPitching;
    public boolean deployedSmoke = false;
    private int passiveAPSResponseCooldown;
    public boolean repairing = false;
    public AnimTankTrack rightTrack;
    public AnimTankTrack leftTrack;
    public AnimTrackLink[] trackLinksLeft = new AnimTrackLink[0];
    public AnimTrackLink[] trackLinksRight = new AnimTrackLink[0];
    public boolean radarVisible;
    public boolean hasRadar;
    public boolean digitalRadar = false;
    public float radarRange;
    public int radarPositionOffset;
    public int radarRefreshDelay;
    public int slbmFlightType;
    public int slbmDelay;
    public int slbmRange;
    public int slbmStrength;
    public int slbmWarheadType;
    double jolt = 0.0;
    int delay = 0;
    double timer = 0.0;
    int cringe = 0;
    private boolean ammoRackDriverKilled = false;
    private static final float AMMO_RACK_COOKOFF_TIME_MULTIPLIER = 2.0f;
    private int deathTimer = 0;
    private float radarDetectionRangeMultiplier = 1.0f;
    private float terrainFactor = 1.0f;
    public boolean alwaysShowTurret = false;

    private void sendAmmoRackCookoffParticle(String particle, double y, float motionX, float motionY, float motionZ) {
        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle(particle, this.field_70165_t, y, this.field_70161_v, motionX, motionY, motionZ), this.field_70165_t, y, this.field_70161_v, 512.0f, this.field_71093_bK);
    }

    private void spawnFancyAmmoRackCookoff(boolean hullCookoff) {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        for (int particleIndex = 0; particleIndex < 95; ++particleIndex) {
            float spread = this.field_70146_Z.nextFloat();
            int quadrant = Math.min(3, (int)(spread * 4.0f));
            float signX = quadrant >= 2 ? -1.0f : 1.0f;
            float signZ = quadrant == 1 || quadrant == 2 ? -1.0f : 1.0f;
            double particleY = this.field_70163_u + 2.0 + (double)quadrant * 0.1;
            float flameHorizontal = quadrant == 1 ? 0.35f : (quadrant == 3 ? 0.55f : 0.45f);
            this.sendAmmoRackCookoffParticle("flame", particleY, this.field_70146_Z.nextFloat() * spread * flameHorizontal * signX, this.field_70146_Z.nextFloat() * spread * 3.5f, this.field_70146_Z.nextFloat() * spread * flameHorizontal * signZ);
            if (hullCookoff && quadrant == 0) {
                this.sendAmmoRackCookoffParticle("lava", this.field_70163_u + 2.9, this.field_70146_Z.nextFloat() * spread * 10.95f, this.field_70146_Z.nextFloat() * spread * 5.5f, this.field_70146_Z.nextFloat() * spread * 10.95f);
            }
            float smokeHorizontal = quadrant == 0 || quadrant == 3 ? 0.75f : (quadrant == 1 ? 0.85f : 0.65f);
            float smokeVertical = 2.9f + (float)quadrant * 0.1f;
            String smokeParticle = quadrant == 1 ? "smoke" : "largesmoke";
            this.sendAmmoRackCookoffParticle(smokeParticle, particleY, this.field_70146_Z.nextFloat() * spread * smokeHorizontal * signX, this.field_70146_Z.nextFloat() * spread * smokeVertical, this.field_70146_Z.nextFloat() * spread * smokeHorizontal * signZ);
            float flareHorizontal = quadrant == 0 ? 0.35f : (quadrant == 1 || quadrant == 3 ? 0.45f : 0.55f);
            float flareVertical = 4.5f + (float)quadrant * 0.1f;
            this.sendAmmoRackCookoffParticle("flansmod.flare", particleY, this.field_70146_Z.nextFloat() * spread * flareHorizontal * signX, this.field_70146_Z.nextFloat() * spread * flareVertical, this.field_70146_Z.nextFloat() * spread * flareHorizontal * signZ);
        }
    }

    private int getAmmoRackCookoffDamage(int maxHealth) {
        float cookTime = Math.max(0.25f, this.getVehicleType().WeakspotCookTime);
        return Math.max(1, (int)Math.ceil((float)maxHealth / (4.0f * cookTime * 2.0f)));
    }

    private void killDriverForAmmoRack() {
        if (!this.ammoRackDriverKilled && this.killDriverFromAmmoRack()) {
            this.ammoRackDriverKilled = true;
        }
    }

    public EntityVehicle(World world) {
        super(world);
        this.field_70138_W = 1.5f;
    }

    public EntityVehicle(World world, double x, double y, double z, VehicleType type, DriveableData data) {
        super(world, type, data);
        this.field_70138_W = type.wheelStepHeight;
        this.func_70107_b(x, y, z);
        this.initType(type, false);
    }

    public EntityVehicle(World world, double x, double y, double z, float yaw, VehicleType type, DriveableData data) {
        super(world, type, data);
        this.field_70138_W = type.wheelStepHeight;
        this.func_70107_b(x, y, z);
        this.rotateYaw(yaw);
        this.initType(type, false);
    }

    public EntityVehicle(World world, double x, double y, double z, EntityPlayer placer, VehicleType type, DriveableData data) {
        super(world, type, data);
        this.field_70138_W = type.wheelStepHeight;
        this.func_70107_b(x, y, z);
        if (placer != null) {
            this.rotateYaw(placer.field_70177_z + 90.0f);
        }
        this.initType(type, false);
    }

    public EntityVehicle setOwner(IFaction to) {
        this.owner = to;
        return this;
    }

    public void setupTracks(DriveableType type) {
        if (!this.field_70170_p.field_72995_K) {
            return;
        }
        this.rightTrack = new AnimTankTrack(type.rightTrackPoints, type.trackLinkLength);
        this.leftTrack = new AnimTankTrack(type.leftTrackPoints, type.trackLinkLength);
        int numLinks = Math.round(this.rightTrack.getTrackLength() / type.trackLinkLength);
        this.trackLinksLeft = new AnimTrackLink[numLinks];
        this.trackLinksRight = new AnimTrackLink[numLinks];
        for (int i = 0; i < numLinks; ++i) {
            float progress = 0.01f + type.trackLinkLength * (float)i;
            int trackPart = this.leftTrack.getTrackPart(progress);
            this.trackLinksLeft[i] = new AnimTrackLink(progress);
            this.trackLinksRight[i] = new AnimTrackLink(progress);
            this.trackLinksLeft[i].position = this.leftTrack.getPositionOnTrack(progress);
            this.trackLinksRight[i].position = this.rightTrack.getPositionOnTrack(progress);
            this.trackLinksLeft[i].rot = new RotatedAxes(0.0f, 0.0f, this.rotateTowards(this.leftTrack.points.get(trackPart == 0 ? this.leftTrack.points.size() - 1 : trackPart - 1), this.trackLinksLeft[i].position));
            this.trackLinksRight[i].rot = new RotatedAxes(0.0f, 0.0f, this.rotateTowards(this.rightTrack.points.get(trackPart == 0 ? this.rightTrack.points.size() - 1 : trackPart - 1), this.trackLinksRight[i].position));
            this.trackLinksLeft[i].zRot = this.rotateTowards(this.leftTrack.points.get(trackPart == 0 ? this.leftTrack.points.size() - 1 : trackPart - 1), this.trackLinksLeft[i].position);
            this.trackLinksRight[i].zRot = this.rotateTowards(this.rightTrack.points.get(trackPart == 0 ? this.rightTrack.points.size() - 1 : trackPart - 1), this.trackLinksRight[i].position);
        }
    }

    @Override
    protected void initType(DriveableType type, boolean clientSide) {
        this.radarVisible = type.radarVisible;
        this.hasRadar = type.hasRadar;
        this.radarRange = type.radarRange;
        this.radarPositionOffset = type.radarPositionOffset;
        this.radarRefreshDelay = type.radarRefreshDelay;
        this.slbmFlightType = type.slbmFlightType;
        this.slbmDelay = type.slbmDelay;
        this.slbmRange = type.slbmRange;
        this.slbmStrength = type.slbmStrength;
        this.slbmWarheadType = type.slbmWarheadType;
        this.digitalRadar = type.digitalRadar;
        this.radarDetectionRangeMultiplier = type.radarDetectionRangeMultiplier;
        super.initType(type, clientSide);
        this.setupTracks(type);
        this.field_70138_W = type.wheelStepHeight;
        this.alwaysShowTurret = type.alwaysShowTurret;
    }

    @Override
    public void readSpawnData(ByteBuf data) {
        super.readSpawnData(data);
    }

    @Override
    protected void func_70014_b(NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74757_a("VarDoor", this.varDoor);
    }

    @Override
    protected void func_70037_a(NBTTagCompound tag) {
        super.func_70037_a(tag);
        this.varDoor = tag.func_74767_n("VarDoor");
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
    }

    @Override
    public void setPositionRotationAndMotion(double x, double y, double z, float yaw, float pitch, float roll, double motX, double motY, double motZ, float velYaw, float velPitch, float velRoll, float throt, float steeringYaw, float throtPP) {
        super.setPositionRotationAndMotion(x, y, z, yaw, pitch, roll, motX, motY, motZ, velYaw, velPitch, velRoll, throt, steeringYaw, throtPP);
        this.wheelsYaw = steeringYaw;
    }

    public boolean func_130002_c(EntityPlayer entityplayer) {
        if (this.field_70128_L) {
            return false;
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
        if (currentItem != null && currentItem.func_77973_b() instanceof ItemGun && ((ItemGun)currentItem.func_77973_b()).type.shootMelee) {
            return true;
        }
        VehicleType type = this.getVehicleType();
        if (type.numPassengers > 0 && this.isSeatOccupied(1) && this.isSeatEmpty(0)) {
            return true;
        }
        for (int i = 0; i <= type.numPassengers; ++i) {
            if (!this.hasSeat(i) || !this.seats[i].func_130002_c(entityplayer)) continue;
            if (i == 0) {
                this.shellDelay = type.vehicleShellDelay;
                FlansMod.proxy.doTutorialStuff(entityplayer, this);
            }
            return true;
        }
        return false;
    }

    private boolean hasSeat(int seatID) {
        return this.seats != null && seatID >= 0 && seatID < this.seats.length && this.seats[seatID] != null;
    }

    private boolean isSeatEmpty(int seatID) {
        return this.hasSeat(seatID) && this.seats[seatID].field_70153_n == null;
    }

    private boolean isSeatOccupied(int seatID) {
        return this.hasSeat(seatID) && this.seats[seatID].field_70153_n != null;
    }

    @Override
    public boolean pressKey(int key, EntityPlayer player) {
        VehicleType type = this.getVehicleType();
        if (key == 36 && System.currentTimeMillis() - this.lastshellswitchedat > 500L && this.seats != null && this.seats[0] != null) {
            this.lastshellswitchedat = System.currentTimeMillis();
            FlansMod.getPacketHandler().sendToServer(new PacketCurrentMissile(this.func_145782_y(), this.driveableData.func_70301_a(1)));
        }
        float engineHealth = (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).health / (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).maxHealth * 1.0f;
        if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).maxHealth == 0) {
            engineHealth = 1.0f;
        }
        float steeringHealth = (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.steering)).health / (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.steering)).maxHealth * 1.0f;
        if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.steering)).maxHealth == 0) {
            steeringHealth = 1.0f;
        }
        float buoyancy = (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).health / (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).maxHealth * 1.0f;
        if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.steering)).maxHealth == 0) {
            buoyancy = 1.0f;
        }
        if (this.field_70170_p.field_72995_K && (key == 6 || key == 9)) {
            FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
            return true;
        }
        switch (key) {
            case 0: {
                if ((type.epicShip || type.canDive || type.airship) && this.throttle <= 1.0f || !type.floatOnWater && this.field_70170_p.func_72953_d(this.field_70121_D) && (double)this.throttle <= 0.1) {
                    this.throttle += type.accelModifier * 0.01f;
                } else if (!type.marioKart && (!type.floatOnWater && !this.field_70170_p.func_72953_d(this.field_70121_D) && this.throttle < 1.0f && !type.epicShip || type.floatOnWater && this.throttle < 1.0f && !type.epicShip)) {
                    this.throttle += type.accelModifier * 0.1f;
                } else if (type.marioKart && (!type.floatOnWater && !this.field_70170_p.func_72953_d(this.field_70121_D) && (double)this.throttlePeepee < 1.5 && !type.epicShip || type.floatOnWater && (double)this.throttlePeepee < 1.5 && !type.epicShip)) {
                    this.throttlePeepee += 0.5f;
                } else if (type.floatOnWater || type.epicShip) {
                    this.throttle += type.accelModifier * 0.01f;
                }
                if (this.throttle > 1.0f * engineHealth) {
                    this.throttle = 1.0f * engineHealth;
                }
                if (this.throttle > 1.0f * steeringHealth) {
                    this.throttle = 1.0f * steeringHealth;
                }
                if (this.throttle > 1.0f * buoyancy) {
                    this.throttle = 1.0f * buoyancy;
                }
                return true;
            }
            case 1: {
                if (type.epicShip || type.canDive || type.airship) {
                    this.throttle -= 2.0f * (type.decelModifier * 0.01f);
                } else if (!(type.marioKart || type.floatOnWater || this.field_70170_p.func_72953_d(this.field_70121_D))) {
                    this.throttle -= type.decelModifier * 0.1f;
                } else if (type.marioKart && (!type.floatOnWater && !this.field_70170_p.func_72953_d(this.field_70121_D) && (double)this.throttlePeepee > -1.5 && !type.epicShip || type.floatOnWater && (double)this.throttlePeepee > -1.5 && !type.epicShip)) {
                    this.throttlePeepee -= 0.5f;
                } else {
                    this.throttle -= type.decelModifier * 0.005f;
                }
                if (this.throttle < -1.0f * engineHealth) {
                    this.throttle = -1.0f * engineHealth;
                }
                if (this.throttle < -1.0f * steeringHealth) {
                    this.throttle = -1.0f * steeringHealth;
                }
                if (this.throttle < -1.0f * buoyancy) {
                    this.throttle = -1.0f * buoyancy;
                }
                if (this.throttle < 0.0f && type.maxNegativeThrottle == 0.0f) {
                    this.throttle = 0.0f;
                }
                return true;
            }
            case 2: {
                if (this.throttle < 0.3f) {
                    this.throttle += type.clutchBrake;
                }
                this.wheelsYaw -= 1.0f * steeringHealth;
                this.leftTurnHeld = true;
                return true;
            }
            case 3: {
                if (this.throttle < 0.3f) {
                    this.throttle += type.clutchBrake;
                }
                this.wheelsYaw += 1.0f * steeringHealth;
                this.rightTurnHeld = true;
                return true;
            }
            case 4: {
                if (this.getVehicleType().canDive && this.oxygenMeter > 0.1f || this.getVehicleType().airship) {
                    this.divingFactor *= 0.7f / (type.brakeModifier + 0.01f);
                }
                if (this.getVehicleType().canDive && this.oxygenMeter < 0.1f) {
                    this.divingFactor += 0.01f;
                    if (this.divingFactor > 1.0f) {
                        this.divingFactor = 1.0f;
                    }
                }
                this.throttle *= 0.91f / (type.brakeModifier + 0.01f);
                if (type.epicShip) {
                    this.throttle *= 0.93f / (type.brakeModifier + 0.01f);
                }
                if (this.throttle > type.boostLimit) {
                    this.throttle = 0.0f;
                }
                return true;
            }
            case 5: {
                if (this.driveableData.scopeTimer <= 0 && type.hasScope) {
                    this.aiming = !this.aiming;
                    this.thermalScoping = this.aiming ? type.isThermalGunsight(this.currentGunsight) : false;
                    this.driveableData.scopeTimer = 10;
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "tankSight", false);
                }
                return true;
            }
            case 6: {
                if (!this.aiming) {
                    --this.exitTimer;
                    --this.exitTimer;
                    return true;
                }
            }
            case 7: {
                if (this.field_70170_p.field_72995_K) {
                    FlansMod.proxy.openDriveableMenu((EntityPlayer)this.seats[0].field_70153_n, this.field_70170_p, this);
                }
                return true;
            }
            case 8: {
                this.func_70078_a(null);
                return true;
            }
            case 19: {
                if (PlayerHandler.getPlayerData(player) != null && this.nintendoSwitchLite <= 0 && type.numPassengers > 0 && this.isSeatEmpty(1)) {
                    this.nintendoSwitchLite = 10;
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 21: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 1 && this.isSeatEmpty(1) && this.isSeatEmpty(2)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 22: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 2 && this.isSeatEmpty(1) && this.isSeatEmpty(3)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 23: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 3 && this.isSeatEmpty(1) && this.isSeatEmpty(4)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 24: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 4 && this.isSeatEmpty(1) && this.isSeatEmpty(5)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 25: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 5 && this.isSeatEmpty(1) && this.isSeatEmpty(6)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 26: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 6 && this.isSeatEmpty(1) && this.isSeatEmpty(7)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 27: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 7 && this.isSeatEmpty(1) && this.isSeatEmpty(8)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 28: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 8 && this.isSeatEmpty(1) && this.isSeatEmpty(9)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 29: {
                if (PlayerHandler.getPlayerData(player) != null && type.numPassengers > 9 && this.isSeatEmpty(1) && this.isSeatEmpty(10)) {
                    player.func_70078_a((Entity)this.seats[1]);
                }
                return true;
            }
            case 30: {
                return true;
            }
            case 32: {
                if (this.driveableData.thermalTimer <= 0 && (type.thermalSight || type.getGunsightCount() > 1)) {
                    if (type.getGunsightCount() > 1) {
                        this.currentGunsight = (this.currentGunsight + 1) % type.getGunsightCount();
                        this.thermalScoping = this.aiming && type.isThermalGunsight(this.currentGunsight);
                    } else {
                        this.thermalScoping = !this.thermalScoping;
                    }
                    this.driveableData.thermalTimer = 10;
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
            case 35: {
                if (this.toggleTimer <= 0 && type.hasRadar) {
                    this.activeRadar = !this.activeRadar;
                    this.toggleTimer = 10;
                    player.func_145747_a((IChatComponent)new ChatComponentText("Radar Mode : " + (this.activeRadar ? "active" : "passive")));
                }
                return true;
            }
            case 9: {
                double checkCarrierRange = 20.0;
                List carrier = this.field_70170_p.func_72872_a(EntitySeat.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - checkCarrierRange), (double)(this.field_70163_u - checkCarrierRange), (double)(this.field_70161_v - checkCarrierRange), (double)(this.field_70165_t + checkCarrierRange), (double)(this.field_70163_u + checkCarrierRange), (double)(this.field_70161_v + checkCarrierRange)));
                if (type.canDabOnEntity) {
                    if (this.field_70153_n != null && this.field_70153_n instanceof EntityVehicle && !(this.field_70153_n instanceof EntityPlayer)) {
                        this.field_70153_n.func_70078_a(null);
                        return true;
                    }
                    for (Object obj : carrier) {
                        EntitySeat carrierSpot = (EntitySeat)obj;
                        if (carrierSpot.field_70153_n != null || !carrierSpot.seatInfo.parkingSpot) continue;
                        this.func_70078_a(carrierSpot);
                    }
                }
                return true;
            }
            case 10: {
                if (!type.canDive || !type.airship) {
                    FlansMod.proxy.changeControlMode((EntityPlayer)this.seats[0].field_70153_n);
                    this.seats[0].targetYaw = this.seats[0].looking.getYaw();
                    this.seats[0].targetPitch = this.seats[0].looking.getPitch();
                }
                if (this.getVehicleType().canDive || this.getVehicleType().airship) {
                    this.divingFactor += 0.02f;
                }
                if (this.divingFactor > 1.0f) {
                    this.divingFactor = 1.0f;
                }
                return true;
            }
            case 11: {
                if (this.deployingTroops < 20 && type.mobileInfantry) {
                    this.deployingTroops += 2;
                }
                return true;
            }
            case 12: {
                if (type.mobileInfantry && this.suckingTroops < 20) {
                    this.suckingTroops += 2;
                }
                return true;
            }
            case 13: {
                if ((type.walterGunRange || type.walterMortar || type.gunRange) && this.seats[0].targetPitch < -this.seats[0].seatInfo.minPitch) {
                    this.seats[0].targetPitch += 0.1f;
                }
                return true;
            }
            case 14: {
                if (this.toggleTimer <= 0) {
                    boolean bl = this.varDoor = !this.varDoor;
                    if (type.hasDoor) {
                        player.func_145747_a((IChatComponent)new ChatComponentText("Doors " + (this.varDoor ? "open" : "closed")));
                    }
                    this.toggleTimer = 10;
                    FlansMod.getPacketHandler().sendToServer(new PacketVehicleControl(this));
                }
                if (this.toggleTimer <= 0) {
                    boolean bl = this.combatRadar = !this.combatRadar;
                    if (type.hasRadar) {
                        player.func_145747_a((IChatComponent)new ChatComponentText("Radar set to " + (this.combatRadar ? "combat range" : "long range")));
                    }
                    this.toggleTimer = 10;
                }
                return true;
            }
            case 15: {
                if ((type.walterGunRange || type.walterMortar || type.gunRange) && this.seats[0].targetPitch > -this.seats[0].seatInfo.maxPitch) {
                    this.seats[0].targetPitch -= 0.1f;
                }
                if (this.getVehicleType().canDive && this.oxygenMeter > 0.1f || this.getVehicleType().airship) {
                    this.divingFactor -= 0.02f;
                }
                if (this.divingFactor < -1.0f) {
                    this.divingFactor = -1.0f;
                }
                if (this.getVehicleType().canDive && this.oxygenMeter < 0.1f) {
                    this.divingFactor += 0.02f;
                    if (this.divingFactor > 1.0f) {
                        this.divingFactor = 1.0f;
                    }
                }
                return true;
            }
            case 16: {
                break;
            }
            case 17: {
                break;
            }
            case 18: {
                if (!type.hasFlare || this.ticksFlareUsing > 0 || this.flareDelay > 0 || type.autoSmoke) break;
                this.ticksFlareUsing = type.timeFlareUsing * 20;
                this.flareDelay = type.flareDelay;
                if (!type.epicShip) {
                    this.dischargeSmoke();
                }
                if (this.field_70170_p.field_72995_K) {
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
                } else {
                    this.dischargeSmoke();
                    if (!type.flareSound.isEmpty()) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.flareSound, false);
                        if (type.distantFlareSound != null) {
                            FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.distantFlareSound, type.distantFlareSoundRange), this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0f, type.distantFlareSoundRange, this.field_71093_bK);
                        }
                    }
                }
                return true;
            }
            case 34: {
                if (!type.canRepair || this.ticksRepairing > 0 || !((double)this.throttle <= 0.05) || type.epicShip) break;
                this.ticksRepairing = type.ticksRepairing;
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "Repair", false);
                if (this.field_70170_p.field_72995_K) {
                    FlansMod.getPacketHandler().sendToServer(new PacketDriveableKey(key));
                } else if (!type.flareSound.isEmpty()) {
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.flareSound, false);
                }
                return true;
            }
            case 37: {
                this.pitchSignal += 1.0f;
                break;
            }
            case 38: {
                this.pitchSignal -= 1.0f;
                break;
            }
            case 39: {
                this.yawSignal += 1.0f;
                break;
            }
            case 40: {
                this.yawSignal -= 1.0f;
            }
        }
        return false;
    }

    @Override
    public Vector3f getLookVector(ShootPoint dp) {
        return this.rotate(this.seats[0].looking.getXAxis());
    }

    @SideOnly(value=Side.CLIENT)
    public void updateEngineLoopClient(VehicleType type) {
        boolean active;
        float throttle = this.throttle;
        float turn = this.wheelsYaw;
        boolean hasFuel = this.hasEnoughFuel();
        CustomSoundLoop css = CustomSoundLoop.get();
        String engineSnd = type.engineSound;
        float engineRange = type.engineSoundRange;
        String tracksSnd = type.tracksSound;
        float tracksRange = type.tracksSoundRange;
        boolean bl = active = Math.abs(throttle) > 0.01f || Math.abs(turn) > 1.0f && type.tank;
        if (type.engineSound != null) {
            if (active) {
                if (!css.isPlaying(this, engineSnd)) {
                    css.startLoopingSound(this, engineSnd, engineRange);
                }
            } else if (css.isPlaying(this, engineSnd)) {
                css.stopLoopingSound(this);
            }
            if (type.tank && type.tracksSound != null) {
                if (active) {
                    if (!css.isPlaying(this, tracksSnd)) {
                        css.startLoopingSound(this, tracksSnd, tracksRange);
                    }
                } else if (css.isPlaying(this, tracksSnd)) {
                    css.stopLoopingSound(this);
                }
            }
        }
    }

    @Override
    public void func_70071_h_() {
        double bkPrevPosY = this.field_70167_r;
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K && !FlansMod.clientFancyTrackAnimationFrozen) {
            this.animateFancyTracks();
        }
        if (this.field_70170_p.field_72995_K) {
            VehicleType type = this.getVehicleType();
            if (!type.legacyEngineSounds) {
                this.updateEngineLoopClient(type);
            }
            for (Entity e : this.findEntitiesWithinbounds()) {
                if (e == this) continue;
                this.moveRiders(e);
            }
        }
        if (this.Evolving) {
            if (this.dynamicScale > 1) {
                --this.dynamicScale;
            }
            if (this.dynamicScale > 5) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("enchantmenttable", this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, (float)Math.random(), (float)Math.random(), -((float)Math.random())), this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, 88.0f, this.field_70170_p.field_73011_w.field_76574_g);
            }
            if (this.dynamicScale <= 1) {
                this.evolution(this.evolution);
            }
        }
        if (this.dynamicScale > 100) {
            this.dynamicScale = 100;
        }
        if (Math.abs(this.pitchSignal) > 0.0f) {
            this.pitchSignal *= 0.8f;
        }
        if (Math.abs(this.pitchSignal) > 0.0f && Math.abs(this.pitchSignal) < 0.5f) {
            this.pitchSignal = 0.0f;
        }
        if (this.pitchSignal > 9.0f) {
            this.pitchSignal = 9.0f;
        }
        if (this.pitchSignal < -9.0f) {
            this.pitchSignal = -9.0f;
        }
        if (Math.abs(this.yawSignal) > 0.0f) {
            this.yawSignal *= 0.8f;
        }
        if (Math.abs(this.yawSignal) > 0.0f && Math.abs(this.yawSignal) < 0.5f) {
            this.yawSignal = 0.0f;
        }
        if (this.yawSignal > 9.0f) {
            this.yawSignal = 9.0f;
        }
        if (this.yawSignal < -9.0f) {
            this.yawSignal = -9.0f;
        }
        if (this.field_70173_aa == 5) {
            this.driveableData.seatBelt = "null";
        }
        if (this.field_70173_aa == 19 && (this.getDriveableData().seatBelt == null || this.getDriveableData().seatBelt.length() == 0)) {
            this.getDriveableData().seatBelt = "null";
        }
        if (this.field_70173_aa > 20 && this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer) {
            EntityPlayer Master = (EntityPlayer)this.seats[0].field_70153_n;
            this.getDriveableData().seatBelt = Master.getDisplayName();
        }
        boolean isDivisibleBy10 = this.field_70173_aa % 5 == 0;
        VehicleType type = this.getVehicleType();
        DriveableData data = this.getDriveableData();
        if (type == null) {
            FlansMod.log("Vehicle type null. Not ticking vehicle");
            return;
        }
        if ((double)this.throttle > 0.7 && this.getDriveableType().needsThrottle && this.leftMouseHeld && this.ramDelay <= 0) {
            this.ramDelay = 20;
        }
        if (this.deployingTroops > 0) {
            --this.deployingTroops;
        }
        if (this.suckingTroops > 0) {
            --this.suckingTroops;
        }
        if (this.suckingTroops > 2 || this.deployingTroops > 2) {
            this.varDoor = true;
        }
        if (this.suckingTroops == 1 || this.deployingTroops == 1) {
            this.varDoor = false;
        }
        if (this.deployingTroops > 1 && type.mobileInfantry && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).crew > 0 && !this.getDriveableData().seatBelt.equals("null") && this.field_70170_p.func_72924_a(this.getDriveableData().seatBelt) != null) {
            EntityPlayer Master = this.field_70170_p.func_72924_a(this.getDriveableData().seatBelt);
            PlayerData MasterData = PlayerHandler.getPlayerData(Master);
            EntityFlansBot sneed = null;
            ItemStack dudeStack = null;
            dudeStack = InfoType.getRecipeElement(type.troopType, 1);
            Item dude = null;
            if (dudeStack != null) {
                dude = dudeStack.func_77973_b();
            }
            Vector3f pos = new Vector3f(0.0f, 0.0f, 0.0f);
            Vector3f localPosition = new Vector3f(type.DeploymentPointX, type.DeploymentPointY, type.DeploymentPointZ);
            pos = this.axes.findLocalVectorGlobally(localPosition);
            if (dude != null) {
                sneed = new EntityFlansBot(this.field_70170_p, ((ItemFlansBot)dude).type, this.field_70165_t + (double)pos.x, this.field_70163_u + (double)pos.y, this.field_70161_v + (double)pos.z, Master);
            }
            if (sneed != null && MasterData != null && this.toggleTimer == 0 && MasterData.activeTroops < 10) {
                if (!this.field_70170_p.field_72995_K) {
                    this.field_70170_p.func_72838_d(sneed);
                }
                --this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).crew;
                ++MasterData.activeTroops;
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0, this.field_71093_bK, type.deployTroopSound, false);
                this.toggleTimer += 5;
            } else if (MasterData.activeTroops >= 10) {
                Master.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.YELLOW.toString() + "Too many active troops!"));
            }
        }
        if (this.suckingTroops > 1 && type.mobileInfantry) {
            double checkTroopRange = 4.0;
            List troops = null;
            Vector3f pos = new Vector3f(0.0f, 0.0f, 0.0f);
            Vector3f localPosition = new Vector3f(type.DeploymentPointX, type.DeploymentPointY, type.DeploymentPointZ);
            pos = this.axes.findLocalVectorGlobally(localPosition);
            troops = this.field_70170_p.func_72872_a(EntityFlansBot.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t + (double)pos.x - checkTroopRange), (double)(this.field_70163_u + (double)pos.y - checkTroopRange), (double)(this.field_70161_v + (double)pos.z - checkTroopRange), (double)(this.field_70165_t + (double)pos.x + checkTroopRange), (double)(this.field_70163_u + (double)pos.y + checkTroopRange), (double)(this.field_70161_v + (double)pos.z + checkTroopRange)));
            EntityPlayer Master = this.field_70170_p.func_72924_a(this.getDriveableData().seatBelt);
            PlayerData MasterData = PlayerHandler.getPlayerData(Master);
            for (Object obj : troops) {
                EntityFlansBot trooper = (EntityFlansBot)((Object)obj);
                System.out.println("fakeshortname: " + trooper.type.fakeShortName);
                System.out.println("vehicle troop type: " + this.getVehicleType().troopType);
                System.out.println("are they equal?: " + this.getVehicleType().troopType.equals(trooper.type.fakeShortName));
                if (this.toggleTimer != 0 || trooper.type == null || !this.getVehicleType().troopType.equals(trooper.type.fakeShortName) || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).crew >= this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).maxCrew) continue;
                trooper.func_70106_y();
                ++this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).crew;
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0, this.field_71093_bK, type.remountTroopSound, false);
                this.toggleTimer += 5;
                if (MasterData == null || MasterData.activeTroops <= 0) continue;
                --MasterData.activeTroops;
            }
        }
        if (!(type.marioKart || type.epicShip || type.canDive || type.airship)) {
            if (this.throttle > 0.0f) {
                this.throttle -= type.throttleDecay;
            } else if (this.throttle < 0.0f) {
                this.throttle += type.throttleDecay;
            }
            if (this.throttle < type.throttleDecay && this.throttle > -type.throttleDecay) {
                this.throttle = 0.0f;
            }
        }
        if (type.evilGolem) {
            if (this.target != null && (this.target.field_70128_L || this.target instanceof EntityVehicle && ((EntityVehicle)this.target).deathTimer > 30)) {
                this.target = null;
            }
            if (!(this.target != null && this.humanTarget != null || (float)this.field_70173_aa % 10.0f != 0.0f || this.field_70170_p.field_72995_K)) {
                this.target = this.getValidTarget();
                this.humanTarget = this.getValidHumanTarget();
            }
            if (this.target != null && this.humanTarget != null) {
                double dX = this.target.field_70165_t - this.field_70165_t;
                double dY = this.target.field_70163_u - (this.field_70163_u + 1.5);
                double dZ = this.target.field_70161_v - this.field_70161_v;
                double distanceToTarget = Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                double dY2 = this.target.field_70163_u - (this.field_70163_u + 2.0 - (double)(8 + type.evilGravity) * distanceToTarget / 230.0);
                if (distanceToTarget > (double)type.evilRange) {
                    this.target = null;
                    this.humanTarget = null;
                }
                this.aimYaw = 360.0f + (float)Math.atan2(dZ, dX) * 180.0f / 3.14159f - this.axes.getYaw();
                this.aimPitch = -((float)Math.atan2(dY2, Math.sqrt(dX * dX + dZ * dZ))) * 180.0f / 3.14159f;
                if (this.seats != null && this.tertiaryTimer < 4) {
                    this.tertiaryTimer += 2;
                }
            }
        }
        if (!type.epicShip && !type.canDive && !type.airship && type.marioKart) {
            if ((double)this.throttlePeepee >= 0.05) {
                if ((double)this.throttle < 0.2) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.15);
                } else if ((double)this.throttle >= 0.2 && (double)this.throttle < 0.4) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.05);
                } else if ((double)this.throttle >= 0.4 && (double)this.throttle < 0.6) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.015);
                } else if ((double)this.throttle >= 0.6 && (double)this.throttle < 0.85) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.005);
                } else if ((double)this.throttle >= 0.85 && this.throttle < 1.0f) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.001);
                }
            } else if ((double)this.throttlePeepee < 0.05 && (double)this.throttlePeepee > -0.05) {
                this.throttle *= 0.75f;
            } else if ((double)this.throttlePeepee <= -0.05) {
                if ((double)this.throttle > -0.2) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.1);
                } else if ((double)this.throttle <= -0.2 && (double)this.throttle > -0.4) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.05);
                } else if ((double)this.throttle <= -0.4 && (double)this.throttle > -0.6) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.02);
                } else if ((double)this.throttle <= -0.6 && (double)this.throttle > -0.85) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 0.0025);
                } else if ((double)this.throttle <= -0.85 && this.throttle > -1.0f) {
                    this.throttle = (float)((double)this.throttle + (double)this.throttlePeepee * 5.0E-4);
                }
            }
        }
        this.throttlePeepee *= 0.55f;
        if (this.nintendoSwitchLite > 0) {
            --this.nintendoSwitchLite;
            --this.nintendoSwitchLite;
        }
        boolean thePlayerIsDrivingThis = this.field_70170_p.field_72995_K && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayer && FlansMod.proxy.isThePlayer((EntityPlayer)this.seats[0].field_70153_n);
        ++this.ticksSinceUsed;
        if (!this.field_70170_p.field_72995_K && this.seats[0].field_70153_n != null) {
            this.ticksSinceUsed = 0;
        }
        if (!this.field_70170_p.field_72995_K && TeamsManager.vehicleLife > 0 && this.ticksSinceUsed > TeamsManager.vehicleLife * 20) {
            this.func_70106_y();
        }
        if (this.field_70170_p.field_72995_K && (this.varFlare || this.ticksFlareUsing > type.timeFlareUsing * 20 - 5) && this.field_70173_aa % 5 == 0) {
            if (!type.epicShip) {
                this.deployedSmoke = true;
            }
            if (type.epicShip) {
                this.repairing = true;
            }
        }
        if (this.field_70170_p.field_72995_K && this.ticksRepairing > type.ticksRepairing - 5 && this.field_70173_aa % 5 == 0) {
            this.repairing = true;
        }
        if (type.setPlayerInvisible && !this.field_70170_p.field_72995_K && this.seats[0].field_70153_n != null) {
            this.seats[0].field_70153_n.func_82142_c(true);
        }
        if (type.setPlayerInvisibleDoorOpen && !this.field_70170_p.field_72995_K && this.seats[0].field_70153_n != null && this.exitTimer == type.exitTimer) {
            if (this.varDoor) {
                this.seats[0].field_70153_n.func_82142_c(true);
            } else {
                this.seats[0].field_70153_n.func_82142_c(false);
            }
        }
        if (type.setPlayerInvisibleDoorClose && !this.field_70170_p.field_72995_K && this.seats[0].field_70153_n != null) {
            if (this.varDoor) {
                this.seats[0].field_70153_n.func_82142_c(false);
            } else {
                this.seats[0].field_70153_n.func_82142_c(true);
            }
        }
        if (this.ticksFlareUsing <= 0 || this.ticksRepairing <= 0) {
            this.deployedSmoke = false;
            this.repairing = false;
        }
        if (this.cringe < 5) {
            ++this.cringe;
        }
        if (this.cringe == 5) {
            this.cringe = 0;
        }
        Material mat = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u - 1, (int)this.field_70161_v).func_149688_o();
        if (!type.epicShip) {
            this.terrainFactor = mat == Material.field_151578_c || mat == Material.field_151577_b || mat == Material.field_151595_p || mat == Material.field_151597_y || mat == Material.field_151596_z || mat == Material.field_151584_j || mat == Material.field_151579_a ? type.terrainPenalty : 1.0f;
        }
        if (this.exitTimer < type.exitTimer) {
            ++this.exitTimer;
        }
        if (this.exitTimer > type.exitTimer) {
            this.exitTimer = type.exitTimer;
        }
        if (this.exitTimer < 0) {
            if (this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n != null) {
                this.seats[0].field_70153_n.func_70078_a(null);
            }
            this.exitTimer = type.exitTimer;
        }
        if (type.raceCar) {
            this.throttle = (float)((double)this.throttle * 0.9);
        }
        float floatiness = (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).health / (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.buoyancy)).maxHealth * 1.0f;
        DriveablePart bow = this.getDriveableData().parts.get((Object)EnumDriveablePart.bow);
        DriveablePart stern = this.getDriveableData().parts.get((Object)EnumDriveablePart.stern);
        DriveablePart leftShip = this.getDriveableData().parts.get((Object)EnumDriveablePart.left);
        DriveablePart right = this.getDriveableData().parts.get((Object)EnumDriveablePart.right);
        DriveablePart midsection = this.getDriveableData().parts.get((Object)EnumDriveablePart.midsection);
        if ((double)floatiness < 0.1 && (double)TeamsManager.seaLevel - this.field_70163_u > 1.0) {
            this.throttle = 0.0f;
        }
        if (!this.field_70170_p.field_72995_K && ((double)floatiness < 0.1 && (double)TeamsManager.seaLevel - this.field_70163_u > 14.0 || (double)TeamsManager.seaLevel - this.field_70163_u > 14.0 && bow.health <= 0 && bow.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 14.0 && stern.health <= 0 && stern.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 14.0 && leftShip.health <= 0 && leftShip.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 14.0 && right.health <= 0 && right.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 14.0 && midsection.health <= 0 && midsection.maxHealth > 0)) {
            this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u + 2.0, this.field_70161_v, 1.0f, false);
        }
        if (!this.field_70170_p.field_72995_K && ((double)floatiness < 0.1 && (double)TeamsManager.seaLevel - this.field_70163_u > 15.0 || (double)TeamsManager.seaLevel - this.field_70163_u > 15.0 && bow.health <= 0 && bow.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 15.0 && stern.health <= 0 && stern.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 15.0 && leftShip.health <= 0 && leftShip.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 15.0 && right.health <= 0 && right.maxHealth > 0 || (double)TeamsManager.seaLevel - this.field_70163_u > 15.0 && midsection.health <= 0 && midsection.maxHealth > 0)) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "shippuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
            if (type.nuclearDeath) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "nuclear"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 400.0f, this.field_71093_bK);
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
            this.func_70106_y();
        }
        if (bow.health <= 0 && bow.maxHealth > 0 || stern.health <= 0 && stern.maxHealth > 0 || leftShip.health <= 0 && leftShip.maxHealth > 0 || right.health <= 0 && right.maxHealth > 0 || midsection.health <= 0 && midsection.maxHealth > 0) {
            ++this.deathTimer;
        } else if (this.deathTimer > 0) {
            --this.deathTimer;
        }
        if (!this.field_70170_p.field_72995_K && (this.deathTimer > 1800 && bow.health <= 0 && bow.maxHealth > 0 || this.deathTimer > 1200 && stern.health <= 0 && stern.maxHealth > 0 || this.deathTimer > 1200 && leftShip.health <= 0 && leftShip.maxHealth > 0 || this.deathTimer > 1200 && right.health <= 0 && right.maxHealth > 0 || this.deathTimer > 1200 && midsection.health <= 0 && midsection.maxHealth > 0)) {
            if (type.nuclearDeath) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "nuclear"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 400.0f, this.field_71093_bK);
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
            this.func_70106_y();
        }
        this.totalCrewInfo = this.getDriveableData().totalCrew;
        if (!this.field_70170_p.field_72995_K && (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak)).health <= 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).health > 0 || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turretWeak2)).health <= 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).health > 0) && this.cringe == 4) {
            this.killDriverForAmmoRack();
            DriveablePart turretPart = this.getDriveableData().parts.get((Object)EnumDriveablePart.turret);
            boolean turretWasAlive = !turretPart.dead;
            turretPart.health = Math.max(0, turretPart.health - this.getAmmoRackCookoffDamage(turretPart.maxHealth));
            this.checkParts();
            if (turretWasAlive && turretPart.dead) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketDriveableDamage(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, 256.0f, this.field_71093_bK);
            }
            this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u + 3.0, this.field_70161_v, type.fancyAmmoRackCookoff ? 0.5f : 0.1f, false);
            if (type.fancyAmmoRackCookoff) {
                this.spawnFancyAmmoRackCookoff(false);
            } else {
                for (int smoke = 0; smoke < 10; ++smoke) {
                    float smokeRand = (float)Math.random();
                    if ((double)smokeRand < 0.25) {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                        continue;
                    }
                    if ((double)smokeRand > 0.25 && (double)smokeRand < 0.5) {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand, -((float)Math.random()) * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                        continue;
                    }
                    if ((double)smokeRand > 0.5 && (double)smokeRand < 0.75) {
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, -((float)Math.random()) * smokeRand, (float)Math.random() * smokeRand, -((float)Math.random()) * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                        continue;
                    }
                    if (!((double)smokeRand > 0.75)) continue;
                    FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, -((float)Math.random()) * smokeRand, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                }
            }
        }
        if (!this.field_70170_p.field_72995_K && (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.weakSpot)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.weakSpot)).health <= 0 || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.weakSpot2)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.weakSpot2)).health <= 0 || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.weakSpot3)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.weakSpot3)).health <= 0 || this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).maxHealth > 0 && this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.turret)).health <= 0 && !type.epicShip && type.needsTurret)) {
            EntityPlayer Master = this.field_70170_p.func_72924_a(this.getDriveableData().seatBelt);
            EntityFlansBot sneed = null;
            ItemStack dudeStack = null;
            Item dude = null;
            int survivors = 0;
            if (type.mobileInfantry) {
                int formerCrew;
                dudeStack = InfoType.getRecipeElement(type.troopType, 1);
                if (dudeStack != null) {
                    dude = dudeStack.func_77973_b();
                }
                if ((formerCrew = this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).crew) > 1) {
                    survivors = (int)Math.ceil(Math.random() * 0.5 * (double)formerCrew + (double)formerCrew * 0.5) - 1;
                }
            }
            if (dude != null && Master != null) {
                sneed = new EntityFlansBot(this.field_70170_p, ((ItemFlansBot)dude).type, this.field_70165_t, this.field_70163_u, this.field_70161_v, Master);
            }
            if (this.cringe == 4) {
                this.killDriverForAmmoRack();
                DriveablePart corePart = this.getDriveableData().parts.get((Object)EnumDriveablePart.core);
                corePart.health = Math.max(0, corePart.health - this.getAmmoRackCookoffDamage(corePart.maxHealth));
                this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u + 2.0, this.field_70161_v, type.fancyAmmoRackCookoff ? 0.5f : 0.1f, false);
                if (survivors > 0 && sneed != null && type.mobileInfantry) {
                    --survivors;
                    if (!this.field_70170_p.field_72995_K) {
                        this.field_70170_p.func_72838_d((Entity)sneed);
                    }
                    --this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).crew;
                    PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.0, this.field_71093_bK, type.deployTroopSound, false);
                }
                if (type.fancyAmmoRackCookoff) {
                    this.spawnFancyAmmoRackCookoff(true);
                } else {
                    for (int smoke = 0; smoke < 10; ++smoke) {
                        float smokeRand = (float)Math.random();
                        if ((double)smokeRand < 0.25) {
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                            continue;
                        }
                        if ((double)smokeRand > 0.25 && (double)smokeRand < 0.5) {
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand, -((float)Math.random()) * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                            continue;
                        }
                        if ((double)smokeRand > 0.5 && (double)smokeRand < 0.75) {
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, -((float)Math.random()) * smokeRand, (float)Math.random() * smokeRand, -((float)Math.random()) * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                            continue;
                        }
                        if (!((double)smokeRand > 0.75)) continue;
                        FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.flare", this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, -((float)Math.random()) * smokeRand, (float)Math.random() * smokeRand, (float)Math.random() * smokeRand), this.field_70165_t, this.field_70163_u + 4.0, this.field_70161_v, 150.0f, this.field_70170_p.field_73011_w.field_76574_g);
                    }
                }
            }
        }
        if (this.ticksFlareUsing > 0) {
            --this.ticksFlareUsing;
        }
        if (this.ticksRepairing > 0) {
            --this.ticksRepairing;
        }
        if (this.repairDelay > 0) {
            --this.repairDelay;
        }
        if (this.flareDelay > 0) {
            --this.flareDelay;
        }
        if (this.ramDelay > 0) {
            if (this.getDriveableType().needsThrottle || type.bigRecoil) {
                this.throttle = (float)this.ramDelay * (float)this.ramDelay * (float)this.ramDelay * -1.25E-4f - 0.1f;
            }
            --this.ramDelay;
        }
        if (this.nintendoSwitchLite < 10) {
            ++this.nintendoSwitchLite;
        }
        if (this.APSdelay > 0) {
            --this.APSdelay;
        }
        if (this.passiveAPSResponseCooldown > 0) {
            --this.passiveAPSResponseCooldown;
        }
        if (this.APSdelay == type.APSdelayMax - 5) {
            this.dischargeAPS();
        }
        if (this.getVehicleType().canDive && this.oxygenMeter > 0.1f && this.divingFactor >= -1.0f && this.divingFactor < 0.0f || this.getVehicleType().airship && this.divingFactor > -1.0f && this.divingFactor < 0.0f) {
            this.divingFactor += 0.01f;
        }
        if (this.getVehicleType().canDive && this.oxygenMeter > 0.1f && this.divingFactor <= 1.0f && this.divingFactor > 0.0f || this.getVehicleType().airship && this.divingFactor < 1.0f && this.divingFactor > 0.0f) {
            this.divingFactor -= 0.01f;
        }
        if (this.shellDelay > 0) {
            --this.shellDelay;
        }
        if (this.gunDelay > 0) {
            --this.gunDelay;
        }
        if (this.toggleTimer > 0) {
            --this.toggleTimer;
        }
        if (this.driveableData.thermalTimer > 0) {
            --this.driveableData.thermalTimer;
        }
        if (this.driveableData.scopeTimer > 0) {
            --this.driveableData.scopeTimer;
        }
        if (this.soundPosition > 0) {
            --this.soundPosition;
        }
        if (this.idlePosition > 0) {
            --this.idlePosition;
        }
        if (this.driveableData.thermalTimer == 9) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "AnalogComputerSound", false);
        }
        if (this.driveableData.scopeTimer == 9) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0, this.field_71093_bK, "tankSight", false);
        }
        if (type.tank && !this.hasBothTracks()) {
            this.throttle = 0.0f;
        }
        if (this.disabled) {
            this.wheelsYaw = 0.0f;
        }
        if (!type.tank && !this.hasAllTyres()) {
            this.throttle = 0.0f;
        }
        if (this.hasEnoughFuel()) {
            this.wheelsAngle += this.throttle / 3.25f;
            float speedL = this.throttle / 3.25f + this.wheelsYaw / 60.0f;
            float speedR = this.throttle / 3.25f - this.wheelsYaw / 60.0f;
            this.wheelsAngleLeft += speedL;
            this.wheelsAngleRight += speedR;
        }
        if (!this.varDoor) {
            this.doorPos = this.transformPart(this.doorPos, type.doorPos1, type.doorRate);
            this.doorRot = this.transformPart(this.doorRot, type.doorRot1, type.doorRotRate);
        } else {
            this.doorPos = this.transformPart(this.doorPos, type.doorPos2, type.doorRate);
            this.doorRot = this.transformPart(this.doorRot, type.doorRot2, type.doorRotRate);
        }
        this.wheelsYaw *= 0.9f;
        if (this.wheelsYaw > 20.0f) {
            this.wheelsYaw = 20.0f;
        }
        if (this.wheelsYaw < -20.0f) {
            this.wheelsYaw = -20.0f;
        }
        if (this.field_70170_p.field_72995_K && !thePlayerIsDrivingThis && this.serverPositionTransitionTicker > 0) {
            double x = this.field_70165_t + (this.field_70118_ct - this.field_70165_t) / (double)this.serverPositionTransitionTicker;
            double y = this.field_70163_u + (this.field_70117_cu - this.field_70163_u) / (double)this.serverPositionTransitionTicker;
            double z = this.field_70161_v + (this.field_70116_cv - this.field_70161_v) / (double)this.serverPositionTransitionTicker;
            double dYaw = MathHelper.func_76138_g((double)(this.serverYaw - (double)this.axes.getYaw()));
            double dPitch = MathHelper.func_76138_g((double)(this.serverPitch - (double)this.axes.getPitch()));
            double dRoll = MathHelper.func_76138_g((double)(this.serverRoll - (double)this.axes.getRoll()));
            this.field_70177_z = (float)((double)this.axes.getYaw() + dYaw / (double)this.serverPositionTransitionTicker);
            this.field_70125_A = (float)((double)this.axes.getPitch() + dPitch / (double)this.serverPositionTransitionTicker);
            float rotationRoll = (float)((double)this.axes.getRoll() + dRoll / (double)this.serverPositionTransitionTicker);
            --this.serverPositionTransitionTicker;
            this.func_70107_b(x, y, z);
            this.setRotation(this.field_70177_z, this.field_70125_A, rotationRoll);
        }
        this.correctWheelPos();
        Vector3f amountToMoveCar = new Vector3f();
        for (EntityWheel wheel : this.wheels) {
            boolean canThrustCreatively;
            if (wheel == null) continue;
            double prevPosYWheel = wheel.field_70163_u;
            this.field_70122_E = true;
            wheel.field_70122_E = true;
            List shipsCheck = this.field_70170_p.func_72872_a(Entity.class, wheel.field_70121_D);
            boolean onShip = false;
            for (Entity ship : shipsCheck) {
                if (this.getClass().toString().indexOf("cuchaz.ships.EntityShip") <= 0) continue;
                wheel.field_70122_E = true;
                onShip = true;
            }
            wheel.field_70177_z = this.axes.getYaw();
            if (!(type.tank || wheel.ID != 2 && wheel.ID != 3)) {
                wheel.field_70177_z += this.wheelsYaw;
            }
            wheel.field_70159_w *= (double)0.9f;
            wheel.field_70181_x = wheel.field_70181_x * (this.field_70163_u - bkPrevPosY < 0.0 ? (double)0.999f : (double)0.9f);
            wheel.field_70179_y *= (double)0.9f;
            boolean bl = canThrustCreatively = TeamsManager.movieProp || !TeamsManager.vehiclesNeedFuel || this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n instanceof EntityPlayer && ((EntityPlayer)this.seats[0].field_70153_n).field_71075_bZ.field_75098_d;
            if (canThrustCreatively || data.fuelInTank > data.engine.fuelConsumption * this.throttle) {
                if (this.getVehicleType().tank) {
                    boolean left = wheel.ID == 0 || wheel.ID == 3;
                    float turningDrag = 0.02f;
                    wheel.field_70159_w *= (double)(1.0f - Math.abs(this.wheelsYaw) * turningDrag);
                    wheel.field_70179_y *= (double)(1.0f - Math.abs(this.wheelsYaw) * turningDrag);
                    float velocityScale = 0.04f * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed * this.terrainFactor;
                    float steeringScale = 0.1f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier : type.turnRightModifier);
                    if (this.isPartHealthy(EnumDriveablePart.leftTrack) && this.isPartHealthy(EnumDriveablePart.rightTrack) || !this.isPartHealthy(EnumDriveablePart.engine)) {
                        steeringScale = 0.0f;
                    }
                    float effectiveWheelSpeed = (this.throttle + this.wheelsYaw * (float)(left ? 1 : -1) * steeringScale) * velocityScale;
                    wheel.field_70159_w += (double)effectiveWheelSpeed * Math.cos(wheel.field_70177_z * (float)Math.PI / 180.0f);
                    wheel.field_70179_y += (double)effectiveWheelSpeed * Math.sin(wheel.field_70177_z * (float)Math.PI / 180.0f);
                    this.yawSpeed = (float)((double)this.yawSpeed + (double)effectiveWheelSpeed * Math.sin(wheel.field_70177_z * (float)Math.PI / 180.0f));
                } else {
                    float velocityScale = 0.1f * this.throttle * this.terrainFactor * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                    wheel.field_70159_w += Math.cos(wheel.field_70177_z * (float)Math.PI / 180.0f) * (double)velocityScale;
                    wheel.field_70179_y += Math.sin(wheel.field_70177_z * (float)Math.PI / 180.0f) * (double)velocityScale;
                    if (wheel.ID == 2 || wheel.ID == 3) {
                        velocityScale = 0.01f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier : type.turnRightModifier) * (float)(this.throttle > 0.0f ? 1 : -1);
                        wheel.field_70159_w -= wheel.getSpeedXZ() * Math.sin(wheel.field_70177_z * (float)Math.PI / 180.0f) * (double)velocityScale * (double)this.wheelsYaw;
                        wheel.field_70179_y += wheel.getSpeedXZ() * Math.cos(wheel.field_70177_z * (float)Math.PI / 180.0f) * (double)velocityScale * (double)this.wheelsYaw;
                    } else {
                        wheel.field_70159_w *= (double)0.9f;
                        wheel.field_70179_y *= (double)0.9f;
                    }
                }
            }
            wheel.func_70091_d(wheel.field_70159_w, wheel.field_70181_x, wheel.field_70179_y);
            Vector3f targetWheelPos = this.axes.findLocalVectorGlobally(this.getVehicleType().wheelPositions[wheel.ID].position);
            Vector3f currentWheelPos = new Vector3f(wheel.field_70165_t - this.field_70165_t, wheel.field_70163_u - this.field_70163_u, wheel.field_70161_v - this.field_70161_v);
            Vector3f dPos = (Vector3f)Vector3f.sub(targetWheelPos, currentWheelPos, null).scale(type.wheelSpringStrength);
            if (dPos.length() > 0.001f) {
                wheel.func_70091_d(dPos.x, dPos.y, dPos.z);
                dPos.scale(0.5f);
                Vector3f.sub(amountToMoveCar, dPos, amountToMoveCar);
            }
            float avgWheelHeight = 0.0f;
            if (this.wheels[0] != null && this.wheels[1] != null && this.wheels[2] != null && this.wheels[3] != null) {
                avgWheelHeight = (float)(this.wheels[0].field_70165_t + this.wheels[1].field_70165_t + this.wheels[2].field_70165_t + this.wheels[3].field_70165_t) / 4.0f;
                this.allWheelsOnGround = this.wheels[0].field_70122_E || this.wheels[1].field_70122_E || this.wheels[2].field_70122_E || this.wheels[3].field_70122_E;
            }
            float gas = (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.gasbag)).health / (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.gasbag)).maxHealth * 1.0f;
            if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.gasbag)).maxHealth == 0) {
                gas = 1.0f;
            }
            if ((double)data.depth > 0.01 && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).health > 0.0f) {
                data.depth = 0.0f;
            }
            if ((double)TeamsManager.seaLevel - this.field_70163_u > 2.0) {
                if (!type.unlimitedOxygen) {
                    this.oxygenMeter -= 1.0f;
                }
                if (this.oxygenMeter < 0.0f) {
                    this.oxygenMeter = 0.0f;
                }
            }
            if ((double)TeamsManager.seaLevel - this.field_70163_u < 2.0 && (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).health > 0.0f) {
                this.oxygenMeter += 15.0f;
                if (this.oxygenMeter > type.maxOxygen) {
                    this.oxygenMeter = type.maxOxygen;
                }
            }
            if (!this.field_70170_p.field_72995_K && (double)TeamsManager.seaLevel - this.field_70163_u > (double)type.maxDepth && type.canDive) {
                this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).health -= 10;
            }
            if (!type.floatOnWater && this.field_70170_p.func_72953_d(this.field_70121_D) && (double)this.throttle > 0.1) {
                this.throttle = (float)((double)this.throttle - 0.001);
            }
            if (!type.floatOnWater && this.field_70170_p.func_72953_d(this.field_70121_D) && (double)this.throttle < -0.1) {
                this.throttle = (float)((double)this.throttle + 0.001);
            }
            Random rand = new Random();
            if (!type.Stabilizer) {
                if ((double)this.throttle > 0.05) {
                    --this.delay;
                    this.timer += 0.05;
                    this.timer %= 15.0;
                    this.jolt += 1.0;
                    this.jolt = this.jolt > 0.8 ? 0.8 : 0.0;
                    if (this.delay <= 0) {
                        this.delay = 1 + 2 * rand.nextInt(2);
                    }
                    float change = (float)(Math.PI * Math.cos(Math.PI * this.timer) / 180.0 * this.timer * this.jolt);
                    this.seats[0].playerLooking.rotateLocalPitch(change * this.throttle * 2.0f);
                } else {
                    this.jolt = 0.0;
                }
            }
            DriveablePart buoyancy = this.getDriveableData().parts.get((Object)EnumDriveablePart.buoyancy);
            if (type.epicShip && leftShip.health > 0 && right.health > 0 && bow.health > 0 && stern.health > 0) {
                this.roll = 0.0f;
                this.pitch = 0.0f;
            }
            if (!(!this.allWheelsOnGround || type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) || wheel.onDeck || type.canDive || type.airship)) {
                wheel.func_70091_d(0.0, !this.onDeck ? -2.0 : 0.0, 0.0);
                if (type.epicShip && floatiness < 0.1f || bow.maxHealth > 0 && bow.health <= 0 || stern.maxHealth > 0 && stern.health <= 0 || leftShip.maxHealth > 0 && leftShip.health <= 0 || right.maxHealth > 0 && right.health <= 0 || midsection.health <= 0 && midsection.maxHealth > 0) {
                    wheel.func_70091_d(0.0, -0.19600000977516174, 0.0);
                }
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && !type.canDive && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && !wheel.onDeck) {
                if (!type.epicShip) {
                    wheel.func_70091_d(0.0, 0.5, 0.0);
                }
                data.depth = 0.0f;
                if (type.epicShip && (float)leftShip.maxHealth <= 0.0f && (float)right.maxHealth <= 0.0f && (float)bow.maxHealth <= 0.0f && (float)stern.maxHealth <= 0.0f && (float)midsection.maxHealth <= 0.0f) {
                    wheel.func_70091_d(0.0, (double)0.3f * (1.1 * (double)floatiness - 0.5), 0.0);
                    data.depth = 0.0f;
                } else if (type.epicShip && (float)leftShip.health > 1.0f && leftShip.maxHealth > 0 && (float)right.health > 1.0f && right.maxHealth > 1 && midsection.maxHealth <= 0 && bow.health > 1 && bow.maxHealth > 0 && stern.health > 0 && stern.maxHealth > 0 || midsection.maxHealth > 0 && midsection.health > 1 && type.epicShip || type.epicShip && leftShip.maxHealth <= 0 && (float)right.health > 1.0f && right.maxHealth <= 0 && midsection.maxHealth > 1 && midsection.health > 1 && bow.health > 1 && bow.maxHealth > 0 && stern.health > 0 && stern.maxHealth > 0) {
                    wheel.func_70091_d(0.0, (double)0.3f * (1.1 * (double)floatiness - 0.5), 0.0);
                    data.depth = 0.0f;
                } else {
                    wheel.func_70091_d(0.0, -0.009000000543892384, 0.0);
                    if (leftShip.health <= 0 && right.health > 0 && this.roll < 1.5f) {
                        this.roll += 5.0E-4f;
                    }
                    if (right.health <= 0 && leftShip.health > 0 && this.roll > -1.5f) {
                        this.roll -= 5.0E-4f;
                    }
                    if (bow.health <= 0 && stern.health > 0 && this.pitch < 0.6f) {
                        this.pitch += 2.5E-4f;
                    }
                    if (stern.health <= 0 && bow.health > 0 && this.pitch > -0.6f) {
                        this.pitch -= 2.5E-4f;
                    }
                }
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && type.canDive && !type.airship && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && this.divingFactor > 0.0f && this.seats[0].field_70153_n instanceof EntityPlayer && this.oxygenMeter > 0.1f) {
                wheel.func_70091_d(0.0, (double)type.surfaceSpeed * 0.5 * (double)this.divingFactor, 0.0);
                data.depth = (float)((double)data.depth + (double)type.surfaceSpeed * 0.5 * (double)this.divingFactor * 0.16666);
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && type.canDive && !type.airship && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && this.divingFactor > 0.0f && this.seats[0].field_70153_n instanceof EntityPlayer && this.oxygenMeter < 0.1f) {
                wheel.func_70091_d(0.0, (double)type.surfaceSpeed * 0.5 * 1.0, 0.0);
                data.depth = (float)((double)data.depth + (double)type.surfaceSpeed * 0.5 * 1.0 * 0.16666);
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && type.canDive && !type.airship && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && this.divingFactor < 0.0f && this.seats[0].field_70153_n instanceof EntityPlayer && this.oxygenMeter > 0.1f) {
                wheel.func_70091_d(0.0, (double)type.diveSpeed * 0.5 * (double)this.divingFactor, 0.0);
                data.depth = (float)((double)data.depth + (double)type.diveSpeed * 0.5 * (double)this.divingFactor * 0.16666);
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && type.canDive && !type.airship && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && this.divingFactor < 0.0f && this.seats[0].field_70153_n instanceof EntityPlayer && this.oxygenMeter < 0.1f) {
                wheel.func_70091_d(0.0, (double)type.diveSpeed * 0.5 * 1.0, 0.0);
                data.depth = (float)((double)data.depth + (double)type.diveSpeed * 0.5 * 1.0 * 0.16666);
            } else if (!this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && !type.canDive && type.airship && !this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && (double)this.divingFactor > 0.1 && this.field_70163_u < (double)type.maxAltitude && this.seats[0].field_70153_n instanceof EntityPlayer) {
                wheel.func_70091_d(0.0, (double)this.divingFactor * ((double)type.surfaceSpeed * 0.5) * (double)(2.0f * gas - 1.0f), 0.0);
            } else if (!this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && !type.canDive && type.airship && !this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && (double)this.divingFactor < -0.1 && this.seats[0].field_70153_n instanceof EntityPlayer) {
                wheel.func_70091_d(0.0, (double)this.divingFactor * ((double)type.diveSpeed * 0.5) * (double)(2.0f - gas * 1.0f), 0.0);
            } else if (!this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && !type.canDive && type.airship && !this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && (double)this.divingFactor > -0.1 && (double)this.divingFactor < 0.1) {
                wheel.func_70091_d(0.0, 0.5 * (double)(gas - 1.0f), 0.0);
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && type.canDive && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && this.oxygenMeter > 0.1f) {
                wheel.func_70091_d(0.0, 0.0, 0.0);
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && type.canDive && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && this.oxygenMeter < 0.1f) {
                wheel.func_70091_d(0.0, (double)type.surfaceSpeed * 0.6 * 1.0, 0.0);
            } else if (type.floatOnWater && this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(-type.floatOffset), 0.0)) && !this.field_70170_p.func_72953_d(wheel.field_70121_D.func_72329_c().func_72317_d(0.0, (double)(1.0f - type.floatOffset), 0.0)) && !type.canDive || wheel.onDeck && !type.canDive) {
                if (!type.epicShip) {
                    wheel.func_70091_d(0.0, 0.0, 0.0);
                    this.roll = 0.0f;
                    this.pitch = 0.0f;
                }
                if (type.epicShip && (double)floatiness >= 0.1) {
                    wheel.func_70091_d(0.0, 0.0, 0.0);
                }
                if (type.epicShip && (double)floatiness < 0.1 || type.epicShip && bow.maxHealth > 0 && bow.health <= 0 || type.epicShip && stern.maxHealth > 0 && stern.health <= 0 || type.epicShip && leftShip.maxHealth > 0 && leftShip.health <= 0 || type.epicShip && right.maxHealth > 0 && right.health <= 0 || midsection.health <= 0 && midsection.maxHealth > 0) {
                    wheel.func_70091_d(0.0, -0.5, 0.0);
                }
            } else if (wheel.onDeck && type.canDive && this.divingFactor < 0.0f) {
                this.divingFactor = -0.3f;
                data.depth = 0.0f;
                this.roll = 0.0f;
                this.pitch = 0.0f;
            } else {
                wheel.func_70091_d(0.0, !this.onDeck ? (double)-0.98f : 0.0, 0.0);
            }
            if (!((double)this.throttle >= 1.1) && !((double)this.throttle <= -1.1) || !(wheel.getSpeedXYZ() <= (double)(this.getAvgWheelSpeedXYZ() / 1.0f))) continue;
            this.throttle = 1.0f;
        }
        if (this.wheels[0] != null && this.wheels[1] != null && this.wheels[2] != null && this.wheels[3] != null) {
            this.lastPos.x = (float)(this.wheels[0].field_70159_w + this.wheels[1].field_70159_w + this.wheels[2].field_70159_w + this.wheels[3].field_70159_w) / 4.0f;
            this.lastPos.y = (float)(this.wheels[0].field_70181_x + this.wheels[1].field_70181_x + this.wheels[2].field_70181_x + this.wheels[3].field_70181_x) / 4.0f;
            this.lastPos.z = (float)(this.wheels[0].field_70179_y + this.wheels[1].field_70179_y + this.wheels[2].field_70179_y + this.wheels[3].field_70179_y) / 4.0f;
        }
        double bmy = this.field_70181_x;
        this.field_70181_x = amountToMoveCar.y;
        this.func_70091_d(amountToMoveCar.x, amountToMoveCar.y, amountToMoveCar.z);
        this.field_70181_x = bmy;
        if (this.wheels[0] != null && this.wheels[1] != null && this.wheels[2] != null && this.wheels[3] != null) {
            float effectiveWheelSpeed;
            float steeringScale;
            float effectiveWheelSpeed2;
            float steeringScale2;
            float velocityScale;
            Vector3f frontAxleCentre = new Vector3f((this.wheels[2].field_70165_t + this.wheels[3].field_70165_t) / 2.0, (this.wheels[2].field_70163_u + this.wheels[3].field_70163_u) / 2.0, (this.wheels[2].field_70161_v + this.wheels[3].field_70161_v) / 2.0);
            Vector3f backAxleCentre = new Vector3f((this.wheels[0].field_70165_t + this.wheels[1].field_70165_t) / 2.0, (this.wheels[0].field_70163_u + this.wheels[1].field_70163_u) / 2.0, (this.wheels[0].field_70161_v + this.wheels[1].field_70161_v) / 2.0);
            Vector3f leftSideCentre = new Vector3f((this.wheels[0].field_70165_t + this.wheels[3].field_70165_t) / 2.0, (this.wheels[0].field_70163_u + this.wheels[3].field_70163_u) / 2.0, (this.wheels[0].field_70161_v + this.wheels[3].field_70161_v) / 2.0);
            Vector3f rightSideCentre = new Vector3f((this.wheels[1].field_70165_t + this.wheels[2].field_70165_t) / 2.0, (this.wheels[1].field_70163_u + this.wheels[2].field_70163_u) / 2.0, (this.wheels[1].field_70161_v + this.wheels[2].field_70161_v) / 2.0);
            if (frontAxleCentre.y > backAxleCentre.y && this.throttle > 0.0f) {
                float diff = frontAxleCentre.y - backAxleCentre.y;
                float dx = frontAxleCentre.x - backAxleCentre.x;
                dx = (float)Math.sqrt(dx * dx);
                float dz = frontAxleCentre.z - backAxleCentre.z;
                dz = (float)Math.sqrt(dz * dz);
                float dist = (float)Math.sqrt(dx + dz);
                this.throttle *= 1.0f - (diff /= dist) / 60.0f;
            }
            float dx = frontAxleCentre.x - backAxleCentre.x;
            float dy = frontAxleCentre.y - backAxleCentre.y;
            float dz = frontAxleCentre.z - backAxleCentre.z;
            float drx = leftSideCentre.x - rightSideCentre.x;
            float dry = leftSideCentre.y - rightSideCentre.y;
            float drz = leftSideCentre.z - rightSideCentre.z;
            float dxz = (float)Math.sqrt(dx * dx + dz * dz);
            float drxz = (float)Math.sqrt(drx * drx + drz * drz);
            float tyaw = (float)Math.atan2(dz, dx);
            float tpitch = -((float)Math.atan2(dy, dxz));
            float troll = 0.0f;
            if (type.canRoll) {
                troll = -((float)Math.atan2(dry, drxz));
            }
            this.yaw = tyaw;
            this.pitch = this.Lerp(this.pitch, tpitch, 0.2f);
            this.roll = this.Lerp(this.roll, troll, 0.2f);
            float engineHealthTwo = (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).health / (float)this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).maxHealth * 1.0f;
            if (this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.engine)).maxHealth == 0) {
                engineHealthTwo = 1.0f;
            }
            if (type.epicShip) {
                velocityScale = 0.04f * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                steeringScale2 = 0.040000003f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier : type.turnRightModifier);
                effectiveWheelSpeed2 = this.wheelsYaw * steeringScale2 * velocityScale;
                this.yaw = this.axes.getYaw() / 180.0f * 3.14159f + effectiveWheelSpeed2;
            } else if (type.marioKart) {
                velocityScale = 0.1f * this.throttle * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                float velocityScaleTank = 0.1f * (0.5f + 0.5f * this.throttle) * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                if (this.throttle < 0.0f) {
                    velocityScaleTank = -0.1f * (-0.5f + 0.5f * this.throttle) * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                }
                if (!this.isPartHealthy(EnumDriveablePart.leftTrack) && !this.isPartHealthy(EnumDriveablePart.rightTrack) || this.ticksRepairing > 0 || !this.isPartHealthy(EnumDriveablePart.engine)) {
                    velocityScaleTank = 0.0f;
                }
                steeringScale = 0.1f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier * 0.5f : type.turnRightModifier * 0.5f);
                if (type.epicShip) {
                    steeringScale = 0.040000003f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier : type.turnRightModifier);
                }
                effectiveWheelSpeed = this.wheelsYaw * steeringScale * velocityScale;
                if (type.tank) {
                    effectiveWheelSpeed = this.wheelsYaw * steeringScale * velocityScaleTank;
                }
                this.yaw = this.axes.getYaw() / 180.0f * 3.14159f + effectiveWheelSpeed;
            } else if (type.tank) {
                velocityScale = 0.1f * (0.5f + 0.5f * this.throttle) * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                if (this.throttle < 0.0f) {
                    velocityScale = -0.1f * (-0.5f + 0.5f * this.throttle) * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                }
                if (!this.isPartHealthy(EnumDriveablePart.leftTrack) && !this.isPartHealthy(EnumDriveablePart.rightTrack) || this.ticksRepairing > 0 || !this.isPartHealthy(EnumDriveablePart.engine)) {
                    velocityScale = 0.0f;
                }
                steeringScale2 = 0.1f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier * 0.5f : type.turnRightModifier * 0.5f);
                effectiveWheelSpeed2 = this.wheelsYaw * steeringScale2 * velocityScale;
                this.yaw = this.axes.getYaw() / 180.0f * 3.14159f + effectiveWheelSpeed2;
            } else {
                float throttleModifier = (float)((double)(2.4f * Math.abs(this.throttle) - 2.5f * (this.throttle * this.throttle)) + 0.5 * Math.abs(Math.pow(this.throttle, 3.0))) * Math.signum(this.throttle);
                float velocityScale2 = 0.1f * throttleModifier * (this.throttle > 0.0f ? type.maxThrottle : type.maxNegativeThrottle) * data.engine.engineSpeed;
                steeringScale = 0.1f * (this.wheelsYaw > 0.0f ? type.turnLeftModifier : type.turnRightModifier);
                effectiveWheelSpeed = this.wheelsYaw * steeringScale * velocityScale2;
                this.yaw = this.axes.getYaw() / 180.0f * 3.14159f + effectiveWheelSpeed;
            }
            this.axes.setAngles(this.yaw * 180.0f / 3.14159f, this.pitch * 180.0f / 3.14159f, this.roll * 180.0f / 3.14159f);
        }
        if (this.field_70154_o != null && this.field_70154_o.getClass().toString().indexOf("mcheli.aircraft.MCH_EntitySeat") > 0) {
            this.axes.setAngles(this.field_70154_o.field_70177_z + 90.0f, 0.0f, 0.0f);
        }
        this.checkForCollisions();
        if (type.legacyEngineSounds) {
            if (Math.abs(this.throttle) > 0.01f && Math.abs(this.throttle) < 0.2f && this.soundPosition == 0 && this.hasEnoughFuel()) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.startSoundRange, this.field_71093_bK, type.startSound, false);
                this.soundPosition = type.startSoundLength;
            }
            if (this.throttle >= 0.2f && this.soundPosition == 0 && this.hasEnoughFuel()) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.engineSoundRange, this.field_71093_bK, type.engineSound, false);
                this.soundPosition = type.engineSoundLength;
            }
            if (this.throttle <= -0.2f && this.soundPosition == 0 && this.hasEnoughFuel()) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.backSoundRange, this.field_71093_bK, type.backSound, false);
                this.soundPosition = type.backSoundLength;
            }
        }
        if (this.seats[0] != null && this.throttle <= 0.01f && this.throttle >= -0.2f && this.seats[0].field_70153_n != null && this.idlePosition == 0) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.engineSoundRange, this.field_71093_bK, type.idleSound, false);
            this.idlePosition = type.idleSoundLength;
        }
        for (EntitySeat seat : this.seats) {
            boolean regularUpdate;
            if (seat == null) continue;
            boolean localOccupiedSeat = this.field_70170_p.field_72995_K && seat.field_70153_n == FlansMod.proxy.getThePlayer();
            boolean bl = regularUpdate = localOccupiedSeat || seat.field_70153_n != null && this.field_70173_aa % TeamsManager.seatRate == 0 || seat.field_70153_n == null && this.field_70173_aa % 20 == 0;
            if (regularUpdate) {
                seat.updatePosition();
                continue;
            }
            if (!seat.needsClientTurretStabilizationUpdate()) continue;
            seat.updatePositionClient();
        }
        boolean packetRate = true;
        if (thePlayerIsDrivingThis && this.field_70173_aa % TeamsManager.vehicleRate == 0) {
            FlansMod.getPacketHandler().sendToServer(new PacketVehicleControl(this));
            this.field_70118_ct = this.field_70165_t;
            this.field_70117_cu = this.field_70163_u;
            this.field_70116_cv = this.field_70161_v;
            this.serverYaw = this.axes.getYaw();
        }
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa % TeamsManager.vehicleRate == 0) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketVehicleControl(this), this.field_70165_t, this.field_70163_u, this.field_70161_v, FlansMod.driveableUpdateRange, this.field_71093_bK);
        }
        int animSpeed = 10;
        if ((double)this.throttle > 0.05 && (double)this.throttle <= 0.33 || (double)this.throttle < -0.05 && (double)this.throttle >= -0.33) {
            animSpeed = 8;
        } else if ((double)this.throttle > 0.33 && (double)this.throttle <= 0.66 || (double)this.throttle < -0.33 && (double)this.throttle >= -0.66) {
            animSpeed = 6;
        } else if ((double)this.throttle > 0.66 && (double)this.throttle <= 0.9 || (double)this.throttle < -0.66 && (double)this.throttle >= -0.9) {
            animSpeed = 5;
        } else if ((double)this.throttle > 0.9 && this.throttle <= 1.0f || (double)this.throttle < -0.9 && this.throttle >= -1.0f) {
            animSpeed = 4;
        }
        boolean turningLeft = false;
        boolean turningRight = false;
        if ((double)this.throttle > 0.05) {
            --this.animCountLeft;
            --this.animCountRight;
        } else if ((double)this.throttle < -0.05) {
            ++this.animCountLeft;
            ++this.animCountRight;
        } else if (this.wheelsYaw < -1.0f) {
            turningLeft = true;
            ++this.animCountLeft;
            --this.animCountRight;
            animSpeed = 10;
            if (type.legacyEngineSounds && this.soundPosition == 0 && this.hasEnoughFuel() && type.tank) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.engineSoundRange, this.field_71093_bK, type.engineSound, false);
                this.soundPosition = type.engineSoundLength;
            }
        } else if (this.wheelsYaw > 1.0f) {
            turningRight = true;
            --this.animCountLeft;
            ++this.animCountRight;
            animSpeed = 10;
            if (type.legacyEngineSounds && this.soundPosition == 0 && this.hasEnoughFuel() && type.tank) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, type.engineSoundRange, this.field_71093_bK, type.engineSound, false);
                this.soundPosition = type.engineSoundLength;
            }
        } else {
            turningLeft = false;
            turningRight = false;
        }
        if (this.animCountLeft <= 0) {
            this.animCountLeft = animSpeed;
            ++this.animFrameLeft;
        }
        if (this.animCountRight <= 0) {
            this.animCountRight = animSpeed;
            ++this.animFrameRight;
        }
        if ((this.throttle < 0.0f || turningLeft) && this.animCountLeft >= animSpeed) {
            this.animCountLeft = 0;
            --this.animFrameLeft;
        }
        if ((this.throttle < 0.0f || turningRight) && this.animCountRight >= animSpeed) {
            this.animCountRight = 0;
            --this.animFrameRight;
        }
        if (this.animFrameLeft > type.animFrames) {
            this.animFrameLeft = 0;
        }
        if (this.animFrameLeft < 0) {
            this.animFrameLeft = type.animFrames;
        }
        if (this.animFrameRight > type.animFrames) {
            this.animFrameRight = 0;
        }
        if (this.animFrameRight < 0) {
            this.animFrameRight = type.animFrames;
        }
        if (this.field_70173_aa % 120 == 0 && this.field_70170_p.field_72995_K && type.epicShip && !this.atSea && this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer) {
            ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.YELLOW.toString() + "A water bucket is not the ocean."));
            ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED.toString() + "You may not shoot until you are actually in a body of water!"));
            ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED.toString() + "Also enjoy a throttle penalty!"));
        }
        if (type.epicShip) {
            Material water1 = this.field_70170_p.func_147439_a((int)this.field_70165_t + 6, (int)this.field_70163_u - 4, (int)this.field_70161_v + 6).func_149688_o();
            Material water2 = this.field_70170_p.func_147439_a((int)this.field_70165_t - 6, (int)this.field_70163_u - 4, (int)this.field_70161_v - 6).func_149688_o();
            Material water3 = this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u - 6, (int)this.field_70161_v).func_149688_o();
            if (water1 != Material.field_151586_h || water2 != Material.field_151586_h || water3 != Material.field_151586_h) {
                if (this.field_70170_p.field_72995_K && this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer && this.atSea) {
                    ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.YELLOW.toString() + "Nice try retard, a water bucket doesn't count."));
                    ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED.toString() + "Try going in the actual ocean!"));
                }
                this.atSea = false;
            } else {
                if (!this.atSea && this.field_70170_p.field_72995_K && this.seats != null && this.seats[0] != null && this.seats[0].field_70153_n != null && this.seats[0].field_70153_n instanceof EntityPlayer) {
                    ((EntityPlayer)this.seats[0].field_70153_n).func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN.toString() + "Okay, it seems you are actually at sea now!"));
                }
                this.atSea = true;
            }
        }
        if (type.epicShip && !this.atSea) {
            if (this.throttle > 0.0f && this.throttle > 0.3f) {
                this.throttle = 0.3f;
            }
            if (this.throttle <= 0.0f && this.throttle < -0.3f) {
                this.throttle = -0.3f;
            }
        }
    }

    private void interrupt(float f) {
    }

    public Entity getValidTarget() {
        if (this.field_70170_p.field_72995_K) {
            return null;
        }
        for (Object obj : this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D.func_72314_b((double)this.getVehicleType().evilRange, (double)this.getVehicleType().evilRange, (double)this.getVehicleType().evilRange))) {
            Entity candidateEntity = (Entity)obj;
            if (candidateEntity == this || !(candidateEntity instanceof EntityVehicle) || ((EntityVehicle)candidateEntity).getVehicleType().evilGolem || ((EntityVehicle)candidateEntity).deathTimer > 30 || !(candidateEntity.func_70032_d((Entity)this) < (float)this.getVehicleType().evilRange)) continue;
            return candidateEntity;
        }
        return null;
    }

    public EntityPlayer getValidHumanTarget() {
        if (this.field_70170_p.field_72995_K) {
            return null;
        }
        for (Object obj : this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D.func_72314_b((double)this.getVehicleType().evilRange, (double)this.getVehicleType().evilRange, (double)this.getVehicleType().evilRange))) {
            Entity candidateEntity = (Entity)obj;
            if (candidateEntity == this || !(candidateEntity instanceof EntityPlayer) || !(candidateEntity.func_70032_d((Entity)this) < (float)this.getVehicleType().evilRange)) continue;
            return (EntityPlayer)candidateEntity;
        }
        return null;
    }

    public void rebirthVehicle() {
        VehicleType typo = this.getVehicleType();
        ItemStack vehicleStack = new ItemStack(typo.item, 1, this.driveableData.paintjobID);
        vehicleStack.field_77990_d = new NBTTagCompound();
        for (EntitySeat entitySeat : this.seats) {
            if (entitySeat == null || entitySeat.field_70153_n == null || !(entitySeat.field_70153_n instanceof EntityPlayerMP)) continue;
            EntityPlayerMP human = (EntityPlayerMP)entitySeat.field_70153_n;
            human.field_71135_a.func_147360_c("Seat kick detected?! Let's hope you brought a rifle!");
        }
        this.driveableData.writeToNBT(vehicleStack.field_77990_d);
        ((ItemVehicle)vehicleStack.func_77973_b()).spawnVehicleAngled(this.field_70170_p, this.field_70165_t + 0.5, this.field_70163_u + 0.5, this.field_70161_v + 0.5, this.axes.getYaw(), vehicleStack);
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

    public void evolution(String evolution) {
        ItemStack evolutionStack = InfoType.getRecipeElement(evolution, 1, 0);
        DriveableType Ack = DriveableType.getDriveable(evolution);
        NBTTagCompound tags = new NBTTagCompound();
        tags.func_74778_a("Engine", "FlightModel");
        tags.func_74778_a("Type", evolution);
        for (EnumDriveablePart part : EnumDriveablePart.values()) {
            tags.func_74768_a(part.getShortName() + "_Health", Ack.health.get((Object)part) == null ? 0 : Ack.health.get((Object)((Object)part)).health);
            tags.func_74768_a(part.getShortName() + "_Crew", Ack.crew.get((Object)part) == null ? 0 : Ack.crew.get((Object)((Object)part)).crew);
            tags.func_74757_a(part.getShortName() + "_Fire", false);
        }
        evolutionStack.field_77990_d = tags;
        Item evolutionTarget = evolutionStack.func_77973_b();
        if (evolutionTarget instanceof ItemVehicle) {
            ((ItemVehicle)evolutionStack.func_77973_b()).spawnVehicleAngled(this.field_70170_p, this.field_70165_t + 0.5, this.field_70163_u + 0.5, this.field_70161_v + 0.5, this.axes.getYaw(), evolutionStack);
            FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, 7, "smallSmoke"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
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
    }

    public void reset(EntityPlayer master) {
        if (!this.field_70170_p.field_72995_K) {
            this.legitimateDeathInProgress = true;
            this.clearSeatKickEmergencyAll();
            this.driveableData.seatBelt = "null";
            VehicleType typo = this.getVehicleType();
            ItemStack vehicleStack = new ItemStack(typo.item, 1, this.driveableData.paintjobID);
            vehicleStack.field_77990_d = new NBTTagCompound();
            this.driveableData.writeToNBT(vehicleStack.field_77990_d);
            boolean used = false;
            if (master.field_71071_by.func_70441_a(vehicleStack)) {
                used = true;
            }
            if (used && master != null) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 1, "tankkuDeath"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0f, this.field_71093_bK);
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0, this.field_71093_bK, "Crash", false);
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0, this.field_71093_bK, "explcls6", false);
                this.func_70078_a(null);
                master.field_70154_o = null;
                master.func_70690_d(new PotionEffect(Potion.field_76429_m.field_76415_H, 200, 9000));
                master.func_70690_d(new PotionEffect(Potion.field_76421_d.field_76415_H, 200, 9000));
                master.func_70690_d(new PotionEffect(Potion.field_76440_q.field_76415_H, 100, 9000));
                for (EntitySeat entitySeat : this.seats) {
                    if (entitySeat == null) continue;
                    if (entitySeat.field_70153_n != null && entitySeat.field_70153_n instanceof EntityPlayerMP) {
                        EntityPlayerMP victim = (EntityPlayerMP)entitySeat.field_70153_n;
                        victim.func_70078_a(null);
                        MinecraftServer.func_71276_C().func_71187_D().func_71556_a((ICommandSender)MinecraftServer.func_71276_C(), "tp " + victim.getDisplayName() + " " + PlayerHandler.getPlayerData((EntityPlayer)victim).originX + " " + PlayerHandler.getPlayerData((EntityPlayer)victim).originY + " " + PlayerHandler.getPlayerData((EntityPlayer)victim).originZ);
                        victim.field_71135_a.func_147364_a((double)PlayerHandler.getPlayerData((EntityPlayer)victim).originX + 0.5, (double)(PlayerHandler.getPlayerData((EntityPlayer)victim).originY + 1), (double)PlayerHandler.getPlayerData((EntityPlayer)victim).originZ + 0.5, victim.field_70177_z, victim.field_70125_A);
                        victim.func_145747_a((IChatComponent)new ChatComponentText("Driver got seatkicked! Attempting to save crew members too!"));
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

    public void animateFancyTracks() {
        int part;
        float newAngle;
        float speed;
        int i;
        float funkypart = this.getVehicleType().trackLinkFix;
        boolean funk = true;
        float funk2 = 0.0f;
        for (i = 0; i < this.trackLinksLeft.length; ++i) {
            this.trackLinksLeft[i].prevPosition = this.trackLinksLeft[i].position;
            this.trackLinksLeft[i].prevZRot = this.trackLinksLeft[i].zRot;
            speed = this.throttle * 1.5f - this.wheelsYaw / 12.0f;
            this.trackLinksLeft[i].progress += speed;
            if (this.trackLinksLeft[i].progress > this.leftTrack.getTrackLength()) {
                this.trackLinksLeft[i].progress -= this.leftTrack.getTrackLength();
            }
            if (this.trackLinksLeft[i].progress < 0.0f) {
                this.trackLinksLeft[i].progress += this.leftTrack.getTrackLength();
            }
            this.trackLinksLeft[i].position = this.leftTrack.getPositionOnTrack(this.trackLinksLeft[i].progress);
            while (this.trackLinksLeft[i].zRot > 180.0f) {
                this.trackLinksLeft[i].zRot -= 360.0f;
            }
            while (this.trackLinksLeft[i].zRot <= -180.0f) {
                this.trackLinksLeft[i].zRot += 360.0f;
            }
            newAngle = this.rotateTowards(this.leftTrack.points.get(this.leftTrack.getTrackPart(this.trackLinksLeft[i].progress)), this.trackLinksLeft[i].position);
            part = this.leftTrack.getTrackPart(this.trackLinksLeft[i].progress);
            funk2 = funk ? (speed < 0.0f ? 0.0f : 1.0f) : (speed < 0.0f ? -1.0f : 0.0f);
            this.trackLinksLeft[i].zRot = this.Lerp(this.trackLinksLeft[i].zRot, newAngle, (float)part != funkypart + funk2 ? 0.5f : 1.0f);
        }
        for (i = 0; i < this.trackLinksRight.length; ++i) {
            this.trackLinksRight[i].prevPosition = this.trackLinksRight[i].position;
            this.trackLinksRight[i].prevZRot = this.trackLinksRight[i].zRot;
            speed = this.throttle * 1.5f + this.wheelsYaw / 12.0f;
            this.trackLinksRight[i].progress += speed;
            if (this.trackLinksRight[i].progress > this.rightTrack.getTrackLength()) {
                this.trackLinksRight[i].progress -= this.leftTrack.getTrackLength();
            }
            if (this.trackLinksRight[i].progress < 0.0f) {
                this.trackLinksRight[i].progress += this.rightTrack.getTrackLength();
            }
            this.trackLinksRight[i].position = this.rightTrack.getPositionOnTrack(this.trackLinksRight[i].progress);
            newAngle = this.rotateTowards(this.rightTrack.points.get(this.rightTrack.getTrackPart(this.trackLinksRight[i].progress)), this.trackLinksRight[i].position);
            part = this.rightTrack.getTrackPart(this.trackLinksRight[i].progress);
            funk2 = funk ? (speed < 0.0f ? 0.0f : 1.0f) : (speed < 0.0f ? -1.0f : 0.0f);
            this.trackLinksRight[i].zRot = this.Lerp(this.trackLinksRight[i].zRot, newAngle, (float)part != funkypart + funk2 ? 0.5f : 1.0f);
        }
    }

    public float rotateTowards(Vector3f point, Vector3f original) {
        float angle = (float)Math.atan2(point.y - original.y, point.x - original.x);
        return angle;
    }

    public void dischargeSmoke() {
        VehicleType type = this.getVehicleType();
        for (int i = 0; i < type.smokers.size(); ++i) {
            VehicleType.SmokePoint smoker = type.smokers.get(i);
            Vector3f dir = smoker.direction;
            Vector3f pos = smoker.position;
            int time = smoker.detTime;
            dir = this.axes.findLocalVectorGlobally(dir);
            pos = this.axes.findLocalVectorGlobally(pos);
            if (EnumDriveablePart.getPart(smoker.part) == EnumDriveablePart.turret) {
                dir = this.rotate(this.seats[0].looking.findLocalVectorGlobally(smoker.direction));
                pos = this.getPositionOnTurret(smoker.position, false);
            }
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.smoker", this.field_70165_t + (double)(pos.x / 16.0f), this.field_70163_u + (double)(pos.y / 16.0f), this.field_70161_v + (double)(pos.z / 16.0f), dir.x, dir.y, dir.z), this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0f, this.field_71093_bK);
        }
    }

    public void dischargeAPS() {
        VehicleType type = this.getVehicleType();
        for (int i = 0; i < type.smokers.size(); ++i) {
            VehicleType.SmokePoint smoker = type.smokers.get(i);
            Vector3f dir = smoker.direction;
            Vector3f pos = smoker.position;
            int time = smoker.detTime;
            dir = this.axes.findLocalVectorGlobally(dir);
            pos = this.axes.findLocalVectorGlobally(pos);
            if (EnumDriveablePart.getPart(smoker.part) == EnumDriveablePart.turret) {
                dir = this.rotate(this.seats[0].looking.findLocalVectorGlobally(smoker.direction));
                pos = this.getPositionOnTurret(smoker.position, false);
            }
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.smokeburst", this.field_70165_t + (double)(pos.x / 10.0f), this.field_70163_u + (double)(pos.y / 10.0f), this.field_70161_v + (double)(pos.z / 10.0f), dir.x, dir.y, dir.z), this.field_70165_t, this.field_70163_u, this.field_70161_v, 150.0f, this.field_71093_bK);
        }
    }

    public boolean triggerPassiveAPSResponse(Vector3f launchPoint) {
        VehicleType type = this.getVehicleType();
        if (type == null || !type.passiveAPSCanForceAim || this.passiveAPSResponseCooldown > 0) {
            return false;
        }
        this.passiveAPSResponseCooldown = 20;
        this.applyPassiveAPSAim(launchPoint);
        if (!this.field_70170_p.field_72995_K && type.hasFlare && this.ticksFlareUsing <= 0 && this.flareDelay <= 0) {
            this.ticksFlareUsing = type.timeFlareUsing * 20;
            this.flareDelay = type.flareDelay;
            this.dischargeSmoke();
            if (type.flareSound != null && !type.flareSound.isEmpty()) {
                PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, type.flareSound, false);
            }
        }
        return true;
    }

    public void applyPassiveAPSAim(Vector3f launchPoint) {
        if (launchPoint == null || this.seats == null || this.seats.length == 0 || this.seats[0] == null) {
            return;
        }
        this.seats[0].aimAtPassiveAPSTarget(launchPoint);
    }

    public boolean isPassiveAPSTargetFacing(Vector3f launchPoint) {
        return launchPoint != null && this.seats != null && this.seats.length > 0 && this.seats[0] != null && this.seats[0].isPassiveAPSTargetFacing(launchPoint);
    }

    public float Lerp(float start, float end, float percent) {
        float result = start + percent * (end - start);
        return result;
    }

    public static float Clamp(float val, float min, float max) {
        return Math.max(min, Math.min(max, val));
    }

    public List<Entity> findEntitiesWithinbounds() {
        VehicleType type = this.getVehicleType();
        AxisAlignedBB initialBox = this.field_70121_D.func_72329_c();
        List riddenEntities = this.field_70170_p.func_72872_a(Entity.class, initialBox);
        Vector3f size = new Vector3f(type.harvestBoxSize.x / 8.0f, type.harvestBoxSize.y / 8.0f, type.harvestBoxSize.z / 8.0f);
        Vector3f pos = new Vector3f(type.harvestBoxPos.x / 8.0f, type.harvestBoxPos.y / 8.0f, type.harvestBoxPos.z / 8.0f);
        for (float x = pos.x; x <= pos.x + size.x; x += 1.0f) {
            for (float y = pos.y; y <= pos.y + size.y; y += 1.0f) {
                for (float z = pos.z; z <= pos.z + size.z; z += 1.0f) {
                    Vector3f v = this.axes.findLocalVectorGlobally(new Vector3f(x, y, z));
                    double entX = this.field_70165_t + (double)v.x;
                    double entY = this.field_70163_u + (double)v.y;
                    double entZ = this.field_70161_v + (double)v.z;
                    AxisAlignedBB checkBox = this.field_70121_D.func_72329_c().func_72317_d((double)v.x, (double)v.y, (double)v.z);
                    List entityhere = this.field_70170_p.func_72872_a(Entity.class, checkBox);
                    for (int i = 0; i < entityhere.size(); ++i) {
                        if (!(entityhere.get(i) instanceof EntityLivingBase)) continue;
                        riddenEntities.add(entityhere.get(i));
                    }
                }
            }
        }
        return riddenEntities;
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
    protected void func_70069_a(float k) {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        if (k <= 20.0f) {
            return;
        }
        float damage = MathHelper.func_76123_f((float)k) * 2;
        boolean no_damage = true;
        if (damage > 0.0f && this.invulnerableUnmountCount == 0 && this.field_70173_aa > 20) {
            DriveableType type = this.getDriveableType();
            damage = (float)((int)(damage * type.fallDamageFactor)) * 0.25f;
            this.getDriveableData().parts.get((Object)((Object)EnumDriveablePart.core)).health -= (int)damage + 1;
            if (type.wheelPositions.length > 0) {
                this.attackPart(type.wheelPositions[0].part, DamageSource.field_76379_h, damage / 5.0f);
            }
            no_damage = false;
        }
    }

    private static float averageAngles(float a, float b) {
        float avg;
        FlansMod.log("Pre  " + a + " " + b);
        float pi = (float)Math.PI;
        while (a > b + pi) {
            a -= 2.0f * pi;
        }
        while (a < b - pi) {
            a += 2.0f * pi;
        }
        for (avg = (a + b) / 2.0f; avg > pi; avg -= 2.0f * pi) {
        }
        while (avg < -pi) {
            avg += 2.0f * pi;
        }
        FlansMod.log("Post " + a + " " + b + " " + avg);
        return avg;
    }

    private static Vec3 subtract(Vec3 a, Vec3 b) {
        return Vec3.func_72443_a((double)(a.field_72450_a - b.field_72450_a), (double)(a.field_72448_b - b.field_72448_b), (double)(a.field_72449_c - b.field_72449_c));
    }

    private static Vec3 crossProduct(Vec3 a, Vec3 b) {
        return Vec3.func_72443_a((double)(a.field_72448_b * b.field_72449_c - a.field_72449_c * b.field_72448_b), (double)(a.field_72449_c * b.field_72450_a - a.field_72450_a * b.field_72449_c), (double)(a.field_72450_a * b.field_72448_b - a.field_72448_b * b.field_72450_a));
    }

    @Override
    public boolean landVehicle() {
        return true;
    }

    @Override
    public boolean func_70097_a(DamageSource damagesource, float i) {
        VehicleType type = this.getVehicleType();
        if (this.field_70170_p.field_72995_K || this.field_70128_L || damagesource.field_76373_n.equals("onFire") || damagesource.field_76373_n.equals("inFire") || damagesource.field_76373_n.equals("lava") || damagesource.field_76373_n.equals("arrow") || damagesource.field_76373_n.equals("arrow") || !type.vanillaDamage && damagesource.field_76373_n.equals("player") && this.seats[0] != null && this.seats[0].field_70153_n != null && !type.evilGolem) {
            return true;
        }
        if (damagesource.field_76373_n.equals("player") && damagesource.func_76346_g().field_70122_E && (this.seats[0] == null || this.seats[0].field_70153_n == null) && this.owner == Factions.getFactionFromPlayer((EntityPlayer)damagesource.func_76346_g()) && !type.unpunchable) {
            this.driveableData.seatBelt = "null";
            ItemStack vehicleStack = new ItemStack(type.item, 1, this.driveableData.paintjobID);
            vehicleStack.field_77990_d = new NBTTagCompound();
            this.driveableData.writeToNBT(vehicleStack.field_77990_d);
            this.func_70099_a(vehicleStack, 0.5f);
            this.func_70106_y();
        }
        float poopoo = 1.0f;
        if (damagesource.field_76373_n.equals("explosion")) {
            poopoo = type.explosionResistance;
        }
        return super.func_70097_a(damagesource, i * poopoo);
    }

    public VehicleType getVehicleType() {
        return VehicleType.getVehicle(this.driveableType);
    }

    @Override
    public float getPlayerRoll() {
        return this.axes.getRoll();
    }

    public float getAvgWheelSpeedXYZ() {
        float speed = (float)(this.wheels[0].getSpeedXYZ() + this.wheels[1].getSpeedXYZ() + this.wheels[2].getSpeedXYZ() + this.wheels[3].getSpeedXYZ()) / 4.0f;
        return speed;
    }

    public void Recoil() {
    }

    @Override
    protected void dropItemsOnPartDeath(Vector3f midpoint, DriveablePart part) {
    }

    @Override
    public String getBombInventoryName() {
        return "Mines";
    }

    @Override
    public String getMissileInventoryName() {
        return "Shells";
    }

    @Override
    public boolean hasMouseControlMode() {
        return false;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public EntityLivingBase getScopeCamera() {
        VehicleType type = this.getVehicleType();
        return type.hasGunsightPos && this.aiming ? this.camera : null;
    }

    public boolean hasAllTyres() {
        boolean tyres = true;
        if (!this.isPartHealthy(EnumDriveablePart.frontLeftWheel)) {
            tyres = false;
        }
        if (!this.isPartHealthy(EnumDriveablePart.frontRightWheel)) {
            tyres = false;
        }
        if (!this.isPartHealthy(EnumDriveablePart.backLeftWheel)) {
            tyres = false;
        }
        if (!this.isPartHealthy(EnumDriveablePart.backRightWheel)) {
            tyres = false;
        }
        return tyres;
    }

    public boolean hasBothTracks() {
        boolean tracks = true;
        if (!this.isPartHealthy(EnumDriveablePart.leftTrack)) {
            tracks = false;
        }
        if (!this.isPartHealthy(EnumDriveablePart.rightTrack)) {
            tracks = false;
        }
        return tracks;
    }

    @Override
    public void func_70106_y() {
        super.func_70106_y();
        for (EntityWheel wheel : this.wheels) {
            if (wheel == null) continue;
            wheel.func_70106_y();
        }
    }
}

