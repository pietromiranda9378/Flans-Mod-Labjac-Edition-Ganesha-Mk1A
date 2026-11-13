/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.flansmod.client.model.animation.gltf.model;

import com.flansmod.client.model.animation.gltf.model.Animation;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class AnimationFile {
    @SerializedName(value="format_version")
    private String formatVersion;
    private Map<String, Animation> animations;

    public AnimationFile(String formatVersion, Map<String, Animation> animations) {
        this.formatVersion = formatVersion;
        this.animations = animations;
    }

    public AnimationFile() {
    }

    public String getFormatVersion() {
        return this.formatVersion;
    }

    public void setFormatVersion(String formatVersion) {
        this.formatVersion = formatVersion;
    }

    public Map<String, Animation> getAnimations() {
        return this.animations;
    }

    public void setAnimations(Map<String, Animation> animations) {
        this.animations = animations;
    }

    public String toString() {
        return "AnimationFile{formatVersion='" + this.formatVersion + '\'' + ", animations=" + this.animations + '}';
    }
}

