/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityTracker
 *  net.minecraft.entity.EntityTrackerEntry
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.management.PlayerManager
 *  net.minecraft.util.IntHashMap
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 *  net.minecraftforge.event.world.ChunkWatchEvent$UnWatch
 *  net.minecraftforge.event.world.ChunkWatchEvent$Watch
 *  net.minecraftforge.event.world.WorldEvent$Unload
 */
package com.flansmod.common.driveables;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.vector.Vector3f;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityTracker;
import net.minecraft.entity.EntityTrackerEntry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.management.PlayerManager;
import net.minecraft.util.IntHashMap;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;

public final class RemoteDroneChunkManager {
    public static final RemoteDroneChunkManager INSTANCE = new RemoteDroneChunkManager();
    public static final String TICKET_PURPOSE = "RemoteDroneView";
    public static final int TICKET_VERSION = 1;
    private static final int MAX_CHUNKS = 16;
    private static final int MAX_NEW_WATCHES_PER_TICK = 24;
    private static final int STREAM_RETIRE_GRACE_TICKS = 40;
    private static final int MAX_RETAINED_OLD_WATCHES = 64;
    private static final int REMOTE_TRACKING_RANGE = 1000000;
    private final Map<EntityPlane, State> states = new HashMap<EntityPlane, State>();
    private final Map<EntityTrackerEntry, PlayerTrackerExtension> playerTrackerExtensions = new IdentityHashMap<EntityTrackerEntry, PlayerTrackerExtension>();
    private static Method getChunkWatcherMethod;
    private static Method addChunkWatcherPlayerMethod;
    private static Method removeChunkWatcherPlayerMethod;
    private static Field trackedEntityIdsField;
    private static boolean reflectionFailureLogged;

    private RemoteDroneChunkManager() {
    }

    public synchronized void update(EntityPlane drone, EntityPlayerMP operator) {
        if (drone == null || drone.field_70170_p == null || drone.field_70170_p.field_72995_K || operator == null || !drone.isRemoteControlActive()) {
            this.release(drone);
            return;
        }
        State state = this.states.get(drone);
        if (state == null) {
            ForgeChunkManager.Ticket ticket = ForgeChunkManager.requestTicket((Object)FlansMod.INSTANCE, (World)drone.field_70170_p, (ForgeChunkManager.Type)ForgeChunkManager.Type.ENTITY);
            if (ticket == null) {
                return;
            }
            ticket.bindEntity((Entity)drone);
            ticket.getModData().func_74778_a("Purpose", TICKET_PURPOSE);
            ticket.getModData().func_74768_a("Version", 1);
            state = new State(ticket, operator);
            this.states.put(drone, state);
        } else if (state.operator != operator) {
            RemoteDroneChunkManager.unsubscribeAll(drone, state);
            state.operator = operator;
            state.streamed.clear();
        }
        RemoteDroneChunkManager.ensureRemoteTracking(drone, operator);
        Set<ChunkCoordIntPair> wanted = RemoteDroneChunkManager.getViewCorridor(drone);
        Set<ChunkCoordIntPair> viewed = RemoteDroneChunkManager.getViewArea(drone);
        ChunkCoordIntPair center = viewed.iterator().next();
        for (ChunkCoordIntPair chunk : new HashSet<ChunkCoordIntPair>(state.chunks)) {
            if (wanted.contains(chunk)) continue;
            ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)state.ticket, (ChunkCoordIntPair)chunk);
            state.chunks.remove(chunk);
        }
        for (ChunkCoordIntPair chunk : wanted) {
            if (state.chunks.contains(chunk)) continue;
            ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)state.ticket, (ChunkCoordIntPair)chunk);
            if (!state.ticket.getChunkList().contains((Object)chunk)) continue;
            state.chunks.add(chunk);
        }
        long now = drone.field_70170_p.func_82737_E();
        for (ChunkCoordIntPair chunkCoordIntPair : new HashSet<ChunkCoordIntPair>(state.streamed)) {
            if (viewed.contains(chunkCoordIntPair)) {
                state.retiring.remove(chunkCoordIntPair);
                continue;
            }
            if (state.retiring.containsKey(chunkCoordIntPair)) continue;
            state.retiring.put(chunkCoordIntPair, now + 40L);
        }
        int added = 0;
        for (ChunkCoordIntPair chunk : viewed) {
            if (state.streamed.contains(chunk) || added >= 24 || !RemoteDroneChunkManager.subscribe(drone, state.operator, chunk)) continue;
            state.streamed.add(chunk);
            if (RemoteDroneChunkManager.isInsideBodyView(state.operator, chunk)) {
                state.delivered.add(chunk);
            }
            ++added;
        }
        RemoteDroneChunkManager.requeueLostPendingChunks(drone, state, viewed);
        RemoteDroneChunkManager.prioritizePendingViewChunks(state.operator, viewed);
        boolean bl = RemoteDroneChunkManager.isChunkDelivered(state, center);
        if (bl) {
            for (Map.Entry<ChunkCoordIntPair, Long> entry : new HashMap<ChunkCoordIntPair, Long>(state.retiring).entrySet()) {
                if (entry.getValue() > now) continue;
                RemoteDroneChunkManager.retireWatch(drone, state, entry.getKey());
            }
        }
        RemoteDroneChunkManager.trimRetainedWatches(drone, state);
        RemoteDroneChunkManager.ensureRemoteTracking(drone, operator);
        this.updateRemotePlayerTracking(drone, state);
    }

    public synchronized void release(EntityPlane drone) {
        State state = this.states.remove(drone);
        if (state == null) {
            return;
        }
        RemoteDroneChunkManager.unsubscribeAll(drone, state);
        for (ChunkCoordIntPair chunk : state.chunks) {
            try {
                ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)state.ticket, (ChunkCoordIntPair)chunk);
            }
            catch (Exception exception) {}
        }
        state.chunks.clear();
        try {
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)state.ticket);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @SubscribeEvent
    public synchronized void onWorldUnload(WorldEvent.Unload event) {
        if (event.world.field_72995_K) {
            return;
        }
        for (EntityPlane drone : new HashSet<EntityPlane>(this.states.keySet())) {
            if (drone.field_70170_p != event.world) continue;
            this.release(drone);
        }
    }

    @SubscribeEvent
    public synchronized void onChunkWatch(ChunkWatchEvent.Watch event) {
        for (State state : this.states.values()) {
            if (state.operator != event.player || !state.streamed.contains(event.chunk)) continue;
            state.delivered.add(event.chunk);
        }
    }

    @SubscribeEvent
    public synchronized void onChunkUnwatch(ChunkWatchEvent.UnWatch event) {
        for (State state : this.states.values()) {
            if (state.operator != event.player) continue;
            state.delivered.remove(event.chunk);
        }
    }

    private static Set<ChunkCoordIntPair> getViewCorridor(EntityPlane drone) {
        int stepZ;
        int stepX;
        LinkedHashSet<ChunkCoordIntPair> result = new LinkedHashSet<ChunkCoordIntPair>();
        int baseX = RemoteDroneChunkManager.floorChunk(drone.field_70165_t);
        int baseZ = RemoteDroneChunkManager.floorChunk(drone.field_70161_v);
        result.add(new ChunkCoordIntPair(baseX, baseZ));
        Vector3f forward = new Vector3f((float)drone.field_70159_w, 0.0f, (float)drone.field_70179_y);
        if (forward.length() < 0.04f) {
            forward = drone.axes.getXAxis();
        }
        forward.y = 0.0f;
        forward.normalise();
        int n = Math.abs(forward.x) < 0.25f ? 0 : (stepX = forward.x > 0.0f ? 1 : -1);
        int n2 = Math.abs(forward.z) < 0.25f ? 0 : (stepZ = forward.z > 0.0f ? 1 : -1);
        if (stepX == 0 && stepZ == 0) {
            stepX = 1;
        }
        int sideX = -stepZ;
        int sideZ = stepX;
        RemoteDroneChunkManager.addRow(result, baseX, baseZ, sideX, sideZ, 2);
        RemoteDroneChunkManager.addRow(result, baseX + stepX, baseZ + stepZ, sideX, sideZ, 2);
        RemoteDroneChunkManager.addRow(result, baseX + stepX * 2, baseZ + stepZ * 2, sideX, sideZ, 1);
        RemoteDroneChunkManager.addRow(result, baseX + stepX * 3, baseZ + stepZ * 3, sideX, sideZ, 0);
        return result;
    }

    private static Set<ChunkCoordIntPair> getViewArea(EntityPlane drone) {
        LinkedHashSet<ChunkCoordIntPair> result = new LinkedHashSet<ChunkCoordIntPair>();
        int baseX = RemoteDroneChunkManager.floorChunk(drone.field_70165_t);
        int baseZ = RemoteDroneChunkManager.floorChunk(drone.field_70161_v);
        int radius = ((WorldServer)drone.field_70170_p).func_73046_m().func_71203_ab().func_72395_o();
        result.add(new ChunkCoordIntPair(baseX, baseZ));
        for (int ring = 1; ring <= radius; ++ring) {
            for (int x = -ring; x <= ring; ++x) {
                result.add(new ChunkCoordIntPair(baseX + x, baseZ - ring));
                result.add(new ChunkCoordIntPair(baseX + x, baseZ + ring));
            }
            for (int z = -ring + 1; z < ring; ++z) {
                result.add(new ChunkCoordIntPair(baseX - ring, baseZ + z));
                result.add(new ChunkCoordIntPair(baseX + ring, baseZ + z));
            }
        }
        return result;
    }

    private static void addRow(Set<ChunkCoordIntPair> chunks, int x, int z, int sideX, int sideZ, int width) {
        for (int offset = -width; offset <= width && chunks.size() < 16; ++offset) {
            chunks.add(new ChunkCoordIntPair(x + sideX * offset, z + sideZ * offset));
        }
    }

    private static int floorChunk(double coordinate) {
        return (int)Math.floor(coordinate) >> 4;
    }

    private static boolean subscribe(EntityPlane drone, EntityPlayerMP player, ChunkCoordIntPair chunk) {
        if (player == null || !(drone.field_70170_p instanceof WorldServer)) {
            return false;
        }
        if (RemoteDroneChunkManager.isInsideBodyView(player, chunk)) {
            return true;
        }
        try {
            PlayerManager manager = ((WorldServer)drone.field_70170_p).func_73040_p();
            Object watcher = RemoteDroneChunkManager.getChunkWatcher(manager, chunk.field_77276_a, chunk.field_77275_b, true);
            if (watcher == null) {
                return false;
            }
            RemoteDroneChunkManager.getWatcherMethod(watcher, true).invoke(watcher, player);
            return true;
        }
        catch (Exception e) {
            RemoteDroneChunkManager.logReflectionFailure("Remote drone chunk subscription failed", e);
            return false;
        }
    }

    private static void unsubscribe(EntityPlane drone, EntityPlayerMP player, ChunkCoordIntPair chunk) {
        if (player == null || !(drone.field_70170_p instanceof WorldServer) || RemoteDroneChunkManager.isInsideBodyView(player, chunk)) {
            return;
        }
        try {
            PlayerManager manager = ((WorldServer)drone.field_70170_p).func_73040_p();
            Object watcher = RemoteDroneChunkManager.getChunkWatcher(manager, chunk.field_77276_a, chunk.field_77275_b, false);
            if (watcher != null) {
                RemoteDroneChunkManager.getWatcherMethod(watcher, false).invoke(watcher, player);
            }
        }
        catch (Exception e) {
            RemoteDroneChunkManager.logReflectionFailure("Remote drone chunk release failed", e);
        }
    }

    private static void unsubscribeAll(EntityPlane drone, State state) {
        for (ChunkCoordIntPair chunk : new HashSet<ChunkCoordIntPair>(state.streamed)) {
            RemoteDroneChunkManager.unsubscribe(drone, state.operator, chunk);
        }
        state.streamed.clear();
        state.retiring.clear();
        state.delivered.clear();
        INSTANCE.releaseRemotePlayerTracking(state);
    }

    private static boolean isChunkDelivered(State state, ChunkCoordIntPair chunk) {
        return state.delivered.contains(chunk) || RemoteDroneChunkManager.isInsideBodyView(state.operator, chunk);
    }

    private static void requeueLostPendingChunks(EntityPlane drone, State state, Set<ChunkCoordIntPair> viewed) {
        if (state.operator == null || !(drone.field_70170_p instanceof WorldServer)) {
            return;
        }
        int requeued = 0;
        for (ChunkCoordIntPair chunk : viewed) {
            if (requeued >= 24 || !state.streamed.contains(chunk) || state.delivered.contains(chunk) || RemoteDroneChunkManager.isInsideBodyView(state.operator, chunk) || state.operator.field_71129_f.contains(chunk) || !((WorldServer)drone.field_70170_p).field_73059_b.func_73149_a(chunk.field_77276_a, chunk.field_77275_b)) continue;
            state.operator.field_71129_f.add(chunk);
            ++requeued;
        }
    }

    private static void retireWatch(EntityPlane drone, State state, ChunkCoordIntPair chunk) {
        RemoteDroneChunkManager.unsubscribe(drone, state.operator, chunk);
        state.streamed.remove(chunk);
        state.retiring.remove(chunk);
        state.delivered.remove(chunk);
    }

    private static void trimRetainedWatches(EntityPlane drone, State state) {
        while (state.retiring.size() > 64) {
            ChunkCoordIntPair oldest = null;
            long oldestDeadline = Long.MAX_VALUE;
            for (Map.Entry<ChunkCoordIntPair, Long> entry : state.retiring.entrySet()) {
                if (entry.getValue() >= oldestDeadline) continue;
                oldest = entry.getKey();
                oldestDeadline = entry.getValue();
            }
            if (oldest == null) break;
            RemoteDroneChunkManager.retireWatch(drone, state, oldest);
        }
    }

    private static boolean isInsideBodyView(EntityPlayerMP player, ChunkCoordIntPair chunk) {
        int radius = player.field_71133_b.func_71203_ab().func_72395_o();
        int playerChunkX = (int)Math.floor(player.field_70165_t) >> 4;
        int playerChunkZ = (int)Math.floor(player.field_70161_v) >> 4;
        return Math.abs(chunk.field_77276_a - playerChunkX) <= radius && Math.abs(chunk.field_77275_b - playerChunkZ) <= radius;
    }

    private static void prioritizePendingViewChunks(EntityPlayerMP player, Set<ChunkCoordIntPair> viewed) {
        if (player == null || player.field_71129_f.isEmpty()) {
            return;
        }
        HashSet<ChunkCoordIntPair> pending = new HashSet<ChunkCoordIntPair>();
        Iterator queuedChunks = player.field_71129_f.iterator();
        while (queuedChunks.hasNext()) {
            Object queued = queuedChunks.next();
            if (!(queued instanceof ChunkCoordIntPair) || !viewed.contains(queued)) continue;
            pending.add((ChunkCoordIntPair)queued);
            queuedChunks.remove();
        }
        if (pending.isEmpty()) {
            return;
        }
        ArrayList<ChunkCoordIntPair> prioritized = new ArrayList<ChunkCoordIntPair>(pending.size());
        for (ChunkCoordIntPair chunk : viewed) {
            if (!pending.contains(chunk)) continue;
            prioritized.add(chunk);
        }
        player.field_71129_f.addAll(0, prioritized);
    }

    private static Object getChunkWatcher(PlayerManager manager, int x, int z, boolean create) throws Exception {
        if (getChunkWatcherMethod == null) {
            try {
                getChunkWatcherMethod = PlayerManager.class.getDeclaredMethod("getOrCreateChunkWatcher", Integer.TYPE, Integer.TYPE, Boolean.TYPE);
            }
            catch (NoSuchMethodException e) {
                getChunkWatcherMethod = PlayerManager.class.getDeclaredMethod("func_72690_a", Integer.TYPE, Integer.TYPE, Boolean.TYPE);
            }
            getChunkWatcherMethod.setAccessible(true);
        }
        return getChunkWatcherMethod.invoke(manager, x, z, create);
    }

    private static Method getWatcherMethod(Object watcher, boolean add) throws Exception {
        Method cached;
        Method method = cached = add ? addChunkWatcherPlayerMethod : removeChunkWatcherPlayerMethod;
        if (cached == null) {
            String mcpName = add ? "addPlayer" : "removePlayer";
            String srgName = add ? "func_73255_a" : "func_73252_b";
            try {
                cached = watcher.getClass().getDeclaredMethod(mcpName, EntityPlayerMP.class);
            }
            catch (NoSuchMethodException e) {
                cached = watcher.getClass().getDeclaredMethod(srgName, EntityPlayerMP.class);
            }
            cached.setAccessible(true);
            if (add) {
                addChunkWatcherPlayerMethod = cached;
            } else {
                removeChunkWatcherPlayerMethod = cached;
            }
        }
        return cached;
    }

    private static void ensureRemoteTracking(EntityPlane drone, EntityPlayerMP player) {
        if (player == null || !(drone.field_70170_p instanceof WorldServer)) {
            return;
        }
        try {
            EntityTrackerEntry entry = RemoteDroneChunkManager.getTrackerEntry((WorldServer)drone.field_70170_p, drone.func_145782_y());
            if (entry != null) {
                entry.field_73130_b = 1000000;
                entry.func_73117_b(player);
            }
        }
        catch (Exception e) {
            RemoteDroneChunkManager.logReflectionFailure("Remote drone tracker extension failed", e);
        }
    }

    private void updateRemotePlayerTracking(EntityPlane drone, State state) {
        if (!(drone.field_70170_p instanceof WorldServer) || state.operator == null) {
            return;
        }
        WorldServer world = (WorldServer)drone.field_70170_p;
        HashSet<EntityTrackerEntry> wanted = new HashSet<EntityTrackerEntry>();
        try {
            for (Object candidate : world.field_73010_i) {
                EntityTrackerEntry entry;
                if (!(candidate instanceof EntityPlayerMP) || candidate == state.operator) continue;
                EntityPlayerMP target = (EntityPlayerMP)candidate;
                ChunkCoordIntPair targetChunk = new ChunkCoordIntPair(target.field_70176_ah, target.field_70164_aj);
                if (!state.streamed.contains(targetChunk) || !RemoteDroneChunkManager.isChunkDelivered(state, targetChunk) || (entry = RemoteDroneChunkManager.getTrackerEntry(world, target.func_145782_y())) == null) continue;
                wanted.add(entry);
                this.acquirePlayerTrackerExtension(state, entry);
                entry.func_73117_b(state.operator);
            }
        }
        catch (Exception e) {
            RemoteDroneChunkManager.logReflectionFailure("Remote drone player tracker extension failed", e);
        }
        for (EntityTrackerEntry entry : new HashSet<EntityTrackerEntry>(state.playerEntries)) {
            if (wanted.contains(entry)) continue;
            this.releasePlayerTrackerExtension(state, entry);
        }
    }

    private void acquirePlayerTrackerExtension(State state, EntityTrackerEntry entry) {
        PlayerTrackerExtension extension = this.playerTrackerExtensions.get(entry);
        if (extension == null) {
            extension = new PlayerTrackerExtension(entry.field_73130_b);
            this.playerTrackerExtensions.put(entry, extension);
        }
        extension.states.add(state);
        state.playerEntries.add(entry);
        entry.field_73130_b = 1000000;
    }

    private void releasePlayerTrackerExtension(State state, EntityTrackerEntry entry) {
        state.playerEntries.remove(entry);
        PlayerTrackerExtension extension = this.playerTrackerExtensions.get(entry);
        int ordinaryRange = entry.field_73130_b;
        boolean retainedForSameOperator = false;
        if (extension != null) {
            ordinaryRange = extension.originalRange;
            extension.states.remove(state);
            for (State remaining : extension.states) {
                if (remaining.operator != state.operator) continue;
                retainedForSameOperator = true;
            }
            if (extension.states.isEmpty()) {
                entry.field_73130_b = extension.originalRange;
                this.playerTrackerExtensions.remove(entry);
            }
        }
        if (state.operator != null && !retainedForSameOperator) {
            int activeRange = entry.field_73130_b;
            entry.field_73130_b = ordinaryRange;
            entry.func_73117_b(state.operator);
            entry.field_73130_b = activeRange;
        }
    }

    private void releaseRemotePlayerTracking(State state) {
        for (EntityTrackerEntry entry : new HashSet<EntityTrackerEntry>(state.playerEntries)) {
            this.releasePlayerTrackerExtension(state, entry);
        }
    }

    private static EntityTrackerEntry getTrackerEntry(WorldServer world, int entityId) throws Exception {
        if (trackedEntityIdsField == null) {
            try {
                trackedEntityIdsField = EntityTracker.class.getDeclaredField("trackedEntityIDs");
            }
            catch (NoSuchFieldException e) {
                trackedEntityIdsField = EntityTracker.class.getDeclaredField("field_72794_c");
            }
            trackedEntityIdsField.setAccessible(true);
        }
        IntHashMap entries = (IntHashMap)trackedEntityIdsField.get(world.func_73039_n());
        return (EntityTrackerEntry)entries.func_76041_a(entityId);
    }

    private static void logReflectionFailure(String message, Exception e) {
        if (!reflectionFailureLogged) {
            reflectionFailureLogged = true;
            FlansMod.log(message + ": " + e.getClass().getSimpleName());
        }
    }

    private static final class PlayerTrackerExtension {
        final int originalRange;
        final Set<State> states = Collections.newSetFromMap(new IdentityHashMap());

        PlayerTrackerExtension(int originalRange) {
            this.originalRange = originalRange;
        }
    }

    private static final class State {
        final ForgeChunkManager.Ticket ticket;
        EntityPlayerMP operator;
        final Set<ChunkCoordIntPair> chunks = new HashSet<ChunkCoordIntPair>();
        final Set<ChunkCoordIntPair> streamed = new HashSet<ChunkCoordIntPair>();
        final Map<ChunkCoordIntPair, Long> retiring = new HashMap<ChunkCoordIntPair, Long>();
        final Set<ChunkCoordIntPair> delivered = new HashSet<ChunkCoordIntPair>();
        final Set<EntityTrackerEntry> playerEntries = new HashSet<EntityTrackerEntry>();

        State(ForgeChunkManager.Ticket ticket, EntityPlayerMP operator) {
            this.ticket = ticket;
            this.operator = operator;
        }
    }
}

