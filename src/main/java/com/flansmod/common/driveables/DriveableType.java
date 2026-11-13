/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemDye
 *  net.minecraft.item.ItemStack
 *  org.apache.commons.lang3.StringUtils
 */
package com.flansmod.common.driveables;

import com.flansmod.client.model.ModelDriveable;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.CollisionBox;
import com.flansmod.common.driveables.DriveablePart;
import com.flansmod.common.driveables.DriveablePosition;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.driveables.PilotGun;
import com.flansmod.common.driveables.Seat;
import com.flansmod.common.driveables.ShootPoint;
import com.flansmod.common.driveables.collisions.CollisionShapeBox;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.paintjob.PaintableType;
import com.flansmod.common.parts.PartType;
import com.flansmod.common.types.TypeFile;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.client.model.ModelBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.StringUtils;

public class DriveableType
extends PaintableType {
    public ModelDriveable model;
    public ModelDriveable modelShitty;
    public String overlay = null;
    public String heliGUI = null;
    public boolean hasScope = false;
    public boolean hasGunsightPos = false;
    public boolean showCrosshair = false;
    public Vector3f scopeCameraOffset = new Vector3f(0.0f, 0.0f, 0.0f);
    public String afterBurnName = "Afterburner";
    public boolean hasAfterBurner = false;
    public boolean evilGolem = false;
    public int evilRange = 188;
    public int evilGravity = 0;
    public float evilSpread = 1.0f;
    public boolean wingLoss = false;
    public boolean tailLoss = false;
    public boolean engineLoss = false;
    public int primaryScreenShake = 5;
    public int secondaryScreenShake = 5;
    private boolean primaryScreenShakeConfigured = false;
    private boolean secondaryScreenShakeConfigured = false;
    public boolean fancyScreenShake = false;
    public float fancyScreenShakePrimaryIntensity = 1.0f;
    public float fancyScreenShakePrimaryDuration = 0.18f;
    public float fancyScreenShakeCoaxIntensity = 0.25f;
    public float fancyScreenShakeCoaxDuration = 0.08f;
    public float fancyScreenShakeRange = 10.0f;
    public boolean missilePrimaryAuto = false;
    public boolean missileSecondaryAuto = false;
    public boolean primaryDoor = false;
    public boolean secondaryDoor = false;
    public boolean autoSmoke = false;
    public boolean vanillaDamage = false;
    public boolean canStab = false;
    public float labjacFuel = 10.0f;
    public boolean Stabilizer = true;
    public boolean transport = false;
    public boolean Artillery = false;
    public HashMap<EnumDriveablePart, CollisionBox> health = new HashMap();
    public HashMap<EnumDriveablePart, CollisionBox> crew = new HashMap();
    public HashMap<EnumDriveablePart, ItemStack[]> partwiseRecipe = new HashMap();
    public ArrayList<ItemStack> driveableRecipe = new ArrayList();
    public boolean acceptAllAmmo = true;
    public List<BulletType> ammo = new ArrayList<BulletType>();
    public boolean harvestBlocks = false;
    public ArrayList<Material> materialsHarvested = new ArrayList();
    public boolean collectHarvest = false;
    public boolean dropHarvest = false;
    public boolean needsThrottle = false;
    public Vector3f harvestBoxSize = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f harvestBoxPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public int reloadSoundTick = 15214541;
    public float fallDamageFactor = 1.0f;
    public String Gunsight = null;
    public String passengerGUI = null;
    public float gunsightZoom = 1.0f;
    public boolean nightScope = false;
    public String[] gunsightOverlays = new String[0];
    public float[] gunsightZooms = new float[0];
    public ArrayList<Integer> thermalGuis = new ArrayList();
    public boolean rangefinder = false;
    public String fcsMode = "Off";
    public float fcsMaxRange = 400.0f;
    public float fcsDropScale = 1.0f;
    public int fcsColor = 65280;
    public String fcsMarker = null;
    public int fcsMarkerSize = 16;
    public int fcsRangeX = 0;
    public int fcsRangeY = 28;
    public int fcsMarkerX = 0;
    public int fcsMarkerY = 0;
    public boolean fcsDebug = false;
    public int fcsDebugX = 8;
    public int fcsDebugY = 80;
    public int fcsStabilizerX = 150;
    public int fcsStabilizerY = -100;
    public float fcsRangeScale = 1.0f;
    public float fcsLabelScale = 1.0f;
    public float fcsDebugScale = 1.0f;
    public float fcsMarkerScale = 1.0f;
    public float fcsStabilizerScale = 1.0f;
    public boolean fcsEditMode = false;
    public HashMap<Integer, int[]> fcsRangePosBySight = new HashMap();
    public HashMap<Integer, int[]> fcsLabelPosBySight = new HashMap();
    public HashMap<Integer, int[]> fcsMarkerPosBySight = new HashMap();
    public HashMap<Integer, int[]> fcsDebugPosBySight = new HashMap();
    public HashMap<Integer, int[]> fcsStabilizerPosBySight = new HashMap();
    public HashMap<Integer, Float> fcsRangeScaleBySight = new HashMap();
    public HashMap<Integer, Float> fcsLabelScaleBySight = new HashMap();
    public HashMap<Integer, Float> fcsMarkerScaleBySight = new HashMap();
    public HashMap<Integer, Float> fcsDebugScaleBySight = new HashMap();
    public HashMap<Integer, Float> fcsStabilizerScaleBySight = new HashMap();
    public HashMap<Integer, Integer> fcsColorBySight = new HashMap();
    public boolean fcsRequireRangeKey = true;
    public String fcsLabel = "";
    public int fcsLabelX = 0;
    public int fcsLabelY = 16;
    public float fcsHorizontalDrag = -1.0f;
    public float fcsVerticalDrag = -1.0f;
    public float fcsBarrelMaxCorrection = 20.0f;
    public String fcsWeapon = "Primary";
    public boolean unlimitedOxygen = false;
    public boolean epicShip = false;
    public int weightLimit = 5000;
    public float tier = -10.0f;
    public float expValue = 50.0f;
    public float repairCost = 1488.0f;
    public boolean radarVisible = true;
    public boolean hasRadar = false;
    public boolean hasPlaneRadar = false;
    public float radarRange = 69.0f;
    public int radarPositionOffset = 0;
    public int radarRefreshDelay = 0;
    public boolean turretTossTrue = false;
    public String turretGrenade = "turretGore";
    public int slbmFlightType = 0;
    public int slbmDelay = 80;
    public int slbmRange = 300;
    public int slbmStrength = 10;
    public int slbmWarheadType = 0;
    public float energyRate = 1.0f;
    public float energyLossRate = 1.0f;
    public float muzzleVelocity = 1000.0f;
    public float projectileMass = 0.1f;
    public boolean showReload = true;
    public boolean solid = false;
    public EnumWeaponType primary = EnumWeaponType.NONE;
    public EnumWeaponType secondary = EnumWeaponType.NONE;
    public boolean alternatePrimary = false;
    public boolean alternateSecondary = false;
    public float shootDelayPrimary = 1.0f;
    public float shootDelaySecondary = 1.0f;
    public int launchDelayPrimary = 0;
    public int launchDelaySecondary = 0;
    public EnumFireMode modePrimary = EnumFireMode.FULLAUTO;
    public EnumFireMode modeSecondary = EnumFireMode.FULLAUTO;
    public String shootSoundPrimary;
    public String shootSoundSecondary;
    public String shootReloadSound;
    public ArrayList<ShootPoint> shootPointsPrimary = new ArrayList();
    public ArrayList<ShootPoint> shootPointsSecondary = new ArrayList();
    public ArrayList<PilotGun> pilotGuns = new ArrayList();
    public int reloadTimePrimary = 0;
    public int reloadTimeSecondary = 0;
    public String reloadSoundPrimary = "";
    public String reloadSoundSecondary = "";
    public int placeTimePrimary = 5;
    public int placeTimeSecondary = 5;
    public String placeSoundPrimary = "";
    public String placeSoundSecondary = "";
    public int numPassengers = 0;
    public Seat[] seats;
    public int numPassengerGunners = 0;
    public float vehicleGunModelScale = 1.0f;
    public ArrayList<ShootParticle> shootParticlesPrimary = new ArrayList();
    public ArrayList<ShootParticle> shootParticlesSecondary = new ArrayList();
    public int numCargoSlots;
    public int numBombSlots;
    public int numMissileSlots;
    public int fuelTankSize = 100;
    public float yOffset = 0.625f;
    public float cameraDistance = 5.0f;
    public ArrayList<ParticleEmitter> emitters = new ArrayList();
    public ArrayList<AfterBurnEmitter> afterBurns = new ArrayList();
    public boolean leaveWreck = false;
    public int wreckLifetime = 2000;
    public boolean wreckSmoke = true;
    public String wreckModel = "";
    public ModelDriveable wreckModelObj;
    public String wreckTexture = "";
    public boolean wreckRendersFancyTracks = false;
    public float throttleModifier = 0.8f;
    public float maxThrottle = 1.0f;
    public float maxNegativeThrottle = 0.0f;
    public float clutchBrake = 0.0f;
    public Vector3f turretOrigin = new Vector3f();
    public Vector3f turretOriginOffset = new Vector3f();
    public DriveablePosition[] wheelPositions = new DriveablePosition[0];
    public float wheelSpringStrength = 0.5f;
    public float wheelStepHeight = 1.5f;
    public boolean canRoll = true;
    public ArrayList<DriveablePosition> collisionPoints = new ArrayList();
    public float drag = 1.0f;
    public boolean floatOnWater = false;
    public boolean placeableOnLand = true;
    public boolean placeableOnWater = false;
    public boolean placeableOnSponge = false;
    public boolean placeableOnPumpkin = false;
    public float buoyancy = 0.0165f;
    public float floatOffset = 0.0f;
    public float bulletDetectionRadius = 5.0f;
    public static float maxBulletDetectionRadius = 5.0f;
    public boolean onRadar = false;
    public int animFrames = 3;
    public String idleSound;
    public int idleSoundRange = 15;
    public int idleSoundLength = 50;
    public String engineSound;
    public int engineSoundRange = 69;
    public String tracksSound;
    public int tracksSoundRange = 88;
    public String remountTroopSound;
    public String deployTroopSound;
    @Deprecated
    public int startSoundRange = 50;
    @Deprecated
    public String startSound;
    @Deprecated
    public int startSoundLength;
    @Deprecated
    public int engineSoundLength;
    @Deprecated
    public String backSound;
    @Deprecated
    public int backSoundRange = 50;
    @Deprecated
    public int backSoundLength;
    public String sonicBoomSound = "sonicBoom";
    public int stukaSoundLength;
    public int stukaSoundRange = 50;
    public String stukaSound = "";
    public int stukaSpeed = 9000;
    public boolean legacyEngineSounds = false;
    public boolean collisionDamageEnable = true;
    public boolean pushOnCollision = true;
    public float collisionDamageThrottle = 0.3f;
    public float collisionDamageTimes = 25.0f;
    public boolean enableReloadTime = false;
    public boolean canMountEntity = false;
    public boolean inshallah = false;
    public boolean centralControl = false;
    public float bulletSpread = 0.0f;
    public float bulletSpeed = 3.0f;
    public boolean rangingGun = false;
    public boolean isExplosionWhenDestroyed = false;
    public boolean nuclearDeath = false;
    public boolean bigDeath = false;
    public boolean Death = false;
    public float isExplosionWhenDestroyedRadius = 0.0f;
    public String lockedOnSound = "";
    public int soundTime = 0;
    public int canLockOnAngle = 10;
    public int lockOnSoundTime = 60;
    public String lockOnSound = "";
    public int maxRangeLockOn = 500;
    public int lockedOnSoundRange = 5;
    public String lockingOnSound = "";
    public boolean lockOnToPlanes = false;
    public boolean lockOnToVehicles = false;
    public boolean lockOnToMechas = false;
    public boolean lockOnToPlayers = false;
    public boolean lockOnToLivings = false;
    public boolean hasFlare = false;
    public int flareDelay = 500;
    public String flareSound = "";
    public int timeFlareUsing = 10;
    public String distantFlareSound;
    public int distantFlareSoundRange = 100;
    public int ticksRepairing = 200;
    public int repairDelay = 200;
    public int APSdelayMax = 295;
    public boolean hasAPS = false;
    public int radarDetectableAltitude = -1;
    public boolean stealth = false;
    public float recoilDist = 7.0f;
    public float recoilTime = 7.0f;
    public boolean fixedPrimaryFire = false;
    public Vector3f primaryFireAngle = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean fixedSecondaryFire = false;
    public Vector3f secondaryFireAngle = new Vector3f(0.0f, 0.0f, 0.0f);
    public float gunLength = 0.0f;
    public boolean setPlayerInvisible = false;
    public boolean setPlayerInvisibleDoorOpen = false;
    public boolean setPlayerInvisibleDoorClose = false;
    public boolean invinciblePilotType = true;
    public float maxThrottleInWater = 0.5f;
    public ArrayList<Vector3f> leftTrackPoints = new ArrayList();
    public ArrayList<Vector3f> rightTrackPoints = new ArrayList();
    public float trackLinkLength = 0.0f;
    public boolean IT1 = false;
    public static ArrayList<DriveableType> types = new ArrayList();
    public ArrayList<CollisionShapeBox> collisionBox = new ArrayList();
    public boolean fancyCollision = false;
    private float cachedRenderBoundsRadius = -1.0f;
    public CollisionShapeBox colbox;
    public float maxDepth = 40.0f;
    public float maxOxygen = 9001.0f;
    public float oxygen = 9001.0f;
    public boolean canDive = false;
    public boolean fancyShip = false;
    public boolean panic = false;
    public boolean mechStomp = false;
    public float damageVsCrew = 0.5f;
    public boolean crewEngine = false;
    public boolean autisticHitDetection = false;
    public int exitTimer = 20;
    public boolean rocketThrottle = false;
    public int fuelTimer = 300;
    public boolean primaryRecoil = false;
    public boolean secondaryRecoil = false;
    public boolean bigRecoil = false;
    public float primaryRecoilHeight = 2.0f;
    public float secondaryRecoilHeight = 2.0f;
    public boolean digitalRadar = false;
    public float radarDetectionRangeMultiplier = 1.0f;
    public boolean gunRange = false;
    public boolean walterGunRange = false;
    public boolean walterMortar = false;
    public boolean filterAmmunition = false;
    public String distantShootSoundPrimary;
    public String distantShootSoundSecondary;
    public int distantSoundRange = 200;
    public int gunSoundRange = 50;
    public boolean showTurretIndicator = true;
    public boolean alwaysShowTurret = false;
    public float explosionResistance = 1.0f;
    public boolean hasMagicArtilleryMode = false;
    public boolean lessOverpen = true;
    public float explosionPush = 0.25f;
    public String overheatSound = "overheatSound";
    public int overheatLimit = 250;
    public int overheatPenalty = 75;
    public int coolingBonus = 1;
    public boolean hijackablePilot = false;
    public boolean cameraLerp = false;
    public int kamikazeBonus = 0;
    public boolean loudCannon = false;
    public boolean earRape = false;
    public boolean mobileInfantry = false;
    public String troopType = null;
    public int troopCapacity = 0;
    public float DeploymentPointX = 0.0f;
    public float DeploymentPointY = 0.0f;
    public float DeploymentPointZ = 0.0f;
    public boolean planeCoaxPrimary = false;
    public boolean planeCoaxSecondary = false;
    public float maxLockOnAngle = 120.0f;
    public int cannonRecoil = 0;
    public boolean coaxRecoil = false;
    public int cannonRecoilCoax = 0;

    public float getRenderBoundsRadius() {
        float z;
        float f;
        float x;
        if (this.cachedRenderBoundsRadius >= 0.0f) {
            return this.cachedRenderBoundsRadius;
        }
        float radiusSq = 16.0f;
        for (CollisionBox collisionBox : this.health.values()) {
            if (collisionBox == null) continue;
            x = Math.max(Math.abs(collisionBox.x), Math.abs(collisionBox.x + collisionBox.w));
            f = Math.max(Math.abs(collisionBox.y), Math.abs(collisionBox.y + collisionBox.h));
            z = Math.max(Math.abs(collisionBox.z), Math.abs(collisionBox.z + collisionBox.d));
            radiusSq = Math.max(radiusSq, x * x + f * f + z * z);
        }
        for (CollisionShapeBox collisionShapeBox : this.collisionBox) {
            Vector3f[] modifiers;
            if (collisionShapeBox == null || collisionShapeBox.pos == null || collisionShapeBox.size == null) continue;
            x = Math.max(Math.abs(collisionShapeBox.pos.x), Math.abs(collisionShapeBox.pos.x + collisionShapeBox.size.x));
            f = Math.max(Math.abs(collisionShapeBox.pos.y), Math.abs(collisionShapeBox.pos.y + collisionShapeBox.size.y));
            z = Math.max(Math.abs(collisionShapeBox.pos.z), Math.abs(collisionShapeBox.pos.z + collisionShapeBox.size.z));
            radiusSq = Math.max(radiusSq, x * x + f * f + z * z);
            for (Vector3f modifier : modifiers = new Vector3f[]{collisionShapeBox.p1, collisionShapeBox.p2, collisionShapeBox.p3, collisionShapeBox.p4, collisionShapeBox.p5, collisionShapeBox.p6, collisionShapeBox.p7, collisionShapeBox.p8}) {
                if (modifier == null) continue;
                float mx = x + Math.abs(modifier.x);
                float my = f + Math.abs(modifier.y);
                float mz = z + Math.abs(modifier.z);
                radiusSq = Math.max(radiusSq, mx * mx + my * my + mz * mz);
            }
        }
        for (Iterator<Object> iterator : this.wheelPositions) {
            if (iterator == null) continue;
            radiusSq = this.includeRenderPoint(radiusSq, ((DriveablePosition)((Object)iterator)).position);
        }
        if (this.seats != null) {
            for (Iterator<Object> iterator : this.seats) {
                if (iterator == null) continue;
                radiusSq = this.includeRenderPoint(radiusSq, new Vector3f((float)((Seat)((Object)iterator)).x / 16.0f, (float)((Seat)((Object)iterator)).y / 16.0f, (float)((Seat)((Object)iterator)).z / 16.0f));
                radiusSq = this.includeRenderPoint(radiusSq, ((Seat)((Object)iterator)).rotatedOffset);
                radiusSq = this.includeRenderPoint(radiusSq, ((Seat)((Object)iterator)).gunOrigin);
            }
        }
        for (ShootPoint shootPoint : this.shootPointsPrimary) {
            radiusSq = this.includeRenderShootPoint(radiusSq, shootPoint);
        }
        for (ShootPoint shootPoint : this.shootPointsSecondary) {
            radiusSq = this.includeRenderShootPoint(radiusSq, shootPoint);
        }
        for (Vector3f vector3f : this.leftTrackPoints) {
            radiusSq = this.includeRenderPoint(radiusSq, vector3f);
        }
        for (Vector3f vector3f : this.rightTrackPoints) {
            radiusSq = this.includeRenderPoint(radiusSq, vector3f);
        }
        radiusSq = this.includeRenderPoint(radiusSq, this.turretOrigin);
        radiusSq = this.includeRenderPoint(radiusSq, this.turretOriginOffset);
        this.cachedRenderBoundsRadius = Math.min(128.0f, (float)Math.sqrt(radiusSq) + 2.0f);
        return this.cachedRenderBoundsRadius;
    }

    private float includeRenderShootPoint(float radiusSq, ShootPoint point) {
        Vector3f root;
        if (point == null) {
            return radiusSq;
        }
        Vector3f vector3f = root = point.rootPos == null ? null : point.rootPos.position;
        if (root == null) {
            return this.includeRenderPoint(radiusSq, point.offPos);
        }
        Vector3f offset = point.offPos == null ? new Vector3f() : point.offPos;
        return this.includeRenderPoint(radiusSq, new Vector3f(root.x + offset.x, root.y + offset.y, root.z + offset.z));
    }

    private float includeRenderPoint(float radiusSq, Vector3f point) {
        if (point == null) {
            return radiusSq;
        }
        return Math.max(radiusSq, point.x * point.x + point.y * point.y + point.z * point.z);
    }

    public DriveableType(TypeFile file) {
        super(file);
    }

    @Override
    public void preRead(TypeFile file) {
        String[] split;
        super.preRead(file);
        for (String line : file.lines) {
            if (line == null) break;
            if (line.startsWith("//") || (split = line.split(" ")).length < 2 || !split[0].equals("Passengers")) continue;
            this.numPassengers = Integer.parseInt(split[1]);
            this.seats = new Seat[this.numPassengers + 1];
            break;
        }
        for (String line : file.lines) {
            if (line == null) break;
            if (line.startsWith("//") || (split = line.split(" ")).length < 2 || !split[0].equals("NumWheels")) continue;
            this.wheelPositions = new DriveablePosition[Integer.parseInt(split[1])];
            break;
        }
        types.add(this);
    }

    @Override
    public void postRead(TypeFile file) {
        super.postRead(file);
        if (!this.primaryScreenShakeConfigured && this.cannonRecoil > 0) {
            this.primaryScreenShake = this.cannonRecoil;
        }
        if (!this.secondaryScreenShakeConfigured && this.cannonRecoilCoax > 0) {
            this.secondaryScreenShake = this.cannonRecoilCoax;
        }
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        block735: {
            super.read(split, file);
            try {
                CollisionShapeBox box;
                Vector3f p8;
                Vector3f p7;
                Vector3f p6;
                Vector3f p4;
                Vector3f p3;
                Vector3f p2;
                CollisionBox box2;
                EnumDriveablePart part;
                ShootPoint sPoint;
                DriveablePosition rootPos;
                Vector3f offPos;
                String[] gun;
                Boolean musik;
                Float diverge;
                if (split[0].equals("VehicleGunModelScale")) {
                    this.vehicleGunModelScale = Float.parseFloat(split[1]);
                }
                if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("Model")) {
                    this.model = FlansMod.proxy.loadModel(split[1], this.shortName, ModelDriveable.class);
                    this.modelShitty = FlansMod.proxy.loadModel(split[1], this.shortName, ModelDriveable.class);
                }
                if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("ModelShitty")) {
                    this.modelShitty = FlansMod.proxy.loadModel(split[1], this.shortName, ModelDriveable.class);
                }
                if (split[0].equals("VehicleGunReloadTick")) {
                    this.reloadSoundTick = Integer.parseInt(split[1]);
                } else if (split[0].equals("Texture")) {
                    this.texture = split[1];
                } else if (split[0].equals("TextureShitty")) {
                    this.textureShitty = split[1];
                } else if (split[0].equals("LeaveWreck")) {
                    this.leaveWreck = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("WreckLifetime")) {
                    this.wreckLifetime = Math.max(0, Integer.parseInt(split[1]));
                } else if (split[0].equals("WreckSmoke")) {
                    this.wreckSmoke = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("WreckModel")) {
                    String string = this.wreckModel = split[1].equalsIgnoreCase("None") ? "" : split[1];
                    if (FMLCommonHandler.instance().getSide().isClient() && this.wreckModel.length() > 0) {
                        this.wreckModelObj = FlansMod.proxy.loadModel(this.wreckModel, this.shortName, ModelDriveable.class);
                    }
                } else if (split[0].equals("WreckTexture")) {
                    this.wreckTexture = split[1].equalsIgnoreCase("None") ? "" : split[1];
                } else if (split[0].equals("WreckRendersFancyTracks")) {
                    this.wreckRendersFancyTracks = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("IsExplosionWhenDestroyed")) {
                    this.isExplosionWhenDestroyed = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("isExplosionWhenDestroyedRadius")) {
                    this.isExplosionWhenDestroyedRadius = Float.parseFloat(split[1]);
                } else if (split[0].equals("FallDamageFactor")) {
                    this.fallDamageFactor = Float.parseFloat(split[1]);
                } else if (split[0].equals("lessOverpen") || split[0].equals("LessOverpen")) {
                    this.lessOverpen = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("evilGolem")) {
                    this.evilGolem = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("evilRange")) {
                    this.evilRange = Integer.parseInt(split[1]);
                }
                if (split[0].equals("evilSpread")) {
                    this.evilSpread = Float.parseFloat(split[1]);
                }
                if (split[0].equals("evilGravity")) {
                    this.evilGravity = Integer.parseInt(split[1]);
                }
                if (split[0].equals("maxLockOnAngle")) {
                    this.maxLockOnAngle = Float.parseFloat(split[1]);
                }
                if (split[0].equals("cannonRecoil") || split[0].equals("CannonRecoil")) {
                    this.cannonRecoil = Integer.parseInt(split[1]);
                }
                if (split[0].equals("cannonRecoilCoax") || split[0].equals("CannonRecoilCoax")) {
                    this.cannonRecoilCoax = Integer.parseInt(split[1]);
                }
                if (split[0].equals("primaryDoor")) {
                    this.primaryDoor = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("secondaryDoor")) {
                    this.secondaryDoor = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("loudCannon")) {
                    this.loudCannon = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("earRape")) {
                    this.earRape = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("mobileInfantry")) {
                    this.mobileInfantry = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("troopType")) {
                    this.troopType = split[1];
                }
                if (split[0].equals("troopCapacity")) {
                    this.troopCapacity = Integer.parseInt(split[1]);
                }
                if (split[0].equals("DeploymentPoint")) {
                    this.DeploymentPointX = Float.parseFloat(split[1]) / 16.0f;
                    this.DeploymentPointY = Float.parseFloat(split[2]) / 16.0f;
                    this.DeploymentPointZ = Float.parseFloat(split[3]) / 16.0f;
                } else if (split[0].equals("primaryRecoilStrength") || split[0].equals("PrimaryRecoilStrength")) {
                    this.primaryRecoilHeight = Float.parseFloat(split[1]);
                } else if (split[0].equals("alwaysShowTurret") || split[0].equals("AlwaysShowTurret")) {
                    this.alwaysShowTurret = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("kamikazeBonus")) {
                    this.kamikazeBonus = Integer.parseInt(split[1]);
                } else if (split[0].equals("hasMagicArtilleryMode") || split[0].equals("HasMagicArtilleryMode")) {
                    this.hasMagicArtilleryMode = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("coaxRecoil")) {
                    this.coaxRecoil = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("planeCoaxPrimary")) {
                    this.planeCoaxPrimary = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("planeCoaxSecondary")) {
                    this.planeCoaxSecondary = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("explosionResistance")) {
                    this.explosionResistance = Float.parseFloat(split[1]);
                } else if (split[0].equals("canStab")) {
                    this.canStab = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("canPanic")) {
                    this.panic = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MechStomp")) {
                    this.mechStomp = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("artilleryCalculator")) {
                    this.gunRange = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("walterCalculator")) {
                    this.walterGunRange = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("walterMortar")) {
                    this.walterMortar = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("showTurretIndicator") || split[0].equals("ShowTurretIndicator")) {
                    this.showTurretIndicator = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("fuelTimer")) {
                    this.fuelTimer = Integer.parseInt(split[1]);
                }
                if (split[0].equals("rocketThrottle")) {
                    this.rocketThrottle = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("labjacFuel")) {
                    this.labjacFuel = 200.0f * Float.parseFloat(split[1]);
                } else if (split[0].equals("explosionPush")) {
                    this.explosionPush = Float.parseFloat(split[1]);
                } else if (split[0].equals("muzzleVelocity")) {
                    this.muzzleVelocity = Float.parseFloat(split[1]);
                } else if (split[0].equals("projectileMass")) {
                    this.projectileMass = Float.parseFloat(split[1]);
                } else if (split[0].equals("vanillaDamage")) {
                    this.vanillaDamage = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("hijackablePilot")) {
                    this.hijackablePilot = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("CameraLerp")) {
                    this.cameraLerp = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ThrottleModifier")) {
                    this.throttleModifier = Float.parseFloat(split[1]);
                } else if (split[0].equals("MaxThrottle")) {
                    this.maxThrottle = Float.parseFloat(split[1]) * this.throttleModifier;
                } else if (split[0].equals("MaxNegativeThrottle")) {
                    this.maxNegativeThrottle = Float.parseFloat(split[1]) * this.throttleModifier;
                } else if (split[0].equals("ClutchBrake")) {
                    this.clutchBrake = Float.parseFloat(split[1]);
                } else if (split[0].equals("MaxThrottleInWater")) {
                    this.maxThrottleInWater = Float.parseFloat(split[1]) * this.throttleModifier;
                } else if (split[0].equals("MaxDepth")) {
                    this.maxDepth = Integer.parseInt(split[1]);
                } else if (split[0].equals("oxygen")) {
                    this.oxygen = Integer.parseInt(split[1]);
                } else if (split[0].equals("maxOxygen")) {
                    this.maxOxygen = Integer.parseInt(split[1]);
                } else if (split[0].equals("exitTimer") || split[0].equals("ExitTimer")) {
                    this.exitTimer = Integer.parseInt(split[1]);
                }
                if (split[0].equals("primaryRecoil")) {
                    this.bigRecoil = true;
                    this.primaryRecoil = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("secondaryRecoil")) {
                    this.bigRecoil = true;
                    this.secondaryRecoil = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("Gunsight")) {
                    this.readGunsights(split);
                }
                if ((split[0].equals("heliGUI") || split[0].equals("HeliGUI") || split[0].equals("PassengerGunsight")) && split.length > 1) {
                    this.heliGUI = split[1].trim().length() > 0 ? split[1].trim() : null;
                } else if (split[0].equals("hasScope") || split[0].equals("HasScope")) {
                    this.hasScope = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("nightScope") || split[0].equals("NightSight")) {
                    this.nightScope = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShowCrosshair")) {
                    this.showCrosshair = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("gunsightZoom") || split[0].equals("GunsightZoom")) {
                    this.readGunsightZooms(split);
                } else if (split[0].equals("ThermalGuis") || split[0].equals("ThermalGUIs")) {
                    this.readThermalGuis(split);
                } else if (split[0].equals("Rangefinder")) {
                    this.rangefinder = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("FCSMode")) {
                    this.fcsMode = split[1];
                } else if (split[0].equals("FCSMaxRange")) {
                    this.fcsMaxRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSDropScale")) {
                    this.fcsDropScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSColor")) {
                    this.readFcsColor(split);
                } else if (split[0].equals("FCSColorSight")) {
                    this.readFcsSightColor(split);
                } else if (split[0].equals("FCSMarker")) {
                    this.fcsMarker = split[1];
                } else if (split[0].equals("FCSMarkerSize")) {
                    this.fcsMarkerSize = Integer.parseInt(split[1]);
                } else if (split[0].equals("FCSRangePos")) {
                    this.fcsRangeX = Integer.parseInt(split[1]);
                    this.fcsRangeY = Integer.parseInt(split[2]);
                } else if (split[0].equals("FCSMarkerOffset")) {
                    this.fcsMarkerX = Integer.parseInt(split[1]);
                    this.fcsMarkerY = Integer.parseInt(split[2]);
                } else if (split[0].equals("FCSDebug")) {
                    this.fcsDebug = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("FCSDebugPos")) {
                    this.fcsDebugX = Integer.parseInt(split[1]);
                    this.fcsDebugY = Integer.parseInt(split[2]);
                } else if (split[0].equals("FCSStabilizerPos") || split[0].equals("FCSStabPos")) {
                    this.fcsStabilizerX = Integer.parseInt(split[1]);
                    this.fcsStabilizerY = Integer.parseInt(split[2]);
                } else if (split[0].equals("FCSRangeScale")) {
                    this.fcsRangeScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSLabelScale")) {
                    this.fcsLabelScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSDebugScale")) {
                    this.fcsDebugScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSMarkerScale")) {
                    this.fcsMarkerScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSStabilizerScale") || split[0].equals("FCSStabScale")) {
                    this.fcsStabilizerScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSEditMode") || split[0].equals("FCSTool")) {
                    this.fcsEditMode = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("FCSRangePosSight")) {
                    this.readFcsSightPos(split, this.fcsRangePosBySight);
                } else if (split[0].equals("FCSLabelPosSight")) {
                    this.readFcsSightPos(split, this.fcsLabelPosBySight);
                } else if (split[0].equals("FCSMarkerOffsetSight")) {
                    this.readFcsSightPos(split, this.fcsMarkerPosBySight);
                } else if (split[0].equals("FCSDebugPosSight")) {
                    this.readFcsSightPos(split, this.fcsDebugPosBySight);
                } else if (split[0].equals("FCSStabilizerPosSight") || split[0].equals("FCSStabPosSight")) {
                    this.readFcsSightPos(split, this.fcsStabilizerPosBySight);
                } else if (split[0].equals("FCSRangeScaleSight")) {
                    this.readFcsSightScale(split, this.fcsRangeScaleBySight);
                } else if (split[0].equals("FCSLabelScaleSight")) {
                    this.readFcsSightScale(split, this.fcsLabelScaleBySight);
                } else if (split[0].equals("FCSMarkerScaleSight")) {
                    this.readFcsSightScale(split, this.fcsMarkerScaleBySight);
                } else if (split[0].equals("FCSDebugScaleSight")) {
                    this.readFcsSightScale(split, this.fcsDebugScaleBySight);
                } else if (split[0].equals("FCSStabilizerScaleSight") || split[0].equals("FCSStabScaleSight")) {
                    this.readFcsSightScale(split, this.fcsStabilizerScaleBySight);
                } else if (split[0].equals("FCSRequireRangeKey")) {
                    this.fcsRequireRangeKey = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("FCSLabel")) {
                    String label = StringUtils.join((Object[])split, (String)" ", (int)1, (int)split.length);
                    this.fcsLabel = label.equalsIgnoreCase("NONE") ? "" : label;
                } else if (split[0].equals("FCSLabelPos")) {
                    this.fcsLabelX = Integer.parseInt(split[1]);
                    this.fcsLabelY = Integer.parseInt(split[2]);
                } else if (split[0].equals("FCSHorizontalDrag")) {
                    this.fcsHorizontalDrag = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSVerticalDrag")) {
                    this.fcsVerticalDrag = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSBarrelMaxCorrection")) {
                    this.fcsBarrelMaxCorrection = Float.parseFloat(split[1]);
                } else if (split[0].equals("FCSWeapon")) {
                    this.fcsWeapon = split[1];
                } else if (split[0].equals("HasGunsightPos")) {
                    this.hasGunsightPos = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("GunsightPos")) {
                    this.scopeCameraOffset = new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f);
                } else if (split[0].equals("Drag")) {
                    this.drag = Float.parseFloat(split[1]);
                } else if (split[0].equals("TurretOrigin")) {
                    this.turretOrigin = new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f);
                } else if (split[0].equals("TurretOriginOffset")) {
                    this.turretOriginOffset = new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f);
                } else if (split[0].equals("CollisionPoint") || split[0].equals("AddCollisionPoint")) {
                    this.collisionPoints.add(new DriveablePosition(split));
                } else if (split[0].equals("CollisionDamageEnable")) {
                    this.collisionDamageEnable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("unlimitedOxygen")) {
                    this.unlimitedOxygen = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("damageVsCrew")) {
                    this.damageVsCrew = Float.parseFloat(split[1]);
                } else if (split[0].equals("crewEngine")) {
                    this.crewEngine = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("autisticHitDetection")) {
                    this.autisticHitDetection = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("weightLimit")) {
                    this.weightLimit = Integer.parseInt(split[1]);
                } else if (split[0].equals("Tier")) {
                    this.tier = Float.parseFloat(split[1]);
                    this.expValue = (7.0f + this.tier) * 135.0f - 992.0f;
                    if (this.expValue < 5.0f) {
                        this.expValue = 5.0f;
                    }
                    this.repairCost = this.expValue;
                } else if (split[0].equals("expValue")) {
                    this.expValue = Float.parseFloat(split[1]);
                } else if (split[0].equals("repairCost")) {
                    this.repairCost = Float.parseFloat(split[1]);
                }
                if (split[0].equals("hasAfterBurner") || split[0].equals("HasAfterBurner")) {
                    this.hasAfterBurner = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("afterBurnName") || split[0].equals("AfterBurnName")) {
                    this.afterBurnName = split[1];
                } else if (split[0].equals("CollisionDamageThrottle")) {
                    this.collisionDamageThrottle = Float.parseFloat(split[1]);
                } else if (split[0].equals("CollisionDamageTimes")) {
                    this.collisionDamageTimes = Float.parseFloat(split[1]);
                } else if (split[0].equals("CanLockAngle")) {
                    this.canLockOnAngle = Integer.parseInt(split[1]);
                } else if (split[0].equals("LockOnSoundTime")) {
                    this.lockOnSoundTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("LockOnToDriveables")) {
                    this.lockOnToVehicles = this.lockOnToMechas = Boolean.parseBoolean(split[1].toLowerCase());
                    this.lockOnToPlanes = this.lockOnToMechas;
                } else if (split[0].equals("LockOnToVehicles")) {
                    this.lockOnToVehicles = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("LockOnToPlanes")) {
                    this.lockOnToPlanes = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("LockOnToMechas")) {
                    this.lockOnToMechas = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("LockOnToPlayers")) {
                    this.lockOnToPlayers = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("LockOnToLivings")) {
                    this.lockOnToLivings = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("LockedOnSoundRange")) {
                    this.lockedOnSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("CanRoll")) {
                    this.canRoll = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("HasFlare")) {
                    this.hasFlare = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("FlareDelay")) {
                    this.flareDelay = Integer.parseInt(split[1]);
                    if (this.flareDelay <= 0) {
                        this.flareDelay = 1;
                    }
                }
                if (split[0].equals("TimeFlareUsing")) {
                    this.timeFlareUsing = Integer.parseInt(split[1]);
                    if (this.timeFlareUsing <= 0) {
                        this.timeFlareUsing = 1;
                    }
                }
                if (split[0].equals("APSdelayMax")) {
                    this.APSdelayMax = Integer.parseInt(split[1]);
                    if (this.APSdelayMax <= 0) {
                        this.APSdelayMax = 1;
                    }
                } else if (split[0].equals("hasAPS")) {
                    this.hasAPS = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("nuclearDeath")) {
                    this.nuclearDeath = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("bigDeath")) {
                    this.bigDeath = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("Death")) {
                    this.Death = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("radarVisible")) {
                    this.radarVisible = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("hasRadar")) {
                    this.hasRadar = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("hasPlaneRadar")) {
                    this.hasPlaneRadar = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("radarRange")) {
                    this.radarRange = Float.parseFloat(split[1]);
                }
                if (split[0].equals("radarPositionOffset")) {
                    this.radarPositionOffset = Integer.parseInt(split[1]);
                }
                if (split[0].equals("radarRefreshDelay")) {
                    this.radarRefreshDelay = Integer.parseInt(split[1]);
                }
                if (split[0].equals("digitalRadar")) {
                    this.digitalRadar = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("radarDetectionRangeMultiplier")) {
                    this.radarDetectionRangeMultiplier = Float.parseFloat(split[1]);
                }
                if (split[0].equals("solid") || split[0].equals("Solid")) {
                    this.solid = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("slbmFlightType")) {
                    this.slbmFlightType = Integer.parseInt(split[1]);
                }
                if (split[0].equals("slbmDelay")) {
                    this.slbmDelay = Integer.parseInt(split[1]);
                }
                if (split[0].equals("slbmRange")) {
                    this.slbmRange = Integer.parseInt(split[1]);
                }
                if (split[0].equals("slbmStrength")) {
                    this.slbmStrength = Integer.parseInt(split[1]);
                }
                if (split[0].equals("slbmWarheadType")) {
                    this.slbmWarheadType = Integer.parseInt(split[1]);
                } else if (split[0].equals("showReload") || split[0].equals("ShowReloadTime")) {
                    this.showReload = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("transport")) {
                    this.transport = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PlaceableOnLand")) {
                    this.placeableOnLand = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PlaceableOnWater")) {
                    this.placeableOnWater = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PlaceableOnSponge")) {
                    this.placeableOnSponge = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("placeableOnPumpkin")) {
                    this.placeableOnPumpkin = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("FloatOnWater")) {
                    this.floatOnWater = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Boat")) {
                    this.placeableOnLand = false;
                    this.placeableOnWater = true;
                    this.floatOnWater = true;
                    this.wheelStepHeight = 0.0f;
                } else if (split[0].equals("Buoyancy")) {
                    this.buoyancy = Float.parseFloat(split[1]);
                } else if (split[0].equals("FloatOffset")) {
                    this.floatOffset = Float.parseFloat(split[1]);
                } else if (split[0].equals("CanMountEntity")) {
                    this.canMountEntity = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("LegacyEngineSounds")) {
                    this.legacyEngineSounds = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("centralControl")) {
                    this.centralControl = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("InshaAllah")) {
                    this.inshallah = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("needsThrottle")) {
                    this.needsThrottle = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("Gunsight")) {
                    this.readGunsights(split);
                } else if (split[0].equals("Wheel") || split[0].equals("WheelPosition")) {
                    this.wheelPositions[Integer.parseInt((String)split[1])] = new DriveablePosition(new Vector3f(Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f, Float.parseFloat(split[4]) / 16.0f), split.length > 5 ? EnumDriveablePart.getPart(split[5]) : EnumDriveablePart.coreWheel);
                } else if (split[0].equals("WheelRadius") || split[0].equals("WheelStepHeight")) {
                    this.wheelStepHeight = Float.parseFloat(split[1]);
                } else if (split[0].equals("WheelSpringStrength") || split[0].equals("SpringStrength")) {
                    this.wheelSpringStrength = Float.parseFloat(split[1]);
                } else if (split[0].equals("TrackFrames")) {
                    this.animFrames = Integer.parseInt(split[1]) - 1;
                } else if (split[0].equals("Harvester")) {
                    this.harvestBlocks = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("CollectHarvest")) {
                    this.collectHarvest = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("DropHarvest")) {
                    this.dropHarvest = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("HarvestBox")) {
                    this.harvestBoxSize = new Vector3f(split[1], this.shortName);
                    this.harvestBoxPos = new Vector3f(split[2], this.shortName);
                } else if (split[0].equals("HarvestMaterial")) {
                    this.materialsHarvested.add(DriveableType.getMaterial(split[1]));
                } else if (split[0].equals("HarvestToolType")) {
                    if (split[1].equals("Axe")) {
                        this.materialsHarvested.add(Material.field_151575_d);
                        this.materialsHarvested.add(Material.field_151585_k);
                        this.materialsHarvested.add(Material.field_151582_l);
                    } else if (split[1].equals("Pickaxe") || split[1].equals("Drill")) {
                        this.materialsHarvested.add(Material.field_151573_f);
                        this.materialsHarvested.add(Material.field_151574_g);
                        this.materialsHarvested.add(Material.field_151576_e);
                    } else if (split[1].equals("Spade") || split[1].equals("Shovel") || split[1].equals("Excavator")) {
                        this.materialsHarvested.add(Material.field_151578_c);
                        this.materialsHarvested.add(Material.field_151577_b);
                        this.materialsHarvested.add(Material.field_151595_p);
                        this.materialsHarvested.add(Material.field_151597_y);
                        this.materialsHarvested.add(Material.field_151571_B);
                    } else if (split[1].equals("Hoe") || split[1].equals("Combine")) {
                        this.materialsHarvested.add(Material.field_151585_k);
                        this.materialsHarvested.add(Material.field_151584_j);
                        this.materialsHarvested.add(Material.field_151582_l);
                        this.materialsHarvested.add(Material.field_151570_A);
                        this.materialsHarvested.add(Material.field_151572_C);
                    } else if (split[1].equals("Tank")) {
                        this.materialsHarvested.add(Material.field_151584_j);
                        this.materialsHarvested.add(Material.field_151570_A);
                        this.materialsHarvested.add(Material.field_151575_d);
                        this.materialsHarvested.add(Material.field_151585_k);
                    }
                } else if (split[0].equals("CargoSlots")) {
                    this.numCargoSlots = Integer.parseInt(split[1]);
                } else if (split[0].equals("BombSlots") || split[0].equals("MineSlots")) {
                    this.numBombSlots = Integer.parseInt(split[1]);
                } else if (split[0].equals("MissileSlots") || split[0].equals("ShellSlots")) {
                    this.numMissileSlots = Integer.parseInt(split[1]);
                } else if (split[0].equals("FuelTankSize")) {
                    this.fuelTankSize = Integer.parseInt(split[1]);
                } else if (split[0].equals("BulletDetection")) {
                    this.bulletDetectionRadius = Integer.parseInt(split[1]);
                    maxBulletDetectionRadius = Math.max(maxBulletDetectionRadius, this.bulletDetectionRadius);
                } else if (split[0].equals("AddAmmo")) {
                    this.ammo.add(BulletType.getBullet(split[1]));
                } else if (split[0].equals("AllowAllAmmo") || split[0].equals("AcceptAllAmmo")) {
                    this.acceptAllAmmo = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Primary")) {
                    this.primary = EnumWeaponType.valueOf(split[1].toUpperCase());
                } else if (split[0].equals("Secondary")) {
                    this.secondary = EnumWeaponType.valueOf(split[1].toUpperCase());
                } else if (split[0].equals("ShootDelayPrimary")) {
                    this.shootDelayPrimary = Float.parseFloat(split[1]);
                } else if (split[0].equals("ShootDelaySecondary")) {
                    this.shootDelaySecondary = Float.parseFloat(split[1]);
                } else if (split[0].equalsIgnoreCase("LaunchDelay")) {
                    int launchDelay;
                    this.launchDelayPrimary = launchDelay = Math.max(0, Integer.parseInt(split[1]));
                    this.launchDelaySecondary = launchDelay;
                } else if (split[0].equalsIgnoreCase("LaunchDelayPrimary")) {
                    this.launchDelayPrimary = Math.max(0, Integer.parseInt(split[1]));
                } else if (split[0].equalsIgnoreCase("LaunchDelaySecondary")) {
                    this.launchDelaySecondary = Math.max(0, Integer.parseInt(split[1]));
                } else if (split[0].equals("PlaceTimePrimary")) {
                    this.placeTimePrimary = Integer.parseInt(split[1]);
                } else if (split[0].equals("PlaceTimeSecondary")) {
                    this.placeTimeSecondary = Integer.parseInt(split[1]);
                } else if (split[0].equals("ReloadTimePrimary")) {
                    this.reloadTimePrimary = Integer.parseInt(split[1]);
                } else if (split[0].equals("ReloadTimeSecondary")) {
                    this.reloadTimeSecondary = Integer.parseInt(split[1]);
                } else if (split[0].equals("AlternatePrimary")) {
                    this.alternatePrimary = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("AlternateSecondary")) {
                    this.alternateSecondary = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ModePrimary")) {
                    this.modePrimary = EnumFireMode.valueOf(split[1].toUpperCase());
                } else if (split[0].equals("ModeSecondary")) {
                    this.modeSecondary = EnumFireMode.valueOf(split[1].toUpperCase());
                } else if (split[0].equals("BulletSpeed")) {
                    this.bulletSpeed = Float.parseFloat(split[1]);
                } else if (split[0].equals("BulletSpread")) {
                    this.bulletSpread = Float.parseFloat(split[1]);
                } else if (split[0].equals("RangingGun")) {
                    this.rangingGun = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("GunLength")) {
                    this.gunLength = Float.parseFloat(split[1]);
                } else if (split[0].equals("RecoilDistance")) {
                    this.recoilDist = Float.parseFloat(split[1]);
                } else if (split[0].equals("RecoilTime")) {
                    this.recoilTime = Float.parseFloat(split[1]);
                } else if (split[0].equals("ShootPointPrimary")) {
                    diverge = Float.valueOf(0.0f);
                    musik = false;
                    if (split.length == 9) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                    } else if (split.length == 10) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                        diverge = Float.valueOf(Float.parseFloat(split[9]));
                    } else if (split.length == 11) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                        diverge = Float.valueOf(Float.parseFloat(split[9]));
                        musik = Boolean.parseBoolean(split[10]);
                    } else if (split.length == 8) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4]};
                        offPos = new Vector3f(Float.parseFloat(split[5]) / 16.0f, Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f);
                    } else {
                        gun = split;
                        offPos = new Vector3f(0.0f, 0.0f, 0.0f);
                    }
                    rootPos = DriveableType.getShootPoint(gun);
                    sPoint = new ShootPoint(rootPos, offPos, diverge, musik);
                    this.shootPointsPrimary.add(sPoint);
                    if (rootPos instanceof PilotGun) {
                        this.pilotGuns.add((PilotGun)sPoint.rootPos);
                    }
                } else if (split[0].equals("ShootPointSecondary")) {
                    diverge = Float.valueOf(0.0f);
                    musik = false;
                    if (split.length == 9) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                    } else if (split.length == 10) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                        diverge = Float.valueOf(Float.parseFloat(split[9]));
                    } else if (split.length == 11) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                        diverge = Float.valueOf(Float.parseFloat(split[9]));
                        musik = Boolean.parseBoolean(split[10]);
                    } else if (split.length == 8) {
                        gun = new String[]{split[0], split[1], split[2], split[3], split[4]};
                        offPos = new Vector3f(Float.parseFloat(split[5]) / 16.0f, Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f);
                    } else {
                        gun = split;
                        offPos = new Vector3f(0.0f, 0.0f, 0.0f);
                    }
                    rootPos = DriveableType.getShootPoint(gun);
                    sPoint = new ShootPoint(rootPos, offPos, diverge, musik);
                    this.shootPointsSecondary.add(sPoint);
                    if (rootPos instanceof PilotGun) {
                        this.pilotGuns.add((PilotGun)sPoint.rootPos);
                    }
                } else if (split[0].equals("EnableReloadTime")) {
                    this.enableReloadTime = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShootParticlesPrimary")) {
                    this.shootParticlesPrimary.add(new ShootParticle(split[1], Float.valueOf(split[2]).floatValue(), Float.valueOf(split[3]).floatValue(), Float.valueOf(split[4]).floatValue()));
                } else if (split[0].equals("ShootParticlesSecondary")) {
                    this.shootParticlesSecondary.add(new ShootParticle(split[1], Float.valueOf(split[2]).floatValue(), Float.valueOf(split[3]).floatValue(), Float.valueOf(split[4]).floatValue()));
                }
                if (split[0].equals("SetPlayerInvisible")) {
                    this.setPlayerInvisible = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("SetPlayerInvisibleOnDoorOpen")) {
                    this.setPlayerInvisibleDoorOpen = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("SetPlayerInvisibleOnDoorClose")) {
                    this.setPlayerInvisibleDoorClose = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("IT1")) {
                    this.IT1 = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("FixedPrimary")) {
                    this.fixedPrimaryFire = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("PrimaryAngle")) {
                    this.primaryFireAngle = new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3]));
                }
                if (split[0].equals("FixedSecondary")) {
                    this.fixedSecondaryFire = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("SecondaryAngle")) {
                    this.secondaryFireAngle = new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3]));
                } else if (split[0].equals("AddGun")) {
                    PilotGun pilotGun;
                    this.secondary = EnumWeaponType.GUN;
                    if (split.length == 6) {
                        rootPos = (PilotGun)DriveableType.getShootPoint(split);
                        offPos = new Vector3f(0.0f, 0.0f, 0.0f);
                        pilotGun = (PilotGun)DriveableType.getShootPoint(split);
                    } else {
                        String[] gun2 = new String[]{split[0], split[1], split[2], split[3], split[4], split[5]};
                        rootPos = (PilotGun)DriveableType.getShootPoint(gun2);
                        pilotGun = (PilotGun)DriveableType.getShootPoint(gun2);
                        offPos = new Vector3f(Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f, Float.parseFloat(split[8]) / 16.0f);
                    }
                    ShootPoint sPoint2 = new ShootPoint(rootPos, offPos, Float.valueOf(0.0f), false);
                    this.shootPointsSecondary.add(sPoint2);
                    this.pilotGuns.add(pilotGun);
                    this.driveableRecipe.add(new ItemStack(pilotGun.type.item));
                } else if (split[0].equals("BombPosition")) {
                    this.primary = EnumWeaponType.BOMB;
                    if (split.length == 4) {
                        this.shootPointsPrimary.add(new ShootPoint(new DriveablePosition(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f), EnumDriveablePart.core), new Vector3f(0.0f, 0.0f, 0.0f), Float.valueOf(0.0f), false));
                    } else if (split.length == 7) {
                        this.shootPointsPrimary.add(new ShootPoint(new DriveablePosition(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f), EnumDriveablePart.core), new Vector3f(Float.parseFloat(split[4]) / 16.0f, Float.parseFloat(split[5]) / 16.0f, Float.parseFloat(split[6]) / 16.0f), Float.valueOf(0.0f), false));
                    }
                } else if (split[0].equals("BarrelPosition")) {
                    this.primary = EnumWeaponType.SHELL;
                    if (split.length == 4) {
                        this.shootPointsPrimary.add(new ShootPoint(new DriveablePosition(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f), EnumDriveablePart.turret), new Vector3f(0.0f, 0.0f, 0.0f), Float.valueOf(0.0f), false));
                    } else if (split.length == 7) {
                        this.shootPointsPrimary.add(new ShootPoint(new DriveablePosition(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f), EnumDriveablePart.turret), new Vector3f(Float.parseFloat(split[4]) / 16.0f, Float.parseFloat(split[5]) / 16.0f, Float.parseFloat(split[6]) / 16.0f), Float.valueOf(0.0f), false));
                    }
                } else if (split[0].equals("ShootDelay")) {
                    this.shootDelaySecondary = Integer.parseInt(split[1]);
                } else if (split[0].equals("ShellDelay") || split[0].equals("BombDelay")) {
                    this.shootDelayPrimary = Integer.parseInt(split[1]);
                } else if (split[0].equals("AddRecipeParts")) {
                    part = EnumDriveablePart.getPart(split[1]);
                    ItemStack[] stacks = new ItemStack[(split.length - 2) / 2];
                    for (int i = 0; i < (split.length - 2) / 2; ++i) {
                        int amount = Integer.parseInt(split[2 * i + 2]);
                        boolean damaged = split[2 * i + 3].contains(".");
                        String itemName = damaged ? split[2 * i + 3].split("\\.")[0] : split[2 * i + 3];
                        int damage = damaged ? Integer.parseInt(split[2 * i + 3].split("\\.")[1]) : 0;
                        stacks[i] = DriveableType.getRecipeElement(itemName, amount, damage, this.shortName);
                        this.driveableRecipe.add(stacks[i]);
                    }
                    this.partwiseRecipe.put(part, stacks);
                } else if (split[0].equals("AddDye")) {
                    int amount = Integer.parseInt(split[1]);
                    int damage = -1;
                    for (int i = 0; i < ItemDye.field_150923_a.length; ++i) {
                        if (!ItemDye.field_150923_a[i].equals(split[2])) continue;
                        damage = i;
                    }
                    if (damage == -1) {
                        FlansMod.log("Failed to find dye colour : " + split[2] + " while adding " + file.name);
                        return;
                    }
                    this.driveableRecipe.add(new ItemStack(Items.field_151100_aR, amount, damage));
                } else if (split[0].equals("SetupPart")) {
                    part = EnumDriveablePart.getPart(split[1]);
                    int sneed = 1;
                    if (this.mobileInfantry && part == EnumDriveablePart.core) {
                        sneed = this.troopCapacity;
                    }
                    box2 = new CollisionBox(Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), Integer.parseInt(split[8]), 1, 1, 1, sneed);
                    this.health.put(part, box2);
                    this.crew.put(part, box2);
                } else if (split[0].equals("SetupArmoredPart")) {
                    part = EnumDriveablePart.getPart(split[1]);
                    int sneed = 1;
                    if (this.mobileInfantry && part == EnumDriveablePart.core) {
                        sneed = this.troopCapacity;
                    }
                    box2 = new CollisionBox(Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), Integer.parseInt(split[8]), Integer.parseInt(split[9]), Integer.parseInt(split[9]), 1, sneed);
                    this.health.put(part, box2);
                    this.crew.put(part, box2);
                } else if (split[0].equals("SetupCrewedPart")) {
                    part = EnumDriveablePart.getPart(split[1]);
                    int sneed = Integer.parseInt(split[10]);
                    if (this.mobileInfantry && part == EnumDriveablePart.core) {
                        sneed = this.troopCapacity;
                    }
                    box2 = new CollisionBox(Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), Integer.parseInt(split[8]), Integer.parseInt(split[9]), Integer.parseInt(split[9]), 1, sneed);
                    this.health.put(part, box2);
                    this.crew.put(part, box2);
                } else if (split[0].equals("SetupCompositeArmoredPart")) {
                    part = EnumDriveablePart.getPart(split[1]);
                    int sneed = 1;
                    if (this.mobileInfantry && part == EnumDriveablePart.core) {
                        sneed = this.troopCapacity;
                    }
                    box2 = new CollisionBox(Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), Integer.parseInt(split[8]), Integer.parseInt(split[9]), Integer.parseInt(split[10]), 1, sneed);
                    this.health.put(part, box2);
                    this.crew.put(part, box2);
                } else if (split[0].equals("SetupAnimalPart")) {
                    part = EnumDriveablePart.getPart(split[1]);
                    int sneed = 1;
                    if (this.mobileInfantry && part == EnumDriveablePart.core) {
                        sneed = this.troopCapacity;
                    }
                    box2 = new CollisionBox(Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), Integer.parseInt(split[8]), Integer.parseInt(split[9]), Integer.parseInt(split[10]), 2, sneed);
                    this.health.put(part, box2);
                    this.crew.put(part, box2);
                } else if (split[0].equals("Driver") || split[0].equals("Pilot")) {
                    this.seats[0] = split.length > 4 ? new Seat(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]), Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6]), Float.parseFloat(split[7])) : new Seat(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]));
                } else if (split[0].equals("DriverPart")) {
                    this.seats[0].part = EnumDriveablePart.getPart(split[1]);
                } else if (split[0].equals("DriverGun") || split[0].equals("PilotGun")) {
                    this.seats[0].gunName = split[2];
                } else if (split[0].equals("DriverGunOrigin")) {
                    this.seats[0].gunOrigin = new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f);
                } else if (split[0].equals("RotatedDriverOffset")) {
                    this.seats[0].rotatedOffset = new Vector3f((float)Integer.parseInt(split[1]) / 16.0f, (float)Integer.parseInt(split[2]) / 16.0f, (float)Integer.parseInt(split[3]) / 16.0f);
                } else if (split[0].equals("RotatedPassengerOffset")) {
                    this.seats[Integer.parseInt((String)split[1])].rotatedOffset = new Vector3f((float)Integer.parseInt(split[2]) / 16.0f, (float)Integer.parseInt(split[3]) / 16.0f, (float)Integer.parseInt(split[4]) / 16.0f);
                } else if (split[0].equals("DriverAimSpeed")) {
                    this.seats[0].aimingSpeed = new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3]));
                    this.seats[0].aimingSpeedBackup = new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3]));
                } else if (split[0].equals("PassengerAimSpeed")) {
                    this.seats[Integer.parseInt((String)split[1])].aimingSpeed = new Vector3f(Float.parseFloat(split[2]), Float.parseFloat(split[3]), Float.parseFloat(split[4]));
                } else if (split[0].equals("carrier")) {
                    this.seats[Integer.parseInt((String)split[1])].carrier = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("parkingSpot")) {
                    this.seats[Integer.parseInt((String)split[1])].parkingSpot = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("helipad")) {
                    this.seats[Integer.parseInt((String)split[1])].helipad = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("hardpoint")) {
                    this.seats[Integer.parseInt((String)split[1])].hardpoint = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("invisiblePassenger") || split[0].equals("SetPassengerInvisible")) {
                    this.seats[Integer.parseInt((String)split[1])].invisiblePassenger = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("heliGuiSeat") || split[0].equals("SeatOverlay")) {
                    this.seats[Integer.parseInt((String)split[1])].heliGuiSeat = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("OpticsModeSeat") || split[0].equals("SeatOpticsMode")) {
                    this.seats[Integer.parseInt((String)split[1])].opticsModeSeat = Boolean.parseBoolean(split[2]);
                    this.seats[Integer.parseInt((String)split[1])].hasScope = true;
                    if (this.seats[Integer.parseInt((String)split[1])].opticsModeSeat) {
                        this.seats[Integer.parseInt((String)split[1])].heliGuiSeat = false;
                    }
                } else if (split[0].equals("PilotOptics") || split[0].equals("DriverOptics") || split[0].equals("GunnerOptic")) {
                    this.seats[0].opticsModeSeat = Boolean.parseBoolean(split[1]);
                    this.seats[0].hasScope = true;
                    if (this.seats[0].opticsModeSeat) {
                        this.seats[0].heliGuiSeat = false;
                    }
                } else if (split[0].equals("SeatOpticsCamera") || split[0].equals("OpticsCameraSeat")) {
                    Seat seat = this.seats[Integer.parseInt(split[1])];
                    seat.opticsCameraOffset = new Vector3f(Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f, Float.parseFloat(split[4]) / 16.0f);
                    seat.hasOpticsCamera = true;
                } else if (split[0].equals("PilotOpticsCamera") || split[0].equals("DriverOpticsCamera") || split[0].equals("GunnerOpticCamera")) {
                    this.seats[0].opticsCameraOffset = new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f);
                    this.seats[0].hasOpticsCamera = true;
                } else if (split[0].equals("AddHeliStabilizerToSeat")) {
                    this.seats[Integer.parseInt((String)split[1])].hasHeliStabilizer = Boolean.parseBoolean(split[2]);
                } else if (this.isSeatOpticsHudConfig(split[0])) {
                    this.readSeatOpticsHudConfig(split);
                } else if (split[0].equals("PilotOpticsHUD")) {
                    this.seats[0].opticsHud = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PilotOpticsHUDEdit")) {
                    this.seats[0].opticsHudEdit = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PilotOpticsHUDMaxRange")) {
                    this.seats[0].opticsHudMaxRange = Math.max(1.0f, Float.parseFloat(split[1]));
                } else if (split[0].equals("PilotOpticsHUDRequireRangeKey")) {
                    this.seats[0].opticsHudRequireRangeKey = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("passengerZoom") || split[0].equals("PassengerZoom")) {
                    this.seats[Integer.parseInt((String)split[1])].passengerZoom = Float.parseFloat(split[2]);
                } else if (split[0].equals("SeatHasScope") || split[0].equals("PassengerHasScope")) {
                    this.seats[Integer.parseInt((String)split[1])].hasScope = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("SeatAutoScope") || split[0].equals("PassengerAutoScope")) {
                    this.seats[Integer.parseInt((String)split[1])].autoScope = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("SeatNightSight") || split[0].equals("PassengerNightSight")) {
                    this.seats[Integer.parseInt((String)split[1])].nightScope = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("SeatGunsight") || split[0].equals("PassengerGunsights")) {
                    this.readSeatGunsights(split);
                } else if (split[0].equals("SeatGunsightZoom") || split[0].equals("SeatGunsightZooms") || split[0].equals("PassengerGunsightZoom")) {
                    this.readSeatGunsightZooms(split);
                } else if (split[0].equals("SeatThermalGuis") || split[0].equals("SeatThermalGUIs") || split[0].equals("PassengerThermalGuis")) {
                    this.readSeatThermalGuis(split);
                } else if (split[0].equals("canSmallArms")) {
                    this.seats[Integer.parseInt((String)split[1])].canSmallArms = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("invincible") || split[0].equals("Invincible")) {
                    this.seats[Integer.parseInt((String)split[1])].invincible = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("barrels") || split[0].equals("SeatGuns")) {
                    this.seats[Integer.parseInt((String)split[1])].barrels = Integer.parseInt(split[2]);
                    this.seats[Integer.parseInt((String)split[1])].barrelOffset = 4.0f;
                } else if (split[0].equals("barrelOffset") || split[0].equals("BarrelOffset")) {
                    this.seats[Integer.parseInt((String)split[1])].barrelOffset = Float.parseFloat(split[2]);
                } else if (split[0].equals("enterable")) {
                    this.seats[Integer.parseInt((String)split[1])].enterable = Boolean.parseBoolean(split[2]);
                }
                if (split[0].equals("SetDriverInvincible")) {
                    this.invinciblePilotType = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("barrelSpread") || split[0].equals("SeatGunSpread")) {
                    this.seats[Integer.parseInt((String)split[1])].barrelSpread = Float.parseFloat(split[2]);
                } else if (split[0].equals("PassengerHasParticles")) {
                    this.seats[Integer.parseInt((String)split[1])].passengerHasParticles = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("PassengerShootParticles")) {
                    this.seats[Integer.parseInt((String)split[1])].passengerShootParticles.add(new SeatShootParticle(split[2], Float.valueOf(split[3]).floatValue(), Float.valueOf(split[4]).floatValue(), new Vector3f(Float.parseFloat(split[5]), Float.parseFloat(split[6]), Float.parseFloat(split[7]))));
                } else if (split[0].equals("hasHUD")) {
                    this.seats[Integer.parseInt((String)split[1])].hasHUD = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("hudColorR")) {
                    this.seats[Integer.parseInt((String)split[1])].hudColorR = Integer.parseInt(split[2]);
                } else if (split[0].equals("hudColorG")) {
                    this.seats[Integer.parseInt((String)split[1])].hudColorG = Integer.parseInt(split[2]);
                } else if (split[0].equals("hudColorB")) {
                    this.seats[Integer.parseInt((String)split[1])].hudColorB = Integer.parseInt(split[2]);
                }
                if (split[0].equals("autoSmoke")) {
                    this.autoSmoke = Boolean.parseBoolean(split[1].toLowerCase());
                }
                if (split[0].equals("missilePrimaryAuto")) {
                    this.missilePrimaryAuto = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("missileSecondaryAuto")) {
                    this.missileSecondaryAuto = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("turretTossTrue") || split[0].equals("TurretTossTrue")) {
                    this.turretTossTrue = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("turretGrenade") || split[0].equals("TurretGrenade")) {
                    this.turretGrenade = split[1];
                }
                if (split[0].equals("wingLoss")) {
                    this.wingLoss = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("tailLoss")) {
                    this.tailLoss = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("engineLoss")) {
                    this.engineLoss = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("primaryScreenShake") || split[0].equals("PrimaryScreenShake")) {
                    this.primaryScreenShake = Integer.parseInt(split[1]);
                    this.primaryScreenShakeConfigured = true;
                } else if (split[0].equals("secondaryScreenShake") || split[0].equals("SecondaryScreenShake")) {
                    this.secondaryScreenShake = Integer.parseInt(split[1]);
                    this.secondaryScreenShakeConfigured = true;
                } else if (split[0].equals("FancyScreenShake")) {
                    this.fancyScreenShake = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("FancyScreenShakePrimaryIntensity")) {
                    this.fancyScreenShakePrimaryIntensity = Math.max(0.0f, Float.parseFloat(split[1]));
                } else if (split[0].equals("FancyScreenShakePrimaryDuration")) {
                    this.fancyScreenShakePrimaryDuration = Math.max(0.0f, Float.parseFloat(split[1]));
                } else if (split[0].equals("FancyScreenShakeCoaxIntensity")) {
                    this.fancyScreenShakeCoaxIntensity = Math.max(0.0f, Float.parseFloat(split[1]));
                } else if (split[0].equals("FancyScreenShakeCoaxDuration")) {
                    this.fancyScreenShakeCoaxDuration = Math.max(0.0f, Float.parseFloat(split[1]));
                } else if (split[0].equals("FancyScreenShakeRange")) {
                    this.fancyScreenShakeRange = Math.max(0.0f, Float.parseFloat(split[1]));
                } else if (split[0].equals("energyGainRate")) {
                    this.energyRate = Float.parseFloat(split[1]);
                } else if (split[0].equals("energyLossRate")) {
                    this.energyLossRate = Float.parseFloat(split[1]);
                } else if (split[0].equals("DriverLegacyAiming")) {
                    this.seats[0].legacyAiming = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PassengerLegacyAiming")) {
                    this.seats[Integer.parseInt((String)split[1])].legacyAiming = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("DriverYawBeforePitch")) {
                    this.seats[0].yawBeforePitch = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PassengerYawBeforePitch")) {
                    this.seats[Integer.parseInt((String)split[1])].yawBeforePitch = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("DriverLatePitch")) {
                    this.seats[0].latePitch = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PassengerLatePitch")) {
                    this.seats[Integer.parseInt((String)split[1])].latePitch = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("DriverTraverseSounds")) {
                    this.seats[0].traverseSounds = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("PassengerTraverseSounds")) {
                    this.seats[Integer.parseInt((String)split[1])].traverseSounds = Boolean.parseBoolean(split[2]);
                } else if (split[0].equals("Passenger")) {
                    Seat seat;
                    this.seats[seat.id] = seat = new Seat(split);
                    if (seat.gunType != null) {
                        seat.gunnerID = this.numPassengerGunners++;
                        this.driveableRecipe.add(new ItemStack(seat.gunType.item));
                    }
                } else if (split[0].equals("GunOrigin")) {
                    this.seats[Integer.parseInt((String)split[1])].gunOrigin = new Vector3f(Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f, Float.parseFloat(split[4]) / 16.0f);
                } else if (split[0].equals("YOffset")) {
                    this.yOffset = Float.parseFloat(split[1]);
                } else if (split[0].equals("CameraDistance")) {
                    this.cameraDistance = Float.parseFloat(split[1]);
                } else if (split[0].equals("StartSoundRange")) {
                    this.startSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("StartSoundLength")) {
                    this.startSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("EngineSoundRange")) {
                    this.engineSoundRange = Integer.parseInt(split[1]);
                    if (this.engineSoundRange > 188) {
                        this.engineSoundRange = 188;
                    }
                } else if (split[0].equals("EngineSoundLength")) {
                    this.engineSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("IdleSoundLength")) {
                    this.idleSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("BackSoundRange")) {
                    this.backSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("BackSoundLength")) {
                    this.backSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("TracksSoundRange")) {
                    this.tracksSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("SoundTime")) {
                    this.soundTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("YawSoundLength")) {
                    this.seats[0].yawSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("PitchSoundLength")) {
                    this.seats[0].pitchSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("PassengerYawSoundLength")) {
                    this.seats[Integer.parseInt((String)split[1])].yawSoundLength = Integer.parseInt(split[2]);
                } else if (split[0].equals("PassengerPitchSoundLength")) {
                    this.seats[Integer.parseInt((String)split[1])].pitchSoundLength = Integer.parseInt(split[2]);
                } else if (split[0].equals("StartSound")) {
                    this.startSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("sonicBoomSound")) {
                    this.sonicBoomSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("EngineSound")) {
                    this.engineSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("PropSound")) {
                    this.engineSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("overheatSound") || split[0].equals("OverheatSound")) {
                    this.overheatSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "overheatSound", split[1]);
                } else if (split[0].equals("StukaSound")) {
                    this.stukaSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("StukaSoundLength")) {
                    this.stukaSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("StukaSpeed")) {
                    this.stukaSpeed = Integer.parseInt(split[1]);
                } else if (split[0].equals("TracksSound")) {
                    this.tracksSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("DistantFlareSound")) {
                    this.distantFlareSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("DistantFlareSoundRange")) {
                    this.distantFlareSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("Stabilizer")) {
                    this.Stabilizer = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("IdleSound")) {
                    this.idleSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("remountTroopSound")) {
                    this.remountTroopSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("deployTroopSound")) {
                    this.deployTroopSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("BackSound")) {
                    this.backSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("YawSound")) {
                    this.seats[0].yawSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("PitchSound")) {
                    this.seats[0].pitchSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("PassengerYawSound")) {
                    this.seats[Integer.parseInt((String)split[1])].yawSound = split[2];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("PassengerPitchSound")) {
                    this.seats[Integer.parseInt((String)split[1])].pitchSound = split[2];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("ShootMainSound") || split[0].equals("ShootSoundPrimary") || split[0].equals("ShellSound") || split[0].equals("BombSound")) {
                    this.shootSoundPrimary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("ShootReloadSound")) {
                    this.shootReloadSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("farSound") || split[0].equals("DistantSoundPrimary")) {
                    this.distantShootSoundPrimary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("DistantSoundSecondary")) {
                    this.distantShootSoundSecondary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("farSoundRange") || split[0].equals("DistantSoundRange")) {
                    this.distantSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("GunSoundRange")) {
                    this.gunSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("ShootSecondarySound") || split[0].equals("ShootSoundSecondary")) {
                    this.shootSoundSecondary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("PlaceSoundPrimary")) {
                    this.placeSoundPrimary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("PlaceSoundSecondary")) {
                    this.placeSoundSecondary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("ReloadSoundPrimary")) {
                    this.reloadSoundPrimary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("ReloadSoundSecondary")) {
                    this.reloadSoundSecondary = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("LockedOnSound")) {
                    this.lockedOnSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("LockOnSound")) {
                    this.lockOnSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("FilterAmmunitionInput")) {
                    this.filterAmmunition = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("LockingOnSound")) {
                    this.lockingOnSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                }
                if (split[0].equals("FlareSound")) {
                    this.flareSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                }
                if (split[0].equals("FancyCollision")) {
                    this.fancyCollision = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("fancyShip")) {
                    this.fancyShip = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("AddCollisionMesh")) {
                    CollisionShapeBox box3 = new CollisionShapeBox(new Vector3f(split[1], this.shortName), new Vector3f(split[2], this.shortName), new Vector3f(split[3], this.shortName), new Vector3f(split[4], this.shortName), new Vector3f(split[5], this.shortName), new Vector3f(split[6], this.shortName), new Vector3f(split[7], this.shortName), new Vector3f(split[8], this.shortName), new Vector3f(split[9], this.shortName), new Vector3f(split[10], this.shortName), "core");
                    this.collisionBox.add(box3);
                }
                if (split[0].equals("AddCollisionMeshRaw")) {
                    Vector3f pos = new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3]));
                    Vector3f size = new Vector3f(Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6]));
                    Vector3f p1 = new Vector3f(Float.parseFloat(split[8]), Float.parseFloat(split[9]), Float.parseFloat(split[10]));
                    p2 = new Vector3f(Float.parseFloat(split[11]), Float.parseFloat(split[12]), Float.parseFloat(split[13]));
                    p3 = new Vector3f(Float.parseFloat(split[14]), Float.parseFloat(split[15]), Float.parseFloat(split[16]));
                    p4 = new Vector3f(Float.parseFloat(split[17]), Float.parseFloat(split[18]), Float.parseFloat(split[19]));
                    Vector3f p5 = new Vector3f(Float.parseFloat(split[20]), Float.parseFloat(split[21]), Float.parseFloat(split[22]));
                    p6 = new Vector3f(Float.parseFloat(split[23]), Float.parseFloat(split[24]), Float.parseFloat(split[25]));
                    p7 = new Vector3f(Float.parseFloat(split[26]), Float.parseFloat(split[27]), Float.parseFloat(split[28]));
                    p8 = new Vector3f(Float.parseFloat(split[29]), Float.parseFloat(split[30]), Float.parseFloat(split[31]));
                    box = new CollisionShapeBox(pos, size, p1, p2, p3, p4, p5, p6, p7, p8, "core");
                    this.collisionBox.add(box);
                }
                if (split[0].equals("AddTurretCollisionMesh")) {
                    CollisionShapeBox box4 = new CollisionShapeBox(new Vector3f(split[1], this.shortName), new Vector3f(split[2], this.shortName), new Vector3f(split[3], this.shortName), new Vector3f(split[4], this.shortName), new Vector3f(split[5], this.shortName), new Vector3f(split[6], this.shortName), new Vector3f(split[7], this.shortName), new Vector3f(split[8], this.shortName), new Vector3f(split[9], this.shortName), new Vector3f(split[10], this.shortName), "turret");
                    this.collisionBox.add(box4);
                }
                if (split[0].equals("AddTurretCollisionMeshRaw")) {
                    Vector3f pos = new Vector3f(Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3]));
                    Vector3f size = new Vector3f(Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6]));
                    Vector3f p1 = new Vector3f(Float.parseFloat(split[8]), Float.parseFloat(split[9]), Float.parseFloat(split[10]));
                    p2 = new Vector3f(Float.parseFloat(split[11]), Float.parseFloat(split[12]), Float.parseFloat(split[13]));
                    p3 = new Vector3f(Float.parseFloat(split[14]), Float.parseFloat(split[15]), Float.parseFloat(split[16]));
                    p4 = new Vector3f(Float.parseFloat(split[17]), Float.parseFloat(split[18]), Float.parseFloat(split[19]));
                    Vector3f p5 = new Vector3f(Float.parseFloat(split[20]), Float.parseFloat(split[21]), Float.parseFloat(split[22]));
                    p6 = new Vector3f(Float.parseFloat(split[23]), Float.parseFloat(split[24]), Float.parseFloat(split[25]));
                    p7 = new Vector3f(Float.parseFloat(split[26]), Float.parseFloat(split[27]), Float.parseFloat(split[28]));
                    p8 = new Vector3f(Float.parseFloat(split[29]), Float.parseFloat(split[30]), Float.parseFloat(split[31]));
                    box = new CollisionShapeBox(pos, size, p1, p2, p3, p4, p5, p6, p7, p8, "turret");
                    this.collisionBox.add(box);
                }
                if (split[0].equals("LeftLinkPoint")) {
                    this.leftTrackPoints.add(new Vector3f(split[1], this.shortName));
                }
                if (split[0].equals("RightLinkPoint")) {
                    this.rightTrackPoints.add(new Vector3f(split[1], this.shortName));
                }
                if (split[0].equals("TrackLinkLength")) {
                    this.trackLinkLength = Float.parseFloat(split[1]);
                } else if (split[0].equals("OnRadar")) {
                    this.onRadar = split[1].equals("True");
                } else if (split[0].equalsIgnoreCase("AddParticle") || split[0].equalsIgnoreCase("AddEmitter")) {
                    ParticleEmitter emitter = new ParticleEmitter();
                    emitter.effectType = split[1];
                    emitter.emitRate = Integer.parseInt(split[2]);
                    emitter.origin = new Vector3f(split[3], this.shortName);
                    emitter.extents = new Vector3f(split[4], this.shortName);
                    emitter.velocity = new Vector3f(split[5], this.shortName);
                    emitter.minThrottle = Float.parseFloat(split[6]);
                    emitter.maxThrottle = Float.parseFloat(split[7]);
                    emitter.minHealth = Float.parseFloat(split[8]);
                    emitter.maxHealth = Float.parseFloat(split[9]);
                    emitter.part = split[10];
                    emitter.origin.scale(0.0625f);
                    emitter.extents.scale(0.0625f);
                    emitter.velocity.scale(0.0625f);
                    this.emitters.add(emitter);
                } else if (split[0].equalsIgnoreCase("particleAfterBurn") || split[0].equalsIgnoreCase("particleTrailBurner")) {
                    AfterBurnEmitter emitter = new AfterBurnEmitter();
                    emitter.effectType = split[1];
                    emitter.emitRate = Integer.parseInt(split[2]);
                    emitter.origin = new Vector3f(split[3], this.shortName);
                    emitter.extents = new Vector3f(split[4], this.shortName);
                    emitter.velocity = new Vector3f(split[5], this.shortName);
                    emitter.part = split[6];
                    emitter.origin.scale(0.0625f);
                    emitter.extents.scale(0.0625f);
                    emitter.velocity.scale(0.0625f);
                    this.afterBurns.add(emitter);
                } else if (split[0].equals("RadarDetectableAltitude")) {
                    this.radarDetectableAltitude = Integer.parseInt(split[1]);
                } else if (split[0].equals("Stealth")) {
                    this.stealth = split[1].equals("True");
                }
            }
            catch (Exception e) {
                if (split != null) {
                    String msg = " : ";
                    for (String s : split) {
                        msg = msg + " " + s;
                    }
                    FlansMod.log("Errored reading " + file.name + "");
                } else {
                    FlansMod.log("Errored reading " + file.name);
                }
                if (!FlansMod.printStackTrace) break block735;
                e.printStackTrace();
            }
        }
    }

    private void readGunsights(String[] split) {
        if (split.length < 2) {
            return;
        }
        this.gunsightOverlays = new String[split.length - 1];
        for (int i = 1; i < split.length; ++i) {
            this.gunsightOverlays[i - 1] = split[i];
        }
        this.overlay = this.gunsightOverlays[0];
        this.Gunsight = this.gunsightOverlays[0];
    }

    private void readGunsightZooms(String[] split) {
        if (split.length < 2) {
            return;
        }
        this.gunsightZooms = new float[split.length - 1];
        for (int i = 1; i < split.length; ++i) {
            this.gunsightZooms[i - 1] = Float.parseFloat(split[i]);
        }
        this.gunsightZoom = this.gunsightZooms[0];
    }

    private void readThermalGuis(String[] split) {
        this.thermalGuis.clear();
        for (int i = 1; i < split.length; ++i) {
            this.thermalGuis.add(Math.max(0, Integer.parseInt(split[i]) - 1));
        }
    }

    private void readSeatGunsights(String[] split) {
        if (split.length < 3) {
            return;
        }
        int seatID = Integer.parseInt(split[1]);
        if (this.seats == null || seatID < 0 || seatID >= this.seats.length || this.seats[seatID] == null) {
            return;
        }
        Seat seat = this.seats[seatID];
        seat.gunsightOverlays = new String[split.length - 2];
        for (int i = 2; i < split.length; ++i) {
            seat.gunsightOverlays[i - 2] = split[i];
        }
        seat.hasScope = true;
        if (!seat.opticsModeSeat) {
            seat.heliGuiSeat = true;
        }
    }

    private void readSeatGunsightZooms(String[] split) {
        if (split.length < 3) {
            return;
        }
        int seatID = Integer.parseInt(split[1]);
        if (this.seats == null || seatID < 0 || seatID >= this.seats.length || this.seats[seatID] == null) {
            return;
        }
        Seat seat = this.seats[seatID];
        seat.gunsightZooms = new float[split.length - 2];
        for (int i = 2; i < split.length; ++i) {
            seat.gunsightZooms[i - 2] = Float.parseFloat(split[i]);
        }
        if (seat.gunsightZooms.length > 0) {
            seat.passengerZoom = seat.gunsightZooms[0];
        }
    }

    private void readSeatThermalGuis(String[] split) {
        if (split.length < 3) {
            return;
        }
        int seatID = Integer.parseInt(split[1]);
        if (this.seats == null || seatID < 0 || seatID >= this.seats.length || this.seats[seatID] == null) {
            return;
        }
        Seat seat = this.seats[seatID];
        seat.thermalGuis.clear();
        for (int i = 2; i < split.length; ++i) {
            seat.thermalGuis.add(Math.max(0, Integer.parseInt(split[i]) - 1));
        }
        seat.hasScope = true;
    }

    private boolean isSeatOpticsHudConfig(String key) {
        return key.equals("SeatOpticsHUD") || key.equals("SeatOpticsHUDEdit") || key.equals("SeatOpticsHUDMaxRange") || key.equals("SeatOpticsHUDRequireRangeKey") || key.equals("SeatOpticsHUDScale") || key.equals("SeatOpticsHUDScaleSight") || key.equals("SeatOpticsHUDColor") || key.equals("SeatOpticsHUDColorSight") || key.equals("SeatOpticsHUDInherit") || key.equals("SeatOpticsElevationIndicator") || key.equals("SeatOpticsCompassMarker") || key.equals("SeatOpticsCompassMarkerSight") || key.equals("SeatOpticsCompassMarkerSize") || key.equals("SeatOpticsCompassMarkerOffset") || key.startsWith("SeatOpticsRange") || key.startsWith("SeatOpticsSpeed") || key.startsWith("SeatOpticsTraverse") || key.startsWith("SeatOpticsElevation") || key.startsWith("SeatOpticsCompass");
    }

    private void readSeatOpticsHudConfig(String[] split) {
        int valueOffset;
        if (split.length < 3) {
            return;
        }
        int seatID = Integer.parseInt(split[1]);
        if (this.seats == null || seatID < 0 || seatID >= this.seats.length || this.seats[seatID] == null) {
            return;
        }
        Seat seat = this.seats[seatID];
        String key = split[0];
        if (key.equals("SeatOpticsHUDInherit")) {
            seat.opticsHudInheritSeat = split[2].equalsIgnoreCase("NONE") ? -1 : Integer.parseInt(split[2]);
            seat.opticsHudOverridePilotDefaults = true;
            return;
        }
        seat.opticsHudOverridePilotDefaults = true;
        if (key.equals("SeatOpticsHUD")) {
            seat.opticsHud = Boolean.parseBoolean(split[2]);
            return;
        }
        if (key.equals("SeatOpticsHUDEdit")) {
            seat.opticsHudEdit = Boolean.parseBoolean(split[2]);
            return;
        }
        if (key.equals("SeatOpticsHUDMaxRange")) {
            seat.opticsHudMaxRange = Math.max(1.0f, Float.parseFloat(split[2]));
            return;
        }
        if (key.equals("SeatOpticsHUDRequireRangeKey")) {
            seat.opticsHudRequireRangeKey = Boolean.parseBoolean(split[2]);
            return;
        }
        if (key.equals("SeatOpticsHUDScale") || key.equals("SeatOpticsHUDScaleSight")) {
            float scale = Math.max(0.1f, Float.parseFloat(split[key.endsWith("Sight") ? 3 : 2]));
            if (key.endsWith("Sight")) {
                seat.setOpticsHudUniformScale(Math.max(0, Integer.parseInt(split[2]) - 1), scale);
            } else {
                seat.opticsHudUniformScale = scale;
            }
            return;
        }
        if (key.equals("SeatOpticsElevationIndicator")) {
            seat.opticsHudElevationIndicator = Boolean.parseBoolean(split[2]);
            return;
        }
        if (key.equals("SeatOpticsHUDColor") || key.equals("SeatOpticsHUDColorSight")) {
            int valueOffset2 = key.endsWith("Sight") ? 3 : 2;
            int color = this.readPackedColor(split, valueOffset2);
            if (key.endsWith("Sight")) {
                seat.opticsHudColorBySight.put(Math.max(0, Integer.parseInt(split[2]) - 1), color);
            } else {
                seat.opticsHudColor = color;
            }
            return;
        }
        if (key.equals("SeatOpticsCompassMarker")) {
            seat.opticsHudCompassMarker = split[2].equalsIgnoreCase("NONE") ? "" : split[2];
            return;
        }
        if (key.equals("SeatOpticsCompassMarkerSight")) {
            seat.opticsHudCompassMarkerBySight.put(Math.max(0, Integer.parseInt(split[2]) - 1), split[3].equalsIgnoreCase("NONE") ? "" : split[3]);
            return;
        }
        if (key.equals("SeatOpticsCompassMarkerSize")) {
            seat.opticsHudCompassMarkerWidth = Math.max(1, Integer.parseInt(split[2]));
            seat.opticsHudCompassMarkerHeight = Math.max(1, Integer.parseInt(split[3]));
            return;
        }
        if (key.equals("SeatOpticsCompassMarkerOffset")) {
            seat.opticsHudCompassMarkerX = Integer.parseInt(split[2]);
            seat.opticsHudCompassMarkerY = Integer.parseInt(split[3]);
            return;
        }
        int element = key.startsWith("SeatOpticsRange") ? 0 : (key.startsWith("SeatOpticsSpeed") ? 1 : (key.startsWith("SeatOpticsTraverse") ? 2 : (key.startsWith("SeatOpticsElevation") ? 4 : 3)));
        boolean sightSpecific = key.endsWith("Sight");
        int sight = sightSpecific ? Math.max(0, Integer.parseInt(split[2]) - 1) : 0;
        int n = valueOffset = sightSpecific ? 3 : 2;
        if (key.contains("Pos")) {
            int x = Integer.parseInt(split[valueOffset]);
            int y = Integer.parseInt(split[valueOffset + 1]);
            if (sightSpecific) {
                seat.setOpticsHudPos(element, sight, x, y);
            } else {
                seat.opticsHudX[element] = x;
                seat.opticsHudY[element] = y;
            }
        } else if (key.contains("Scale")) {
            float scale = Math.max(0.1f, Float.parseFloat(split[valueOffset]));
            if (sightSpecific) {
                seat.setOpticsHudScale(element, sight, scale);
            } else {
                seat.opticsHudScale[element] = scale;
            }
        } else if (key.contains("TextureSize")) {
            seat.opticsHudTextureWidth[element] = Math.max(1, Integer.parseInt(split[2]));
            seat.opticsHudTextureHeight[element] = Math.max(1, Integer.parseInt(split[3]));
        } else if (key.contains("Texture")) {
            String texture;
            String string = texture = split[valueOffset].equalsIgnoreCase("NONE") ? "" : split[valueOffset];
            if (sightSpecific) {
                seat.opticsHudTextureBySight[element].put(sight, texture);
            } else {
                seat.opticsHudTexture[element] = texture;
            }
        }
    }

    private int readPackedColor(String[] split, int offset) {
        if (split.length >= offset + 3) {
            int red = Math.max(0, Math.min(255, Integer.parseInt(split[offset])));
            int green = Math.max(0, Math.min(255, Integer.parseInt(split[offset + 1])));
            int blue = Math.max(0, Math.min(255, Integer.parseInt(split[offset + 2])));
            return red << 16 | green << 8 | blue;
        }
        return Integer.decode(split[offset]);
    }

    public int getGunsightCount() {
        return this.gunsightOverlays.length > 0 ? this.gunsightOverlays.length : (this.overlay != null ? 1 : 0);
    }

    public String getGunsightOverlay(int sight) {
        if (this.gunsightOverlays.length > 0) {
            return this.gunsightOverlays[Math.max(0, Math.min(sight, this.gunsightOverlays.length - 1))];
        }
        return this.overlay;
    }

    public float getGunsightZoom(int sight) {
        if (this.gunsightZooms.length > 0) {
            return this.gunsightZooms[Math.max(0, Math.min(sight, this.gunsightZooms.length - 1))];
        }
        return this.gunsightZoom;
    }

    public boolean isThermalGunsight(int sight) {
        if (this.thermalGuis.isEmpty()) {
            return false;
        }
        return this.thermalGuis.contains(Math.max(0, sight));
    }

    private void readFcsColor(String[] split) {
        if (split.length >= 4) {
            int red = Math.max(0, Math.min(255, Integer.parseInt(split[1])));
            int green = Math.max(0, Math.min(255, Integer.parseInt(split[2])));
            int blue = Math.max(0, Math.min(255, Integer.parseInt(split[3])));
            this.fcsColor = red << 16 | green << 8 | blue;
        } else if (split.length >= 2) {
            this.fcsColor = Integer.decode(split[1]);
        }
    }

    private void readFcsSightColor(String[] split) {
        if (split.length < 3) {
            return;
        }
        int sight = Math.max(0, Integer.parseInt(split[1]) - 1);
        if (split.length >= 5) {
            int red = Math.max(0, Math.min(255, Integer.parseInt(split[2])));
            int green = Math.max(0, Math.min(255, Integer.parseInt(split[3])));
            int blue = Math.max(0, Math.min(255, Integer.parseInt(split[4])));
            this.fcsColorBySight.put(sight, red << 16 | green << 8 | blue);
        } else {
            this.fcsColorBySight.put(sight, (int)Integer.decode(split[2]));
        }
    }

    private void readFcsSightPos(String[] split, HashMap<Integer, int[]> map) {
        if (split.length < 4) {
            return;
        }
        int sight = Math.max(0, Integer.parseInt(split[1]) - 1);
        map.put(sight, new int[]{Integer.parseInt(split[2]), Integer.parseInt(split[3])});
    }

    private void readFcsSightScale(String[] split, HashMap<Integer, Float> map) {
        if (split.length < 3) {
            return;
        }
        int sight = Math.max(0, Integer.parseInt(split[1]) - 1);
        map.put(sight, Float.valueOf(Float.parseFloat(split[2])));
    }

    public int getFcsRangeX(int sight) {
        return this.getFcsSightPos(this.fcsRangePosBySight, sight, this.fcsRangeX, this.fcsRangeY)[0];
    }

    public int getFcsRangeY(int sight) {
        return this.getFcsSightPos(this.fcsRangePosBySight, sight, this.fcsRangeX, this.fcsRangeY)[1];
    }

    public int getFcsLabelX(int sight) {
        return this.getFcsSightPos(this.fcsLabelPosBySight, sight, this.fcsLabelX, this.fcsLabelY)[0];
    }

    public int getFcsLabelY(int sight) {
        return this.getFcsSightPos(this.fcsLabelPosBySight, sight, this.fcsLabelX, this.fcsLabelY)[1];
    }

    public int getFcsMarkerX(int sight) {
        return this.getFcsSightPos(this.fcsMarkerPosBySight, sight, this.fcsMarkerX, this.fcsMarkerY)[0];
    }

    public int getFcsMarkerY(int sight) {
        return this.getFcsSightPos(this.fcsMarkerPosBySight, sight, this.fcsMarkerX, this.fcsMarkerY)[1];
    }

    public int getFcsDebugX(int sight) {
        return this.getFcsSightPos(this.fcsDebugPosBySight, sight, this.fcsDebugX, this.fcsDebugY)[0];
    }

    public int getFcsDebugY(int sight) {
        return this.getFcsSightPos(this.fcsDebugPosBySight, sight, this.fcsDebugX, this.fcsDebugY)[1];
    }

    public int getFcsStabilizerX(int sight) {
        return this.getFcsSightPos(this.fcsStabilizerPosBySight, sight, this.fcsStabilizerX, this.fcsStabilizerY)[0];
    }

    public int getFcsStabilizerY(int sight) {
        return this.getFcsSightPos(this.fcsStabilizerPosBySight, sight, this.fcsStabilizerX, this.fcsStabilizerY)[1];
    }

    public float getFcsRangeScale(int sight) {
        return this.getFcsSightScale(this.fcsRangeScaleBySight, sight, this.fcsRangeScale);
    }

    public float getFcsLabelScale(int sight) {
        return this.getFcsSightScale(this.fcsLabelScaleBySight, sight, this.fcsLabelScale);
    }

    public float getFcsMarkerScale(int sight) {
        return this.getFcsSightScale(this.fcsMarkerScaleBySight, sight, this.fcsMarkerScale);
    }

    public float getFcsDebugScale(int sight) {
        return this.getFcsSightScale(this.fcsDebugScaleBySight, sight, this.fcsDebugScale);
    }

    public float getFcsStabilizerScale(int sight) {
        return this.getFcsSightScale(this.fcsStabilizerScaleBySight, sight, this.fcsStabilizerScale);
    }

    public int getFcsColor(int sight) {
        Integer color = this.fcsColorBySight.get(Math.max(0, sight));
        return color == null ? this.fcsColor : color;
    }

    public void setFcsColor(int sight, int color) {
        this.fcsColorBySight.put(Math.max(0, sight), color);
    }

    public void setFcsRangePos(int sight, int x, int y) {
        this.fcsRangePosBySight.put(Math.max(0, sight), new int[]{x, y});
    }

    public void setFcsLabelPos(int sight, int x, int y) {
        this.fcsLabelPosBySight.put(Math.max(0, sight), new int[]{x, y});
    }

    public void setFcsMarkerPos(int sight, int x, int y) {
        this.fcsMarkerPosBySight.put(Math.max(0, sight), new int[]{x, y});
    }

    public void setFcsDebugPos(int sight, int x, int y) {
        this.fcsDebugPosBySight.put(Math.max(0, sight), new int[]{x, y});
    }

    public void setFcsStabilizerPos(int sight, int x, int y) {
        this.fcsStabilizerPosBySight.put(Math.max(0, sight), new int[]{x, y});
    }

    public void setFcsRangeScale(int sight, float scale) {
        this.fcsRangeScaleBySight.put(Math.max(0, sight), Float.valueOf(scale));
    }

    public void setFcsLabelScale(int sight, float scale) {
        this.fcsLabelScaleBySight.put(Math.max(0, sight), Float.valueOf(scale));
    }

    public void setFcsMarkerScale(int sight, float scale) {
        this.fcsMarkerScaleBySight.put(Math.max(0, sight), Float.valueOf(scale));
    }

    public void setFcsDebugScale(int sight, float scale) {
        this.fcsDebugScaleBySight.put(Math.max(0, sight), Float.valueOf(scale));
    }

    public void setFcsStabilizerScale(int sight, float scale) {
        this.fcsStabilizerScaleBySight.put(Math.max(0, sight), Float.valueOf(scale));
    }

    private int[] getFcsSightPos(HashMap<Integer, int[]> map, int sight, int fallbackX, int fallbackY) {
        int[] nArray;
        int[] pos = map.get(Math.max(0, sight));
        if (pos == null) {
            int[] nArray2 = new int[2];
            nArray2[0] = fallbackX;
            nArray = nArray2;
            nArray2[1] = fallbackY;
        } else {
            nArray = pos;
        }
        return nArray;
    }

    private float getFcsSightScale(HashMap<Integer, Float> map, int sight, float fallback) {
        Float scale = map.get(Math.max(0, sight));
        return scale == null ? fallback : scale.floatValue();
    }

    public boolean hasFCS() {
        return this.rangefinder || !this.fcsMode.equalsIgnoreCase("Off");
    }

    public boolean hasAdjustingSightFCS() {
        return this.fcsMode.equalsIgnoreCase("AdjustingSight") || this.fcsMode.equalsIgnoreCase("Adjusting");
    }

    public boolean hasAdjustingBarrelFCS() {
        return this.fcsMode.equalsIgnoreCase("AdjustingBarrel") || this.fcsMode.equalsIgnoreCase("Barrel") || this.fcsMode.equalsIgnoreCase("AutoBarrel");
    }

    public boolean isFcsSecondaryWeapon() {
        return this.fcsWeapon.equalsIgnoreCase("Secondary") || this.fcsWeapon.equalsIgnoreCase("Coax");
    }

    public boolean isFcsBothWeapon() {
        return this.fcsWeapon.equalsIgnoreCase("Both") || this.fcsWeapon.equalsIgnoreCase("All");
    }

    private static DriveablePosition getShootPoint(String[] split) {
        if (split.length == 6) {
            return new PilotGun(split);
        }
        if (split.length == 5) {
            return new DriveablePosition(split);
        }
        return new DriveablePosition(new Vector3f(), EnumDriveablePart.core);
    }

    public ArrayList<ShootPoint> shootPoints(boolean s) {
        return s ? this.shootPointsSecondary : this.shootPointsPrimary;
    }

    public boolean alternate(boolean s) {
        return s ? this.alternateSecondary : this.alternatePrimary;
    }

    public EnumWeaponType weaponType(boolean s) {
        return s ? this.secondary : this.primary;
    }

    public float shootDelay(boolean s) {
        return s ? this.shootDelaySecondary : this.shootDelayPrimary;
    }

    public String shootSound(boolean s) {
        return s ? this.shootSoundSecondary : this.shootSoundPrimary;
    }

    public String distantShootSound(boolean s) {
        return s ? this.distantShootSoundSecondary : this.distantShootSoundPrimary;
    }

    public ArrayList<ShootParticle> shootParticle(boolean s) {
        return s ? this.shootParticlesSecondary : this.shootParticlesPrimary;
    }

    public int numEngines() {
        return 1;
    }

    public int ammoSlots() {
        return this.numPassengerGunners + this.pilotGuns.size();
    }

    public boolean isValidAmmo(BulletType bulletType, EnumWeaponType weaponType) {
        return (this.acceptAllAmmo || this.ammo.contains(bulletType)) && bulletType.weaponType == weaponType;
    }

    public ArrayList<ItemStack> getItemsRequired(DriveablePart part, PartType engine) {
        ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        if (this.partwiseRecipe.get((Object)part.type) != null) {
            for (ItemStack itemStack : this.partwiseRecipe.get((Object)part.type)) {
                if (itemStack != null) {
                    stacks.add(itemStack.func_77946_l());
                    continue;
                }
                FlansMod.log("Failed to drop item on death of part [%s] on vehicle [%s]", part.type.getShortName(), this.name);
            }
        }
        for (PilotGun gun : this.pilotGuns) {
            if (gun.part != part.type) continue;
            if (gun.type != null && gun.type.item != null) {
                stacks.add(new ItemStack(gun.type.item));
                continue;
            }
            FlansMod.log("Skipped unresolved pilot gun drop for part [%s] on vehicle [%s]", part.type.getShortName(), this.name);
        }
        for (Seat seat : this.seats) {
            if (seat == null || seat.part != part.type || seat.gunType == null) continue;
            if (seat.gunType.item != null) {
                stacks.add(new ItemStack(seat.gunType.item));
                continue;
            }
            FlansMod.log("Skipped unresolved passenger gun drop for part [%s] on vehicle [%s]", part.type.getShortName(), this.name);
        }
        return stacks;
    }

    public static DriveableType getDriveable(String find) {
        for (DriveableType type : types) {
            if (!type.shortName.equals(find)) continue;
            return type;
        }
        return null;
    }

    @Override
    public float GetRecommendedScale() {
        return 100.0f / this.cameraDistance;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public ModelBase GetModel() {
        return this.model;
    }

    public class AfterBurnEmitter {
        public String effectType;
        public int emitRate;
        public Vector3f origin;
        public Vector3f extents;
        public Vector3f velocity;
        public String part;
    }

    public class ParticleEmitter {
        public String effectType;
        public int emitRate;
        public Vector3f origin;
        public Vector3f extents;
        public Vector3f velocity;
        public float minThrottle;
        public float maxThrottle;
        public String part;
        public float minHealth;
        public float maxHealth;
    }

    public class SeatShootParticle {
        Vector3f velocity = new Vector3f(0.1, 0.1, 0.1);
        float yPos = 1.5f;
        float offset = 1.0f;
        String name;

        public SeatShootParticle(String s, float barrelOffset, float yOffset, Vector3f velocity) {
            this.velocity = velocity;
            this.yPos = yOffset;
            this.offset = barrelOffset;
            this.name = s;
        }
    }

    public class ShootParticle {
        float x = 0.0f;
        float y = 0.0f;
        float z = 0.0f;
        String name;

        public ShootParticle(String s, float x1, float y1, float z1) {
            this.x = x1;
            this.y = y1;
            this.z = z1;
            this.name = s;
        }
    }
}

