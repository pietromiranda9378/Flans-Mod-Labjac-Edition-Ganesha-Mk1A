/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model;

import com.flansmod.client.model.GunAnimations;
import com.flansmod.client.model.ModelGun;
import com.flansmod.client.model.SinglesReloadStage;
import com.flansmod.client.model.animation.gltf.GLTFAnimationController;
import com.flansmod.client.model.animation.gltf.model.EnumAnimationPart;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.vector.Vector3f;
import org.lwjgl.opengl.GL11;

public class RenderArms {
    public static void renderArmPump(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotationPoint, Vector3f armPosition) {
        GL11.glTranslatef((float)(-(armPosition.x - Math.abs(anim.lastPumped + (anim.pumped - anim.lastPumped) * smoothing) / model.pumpModifier)), (float)armPosition.y, (float)armPosition.z);
        RenderArms.handleRotate(rotationPoint);
    }

    public static void renderArmCharge(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotationPoint, Vector3f armPosition) {
        RenderArms.handleRotate(rotationPoint);
        GL11.glTranslatef((float)(-(armPosition.x - Math.abs(anim.lastCharged + (anim.charged - anim.lastCharged) * smoothing) / model.chargeModifier.x)), (float)(-(armPosition.y - Math.abs(anim.lastCharged + (anim.charged - anim.lastCharged) * smoothing) / model.chargeModifier.y)), (float)(-(armPosition.z - Math.abs(anim.lastCharged + (anim.charged - anim.lastCharged) * smoothing) / model.chargeModifier.z)));
    }

    public static void renderArmBolt(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotationPoint, Vector3f armPosition) {
        RenderArms.handleRotate(rotationPoint);
        GL11.glTranslatef((float)(armPosition.x + Math.abs(anim.lastPumped + (anim.pumped - anim.lastPumped) * smoothing) / model.chargeModifier.x), (float)(armPosition.y + Math.abs(anim.lastPumped + (anim.pumped - anim.lastPumped) * smoothing) / model.chargeModifier.y), (float)(-(armPosition.z - Math.abs(anim.lastCharged + (anim.charged - anim.lastCharged) * smoothing) / model.chargeModifier.z)));
    }

    public static void renderArmDefault(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotationPoint, Vector3f armPosition) {
        RenderArms.handleRotate(rotationPoint);
        GL11.glTranslatef((float)armPosition.x, (float)armPosition.y, (float)armPosition.z);
    }

    public static void renderArmReload(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotationPoint, Vector3f armPosition) {
        RenderArms.handleRotate(rotationPoint);
        GL11.glTranslatef((float)armPosition.x, (float)armPosition.y, (float)armPosition.z);
    }

    public static void renderGLTFRightArmAction(ModelGun model, GunAnimations anim, float smoothing, GunType type) {
        float p = RenderArms.getEffectiveActionProgress(anim, smoothing);
        if (p < 0.0f) {
            return;
        }
        GLTFAnimationController.playArmAnimation(p, EnumAnimationPart.RIGHT_ARM, type.actionAnimation, type.actionAnimation);
    }

    public static void renderGLTFLeftArmAction(ModelGun model, GunAnimations anim, float smoothing, GunType type) {
        float p = RenderArms.getEffectiveActionProgress(anim, smoothing);
        if (p < 0.0f) {
            return;
        }
        GLTFAnimationController.playArmAnimation(p, EnumAnimationPart.LEFT_ARM, type.actionAnimation, type.actionAnimation);
    }

    public static void renderGLTFRightArmDefault(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotate, Vector3f translate) {
        if (model.enableNewArm) {
            GL11.glTranslatef((float)(-translate.x / 16.0f), (float)(translate.y / 16.0f), (float)(translate.z / 16.0f));
            GL11.glRotatef((float)rotate.z, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-rotate.y), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-rotate.x), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)GLTFAnimationController.rArmOffset, (float)-0.0f, (float)0.0f);
        } else {
            RenderArms.renderArmDefault(model, anim, smoothing, rotate, translate);
        }
    }

    public static void renderGLTFLeftArmDefault(ModelGun model, GunAnimations anim, float smoothing, Vector3f rotate, Vector3f translate) {
        if (model.enableNewArm) {
            GL11.glTranslatef((float)(-translate.x / 16.0f), (float)(translate.y / 16.0f), (float)(translate.z / 16.0f));
            GL11.glRotatef((float)rotate.z, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-rotate.y), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-rotate.x), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)GLTFAnimationController.lArmOffset, (float)-0.0f, (float)0.0f);
        } else {
            RenderArms.renderArmDefault(model, anim, smoothing, rotate, translate);
        }
    }

    public static void renderGLTFRightArmReload(Vector3f rotationPoint, Vector3f armPosition, float reloadProgress, String animationKey, String animationName) {
        GLTFAnimationController.playArmAnimation(reloadProgress, EnumAnimationPart.RIGHT_ARM, animationKey, animationName);
    }

    public static void renderGLTFLeftArmReload(Vector3f rotationPoint, Vector3f armPosition, float reloadProgress, String animationKey, String animationName) {
        GLTFAnimationController.playArmAnimation(reloadProgress, EnumAnimationPart.LEFT_ARM, animationKey, animationName);
    }

    public static void playSinglesReloadGLTFOnArm(GunType type, GunAnimations animations, ModelGun model, float effectiveReloadAnimationProgress, EnumAnimationPart armPart) {
        SinglesReloadStage s = SinglesReloadStage.computeSinglesReloadStage(type, animations, model, effectiveReloadAnimationProgress);
        if (s == null) {
            return;
        }
        GLTFAnimationController.playArmAnimation(s.localProgress, armPart, s.anim, s.anim);
    }

    private static void handleRotate(Vector3f rotationPoint) {
        GL11.glRotatef((float)rotationPoint.y, (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)rotationPoint.z, (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)rotationPoint.x, (float)1.0f, (float)0.0f, (float)0.0f);
    }

    public static float getEffectiveActionProgress(GunAnimations anim, float smoothing) {
        if (anim.pumped != -1.0f && anim.pumped < 0.9f) {
            float raw = anim.lastPumped + (anim.pumped - anim.lastPumped) * smoothing;
            return (raw + 1.0f) * 0.5f;
        }
        if (anim.charged != -1.0f && anim.charged < 0.9f) {
            float raw = anim.lastCharged + (anim.charged - anim.lastCharged) * smoothing;
            return (raw + 1.0f) * 0.5f;
        }
        return -1.0f;
    }

    public static boolean isActionActive(GunAnimations anim) {
        return anim.pumped != -1.0f && anim.pumped < 0.9f || anim.charged != -1.0f && anim.charged < 0.9f;
    }
}

