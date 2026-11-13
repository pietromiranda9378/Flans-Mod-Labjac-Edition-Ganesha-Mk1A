/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package com.hfr.render.hud;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.client.model.ModelDriveable;
import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.CollisionBox;
import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EnumDriveablePart;
import com.flansmod.common.driveables.PlaneType;
import com.flansmod.common.driveables.VehicleType;
import com.flansmod.common.teams.TeamsManager;
import com.hfr.rvi.RVICommon;
import com.hfr.rvi.RVIDeathEffect;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class RenderRVIOverlay {
    public static List<RVICommon.Indicator> indicators = new ArrayList<RVICommon.Indicator>();
    private static final int MAX_DEATH_ANIMATIONS = 128;
    private static final int MAX_DEATH_SEQUENCES = 256;
    private static final int DEATH_ANIMATION_TICKS = 30;
    private static final float DEATH_ANIMATION_SCALE = 1.0f;
    private static final double LIVE_TARGET_HIDE_DISTANCE_SQ = 65536.0;
    private static final ResourceLocation DEATH_TEXTURE = new ResourceLocation("flansmod", "particle/FMFlame.png");
    private static final Map<String, DeathAnimation> DEATH_ANIMATIONS = new LinkedHashMap<String, DeathAnimation>();
    private static final Map<String, Long> DEATH_SEQUENCES = new LinkedHashMap<String, Long>();
    private static World animationWorld;
    private static volatile boolean horizonsRenderingActive;
    private static volatile float horizonsFarPlane;
    private static volatile boolean horizonsFogActive;
    private static volatile float horizonsFogStart;
    private static volatile float horizonsFogEnd;
    private static boolean hfrSideUglyModeActive;
    private static final FloatBuffer RVI_PROJECTION_BACKUP;
    private static final FloatBuffer RVI_PROJECTION_WORK;
    private static final float[] RVI_PROJECTION_VALUES;
    private static Field hfrRviFpsField;

    public static void configureHorizonsRendering(boolean active, float farPlane, boolean fogActive, float fogStart, float fogEnd) {
        horizonsRenderingActive = active;
        horizonsFarPlane = Math.max(1.0f, farPlane);
        horizonsFogActive = active && fogActive && fogEnd > fogStart;
        horizonsFogStart = fogStart;
        horizonsFogEnd = fogEnd;
    }

    public static synchronized void setIndicators(List<RVICommon.Indicator> updated) {
        LinkedHashMap<String, RVICommon.Indicator> previous = new LinkedHashMap<String, RVICommon.Indicator>();
        if (indicators != null) {
            for (RVICommon.Indicator indicator : indicators) {
                if (indicator == null) continue;
                previous.put(indicator.targetKey(), indicator);
            }
        }
        long receivedAt = System.currentTimeMillis();
        long configuredDuration = Math.max(50L, Math.min(2000L, (long)Math.max(1, TeamsManager.rviRate) * 50L));
        ArrayList<RVICommon.Indicator> filtered = new ArrayList<RVICommon.Indicator>();
        if (updated != null) {
            for (RVICommon.Indicator indicator : updated) {
                if (indicator == null || DEATH_ANIMATIONS.containsKey(indicator.targetKey())) continue;
                RVICommon.Indicator old = (RVICommon.Indicator)previous.get(indicator.targetKey());
                if (old != null && receivedAt - old.sampleReceivedAt <= old.sampleDurationMillis * 3L) {
                    Vec3 renderedPosition = RenderRVIOverlay.getPredictedIndicatorPosition(old, receivedAt);
                    float oldProgress = RenderRVIOverlay.getSnapshotProgress(old, receivedAt);
                    indicator.previousX = renderedPosition.field_72450_a;
                    indicator.previousY = renderedPosition.field_72448_b;
                    indicator.previousZ = renderedPosition.field_72449_c;
                    indicator.previousMx = old.mx;
                    indicator.previousMy = old.my;
                    indicator.previousMz = old.mz;
                    indicator.previousRx = RenderRVIOverlay.lerpAngle((float)old.previousRx, (float)old.rx, oldProgress);
                    indicator.previousRy = RenderRVIOverlay.lerpAngle((float)old.previousRy, (float)old.ry, oldProgress);
                    indicator.previousRz = RenderRVIOverlay.lerpAngle((float)old.previousRz, (float)old.rz, oldProgress);
                    indicator.previousTurretYaw = RenderRVIOverlay.lerpAngle(old.previousTurretYaw, old.turretYaw, oldProgress);
                    indicator.previousTurretPitch = RenderRVIOverlay.lerpAngle(old.previousTurretPitch, old.turretPitch, oldProgress);
                    indicator.previousWheelAngle = RenderRVIOverlay.lerpAngle(old.previousWheelAngle, old.wheelAngle, oldProgress);
                    indicator.previousLeftTrackAngle = RenderRVIOverlay.lerpAngle(old.previousLeftTrackAngle, old.leftTrackAngle, oldProgress);
                    indicator.previousRightTrackAngle = RenderRVIOverlay.lerpAngle(old.previousRightTrackAngle, old.rightTrackAngle, oldProgress);
                    indicator.previousPropellerAngle = RenderRVIOverlay.lerpAngle(old.previousPropellerAngle, old.propellerAngle, oldProgress);
                    indicator.previousRotorAngle = RenderRVIOverlay.lerpAngle(old.previousRotorAngle, old.rotorAngle, oldProgress);
                    long observedDuration = Math.max(50L, Math.min(2000L, receivedAt - old.sampleReceivedAt));
                    indicator.sampleDurationMillis = Math.max(50L, Math.min(2000L, (old.sampleDurationMillis * 3L + observedDuration) / 4L));
                } else {
                    indicator.previousX = indicator.x;
                    indicator.previousY = indicator.y;
                    indicator.previousZ = indicator.z;
                    indicator.previousRx = indicator.rx;
                    indicator.previousRy = indicator.ry;
                    indicator.previousRz = indicator.rz;
                    indicator.previousMx = indicator.mx;
                    indicator.previousMy = indicator.my;
                    indicator.previousMz = indicator.mz;
                    indicator.sampleDurationMillis = configuredDuration;
                }
                indicator.sampleReceivedAt = receivedAt;
                indicator.animationUpdate = receivedAt;
                filtered.add(indicator);
            }
        }
        indicators = filtered;
    }

    public static synchronized void addDeathTransition(RVICommon.DeathTransition transition) {
        if (transition == null) {
            return;
        }
        String key = transition.targetKey();
        Long previous = DEATH_SEQUENCES.get(key);
        if (previous != null && previous >= transition.sequence) {
            return;
        }
        DEATH_SEQUENCES.put(key, transition.sequence);
        while (DEATH_SEQUENCES.size() > 256) {
            Iterator<String> oldestSequence = DEATH_SEQUENCES.keySet().iterator();
            if (!oldestSequence.hasNext()) continue;
            oldestSequence.next();
            oldestSequence.remove();
        }
        DEATH_ANIMATIONS.remove(key);
        DEATH_ANIMATIONS.put(key, new DeathAnimation(transition));
        ArrayList<RVICommon.Indicator> remaining = new ArrayList<RVICommon.Indicator>();
        if (indicators != null) {
            for (RVICommon.Indicator indicator : indicators) {
                if (indicator != null && key.equals(indicator.targetKey())) continue;
                remaining.add(indicator);
            }
        }
        indicators = remaining;
        while (DEATH_ANIMATIONS.size() > 128) {
            Iterator<String> oldest = DEATH_ANIMATIONS.keySet().iterator();
            if (!oldest.hasNext()) continue;
            String removed = oldest.next();
            oldest.remove();
        }
    }

    public static Vec3 rayTraceIndicators(Vec3 start, Vec3 end, double nearestDistance) {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71441_e == null || mc.field_71439_g == null || start == null || end == null || indicators == null) {
            return null;
        }
        Vec3 nearestHit = null;
        long now = System.currentTimeMillis();
        for (int i = 0; i < indicators.size(); ++i) {
            double distance;
            Vec3 hit;
            DriveableType selectedType;
            RVICommon.Indicator ind = indicators.get(i);
            if (!RenderRVIOverlay.isDisplayedIndicator(mc, ind) || (selectedType = DriveableType.getDriveable(ind.vehicleName)) == null || selectedType.model == null || !(selectedType instanceof PlaneType) && !(selectedType instanceof VehicleType)) continue;
            Vec3 position = RenderRVIOverlay.getPredictedIndicatorPosition(ind, now);
            AxisAlignedBB bounds = RenderRVIOverlay.getIndicatorBounds(selectedType, position);
            MovingObjectPosition intercept = bounds.func_72327_a(start, end);
            Object object = bounds.func_72318_a(start) ? start : (hit = intercept == null ? null : intercept.field_72307_f);
            if (hit == null || !((distance = start.func_72438_d(hit)) < nearestDistance)) continue;
            nearestDistance = distance;
            nearestHit = hit;
        }
        return nearestHit;
    }

    private static boolean isDisplayedIndicator(Minecraft mc, RVICommon.Indicator ind) {
        if (ind == null || ind.vehicleName == null || ind.ownerName == null) {
            return false;
        }
        if (ind.ownerName.equals(mc.field_71439_g.func_70005_c_())) {
            return false;
        }
        EntityPlayer owner = mc.field_71441_e.func_72924_a(ind.ownerName);
        return owner == null || !mc.field_71441_e.field_72996_f.contains(owner) || !owner.func_70115_ae() || TeamsManager.rviForce;
    }

    private static Vec3 getPredictedIndicatorPosition(RVICommon.Indicator ind, long now) {
        float progress = RenderRVIOverlay.getSnapshotProgress(ind, now);
        double durationTicks = Math.max(1.0, (double)ind.sampleDurationMillis / 50.0);
        double x = RenderRVIOverlay.hermite(ind.previousX, ind.x, ind.previousMx * durationTicks, ind.mx * durationTicks, progress);
        double y = RenderRVIOverlay.hermite(ind.previousY, ind.y, ind.previousMy * durationTicks, ind.my * durationTicks, progress);
        double z = RenderRVIOverlay.hermite(ind.previousZ, ind.z, ind.previousMz * durationTicks, ind.mz * durationTicks, progress);
        long afterSample = now - ind.sampleReceivedAt - ind.sampleDurationMillis;
        if (afterSample > 0L) {
            double extraTicks = Math.min((double)afterSample / 50.0, durationTicks);
            x += ind.mx * extraTicks;
            y += ind.my * extraTicks;
            z += ind.mz * extraTicks;
        }
        return Vec3.func_72443_a((double)x, (double)y, (double)z);
    }

    private static double hermite(double from, double to, double fromTangent, double toTangent, float progress) {
        double t = progress;
        double t2 = t * t;
        double t3 = t2 * t;
        return (2.0 * t3 - 3.0 * t2 + 1.0) * from + (t3 - 2.0 * t2 + t) * fromTangent + (-2.0 * t3 + 3.0 * t2) * to + (t3 - t2) * toTangent;
    }

    private static float getSnapshotProgress(RVICommon.Indicator indicator, long now) {
        if (indicator == null || indicator.sampleDurationMillis <= 0L) {
            return 1.0f;
        }
        return Math.min(1.0f, Math.max(0.0f, (float)(now - indicator.sampleReceivedAt) / (float)indicator.sampleDurationMillis));
    }

    private static AxisAlignedBB getIndicatorBounds(DriveableType type, Vec3 position) {
        double horizontalRadius = 1.5;
        double minY = 0.0;
        double maxY = 0.0;
        boolean foundBox = false;
        for (CollisionBox box : type.health.values()) {
            if (box == null) continue;
            double x1 = box.x;
            double x2 = box.x + box.w;
            double z1 = box.z;
            double z2 = box.z + box.d;
            horizontalRadius = Math.max(horizontalRadius, Math.max(Math.max(Math.sqrt(x1 * x1 + z1 * z1), Math.sqrt(x1 * x1 + z2 * z2)), Math.max(Math.sqrt(x2 * x2 + z1 * z1), Math.sqrt(x2 * x2 + z2 * z2))));
            if (!foundBox) {
                minY = box.y;
                maxY = box.y + box.h;
                foundBox = true;
                continue;
            }
            minY = Math.min(minY, (double)box.y);
            maxY = Math.max(maxY, (double)(box.y + box.h));
        }
        if (!foundBox) {
            minY = -0.5;
            maxY = 2.0;
        }
        double padding = 0.25;
        return AxisAlignedBB.func_72330_a((double)(position.field_72450_a - horizontalRadius - padding), (double)(position.field_72448_b + minY - padding), (double)(position.field_72449_c - horizontalRadius - padding), (double)(position.field_72450_a + horizontalRadius + padding), (double)(position.field_72448_b + maxY + padding), (double)(position.field_72449_c + horizontalRadius + padding));
    }

    private static void cameraWorldOrigin(Minecraft mc, float pt, double[] out) {
        EntityLivingBase e;
        RenderManager rm = RenderManager.field_78727_a;
        if (rm != null) {
            out[0] = rm.field_78730_l;
            out[1] = rm.field_78731_m;
            out[2] = rm.field_78728_n;
            return;
        }
        Object object = e = mc.field_71451_h != null ? mc.field_71451_h : mc.field_71439_g;
        if (e == null) {
            out[2] = 0.0;
            out[1] = 0.0;
            out[0] = 0.0;
            return;
        }
        out[0] = e.field_70142_S + (e.field_70165_t - e.field_70142_S) * (double)pt;
        out[1] = e.field_70137_T + (e.field_70163_u - e.field_70137_T) * (double)pt;
        out[2] = e.field_70136_U + (e.field_70161_v - e.field_70136_U) * (double)pt;
    }

    private static boolean isLiveTargetLoaded(Minecraft minecraft, RVICommon.Indicator indicator) {
        EntityClientPlayerMP viewer;
        if (minecraft.field_71441_e == null || indicator == null) {
            return false;
        }
        Object object = viewer = minecraft.field_71451_h == null ? minecraft.field_71439_g : minecraft.field_71451_h;
        if (viewer == null) {
            return false;
        }
        Entity byId = minecraft.field_71441_e.func_73045_a(indicator.targetEntityId);
        if (byId != null && !byId.field_70128_L && byId.field_71093_bK == indicator.dimension) {
            return byId.func_70068_e((Entity)viewer) <= 65536.0;
        }
        for (Object object2 : minecraft.field_71441_e.field_72996_f) {
            if (!(object2 instanceof Entity)) continue;
            Entity entity = (Entity)object2;
            if (entity.field_70128_L || entity.field_71093_bK != indicator.dimension || entity.func_110124_au().getMostSignificantBits() != indicator.targetUuidMost || entity.func_110124_au().getLeastSignificantBits() != indicator.targetUuidLeast) continue;
            return entity.func_70068_e((Entity)viewer) <= 65536.0;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static void renderIndicators(float interpolation) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft == null) return;
        if (minecraft.field_71441_e == null) return;
        if (minecraft.field_71439_g == null) {
            return;
        }
        if (indicators == null) return;
        if (indicators.isEmpty()) {
            return;
        }
        if (animationWorld != null && animationWorld != minecraft.field_71441_e) {
            Class<RenderRVIOverlay> clazz = RenderRVIOverlay.class;
            // MONITORENTER : com.hfr.render.hud.RenderRVIOverlay.class
            DEATH_ANIMATIONS.clear();
            DEATH_SEQUENCES.clear();
            // MONITOREXIT : clazz
        }
        animationWorld = minecraft.field_71441_e;
        double[] eye = new double[3];
        RenderRVIOverlay.cameraWorldOrigin(minecraft, interpolation, eye);
        double viewerX = eye[0];
        double viewerY = eye[1];
        double viewerZ = eye[2];
        GL11.glPushAttrib((int)25024);
        boolean pushedModelView = false;
        try {
            GL11.glMatrixMode((int)5889);
            RenderRVIOverlay.extendCurrentProjectionFarPlane(horizonsRenderingActive ? horizonsFarPlane : 4096.0f);
            GL11.glMatrixMode((int)5888);
            GL11.glPushMatrix();
            pushedModelView = true;
            GL11.glTranslated((double)(-viewerX), (double)(-viewerY), (double)(-viewerZ));
            GL11.glEnable((int)3553);
            GL11.glEnable((int)3008);
            GL11.glAlphaFunc((int)516, (float)0.04f);
            GL11.glEnable((int)2929);
            GL11.glDepthFunc((int)515);
            GL11.glDepthMask((boolean)true);
            GL11.glDisable((int)2884);
            if (horizonsFogActive) {
                GL11.glFogi((int)2917, (int)9729);
                GL11.glFogf((int)2915, (float)horizonsFogStart);
                GL11.glFogf((int)2916, (float)horizonsFogEnd);
                GL11.glEnable((int)2912);
            } else {
                GL11.glDisable((int)2912);
            }
            GL11.glDisable((int)2896);
            GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            long l = System.currentTimeMillis();
            for (RVICommon.Indicator ind : indicators) {
                Vec3 vec;
                double dist;
                DriveableType selectedType;
                if (ind == null || ind.vehicleName == null || !TeamsManager.rviForce && RenderRVIOverlay.isLiveTargetLoaded(minecraft, ind) || (selectedType = DriveableType.getDriveable(ind.vehicleName)) == null || !(selectedType instanceof PlaneType) && !(selectedType instanceof VehicleType) || selectedType.model == null || (dist = (vec = Vec3.func_72443_a((double)(ind.x - minecraft.field_71439_g.field_70165_t), (double)(ind.y - minecraft.field_71439_g.field_70163_u), (double)(ind.z - minecraft.field_71439_g.field_70161_v))).func_72433_c()) > 4096.0) continue;
                GL11.glPushMatrix();
                GL11.glEnable((int)2896);
                GL11.glEnable((int)32826);
                RenderHelper.func_74519_b();
                OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)180.0f, (float)180.0f);
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                Vec3 renderedPosition = RenderRVIOverlay.getPredictedIndicatorPosition(ind, l);
                GL11.glTranslated((double)renderedPosition.field_72450_a, (double)renderedPosition.field_72448_b, (double)renderedPosition.field_72449_c);
                float poseProgress = RenderRVIOverlay.getSnapshotProgress(ind, l);
                float renderedYaw = RenderRVIOverlay.lerpAngle((float)ind.previousRx, (float)ind.rx, poseProgress);
                float renderedPitch = RenderRVIOverlay.lerpAngle((float)ind.previousRy, (float)ind.ry, poseProgress);
                float renderedRoll = RenderRVIOverlay.lerpAngle((float)ind.previousRz, (float)ind.rz, poseProgress);
                float cursedRotation = renderedYaw + 270.0f;
                GL11.glRotated((double)cursedRotation, (double)0.0, (double)1.0, (double)0.0);
                GL11.glRotated((double)renderedPitch, (double)0.0, (double)0.0, (double)1.0);
                GL11.glRotated((double)renderedRoll, (double)1.0, (double)0.0, (double)0.0);
                GL11.glScalef((float)(selectedType.modelScale * 1.0f), (float)(selectedType.modelScale * 1.0f), (float)(selectedType.modelScale * 1.0f));
                Minecraft.func_71410_x().field_71446_o.func_110577_a(FlansModResourceHandler.getTexture(selectedType));
                float animationProgress = poseProgress;
                RenderRVIOverlay.renderAnimatedIndicator(selectedType.model, selectedType, ind, animationProgress);
                RenderRVIOverlay.renderThermalIndicator(selectedType, ind, animationProgress);
                RenderHelper.func_74518_a();
                GL11.glDisable((int)32826);
                GL11.glDisable((int)2896);
                GL11.glPopMatrix();
            }
            RenderRVIOverlay.renderDeathAnimations(minecraft, l);
            return;
        }
        finally {
            if (pushedModelView) {
                GL11.glMatrixMode((int)5888);
                GL11.glPopMatrix();
            }
            RenderRVIOverlay.restoreProjectionMatrix();
            GL11.glPopAttrib();
            GL11.glMatrixMode((int)5888);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void renderDeathAnimations(Minecraft minecraft, long now) {
        Class<RenderRVIOverlay> clazz = RenderRVIOverlay.class;
        synchronized (RenderRVIOverlay.class) {
            ArrayList<DeathAnimation> animations = new ArrayList<DeathAnimation>(DEATH_ANIMATIONS.values());
            // ** MonitorExit[var4_2] (shouldn't be in output)
            for (DeathAnimation animation : animations) {
                RVICommon.DeathTransition transition = animation.transition;
                long durationMs = 1500L;
                float progress = (float)(now - animation.startedAt) / (float)durationMs;
                if (progress >= 1.0f || transition.dimension != minecraft.field_71441_e.field_73011_w.field_76574_g) {
                    RenderRVIOverlay.removeDeathAnimation(transition.targetKey());
                    continue;
                }
                progress = Math.max(0.0f, progress);
                float fade = 1.0f - progress;
                float pulse = progress < 0.2f ? progress / 0.2f : fade;
                float effectScale = RenderRVIOverlay.deathEffectScale(transition.effect);
                float scale = 1.0f * effectScale * (0.5f + 5.0f * progress);
                double travelSeconds = (double)Math.min(now - animation.startedAt, 400L) / 1000.0;
                GL11.glPushMatrix();
                GL11.glPushAttrib((int)24896);
                GL11.glTranslated((double)(transition.x + transition.mx * travelSeconds), (double)(transition.y + transition.my * travelSeconds), (double)(transition.z + transition.mz * travelSeconds));
                GL11.glRotatef((float)(-RenderManager.field_78727_a.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
                GL11.glRotatef((float)RenderManager.field_78727_a.field_78732_j, (float)1.0f, (float)0.0f, (float)0.0f);
                GL11.glDisable((int)2896);
                GL11.glEnable((int)3553);
                GL11.glEnable((int)3042);
                GL11.glBlendFunc((int)770, (int)1);
                GL11.glEnable((int)2929);
                GL11.glDepthMask((boolean)false);
                minecraft.field_71446_o.func_110577_a(DEATH_TEXTURE);
                if (FlansModClient.isThermalVisionActive()) {
                    GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)Math.max(0.0f, pulse));
                } else if (transition.effect == RVIDeathEffect.NUCLEAR) {
                    GL11.glColor4f((float)1.0f, (float)1.0f, (float)0.75f, (float)Math.max(0.0f, pulse));
                } else {
                    GL11.glColor4f((float)1.0f, (float)(0.35f + 0.45f * fade), (float)0.08f, (float)Math.max(0.0f, pulse));
                }
                Tessellator tessellator = Tessellator.field_78398_a;
                tessellator.func_78382_b();
                tessellator.func_78374_a((double)(-scale), (double)(-scale), 0.0, 0.0, 1.0);
                tessellator.func_78374_a((double)scale, (double)(-scale), 0.0, 1.0, 1.0);
                tessellator.func_78374_a((double)scale, (double)scale, 0.0, 1.0, 0.0);
                tessellator.func_78374_a((double)(-scale), (double)scale, 0.0, 0.0, 0.0);
                tessellator.func_78381_a();
                GL11.glPopAttrib();
                GL11.glPopMatrix();
            }
            return;
        }
    }

    private static float deathEffectScale(RVIDeathEffect effect) {
        if (effect == RVIDeathEffect.NUCLEAR) {
            return 4.0f;
        }
        if (effect == RVIDeathEffect.SHIP) {
            return 2.5f;
        }
        if (effect == RVIDeathEffect.TANK) {
            return 1.25f;
        }
        return 1.0f;
    }

    private static synchronized void removeDeathAnimation(String key) {
        DEATH_ANIMATIONS.remove(key);
    }

    private static void renderAnimatedIndicator(ModelDriveable model, DriveableType type, RVICommon.Indicator indicator, float progress) {
        int currentFps = 60;
        int targetFloor = FlansMod.optimizationFpsFloor;
        try {
            if (hfrRviFpsField == null) {
                try {
                    hfrRviFpsField = Minecraft.class.getDeclaredField("debugFPS");
                }
                catch (NoSuchFieldException e) {
                    hfrRviFpsField = Minecraft.class.getDeclaredField("field_71470_ab");
                }
                hfrRviFpsField.setAccessible(true);
            }
            currentFps = hfrRviFpsField.getInt(Minecraft.func_71410_x());
        }
        catch (Exception e) {
            // empty catch block
        }
        if (currentFps < targetFloor + 5) {
            CollisionBox coreBox;
            GL11.glPushAttrib((int)8193);
            GL11.glDisable((int)3553);
            GL11.glDisable((int)3042);
            GL11.glEnable((int)2929);
            GL11.glDepthMask((boolean)true);
            GL11.glEnable((int)2896);
            GL11.glEnable((int)2903);
            GL11.glColor4f((float)0.2f, (float)0.2f, (float)0.2f, (float)1.0f);
            double x1 = -1.0;
            double y1 = 0.0;
            double z1 = -1.0;
            double x2 = 1.0;
            double y2 = 2.0;
            double z2 = 1.0;
            if (type != null && type.health != null && (coreBox = type.health.get((Object)EnumDriveablePart.core)) != null) {
                double halfW = (double)coreBox.w / 2.0;
                double halfD = (double)coreBox.d / 2.0;
                x1 = (double)coreBox.x - halfW;
                x2 = (double)coreBox.x + halfW;
                y1 = coreBox.y;
                y2 = coreBox.y + coreBox.h;
                z1 = (double)coreBox.z - halfD;
                z2 = (double)coreBox.z + halfD;
            }
            Tessellator tessellator = Tessellator.field_78398_a;
            tessellator.func_78382_b();
            tessellator.func_78375_b(0.0f, -1.0f, 0.0f);
            tessellator.func_78377_a(x1, y1, z1);
            tessellator.func_78377_a(x2, y1, z1);
            tessellator.func_78377_a(x2, y1, z2);
            tessellator.func_78377_a(x1, y1, z2);
            tessellator.func_78375_b(0.0f, 1.0f, 0.0f);
            tessellator.func_78377_a(x1, y2, z1);
            tessellator.func_78377_a(x1, y2, z2);
            tessellator.func_78377_a(x2, y2, z2);
            tessellator.func_78377_a(x2, y2, z1);
            tessellator.func_78375_b(0.0f, 0.0f, -1.0f);
            tessellator.func_78377_a(x1, y1, z1);
            tessellator.func_78377_a(x1, y2, z1);
            tessellator.func_78377_a(x2, y2, z1);
            tessellator.func_78377_a(x2, y1, z1);
            tessellator.func_78375_b(0.0f, 0.0f, 1.0f);
            tessellator.func_78377_a(x1, y1, z2);
            tessellator.func_78377_a(x2, y1, z2);
            tessellator.func_78377_a(x2, y2, z2);
            tessellator.func_78377_a(x1, y2, z2);
            tessellator.func_78375_b(-1.0f, 0.0f, 0.0f);
            tessellator.func_78377_a(x1, y1, z1);
            tessellator.func_78377_a(x1, y1, z2);
            tessellator.func_78377_a(x1, y2, z2);
            tessellator.func_78377_a(x1, y2, z1);
            tessellator.func_78375_b(1.0f, 0.0f, 0.0f);
            tessellator.func_78377_a(x2, y1, z1);
            tessellator.func_78377_a(x2, y2, z1);
            tessellator.func_78377_a(x2, y2, z2);
            tessellator.func_78377_a(x2, y1, z2);
            tessellator.func_78381_a();
            GL11.glPopAttrib();
            return;
        }
        model.renderRVI(type, RenderRVIOverlay.lerpAngle(indicator.previousTurretYaw, indicator.turretYaw, progress), RenderRVIOverlay.lerpAngle(indicator.previousTurretPitch, indicator.turretPitch, progress), RenderRVIOverlay.lerpAngle(indicator.previousWheelAngle, indicator.wheelAngle, progress), RenderRVIOverlay.lerpAngle(indicator.previousLeftTrackAngle, indicator.leftTrackAngle, progress), RenderRVIOverlay.lerpAngle(indicator.previousRightTrackAngle, indicator.rightTrackAngle, progress), RenderRVIOverlay.lerpAngle(indicator.previousPropellerAngle, indicator.propellerAngle, progress), RenderRVIOverlay.lerpAngle(indicator.previousRotorAngle, indicator.rotorAngle, progress), RenderRVIOverlay.shouldRenderLandingGear(type, indicator));
    }

    private static boolean shouldRenderLandingGear(DriveableType type, RVICommon.Indicator indicator) {
        if (!(type instanceof PlaneType)) {
            return false;
        }
        PlaneType planeType = (PlaneType)type;
        if (!planeType.needsGear) {
            return true;
        }
        double speedSq = indicator.mx * indicator.mx + indicator.my * indicator.my + indicator.mz * indicator.mz;
        return Math.abs(indicator.throttle) <= 0.01f || speedSq <= 0.0025;
    }

    private static float lerpAngle(float from, float to, float progress) {
        float delta;
        for (delta = to - from; delta > 180.0f; delta -= 360.0f) {
        }
        while (delta <= -180.0f) {
            delta += 360.0f;
        }
        return from + delta * progress;
    }

    private static void renderThermalIndicator(DriveableType selectedType, RVICommon.Indicator indicator, float progress) {
        if (!FlansModClient.isThermalVisionActive() || selectedType == null || selectedType.model == null) {
            return;
        }
        float lastX = OpenGlHelper.lastBrightnessX;
        float lastY = OpenGlHelper.lastBrightnessY;
        GL11.glPushAttrib((int)8513);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glEnable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)-1.0f, (float)-1.0f);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        GL11.glColor4f((float)1.0f, (float)0.0f, (float)1.0f, (float)0.9f);
        RenderRVIOverlay.renderAnimatedIndicator(selectedType.model, selectedType, indicator, progress);
        OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)lastX, (float)lastY);
        GL11.glPopAttrib();
    }

    private static void extendCurrentProjectionFarPlane(float newFarPlane) {
        ((Buffer)RVI_PROJECTION_BACKUP).clear();
        GL11.glGetFloat((int)2983, (FloatBuffer)RVI_PROJECTION_BACKUP);
        ((Buffer)RVI_PROJECTION_BACKUP).rewind();
        for (int i = 0; i < 16; ++i) {
            RenderRVIOverlay.RVI_PROJECTION_VALUES[i] = RVI_PROJECTION_BACKUP.get(i);
        }
        float oldB = RVI_PROJECTION_VALUES[14];
        float oldA = RVI_PROJECTION_VALUES[10];
        float near = oldB / (oldA - 1.0f);
        if (near <= 0.0f || Float.isNaN(near) || Float.isInfinite(near)) {
            near = 0.05f;
        }
        float far = Math.max(newFarPlane, near + 1.0f);
        RenderRVIOverlay.RVI_PROJECTION_VALUES[10] = -(far + near) / (far - near);
        RenderRVIOverlay.RVI_PROJECTION_VALUES[14] = -(2.0f * far * near) / (far - near);
        ((Buffer)RVI_PROJECTION_WORK).clear();
        for (int i = 0; i < 16; ++i) {
            RVI_PROJECTION_WORK.put(RVI_PROJECTION_VALUES[i]);
        }
        ((Buffer)RVI_PROJECTION_WORK).flip();
        GL11.glLoadMatrix((FloatBuffer)RVI_PROJECTION_WORK);
    }

    private static void restoreProjectionMatrix() {
        GL11.glMatrixMode((int)5889);
        ((Buffer)RVI_PROJECTION_BACKUP).rewind();
        GL11.glLoadMatrix((FloatBuffer)RVI_PROJECTION_BACKUP);
    }

    public static void renderScaled(double x, double y, double z, double scale) {
        Tessellator tessellator = Tessellator.field_78398_a;
        tessellator.func_78382_b();
        tessellator.func_78374_a(x - scale, y + scale, z, 0.0, 1.0);
        tessellator.func_78374_a(x + scale, y + scale, z, 1.0, 1.0);
        tessellator.func_78374_a(x + scale, y - scale, z, 1.0, 0.0);
        tessellator.func_78374_a(x - scale, y - scale, z, 0.0, 0.0);
        tessellator.func_78381_a();
    }

    static {
        horizonsFarPlane = 4096.0f;
        hfrSideUglyModeActive = false;
        RVI_PROJECTION_BACKUP = BufferUtils.createFloatBuffer((int)16);
        RVI_PROJECTION_WORK = BufferUtils.createFloatBuffer((int)16);
        RVI_PROJECTION_VALUES = new float[16];
    }

    private static class DeathAnimation {
        final RVICommon.DeathTransition transition;
        final long startedAt;

        DeathAnimation(RVICommon.DeathTransition transition) {
            this.transition = transition;
            this.startedAt = System.currentTimeMillis();
        }
    }
}

