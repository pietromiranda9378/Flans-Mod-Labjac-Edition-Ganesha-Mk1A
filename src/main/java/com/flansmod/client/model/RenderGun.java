/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.IItemRenderer
 *  net.minecraftforge.client.IItemRenderer$ItemRenderType
 *  net.minecraftforge.client.IItemRenderer$ItemRendererHelper
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.PictureInPictureEffect;
import com.flansmod.client.model.EnumAnimationType;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.client.model.GunCase;
import com.flansmod.client.model.GunSmoke;
import com.flansmod.client.model.ModelAttachment;
import com.flansmod.client.model.ModelCasing;
import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.model.ModelFlash;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.model.ModelRotateTool;
import com.flansmod.client.model.RenderArms;
import com.flansmod.client.model.SinglesReloadStage;
import com.flansmod.client.model.animation.gltf.AnimationResourceHandler;
import com.flansmod.client.model.animation.gltf.GLTFAnimationController;
import com.flansmod.client.model.animation.gltf.model.EnumAnimationPart;
import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.EnumFireMode;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.IScope;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.paintjob.Paintjob;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.relauncher.Side;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IItemRenderer;
import org.lwjgl.opengl.GL11;

public class RenderGun
implements IItemRenderer {
    public static float actualZoomProgress;
    public static float actualStanceProgress;
    public static float actualCrouchProgress;
    public static float actualSpringProgress;
    private static TextureManager renderEngine;
    public static float smoothing;

    public boolean handleRenderType(ItemStack item, IItemRenderer.ItemRenderType type) {
        switch (type) {
            case ENTITY: {
                if (!Minecraft.func_71410_x().field_71474_y.field_74347_j) {
                    return false;
                }
            }
            case EQUIPPED: 
            case EQUIPPED_FIRST_PERSON: {
                return item != null && item.func_77973_b() instanceof ItemGun && ((ItemGun)item.func_77973_b()).type.model != null;
            }
        }
        return false;
    }

    public boolean shouldUseRenderHelper(IItemRenderer.ItemRenderType type, ItemStack item, IItemRenderer.ItemRendererHelper helper) {
        return false;
    }

    public void renderItem(IItemRenderer.ItemRenderType type, ItemStack item, Object ... data) {
        EntityLivingBase entity;
        if (!(item.func_77973_b() instanceof ItemGun)) {
            return;
        }
        GunType gunType = ((ItemGun)item.func_77973_b()).type;
        if (gunType == null) {
            return;
        }
        ModelGun model = gunType.model;
        if (model == null) {
            return;
        }
        GunAnimations animations = type == IItemRenderer.ItemRenderType.ENTITY ? new GunAnimations() : FlansModClient.getGunAnimations((EntityLivingBase)data[1], false);
        this.setupGunRender(type, item, gunType, animations, false, data);
        if (gunType.getOneHanded() && type == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON && (entity = (EntityLivingBase)data[1]) instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)entity;
            PlayerData playerData = PlayerHandler.getPlayerData(player, Side.CLIENT);
            if (playerData.offHandGunSlot != 0) {
                ItemStack offHandItem;
                animations = (GunAnimations)FlansModClient.gunAnimationsLeft.get(data[1]);
                if (animations == null) {
                    animations = new GunAnimations();
                    FlansModClient.gunAnimationsLeft.put((EntityLivingBase)data[1], animations);
                }
                if ((offHandItem = player.field_71071_by.func_70301_a(playerData.offHandGunSlot - 1)) == null || !(offHandItem.func_77973_b() instanceof ItemGun)) {
                    return;
                }
                GunType offHandGunType = ((ItemGun)offHandItem.func_77973_b()).type;
                if (!offHandGunType.getOneHanded()) {
                    return;
                }
                this.setupGunRender(type, offHandItem, offHandGunType, animations, true, data);
            }
        }
    }

    public void renderOffHandGun(EntityPlayer player, ItemStack offHandItemStack) {
        GunType offHandGunType;
        GunAnimations animations = (GunAnimations)FlansModClient.gunAnimationsLeft.get(player);
        if (animations == null) {
            animations = new GunAnimations();
            FlansModClient.gunAnimationsLeft.put(player, animations);
        }
        if (!(offHandGunType = ((ItemGun)offHandItemStack.func_77973_b()).type).getOneHanded()) {
            return;
        }
        this.setupGunRender(IItemRenderer.ItemRenderType.EQUIPPED, offHandItemStack, offHandGunType, animations, true, player);
    }

    private void setupGunRender(IItemRenderer.ItemRenderType type, ItemStack item, GunType gunType, GunAnimations animations, boolean offHand, Object ... data) {
        float f = 0.0625f;
        ModelGun model = gunType.model;
        GL11.glPushMatrix();
        if (type == IItemRenderer.ItemRenderType.ENTITY) {
            this.renderEntityMovement(model, data);
        } else if (type == IItemRenderer.ItemRenderType.EQUIPPED) {
            this.renderEquippedMovement(model, offHand);
        } else if (type == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
            this.renderEquippedFirstPersonMovement(gunType, item, model, offHand, animations);
        }
        this.renderGunModel(item, gunType, f, model, animations, type);
        GL11.glPopMatrix();
    }

    private void renderEntityMovement(ModelGun model, Object ... data) {
        EntityItem entity = (EntityItem)data[1];
        GL11.glRotatef((float)((float)entity.field_70292_b + (entity.field_70292_b == 0 ? 0.0f : smoothing)), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glTranslatef((float)(-0.2f + model.itemFrameOffset.x), (float)(0.2f + model.itemFrameOffset.y), (float)(0.1f + model.itemFrameOffset.z));
    }

    private void renderEquippedMovement(ModelGun model, boolean offHand) {
        if (offHand) {
            GL11.glRotatef((float)-70.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)48.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)105.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)-0.1f, (float)-0.22f, (float)-0.15f);
        } else {
            GL11.glRotatef((float)35.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)-5.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)0.75f, (float)-0.22f, (float)-0.08f);
            GL11.glScalef((float)1.0f, (float)1.0f, (float)-1.0f);
        }
        GL11.glTranslatef((float)model.thirdPersonOffset.x, (float)model.thirdPersonOffset.y, (float)model.thirdPersonOffset.z);
    }

    private void renderEquippedFirstPersonMovement(GunType gunType, ItemStack item, ModelGun model, boolean offHand, GunAnimations animations) {
        AttachmentType grip;
        boolean secondaryAnimAllowed;
        boolean sprinting;
        int flip = offHand ? -1 : 1;
        IScope scope = gunType.getCurrentScope(item);
        AttachmentType scopeAttachment = gunType.getScope(item);
        boolean calibrationAdsLock = FlansModClient.ironSightCalibration && FlansModClient.ironSightCalibrationAdsLock;
        float adsSwitch = calibrationAdsLock ? 1.0f : FlansModClient.lastZoomProgress + (FlansModClient.zoomProgress - FlansModClient.lastZoomProgress) * smoothing;
        boolean crouching = FlansModClient.zoomProgress + 0.1f > 0.9f && ItemGun.crouching && !animations.reloading;
        boolean bl = sprinting = FlansModClient.zoomProgress + 0.1f < 0.2f && ItemGun.sprinting && !animations.reloading && !ItemGun.shooting && model.fancyStance;
        if (offHand) {
            GL11.glTranslatef((float)0.0f, (float)-0.2f, (float)0.32f);
            GL11.glRotatef((float)3.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)4.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)0.15f, (float)0.2f, (float)-0.8f);
        }
        float mouseOffsetX = FlansModClient.lastMouseOffsetX + (FlansModClient.mouseOffsetX - FlansModClient.lastMouseOffsetX) * smoothing;
        float mouseOffsetY = FlansModClient.lastMouseOffsetY + (FlansModClient.mouseOffsetY - FlansModClient.lastMouseOffsetY) * smoothing;
        if (calibrationAdsLock) {
            mouseOffsetX = 0.0f;
            mouseOffsetY = 0.0f;
        }
        float adsSwayMultiplier = 1.0f - adsSwitch * 0.925f;
        mouseOffsetX *= 5.0f * adsSwayMultiplier;
        mouseOffsetY *= 5.0f * adsSwayMultiplier;
        actualZoomProgress = calibrationAdsLock ? 1.0f : FlansModClient.lastZoomProgress + (FlansModClient.zoomProgress - FlansModClient.lastZoomProgress) * (float)Math.sin(smoothing);
        actualStanceProgress = FlansModClient.lastStanceProgress + (FlansModClient.stanceProgress - FlansModClient.lastStanceProgress) * (float)Math.sin(smoothing);
        actualCrouchProgress = FlansModClient.lastCrouchProgress + (FlansModClient.crouchProgress - FlansModClient.lastCrouchProgress) * (float)Math.sin(smoothing);
        actualSpringProgress = FlansModClient.lastJumpProgress + (FlansModClient.jumpProgress - FlansModClient.lastJumpProgress) * smoothing;
        float rand = calibrationAdsLock ? 0.0f : (float)Math.sin((double)System.currentTimeMillis() / 1000.0) * (1.0f - (actualZoomProgress *= model.adsEffectMultiplier));
        GL11.glRotatef((float)(25.0f - 5.0f * actualZoomProgress + model.stanceRotate.z * actualStanceProgress), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)(model.stanceRotate.x * actualStanceProgress), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(-5.0f + model.stanceRotate.y * actualStanceProgress), (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)5.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)-5.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glTranslatef((float)(model.stanceTranslate.x * actualStanceProgress), (float)(-0.03f * actualZoomProgress + model.stanceTranslate.y * actualStanceProgress), (float)(model.stanceTranslate.z * actualStanceProgress));
        GL11.glTranslatef((float)(0.15f + model.offsetX), (float)(0.2f + model.offsetY + (0.205f - model.offsetY) * actualZoomProgress), (float)(-0.8f + model.offsetZ - (0.205f + model.offsetZ) * actualZoomProgress));
        GL11.glRotatef((float)(4.5f * actualZoomProgress), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslatef((float)((model.crouchZoom + model.zoomModifier) * actualZoomProgress), (float)((model.zoomOffsetY - 0.03f) * actualZoomProgress), (float)(model.zoomOffsetZ * actualZoomProgress));
        GL11.glTranslatef((float)0.0f, (float)(0.005f * actualSpringProgress), (float)0.0f);
        if (gunType.hasScopeOverlay) {
            GL11.glTranslatef((float)(-0.35f * actualZoomProgress), (float)(-0.05f * actualZoomProgress), (float)0.0f);
        }
        GL11.glTranslatef((float)(rand * 0.005f), (float)(rand * 0.005f), (float)(rand * 0.005f));
        GL11.glRotatef((float)(-mouseOffsetX), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(-mouseOffsetY), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslatef((float)gunType.ironSightOffsetX, (float)gunType.ironSightOffsetY, (float)gunType.ironSightOffsetZ);
        float ironSightBlend = Math.max(0.0f, Math.min(1.0f, actualZoomProgress));
        GL11.glRotatef((float)(gunType.ironSightPitch * ironSightBlend), (float)0.0f, (float)0.0f, (float)1.0f);
        if (FlansModClient.zoomProgress > 0.9f && scope.hasZoomOverlay() && !PictureInPictureEffect.usesModelLens(scope)) {
            GL11.glPopMatrix();
            return;
        }
        if (scopeAttachment != null) {
            float offsetProgress = Math.max(0.0f, Math.min(1.0f, (adsSwitch - 0.3f) / 0.5f));
            GunType.ScopeAlignment scopeAlignment = gunType.getScopeAlignment(scopeAttachment);
            if (scopeAlignment != null) {
                GL11.glTranslatef((float)(scopeAlignment.x * offsetProgress), (float)(scopeAlignment.y * offsetProgress), (float)(scopeAlignment.z * offsetProgress));
                GL11.glRotatef((float)(scopeAlignment.pitch * offsetProgress), (float)0.0f, (float)0.0f, (float)1.0f);
            } else if (model.gunOffset != 0.0f || scopeAttachment.model != null && scopeAttachment.model.renderOffset != 0.0f) {
                float attachmentRenderOffset = scopeAttachment.model == null ? 0.0f : scopeAttachment.model.renderOffset;
                float targetOffset = -attachmentRenderOffset + model.gunOffset / 16.0f;
                GL11.glTranslatef((float)0.0f, (float)(targetOffset * offsetProgress), (float)0.0f);
            }
        }
        if (animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && gunType.switchAnimation == null) {
            this.renderWeaponSwitchMovement(animations);
        }
        if (animations.meleeAnimationProgress > 0 && animations.meleeAnimationProgress < gunType.meleePath.size()) {
            this.renderMeleeMovement(gunType, animations);
        }
        this.renderMountAndBladeMovement(gunType, animations);
        if (model.spinningCocking) {
            GL11.glTranslatef((float)model.spinPoint.x, (float)model.spinPoint.y, (float)model.spinPoint.z);
            float pumped = animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing;
            GL11.glRotatef((float)(pumped * 180.0f + 180.0f), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)(-model.spinPoint.x), (float)(-model.spinPoint.y), (float)(-model.spinPoint.z));
        }
        float effectiveReloadAnimationProgress = animations.lastReloadAnimationProgress + (animations.reloadAnimationProgress - animations.lastReloadAnimationProgress) * smoothing;
        if (Minecraft.func_71410_x().field_71474_y.field_74336_f) {
            RenderGun.applyGunBob(smoothing, 1.0f, (EntityPlayer)Minecraft.func_71410_x().field_71439_g, adsSwitch);
        }
        boolean bl2 = secondaryAnimAllowed = (grip = gunType.getGrip(item)) != null && grip.secondaryFire && grip.hasSecondaryModeAnimations;
        if (gunType.useGLTFAnimation) {
            if (gunType.useGLTFAnimation && gunType.actionAnimation != null && RenderArms.isActionActive(animations)) {
                AnimationResourceHandler.getAnimation(gunType.actionAnimation);
            }
            if (animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && gunType.switchAnimation != null) {
                AnimationResourceHandler.getAnimation(gunType.switchAnimation);
                float effectiveSwitchProgress = MathHelper.func_76131_a((float)((animations.switchAnimationProgress + smoothing) / animations.switchAnimationLength), (float)0.0f, (float)1.0f);
                GLTFAnimationController.playAnimation(effectiveSwitchProgress, EnumAnimationPart.GUN, gunType.switchAnimation, gunType.switchAnimation, false, gunType.modelScale, null);
            } else if (animations.secondaryModeSwitching && secondaryAnimAllowed) {
                String a;
                float effectiveSecondarySwitchProgress = animations.lastSecondaryModeSwitchProgress + (animations.secondaryModeSwitchProgress - animations.lastSecondaryModeSwitchProgress) * smoothing;
                String string = a = animations.switchingToSecondary ? gunType.secondarySwitchAnimation : gunType.secondaryUnSwitchAnimation;
                if (a != null) {
                    AnimationResourceHandler.getAnimation(a);
                    GLTFAnimationController.playAnimation(effectiveSecondarySwitchProgress, EnumAnimationPart.GUN, a, a, false, gunType.modelScale);
                }
            } else if (animations.reloading) {
                if (animations.singlesReload || animations.loopReload && gunType.useLoopReloadAnimation && !gunType.getSecondaryFire(item)) {
                    AnimationResourceHandler.getAnimation(gunType.startAnimation);
                    AnimationResourceHandler.getAnimation(gunType.loopAnimation);
                    AnimationResourceHandler.getAnimation(gunType.endAnimation);
                    RenderGun.playSinglesReloadGLTFOnPart(gunType, animations, model, effectiveReloadAnimationProgress, EnumAnimationPart.GUN, null);
                } else if (gunType.getSecondaryFire(item) && secondaryAnimAllowed && gunType.secondaryReloadAnimation != null) {
                    AnimationResourceHandler.getAnimation(gunType.secondaryReloadAnimation);
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, EnumAnimationPart.GUN, gunType.secondaryReloadAnimation, gunType.secondaryReloadAnimation, false, gunType.modelScale);
                } else if (animations.tacticalReload && gunType.useTacticalReloadAnimation) {
                    AnimationResourceHandler.getAnimation(gunType.tacticalReloadGLTFAnimation);
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, EnumAnimationPart.GUN, gunType.tacticalReloadGLTFAnimation, gunType.tacticalReloadGLTFAnimation);
                } else {
                    AnimationResourceHandler.getAnimation(gunType.gLTFAnimation);
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, EnumAnimationPart.GUN, gunType.gLTFAnimation, gunType.gLTFAnimation);
                }
            }
        }
        if (animations.reloading && !gunType.useGLTFAnimation) {
            this.renderReloadMovement(animations, model, gunType, item, flip);
        }
    }

    private void renderWeaponSwitchMovement(GunAnimations animations) {
        Vector3f pos1 = new Vector3f(0.0f, -0.4f, 0.0f);
        Vector3f pos2 = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f startAngles = new Vector3f(90.0f, 30.0f, -40.0f);
        Vector3f endAngles = new Vector3f(0.0f, 0.0f, 0.0f);
        float interp = (animations.switchAnimationProgress + smoothing) / animations.switchAnimationLength;
        GL11.glTranslatef((float)(pos2.x + (pos2.x - pos1.x) * interp), (float)(pos1.y + (pos2.y - pos1.y) * interp), (float)(pos1.z + (pos2.z - pos1.z) * interp));
        GL11.glRotatef((float)(startAngles.y + (endAngles.y - startAngles.y) * interp), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(startAngles.z + (endAngles.z - startAngles.z) * interp), (float)0.0f, (float)0.0f, (float)1.0f);
    }

    private void renderMeleeMovement(GunType gunType, GunAnimations animations) {
        Vector3f meleePos = gunType.meleePath.get(animations.meleeAnimationProgress);
        Vector3f nextMeleePos = animations.meleeAnimationProgress + 1 < gunType.meleePath.size() ? gunType.meleePath.get(animations.meleeAnimationProgress + 1) : new Vector3f();
        GL11.glTranslatef((float)(meleePos.x + (nextMeleePos.x - meleePos.x) * smoothing), (float)(meleePos.y + (nextMeleePos.y - meleePos.y) * smoothing), (float)(meleePos.z + (nextMeleePos.z - meleePos.z) * smoothing));
        Vector3f meleeAngles = gunType.meleePathAngles.get(animations.meleeAnimationProgress);
        Vector3f nextMeleeAngles = animations.meleeAnimationProgress + 1 < gunType.meleePathAngles.size() ? gunType.meleePathAngles.get(animations.meleeAnimationProgress + 1) : new Vector3f();
        GL11.glRotatef((float)(meleeAngles.y + (nextMeleeAngles.y - meleeAngles.y) * smoothing), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(meleeAngles.z + (nextMeleeAngles.z - meleeAngles.z) * smoothing), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)(meleeAngles.x + (nextMeleeAngles.x - meleeAngles.x) * smoothing), (float)1.0f, (float)0.0f, (float)0.0f);
    }

    private void renderMountAndBladeMovement(GunType gunType, GunAnimations animations) {
        if (animations.meleeLeftAnimationProgress > 0 && animations.meleeLeftAnimationProgress < gunType.meleeLeftPath.size()) {
            Vector3f meleeLeftPos = gunType.meleeLeftPath.get(animations.meleeLeftAnimationProgress);
            Vector3f nextMeleePos = animations.meleeLeftAnimationProgress + 1 < gunType.meleeLeftPath.size() ? gunType.meleeLeftPath.get(animations.meleeLeftAnimationProgress + 1) : new Vector3f();
            GL11.glTranslatef((float)(meleeLeftPos.x + (nextMeleePos.x - meleeLeftPos.x) * smoothing), (float)(meleeLeftPos.y + (nextMeleePos.y - meleeLeftPos.y) * smoothing), (float)(meleeLeftPos.z + (nextMeleePos.z - meleeLeftPos.z) * smoothing));
            Vector3f meleeLeftAngles = gunType.meleeLeftPathAngles.get(animations.meleeLeftAnimationProgress);
            Vector3f nextMeleeAngles = animations.meleeLeftAnimationProgress + 1 < gunType.meleeLeftPathAngles.size() ? gunType.meleeLeftPathAngles.get(animations.meleeLeftAnimationProgress + 1) : new Vector3f();
            GL11.glRotatef((float)(meleeLeftAngles.y + (nextMeleeAngles.y - meleeLeftAngles.y) * smoothing), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(meleeLeftAngles.z + (nextMeleeAngles.z - meleeLeftAngles.z) * smoothing), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(meleeLeftAngles.x + (nextMeleeAngles.x - meleeLeftAngles.x) * smoothing), (float)1.0f, (float)0.0f, (float)0.0f);
        } else if (animations.meleeRightAnimationProgress > 0 && animations.meleeRightAnimationProgress < gunType.meleeRightPath.size()) {
            Vector3f meleeRightPos = gunType.meleeRightPath.get(animations.meleeRightAnimationProgress);
            Vector3f nextMeleePos = animations.meleeRightAnimationProgress + 1 < gunType.meleeRightPath.size() ? gunType.meleeRightPath.get(animations.meleeRightAnimationProgress + 1) : new Vector3f();
            GL11.glTranslatef((float)(meleeRightPos.x + (nextMeleePos.x - meleeRightPos.x) * smoothing), (float)(meleeRightPos.y + (nextMeleePos.y - meleeRightPos.y) * smoothing), (float)(meleeRightPos.z + (nextMeleePos.z - meleeRightPos.z) * smoothing));
            Vector3f meleeRightAngles = gunType.meleeRightPathAngles.get(animations.meleeRightAnimationProgress);
            Vector3f nextMeleeAngles = animations.meleeRightAnimationProgress + 1 < gunType.meleeRightPathAngles.size() ? gunType.meleeRightPathAngles.get(animations.meleeRightAnimationProgress + 1) : new Vector3f();
            GL11.glRotatef((float)(meleeRightAngles.y + (nextMeleeAngles.y - meleeRightAngles.y) * smoothing), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(meleeRightAngles.z + (nextMeleeAngles.z - meleeRightAngles.z) * smoothing), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(meleeRightAngles.x + (nextMeleeAngles.x - meleeRightAngles.x) * smoothing), (float)1.0f, (float)0.0f, (float)0.0f);
        } else if (animations.meleeDownAnimationProgress > 0 && animations.meleeDownAnimationProgress < gunType.meleeDownPath.size()) {
            Vector3f meleeDownPos = gunType.meleeDownPath.get(animations.meleeDownAnimationProgress);
            Vector3f nextMeleePos = animations.meleeDownAnimationProgress + 1 < gunType.meleeDownPath.size() ? gunType.meleeDownPath.get(animations.meleeDownAnimationProgress + 1) : new Vector3f();
            GL11.glTranslatef((float)(meleeDownPos.x + (nextMeleePos.x - meleeDownPos.x) * smoothing), (float)(meleeDownPos.y + (nextMeleePos.y - meleeDownPos.y) * smoothing), (float)(meleeDownPos.z + (nextMeleePos.z - meleeDownPos.z) * smoothing));
            Vector3f meleeDownAngles = gunType.meleeDownPathAngles.get(animations.meleeDownAnimationProgress);
            Vector3f nextMeleeAngles = animations.meleeDownAnimationProgress + 1 < gunType.meleeDownPathAngles.size() ? gunType.meleeDownPathAngles.get(animations.meleeDownAnimationProgress + 1) : new Vector3f();
            GL11.glRotatef((float)(meleeDownAngles.y + (nextMeleeAngles.y - meleeDownAngles.y) * smoothing), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(meleeDownAngles.z + (nextMeleeAngles.z - meleeDownAngles.z) * smoothing), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(meleeDownAngles.x + (nextMeleeAngles.x - meleeDownAngles.x) * smoothing), (float)1.0f, (float)0.0f, (float)0.0f);
        }
    }

    private void renderReloadMovement(GunAnimations animations, ModelGun model, GunType gunType, ItemStack item, int flip) {
        EnumAnimationType anim = model.animationType;
        if (gunType.getGrip(item) != null && gunType.getSecondaryFire(item)) {
            anim = gunType.getGrip((ItemStack)item).model.secondaryAnimType;
        }
        float reloadRotate = RenderGun.getReloadRotate(animations, model);
        switch (anim) {
            case BOTTOM_CLIP: 
            case PISTOL_CLIP: 
            case SHOTGUN: 
            case END_LOADED: {
                GL11.glRotatef((float)(60.0f * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)(30.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(0.25f * reloadRotate), (float)0.0f, (float)0.0f);
                break;
            }
            case CUSTOMBOTTOM_CLIP: 
            case CUSTOMPISTOL_CLIP: 
            case CUSTOMSHOTGUN: 
            case CUSTOMEND_LOADED: 
            case CUSTOMBACK_LOADED: 
            case CUSTOMBULLPUP: 
            case CUSTOMRIFLE: 
            case CUSTOMRIFLE_TOP: 
            case CUSTOMREVOLVER: 
            case CUSTOMREVOLVER2: 
            case CUSTOMALT_PISTOL_CLIP: 
            case CUSTOMSTRIKER: 
            case CUSTOMGENERIC: 
            case CUSTOM: {
                GL11.glRotatef((float)(model.rotateGunVertical * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)(model.rotateGunHorizontal * reloadRotate), (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glRotatef((float)(model.tiltGun * reloadRotate), (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(model.translateGun.x * reloadRotate), (float)(model.translateGun.y * reloadRotate), (float)(model.translateGun.z * reloadRotate));
                break;
            }
            case BACK_LOADED: {
                GL11.glRotatef((float)(-75.0f * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)(-30.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(0.5f * reloadRotate), (float)0.0f, (float)0.0f);
                break;
            }
            case BULLPUP: {
                GL11.glRotatef((float)(-21.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.2f);
                GL11.glTranslatef((float)(0.0f * reloadRotate), (float)0.0f, (float)(-0.1f * reloadRotate));
                break;
            }
            case RIFLE: {
                GL11.glRotatef((float)(30.0f * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)(-30.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(0.5f * reloadRotate), (float)0.0f, (float)(-0.5f * reloadRotate));
                break;
            }
            case RIFLE_TOP: 
            case REVOLVER: {
                GL11.glRotatef((float)(30.0f * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)(10.0f * reloadRotate), (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glRotatef((float)(-10.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(0.1f * reloadRotate), (float)(-0.2f * reloadRotate), (float)(-0.1f * reloadRotate));
                break;
            }
            case REVOLVER2: {
                GL11.glRotatef((float)(20.0f * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glRotatef((float)(-10.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.0f);
                break;
            }
            case ALT_PISTOL_CLIP: {
                GL11.glRotatef((float)(60.0f * reloadRotate * (float)flip), (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glTranslatef((float)(0.15f * reloadRotate), (float)(0.25f * reloadRotate), (float)0.0f);
                break;
            }
            case STRIKER: {
                GL11.glRotatef((float)(-35.0f * reloadRotate * (float)flip), (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(0.2f * reloadRotate), (float)0.0f, (float)(-0.1f * reloadRotate));
                break;
            }
            case GENERIC: {
                GL11.glRotatef((float)(45.0f * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                GL11.glTranslatef((float)(-0.2f * reloadRotate), (float)(-0.5f * reloadRotate), (float)0.0f);
                break;
            }
        }
    }

    private static float getReloadRotate(GunAnimations animations, ModelGun model) {
        float reloadRotate = 1.0f;
        if (!animations.reloading) {
            return 0.0f;
        }
        float effectiveReloadAnimationProgress = animations.lastReloadAnimationProgress + (animations.reloadAnimationProgress - animations.lastReloadAnimationProgress) * smoothing;
        if (effectiveReloadAnimationProgress < model.tiltGunTime) {
            reloadRotate = effectiveReloadAnimationProgress / model.tiltGunTime;
        }
        if (effectiveReloadAnimationProgress > model.tiltGunTime + model.unloadClipTime + model.loadClipTime) {
            reloadRotate = 1.0f - (effectiveReloadAnimationProgress - (model.tiltGunTime + model.unloadClipTime + model.loadClipTime)) / model.untiltGunTime;
        }
        return reloadRotate;
    }

    public void renderGunModel(ItemStack item, GunType type, float f, ModelGun model, GunAnimations animations, IItemRenderer.ItemRenderType rtype) {
        int maxRounds;
        boolean lastBullet;
        int numRounds;
        boolean empty;
        AttachmentType gripAttachment;
        block31: {
            block32: {
                if (renderEngine == null) {
                    renderEngine = Minecraft.func_71410_x().field_71446_o;
                }
                if (animations == null) {
                    animations = GunAnimations.defaults;
                }
                AttachmentType scopeAttachment = type.getScope(item);
                gripAttachment = type.getGrip(item);
                animations.recoilAmount = model.recoilAmount;
                animations.slideSpeed = model.slideSpeed;
                ItemStack[] bulletStacks = new ItemStack[type.getNumAmmoItemsInGun(item)];
                empty = true;
                numRounds = 0;
                lastBullet = false;
                for (int i = 0; i < type.getNumAmmoItemsInGun(item); ++i) {
                    bulletStacks[i] = ((ItemGun)item.func_77973_b()).getBulletItemStack(item, i);
                    if (bulletStacks[i] == null || !(bulletStacks[i].func_77973_b() instanceof ItemShootable)) continue;
                    if (bulletStacks[i].func_77960_j() < bulletStacks[i].func_77958_k()) {
                        empty = false;
                        numRounds += bulletStacks[i].func_77958_k() - bulletStacks[i].func_77960_j();
                    }
                    if (bulletStacks[i] == null || !(bulletStacks[i].func_77973_b() instanceof ItemBullet) || bulletStacks[i].func_77958_k() - bulletStacks[i].func_77960_j() != 1) continue;
                    lastBullet = true;
                }
                int n = bulletStacks[0] != null ? bulletStacks[0].func_77958_k() : (maxRounds = type.getDefaultAmmo() != null ? type.getDefaultAmmo().item.func_77612_l() : 0);
                if (rtype != IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON || !FlansMod.casingEnable || !model.fancyCasings) break block31;
                if (type.getSecondaryFire(item)) break block32;
                if (!GunType.isBayonetMode(type, item)) break block31;
            }
            if (animations.createCasing) {
                animations.createCasing = false;
            }
        }
        if (GunType.isBayonetMode(type, item) && FlansModClient.shotState != -1) {
            FlansModClient.shotState = -1;
        }
        if (model.slideLockOnEmpty) {
            if (empty) {
                animations.onGunEmpty(true);
            } else if (!empty && !animations.reloading) {
                animations.onGunEmpty(false);
            }
        } else {
            animations.onGunEmpty(false);
        }
        if (model.checkForEmptyGun || animations.loopReload) {
            if (empty) {
                animations.onGunEmptyAlt(true);
            } else if (!empty && !animations.reloading) {
                animations.onGunEmptyAlt(false);
            }
        }
        GL11.glPushMatrix();
        if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
            if (!GunType.isBayonetMode(type, item)) {
                if (type.shootAnimation != null) {
                    float effectiveRecoilAnimationProgress = animations.lastRecoilProgress + (animations.recoilProgress - animations.lastRecoilProgress) * smoothing;
                    AnimationResourceHandler.getAnimation(type.shootAnimation);
                    if (type.aimingShootAnimation != null) {
                        AnimationResourceHandler.getAnimation(type.aimingShootAnimation);
                        if (FlansModClient.zoomProgress > 0.5f) {
                            GLTFAnimationController.playAnimation(effectiveRecoilAnimationProgress, EnumAnimationPart.GUN, type.aimingShootAnimation, type.aimingShootAnimation);
                        } else {
                            GLTFAnimationController.playAnimation(effectiveRecoilAnimationProgress, EnumAnimationPart.GUN, type.shootAnimation, type.shootAnimation);
                        }
                    } else {
                        GLTFAnimationController.playAnimation(effectiveRecoilAnimationProgress, EnumAnimationPart.GUN, type.shootAnimation, type.shootAnimation);
                    }
                    if (model.animationType == EnumAnimationType.SHOTGUN && !animations.reloading && effectiveRecoilAnimationProgress >= 1.0f) {
                        GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * -5.0f), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * 5.0f), (float)1.0f, (float)0.0f, (float)0.0f);
                    }
                } else {
                    this.handleGunRecoil(animations, model, this.getRecoilDistance(gripAttachment, type, item), this.getRecoilAngle(gripAttachment, type, item));
                }
            }
            if (FlansMod.armsEnable && model.hasArms) {
                Minecraft mc = Minecraft.func_71410_x();
                this.renderFirstPersonArm((EntityPlayer)mc.field_71439_g, model, type, animations, gripAttachment, type.getSecondaryFire(item));
            }
        }
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(type.getPaintjob(item.func_77960_j())));
        this.renderGunAndComponents(model, type, item, f, animations, numRounds, maxRounds, empty, lastBullet, rtype);
        this.renderCustomAttachments(model, type, item, f, animations, rtype);
        if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON && model.fancyCasings && FlansMod.casingEnable && type.casingModel != null && !type.getSecondaryFire(item)) {
            this.renderFancyCasings(f, model);
        }
        GL11.glPopMatrix();
        if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON && model.hasChamberSmoke && !type.getSecondaryFire(item)) {
            this.renderDetachedGunSmoke(f);
        }
    }

    /*
     * Unable to fully structure code
     */
    private void renderCustomAttachments(ModelGun model, GunType type, ItemStack item, float f, GunAnimations animations, IItemRenderer.ItemRenderType rtype) {
        scopeItemStack = type.getScopeItemStack(item);
        barrelItemStack = type.getBarrelItemStack(item);
        stockItemStack = type.getStockItemStack(item);
        gripItemStack = type.getGripItemStack(item);
        gadgetItemStack = type.getGadgetItemStack(item);
        slideItemStack = type.getSlideItemStack(item);
        pumpItemStack = type.getPumpItemStack(item);
        accessoryItemStack = type.getAccessoryItemStack(item);
        attachments = type.getCurrentAttachments(item);
        for (AttachmentType attachment : attachments) {
            GL11.glPushMatrix();
            var18_18 = attachment.type.name();
            var19_19 = -1;
            switch (var18_18.hashCode()) {
                case -902473098: {
                    if (!var18_18.equals("sights")) break;
                    var19_19 = 0;
                    break;
                }
                case 3181394: {
                    if (!var18_18.equals("grip")) break;
                    var19_19 = 1;
                    break;
                }
                case -1396219994: {
                    if (!var18_18.equals("barrel")) break;
                    var19_19 = 2;
                    break;
                }
                case 109770518: {
                    if (!var18_18.equals("stock")) break;
                    var19_19 = 3;
                    break;
                }
                case 109526449: {
                    if (!var18_18.equals("slide")) break;
                    var19_19 = 4;
                    break;
                }
                case -1253501876: {
                    if (!var18_18.equals("gadget")) break;
                    var19_19 = 5;
                    break;
                }
                case -2115023086: {
                    if (!var18_18.equals("accessory")) break;
                    var19_19 = 6;
                    break;
                }
                case 3452520: {
                    if (!var18_18.equals("pump")) break;
                    var19_19 = 7;
                }
            }
            switch (var19_19) {
                case 0: {
                    this.preRenderAttachment(attachment, scopeItemStack, model.scopeAttachPoint, type);
                    if (model.scopeIsOnBreakAction && animations.reloading && rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                        v0 = secondaryAnimAllowed = attachment != null && attachment.secondaryFire != false && attachment.hasSecondaryModeAnimations != false;
                        if (type.useGLTFAnimation != false && animations.reloading != false || type.useGLTFAnimation != false && animations.secondaryModeSwitching != false && secondaryAnimAllowed != false || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
                            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, type.getGrip(item), type.getSecondaryFire(item), EnumAnimationPart.ATTACHMENT_SCOPE, new Vector3f(model.barrelBreakPoint.x - model.scopeAttachPoint.x + 2.0f, model.barrelBreakPoint.y - model.scopeAttachPoint.y, model.barrelBreakPoint.z - model.scopeAttachPoint.z));
                        } else {
                            GL11.glTranslatef((float)model.barrelBreakPoint.x, (float)model.barrelBreakPoint.y, (float)model.barrelBreakPoint.z);
                            GL11.glRotatef((float)(RenderGun.getReloadRotate(animations, model) * -model.breakAngle), (float)0.0f, (float)0.0f, (float)1.0f);
                            GL11.glTranslatef((float)(-model.barrelBreakPoint.x), (float)(-model.barrelBreakPoint.y), (float)(-model.barrelBreakPoint.z));
                        }
                    }
                    if (model.scopeIsOnSlide) {
                        GL11.glTranslatef((float)(-(animations.lastGunSlide + (animations.gunSlide - animations.lastGunSlide) * RenderGun.smoothing) * model.gunSlideDistance), (float)0.0f, (float)0.0f);
                    }
                    this.postRenderAttachment(attachment, scopeItemStack, f);
                    break;
                }
                case 1: {
                    if (attachment.renderOnlyOnMode && !type.getSecondaryFire(item) && !animations.secondaryModeSwitching) break;
                    this.preRenderAttachment(attachment, gripItemStack, model.gripAttachPoint, type);
                    if (attachment.hasSecondaryModeAnimations) ** GOTO lbl67
                    if (!GunType.isBayonetMode(type, item)) ** GOTO lbl77
lbl67:
                    // 2 sources

                    RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, type.getGrip(item), type.getSecondaryFire(item), EnumAnimationPart.ATTACHMENT_GRIP, model.gripAttachPoint);
                    GL11.glPushMatrix();
                    isLingering = attachment.refundAmmoOnSwitch != false && FlansModClient.lingerSecondaryAmmoTicks > 0;
                    shouldRender = true;
                    if (attachment.refundAmmoOnSwitch) {
                        v1 = shouldRender = ItemGun.hasUsableAmmoInKey(type, item, "secondaryAmmo") != false || animations.reloading != false || isLingering != false;
                    }
                    if (shouldRender) {
                        RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, type.getGrip(item), type.getSecondaryFire(item), EnumAnimationPart.ATTACHMENT_AMMO, model.gripAttachPoint);
                        attachment.model.renderAttachmentAmmo(f);
                    }
                    GL11.glPopMatrix();
lbl77:
                    // 2 sources

                    if (model.gripIsOnPump) {
                        GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * RenderGun.smoothing)) * model.pumpHandleDistance), (float)0.0f, (float)0.0f);
                    }
                    this.postRenderAttachment(attachment, gripItemStack, f);
                    break;
                }
                case 2: {
                    this.preRenderAttachment(attachment, barrelItemStack, model.barrelAttachPoint, type);
                    if (model.barrelIsOnBreakAction) {
                        GL11.glTranslatef((float)model.barrelBreakPoint.x, (float)model.barrelBreakPoint.y, (float)model.barrelBreakPoint.z);
                        GL11.glRotatef((float)(RenderGun.getReloadRotate(animations, model) * -model.breakAngle), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(-model.barrelBreakPoint.x), (float)(-model.barrelBreakPoint.y), (float)(-model.barrelBreakPoint.z));
                    }
                    this.postRenderAttachment(attachment, barrelItemStack, f);
                    break;
                }
                case 3: {
                    this.preRenderAttachment(attachment, stockItemStack, model.stockAttachPoint, type);
                    this.postRenderAttachment(attachment, stockItemStack, f);
                    break;
                }
                case 4: {
                    this.preRenderAttachment(attachment, slideItemStack, model.slideAttachPoint, type);
                    GL11.glTranslatef((float)(-(animations.lastGunSlide + (animations.gunSlide - animations.lastGunSlide) * RenderGun.smoothing) * model.gunSlideDistance), (float)0.0f, (float)0.0f);
                    this.postRenderAttachment(attachment, slideItemStack, f);
                    break;
                }
                case 5: {
                    this.preRenderAttachment(attachment, gadgetItemStack, model.gadgetAttachPoint, type);
                    if (model.gadgetIsOnPump) {
                        GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * RenderGun.smoothing)) * model.pumpHandleDistance), (float)0.0f, (float)0.0f);
                    }
                    this.postRenderAttachment(attachment, gadgetItemStack, f);
                    break;
                }
                case 6: {
                    this.preRenderAttachment(attachment, accessoryItemStack, model.accessoryAttachPoint, type);
                    this.postRenderAttachment(attachment, accessoryItemStack, f);
                    break;
                }
                case 7: {
                    this.preRenderAttachment(attachment, pumpItemStack, model.pumpAttachPoint, type);
                    GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * RenderGun.smoothing)) * model.pumpHandleDistance), (float)0.0f, (float)0.0f);
                    this.postRenderAttachment(attachment, pumpItemStack, f);
                    break;
                }
            }
            GL11.glPopMatrix();
        }
    }

    private void renderGunAndComponents(ModelGun model, GunType type, ItemStack item, float f, GunAnimations animations, int numRounds, int maxRounds, boolean empty, boolean lastBullet, IItemRenderer.ItemRenderType rtype) {
        AttachmentType scopeAttachment = type.getScope(item);
        AttachmentType barrelAttachment = type.getBarrel(item);
        AttachmentType stockAttachment = type.getStock(item);
        AttachmentType gripAttachment = type.getGrip(item);
        AttachmentType gadgetAttachment = type.getGadget(item);
        AttachmentType slideAttachment = type.getSlide(item);
        AttachmentType pumpAttachment = type.getPump(item);
        AttachmentType accessoryAttachment = type.getAccessory(item);
        ItemStack gripItemStack = type.getGripItemStack(item);
        GL11.glPushMatrix();
        GL11.glScalef((float)type.modelScale, (float)type.modelScale, (float)type.modelScale);
        this.renderMuzzleFlash(animations, model, type, barrelAttachment, gripAttachment, item, f);
        this.createMuzzleSmokeIfNeeded(type, model, barrelAttachment, gripAttachment, animations);
        if (model.hasSmoke && !type.getSecondaryFire(item)) {
            this.renderGunSmoke(f, animations);
        }
        this.createChamberSmokeIfNeeded(type, model, animations);
        model.renderGun(f);
        if (scopeAttachment == null && !model.scopeIsOnSlide && !model.scopeIsOnBreakAction) {
            model.renderDefaultScope(f);
            if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                PictureInPictureEffect.renderGunLens(type, f);
            }
        }
        if (barrelAttachment == null && !model.barrelIsOnBreakAction) {
            model.renderDefaultBarrel(f);
        }
        if (stockAttachment == null) {
            model.renderDefaultStock(f);
        }
        if (gripAttachment == null && !model.gripIsOnPump) {
            model.renderDefaultGrip(f);
        }
        if (gadgetAttachment == null && !model.gadgetIsOnPump) {
            model.renderDefaultGadget(f);
        }
        GL11.glPushMatrix();
        if (model.isBulletCounterActive) {
            model.renderBulletCounter(f, numRounds);
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        if (model.isAdvBulletCounterActive) {
            model.renderAdvBulletCounter(f, numRounds, model.countOnRightHandSide);
        }
        GL11.glPopMatrix();
        if (slideAttachment == null) {
            this.renderSlideModels(scopeAttachment, type, animations, model, f, item, gripAttachment, rtype);
        }
        this.renderBreakAction(model, type, animations, scopeAttachment, barrelAttachment, RenderGun.getReloadRotate(animations, model), f, gripAttachment, type.getSecondaryFire(item), rtype);
        this.renderHammer(model, animations, f, type, gripAttachment, type.getSecondaryFire(item), rtype);
        this.renderPumpAction(model, animations, pumpAttachment, f, gripAttachment, type, gadgetAttachment, type.getSecondaryFire(item), rtype);
        this.renderBoltAction(model, animations, f, type, gripAttachment, type.getSecondaryFire(item), rtype);
        this.renderChargeHandle(model, animations, f);
        this.renderMinigunBarrels(type, model, animations, f);
        this.renderRevolverBarrel(model, type, animations, RenderGun.getReloadRotate(animations, model), f, gripAttachment, type.getSecondaryFire(item), rtype);
        this.renderAmmo(model, type, gripAttachment, item, empty, animations, RenderGun.getReloadRotate(animations, model), rtype, f, gripItemStack, numRounds, maxRounds);
        if (gripAttachment != null && !gripAttachment.hasSecondaryModeAnimations && !gripAttachment.bayonet) {
            this.renderStaticAmmo(type, item, model, f, gripAttachment, gripItemStack);
        }
        int displayRounds = this.getDisplayedFeedRounds(model, animations, numRounds, maxRounds);
        if (model.hasFeedStrip) {
            this.renderFeedStrip(model, animations, type, f, displayRounds, maxRounds, gripAttachment, type.getSecondaryFire(item), rtype);
        }
        this.renderAmmoCounter(model, animations, type, f, displayRounds, gripAttachment, type.getSecondaryFire(item), rtype);
        if (animations.reloading) {
            this.renderExtraAmmo(model, animations, f, type, gripAttachment, type.getSecondaryFire(item), rtype);
            this.renderPartialAmmo(model, animations, f, type, gripAttachment, type.getSecondaryFire(item), rtype);
        }
        if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON && FlansMod.casingEnable && type.casingModel != null && !type.getSecondaryFire(item)) {
            if (model.fancyCasings) {
                if (animations.createCasing) {
                    animations.createCasing = false;
                    this.spawnFancyCasing(type, animations, model, numRounds);
                }
            } else {
                animations.createCasing = false;
                this.renderCasingEjection(type, animations, model, f, item);
            }
        }
        GL11.glPopMatrix();
    }

    private void renderRevolverBarrel(ModelGun model, GunType type, GunAnimations animations, float reloadRotate, float f, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        boolean secondaryAnimAllowed;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)model.revolverFlipPoint.x, (float)model.revolverFlipPoint.y, (float)model.revolverFlipPoint.z);
        GL11.glRotatef((float)(reloadRotate * model.revolverFlipAngle), (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glTranslatef((float)(-model.revolverFlipPoint.x), (float)(-model.revolverFlipPoint.y), (float)(-model.revolverFlipPoint.z));
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.REVOLVER_BARREL, model.revolverFlipPoint);
        }
        model.renderRevolverBarrel(f);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)model.revolverFlipPoint.x, (float)model.revolverFlipPoint.y, (float)model.revolverFlipPoint.z);
        GL11.glRotatef((float)(reloadRotate * model.revolverFlipAngle), (float)-1.0f, (float)0.0f, (float)0.0f);
        GL11.glTranslatef((float)(-model.revolverFlipPoint.x), (float)(-model.revolverFlipPoint.y), (float)(-model.revolverFlipPoint.z));
        model.renderRevolver2Barrel(f);
        GL11.glPopMatrix();
    }

    private void renderMinigunBarrels(GunType type, ModelGun model, GunAnimations animations, float f) {
        if (type.mode == EnumFireMode.MINIGUN) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)model.minigunBarrelOrigin.x, (float)model.minigunBarrelOrigin.y, (float)model.minigunBarrelOrigin.z);
            GL11.glRotatef((float)animations.minigunBarrelRotation, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)(-model.minigunBarrelOrigin.x), (float)(-model.minigunBarrelOrigin.y), (float)(-model.minigunBarrelOrigin.z));
            model.renderMinigunBarrel(f);
            GL11.glPopMatrix();
        }
    }

    private void renderChargeHandle(ModelGun model, GunAnimations animations, float f) {
        if (model.chargeHandleDistance != 0.0f) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastCharged + (animations.charged - animations.lastCharged) * smoothing)) * model.chargeHandleDistance), (float)0.0f, (float)0.0f);
            model.renderCharge(f);
            GL11.glPopMatrix();
        }
    }

    private void renderPumpAction(ModelGun model, GunAnimations animations, AttachmentType pumpAttachment, float f, AttachmentType gripAttachment, GunType type, AttachmentType gadgetAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        if (pumpAttachment == null) {
            boolean secondaryAnimAllowed;
            GL11.glPushMatrix();
            boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
            if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
                RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.PUMP, model.pumpHandlePoint);
            } else if (type.useGLTFAnimation && type.actionAnimation != null) {
                if (RenderArms.isActionActive(animations) && rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                    float actionProgress = RenderArms.getEffectiveActionProgress(animations, smoothing);
                    GLTFAnimationController.playAnimation(actionProgress, EnumAnimationPart.PUMP, type.actionAnimation, type.actionAnimation, false, type.modelScale, model.pumpHandlePoint);
                }
            } else {
                GL11.glTranslatef((float)(-(animations.lastGunSlide + (animations.gunSlide - animations.lastGunSlide) * smoothing) * model.gunSlideDistance), (float)0.0f, (float)0.0f);
                GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * model.pumpHandleDistance), (float)0.0f, (float)0.0f);
            }
            model.renderPump(f);
            if (gripAttachment == null && model.gripIsOnPump) {
                model.renderDefaultGrip(f);
            }
            if (gadgetAttachment == null && model.gadgetIsOnPump) {
                model.renderDefaultGadget(f);
            }
            if (FlansModClient.shotState != -1 && (double)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * model.pumpHandleDistance) != -0.0) {
                FlansModClient.shotState = -1;
                if (type.actionSound != null) {
                    for (int a = 0; a < 2; ++a) {
                        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.actionSound), (float)1.0f));
                    }
                }
            }
            GL11.glPopMatrix();
        }
        if (pumpAttachment == null) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * model.pumpHandleDistance), (float)0.0f, (float)0.0f);
            float pumped = animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing;
            model.renderaltPump(f);
            if (gripAttachment == null && model.gripIsOnPump) {
                model.renderDefaultGrip(f);
            }
            if (gadgetAttachment == null && model.gadgetIsOnPump) {
                model.renderDefaultGadget(f);
            }
            GL11.glPopMatrix();
        }
    }

    private void renderBoltAction(ModelGun model, GunAnimations animations, float f, GunType type, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        boolean secondaryAnimAllowed;
        GL11.glPushMatrix();
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.BOLT, model.boltRotationOffset);
        } else if (type.useGLTFAnimation && type.actionAnimation != null) {
            if (RenderArms.isActionActive(animations) && rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                float actionProgress = RenderArms.getEffectiveActionProgress(animations, smoothing);
                GLTFAnimationController.playAnimation(actionProgress, EnumAnimationPart.BOLT, type.actionAnimation, type.actionAnimation, false, type.modelScale, model.boltRotationOffset);
            }
        } else {
            GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * model.boltCycleDistance), (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)model.boltRotationOffset.x, (float)model.boltRotationOffset.y, (float)model.boltRotationOffset.z);
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * model.boltRotationAngle), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)(-model.boltRotationOffset.x), (float)(-model.boltRotationOffset.y), (float)(-model.boltRotationOffset.z));
        }
        model.renderBoltAction(f);
        GL11.glPopMatrix();
        if (FlansModClient.shotState != -1 && (double)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * model.boltCycleDistance) != -0.0) {
            FlansModClient.shotState = -1;
            if (type.actionSound != null) {
                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.actionSound), (float)1.0f));
            }
        }
    }

    private void renderFeedStrip(ModelGun model, GunAnimations animations, GunType type, float f, int numRounds, int maxRounds, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        boolean secondaryAnimAllowed;
        int capacity = Math.max(maxRounds, model.ammoCounterModel.length);
        if (numRounds <= 0 || capacity <= 0) {
            return;
        }
        int roundsFired = Math.max(0, capacity - numRounds);
        GL11.glPushMatrix();
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.AMMO, model.revolverFlipPoint);
        }
        GL11.glTranslatef((float)(model.feedStripMoveVector.x * model.feedStripMovePerRound * (float)roundsFired), (float)(model.feedStripMoveVector.y * model.feedStripMovePerRound * (float)roundsFired), (float)(model.feedStripMoveVector.z * model.feedStripMovePerRound * (float)roundsFired));
        model.renderFeedStrip(f);
        GL11.glPopMatrix();
    }

    private void renderAmmoCounter(ModelGun model, GunAnimations animations, GunType type, float f, int numRounds, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        boolean secondaryAnimAllowed;
        GL11.glPushMatrix();
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.AMMO, model.revolverFlipPoint);
        }
        model.renderAmmoCounter(f, numRounds, model.countOnRightHandSide);
        GL11.glPopMatrix();
    }

    private void renderExtraAmmo(ModelGun model, GunAnimations animations, float f, GunType type, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        GL11.glPushMatrix();
        if (type.useGLTFAnimation) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.EXTRA_AMMO, model.revolverFlipPoint);
        }
        model.renderExtraAmmo(f);
        GL11.glPopMatrix();
    }

    private void renderPartialAmmo(ModelGun model, GunAnimations animations, float f, GunType type, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        GL11.glPushMatrix();
        if (type.useGLTFAnimation) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.PARTIAL_AMMO, model.revolverFlipPoint);
        }
        model.renderPartialAmmo(f);
        GL11.glPopMatrix();
    }

    private void renderHammer(ModelGun model, GunAnimations animations, float f, GunType type, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        boolean secondaryAnimAllowed;
        GL11.glPushMatrix();
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.HAMMER, model.hammerSpinPoint);
        } else {
            GL11.glTranslatef((float)model.hammerSpinPoint.x, (float)model.hammerSpinPoint.y, (float)model.hammerSpinPoint.z);
            GL11.glRotatef((float)(-animations.hammerRotation), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)(-model.hammerSpinPoint.x), (float)(-model.hammerSpinPoint.y), (float)(-model.hammerSpinPoint.z));
        }
        model.renderHammer(f);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)model.althammerSpinPoint.x, (float)model.althammerSpinPoint.y, (float)model.althammerSpinPoint.z);
        GL11.glRotatef((float)(-animations.althammerRotation), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslatef((float)(-model.althammerSpinPoint.x), (float)(-model.althammerSpinPoint.y), (float)(-model.althammerSpinPoint.z));
        model.renderaltHammer(f);
        GL11.glPopMatrix();
    }

    private void renderBreakAction(ModelGun model, GunType type, GunAnimations animations, AttachmentType scopeAttachment, AttachmentType barrelAttachment, float reloadRotate, float f, AttachmentType gripAttachment, boolean secondary, IItemRenderer.ItemRenderType rtype) {
        boolean secondaryAnimAllowed;
        GL11.glPushMatrix();
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useGLTFAnimation && animations.reloading || type.useGLTFAnimation && animations.secondaryModeSwitching && secondaryAnimAllowed || animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, secondary, EnumAnimationPart.BREAK_ACTION, model.barrelBreakPoint);
        } else {
            GL11.glTranslatef((float)model.barrelBreakPoint.x, (float)model.barrelBreakPoint.y, (float)model.barrelBreakPoint.z);
            GL11.glRotatef((float)(reloadRotate * -model.breakAngle), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)(-model.barrelBreakPoint.x), (float)(-model.barrelBreakPoint.y), (float)(-model.barrelBreakPoint.z));
        }
        model.renderBreakAction(f);
        if (scopeAttachment == null && model.scopeIsOnBreakAction) {
            model.renderDefaultScope(f);
            if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                PictureInPictureEffect.renderGunLens(type, f);
            }
        }
        if (barrelAttachment == null && model.barrelIsOnBreakAction) {
            model.renderDefaultBarrel(f);
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glTranslatef((float)model.altbarrelBreakPoint.x, (float)model.altbarrelBreakPoint.y, (float)model.altbarrelBreakPoint.z);
        GL11.glRotatef((float)(reloadRotate * -model.altbreakAngle), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glTranslatef((float)(-model.altbarrelBreakPoint.x), (float)(-model.altbarrelBreakPoint.y), (float)(-model.altbarrelBreakPoint.z));
        model.renderaltBreakAction(f);
        GL11.glPopMatrix();
    }

    private void renderSlideModels(AttachmentType scopeAttachment, GunType type, GunAnimations animations, ModelGun model, float f, ItemStack item, AttachmentType gripAttachment, IItemRenderer.ItemRenderType rtype) {
        GL11.glPushMatrix();
        if (!type.getSecondaryFire(item)) {
            GL11.glTranslatef((float)(-(animations.lastGunSlide + (animations.gunSlide - animations.lastGunSlide) * smoothing) * model.gunSlideDistance), (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)(-(1.0f - Math.abs(animations.lastCharged + (animations.charged - animations.lastCharged) * smoothing)) * model.chargeHandleDistance), (float)0.0f, (float)0.0f);
        }
        if (type.useGLTFAnimation) {
            RenderGun.playGLTFAnimationsOnPart(rtype, type, animations, model, gripAttachment, type.getSecondaryFire(item), EnumAnimationPart.SLIDE, model.slideAttachPoint);
        }
        model.renderSlide(f);
        if (scopeAttachment == null && model.scopeIsOnSlide) {
            model.renderDefaultScope(f);
            if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                PictureInPictureEffect.renderGunLens(type, f);
            }
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        if (!type.getSecondaryFire(item)) {
            GL11.glTranslatef((float)(-(animations.lastGunSlide + (animations.gunSlide - animations.lastGunSlide) * smoothing) * model.altgunSlideDistance), (float)0.0f, (float)0.0f);
            model.renderaltSlide(f);
        }
        GL11.glPopMatrix();
    }

    private void renderCasingEjection(GunType type, GunAnimations animations, ModelGun model, float f, ItemStack item) {
        ModelCasing casing = type.casingModel;
        GL11.glPushMatrix();
        float casingProg = ((float)animations.lastCasingStage + (float)(animations.casingStage - animations.lastCasingStage) * smoothing) / (float)model.casingAnimTime;
        if (casingProg >= 1.0f) {
            casingProg = 0.0f;
        }
        float moveX = model.casingAnimDistance.x + animations.casingRandom.x * model.casingAnimSpread.x;
        float moveY = model.casingAnimDistance.y + animations.casingRandom.y * model.casingAnimSpread.y;
        float moveZ = model.casingAnimDistance.z + animations.casingRandom.z * model.casingAnimSpread.z;
        GL11.glScalef((float)model.caseScale, (float)model.caseScale, (float)model.caseScale);
        GL11.glTranslatef((float)(model.casingAttachPoint.x + casingProg * moveX), (float)(model.casingAttachPoint.y + casingProg * moveY), (float)(model.casingAttachPoint.z + casingProg * moveZ));
        GL11.glRotatef((float)(casingProg * 180.0f), (float)model.casingRotateVector.x, (float)model.casingRotateVector.y, (float)model.casingRotateVector.z);
        renderEngine.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(type.casingTexture));
        casing.renderCasing(f);
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(type.getPaintjob(item.func_77960_j())));
        GL11.glPopMatrix();
    }

    private void renderFancyCasings(float f, ModelGun model) {
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        float currentYaw = player.field_70177_z;
        float currentPitch = player.field_70125_A;
        GL11.glPushMatrix();
        GL11.glPushAttrib((int)1048575);
        for (GunCase casing : FlansModClient.gunCaseList) {
            if (casing == null || !casing.alive) continue;
            float x = casing.lastPos.x + (casing.pos.x - casing.lastPos.x) * smoothing;
            float y = casing.lastPos.y + (casing.pos.y - casing.lastPos.y) * smoothing;
            float z = casing.lastPos.z + (casing.pos.z - casing.lastPos.z) * smoothing;
            float yawDelta = MathHelper.func_76142_g((float)(casing.spawnYaw - currentYaw));
            float pitchDelta = casing.spawnPitch - currentPitch;
            GL11.glPushMatrix();
            GL11.glRotatef((float)(-yawDelta), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-pitchDelta), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glTranslatef((float)x, (float)y, (float)z);
            GL11.glRotatef((float)casing.rot.y, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)casing.rot.z, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)casing.rot.x, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glScalef((float)casing.scale, (float)casing.scale, (float)casing.scale);
            renderEngine.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(casing.casingTexture));
            if (casing.isEnBloc && casing.enBlocModel != null) {
                model.renderEnBlocClip(f);
            } else if (casing.casingModel != null) {
                casing.casingModel.renderCasing(f);
            }
            GL11.glPopMatrix();
        }
        GL11.glPopAttrib();
        GL11.glPopMatrix();
    }

    private void spawnFancyCasing(GunType type, GunAnimations animations, ModelGun model, int numRounds) {
        if (type.casingModel == null) {
            return;
        }
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        boolean spawnEnBloc = model.hasEnbloc && numRounds == 1;
        float yaw = player.field_70177_z;
        float pitch = player.field_70125_A;
        Vector3f random = animations.casingRandom == null ? new Vector3f() : animations.casingRandom;
        float spawnScale = model.caseScale * type.modelScale;
        float velocityScale = model.caseScale * type.modelScale * 0.35f;
        Vector3f spawn = new Vector3f(model.casingAttachPoint.x * spawnScale, model.casingAttachPoint.y * spawnScale, model.casingAttachPoint.z * spawnScale);
        Vector3f velocity = new Vector3f((model.casingAnimDistance.x + random.x * model.casingAnimSpread.x) * velocityScale, (model.casingAnimDistance.y + random.y * model.casingAnimSpread.y) * velocityScale, (model.casingAnimDistance.z + random.z * model.casingAnimSpread.z) * velocityScale);
        velocity.scale(1.0f / Math.max(1.0f, (float)model.casingAnimTime));
        Vector3f angularVelocity = new Vector3f(model.casingRotateVector.x * 18.0f, model.casingRotateVector.y * 18.0f, model.casingRotateVector.z * 18.0f);
        int i = FlansModClient.currentCaseIndex++;
        FlansModClient.gunCaseList[i].set(type.casingModel, type.casingTexture, spawn, velocity, angularVelocity, model.caseScale, (int)model.casingLife, yaw, pitch, model.casingGravity, model.casingDrag);
        if (FlansModClient.currentCaseIndex >= FlansModClient.gunCaseList.length) {
            FlansModClient.currentCaseIndex = 0;
        }
        if (spawnEnBloc) {
            int j = FlansModClient.currentCaseIndex++;
            FlansModClient.gunCaseList[j].setEnBloc(model.enBlocClipModel, type.texture, spawn, velocity, angularVelocity, type.modelScale, (int)model.casingLife, yaw, pitch, model.casingGravity, model.casingDrag);
            if (FlansModClient.currentCaseIndex >= FlansModClient.gunCaseList.length) {
                FlansModClient.currentCaseIndex = 0;
            }
        }
    }

    private void renderStaticAmmo(GunType type, ItemStack item, ModelGun model, float f, AttachmentType gripAttachment, ItemStack gripItemStack) {
        GL11.glPushMatrix();
        if (type.getSecondaryFire(item)) {
            model.renderAmmo(f);
        } else if (gripAttachment != null && !type.getSecondaryFire(item)) {
            this.renderAttachmentAmmo(f, gripAttachment, model, gripAttachment.getPaintjob(gripItemStack.func_77960_j()), type.getPaintjob(item.func_77960_j()));
        }
        GL11.glPopMatrix();
    }

    private void renderAmmo(ModelGun model, GunType type, AttachmentType gripAttachment, ItemStack item, boolean empty, GunAnimations animations, float reloadRotate, IItemRenderer.ItemRenderType rtype, float f, ItemStack gripItemStack, int numRounds, int maxRounds) {
        float effectiveReloadAnimationProgress;
        GL11.glPushMatrix();
        boolean shouldRender = true;
        EnumAnimationType anim = model.animationType;
        if (gripAttachment != null && type.getSecondaryFire(item)) {
            anim = gripAttachment.model.secondaryAnimType;
        }
        float tiltGunTime = model.tiltGunTime;
        float unloadClipTime = model.unloadClipTime;
        float loadClipTime = model.loadClipTime;
        if (gripAttachment != null && type.getSecondaryFire(item)) {
            tiltGunTime = gripAttachment.model.tiltGunTime;
            unloadClipTime = gripAttachment.model.unloadClipTime;
            loadClipTime = gripAttachment.model.loadClipTime;
        }
        switch (anim) {
            case END_LOADED: 
            case CUSTOMEND_LOADED: 
            case BACK_LOADED: {
                if (!empty || animations.reloading) break;
                shouldRender = false;
                break;
            }
        }
        if (shouldRender && animations.reloading && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
            effectiveReloadAnimationProgress = animations.lastReloadAnimationProgress + (animations.reloadAnimationProgress - animations.lastReloadAnimationProgress) * smoothing;
            float clipPosition = 0.0f;
            if (effectiveReloadAnimationProgress > tiltGunTime && effectiveReloadAnimationProgress < tiltGunTime + unloadClipTime) {
                clipPosition = (effectiveReloadAnimationProgress - tiltGunTime) / unloadClipTime;
            }
            if (effectiveReloadAnimationProgress >= tiltGunTime + unloadClipTime && effectiveReloadAnimationProgress < tiltGunTime + unloadClipTime + loadClipTime) {
                clipPosition = 1.0f - (effectiveReloadAnimationProgress - (tiltGunTime + unloadClipTime)) / loadClipTime;
            }
            float loadOnlyClipPosition = Math.max(0.0f, Math.min(1.0f, 1.0f - (effectiveReloadAnimationProgress - tiltGunTime) / (unloadClipTime + loadClipTime)));
            if (type.useGLTFAnimation && rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
                boolean secondaryAnimAllowed;
                boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
                if (animations.singlesReload || animations.loopReload && type.useLoopReloadAnimation && !type.getSecondaryFire(item)) {
                    RenderGun.playSinglesReloadGLTFOnPart(type, animations, model, effectiveReloadAnimationProgress, EnumAnimationPart.AMMO, model.revolverFlipPoint);
                    SinglesReloadStage s = SinglesReloadStage.computeSinglesReloadStage(type, animations, model, effectiveReloadAnimationProgress);
                    if (!FlansModClient.playedReloadEndSound && type.actionEndSound != null && s.anim != null && s.anim.equals(type.endAnimation)) {
                        FlansModClient.playedReloadEndSound = true;
                        for (int a = 0; a < 3; ++a) {
                            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.actionEndSound), (float)1.0f));
                        }
                    }
                    if (s != null && s.loopIndex >= 0 && type.bulletInsert != null) {
                        float soundPoint;
                        float f2 = soundPoint = s.loopIndex == 0 ? 0.3f : 0.4f;
                        if (FlansModClient.lastLoopReloadSoundIndex != s.loopIndex && s.localProgress >= soundPoint) {
                            FlansModClient.lastLoopReloadSoundIndex = s.loopIndex;
                            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                        }
                    }
                } else if (type.getSecondaryFire(item) && secondaryAnimAllowed && type.secondaryReloadAnimation != null) {
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, EnumAnimationPart.AMMO, type.secondaryReloadAnimation, type.secondaryReloadAnimation, false, type.modelScale);
                } else if (animations.tacticalReload && type.useTacticalReloadAnimation) {
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, EnumAnimationPart.AMMO, type.tacticalReloadGLTFAnimation, type.tacticalReloadGLTFAnimation, false, type.modelScale, model.revolverFlipPoint);
                } else {
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, EnumAnimationPart.AMMO, type.gLTFAnimation, type.gLTFAnimation, false, type.modelScale, model.revolverFlipPoint);
                }
            } else {
                switch (anim) {
                    case BREAK_ACTION: 
                    case CUSTOMBREAK_ACTION: {
                        GL11.glTranslatef((float)model.barrelBreakPoint.x, (float)model.barrelBreakPoint.y, (float)model.barrelBreakPoint.z);
                        GL11.glRotatef((float)(reloadRotate * -model.breakAngle), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(-model.barrelBreakPoint.x), (float)(-model.barrelBreakPoint.y), (float)(-model.barrelBreakPoint.z));
                        GL11.glTranslatef((float)(-model.breakActionAmmoDistance * clipPosition * 1.0f / type.modelScale), (float)0.0f, (float)0.0f);
                        break;
                    }
                    case CUSTOMREVOLVER: 
                    case REVOLVER: {
                        GL11.glTranslatef((float)model.revolverFlipPoint.x, (float)model.revolverFlipPoint.y, (float)model.revolverFlipPoint.z);
                        GL11.glRotatef((float)(reloadRotate * model.revolverFlipAngle), (float)1.0f, (float)0.0f, (float)0.0f);
                        GL11.glTranslatef((float)(-model.revolverFlipPoint.x), (float)(-model.revolverFlipPoint.y), (float)(-model.revolverFlipPoint.z));
                        GL11.glTranslatef((float)(-1.0f * clipPosition * 1.0f / type.modelScale), (float)0.0f, (float)0.0f);
                        break;
                    }
                    case CUSTOMREVOLVER2: 
                    case REVOLVER2: {
                        GL11.glTranslatef((float)model.revolver2FlipPoint.x, (float)model.revolver2FlipPoint.y, (float)model.revolver2FlipPoint.z);
                        GL11.glRotatef((float)(reloadRotate * model.revolver2FlipAngle), (float)-1.0f, (float)0.0f, (float)0.0f);
                        GL11.glTranslatef((float)(-model.revolver2FlipPoint.x), (float)(-model.revolver2FlipPoint.y), (float)(-model.revolver2FlipPoint.z));
                        GL11.glTranslatef((float)(-1.0f * clipPosition * 1.0f / type.modelScale), (float)0.0f, (float)0.0f);
                        break;
                    }
                    case BOTTOM_CLIP: 
                    case CUSTOMBOTTOM_CLIP: {
                        GL11.glRotatef((float)(-180.0f * clipPosition), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)(60.0f * clipPosition), (float)1.0f, (float)0.0f, (float)0.0f);
                        GL11.glTranslatef((float)(0.5f * clipPosition * 1.0f / type.modelScale), (float)0.0f, (float)0.0f);
                        break;
                    }
                    case PISTOL_CLIP: 
                    case CUSTOMPISTOL_CLIP: {
                        GL11.glRotatef((float)(-90.0f * clipPosition * clipPosition), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)0.0f, (float)(-1.0f * clipPosition * 1.0f / type.modelScale), (float)0.0f);
                        break;
                    }
                    case CUSTOMALT_PISTOL_CLIP: 
                    case ALT_PISTOL_CLIP: {
                        GL11.glRotatef((float)(5.0f * clipPosition), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)0.0f, (float)(-3.0f * clipPosition * 1.0f / type.modelScale), (float)0.0f);
                        break;
                    }
                    case SIDE_CLIP: 
                    case CUSTOMSIDE_CLIP: {
                        GL11.glRotatef((float)(180.0f * clipPosition), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glRotatef((float)(60.0f * clipPosition), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glTranslatef((float)(0.5f * clipPosition * 1.0f / type.modelScale), (float)0.0f, (float)0.0f);
                        break;
                    }
                    case CUSTOMBULLPUP: 
                    case BULLPUP: {
                        float maxBullets = this.getNumBulletsInReload(animations, gripAttachment, type, item);
                        float ammoPosition = clipPosition * maxBullets;
                        int bulletNum = MathHelper.func_76141_d((float)ammoPosition);
                        float bulletProgress = ammoPosition - (float)bulletNum;
                        if (maxBullets > 1.0f && type.getNumAmmoItemsInGun(item) > 1 && type.bulletInsert != null && FlansModClient.lastBulletReload != -2) {
                            if (maxBullets == 2.0f && FlansModClient.lastBulletReload != -1) {
                                int time = (int)(animations.reloadAnimationTime / maxBullets);
                                Minecraft.func_71410_x().func_147118_V().func_147681_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f), time);
                                FlansModClient.lastBulletReload = -1;
                            } else if (bulletNum == (int)maxBullets || bulletNum == FlansModClient.lastBulletReload - 1) {
                                FlansModClient.lastBulletReload = bulletNum;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                            if ((double)ammoPosition < 0.03 && bulletProgress > 0.0f) {
                                FlansModClient.lastBulletReload = -2;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                        }
                        GL11.glRotatef((float)(bulletProgress * -30.0f), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(bulletProgress * -0.5f * 1.0f / type.modelScale), (float)(bulletProgress * -1.0f * 1.0f / type.modelScale), (float)0.0f);
                        break;
                    }
                    case P90: 
                    case CUSTOMP90: {
                        GL11.glRotatef((float)(-15.0f * reloadRotate * reloadRotate), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)0.0f, (float)(0.075f * reloadRotate), (float)0.0f);
                        GL11.glTranslatef((float)(-2.0f * clipPosition * 1.0f / type.modelScale), (float)(-0.3f * clipPosition * 1.0f / type.modelScale), (float)(0.5f * clipPosition * 1.0f / type.modelScale));
                        break;
                    }
                    case RIFLE: {
                        float ammoPosition = clipPosition * this.getNumBulletsInReload(animations, gripAttachment, type, item);
                        int bulletNum = MathHelper.func_76141_d((float)ammoPosition);
                        float bulletProgress = ammoPosition - (float)bulletNum;
                        GL11.glRotatef((float)(bulletProgress * 15.0f), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glRotatef((float)(bulletProgress * 15.0f), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(bulletProgress * -1.0f * 1.0f / type.modelScale), (float)0.0f, (float)(bulletProgress * 0.5f * 1.0f / type.modelScale));
                        break;
                    }
                    case CUSTOMRIFLE: {
                        float maxBullets = this.getNumBulletsInReload(animations, gripAttachment, type, item);
                        float ammoPosition = clipPosition * maxBullets;
                        int bulletNum = MathHelper.func_76141_d((float)ammoPosition);
                        float bulletProgress = ammoPosition - (float)bulletNum;
                        if (type.getNumAmmoItemsInGun(item) > 1 && type.bulletInsert != null && FlansModClient.lastBulletReload != -2) {
                            if (maxBullets == 2.0f && FlansModClient.lastBulletReload != -1) {
                                int time = (int)(animations.reloadAnimationTime / maxBullets);
                                Minecraft.func_71410_x().func_147118_V().func_147681_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f), time);
                                FlansModClient.lastBulletReload = -1;
                            } else if (bulletNum == (int)maxBullets || bulletNum == FlansModClient.lastBulletReload - 1) {
                                FlansModClient.lastBulletReload = bulletNum;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                            if ((double)ammoPosition < 0.03 && bulletProgress > 0.0f) {
                                FlansModClient.lastBulletReload = -2;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                        }
                        GL11.glRotatef((float)(bulletProgress * model.rotateClipVertical), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glRotatef((float)(bulletProgress * model.rotateClipHorizontal), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)(bulletProgress * model.tiltClip), (float)1.0f, (float)0.0f, (float)0.0f);
                        GL11.glTranslatef((float)(bulletProgress * model.translateClip.x / type.modelScale), (float)(bulletProgress * model.translateClip.y / type.modelScale), (float)(bulletProgress * model.translateClip.z / type.modelScale));
                        break;
                    }
                    case CUSTOMRIFLE_TOP: 
                    case RIFLE_TOP: {
                        float maxBullets = this.getNumBulletsInReload(animations, gripAttachment, type, item);
                        float ammoPosition = clipPosition * this.getNumBulletsInReload(animations, gripAttachment, type, item);
                        int bulletNum = MathHelper.func_76141_d((float)ammoPosition);
                        float bulletProgress = ammoPosition - (float)bulletNum;
                        if (type.getNumAmmoItemsInGun(item) > 1 && type.bulletInsert != null && FlansModClient.lastBulletReload != -2) {
                            if (maxBullets == 2.0f && FlansModClient.lastBulletReload != -1) {
                                int time = (int)(animations.reloadAnimationTime / maxBullets);
                                Minecraft.func_71410_x().func_147118_V().func_147681_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f), time);
                                FlansModClient.lastBulletReload = -1;
                            } else if (bulletNum == (int)maxBullets || bulletNum == FlansModClient.lastBulletReload - 1) {
                                FlansModClient.lastBulletReload = bulletNum;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                            if ((double)ammoPosition < 0.03 && bulletProgress > 0.0f) {
                                FlansModClient.lastBulletReload = -2;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                        }
                        GL11.glRotatef((float)(bulletProgress * 55.0f), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glRotatef((float)(bulletProgress * 95.0f), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(bulletProgress * -0.1f * 1.0f / type.modelScale), (float)(bulletProgress * 1.0f * 1.0f / type.modelScale), (float)(bulletProgress * 0.5f * 1.0f / type.modelScale));
                        break;
                    }
                    case SHOTGUN: 
                    case CUSTOMSHOTGUN: 
                    case CUSTOMSTRIKER: 
                    case STRIKER: {
                        float maxBullets = this.getNumBulletsInReload(animations, gripAttachment, type, item);
                        float ammoPosition = clipPosition * maxBullets;
                        int bulletNum = MathHelper.func_76141_d((float)ammoPosition);
                        float bulletProgress = ammoPosition - (float)bulletNum;
                        if (maxBullets > 1.0f && type.getNumAmmoItemsInGun(item) > 1 && type.bulletInsert != null && FlansModClient.lastBulletReload != -2) {
                            if (maxBullets == 2.0f && FlansModClient.lastBulletReload != -1) {
                                int time = (int)(animations.reloadAnimationTime / maxBullets);
                                Minecraft.func_71410_x().func_147118_V().func_147681_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f), time);
                                FlansModClient.lastBulletReload = -1;
                            } else if (bulletNum == (int)maxBullets || bulletNum == FlansModClient.lastBulletReload - 1) {
                                FlansModClient.lastBulletReload = bulletNum;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                            if ((double)ammoPosition < 0.03 && bulletProgress > 0.0f) {
                                FlansModClient.lastBulletReload = -2;
                                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_147674_a((ResourceLocation)FlansModResourceHandler.getSound(type.bulletInsert), (float)1.0f));
                            }
                        }
                        GL11.glRotatef((float)(bulletProgress * -30.0f), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(bulletProgress * -0.5f * 1.0f / type.modelScale), (float)(bulletProgress * -1.0f * 1.0f / type.modelScale), (float)0.0f);
                        break;
                    }
                    case CUSTOM: {
                        if ((double)effectiveReloadAnimationProgress < 0.5 && model.stagedReload) {
                            GL11.glRotatef((float)(model.rotateClipVertical * clipPosition), (float)0.0f, (float)0.0f, (float)1.0f);
                            GL11.glRotatef((float)(model.rotateClipHorizontal * clipPosition), (float)0.0f, (float)1.0f, (float)0.0f);
                            GL11.glRotatef((float)(model.tiltClip * clipPosition), (float)1.0f, (float)0.0f, (float)0.0f);
                            GL11.glTranslatef((float)(model.translateClip.x * clipPosition * 1.0f / type.modelScale), (float)(model.translateClip.y * clipPosition * 1.0f / type.modelScale), (float)(model.translateClip.z * clipPosition * 1.0f / type.modelScale));
                            break;
                        }
                        if ((double)effectiveReloadAnimationProgress > 0.5 && model.stagedReload) {
                            GL11.glRotatef((float)(model.stagedrotateClipVertical * clipPosition), (float)0.0f, (float)0.0f, (float)1.0f);
                            GL11.glRotatef((float)(model.stagedrotateClipHorizontal * clipPosition), (float)0.0f, (float)1.0f, (float)0.0f);
                            GL11.glRotatef((float)(model.stagedtiltClip * clipPosition), (float)1.0f, (float)0.0f, (float)0.0f);
                            GL11.glTranslatef((float)(model.stagedtranslateClip.x * clipPosition * 1.0f / type.modelScale), (float)(model.stagedtranslateClip.y * clipPosition * 1.0f / type.modelScale), (float)(model.stagedtranslateClip.z * clipPosition * 1.0f / type.modelScale));
                            break;
                        }
                        GL11.glRotatef((float)(model.rotateClipVertical * clipPosition), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glRotatef((float)(model.rotateClipHorizontal * clipPosition), (float)0.0f, (float)1.0f, (float)0.0f);
                        GL11.glRotatef((float)(model.tiltClip * clipPosition), (float)1.0f, (float)0.0f, (float)0.0f);
                        GL11.glTranslatef((float)(model.translateClip.x * clipPosition * 1.0f / type.modelScale), (float)(model.translateClip.y * clipPosition * 1.0f / type.modelScale), (float)(model.translateClip.z * clipPosition * 1.0f / type.modelScale));
                        break;
                    }
                    case END_LOADED: 
                    case CUSTOMEND_LOADED: {
                        float dYaw = loadOnlyClipPosition > 0.5f ? loadOnlyClipPosition * 2.0f - 1.0f : 0.0f;
                        GL11.glRotatef((float)(-45.0f * dYaw), (float)0.0f, (float)0.0f, (float)1.0f);
                        GL11.glTranslatef((float)(-this.getEndLoadedDistance(gripAttachment, type, item) * dYaw), (float)(-0.5f * dYaw), (float)0.0f);
                        float xDisplacement = loadOnlyClipPosition < 0.5f ? loadOnlyClipPosition * 2.0f : 1.0f;
                        GL11.glTranslatef((float)(this.getEndLoadedDistance(gripAttachment, type, item) * xDisplacement), (float)0.0f, (float)0.0f);
                        break;
                    }
                    case CUSTOMBACK_LOADED: 
                    case BACK_LOADED: {
                        float dYaw = loadOnlyClipPosition > 0.5f ? loadOnlyClipPosition * 2.0f - 1.0f : 0.0f;
                        GL11.glTranslatef((float)(this.getEndLoadedDistance(gripAttachment, type, item) * dYaw), (float)(-0.5f * dYaw), (float)0.0f);
                        float xDisplacement = loadOnlyClipPosition < 0.5f ? loadOnlyClipPosition * 2.0f : 1.0f;
                        GL11.glTranslatef((float)(-this.getEndLoadedDistance(gripAttachment, type, item) * xDisplacement), (float)0.0f, (float)0.0f);
                    }
                }
            }
        }
        if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON && model.hasArms && FlansMod.armsEnable) {
            Minecraft mc = Minecraft.func_71410_x();
            this.renderAnimArm((EntityPlayer)mc.field_71439_g, model, type, animations, gripAttachment, type.getSecondaryFire(item));
        }
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(type.getPaintjob(item.func_77960_j())));
        effectiveReloadAnimationProgress = animations.lastReloadAnimationProgress + (animations.reloadAnimationProgress - animations.lastReloadAnimationProgress) * smoothing;
        if (shouldRender) {
            if (gripAttachment != null && !gripAttachment.hasSecondaryModeAnimations && !gripAttachment.bayonet) {
                if (gripAttachment != null && type.getSecondaryFire(item)) {
                    this.renderAttachmentAmmo(f, gripAttachment, model, gripAttachment.getPaintjob(gripItemStack.func_77960_j()), type.getPaintjob(item.func_77960_j()));
                } else {
                    model.renderAmmo(f);
                }
            } else {
                int visualAmmoType;
                float ammoRotation = 0.0f;
                if (model.rotateAmmo) {
                    if (model.rotateAmmo && maxRounds > 0) {
                        float emptyProgress = 1.0f - (float)numRounds / (float)maxRounds;
                        ammoRotation = emptyProgress * 360.0f * model.rotateAmmoRevolutions;
                    }
                    if (model.rotateAmmo && animations.reloading && effectiveReloadAnimationProgress >= model.ammoSwapAnimationTime) {
                        ammoRotation = 0.0f;
                    }
                    GL11.glTranslatef((float)model.revolverFlipPoint.x, (float)model.revolverFlipPoint.y, (float)model.revolverFlipPoint.z);
                    GL11.glRotatef((float)ammoRotation, (float)0.0f, (float)1.0f, (float)0.0f);
                    GL11.glTranslatef((float)(-model.revolverFlipPoint.x), (float)(-model.revolverFlipPoint.y), (float)(-model.revolverFlipPoint.z));
                }
                if (animations.reloading && !animations.wasReloading) {
                    animations.preReloadAmmoModelType = animations.lastRenderedAmmoModelType;
                    int predicted = this.predictAmmoModelTypeFromInventory(type, item);
                    if (predicted == -1) {
                        predicted = animations.preReloadAmmoModelType;
                    }
                    animations.predictedPostReloadAmmoModelType = predicted;
                    animations.hasPredictedPostReloadAmmoModelType = true;
                }
                int loadedAmmoType = animations.reloading ? animations.cachedLoadedAmmoModelType : this.getAmmoModelTypeForRendering(type, item);
                if (!animations.reloading) {
                    int itemCached = ItemGun.getCachedAmmoModel(item);
                    visualAmmoType = empty ? itemCached : loadedAmmoType;
                    animations.hasPredictedPostReloadAmmoModelType = false;
                } else {
                    float prog = effectiveReloadAnimationProgress;
                    float swapT = model.ammoSwapAnimationTime;
                    if (swapT < 0.0f) {
                        swapT = 0.0f;
                    }
                    if (swapT > 1.0f) {
                        swapT = 1.0f;
                    }
                    int postSwapType = animations.hasPredictedPostReloadAmmoModelType ? animations.predictedPostReloadAmmoModelType : (empty ? animations.lastNonEmptyAmmoModelType : loadedAmmoType);
                    visualAmmoType = prog < swapT ? animations.preReloadAmmoModelType : postSwapType;
                }
                model.renderAmmo(f, visualAmmoType);
                if (!empty || animations.reloading) {
                    if (effectiveReloadAnimationProgress > model.ammoSwapAnimationTime) {
                        model.renderfullAmmo(f, visualAmmoType);
                    } else if (!animations.isGunEmpty && !animations.isGunEmptyAlt) {
                        model.renderfullAmmo(f, visualAmmoType);
                    }
                }
                animations.lastRenderedAmmoModelType = visualAmmoType;
                animations.wasReloading = animations.reloading;
                if (!empty) {
                    animations.lastNonEmptyAmmoModelType = visualAmmoType;
                }
            }
        }
        GL11.glPopMatrix();
    }

    private void renderMuzzleFlash(GunAnimations animations, ModelGun model, GunType type, AttachmentType barrelAttachment, AttachmentType gripAttachment, ItemStack item, float f) {
        boolean isFlashEnabled;
        boolean bl = isFlashEnabled = barrelAttachment == null || !barrelAttachment.disableMuzzleFlash;
        if (isFlashEnabled && animations.muzzleFlashTime > 0 && type.flashModel != null && !type.getSecondaryFire(item)) {
            Vector3f base;
            GL11.glPushMatrix();
            ModelFlash flash = type.flashModel;
            GL11.glScalef((float)model.flashScale, (float)model.flashScale, (float)model.flashScale);
            Vector3f vector3f = base = model.muzzleFlashPoint == null ? Vector3f.Zero : model.muzzleFlashPoint;
            if (barrelAttachment != null) {
                Vector3f barrelOffset = barrelAttachment.model != null && barrelAttachment.model.attachmentFlashOffset != null ? barrelAttachment.model.attachmentFlashOffset : Vector3f.Zero;
                GL11.glTranslatef((float)(base.x + barrelOffset.x), (float)(base.y + barrelOffset.y), (float)(base.z + barrelOffset.z));
            } else if (gripAttachment != null) {
                Vector3f barrelOffset = gripAttachment.model != null && gripAttachment.model.attachmentFlashOffset != null ? gripAttachment.model.attachmentFlashOffset : Vector3f.Zero;
                GL11.glTranslatef((float)(base.x + barrelOffset.x), (float)(base.y + barrelOffset.y), (float)(base.z + barrelOffset.z));
            } else {
                Vector3f defaultOffset = model.defaultBarrelFlashPoint == null ? Vector3f.Zero : model.defaultBarrelFlashPoint;
                GL11.glTranslatef((float)(base.x + defaultOffset.x), (float)(base.y + defaultOffset.y), (float)(base.z + defaultOffset.z));
            }
            renderEngine.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(type.flashTexture));
            ModelGun.glowOn();
            flash.renderFlash(f, animations.flashInt);
            ModelGun.glowOff();
            renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(type.getPaintjob(item.func_77960_j())));
            GL11.glPopMatrix();
        }
    }

    private void renderDetachedGunSmoke(float f) {
        GL11.glPushMatrix();
        GL11.glPushAttrib((int)1048575);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)false);
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        float currentYaw = player.field_70177_z;
        float currentPitch = player.field_70125_A;
        for (GunSmoke smoke : FlansModClient.detachedGunSmokeList) {
            if (smoke == null || smoke.smokeModel == null) continue;
            float x = smoke.lastPos.x + (smoke.pos.x - smoke.lastPos.x) * smoothing;
            float y = smoke.lastPos.y + (smoke.pos.y - smoke.lastPos.y) * smoothing;
            float z = smoke.lastPos.z + (smoke.pos.z - smoke.lastPos.z) * smoothing;
            GL11.glPushMatrix();
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)smoke.alpha);
            float yawDelta = MathHelper.func_76142_g((float)(smoke.spawnYaw - currentYaw));
            float pitchDelta = smoke.spawnPitch - currentPitch;
            GL11.glRotatef((float)(-pitchDelta), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-yawDelta), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glTranslatef((float)x, (float)y, (float)z);
            GL11.glRotatef((float)smoke.rotY, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)smoke.rotZ, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)smoke.rotX, (float)1.0f, (float)0.0f, (float)0.0f);
            renderEngine.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(smoke.smokeTexture));
            float scale = smoke.getScale();
            GL11.glScalef((float)scale, (float)scale, (float)scale);
            smoke.smokeModel.renderSmoke(f);
            GL11.glPopMatrix();
        }
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glPopAttrib();
        GL11.glPopMatrix();
    }

    private void createChamberSmokeIfNeeded(GunType type, ModelGun model, GunAnimations animations) {
        if (!animations.createChamberSmoke) {
            return;
        }
        animations.createChamberSmoke = false;
        if (!model.hasChamberSmoke || type.chamberSmokeModel == null || type.chamberSmokeTexture == null) {
            return;
        }
        if (model.chamberSmokeVanishConst <= 0.0f) {
            return;
        }
        Vector3f spawn = new Vector3f(model.chamberSmokePoint);
        spawn.scale(type.modelScale);
        Vector3f vel = new Vector3f(model.chamberSmokeVelocity.x + model.chamberSmokeRandomVelocity.x * (FlansModClient.rand.nextFloat() - 0.5f), model.chamberSmokeVelocity.y + model.chamberSmokeRandomVelocity.y * (FlansModClient.rand.nextFloat() - 0.5f), model.chamberSmokeVelocity.z + model.chamberSmokeRandomVelocity.z * (FlansModClient.rand.nextFloat() - 0.5f));
        float rx = model.chamberSmokeFreeRotate ? FlansModClient.rand.nextFloat() * 360.0f : 0.0f;
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        float yaw = player.field_70177_z;
        float pitch = player.field_70125_A;
        FlansModClient.detachedGunSmokeList[FlansModClient.currentDetachedSmokeIndex].set(type.chamberSmokeModel, type.chamberSmokeTexture, model.chamberSmokeScale, model.chamberSmokeScaleEx, spawn, vel, rx, 0.0f, 0.0f, model.chamberSmokeVanishConst, yaw, pitch);
        FlansModClient.detachedGunSmokeList[FlansModClient.currentDetachedSmokeIndex].spawnYaw = yaw;
        FlansModClient.detachedGunSmokeList[FlansModClient.currentDetachedSmokeIndex].spawnPitch = pitch;
        if (++FlansModClient.currentDetachedSmokeIndex >= FlansModClient.detachedGunSmokeList.length) {
            FlansModClient.currentDetachedSmokeIndex = 0;
        }
    }

    private void renderGunSmoke(float f, GunAnimations animations) {
        GL11.glPushMatrix();
        GL11.glPushAttrib((int)1048575);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2929);
        GL11.glDepthMask((boolean)false);
        for (GunSmoke smoke : animations.muzzleSmokeList) {
            if (smoke == null || smoke.smokeModel == null) continue;
            float x = smoke.lastPos.x + (smoke.pos.x - smoke.lastPos.x) * smoothing;
            float y = smoke.lastPos.y + (smoke.pos.y - smoke.lastPos.y) * smoothing;
            float z = smoke.lastPos.z + (smoke.pos.z - smoke.lastPos.z) * smoothing;
            GL11.glPushMatrix();
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)smoke.alpha);
            GL11.glTranslatef((float)x, (float)y, (float)z);
            GL11.glRotatef((float)smoke.rotY, (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)smoke.rotZ, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)smoke.rotX, (float)1.0f, (float)0.0f, (float)0.0f);
            renderEngine.func_110577_a(FlansModResourceHandler.getAuxiliaryTexture(smoke.smokeTexture));
            float scale = smoke.getScale();
            GL11.glScalef((float)scale, (float)scale, (float)scale);
            smoke.smokeModel.renderSmoke(f);
            GL11.glPopMatrix();
        }
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glPopAttrib();
        GL11.glPopMatrix();
    }

    private void createMuzzleSmokeIfNeeded(GunType type, ModelGun model, AttachmentType barrelAttachment, AttachmentType gripAttachment, GunAnimations animations) {
        if (!animations.createMuzzleSmoke) {
            return;
        }
        animations.createMuzzleSmoke = false;
        if (!model.hasSmoke || type.muzzleSmokeModel == null || type.muzzleSmokeTexture == null) {
            return;
        }
        if (model.muzzleSmokeVanishConst <= 0.0f) {
            return;
        }
        Vector3f spawn = this.getMuzzleFlashPosition(model, barrelAttachment, gripAttachment);
        spawn.x += model.muzzleSmokeOffset.x;
        spawn.y += model.muzzleSmokeOffset.y;
        spawn.z += model.muzzleSmokeOffset.z;
        float rx = model.muzzleSmokeFreeRotate ? FlansModClient.rand.nextFloat() * 360.0f : 0.0f;
        animations.muzzleSmokeList[animations.currentMuzzleSmokeIndex].set(type.muzzleSmokeModel, type.muzzleSmokeTexture, model.muzzleSmokeScale, model.muzzleSmokeScaleEx, spawn, rx, 0.0f, 0.0f, model.muzzleSmokeVanishConst);
        ++animations.currentMuzzleSmokeIndex;
        if (animations.currentMuzzleSmokeIndex >= animations.muzzleSmokeList.length) {
            animations.currentMuzzleSmokeIndex = 0;
        }
    }

    private void handleGunRecoil(GunAnimations animations, ModelGun model, float recoilDistance, float recoilAngle) {
        float min = -1.5f;
        float max = 1.5f;
        float randomNum = new Random().nextFloat();
        float result = min + randomNum * (max - min);
        GL11.glTranslatef((float)0.0f, (float)0.0f, (float)0.0f);
        GL11.glTranslatef((float)(-(animations.lastGunRecoil + (animations.gunRecoil - animations.lastGunRecoil) * smoothing) * recoilDistance), (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)(-(animations.lastGunRecoil + (animations.gunRecoil - animations.lastGunRecoil) * smoothing) * recoilAngle), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)((-animations.lastGunRecoil + (animations.gunRecoil - animations.lastGunRecoil) * smoothing) * result * smoothing * model.ShakeDistance), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)((-animations.lastGunRecoil + (animations.gunRecoil - animations.lastGunRecoil) * smoothing) * result * smoothing * model.ShakeDistance), (float)1.0f, (float)0.0f, (float)0.0f);
        if (model.animationType == EnumAnimationType.SHOTGUN || model.animationType == EnumAnimationType.STRIKER && !animations.reloading) {
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * -5.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * 5.0f), (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (model.animationType == EnumAnimationType.RIFLE_TOP) {
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * -9.0f), (float)4.0f, (float)1.0f, (float)1.0f);
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastPumped + (animations.pumped - animations.lastPumped) * smoothing)) * 15.0f), (float)1.0f, (float)0.0f, (float)0.0f);
        }
        if (model.isSingleAction) {
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastGunPullback + (animations.gunPullback - animations.lastGunPullback) * smoothing)) * -5.0f), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-(1.0f - Math.abs(animations.lastGunPullback + (animations.gunPullback - animations.lastGunPullback) * smoothing)) * 2.5f), (float)1.0f, (float)0.0f, (float)0.0f);
        }
    }

    private void preRenderAttachment(AttachmentType attachment, ItemStack stack, Vector3f model, GunType type) {
        Paintjob paintjob = attachment.getPaintjob(stack.func_77960_j());
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(paintjob));
        GL11.glTranslatef((float)(model.x * type.modelScale), (float)(model.y * type.modelScale), (float)(model.z * type.modelScale));
        GL11.glScalef((float)attachment.modelScale, (float)attachment.modelScale, (float)attachment.modelScale);
    }

    private void postRenderAttachment(AttachmentType attachment, ItemStack stack, float f) {
        Paintjob paintjob = attachment.getPaintjob(stack.func_77960_j());
        ModelAttachment model = attachment.model;
        if (model != null) {
            model.renderAttachment(f);
            PictureInPictureEffect.renderAttachmentLens(attachment, f);
        }
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(paintjob));
    }

    private void renderAttachmentAmmo(float f, AttachmentType grip, ModelGun model, Paintjob ammo, Paintjob otherAmmo) {
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(ammo));
        GL11.glTranslatef((float)model.gripAttachPoint.x, (float)model.gripAttachPoint.y, (float)model.gripAttachPoint.z);
        grip.model.renderAttachmentAmmo(f);
        renderEngine.func_110577_a(FlansModResourceHandler.getPaintjobTexture(otherAmmo));
    }

    private void renderFirstPersonArm(EntityPlayer player, ModelGun model, GunType type, GunAnimations anim, AttachmentType gripAttachment, boolean secondary) {
        int i;
        ModelCustomArmour armor;
        ItemTeamArmour item;
        String a;
        Minecraft mc = Minecraft.func_71410_x();
        ModelBiped modelBipedMain = new ModelBiped(0.0f);
        mc.field_71446_o.func_110577_a(mc.field_71439_g.func_110306_p());
        float f = 1.0f;
        GL11.glColor3f((float)f, (float)f, (float)f);
        modelBipedMain.field_78095_p = 0.0f;
        float effectiveReloadAnimationProgress = anim.lastReloadAnimationProgress + (anim.reloadAnimationProgress - anim.lastReloadAnimationProgress) * smoothing;
        boolean secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        GL11.glPushMatrix();
        if (type.useRightArmGLTFAnimation && anim.switchAnimationProgress > 0.0f && anim.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            float p = MathHelper.func_76131_a((float)((anim.switchAnimationProgress + smoothing) / anim.switchAnimationLength), (float)0.0f, (float)1.0f);
            RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, p, type.switchAnimation, type.switchAnimation);
        } else if (type.useRightArmGLTFAnimation && anim.secondaryModeSwitching && secondaryAnimAllowed) {
            float effectiveSecondarySwitchProgress = anim.lastSecondaryModeSwitchProgress + (anim.secondaryModeSwitchProgress - anim.lastSecondaryModeSwitchProgress) * smoothing;
            String string = a = anim.switchingToSecondary ? type.secondarySwitchAnimation : type.secondaryUnSwitchAnimation;
            if (a != null) {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveSecondarySwitchProgress, a, a);
            }
        } else if (anim.reloading && type.useRightArmGLTFAnimation) {
            if ((anim.singlesReload || anim.loopReload && type.useLoopReloadAnimation) && !secondary) {
                RenderArms.playSinglesReloadGLTFOnArm(type, anim, model, effectiveReloadAnimationProgress, EnumAnimationPart.RIGHT_ARM);
            } else if (secondary && secondaryAnimAllowed && type.secondaryReloadAnimation != null) {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveReloadAnimationProgress, type.secondaryReloadAnimation, type.secondaryReloadAnimation);
            } else if (anim.tacticalReload && type.useTacticalReloadAnimation) {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveReloadAnimationProgress, type.tacticalReloadGLTFAnimation, type.tacticalReloadGLTFAnimation);
            } else {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveReloadAnimationProgress, type.gLTFAnimation, type.gLTFAnimation);
            }
        } else if (!anim.reloading && type.useRightArmGLTFAnimation && type.actionAnimation != null && RenderArms.isActionActive(anim)) {
            RenderArms.renderGLTFRightArmAction(model, anim, smoothing, type);
        } else if (!anim.reloading && model.righthandPump) {
            RenderArms.renderArmPump(model, anim, smoothing, model.rightArmRot, model.rightArmPos);
        } else if ((double)anim.charged < 0.9 && model.leftHandAmmo && model.rightHandCharge && anim.charged != -1.0f) {
            RenderArms.renderArmCharge(model, anim, smoothing, model.rightArmChargeRot, model.rightArmChargePos);
        } else if ((double)anim.pumped < 0.9 && model.rightHandBolt && model.leftHandAmmo) {
            RenderArms.renderArmBolt(model, anim, smoothing, model.rightArmChargeRot, model.rightArmChargePos);
        } else if (!anim.reloading && !model.righthandPump) {
            if (type.useRightArmGLTFAnimation) {
                RenderArms.renderGLTFRightArmDefault(model, anim, smoothing, model.rightArmRot, model.rightArmPos);
            } else {
                RenderArms.renderArmDefault(model, anim, smoothing, model.rightArmRot, model.rightArmPos);
            }
        } else {
            RenderArms.renderArmReload(model, anim, smoothing, model.rightArmReloadRot, model.rightArmReloadPos);
        }
        GL11.glScalef((float)model.rightArmScale.x, (float)model.rightArmScale.y, (float)model.rightArmScale.z);
        modelBipedMain.func_78087_a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, (Entity)player);
        modelBipedMain.field_78112_f.field_82908_p = 0.0f;
        if (!model.rightHandAmmo) {
            if (!player.func_70644_a(Potion.field_76441_p)) {
                modelBipedMain.field_78112_f.func_78785_a(0.0625f);
            }
            for (int a2 = 0; a2 < 4; ++a2) {
                if (Minecraft.func_71410_x().field_71439_g.func_82169_q(a2) != null && Minecraft.func_71410_x().field_71439_g.func_82169_q(a2).func_77973_b() instanceof ItemTeamArmour) {
                    item = (ItemTeamArmour)Minecraft.func_71410_x().field_71439_g.func_82169_q(a2).func_77973_b();
                    armor = (ModelCustomArmour)item.type.GetModel();
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("flansmod:armor/" + item.type.armourTextureName + "_" + (item.type.type == 2 ? "2" : "1") + ".png"));
                    if (item != null && armor != null) {
                        for (i = 0; i < armor.rightArmModel.length; ++i) {
                            armor.rightArmModel[i].field_78795_f = modelBipedMain.field_78112_f.field_78795_f;
                            armor.rightArmModel[i].field_78796_g = modelBipedMain.field_78112_f.field_78796_g;
                            armor.rightArmModel[i].field_78808_h = modelBipedMain.field_78112_f.field_78808_h;
                            armor.rightArmModel[i].field_78800_c = modelBipedMain.field_78112_f.field_78800_c;
                            armor.rightArmModel[i].field_78797_d = modelBipedMain.field_78112_f.field_78797_d;
                            armor.rightArmModel[i].field_78798_e = modelBipedMain.field_78112_f.field_78798_e;
                            armor.rightArmModel[i].func_78785_a(0.0625f);
                        }
                    }
                }
                mc.field_71446_o.func_110577_a(mc.field_71439_g.func_110306_p());
            }
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        if (type.useLeftArmGLTFAnimation && anim.switchAnimationProgress > 0.0f && anim.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            float p = MathHelper.func_76131_a((float)((anim.switchAnimationProgress + smoothing) / anim.switchAnimationLength), (float)0.0f, (float)1.0f);
            RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, p, type.switchAnimation, type.switchAnimation);
        } else if (type.useRightArmGLTFAnimation && anim.secondaryModeSwitching && secondaryAnimAllowed) {
            float effectiveSecondarySwitchProgress = anim.lastSecondaryModeSwitchProgress + (anim.secondaryModeSwitchProgress - anim.lastSecondaryModeSwitchProgress) * smoothing;
            String string = a = anim.switchingToSecondary ? type.secondarySwitchAnimation : type.secondaryUnSwitchAnimation;
            if (a != null) {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveSecondarySwitchProgress, a, a);
            }
        } else if (anim.reloading && type.useLeftArmGLTFAnimation) {
            if ((anim.singlesReload || anim.loopReload && type.useLoopReloadAnimation) && !secondary) {
                RenderArms.playSinglesReloadGLTFOnArm(type, anim, model, effectiveReloadAnimationProgress, EnumAnimationPart.LEFT_ARM);
            } else if (secondary && secondaryAnimAllowed && type.secondaryReloadAnimation != null) {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveReloadAnimationProgress, type.secondaryReloadAnimation, type.secondaryReloadAnimation);
            } else if (anim.tacticalReload && type.useTacticalReloadAnimation) {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveReloadAnimationProgress, type.tacticalReloadGLTFAnimation, type.tacticalReloadGLTFAnimation);
            } else {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveReloadAnimationProgress, type.gLTFAnimation, type.gLTFAnimation);
            }
        } else if (!anim.reloading && type.useLeftArmGLTFAnimation && type.actionAnimation != null && RenderArms.isActionActive(anim)) {
            RenderArms.renderGLTFLeftArmAction(model, anim, smoothing, type);
        } else if (!anim.reloading && model.lefthandPump) {
            RenderArms.renderArmPump(model, anim, smoothing, model.leftArmRot, model.leftArmPos);
        } else if ((double)anim.charged < 0.9 && model.rightHandCharge && model.leftHandAmmo && anim.charged != -1.0f) {
            RenderArms.renderArmCharge(model, anim, smoothing, model.leftArmChargeRot, model.leftArmChargePos);
        } else if ((double)anim.pumped < 0.9 && model.rightHandBolt && model.leftHandAmmo) {
            RenderArms.renderArmBolt(model, anim, smoothing, model.leftArmChargeRot, model.leftArmChargePos);
        } else if (!anim.reloading && !model.lefthandPump) {
            if (type.useLeftArmGLTFAnimation) {
                RenderArms.renderGLTFLeftArmDefault(model, anim, smoothing, model.leftArmRot, model.leftArmPos);
            } else {
                RenderArms.renderArmDefault(model, anim, smoothing, model.leftArmRot, model.leftArmPos);
            }
        } else {
            RenderArms.renderArmReload(model, anim, smoothing, model.leftArmReloadRot, model.leftArmReloadPos);
        }
        GL11.glScalef((float)model.leftArmScale.x, (float)model.leftArmScale.y, (float)model.leftArmScale.z);
        modelBipedMain.field_78113_g.field_82908_p = 0.0f;
        if (!model.leftHandAmmo) {
            if (!player.func_70644_a(Potion.field_76441_p)) {
                modelBipedMain.field_78113_g.func_78785_a(0.0625f);
            }
            for (int a3 = 0; a3 < 4; ++a3) {
                if (Minecraft.func_71410_x().field_71439_g.func_82169_q(a3) == null || !(Minecraft.func_71410_x().field_71439_g.func_82169_q(a3).func_77973_b() instanceof ItemTeamArmour)) continue;
                item = (ItemTeamArmour)Minecraft.func_71410_x().field_71439_g.func_82169_q(a3).func_77973_b();
                armor = (ModelCustomArmour)item.type.GetModel();
                Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("flansmod:armor/" + item.type.armourTextureName + "_" + (item.type.type == 2 ? "2" : "1") + ".png"));
                if (item == null || armor == null) continue;
                for (i = 0; i < armor.leftArmModel.length; ++i) {
                    armor.leftArmModel[i].field_78795_f = modelBipedMain.field_78113_g.field_78795_f;
                    armor.leftArmModel[i].field_78796_g = modelBipedMain.field_78113_g.field_78796_g;
                    armor.leftArmModel[i].field_78808_h = modelBipedMain.field_78113_g.field_78808_h;
                    armor.leftArmModel[i].field_78800_c = modelBipedMain.field_78113_g.field_78800_c;
                    armor.leftArmModel[i].field_78797_d = modelBipedMain.field_78113_g.field_78797_d;
                    armor.leftArmModel[i].field_78798_e = modelBipedMain.field_78113_g.field_78798_e;
                    armor.leftArmModel[i].func_78785_a(0.0625f);
                }
            }
        }
        GL11.glPopMatrix();
    }

    private void renderAnimArm(EntityPlayer player, ModelGun model, GunType type, GunAnimations anim, AttachmentType gripAttachment, boolean secondary) {
        int i;
        ModelCustomArmour armor;
        ItemTeamArmour item;
        String a;
        boolean secondaryAnimAllowed;
        Minecraft mc = Minecraft.func_71410_x();
        ModelBiped modelBipedMain = new ModelBiped(0.0f);
        mc.field_71446_o.func_110577_a(mc.field_71439_g.func_110306_p());
        GL11.glPushMatrix();
        GL11.glScalef((float)(1.0f / type.modelScale), (float)(1.0f / type.modelScale), (float)(1.0f / type.modelScale));
        float f = 1.0f;
        GL11.glColor3f((float)f, (float)f, (float)f);
        modelBipedMain.field_78095_p = 0.0f;
        GL11.glPushMatrix();
        float effectiveReloadAnimationProgress = anim.lastReloadAnimationProgress + (anim.reloadAnimationProgress - anim.lastReloadAnimationProgress) * smoothing;
        boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
        if (type.useRightArmGLTFAnimation && anim.switchAnimationProgress > 0.0f && anim.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            float p = MathHelper.func_76131_a((float)((anim.switchAnimationProgress + smoothing) / anim.switchAnimationLength), (float)0.0f, (float)1.0f);
            RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, p, type.switchAnimation, type.switchAnimation);
        } else if (type.useRightArmGLTFAnimation && anim.secondaryModeSwitching && secondaryAnimAllowed) {
            float effectiveSecondarySwitchProgress = anim.lastSecondaryModeSwitchProgress + (anim.secondaryModeSwitchProgress - anim.lastSecondaryModeSwitchProgress) * smoothing;
            String string = a = anim.switchingToSecondary ? type.secondarySwitchAnimation : type.secondaryUnSwitchAnimation;
            if (a != null) {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveSecondarySwitchProgress, a, a);
            }
        } else if (anim.reloading && type.useRightArmGLTFAnimation) {
            if ((anim.singlesReload || anim.loopReload && type.useLoopReloadAnimation) && !secondary) {
                RenderArms.playSinglesReloadGLTFOnArm(type, anim, model, effectiveReloadAnimationProgress, EnumAnimationPart.RIGHT_ARM);
            } else if (secondary && secondaryAnimAllowed && type.secondaryReloadAnimation != null) {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveReloadAnimationProgress, type.secondaryReloadAnimation, type.secondaryReloadAnimation);
            } else if (anim.tacticalReload && type.useTacticalReloadAnimation) {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveReloadAnimationProgress, type.tacticalReloadGLTFAnimation, type.tacticalReloadGLTFAnimation);
            } else {
                RenderArms.renderGLTFRightArmReload(model.rightArmPos, model.rightArmRot, effectiveReloadAnimationProgress, type.gLTFAnimation, type.gLTFAnimation);
            }
        } else if (!anim.reloading && type.useRightArmGLTFAnimation && type.actionAnimation != null && RenderArms.isActionActive(anim)) {
            RenderArms.renderGLTFRightArmAction(model, anim, smoothing, type);
        } else if ((double)anim.charged < 0.9 && model.rightHandCharge && model.rightHandAmmo && anim.charged != -1.0f) {
            RenderArms.renderArmPump(model, anim, smoothing, model.rightArmRot, model.rightArmPos);
        } else if ((double)anim.pumped < 0.9 && model.rightHandBolt && model.rightHandAmmo && anim.pumped != -1.0f) {
            RenderArms.renderArmBolt(model, anim, smoothing, model.rightArmChargeRot, model.rightArmChargePos);
        } else if (!anim.reloading) {
            if (type.useRightArmGLTFAnimation) {
                RenderArms.renderGLTFRightArmDefault(model, anim, smoothing, model.rightArmRot, model.rightArmPos);
            } else {
                RenderArms.renderArmDefault(model, anim, smoothing, model.rightArmRot, model.rightArmPos);
            }
        } else {
            RenderArms.renderArmReload(model, anim, smoothing, model.rightArmReloadRot, model.rightArmReloadPos);
        }
        GL11.glScalef((float)model.rightArmScale.x, (float)model.rightArmScale.y, (float)model.rightArmScale.z);
        modelBipedMain.func_78087_a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, (Entity)player);
        modelBipedMain.field_78112_f.field_82908_p = 0.0f;
        if (model.rightHandAmmo) {
            if (!player.func_70644_a(Potion.field_76441_p)) {
                modelBipedMain.field_78112_f.func_78785_a(0.0625f);
            }
            for (int a2 = 0; a2 < 4; ++a2) {
                if (Minecraft.func_71410_x().field_71439_g.func_82169_q(a2) != null && Minecraft.func_71410_x().field_71439_g.func_82169_q(a2).func_77973_b() instanceof ItemTeamArmour) {
                    item = (ItemTeamArmour)Minecraft.func_71410_x().field_71439_g.func_82169_q(a2).func_77973_b();
                    armor = (ModelCustomArmour)item.type.GetModel();
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("flansmod:armor/" + item.type.armourTextureName + "_" + (item.type.type == 2 ? "2" : "1") + ".png"));
                    if (item != null && armor != null) {
                        for (i = 0; i < armor.rightArmModel.length; ++i) {
                            armor.rightArmModel[i].field_78795_f = modelBipedMain.field_78112_f.field_78795_f;
                            armor.rightArmModel[i].field_78796_g = modelBipedMain.field_78112_f.field_78796_g;
                            armor.rightArmModel[i].field_78808_h = modelBipedMain.field_78112_f.field_78808_h;
                            armor.rightArmModel[i].field_78800_c = modelBipedMain.field_78112_f.field_78800_c;
                            armor.rightArmModel[i].field_78797_d = modelBipedMain.field_78112_f.field_78797_d;
                            armor.rightArmModel[i].field_78798_e = modelBipedMain.field_78112_f.field_78798_e;
                            armor.rightArmModel[i].func_78785_a(0.0625f);
                        }
                    }
                }
                mc.field_71446_o.func_110577_a(mc.field_71439_g.func_110306_p());
            }
        }
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        if (type.useLeftArmGLTFAnimation && anim.switchAnimationProgress > 0.0f && anim.switchAnimationLength > 0.0f && type.switchAnimation != null) {
            float p = MathHelper.func_76131_a((float)((anim.switchAnimationProgress + smoothing) / anim.switchAnimationLength), (float)0.0f, (float)1.0f);
            RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, p, type.switchAnimation, type.switchAnimation);
        } else if (type.useRightArmGLTFAnimation && anim.secondaryModeSwitching && secondaryAnimAllowed) {
            float effectiveSecondarySwitchProgress = anim.lastSecondaryModeSwitchProgress + (anim.secondaryModeSwitchProgress - anim.lastSecondaryModeSwitchProgress) * smoothing;
            String string = a = anim.switchingToSecondary ? type.secondarySwitchAnimation : type.secondaryUnSwitchAnimation;
            if (a != null) {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveSecondarySwitchProgress, a, a);
            }
        } else if (anim.reloading && type.useLeftArmGLTFAnimation) {
            if ((anim.singlesReload || anim.loopReload && type.useLoopReloadAnimation) && !secondary) {
                RenderArms.playSinglesReloadGLTFOnArm(type, anim, model, effectiveReloadAnimationProgress, EnumAnimationPart.LEFT_ARM);
            } else if (secondary && secondaryAnimAllowed && type.secondaryReloadAnimation != null) {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveReloadAnimationProgress, type.secondaryReloadAnimation, type.secondaryReloadAnimation);
            } else if (anim.tacticalReload && type.useTacticalReloadAnimation) {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveReloadAnimationProgress, type.tacticalReloadGLTFAnimation, type.tacticalReloadGLTFAnimation);
            } else {
                RenderArms.renderGLTFLeftArmReload(model.leftArmPos, model.leftArmRot, effectiveReloadAnimationProgress, type.gLTFAnimation, type.gLTFAnimation);
            }
        } else if (!anim.reloading && type.useLeftArmGLTFAnimation && type.actionAnimation != null && RenderArms.isActionActive(anim)) {
            RenderArms.renderGLTFLeftArmAction(model, anim, smoothing, type);
        } else if ((double)anim.charged < 0.9 && model.leftHandCharge && model.leftHandAmmo && anim.charged != -1.0f) {
            RenderArms.renderArmCharge(model, anim, smoothing, model.leftArmChargeRot, model.leftArmChargePos);
        } else if (!anim.reloading && model.lefthandPump) {
            RenderArms.renderArmPump(model, anim, smoothing, model.leftArmRot, model.leftArmPos);
        } else if (!anim.reloading) {
            if (type.useLeftArmGLTFAnimation) {
                RenderArms.renderArmDefault(model, anim, smoothing, model.leftArmRot, model.leftArmPos);
            } else {
                RenderArms.renderGLTFLeftArmDefault(model, anim, smoothing, model.leftArmRot, model.leftArmPos);
            }
        } else if ((double)effectiveReloadAnimationProgress < 0.5 && model.stagedleftArmReloadPos.x != 0.0f) {
            RenderArms.renderArmReload(model, anim, smoothing, model.leftArmReloadRot, model.leftArmReloadPos);
        } else if ((double)effectiveReloadAnimationProgress > 0.5 && model.stagedleftArmReloadPos.x != 0.0f) {
            RenderArms.renderArmReload(model, anim, smoothing, model.stagedleftArmReloadRot, model.stagedleftArmReloadPos);
        } else {
            RenderArms.renderArmReload(model, anim, smoothing, model.leftArmReloadRot, model.leftArmReloadPos);
        }
        GL11.glScalef((float)model.leftArmScale.x, (float)model.leftArmScale.y, (float)model.leftArmScale.z);
        modelBipedMain.field_78113_g.field_82908_p = 0.0f;
        if (model.leftHandAmmo) {
            if (!player.func_70644_a(Potion.field_76441_p)) {
                modelBipedMain.field_78113_g.func_78785_a(0.0625f);
            }
            for (int a3 = 0; a3 < 4; ++a3) {
                if (Minecraft.func_71410_x().field_71439_g.func_82169_q(a3) == null || !(Minecraft.func_71410_x().field_71439_g.func_82169_q(a3).func_77973_b() instanceof ItemTeamArmour)) continue;
                item = (ItemTeamArmour)Minecraft.func_71410_x().field_71439_g.func_82169_q(a3).func_77973_b();
                armor = (ModelCustomArmour)item.type.GetModel();
                Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("flansmod:armor/" + item.type.armourTextureName + "_" + (item.type.type == 2 ? "2" : "1") + ".png"));
                if (item == null || armor == null) continue;
                for (i = 0; i < armor.leftArmModel.length; ++i) {
                    armor.leftArmModel[i].field_78795_f = modelBipedMain.field_78113_g.field_78795_f;
                    armor.leftArmModel[i].field_78796_g = modelBipedMain.field_78113_g.field_78796_g;
                    armor.leftArmModel[i].field_78808_h = modelBipedMain.field_78113_g.field_78808_h;
                    armor.leftArmModel[i].field_78800_c = modelBipedMain.field_78113_g.field_78800_c;
                    armor.leftArmModel[i].field_78797_d = modelBipedMain.field_78113_g.field_78797_d;
                    armor.leftArmModel[i].field_78798_e = modelBipedMain.field_78113_g.field_78798_e;
                    armor.leftArmModel[i].func_78785_a(0.0625f);
                }
            }
        }
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }

    private float getEndLoadedDistance(AttachmentType grip, GunType gun, ItemStack gunStack) {
        if (grip != null && gun.getSecondaryFire(gunStack)) {
            return grip.model.endLoadedAmmoDistance;
        }
        return gun.model.endLoadedAmmoDistance;
    }

    private float getNumBulletsInReload(GunAnimations animations, AttachmentType grip, GunType gun, ItemStack gunStack) {
        if (animations.singlesReload) {
            return animations.reloadAmmoCount;
        }
        return gun.model.numBulletsInReloadAnimation;
    }

    private float getRecoilDistance(AttachmentType grip, GunType gun, ItemStack gunStack) {
        if (grip != null && gun.getSecondaryFire(gunStack)) {
            return grip.model.recoilDistance;
        }
        return gun.model.RecoilSlideDistance;
    }

    private float getRecoilAngle(AttachmentType grip, GunType gun, ItemStack gunStack) {
        if (grip != null && gun.getSecondaryFire(gunStack)) {
            return grip.model.recoilAngle;
        }
        return gun.model.RotateSlideDistance;
    }

    public static void applyGunBob(float partialTicks, float intensity, EntityPlayer player, float adsSwitch) {
        float bob = FlansModClient.lastGunBob + (FlansModClient.gunBob - FlansModClient.lastGunBob) * partialTicks;
        float bobSpeed = FlansModClient.lastGunBobSpeed + (FlansModClient.gunBobSpeed - FlansModClient.lastGunBobSpeed) * partialTicks;
        float jump = FlansModClient.lastJumpProgress + (FlansModClient.jumpProgress - FlansModClient.lastJumpProgress) * partialTicks;
        float finalIntensity = intensity * (1.0f - adsSwitch * 0.85f);
        float jumpDampen = 1.0f - jump * 0.5f;
        bob *= finalIntensity;
        if ((bob *= jumpDampen) < 0.01f) {
            return;
        }
        float walkDelta = player.field_70140_Q - player.field_70141_P;
        float walkCycle = -(player.field_70141_P + walkDelta * partialTicks);
        float cycle = walkCycle * (float)Math.PI * 0.6f;
        float horizontal = MathHelper.func_76126_a((float)cycle);
        float vertical = MathHelper.func_76134_b((float)(cycle * 2.0f));
        GL11.glTranslatef((float)0.0f, (float)(-Math.abs(vertical) * 0.05f * bob * bobSpeed), (float)0.0f);
        GL11.glTranslatef((float)0.0f, (float)0.0f, (float)(MathHelper.func_76126_a((float)(cycle * 2.0f)) * 0.025f * bob * bobSpeed));
        GL11.glRotatef((float)(horizontal * 1.4f * bob * bobSpeed), (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)(MathHelper.func_76126_a((float)(cycle * 2.0f)) * 0.8f * bob * bobSpeed), (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)(horizontal * 0.6f * bob * bobSpeed), (float)0.0f, (float)1.0f, (float)0.0f);
    }

    private int getAmmoModelTypeForRendering(GunType gunType, ItemStack gunStack) {
        if (gunType == null || gunStack == null || !(gunStack.func_77973_b() instanceof ItemGun)) {
            return 1;
        }
        ItemGun gunItem = (ItemGun)gunStack.func_77973_b();
        int slots = gunType.getNumAmmoItemsInGun(gunStack);
        for (int i = 0; i < slots; ++i) {
            ItemStack ammoStack = gunItem.getBulletItemStack(gunStack, i);
            if (ammoStack == null || !(ammoStack.func_77973_b() instanceof ItemShootable) || ammoStack.func_77960_j() >= ammoStack.func_77958_k()) continue;
            ShootableType shootableType = ((ItemShootable)ammoStack.func_77973_b()).type;
            if (shootableType instanceof BulletType) {
                BulletType bulletType = (BulletType)shootableType;
                return bulletType.getAmmoModelTypeForGun(gunType.shortName);
            }
            return 1;
        }
        return 1;
    }

    private int predictAmmoModelTypeFromInventory(GunType gunType, ItemStack gunStack) {
        if (gunType == null || gunStack == null) {
            return -1;
        }
        EntityClientPlayerMP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return -1;
        }
        String preferredAmmoShortname = ((ItemGun)gunStack.func_77973_b()).getPreferredAmmoStack(gunStack);
        InventoryPlayer inv = player.field_71071_by;
        int bestSlot = -1;
        int bulletsInBestSlot = 0;
        boolean bestSlotIsPreferred = false;
        for (int j = 0; j < inv.func_70302_i_(); ++j) {
            ItemStack it = inv.func_70301_a(j);
            if (it == null || !(it.func_77973_b() instanceof ItemShootable) || !gunType.isAmmo(((ItemShootable)it.func_77973_b()).type, gunStack)) continue;
            int bullets = it.func_77958_k() - it.func_77960_j();
            boolean isPreferred = ((ItemShootable)it.func_77973_b()).type.shortName.equals(preferredAmmoShortname);
            if (isPreferred) {
                if (bestSlotIsPreferred && bullets <= bulletsInBestSlot) continue;
                bestSlot = j;
                bulletsInBestSlot = bullets;
                bestSlotIsPreferred = true;
                continue;
            }
            if (bestSlotIsPreferred || bullets <= bulletsInBestSlot) continue;
            bestSlot = j;
            bestSlotIsPreferred = false;
        }
        if (bestSlot == -1) {
            return -1;
        }
        ItemStack chosen = inv.func_70301_a(bestSlot);
        if (chosen == null || !(chosen.func_77973_b() instanceof ItemShootable)) {
            return -1;
        }
        ShootableType shootable = ((ItemShootable)chosen.func_77973_b()).type;
        if (shootable instanceof BulletType) {
            return ((BulletType)shootable).getAmmoModelTypeForGun(gunType.shortName);
        }
        return -1;
    }

    private Vector3f getMuzzleFlashPosition(ModelGun model, AttachmentType barrelAttachment, AttachmentType gripAttachment) {
        Vector3f base;
        Vector3f vector3f = base = model.muzzleFlashPoint == null ? Vector3f.Zero : model.muzzleFlashPoint;
        if (barrelAttachment != null) {
            Vector3f offset = barrelAttachment.model != null && barrelAttachment.model.attachmentFlashOffset != null ? barrelAttachment.model.attachmentFlashOffset : Vector3f.Zero;
            return new Vector3f(base.x + offset.x, base.y + offset.y, base.z + offset.z);
        }
        if (gripAttachment != null) {
            Vector3f offset = gripAttachment.model != null && gripAttachment.model.attachmentFlashOffset != null ? gripAttachment.model.attachmentFlashOffset : Vector3f.Zero;
            return new Vector3f(base.x + offset.x, base.y + offset.y, base.z + offset.z);
        }
        Vector3f offset = model.defaultBarrelFlashPoint == null ? Vector3f.Zero : model.defaultBarrelFlashPoint;
        return new Vector3f(base.x + offset.x, base.y + offset.y, base.z + offset.z);
    }

    private int getDisplayedFeedRounds(ModelGun model, GunAnimations animations, int numRounds, int maxRounds) {
        int capacity = Math.max(maxRounds, model.ammoCounterModel.length);
        if (capacity <= 0) {
            return numRounds;
        }
        if (animations.reloading) {
            float reloadProgress = animations.lastReloadAnimationProgress + (animations.reloadAnimationProgress - animations.lastReloadAnimationProgress) * smoothing;
            if (numRounds <= 0) {
                return capacity;
            }
            if (reloadProgress >= model.ammoSwapAnimationTime) {
                return capacity;
            }
            return numRounds;
        }
        if (animations.suppressEmptySlideTicks > 0 && numRounds <= 0) {
            return capacity;
        }
        return numRounds;
    }

    public static void playGLTFAnimationsOnPart(IItemRenderer.ItemRenderType rtype, GunType type, GunAnimations animations, ModelGun model, AttachmentType gripAttachment, boolean secondary, EnumAnimationPart part, Vector3f rotationPoint) {
        if (rtype == IItemRenderer.ItemRenderType.EQUIPPED_FIRST_PERSON) {
            boolean secondaryAnimAllowed;
            boolean bl = secondaryAnimAllowed = gripAttachment != null && gripAttachment.secondaryFire && gripAttachment.hasSecondaryModeAnimations;
            if (animations.switchAnimationProgress > 0.0f && animations.switchAnimationLength > 0.0f && type.switchAnimation != null) {
                float effectiveSwitchProgress = MathHelper.func_76131_a((float)((animations.switchAnimationProgress + smoothing) / animations.switchAnimationLength), (float)0.0f, (float)1.0f);
                GLTFAnimationController.playAnimation(effectiveSwitchProgress, part, type.switchAnimation, type.switchAnimation, false, type.modelScale, rotationPoint);
            } else if (animations.secondaryModeSwitching && secondaryAnimAllowed) {
                String a;
                float effectiveSecondarySwitchProgress = animations.lastSecondaryModeSwitchProgress + (animations.secondaryModeSwitchProgress - animations.lastSecondaryModeSwitchProgress) * smoothing;
                String string = a = animations.switchingToSecondary ? type.secondarySwitchAnimation : type.secondaryUnSwitchAnimation;
                if (a != null) {
                    GLTFAnimationController.playAnimation(effectiveSecondarySwitchProgress, part, a, a, false, gripAttachment.modelScale, rotationPoint);
                }
            } else if (animations.reloading) {
                float effectiveReloadAnimationProgress = animations.lastReloadAnimationProgress + (animations.reloadAnimationProgress - animations.lastReloadAnimationProgress) * smoothing;
                if (animations.singlesReload || animations.loopReload && type.useLoopReloadAnimation && !secondary) {
                    RenderGun.playSinglesReloadGLTFOnPart(type, animations, model, effectiveReloadAnimationProgress, part, rotationPoint);
                } else if (secondary && secondaryAnimAllowed && type.secondaryReloadAnimation != null) {
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, part, type.secondaryReloadAnimation, type.secondaryReloadAnimation, false, type.modelScale, rotationPoint);
                } else if (animations.tacticalReload && type.useTacticalReloadAnimation) {
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, part, type.tacticalReloadGLTFAnimation, type.tacticalReloadGLTFAnimation, false, type.modelScale, rotationPoint);
                } else {
                    GLTFAnimationController.playAnimation(effectiveReloadAnimationProgress, part, type.gLTFAnimation, type.gLTFAnimation, false, type.modelScale, rotationPoint);
                }
            }
        }
    }

    public static void playSinglesReloadGLTFOnPart(GunType type, GunAnimations animations, ModelGun model, float effectiveReloadAnimationProgress, EnumAnimationPart part, Vector3f rotationOffset) {
        SinglesReloadStage s = SinglesReloadStage.computeSinglesReloadStage(type, animations, model, effectiveReloadAnimationProgress);
        if (s == null) {
            return;
        }
        GLTFAnimationController.playAnimation(s.localProgress, part, s.anim, s.anim, false, type.modelScale, rotationOffset);
    }

    private void injectRotationTool(float f, ModelGun model) {
        ModelRotateTool rotateToolModel = new ModelRotateTool();
        GL11.glPushMatrix();
        ModelRotateTool tool = rotateToolModel;
        GL11.glTranslatef((float)model.rotationToolOffset.x, (float)model.rotationToolOffset.y, (float)model.rotationToolOffset.z);
        renderEngine.func_110577_a(new ResourceLocation("flansmod:skins/rotateTool.png"));
        tool.renderRotateTool(f);
        GL11.glTranslatef((float)(-model.rotationToolOffset.x), (float)(-model.rotationToolOffset.y), (float)(-model.rotationToolOffset.z));
        GL11.glPopMatrix();
    }
}

