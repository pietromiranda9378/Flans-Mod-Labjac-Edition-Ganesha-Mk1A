/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.AxisAlignedBB
 */
package com.flansmod.common.guns.raytracing;

import com.flansmod.common.RotatedAxes;
import com.flansmod.common.guns.raytracing.BulletHit;
import com.flansmod.common.guns.raytracing.EnumHitboxType;
import com.flansmod.common.guns.raytracing.PlayerBulletHit;
import com.flansmod.common.guns.raytracing.PlayerHitbox;
import com.flansmod.common.guns.raytracing.PlayerSnapshot;
import com.flansmod.common.vector.Vector3f;
import java.util.ArrayList;
import net.minecraft.util.AxisAlignedBB;

public final class ExperimentalHitDetection {
    public static final float PLAYER_OFFSET_TICKS = -2.0f;
    public static final float LIVING_OFFSET_TICKS = -5.0f;

    private ExperimentalHitDetection() {
    }

    public static double intersect(double x, double y, double z, double dx, double dy, double dz, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        double b;
        double a;
        if (!Double.isFinite(x + y + z + dx + dy + dz + minX + minY + minZ + maxX + maxY + maxZ) || minX > maxX || minY > maxY || minZ > maxZ) {
            return Double.NaN;
        }
        double enter = 0.0;
        double exit = 1.0;
        if (dx == 0.0) {
            if (x < minX || x > maxX) {
                return Double.NaN;
            }
        } else {
            a = (minX - x) / dx;
            b = (maxX - x) / dx;
            enter = Math.max(enter, Math.min(a, b));
            exit = Math.min(exit, Math.max(a, b));
        }
        if (dy == 0.0) {
            if (y < minY || y > maxY) {
                return Double.NaN;
            }
        } else {
            a = (minY - y) / dy;
            b = (maxY - y) / dy;
            enter = Math.max(enter, Math.min(a, b));
            exit = Math.min(exit, Math.max(a, b));
        }
        if (dz == 0.0) {
            if (z < minZ || z > maxZ) {
                return Double.NaN;
            }
        } else {
            a = (minZ - z) / dz;
            b = (maxZ - z) / dz;
            enter = Math.max(enter, Math.min(a, b));
            exit = Math.min(exit, Math.max(a, b));
        }
        return enter <= exit ? enter : Double.NaN;
    }

    public static boolean validMovement(double dx, double dy, double dz) {
        return Double.isFinite(dx) && Double.isFinite(dy) && Double.isFinite(dz) && dx * dx + dy * dy + dz * dz <= 2.25;
    }

    public static AxisAlignedBB correctedBox(PlayerSnapshot s) {
        double ox = s.velocityX * -2.0;
        double oy = s.velocityY * -2.0;
        double oz = s.velocityZ * -2.0;
        return s.collisionBox.func_72321_a(s.velocityX, s.velocityY, s.velocityZ).func_72321_a(0.0, s.crouching ? 0.0 : 0.0625, 0.0).func_72325_c(ox, oy, oz);
    }

    public static AxisAlignedBB correctedLivingBox(AxisAlignedBB box, double vx, double vy, double vz) {
        if (!ExperimentalHitDetection.validMovement(vx, vy, vz)) {
            return box;
        }
        return box.func_72321_a(vx, vy, vz).func_72325_c(vx * -5.0, vy * -5.0, vz * -5.0);
    }

    public static boolean isBody(EnumHitboxType type) {
        return type != EnumHitboxType.NEARBY && type != EnumHitboxType.LEFTITEM && type != EnumHitboxType.RIGHTITEM;
    }

    public static ArrayList<BulletHit> trace(PlayerSnapshot s, double x, double y, double z, double dx, double dy, double dz) {
        ArrayList<BulletHit> hits = new ArrayList<BulletHit>();
        AxisAlignedBB box = ExperimentalHitDetection.correctedBox(s);
        double entry = ExperimentalHitDetection.intersect(x, y, z, dx, dy, dz, box.field_72340_a, box.field_72338_b, box.field_72339_c, box.field_72336_d, box.field_72337_e, box.field_72334_f);
        Vector3f local = new Vector3f(x - s.worldX - s.velocityX * -2.0, y - s.worldY - s.velocityY * -2.0, z - s.worldZ - s.velocityZ * -2.0);
        Vector3f motion = new Vector3f(dx, dy, dz);
        PlayerHitbox part = null;
        double partEntry = Double.POSITIVE_INFINITY;
        for (PlayerHitbox h : s.hitboxes) {
            Vector3f start = h.axes.findGlobalVectorLocally(Vector3f.sub(local, h.rP, null));
            Vector3f delta = h.axes.findGlobalVectorLocally(motion);
            double t = ExperimentalHitDetection.intersect(start.x, start.y, start.z, delta.x, delta.y, delta.z, h.o.x, h.o.y, h.o.z, h.o.x + h.d.x, h.o.y + h.d.y, h.o.z + h.d.z);
            if (Double.isNaN(t)) continue;
            if (!ExperimentalHitDetection.isBody(h.type)) {
                hits.add(new PlayerBulletHit(h, (float)t));
                continue;
            }
            if (!(t < partEntry)) continue;
            part = h;
            partEntry = t;
        }
        if (!Double.isNaN(entry)) {
            boolean headRegion;
            boolean head;
            double height = y + dy * entry - s.worldY - s.velocityY * -2.0;
            boolean bl = head = height > (double)s.eyeHeight - 0.25 && height < (double)s.eyeHeight + 0.25;
            EnumHitboxType region = part == null ? (height < 0.7 ? EnumHitboxType.LEGS : EnumHitboxType.BODY) : part.type;
            boolean bl2 = headRegion = region == EnumHitboxType.CRANIUM || region == EnumHitboxType.FACE || region == EnumHitboxType.NAPE;
            if (head && !headRegion) {
                region = EnumHitboxType.CRANIUM;
            }
            if (!head && headRegion) {
                region = EnumHitboxType.BODY;
            }
            PlayerHitbox damageBox = part != null && part.type == region ? part : new PlayerHitbox(s.player, new RotatedAxes(), new Vector3f(), new Vector3f(), new Vector3f(), region);
            hits.add(new PlayerBulletHit(damageBox, (float)entry));
        } else if (part != null) {
            hits.add(new PlayerBulletHit(part, (float)partEntry));
        }
        return hits;
    }
}

