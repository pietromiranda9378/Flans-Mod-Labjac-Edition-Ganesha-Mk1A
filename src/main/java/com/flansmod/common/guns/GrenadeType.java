/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.potion.PotionEffect
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.types.TypeFile;
import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import net.minecraft.potion.PotionEffect;

public class GrenadeType
extends ShootableType {
    public static ArrayList<GrenadeType> grenades = new ArrayList();
    public int meleeDamage = 1;
    public int throwDelay = 0;
    public String throwSound = "";
    public String dropItemOnThrow = null;
    public boolean canThrow = true;
    public boolean holdToThrow = false;
    public float overhandThrowSpeedMultiplier = 1.0f;
    public float underhandThrowSpeedMultiplier = 0.45f;
    public float grenadeGroundFriction = 1.0f;
    public float grenadeAirDrag = 1.0f;
    public float grenadeStopSpeed = 0.03f;
    public boolean HEAT = false;
    public float armorPen = 2.0f;
    public float penetratingPower = 1.0f;
    public float bounciness = 0.9f;
    public boolean penetratesEntities = false;
    public boolean penetratesBlocks = false;
    public boolean randomDirection = false;
    public String bounceSound;
    public int bounceSoundRange = 5;
    public boolean sticky = false;
    public boolean stickToThrower = false;
    public boolean WingGore = false;
    public boolean TailGore = false;
    public boolean EngineGore = false;
    public boolean BulletProof = false;
    public boolean stickToEntity = false;
    public boolean stickToDriveable = false;
    public boolean stickToEntityAfter = false;
    public boolean allowStickSound = false;
    public int stickSoundRange = 10;
    public String stickSound;
    public boolean flashBang = false;
    public boolean pumpkinRaid = false;
    public int flashTime = 200;
    public int flashRange = 8;
    public boolean flashSoundEnable = false;
    public int flashSoundRange = 16;
    public String flashSound;
    public boolean flashDamageEnable = false;
    public float flashDamage;
    public boolean flashEffects = false;
    public int flashEffectsID;
    public int flashEffectsDuration;
    public int flashEffectsLevel;
    public boolean motionSensor = false;
    public float motionSensorRange = 5.0f;
    public float motionSoundRange = 20.0f;
    public String motionSound;
    public int motionTime = 20;
    public float livingProximityTrigger = -1.0f;
    public float driveableProximityTrigger = -1.0f;
    public boolean detonateWhenShot = false;
    public boolean remote = false;
    public float damageToTriggerer = 0.0f;
    public int primeDelay = 0;
    public int explodeParticles = 0;
    public String explodeParticleType = "largesmoke";
    public boolean spinWhenThrown = true;
    public int smokeTime = 0;
    public String smokeParticleType = "explode";
    public ArrayList<PotionEffect> smokeEffects = new ArrayList();
    public float smokeRadius = 5.0f;
    public String vehicleReference = null;
    public boolean isDeployableBag = false;
    public int numUses = 1;
    public float healAmount = 0.0f;
    public ArrayList<PotionEffect> potionEffects = new ArrayList();
    public int numClips = 0;
    public boolean smokerino = false;
    public boolean angel = false;
    public float angelDamage;
    public float angelSpeed;

    public GrenadeType(TypeFile file) {
        super(file);
        grenades.add(this);
    }

    @Override
    protected void preRead(TypeFile file) {
        super.preRead(file);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        super.read(split, file);
        try {
            if (split[0].equals("MeleeDamage")) {
                this.meleeDamage = Integer.parseInt(split[1]);
            } else if (split[0].equals("HEAT")) {
                this.HEAT = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("ArmorPen") || split[0].equals("armorPen")) {
                this.armorPen = Float.parseFloat(split[1]);
            } else if (split[0].equals("PenetratingPower") || split[0].equals("penetratingPower")) {
                this.penetratingPower = Float.parseFloat(split[1]);
            } else if (split[0].equals("smokerino")) {
                this.smokerino = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("ThrowDelay")) {
                this.throwDelay = Integer.parseInt(split[1]);
            } else if (split[0].equals("ThrowSound")) {
                this.throwSound = split[1];
            } else if (split[0].equals("DropItemOnThrow")) {
                this.dropItemOnThrow = split[1];
            } else if (split[0].equals("CanThrow")) {
                this.canThrow = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("HoldToThrow")) {
                this.holdToThrow = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("OverhandThrowSpeedMultiplier")) {
                this.overhandThrowSpeedMultiplier = Float.parseFloat(split[1]);
            } else if (split[0].equals("UnderhandThrowSpeedMultiplier")) {
                this.underhandThrowSpeedMultiplier = Float.parseFloat(split[1]);
            } else if (split[0].equals("GrenadeGroundFriction")) {
                this.grenadeGroundFriction = Float.parseFloat(split[1]);
            } else if (split[0].equals("GrenadeAirDrag")) {
                this.grenadeAirDrag = Float.parseFloat(split[1]);
            } else if (split[0].equals("GrenadeStopSpeed")) {
                this.grenadeStopSpeed = Float.parseFloat(split[1]);
            } else if (split[0].equals("DetonateOnImpact") || split[0].equals("ExplodeOnImpact")) {
                this.explodeOnImpact = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("Bounciness")) {
                this.bounciness = Float.parseFloat(split[1]);
            } else if (split[0].equals("PenetratesEntities")) {
                this.penetratesEntities = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("PenetratesBlocks")) {
                this.penetratesBlocks = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("RandomDirection")) {
                this.randomDirection = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("vehicleReference")) {
                this.vehicleReference = split[1];
            } else if (split[0].equals("WingGore")) {
                this.WingGore = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("TailGore")) {
                this.TailGore = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("EngineGore")) {
                this.EngineGore = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("BulletProof")) {
                this.BulletProof = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("PumpkinRaid")) {
                this.pumpkinRaid = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("BounceSound")) {
                this.bounceSound = split[1];
            } else if (split[0].equals("BounceSoundRange")) {
                this.bounceSoundRange = Integer.parseInt(split[1]);
            } else if (split[0].equals("Sticky")) {
                this.sticky = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("LivingProximityTrigger")) {
                this.livingProximityTrigger = Float.parseFloat(split[1]);
            } else if (split[0].equals("VehicleProximityTrigger")) {
                this.driveableProximityTrigger = Float.parseFloat(split[1]);
            } else if (split[0].equals("DamageToTriggerer")) {
                this.damageToTriggerer = Float.parseFloat(split[1]);
            } else if (split[0].equals("DetonateWhenShot")) {
                this.detonateWhenShot = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("PrimeDelay") || split[0].equals("TriggerDelay")) {
                this.primeDelay = Integer.parseInt(split[1]);
            } else if (split[0].equals("StickToThrower")) {
                this.stickToThrower = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("StickToEntity")) {
                this.stickToEntity = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("StickToDriveable")) {
                this.stickToDriveable = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("StickToEntityAfter")) {
                this.stickToEntityAfter = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("AllowStickSound")) {
                this.allowStickSound = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("StickSoundRange")) {
                this.stickSoundRange = Integer.parseInt(split[1]);
            } else if (split[0].equals("StickSound")) {
                this.stickSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "sound", split[1]);
            } else if (split[0].equals("NumExplodeParticles")) {
                this.explodeParticles = Integer.parseInt(split[1]);
            } else if (split[0].equals("ExplodeParticles")) {
                this.explodeParticleType = split[1];
            } else if (split[0].equals("SmokeTime")) {
                this.smokeTime = Integer.parseInt(split[1]);
            } else if (split[0].equals("SmokeParticles")) {
                this.smokeParticleType = split[1];
            } else if (split[0].equals("SmokeEffect")) {
                this.smokeEffects.add(GrenadeType.getPotionEffect(split));
            } else if (split[0].equals("SmokeRadius")) {
                this.smokeRadius = Float.parseFloat(split[1]);
            } else if (split[0].equals("SpinWhenThrown")) {
                this.spinWhenThrown = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("Remote")) {
                this.remote = Boolean.parseBoolean(split[1].toLowerCase());
            } else if (split[0].equals("FlashBang")) {
                this.flashBang = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("FlashTime")) {
                this.flashTime = Integer.parseInt(split[1]);
            } else if (split[0].equals("FlashRange")) {
                this.flashRange = Integer.parseInt(split[1]);
            } else if (split[0].equals("FlashSoundEnable")) {
                this.flashSoundEnable = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("FlashSoundRange")) {
                this.flashSoundRange = Integer.parseInt(split[1]);
            } else if (split[0].equals("FlashSound")) {
                this.flashSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "sound", split[1]);
            } else if (split[0].equals("FlashDamageEnable")) {
                this.flashDamageEnable = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("FlashDamage")) {
                this.flashDamage = Float.parseFloat(split[1]);
            } else if (split[0].equals("FlashEffects")) {
                this.flashEffects = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("FlashEffectsID")) {
                this.flashEffectsID = Integer.parseInt(split[1]);
            } else if (split[0].equals("FlashEffectsDuration")) {
                this.flashEffectsDuration = Integer.parseInt(split[1]);
            } else if (split[0].equals("FlashEffectsLevel")) {
                this.flashEffectsLevel = Integer.parseInt(split[1]);
            } else if (split[0].equals("MotionSensor")) {
                this.motionSensor = Boolean.parseBoolean(split[1]);
            } else if (split[0].equals("MotionSensorRange")) {
                this.motionSensorRange = Float.parseFloat(split[1]);
            } else if (split[0].equals("MotionSoundRange")) {
                this.motionSoundRange = Float.parseFloat(split[1]);
            } else if (split[0].equals("MotionSound")) {
                this.motionSound = split[1];
                FlansMod.proxy.loadSound(this.contentPack, "sound", split[1]);
            } else if (split[0].equals("MotionTime")) {
                this.motionTime = Integer.parseInt(split[1]);
            } else if (split[0].equals("DeployableBag")) {
                this.isDeployableBag = true;
            } else if (split[0].equals("NumUses")) {
                this.numUses = Integer.parseInt(split[1]);
            } else if (split[0].equals("HealAmount")) {
                this.healAmount = Float.parseFloat(split[1]);
            } else if (split[0].equals("AddPotionEffect") || split[0].equals("PotionEffect")) {
                this.potionEffects.add(GrenadeType.getPotionEffect(split));
            } else if (split[0].equals("NumClips")) {
                this.numClips = Integer.parseInt(split[1]);
            }
        }
        catch (Exception e) {
            System.out.println("Reading grenade file failed.");
            e.printStackTrace();
        }
    }

    public static GrenadeType getGrenade(String s) {
        for (GrenadeType grenade : grenades) {
            if (!grenade.shortName.equals(s)) continue;
            return grenade;
        }
        return null;
    }

    @Override
    public void reloadModel() {
        this.model = FlansMod.proxy.loadModel(this.modelString, this.shortName, ModelBase.class);
    }
}

