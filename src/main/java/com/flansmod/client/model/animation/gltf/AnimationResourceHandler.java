/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.util.ResourceLocation
 */
package com.flansmod.client.model.animation.gltf;

import com.flansmod.client.model.animation.gltf.Vector3fTypeAdapter;
import com.flansmod.client.model.animation.gltf.model.AnimationFile;
import com.flansmod.common.FlansMod;
import com.flansmod.common.vector.Vector3f;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;

public class AnimationResourceHandler {
    public static Map<String, AnimationFile> animations = new HashMap<String, AnimationFile>();
    public static Map<String, ResourceLocation> animationFiles = new HashMap<String, ResourceLocation>();
    public static Gson gson = new GsonBuilder().registerTypeAdapter(Vector3f.class, (Object)new Vector3fTypeAdapter()).create();

    public static AnimationFile getAnimation(String key) {
        if (animations.containsKey(key)) {
            return animations.get(key);
        }
        ResourceLocation res = animationFiles.get(key);
        if (res == null) {
            return null;
        }
        try {
            IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(res);
            InputStreamReader reader = new InputStreamReader(resource.func_110527_b(), StandardCharsets.UTF_8);
            AnimationFile anim = (AnimationFile)gson.fromJson((Reader)reader, AnimationFile.class);
            animations.put(key, anim);
            return anim;
        }
        catch (Exception e) {
            FlansMod.log("Failed to load animation: " + key + " (" + res + ")");
            return null;
        }
    }

    public static void registerAnimation(String key, String file) {
        ResourceLocation res = new ResourceLocation("flansmod", "animations/" + file + ".json");
        animationFiles.put(key, res);
    }
}

