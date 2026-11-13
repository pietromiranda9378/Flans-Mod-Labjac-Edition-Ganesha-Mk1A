/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.MathHelper
 */
package com.flansmod.client.model;

import com.flansmod.client.model.GunAnimations;
import com.flansmod.client.model.ModelGun;
import com.flansmod.common.guns.GunType;
import net.minecraft.util.MathHelper;

public class SinglesReloadStage {
    public final String anim;
    public final float localProgress;
    public final int loopIndex;

    public SinglesReloadStage(String anim, float localProgress, int loopIndex) {
        this.anim = anim;
        this.localProgress = localProgress;
        this.loopIndex = loopIndex;
    }

    public static SinglesReloadStage computeSinglesReloadStage(GunType type, GunAnimations animations, ModelGun model, float effectiveReloadAnimationProgress) {
        float loopT;
        int bulletsToLoad = Math.max(0, animations.reloadAmmoCount);
        if (bulletsToLoad <= 0) {
            return null;
        }
        float actualTotal = animations.reloadAnimationTime;
        float startT = model.startTime * 20.0f;
        float endT = model.endTime * 20.0f;
        float remaining = actualTotal - startT - endT;
        if (remaining > 0.0f) {
            loopT = remaining / (float)bulletsToLoad;
        } else {
            float modelTotal = model.startTime + model.loopTime * (float)bulletsToLoad + model.endTime;
            float scale = actualTotal / modelTotal;
            startT = model.startTime * scale;
            endT = model.endTime * scale;
            loopT = model.loopTime * scale;
        }
        float p = MathHelper.func_76131_a((float)effectiveReloadAnimationProgress, (float)0.0f, (float)0.999999f);
        float t = p * actualTotal;
        if (t < startT) {
            return new SinglesReloadStage(type.startAnimation, t / startT, -1);
        }
        float loopBlockEnd = startT + loopT * (float)bulletsToLoad;
        if (t < loopBlockEnd) {
            float loopTimeInto = t - startT;
            int loopIndex = MathHelper.func_76141_d((float)(loopTimeInto / loopT));
            float loopLocalT = loopTimeInto - (float)loopIndex * loopT;
            return new SinglesReloadStage(type.loopAnimation, loopLocalT / loopT, loopIndex);
        }
        float endTimeInto = t - loopBlockEnd;
        float endProgress = endT > 0.0f ? endTimeInto / endT : 1.0f;
        endProgress = MathHelper.func_76131_a((float)endProgress, (float)0.0f, (float)1.0f);
        return new SinglesReloadStage(type.endAnimation, endProgress, -1);
    }
}

