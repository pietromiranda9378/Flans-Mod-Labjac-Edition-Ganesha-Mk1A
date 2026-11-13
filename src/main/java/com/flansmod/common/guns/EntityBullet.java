/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.network.ByteBufUtils
 *  cpw.mods.fml.common.registry.GameRegistry
 *  cpw.mods.fml.common.registry.IEntityAdditionalSpawnData
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 *  org.lwjgl.input.Keyboard
 */
package com.flansmod.common.guns;

import com.flansmod.api.IEntityBullet;
import com.flansmod.client.ClientShotPrediction;
import com.flansmod.client.KeyInputHandler;
import com.flansmod.client.ProNavDebugTrailRenderer;
import com.flansmod.client.debug.EntityDebugDot;
import com.flansmod.client.particle.EntityTracerBeamFX;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.RotatedAxes;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.EntityVehicle;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.driveables.mechas.EntityMecha;
import com.flansmod.common.entity.EntityFlansBot;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.DroneFlightController;
import com.flansmod.common.guns.EntityAAGun;
import com.flansmod.common.guns.EntityDamageSourceFlans;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.EntityGuidanceWire;
import com.flansmod.common.guns.EntityMG;
import com.flansmod.common.guns.EntityShootable;
import com.flansmod.common.guns.FlansModExplosion;
import com.flansmod.common.guns.GunFireState;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ProjectileChunkManager;
import com.flansmod.common.guns.ProportionalNavigation;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.guns.raytracing.BlockHit;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.CustomBlockRaytracing;
import com.flansmod.common.guns.raytracing.DriveableHit;
import com.flansmod.common.guns.raytracing.EntityHit;
import com.flansmod.common.guns.raytracing.EnumHitboxType;
import com.flansmod.common.guns.raytracing.ExperimentalHitDetection;
import com.flansmod.common.guns.raytracing.PlayerBulletHit;
import com.flansmod.common.guns.raytracing.PlayerHitbox;
import com.flansmod.common.guns.raytracing.PlayerSnapshot;
import com.flansmod.common.network.PacketBulletDebugHit;
import com.flansmod.common.network.PacketFlak;
import com.flansmod.common.network.PacketHitMarker;
import com.flansmod.common.network.PacketManualGuidance;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPassiveAPS;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.network.PacketProNavState;
import com.flansmod.common.network.PacketShakeRecoil;
import com.flansmod.common.network.PacketTopAttackState;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.types.InfoType;
import com.flansmod.common.vector.Vector3f;
import com.hfr.entity.logic.EntityNuclearBlast;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.IEntityAdditionalSpawnData;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

public class EntityBullet
extends EntityShootable
implements IEntityAdditionalSpawnData,
IEntityBullet {
    private static int bulletLife = 600;
    private static final double PASSIVE_APS_MIN_RANGE = 10.0;
    private static final double PASSIVE_APS_FRONT_DOT = 0.0;
    private static final int PASSIVE_APS_AIM_TIMEOUT_TICKS = 60;
    private static final int FLY_OVER_TOP_ATTACK_NONE = 0;
    private static final int FLY_OVER_TOP_ATTACK_TERMINAL = 1;
    public Entity owner;
    private UUID chunkLoadingOwnerId;
    private DroneFlightController droneFlightController;
    public float droneRenderRoll;
    public float prevDroneRenderRoll;
    private int lastManualGuidanceTick = -1000;
    private boolean passiveAPSDisrupted;
    private int passiveAPSSeed;
    private int passiveAPSTicks;
    private EntityVehicle pendingPassiveAPSVehicle;
    private Vector3f pendingPassiveAPSLaunchPoint;
    private int pendingPassiveAPSSeed;
    private int pendingPassiveAPSWaitTicks;
    private int flyOverTopAttackState = 0;
    private EntityDriveable flyOverTopAttackTarget;
    private Vector3f flyOverTopAttackAimPoint;
    private boolean flyOverTopAttackSpent;
    private EntityDriveable flyOverTopAttackRejectedTarget;
    private int flyOverTopAttackRetargetCooldown;
    private boolean manualHoverCommand;
    private float manualDroneCollectiveCommand;
    private float manualDroneYawCommand;
    private static EntityBullet localRotorcraftDrone;
    private EntityGuidanceWire guidanceWire;
    private Set<Integer> suppressedPlayerIds;
    private boolean localDroneAimInitialized;
    private float localDroneAimYaw;
    private float localDroneAimPitch;
    private int ticksInAir = 0;
    public BulletType type;
    public Vector3f ownerPos = null;
    public Vector3f ownerLook = null;
    public InfoType firedFrom;
    public float damage;
    public boolean shotgun = false;
    public int pingOfShooter = 0;
    private long playerRewindNanos;
    private boolean experimentalHandheld;
    private boolean continuousBallistics;
    public int shotSequence;
    public long shotReceiptNanos;
    private HashSet<Integer> experimentalPlayersHit;
    public boolean detonated = false;
    public boolean Braking = false;
    public Entity lockedOnTo;
    private Entity proNavPreviousTarget;
    private boolean proNavLockLost;
    private double[] proNavVelocity;
    private int proNavLastSentTarget = Integer.MIN_VALUE;
    private volatile ProNavSnapshot pendingProNavSnapshot;
    private int proNavLastServerTick = -1;
    private int proNavClientTargetId = -1;
    private int proNavExtrapolationTicks;
    private double proNavServerX;
    private double proNavServerY;
    private double proNavServerZ;
    private boolean proNavDebugImpactSent;
    public double prevDistanceToEntity = 0.0;
    public int cnt;
    public boolean toggleLock = false;
    public double lockedOnToSpeed = 0.0;
    public double thisSpeed = 0.0;
    public int closeCount = 0;
    public int soundTime = 0;
    public float speedA;
    public float truePen;
    public boolean isHEAT;
    public boolean isSword = false;
    public String missNoise = "bulletFlyby";
    public boolean radarVisible = false;
    public boolean entityMissileRadarVisible = false;
    public boolean evilBullet = false;
    public boolean useAlternateModel = false;
    public boolean tracerBeamActive = false;
    public int impactX;
    public int impactY;
    public int impactZ;
    public boolean isFirstPositionSetting = false;
    public boolean isPositionUpper = true;
    public boolean lastHitHeadshot = false;
    public int lastHitPenAmount = 0;
    public boolean lastPlayerDamageConfirmed = false;
    public boolean lockAttempted = false;
    public float penetratingPower;
    public int submunitionDelay = 20;
    public boolean hasSetSubDelay = false;
    public boolean hasSetVLSDelay = false;
    public int VLSDelay = 0;
    public Vector3f lookVector;
    public Vector3f initialPos;
    public boolean hasSetLook = false;
    public float maxspeed;
    public float initialX;
    public float initialY;
    public float initialZ;
    boolean shotDown = false;

    public ShootableType getType() {
        return this.type;
    }

    public boolean markPlayerSuppressed(int playerEntityId) {
        if (this.suppressedPlayerIds == null) {
            this.suppressedPlayerIds = new HashSet<Integer>(2);
        }
        return this.suppressedPlayerIds.add(playerEntityId);
    }

    public EntityBullet(World world) {
        super(world);
        this.func_70105_a(0.5f, 0.5f);
    }

    private EntityBullet(World world, EntityLivingBase shooter, float gunDamage, BulletType bulletType, InfoType shotFrom) {
        this(world);
        this.owner = shooter;
        if (shooter instanceof EntityPlayer) {
            this.chunkLoadingOwnerId = shooter.func_110124_au();
        }
        if (shooter instanceof EntityPlayerMP) {
            this.pingOfShooter = ((EntityPlayerMP)shooter).field_71138_i;
        }
        this.playerRewindNanos = GunFireState.rewindNanos(this.pingOfShooter, TeamsManager.autoBLTSS ? 0 : TeamsManager.bulletSnapshotMin, TeamsManager.autoBLTSS ? 50 : TeamsManager.bulletSnapshotDivisor, TeamsManager.bulletSnapshotMax);
        this.type = bulletType;
        this.firedFrom = shotFrom;
        this.damage = gunDamage;
        this.penetratingPower = this.type.penetratingPower;
        this.func_70105_a(bulletType.hitBoxSize, bulletType.hitBoxSize);
    }

    public EntityBullet(World world, EntityLivingBase shooter, float spread, float gunDamage, BulletType type1, float speed, boolean shot, InfoType shotFrom, float Xoffset, float Yoffset, float Zoffset) {
        this(world, Vec3.func_72443_a((double)(shooter.field_70165_t - (double)(MathHelper.func_76134_b((float)(shooter.field_70177_z / 180.0f * (float)Math.PI)) * Zoffset) - (double)(MathHelper.func_76134_b((float)(shooter.field_70125_A / 180.0f * (float)Math.PI)) * MathHelper.func_76126_a((float)(shooter.field_70177_z / 180.0f * (float)Math.PI)) * Xoffset)), (double)(shooter.field_70163_u + (double)Yoffset + (double)shooter.func_70047_e() - (double)(MathHelper.func_76126_a((float)(shooter.field_70125_A / 180.0f * (float)Math.PI)) * Xoffset)), (double)(shooter.field_70161_v + (double)(MathHelper.func_76134_b((float)(shooter.field_70125_A / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(shooter.field_70177_z / 180.0f * (float)Math.PI)) * Xoffset) - (double)(MathHelper.func_76126_a((float)(shooter.field_70177_z / 180.0f * (float)Math.PI)) * Zoffset))), shooter.field_70177_z, shooter.field_70125_A, shooter, spread, gunDamage, type1, speed, shotFrom);
        this.shotgun = shot;
        this.continuousBallistics = this.experimentalHandheld = !world.field_72995_K && shooter instanceof EntityPlayerMP && shooter.field_70154_o == null && this.canInheritShooterMotion() && !this.type.swordEnergy && this.type.explosionRadius <= 0.0f && !this.type.hasSubmunitions && !this.type.depthCharge && !this.type.modernTorpedo && !this.type.rotorcraftDroneFlight && !this.type.TPVdrone && !this.type.trueManual && !this.type.selfGuided;
    }

    public void catchUpNetworkDelay(int ticks) {
        if (!this.experimentalHandheld || this.field_70170_p.field_72995_K) {
            return;
        }
        for (int i = 0; i < Math.min(2, Math.max(0, ticks)) && !this.field_70128_L; ++i) {
            this.func_70071_h_();
        }
    }

    public void traceShot(String event) {
        if (!Boolean.getBoolean("flans.hitreg.debug") || this.shotSequence <= 0 || this.field_70170_p == null || this.field_70170_p.field_72995_K) {
            return;
        }
        long elapsedMs = this.shotReceiptNanos == 0L ? -1L : Math.max(0L, (System.nanoTime() - this.shotReceiptNanos) / 1000000L);
        FlansMod.log("[HitReg] shot=" + this.shotSequence + " event=" + event + " elapsedServerMs=" + elapsedMs + " ping=" + this.pingOfShooter + " ticks=" + this.field_70173_aa + " pos=" + this.field_70165_t + "," + this.field_70163_u + "," + this.field_70161_v);
    }

    public EntityBullet(World world, Vec3 origin, float yaw, float pitch, EntityLivingBase shooter, float spread, float gunDamage, BulletType type1, InfoType shotFrom) {
        this(world, origin, yaw, pitch, shooter, spread, gunDamage, type1, 3.0f, shotFrom);
    }

    public EntityBullet(World world, Vec3 origin, float yaw, float pitch, EntityLivingBase shooter, float spread, float gunDamage, BulletType type1, float speed, InfoType shotFrom) {
        this(world, shooter, gunDamage, type1, shotFrom);
        this.func_70012_b(origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, yaw, pitch);
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70129_M = 0.0f;
        this.field_70159_w = -MathHelper.func_76126_a((float)(this.field_70177_z / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(this.field_70125_A / 180.0f * (float)Math.PI));
        this.field_70179_y = MathHelper.func_76134_b((float)(this.field_70177_z / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(this.field_70125_A / 180.0f * (float)Math.PI));
        this.field_70181_x = -MathHelper.func_76126_a((float)(this.field_70125_A / 180.0f * 3.141593f));
        this.setArrowHeading(this.field_70159_w, this.field_70181_x, this.field_70179_y, spread / 2.0f, speed);
    }

    public EntityBullet(World world, Vector3f origin, Vector3f direction, EntityLivingBase shooter, float spread, float gunDamage, BulletType type1, float speed, InfoType shotFrom) {
        this(world, shooter, gunDamage, type1, shotFrom);
        this.damage = gunDamage;
        this.func_70107_b(origin.x, origin.y, origin.z);
        this.field_70159_w = direction.x;
        this.field_70181_x = direction.y;
        this.field_70179_y = direction.z;
        this.setArrowHeading(this.field_70159_w, this.field_70181_x, this.field_70179_y, spread, speed);
    }

    public EntityBullet(World world, Vector3f origin, Vector3f direction, EntityLivingBase shooter, float spread, float gunDamage, BulletType type1, float speed, InfoType shotFrom, Boolean ai) {
        this(world, shooter, gunDamage, type1, shotFrom);
        this.damage = gunDamage;
        this.evilBullet = ai;
        this.func_70107_b(origin.x, origin.y, origin.z);
        this.field_70159_w = direction.x;
        this.field_70181_x = direction.y;
        this.field_70179_y = direction.z;
        this.setArrowHeading(this.field_70159_w, this.field_70181_x, this.field_70179_y, spread, speed);
    }

    public EntityBullet(World world, Vec3 origin, float yaw, float pitch, double motX, double motY, double motZ, EntityLivingBase shooter, float gunDamage, BulletType type1, InfoType shotFrom) {
        this(world, shooter, gunDamage, type1, shotFrom);
        this.func_70012_b(origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, yaw, pitch);
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70129_M = 0.0f;
        this.field_70159_w = motX;
        this.field_70181_x = motY;
        this.field_70179_y = motZ;
    }

    protected void func_70088_a() {
    }

    public void setArrowHeading(double d, double d1, double d2, float spread, float speed) {
        float f2 = MathHelper.func_76133_a((double)(d * d + d1 * d1 + d2 * d2));
        d /= (double)f2;
        d1 /= (double)f2;
        d2 /= (double)f2;
        d *= (double)speed;
        d1 *= (double)speed;
        d2 *= (double)speed;
        this.field_70159_w = d += this.field_70146_Z.nextGaussian() * 0.005 * (double)spread * (double)speed;
        this.field_70181_x = d1 += this.field_70146_Z.nextGaussian() * 0.005 * (double)spread * (double)speed;
        this.field_70179_y = d2 += this.field_70146_Z.nextGaussian() * 0.005 * (double)spread * (double)speed;
        float f3 = MathHelper.func_76133_a((double)(d * d + d2 * d2));
        this.field_70126_B = this.field_70177_z = (float)(Math.atan2(d, d2) * 180.0 / 3.1415927410125732);
        this.field_70127_C = this.field_70125_A = (float)(Math.atan2(d1, f3) * 180.0 / 3.1415927410125732);
    }

    private void getLockOnTarget() {
        if (this.type.selfGuided && (this.type.lockOnToPlanes || this.type.lockOnToVehicles || this.type.lockOnToMechas || this.type.lockOnToLivings || this.type.lockOnToPlayers)) {
            Vector3f motionVec = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
            Entity closestEntity = null;
            float closestAngle = this.type.maxLockOnAngle * (float)Math.PI / 180.0f;
            for (Object obj : this.field_70170_p.field_72996_f) {
                Entity entity = (Entity)obj;
                String etype = entity.getEntityData().func_74779_i("EntityType");
                if (!(this.type.lockOnToMechas && entity instanceof EntityMecha || this.type.lockOnToVehicles && entity instanceof EntityVehicle || this.type.lockOnToVehicles && etype.equals("Vehicle") || this.type.lockOnToPlanes && entity instanceof EntityPlane || this.type.lockOnToPlanes && etype.equals("Plane") || this.type.lockOnToPlayers && entity instanceof EntityPlayer) && (!this.type.lockOnToLivings || !(entity instanceof EntityLivingBase))) continue;
                Vector3f relPosVec = new Vector3f(entity.field_70165_t - this.field_70165_t, entity.field_70163_u - this.field_70163_u, entity.field_70161_v - this.field_70161_v);
                float angle = Math.abs(Vector3f.angle(motionVec, relPosVec));
                Vector3f missileDirection = (Vector3f)motionVec.normalise();
                Vector3f targetDirection = (Vector3f)new Vector3f(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y).normalise();
                boolean rearLock = false;
                if (Math.abs(missileDirection.x - targetDirection.x) < 0.5f && Math.abs(missileDirection.y - targetDirection.y) < 0.5f && Math.abs(missileDirection.z - targetDirection.z) < 0.5f) {
                    rearLock = true;
                }
                if (angle < closestAngle && !this.type.earlyInfrared || this.type.infiniteAngle || angle < closestAngle && this.type.earlyInfrared && rearLock) {
                    closestEntity = entity;
                    closestAngle = angle;
                }
                if (!(entity instanceof EntityDriveable)) continue;
                EntityDriveable victim = (EntityDriveable)entity;
                float noisiness = 0.0f;
                if (victim.throttle > 0.0f) {
                    noisiness = victim.throttle;
                }
                if (victim.throttle < 0.0f) {
                    noisiness = Math.abs(victim.throttle) / 2.0f;
                }
                if (victim.getDriveableType().hasRadar && victim.activeRadar && this.type.antiRadiation) {
                    closestEntity = entity;
                    closestAngle = angle;
                }
                if (this.owner != null && (this.owner.field_70154_o == null || victim == this.owner.field_70154_o) && this.owner.func_70115_ae() || !this.type.modernTorpedo || !this.func_70090_H() || !(this.type.ASWminRange + this.type.seekerRange * noisiness > relPosVec.length())) continue;
                closestEntity = entity;
                closestAngle = angle;
            }
            if (closestEntity != null) {
                this.lockedOnTo = closestEntity;
                if (this.owner != null && this.owner instanceof EntityPlayer && this.lockedOnTo instanceof EntityDriveable && !this.field_70170_p.field_72995_K) {
                    EntityDriveable target = (EntityDriveable)this.lockedOnTo;
                    EntityPlayer human = (EntityPlayer)this.owner;
                    human.func_145747_a((IChatComponent)new ChatComponentText(this.type.name + " has successfully locked onto " + target.getDriveableType().name));
                }
            }
        }
    }

    public void func_70016_h(double d, double d1, double d2) {
        this.field_70159_w = d;
        this.field_70181_x = d1;
        this.field_70179_y = d2;
        if (this.field_70127_C == 0.0f && this.field_70126_B == 0.0f) {
            float f = MathHelper.func_76133_a((double)(d * d + d2 * d2));
            this.field_70126_B = this.field_70177_z = (float)(Math.atan2(d, d2) * 180.0 / 3.1415927410125732);
            this.field_70127_C = this.field_70125_A = (float)(Math.atan2(d1, f) * 180.0 / 3.1415927410125732);
            this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A);
        }
    }

    private static float calculateHitLambda(Vector3f hitOffset, Vector3f travel) {
        double travelLengthSq = travel.x * travel.x + travel.y * travel.y + travel.z * travel.z;
        if (travelLengthSq < 1.0E-12) {
            return 1.0f;
        }
        double lambda = (double)(hitOffset.x * travel.x + hitOffset.y * travel.y + hitOffset.z * travel.z) / travelLengthSq;
        return (float)Math.max(0.0, Math.min(1.0, lambda));
    }

    private static int addValidHits(List<BulletHit> destination, List<? extends BulletHit> candidates) {
        int added = 0;
        for (BulletHit bulletHit : candidates) {
            if (bulletHit == null || !(bulletHit.intersectTime >= 0.0f) || !(bulletHit.intersectTime <= 1.0f)) continue;
            destination.add(bulletHit);
            ++added;
        }
        return added;
    }

    void applyPlayerHit(PlayerBulletHit hit) {
        int previousPen = this.lastHitPenAmount;
        boolean previousHead = this.lastHitHeadshot;
        this.penetratingPower = hit.hitbox.hitByBullet(this, this.penetratingPower);
        if (hit.hitbox.type == EnumHitboxType.NEARBY) {
            this.lastHitPenAmount = previousPen;
            this.lastHitHeadshot = previousHead;
        }
    }

    private void showDebugHit(float x, float y, float z, float red, float green, float blue) {
        if (this.field_70170_p.field_72995_K) {
            if (!(!FlansMod.DEBUG || this.owner instanceof EntityPlayer && FlansMod.proxy.isThePlayer((EntityPlayer)this.owner))) {
                this.field_70170_p.func_72838_d((Entity)new EntityDebugDot(this.field_70170_p, new Vector3f(x, y, z), 1000, red, green, blue));
            }
        } else if (this.owner instanceof EntityPlayerMP && this.owner.getEntityData().func_74767_n("FlansDebug")) {
            FlansMod.getPacketHandler().sendTo(new PacketBulletDebugHit(x, y, z, red, green, blue), (EntityPlayerMP)this.owner);
        }
    }

    private void showDebugHit(BulletHit hit, float red, float green, float blue) {
        this.showDebugHit((float)(this.field_70165_t + this.field_70159_w * (double)hit.intersectTime), (float)(this.field_70163_u + this.field_70181_x * (double)hit.intersectTime), (float)(this.field_70161_v + this.field_70179_y * (double)hit.intersectTime), red, green, blue);
    }

    private void sendProNavDebugImpact(double x, double y, double z) {
        if (this.field_70170_p == null || this.field_70170_p.field_72995_K || this.type == null || this.proNavDebugImpactSent || this.type.weaponType != EnumWeaponType.MISSILE && !this.type.proNavDebugTrail) {
            return;
        }
        if (this.type.proNavDebugTrail) {
            PacketProNavState.sendImpact(this, x, y, z);
        } else {
            PacketProNavState.sendF10Impact(this, x, y, z);
        }
        this.proNavDebugImpactSent = true;
    }

    public void func_70071_h_() {
        MovingObjectPosition hit;
        float speed;
        int effectiveBulletLife;
        super.func_70071_h_();
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        if (this.type == null) {
            FlansMod.log("EntityBullet.onUpdate() Error: BulletType is null (" + this + ")");
            this.func_70106_y();
            return;
        }
        boolean proNav = this.type.usesProportionalNavigation();
        if (proNav && this.field_70170_p.field_72995_K) {
            this.updateProNavClient();
            return;
        }
        if (!this.field_70170_p.field_72995_K && this.type.hasLine && this.owner instanceof EntityPlayer && this.guidanceWire == null) {
            this.guidanceWire = new EntityGuidanceWire(this.field_70170_p, this.owner, this);
            this.field_70170_p.func_72838_d((Entity)this.guidanceWire);
        }
        if (!this.field_70170_p.field_72995_K && (this.type.projectileChunkLoading || this.type.rotorcraftDroneFlight) && this.owner instanceof EntityPlayer && this.owner.field_70128_L) {
            this.owner = null;
        }
        if (this.type.rotorcraftDroneFlight) {
            if (this.field_70170_p.field_72995_K && this.owner == Minecraft.func_71410_x().field_71439_g) {
                localRotorcraftDrone = this;
            }
            this.field_70126_B = this.field_70177_z;
            this.field_70127_C = this.field_70125_A;
            if (this.droneFlightController == null) {
                this.droneFlightController = new DroneFlightController();
            }
            this.droneFlightController.update(this);
            if (this.field_70128_L) {
                return;
            }
        }
        if (!proNav && !this.field_70170_p.field_72995_K && this.type.projectileChunkLoading && !ProjectileChunkManager.INSTANCE.prepare(this)) {
            this.quietlyRemoveForChunkLoading();
            return;
        }
        if (!(proNav && this.proNavLockLost || this.field_70173_aa != this.type.lockonDelay || this.type.modernTorpedo || !this.type.selfGuided)) {
            this.getLockOnTarget();
        }
        if (!(proNav && this.proNavLockLost || this.type.selfGuided || this.lockedOnTo != null || this.owner == null || !(this.owner instanceof EntityPlayer))) {
            EntityPlayer Master = (EntityPlayer)this.owner;
            if (Master.field_70154_o != null && Master.field_70154_o instanceof EntitySeat && ((EntitySeat)Master.field_70154_o).driveable != null) {
                EntityDriveable MasterPlane = ((EntitySeat)Master.field_70154_o).driveable;
                if (MasterPlane.LockedTarget != null && this.lockedOnTo == null) {
                    this.lockedOnTo = MasterPlane.LockedTarget;
                    System.out.println("locked onto: " + this.lockedOnTo);
                    if (MasterPlane.LockedTarget instanceof EntityDriveable) {
                        Master.func_145747_a((IChatComponent)new ChatComponentText(this.type.name + " Has Successfully Locked Onto " + ((EntityDriveable)MasterPlane.LockedTarget).getDriveableType().name));
                    } else {
                        Master.func_145747_a((IChatComponent)new ChatComponentText(this.type.name + " Has Successfully Locked Onto the Target"));
                    }
                }
            }
        }
        if (this.type.modernTorpedo && this.func_70090_H() && !this.lockAttempted) {
            this.getLockOnTarget();
            this.lockAttempted = true;
        }
        if (this.type.despawnTime > 0 && this.field_70173_aa > this.type.despawnTime) {
            this.detonated = true;
            this.func_70106_y();
            return;
        }
        if (this.field_70173_aa < 10) {
            this.truePen = this.type.armorPen;
            this.isHEAT = this.type.HEAT;
            this.isSword = this.type.swordEnergy;
            this.missNoise = this.type.missNoise;
        }
        if (this.truePen > 2.0f && (double)this.truePen > 0.5 * (double)this.type.armorPen) {
            this.truePen -= (float)this.field_70173_aa * this.type.penDecay;
        }
        if (this.type.armorPen > 2 && this.truePen < 2.0f) {
            this.truePen = 2.0f;
        }
        if (!this.hasSetSubDelay && this.type.hasSubmunitions) {
            this.setSubmunitionDelay();
        } else if (this.type.hasSubmunitions) {
            --this.submunitionDelay;
        }
        if (!this.hasSetVLSDelay && this.type.VLS) {
            this.VLSDelay = this.type.VLSTime;
            this.hasSetVLSDelay = true;
        }
        if (this.VLSDelay > 0) {
            --this.VLSDelay;
        }
        if (!this.hasSetLook && this.owner != null) {
            this.lookVector = new Vector3f((float)this.owner.func_70040_Z().field_72450_a, (float)this.owner.func_70040_Z().field_72448_b, (float)this.owner.func_70040_Z().field_72449_c);
            this.initialPos = new Vector3f(this.owner.field_70165_t, this.owner.field_70163_u, this.owner.field_70161_v);
            this.hasSetLook = true;
        }
        this.updatePassiveAPS();
        if (this.updateFlyOverTopAttack()) {
            return;
        }
        if (this.soundTime > 0) {
            --this.soundTime;
        }
        if (this.owner != null) {
            double rangeX = this.owner.field_70165_t - this.field_70165_t;
            double rangeY = this.owner.field_70163_u - this.field_70163_u;
            double rangeZ = this.owner.field_70161_v - this.field_70161_v;
            double range = Math.sqrt(rangeX * rangeX + rangeY * rangeY + rangeZ * rangeZ);
            if (this.type.maxRange != -1 && (double)this.type.maxRange < range) {
                if (this.field_70173_aa > this.type.fuse && this.type.fuse > 0) {
                    this.detonate();
                }
                this.func_70106_y();
            }
        } else if (!(this.type.projectileChunkLoading && FlansMod.enableProjectileChunkLoading || this.type.rotorcraftDroneFlight)) {
            this.func_70106_y();
        }
        ++this.ticksInAir;
        if (this.ticksInAir > this.type.fuse && this.type.fuse > 0 && !this.field_70128_L) {
            this.func_70106_y();
        }
        int n = effectiveBulletLife = this.type.projectileChunkLoading && FlansMod.enableProjectileChunkLoading ? FlansMod.projectileChunkLoadingTicks : bulletLife;
        if (this.field_70173_aa > effectiveBulletLife) {
            this.func_70106_y();
        }
        if (this.field_70128_L) {
            return;
        }
        if (proNav) {
            this.applyProNavGuidance();
            if (this.type.projectileChunkLoading && !ProjectileChunkManager.INSTANCE.prepare(this)) {
                this.quietlyRemoveForChunkLoading();
                return;
            }
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.field_70173_aa > this.type.fuse && this.type.fuse > 0) {
                this.detonate();
            }
            if (this.type.livingProximityTrigger > 0.0f || this.type.driveableProximityTrigger > 0.0f) {
                float checkRadius = Math.max(this.type.livingProximityTrigger, this.type.driveableProximityTrigger);
                List list = this.field_70170_p.func_72839_b((Entity)this, this.field_70121_D.func_72314_b((double)checkRadius, (double)checkRadius, (double)checkRadius));
                for (Object obj : list) {
                    if (obj == this.owner && this.field_70173_aa < 10 || obj instanceof EntityPlayer && this.isRidingOwnersDriveable((Entity)obj) && this.ticksInAir < 20 && !this.evilBullet) continue;
                    if (obj instanceof EntityLivingBase && this.func_70032_d((Entity)obj) < this.type.livingProximityTrigger) {
                        if (TeamsManager.getInstance() != null && TeamsManager.getInstance().currentRound != null && obj instanceof EntityPlayerMP && this.owner instanceof EntityPlayer && !TeamsManager.getInstance().currentRound.gametype.playerAttacked((EntityPlayerMP)obj, (DamageSource)new EntityDamageSourceFlans(this.type.shortName, this, (EntityPlayer)this.owner, this.type, false, false))) continue;
                        if (this.type.damageToTriggerer > 0.0f) {
                            ((EntityLivingBase)obj).func_70097_a(this.getBulletDamage(false), this.type.damageToTriggerer);
                        }
                        FlansMod.proxy.spawnParticle("redstone", this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0);
                        this.detonate();
                        break;
                    }
                    if (obj instanceof EntityDriveable && this.func_70032_d((Entity)obj) < this.type.driveableProximityTrigger) {
                        if (this.type.damageToTriggerer > 0.0f) {
                            ((EntityDriveable)obj).func_70097_a(this.getBulletDamage(false), this.type.damageToTriggerer);
                        }
                        this.detonate();
                        break;
                    }
                    if (!(obj instanceof EntityDriveableWreck) || ((EntityDriveableWreck)((Object)obj)).ignoresBulletCollision() || !(this.func_70032_d((Entity)obj) < this.type.driveableProximityTrigger)) continue;
                    if (this.type.damageToTriggerer > 0.0f) {
                        ((EntityDriveableWreck)((Object)obj)).func_70097_a(this.getBulletDamage(false), this.type.damageToTriggerer);
                    }
                    this.detonate();
                    break;
                }
            }
        }
        ArrayList<BulletHit> hits = new ArrayList<BulletHit>();
        Vector3f origin = new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        Vector3f motion = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
        float hitBoxSize = this.type.hitBoxSize >= 0.0f ? this.type.hitBoxSize : 0.0f;
        this.speedA = speed = motion.length();
        if (this.type.hasSubmunitions && this.submunitionDelay < 0) {
            this.DeploySubmunitions();
            this.submunitionDelay = 9001;
        }
        double broadphasePadding = (double)Math.max(hitBoxSize, DriveableType.maxBulletDetectionRadius) + 2.0;
        boolean useExperimental = this.experimentalHandheld;
        if (useExperimental) {
            broadphasePadding = Math.max(broadphasePadding, (double)hitBoxSize + 1.5 * (1.0 + (double)Math.abs(-5.0f)));
        }
        AxisAlignedBB sweptPath = AxisAlignedBB.func_72330_a((double)(Math.min(this.field_70165_t, this.field_70165_t + this.field_70159_w) - broadphasePadding), (double)(Math.min(this.field_70163_u, this.field_70163_u + this.field_70181_x) - broadphasePadding), (double)(Math.min(this.field_70161_v, this.field_70161_v + this.field_70179_y) - broadphasePadding), (double)(Math.max(this.field_70165_t, this.field_70165_t + this.field_70159_w) + broadphasePadding), (double)(Math.max(this.field_70163_u, this.field_70163_u + this.field_70181_x) + broadphasePadding), (double)(Math.max(this.field_70161_v, this.field_70161_v + this.field_70179_y) + broadphasePadding));
        List nearbyEntities = this.continuousBallistics && this.field_70170_p.field_72995_K ? Collections.emptyList() : this.field_70170_p.func_72839_b((Entity)this, sweptPath);
        long playerHistoryNow = System.nanoTime();
        if (!this.field_70170_p.field_72995_K) {
            for (Object player : this.field_70170_p.field_73010_i) {
                if (nearbyEntities.contains(player)) continue;
                nearbyEntities.add(player);
            }
        }
        for (Object obj : nearbyEntities) {
            if (obj instanceof EntityDriveable) {
                EntityDriveable driveable = (EntityDriveable)obj;
                if (this.flyOverTopAttackState == 1 && driveable == this.flyOverTopAttackTarget) continue;
                EntityPlayer driver = null;
                if (driveable.seats != null && driveable.seats[0] != null && driveable.seats[0].field_70153_n instanceof EntityPlayer) {
                    driver = (EntityPlayer)driveable.seats[0].field_70153_n;
                }
                EntityFlansBot shooterBot = null;
                if (this.owner instanceof EntityFlansBot) {
                    shooterBot = (EntityFlansBot)this.owner;
                }
                if (driveable.isDead() || driveable.isPartOfThis(this.owner) && !this.evilBullet && (!driveable.getDriveableType().evilGolem || this.evilBullet) || driveable.hitboxPartOfThis(this.owner) && !this.evilBullet && (!driveable.getDriveableType().evilGolem || this.evilBullet) || shooterBot != null && shooterBot.ownerName != null && driver != null && driver.getDisplayName() != null && shooterBot.ownerName.equals(driver.getDisplayName()) || !(this.func_70032_d(driveable) <= driveable.getDriveableType().bulletDetectionRadius + speed)) continue;
                if (!(!driveable.getDriveableType().autisticHitDetection || driveable.getDriveableType().evilGolem && this.evilBullet)) {
                    ArrayList<BulletHit> driveableHits = driveable.attackFromBullet(origin, motion, this.evilBullet);
                    if (EntityBullet.addValidHits(hits, driveableHits) != 0) continue;
                    EntityBullet.addValidHits(hits, driveable.attackFromBulletClassic(origin, motion, this.evilBullet));
                    continue;
                }
                if (driveable.getDriveableType().evilGolem && this.evilBullet) continue;
                ArrayList<BulletHit> driveableHiterinos = driveable.attackFromBulletClassic(origin, motion, this.evilBullet);
                EntityBullet.addValidHits(hits, driveableHiterinos);
                continue;
            }
            if (obj instanceof EntityPlayer) {
                MovingObjectPosition mop;
                EntityPlayer player = (EntityPlayer)obj;
                if (useExperimental && (player == this.owner || player.field_70128_L || this.experimentalPlayersHit != null && this.experimentalPlayersHit.contains(player.func_145782_y())) || this.isRidingOwnersDriveable((Entity)player) && this.ticksInAir < 20 && !this.evilBullet) continue;
                PlayerData data = PlayerHandler.getPlayerData(player);
                boolean shouldDoNormalHitDetect = false;
                if (data != null) {
                    if (player.field_70128_L || data.team == Team.spectators || player == this.owner && this.ticksInAir < 20 && !this.evilBullet) continue;
                    PlayerSnapshot snapshot = PlayerSnapshot.closestToTime(data.snapshots, playerHistoryNow - (useExperimental ? GunFireState.rewindNanos(this.pingOfShooter, 0, 50, TeamsManager.bulletSnapshotMax) : this.playerRewindNanos), playerHistoryNow, (long)TeamsManager.bulletSnapshotMax * 1000000L + 50000000L);
                    if (useExperimental && player.field_70154_o == null) {
                        PlayerSnapshot latest = data.snapshots[0];
                        if (snapshot == null || snapshot.player != player || snapshot.dimension != player.field_71093_bK || snapshot.mounted || latest == null || !ExperimentalHitDetection.validMovement(player.field_70165_t - latest.worldX, player.field_70163_u - latest.worldY, player.field_70161_v - latest.worldZ)) {
                            snapshot = new PlayerSnapshot(player);
                        }
                        hits.addAll(ExperimentalHitDetection.trace(snapshot, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70159_w, this.field_70181_x, this.field_70179_y));
                        continue;
                    }
                    if (snapshot == null) {
                        shouldDoNormalHitDetect = true;
                    } else {
                        ArrayList<BulletHit> playerHits = snapshot.raytrace(origin, motion);
                        hits.addAll(playerHits);
                    }
                }
                if (data != null && !shouldDoNormalHitDetect || (mop = player.field_70121_D.func_72314_b((double)hitBoxSize, (double)hitBoxSize, (double)hitBoxSize).func_72327_a(origin.toVec3(), Vec3.func_72443_a((double)(this.field_70165_t + this.field_70159_w), (double)(this.field_70163_u + this.field_70181_x), (double)(this.field_70161_v + this.field_70179_y)))) == null) continue;
                Vector3f hitPoint = new Vector3f(mop.field_72307_f.field_72450_a - this.field_70165_t, mop.field_72307_f.field_72448_b - this.field_70163_u, mop.field_72307_f.field_72449_c - this.field_70161_v);
                float hitLambda = EntityBullet.calculateHitLambda(hitPoint, motion);
                hits.add(new PlayerBulletHit(new PlayerHitbox(player, new RotatedAxes(), new Vector3f(), new Vector3f(), new Vector3f(), EnumHitboxType.BODY), hitLambda));
                continue;
            }
            Entity entity = (Entity)obj;
            if (entity instanceof EntityDriveableWreck && ((EntityDriveableWreck)entity).ignoresBulletCollision() || entity == this || entity == this.owner || this.evilBullet || entity.field_70128_L || entity instanceof EntityItem || entity instanceof EntityXPOrb || entity instanceof EntityArrow || entity.getClass().toString().indexOf("flansmod.") >= 0 && !(entity instanceof EntityAAGun) && !(entity instanceof EntityDriveableWreck) && (!(entity instanceof EntityGrenade) || ((EntityGrenade)entity).type == null || ((EntityGrenade)entity).type.BulletProof) && !(entity instanceof EntityFlansBot) && (!(entity instanceof EntityBullet) || !this.type.CIWSable || ((EntityBullet)entity).owner == this.owner) || entity.getClass().toString().indexOf("holographicdisplays") >= 0) continue;
            AxisAlignedBB bb = entity.field_70121_D.func_72321_a(-(entity.field_70165_t - entity.field_70169_q) * 2.0, -(entity.field_70163_u - entity.field_70167_r) * 2.0, -(entity.field_70161_v - entity.field_70166_s) * 2.0);
            MovingObjectPosition mop = bb.func_72314_b((double)hitBoxSize, (double)hitBoxSize, (double)hitBoxSize).func_72327_a(origin.toVec3(), Vec3.func_72443_a((double)(this.field_70165_t + this.field_70159_w), (double)(this.field_70163_u + this.field_70181_x), (double)(this.field_70161_v + this.field_70179_y)));
            if (entity instanceof EntityFlansBot) {
                EntityFlansBot Troop = (EntityFlansBot)entity;
                if (this.owner instanceof EntityPlayer && Troop != null && Troop.ownerName != null && Troop.ownerName.equals(((EntityPlayer)this.owner).getDisplayName()) || this.owner instanceof EntityFlansBot && ((EntityFlansBot)this.owner).ownerName != null && Troop.ownerName != null && ((EntityFlansBot)this.owner).ownerName.equals(Troop.ownerName)) continue;
            }
            if (useExperimental && entity instanceof EntityLivingBase && entity.field_70154_o == null) {
                if (this.experimentalPlayersHit != null && this.experimentalPlayersHit.contains(entity.func_145782_y())) continue;
                AxisAlignedBB fixed = ExperimentalHitDetection.correctedLivingBox(entity.field_70121_D, entity.field_70165_t - entity.field_70169_q, entity.field_70163_u - entity.field_70167_r, entity.field_70161_v - entity.field_70166_s);
                double t = ExperimentalHitDetection.intersect(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70159_w, this.field_70181_x, this.field_70179_y, fixed.field_72340_a, fixed.field_72338_b, fixed.field_72339_c, fixed.field_72336_d, fixed.field_72337_e, fixed.field_72334_f);
                if (Double.isNaN(t)) continue;
                hits.add(new EntityHit(entity, (float)t));
                continue;
            }
            if (mop == null) continue;
            Vector3f hitPoint = new Vector3f(mop.field_72307_f.field_72450_a - this.field_70165_t, mop.field_72307_f.field_72448_b - this.field_70163_u, mop.field_72307_f.field_72449_c - this.field_70161_v);
            float hitLambda = EntityBullet.calculateHitLambda(hitPoint, motion);
            hits.add(new EntityHit(entity, hitLambda));
        }
        Vec3 posVec = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v);
        Vec3 nextPosVec = Vec3.func_72443_a((double)(this.field_70165_t + this.field_70159_w), (double)(this.field_70163_u + this.field_70181_x), (double)(this.field_70161_v + this.field_70179_y));
        MovingObjectPosition movingObjectPosition = hit = this.continuousBallistics && this.field_70170_p.field_72995_K ? null : CustomBlockRaytracing.func_147447_a(this.field_70170_p, posVec, nextPosVec, false, true, true);
        if (hit != null && hit.field_72313_a != MovingObjectPosition.MovingObjectType.BLOCK) {
            hit = null;
        }
        posVec = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v);
        if (hit != null && this.shouldSkimOverBlockHit(hit)) {
            this.field_70181_x = Math.max(this.field_70181_x, Math.min(0.04, (double)this.type.missileGroundSkimTolerance * 0.25));
            hit = null;
        }
        if (hit != null) {
            Vector3f blockOffset = new Vector3f(hit.field_72307_f.field_72450_a - this.field_70165_t, hit.field_72307_f.field_72448_b - this.field_70163_u, hit.field_72307_f.field_72449_c - this.field_70161_v);
            float lambda = EntityBullet.calculateHitLambda(blockOffset, motion);
            hits.add(new BlockHit(hit, lambda));
        }
        if (!hits.isEmpty()) {
            Collections.sort(hits);
            boolean showCrosshair = false;
            boolean confirmedHeadshot = false;
            this.lastHitPenAmount = 0;
            this.lastHitHeadshot = false;
            for (BulletHit bulletHit : hits) {
                if (this.field_70128_L) break;
                if (bulletHit instanceof DriveableHit) {
                    if (this.type.entityHitSoundEnable) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.field_71093_bK, this.type.hitSound, true);
                        if (this.type.distantDetonateSound != null) {
                            FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.distantDetonateSound, 250.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.type.distantDetonateSoundRange, this.field_71093_bK);
                        }
                    }
                    boolean isFriendly = false;
                    DriveableHit driveableHit = (DriveableHit)bulletHit;
                    driveableHit.driveable.lastAtkEntity = this.owner;
                    driveableHit.driveable.recordVehicleKillAttribution(this.owner, this.type, 0);
                    if (TeamsManager.getInstance().currentRound != null) {
                        Team attackerTeam = null;
                        if (this.owner instanceof EntityPlayer) {
                            EntitySeat[] dataAttacker = PlayerHandler.getPlayerData((EntityPlayer)this.owner);
                            if (dataAttacker != null) {
                                attackerTeam = dataAttacker.team;
                            }
                        } else if (this.owner instanceof EntityFlansBot) {
                            attackerTeam = ((EntityFlansBot)this.owner).masterTeam;
                        }
                        for (EntitySeat seat : driveableHit.driveable.seats) {
                            PlayerData dataDriver;
                            if (seat.field_70153_n == null || !(seat.field_70153_n instanceof EntityPlayerMP) || (dataDriver = PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayerMP)seat.field_70153_n))) == null || dataDriver.team == null || attackerTeam == null || !dataDriver.team.shortName.equals(attackerTeam.shortName)) continue;
                            isFriendly = true;
                        }
                    }
                    if (!this.field_70170_p.field_72995_K && this.owner instanceof EntityPlayer) {
                        showCrosshair = true;
                    }
                    if (this.type != null && this.type.swordEnergy && this.driveable != null && this.driveable.getDriveableType() != null && this.driveable.getDriveableType().canStab || !this.type.swordEnergy && (!(this.driveable instanceof EntityVehicle) || !((EntityVehicle)this.driveable).getVehicleType().evilGolem || !this.evilBullet)) {
                        this.penetratingPower = isFriendly && !TeamsManager.getInstance().currentRound.gametype.getFriendlyFire() ? 0.0f : driveableHit.driveable.bulletHit(this, driveableHit, this.penetratingPower);
                    }
                    if (this.type.canSpotEntityDriveable) {
                        driveableHit.driveable.setEntityMarker(200);
                    }
                    this.showDebugHit(driveableHit, 0.0f, this.penetratingPower > 0.0f ? 1.0f : 0.0f, 1.0f);
                    if (this.type.moonstone && !driveableHit.driveable.Evolving) {
                        ItemStack evolutionStack = InfoType.getRecipeElement(this.type.Evolution, 1);
                        Item evolutionTarget = evolutionStack.func_77973_b();
                        if (evolutionTarget instanceof ItemVehicle && driveableHit.driveable != null && driveableHit.driveable.driveableType.equals(this.type.PreEvolution) && driveableHit.driveable instanceof EntityVehicle) {
                            EntityVehicle Target2 = (EntityVehicle)driveableHit.driveable;
                            Target2.evolution = this.type.Evolution;
                            Target2.Evolving = true;
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, "Evolve", false);
                        } else {
                            EntityPlayer human = (EntityPlayer)this.owner;
                            human.func_145747_a((IChatComponent)new ChatComponentText("Invalid upgrade target, you just wasted an upgrade kit :)"));
                            this.func_70106_y();
                        }
                    }
                } else if (bulletHit instanceof PlayerBulletHit) {
                    PlayerBulletHit playerHit = (PlayerBulletHit)bulletHit;
                    boolean suppressionOnly = playerHit.hitbox.type == EnumHitboxType.NEARBY;
                    boolean bodyHit = ExperimentalHitDetection.isBody(playerHit.hitbox.type);
                    if (useExperimental && ExperimentalHitDetection.isBody(playerHit.hitbox.type)) {
                        if (this.experimentalPlayersHit == null) {
                            this.experimentalPlayersHit = new HashSet();
                        }
                        if (!this.experimentalPlayersHit.add(playerHit.hitbox.player.func_145782_y())) continue;
                    }
                    if (bodyHit && this.type.entityHitSoundEnable) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.field_71093_bK, this.type.hitSound, true);
                    }
                    this.lastPlayerDamageConfirmed = false;
                    if (bodyHit) {
                        this.lastHitHeadshot = false;
                    }
                    this.applyPlayerHit(playerHit);
                    if (bodyHit && this.lastPlayerDamageConfirmed && !this.field_70170_p.field_72995_K && this.owner instanceof EntityPlayer) {
                        showCrosshair = true;
                        confirmedHeadshot |= this.lastHitHeadshot;
                    }
                    this.showDebugHit(playerHit, 1.0f, 0.0f, 0.0f);
                    if (suppressionOnly) {
                        continue;
                    }
                } else if (bulletHit instanceof EntityHit) {
                    EntityHit entityHit = (EntityHit)bulletHit;
                    if (useExperimental && entityHit.entity instanceof EntityLivingBase) {
                        if (this.experimentalPlayersHit == null) {
                            this.experimentalPlayersHit = new HashSet();
                        }
                        if (!this.experimentalPlayersHit.add(entityHit.entity.func_145782_y())) continue;
                    }
                    if (this.type.entityHitSoundEnable) {
                        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.field_71093_bK, this.type.hitSound, true);
                        if (this.type.distantDetonateSound != null) {
                            FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.distantDetonateSound, 250.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.type.distantDetonateSoundRange, this.field_71093_bK);
                        }
                    }
                    if (!this.field_70170_p.field_72995_K && this.owner instanceof EntityPlayer) {
                        showCrosshair = true;
                    }
                    float d = this.damage;
                    if (entityHit.entity instanceof EntityBullet && this.type.CIWSable && ((EntityBullet)entityHit.entity).owner != this.owner) {
                        this.shotDown = true;
                    }
                    if (entityHit.entity instanceof EntityLivingBase) {
                        d = this.field_70173_aa > this.type.dynamicBulletDelay ? (d *= this.type.dynamicDamage) : (d *= this.type.damageVsLiving);
                        if (entityHit.entity != this.owner && !(entityHit.entity instanceof EntityFlansBot) || !this.evilBullet || entityHit.entity != this.owner) {
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.blood", entityHit.entity.field_70165_t, entityHit.entity.field_70163_u + 1.0, entityHit.entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 150.0f, this.field_71093_bK);
                        }
                        if (entityHit.entity instanceof EntityFlansBot) {
                            EntityFlansBot NPC = (EntityFlansBot)entityHit.entity;
                            float armor = 0.0f;
                            float coverage = 0.0f;
                            float Dice = (float)Math.random();
                            armor = NPC.type.armor;
                            coverage = NPC.type.coverage;
                            if (Dice < coverage) {
                                if (this.truePen < 0.7f * armor) {
                                    d = 0.0f;
                                    FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("crit", entityHit.entity.field_70165_t, entityHit.entity.field_70163_u + 1.0, entityHit.entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 150.0f, this.field_71093_bK);
                                } else {
                                    d = this.truePen < armor ? (d *= 0.5f) : (d *= 0.95f);
                                }
                            }
                        }
                        if (d > 40.0f) {
                            PacketPlaySound.sendSoundPacket(entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 15.0, this.field_71093_bK, "goreDeath", true);
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", entityHit.entity.field_70165_t, entityHit.entity.field_70163_u - 4.0, entityHit.entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 150.0f, this.field_71093_bK);
                        }
                    } else {
                        d = this.field_70173_aa > this.type.dynamicBulletDelay ? (d *= this.type.dynamicDamage) : (d *= this.type.damageVsEntity);
                        if (d > 40.0f) {
                            PacketPlaySound.sendSoundPacket(entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 15.0, this.field_71093_bK, "goreDeath", true);
                            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.overkill", entityHit.entity.field_70165_t, entityHit.entity.field_70163_u - 4.0, entityHit.entity.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 150.0f, this.field_71093_bK);
                            if (entityHit.entity instanceof EntityPlayer) {
                                if (d > 123.0f) {
                                    PacketPlaySound.sendSoundPacket(entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 15.0, this.field_71093_bK, "deathOverkillLong", true);
                                } else if (d > 69.0f) {
                                    PacketPlaySound.sendSoundPacket(entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 15.0, this.field_71093_bK, "deathOverkill", true);
                                } else {
                                    PacketPlaySound.sendSoundPacket(entityHit.entity.field_70165_t, entityHit.entity.field_70163_u, entityHit.entity.field_70161_v, 15.0, this.field_71093_bK, "deathOverkillTom", true);
                                }
                            }
                        }
                    }
                    if (entityHit.entity.func_70097_a(this.getBulletDamage(false), d) && entityHit.entity instanceof EntityLivingBase) {
                        EntityLivingBase living = (EntityLivingBase)entityHit.entity;
                        for (PotionEffect effect : this.type.hitEffects) {
                            living.func_70690_d(new PotionEffect(effect));
                        }
                        ++living.field_70720_be;
                        living.field_70172_ad = living.field_70771_an / 2;
                    }
                    if (this.type.setEntitiesOnFire) {
                        entityHit.entity.func_70015_d(20);
                    }
                    this.penetratingPower -= 1.0f;
                    this.showDebugHit(entityHit, 1.0f, 1.0f, 0.0f);
                    if (FlansMod.DEBUG) {
                        FlansMod.log(entityHit.entity.toString() + ": d=" + d + ": damage=" + this.damage + ": type.damageVsEntity=" + this.type.damageVsEntity);
                    }
                } else if (bulletHit instanceof BlockHit) {
                    BlockHit blockHit = (BlockHit)bulletHit;
                    this.traceShot("block_intersection");
                    MovingObjectPosition raytraceResult = blockHit.raytraceResult;
                    this.sendProNavDebugImpact(raytraceResult.field_72307_f.field_72450_a, raytraceResult.field_72307_f.field_72448_b, raytraceResult.field_72307_f.field_72449_c);
                    int xTile = raytraceResult.field_72311_b;
                    int yTile = raytraceResult.field_72312_c;
                    int zTile = raytraceResult.field_72309_d;
                    this.showDebugHit((float)raytraceResult.field_72307_f.field_72450_a, (float)raytraceResult.field_72307_f.field_72448_b, (float)raytraceResult.field_72307_f.field_72449_c, 0.0f, 1.0f, 0.0f);
                    Block block = this.field_70170_p.func_147439_a(xTile, yTile, zTile);
                    Material mat = block.func_149688_o();
                    if (this.type.breaksGlass && mat == Material.field_151592_s && TeamsManager.canBreakGlass) {
                        this.field_70170_p.func_147468_f(xTile, yTile, zTile);
                        FlansMod.proxy.playBlockBreakSound(xTile, yTile, zTile, block, this.field_71093_bK);
                    }
                    if (this.type.hitSoundEnable) {
                        if (this.type.dynamicHitSoundEnable) {
                            String hitToUse = null;
                            if (block.equals(Blocks.field_150336_V)) {
                                hitToUse = "Impact_Bricks";
                            } else if (mat == Material.field_151578_c || mat == Material.field_151577_b || mat == Material.field_151595_p || mat == Material.field_151571_B || mat == Material.field_151590_u) {
                                hitToUse = "Impact_Dirt";
                            } else if (mat == Material.field_151592_s || mat == Material.field_151591_t || mat == Material.field_151588_w || mat == Material.field_151598_x) {
                                hitToUse = "Impact_Glass";
                            } else if (mat == Material.field_151573_f || mat == Material.field_151574_g) {
                                hitToUse = "Impact_Metal";
                            } else if (mat == Material.field_151576_e) {
                                hitToUse = "Impact_Rock";
                            } else if (mat == Material.field_151575_d) {
                                hitToUse = "Impact_Wood";
                            }
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.field_71093_bK, hitToUse, true);
                        }
                        if (this.type.hitSound != null) {
                            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.field_71093_bK, this.type.hitSound, true);
                        }
                        if (this.type.distantDetonateSound != null) {
                            FlansMod.packetHandler.sendToDonut(new PacketPlaySound(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.distantDetonateSound, 250.0f), this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.hitSoundRange, this.type.distantDetonateSoundRange, this.field_71093_bK);
                        }
                    }
                    if (this.field_70170_p.field_72995_K && block.func_149688_o() != Material.field_151579_a && this.type.explosionRadius <= 30.0f && this.type.blockHitFXScale > 0.0f) {
                        int i;
                        double scalingFactor = Minecraft.func_71410_x().field_71474_y.field_74347_j ? 10.0 : 2.0;
                        int numBlockParticles = (int)(Math.pow(this.type.explosionRadius + 1.0f, 1.5) * scalingFactor + 20.0);
                        int num = 2 + this.field_70146_Z.nextInt(3);
                        for (i = 0; i < num; ++i) {
                            FlansMod.proxy.spawnParticle("explode", raytraceResult.field_72307_f.field_72450_a, raytraceResult.field_72307_f.field_72448_b, raytraceResult.field_72307_f.field_72449_c, 0.0, 0.0, 0.0);
                        }
                        for (i = 0; i < numBlockParticles; ++i) {
                            FlansMod.proxy.spawnParticle("blockdust_" + Block.func_149682_b((Block)block) + "_" + this.field_70170_p.func_72805_g(xTile, xTile, xTile), raytraceResult.field_72307_f.field_72450_a + ((double)this.field_70146_Z.nextFloat() - 0.3) * (double)this.field_70130_N * 0.05, raytraceResult.field_72307_f.field_72448_b + ((double)this.field_70146_Z.nextFloat() - 0.3) * (double)this.field_70130_N * 0.05, raytraceResult.field_72307_f.field_72449_c + ((double)this.field_70146_Z.nextFloat() - 0.3) * (double)this.field_70130_N * 0.05, -this.field_70159_w * (0.0011 + this.field_70146_Z.nextGaussian() * 0.008) * (double)this.type.blockHitFXScale, Math.abs(0.305 + this.field_70146_Z.nextDouble() * 0.125) * (double)this.type.blockHitFXScale, -this.field_70179_y * (0.0011 + this.field_70146_Z.nextGaussian() * 0.008) * (double)this.type.blockHitFXScale);
                            FlansMod.proxy.spawnParticle("blockcrack_" + Block.func_149682_b((Block)block) + "_" + this.field_70170_p.func_72805_g(xTile, xTile, xTile), raytraceResult.field_72307_f.field_72450_a + ((double)this.field_70146_Z.nextFloat() - 0.6) * (double)this.field_70130_N * 0.75, raytraceResult.field_72307_f.field_72448_b + ((double)this.field_70146_Z.nextFloat() - 0.6) * (double)this.field_70130_N * 0.75, raytraceResult.field_72307_f.field_72449_c + ((double)this.field_70146_Z.nextFloat() - 0.6) * (double)this.field_70130_N * 0.75, -this.field_70159_w * (0.415 + this.field_70146_Z.nextGaussian() * 0.1) * (double)this.type.blockHitFXScale, -this.field_70181_x * (0.425 + Math.abs(this.field_70146_Z.nextGaussian() * 0.1)) * (double)this.type.blockHitFXScale, -this.field_70179_y * (0.415 + this.field_70146_Z.nextGaussian() * 0.1) * (double)this.type.blockHitFXScale);
                        }
                    }
                    this.func_70107_b(raytraceResult.field_72307_f.field_72450_a, raytraceResult.field_72307_f.field_72448_b, raytraceResult.field_72307_f.field_72449_c);
                    this.func_70106_y();
                    break;
                }
                if (!this.field_70128_L && !(this.penetratingPower <= 0.0f) && (!this.type.explodeOnImpact || this.ticksInAir <= 1 || bulletHit instanceof PlayerBulletHit)) continue;
                this.func_70107_b(this.field_70165_t + this.field_70159_w * (double)bulletHit.intersectTime, this.field_70163_u + this.field_70181_x * (double)bulletHit.intersectTime, this.field_70161_v + this.field_70179_y * (double)bulletHit.intersectTime);
                this.sendProNavDebugImpact(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                if (this.field_70128_L) break;
                this.func_70106_y();
                break;
            }
            if (showCrosshair && this.owner instanceof EntityPlayerMP && this.lastHitPenAmount != -1) {
                FlansMod.getPacketHandler().sendTo(new PacketHitMarker(confirmedHeadshot, this.lastHitPenAmount, false), (EntityPlayerMP)this.owner);
            }
        }
        if (this.field_70128_L) {
            return;
        }
        float drag = this.type.dragInAir;
        float gravity = 0.02f;
        if (this.func_70090_H()) {
            for (int i = 0; i < 4; ++i) {
                float bubbleMotion = 0.25f;
                this.field_70170_p.func_72869_a("bubble", this.field_70165_t - this.field_70159_w * (double)bubbleMotion, this.field_70163_u - this.field_70181_x * (double)bubbleMotion, this.field_70161_v - this.field_70179_y * (double)bubbleMotion, this.field_70159_w, this.field_70181_x + (double)0.1f, this.field_70179_y);
            }
            drag = this.type.dragInWater;
        }
        if (!(proNav || this.type.torpedo || this.type.modernTorpedo || this.type.rotorcraftDroneFlight)) {
            this.field_70159_w *= (double)drag;
            this.field_70181_x *= (double)drag;
            this.field_70179_y *= (double)drag;
            this.field_70181_x -= (double)(gravity * this.type.fallSpeed);
            if (this.type.jamiogravity) {
                this.field_70181_x *= (double)0.98f;
            }
        }
        if (!proNav && this.lockedOnTo != null) {
            if (this.lockedOnTo instanceof EntityDriveable) {
                EntityDriveable entDriveable = (EntityDriveable)this.lockedOnTo;
                if (entDriveable.getDriveableType().lockedOnSound != null && this.soundTime <= 0 && !this.field_70170_p.field_72995_K) {
                    PacketPlaySound.sendSoundPacket(this.lockedOnTo.field_70165_t, this.lockedOnTo.field_70163_u, this.lockedOnTo.field_70161_v, entDriveable.getDriveableType().lockedOnSoundRange, this.field_71093_bK, entDriveable.getDriveableType().lockedOnSound, false);
                    this.soundTime = entDriveable.getDriveableType().soundTime;
                }
            } else {
                this.lockedOnTo.getEntityData().func_74757_a("Tracking", true);
            }
            if (this.field_70173_aa > this.type.tickStartHoming) {
                double dmotion;
                Vector3f motionVector;
                double angle;
                double dX = this.lockedOnTo.field_70165_t - this.field_70165_t;
                double dY = this.type.isDoTopAttack && Math.abs(this.lockedOnTo.field_70165_t - this.field_70165_t) > 2.0 && Math.abs(this.lockedOnTo.field_70161_v - this.field_70161_v) > 2.0 ? this.lockedOnTo.field_70163_u + 30.0 - this.field_70163_u : this.lockedOnTo.field_70163_u - this.field_70163_u;
                double dZ = this.lockedOnTo.field_70161_v - this.field_70161_v;
                double dXYZ = !this.type.isDoTopAttack ? (double)this.func_70032_d(this.lockedOnTo) : Math.sqrt(dX * dX + dY * dY + dZ * dZ);
                if (this.owner != null && this.type.enableSACLOS) {
                    double dXp = this.lockedOnTo.field_70165_t - this.owner.field_70165_t;
                    double dYp = this.lockedOnTo.field_70163_u - this.owner.field_70163_u;
                    double dZp = this.lockedOnTo.field_70161_v - this.owner.field_70161_v;
                    Vec3 playerVec = this.owner.func_70040_Z();
                    Vector3f playerVec3f = new Vector3f(playerVec.field_72450_a, playerVec.field_72448_b, playerVec.field_72449_c);
                    double angles = Math.abs(Vector3f.angle(playerVec3f, new Vector3f(dXp, dYp, dZp)));
                    if (angles > Math.toRadians(this.type.maxDegreeOfSACLOS)) {
                        this.lockedOnTo = null;
                    }
                }
                if (this.toggleLock) {
                    if (dXYZ > (double)this.type.maxRangeOfMissile) {
                        this.lockedOnTo = null;
                    }
                    this.toggleLock = false;
                }
                if ((angle = (double)Math.abs(Vector3f.angle(motion, motionVector = new Vector3f(dX * (dmotion = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y)) / dXYZ, dY * dmotion / dXYZ, dZ * dmotion / dXYZ)))) > Math.toRadians(this.type.maxDegreeOfMissile) && !this.type.infiniteAngle && !this.type.antiRadiation && !this.type.modernTorpedo) {
                    this.lockedOnTo = null;
                } else {
                    this.field_70159_w = motionVector.x;
                    this.field_70181_x = motionVector.y;
                    this.field_70179_y = motionVector.z;
                }
                if (this.field_70173_aa > 4 && dXYZ > this.prevDistanceToEntity) {
                    ++this.closeCount;
                    if (this.closeCount > 15) {
                        this.lockedOnTo = null;
                    }
                } else if (this.closeCount > 0) {
                    --this.closeCount;
                }
                this.prevDistanceToEntity = dXYZ;
            }
            if (this.lockedOnTo instanceof EntityDriveable) {
                EntityDriveable plane = (EntityDriveable)this.lockedOnTo;
                if (plane.varFlare || plane.ticksFlareUsing > 0) {
                    this.lockedOnTo = null;
                    if (this.owner != null && this.owner instanceof EntityPlayer && !this.field_70170_p.field_72995_K) {
                        EntityDriveable target = (EntityDriveable)this.lockedOnTo;
                        EntityPlayer human = (EntityPlayer)this.owner;
                        human.func_145747_a((IChatComponent)new ChatComponentText("Enemy flares have broken " + this.type.name + "'s lock!"));
                    }
                }
            } else if (this.lockedOnTo != null && this.lockedOnTo.getEntityData().func_74767_n("FlareUsing")) {
                this.lockedOnTo = null;
            }
        }
        if (this.owner != null && this.type.shootForSettingPos && !this.isFirstPositionSetting) {
            EntityPlayer entP;
            if (this.owner instanceof EntityPlayer && (entP = (EntityPlayer)this.owner).func_71045_bC() != null && entP.func_71045_bC().func_77973_b() instanceof ItemGun) {
                ItemGun itemGun = (ItemGun)entP.func_71045_bC().func_77973_b();
                this.impactX = itemGun.impactX;
                this.impactY = itemGun.impactY;
                this.impactZ = itemGun.impactZ;
            }
            this.isFirstPositionSetting = true;
        }
        if (this.type.shootForSettingPos && this.isFirstPositionSetting && this.isPositionUpper) {
            double motionXa = this.field_70159_w;
            double motionYa = this.field_70181_x;
            double motionZa = this.field_70179_y;
            double motiona = Math.sqrt(motionXa * motionXa + motionYa * motionYa + motionZa * motionZa);
            this.field_70159_w = 0.0;
            this.field_70181_x = motiona;
            this.field_70179_y = 0.0;
            if (this.field_70163_u - (double)this.type.shootForSettingPosHeight > this.owner.field_70163_u) {
                this.isPositionUpper = false;
            }
        }
        if (this.type.shootForSettingPos && this.isFirstPositionSetting && !this.isPositionUpper) {
            double rootx = (double)this.impactX - this.field_70165_t;
            double rootz = (double)this.impactZ - this.field_70161_v;
            double roota = Math.sqrt(rootx * rootx + rootz * rootz);
            double motionXa = this.field_70159_w;
            double motionYa = this.field_70181_x;
            double motionZa = this.field_70179_y;
            double motiona = Math.sqrt(motionXa * motionXa + motionYa * motionYa + motionZa * motionZa);
            this.field_70159_w = rootx * motiona / roota;
            this.field_70179_y = rootz * motiona / roota;
            if (Math.abs((double)this.impactX - this.field_70165_t) < 1.0 && Math.abs((double)this.impactZ - this.field_70161_v) < 1.0) {
                double motionXab = this.field_70159_w;
                double motionYab = this.field_70181_x;
                double motionZab = this.field_70179_y;
                double motionab = Math.sqrt(motionXa * motionXa + motionYa * motionYa + motionZa * motionZa);
                this.field_70159_w = 0.0;
                this.field_70181_x = -motionab;
                this.field_70179_y = 0.0;
            }
        }
        this.field_70155_l = 256.0;
        if (!this.passiveAPSDisrupted && this.flyOverTopAttackState == 0 && !this.type.trueManual && this.owner != null && this.type.manualGuidance && this.VLSDelay <= 0 && this.lockedOnTo == null) {
            Vector3f origin2;
            if (this.field_70170_p.field_72995_K && this.owner == Minecraft.func_71410_x().field_71439_g) {
                Vector3f tempPos = new Vector3f((float)this.owner.field_70165_t, (float)this.owner.field_70163_u, (float)this.owner.field_70161_v);
                Vector3f tempLook = this.type.rotorcraftDroneFlight ? this.getDroneAimVector() : this.getManualGuidanceLookVector();
                float deltaPos = this.ownerPos == null ? 1000.0f : Vector3f.sub(tempPos, this.ownerPos, null).lengthSquared();
                float deltaLook = this.ownerLook == null ? 1000.0f : Vector3f.sub(tempLook, this.ownerLook, null).lengthSquared();
                this.ownerPos = tempPos;
                this.ownerLook = tempLook;
                if (deltaPos > 0.0025f || deltaLook > 1.0E-6f || this.field_70173_aa % 3 == 0) {
                    FlansMod.getPacketHandler().sendToServer(new PacketManualGuidance(this.func_145782_y(), this.ownerPos.x, this.ownerPos.y, this.ownerPos.z, this.ownerLook.x, this.ownerLook.y, this.ownerLook.z, this.getDroneHoverCommand(), this.getDroneCollectiveCommand(), this.getDroneYawCommand()));
                }
            }
            this.field_70155_l = 256.0;
            Vector3f lookVec = this.ownerLook != null ? new Vector3f(this.ownerLook) : this.getManualGuidanceLookVector();
            Vector3f vector3f = origin2 = this.ownerPos != null ? this.ownerPos : new Vector3f(this.owner.field_70165_t, this.owner.field_70163_u, this.owner.field_70161_v);
            if (this.type.fixedDirection) {
                lookVec = this.lookVector;
                origin2 = this.initialPos;
            }
            if (!this.type.rotorcraftDroneFlight) {
                double currentSpeed;
                float x = (float)(this.field_70165_t - (double)origin2.x);
                float y = (float)(this.field_70163_u - (double)origin2.y);
                float z = (float)(this.field_70161_v - (double)origin2.z);
                float d = (float)Math.sqrt(x * x + y * y + z * z);
                lookVec.normalise();
                Vector3f targetPoint = new Vector3f(origin2.x + lookVec.x * (d += this.type.turnRadius), origin2.y + lookVec.y * d, origin2.z + lookVec.z * d);
                Vector3f diff = Vector3f.sub(targetPoint, new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v), null);
                diff.normalise();
                float turnSpeed = MathHelper.func_76131_a((float)this.type.trackPhaseTurn, (float)0.01f, (float)1.0f);
                if (this.type.TPVdrone && this.Braking) {
                    turnSpeed = Math.min(turnSpeed, 0.02f);
                }
                float currentX = (currentSpeed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y)) > 1.0E-4 ? (float)(this.field_70159_w / currentSpeed) : diff.x;
                float currentY = currentSpeed > 1.0E-4 ? (float)(this.field_70181_x / currentSpeed) : diff.y;
                float currentZ = currentSpeed > 1.0E-4 ? (float)(this.field_70179_y / currentSpeed) : diff.z;
                Vector3f steeredDirection = new Vector3f(currentX + (diff.x - currentX) * turnSpeed, currentY + (diff.y - currentY) * turnSpeed, currentZ + (diff.z - currentZ) * turnSpeed);
                steeredDirection.normalise();
                float targetSpeed = this.type.trackPhaseSpeed > 0.01f ? this.type.trackPhaseSpeed : (float)currentSpeed;
                float smoothedSpeed = (float)currentSpeed + (targetSpeed - (float)currentSpeed) * Math.min(1.0f, turnSpeed * 0.5f);
                this.field_70159_w = steeredDirection.x * smoothedSpeed;
                this.field_70181_x = steeredDirection.y * smoothedSpeed;
                this.field_70179_y = steeredDirection.z * smoothedSpeed;
            }
        }
        if (this.type.torpedo || this.type.modernTorpedo && this.lockedOnTo == null) {
            if (this.func_70090_H()) {
                Vector3f motion2 = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                float length = motion.length();
                motion.normalise();
                this.field_70159_w = motion.x * 1.0f;
                this.field_70179_y = motion.z * 1.0f;
                if (!this.type.modernTorpedo) {
                    this.field_70181_x += (double)(1.5f * gravity * this.type.fallSpeed);
                    this.field_70181_x *= (double)0.3f;
                }
            } else {
                this.field_70181_x -= (double)(gravity * this.type.fallSpeed * 2.5f);
            }
        }
        if (this.type.depthCharge) {
            if (!this.func_70090_H()) {
                this.field_70181_x -= (double)(gravity * this.type.fallSpeed);
                if (this.field_70181_x > (double)0.1f) {
                    this.field_70181_x *= (double)0.9f;
                }
            }
            if ((double)TeamsManager.seaLevel - this.field_70163_u <= (double)this.type.activationDepth && this.func_70090_H()) {
                this.field_70181_x -= (double)(gravity * this.type.fallSpeed);
                this.field_70159_w = 0.0;
                this.field_70179_y = 0.0;
            }
            if ((double)TeamsManager.seaLevel - this.field_70163_u > (double)this.type.activationDepth && this.func_70090_H()) {
                this.detonate();
            }
        }
        if (this.continuousBallistics) {
            this.func_70107_b(nextPosVec.field_72450_a, nextPosVec.field_72448_b, nextPosVec.field_72449_c);
        } else {
            this.func_70107_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
        }
        if (!this.type.rotorcraftDroneFlight) {
            float motionXZ = MathHelper.func_76133_a((double)(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y));
            this.field_70177_z = (float)(Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0 / 3.1415927410125732);
            this.field_70125_A = (float)(Math.atan2(this.field_70181_x, motionXZ) * 180.0 / 3.1415927410125732);
            while (this.field_70125_A - this.field_70127_C < -180.0f) {
                this.field_70127_C -= 360.0f;
            }
            while (this.field_70125_A - this.field_70127_C >= 180.0f) {
                this.field_70127_C += 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B < -180.0f) {
                this.field_70126_B -= 360.0f;
            }
            while (this.field_70177_z - this.field_70126_B >= 180.0f) {
                this.field_70126_B += 360.0f;
            }
            this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2f;
            this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2f;
        }
        if (this.field_70170_p.field_72995_K && this.ticksInAir > 0 && this.shouldSpawnTracerBeam()) {
            this.spawnTracerBeam();
        }
        if ((this.type.trailParticles || this.useAlternateModel && this.type.alternateTrailParticles) && this.field_70170_p.field_72995_K && this.ticksInAir > 1) {
            this.spawnParticles();
        }
        if (this.field_70173_aa == 3) {
            this.maxspeed = (float)(0.6 * (double)((float)Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y)));
            this.initialX = (float)this.field_70159_w;
            this.initialY = (float)this.field_70181_x;
            this.initialZ = (float)this.field_70179_y;
            if (this.type.droneSpeed > 0.01f) {
                this.maxspeed = this.type.droneSpeed * 0.3f;
            }
        }
        if (this.flyOverTopAttackState == 0 && this.type.trueManual && this.owner != null && this.owner.func_70115_ae()) {
            this.applyTrueManualGuidance();
        }
        if (this.type.Noise != null && this.field_70173_aa % this.type.NoiseLength == 0) {
            PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 32.0, this.field_71093_bK, this.type.Noise, false);
        }
        if (this.type.TPVdrone && !this.type.rotorcraftDroneFlight && this.owner != null && this.owner.func_70115_ae() && (this.owner.field_70154_o instanceof EntitySeat || this.owner.field_70154_o instanceof EntityDriveable)) {
            EntityDriveable driverino = null;
            if (this.owner.field_70154_o instanceof EntitySeat) {
                EntitySeat seaterino = (EntitySeat)this.owner.field_70154_o;
                driverino = seaterino.driveable;
            } else if (this.owner.field_70154_o instanceof EntityDriveable) {
                driverino = (EntityDriveable)this.owner.field_70154_o;
            }
            if (driverino != null) {
                Vector3f direction = new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                direction.normalise();
                float backupX = 0.0f;
                float backupY = 0.0f;
                float backupZ = 0.0f;
                if (this.type.canDroneDrop && this.submunitionDelay > 0 && (driverino.yawSignal > 0.2f || driverino.yawSignal < -0.2f)) {
                    this.DeploySubmunitions();
                    this.submunitionDelay = -1;
                }
                if (driverino.pitchSignal > 0.0f) {
                    this.field_70159_w *= (double)(1.0f + driverino.pitchSignal / 15.0f);
                    this.field_70181_x *= (double)(1.0f + driverino.pitchSignal / 15.0f);
                    this.field_70179_y *= (double)(1.0f + driverino.pitchSignal / 15.0f);
                }
                if ((double)driverino.pitchSignal < -0.2) {
                    this.Braking = true;
                    this.field_70159_w *= 0.8;
                    this.field_70181_x *= 0.9;
                    this.field_70179_y *= 0.8;
                } else {
                    this.Braking = false;
                }
                float sneedSpeed = (float)Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
                if (sneedSpeed > this.maxspeed) {
                    float penalty = 0.9f;
                    penalty = sneedSpeed > 1.8f * this.maxspeed ? 0.7f : (sneedSpeed > 2.5f * this.maxspeed ? 0.4f : 0.9f);
                    this.field_70159_w *= (double)penalty;
                    this.field_70181_x *= (double)penalty;
                    this.field_70179_y *= (double)penalty;
                    driverino.pitchSignal *= penalty;
                }
            }
        }
        if (this.field_70170_p.field_72995_K) {
            this.func_70066_B();
        }
        if (!(this.field_70170_p.field_72995_K || this.type == null || this.type.weaponType != EnumWeaponType.MISSILE || this.type.proNavDebugTrail || this.field_70128_L)) {
            PacketProNavState.sendF10Debug(this);
        }
        if (proNav && !this.field_70128_L) {
            int targetId;
            int n2 = targetId = this.lockedOnTo == null ? -1 : this.lockedOnTo.func_145782_y();
            if (this.type.proNavDebugTrail || (this.field_70173_aa & 1) == 0 || targetId != this.proNavLastSentTarget) {
                PacketProNavState.send(this);
                this.proNavLastSentTarget = targetId;
            }
        }
    }

    private void releaseProNavLock() {
        this.lockedOnTo = null;
        this.proNavPreviousTarget = null;
        this.proNavLockLost = true;
        this.closeCount = 0;
        this.prevDistanceToEntity = 0.0;
    }

    private void applyProNavGuidance() {
        Entity target;
        float drag = this.func_70090_H() ? this.type.dragInWater : this.type.dragInAir;
        this.field_70159_w *= (double)drag;
        this.field_70181_x = this.field_70181_x * (double)drag - (double)(0.02f * this.type.fallSpeed);
        this.field_70179_y *= (double)drag;
        if (this.type.jamiogravity) {
            this.field_70181_x *= (double)0.98f;
        }
        if ((target = this.lockedOnTo) == null) {
            if (this.proNavPreviousTarget != null) {
                this.releaseProNavLock();
            }
            return;
        }
        if (target.field_70128_L || target.field_70170_p != this.field_70170_p || target.field_71093_bK != this.field_71093_bK || this.field_70170_p.func_73045_a(target.func_145782_y()) != target || this.passiveAPSDisrupted) {
            this.releaseProNavLock();
            return;
        }
        boolean flaring = target.getEntityData().func_74767_n("FlareUsing");
        if (target instanceof EntityDriveable) {
            EntityDriveable driveable = (EntityDriveable)target;
            flaring |= driveable.varFlare || driveable.ticksFlareUsing > 0;
            if (driveable.getDriveableType().lockedOnSound != null && this.soundTime <= 0) {
                PacketPlaySound.sendSoundPacket(target.field_70165_t, target.field_70163_u, target.field_70161_v, driveable.getDriveableType().lockedOnSoundRange, this.field_71093_bK, driveable.getDriveableType().lockedOnSound, false);
                this.soundTime = driveable.getDriveableType().soundTime;
            }
        } else {
            target.getEntityData().func_74757_a("Tracking", true);
        }
        if (flaring) {
            if (this.owner instanceof EntityPlayer) {
                ((EntityPlayer)this.owner).func_145747_a((IChatComponent)new ChatComponentText("Enemy flares have broken " + this.type.name + "'s lock!"));
            }
            this.releaseProNavLock();
            return;
        }
        double rx = target.field_70165_t - this.field_70165_t;
        double ry = target.field_70163_u - this.field_70163_u;
        double rz = target.field_70161_v - this.field_70161_v;
        if (target instanceof EntityDriveable) {
            DriveablePart core;
            EntityDriveable driveable = (EntityDriveable)target;
            DriveablePart driveablePart = core = driveable.getDriveableData() == null ? null : driveable.getDriveableData().parts.get((Object)EnumDriveablePart.core);
            if (core != null && core.box != null) {
                Vector3f offset = driveable.rotate(core.box.getCentre());
                rx += (double)offset.x;
                ry += (double)offset.y;
                rz += (double)offset.z;
            }
        } else if (target.field_70121_D != null) {
            rx = (target.field_70121_D.field_72340_a + target.field_70121_D.field_72336_d) * 0.5 - this.field_70165_t;
            ry = (target.field_70121_D.field_72338_b + target.field_70121_D.field_72337_e) * 0.5 - this.field_70163_u;
            rz = (target.field_70121_D.field_72339_c + target.field_70121_D.field_72334_f) * 0.5 - this.field_70161_v;
        }
        double distance = Math.sqrt(rx * rx + ry * ry + rz * rz);
        if (!Double.isFinite(distance)) {
            this.releaseProNavLock();
            return;
        }
        if (target != this.proNavPreviousTarget) {
            this.proNavPreviousTarget = target;
            this.prevDistanceToEntity = distance;
            this.closeCount = 0;
        }
        if (this.field_70173_aa <= this.type.tickStartHoming || this.VLSDelay > 0) {
            return;
        }
        if (this.toggleLock) {
            this.toggleLock = false;
            if (distance > (double)this.type.maxRangeOfMissile) {
                this.releaseProNavLock();
                return;
            }
        }
        double speed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (distance < 1.0E-6 || speed < 1.0E-6) {
            return;
        }
        double cosine = (rx * this.field_70159_w + ry * this.field_70181_x + rz * this.field_70179_y) / (distance * speed);
        if (!this.type.infiniteAngle && !this.type.antiRadiation && Math.acos(Math.max(-1.0, Math.min(1.0, cosine))) > Math.toRadians(this.type.maxDegreeOfMissile)) {
            this.releaseProNavLock();
            return;
        }
        this.closeCount = distance > this.prevDistanceToEntity ? this.closeCount + 1 : Math.max(0, this.closeCount - 1);
        this.prevDistanceToEntity = distance;
        if (this.closeCount > 15) {
            this.releaseProNavLock();
            return;
        }
        if (this.proNavVelocity == null) {
            this.proNavVelocity = new double[3];
        }
        this.proNavVelocity[0] = this.field_70159_w;
        this.proNavVelocity[1] = this.field_70181_x;
        this.proNavVelocity[2] = this.field_70179_y;
        double gain = ProportionalNavigation.gainAtRange(distance, this.type.proNavGain, this.type.proNavTerminalRange, this.type.proNavTerminalGain);
        ProportionalNavigation.steer(this.proNavVelocity, rx, ry, rz, target.field_70159_w, target.field_70181_x, target.field_70179_y, gain, this.type.proNavMaxTurnRate);
        this.field_70159_w = this.proNavVelocity[0];
        this.field_70181_x = this.proNavVelocity[1];
        this.field_70179_y = this.proNavVelocity[2];
    }

    public void queueProNavState(int serverTick, int targetId, double x, double y, double z, double vx, double vy, double vz) {
        if (this.field_70170_p.field_72995_K && this.type != null && this.type.usesProportionalNavigation() && Double.isFinite(x) && Double.isFinite(y) && Double.isFinite(z) && Double.isFinite(vx) && Double.isFinite(vy) && Double.isFinite(vz)) {
            this.pendingProNavSnapshot = new ProNavSnapshot(serverTick, targetId, x, y, z, vx, vy, vz);
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void func_70056_a(double x, double y, double z, float yaw, float pitch, int increments) {
        if (this.type == null || !this.type.usesProportionalNavigation()) {
            super.func_70056_a(x, y, z, yaw, pitch, increments);
        }
    }

    @SideOnly(value=Side.CLIENT)
    private void updateProNavClient() {
        ProNavSnapshot snapshot = this.pendingProNavSnapshot;
        if (snapshot != null && snapshot.tick > this.proNavLastServerTick) {
            this.proNavServerX = snapshot.x;
            this.proNavServerY = snapshot.y;
            this.proNavServerZ = snapshot.z;
            this.field_70159_w = snapshot.vx;
            this.field_70181_x = snapshot.vy;
            this.field_70179_y = snapshot.vz;
            this.proNavClientTargetId = snapshot.targetId;
            this.proNavLastServerTick = snapshot.tick;
            this.proNavExtrapolationTicks = 0;
        }
        Entity entity = this.lockedOnTo = this.proNavClientTargetId < 0 ? null : this.field_70170_p.func_73045_a(this.proNavClientTargetId);
        if (this.proNavLastServerTick < 0) {
            this.proNavServerX = this.field_70165_t;
            this.proNavServerY = this.field_70163_u;
            this.proNavServerZ = this.field_70161_v;
        }
        if (this.proNavExtrapolationTicks++ < 4) {
            this.proNavServerX += this.field_70159_w;
            this.proNavServerY += this.field_70181_x;
            this.proNavServerZ += this.field_70179_y;
        }
        double blend = this.proNavLastServerTick < 0 ? 1.0 : 0.5;
        this.func_70107_b(this.field_70165_t + (this.proNavServerX - this.field_70165_t) * blend, this.field_70163_u + (this.proNavServerY - this.field_70163_u) * blend, this.field_70161_v + (this.proNavServerZ - this.field_70161_v) * blend);
        double horizontal = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        float yaw = (float)Math.toDegrees(Math.atan2(this.field_70159_w, this.field_70179_y));
        float pitch = (float)Math.toDegrees(Math.atan2(this.field_70181_x, horizontal));
        this.field_70177_z = this.field_70126_B + MathHelper.func_76142_g((float)(yaw - this.field_70126_B));
        this.field_70125_A = this.field_70127_C + MathHelper.func_76142_g((float)(pitch - this.field_70127_C));
        this.speedA = (float)Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        ++this.ticksInAir;
        if (this.shouldSpawnTracerBeam()) {
            this.spawnTracerBeam();
        }
        if ((this.type.trailParticles || this.useAlternateModel && this.type.alternateTrailParticles) && this.ticksInAir > 1) {
            this.spawnParticles();
        }
        this.func_70066_B();
    }

    @SideOnly(value=Side.CLIENT)
    private boolean shouldSpawnTracerBeam() {
        return this.tracerBeamActive || this.type.tracerBeam || this.useAlternateModel && this.type.alternateTracerBeam;
    }

    @SideOnly(value=Side.CLIENT)
    private void spawnTracerBeam() {
        float length;
        boolean useAlternateBeam = this.useAlternateModel && this.type.alternateTracerBeam;
        float red = useAlternateBeam ? this.type.alternateTracerBeamRed : this.type.tracerBeamRed;
        float green = useAlternateBeam ? this.type.alternateTracerBeamGreen : this.type.tracerBeamGreen;
        float blue = useAlternateBeam ? this.type.alternateTracerBeamBlue : this.type.tracerBeamBlue;
        float alpha = useAlternateBeam ? this.type.alternateTracerBeamAlpha : this.type.tracerBeamAlpha;
        float width = useAlternateBeam ? this.type.alternateTracerBeamWidth : this.type.tracerBeamWidth;
        float f = length = useAlternateBeam ? this.type.alternateTracerBeamLength : this.type.tracerBeamLength;
        if (alpha <= 0.0f || width <= 0.0f || length <= 0.0f) {
            return;
        }
        double dx = this.field_70159_w;
        double dy = this.field_70181_x;
        double dz = this.field_70179_y;
        double speed = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (speed < 1.0E-4) {
            dx = this.field_70165_t - this.field_70169_q;
            dy = this.field_70163_u - this.field_70167_r;
            dz = this.field_70161_v - this.field_70166_s;
            speed = Math.sqrt(dx * dx + dy * dy + dz * dz);
        }
        if (speed < 1.0E-4) {
            return;
        }
        float speedScale = this.getTracerSpeedScale(speed);
        double startX = this.field_70165_t - dx / speed * (double)(length *= speedScale);
        double startY = this.field_70163_u - dy / speed * (double)length;
        double startZ = this.field_70161_v - dz / speed * (double)length;
        Minecraft.func_71410_x().field_71452_i.func_78873_a((EntityFX)new EntityTracerBeamFX(this.field_70170_p, startX, startY, startZ, this.field_70165_t, this.field_70163_u, this.field_70161_v, red, green, blue, alpha, width *= 1.0f + (speedScale - 1.0f) * 0.2f));
    }

    @SideOnly(value=Side.CLIENT)
    private float getTracerSpeedScale(double speed) {
        if (speed <= 15.0) {
            return 1.0f;
        }
        return (float)Math.min(3.0, Math.sqrt(speed / 15.0));
    }

    @SideOnly(value=Side.CLIENT)
    private void spawnParticles() {
        block3: {
            float spread;
            double dZ;
            double dY;
            double dX;
            block2: {
                dX = (this.field_70165_t - this.field_70169_q) / 10.0;
                dY = (this.field_70163_u - this.field_70167_r) / 10.0;
                dZ = (this.field_70161_v - this.field_70166_s) / 10.0;
                spread = 0.1f;
                if (this.VLSDelay <= 0 || this.type.boostPhaseParticle == null) break block2;
                for (int i = 0; i < 10; ++i) {
                    FlansMod.proxy.spawnParticle(this.type.boostPhaseParticle, this.field_70169_q + dX * (double)i + this.field_70146_Z.nextGaussian() * (double)spread, this.field_70167_r + dY * (double)i + this.field_70146_Z.nextGaussian() * (double)spread, this.field_70166_s + dZ * (double)i + this.field_70146_Z.nextGaussian() * (double)spread, 0.0, 0.0, 0.0);
                }
                break block3;
            }
            if (this.type.VLS && this.VLSDelay > 0) break block3;
            String particleType = this.useAlternateModel && this.type.alternateTrailParticles ? this.type.alternateTrailParticleType : this.type.trailParticleType;
            int particleCount = this.useAlternateModel && this.type.alternateTrailParticles ? this.type.alternateTrailParticleCount : 10;
            for (int i = 0; i < particleCount; ++i) {
                FlansMod.proxy.spawnParticle(particleType, this.field_70169_q + dX * (double)i + this.field_70146_Z.nextGaussian() * (double)spread, this.field_70167_r + dY * (double)i + this.field_70146_Z.nextGaussian() * (double)spread, this.field_70166_s + dZ * (double)i + this.field_70146_Z.nextGaussian() * (double)spread, 0.0, 0.0, 0.0);
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    private static void spawnHitParticles(double x, double y, double z) {
        FlansMod.proxy.spawnParticle("explode", x, y, z, 0.0, 0.0, 0.0);
    }

    public DamageSource getBulletDamage(boolean headshot) {
        if (this.owner instanceof EntityPlayer) {
            return new EntityDamageSourceFlans(this.type.shortName, this, (EntityPlayer)this.owner, this.firedFrom, headshot, false).func_76349_b();
        }
        return new EntityDamageSourceIndirect(this.type.shortName, (Entity)this, this.owner).func_76349_b();
    }

    private boolean isPartOfOwner(Entity entity) {
        if (this.owner == null) {
            return false;
        }
        if (entity == this.owner && !this.evilBullet || entity == this.owner.field_70153_n && !this.evilBullet || entity == this.owner.field_70154_o && !this.evilBullet) {
            return true;
        }
        if (this.owner instanceof EntityPlayer) {
            if (PlayerHandler.getPlayerData((EntityPlayer)this.owner, this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER) == null) {
                return false;
            }
            EntityMG mg = PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayer)this.owner), (Side)(this.field_70170_p.field_72995_K ? Side.CLIENT : Side.SERVER)).mountingGun;
            if (mg != null && mg == entity) {
                return true;
            }
        }
        return this.owner.field_70154_o instanceof EntitySeat && (((EntitySeat)this.owner.field_70154_o).driveable == null || ((EntitySeat)this.owner.field_70154_o).driveable.isPartOfThis(entity));
    }

    private boolean isRidingOwnersDriveable(Entity entity) {
        if (this.owner == null || entity == null || this.owner.field_70154_o == null) {
            return false;
        }
        EntityDriveable ownerDriveable = null;
        if (this.owner.field_70154_o instanceof EntitySeat) {
            ownerDriveable = ((EntitySeat)this.owner.field_70154_o).driveable;
        } else if (this.owner.field_70154_o instanceof EntityDriveable) {
            ownerDriveable = (EntityDriveable)this.owner.field_70154_o;
        }
        if (ownerDriveable == null || ownerDriveable.seats == null) {
            return false;
        }
        for (EntitySeat seat : ownerDriveable.seats) {
            if (seat == null || seat.field_70153_n != entity) continue;
            return true;
        }
        return entity.field_70154_o instanceof EntitySeat && ((EntitySeat)entity.field_70154_o).driveable == ownerDriveable;
    }

    private Vector3f getManualGuidanceLookVector() {
        if (this.owner != null && this.owner.field_70154_o instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)this.owner.field_70154_o;
            if (seat.driveable != null && seat.playerLooking != null) {
                return seat.getGuidanceLookVector();
            }
        }
        Vec3 look = this.owner == null ? null : this.owner.func_70040_Z();
        return look == null ? new Vector3f(1.0f, 0.0f, 0.0f) : new Vector3f((float)look.field_72450_a, (float)look.field_72448_b, (float)look.field_72449_c);
    }

    private void applyTrueManualGuidance() {
        float pitchInput = 0.0f;
        float yawInput = 0.0f;
        if (this.owner.field_70154_o instanceof EntitySeat) {
            EntitySeat seat = (EntitySeat)this.owner.field_70154_o;
            pitchInput = seat.getManualMissilePitchInput();
            yawInput = seat.getManualMissileYawInput();
        } else if (this.owner.field_70154_o instanceof EntityDriveable) {
            EntityDriveable driveable = (EntityDriveable)this.owner.field_70154_o;
            pitchInput = driveable.getManualMissilePitchInput();
            yawInput = driveable.getManualMissileYawInput();
        }
        if (pitchInput == 0.0f && yawInput == 0.0f) {
            return;
        }
        double speed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (speed < 1.0E-4) {
            return;
        }
        Vector3f forward = new Vector3f((float)(this.field_70159_w / speed), (float)(this.field_70181_x / speed), (float)(this.field_70179_y / speed));
        Vector3f referenceUp = Math.abs(forward.y) < 0.98f ? new Vector3f(0.0f, 1.0f, 0.0f) : new Vector3f(1.0f, 0.0f, 0.0f);
        Vector3f right = Vector3f.cross(forward, referenceUp, null);
        if (right.lengthSquared() < 1.0E-4f) {
            return;
        }
        right.normalise();
        Vector3f localUp = Vector3f.cross(right, forward, null).normalise(null);
        float turn = MathHelper.func_76131_a((float)this.type.joystickSensitivity, (float)0.0f, (float)20.0f) * 0.018f;
        Vector3f steered = new Vector3f(forward.x + localUp.x * pitchInput * turn - right.x * yawInput * turn, forward.y + localUp.y * pitchInput * turn - right.y * yawInput * turn, forward.z + localUp.z * pitchInput * turn - right.z * yawInput * turn).normalise(null);
        this.field_70159_w = (double)steered.x * speed;
        this.field_70181_x = (double)steered.y * speed;
        this.field_70179_y = (double)steered.z * speed;
    }

    private boolean isGuidedMissileLike() {
        return this.type != null && (this.type.weaponType == EnumWeaponType.MISSILE || this.type.manualGuidance || this.type.enableSACLOS || this.lockedOnTo != null);
    }

    private boolean shouldSkimOverBlockHit(MovingObjectPosition hit) {
        if (hit == null || this.type == null || this.type.missileGroundSkimTolerance <= 0.0f || !this.isGuidedMissileLike()) {
            return false;
        }
        if (hit.field_72310_e != 1 || this.field_70181_x < -0.22) {
            return false;
        }
        Block block = this.field_70170_p.func_147439_a(hit.field_72311_b, hit.field_72312_c, hit.field_72309_d);
        Material mat = block.func_149688_o();
        if (mat != Material.field_151577_b && mat != Material.field_151578_c && mat != Material.field_151595_p && mat != Material.field_151571_B && mat != Material.field_151597_y) {
            return false;
        }
        double top = (double)hit.field_72312_c + 1.0;
        double aboveTop = this.field_70163_u - top;
        double horizontalSpeed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y);
        return aboveTop > 0.0 && aboveTop <= (double)this.type.missileGroundSkimTolerance && horizontalSpeed > Math.abs(this.field_70181_x) * 2.5;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void func_70106_y() {
        if (!(this.field_70170_p == null || this.field_70170_p.field_72995_K || this.type == null || !this.type.proNavDebugTrail && this.type.weaponType != EnumWeaponType.MISSILE || this.proNavDebugImpactSent)) {
            this.sendProNavDebugImpact(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
        if (!this.field_70128_L && this.field_70170_p != null && this.field_70170_p.field_72995_K && this.type != null && this.type.proNavDebugTrail) {
            ProNavDebugTrailRenderer.markDead(this, this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
        try {
            if (this.guidanceWire != null && !this.guidanceWire.field_70128_L) {
                this.guidanceWire.finish();
            }
            if (this.field_70128_L) {
                return;
            }
            if (this.type == null) {
                super.func_70106_y();
                return;
            }
            if (this.owner != null && this.owner instanceof EntityPlayer && this.type.scoutBullet && !this.field_70170_p.field_72995_K) {
                float xd = (float)this.owner.field_70165_t - (float)this.field_70165_t;
                float yd = (float)this.owner.field_70163_u - (float)this.field_70163_u;
                float zd = (float)this.owner.field_70161_v - (float)this.field_70161_v;
                float distance = (float)Math.sqrt(xd * xd + yd * yd + zd * zd);
                EntityDriveable target = (EntityDriveable)this.lockedOnTo;
                EntityPlayer human = (EntityPlayer)this.owner;
                human.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.YELLOW.toString() + "Target coordinates are: "));
                human.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN.toString() + "X: " + EnumChatFormatting.GOLD.toString() + Math.round(this.field_70165_t)));
                human.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN.toString() + "Y: " + EnumChatFormatting.GOLD.toString() + Math.round(this.field_70163_u)));
                human.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN.toString() + "Z: " + EnumChatFormatting.GOLD.toString() + Math.round(this.field_70161_v)));
                human.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.YELLOW.toString() + "Distance from Target to your CURRENT Location: " + EnumChatFormatting.GOLD.toString() + distance));
            }
            if (this.type.catNuke) {
                this.field_70170_p.func_72838_d((Entity)EntityNuclearBlast.statFac(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 25, 3.0f, 3, 69));
                this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            }
            super.func_70106_y();
            if (this.field_70170_p.field_72995_K) {
                return;
            }
            if (this.type.explosionRadius > 0.0f) {
                if (this.owner instanceof EntityPlayer) {
                    new FlansModExplosion(this.field_70170_p, this, (EntityPlayer)this.owner, this.type, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, TeamsManager.explosions && this.type.explosionBreaksBlocks, this.type.explosionDamageVsLiving, this.type.explosionDamageVsPlayer, this.type.explosionDamageVsPlane, this.type.explosionDamageVsVehicle, this.type.smokeParticleCount, this.type.debrisParticleCount);
                } else {
                    this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, TeamsManager.explosions);
                }
            }
            if (this.type.fireRadius > 0.0f) {
                for (float i = -this.type.fireRadius; i < this.type.fireRadius; i += 1.0f) {
                    for (float k = -this.type.fireRadius; k < this.type.fireRadius; k += 1.0f) {
                        for (int j = -1; j < 1; ++j) {
                            if (this.field_70170_p.func_147439_a((int)(this.field_70165_t + (double)i), (int)(this.field_70163_u + (double)j), (int)(this.field_70161_v + (double)k)).func_149688_o() != Material.field_151579_a) continue;
                            this.field_70170_p.func_147449_b((int)(this.field_70165_t + (double)i), (int)(this.field_70163_u + (double)j), (int)(this.field_70161_v + (double)k), (Block)Blocks.field_150480_ab);
                        }
                    }
                }
            }
            if (this.type.flak > 0) {
                FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.flak, this.type.flakParticles), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
            }
            if (this.type.dropItemOnHit != null) {
                if (this.shotDown) {
                    FlansMod.getPacketHandler().sendToAllAround(new PacketFlak(this.field_70165_t, this.field_70163_u, this.field_70161_v, 15, "largeexplode"), this.field_70165_t, this.field_70163_u, this.field_70161_v, 200.0f, this.field_71093_bK);
                } else {
                    String itemName = this.type.dropItemOnHit;
                    int damage = 0;
                    if (itemName.contains(".")) {
                        damage = Integer.parseInt(itemName.split("\\.")[1]);
                        itemName = itemName.split("\\.")[0];
                    }
                    ItemStack dropStack = InfoType.getRecipeElement(itemName, damage);
                    this.func_70099_a(dropStack, 1.0f);
                }
            }
            if (this.type.powerShake > 0) {
                PacketShakeRecoil.sendShakePacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.powerShake, this.type.rangeShake, this.field_71093_bK);
            }
        }
        catch (Exception e) {
            if (FlansMod.printStackTrace) {
                e.printStackTrace();
            }
        }
        finally {
            if (this.field_70170_p != null && !this.field_70170_p.field_72995_K) {
                ProjectileChunkManager.INSTANCE.release(this);
            }
        }
    }

    public void updateManualGuidanceInput(Vector3f position, Vector3f look, boolean hoverCommand, float collectiveCommand, float yawCommand) {
        if (this.passiveAPSDisrupted) {
            return;
        }
        this.ownerPos = position;
        this.ownerLook = look;
        this.manualHoverCommand = hoverCommand;
        this.manualDroneCollectiveCommand = MathHelper.func_76131_a((float)collectiveCommand, (float)-1.0f, (float)1.0f);
        this.manualDroneYawCommand = MathHelper.func_76131_a((float)yawCommand, (float)-1.0f, (float)1.0f);
        this.lastManualGuidanceTick = this.field_70173_aa;
    }

    public boolean isPassiveAPSDisrupted() {
        return this.passiveAPSDisrupted;
    }

    public void activatePassiveAPSDisruption(int seed) {
        if (this.passiveAPSDisrupted) {
            return;
        }
        this.passiveAPSDisrupted = true;
        this.passiveAPSSeed = seed == 0 ? 1 : seed;
        this.passiveAPSTicks = 0;
        this.lockedOnTo = null;
        this.ownerLook = null;
    }

    private boolean isFlyOverTopAttackEligible() {
        return this.type != null && this.type.flyOverTopAttack && (this.type.manualGuidance || this.type.enableSACLOS) && !this.type.trueManual && !this.type.TVguided && !this.type.rotorcraftDroneFlight && !this.type.TPVdrone;
    }

    private boolean updateFlyOverTopAttack() {
        Vector3f desired;
        if (!this.isFlyOverTopAttackEligible() || this.passiveAPSDisrupted) {
            return false;
        }
        if (this.flyOverTopAttackRetargetCooldown > 0) {
            --this.flyOverTopAttackRetargetCooldown;
            if (this.flyOverTopAttackRetargetCooldown == 0) {
                this.flyOverTopAttackRejectedTarget = null;
            }
        }
        if (this.flyOverTopAttackState == 0) {
            if (!this.field_70170_p.field_72995_K && !this.flyOverTopAttackSpent && this.field_70173_aa > 2 && (this.field_70173_aa & 1) == 0) {
                this.findFlyOverTopAttackTarget();
            }
            return false;
        }
        EntityDriveable target = this.flyOverTopAttackTarget;
        if (target != null && !target.field_70128_L && target.isPartIntact(EnumDriveablePart.core)) {
            this.flyOverTopAttackAimPoint = target.getFlyOverTopAttackPoint(this.type.flyOverTopAttackClearance);
        } else if (!this.field_70170_p.field_72995_K) {
            this.releaseFlyOverTopAttack(false);
            return false;
        }
        if (this.flyOverTopAttackAimPoint == null) {
            return false;
        }
        if (!this.field_70170_p.field_72995_K && this.shouldReleaseFlyOverTopAttack(target)) {
            this.releaseFlyOverTopAttack(true);
            return false;
        }
        double speed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (speed < 1.0E-4) {
            return false;
        }
        Vector3f aim = new Vector3f(this.flyOverTopAttackAimPoint);
        if (target != null) {
            double horizontalDistance = Math.sqrt(((double)aim.x - this.field_70165_t) * ((double)aim.x - this.field_70165_t) + ((double)aim.z - this.field_70161_v) * ((double)aim.z - this.field_70161_v));
            double horizontalSpeed = Math.max(0.1, Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y));
            double leadTicks = Math.min(10.0, horizontalDistance / horizontalSpeed);
            aim.x = (float)((double)aim.x + target.field_70159_w * leadTicks);
            aim.y = (float)((double)aim.y + target.field_70181_x * leadTicks);
            aim.z = (float)((double)aim.z + target.field_70179_y * leadTicks);
            this.flyOverTopAttackAimPoint = new Vector3f(aim);
        }
        if ((desired = new Vector3f((float)((double)aim.x - this.field_70165_t), (float)((double)aim.y - this.field_70163_u), (float)((double)aim.z - this.field_70161_v))).lengthSquared() < 1.0E-6f) {
            return false;
        }
        desired.normalise();
        Vector3f current = new Vector3f((float)(this.field_70159_w / speed), (float)(this.field_70181_x / speed), (float)(this.field_70179_y / speed));
        float turn = MathHelper.func_76131_a((float)this.type.flyOverTopAttackTurnRate, (float)0.01f, (float)1.0f);
        Vector3f steered = new Vector3f(current.x + (desired.x - current.x) * turn, current.y + (desired.y - current.y) * turn, current.z + (desired.z - current.z) * turn);
        if (steered.lengthSquared() > 1.0E-6f) {
            steered.normalise();
        }
        this.field_70159_w = (double)steered.x * speed;
        this.field_70181_x = (double)steered.y * speed;
        this.field_70179_y = (double)steered.z * speed;
        if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 3 == 0) {
            PacketTopAttackState.send(this, target, aim);
        }
        double dx = (double)aim.x - this.field_70165_t;
        double dz = (double)aim.z - this.field_70161_v;
        double window = Math.max(0.25, (double)this.type.flyOverTopAttackDetonationWindow);
        double horizontalMotionSq = this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y;
        double crossingTime = horizontalMotionSq < 1.0E-6 ? 0.0 : MathHelper.func_151237_a((double)((dx * this.field_70159_w + dz * this.field_70179_y) / horizontalMotionSq), (double)0.0, (double)1.0);
        double closestDx = dx - this.field_70159_w * crossingTime;
        double closestDz = dz - this.field_70179_y * crossingTime;
        boolean closeEnough = closestDx * closestDx + closestDz * closestDz <= window * window;
        double verticalWindow = Math.max(1.0, Math.abs(this.field_70181_x) + (double)this.type.flyOverTopAttackClearance);
        double crossingY = this.field_70163_u + this.field_70181_x * crossingTime;
        if (!this.field_70170_p.field_72995_K && closeEnough && Math.abs((double)aim.y - crossingY) <= verticalWindow) {
            this.func_70107_b(aim.x, aim.y, aim.z);
            this.applyFlyOverTopAttackStrike(target);
            this.func_70106_y();
            return true;
        }
        return false;
    }

    private boolean shouldReleaseFlyOverTopAttack(EntityDriveable target) {
        Vector3f command;
        double targetZ;
        double targetY;
        if (target == null) {
            return false;
        }
        Vector3f targetPoint = target.getFlyOverTopAttackPoint(this.type.flyOverTopAttackClearance);
        double dx = (double)targetPoint.x - this.field_70165_t;
        double dy = (double)targetPoint.y - this.field_70163_u;
        double dz = (double)targetPoint.z - this.field_70161_v;
        double targetDistanceSq = dx * dx + dy * dy + dz * dz;
        if (targetDistanceSq < 64.0) {
            return false;
        }
        double speed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (speed < 1.0E-4) {
            return false;
        }
        double targetDistance = Math.sqrt(targetDistanceSq);
        double targetX = dx / targetDistance;
        double flightDot = targetX * this.field_70159_w / speed + (targetY = dy / targetDistance) * this.field_70181_x / speed + (targetZ = dz / targetDistance) * this.field_70179_y / speed;
        if (flightDot < -0.2) {
            return true;
        }
        if (this.type.manualGuidance && this.ownerLook != null && (command = new Vector3f(this.ownerLook)).lengthSquared() > 1.0E-6f) {
            command.normalise();
            double commandDot = targetX * (double)command.x + targetY * (double)command.y + targetZ * (double)command.z;
            if (commandDot < 0.55) {
                return true;
            }
        }
        return false;
    }

    private void releaseFlyOverTopAttack(boolean rejectCurrentTarget) {
        EntityDriveable rejectedTarget = this.flyOverTopAttackTarget;
        this.flyOverTopAttackState = 0;
        this.flyOverTopAttackTarget = null;
        this.flyOverTopAttackAimPoint = null;
        this.flyOverTopAttackSpent = false;
        if (rejectCurrentTarget && rejectedTarget != null) {
            this.flyOverTopAttackRejectedTarget = rejectedTarget;
            this.flyOverTopAttackRetargetCooldown = 15;
        }
        if (!this.field_70170_p.field_72995_K) {
            PacketTopAttackState.sendRelease(this);
        }
    }

    private void findFlyOverTopAttackTarget() {
        double speed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (speed < 1.0E-4) {
            return;
        }
        double range = Math.max(4.0, (double)this.type.flyOverTopAttackAcquireRange);
        double fx = this.field_70159_w / speed;
        double fy = this.field_70181_x / speed;
        double fz = this.field_70179_y / speed;
        double endX = this.field_70165_t + fx * range;
        double endY = this.field_70163_u + fy * range;
        double endZ = this.field_70161_v + fz * range;
        double padding = Math.max(1.0, (double)this.type.flyOverTopAttackCorridor) + 8.0;
        AxisAlignedBB corridor = AxisAlignedBB.func_72330_a((double)(Math.min(this.field_70165_t, endX) - padding), (double)(Math.min(this.field_70163_u, endY) - padding), (double)(Math.min(this.field_70161_v, endZ) - padding), (double)(Math.max(this.field_70165_t, endX) + padding), (double)(Math.max(this.field_70163_u, endY) + padding), (double)(Math.max(this.field_70161_v, endZ) + padding));
        List candidates = this.field_70170_p.func_72872_a(EntityVehicle.class, corridor);
        EntityDriveable launchVehicle = this.getOwnerDriveable();
        EntityDriveable best = null;
        double bestAlong = Double.MAX_VALUE;
        for (EntityVehicle vehicle : candidates) {
            if (vehicle == null || vehicle == launchVehicle || vehicle == this.flyOverTopAttackRejectedTarget || vehicle.field_70128_L || !vehicle.isPartIntact(EnumDriveablePart.core) || this.isFriendlyFlyOverTarget(vehicle)) continue;
            Vector3f roof = vehicle.getFlyOverTopAttackPoint(0.25f);
            double tx = (double)roof.x - this.field_70165_t;
            double ty = (double)(roof.y - this.type.flyOverTopAttackClearance) - this.field_70163_u;
            double tz = (double)roof.z - this.field_70161_v;
            double along = tx * fx + ty * fy + tz * fz;
            if (along <= 0.0 || along > range) continue;
            double distanceSq = tx * tx + ty * ty + tz * tz;
            double lateralSq = Math.max(0.0, distanceSq - along * along);
            double vehicleRadius = Math.min(8.0, Math.max(1.0, (double)vehicle.getDriveableType().getRenderBoundsRadius()));
            double allowed = Math.max(0.25, (double)this.type.flyOverTopAttackCorridor) + vehicleRadius;
            if (lateralSq > allowed * allowed || this.field_70170_p.func_72901_a(Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v), Vec3.func_72443_a((double)roof.x, (double)roof.y, (double)roof.z), false) != null || !(along < bestAlong)) continue;
            best = vehicle;
            bestAlong = along;
        }
        if (best != null) {
            this.flyOverTopAttackTarget = best;
            this.flyOverTopAttackAimPoint = best.getFlyOverTopAttackPoint(this.type.flyOverTopAttackClearance);
            this.flyOverTopAttackState = 1;
            this.flyOverTopAttackSpent = true;
            this.lockedOnTo = null;
            PacketTopAttackState.send(this, best, this.flyOverTopAttackAimPoint);
        }
    }

    private EntityDriveable getOwnerDriveable() {
        if (this.owner == null) {
            return null;
        }
        if (this.owner.field_70154_o instanceof EntitySeat) {
            return ((EntitySeat)this.owner.field_70154_o).driveable;
        }
        return this.owner.field_70154_o instanceof EntityDriveable ? (EntityDriveable)this.owner.field_70154_o : null;
    }

    private boolean isFriendlyFlyOverTarget(EntityDriveable target) {
        if (!(this.owner instanceof EntityPlayerMP) || target == null || target.seats == null || TeamsManager.getInstance() == null || TeamsManager.getInstance().currentRound == null) {
            return false;
        }
        PlayerData attacker = PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayerMP)this.owner));
        if (attacker == null || attacker.team == null) {
            return false;
        }
        for (EntitySeat seat : target.seats) {
            PlayerData victim;
            if (seat == null || !(seat.field_70153_n instanceof EntityPlayerMP) || (victim = PlayerHandler.getPlayerData((EntityPlayer)((EntityPlayerMP)seat.field_70153_n))) == null || victim.team == null || !victim.team.shortName.equals(attacker.team.shortName)) continue;
            return !TeamsManager.getInstance().currentRound.gametype.getFriendlyFire();
        }
        return false;
    }

    private void applyFlyOverTopAttackStrike(EntityDriveable target) {
        if (target == null || target.field_70128_L || this.isFriendlyFlyOverTarget(target)) {
            return;
        }
        Vector3f roof = target.getFlyOverTopAttackPoint(0.25f);
        ArrayList<BulletHit> hits = new ArrayList<BulletHit>();
        Vector3f origin = new Vector3f(roof.x, (float)this.field_70163_u, roof.z);
        float rayLength = Math.max(6.0f, this.type.flyOverTopAttackClearance + target.getDriveableType().getRenderBoundsRadius() * 2.0f + 2.0f);
        Vector3f downward = new Vector3f(0.0f, -rayLength, 0.0f);
        if (EntityBullet.addValidHits(hits, target.attackFromBullet(origin, downward, this.evilBullet)) == 0) {
            EntityBullet.addValidHits(hits, target.attackFromBulletClassic(origin, downward, this.evilBullet));
        }
        Collections.sort(hits);
        boolean hit = false;
        for (BulletHit result : hits) {
            if (!(result instanceof DriveableHit)) continue;
            DriveableHit driveableHit = (DriveableHit)result;
            target.lastAtkEntity = this.owner;
            target.recordVehicleKillAttribution(this.owner, this.type, 0);
            this.penetratingPower = target.bulletHit(this, driveableHit, this.penetratingPower);
            this.showDebugHit(origin.x + downward.x * result.intersectTime, origin.y + downward.y * result.intersectTime, origin.z + downward.z * result.intersectTime, 1.0f, 0.35f, 0.0f);
            hit = true;
            if (!(this.penetratingPower <= 0.0f)) continue;
            break;
        }
        if (hit && this.owner instanceof EntityPlayerMP) {
            FlansMod.getPacketHandler().sendTo(new PacketHitMarker(false, Math.max(0, Math.round(this.penetratingPower)), false), (EntityPlayerMP)this.owner);
        }
    }

    public void syncFlyOverTopAttack(EntityDriveable target, Vector3f aim, double syncedMotionX, double syncedMotionY, double syncedMotionZ) {
        this.flyOverTopAttackState = 1;
        this.flyOverTopAttackSpent = true;
        this.flyOverTopAttackTarget = target;
        this.flyOverTopAttackAimPoint = new Vector3f(aim);
        this.field_70159_w = syncedMotionX;
        this.field_70181_x = syncedMotionY;
        this.field_70179_y = syncedMotionZ;
        this.lockedOnTo = null;
    }

    public void clearFlyOverTopAttack(double syncedMotionX, double syncedMotionY, double syncedMotionZ) {
        this.flyOverTopAttackState = 0;
        this.flyOverTopAttackSpent = false;
        this.flyOverTopAttackTarget = null;
        this.flyOverTopAttackAimPoint = null;
        this.field_70159_w = syncedMotionX;
        this.field_70181_x = syncedMotionY;
        this.field_70179_y = syncedMotionZ;
        this.ownerLook = null;
    }

    private boolean isPassiveAPSEligible() {
        if (this.type == null || this.type.bypassPassiveAPS || this.type.weaponType != EnumWeaponType.MISSILE) {
            return false;
        }
        if (this.type.TVguided || this.type.trueManual || this.type.rotorcraftDroneFlight || this.type.TPVdrone || this.type.shootForSettingPos) {
            return false;
        }
        if (this.type.enableSACLOS) {
            return true;
        }
        if (this.type.lockOnToPlanes || this.type.lockOnToVehicles || this.type.lockOnToMechas || this.type.lockOnToPlayers || this.type.lockOnToLivings || this.lockedOnTo != null) {
            return false;
        }
        return this.type.manualGuidance;
    }

    private void updatePassiveAPS() {
        if (!this.passiveAPSDisrupted && !this.field_70170_p.field_72995_K && this.isPassiveAPSEligible()) {
            if (this.tryPendingPassiveAPS()) {
                return;
            }
            if (this.field_70173_aa > 2 && (this.field_70173_aa & 1) == 0) {
                this.findPassiveAPSTarget();
            }
        }
        if (this.passiveAPSDisrupted) {
            this.applyPassiveAPSSpiral();
        }
    }

    private boolean tryPendingPassiveAPS() {
        if (this.pendingPassiveAPSVehicle == null || this.pendingPassiveAPSLaunchPoint == null) {
            return false;
        }
        EntityVehicle vehicle = this.pendingPassiveAPSVehicle;
        double dx = vehicle.field_70165_t - this.field_70165_t;
        double dy = vehicle.field_70163_u + (double)vehicle.field_70131_O * 0.5 - this.field_70163_u;
        double dz = vehicle.field_70161_v - this.field_70161_v;
        if (vehicle.field_70128_L || !vehicle.isPartIntact(EnumDriveablePart.core) || dx * dx + dy * dy + dz * dz <= 100.0 || this.pendingPassiveAPSWaitTicks++ > 60) {
            this.clearPendingPassiveAPS();
            return false;
        }
        if (vehicle.isPassiveAPSTargetFacing(this.pendingPassiveAPSLaunchPoint)) {
            this.activatePassiveAPSDisruption(this.pendingPassiveAPSSeed);
            PacketPassiveAPS.send(this, vehicle, this.pendingPassiveAPSSeed, this.pendingPassiveAPSLaunchPoint, false, true);
            this.clearPendingPassiveAPS();
            return true;
        }
        return true;
    }

    private void clearPendingPassiveAPS() {
        this.pendingPassiveAPSVehicle = null;
        this.pendingPassiveAPSLaunchPoint = null;
        this.pendingPassiveAPSWaitTicks = 0;
    }

    private void findPassiveAPSTarget() {
        double range = 80.0;
        List candidates = this.field_70170_p.func_72872_a(EntityVehicle.class, this.field_70121_D.func_72314_b(80.0, 80.0, 80.0));
        EntityDriveable launchDriveable = null;
        if (this.owner != null && this.owner.field_70154_o instanceof EntitySeat) {
            launchDriveable = ((EntitySeat)this.owner.field_70154_o).driveable;
        } else if (this.owner != null && this.owner.field_70154_o instanceof EntityDriveable) {
            launchDriveable = (EntityDriveable)this.owner.field_70154_o;
        }
        for (EntityVehicle vehicle : candidates) {
            Vec3 end;
            Vec3 start;
            double interceptRadius;
            double closestSq;
            double dot;
            double tz;
            double ty;
            double tx;
            double distanceSq;
            VehicleType vehicleType;
            if (vehicle == null || vehicle == launchDriveable || vehicle.field_70128_L || !vehicle.isPartIntact(EnumDriveablePart.core) || (vehicleType = vehicle.getVehicleType()) == null || !vehicleType.hasPassiveAPS || (distanceSq = (tx = vehicle.field_70165_t - this.field_70165_t) * tx + (ty = vehicle.field_70163_u + (double)vehicle.field_70131_O * 0.5 - this.field_70163_u) * ty + (tz = vehicle.field_70161_v - this.field_70161_v) * tz) <= 100.0) continue;
            double speedSq = this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y;
            if (distanceSq < 1.0E-4 || speedSq < 1.0E-4 || (dot = tx * this.field_70159_w + ty * this.field_70181_x + tz * this.field_70179_y) <= 0.0 || dot / Math.sqrt(distanceSq * speedSq) < 0.35 || (closestSq = Math.max(0.0, distanceSq - dot * dot / speedSq)) > (interceptRadius = (double)vehicleType.getRenderBoundsRadius() + 4.0) * interceptRadius || this.field_70170_p.func_72901_a(start = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v), end = Vec3.func_72443_a((double)vehicle.field_70165_t, (double)(vehicle.field_70163_u + (double)vehicle.field_70131_O * 0.5), (double)vehicle.field_70161_v), false) != null) continue;
            int seed = this.func_145782_y() * 73471 ^ vehicle.func_145782_y() * 193;
            Vector3f launchPoint = this.initialPos != null ? new Vector3f(this.initialPos) : (this.owner == null ? new Vector3f((float)this.field_70165_t, (float)this.field_70163_u, (float)this.field_70161_v) : new Vector3f((float)this.owner.field_70165_t, (float)this.owner.field_70163_u, (float)this.owner.field_70161_v));
            Vector3f toMissile = new Vector3f((float)(this.field_70165_t - vehicle.field_70165_t), (float)(this.field_70163_u - vehicle.field_70163_u), (float)(this.field_70161_v - vehicle.field_70161_v)).normalise(null);
            Vector3f forward = vehicle.axes == null ? null : vehicle.axes.getXAxis();
            boolean inFrontalArc = forward != null && (double)(forward.x * toMissile.x + forward.y * toMissile.y + forward.z * toMissile.z) >= 0.0;
            boolean forceAim = vehicleType.passiveAPSCanForceAim;
            if (!forceAim && !inFrontalArc) continue;
            if (forceAim) {
                if (!vehicle.triggerPassiveAPSResponse(launchPoint)) continue;
                boolean turretFacing = vehicle.isPassiveAPSTargetFacing(launchPoint);
                PacketPassiveAPS.send(this, vehicle, seed, launchPoint, true, turretFacing);
                if (turretFacing) {
                    this.activatePassiveAPSDisruption(seed);
                    break;
                }
                this.pendingPassiveAPSVehicle = vehicle;
                this.pendingPassiveAPSLaunchPoint = launchPoint;
                this.pendingPassiveAPSSeed = seed;
                this.pendingPassiveAPSWaitTicks = 0;
                break;
            }
            this.activatePassiveAPSDisruption(seed);
            PacketPassiveAPS.send(this, vehicle, seed, launchPoint, false, true);
            break;
        }
    }

    private void applyPassiveAPSSpiral() {
        double speed = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y);
        if (speed < 1.0E-4) {
            return;
        }
        Vector3f forward = new Vector3f((float)(this.field_70159_w / speed), (float)(this.field_70181_x / speed), (float)(this.field_70179_y / speed));
        Vector3f reference = Math.abs(forward.y) < 0.9f ? new Vector3f(0.0f, 1.0f, 0.0f) : new Vector3f(1.0f, 0.0f, 0.0f);
        Vector3f right = Vector3f.cross(forward, reference, null).normalise(null);
        Vector3f up = Vector3f.cross(right, forward, null).normalise(null);
        float phase = (float)this.passiveAPSTicks * 0.82f + (float)(this.passiveAPSSeed & 0xFF) * 0.03125f;
        float strength = Math.min(0.28f, 0.055f + (float)this.passiveAPSTicks * 0.009f);
        float bias = (this.passiveAPSSeed >>> 8 & 1) == 0 ? 0.045f : -0.045f;
        Vector3f disrupted = new Vector3f(forward.x + right.x * (MathHelper.func_76126_a((float)phase) * strength + bias) + up.x * MathHelper.func_76134_b((float)phase) * strength, forward.y + right.y * (MathHelper.func_76126_a((float)phase) * strength + bias) + up.y * MathHelper.func_76134_b((float)phase) * strength, forward.z + right.z * (MathHelper.func_76126_a((float)phase) * strength + bias) + up.z * MathHelper.func_76134_b((float)phase) * strength).normalise(null);
        this.field_70159_w = (double)disrupted.x * speed;
        this.field_70181_x = (double)disrupted.y * speed;
        this.field_70179_y = (double)disrupted.z * speed;
        ++this.passiveAPSTicks;
    }

    public boolean getDroneHoverCommand() {
        return this.field_70170_p.field_72995_K && this.owner == Minecraft.func_71410_x().field_71439_g ? Keyboard.isKeyDown((int)KeyInputHandler.modeKey.func_151463_i()) : this.manualHoverCommand;
    }

    public boolean hasValidDroneController() {
        if (this.owner == null || this.owner.field_70128_L || this.type == null || !this.type.manualGuidance) {
            return false;
        }
        if (this.type.TPVdrone && !(this.owner.field_70154_o instanceof EntitySeat) && !(this.owner.field_70154_o instanceof EntityDriveable)) {
            return false;
        }
        if (this.field_70170_p.field_72995_K) {
            return true;
        }
        return this.field_70173_aa <= this.type.droneControllerGraceTicks || this.field_70173_aa - this.lastManualGuidanceTick <= this.type.droneControllerGraceTicks;
    }

    public float getDroneControlSignal() {
        if (this.owner == null) {
            return 0.0f;
        }
        EntityDriveable driveable = null;
        if (this.owner.field_70154_o instanceof EntitySeat) {
            driveable = ((EntitySeat)this.owner.field_70154_o).driveable;
        } else if (this.owner.field_70154_o instanceof EntityDriveable) {
            driveable = (EntityDriveable)this.owner.field_70154_o;
        }
        return driveable == null ? 0.0f : MathHelper.func_76131_a((float)driveable.pitchSignal, (float)-1.0f, (float)1.0f);
    }

    private EntityDriveable getDroneControllerDriveable() {
        if (this.owner == null) {
            return null;
        }
        if (this.owner.field_70154_o instanceof EntitySeat) {
            return ((EntitySeat)this.owner.field_70154_o).driveable;
        }
        return this.owner.field_70154_o instanceof EntityDriveable ? (EntityDriveable)this.owner.field_70154_o : null;
    }

    public float getDroneCollectiveInput() {
        return MathHelper.func_76131_a((float)(0.5f + this.getDroneCollectiveCommand() * 0.5f), (float)0.0f, (float)1.0f);
    }

    public float getDroneYawInput() {
        return this.getDroneYawCommand();
    }

    private float getDroneCollectiveCommand() {
        if (this.field_70170_p.field_72995_K && this.owner == Minecraft.func_71410_x().field_71439_g) {
            boolean descend;
            boolean climb = Keyboard.isKeyDown((int)Minecraft.func_71410_x().field_71474_y.field_74351_w.func_151463_i());
            return climb == (descend = Keyboard.isKeyDown((int)Minecraft.func_71410_x().field_71474_y.field_74368_y.func_151463_i())) ? 0.0f : (climb ? 1.0f : -1.0f);
        }
        return this.manualDroneCollectiveCommand;
    }

    private float getDroneYawCommand() {
        if (this.field_70170_p.field_72995_K && this.owner == Minecraft.func_71410_x().field_71439_g) {
            boolean right;
            boolean left = Keyboard.isKeyDown((int)Minecraft.func_71410_x().field_71474_y.field_74370_x.func_151463_i());
            return left == (right = Keyboard.isKeyDown((int)Minecraft.func_71410_x().field_71474_y.field_74366_z.func_151463_i())) ? 0.0f : (right ? 1.0f : -1.0f);
        }
        return this.manualDroneYawCommand;
    }

    public Vector3f getDroneAimVector() {
        Vector3f aim;
        Vector3f vector3f = this.field_70170_p.field_72995_K && this.owner == Minecraft.func_71410_x().field_71439_g ? this.getLocalDroneAimVector() : (aim = this.ownerLook != null ? new Vector3f(this.ownerLook) : this.getManualGuidanceLookVector());
        if (aim.lengthSquared() < 1.0E-6f) {
            return new Vector3f(1.0f, 0.0f, 0.0f);
        }
        aim.normalise();
        return aim;
    }

    public static boolean captureLocalRotorcraftDroneMouse(EntityPlayer player, int deltaX, int deltaY) {
        if (localRotorcraftDrone == null || EntityBullet.localRotorcraftDrone.field_70128_L || EntityBullet.localRotorcraftDrone.owner != player || EntityBullet.localRotorcraftDrone.type == null || !EntityBullet.localRotorcraftDrone.type.rotorcraftDroneFlight) {
            return false;
        }
        localRotorcraftDrone.captureLocalDroneAim(deltaX, deltaY);
        return true;
    }

    private Vector3f getLocalDroneAimVector() {
        this.initialiseLocalDroneAim();
        float yawRadians = this.localDroneAimYaw * (float)Math.PI / 180.0f;
        float pitchRadians = this.localDroneAimPitch * (float)Math.PI / 180.0f;
        float horizontal = MathHelper.func_76134_b((float)pitchRadians);
        return new Vector3f(-MathHelper.func_76126_a((float)yawRadians) * horizontal, -MathHelper.func_76126_a((float)pitchRadians), MathHelper.func_76134_b((float)yawRadians) * horizontal);
    }

    private void captureLocalDroneAim(int deltaX, int deltaY) {
        this.initialiseLocalDroneAim();
        float sensitivity = Minecraft.func_71410_x().field_71474_y.field_74341_c;
        float mouseScale = sensitivity * sensitivity * sensitivity * 1.2f;
        this.localDroneAimYaw += (float)deltaX * mouseScale;
        this.localDroneAimPitch = MathHelper.func_76131_a((float)(this.localDroneAimPitch - (float)deltaY * mouseScale), (float)-80.0f, (float)80.0f);
    }

    private void initialiseLocalDroneAim() {
        if (this.localDroneAimInitialized) {
            return;
        }
        Vector3f initial = this.getManualGuidanceLookVector();
        if (initial.lengthSquared() < 1.0E-6f) {
            initial = new Vector3f(0.0f, 0.0f, 1.0f);
        }
        initial.normalise();
        this.localDroneAimYaw = (float)(Math.atan2(-initial.x, initial.z) * 180.0 / Math.PI);
        this.localDroneAimPitch = (float)(-Math.asin(MathHelper.func_76131_a((float)initial.y, (float)-1.0f, (float)1.0f)) * 180.0 / Math.PI);
        this.localDroneAimInitialized = true;
    }

    public void quietlyRemoveForChunkLoading() {
        if (!this.field_70128_L) {
            super.func_70106_y();
        }
        if (this.field_70170_p != null && !this.field_70170_p.field_72995_K) {
            ProjectileChunkManager.INSTANCE.release(this);
        }
    }

    public UUID getChunkLoadingOwnerId() {
        if (this.chunkLoadingOwnerId == null && this.owner instanceof EntityPlayer) {
            this.chunkLoadingOwnerId = this.owner.func_110124_au();
        }
        return this.chunkLoadingOwnerId;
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

    public void detonate() {
        if (this.field_70173_aa < this.type.primeDelay) {
            return;
        }
        if (this.detonated) {
            return;
        }
        this.detonated = true;
        this.sendProNavDebugImpact(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        PacketPlaySound.sendSoundPacket(this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0, this.field_71093_bK, this.type.detonateSound, true);
        if (!this.field_70170_p.field_72995_K && this.type.explosionRadius > 0.1f) {
            if (this.owner instanceof EntityPlayer) {
                new FlansModExplosion(this.field_70170_p, this, (EntityPlayer)this.owner, this.type, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, TeamsManager.explosions && this.type.explosionBreaksBlocks, this.type.explosionDamageVsLiving, this.type.explosionDamageVsPlayer, this.type.explosionDamageVsPlane, this.type.explosionDamageVsVehicle, this.type.smokeParticleCount, this.type.debrisParticleCount);
                this.field_70128_L = true;
            } else {
                this.field_70170_p.func_72876_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.type.explosionRadius, TeamsManager.explosions && this.type.explosionBreaksBlocks);
                this.field_70128_L = true;
            }
        }
        if (!this.field_70170_p.field_72995_K && this.type.fireRadius > 0.1f) {
            for (float i = -this.type.fireRadius; i < this.type.fireRadius; i += 1.0f) {
                for (float j = -this.type.fireRadius; j < this.type.fireRadius; j += 1.0f) {
                    for (float k = -this.type.fireRadius; k < this.type.fireRadius; k += 1.0f) {
                        int x = MathHelper.func_76128_c((double)((double)i + this.field_70165_t));
                        int y = MathHelper.func_76128_c((double)((double)j + this.field_70163_u));
                        int z = MathHelper.func_76128_c((double)((double)k + this.field_70161_v));
                        if (!(i * i + j * j + k * k <= this.type.fireRadius * this.type.fireRadius) || this.field_70170_p.func_147439_a(x, y, z) != Blocks.field_150350_a || !this.field_70146_Z.nextBoolean()) continue;
                        this.field_70170_p.func_147465_d(x, y, z, (Block)Blocks.field_150480_ab, 0, 3);
                    }
                }
            }
        }
        for (int i = 0; i < this.type.explodeParticles; ++i) {
            this.field_70170_p.func_72869_a(this.type.explodeParticleType, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian(), this.field_70146_Z.nextGaussian(), this.field_70146_Z.nextGaussian());
        }
        if (!this.field_70170_p.field_72995_K && this.type.dropItemOnDetonate != null) {
            String itemName = this.type.dropItemOnDetonate;
            int damage = 0;
            if (itemName.contains(".")) {
                damage = Integer.parseInt(itemName.split("\\.")[1]);
                itemName = itemName.split("\\.")[0];
            }
            ItemStack dropStack = InfoType.getRecipeElement(itemName, damage);
            this.func_70099_a(dropStack, 1.0f);
        }
    }

    public void func_70014_b(NBTTagCompound tag) {
        if (this.type == null) {
            FlansMod.log("EntityBullet.writeEntityToNBT() Error: BulletType is null (" + this + ")");
            this.func_70106_y();
            return;
        }
        tag.func_74778_a("type", this.type.shortName);
        tag.func_74757_a("useAlternateModel", this.useAlternateModel);
        tag.func_74757_a("tracerBeamActive", this.tracerBeamActive);
        if (this.owner == null) {
            tag.func_74778_a("owner", "null");
        } else {
            tag.func_74778_a("owner", this.owner.func_70005_c_());
        }
    }

    public void func_70037_a(NBTTagCompound tag) {
        String typeString = tag.func_74779_i("type");
        String ownerName = tag.func_74779_i("owner");
        if (typeString != null) {
            this.type = BulletType.getBullet(typeString);
        }
        this.useAlternateModel = tag.func_74767_n("useAlternateModel");
        this.tracerBeamActive = tag.func_74767_n("tracerBeamActive");
        if (this.type == null) {
            this.field_70128_L = true;
            return;
        }
        if (this.type.despawnTime <= 0) {
            this.field_70128_L = true;
        }
        if (ownerName != null && !ownerName.equals("null")) {
            this.owner = FMLCommonHandler.instance().getMinecraftServerInstance().func_71203_ab().func_152612_a(ownerName);
        }
    }

    public float func_70053_R() {
        return this.type.hitBoxSize;
    }

    public void setSubmunitionDelay() {
        this.submunitionDelay = this.type.subMunitionTimer;
        this.hasSetSubDelay = true;
    }

    public void DeploySubmunitions() {
        ItemShootable itemShootable = (ItemShootable)GameRegistry.findItem((String)"flansmod", (String)this.type.submunition);
        ShootableType shootType = itemShootable.type;
        World world = this.field_70170_p;
        EntityLivingBase entityplayer = (EntityLivingBase)this.owner;
        for (int sm = 0; sm < this.type.numSubmunitions; ++sm) {
            world.func_72838_d((Entity)itemShootable.getEntity(world, new Vector3f(this.field_70165_t, this.field_70163_u, this.field_70161_v), new Vector3f(this.field_70159_w, this.field_70181_x, this.field_70179_y), entityplayer, this.type.submunitionSpread, this.damage, this.speedA, 0, this.firedFrom));
        }
        if (this.type.destroyOnDeploySubmunition) {
            this.detonate();
        }
    }

    public int func_70070_b(float par1) {
        int j;
        if (this.type.hasLight) {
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

    public boolean canInheritShooterMotion() {
        return this.type != null && !this.type.torpedo && !this.type.VLS && !this.type.manualGuidance && !this.type.radarGuided && !this.type.TVguided && !this.type.enableSACLOS && !this.type.usesProportionalNavigation() && !this.type.lockOnToPlanes && !this.type.lockOnToVehicles && !this.type.lockOnToMechas && !this.type.lockOnToPlayers && !this.type.lockOnToLivings;
    }

    public void writeSpawnData(ByteBuf data) {
        data.writeDouble(this.field_70159_w);
        data.writeDouble(this.field_70181_x);
        data.writeDouble(this.field_70179_y);
        data.writeInt(this.impactX);
        data.writeInt(this.impactY);
        data.writeInt(this.impactZ);
        data.writeInt(this.lockedOnTo == null ? -1 : this.lockedOnTo.func_145782_y());
        ByteBufUtils.writeUTF8String((ByteBuf)data, (String)this.type.shortName);
        data.writeBoolean(this.useAlternateModel);
        data.writeBoolean(this.type.tracerBeam || this.useAlternateModel && this.type.alternateTracerBeam);
        if (this.owner == null) {
            ByteBufUtils.writeUTF8String((ByteBuf)data, (String)"null");
        } else {
            ByteBufUtils.writeUTF8String((ByteBuf)data, (String)this.owner.func_70005_c_());
        }
        data.writeBoolean(this.continuousBallistics);
        data.writeInt(this.shotSequence);
    }

    public void readSpawnData(ByteBuf data) {
        try {
            this.field_70159_w = data.readDouble();
            this.field_70181_x = data.readDouble();
            this.field_70179_y = data.readDouble();
            this.impactX = data.readInt();
            this.impactY = data.readInt();
            this.impactZ = data.readInt();
            int lockedOnToID = data.readInt();
            if (lockedOnToID != -1) {
                this.lockedOnTo = this.field_70170_p.func_73045_a(lockedOnToID);
            }
            this.type = BulletType.getBullet(ByteBufUtils.readUTF8String((ByteBuf)data));
            this.useAlternateModel = data.readBoolean();
            this.tracerBeamActive = data.readBoolean();
            this.penetratingPower = this.type.penetratingPower;
            String name = ByteBufUtils.readUTF8String((ByteBuf)data);
            this.continuousBallistics = data.isReadable() && data.readBoolean();
            int n = this.shotSequence = data.readableBytes() >= 4 ? data.readInt() : 0;
            if (this.field_70170_p.field_72995_K && this.shotSequence > 0) {
                ClientShotPrediction.acknowledge(this.shotSequence, name);
            }
            for (Object obj : this.field_70170_p.field_72996_f) {
                if (obj == null || !((Entity)obj).func_70005_c_().equals(name)) continue;
                this.owner = (EntityLivingBase)obj;
            }
        }
        catch (Exception e) {
            FlansMod.log("Failed to read bullet owner from server.");
            super.func_70106_y();
            e.printStackTrace();
        }
    }

    public boolean func_70027_ad() {
        return false;
    }

    private static final class ProNavSnapshot {
        final int tick;
        final int targetId;
        final double x;
        final double y;
        final double z;
        final double vx;
        final double vy;
        final double vz;

        ProNavSnapshot(int tick, int targetId, double x, double y, double z, double vx, double vy, double vz) {
            this.tick = tick;
            this.targetId = targetId;
            this.x = x;
            this.y = y;
            this.z = z;
            this.vx = vx;
            this.vy = vy;
            this.vz = vz;
        }
    }
}

