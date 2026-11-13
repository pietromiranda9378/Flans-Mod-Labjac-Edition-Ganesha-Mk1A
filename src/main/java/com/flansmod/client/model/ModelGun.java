/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.OpenGlHelper
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.EnumMeleeAnimation;
import com.flansmod.client.tmt.ModelRendererTurbo;
import com.flansmod.common.vector.Vector3f;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

public class ModelGun
extends ModelBase {
    public ModelRendererTurbo[] gunModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] backpackModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] defaultBarrelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] defaultScopeModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] defaultStockModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] defaultGripModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] defaultGadgetModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel2 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel3 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel4 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel5 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel6 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel7 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel8 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel9 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] ammoModel10 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] extraAmmoModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] partialAmmoModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] fullammoModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] fullammoModel2 = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] revolverBarrelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] revolver2BarrelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] breakActionModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] altbreakActionModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] slideModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] altslideModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] pumpModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] chargeModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] altpumpModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] boltActionModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] minigunBarrelModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] leverActionModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] hammerModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] althammerModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[] enBlocClipModel = new ModelRendererTurbo[0];
    public Vector3f minigunBarrelOrigin = new Vector3f();
    public Vector3f barrelAttachPoint = new Vector3f();
    public Vector3f scopeAttachPoint = new Vector3f();
    public Vector3f stockAttachPoint = new Vector3f();
    public Vector3f gripAttachPoint = new Vector3f();
    public Vector3f gadgetAttachPoint = new Vector3f();
    public Vector3f slideAttachPoint = new Vector3f();
    public Vector3f pumpAttachPoint = new Vector3f();
    public Vector3f accessoryAttachPoint = new Vector3f();
    public Vector3f defaultBarrelFlashPoint = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f muzzleFlashPoint = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean hasFlash = false;
    public boolean hasSmoke = false;
    public boolean hasChamberSmoke = false;
    public boolean hasEnbloc = false;
    public boolean hasArms = false;
    public boolean enableNewArm = false;
    public Vector3f leftArmPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f leftArmRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f leftArmScale = new Vector3f(1.0f, 1.0f, 1.0f);
    public Vector3f rightArmPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f rightArmRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f rightArmScale = new Vector3f(1.0f, 1.0f, 1.0f);
    public Vector3f rightArmReloadPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f rightArmReloadRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f leftArmReloadPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f leftArmReloadRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f rightArmChargePos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f rightArmChargeRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f leftArmChargePos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f leftArmChargeRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f stagedrightArmReloadPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f stagedrightArmReloadRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f stagedleftArmReloadPos = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f stagedleftArmReloadRot = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean rightHandAmmo = false;
    public boolean leftHandAmmo = false;
    public float gunSlideDistance = 0.25f;
    public float altgunSlideDistance = 0.25f;
    public float RecoilSlideDistance = 0.125f;
    public float RotateSlideDistance = -3.0f;
    public float ShakeDistance = 0.0f;
    public float recoilAmount = 0.33f;
    public float slideSpeed = 0.1f;
    public int recoilTime = 20;
    public float startTime;
    public float loopTime;
    public float endTime;
    public Vector3f casingAnimDistance = new Vector3f(0.0f, 0.0f, 16.0f);
    public Vector3f casingAnimSpread = new Vector3f(2.0f, 4.0f, 4.0f);
    public int casingAnimTime = 20;
    public Vector3f casingRotateVector = new Vector3f(0.1f, 1.0f, 0.1f);
    public Vector3f casingAttachPoint = new Vector3f(0.0f, 0.0f, 0.0f);
    public int casingDelay = 0;
    public boolean fancyCasings = false;
    public float casingGravity = 0.015f;
    public float casingDrag = 0.98f;
    public float casingLife = 80.0f;
    public float caseScale = 1.0f;
    public float flashScale = 1.0f;
    public float muzzleSmokeScale = 0.1f;
    public float muzzleSmokeScaleEx = 8.0E-4f;
    public float muzzleSmokeVanishConst = 0.93f;
    public boolean muzzleSmokeFreeRotate = true;
    public Vector3f muzzleSmokeOffset = new Vector3f(-0.15f, 0.0f, 0.0f);
    public float chamberSmokeScale = 0.1f;
    public float chamberSmokeScaleEx = 8.0E-4f;
    public float chamberSmokeVanishConst = 0.93f;
    public boolean chamberSmokeFreeRotate = true;
    public Vector3f chamberSmokePoint = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f chamberSmokeVelocity = new Vector3f(0.0f, -0.0015f, 0.0f);
    public Vector3f chamberSmokeRandomVelocity = new Vector3f(0.001f, 0.001f, 0.001f);
    public float chargeHandleDistance = 0.0f;
    public int chargeDelay = 0;
    public int chargeDelayAfterReload = 0;
    public int chargeTime = 1;
    public ModelRendererTurbo[] bulletCounterModel = new ModelRendererTurbo[0];
    public ModelRendererTurbo[][] advBulletCounterModel = new ModelRendererTurbo[0][0];
    public boolean countOnRightHandSide = false;
    public boolean isBulletCounterActive;
    public boolean isAdvBulletCounterActive = false;
    public ModelRendererTurbo[][] ammoCounterModel = new ModelRendererTurbo[0][0];
    public ModelRendererTurbo[] feedStripModel = new ModelRendererTurbo[0];
    public boolean hasFeedStrip = false;
    public float feedStripMovePerRound = 1.0f;
    public Vector3f feedStripMoveVector = new Vector3f(0.0f, 0.0f, 0.0f);
    public EnumAnimationType animationType = EnumAnimationType.NONE;
    public EnumMeleeAnimation meleeAnimation = EnumMeleeAnimation.DEFAULT;
    public float tiltGunTime = 0.15f;
    public float unloadClipTime = 0.35f;
    public float loadClipTime = 0.35f;
    public float untiltGunTime = 0.15f;
    public boolean scopeIsOnSlide = false;
    public boolean scopeIsOnBreakAction = false;
    public boolean barrelIsOnBreakAction = false;
    public float numBulletsInReloadAnimation = 1.0f;
    public int pumpDelay = 0;
    public int pumpDelayAfterReload = 0;
    public int pumpTime = 1;
    public int hammerDelay = 0;
    public float pumpHandleDistance = 0.25f;
    public Vector3f pumpHandlePoint = new Vector3f();
    public float endLoadedAmmoDistance = 1.0f;
    public float breakActionAmmoDistance = 1.0f;
    public boolean gripIsOnPump = false;
    public boolean gadgetIsOnPump = false;
    public Vector3f barrelBreakPoint = new Vector3f();
    public Vector3f altbarrelBreakPoint = new Vector3f();
    public float revolverFlipAngle = 15.0f;
    public float revolver2FlipAngle = 15.0f;
    public Vector3f revolverFlipPoint = new Vector3f();
    public Vector3f revolver2FlipPoint = new Vector3f();
    public float breakAngle = 45.0f;
    public float altbreakAngle = 45.0f;
    public boolean hasEmptyReload = false;
    public boolean spinningCocking = false;
    public Vector3f spinPoint = new Vector3f();
    public Vector3f hammerSpinPoint = new Vector3f();
    public Vector3f althammerSpinPoint = new Vector3f();
    public float hammerAngle = 75.0f;
    public float althammerAngle = 75.0f;
    public boolean isSingleAction = false;
    public boolean slideLockOnEmpty = false;
    public boolean checkForEmptyGun = false;
    public boolean lefthandPump = false;
    public boolean righthandPump = false;
    public boolean rightHandCharge = false;
    public boolean leftHandCharge = false;
    public boolean rightHandBolt = false;
    public boolean leftHandBolt = false;
    public float boltRotationAngle = 0.0f;
    public float boltCycleDistance = 1.0f;
    public Vector3f boltRotationOffset = new Vector3f(0.0f, 0.0f, 0.0f);
    public float pumpModifier = 4.0f;
    public Vector3f chargeModifier = new Vector3f(8.0f, 4.0f, 4.0f);
    public float gunOffset = 0.0f;
    public float crouchZoom = 0.0f;
    public float zoomOffset = 0.0f;
    public float zoomOffsetY = 0.0f;
    public float zoomOffsetZ = 0.0f;
    public float zoomModifier = 0.0f;
    public float offsetX = 0.0f;
    public float offsetY = 0.0f;
    public float offsetZ = 0.0f;
    public boolean fancyStance = false;
    public Vector3f stanceTranslate = new Vector3f();
    public Vector3f stanceRotate = new Vector3f();
    public Vector3f sprintStanceTranslate = new Vector3f();
    public Vector3f sprintStanceRotate = new Vector3f();
    public float rotateGunVertical = 0.0f;
    public float rotateGunHorizontal = 0.0f;
    public float tiltGun = 0.0f;
    public Vector3f translateGun = new Vector3f(0.0f, 0.0f, 0.0f);
    public float rotateClipVertical = 0.0f;
    public float stagedrotateClipVertical = 0.0f;
    public float rotateClipHorizontal = 0.0f;
    public float stagedrotateClipHorizontal = 0.0f;
    public float tiltClip = 0.0f;
    public float stagedtiltClip = 0.0f;
    public Vector3f translateClip = new Vector3f(0.0f, 0.0f, 0.0f);
    public Vector3f stagedtranslateClip = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean stagedReload = false;
    public float adsEffectMultiplier = 1.0f;
    public float ammoSwapAnimationTime = 0.5f;
    public boolean rotateAmmo = false;
    public float rotateAmmoRevolutions = 1.0f;
    public Vector3f thirdPersonOffset = new Vector3f();
    public Vector3f itemFrameOffset = new Vector3f();
    public Vector3f rotationToolOffset = new Vector3f(0.0f, 0.0f, 0.0f);
    private static float lightmapLastX;
    private static float lightmapLastY;
    private static boolean optifineBreak;

    public static void glowOn() {
        ModelGun.glowOn(15);
    }

    public static void glowOn(int glow) {
        GL11.glPushAttrib((int)64);
        GL11.glPushAttrib((int)16384);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3008);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)2896);
        try {
            lightmapLastX = OpenGlHelper.lastBrightnessX;
            lightmapLastY = OpenGlHelper.lastBrightnessY;
        }
        catch (NoSuchFieldError e) {
            optifineBreak = true;
        }
        float glowRatioX = Math.min((float)glow / 15.0f * 240.0f + lightmapLastX, 240.0f);
        float glowRatioY = Math.min((float)glow / 15.0f * 240.0f + lightmapLastY, 240.0f);
        if (!optifineBreak) {
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)glowRatioX, (float)glowRatioY);
        }
    }

    public static void glowOff() {
        if (!optifineBreak) {
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)lightmapLastX, (float)lightmapLastY);
        }
        GL11.glPopAttrib();
        GL11.glPopAttrib();
    }

    public void renderGun(float f) {
        this.render(this.gunModel, f);
    }

    public void renderSlide(float f) {
        this.render(this.slideModel, f);
    }

    public void renderaltSlide(float f) {
        this.render(this.altslideModel, f);
    }

    public void renderPump(float f) {
        this.render(this.pumpModel, f);
    }

    public void renderaltPump(float f) {
        this.render(this.altpumpModel, f);
    }

    public void renderBoltAction(float f) {
        this.render(this.boltActionModel, f);
    }

    public void renderCharge(float f) {
        this.render(this.chargeModel, f);
    }

    public void renderDefaultScope(float f) {
        this.render(this.defaultScopeModel, f);
    }

    public void renderDefaultBarrel(float f) {
        this.render(this.defaultBarrelModel, f);
    }

    public void renderDefaultStock(float f) {
        this.render(this.defaultStockModel, f);
    }

    public void renderDefaultGrip(float f) {
        this.render(this.defaultGripModel, f);
    }

    public void renderDefaultGadget(float f) {
        this.render(this.defaultGadgetModel, f);
    }

    public void renderAmmo(float f) {
        this.render(this.ammoModel, f);
    }

    public void renderAmmo(float f, int ammoModelType) {
        ModelRendererTurbo[] toRender = this.ammoModel;
        if (ammoModelType == 2 && this.ammoModel2 != null && this.ammoModel2.length > 0) {
            toRender = this.ammoModel2;
        } else if (ammoModelType == 3 && this.ammoModel3 != null && this.ammoModel3.length > 0) {
            toRender = this.ammoModel3;
        } else if (ammoModelType == 4 && this.ammoModel4 != null && this.ammoModel4.length > 0) {
            toRender = this.ammoModel4;
        } else if (ammoModelType == 5 && this.ammoModel5 != null && this.ammoModel5.length > 0) {
            toRender = this.ammoModel5;
        } else if (ammoModelType == 6 && this.ammoModel6 != null && this.ammoModel6.length > 0) {
            toRender = this.ammoModel6;
        } else if (ammoModelType == 7 && this.ammoModel7 != null && this.ammoModel7.length > 0) {
            toRender = this.ammoModel7;
        } else if (ammoModelType == 8 && this.ammoModel8 != null && this.ammoModel8.length > 0) {
            toRender = this.ammoModel8;
        } else if (ammoModelType == 9 && this.ammoModel9 != null && this.ammoModel9.length > 0) {
            toRender = this.ammoModel9;
        } else if (ammoModelType == 10 && this.ammoModel10 != null && this.ammoModel10.length > 0) {
            toRender = this.ammoModel10;
        }
        this.render(toRender, f);
    }

    public void renderFeedStrip(float f) {
        this.render(this.feedStripModel, f);
    }

    public void renderAmmoCounter(float f, int numRounds, boolean rhs) {
        int bulletsToRender = Math.min(numRounds, this.ammoCounterModel.length);
        if (!rhs) {
            for (int i = 0; i < bulletsToRender; ++i) {
                ModelRendererTurbo[] bulletParts;
                for (ModelRendererTurbo part : bulletParts = this.ammoCounterModel[i]) {
                    if (part == null) continue;
                    part.func_78785_a(f);
                }
            }
        } else {
            for (int i = this.ammoCounterModel.length - bulletsToRender; i < this.ammoCounterModel.length; ++i) {
                ModelRendererTurbo[] bulletParts;
                for (ModelRendererTurbo part : bulletParts = this.ammoCounterModel[i]) {
                    if (part == null) continue;
                    part.func_78785_a(f);
                }
            }
        }
    }

    public void renderfullAmmo(float f, int ammoModelType) {
        ModelRendererTurbo[] toRender = this.fullammoModel;
        if (ammoModelType == 2 && this.fullammoModel2 != null && this.fullammoModel2.length > 0) {
            toRender = this.fullammoModel2;
        }
        this.render(toRender, f);
    }

    public void renderExtraAmmo(float f) {
        this.render(this.extraAmmoModel, f);
    }

    public void renderPartialAmmo(float f) {
        this.render(this.partialAmmoModel, f);
    }

    public void renderMinigunBarrel(float f) {
        this.render(this.minigunBarrelModel, f);
    }

    public void renderRevolverBarrel(float f) {
        this.render(this.revolverBarrelModel, f);
    }

    public void renderRevolver2Barrel(float f) {
        this.render(this.revolver2BarrelModel, f);
    }

    public void renderBreakAction(float f) {
        this.render(this.breakActionModel, f);
    }

    public void renderaltBreakAction(float f) {
        this.render(this.altbreakActionModel, f);
    }

    public void renderHammer(float f) {
        this.render(this.hammerModel, f);
    }

    public void renderaltHammer(float f) {
        this.render(this.althammerModel, f);
    }

    public void renderEnBlocClip(float f) {
        this.render(this.enBlocClipModel, f);
    }

    public void renderBulletCounter(float f, int k) {
        for (int i = 0; i < this.bulletCounterModel.length; ++i) {
            if (i != k) continue;
            ModelGun.glowOn();
            this.bulletCounterModel[i].func_78785_a(f);
            ModelGun.glowOff();
        }
    }

    public void renderAdvBulletCounter(float f, int k, boolean rhs) {
        int i;
        char[] count = String.valueOf(k).toCharArray();
        int[] digits = new int[count.length];
        for (i = 0; i < count.length; ++i) {
            if (!rhs) {
                digits[i] = count[i] - 48;
                continue;
            }
            digits[digits.length - 1 - i] = count[i] - 48;
        }
        for (i = 0; i < digits.length; ++i) {
            for (int j = 0; j < this.advBulletCounterModel[i].length; ++j) {
                if (digits[i] != j) continue;
                ModelGun.glowOn();
                this.advBulletCounterModel[i][j].func_78785_a(f);
                ModelGun.glowOff();
            }
        }
    }

    protected void render(ModelRendererTurbo[] models, float f) {
        for (ModelRendererTurbo model : models) {
            if (model == null) continue;
            model.func_78785_a(f);
        }
    }

    public void flipAll() {
        this.flip(this.gunModel);
        this.flip(this.defaultBarrelModel);
        this.flip(this.defaultScopeModel);
        this.flip(this.defaultStockModel);
        this.flip(this.defaultGripModel);
        this.flip(this.defaultGadgetModel);
        this.flip(this.ammoModel);
        this.flip(this.ammoModel2);
        this.flip(this.ammoModel3);
        this.flip(this.ammoModel4);
        this.flip(this.ammoModel5);
        this.flip(this.ammoModel6);
        this.flip(this.ammoModel7);
        this.flip(this.ammoModel8);
        this.flip(this.ammoModel9);
        this.flip(this.ammoModel10);
        this.flip(this.extraAmmoModel);
        this.flip(this.partialAmmoModel);
        this.flip(this.fullammoModel);
        this.flip(this.fullammoModel2);
        this.flip(this.slideModel);
        this.flip(this.altslideModel);
        this.flip(this.pumpModel);
        this.flip(this.altpumpModel);
        this.flip(this.boltActionModel);
        this.flip(this.chargeModel);
        this.flip(this.minigunBarrelModel);
        this.flip(this.revolverBarrelModel);
        this.flip(this.revolver2BarrelModel);
        this.flip(this.breakActionModel);
        this.flip(this.altbreakActionModel);
        this.flip(this.hammerModel);
        this.flip(this.althammerModel);
        this.flip(this.enBlocClipModel);
        this.flip(this.feedStripModel);
        this.flip(this.bulletCounterModel);
        for (ModelRendererTurbo[] mod : this.advBulletCounterModel) {
            this.flip(mod);
        }
        for (ModelRendererTurbo[] mod : this.ammoCounterModel) {
            this.flip(mod);
        }
    }

    protected void flip(ModelRendererTurbo[] model) {
        for (ModelRendererTurbo part : model) {
            part.doMirror(false, true, true);
            part.func_78793_a(part.field_78800_c, -part.field_78797_d, -part.field_78798_e);
        }
    }

    public void translateAll(float x, float y, float z) {
        this.translate(this.gunModel, x, y, z);
        this.translate(this.defaultBarrelModel, x, y, z);
        this.translate(this.defaultScopeModel, x, y, z);
        this.translate(this.defaultStockModel, x, y, z);
        this.translate(this.defaultGripModel, x, y, z);
        this.translate(this.defaultGadgetModel, x, y, z);
        this.translate(this.ammoModel, x, y, z);
        this.translate(this.ammoModel2, x, y, z);
        this.translate(this.ammoModel3, x, y, z);
        this.translate(this.ammoModel4, x, y, z);
        this.translate(this.ammoModel5, x, y, z);
        this.translate(this.ammoModel6, x, y, z);
        this.translate(this.ammoModel7, x, y, z);
        this.translate(this.ammoModel8, x, y, z);
        this.translate(this.ammoModel9, x, y, z);
        this.translate(this.ammoModel10, x, y, z);
        this.translate(this.extraAmmoModel, x, y, z);
        this.translate(this.partialAmmoModel, x, y, z);
        this.translate(this.fullammoModel, x, y, z);
        this.translate(this.fullammoModel2, x, y, z);
        this.translate(this.slideModel, x, y, z);
        this.translate(this.altslideModel, x, y, z);
        this.translate(this.pumpModel, x, y, z);
        this.translate(this.altpumpModel, x, y, z);
        this.translate(this.boltActionModel, x, y, z);
        this.translate(this.chargeModel, x, y, z);
        this.translate(this.minigunBarrelModel, x, y, z);
        this.translate(this.revolverBarrelModel, x, y, z);
        this.translate(this.revolver2BarrelModel, x, y, z);
        this.translate(this.breakActionModel, x, y, z);
        this.translate(this.altbreakActionModel, x, y, z);
        this.translate(this.hammerModel, x, y, z);
        this.translate(this.althammerModel, x, y, z);
        this.translate(this.enBlocClipModel, x, y, z);
        this.translate(this.feedStripModel, x, y, z);
        this.translate(this.bulletCounterModel, x, y, z);
        for (ModelRendererTurbo[] mod : this.advBulletCounterModel) {
            this.translate(mod, x, y, z);
        }
        for (ModelRendererTurbo[] mod : this.ammoCounterModel) {
            this.translate(mod, x, y, z);
        }
    }

    protected void translate(ModelRendererTurbo[] model, float x, float y, float z) {
        for (ModelRendererTurbo mod : model) {
            mod.field_78800_c += x;
            mod.field_78797_d += y;
            mod.field_78798_e += z;
        }
    }

    static {
        optifineBreak = false;
    }
}

