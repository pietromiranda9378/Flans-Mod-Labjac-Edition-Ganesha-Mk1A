/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.MovingObjectPosition$MovingObjectType
 *  net.minecraft.util.Vec3
 */
package com.flansmod.client;

import com.flansmod.client.particle.EntityTracerBeamFX;
import com.flansmod.common.guns.BulletType;
import com.flansmod.common.guns.GunType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class ClientShotPrediction {
    private static final Map<Integer, EntityTracerBeamFX> PENDING = new HashMap<Integer, EntityTracerBeamFX>();
    private static final Map<Integer, Long> SENT_NANOS = new LinkedHashMap<Integer, Long>();

    private ClientShotPrediction() {
    }

    public static void recordSent(int sequence) {
        if (sequence <= 0) {
            return;
        }
        SENT_NANOS.put(sequence, System.nanoTime());
        if (SENT_NANOS.size() > 64) {
            SENT_NANOS.remove(SENT_NANOS.keySet().iterator().next());
        }
    }

    public static void show(EntityPlayer shooter, ItemStack gun, GunType gunType, BulletType ammo, int sequence) {
        Vec3 end;
        if (sequence <= 0 || shooter == null || ammo == null || !ammo.tracerBeam || ammo.explosionRadius > 0.0f || ammo.hasSubmunitions || ammo.swordEnergy || ammo.selfGuided || shooter.field_70154_o != null) {
            return;
        }
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71441_e != shooter.field_70170_p || mc.field_71452_i == null) {
            return;
        }
        float speed = gunType.getBulletSpeed(gun);
        if (!Float.isFinite(speed) || speed <= 0.0f) {
            return;
        }
        Vec3 look = shooter.func_70040_Z();
        double sx = shooter.field_70165_t + look.field_72450_a * 0.3;
        double sy = shooter.field_70163_u + (double)shooter.func_70047_e() - 0.1;
        double sz = shooter.field_70161_v + look.field_72449_c * 0.3;
        double length = Math.min(32.0, Math.max(0.5, (double)speed));
        Vec3 start = Vec3.func_72443_a((double)sx, (double)sy, (double)sz);
        MovingObjectPosition block = shooter.field_70170_p.func_147447_a(start, end = Vec3.func_72443_a((double)(sx + look.field_72450_a * length), (double)(sy + look.field_72448_b * length), (double)(sz + look.field_72449_c * length)), false, true, false);
        if (block != null && block.field_72313_a == MovingObjectPosition.MovingObjectType.BLOCK) {
            end = block.field_72307_f;
        }
        EntityTracerBeamFX trail = new EntityTracerBeamFX(shooter.field_70170_p, sx, sy, sz, end.field_72450_a, end.field_72448_b, end.field_72449_c, ammo.tracerBeamRed, ammo.tracerBeamGreen, ammo.tracerBeamBlue, ammo.tracerBeamAlpha, ammo.tracerBeamWidth);
        EntityTracerBeamFX previous = PENDING.put(sequence, trail);
        if (previous != null) {
            previous.func_70106_y();
        }
        mc.field_71452_i.func_78873_a((EntityFX)trail);
        if (PENDING.size() > 64) {
            PENDING.clear();
        }
    }

    public static void acknowledge(int sequence, String shooterName) {
        Long sent;
        Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null || !mc.field_71439_g.func_70005_c_().equals(shooterName)) {
            return;
        }
        EntityTracerBeamFX trail = PENDING.remove(sequence);
        if (trail != null) {
            trail.func_70106_y();
        }
        if ((sent = SENT_NANOS.remove(sequence)) != null && Boolean.getBoolean("flans.hitreg.debug")) {
            System.out.println("[HitReg] shot=" + sequence + " event=authoritative_spawn elapsedClientMs=" + (System.nanoTime() - sent) / 1000000L);
        }
    }
}

