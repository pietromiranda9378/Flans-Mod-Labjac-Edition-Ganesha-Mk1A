/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.Loader
 *  net.minecraft.client.Minecraft
 */
package com.flansmod.client.teams;

import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.FlansMod;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import com.flansmod.common.teams.TeamsHudSnapshot;
import cpw.mods.fml.common.Loader;
import java.awt.Color;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class JourneyMapCapturePointHook {
    private static final int NEUTRAL_COLOR = 0xB8B8B8;
    private static final int CONTESTED_COLOR = 16767334;
    private static final int CAPTURING_COLOR = 0xEFEFEF;
    private static final int NAVIGATION_COLOR = 16731428;
    private static final Map<String, MarkerState> activeMarkers = new HashMap<String, MarkerState>();
    private static boolean available;
    private static boolean initAttempted;
    private static boolean disabledAfterError;
    private static int tickCounter;
    private static Class waypointClass;
    private static Constructor waypointConstructor;
    private static Method waypointStoreInstanceMethod;
    private static Method waypointStoreAddMethod;
    private static Method waypointStoreRemoveMethod;
    private static Method waypointStoreGetAllMethod;
    private static Method waypointGetIdMethod;
    private static Method waypointSetReadOnlyMethod;
    private static Method dataCacheInstanceMethod;
    private static Method dataCacheGetWaypointsMethod;
    private static Object waypointTypeNormal;

    public static void initIfPresent() {
        if (initAttempted) {
            return;
        }
        initAttempted = true;
        if (!Loader.isModLoaded((String)"journeymap")) {
            return;
        }
        try {
            waypointClass = Class.forName("journeymap.client.model.Waypoint");
            Class<?> waypointTypeClass = Class.forName("journeymap.client.model.Waypoint$Type");
            Class<?> waypointStoreClass = Class.forName("journeymap.client.waypoint.WaypointStore");
            Class<?> dataCacheClass = Class.forName("journeymap.client.data.DataCache");
            waypointTypeNormal = Enum.valueOf(waypointTypeClass, "Normal");
            waypointConstructor = waypointClass.getConstructor(String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Color.class, waypointTypeClass, Integer.class);
            waypointSetReadOnlyMethod = waypointClass.getMethod("setReadOnly", Boolean.TYPE);
            waypointGetIdMethod = waypointClass.getMethod("getId", new Class[0]);
            waypointStoreInstanceMethod = waypointStoreClass.getMethod("instance", new Class[0]);
            waypointStoreAddMethod = waypointStoreClass.getMethod("add", waypointClass);
            waypointStoreRemoveMethod = waypointStoreClass.getMethod("remove", waypointClass);
            waypointStoreGetAllMethod = waypointStoreClass.getMethod("getAll", new Class[0]);
            dataCacheInstanceMethod = dataCacheClass.getMethod("instance", new Class[0]);
            dataCacheGetWaypointsMethod = dataCacheClass.getMethod("getWaypoints", Boolean.TYPE);
            available = true;
            FlansMod.log("JourneyMap capture point hook loaded.");
        }
        catch (Throwable throwable) {
            available = false;
            disabledAfterError = true;
            FlansMod.log("JourneyMap capture point hook could not load and will stay disabled: " + throwable.getClass().getName());
        }
    }

    public static void clientTick(Minecraft mc) {
        if (!available || disabledAfterError) {
            return;
        }
        if (++tickCounter % 10 != 0) {
            return;
        }
        try {
            if (!JourneyMapCapturePointHook.shouldShowMarkers(mc)) {
                JourneyMapCapturePointHook.clearMarkers();
                return;
            }
            JourneyMapCapturePointHook.syncMarkers(mc);
        }
        catch (Throwable throwable) {
            JourneyMapCapturePointHook.clearMarkersQuietly();
            disabledAfterError = true;
            FlansMod.log("JourneyMap capture point hook disabled after runtime error: " + throwable.getClass().getName());
        }
    }

    private static boolean shouldShowMarkers(Minecraft mc) {
        if (mc == null || mc.field_71441_e == null || mc.field_71439_g == null) {
            return false;
        }
        if (ClientTeamsData.teamInfo == null || ClientTeamsData.teamInfo.roundOver()) {
            return false;
        }
        GameType.GametypeType type = ClientTeamsData.gametypeType;
        return (type == GameType.GametypeType.DOMINATION || type == GameType.GametypeType.CONQUEST || type == GameType.GametypeType.ASSAULT) && ClientTeamsData.hudSnapshot != null && ClientTeamsData.hudSnapshot.hasObjectives();
    }

    private static void syncMarkers(Minecraft mc) throws Exception {
        TeamsHudSnapshot snapshot = ClientTeamsData.hudSnapshot;
        TeamObjectiveSnapshot navigationObjective = ClientTeamsData.getNavigationObjective(mc);
        int navigationObjectiveId = navigationObjective == null ? 0 : navigationObjective.id;
        HashSet<String> wantedKeys = new HashSet<String>();
        int dimension = mc.field_71441_e.field_73011_w.field_76574_g;
        for (TeamObjectiveSnapshot objective : snapshot.objectives) {
            String key = JourneyMapCapturePointHook.getMarkerKey(objective);
            wantedKeys.add(key);
            int color = JourneyMapCapturePointHook.getMarkerColor(objective, navigationObjectiveId);
            String name = JourneyMapCapturePointHook.getMarkerName(objective);
            String signature = name + "|" + Math.round(objective.x) + "|" + Math.round(objective.y) + "|" + Math.round(objective.z) + "|" + color + "|" + dimension;
            MarkerState existing = activeMarkers.get(key);
            if (existing != null && existing.signature.equals(signature)) {
                JourneyMapCapturePointHook.ensureMarkerPresent(existing.waypoint);
                continue;
            }
            if (existing != null) {
                JourneyMapCapturePointHook.removeMarker(existing.waypoint);
            }
            Object waypoint = JourneyMapCapturePointHook.createWaypoint(name, objective, color, dimension);
            JourneyMapCapturePointHook.addMarker(waypoint);
            activeMarkers.put(key, new MarkerState(waypoint, signature));
        }
        for (String key : new ArrayList<String>(activeMarkers.keySet())) {
            MarkerState state;
            if (wantedKeys.contains(key) || (state = activeMarkers.remove(key)) == null) continue;
            JourneyMapCapturePointHook.removeMarker(state.waypoint);
        }
        JourneyMapCapturePointHook.refreshJourneyMap();
    }

    private static Object createWaypoint(String name, TeamObjectiveSnapshot objective, int color, int dimension) throws Exception {
        Object waypoint = waypointConstructor.newInstance(name, (int)Math.round(objective.x), (int)Math.round(objective.y) - 2, (int)Math.round(objective.z), new Color(color), waypointTypeNormal, dimension);
        waypointSetReadOnlyMethod.invoke(waypoint, Boolean.TRUE);
        return waypoint;
    }

    private static String getMarkerKey(TeamObjectiveSnapshot objective) {
        return ClientTeamsData.mapShortName + ":" + ClientTeamsData.gametype + ":" + objective.id;
    }

    private static String getMarkerName(TeamObjectiveSnapshot objective) {
        String name = objective.name == null ? "" : objective.name;
        int separator = name.indexOf(" - ");
        if (separator > 0) {
            return "[" + name.substring(0, separator) + "] " + name.substring(separator + 3);
        }
        return name.length() == 0 ? "Capture Point" : name;
    }

    private static int getMarkerColor(TeamObjectiveSnapshot objective, int navigationObjectiveId) {
        if (objective != null && objective.id == navigationObjectiveId) {
            return 16731428;
        }
        if (objective.contested) {
            return 16767334;
        }
        if (objective.ownerTeamId > 1 && objective.captureProgress >= 1.0f) {
            return JourneyMapCapturePointHook.getTeamColor(objective.ownerTeamId);
        }
        if (objective.capturingTeamId > 1) {
            return JourneyMapCapturePointHook.getTeamColor(objective.capturingTeamId);
        }
        return objective.captureProgress > 0.0f ? 0xEFEFEF : 0xB8B8B8;
    }

    private static int getTeamColor(int teamId) {
        Team team = ClientTeamsData.GetTeam(teamId);
        return team == null ? 0xB8B8B8 : team.teamColour & 0xFFFFFF;
    }

    private static Object getStore() throws Exception {
        return waypointStoreInstanceMethod.invoke(null, new Object[0]);
    }

    private static void addMarker(Object waypoint) throws Exception {
        waypointStoreAddMethod.invoke(JourneyMapCapturePointHook.getStore(), waypoint);
    }

    private static void removeMarker(Object waypoint) throws Exception {
        waypointStoreRemoveMethod.invoke(JourneyMapCapturePointHook.getStore(), waypoint);
    }

    private static void ensureMarkerPresent(Object waypoint) throws Exception {
        String id = (String)waypointGetIdMethod.invoke(waypoint, new Object[0]);
        Object allMarkers = waypointStoreGetAllMethod.invoke(JourneyMapCapturePointHook.getStore(), new Object[0]);
        if (allMarkers instanceof Collection) {
            for (Object marker : (Collection)allMarkers) {
                if (!id.equals(waypointGetIdMethod.invoke(marker, new Object[0]))) continue;
                return;
            }
        }
        JourneyMapCapturePointHook.addMarker(waypoint);
    }

    private static void refreshJourneyMap() throws Exception {
        Object dataCache = dataCacheInstanceMethod.invoke(null, new Object[0]);
        dataCacheGetWaypointsMethod.invoke(dataCache, Boolean.TRUE);
    }

    private static void clearMarkers() throws Exception {
        for (MarkerState state : new ArrayList<MarkerState>(activeMarkers.values())) {
            JourneyMapCapturePointHook.removeMarker(state.waypoint);
        }
        activeMarkers.clear();
        JourneyMapCapturePointHook.refreshJourneyMap();
    }

    private static void clearMarkersQuietly() {
        try {
            JourneyMapCapturePointHook.clearMarkers();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static class MarkerState {
        public final Object waypoint;
        public final String signature;

        public MarkerState(Object waypoint, String signature) {
            this.waypoint = waypoint;
            this.signature = signature;
        }
    }
}

