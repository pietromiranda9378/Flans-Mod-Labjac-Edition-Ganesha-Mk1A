/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.AxisAlignedBB
 */
package com.flansmod.common.teams.capturepoint;

import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsRound;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.AxisAlignedBB;

public class CapturePointController {
    public static CaptureScan scan(TileEntityCapturePoint point, TeamsRound round) {
        CaptureScan scan = new CaptureScan();
        if (point == null || point.getWorld() == null || round == null) {
            return scan;
        }
        int radius = point.getCaptureRadius();
        double centerX = point.getPosX();
        double centerY = point.getPosY();
        double centerZ = point.getPosZ();
        double radiusSq = radius * radius;
        AxisAlignedBB bounds = AxisAlignedBB.func_72330_a((double)(centerX - (double)radius), (double)(centerY - (double)radius), (double)(centerZ - (double)radius), (double)(centerX + (double)radius), (double)(centerY + (double)radius), (double)(centerZ + (double)radius));
        List players = point.getWorld().func_72872_a(EntityPlayer.class, bounds);
        for (Object object : players) {
            int teamID;
            PlayerData data;
            double dz;
            double dx;
            EntityPlayer player;
            if (!(object instanceof EntityPlayer) || !(player = (EntityPlayer)object).func_70089_S() || (dx = player.field_70165_t - centerX) * dx + (dz = player.field_70161_v - centerZ) * dz > radiusSq || (data = PlayerHandler.getPlayerData(player)) == null || data.team == null || data.team == Team.spectators || (teamID = round.getTeamID(data.team)) <= 1 || !(player instanceof EntityPlayerMP)) continue;
            scan.addPlayer(teamID, (EntityPlayerMP)player);
        }
        return scan;
    }

    public static class CaptureScan {
        private final Map<Integer, Integer> playersByTeam = new HashMap<Integer, Integer>();
        private final Map<Integer, List<EntityPlayerMP>> playerEntitiesByTeam = new HashMap<Integer, List<EntityPlayerMP>>();
        private int totalPlayers;

        private void addPlayer(int teamID, EntityPlayerMP player) {
            Integer count = this.playersByTeam.get(teamID);
            this.playersByTeam.put(teamID, count == null ? 1 : count + 1);
            List<EntityPlayerMP> players = this.playerEntitiesByTeam.get(teamID);
            if (players == null) {
                players = new ArrayList<EntityPlayerMP>();
                this.playerEntitiesByTeam.put(teamID, players);
            }
            players.add(player);
            ++this.totalPlayers;
        }

        public int getTotalPlayers() {
            return this.totalPlayers;
        }

        public int getTeamCount(int teamID) {
            Integer count = this.playersByTeam.get(teamID);
            return count == null ? 0 : count;
        }

        public List<EntityPlayerMP> getTeamPlayers(int teamID) {
            List<EntityPlayerMP> players = this.playerEntitiesByTeam.get(teamID);
            return players == null ? new ArrayList<EntityPlayerMP>() : new ArrayList<EntityPlayerMP>(players);
        }

        public int getTeamCountExcluding(int teamID) {
            return this.totalPlayers - this.getTeamCount(teamID);
        }

        public int getPresentTeamCount() {
            return this.playersByTeam.size();
        }

        public boolean isEmpty() {
            return this.totalPlayers == 0;
        }

        public boolean isContested() {
            return this.playersByTeam.size() > 1;
        }

        public int getOnlyTeamID() {
            if (this.playersByTeam.size() != 1) {
                return 0;
            }
            return this.playersByTeam.keySet().iterator().next();
        }

        public int getDominantTeamID() {
            int bestTeamID = 0;
            int bestCount = 0;
            boolean tied = false;
            for (Map.Entry<Integer, Integer> entry : this.playersByTeam.entrySet()) {
                if (entry.getValue() > bestCount) {
                    bestTeamID = entry.getKey();
                    bestCount = entry.getValue();
                    tied = false;
                    continue;
                }
                if (entry.getValue() != bestCount) continue;
                tied = true;
            }
            return tied ? 0 : bestTeamID;
        }
    }
}

