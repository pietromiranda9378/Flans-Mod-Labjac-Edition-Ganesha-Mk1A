/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 */
package com.flansmod.common.guns;

import com.flansmod.client.model.ModelCasing;
import com.flansmod.client.model.ModelFlash;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.model.ModelMG;
import com.flansmod.client.model.ModelMuzzleSmoke;
import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.EnumSecondaryFunction;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGrenade;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.paintjob.PaintableType;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.types.TypeFile;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import net.minecraft.client.model.ModelBase;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public class GunType
extends PaintableType
implements IScope {
    public static final Random rand = new Random();
    private static final int DEFAULT_SHOOT_DELAY = 2;
    public List<ShootableType> ammo = new ArrayList<ShootableType>();
    public boolean canForceReload = true;
    public boolean canBlock = false;
    public boolean matchlock = false;
    public boolean RepeatingGun = false;
    public boolean OldGun = false;
    public boolean Heavy = false;
    public boolean Bow = false;
    public boolean shootMelee = false;
    public boolean spear = false;
    public int drawTime = 30;
    public float tier = -10.0f;
    public float expValue = 50.0f;
    public float repairCost = 1488.0f;
    public String actionSound;
    public String actionEndSound;
    public String equipSound;
    public int reloadTime;
    public int tacticalReloadTime = -1;
    public int stagedReloadTime = -1;
    public float recoilPitch = 0.0f;
    public float recoilYaw = 0.0f;
    public float cameraRecoil = 0.0f;
    public float rndRecoilPitchRange = 1.0f;
    public float rndRecoilYawRange = 1.0f;
    public float decreaseRecoilPitch = 1.0f;
    public float decreaseRecoilYaw = 1.0f;
    public float bulletSpread;
    public float sneakSpreadMultiplier = 0.63f;
    public float sprintSpreadMultiplier = 1.75f;
    public boolean allowSpreadByBullet = false;
    public float damage = 0.0f;
    public float meleeDamage = 1.0f;
    public float bulletSpeed = 5.0f;
    public int numBullets = 1;
    public boolean allowNumBulletsByBulletType = false;
    public float shootDelay = 0.0f;
    public float roundsPerMin = 0.0f;
    public int numPrimaryAmmoItems = 1;
    public EnumFireMode mode = EnumFireMode.FULLAUTO;
    public EnumFireMode[] submode = new EnumFireMode[]{EnumFireMode.FULLAUTO};
    public EnumFireMode defaultmode = this.mode;
    public int numBurstRounds = 3;
    public int minigunStartSpeed = 15;
    public boolean canShootUnderwater = true;
    public float knockback = 0.0f;
    public EnumSecondaryFunction secondaryFunction = EnumSecondaryFunction.ADS_ZOOM;
    public EnumSecondaryFunction secondaryFunctionWhenShoot = null;
    public boolean oneHanded = false;
    public int labigunLimit = 0;
    public boolean labigunDelay = false;
    public boolean consumeGunUponUse = false;
    public boolean showCrosshair = true;
    public String dropItemOnShoot = null;
    public int meleeTime = 1;
    public int hipFireWhileSprinting = 2;
    public float switchDelay = 20.0f;
    private boolean hasVariableZoom = false;
    private float minZoom = 1.0f;
    private float maxZoom = 4.0f;
    private float zoomAugment = 1.0f;
    public ArrayList<Vector3f> meleePath = new ArrayList();
    public ArrayList<Vector3f> meleePathAngles = new ArrayList();
    public ArrayList<Vector3f> meleeDamagePoints = new ArrayList();
    public boolean hasScreenShake = true;
    public boolean screenShakeUsesSustainedRecoil = true;
    public float screenShakeIntensity = 1.0f;
    public boolean screenShakeCameraKick = true;
    public int meleeLeftTime = 1;
    public float swordArmorPen = 10.0f;
    public float Xoffset = 0.0f;
    public float Yoffset = 0.0f;
    public float Zoffset = 0.0f;
    public ArrayList<Vector3f> meleeLeftPath = new ArrayList();
    public ArrayList<Vector3f> meleeLeftPathAngles = new ArrayList();
    public ArrayList<Vector3f> meleeLeftDamagePoints = new ArrayList();
    public boolean meleeLeft = false;
    public int meleeRightTime = 1;
    public ArrayList<Vector3f> meleeRightPath = new ArrayList();
    public ArrayList<Vector3f> meleeRightPathAngles = new ArrayList();
    public ArrayList<Vector3f> meleeRightDamagePoints = new ArrayList();
    public boolean meleeRight = false;
    public String bulletInsert = "defaultshellinsert";
    public int meleeDownTime = 1;
    public ArrayList<Vector3f> meleeDownPath = new ArrayList();
    public ArrayList<Vector3f> meleeDownPathAngles = new ArrayList();
    public ArrayList<Vector3f> meleeDownDamagePoints = new ArrayList();
    public boolean meleeDown = false;
    public boolean usableByPlayers = true;
    public boolean usableByMechas = true;
    public EnumAction itemUseAction = EnumAction.bow;
    public int canLockOnAngle = 5;
    public int lockOnSoundTime = 0;
    public String lockOnSound = "";
    public int maxRangeLockOn = 80;
    public boolean canSetPosition = false;
    public boolean lance = false;
    public boolean lockOnToPlanes = false;
    public boolean lockOnToVehicles = false;
    public boolean lockOnToMechas = false;
    public boolean lockOnToPlayers = false;
    public boolean lockOnToLivings = false;
    public boolean showAttachments = true;
    public boolean showDamage = false;
    public boolean showRecoil = false;
    public boolean showSpread = false;
    public boolean showReloadTime = false;
    public boolean shield = false;
    public Vector3f shieldOrigin;
    public Vector3f shieldDimensions;
    public float shieldDamageAbsorption = 0.1f;
    public String shootSound;
    public String distantShootSound;
    public String lastShootSound;
    public String suppressedShootSound;
    public int shootSoundLength;
    public boolean distortSound = true;
    public String reloadSound;
    public String reloadSoundOnEmpty;
    public String clickSoundOnEmpty;
    public int idleSoundRange = 50;
    public int meleeSoundRange = 50;
    public int reloadSoundRange = 50;
    public int gunSoundRange = 50;
    public int distantSoundRange = 200;
    public boolean useLoopingSounds = false;
    public String warmupSound;
    public int warmupSoundLength = 20;
    public String loopedSound;
    public int loopedSoundLength = 20;
    public String cooldownSound;
    public String meleeSound;
    public String meleeHitSound;
    public String ShieldHitSound;
    public String idleSound;
    public int idleSoundLength;
    public boolean deployable = false;
    @SideOnly(value=Side.CLIENT)
    public ModelMG deployableModel;
    public String deployableTexture;
    public float standBackDist = 1.5f;
    public float topViewLimit = -60.0f;
    public float bottomViewLimit = 30.0f;
    public float sideViewLimit = 45.0f;
    public float pivotHeight = 0.375f;
    public String defaultScopeTexture;
    public boolean hasScopeOverlay = false;
    public float zoomLevel = 1.0f;
    public float FOVFactor = 1.0f;
    public boolean allowNightVision = false;
    public boolean hasThermalVision = false;
    public boolean pictureInPicture = false;
    public float pictureInPictureX;
    public float pictureInPictureY;
    public float pictureInPictureZ;
    public float pictureInPictureRadius;
    public String pictureInPictureReticle;
    public float pictureInPictureReticleScale = 1.0f;
    @SideOnly(value=Side.CLIENT)
    public ModelGun model;
    private boolean hasAnimationShakeDistanceOverride;
    private float animationShakeDistanceOverride;
    private boolean hasAnimationRecoilAmountOverride;
    private float animationRecoilAmountOverride;
    public float modelScale = 1.0f;
    public float ironSightOffsetX = 0.0f;
    public float ironSightOffsetY = 0.0f;
    public float ironSightOffsetZ = 0.0f;
    public float ironSightPitch = 0.0f;
    private HashMap<String, ScopeAlignment> scopeAlignments = new HashMap();
    public ModelCasing casingModel;
    public ModelFlash flashModel;
    public String casingTexture;
    public String flashTexture;
    public String hitTexture;
    public ModelMuzzleSmoke muzzleSmokeModel;
    public String muzzleSmokeTexture;
    public ModelMuzzleSmoke chamberSmokeModel;
    public String chamberSmokeTexture;
    public boolean allowAllAttachments = false;
    public ArrayList<AttachmentType> allowedAttachments = new ArrayList();
    public boolean allowBarrelAttachments = false;
    public boolean allowScopeAttachments = false;
    public boolean allowStockAttachments = false;
    public boolean allowGripAttachments = false;
    public boolean allowGadgetAttachments = false;
    public boolean allowSlideAttachments = false;
    public boolean allowPumpAttachments = false;
    public boolean allowAccessoryAttachments = false;
    public int numGenericAttachmentSlots = 0;
    public static HashMap<String, GunType> guns = new HashMap();
    public static ArrayList<GunType> gunList = new ArrayList();
    public float moveSpeedModifier = 1.0f;
    public float knockbackModifier = 0.0f;
    private float defaultSpread = 0.0f;
    public boolean sidearm = false;
    public int blockTime = 100;
    public float dillZoomModifier = 1.0f;
    public float dillElevator = 1.0f;
    public float recoilElevator = 0.0f;
    public float sustainedelevator = 0.25f;
    public float firstShotRecoil = 0.1f;
    public float sustainedRecoilPitch = 1.0f;
    public float sustainedRecoilYaw = 1.0f;
    public GunRecoil recoil = new GunRecoil();
    public boolean useFancyRecoil = false;
    public float muzzleOffset = 5.0f;
    public String muzzleParticle = "smallSmoke";
    public int muzzleParticleCount = 7;
    public boolean muzzleParticleHave = false;
    public float adsSpreadModifier = 0.2f;
    public boolean useGLTFAnimation = false;
    public boolean useRightArmGLTFAnimation = false;
    public boolean useLeftArmGLTFAnimation = false;
    public String gLTFAnimationPath = "";
    public String gLTFAnimation = "";
    public String tacticalReloadGLTFAnimation = "";
    public boolean useTacticalReloadAnimation = false;
    public boolean useLoopReloadAnimation = false;
    public String shootAnimation;
    public String aimingShootAnimation;
    public String startAnimation;
    public String loopAnimation;
    public String endAnimation;
    public String actionAnimation;
    public String switchAnimation;
    public String secondarySwitchAnimation;
    public float secondarySwitchTime;
    public String secondaryUnSwitchAnimation;
    public float secondaryUnSwitchTime;
    public String secondaryReloadAnimation;
    private float aimTimeConstant = 0.635f;
    public float runPosTime = 6.0f;
    public float runCrouchTime = 4.0f;
    public float restTime = 12.0f;
    public float unrestTime = 6.0f;

    public GunType(TypeFile file) {
        super(file);
    }

    @Override
    public void preRead(TypeFile file) {
        super.preRead(file);
    }

    @Override
    public void postRead(TypeFile file) {
        super.postRead(file);
        gunList.add(this);
        guns.put(this.shortName, this);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        block414: {
            super.read(split, file);
            try {
                if (split[0].equals("Damage")) {
                    this.damage = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("MeleeDamaged")) {
                    this.meleeDamage = Float.parseFloat(split[1]);
                    if (this.meleeDamage > 0.5f) {
                        this.secondaryFunction = EnumSecondaryFunction.MELEE;
                    }
                    break block414;
                }
                if (split[0].equals("dillZoomModifier")) {
                    this.dillZoomModifier = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("dillElevator")) {
                    this.dillElevator = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("muzzleParticleHave")) {
                    this.muzzleParticleHave = Boolean.parseBoolean(split[1].toLowerCase());
                    break block414;
                }
                if (split[0].equals("muzzleOffset")) {
                    this.muzzleOffset = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("muzzleParticleCount")) {
                    this.muzzleParticleCount = Integer.parseInt(split[1]);
                    break block414;
                }
                if (split[0].equals("muzzleParticle")) {
                    this.muzzleParticle = split[1];
                    break block414;
                }
                if (split[0].equals("Xoffset")) {
                    this.Xoffset = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("Yoffset")) {
                    this.Yoffset = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("Zoffset")) {
                    this.Zoffset = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("adsSpreadModifier")) {
                    this.adsSpreadModifier = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("recoilElevator")) {
                    this.recoilElevator = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("sustainedelevator")) {
                    this.sustainedelevator = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("firstShotRecoil")) {
                    this.firstShotRecoil = Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("sustainedRecoilPitch")) {
                    this.sustainedRecoilPitch = 0.3f * Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("sustainedRecoilYaw")) {
                    this.sustainedRecoilYaw = 0.3f * Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("CanForceReload")) {
                    this.canForceReload = Boolean.parseBoolean(split[1].toLowerCase());
                    break block414;
                }
                if (split[0].equals("ReloadTime")) {
                    this.reloadTime = Integer.parseInt(split[1]);
                    break block414;
                }
                if (split[0].equals("Recoil")) {
                    this.recoilPitch = 0.3f * Float.parseFloat(split[1]);
                    break block414;
                }
                if (split[0].equals("FancyRecoil")) {
                    try {
                        if (split.length > 1) {
                            this.cameraRecoil = Float.parseFloat(split[1]);
                            this.recoil.read(split);
                            this.useFancyRecoil = true;
                        }
                        break block414;
                    }
                    catch (Exception e) {
                        this.useFancyRecoil = false;
                        FlansMod.log("Failed to read fancy recoil for " + this.shortName);
                        e.printStackTrace();
                    }
                    break block414;
                }
                if (split[0].equals("RecoilYaw")) {
                    this.recoilYaw = 0.3f * Float.parseFloat(split[1]);
                } else if (split[0].equals("RandomRecoilRange")) {
                    this.rndRecoilPitchRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("RandomRecoilYawRange")) {
                    this.rndRecoilYawRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("DecreaseRecoil")) {
                    this.decreaseRecoilPitch = Float.parseFloat(split[1]);
                } else if (split[0].equals("DecreaseRecoilYaw")) {
                    this.decreaseRecoilYaw = Float.parseFloat(split[1]);
                } else if (split[0].equals("Knockback")) {
                    this.knockback = Float.parseFloat(split[1]);
                } else if (split[0].equals("SwitchDelay")) {
                    this.switchDelay = Float.parseFloat(split[1]);
                } else if (split[0].equals("Accuracy") || split[0].equals("Spread")) {
                    this.defaultSpread = this.bulletSpread = Float.parseFloat(split[1]);
                } else if (split[0].equals("SneakSpreadModifier")) {
                    this.sneakSpreadMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("SprintSpreadModifier")) {
                    this.sprintSpreadMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("NumBullets")) {
                    this.numBullets = Integer.parseInt(split[1]);
                } else if (split[0].equals("AllowNumBulletsByBulletType")) {
                    this.allowNumBulletsByBulletType = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("AllowSpreadByBullet")) {
                    this.allowSpreadByBullet = Boolean.parseBoolean(split[1]);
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
                } else if (split[0].equals("AimTimeConstant")) {
                    this.aimTimeConstant = Float.parseFloat(split[1]);
                } else if (split[0].equals("RunPosTime")) {
                    this.runPosTime = Float.parseFloat(split[1]);
                } else if (split[0].equals("RunCrouchTime")) {
                    this.runCrouchTime = Float.parseFloat(split[1]);
                } else if (split[0].equals("sidearm")) {
                    this.sidearm = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("ConsumeGunOnUse")) {
                    this.consumeGunUponUse = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShowCrosshair")) {
                    this.showCrosshair = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("DropItemOnShoot")) {
                    this.dropItemOnShoot = split[1];
                } else if (split[0].equals("NumBurstRounds")) {
                    this.numBurstRounds = Integer.parseInt(split[1]);
                } else if (split[0].equals("MinigunStartSpeed")) {
                    this.minigunStartSpeed = Integer.parseInt(split[1]);
                } else if (split[0].equals("ItemUseAction")) {
                    this.itemUseAction = EnumAction.valueOf((String)split[1].toLowerCase());
                } else if (split[0].equals("HipFireWhileSprinting")) {
                    this.hipFireWhileSprinting = Boolean.parseBoolean(split[1].toLowerCase()) ? 1 : 2;
                } else if (split[0].equals("MaxRangeLockOn")) {
                    this.maxRangeLockOn = Integer.parseInt(split[1]);
                } else if (split[0].equals("ShowAttachments")) {
                    this.showAttachments = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShowDamage")) {
                    this.showDamage = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShowRecoil")) {
                    this.showRecoil = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShowAccuracy")) {
                    this.showSpread = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ShowReloadTime")) {
                    this.showReloadTime = Boolean.parseBoolean(split[1]);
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
                } else if (split[0].equals("ShootDelay")) {
                    this.shootDelay = Float.parseFloat(split[1]);
                } else if (split[0].equals("RoundsPerMin") || split[0].equals("RPM")) {
                    this.roundsPerMin = Float.parseFloat(split[1]);
                } else if (split[0].equals("SoundLength")) {
                    this.shootSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("DistortSound")) {
                    this.distortSound = split[1].equals("True");
                } else if (split[0].equals("IdleSoundRange")) {
                    this.idleSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("MeleeSoundRange")) {
                    this.meleeSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("ReloadSoundRange")) {
                    this.reloadSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("GunSoundRange")) {
                    this.gunSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("distantSoundRange") || split[0].equals("DistantSoundRange")) {
                    this.distantSoundRange = Integer.parseInt(split[1]);
                } else if (split[0].equals("ShootSound")) {
                    this.shootSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("distantShootSound") || split[0].equals("DistantShootSound")) {
                    this.distantShootSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("BulletInsertSound")) {
                    this.bulletInsert = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("ActionSound")) {
                    this.actionSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("ActionEndSound")) {
                    this.actionEndSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("EquipSound")) {
                    this.equipSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("LastShootSound")) {
                    this.lastShootSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("SuppressedShootSound")) {
                    this.suppressedShootSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("ReloadSound")) {
                    this.reloadSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("EmptyReloadSound")) {
                    this.reloadSoundOnEmpty = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("EmptyClickSound")) {
                    this.clickSoundOnEmpty = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("IdleSound")) {
                    this.idleSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("IdleSoundLength")) {
                    this.idleSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("MeleeSound")) {
                    this.meleeSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("MeleeHitSound")) {
                    this.meleeHitSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("ShieldHitSound")) {
                    this.ShieldHitSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("WarmupSound")) {
                    this.warmupSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("WarmupSoundLength")) {
                    this.warmupSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("LoopedSound") || split[0].equals("SpinSound")) {
                    this.loopedSound = split[1];
                    this.useLoopingSounds = true;
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("LoopedSoundLength") || split[0].equals("SpinSoundLength")) {
                    this.loopedSoundLength = Integer.parseInt(split[1]);
                } else if (split[0].equals("CooldownSound")) {
                    this.cooldownSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("LockOnSound")) {
                    this.lockOnSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("Mode")) {
                    this.defaultmode = this.mode = EnumFireMode.getFireMode(split[1]);
                    this.submode = new EnumFireMode[split.length - 1];
                    for (int i = 0; i < this.submode.length; ++i) {
                        this.submode[i] = EnumFireMode.getFireMode(split[1 + i]);
                    }
                } else if (split[0].equals("Scope")) {
                    this.hasScopeOverlay = true;
                    if (split[1].equals("None")) {
                        this.hasScopeOverlay = false;
                    } else {
                        this.defaultScopeTexture = split[1];
                    }
                } else if (split[0].equals("AllowNightVision")) {
                    this.allowNightVision = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("HasThermalVision") || split[0].equals("HasThermal")) {
                    this.hasThermalVision = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("PictureInPicture")) {
                    this.pictureInPicture = true;
                    this.pictureInPictureX = Float.parseFloat(split[1]);
                    this.pictureInPictureY = Float.parseFloat(split[2]);
                    this.pictureInPictureZ = Float.parseFloat(split[3]);
                    this.pictureInPictureRadius = Float.parseFloat(split[4]);
                } else if (split[0].equals("PictureInPictureReticle")) {
                    this.pictureInPictureReticle = split[1];
                } else if (split[0].equals("PictureInPictureReticleScale")) {
                    this.pictureInPictureReticleScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("HasVariableZoom")) {
                    this.hasVariableZoom = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MinZoom")) {
                    this.minZoom = Float.parseFloat(split[1]);
                } else if (split[0].equals("MaxZoom")) {
                    this.maxZoom = Float.parseFloat(split[1]);
                    if (this.maxZoom > 1.0f) {
                        this.secondaryFunction = EnumSecondaryFunction.ZOOM;
                    }
                } else if (split[0].equals("ZoomAugment")) {
                    this.zoomAugment = Float.parseFloat(split[1]);
                } else if (split[0].equals("ZoomLevel")) {
                    this.zoomLevel = Float.parseFloat(split[1]);
                    if (this.zoomLevel > 1.0f) {
                        this.secondaryFunction = EnumSecondaryFunction.ZOOM;
                    }
                } else if (split[0].equals("FOVZoomLevel")) {
                    this.FOVFactor = Float.parseFloat(split[1]);
                    if (this.FOVFactor > 1.0f) {
                        this.secondaryFunction = EnumSecondaryFunction.ADS_ZOOM;
                    }
                } else if (split[0].equals("Deployable")) {
                    this.deployable = split[1].equals("True");
                } else if (FMLCommonHandler.instance().getSide().isClient() && this.deployable && split[0].equals("DeployedModel")) {
                    this.deployableModel = FlansMod.proxy.loadModel(split[1], this.shortName, ModelMG.class);
                } else if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("Model")) {
                    this.model = FlansMod.proxy.loadModel(split[1], this.shortName, ModelGun.class);
                    this.applyAnimationModelOverrides();
                } else if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("CasingModel")) {
                    this.casingModel = FlansMod.proxy.loadModel(split[1], this.shortName, ModelCasing.class);
                } else if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("FlashModel")) {
                    this.flashModel = FlansMod.proxy.loadModel(split[1], this.shortName, ModelFlash.class);
                } else if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("ChamberSmokeModel")) {
                    this.muzzleSmokeModel = FlansMod.proxy.loadModel(split[1], this.shortName, ModelMuzzleSmoke.class);
                } else if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("MuzzleSmokeModel")) {
                    this.chamberSmokeModel = FlansMod.proxy.loadModel(split[1], this.shortName, ModelMuzzleSmoke.class);
                } else if (split[0].equals("CasingTexture")) {
                    this.casingTexture = split[1];
                } else if (split[0].equals("FlashTexture")) {
                    this.flashTexture = split[1];
                } else if (split[0].equals("ChamberSmokeTexture")) {
                    this.muzzleSmokeTexture = split[1];
                } else if (split[0].equals("MuzzleSmokeTexture")) {
                    this.chamberSmokeTexture = split[1];
                } else if (split[0].equals("ModelScale")) {
                    this.modelScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("IronSightOffset") && split.length >= 4) {
                    this.ironSightOffsetX = Float.parseFloat(split[1]);
                    this.ironSightOffsetY = Float.parseFloat(split[2]);
                    this.ironSightOffsetZ = Float.parseFloat(split[3]);
                } else if (split[0].equals("IronSightPitch") && split.length >= 2) {
                    this.ironSightPitch = Float.parseFloat(split[1]);
                } else if (split[0].equals("ScopeAlignment") && split.length >= 6) {
                    this.scopeAlignments.put(split[1], new ScopeAlignment(Float.parseFloat(split[2]), Float.parseFloat(split[3]), Float.parseFloat(split[4]), Float.parseFloat(split[5])));
                } else if (split[0].equals("Texture")) {
                    this.texture = split[1];
                } else if (split[0].equals("HitTexture")) {
                    this.hitTexture = split[1];
                } else if (split[0].equals("DeployedTexture")) {
                    this.deployableTexture = split[1];
                } else if (split[0].equals("StandBackDistance")) {
                    this.standBackDist = Float.parseFloat(split[1]);
                } else if (split[0].equals("TopViewLimit")) {
                    this.topViewLimit = -Float.parseFloat(split[1]);
                } else if (split[0].equals("BottomViewLimit")) {
                    this.bottomViewLimit = Float.parseFloat(split[1]);
                } else if (split[0].equals("SideViewLimit")) {
                    this.sideViewLimit = Float.parseFloat(split[1]);
                } else if (split[0].equals("PivotHeight")) {
                    this.pivotHeight = Float.parseFloat(split[1]);
                } else if (split[0].equals("Ammo")) {
                    ShootableType type = ShootableType.getShootableType(split[1]);
                    if (type != null) {
                        this.ammo.add(type);
                    }
                } else if (split[0].equals("NumAmmoSlots") || split[0].equals("NumAmmoItemsInGun") || split[0].equals("LoadIntoGun")) {
                    this.numPrimaryAmmoItems = Integer.parseInt(split[1]);
                } else if (split[0].equals("BulletSpeed")) {
                    this.bulletSpeed = Float.parseFloat(split[1]);
                } else if (split[0].equals("CanShootUnderwater")) {
                    this.canShootUnderwater = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("CanSetPosition")) {
                    this.canSetPosition = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("OneHanded")) {
                    this.oneHanded = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("SecondaryFunction")) {
                    this.secondaryFunction = EnumSecondaryFunction.get(split[1]);
                } else if (split[0].equals("UsableByPlayers")) {
                    this.usableByPlayers = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("UsableByMechas")) {
                    this.usableByMechas = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("UseGLTFAnimation")) {
                    this.useGLTFAnimation = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("UseRightArmGLTFAnimation")) {
                    this.useRightArmGLTFAnimation = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("UseLeftArmGLTFAnimation")) {
                    this.useLeftArmGLTFAnimation = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("GLTFAnimation")) {
                    this.gLTFAnimation = split[1];
                    this.gLTFAnimationPath = split[2];
                    FlansMod.proxy.loadAnimation(this.gLTFAnimation, this.gLTFAnimationPath);
                } else if (split[0].equals("TacticalReloadTime")) {
                    this.tacticalReloadTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("StagedReloadTime")) {
                    this.stagedReloadTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("TacticalReloadGLTFAnimation")) {
                    this.tacticalReloadGLTFAnimation = split[1];
                    this.useTacticalReloadAnimation = true;
                } else if (split[0].equals("ShootAnimation")) {
                    this.shootAnimation = split[1];
                } else if (split[0].equals("AimingShootAnimation")) {
                    this.aimingShootAnimation = split[1];
                } else if (split[0].equals("UseLoopReloadAnimation")) {
                    this.useLoopReloadAnimation = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("animShakeDistance")) {
                    this.hasAnimationShakeDistanceOverride = true;
                    this.animationShakeDistanceOverride = Float.parseFloat(split[1]);
                    if (FMLCommonHandler.instance().getSide().isClient()) {
                        this.applyAnimationModelOverrides();
                    }
                } else if (split[0].equals("animRecoilAmount")) {
                    this.hasAnimationRecoilAmountOverride = true;
                    this.animationRecoilAmountOverride = Float.parseFloat(split[1]);
                    if (FMLCommonHandler.instance().getSide().isClient()) {
                        this.applyAnimationModelOverrides();
                    }
                } else if (split[0].equals("StartReloadAnimation")) {
                    this.startAnimation = split[1];
                } else if (split[0].equals("LoopReloadAnimation")) {
                    this.loopAnimation = split[1];
                } else if (split[0].equals("EndReloadAnimation")) {
                    this.endAnimation = split[1];
                } else if (split[0].equals("ActionAnimation")) {
                    this.actionAnimation = split[1];
                } else if (split[0].equals("SwitchAnimation")) {
                    this.switchAnimation = split[1];
                } else if (split[0].equals("SecondarySwitchAnimation")) {
                    this.secondarySwitchAnimation = split[1];
                } else if (split[0].equals("SecondaryUnSwitchAnimation")) {
                    this.secondaryUnSwitchAnimation = split[1];
                } else if (split[0].equals("SecondaryReloadAnimation")) {
                    this.secondaryReloadAnimation = split[1];
                } else if (split[0].equals("SecondarySwitchTime")) {
                    this.secondarySwitchTime = Float.parseFloat(split[1]);
                } else if (split[0].equals("SecondaryUnSwitchTime")) {
                    this.secondaryUnSwitchTime = Float.parseFloat(split[1]);
                } else if (split[0].equals("UseCustomMelee") && Boolean.parseBoolean(split[1])) {
                    this.secondaryFunction = EnumSecondaryFunction.CUSTOM_MELEE;
                } else if (split[0].equals("UseCustomMeleeWhenShoot") && Boolean.parseBoolean(split[1])) {
                    this.secondaryFunctionWhenShoot = EnumSecondaryFunction.CUSTOM_MELEE;
                } else if (split[0].equals("MeleeTime")) {
                    this.meleeTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("swordArmorPen") || split[0].equals("swordArmorPen")) {
                    this.swordArmorPen = Float.parseFloat(split[1]);
                } else if (split[0].equals("MeleeLeftTime")) {
                    this.meleeLeftTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("AddLeftNode")) {
                    this.meleeLeftPath.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                    this.meleeLeftPathAngles.add(new Vector3f(Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6])));
                } else if (split[0].equals("meleeLeft")) {
                    this.meleeLeft = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("spear")) {
                    this.spear = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MeleeLeftDamagePoint") || split[0].equals("MeleeLeftDamageOffset")) {
                    this.meleeLeftDamagePoints.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                } else if (split[0].equals("MeleeRightTime")) {
                    this.meleeRightTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("AddRightNode")) {
                    this.meleeRightPath.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                    this.meleeRightPathAngles.add(new Vector3f(Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6])));
                } else if (split[0].equals("meleeRight")) {
                    this.meleeRight = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MeleeRightDamagePoint") || split[0].equals("MeleeRightDamageOffset")) {
                    this.meleeRightDamagePoints.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                } else if (split[0].equals("MeleeUpTime")) {
                    this.meleeDownTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("AddUpNode")) {
                    this.meleeDownPath.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                    this.meleeDownPathAngles.add(new Vector3f(Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6])));
                } else if (split[0].equals("meleeUp")) {
                    this.meleeDown = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MeleeUpDamagePoint") || split[0].equals("MeleeUpDamageOffset")) {
                    this.meleeDownDamagePoints.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                } else if (split[0].equals("lance")) {
                    this.lance = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("match")) {
                    this.matchlock = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("HasScreenShake")) {
                    this.hasScreenShake = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("ScreenShakeStyle")) {
                    this.screenShakeUsesSustainedRecoil = !split[1].equalsIgnoreCase("Clean");
                } else if (split[0].equals("ScreenShakeIntensity")) {
                    this.screenShakeIntensity = Float.parseFloat(split[1]);
                } else if (split[0].equals("CameraRecoil")) {
                    this.cameraRecoil = Float.parseFloat(split[1]);
                } else if (split[0].equals("ScreenShakeCameraKick")) {
                    this.screenShakeCameraKick = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("AddNode")) {
                    this.meleePath.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                    this.meleePathAngles.add(new Vector3f(Float.parseFloat(split[4]), Float.parseFloat(split[5]), Float.parseFloat(split[6])));
                } else if (split[0].equals("MeleeDamagePoint") || split[0].equals("MeleeDamageOffset")) {
                    this.meleeDamagePoints.add(new Vector3f(Float.parseFloat(split[1]) / 16.0f, Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f));
                } else if (split[0].equals("MoveSpeedModifier") || split[0].equals("Slowness")) {
                    this.moveSpeedModifier = Float.parseFloat(split[1]);
                } else if (split[0].equals("KnockbackReduction") || split[0].equals("KnockbackModifier")) {
                    this.knockbackModifier = Float.parseFloat(split[1]);
                } else if (split[0].equals("AllowAllAttachments")) {
                    this.allowAllAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowAttachments")) {
                    for (int i = 1; i < split.length; ++i) {
                        this.allowedAttachments.add(AttachmentType.getAttachment(split[i]));
                    }
                } else if (split[0].equals("AllowBarrelAttachments")) {
                    this.allowBarrelAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowScopeAttachments")) {
                    this.allowScopeAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowStockAttachments")) {
                    this.allowStockAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowGripAttachments")) {
                    this.allowGripAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowGadgetAttachments")) {
                    this.allowGadgetAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowSlideAttachments")) {
                    this.allowSlideAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowPumpAttachments")) {
                    this.allowPumpAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("AllowAccessoryAttachments")) {
                    this.allowAccessoryAttachments = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("NumGenericAttachmentSlots")) {
                    this.numGenericAttachmentSlots = Integer.parseInt(split[1]);
                } else if (split[0].toLowerCase().equals("shield")) {
                    this.shield = true;
                    this.shieldOrigin = new Vector3f(Float.parseFloat(split[2]) / 16.0f, Float.parseFloat(split[3]) / 16.0f, Float.parseFloat(split[4]) / 16.0f);
                    this.shieldDimensions = new Vector3f(Float.parseFloat(split[5]) / 16.0f, Float.parseFloat(split[6]) / 16.0f, Float.parseFloat(split[7]) / 16.0f);
                    this.shieldDamageAbsorption = Float.parseFloat(split[1]);
                } else if (split[0].equals("labigunLimit")) {
                    this.labigunLimit = Integer.parseInt(split[1]);
                } else if (split[0].equals("hasLabigunDelay")) {
                    this.labigunDelay = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("shootMelee")) {
                    this.shootMelee = Boolean.parseBoolean(split[1]);
                    this.defaultSpread = this.bulletSpread = 10.0f * this.defaultSpread;
                    this.bulletSpeed = 0.8f * this.bulletSpeed;
                    this.consumeGunUponUse = Boolean.parseBoolean(split[1]);
                    this.canBlock = Boolean.parseBoolean(split[1]);
                    this.hipFireWhileSprinting = 1;
                } else if (split[0].equals("canBlock")) {
                    this.canBlock = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("OldGun")) {
                    this.OldGun = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Bow")) {
                    this.Bow = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("Heavy")) {
                    this.Heavy = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("RepeatingGun")) {
                    this.RepeatingGun = Boolean.parseBoolean(split[1]);
                }
            }
            catch (Exception e) {
                if (split != null) {
                    String msg = " : ";
                    for (String s : split) {
                        msg = msg + " " + s;
                    }
                    System.out.println("Reading gun file failed. " + file.name + msg);
                } else {
                    System.out.println("Reading gun file failed. " + file.name);
                }
                if (!FlansMod.printStackTrace) break block414;
                e.printStackTrace();
            }
        }
    }

    public boolean isAmmo(ShootableType type) {
        return this.ammo.contains(type);
    }

    public boolean isAmmo(ShootableType type, ItemStack stack) {
        boolean result = this.ammo.contains(type);
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            ArrayList<ShootableType> t = new ArrayList<ShootableType>();
            for (String s : this.getGrip((ItemStack)stack).secondaryAmmo) {
                ShootableType shoot = ShootableType.getShootableType(s);
                if (type == null) continue;
                t.add(shoot);
            }
            result = t.contains(type);
        }
        return result;
    }

    public boolean isAmmo(ItemStack stack) {
        if (stack == null) {
            return false;
        }
        if (stack.func_77973_b() instanceof ItemBullet) {
            return this.isAmmo(((ItemBullet)stack.func_77973_b()).type, stack);
        }
        if (stack.func_77973_b() instanceof ItemGrenade) {
            return this.isAmmo(((ItemGrenade)stack.func_77973_b()).type, stack);
        }
        return false;
    }

    public boolean getOneHanded() {
        return this.oneHanded;
    }

    public ShootableType getDefaultAmmo() {
        if (!this.ammo.isEmpty()) {
            return this.ammo.get(0);
        }
        return null;
    }

    public ShootableType getDefaultAmmoForMode(ItemStack gunStack) {
        ShootableType type;
        AttachmentType grip;
        if (this.getSecondaryFire(gunStack) && (grip = this.getGrip(gunStack)) != null && grip.secondaryFire && grip.secondaryAmmo != null && !grip.secondaryAmmo.isEmpty() && (type = ShootableType.getShootableType(grip.secondaryAmmo.get(0))) != null) {
            return type;
        }
        return this.getDefaultAmmo();
    }

    @Override
    public void reloadModel() {
        this.model = FlansMod.proxy.loadModel(this.modelString, this.shortName, ModelGun.class);
        this.applyAnimationModelOverrides();
    }

    @SideOnly(value=Side.CLIENT)
    private void applyAnimationModelOverrides() {
        if (this.model == null) {
            return;
        }
        if (this.hasAnimationShakeDistanceOverride) {
            this.model.ShakeDistance = this.animationShakeDistanceOverride;
        }
        if (this.hasAnimationRecoilAmountOverride) {
            this.model.recoilAmount = this.animationRecoilAmountOverride;
        }
    }

    @Override
    public float getZoomFactor() {
        return this.zoomLevel;
    }

    @Override
    public boolean hasZoomOverlay() {
        return this.hasScopeOverlay;
    }

    @Override
    public String getZoomOverlay() {
        return this.defaultScopeTexture;
    }

    @Override
    public float getFOVFactor() {
        return this.FOVFactor;
    }

    public IScope getCurrentScope(ItemStack gunStack) {
        AttachmentType attachedScope = this.getScope(gunStack);
        return attachedScope == null ? this : attachedScope;
    }

    public ArrayList<AttachmentType> getCurrentAttachments(ItemStack gun) {
        this.checkForTags(gun);
        ArrayList<AttachmentType> attachments = new ArrayList<AttachmentType>();
        NBTTagCompound attachmentTags = gun.field_77990_d.func_74775_l("attachments");
        NBTTagList genericsList = attachmentTags.func_150295_c("generics", 10);
        for (int i = 0; i < this.numGenericAttachmentSlots; ++i) {
            this.appendToList(gun, "generic_" + i, attachments);
        }
        this.appendToList(gun, "barrel", attachments);
        this.appendToList(gun, "scope", attachments);
        this.appendToList(gun, "stock", attachments);
        this.appendToList(gun, "grip", attachments);
        this.appendToList(gun, "gadget", attachments);
        this.appendToList(gun, "slide", attachments);
        this.appendToList(gun, "pump", attachments);
        this.appendToList(gun, "accessory", attachments);
        return attachments;
    }

    private void appendToList(ItemStack gun, String name, ArrayList<AttachmentType> attachments) {
        AttachmentType type = this.getAttachment(gun, name);
        if (type != null) {
            attachments.add(type);
        }
    }

    public AttachmentType getBarrel(ItemStack gun) {
        return this.getAttachment(gun, "barrel");
    }

    public AttachmentType getScope(ItemStack gun) {
        return this.getAttachment(gun, "scope");
    }

    public AttachmentType getStock(ItemStack gun) {
        return this.getAttachment(gun, "stock");
    }

    public AttachmentType getGrip(ItemStack gun) {
        return this.getAttachment(gun, "grip");
    }

    public AttachmentType getGadget(ItemStack gun) {
        return this.getAttachment(gun, "gadget");
    }

    public AttachmentType getSlide(ItemStack gun) {
        return this.getAttachment(gun, "slide");
    }

    public AttachmentType getPump(ItemStack gun) {
        return this.getAttachment(gun, "pump");
    }

    public AttachmentType getAccessory(ItemStack gun) {
        return this.getAttachment(gun, "accessory");
    }

    public AttachmentType getGeneric(ItemStack gun, int i) {
        return this.getAttachment(gun, "generic_" + i);
    }

    public ScopeAlignment getScopeAlignment(AttachmentType attachment) {
        return attachment == null ? null : this.scopeAlignments.get(attachment.shortName);
    }

    @SideOnly(value=Side.CLIENT)
    public ScopeAlignment getOrCreateScopeAlignment(AttachmentType attachment) {
        if (attachment == null) {
            return null;
        }
        ScopeAlignment alignment = this.scopeAlignments.get(attachment.shortName);
        if (alignment == null) {
            float legacyY;
            float f = legacyY = this.model == null ? 0.0f : this.model.gunOffset / 16.0f;
            if (attachment.model != null) {
                legacyY -= attachment.model.renderOffset;
            }
            alignment = new ScopeAlignment(0.0f, legacyY, 0.0f, 0.0f);
            this.scopeAlignments.put(attachment.shortName, alignment);
        }
        return alignment;
    }

    public ItemStack getBarrelItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "barrel");
    }

    public ItemStack getScopeItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "scope");
    }

    public ItemStack getStockItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "stock");
    }

    public ItemStack getGripItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "grip");
    }

    public ItemStack getGadgetItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "gadget");
    }

    public ItemStack getSlideItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "slide");
    }

    public ItemStack getPumpItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "pump");
    }

    public ItemStack getAccessoryItemStack(ItemStack gun) {
        return this.getAttachmentItemStack(gun, "accessory");
    }

    public ItemStack getGenericItemStack(ItemStack gun, int i) {
        return this.getAttachmentItemStack(gun, "generic_" + i);
    }

    public AttachmentType getAttachment(ItemStack gun, String name) {
        this.checkForTags(gun);
        return AttachmentType.getFromNBT(gun.field_77990_d.func_74775_l("attachments").func_74775_l(name));
    }

    public ItemStack getAttachmentItemStack(ItemStack gun, String name) {
        this.checkForTags(gun);
        return ItemStack.func_77949_a((NBTTagCompound)gun.field_77990_d.func_74775_l("attachments").func_74775_l(name));
    }

    private void checkForTags(ItemStack gun) {
        if (!gun.func_77942_o()) {
            gun.field_77990_d = new NBTTagCompound();
        }
        if (!gun.field_77990_d.func_74764_b("attachments")) {
            NBTTagCompound attachmentTags = new NBTTagCompound();
            for (int i = 0; i < this.numGenericAttachmentSlots; ++i) {
                attachmentTags.func_74782_a("generic_" + i, (NBTBase)new NBTTagCompound());
            }
            attachmentTags.func_74782_a("barrel", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("scope", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("stock", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("grip", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("gadget", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("slide", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("pump", (NBTBase)new NBTTagCompound());
            attachmentTags.func_74782_a("accessory", (NBTBase)new NBTTagCompound());
            gun.field_77990_d.func_74782_a("attachments", (NBTBase)attachmentTags);
        }
    }

    public float getMeleeDamage(ItemStack stack) {
        float stackMeleeDamage = this.meleeDamage;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackMeleeDamage *= attachment.meleeDamageMultiplier;
        }
        return stackMeleeDamage;
    }

    public float getDamage(ItemStack stack) {
        float stackDamage = this.damage;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackDamage = this.getGrip((ItemStack)stack).secondaryDamage;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackDamage *= attachment.damageMultiplier;
        }
        return stackDamage;
    }

    public float getSpread(ItemStack stack, boolean sneaking, boolean sprinting) {
        float stackSpread = this.bulletSpread;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackSpread = this.getGrip((ItemStack)stack).secondarySpread;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackSpread *= attachment.spreadMultiplier;
        }
        if (sprinting) {
            stackSpread *= this.sprintSpreadMultiplier;
        } else if (sneaking) {
            stackSpread *= this.sneakSpreadMultiplier;
        }
        return stackSpread;
    }

    public float getDefaultSpread(ItemStack stack) {
        float stackSpread = this.defaultSpread;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackSpread = this.getGrip((ItemStack)stack).secondaryDefaultSpread;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackSpread *= attachment.spreadMultiplier;
        }
        return stackSpread;
    }

    public float getRecoilPitch(ItemStack stack) {
        float stackRecoil = this.recoilPitch;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackRecoil *= attachment.recoilMultiplier;
        }
        return stackRecoil;
    }

    public float getRecoilYaw(ItemStack stack) {
        float stackRecoilYaw = this.recoilYaw * (rand.nextFloat() - 0.5f);
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackRecoilYaw *= attachment.recoilMultiplier;
        }
        return stackRecoilYaw;
    }

    public GunRecoil getRecoil(ItemStack stack) {
        GunRecoil stackRecoil = this.recoil.copy();
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackRecoil.applyModifier(attachment.recoilMultiplier);
        }
        return stackRecoil;
    }

    public float getSustainedRecoilPitch(ItemStack stack) {
        float stackSustainedRecoil = this.sustainedRecoilPitch;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackSustainedRecoil *= attachment.recoilMultiplier;
        }
        return stackSustainedRecoil;
    }

    public float getSustainedRecoilYaw(ItemStack stack) {
        float stackSustainedRecoilYaw = this.sustainedRecoilYaw * (rand.nextFloat() - 0.5f);
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackSustainedRecoilYaw *= attachment.recoilMultiplier;
        }
        return stackSustainedRecoilYaw;
    }

    public float getAimTimeConstant(ItemStack stack) {
        float stackAimTimeConstant = this.aimTimeConstant;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackAimTimeConstant *= attachment.aimingTimeMultiplier;
        }
        BulletType type = ItemGun.getLoadedBulletType(this, stack);
        if (type != null) {
            stackAimTimeConstant *= type.getAimTimeMultiplierForGun(this.shortName);
        }
        return Math.min(stackAimTimeConstant, 0.95f);
    }

    public float getRunPosTime(ItemStack stack) {
        float stackRunPosTime = this.runPosTime;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackRunPosTime *= attachment.runPosTimeMultiplier;
        }
        return stackRunPosTime;
    }

    public float getRunCrouchTime(ItemStack stack) {
        float stackRunCrouchTime = this.runCrouchTime;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackRunCrouchTime *= attachment.runCrouchTimeMultiplier;
        }
        return stackRunCrouchTime;
    }

    public float getBulletSpeed(ItemStack stack) {
        float stackBulletSpeed = this.bulletSpeed;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackBulletSpeed = this.getGrip((ItemStack)stack).secondarySpeed;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackBulletSpeed *= attachment.bulletSpeedMultiplier;
        }
        return stackBulletSpeed;
    }

    public float getReloadTime(ItemStack stack) {
        float stackReloadTime = this.reloadTime;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackReloadTime = this.getGrip((ItemStack)stack).secondaryReloadTime;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackReloadTime *= attachment.reloadTimeMultiplier;
        }
        return stackReloadTime;
    }

    public float getTacticalReloadTime(ItemStack stack) {
        float stackReloadTime;
        float f = stackReloadTime = this.tacticalReloadTime > 0 ? (float)this.tacticalReloadTime : (float)this.reloadTime;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackReloadTime = this.getGrip((ItemStack)stack).secondaryReloadTime;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackReloadTime *= attachment.reloadTimeMultiplier;
        }
        return stackReloadTime;
    }

    public float getEmptyReloadTime(ItemStack stack) {
        float stackReloadTime = this.reloadTime;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackReloadTime = this.getGrip((ItemStack)stack).secondaryReloadTime;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackReloadTime *= attachment.reloadTimeMultiplier;
        }
        return stackReloadTime;
    }

    public float getStagedReloadTime(ItemStack stack) {
        float stackReloadTime;
        float f = stackReloadTime = this.stagedReloadTime > 0 ? (float)this.stagedReloadTime : this.getTacticalReloadTime(stack);
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            stackReloadTime = this.getGrip((ItemStack)stack).secondaryReloadTime;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackReloadTime *= attachment.reloadTimeMultiplier;
        }
        return stackReloadTime;
    }

    public boolean hasForceStagedReloadAttachment(ItemStack gunStack) {
        for (AttachmentType at : this.getCurrentAttachments(gunStack)) {
            if (at == null || !at.forceStagedReload) continue;
            return true;
        }
        return false;
    }

    public boolean shouldUseStagedReload(ItemStack gunStack, boolean empty) {
        if (!this.useLoopReloadAnimation) {
            return false;
        }
        if (!empty) {
            return true;
        }
        return this.hasForceStagedReloadAttachment(gunStack);
    }

    public float getShootDelay(ItemStack stack) {
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            return this.getGrip((ItemStack)stack).secondaryShootDelay;
        }
        if (this.roundsPerMin != 0.0f) {
            float fireRate = this.roundsPerMin;
            return 1200.0f / fireRate;
        }
        if (this.shootDelay != 0.0f) {
            float fireRate = this.shootDelay;
            return fireRate;
        }
        return 2.0f;
    }

    public float getShootDelay() {
        if (this.roundsPerMin != 0.0f) {
            return 1200.0f / this.roundsPerMin;
        }
        if (this.shootDelay != 0.0f) {
            return this.shootDelay;
        }
        return 2.0f;
    }

    public int getNumBullets(ItemStack stack) {
        int amount = this.numBullets;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            amount = this.getGrip((ItemStack)stack).secondaryNumBullets;
        }
        return amount;
    }

    public float getMovementSpeed(ItemStack stack) {
        float stackMovement = this.moveSpeedModifier;
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            stackMovement *= attachment.moveSpeedMultiplier;
        }
        BulletType type = ItemGun.getLoadedBulletType(this, stack);
        if (type != null) {
            stackMovement *= type.getMovementSpeedMultiplierForGun(this.shortName);
        }
        return stackMovement;
    }

    public static boolean isBayonetMode(GunType type, ItemStack gunStack) {
        AttachmentType grip = type.getGrip(gunStack);
        return grip != null && grip.bayonet && type.getSecondaryFire(gunStack);
    }

    public void setFireMode(ItemStack stack, int fireMode) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (fireMode < EnumFireMode.values().length) {
            stack.func_77978_p().func_74774_a("GunMode", (byte)fireMode);
        } else {
            stack.func_77978_p().func_74774_a("GunMode", (byte)this.mode.ordinal());
        }
    }

    public EnumFireMode getFireMode(ItemStack stack) {
        byte gm;
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            return this.getGrip((ItemStack)stack).secondaryFireMode;
        }
        for (AttachmentType attachment : this.getCurrentAttachments(stack)) {
            if (attachment.modeOverride == null) continue;
            return attachment.modeOverride;
        }
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("GunMode") && (gm = stack.func_77978_p().func_74771_c("GunMode")) < EnumFireMode.values().length) {
            for (int i = 0; i < this.submode.length; ++i) {
                if (gm != this.submode[i].ordinal()) continue;
                return EnumFireMode.values()[gm];
            }
        }
        this.setFireMode(stack, this.mode.ordinal());
        return this.mode;
    }

    public void setSecondaryFire(ItemStack stack, boolean mode) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.field_77990_d.func_74757_a("secondaryFire", mode);
    }

    public boolean getSecondaryFire(ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (!stack.func_77978_p().func_74764_b("secondaryFire")) {
            stack.field_77990_d.func_74757_a("secondaryFire", false);
            return stack.func_77978_p().func_74767_n("secondaryFire");
        }
        return stack.func_77978_p().func_74767_n("secondaryFire");
    }

    public int getNumAmmoItemsInGun(ItemStack stack) {
        if (this.getGrip(stack) != null && this.getSecondaryFire(stack)) {
            return this.getGrip((ItemStack)stack).numSecAmmoItems;
        }
        return this.numPrimaryAmmoItems;
    }

    public static GunType getGun(String s) {
        return guns.get(s);
    }

    public static GunType getGunForMech(String s) {
        for (GunType gun : gunList) {
            if (!gun.shortName.equals(s)) continue;
            return gun;
        }
        return null;
    }

    public Paintjob getPaintjob(String s) {
        for (Paintjob paintjob : this.paintjobs) {
            if (!paintjob.iconName.equals(s)) continue;
            return paintjob;
        }
        return this.defaultPaintjob;
    }

    @Override
    public float getMinZoom() {
        return this.hasVariableZoom ? this.minZoom : -1.0f;
    }

    @Override
    public float getMaxZoom() {
        return this.hasVariableZoom ? this.maxZoom : -1.0f;
    }

    @Override
    public float getZoomAugment() {
        return this.hasVariableZoom ? this.zoomAugment : -1.0f;
    }

    @Override
    public boolean hasVariableZoom() {
        return this.hasVariableZoom;
    }

    @Override
    public float GetRecommendedScale() {
        return 60.0f;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public ModelBase GetModel() {
        return this.model;
    }

    public static class GunRecoil {
        public static final Random rand = new Random();
        public float vertical;
        public float horizontal;
        public float recovery;
        public float recoveryScope;
        public float fall;
        public float increase;
        public float sneak;
        public float speed;
        public float sprayLength;
        public float antiRecoil;

        public GunRecoil(float vertical, float horizontal, float recovery, float recoveryScope, float fall, float increase, float sneak, float speed) {
            this.vertical = vertical;
            this.horizontal = horizontal;
            this.recovery = recovery;
            this.recoveryScope = recoveryScope;
            this.fall = fall;
            this.increase = increase;
            this.sneak = sneak;
            this.speed = speed;
        }

        public GunRecoil() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        }

        public GunRecoil(GunRecoil gunRecoil) {
            this(gunRecoil.vertical, gunRecoil.horizontal, gunRecoil.recovery, gunRecoil.recoveryScope, gunRecoil.fall, gunRecoil.increase, gunRecoil.sneak, gunRecoil.speed);
        }

        public GunRecoil read(String[] split) {
            this.vertical = this.read(split, 1, this.vertical);
            this.horizontal = this.read(split, 2, this.horizontal);
            this.recovery = this.read(split, 3, this.recovery);
            this.recoveryScope = this.read(split, 4, this.recoveryScope);
            this.fall = this.read(split, 5, this.fall);
            this.increase = this.read(split, 6, this.increase);
            this.sneak = this.read(split, 7, this.sneak);
            this.speed = this.read(split, 8, this.speed);
            if (split.length < 3) {
                this.horizontal = this.vertical * 0.3f;
            }
            return this;
        }

        private float read(String[] split, int i, float alt) {
            if (split.length <= i) {
                return alt;
            }
            String value = split[i];
            int equals = value.indexOf(61);
            if (equals >= 0) {
                value = value.substring(equals + 1);
            }
            return Float.parseFloat(value);
        }

        public GunRecoil copy() {
            return new GunRecoil(this);
        }

        public void applyModifier(float recoilMultiplier) {
            this.vertical *= recoilMultiplier;
            this.horizontal *= recoilMultiplier;
        }

        public void addRecoil(GunRecoil recoil) {
            this.vertical += recoil.vertical;
            this.horizontal += 0.2f * (rand.nextBoolean() ? -1.0f : 1.0f) * recoil.horizontal;
            this.recovery = recoil.recovery;
            this.recoveryScope = recoil.recoveryScope;
            this.increase = recoil.increase;
            this.sneak = recoil.sneak;
            this.fall = recoil.fall;
            this.speed = recoil.speed;
            this.sprayLength += 0.05f;
            this.vertical *= 1.0f + this.sprayLength * 2.0f * recoil.increase;
            this.horizontal *= 1.0f + this.sprayLength * 2.0f * recoil.increase;
            this.antiRecoil *= rand.nextFloat() * 0.1f;
        }

        public float update(boolean sneaking, boolean scoping, float playerSpeed) {
            float recov = 0.5f * this.recovery;
            if (sneaking) {
                recov *= 0.9f * this.sneak;
            }
            if (scoping) {
                recov *= 0.8f * this.recoveryScope;
            }
            if (this.vertical > 0.0f) {
                this.vertical *= recov;
            }
            if (this.horizontal != 0.0f) {
                this.horizontal *= recov;
            }
            this.sprayLength *= 0.95f;
            if (playerSpeed > 0.0f) {
                float speedMod = 1.0f + playerSpeed * this.speed;
                this.vertical *= speedMod;
                this.horizontal *= speedMod;
            }
            float anti = this.antiRecoil * 0.2f;
            this.antiRecoil *= 0.8f;
            this.antiRecoil += this.vertical * Math.max(0.0f, Math.min(1.0f, 1.0f - rand.nextFloat() * 0.2f - (this.fall - 1.0f)));
            return -this.vertical + anti;
        }
    }

    public static class ScopeAlignment {
        public float x;
        public float y;
        public float z;
        public float pitch;

        public ScopeAlignment(float x, float y, float z, float pitch) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.pitch = pitch;
        }
    }
}

