/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.teams.DeployLayoutEntry;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.PlayerStats;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import com.flansmod.common.teams.TeamsHudSnapshot;
import com.flansmod.common.teams.TeamsManager;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketTeamInfo
extends PacketBase {
    public static String mapShortName;
    public static String map;
    public static String gametype;
    public static GameType.GametypeType gametypeType;
    public static boolean showZombieScore;
    public static int numTeams;
    public static TeamData[] teamData;
    public static boolean sortedByTeam;
    public static int timeLeft;
    public static int scoreLimit;
    public static TeamsHudSnapshot hudSnapshot;
    public static int numLines;

    public static PlayerScoreData getPlayerScoreData(String username) {
        return ClientTeamsData.GetPlayerScoreData(username);
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeBoolean(TeamsManager.canBreakGlass);
        data.writeBoolean(TeamsManager.vehiclesNeedFuel);
        data.writeBoolean(TeamsManager.driveablesBreakBlocks);
        data.writeBoolean(TeamsManager.allowVehicleZoom);
        if (TeamsManager.getInstance().currentRound == null) {
            this.writeUTF(data, "No Gametype");
            data.writeInt(0);
        } else {
            this.writeUTF(data, TeamsManager.getInstance().currentRound.gametype.name);
            data.writeBoolean(TeamsManager.getInstance().currentRound.gametype.showZombieScore());
            data.writeInt(TeamsManager.getInstance().currentRound.gametype.getGametypeType().getId());
            this.writeUTF(data, TeamsManager.getInstance().currentRound.map.name);
            this.writeUTF(data, TeamsManager.getInstance().currentRound.map.shortName);
            data.writeInt(TeamsManager.getInstance().roundTimeLeft);
            data.writeInt(TeamsManager.getInstance().currentRound.scoreLimit);
            this.writeHudSnapshot(data, TeamsManager.getInstance().currentRound.gametype.createHudSnapshot(TeamsManager.getInstance().currentRound, null));
            if (TeamsManager.getInstance().currentRound.gametype.sortScoreboardByTeam()) {
                data.writeBoolean(true);
                if (TeamsManager.getInstance().currentRound.teams == null) {
                    data.writeInt(0);
                } else {
                    data.writeInt(TeamsManager.getInstance().currentRound.teams.length);
                    for (int i = 0; i < TeamsManager.getInstance().currentRound.teams.length; ++i) {
                        Team team = TeamsManager.getInstance().currentRound.teams[i];
                        if (team == null) {
                            this.writeUTF(data, "none");
                            continue;
                        }
                        this.writeUTF(data, team.shortName);
                        data.writeInt(team.score);
                        data.writeBoolean(TeamsManager.getInstance().currentRound.gametype.teamHasWon(team));
                        team.sortPlayers();
                        data.writeInt(team.members.size());
                        for (int j = 0; j < team.members.size(); ++j) {
                            String username = team.members.get(j);
                            PlayerData playerData = PlayerHandler.getPlayerData(username, Side.SERVER);
                            this.writeUTF(data, username);
                            int[] rp = PlayerStats.getRankPrestige(username);
                            int rank = rp[0];
                            int prestige = rp[1];
                            int exp = rp[2];
                            if (playerData == null) {
                                data.writeInt(0);
                                data.writeInt(0);
                                data.writeInt(0);
                                data.writeInt(rank);
                                data.writeInt(prestige);
                                data.writeInt(exp);
                                this.writeUTF(data, "");
                                continue;
                            }
                            data.writeInt(playerData.score);
                            data.writeInt(playerData.zombieScore);
                            data.writeInt(playerData.kills);
                            data.writeInt(playerData.deaths);
                            data.writeInt(rank);
                            data.writeInt(prestige);
                            data.writeInt(exp);
                            this.writeUTF(data, playerData.playerClass.shortName);
                        }
                    }
                }
            } else {
                data.writeBoolean(false);
                ArrayList<String> playerNames = new ArrayList<String>();
                for (int i = 0; i < TeamsManager.getInstance().currentRound.teams.length; ++i) {
                    Team team = TeamsManager.getInstance().currentRound.teams[i];
                    if (team == null || team.members == null) continue;
                    playerNames.addAll(team.members);
                }
                Collections.sort(playerNames, new Team.ComparatorScore());
                data.writeInt(playerNames.size());
                for (String username : playerNames) {
                    PlayerData playerData = PlayerHandler.getPlayerData(username, Side.SERVER);
                    this.writeUTF(data, username);
                    int[] rp = PlayerStats.getRankPrestige(username);
                    int rank = rp[0];
                    int prestige = rp[1];
                    int exp = rp[2];
                    if (playerData == null) {
                        data.writeInt(0);
                        data.writeInt(0);
                        data.writeInt(0);
                        data.writeInt(rank);
                        data.writeInt(prestige);
                        data.writeInt(exp);
                        this.writeUTF(data, "");
                        continue;
                    }
                    data.writeInt(playerData.score);
                    data.writeInt(playerData.kills);
                    data.writeInt(playerData.deaths);
                    data.writeInt(rank);
                    data.writeInt(prestige);
                    data.writeInt(exp);
                    this.writeUTF(data, playerData.playerClass.shortName);
                }
            }
        }
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        TeamsManager.canBreakGlass = data.readBoolean();
        TeamsManager.vehiclesNeedFuel = data.readBoolean();
        TeamsManager.driveablesBreakBlocks = data.readBoolean();
        TeamsManager.allowVehicleZoom = data.readBoolean();
        gametype = this.readUTF(data);
        if (gametype.equals("No Gametype")) {
            gametypeType = GameType.GametypeType.NORMAL;
            numTeams = 0;
            teamData = new TeamData[0];
            hudSnapshot = TeamsHudSnapshot.EMPTY;
        } else {
            showZombieScore = data.readBoolean();
            gametypeType = GameType.GametypeType.getTypeById(data.readInt());
            map = this.readUTF(data);
            mapShortName = this.readUTF(data);
            timeLeft = data.readInt();
            scoreLimit = data.readInt();
            hudSnapshot = this.readHudSnapshot(data);
            sortedByTeam = data.readBoolean();
            if (sortedByTeam) {
                numLines = numTeams = data.readInt();
                if (numTeams == 0) {
                    return;
                }
                teamData = new TeamData[numTeams];
                for (int i = 0; i < numTeams; ++i) {
                    PacketTeamInfo.teamData[i] = new TeamData();
                    String teamName = this.readUTF(data);
                    if (teamName.equals("none")) continue;
                    PacketTeamInfo.teamData[i].team = Team.getTeam(teamName);
                    PacketTeamInfo.teamData[i].score = data.readInt();
                    PacketTeamInfo.teamData[i].winner = data.readBoolean();
                    PacketTeamInfo.teamData[i].numPlayers = data.readInt();
                    PacketTeamInfo.teamData[i].playerData = new PlayerScoreData[PacketTeamInfo.teamData[i].numPlayers];
                    if (PacketTeamInfo.teamData[i].numPlayers > numLines) {
                        numLines = PacketTeamInfo.teamData[i].numPlayers;
                    }
                    for (int j = 0; j < PacketTeamInfo.teamData[i].numPlayers; ++j) {
                        PacketTeamInfo.teamData[i].playerData[j] = new PlayerScoreData();
                        PacketTeamInfo.teamData[i].playerData[j].team = teamData[i];
                        PacketTeamInfo.teamData[i].playerData[j].username = this.readUTF(data);
                        PacketTeamInfo.teamData[i].playerData[j].score = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].zombieScore = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].kills = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].deaths = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].rank = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].prestige = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].exp = data.readInt();
                        PacketTeamInfo.teamData[i].playerData[j].playerClass = PlayerClass.getClass(this.readUTF(data));
                    }
                }
            } else {
                numLines = 0;
                teamData = new TeamData[]{new TeamData()};
                PacketTeamInfo.teamData[0].team = null;
                PacketTeamInfo.teamData[0].score = 0;
                PacketTeamInfo.teamData[0].numPlayers = data.readInt();
                PacketTeamInfo.teamData[0].playerData = new PlayerScoreData[PacketTeamInfo.teamData[0].numPlayers];
                numLines += PacketTeamInfo.teamData[0].numPlayers;
                for (int j = 0; j < PacketTeamInfo.teamData[0].numPlayers; ++j) {
                    PacketTeamInfo.teamData[0].playerData[j] = new PlayerScoreData();
                    PacketTeamInfo.teamData[0].playerData[j].team = teamData[0];
                    PacketTeamInfo.teamData[0].playerData[j].username = this.readUTF(data);
                    PacketTeamInfo.teamData[0].playerData[j].score = data.readInt();
                    PacketTeamInfo.teamData[0].playerData[j].kills = data.readInt();
                    PacketTeamInfo.teamData[0].playerData[j].deaths = data.readInt();
                    PacketTeamInfo.teamData[0].playerData[j].rank = data.readInt();
                    PacketTeamInfo.teamData[0].playerData[j].prestige = data.readInt();
                    PacketTeamInfo.teamData[0].playerData[j].exp = data.readInt();
                    PacketTeamInfo.teamData[0].playerData[j].playerClass = PlayerClass.getClass(this.readUTF(data));
                }
            }
        }
    }

    private void writeHudSnapshot(ByteBuf data, TeamsHudSnapshot snapshot) {
        if (snapshot == null) {
            snapshot = TeamsHudSnapshot.EMPTY;
        }
        this.writeUTF(data, snapshot.modeKey);
        data.writeInt(snapshot.attackingTeamId);
        data.writeInt(snapshot.defendingTeamId);
        data.writeBoolean(snapshot.usesTickets);
        data.writeInt(snapshot.deployDelaySeconds);
        this.writeUTF(data, snapshot.deployImage);
        data.writeFloat(snapshot.deployImageMinU);
        data.writeFloat(snapshot.deployImageMinV);
        data.writeFloat(snapshot.deployImageMaxU);
        data.writeFloat(snapshot.deployImageMaxV);
        data.writeInt(snapshot.deployLayout.size());
        for (DeployLayoutEntry entry : snapshot.deployLayout) {
            this.writeUTF(data, entry.key);
            data.writeFloat(entry.x);
            data.writeFloat(entry.y);
        }
        data.writeInt(snapshot.objectives.size());
        for (TeamObjectiveSnapshot objective : snapshot.objectives) {
            data.writeInt(objective.id);
            this.writeUTF(data, objective.name);
            data.writeInt(objective.ownerTeamId);
            data.writeInt(objective.capturingTeamId);
            data.writeFloat(objective.captureProgress);
            data.writeBoolean(objective.contested);
            data.writeBoolean(objective.spawnPoint);
            data.writeInt(objective.captureRadius);
            data.writeDouble(objective.x);
            data.writeDouble(objective.y);
            data.writeDouble(objective.z);
        }
    }

    private TeamsHudSnapshot readHudSnapshot(ByteBuf data) {
        String modeKey = this.readUTF(data);
        int attackingTeamId = data.readInt();
        int defendingTeamId = data.readInt();
        boolean usesTickets = data.readBoolean();
        int deployDelaySeconds = data.readInt();
        String deployImage = this.readUTF(data);
        float deployImageMinU = data.readFloat();
        float deployImageMinV = data.readFloat();
        float deployImageMaxU = data.readFloat();
        float deployImageMaxV = data.readFloat();
        int layoutCount = data.readInt();
        ArrayList<DeployLayoutEntry> deployLayout = new ArrayList<DeployLayoutEntry>();
        for (int i = 0; i < layoutCount; ++i) {
            deployLayout.add(new DeployLayoutEntry(this.readUTF(data), data.readFloat(), data.readFloat()));
        }
        int objectiveCount = data.readInt();
        ArrayList<TeamObjectiveSnapshot> objectives = new ArrayList<TeamObjectiveSnapshot>();
        for (int i = 0; i < objectiveCount; ++i) {
            objectives.add(new TeamObjectiveSnapshot(data.readInt(), this.readUTF(data), data.readInt(), data.readInt(), data.readFloat(), data.readBoolean(), data.readBoolean(), data.readInt(), data.readDouble(), data.readDouble(), data.readDouble()));
        }
        return new TeamsHudSnapshot(modeKey, attackingTeamId, defendingTeamId, usesTickets, deployDelaySeconds, deployImage, deployImageMinU, deployImageMinV, deployImageMaxU, deployImageMaxV, deployLayout, objectives);
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansModClient.teamInfo = this;
        ClientTeamsData.UpdateFromTeamInfo(this);
    }

    public Team getTeam(int spawnerTeamID) {
        switch (spawnerTeamID) {
            case 0: {
                return null;
            }
            case 1: {
                return Team.spectators;
            }
        }
        return teamData.length > spawnerTeamID - 2 ? PacketTeamInfo.teamData[spawnerTeamID - 2].team : null;
    }

    public boolean roundOver() {
        if (timeLeft == 0) {
            return true;
        }
        for (TeamData aTeamData : teamData) {
            if (aTeamData.winner) {
                return true;
            }
            if (aTeamData.score < scoreLimit) continue;
            return true;
        }
        return false;
    }

    public Team getWinner() {
        for (TeamData aTeamData : teamData) {
            if (!aTeamData.winner) continue;
            return aTeamData.team;
        }
        return null;
    }

    public Team getLoser() {
        for (TeamData aTeamData : teamData) {
            if (aTeamData.winner) continue;
            return aTeamData.team;
        }
        return null;
    }

    static {
        gametypeType = GameType.GametypeType.NORMAL;
        hudSnapshot = TeamsHudSnapshot.EMPTY;
    }

    public static class PlayerScoreData {
        public int rank;
        public int prestige;
        public int exp;
        public String username;
        public int score;
        public int kills;
        public int deaths;
        public float blood;
        public TeamData team;
        public PlayerClass playerClass;
        public int zombieScore;
    }

    public static class TeamData {
        public Team team;
        public int score;
        public int numPlayers;
        public PlayerScoreData[] playerData;
        public boolean winner;
    }
}

