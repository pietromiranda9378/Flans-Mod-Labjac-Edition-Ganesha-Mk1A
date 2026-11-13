/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.RenderWorldLastEvent
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client;

import com.flansmod.common.guns.EntityBullet;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.world.World;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.world.WorldEvent;
import org.lwjgl.opengl.GL11;

public final class ProNavDebugTrailRenderer {
    public static final ProNavDebugTrailRenderer INSTANCE = new ProNavDebugTrailRenderer();
    private static final int MAX_ACTIVE_TRAILS = 128;
    private static final int MAX_POINTS_PER_TRAIL = 512;
    private final Map<Integer, Trail> trails = new HashMap<Integer, Trail>();

    private ProNavDebugTrailRenderer() {
    }

    public static void record(EntityBullet bullet, double x, double y, double z) {
        if (!ProNavDebugTrailRenderer.isEnabled(bullet)) {
            return;
        }
        INSTANCE.recordPoint(bullet.func_145782_y(), bullet, bullet.field_70170_p, x, y, z, false, bullet.type.usesProportionalNavigation(), bullet.type.proNavDebugTrailLength, bullet.type.proNavDebugTrailLifetime);
    }

    public static void recordNetwork(World world, int entityId, double x, double y, double z, boolean proNav, int pointLimit, int lifetime) {
        if (world == null || !world.field_72995_K) {
            return;
        }
        INSTANCE.recordPoint(entityId, null, world, x, y, z, false, proNav, pointLimit, lifetime);
    }

    public static void recordF10Network(World world, int entityId, double x, double y, double z, boolean proNav, int pointLimit, int lifetime) {
        if (world == null || !world.field_72995_K) {
            return;
        }
        INSTANCE.recordPoint(entityId, null, world, x, y, z, true, proNav, pointLimit, lifetime);
    }

    public static void recordImpactNetwork(World world, int entityId, double x, double y, double z, boolean proNav, int pointLimit, int lifetime) {
        if (world == null || !world.field_72995_K) {
            return;
        }
        Trail trail = INSTANCE.recordPoint(entityId, null, world, x, y, z, false, proNav, pointLimit, lifetime);
        trail.impact = true;
        trail.impactX = x;
        trail.impactY = y;
        trail.impactZ = z;
        trail.impactTick = world.func_82737_E();
    }

    public static void recordF10ImpactNetwork(World world, int entityId, double x, double y, double z, boolean proNav, int pointLimit, int lifetime) {
        if (world == null || !world.field_72995_K) {
            return;
        }
        Trail trail = INSTANCE.recordPoint(entityId, null, world, x, y, z, true, proNav, pointLimit, lifetime);
        trail.impact = true;
        trail.impactX = x;
        trail.impactY = y;
        trail.impactZ = z;
        trail.impactTick = world.func_82737_E();
    }

    public static void markDead(EntityBullet bullet, double x, double y, double z) {
        if (!ProNavDebugTrailRenderer.isEnabled(bullet)) {
            return;
        }
        INSTANCE.recordPoint(bullet.func_145782_y(), bullet, bullet.field_70170_p, x, y, z, false, bullet.type.usesProportionalNavigation(), bullet.type.proNavDebugTrailLength, bullet.type.proNavDebugTrailLifetime);
    }

    public static void clear() {
        ProNavDebugTrailRenderer.INSTANCE.trails.clear();
    }

    public static void clearF10Trails() {
        Iterator<Map.Entry<Integer, Trail>> iterator = ProNavDebugTrailRenderer.INSTANCE.trails.entrySet().iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().getValue().f10Only) continue;
            iterator.remove();
        }
    }

    private static boolean isEnabled(EntityBullet bullet) {
        return bullet != null && bullet.field_70170_p != null && bullet.field_70170_p.field_72995_K && bullet.type != null && bullet.type.proNavDebugTrail;
    }

    private Trail recordPoint(int entityId, EntityBullet bullet, World world, double x, double y, double z, boolean f10Only, boolean proNav, int pointLimit, int lifetime) {
        Integer key = entityId;
        Trail trail = this.trails.get(key);
        if (trail == null || trail.world != world || bullet != null && trail.bullet != null && trail.bullet != bullet) {
            if (this.trails.size() >= 128) {
                this.removeOldestTrail();
            }
            trail = new Trail(bullet, world, f10Only, proNav, ProNavDebugTrailRenderer.getPointLimit(pointLimit), ProNavDebugTrailRenderer.getLifetime(lifetime));
            this.trails.put(key, trail);
        } else if (trail.bullet == null && bullet != null) {
            trail.bullet = bullet;
        }
        if (!f10Only) {
            trail.f10Only = false;
        }
        trail.proNav = proNav;
        trail.add(x, y, z, world.func_82737_E());
        return trail;
    }

    private static int getPointLimit(int configured) {
        return Math.max(2, Math.min(512, configured));
    }

    private static int getLifetime(int configured) {
        return Math.max(1, Math.min(1200, configured));
    }

    private void removeOldestTrail() {
        Iterator<Trail> iterator = this.trails.values().iterator();
        Trail oldest = null;
        while (iterator.hasNext()) {
            Trail candidate = iterator.next();
            if (oldest != null && candidate.lastSeenTick >= oldest.lastSeenTick) continue;
            oldest = candidate;
        }
        if (oldest == null) {
            return;
        }
        Iterator<Map.Entry<Integer, Trail>> entries = this.trails.entrySet().iterator();
        while (entries.hasNext()) {
            if (entries.next().getValue() != oldest) continue;
            entries.remove();
            return;
        }
    }

    @SubscribeEvent
    public void onRenderWorldLast(RenderWorldLastEvent event) {
        if (this.trails.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        WorldClient world = minecraft.field_71441_e;
        if (world == null || minecraft.field_71451_h == null) {
            ProNavDebugTrailRenderer.clear();
            return;
        }
        long now = world.func_82737_E();
        Iterator<Map.Entry<Integer, Trail>> iterator = this.trails.entrySet().iterator();
        while (iterator.hasNext()) {
            Trail trail = iterator.next().getValue();
            long age = now - trail.lastSeenTick;
            if (trail.world == world && age <= (long)trail.lifetime) continue;
            iterator.remove();
        }
        if (this.trails.isEmpty()) {
            return;
        }
        GL11.glPushAttrib((int)286982);
        GL11.glPushMatrix();
        GL11.glTranslated((double)(-RenderManager.field_78727_a.field_78730_l), (double)(-RenderManager.field_78727_a.field_78731_m), (double)(-RenderManager.field_78727_a.field_78728_n));
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2884);
        GL11.glDisable((int)2912);
        GL11.glDisable((int)3008);
        GL11.glDisable((int)2929);
        GL11.glDepthMask((boolean)false);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)1);
        GL11.glLineWidth((float)6.0f);
        for (Trail trail : this.trails.values()) {
            ProNavDebugTrailRenderer.drawTrail(trail, now, false);
        }
        GL11.glLineWidth((float)2.0f);
        for (Trail trail : this.trails.values()) {
            ProNavDebugTrailRenderer.drawTrail(trail, now, true);
        }
        GL11.glPointSize((float)14.0f);
        for (Trail trail : this.trails.values()) {
            ProNavDebugTrailRenderer.drawImpactPoint(trail, now, false);
        }
        GL11.glPointSize((float)5.0f);
        for (Trail trail : this.trails.values()) {
            ProNavDebugTrailRenderer.drawImpactPoint(trail, now, true);
        }
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        if (event.world != null && event.world.field_72995_K) {
            ProNavDebugTrailRenderer.clear();
        }
    }

    private static void drawTrail(Trail trail, long now, boolean core) {
        if (trail.count < 2) {
            return;
        }
        float deathFade = 1.0f - (float)(now - trail.lastSeenTick) / (float)trail.lifetime;
        if (deathFade <= 0.0f) {
            return;
        }
        GL11.glBegin((int)3);
        for (int i = 0; i < trail.count; ++i) {
            int slot = trail.slotForOldest(i);
            float tailFade = 0.25f + 0.75f * (float)i / (float)(trail.count - 1);
            float alpha = deathFade * tailFade * (core ? 0.95f : 0.32f);
            if (trail.proNav) {
                if (core) {
                    GL11.glColor4f((float)1.0f, (float)0.9f, (float)0.55f, (float)alpha);
                } else {
                    GL11.glColor4f((float)1.0f, (float)0.25f, (float)0.02f, (float)alpha);
                }
            } else if (core) {
                GL11.glColor4f((float)0.75f, (float)1.0f, (float)1.0f, (float)alpha);
            } else {
                GL11.glColor4f((float)0.02f, (float)0.35f, (float)1.0f, (float)alpha);
            }
            GL11.glVertex3d((double)trail.x[slot], (double)trail.y[slot], (double)trail.z[slot]);
        }
        GL11.glEnd();
    }

    private static void drawImpactPoint(Trail trail, long now, boolean core) {
        if (!trail.impact) {
            return;
        }
        float deathFade = 1.0f - (float)(now - trail.impactTick) / (float)trail.lifetime;
        if (deathFade <= 0.0f) {
            return;
        }
        GL11.glBegin((int)0);
        if (trail.proNav) {
            if (core) {
                GL11.glColor4f((float)1.0f, (float)1.0f, (float)0.8f, (float)deathFade);
            } else {
                GL11.glColor4f((float)1.0f, (float)0.08f, (float)0.01f, (float)(deathFade * 0.9f));
            }
        } else if (core) {
            GL11.glColor4f((float)0.9f, (float)1.0f, (float)1.0f, (float)deathFade);
        } else {
            GL11.glColor4f((float)0.02f, (float)0.45f, (float)1.0f, (float)(deathFade * 0.9f));
        }
        GL11.glVertex3d((double)trail.impactX, (double)trail.impactY, (double)trail.impactZ);
        GL11.glEnd();
    }

    private static final class Trail {
        private EntityBullet bullet;
        private final World world;
        private boolean f10Only;
        private boolean proNav;
        private final double[] x;
        private final double[] y;
        private final double[] z;
        private final int lifetime;
        private int head;
        private int count;
        private long lastSeenTick;
        private long lastSampleTick = Long.MIN_VALUE;
        private double lastX;
        private double lastY;
        private double lastZ;
        private boolean impact;
        private double impactX;
        private double impactY;
        private double impactZ;
        private long impactTick;

        private Trail(EntityBullet bullet, World world, boolean f10Only, boolean proNav, int pointLimit, int lifetime) {
            this.bullet = bullet;
            this.world = world;
            this.f10Only = f10Only;
            this.proNav = proNav;
            this.x = new double[pointLimit];
            this.y = new double[pointLimit];
            this.z = new double[pointLimit];
            this.lifetime = lifetime;
        }

        private void add(double pointX, double pointY, double pointZ, long tick) {
            if (this.lastSampleTick == tick && this.lastX == pointX && this.lastY == pointY && this.lastZ == pointZ) {
                return;
            }
            this.x[this.head] = pointX;
            this.y[this.head] = pointY;
            this.z[this.head] = pointZ;
            this.head = (this.head + 1) % this.x.length;
            if (this.count < this.x.length) {
                ++this.count;
            }
            this.lastSampleTick = tick;
            this.lastX = pointX;
            this.lastY = pointY;
            this.lastZ = pointZ;
            this.lastSeenTick = tick;
        }

        private int slotForOldest(int index) {
            return (this.head - this.count + index + this.x.length) % this.x.length;
        }
    }
}

