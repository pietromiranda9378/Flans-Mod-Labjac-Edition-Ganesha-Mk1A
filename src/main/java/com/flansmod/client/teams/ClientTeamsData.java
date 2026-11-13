/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package com.flansmod.client.teams;

import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import com.flansmod.common.teams.TeamsHudSnapshot;
import net.minecraft.client.Minecraft;

public class ClientTeamsData {
    public static PacketTeamInfo teamInfo;
    public static TeamsHudSnapshot hudSnapshot;
    public static String mapShortName;
    public static String map;
    public static String gametype;
    public static GameType.GametypeType gametypeType;
    public static boolean showZombieScore;
    public static int numTeams;
    public static PacketTeamInfo.TeamData[] teamData;
    public static boolean sortedByTeam;
    public static int timeLeft;
    public static int scoreLimit;
    public static int numLines;
    public static Team[] teamChoices;
    public static PlayerClass[] classChoices;
    public static int playerRank;
    public static int playerPrestige;

    public static void UpdateFromTeamInfo(PacketTeamInfo info) {
        teamInfo = info;
        mapShortName = PacketTeamInfo.mapShortName == null ? "" : PacketTeamInfo.mapShortName;
        map = PacketTeamInfo.map == null ? "" : PacketTeamInfo.map;
        gametype = PacketTeamInfo.gametype == null ? "" : PacketTeamInfo.gametype;
        gametypeType = PacketTeamInfo.gametypeType == null ? GameType.GametypeType.NORMAL : PacketTeamInfo.gametypeType;
        showZombieScore = PacketTeamInfo.showZombieScore;
        numTeams = PacketTeamInfo.numTeams;
        teamData = PacketTeamInfo.teamData == null ? new PacketTeamInfo.TeamData[]{} : PacketTeamInfo.teamData;
        sortedByTeam = PacketTeamInfo.sortedByTeam;
        timeLeft = PacketTeamInfo.timeLeft;
        scoreLimit = PacketTeamInfo.scoreLimit;
        numLines = PacketTeamInfo.numLines;
        hudSnapshot = PacketTeamInfo.hudSnapshot == null ? TeamsHudSnapshot.EMPTY : PacketTeamInfo.hudSnapshot;
    }

    public static void UpdateHudSnapshot(TeamsHudSnapshot snapshot) {
        hudSnapshot = snapshot == null ? TeamsHudSnapshot.EMPTY : snapshot;
    }

    public static void UpdateTeamChoices(Team[] teams) {
        teamChoices = teams;
    }

    public static void UpdateClassChoices(PlayerClass[] classes, int rank, int prestige) {
        classChoices = classes;
        playerRank = rank;
        playerPrestige = prestige;
    }

    public static void Tick() {
        if (timeLeft > 0) {
            --timeLeft;
        }
        PacketTeamInfo.timeLeft = timeLeft;
    }

    public static boolean HasTeamInfo() {
        return teamInfo != null && gametype != null && !gametype.equals("") && teamData != null && teamData.length > 0;
    }

    public static PacketTeamInfo.PlayerScoreData GetPlayerScoreData(String username) {
        if (username == null || teamData == null) {
            return null;
        }
        for (PacketTeamInfo.TeamData team : teamData) {
            if (team == null || team.playerData == null) continue;
            for (PacketTeamInfo.PlayerScoreData player : team.playerData) {
                if (player == null || player.username == null || !player.username.equals(username)) continue;
                return player;
            }
        }
        return null;
    }

    public static Team GetTeam(int spawnerTeamID) {
        switch (spawnerTeamID) {
            case 0: {
                return null;
            }
            case 1: {
                return Team.spectators;
            }
        }
        return teamData.length > spawnerTeamID - 2 ? ClientTeamsData.teamData[spawnerTeamID - 2].team : null;
    }

    public static boolean IsCurrentMap(String mapShortName) {
        return mapShortName != null && mapShortName.equals(ClientTeamsData.mapShortName);
    }

    public static TeamObjectiveSnapshot getNavigationObjective(Minecraft mc) {
        if (mc == null || mc.field_71439_g == null || hudSnapshot == null || !hudSnapshot.hasObjectives()) {
            return null;
        }
        if (gametypeType == GameType.GametypeType.ASSAULT) {
            for (TeamObjectiveSnapshot objective : ClientTeamsData.hudSnapshot.objectives) {
                if (objective.ownerTeamId == ClientTeamsData.hudSnapshot.attackingTeamId && !(objective.captureProgress < 1.0f)) continue;
                return objective;
            }
            return null;
        }
        if (gametypeType != GameType.GametypeType.CONQUEST) {
            return null;
        }
        int playerTeamId = ClientTeamsData.getPlayerTeamId(mc);
        if (playerTeamId <= 1) {
            return null;
        }
        TeamObjectiveSnapshot nearestNeutral = null;
        TeamObjectiveSnapshot nearestEnemy = null;
        double nearestNeutralDistanceSq = Double.MAX_VALUE;
        double nearestEnemyDistanceSq = Double.MAX_VALUE;
        for (TeamObjectiveSnapshot objective : ClientTeamsData.hudSnapshot.objectives) {
            double dx = objective.x - mc.field_71439_g.field_70165_t;
            double dz = objective.z - mc.field_71439_g.field_70161_v;
            double distanceSq = dx * dx + dz * dz;
            if (objective.ownerTeamId == 0) {
                if (!(distanceSq < nearestNeutralDistanceSq)) continue;
                nearestNeutral = objective;
                nearestNeutralDistanceSq = distanceSq;
                continue;
            }
            if (objective.ownerTeamId <= 1 || objective.ownerTeamId == playerTeamId || !(distanceSq < nearestEnemyDistanceSq)) continue;
            nearestEnemy = objective;
            nearestEnemyDistanceSq = distanceSq;
        }
        return nearestNeutral != null ? nearestNeutral : nearestEnemy;
    }

    public static int getPlayerTeamId(Minecraft mc) {
        if (mc == null || mc.field_71439_g == null) {
            return 0;
        }
        PacketTeamInfo.PlayerScoreData scoreData = ClientTeamsData.GetPlayerScoreData(mc.field_71439_g.func_70005_c_());
        if (scoreData == null || scoreData.team == null || teamData == null) {
            return 0;
        }
        for (int i = 0; i < teamData.length; ++i) {
            if (teamData[i] != scoreData.team) continue;
            return i + 2;
        }
        return 0;
    }

    static {
        hudSnapshot = TeamsHudSnapshot.EMPTY;
        mapShortName = "";
        map = "";
        gametype = "";
        gametypeType = GameType.GametypeType.NORMAL;
        teamData = new PacketTeamInfo.TeamData[0];
    }
}

