/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  net.minecraft.entity.Entity
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 *  net.minecraftforge.event.world.WorldEvent$Unload
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.EntityBullet;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.event.world.WorldEvent;

public final class ProjectileChunkManager {
    public static final String TICKET_PURPOSE = "ProjectileBVR";
    public static final int TICKET_VERSION = 1;
    public static final ProjectileChunkManager INSTANCE = new ProjectileChunkManager();
    private final Map<EntityBullet, State> states = new IdentityHashMap<EntityBullet, State>();
    private final Map<Integer, Integer> dimensionCounts = new HashMap<Integer, Integer>();
    private final Map<UUID, Integer> playerCounts = new HashMap<UUID, Integer>();
    private int totalTickets;

    private ProjectileChunkManager() {
    }

    public synchronized boolean prepare(EntityBullet bullet) {
        if (bullet == null || bullet.field_70170_p == null || bullet.field_70170_p.field_72995_K || bullet.type == null || !bullet.type.projectileChunkLoading) {
            return true;
        }
        if (!FlansMod.enableProjectileChunkLoading) {
            this.release(bullet);
            return true;
        }
        State state = this.states.get(bullet);
        if (state == null) {
            state = this.admit(bullet);
            this.states.put(bullet, state);
        }
        if (bullet.field_70173_aa > FlansMod.projectileChunkLoadingTicks || ProjectileChunkManager.distanceSquared(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, state.launchX, state.launchY, state.launchZ) > (double)FlansMod.projectileChunkLoadingDistance * (double)FlansMod.projectileChunkLoadingDistance) {
            this.release(bullet);
            return false;
        }
        List<ChunkCoordIntPair> corridor = ProjectileChunkManager.sweptChunks(bullet.field_70165_t, bullet.field_70161_v, bullet.field_70165_t + bullet.field_70159_w, bullet.field_70161_v + bullet.field_70179_y, FlansMod.projectileForcedChunksPerProjectile);
        if (corridor == null) {
            this.release(bullet);
            return false;
        }
        if (state.ticket == null) {
            return ProjectileChunkManager.allLoaded(bullet.field_70170_p, corridor);
        }
        try {
            HashSet<ChunkCoordIntPair> wanted = new HashSet<ChunkCoordIntPair>(corridor);
            for (ChunkCoordIntPair chunk : new HashSet<ChunkCoordIntPair>(state.forced)) {
                if (wanted.contains(chunk)) continue;
                ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)state.ticket, (ChunkCoordIntPair)chunk);
                state.forced.remove(chunk);
            }
            for (ChunkCoordIntPair chunk : wanted) {
                if (state.forced.contains(chunk)) continue;
                ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)state.ticket, (ChunkCoordIntPair)chunk);
            }
            if (!state.ticket.getChunkList().containsAll(wanted)) {
                FlansMod.log("Forge refused the requested projectile chunk corridor; removing the projectile safely.");
                this.release(bullet);
                return false;
            }
            state.forced.clear();
            state.forced.addAll(wanted);
            return true;
        }
        catch (Exception e) {
            FlansMod.log("Projectile chunk loading failed for " + bullet.type.shortName + "; removing it safely.");
            if (FlansMod.printStackTrace) {
                e.printStackTrace();
            }
            this.release(bullet);
            return false;
        }
    }

    private State admit(EntityBullet bullet) {
        int ownerCount;
        UUID ownerId = bullet.getChunkLoadingOwnerId();
        State state = new State(bullet.field_70165_t, bullet.field_70163_u, bullet.field_70161_v, ownerId, bullet.field_71093_bK);
        int dimensionCount = ProjectileChunkManager.count(this.dimensionCounts, bullet.field_71093_bK);
        int n = ownerCount = ownerId == null ? 0 : ProjectileChunkManager.count(this.playerCounts, ownerId);
        if (this.totalTickets >= FlansMod.maxProjectileTicketsServer || dimensionCount >= FlansMod.maxProjectileTicketsPerDimension || ownerId != null && ownerCount >= FlansMod.maxProjectileTicketsPerPlayer) {
            return state;
        }
        ForgeChunkManager.Ticket ticket = ForgeChunkManager.requestTicket((Object)FlansMod.INSTANCE, (World)bullet.field_70170_p, (ForgeChunkManager.Type)ForgeChunkManager.Type.ENTITY);
        if (ticket == null) {
            return state;
        }
        ticket.bindEntity((Entity)bullet);
        ticket.getModData().func_74778_a("Purpose", TICKET_PURPOSE);
        ticket.getModData().func_74768_a("Version", 1);
        state.ticket = ticket;
        ++this.totalTickets;
        this.dimensionCounts.put(bullet.field_71093_bK, dimensionCount + 1);
        if (ownerId != null) {
            this.playerCounts.put(ownerId, ownerCount + 1);
        }
        return state;
    }

    public synchronized void release(EntityBullet bullet) {
        State state = this.states.remove(bullet);
        if (state == null || state.ticket == null) {
            return;
        }
        for (ChunkCoordIntPair chunk : new HashSet<ChunkCoordIntPair>(state.forced)) {
            try {
                ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)state.ticket, (ChunkCoordIntPair)chunk);
            }
            catch (Exception exception) {}
        }
        state.forced.clear();
        try {
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)state.ticket);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.totalTickets = Math.max(0, this.totalTickets - 1);
        ProjectileChunkManager.decrement(this.dimensionCounts, state.dimension);
        if (state.ownerId != null) {
            ProjectileChunkManager.decrement(this.playerCounts, state.ownerId);
        }
    }

    public synchronized void releaseWorld(World world) {
        for (EntityBullet bullet : new ArrayList<EntityBullet>(this.states.keySet())) {
            if (bullet.field_70170_p != world) continue;
            this.release(bullet);
        }
    }

    public synchronized void releaseAll() {
        for (EntityBullet bullet : new ArrayList<EntityBullet>(this.states.keySet())) {
            this.release(bullet);
        }
        this.states.clear();
        this.dimensionCounts.clear();
        this.playerCounts.clear();
        this.totalTickets = 0;
    }

    @SubscribeEvent
    public void onWorldUnload(WorldEvent.Unload event) {
        if (!event.world.field_72995_K) {
            this.releaseWorld(event.world);
        }
    }

    private static boolean allLoaded(World world, List<ChunkCoordIntPair> chunks) {
        for (ChunkCoordIntPair chunk : chunks) {
            if (world.func_72863_F().func_73149_a(chunk.field_77276_a, chunk.field_77275_b)) continue;
            return false;
        }
        return true;
    }

    private static List<ChunkCoordIntPair> sweptChunks(double startX, double startZ, double endX, double endZ, int max) {
        double tMaxZ;
        int stepX;
        int x = ProjectileChunkManager.floorChunk(startX);
        int z = ProjectileChunkManager.floorChunk(startZ);
        int endChunkX = ProjectileChunkManager.floorChunk(endX);
        int endChunkZ = ProjectileChunkManager.floorChunk(endZ);
        ArrayList<ChunkCoordIntPair> result = new ArrayList<ChunkCoordIntPair>();
        result.add(new ChunkCoordIntPair(x, z));
        if (x == endChunkX && z == endChunkZ) {
            return result;
        }
        double dx = endX - startX;
        double dz = endZ - startZ;
        int n = dx > 0.0 ? 1 : (stepX = dx < 0.0 ? -1 : 0);
        int stepZ = dz > 0.0 ? 1 : (dz < 0.0 ? -1 : 0);
        double tDeltaX = stepX == 0 ? Double.POSITIVE_INFINITY : 16.0 / Math.abs(dx);
        double tDeltaZ = stepZ == 0 ? Double.POSITIVE_INFINITY : 16.0 / Math.abs(dz);
        double nextBoundaryX = stepX > 0 ? (double)(x + 1) * 16.0 : (double)x * 16.0;
        double nextBoundaryZ = stepZ > 0 ? (double)(z + 1) * 16.0 : (double)z * 16.0;
        double tMaxX = stepX == 0 ? Double.POSITIVE_INFINITY : (nextBoundaryX - startX) / dx;
        double d = tMaxZ = stepZ == 0 ? Double.POSITIVE_INFINITY : (nextBoundaryZ - startZ) / dz;
        while (x != endChunkX || z != endChunkZ) {
            if (tMaxX < tMaxZ) {
                x += stepX;
                tMaxX += tDeltaX;
            } else if (tMaxZ < tMaxX) {
                z += stepZ;
                tMaxZ += tDeltaZ;
            } else {
                x += stepX;
                z += stepZ;
                tMaxX += tDeltaX;
                tMaxZ += tDeltaZ;
            }
            result.add(new ChunkCoordIntPair(x, z));
            if (result.size() <= max) continue;
            return null;
        }
        return result;
    }

    private static int floorChunk(double position) {
        return (int)Math.floor(position) >> 4;
    }

    private static double distanceSquared(double x1, double y1, double z1, double x2, double y2, double z2) {
        double x = x1 - x2;
        double y = y1 - y2;
        double z = z1 - z2;
        return x * x + y * y + z * z;
    }

    private static <K> int count(Map<K, Integer> map, K key) {
        Integer value = map.get(key);
        return value == null ? 0 : value;
    }

    private static <K> void decrement(Map<K, Integer> map, K key) {
        int value = ProjectileChunkManager.count(map, key) - 1;
        if (value <= 0) {
            map.remove(key);
        } else {
            map.put(key, value);
        }
    }

    private static final class State {
        final double launchX;
        final double launchY;
        final double launchZ;
        final UUID ownerId;
        final int dimension;
        final Set<ChunkCoordIntPair> forced = new HashSet<ChunkCoordIntPair>();
        ForgeChunkManager.Ticket ticket;

        State(double launchX, double launchY, double launchZ, UUID ownerId, int dimension) {
            this.launchX = launchX;
            this.launchY = launchY;
            this.launchZ = launchZ;
            this.ownerId = ownerId;
            this.dimension = dimension;
        }
    }
}

