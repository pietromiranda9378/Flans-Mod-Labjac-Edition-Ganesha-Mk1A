/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 */
package com.flansmod.common.guns;

import com.flansmod.client.model.ModelAttachment;
import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.EnumAttachmentType;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.ItemAttachment;
import com.flansmod.common.paintjob.PaintableType;
import com.flansmod.common.types.TypeFile;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class AttachmentType
extends PaintableType
implements IScope {
    public static ArrayList<AttachmentType> attachments = new ArrayList();
    public EnumAttachmentType type = EnumAttachmentType.generic;
    public boolean silencer = false;
    public boolean flashlight = false;
    public float flashlightRange = 10.0f;
    public int flashlightStrength = 12;
    public boolean disableMuzzleFlash = false;
    public boolean barisLaser = false;
    public boolean barisInfrared = false;
    public boolean forceStagedReload = false;
    public float spreadMultiplier = 1.0f;
    public float recoilMultiplier = 1.0f;
    public float damageMultiplier = 1.0f;
    public float meleeDamageMultiplier = 1.0f;
    public float bulletSpeedMultiplier = 1.0f;
    public float reloadTimeMultiplier = 1.0f;
    public float moveSpeedMultiplier = 1.0f;
    public EnumFireMode modeOverride = null;
    public float aimingTimeMultiplier = 1.0f;
    public float runPosTimeMultiplier = 1.0f;
    public float runCrouchTimeMultiplier = 1.0f;
    public boolean secondaryFire = false;
    public List<String> secondaryAmmo = new ArrayList<String>();
    public float secondaryDamage = 1.0f;
    public float secondarySpread = 1.0f;
    public float secondarySpeed = 5.0f;
    public int secondaryReloadTime = 1;
    public float secondaryShootDelay = 1.0f;
    public String secondaryShootSound;
    public String secondaryReloadSound;
    public EnumFireMode secondaryFireMode = EnumFireMode.SEMIAUTO;
    public String toggleSound;
    public int secondaryNumBullets = 1;
    public int numSecAmmoItems = 1;
    public boolean hasSecondaryModeAnimations = false;
    public boolean useSecondarySwitchAnimation = false;
    public boolean useSecondaryUnSwitchAnimation = false;
    public boolean renderOnlyOnMode = false;
    public boolean refundAmmoOnSwitch = false;
    public boolean unSwitchAnimationOnEmpty = true;
    public float zoomLevel = 1.0f;
    public float FOVZoomLevel = 1.0f;
    public String zoomOverlay;
    public boolean hasScopeOverlay = false;
    public boolean hasNightVision = false;
    public boolean hasThermalVision = false;
    public boolean pictureInPicture = false;
    public float pictureInPictureX;
    public float pictureInPictureY;
    public float pictureInPictureZ;
    public float pictureInPictureRadius;
    public String pictureInPictureReticle;
    public float pictureInPictureReticleScale = 1.0f;
    @SideOnly(value=Side.CLIENT)
    public ModelAttachment model;
    public float modelScale = 1.0f;
    public int maxStackSize = 1;
    public float secondaryDefaultSpread = 0.0f;
    public boolean hasVariableZoom = false;
    private float minZoom = 1.0f;
    private float maxZoom = 4.0f;
    private float zoomAugment = 1.0f;
    public boolean bayonet = false;
    public int bayonetMeleeTime = 10;

    public AttachmentType(TypeFile file) {
        super(file);
        attachments.add(this);
    }

    @Override
    protected void read(String[] split, TypeFile file) {
        block115: {
            super.read(split, file);
            try {
                if (split[0].equals("AttachmentType")) {
                    this.type = EnumAttachmentType.get(split[1]);
                } else if (FMLCommonHandler.instance().getSide().isClient() && split[0].equals("Model")) {
                    this.model = FlansMod.proxy.loadModel(split[1], this.shortName, ModelAttachment.class);
                } else if (split[0].equals("ModelScale")) {
                    this.modelScale = Float.parseFloat(split[1]);
                } else if (split[0].equals("Texture")) {
                    this.texture = split[1];
                } else if (split[0].equals("Silencer")) {
                    this.silencer = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("DisableMuzzleFlash") || split[0].equals("DisableFlash")) {
                    this.disableMuzzleFlash = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("barisLaser")) {
                    this.barisLaser = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("barisInfrared")) {
                    this.barisInfrared = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("ForceStagedReload")) {
                    this.forceStagedReload = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("Bayonet")) {
                    this.bayonet = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("BayonetMeleeTime")) {
                    this.bayonetMeleeTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("Flashlight")) {
                    this.flashlight = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("FlashlightRange")) {
                    this.flashlightRange = Float.parseFloat(split[1]);
                } else if (split[0].equals("FlashlightStrength")) {
                    this.flashlightStrength = Integer.parseInt(split[1]);
                } else if (split[0].equals("ModeOverride")) {
                    this.modeOverride = EnumFireMode.getFireMode(split[1]);
                } else if (split[0].equals("SecondaryMode")) {
                    this.secondaryFire = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("SecondaryAmmo")) {
                    this.secondaryAmmo.add(split[1]);
                } else if (split[0].equals("SecondaryDamage")) {
                    this.secondaryDamage = Float.parseFloat(split[1]);
                } else if (split[0].equals("SecondarySpread") || split[0].equals("SecondaryAccuracy")) {
                    this.secondarySpread = this.secondaryDefaultSpread = Float.parseFloat(split[1]);
                } else if (split[0].equals("SecondaryBulletSpeed")) {
                    this.secondarySpeed = Float.parseFloat(split[1]);
                } else if (split[0].equals("SecondaryShootDelay")) {
                    this.secondaryShootDelay = Integer.parseInt(split[1]);
                } else if (split[0].equals("SecondaryReloadTime")) {
                    this.secondaryReloadTime = Integer.parseInt(split[1]);
                } else if (split[0].equals("SecondaryNumBullets")) {
                    this.secondaryNumBullets = Integer.parseInt(split[1]);
                } else if (split[0].equals("LoadSecondaryIntoGun")) {
                    this.numSecAmmoItems = Integer.parseInt(split[1]);
                } else if (split[0].equals("SecondaryFireMode")) {
                    this.secondaryFireMode = EnumFireMode.getFireMode(split[1]);
                } else if (split[0].equals("HasSecondaryModeAnimations")) {
                    this.hasSecondaryModeAnimations = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("UseSecondarySwitchAnimation")) {
                    this.useSecondarySwitchAnimation = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("UseSecondaryUnSwitchAnimation")) {
                    this.useSecondaryUnSwitchAnimation = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("RenderOnlyOnMode")) {
                    this.renderOnlyOnMode = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("RefundAmmoOnSwitch")) {
                    this.refundAmmoOnSwitch = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("UnSwitchAnimationOnEmpty")) {
                    this.unSwitchAnimationOnEmpty = Boolean.parseBoolean(split[1].toLowerCase());
                } else if (split[0].equals("SecondaryShootSound")) {
                    this.secondaryShootSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("SecondaryReloadSound")) {
                    this.secondaryReloadSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("ModeSwitchSound")) {
                    this.toggleSound = split[1];
                    FlansMod.proxy.loadSound(this.contentPack, "guns", split[1]);
                } else if (split[0].equals("MeleeDamageMultiplier")) {
                    this.meleeDamageMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("DamageMultiplier")) {
                    this.damageMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("SpreadMultiplier")) {
                    this.spreadMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("RecoilMultiplier")) {
                    this.recoilMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("BulletSpeedMultiplier")) {
                    this.bulletSpeedMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("ReloadTimeMultiplier")) {
                    this.reloadTimeMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("MovementSpeedMultiplier")) {
                    this.moveSpeedMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("AimingTimeMultiplier")) {
                    this.aimingTimeMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("RunPosTimeMultiplier")) {
                    this.runPosTimeMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("RunCrouchTimeMultiplier")) {
                    this.runCrouchTimeMultiplier = Float.parseFloat(split[1]);
                } else if (split[0].equals("HasVariableZoom")) {
                    this.hasVariableZoom = Boolean.parseBoolean(split[1]);
                } else if (split[0].equals("MinZoom")) {
                    this.minZoom = Float.parseFloat(split[1]);
                } else if (split[0].equals("MaxZoom")) {
                    this.maxZoom = Float.parseFloat(split[1]);
                } else if (split[0].equals("ZoomAugment")) {
                    this.zoomAugment = Float.parseFloat(split[1]);
                } else if (split[0].equals("ZoomLevel")) {
                    this.zoomLevel = Float.parseFloat(split[1]);
                } else if (split[0].equals("FOVZoomLevel")) {
                    this.FOVZoomLevel = Float.parseFloat(split[1]);
                } else if (split[0].equals("ZoomOverlay")) {
                    this.hasScopeOverlay = true;
                    if (split[1].equals("None")) {
                        this.hasScopeOverlay = false;
                    } else {
                        this.zoomOverlay = split[1];
                    }
                } else if (split[0].equals("HasNightVision")) {
                    this.hasNightVision = Boolean.parseBoolean(split[1].toLowerCase());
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
                }
            }
            catch (Exception e) {
                System.out.println("Reading attachment file failed.");
                if (!FlansMod.printStackTrace) break block115;
                e.printStackTrace();
            }
        }
    }

    @Override
    public void reloadModel() {
        this.model = FlansMod.proxy.loadModel(this.modelString, this.shortName, ModelAttachment.class);
    }

    public static AttachmentType getFromNBT(NBTTagCompound tags) {
        ItemStack stack = ItemStack.func_77949_a((NBTTagCompound)tags);
        if (stack != null && stack.func_77973_b() instanceof ItemAttachment) {
            return ((ItemAttachment)stack.func_77973_b()).type;
        }
        return null;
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
        return this.zoomOverlay;
    }

    @Override
    public float getFOVFactor() {
        return this.FOVZoomLevel;
    }

    public static AttachmentType getAttachment(String s) {
        for (AttachmentType attachment : attachments) {
            if (!attachment.shortName.equals(s)) continue;
            return attachment;
        }
        return null;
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
        return 100.0f;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public ModelBase GetModel() {
        return this.model;
    }
}

