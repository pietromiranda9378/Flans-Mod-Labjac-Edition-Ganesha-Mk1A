/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.GunSmoke;
import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketGunState;
import com.flansmod.common.vector.Vector3f;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.item.ItemStack;

public class GunAnimations {
    public static GunAnimations defaults = new GunAnimations();
    public boolean isGunEmpty;
    public boolean isGunEmptyAlt;
    public int suppressEmptySlideTicks = 0;
    public boolean keepSlideLockedDuringReload = false;
    public boolean createMuzzleSmoke = false;
    public boolean createChamberSmoke = false;
    public GunSmoke[] muzzleSmokeList = new GunSmoke[16];
    public int currentMuzzleSmokeIndex = 0;
    public static int reloadTimeLeft = 0;
    public int lastRenderedAmmoModelType = 1;
    public int preReloadAmmoModelType = 1;
    public boolean wasReloading = false;
    public int predictedPostReloadAmmoModelType = 1;
    public boolean hasPredictedPostReloadAmmoModelType = false;
    public int lastNonEmptyAmmoModelType = 1;
    public int cachedLoadedAmmoModelType = 1;
    public float gunRecoil = 0.0f;
    public float lastGunRecoil = 0.0f;
    public float recoilAmount = 0.33f;
    public float recoilProgress = 1.0f;
    public float lastRecoilProgress = 1.0f;
    public boolean startRecoil = false;
    public int timeToRecoil = 20;
    public float gunSlide = 0.0f;
    public float lastGunSlide = 0.0f;
    public int timeUntilPump = 0;
    public int timeToPumpFor = 0;
    public float pumped = -1.0f;
    public float lastPumped = -1.0f;
    public boolean pumping = false;
    public int timeUntilCharge = 0;
    public int timeToChargeFor = 0;
    public float charged = -1.0f;
    public float lastCharged = -1.0f;
    public boolean charging = false;
    public boolean singlesReload = false;
    public boolean loopReload = false;
    public float slideSpeed = 0.1f;
    public boolean secondaryModeSwitching = false;
    public boolean switchingToSecondary = false;
    public float secondaryModeSwitchTime = 1.0f;
    public float secondaryModeSwitchProgress = 0.0f;
    public float lastSecondaryModeSwitchProgress = 0.0f;
    public float switchAnimationProgress = 0.0f;
    public float switchAnimationLength = 0.0f;
    public static int lastInventorySlot = -1;
    public float runningStanceAnimationProgress = 0.0f;
    public float runningStanceAnimationLength = 4.0f;
    public Vector3f sprintingStance;
    public int stanceTimer = 0;
    public boolean reloading = false;
    public float reloadAnimationTime = 0.0f;
    public float reloadAnimationProgress = 0.0f;
    public float lastReloadAnimationProgress = 0.0f;
    public int reloadAmmoCount = 1;
    public float minigunBarrelRotation = 0.0f;
    public float minigunBarrelRotationSpeed = 0.0f;
    public int muzzleFlashTime = 0;
    public int flashInt = 0;
    public int timeUntilCasing = 0;
    public int casingStage = 0;
    public int lastCasingStage = 0;
    public boolean createCasing = false;
    public float hammerRotation = 0.0f;
    public float althammerRotation = 0.0f;
    public int timeUntilPullback = 0;
    public float gunPullback = -1.0f;
    public float lastGunPullback = -1.0f;
    public boolean isFired = false;
    public Vector3f casingRandom = new Vector3f(0.0f, 0.0f, 0.0f);
    public boolean tacticalReload = false;
    public int meleeAnimationProgress = 0;
    public int meleeAnimationLength = 0;
    public int meleeLeftAnimationProgress = 0;
    public int meleeLeftAnimationLength = 0;
    public int meleeRightAnimationProgress = 0;
    public int meleeRightAnimationLength = 0;
    public int meleeDownAnimationProgress = 0;
    public int meleeDownAnimationLength = 0;
    public float recoil = 0.0f;
    public float antiRecoil = 0.0f;
    public float recoilAngle = 0.0f;
    public Vector3f recoilOffset = new Vector3f();
    public Vector3f recoilVelocity = new Vector3f();

    public GunAnimations() {
        for (int i = 0; i < this.muzzleSmokeList.length; ++i) {
            this.muzzleSmokeList[i] = new GunSmoke();
        }
    }

    public void update() {
        boolean slideLockedEmpty;
        if (reloadTimeLeft > 0) {
            --reloadTimeLeft;
        }
        FlansModClient.reloadStart = reloadTimeLeft == 1;
        this.lastPumped = this.pumped;
        this.lastCharged = this.charged;
        this.lastGunPullback = this.gunPullback;
        this.lastCasingStage = this.casingStage;
        if (this.timeUntilPump > 0) {
            --this.timeUntilPump;
            if (this.timeUntilPump == 0) {
                this.pumping = true;
                this.pumped = -1.0f;
                this.lastPumped = -1.0f;
                FlansModClient.shotState = 1;
            }
        }
        if (this.timeUntilCharge > 0) {
            --this.timeUntilCharge;
            if (this.timeUntilCharge == 0) {
                this.charging = true;
                this.charged = -1.0f;
                this.lastCharged = -1.0f;
            }
        }
        for (int i = 0; i < this.muzzleSmokeList.length; ++i) {
            if (this.muzzleSmokeList[i] == null || this.muzzleSmokeList[i].smokeModel == null) continue;
            this.muzzleSmokeList[i].update(0.0f, 0.0f, 0.0f);
        }
        if (this.timeUntilPullback > 0) {
            --this.timeUntilPullback;
            if (this.timeUntilPullback == 0) {
                this.isFired = true;
                this.gunPullback = -1.0f;
                this.lastGunPullback = -1.0f;
            }
        } else {
            this.hammerRotation *= 0.6f;
            this.althammerRotation *= 0.6f;
        }
        if (this.timeUntilCasing > 0) {
            --this.timeUntilCasing;
            if (this.timeUntilCasing == 0) {
                ++this.casingStage;
                this.createCasing = true;
            }
        } else {
            ++this.casingStage;
            if (this.casingStage == 1) {
                this.createCasing = true;
            }
        }
        if (this.muzzleFlashTime > 0) {
            --this.muzzleFlashTime;
        }
        if (this.pumping) {
            this.pumped += 2.0f / (float)this.timeToPumpFor;
            if (this.pumped >= 0.999f) {
                this.pumping = false;
            }
        }
        if (this.charging) {
            this.charged += 2.0f / (float)this.timeToChargeFor;
            if (this.charged >= 0.999f) {
                this.charging = false;
            }
        }
        if (this.isFired) {
            this.gunPullback += 0.5f;
            if (this.gunPullback >= 0.999f) {
                this.isFired = false;
            }
        }
        this.lastGunRecoil = this.gunRecoil;
        if (this.gunRecoil > 0.0f) {
            this.gunRecoil *= 0.7f;
        }
        this.lastRecoilProgress = this.recoilProgress;
        if (this.startRecoil) {
            this.recoilProgress = (float)((double)this.recoilProgress + 1.0 / (11.333400000000001 * (double)(this.timeToRecoil / 20)));
        }
        if (this.startRecoil && this.recoilProgress >= 1.0f) {
            this.startRecoil = false;
        }
        this.lastGunSlide = this.gunSlide;
        boolean bl = slideLockedEmpty = (this.isGunEmpty || this.reloading && this.keepSlideLockedDuringReload) && this.suppressEmptySlideTicks <= 0;
        if (slideLockedEmpty) {
            this.gunSlide = 0.9f;
            this.lastGunSlide = 0.9f;
        } else if (this.gunSlide > 0.9f) {
            this.gunSlide -= this.slideSpeed;
        } else if (this.gunSlide > 0.0f) {
            this.gunSlide *= 0.5f;
        }
        this.lastReloadAnimationProgress = this.reloadAnimationProgress;
        if (this.reloading) {
            this.reloadAnimationProgress += 1.0f / this.reloadAnimationTime;
        }
        if (this.reloading && this.reloadAnimationProgress >= 1.0f) {
            this.reloading = false;
            this.reloadAnimationProgress = 0.0f;
            this.keepSlideLockedDuringReload = false;
            this.suppressEmptySlideTicks = 2;
            this.isGunEmpty = false;
            this.isGunEmptyAlt = false;
            this.gunSlide = 0.0f;
            this.lastGunSlide = 0.0f;
        }
        this.minigunBarrelRotation += this.minigunBarrelRotationSpeed;
        this.minigunBarrelRotationSpeed *= 0.9f;
        if (this.suppressEmptySlideTicks > 0) {
            --this.suppressEmptySlideTicks;
        }
        if (this.meleeAnimationLength > 0) {
            ++this.meleeAnimationProgress;
            if (this.meleeAnimationProgress == this.meleeAnimationLength) {
                this.meleeAnimationLength = 0;
                this.meleeAnimationProgress = 0;
            }
        }
        if (this.switchAnimationProgress > 0.0f) {
            this.switchAnimationProgress += 1.0f;
            if (this.switchAnimationProgress == this.switchAnimationLength) {
                this.switchAnimationLength = 0.0f;
            }
        }
        if (this.runningStanceAnimationProgress > 0.0f && this.runningStanceAnimationProgress < this.runningStanceAnimationLength) {
            this.runningStanceAnimationProgress += 1.0f;
        }
        if (this.stanceTimer > 0) {
            --this.stanceTimer;
        }
        if (this.meleeLeftAnimationLength > 0) {
            ++this.meleeLeftAnimationProgress;
            if (this.meleeLeftAnimationProgress == this.meleeLeftAnimationLength) {
                this.meleeLeftAnimationLength = 0;
                this.meleeLeftAnimationProgress = 0;
            }
        }
        if (this.meleeRightAnimationLength > 0) {
            ++this.meleeRightAnimationProgress;
            if (this.meleeRightAnimationProgress == this.meleeRightAnimationLength) {
                this.meleeRightAnimationLength = 0;
                this.meleeRightAnimationProgress = 0;
            }
        }
        if (this.meleeDownAnimationLength > 0) {
            ++this.meleeDownAnimationProgress;
            if (this.meleeDownAnimationProgress == this.meleeDownAnimationLength) {
                this.meleeDownAnimationLength = 0;
                this.meleeDownAnimationProgress = 0;
            }
        }
        this.lastSecondaryModeSwitchProgress = this.secondaryModeSwitchProgress;
        if (this.secondaryModeSwitching) {
            this.secondaryModeSwitchProgress += 1.0f / this.secondaryModeSwitchTime;
            if (this.secondaryModeSwitchProgress >= 1.0f) {
                this.secondaryModeSwitchProgress = 1.0f;
                this.secondaryModeSwitching = false;
            }
        }
    }

    public void onGunEmpty(boolean atLastBullet) {
        this.isGunEmpty = atLastBullet;
    }

    public void onGunEmptyAlt(boolean atLastBullet) {
        this.isGunEmptyAlt = atLastBullet;
    }

    public void doShoot(int pumpDelay, int pumpTime, int hammerDelay, float hammerAngle, float althammerAngle, int casingDelay, int recoilTime) {
        Random r = new Random();
        this.lastGunRecoil = this.gunRecoil += this.recoilAmount;
        this.startRecoil = true;
        this.recoilProgress = 0.0f;
        this.lastRecoilProgress = 0.0f;
        this.createMuzzleSmoke = true;
        this.createChamberSmoke = true;
        this.minigunBarrelRotationSpeed += 2.0f;
        this.gunSlide = 1.0f;
        this.lastGunSlide = 1.0f;
        this.timeUntilPump = pumpDelay;
        this.timeToPumpFor = pumpTime;
        this.timeUntilPullback = hammerDelay;
        this.timeUntilCasing = casingDelay;
        this.hammerRotation = hammerAngle;
        this.althammerRotation = althammerAngle;
        this.timeToRecoil = recoilTime;
        this.muzzleFlashTime = 2;
        this.stanceTimer = 5;
        int High = 3;
        int Low = -1;
        int result = r.nextInt(High - Low) + Low;
        if (result == -1) {
            result = 0;
        }
        if (result == 3) {
            result = 2;
        }
        this.flashInt = result;
        this.casingRandom.x = r.nextFloat() * 2.0f - 1.0f;
        this.casingRandom.y = r.nextFloat() * 2.0f - 1.0f;
        this.casingRandom.z = r.nextFloat() * 2.0f - 1.0f;
        this.casingStage = 0;
        this.createCasing = false;
        if (pumpDelay == 0) {
            FlansModClient.shotState = 1;
        }
    }

    public void doReload(int reloadTime, int pumpDelay, int pumpTime, int chargeDelay, int chargeTime, int ammoCount, boolean single, boolean isTactical, boolean loop, int loopAmmoCount) {
        this.reloading = true;
        this.reloadAnimationProgress = 0.0f;
        this.lastReloadAnimationProgress = 0.0f;
        this.secondaryModeSwitchProgress = 0.0f;
        this.lastSecondaryModeSwitchProgress = 0.0f;
        this.reloadAnimationTime = reloadTime;
        this.timeUntilPump = pumpDelay;
        this.timeToPumpFor = pumpTime;
        this.timeUntilCharge = chargeDelay;
        this.timeToChargeFor = chargeTime;
        this.loopReload = loop;
        this.reloadAmmoCount = loop ? loopAmmoCount : ammoCount;
        this.singlesReload = single;
        FlansModClient.lastBulletReload = ammoCount - 1;
        FlansModClient.lastLoopReloadSoundIndex = -1;
        FlansModClient.playedReloadEndSound = false;
        this.tacticalReload = isTactical;
        if (FlansModClient.currentScope != null) {
            ItemStack gunStack;
            Minecraft mc = Minecraft.func_71410_x();
            FlansModClient.currentScope = null;
            FlansModClient.lastZoomLevel = 0.0f;
            mc.field_71474_y.field_74341_c = FlansModClient.originalMouseSensitivity;
            mc.field_71474_y.field_74320_O = FlansModClient.originalThirdPerson;
            EntityClientPlayerMP player = mc.field_71439_g;
            if (player != null && (gunStack = player.func_71045_bC()) != null && gunStack.func_77973_b() instanceof ItemGun) {
                ((ItemGun)gunStack.func_77973_b()).isScoped = false;
            }
            FlansMod.getPacketHandler().sendToServer(new PacketGunState(false));
        }
    }

    public void doMelee(int meleeTime) {
        this.meleeAnimationLength = meleeTime;
    }

    public void doMeleeLeft(int meleeLeftTime) {
        if (this.meleeAnimationLength != 0 || this.meleeRightAnimationLength != 0 || this.meleeDownAnimationLength == 0) {
            // empty if block
        }
        this.meleeLeftAnimationLength = meleeLeftTime;
    }

    public void doMeleeRight(int meleeRightTime) {
        if (this.meleeAnimationLength != 0 || this.meleeLeftAnimationLength != 0 || this.meleeDownAnimationLength == 0) {
            // empty if block
        }
        this.meleeRightAnimationLength = meleeRightTime;
    }

    public void doMeleeDown(int meleeDownTime) {
        if (this.meleeAnimationLength != 0 || this.meleeLeftAnimationLength != 0 || this.meleeRightAnimationLength == 0) {
            // empty if block
        }
        this.meleeDownAnimationLength = meleeDownTime;
    }

    public void doSecondaryModeSwitch(float time, boolean toSecondary) {
        this.secondaryModeSwitching = true;
        this.switchingToSecondary = toSecondary;
        this.secondaryModeSwitchTime = Math.max(1.0f, time);
        this.secondaryModeSwitchProgress = 0.0f;
        this.lastSecondaryModeSwitchProgress = 0.0f;
    }

    private float rand() {
        return (float)((Math.random() - 0.5) * 0.1);
    }
}

