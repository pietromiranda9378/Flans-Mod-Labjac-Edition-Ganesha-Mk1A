/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.item.Item
 *  net.minecraft.potion.PotionEffect
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.types.TypeFile;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.ModelBase;
import net.minecraft.item.Item;
import net.minecraft.potion.PotionEffect;

public class BulletType
extends ShootableType {
    public boolean Parachute = false;
    public boolean Bouncerino = false;
    public boolean Ghost = false;
    public boolean Hesh = false;
    public boolean depthCharge = false;
    public boolean navalMine = false;
    public int activationDepth = 20;
    public int seaLevel = 55;
    public int flak = 0;
    public String flakParticles = "largesmoke";
    public boolean setEntitiesOnFire = false;
    public String shellType = null;
    public int missileWeight = 50;
    public boolean moonstone = false;
    public String Evolution = "null";
    public String PreEvolution = "null";
    public float livingProximityTrigger = -1.0f;
    public float driveableProximityTrigger = -1.0f;
    public float damageToTriggerer = 0.0f;
    public int primeDelay = 0;
    public int explodeParticles = 0;
    public String explodeParticleType = "largesmoke";
    public int lockonDelay = 10;
    public int powerShake = 0;
    public int rangeShake = 0;
    public EnumWeaponType weaponType = EnumWeaponType.NONE;
    public String hitSound;
    public float hitSoundRange;
    public boolean hitSoundEnable = false;
    public boolean entityHitSoundEnable = false;
    public boolean dynamicHitSoundEnable = false;
    public boolean hasLight = false;
    public float penetratingPower = 1.0f;
    public int armorPen = 2;
    public float penDecay = 0.0f;
    public boolean HEAT = false;
    public boolean radarGuided = false;
    public boolean swordEnergy = false;
    public boolean lockOnToPlanes = false;
    public boolean lockOnToVehicles = false;
    public boolean lockOnToMechas = false;
    public boolean lockOnToPlayers = false;
    public boolean lockOnToLivings = false;
    public float maxLockOnAngle = 45.0f;
    public float lockOnForce = 1.0f;
    public int maxDegreeOfMissile = 70;
    public int tickStartHoming = 5;
    public boolean proportionalNavigation = false;
    public float proNavGain = 3.5f;
    public float proNavMaxTurnRate = 6.0f;
    public float proNavTerminalRange = 0.0f;
    public float proNavTerminalGain = 4.5f;
    public boolean proNavDebugTrail = false;
    public int proNavDebugTrailLength = 256;
    public int proNavDebugTrailLifetime = 200;
    public boolean enableSACLOS = false;
    public int maxDegreeOfSACLOS = 5;
    public int maxRangeOfMissile = 300;
    public boolean manualGuidance = false;
    public boolean bypassPassiveAPS = false;
    public boolean hasLine = false;
    public int lockOnFuse = 10;
    public boolean TVguided = false;
    public boolean selfGuided = true;
    public boolean catNuke = false;
    public String ricochetSound = "bounceMG";
    public String distantRicochetSound;
    public String minorPenSound = "";
    public String penetrateSound = "";
    public String overPenSound = "";
    public String APSsound = "";
    public float bounceSoundRange = 25.0f;
    public ArrayList<PotionEffect> hitEffects = new ArrayList();
    public int numBullets = -1;
    public float bulletSpread = -1.0f;
    public float dragInAir = 1.0f;
    public float dragInWater = 0.8f;
    public boolean canSpotEntityDriveable = false;
    public int maxRange = -1;
    public boolean shootForSettingPos = false;
    public int shootForSettingPosHeight = 100;
    public boolean isDoTopAttack = false;
    public boolean flyOverTopAttack = false;
    public float flyOverTopAttackAcquireRange = 35.0f;
    public float flyOverTopAttackCorridor = 3.0f;
    public float flyOverTopAttackClearance = 3.5f;
    public float flyOverTopAttackDetonationWindow = 1.5f;
    public float flyOverTopAttackTurnRate = 0.12f;
    public int smokeTime = 0;
    public String smokeParticleType = "explode";
    public ArrayList<PotionEffect> smokeEffects = new ArrayList();
    public ArrayList<PotionEffect> stolenSmokeEffects = new ArrayList();
    public boolean stolenSmoke = false;
    public float smokeRadius = 5.0f;
    public boolean TVguide = true;
    public boolean VLS = false;
    public int VLSTime = 0;
    public boolean fixedDirection = false;
    public float turnRadius = 3.0f;
    public String boostPhaseParticle;
    public float trackPhaseSpeed = 2.0f;
    public float trackPhaseTurn = 0.2f;
    public boolean CIWSable = false;
    public boolean torpedo = false;
    public float seekerRange = 250.0f;
    public float nonpenPenalty = 0.0f;
    public float barelypenPenalty = 0.01f;
    public float overPenPenalty = 0.5f;
    public boolean bigWater = false;
    public boolean smallWater = true;
    public boolean modernTorpedo = false;
    public int aftermathFuse = 3;
    public boolean angel = false;
    public float angelSpeed = 2.5f;
    public boolean antiRadiation = false;
    public String missNoise = "Passby";
    public boolean grenadeBounce = false;
    public boolean sticky;
    public boolean smokeProtectable = false;
    public boolean hasLauncherModel = false;
    public boolean hasAlternateModel = false;
    public String alternateModelString;
    public String alternateTexture;
    public int alternateBulletLoad = 0;
    public boolean alternateTrailParticles = false;
    public String alternateTrailParticleType = "smoke";
    public int alternateTrailParticleCount = 10;
    @SideOnly(value=Side.CLIENT)
    public ModelBase alternateModel;
    public boolean tracerBeam = false;
    public float tracerBeamRed = 0.1f;
    public float tracerBeamGreen = 1.0f;
    public float tracerBeamBlue = 0.15f;
    public float tracerBeamLength = 4.0f;
    public float tracerBeamWidth = 0.04f;
    public float tracerBeamAlpha = 0.9f;
    public boolean alternateTracerBeam = false;
    public float alternateTracerBeamRed = 0.1f;
    public float alternateTracerBeamGreen = 1.0f;
    public float alternateTracerBeamBlue = 0.15f;
    public float alternateTracerBeamLength = 4.0f;
    public float alternateTracerBeamWidth = 0.04f;
    public float alternateTracerBeamAlpha = 0.9f;
    public boolean missileTwirl = true;
    public float missileTwirlSpeed = 28.0f;
    public float missileTwirlWobble = 4.0f;
    public float missileGroundSkimTolerance = 0.12f;
    public boolean CIWSer = false;
    public boolean DroneDropped = false;
    public boolean gasmaskable = true;
    public boolean angelOfDeath = false;
    public int bulletSmokeTime = 5;
    public int smokeDelay = 30;
    public boolean jamiogravity = false;
    public int dynamicBulletDelay = 9000;
    public float dynamicDamage = 1.0f;
    public int suppression = 16;
    public boolean starShell = false;
    public boolean ciwsBullet = false;
    public float ASWminRange = 5.0f;
    public boolean infiniteAngle = false;
    public boolean trueManual = false;
    public float joystickSensitivity = 1.0f;
    public boolean TPVdrone = false;
    public float droneSpeed = 0.0f;
    public boolean rotorcraftDroneFlight = false;
    public float droneRotorSpoolUp = 0.03f;
    public float droneRotorSpoolDown = 0.026f;
    public float droneCollectiveRate = 0.05f;
    public float droneGravity = 0.0245f;
    public float droneLiftMultiplier = 2.15f;
    public float droneHorizontalAcceleration = 0.025f;
    public float droneForwardDrag = 0.008f;
    public float droneSideDrag = 0.08f;
    public float droneVerticalResponse = 0.16f;
    public float droneMaxHorizontalSpeed = 1.944444f;
    public float droneMaxClimbSpeed = 0.2f;
    public float droneMaxDescentSpeed = 0.25f;
    public float droneHoverHorizontalGain = 0.08f;
    public float droneHoverAltitudeGain = 0.08f;
    public float droneHoverSignalThreshold = -0.75f;
    public float droneNeutralForwardInput = 0.65f;
    public float droneMaxYawRate = 3.0f;
    public float droneYawResponse = 0.25f;
    public float dronePitchResponse = 0.18f;
    public float droneMaxPitch = 25.0f;
    public float droneRollResponse = 0.18f;
    public float droneMaxRoll = 25.0f;
    public int droneControllerGraceTicks = 15;
    public int droneControllerLossHoverTicks = 40;
    public int droneControllerLossSelfDestructTicks = 200;
    public String droneControllerLossBehavior = "descend";
    public boolean earlyInfrared = false;
    public boolean scoutBullet = false;
    public float blockHitFXScale = (float)(Math.log(this.explosionRadius + 2.0f) / Math.log(2.15) + 0.05);
    public static List<BulletType> bullets = new ArrayList<BulletType>();
    public Map<String, Float> aimTimeMultiplierByGun = new HashMap<String, Float>();
    public Map<String, Float> movementSpeedMultiplierByGun = new HashMap<String, Float>();
    public Map<String, Float> switchDelayMultiplierByGun = new HashMap<String, Float>();
    public Map<String, Integer> ammoModelTypeByGun = new HashMap<String, Integer>();

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    public BulletType(TypeFile file) {
        super(file);
        this.texture = "defaultBullet";
        bullets.add(this);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        block400: {
            super.read(split, file);
            try {
                if (split[0].equals("FlakParticles")) {
                    this.flak = Integer.parseInt(split[1]);
                } else if (split[0].equals("FlakParticleType")) {
                    this.flakParticles = split[1];
                } else if (split[0].equals("SetEntitiesOnFire")) {
                    this.setEntitiesOnFire = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShellType")) {
                    this.shellType = split[1];
                    for (int i = 0; i < split.length - 2; ++i) {
                        this.shellType = this.shellType + " " + split[i + 2];
                    }
                }
                if (split[0].equals("suppression") || split[0].equals("Suppression")) {
                    this.suppression = Integer.parseInt(split[1]);
                } else if (split[0].equals("Parachute")) {
                    this.Parachute = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("scoutBullet")) {
                    this.scoutBullet = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("infiniteAngle")) {
                    this.infiniteAngle = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("earlyInfrared")) {
                    this.earlyInfrared = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("starShell")) {
                    this.starShell = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ciwsBullet")) {
                    this.ciwsBullet = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("joystick")) {
                    this.trueManual = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("manualSensitivity")) {
                    this.joystickSensitivity = Float.parseFloat(split[1]);
                } else if (split[0].equals("TPVdrone")) {
                    this.TPVdrone = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("droneSpeed")) {
                    this.droneSpeed = Float.parseFloat(split[1]);
                } else if (split[0].equals("RotorcraftDroneFlight") || split[0].equals("RotorcraftDrone")) {
                    this.rotorcraftDroneFlight = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("DroneRotorSpoolUp")) {
                    this.droneRotorSpoolUp = BulletType.clamp(Float.parseFloat(split[1]), 0.001f, 1.0f);
                } else if (split[0].equals("DroneRotorSpoolDown")) {
                    this.droneRotorSpoolDown = BulletType.clamp(Float.parseFloat(split[1]), 0.001f, 1.0f);
                } else if (split[0].equals("DroneCollectiveRate")) {
                    this.droneCollectiveRate = BulletType.clamp(Float.parseFloat(split[1]), 0.001f, 1.0f);
                } else if (split[0].equals("DroneGravity")) {
                    this.droneGravity = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 0.2f);
                } else if (split[0].equals("DroneLiftMultiplier")) {
                    this.droneLiftMultiplier = BulletType.clamp(Float.parseFloat(split[1]), 0.1f, 8.0f);
                } else if (split[0].equals("DroneHorizontalAcceleration")) {
                    this.droneHorizontalAcceleration = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneForwardDrag")) {
                    this.droneForwardDrag = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneSideDrag")) {
                    this.droneSideDrag = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneVerticalResponse")) {
                    this.droneVerticalResponse = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneMaxHorizontalSpeed")) {
                    this.droneMaxHorizontalSpeed = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 8.0f);
                } else if (split[0].equals("DroneMaxClimbSpeed")) {
                    this.droneMaxClimbSpeed = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 4.0f);
                } else if (split[0].equals("DroneMaxDescentSpeed")) {
                    this.droneMaxDescentSpeed = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 4.0f);
                } else if (split[0].equals("DroneHoverHorizontalGain")) {
                    this.droneHoverHorizontalGain = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneHoverAltitudeGain")) {
                    this.droneHoverAltitudeGain = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneHoverSignalThreshold")) {
                    this.droneHoverSignalThreshold = BulletType.clamp(Float.parseFloat(split[1]), -1.0f, -0.05f);
                } else if (split[0].equals("DroneNeutralForwardInput")) {
                    this.droneNeutralForwardInput = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 1.0f);
                } else if (split[0].equals("DroneMaxYawRate")) {
                    this.droneMaxYawRate = BulletType.clamp(Float.parseFloat(split[1]), 0.1f, 30.0f);
                } else if (split[0].equals("DroneYawResponse")) {
                    this.droneYawResponse = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 1.0f);
                } else if (split[0].equals("DronePitchResponse")) {
                    this.dronePitchResponse = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 1.0f);
                } else if (split[0].equals("DroneMaxPitch")) {
                    this.droneMaxPitch = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 80.0f);
                } else if (split[0].equals("DroneRollResponse")) {
                    this.droneRollResponse = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 1.0f);
                } else if (split[0].equals("DroneMaxRoll")) {
                    this.droneMaxRoll = BulletType.clamp(Float.parseFloat(split[1]), 0.0f, 80.0f);
                } else if (split[0].equals("DroneControllerGraceTicks")) {
                    this.droneControllerGraceTicks = Math.max(0, Math.min(200, Integer.parseInt(split[1])));
                } else if (split[0].equals("DroneControllerLossHoverTicks")) {
                    this.droneControllerLossHoverTicks = Math.max(0, Math.min(1200, Integer.parseInt(split[1])));
                } else if (split[0].equals("DroneControllerLossSelfDestructTicks")) {
                    this.droneControllerLossSelfDestructTicks = Math.max(1, Math.min(12000, Integer.parseInt(split[1])));
                } else if (split[0].equals("DroneControllerLossBehavior")) {
                    String behavior = split[1].toLowerCase();
                    if (behavior.equals("descend") || behavior.equals("selfdestruct") || behavior.equals("ballistic")) {
                        this.droneControllerLossBehavior = behavior;
                    }
                } else if (split[0].equals("missileWeight")) {
                    this.missileWeight = Integer.parseInt(split[1]);
                } else if (split[0].equals("selfGuided")) {
                    this.selfGuided = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("moonstone")) {
                    this.moonstone = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Evolution")) {
                    this.Evolution = split[1];
                } else if (split[0].equals("PreEvolution")) {
                    this.PreEvolution = split[1];
                } else if (split[0].equals("TVguided")) {
                    this.TVguided = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("catNuke")) {
                    this.catNuke = Boolean.parseBoolean(split[1]);
                }
                if (split[0].equals("dynamicBulletDelay") || split[0].equals("DynamicBulletDelay")) {
                    this.dynamicBulletDelay = Integer.parseInt(split[1]);
                } else if (split[0].equals("dynamicDamage") || split[0].equals("DynamicDamage")) {
                    this.dynamicDamage = Float.parseFloat(split[1]);
                } else if (split[0].equals("hasLauncherModel")) {
                    this.hasLauncherModel = Boolean.parseBoolean(split[1]);
                } else if (split[0].equalsIgnoreCase("HasAlternateModel")) {
                    this.hasAlternateModel = Boolean.parseBoolean(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateModel")) {
                    this.alternateModelString = split[1];
                    if (FMLCommonHandler.instance().getSide().isClient()) {
                        this.alternateModel = FlansMod.proxy.loadModel(split[1], this.shortName, ModelBase.class);
                    }
                } else if (split[0].equalsIgnoreCase("AlternateTexture")) {
                    this.alternateTexture = split[1];
                } else if (split[0].equalsIgnoreCase("AlternateBulletLoad")) {
                    this.alternateBulletLoad = Integer.parseInt(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateTrailParticles")) {
                    this.alternateTrailParticles = Boolean.parseBoolean(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateTrailParticleType")) {
                    this.alternateTrailParticleType = split[1];
                } else if (split[0].equalsIgnoreCase("AlternateTrailParticleCount")) {
                    this.alternateTrailParticleCount = Integer.parseInt(split[1]);
                } else if (split[0].equalsIgnoreCase("TracerBeam")) {
                    this.tracerBeam = Boolean.parseBoolean(split[1]);
                } else if (split[0].equalsIgnoreCase("TracerBeamColor")) {
                    this.tracerBeamRed = Float.parseFloat(split[1]);
                    this.tracerBeamGreen = Float.parseFloat(split[2]);
                    this.tracerBeamBlue = Float.parseFloat(split[3]);
                } else if (split[0].equalsIgnoreCase("TracerBeamLength")) {
                    this.tracerBeamLength = Float.parseFloat(split[1]);
                } else if (split[0].equalsIgnoreCase("TracerBeamWidth")) {
                    this.tracerBeamWidth = Float.parseFloat(split[1]);
                } else if (split[0].equalsIgnoreCase("TracerBeamAlpha")) {
                    this.tracerBeamAlpha = Float.parseFloat(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateTracerBeam")) {
                    this.alternateTracerBeam = Boolean.parseBoolean(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateTracerBeamColor")) {
                    this.alternateTracerBeamRed = Float.parseFloat(split[1]);
                    this.alternateTracerBeamGreen = Float.parseFloat(split[2]);
                    this.alternateTracerBeamBlue = Float.parseFloat(split[3]);
                } else if (split[0].equalsIgnoreCase("AlternateTracerBeamLength")) {
                    this.alternateTracerBeamLength = Float.parseFloat(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateTracerBeamWidth")) {
                    this.alternateTracerBeamWidth = Float.parseFloat(split[1]);
                } else if (split[0].equalsIgnoreCase("AlternateTracerBeamAlpha")) {
                    this.alternateTracerBeamAlpha = Float.parseFloat(split[1]);
                } else if (split[0].equals("smokeProtectable")) {
                    this.smokeProtectable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("grenadeBounce")) {
                    this.grenadeBounce = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("gasmaskable")) {
                    this.gasmaskable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("stolenSmokeEffect")) {
                    this.stolenSmokeEffects.add(BulletType.getPotionEffect(split));
                } else if (split[0].equals("stolenSmoke")) {
                    this.stolenSmoke = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("angelOfDeath")) {
                    this.angelOfDeath = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("smokeParticleType")) {
                    this.smokeParticleType = split[1];
                } else if (split[0].equals("bulletSmokeTime")) {
                    this.bulletSmokeTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("smokeDelay")) {
                    this.smokeDelay = Integer.parseInt(split[1]);
                } else if (split[0].equals("shrapnelAngel")) {
                    this.angel = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("angelSpeed")) {
                    this.barelypenPenalty = Float.parseFloat(split[1]);
                } else if (split[0].equals("CIWSable")) {
                    this.CIWSable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("CIWSer")) {
                    this.CIWSer = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("DroneDropped")) {
                    this.DroneDropped = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("armorPen") || split[0].equals("ArmorPen")) {
                    this.armorPen = Integer.parseInt(split[1]);
                } else if (split[0].equals("penDecay") || split[0].equals("PenDecay")) {
                    this.penDecay = (float)((double)Float.parseFloat(split[1]) * 0.5);
                } else if (split[0].equals("ricochetSound") || split[0].equals("RicochetSound")) {
                    this.ricochetSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("distantRicochetSound") || split[0].equals("DistantRicochetSound")) {
                    this.distantRicochetSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("minorPenSound") || split[0].equals("MinorPenSound")) {
                    this.minorPenSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("penetrateSound") || split[0].equals("PenetrateSound")) {
                    this.penetrateSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("overPenSound") || split[0].equals("OverPenSound")) {
                    this.overPenSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("APSsound")) {
                    this.APSsound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("missNoise") || split[0].equals("FlyBySound")) {
                    this.missNoise = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "driveables", split[1]);
                } else if (split[0].equals("HEAT")) {
                    this.HEAT = Boolean.parseBoolean(split[1]);
                    if (this.HEAT) {
                        this.overPenPenalty = 0.9f;
                    }
                } else if (split[0].equals("radarGuided")) {
                    this.radarGuided = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("nonPenPenalty") || split[0].equals("NonPenPenalty")) {
                    this.nonpenPenalty = Float.parseFloat(split[1]);
                } else if (split[0].equals("overPenPenalty") || split[0].equals("OverPenPenalty")) {
                    this.overPenPenalty = Float.parseFloat(split[1]);
                } else if (split[0].equals("barelyPenPenalty") || split[0].equals("BarelyPenPenalty")) {
                    this.barelypenPenalty = Float.parseFloat(split[1]);
                } else if (split[0].equals("Bouncy")) {
                    this.Bouncerino = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Hesh")) {
                    this.Hesh = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Ghost")) {
                    this.Ghost = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("bigWater")) {
                    this.bigWater = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("smallWater")) {
                    this.smallWater = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("navalMine")) {
                    this.navalMine = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("depthCharge")) {
                    this.depthCharge = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("activationDepth")) {
                    this.activationDepth = Integer.parseInt(split[1]);
                } else if (split[0].equals("aftermathFuse")) {
                    this.aftermathFuse = Integer.parseInt(split[1]);
                } else if (split[0].equalsIgnoreCase("AimTimeMultiplier")) {
                    if (split.length >= 3) {
                        String gunName = split[1];
                        float mult = Float.parseFloat(split[2]);
                        this.aimTimeMultiplierByGun.put(gunName, Float.valueOf(mult));
                    }
                } else if (split[0].equalsIgnoreCase("MovementSpeedMultiplier")) {
                    if (split.length >= 3) {
                        String gunName = split[1];
                        float mult = Float.parseFloat(split[2]);
                        this.movementSpeedMultiplierByGun.put(gunName, Float.valueOf(mult));
                    }
                } else if (split[0].equalsIgnoreCase("SwitchDelayMultiplier")) {
                    if (split.length >= 3) {
                        String gunName = split[1];
                        float mult = Float.parseFloat(split[2]);
                        this.switchDelayMultiplierByGun.put(gunName, Float.valueOf(mult));
                    }
                } else if (split[0].equalsIgnoreCase("AmmoModelType")) {
                    String gunName = split[1];
                    int magNum = Integer.parseInt(split[2]);
                    this.ammoModelTypeByGun.put(gunName, magNum);
                } else if (split[0].equals("HitSoundEnable")) {
                    this.hitSoundEnable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("EntityHitSoundEnable")) {
                    this.entityHitSoundEnable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("DynamicHitSoundEnable")) {
                    this.dynamicHitSoundEnable = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("HitSound")) {
                    this.hitSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "sound", split[1]);
                } else if (split[0].equals("HitSoundRange")) {
                    this.hitSoundRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("BounceSoundRange")) {
                    this.bounceSoundRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("Penetrates")) {
                    this.penetratingPower = Boolean.parseBoolean(split[1].toLowerCase()) ? 1.0f : 0.25f;
                } else if (split[0].equals("Penetration") || split[0].equals("PenetratingPower")) {
                    this.penetratingPower = Float.parseFloat(split[1]);
                } else if (split[0].equals("DragInAir")) {
                    this.dragInAir = Float.parseFloat(split[1]);
                    this.dragInAir = this.dragInAir < 0.0f ? 0.0f : (this.dragInAir > 1.0f ? 1.0f : this.dragInAir);
                } else if (split[0].equals("DragInWater")) {
                    this.dragInWater = Float.parseFloat(split[1]);
                    this.dragInWater = this.dragInWater < 0.0f ? 0.0f : (this.dragInWater > 1.0f ? 1.0f : this.dragInWater);
                } else if (split[0].equals("ASWminRange")) {
                    this.ASWminRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("seekerRange")) {
                    this.seekerRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("powerShake")) {
                    this.powerShake = Integer.parseInt(split[1]);
                } else if (split[0].equals("rangeShake")) {
                    this.rangeShake = Integer.parseInt(split[1]);
                } else if (split[0].equals("NumBullets")) {
                    this.numBullets = Integer.parseInt(split[1]);
                } else if (split[0].equals("Accuracy") || split[0].equals("Spread")) {
                    this.bulletSpread = Float.parseFloat(split[1]);
                } else if (split[0].equals("LivingProximityTrigger")) {
                    this.livingProximityTrigger = Float.parseFloat(split[1]);
                } else if (split[0].equals("VehicleProximityTrigger")) {
                    this.driveableProximityTrigger = Float.parseFloat(split[1]);
                } else if (split[0].equals("DamageToTriggerer")) {
                    this.damageToTriggerer = Float.parseFloat(split[1]);
                } else if (split[0].equals("PrimeDelay") || split[0].equals("TriggerDelay")) {
                    this.primeDelay = Integer.parseInt(split[1]);
                } else if (split[0].equals("NumExplodeParticles")) {
                    this.explodeParticles = Integer.parseInt(split[1]);
                } else if (split[0].equals("ExplodeParticles")) {
                    this.explodeParticleType = split[1];
                } else if (split[0].equals("SmokeTime")) {
                    this.smokeTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("SmokeParticles")) {
                    this.smokeParticleType = split[1];
                } else if (split[0].equals("SmokeEffect")) {
                    this.smokeEffects.add(BulletType.getPotionEffect(split));
                } else if (split[0].equals("SmokeRadius")) {
                    this.smokeRadius = Float.parseFloat(split[1]);
                } else if (split[0].equals("VLS") || split[0].equals("HasDeadZone")) {
                    this.VLS = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("VLSTime") || split[0].equals("DeadZoneTime")) {
                    this.VLSTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("FixedTrackDirection")) {
                    this.fixedDirection = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("GuidedTurnRadius")) {
                    this.turnRadius = Float.parseFloat(split[1]);
                } else if (split[0].equals("GuidedPhaseSpeed")) {
                    this.trackPhaseSpeed = Float.parseFloat(split[1]);
                } else if (split[0].equals("GuidedPhaseTurnSpeed")) {
                    this.trackPhaseTurn = Float.parseFloat(split[1]);
                } else if (split[0].equals("BoostParticle")) {
                    this.boostPhaseParticle = split[1];
                } else if (split[0].equals("Torpedo")) {
                    this.torpedo = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("modernTorpedo")) {
                    this.modernTorpedo = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("antiRadiation")) {
                    this.antiRadiation = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Bomb")) {
                    this.weaponType = EnumWeaponType.BOMB;
                } else if (split[0].equals("Shell")) {
                    this.weaponType = EnumWeaponType.SHELL;
                } else if (split[0].equals("jamiogravity")) {
                    this.jamiogravity = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Missile")) {
                    this.weaponType = EnumWeaponType.MISSILE;
                } else if (split[0].equals("WeaponType")) {
                    this.weaponType = EnumWeaponType.valueOf(split[1].toUpperCase());
                } else if (split[0].equals("HasLight")) {
                    this.hasLight = Boolean.parseBoolean(split[1].toLowerCase());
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
                } else if (split[0].equals("MaxLockOnAngle")) {
                    this.maxLockOnAngle = Float.parseFloat(split[1]);
                } else if (split[0].equals("LockOnForce") || split[0].equals("TurningForce")) {
                    this.lockOnForce = Float.parseFloat(split[1]);
                } else if (split[0].equals("MaxDegreeOfLockOnMissile")) {
                    this.maxDegreeOfMissile = Integer.parseInt(split[1]);
                } else if (split[0].equals("TickStartHoming")) {
                    this.tickStartHoming = Integer.parseInt(split[1]);
                } else if (split[0].equals("ProportionalNavigation")) {
                    this.proportionalNavigation = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ProNavGain")) {
                    this.proNavGain = BulletType.readProNavValue(split[1], 10.0f);
                } else if (split[0].equals("ProNavMaxTurnRate")) {
                    this.proNavMaxTurnRate = BulletType.readProNavValue(split[1], 90.0f);
                } else if (split[0].equals("ProNavTerminalRange")) {
                    this.proNavTerminalRange = BulletType.readProNavValue(split[1], Float.MAX_VALUE);
                } else if (split[0].equals("ProNavTerminalGain")) {
                    this.proNavTerminalGain = BulletType.readProNavValue(split[1], 10.0f);
                } else if (split[0].equals("ProNavDebugTrail")) {
                    this.proNavDebugTrail = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ProNavDebugTrailLength")) {
                    this.proNavDebugTrailLength = BulletType.readProNavInteger(split[1], 2, 512);
                } else if (split[0].equals("ProNavDebugTrailLifetime")) {
                    this.proNavDebugTrailLifetime = BulletType.readProNavInteger(split[1], 1, 1200);
                } else if (split[0].equals("EnableSACLOS")) {
                    this.enableSACLOS = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MaxDegreeOFSACLOS")) {
                    this.maxDegreeOfSACLOS = Integer.parseInt(split[1]);
                } else if (split[0].equals("MaxRangeOfMissile")) {
                    this.maxRangeOfMissile = Integer.parseInt(split[1]);
                } else if (split[0].equals("CanSpotEntityDriveable")) {
                    this.canSpotEntityDriveable = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("ShootForSettingPos")) {
                    this.shootForSettingPos = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("ShootForSettingPosHeight")) {
                    this.shootForSettingPosHeight = Integer.parseInt(split[1]);
                } else if (split[0].equals("IsDoTopAttack")) {
                    this.isDoTopAttack = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equalsIgnoreCase("FlyOverTopAttack")) {
                    this.flyOverTopAttack = Boolean.parseBoolean(split[1]);
                } else if (split[0].equalsIgnoreCase("FlyOverTopAttackAcquireRange")) {
                    this.flyOverTopAttackAcquireRange = Math.max(4.0f, Float.parseFloat(split[1]));
                } else if (split[0].equalsIgnoreCase("FlyOverTopAttackCorridor")) {
                    this.flyOverTopAttackCorridor = Math.max(0.25f, Float.parseFloat(split[1]));
                } else if (split[0].equalsIgnoreCase("FlyOverTopAttackClearance")) {
                    this.flyOverTopAttackClearance = Math.max(0.25f, Float.parseFloat(split[1]));
                } else if (split[0].equalsIgnoreCase("FlyOverTopAttackDetonationWindow")) {
                    this.flyOverTopAttackDetonationWindow = Math.max(0.25f, Float.parseFloat(split[1]));
                } else if (split[0].equalsIgnoreCase("FlyOverTopAttackTurnRate")) {
                    this.flyOverTopAttackTurnRate = BulletType.clamp(Float.parseFloat(split[1]), 0.01f, 1.0f);
                } else if (split[0].equals("PotionEffect")) {
                    this.hitEffects.add(BulletType.getPotionEffect(split));
                } else if (split[0].equals("ManualGuidance")) {
                    this.manualGuidance = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equalsIgnoreCase("BypassPassiveAPS") || split[0].equalsIgnoreCase("PassiveAPSECCM")) {
                    this.bypassPassiveAPS = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("HasLine")) {
                    this.hasLine = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("LockOnFuse")) {
                    this.lockOnFuse = Integer.parseInt(split[1]);
                } else if (split[0].equals("MaxRange")) {
                    this.maxRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("BlockHitFXScale")) {
                    this.blockHitFXScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("MissileTwirl") || split[0].equals("ATGMTwirl")) {
                    this.missileTwirl = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("MissileTwirlSpeed") || split[0].equals("ATGMTwirlSpeed")) {
                    this.missileTwirlSpeed = Float.parseFloat(split[1]);
                } else if (split[0].equals("MissileTwirlWobble") || split[0].equals("ATGMTwirlWobble")) {
                    this.missileTwirlWobble = Float.parseFloat(split[1]);
                } else if (split[0].equals("MissileGroundSkimTolerance") || split[0].equals("ATGMGroundSkimTolerance")) {
                    this.missileGroundSkimTolerance = Float.parseFloat(split[1]);
                } else if (split[0].equals("SwordEnergy")) {
                    this.swordEnergy = Boolean.parseBoolean(split[1].toLowerCase());
                    this.penetratingPower = 9000.0f;
                    this.tickStartHoming = 1;
                    this.lockOnForce = 300.0f;
                    this.maxLockOnAngle = 90.0f;
                    this.lockOnToPlayers = true;
                    this.lockOnToLivings = true;
                    this.seekerRange = 3.0f;
                    this.barelypenPenalty = 0.5f;
                    this.nonpenPenalty = 0.25f;
                } else if (split[0].equals("nonpenPenalty") || split[0].equals("NonPenPenalty")) {
                    this.nonpenPenalty = Float.parseFloat(split[1]);
                } else if (split[0].equals("barelypenPenalty") || split[0].equals("BarelyPenPenalty")) {
                    this.barelypenPenalty = Float.parseFloat(split[1]);
                }
            }
            catch (Exception e) {
                System.out.println("Reading bullet file failed.");
                if (!FlansMod.printStackTrace) break block400;
                e.printStackTrace();
            }
        }
    }

    private static float readProNavValue(String value, float maximum) {
        float parsed = Float.parseFloat(value);
        if (Float.isNaN(parsed) || Float.isInfinite(parsed)) {
            throw new IllegalArgumentException("Pro-Nav settings must be finite: " + value);
        }
        return Math.max(0.0f, Math.min(maximum, parsed));
    }

    private static int readProNavInteger(String value, int minimum, int maximum) {
        int parsed = Integer.parseInt(value);
        return Math.max(minimum, Math.min(maximum, parsed));
    }

    public boolean usesProportionalNavigation() {
        return this.proportionalNavigation && this.weaponType == EnumWeaponType.MISSILE && !this.manualGuidance && !this.enableSACLOS && !this.trueManual && !this.TVguided && !this.TPVdrone && !this.rotorcraftDroneFlight && !this.isDoTopAttack && !this.flyOverTopAttack && !this.shootForSettingPos && !this.torpedo && !this.modernTorpedo;
    }

    public static BulletType getBullet(String s) {
        for (BulletType bullet : bullets) {
            if (!bullet.shortName.equals(s)) continue;
            return bullet;
        }
        return null;
    }

    public static BulletType getBullet(Item item) {
        for (BulletType bullet : bullets) {
            if (bullet.item != item) continue;
            return bullet;
        }
        return null;
    }

    public int getAmmoModelTypeForGun(String gunShortName) {
        Integer i = this.ammoModelTypeByGun.get(gunShortName);
        return i == null ? 1 : i;
    }

    public boolean shouldUseAlternateModel(int itemDamage) {
        if (!this.hasAlternateModel || this.alternateBulletLoad <= 1) {
            return false;
        }
        return (itemDamage + 1) % this.alternateBulletLoad == 0;
    }

    public float getMovementSpeedMultiplierForGun(String gunShortName) {
        Float f = this.movementSpeedMultiplierByGun.get(gunShortName);
        return f == null ? 1.0f : f.floatValue();
    }

    public float getSwitchDelayMultiplierForGun(String gunShortName) {
        Float f = this.switchDelayMultiplierByGun.get(gunShortName);
        return f == null ? 1.0f : f.floatValue();
    }

    public float getAimTimeMultiplierForGun(String gunShortName) {
        Float f = this.aimTimeMultiplierByGun.get(gunShortName);
        return f == null ? 1.0f : f.floatValue();
    }

    @Override
    public void reloadModel() {
        this.model = FlansMod.proxy.loadModel(this.modelString, this.shortName, ModelBase.class);
        if (this.alternateModelString != null) {
            this.alternateModel = FlansMod.proxy.loadModel(this.alternateModelString, this.shortName, ModelBase.class);
        }
    }
}

