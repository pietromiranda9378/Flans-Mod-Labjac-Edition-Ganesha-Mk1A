/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.Vec3
 */
package com.flansmod.common.teams;

import com.flansmod.common.PlayerData;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import com.flansmod.common.teams.TeamsHudSnapshot;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TeamsRound;
import com.flansmod.common.teams.capturepoint.CapturePointController;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.Vec3;

public class GameTypeConquest
extends GameType {
    public boolean friendlyFire = false;
    public boolean autoBalance = true;
    public int captureTicks = 500;
    public int ticketDrainInterval = 20;
    public int killTicketValue = 5;
    public int deployDelaySeconds = 5;
    public boolean preCaptureEndPoints = false;
    private int ticketDrainTimer;
    private boolean initialStateApplied;
    private Map<String, Integer> preferredSpawnBaseIDs = new HashMap<String, Integer>();

    public GameTypeConquest() {
        super("Conquest", "CON", 2, true);
    }

    @Override
    public GameType.GametypeType getGametypeType() {
        return GameType.GametypeType.CONQUEST;
    }

    @Override
    public void roundStart() {
        List<TileEntityCapturePoint> points;
        this.ticketDrainTimer = 0;
        this.initialStateApplied = false;
        this.preferredSpawnBaseIDs.clear();
        if (GameTypeConquest.teamsManager.currentRound != null && GameTypeConquest.teamsManager.currentRound.teams != null) {
            for (Team team : GameTypeConquest.teamsManager.currentRound.teams) {
                if (team == null) continue;
                team.score = 0;
            }
        }
        if (!(points = this.getCapturePoints()).isEmpty()) {
            this.applyInitialCaptureState(points);
            this.initialStateApplied = true;
        }
    }

    @Override
    public void tick() {
        if (GameTypeConquest.teamsManager.currentRound == null || GameTypeConquest.teamsManager.currentRound.teams == null || GameTypeConquest.teamsManager.currentRound.teams.length < 2 || GameTypeConquest.teamsManager.roundTimeLeft <= 0) {
            return;
        }
        List<TileEntityCapturePoint> points = this.getCapturePoints();
        if (!this.initialStateApplied && !points.isEmpty()) {
            this.applyInitialCaptureState(points);
            this.initialStateApplied = true;
        }
        for (TileEntityCapturePoint point : points) {
            this.updatePoint(point);
        }
        ++this.ticketDrainTimer;
        if (this.ticketDrainTimer >= this.ticketDrainInterval) {
            this.ticketDrainTimer = 0;
            this.drainTickets();
        }
    }

    private void applyInitialCaptureState(List<TileEntityCapturePoint> points) {
        for (TileEntityCapturePoint point : points) {
            point.setCaptureState(0, 0, 0.0f, false);
        }
        if (!this.preCaptureEndPoints || points.size() < 2 || GameTypeConquest.teamsManager.currentRound == null || GameTypeConquest.teamsManager.currentRound.teams == null || GameTypeConquest.teamsManager.currentRound.teams.length < 2) {
            return;
        }
        int teamAID = GameTypeConquest.teamsManager.currentRound.getTeamID(GameTypeConquest.teamsManager.currentRound.teams[0]);
        int teamBID = GameTypeConquest.teamsManager.currentRound.getTeamID(GameTypeConquest.teamsManager.currentRound.teams[1]);
        points.get(0).setCaptureState(teamAID, 0, 1.0f, false);
        points.get(points.size() - 1).setCaptureState(teamBID, 0, 1.0f, false);
    }

    private void updatePoint(TileEntityCapturePoint point) {
        CapturePointController.CaptureScan scan = CapturePointController.scan(point, GameTypeConquest.teamsManager.currentRound);
        int ownerID = point.getOwnerTeamID();
        int captureTeamID = point.getCapturingTeamID();
        float progress = point.getCaptureProgress();
        int teamAID = GameTypeConquest.teamsManager.currentRound.getTeamID(GameTypeConquest.teamsManager.currentRound.teams[0]);
        int teamBID = GameTypeConquest.teamsManager.currentRound.getTeamID(GameTypeConquest.teamsManager.currentRound.teams[1]);
        int teamACount = scan.getTeamCount(teamAID);
        int teamBCount = scan.getTeamCount(teamBID);
        int netPressure = teamACount - teamBCount;
        if (scan.isEmpty()) {
            this.decayPoint(point, ownerID, captureTeamID, progress);
            return;
        }
        if (netPressure == 0) {
            point.setCaptureState(ownerID, captureTeamID, progress, scan.isContested());
            return;
        }
        int activeTeamID = netPressure > 0 ? teamAID : teamBID;
        int playersAdvantage = Math.abs(netPressure);
        float delta = (float)playersAdvantage / (float)Math.max(1, this.captureTicks);
        if (ownerID == activeTeamID) {
            if (progress < 1.0f && (progress += delta) >= 1.0f) {
                progress = 1.0f;
                captureTeamID = 0;
            }
            point.setCaptureState(ownerID, progress >= 1.0f ? 0 : activeTeamID, progress, scan.isContested());
            return;
        }
        if (ownerID == 0) {
            if (captureTeamID != 0 && captureTeamID != activeTeamID && progress > 0.0f) {
                if ((progress -= delta) <= 0.0f) {
                    progress = 0.0f;
                    captureTeamID = activeTeamID;
                }
            } else {
                captureTeamID = activeTeamID;
                if ((progress += delta) >= 1.0f) {
                    progress = 1.0f;
                    ownerID = activeTeamID;
                    captureTeamID = 0;
                    GameTypeConquest.awardCapturePointExp(scan, ownerID);
                    this.announceCapture(point, ownerID);
                }
            }
        } else {
            progress -= delta;
            captureTeamID = activeTeamID;
            if (progress <= 0.0f) {
                progress = 0.0f;
                ownerID = 0;
                this.announceNeutralized(point);
            }
        }
        point.setCaptureState(ownerID, captureTeamID, progress, scan.isContested());
    }

    private void decayPoint(TileEntityCapturePoint point, int ownerID, int captureTeamID, float progress) {
        if (captureTeamID == 0) {
            point.setCaptureState(ownerID, 0, progress, false);
            return;
        }
        float delta = 1.0f / (float)Math.max(1, this.captureTicks);
        if (ownerID == 0) {
            if ((progress -= delta) <= 0.0f) {
                progress = 0.0f;
                captureTeamID = 0;
            }
        } else if ((progress += delta) >= 1.0f) {
            progress = 1.0f;
            captureTeamID = 0;
        }
        point.setCaptureState(ownerID, captureTeamID, progress, false);
    }

    private void drainTickets() {
        Team teamA = GameTypeConquest.teamsManager.currentRound.teams[0];
        Team teamB = GameTypeConquest.teamsManager.currentRound.teams[1];
        int teamAID = GameTypeConquest.teamsManager.currentRound.getTeamID(teamA);
        int teamBID = GameTypeConquest.teamsManager.currentRound.getTeamID(teamB);
        int teamAPoints = 0;
        int teamBPoints = 0;
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            if (point.getOwnerTeamID() == teamAID && point.getCaptureProgress() >= 1.0f) {
                ++teamAPoints;
                continue;
            }
            if (point.getOwnerTeamID() != teamBID || !(point.getCaptureProgress() >= 1.0f)) continue;
            ++teamBPoints;
        }
        if (teamAPoints > teamBPoints) {
            teamA.score += teamAPoints - teamBPoints;
        } else if (teamBPoints > teamAPoints) {
            teamB.score += teamBPoints - teamAPoints;
        }
    }

    private List<TileEntityCapturePoint> getCapturePoints() {
        ArrayList<TileEntityCapturePoint> points = new ArrayList<TileEntityCapturePoint>();
        if (GameTypeConquest.teamsManager.currentRound == null || GameTypeConquest.teamsManager.currentRound.map == null) {
            return points;
        }
        for (ITeamBase base : GameTypeConquest.teamsManager.currentRound.map.bases) {
            if (!(base instanceof TileEntityCapturePoint) || base.getMap() != GameTypeConquest.teamsManager.currentRound.map) continue;
            points.add((TileEntityCapturePoint)base);
        }
        Collections.sort(points, new Comparator<TileEntityCapturePoint>(){

            @Override
            public int compare(TileEntityCapturePoint first, TileEntityCapturePoint second) {
                int symbolCompare = Character.valueOf(first.getSymbol()).compareTo(Character.valueOf(second.getSymbol()));
                return symbolCompare != 0 ? symbolCompare : first.getBaseID() - second.getBaseID();
            }
        });
        return points;
    }

    @Override
    public TeamsHudSnapshot createHudSnapshot(TeamsRound currentRound, EntityPlayerMP viewer) {
        if (currentRound == null || currentRound.teams == null || currentRound.teams.length < 2) {
            return TeamsHudSnapshot.EMPTY;
        }
        ArrayList<TeamObjectiveSnapshot> objectives = new ArrayList<TeamObjectiveSnapshot>();
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            objectives.add(point.createObjectiveSnapshot());
        }
        return new TeamsHudSnapshot("CON", currentRound.getTeamID(currentRound.teams[0]), currentRound.getTeamID(currentRound.teams[1]), true, this.deployDelaySeconds, currentRound.map.deployImage, currentRound.map.deployImageMinU, currentRound.map.deployImageMinV, currentRound.map.deployImageMaxU, currentRound.map.deployImageMaxV, currentRound.map.getDeployLayoutEntries(), objectives);
    }

    private void announceCapture(TileEntityCapturePoint point, int ownerID) {
        Team team = GameTypeConquest.teamsManager.currentRound.getTeam(ownerID);
        if (team != null) {
            TeamsManager.messageAll("\u00a7" + team.textColour + team.name + "\u00a7f captured \u00a7e[" + point.getSymbol() + "] " + point.getName());
            this.playCaptureSound(point, "CapturePoint_Taken");
        }
    }

    private void announceNeutralized(TileEntityCapturePoint point) {
        TeamsManager.messageAll("\u00a7e[" + point.getSymbol() + "] " + point.getName() + "\u00a7f has been neutralized");
        this.playCaptureSound(point, "CapturePoint_Lost");
    }

    private void playCaptureSound(TileEntityCapturePoint point, String sound) {
        if (point.getWorld() == null) {
            return;
        }
        PacketPlaySound.sendSoundPacket(point.getPosX(), point.getPosY(), point.getPosZ(), 64.0, point.getWorld().field_73011_w.field_76574_g, sound, false);
    }

    @Override
    public void roundEnd() {
        this.removeVehicles();
    }

    @Override
    public void roundCleanup() {
        this.initialStateApplied = false;
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            point.setCaptureState(0, 0, 0.0f, false);
        }
    }

    @Override
    public boolean teamHasWon(Team team) {
        return GameTypeConquest.teamsManager.currentRound != null && team != null && team.score >= GameTypeConquest.teamsManager.currentRound.scoreLimit;
    }

    @Override
    public Vec3 getSpawnPoint(EntityPlayerMP player) {
        if (GameTypeConquest.teamsManager.currentRound == null) {
            return null;
        }
        PlayerData data = GameTypeConquest.getPlayerData(player);
        if (data == null || data.newTeam == null) {
            return null;
        }
        int teamID = GameTypeConquest.teamsManager.currentRound.getTeamID(data.newTeam);
        Integer selectedBaseID = this.preferredSpawnBaseIDs.get(player.func_70005_c_());
        if (selectedBaseID != null && selectedBaseID > 0) {
            Vec3 selectedSpawn = this.getCapturePointSpawn(selectedBaseID, teamID);
            if (selectedSpawn != null) {
                return selectedSpawn;
            }
            this.preferredSpawnBaseIDs.put(player.func_70005_c_(), 0);
        }
        return this.getHeadquartersSpawn(teamID);
    }

    public void setPreferredSpawn(EntityPlayerMP player, int baseID) {
        if (player == null) {
            return;
        }
        this.preferredSpawnBaseIDs.put(player.func_70005_c_(), baseID);
    }

    private Vec3 getCapturePointSpawn(int baseID, int teamID) {
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            if (point.getBaseID() != baseID || point.getOwnerTeamID() != teamID) continue;
            ArrayList<ITeamObject> validSpawnPoints = new ArrayList<ITeamObject>();
            ArrayList<ITeamObject> objects = new ArrayList<ITeamObject>(point.getObjects());
            for (ITeamObject object : objects) {
                if (!object.isSpawnPoint()) continue;
                validSpawnPoints.add(object);
            }
            return this.getRandomSpawn(validSpawnPoints);
        }
        return null;
    }

    private Vec3 getHeadquartersSpawn(int teamID) {
        ArrayList<ITeamObject> validSpawnPoints = new ArrayList<ITeamObject>();
        ArrayList<ITeamBase> bases = GameTypeConquest.teamsManager.currentRound.map.getBasesPerTeam(teamID);
        for (ITeamBase base : bases) {
            if (base.getMap() != GameTypeConquest.teamsManager.currentRound.map || base instanceof TileEntityCapturePoint) continue;
            ArrayList<ITeamObject> objects = new ArrayList<ITeamObject>(base.getObjects());
            for (ITeamObject object : objects) {
                if (!object.isSpawnPoint()) continue;
                validSpawnPoints.add(object);
            }
        }
        return this.getRandomSpawn(validSpawnPoints);
    }

    private Vec3 getRandomSpawn(List<ITeamObject> validSpawnPoints) {
        if (validSpawnPoints.size() > 0) {
            ITeamObject spawnPoint = validSpawnPoints.get(rand.nextInt(validSpawnPoints.size()));
            return Vec3.func_72443_a((double)spawnPoint.getPosX(), (double)spawnPoint.getPosY(), (double)spawnPoint.getPosZ());
        }
        return null;
    }

    @Override
    public boolean playerCanAttack(EntityPlayerMP attacker, Team attackerTeam, EntityPlayerMP victim, Team victimTeam) {
        return attackerTeam != victimTeam || this.friendlyFire;
    }

    @Override
    public void playerKilled(EntityPlayerMP player, DamageSource source) {
        EntityPlayerMP attacker = GameTypeConquest.getPlayerFromDamageSource(source);
        if (attacker != null && attacker != player && GameTypeConquest.getPlayerData(attacker) != null && GameTypeConquest.getPlayerData(player) != null && GameTypeConquest.getPlayerData((EntityPlayerMP)attacker).team != GameTypeConquest.getPlayerData((EntityPlayerMP)player).team) {
            ++GameTypeConquest.getPlayerData((EntityPlayerMP)attacker).kills;
            if (GameTypeConquest.getPlayerData((EntityPlayerMP)attacker).team != null) {
                GameTypeConquest.getPlayerData((EntityPlayerMP)attacker).team.score += this.killTicketValue;
            }
            ++GameTypeConquest.getPlayerInfo((EntityPlayerMP)attacker).kills;
            GameTypeConquest.getPlayerInfo(attacker).addExp(250 - GameTypeConquest.getPlayerInfo((EntityPlayerMP)player).rank * 2);
            GameTypeConquest.getPlayerInfo(attacker).updateLongestKill(attacker.func_70032_d((Entity)player));
            GameTypeConquest.getPlayerInfo(attacker).savePlayerStats();
        }
        if (GameTypeConquest.getPlayerData(player) != null) {
            ++GameTypeConquest.getPlayerData((EntityPlayerMP)player).deaths;
        }
        ++GameTypeConquest.getPlayerInfo((EntityPlayerMP)player).deaths;
        GameTypeConquest.getPlayerInfo(player).savePlayerStats();
    }

    @Override
    public boolean setVariable(String variable, String value) {
        if (variable.equalsIgnoreCase("friendlyfire")) {
            this.friendlyFire = Boolean.parseBoolean(value);
            return true;
        }
        if (variable.equalsIgnoreCase("autobalance")) {
            this.autoBalance = Boolean.parseBoolean(value);
            return true;
        }
        if (variable.equalsIgnoreCase("captureticks")) {
            this.captureTicks = Integer.parseInt(value);
            return true;
        }
        if (variable.equalsIgnoreCase("ticketdraininterval")) {
            this.ticketDrainInterval = Integer.parseInt(value);
            return true;
        }
        if (variable.equalsIgnoreCase("killticketvalue")) {
            this.killTicketValue = Integer.parseInt(value);
            return true;
        }
        if (variable.equalsIgnoreCase("deploydelay")) {
            this.deployDelaySeconds = Math.max(0, Integer.parseInt(value));
            return true;
        }
        if (variable.equalsIgnoreCase("precaptureendpoints") || variable.equalsIgnoreCase("startwithendpointscaptured")) {
            this.preCaptureEndPoints = Boolean.parseBoolean(value);
            return true;
        }
        return false;
    }

    @Override
    public void readFromNBT(NBTTagCompound tags) {
        this.friendlyFire = tags.func_74767_n("CONFriendlyFire");
        this.autoBalance = tags.func_74764_b("CONAutoBalance") ? tags.func_74767_n("CONAutoBalance") : true;
        this.captureTicks = tags.func_74764_b("CONCaptureTicks") ? tags.func_74762_e("CONCaptureTicks") : 500;
        this.ticketDrainInterval = tags.func_74764_b("CONTicketDrainInterval") ? tags.func_74762_e("CONTicketDrainInterval") : 20;
        this.killTicketValue = tags.func_74764_b("CONKillTicketValue") ? tags.func_74762_e("CONKillTicketValue") : 5;
        this.deployDelaySeconds = tags.func_74764_b("CONDeployDelaySeconds") ? Math.max(0, tags.func_74762_e("CONDeployDelaySeconds")) : 5;
        this.preCaptureEndPoints = tags.func_74764_b("CONPreCaptureEndPoints") && tags.func_74767_n("CONPreCaptureEndPoints");
    }

    @Override
    public void saveToNBT(NBTTagCompound tags) {
        tags.func_74757_a("CONFriendlyFire", this.friendlyFire);
        tags.func_74757_a("CONAutoBalance", this.autoBalance);
        tags.func_74768_a("CONCaptureTicks", this.captureTicks);
        tags.func_74768_a("CONTicketDrainInterval", this.ticketDrainInterval);
        tags.func_74768_a("CONKillTicketValue", this.killTicketValue);
        tags.func_74768_a("CONDeployDelaySeconds", this.deployDelaySeconds);
        tags.func_74757_a("CONPreCaptureEndPoints", this.preCaptureEndPoints);
    }

    @Override
    public boolean shouldAutobalance() {
        return this.autoBalance;
    }

    @Override
    public boolean getFriendlyFire() {
        return this.friendlyFire;
    }
}

