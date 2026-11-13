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
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.Vec3;

public class GameTypeDomination
extends GameType {
    public boolean friendlyFire = false;
    public boolean autoBalance = true;
    public int captureTicks = 400;
    public int ticketDrainInterval = 20;
    public int killTicketValue = 5;
    private int ticketDrainTimer;

    public GameTypeDomination() {
        super("Domination", "DOM", 2, true);
    }

    @Override
    public GameType.GametypeType getGametypeType() {
        return GameType.GametypeType.DOMINATION;
    }

    @Override
    public void roundStart() {
        this.ticketDrainTimer = 0;
        if (GameTypeDomination.teamsManager.currentRound != null && GameTypeDomination.teamsManager.currentRound.teams != null) {
            for (Team team : GameTypeDomination.teamsManager.currentRound.teams) {
                if (team == null) continue;
                team.score = 0;
            }
        }
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            point.setCaptureState(0, 0, 0.0f, false);
        }
    }

    @Override
    public void tick() {
        if (GameTypeDomination.teamsManager.currentRound == null || GameTypeDomination.teamsManager.currentRound.teams == null || GameTypeDomination.teamsManager.currentRound.teams.length < 2 || GameTypeDomination.teamsManager.roundTimeLeft <= 0) {
            return;
        }
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            this.updatePoint(point);
        }
        ++this.ticketDrainTimer;
        if (this.ticketDrainTimer >= this.ticketDrainInterval) {
            this.ticketDrainTimer = 0;
            this.drainTickets();
        }
    }

    private void updatePoint(TileEntityCapturePoint point) {
        CapturePointController.CaptureScan scan = CapturePointController.scan(point, GameTypeDomination.teamsManager.currentRound);
        int ownerID = point.getOwnerTeamID();
        int captureTeamID = point.getCapturingTeamID();
        float progress = point.getCaptureProgress();
        if (scan.isContested()) {
            point.setCaptureState(ownerID, captureTeamID, progress, true);
            return;
        }
        int activeTeamID = scan.getOnlyTeamID();
        if (activeTeamID == 0) {
            this.decayPoint(point, ownerID, captureTeamID, progress);
            return;
        }
        if (ownerID == activeTeamID) {
            if (progress < 1.0f && (progress += (float)Math.max(1, scan.getTeamCount(activeTeamID)) / (float)Math.max(1, this.captureTicks)) >= 1.0f) {
                progress = 1.0f;
            }
            point.setCaptureState(ownerID, progress >= 1.0f ? 0 : captureTeamID, progress, false);
            return;
        }
        int playersOnPoint = Math.max(1, scan.getTeamCount(activeTeamID));
        float delta = (float)playersOnPoint / (float)Math.max(1, this.captureTicks);
        if (ownerID == 0) {
            if ((progress += delta) >= 1.0f) {
                progress = 1.0f;
                ownerID = activeTeamID;
                captureTeamID = 0;
                GameTypeDomination.awardCapturePointExp(scan, ownerID);
                this.announceCapture(point, ownerID);
            } else {
                captureTeamID = activeTeamID;
            }
        } else if (ownerID != activeTeamID) {
            progress -= delta;
            captureTeamID = activeTeamID;
            if (progress <= 0.0f) {
                progress = 0.0f;
                ownerID = 0;
                this.announceNeutralized(point);
            }
        }
        point.setCaptureState(ownerID, captureTeamID, progress, false);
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
        Team teamA = GameTypeDomination.teamsManager.currentRound.teams[0];
        Team teamB = GameTypeDomination.teamsManager.currentRound.teams[1];
        int teamAID = GameTypeDomination.teamsManager.currentRound.getTeamID(teamA);
        int teamBID = GameTypeDomination.teamsManager.currentRound.getTeamID(teamB);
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
        if (GameTypeDomination.teamsManager.currentRound == null || GameTypeDomination.teamsManager.currentRound.map == null) {
            return points;
        }
        for (ITeamBase base : GameTypeDomination.teamsManager.currentRound.map.bases) {
            if (!(base instanceof TileEntityCapturePoint) || base.getMap() != GameTypeDomination.teamsManager.currentRound.map) continue;
            points.add((TileEntityCapturePoint)base);
        }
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
        return new TeamsHudSnapshot("DOM", currentRound.getTeamID(currentRound.teams[0]), currentRound.getTeamID(currentRound.teams[1]), true, objectives);
    }

    private void announceCapture(TileEntityCapturePoint point, int ownerID) {
        Team team = GameTypeDomination.teamsManager.currentRound.getTeam(ownerID);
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
        for (TileEntityCapturePoint point : this.getCapturePoints()) {
            point.setCaptureState(0, 0, 0.0f, false);
        }
    }

    @Override
    public boolean teamHasWon(Team team) {
        return GameTypeDomination.teamsManager.currentRound != null && team != null && team.score >= GameTypeDomination.teamsManager.currentRound.scoreLimit;
    }

    @Override
    public Vec3 getSpawnPoint(EntityPlayerMP player) {
        if (GameTypeDomination.teamsManager.currentRound == null) {
            return null;
        }
        PlayerData data = GameTypeDomination.getPlayerData(player);
        if (data == null || data.newTeam == null) {
            return null;
        }
        ArrayList<ITeamObject> validSpawnPoints = new ArrayList<ITeamObject>();
        ArrayList<ITeamBase> bases = GameTypeDomination.teamsManager.currentRound.map.getBasesPerTeam(GameTypeDomination.teamsManager.currentRound.getTeamID(data.newTeam));
        for (ITeamBase base : bases) {
            if (base.getMap() != GameTypeDomination.teamsManager.currentRound.map) continue;
            for (ITeamObject object : base.getObjects()) {
                if (!object.isSpawnPoint()) continue;
                validSpawnPoints.add(object);
            }
        }
        if (validSpawnPoints.size() > 0) {
            ITeamObject spawnPoint = (ITeamObject)validSpawnPoints.get(rand.nextInt(validSpawnPoints.size()));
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
        EntityPlayerMP attacker = GameTypeDomination.getPlayerFromDamageSource(source);
        if (attacker != null && attacker != player && GameTypeDomination.getPlayerData(attacker) != null && GameTypeDomination.getPlayerData(player) != null && GameTypeDomination.getPlayerData((EntityPlayerMP)attacker).team != GameTypeDomination.getPlayerData((EntityPlayerMP)player).team) {
            ++GameTypeDomination.getPlayerData((EntityPlayerMP)attacker).kills;
            if (GameTypeDomination.getPlayerData((EntityPlayerMP)attacker).team != null) {
                GameTypeDomination.getPlayerData((EntityPlayerMP)attacker).team.score += this.killTicketValue;
            }
            ++GameTypeDomination.getPlayerInfo((EntityPlayerMP)attacker).kills;
            GameTypeDomination.getPlayerInfo(attacker).addExp(250 - GameTypeDomination.getPlayerInfo((EntityPlayerMP)player).rank * 2);
            GameTypeDomination.getPlayerInfo(attacker).updateLongestKill(attacker.func_70032_d((Entity)player));
            GameTypeDomination.getPlayerInfo(attacker).savePlayerStats();
        }
        if (GameTypeDomination.getPlayerData(player) != null) {
            ++GameTypeDomination.getPlayerData((EntityPlayerMP)player).deaths;
        }
        ++GameTypeDomination.getPlayerInfo((EntityPlayerMP)player).deaths;
        GameTypeDomination.getPlayerInfo(player).savePlayerStats();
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
        return false;
    }

    @Override
    public void readFromNBT(NBTTagCompound tags) {
        this.friendlyFire = tags.func_74767_n("DOMFriendlyFire");
        this.autoBalance = tags.func_74764_b("DOMAutoBalance") ? tags.func_74767_n("DOMAutoBalance") : true;
        this.captureTicks = tags.func_74764_b("DOMCaptureTicks") ? tags.func_74762_e("DOMCaptureTicks") : 400;
        this.ticketDrainInterval = tags.func_74764_b("DOMTicketDrainInterval") ? tags.func_74762_e("DOMTicketDrainInterval") : 20;
        this.killTicketValue = tags.func_74764_b("DOMKillTicketValue") ? tags.func_74762_e("DOMKillTicketValue") : 5;
    }

    @Override
    public void saveToNBT(NBTTagCompound tags) {
        tags.func_74757_a("DOMFriendlyFire", this.friendlyFire);
        tags.func_74757_a("DOMAutoBalance", this.autoBalance);
        tags.func_74768_a("DOMCaptureTicks", this.captureTicks);
        tags.func_74768_a("DOMTicketDrainInterval", this.ticketDrainInterval);
        tags.func_74768_a("DOMKillTicketValue", this.killTicketValue);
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

