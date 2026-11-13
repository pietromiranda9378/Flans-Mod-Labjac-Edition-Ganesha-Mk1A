/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package com.flansmod.client;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EnumWeaponType;
import com.flansmod.common.guns.EntityBullet;
import net.minecraft.client.Minecraft;

public final class ClientPerformanceGovernor {
    private static long lastSampleNanos;
    private static int sampledFps;
    private static int culledSinceSample;
    private static boolean fancyTrackBatchActive;
    private static int fancyTrackBatchGeneration;

    private ClientPerformanceGovernor() {
    }

    public static boolean shouldCullBullet(EntityBullet bullet) {
        boolean cull;
        if (bullet == null || bullet.type == null || !FlansMod.enableClientProjectileRenderGovernor) {
            return false;
        }
        ClientPerformanceGovernor.updateSample();
        if (sampledFps >= FlansMod.clientProjectileCullFps || ClientPerformanceGovernor.isCriticalProjectile(bullet)) {
            return false;
        }
        int cullPercent = sampledFps <= FlansMod.clientProjectileEmergencyFps ? 85 : 20;
        int hash = bullet.func_145782_y() * 1103515245 + 12345;
        hash ^= hash >>> 16;
        boolean bl = cull = (hash & Integer.MAX_VALUE) % 100 < cullPercent;
        if (cull) {
            ++culledSinceSample;
        }
        return cull;
    }

    public static int getSampledFps() {
        ClientPerformanceGovernor.updateSample();
        return sampledFps;
    }

    public static int getCulledSinceSample() {
        return culledSinceSample;
    }

    public static boolean shouldBatchFancyTracks() {
        if (!FlansMod.enableLowFpsFancyTrackBatching) {
            if (fancyTrackBatchActive) {
                fancyTrackBatchActive = false;
                ++fancyTrackBatchGeneration;
            }
            FlansMod.clientFancyTrackAnimationFrozen = false;
            return false;
        }
        ClientPerformanceGovernor.updateSample();
        boolean previous = fancyTrackBatchActive;
        if (!fancyTrackBatchActive && sampledFps <= FlansMod.clientFancyTrackBatchFps) {
            fancyTrackBatchActive = true;
        } else if (fancyTrackBatchActive && sampledFps >= FlansMod.clientFancyTrackResumeFps) {
            fancyTrackBatchActive = false;
        }
        if (previous != fancyTrackBatchActive) {
            ++fancyTrackBatchGeneration;
        }
        FlansMod.clientFancyTrackAnimationFrozen = fancyTrackBatchActive;
        return fancyTrackBatchActive;
    }

    public static int getFancyTrackBatchGeneration() {
        return fancyTrackBatchGeneration;
    }

    private static void updateSample() {
        int fps;
        long now = System.nanoTime();
        if (now - lastSampleNanos < 250000000L) {
            return;
        }
        lastSampleNanos = now;
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft != null && (fps = ClientPerformanceGovernor.parseDebugFps(minecraft.field_71426_K)) > 0) {
            sampledFps = fps;
        }
        culledSinceSample = 0;
    }

    private static int parseDebugFps(String debug) {
        int end;
        if (debug == null || debug.length() == 0) {
            return 0;
        }
        for (end = 0; end < debug.length() && Character.isDigit(debug.charAt(end)); ++end) {
        }
        if (end == 0) {
            return 0;
        }
        try {
            return Integer.parseInt(debug.substring(0, end));
        }
        catch (NumberFormatException ignored) {
            return 0;
        }
    }

    private static boolean isCriticalProjectile(EntityBullet bullet) {
        return bullet.owner == Minecraft.func_71410_x().field_71439_g || bullet.tracerBeamActive || bullet.type.tracerBeam || bullet.type.projectileChunkLoading || bullet.type.rotorcraftDroneFlight || bullet.type.manualGuidance || bullet.type.enableSACLOS || bullet.useAlternateModel && bullet.type.alternateTracerBeam || bullet.lockedOnTo != null || bullet.type.weaponType == EnumWeaponType.MISSILE;
    }

    static {
        sampledFps = 60;
    }
}

