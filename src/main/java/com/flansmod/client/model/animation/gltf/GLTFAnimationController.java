/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.model.animation.gltf;

import com.flansmod.client.model.animation.gltf.AnimationResourceHandler;
import com.flansmod.client.model.animation.gltf.model.Animation;
import com.flansmod.client.model.animation.gltf.model.Bone;
import com.flansmod.client.model.animation.gltf.model.EnumAnimationPart;
import com.flansmod.common.vector.Vector3f;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class GLTFAnimationController {
    public static float rArmOffset = 0.3f;
    public static float lArmOffset = -0.3f;

    public static void playAnimation(float animationProgress, EnumAnimationPart animationPart, String animationKey, String animationName) {
        GLTFAnimationController.playAnimation(animationProgress, animationPart, animationKey, animationName, true, 1.0f);
    }

    public static void playAnimation(float animationProgress, EnumAnimationPart animationPart, String animationKey, String animationName, boolean normalize, float scale) {
        GLTFAnimationController.playAnimation(animationProgress, animationPart, animationKey, animationName, normalize, scale, null);
    }

    public static void playAnimation(float animationProgress, EnumAnimationPart animationPart, String animationKey, String animationName, boolean normalize, float scale, Vector3f rotationOffset) {
        float keyFrameTime;
        Animation animation = AnimationResourceHandler.animations.get(animationKey).getAnimations().get(animationName);
        if (animation == null) {
            return;
        }
        float length = (float)animation.getAnimationLength();
        Bone bone = animation.getBones().get(animationPart.shortname);
        if (bone == null) {
            return;
        }
        Map<Float, Vector3f> positionKeyFrames = bone.getPosition();
        Map<Float, Vector3f> rotationKeyFrames = bone.getRotation();
        float currentTime = animationProgress * length;
        float prevPositionKeyFrameTime = 0.0f;
        float nextPositionKeyFrameTime = length;
        float prevRotationKeyFrameTime = 0.0f;
        float nextRotationKeyFrameTime = length;
        Vector3f prevPosition = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f nextPosition = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f prevRotation = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f nextRotation = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f translate = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f rotate = new Vector3f(0.0f, 0.0f, 0.0f);
        if (positionKeyFrames != null && positionKeyFrames.size() > 0) {
            for (Map.Entry<Float, Vector3f> entry : positionKeyFrames.entrySet()) {
                keyFrameTime = entry.getKey().floatValue();
                Vector3f keyFramePosition = entry.getValue();
                if (keyFrameTime <= currentTime && keyFrameTime >= prevPositionKeyFrameTime) {
                    prevPositionKeyFrameTime = keyFrameTime;
                    prevPosition.set(keyFramePosition);
                }
                if (!(keyFrameTime >= currentTime) || !(keyFrameTime <= nextPositionKeyFrameTime)) continue;
                nextPositionKeyFrameTime = keyFrameTime;
                nextPosition.set(keyFramePosition);
            }
            float positionInterpolationFactor = nextPositionKeyFrameTime != prevPositionKeyFrameTime ? (currentTime - prevPositionKeyFrameTime) / (nextPositionKeyFrameTime - prevPositionKeyFrameTime) : 0.0f;
            Vector3f.lerp(prevPosition, nextPosition, positionInterpolationFactor, translate);
        }
        if (rotationKeyFrames != null && rotationKeyFrames.size() > 0) {
            for (Map.Entry<Float, Vector3f> entry : rotationKeyFrames.entrySet()) {
                keyFrameTime = entry.getKey().floatValue();
                Vector3f keyFrameRotation = entry.getValue();
                if (keyFrameTime <= currentTime && keyFrameTime >= prevRotationKeyFrameTime) {
                    prevRotationKeyFrameTime = keyFrameTime;
                    prevRotation.set(keyFrameRotation);
                }
                if (!(keyFrameTime >= currentTime) || !(keyFrameTime <= nextRotationKeyFrameTime)) continue;
                nextRotationKeyFrameTime = keyFrameTime;
                nextRotation.set(keyFrameRotation);
            }
            float rotationInterpolationFactor = nextRotationKeyFrameTime != prevRotationKeyFrameTime ? (currentTime - prevRotationKeyFrameTime) / (nextRotationKeyFrameTime - prevRotationKeyFrameTime) : 0.0f;
            Vector3f.lerp(prevRotation, nextRotation, rotationInterpolationFactor, rotate);
        }
        if (normalize) {
            GL11.glTranslatef((float)(-translate.x / 16.0f), (float)(translate.y / 16.0f), (float)(translate.z / 16.0f));
        } else {
            float normalizeFactor = 16.0f * scale;
            GL11.glTranslatef((float)(-translate.x / normalizeFactor), (float)(translate.y / normalizeFactor), (float)(translate.z / normalizeFactor));
        }
        if (rotationOffset != null) {
            GL11.glTranslatef((float)rotationOffset.x, (float)rotationOffset.y, (float)rotationOffset.z);
            GL11.glRotatef((float)rotate.z, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-rotate.y), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-rotate.x), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glTranslatef((float)(-rotationOffset.x), (float)(-rotationOffset.y), (float)(-rotationOffset.z));
        } else {
            GL11.glRotatef((float)rotate.z, (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-rotate.y), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-rotate.x), (float)1.0f, (float)0.0f, (float)0.0f);
        }
    }

    public static void playArmAnimation(float animationProgress, EnumAnimationPart animationPart, String animationKey, String animationName) {
        float keyFrameTime;
        Animation animation = AnimationResourceHandler.animations.get(animationKey).getAnimations().get(animationName);
        if (animation == null) {
            return;
        }
        float length = (float)animation.getAnimationLength();
        Bone bone = animation.getBones().get(animationPart.shortname);
        if (bone == null) {
            return;
        }
        Map<Float, Vector3f> positionKeyFrames = bone.getPosition();
        Map<Float, Vector3f> rotationKeyFrames = bone.getRotation();
        float currentTime = animationProgress * length;
        float prevPositionKeyFrameTime = 0.0f;
        float nextPositionKeyFrameTime = length;
        float prevRotationKeyFrameTime = 0.0f;
        float nextRotationKeyFrameTime = length;
        Vector3f prevPosition = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f nextPosition = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f prevRotation = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f nextRotation = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f translate = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f rotate = new Vector3f(0.0f, 0.0f, 0.0f);
        if (positionKeyFrames != null && positionKeyFrames.size() > 0) {
            for (Map.Entry<Float, Vector3f> entry : positionKeyFrames.entrySet()) {
                keyFrameTime = entry.getKey().floatValue();
                Vector3f keyFramePosition = entry.getValue();
                if (keyFrameTime <= currentTime && keyFrameTime >= prevPositionKeyFrameTime) {
                    prevPositionKeyFrameTime = keyFrameTime;
                    prevPosition.set(keyFramePosition);
                }
                if (!(keyFrameTime >= currentTime) || !(keyFrameTime <= nextPositionKeyFrameTime)) continue;
                nextPositionKeyFrameTime = keyFrameTime;
                nextPosition.set(keyFramePosition);
            }
            float positionInterpolationFactor = nextPositionKeyFrameTime != prevPositionKeyFrameTime ? (currentTime - prevPositionKeyFrameTime) / (nextPositionKeyFrameTime - prevPositionKeyFrameTime) : 0.0f;
            Vector3f.lerp(prevPosition, nextPosition, positionInterpolationFactor, translate);
        }
        if (rotationKeyFrames != null && rotationKeyFrames.size() > 0) {
            for (Map.Entry<Float, Vector3f> entry : rotationKeyFrames.entrySet()) {
                keyFrameTime = entry.getKey().floatValue();
                Vector3f keyFrameRotation = entry.getValue();
                if (keyFrameTime <= currentTime && keyFrameTime >= prevRotationKeyFrameTime) {
                    prevRotationKeyFrameTime = keyFrameTime;
                    prevRotation.set(keyFrameRotation);
                }
                if (!(keyFrameTime >= currentTime) || !(keyFrameTime <= nextRotationKeyFrameTime)) continue;
                nextRotationKeyFrameTime = keyFrameTime;
                nextRotation.set(keyFrameRotation);
            }
            float rotationInterpolationFactor = nextRotationKeyFrameTime != prevRotationKeyFrameTime ? (currentTime - prevRotationKeyFrameTime) / (nextRotationKeyFrameTime - prevRotationKeyFrameTime) : 0.0f;
            Vector3f.lerp(prevRotation, nextRotation, rotationInterpolationFactor, rotate);
        }
        GL11.glTranslatef((float)(-translate.x / 16.0f), (float)(translate.y / 16.0f), (float)(translate.z / 16.0f));
        GL11.glRotatef((float)rotate.z, (float)0.0f, (float)0.0f, (float)1.0f);
        GL11.glRotatef((float)(-rotate.y), (float)0.0f, (float)1.0f, (float)0.0f);
        GL11.glRotatef((float)(-rotate.x), (float)1.0f, (float)0.0f, (float)0.0f);
        if (animationPart == EnumAnimationPart.RIGHT_ARM) {
            GL11.glTranslatef((float)rArmOffset, (float)-0.0f, (float)0.0f);
        } else if (animationPart == EnumAnimationPart.LEFT_ARM) {
            GL11.glTranslatef((float)lArmOffset, (float)-0.0f, (float)0.0f);
        }
    }
}

