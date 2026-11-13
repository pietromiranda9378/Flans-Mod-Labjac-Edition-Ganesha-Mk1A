/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.hfr.rvi;

import com.flansmod.common.driveables.DriveableType;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.teams.TeamsManager;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.RVIDeathPacket;
import com.hfr.rvi.RVICommon;
import com.hfr.rvi.RVIDeathEffect;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.entity.player.EntityPlayerMP;

public final class RVIDeathTracker {
    private static final long OBSERVER_TTL_TICKS = 200L;
    private static final AtomicLong NEXT_SEQUENCE = new AtomicLong();
    private static final Map<UUID, Map<UUID, Long>> RECENT_OBSERVERS = new HashMap<UUID, Map<UUID, Long>>();
    private static long lastPruneTick = Long.MIN_VALUE;

    private RVIDeathTracker() {
    }

    public static synchronized void recordVisible(EntityPlayerMP observer, EntityDriveable target) {
        if (observer == null || target == null) {
            return;
        }
        UUID targetId = target.func_110124_au();
        Map<UUID, Long> observers = RECENT_OBSERVERS.get(targetId);
        if (observers == null) {
            observers = new HashMap<UUID, Long>();
            RECENT_OBSERVERS.put(targetId, observers);
        }
        long ttl = Math.max(200L, (long)Math.max(1, TeamsManager.rviRate) * 3L);
        observers.put(observer.func_110124_au(), target.field_70170_p.func_82737_E() + ttl);
        long now = target.field_70170_p.func_82737_E();
        if (now < lastPruneTick || now - lastPruneTick >= 20L) {
            RVIDeathTracker.prune(now);
            lastPruneTick = now;
        }
    }

    public static synchronized void publishDeath(EntityDriveable target) {
        if (target == null || target.field_70170_p == null || target.field_70170_p.field_72995_K) {
            return;
        }
        DriveableType type = target.getDriveableType();
        if (type == null) {
            return;
        }
        Map<UUID, Long> observers = RECENT_OBSERVERS.remove(target.func_110124_au());
        if (observers == null || observers.isEmpty()) {
            return;
        }
        RVICommon.DeathTransition transition = new RVICommon.DeathTransition();
        UUID targetId = target.func_110124_au();
        transition.targetUuidMost = targetId.getMostSignificantBits();
        transition.targetUuidLeast = targetId.getLeastSignificantBits();
        transition.targetEntityId = target.func_145782_y();
        transition.dimension = target.field_71093_bK;
        transition.sequence = NEXT_SEQUENCE.incrementAndGet();
        transition.vehicleName = type.shortName;
        transition.x = target.field_70165_t;
        transition.y = target.field_70163_u;
        transition.z = target.field_70161_v;
        transition.rx = target instanceof EntityPlane ? 270.0 - (double)target.axes.getYaw() : 90.0 - (double)target.axes.getYaw();
        transition.ry = target.axes.getPitch();
        transition.rz = target.axes.getRoll();
        transition.mx = target.field_70159_w;
        transition.my = target.field_70181_x;
        transition.mz = target.field_70179_y;
        transition.effect = RVIDeathTracker.resolveEffect(type);
        long now = target.field_70170_p.func_82737_E();
        for (Object object : target.field_70170_p.field_73010_i) {
            EntityPlayerMP player;
            Long expiry;
            if (!(object instanceof EntityPlayerMP) || (expiry = observers.get((player = (EntityPlayerMP)object).func_110124_au())) == null || expiry < now) continue;
            PacketDispatcher.wrapper.sendTo((IMessage)new RVIDeathPacket(transition), player);
        }
    }

    private static RVIDeathEffect resolveEffect(DriveableType type) {
        if (type.nuclearDeath) {
            return RVIDeathEffect.NUCLEAR;
        }
        if (type.bigDeath) {
            return RVIDeathEffect.SHIP;
        }
        if (type.Death) {
            return RVIDeathEffect.TANK;
        }
        return RVIDeathEffect.GENERIC;
    }

    private static void prune(long now) {
        Iterator<Map.Entry<UUID, Map<UUID, Long>>> targets = RECENT_OBSERVERS.entrySet().iterator();
        while (targets.hasNext()) {
            Map<UUID, Long> observers = targets.next().getValue();
            Iterator<Long> expiries = observers.values().iterator();
            while (expiries.hasNext()) {
                if (expiries.next() >= now) continue;
                expiries.remove();
            }
            if (!observers.isEmpty()) continue;
            targets.remove();
        }
    }
}

