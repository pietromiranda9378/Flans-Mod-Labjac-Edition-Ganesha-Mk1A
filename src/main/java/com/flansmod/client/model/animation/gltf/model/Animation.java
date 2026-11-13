/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.flansmod.client.model.animation.gltf.model;

import com.flansmod.client.model.animation.gltf.model.Bone;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class Animation {
    private boolean loop;
    @SerializedName(value="animation_length")
    private double animationLength;
    private Map<String, Bone> bones;
    @SerializedName(value="particle_effects")
    private Map<String, Object> particleEffects;

    public Animation(boolean loop, double animationLength, Map<String, Bone> bones, Map<String, Object> particleEffects) {
        this.loop = loop;
        this.animationLength = animationLength;
        this.bones = bones;
        this.particleEffects = particleEffects;
    }

    public Animation() {
    }

    public boolean isLoop() {
        return this.loop;
    }

    public void setLoop(boolean loop) {
        this.loop = loop;
    }

    public double getAnimationLength() {
        return this.animationLength;
    }

    public void setAnimationLength(double animationLength) {
        this.animationLength = animationLength;
    }

    public Map<String, Bone> getBones() {
        return this.bones;
    }

    public void setBones(Map<String, Bone> bones) {
        this.bones = bones;
    }

    public Map<String, Object> getParticleEffects() {
        return this.particleEffects;
    }

    public void setParticleEffects(Map<String, Object> particleEffects) {
        this.particleEffects = particleEffects;
    }

    public String toString() {
        return "Animation{loop=" + this.loop + ", animationLength=" + this.animationLength + ", bones=" + this.bones + ", particleEffects=" + this.particleEffects + '}';
    }
}

