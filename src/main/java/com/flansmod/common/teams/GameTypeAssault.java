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

public class GameTypeAssault
extends GameType {
    public boolean friendlyFire = false;
    public boolean autoBalance = true;
    public int captureTicks = 500;
    public int reinforcementRefill = 25;
    public int stageTimeMinutes = 12;
    public int baseDefenderDeployDelaySeconds = 5;
    public int defenderDeployDelayPerLostObjectiveSeconds = 2;
    private int activeObjectiveIndex;
    private boolean attackersWon;
    private boolean initialStateApplied;
    private final Map<String, Integer> preferredSpawnBaseIDs = new HashMap<String, Integer>();

    public GameTypeAssault() {
        super("Assault", "ASLT", 2, true);
    }

    @Override
    public GameType.GametypeType getGametypeType() {
        return GameType.GametypeType.ASSAULT;
    }

    @Override
    public void roundStart() {
        this.activeObjectiveIndex = 0;
        this.attackersWon = false;
        this.initialStateApplied = false;
        this.preferredSpawnBaseIDs.clear();
        if (GameTypeAssault.teamsManager.currentRound != null && GameTypeAssault.teamsManager.currentRound.teams != null && GameTypeAssault.teamsManager.currentRound.teams.length >= 2) {
            for (Team team : GameTypeAssault.teamsManager.currentRound.teams) {
                if (team == null) continue;
                team.score = 0;
            }
            int defenderID = this.getDefenderTeamID();
            for (TileEntityCapturePoint point : this.getCapturePoints()) {
                point.setCaptureState(defenderID, 0, 1.0f, false);
            }
        }
    }

    @Override
    public void tick() {
        if (GameTypeAssault.teamsManager.currentRound == null || GameTypeAssault.teamsManager.currentRound.teams == null || GameTypeAssault.teamsManager.currentRound.teams.length < 2 || GameTypeAssault.teamsManager.roundTimeLeft <= 0) {
            return;
        }
        List<TileEntityCapturePoint> points = this.getCapturePoints();
        if (!this.initialStateApplied) {
            int defenderID = this.getDefenderTeamID();
            for (TileEntityCapturePoint point : points) {
                point.setCaptureState(defenderID, 0, 1.0f, false);
            }
            this.initialStateApplied = true;
        }
        this.updateActiveObjectiveIndex(points);
        for (int i = 0; i < points.size(); ++i) {
            TileEntityCapturePoint point = points.get(i);
            if (i == this.activeObjectiveIndex) {
                this.updateActivePoint(point);
                continue;
            }
            if (i < this.activeObjectiveIndex) {
                point.setCaptureState(this.getAttackerTeamID(), 0, 1.0f, false);
                continue;
            }
            point.setCaptureState(this.getDefenderTeamID(), 0, 1.0f, false);
        }
    }

    private void updateActivePoint(TileEntityCapturePoint point) {
        CapturePointController.CaptureScan scan = CapturePointController.scan(point, GameTypeAssault.teamsManager.currentRound);
        int ownerID = point.getOwnerTeamID();
        int captureTeamID = point.getCapturingTeamID();
        float progress = point.getCaptureProgress();
        int attackerID = this.getAttackerTeamID();
        int defenderID = this.getDefenderTeamID();
        int attackerCount = scan.getTeamCount(attackerID);
        int defenderCount = scan.getTeamCount(defenderID);
        int netPressure = attackerCount - defenderCount;
        if (scan.isEmpty()) {
            this.decayPoint(point, ownerID, captureTeamID, progress);
            return;
        }
        if (netPressure == 0) {
            point.setCaptureState(ownerID, captureTeamID, progress, scan.isContested());
            return;
        }
        int activeTeamID = netPressure > 0 ? attackerID : defenderID;
        int playersAdvantage = Math.abs(netPressure);
        float delta = (float)playersAdvantage / (float)Math.max(1, this.captureTicks);
        if (activeTeamID == defenderID && ownerID == defenderID) {
            point.setCaptureState(ownerID, 0, 1.0f, scan.isContested());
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
                    GameTypeAssault.awardCapturePointExp(scan, ownerID);
                    if (activeTeamID == attackerID) {
                        this.attackersCaptured(point);
                    } else {
                        this.defendersRecaptured(point);
                    }
                }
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

    private void attackersCaptured(TileEntityCapturePoint point) {
        Team attackers = GameTypeAssault.teamsManager.currentRound.teams[1];
        if (attackers != null) {
            TeamsManager.messageAll("\u00a7" + attackers.textColour + attackers.name + "\u00a7f captured \u00a7e[" + point.getSymbol() + "] " + point.getName() + "\u00a7f and received fresh reinforcements!");
        }
        this.playCaptureSound(point, "CapturePoint_Taken");
        this.refillAttackers();
        GameTypeAssault.teamsManager.roundTimeLeft = Math.max(20, this.stageTimeMinutes * 60 * 20);
        ++this.activeObjectiveIndex;
        if (this.activeObjectiveIndex >= this.getCapturePoints().size()) {
            this.attackersWon = true;
        }
    }

    private void defendersRecaptured(TileEntityCapturePoint point) {
        Team defenders = GameTypeAssault.teamsManager.currentRound.teams[0];
        if (defenders != null) {
            TeamsManager.messageAll("\u00a7" + defenders.textColour + defenders.name + "\u00a7f recaptured \u00a7e[" + point.getSymbol() + "] " + point.getName());
        }
        this.playCaptureSound(point, "CapturePoint_Taken");
    }

    private void announceNeutralized(TileEntityCapturePoint point) {
        TeamsManager.messageAll("\u00a7e[" + point.getSymbol() + "] " + point.getName() + "\u00a7f has been neutralized");
        this.playCaptureSound(point, "CapturePoint_Lost");
    }

    private void refillAttackers() {
        if (GameTypeAssault.teamsManager.currentRound == null || GameTypeAssault.teamsManager.currentRound.teams == null || GameTypeAssault.teamsManager.currentRound.teams.length < 2) {
            return;
        }
        Team attackers = GameTypeAssault.teamsManager.currentRound.teams[1];
        if (attackers != null) {
            attackers.score = Math.max(0, attackers.score - this.reinforcementRefill);
        }
    }

    private void playCaptureSound(TileEntityCapturePoint point, String sound) {
        if (point.getWorld() == null) {
            return;
        }
        PacketPlaySound.sendSoundPacket(point.getPosX(), point.getPosY(), point.getPosZ(), 64.0, point.getWorld().field_73011_w.field_76574_g, sound, false);
    }

    private void updateActiveObjectiveIndex(List<TileEntityCapturePoint> points) {
        int attackerID = this.getAttackerTeamID();
        this.activeObjectiveIndex = 0;
        while (this.activeObjectiveIndex < points.size() && points.get(this.activeObjectiveIndex).getOwnerTeamID() == attackerID && points.get(this.activeObjectiveIndex).getCaptureProgress() >= 1.0f) {
            ++this.activeObjectiveIndex;
        }
        if (this.activeObjectiveIndex >= points.size()) {
            this.attackersWon = true;
        }
    }

    private List<TileEntityCapturePoint> getCapturePoints() {
        ArrayList<TileEntityCapturePoint> points = new ArrayList<TileEntityCapturePoint>();
        if (GameTypeAssault.teamsManager.currentRound == null || GameTypeAssault.teamsManager.currentRound.map == null) {
            return points;
        }
        for (ITeamBase base : GameTypeAssault.teamsManager.currentRound.map.bases) {
            if (!(base instanceof TileEntityCapturePoint) || base.getMap() != GameTypeAssault.teamsManager.currentRound.map) continue;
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
        List<TileEntityCapturePoint> points = this.getCapturePoints();
        this.updateActiveObjectiveIndex(points);
        ArrayList<TeamObjectiveSnapshot> objectives = new ArrayList<TeamObjectiveSnapshot>();
        for (TileEntityCapturePoint point : points) {
            objectives.add(point.createObjectiveSnapshot());
        }
        int defenderDelay = this.baseDefenderDeployDelaySeconds + Math.max(0, this.activeObjectiveIndex) * this.defenderDeployDelayPerLostObjectiveSeconds;
        return new TeamsHudSnapshot("ASLT", currentRound.getTeamID(currentRound.teams[1]), currentRound.getTeamID(currentRound.teams[0]), true, defenderDelay, currentRound.map.deployImage, currentRound.map.deployImageMinU, currentRound.map.deployImageMinV, currentRound.map.deployImageMaxU, currentRound.map.deployImageMaxV, currentRound.map.getDeployLayoutEntries(), objectives);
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
        this.preferredSpawnBaseIDs.clear();
    }

    @Override
    public boolean teamHasWon(Team team) {
        if (GameTypeAssault.teamsManager.currentRound == null || team == null || GameTypeAssault.teamsManager.currentRound.teams == null || GameTypeAssault.teamsManager.currentRound.teams.length < 2) {
            return false;
        }
        if (team == GameTypeAssault.teamsManager.currentRound.teams[1]) {
            return this.attackersWon;
        }
        return !this.attackersWon && team == GameTypeAssault.teamsManager.currentRound.teams[0] && (GameTypeAssault.teamsManager.roundTimeLeft <= 0 || GameTypeAssault.teamsManager.currentRound.teams[1].score >= GameTypeAssault.teamsManager.currentRound.scoreLimit);
    }

    @Override
    public Vec3 getSpawnPoint(EntityPlayerMP player) {
        if (GameTypeAssault.teamsManager.currentRound == null) {
            return null;
        }
        PlayerData data = GameTypeAssault.getPlayerData(player);
        if (data == null || data.newTeam == null) {
            return null;
        }
        int teamID = GameTypeAssault.teamsManager.currentRound.getTeamID(data.newTeam);
        Integer selected = this.preferredSpawnBaseIDs.get(player.func_70005_c_());
        if (teamID == this.getDefenderTeamID()) {
            Vec3 spawn = selected != null && selected == 0 ? null : this.getDefenderFrontlineSpawn();
            return spawn == null ? this.getHeadquartersSpawn(teamID) : spawn;
        }
        if (teamID == this.getAttackerTeamID()) {
            Vec3 spawn = selected != null && selected == 0 ? null : this.getAttackerFrontlineSpawn();
            return spawn == null ? this.getHeadquartersSpawn(teamID) : spawn;
        }
        return null;
    }

    public void setPreferredSpawn(EntityPlayerMP player, int baseID) {
        if (player != null) {
            this.preferredSpawnBaseIDs.put(player.func_70005_c_(), baseID);
        }
    }

    private Vec3 getDefenderFrontlineSpawn() {
        List<TileEntityCapturePoint> points = this.getCapturePoints();
        int defenderID = this.getDefenderTeamID();
        for (int i = Math.max(0, this.activeObjectiveIndex); i < points.size(); ++i) {
            if (points.get(i).getOwnerTeamID() != defenderID) continue;
            return this.getCapturePointSpawn(points.get(i), false);
        }
        return this.getHeadquartersSpawn(defenderID);
    }

    private Vec3 getAttackerFrontlineSpawn() {
        List<TileEntityCapturePoint> points = this.getCapturePoints();
        int attackerID = this.getAttackerTeamID();
        for (int i = Math.min(this.activeObjectiveIndex - 1, points.size() - 1); i >= 0; --i) {
            if (points.get(i).getOwnerTeamID() != attackerID) continue;
            return this.getCapturePointSpawn(points.get(i), false);
        }
        return this.getHeadquartersSpawn(attackerID);
    }

    private Vec3 getCapturePointSpawn(TileEntityCapturePoint point, boolean requireSpawnPoint) {
        ArrayList<ITeamObject> validSpawnPoints = new ArrayList<ITeamObject>();
        ArrayList<ITeamObject> objects = new ArrayList<ITeamObject>(point.getObjects());
        for (ITeamObject object : objects) {
            if (!object.isSpawnPoint()) continue;
            validSpawnPoints.add(object);
        }
        if (validSpawnPoints.isEmpty() && requireSpawnPoint) {
            return null;
        }
        return this.getRandomSpawn(validSpawnPoints);
    }

    private Vec3 getHeadquartersSpawn(int teamID) {
        ArrayList<ITeamObject> validSpawnPoints = new ArrayList<ITeamObject>();
        ArrayList<ITeamBase> bases = GameTypeAssault.teamsManager.currentRound.map.getBasesPerTeam(teamID);
        for (ITeamBase base : bases) {
            if (base.getMap() != GameTypeAssault.teamsManager.currentRound.map || base instanceof TileEntityCapturePoint) continue;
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

    private int getDefenderTeamID() {
        return GameTypeAssault.teamsManager.currentRound.getTeamID(GameTypeAssault.teamsManager.currentRound.teams[0]);
    }

    private int getAttackerTeamID() {
        return GameTypeAssault.teamsManager.currentRound.getTeamID(GameTypeAssault.teamsManager.currentRound.teams[1]);
    }

    @Override
    public boolean playerCanAttack(EntityPlayerMP attacker, Team attackerTeam, EntityPlayerMP victim, Team victimTeam) {
        return attackerTeam != victimTeam || this.friendlyFire;
    }

    @Override
    public void playerKilled(EntityPlayerMP player, DamageSource source) {
        PlayerData victimData = GameTypeAssault.getPlayerData(player);
        EntityPlayerMP attacker = GameTypeAssault.getPlayerFromDamageSource(source);
        if (attacker != null && attacker != player && GameTypeAssault.getPlayerData(attacker) != null && victimData != null && GameTypeAssault.getPlayerData((EntityPlayerMP)attacker).team != victimData.team) {
            ++GameTypeAssault.getPlayerData((EntityPlayerMP)attacker).kills;
            ++GameTypeAssault.getPlayerInfo((EntityPlayerMP)attacker).kills;
            GameTypeAssault.getPlayerInfo(attacker).addExp(250 - GameTypeAssault.getPlayerInfo((EntityPlayerMP)player).rank * 2);
            GameTypeAssault.getPlayerInfo(attacker).updateLongestKill(attacker.func_70032_d((Entity)player));
            GameTypeAssault.getPlayerInfo(attacker).savePlayerStats();
        }
        if (victimData != null) {
            ++victimData.deaths;
            if (victimData.team == GameTypeAssault.teamsManager.currentRound.teams[1]) {
                ++victimData.team.score;
            }
        }
        ++GameTypeAssault.getPlayerInfo((EntityPlayerMP)player).deaths;
        GameTypeAssault.getPlayerInfo(player).savePlayerStats();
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
        if (variable.equalsIgnoreCase("reinforcements")) {
            this.reinforcementRefill = Math.max(1, Integer.parseInt(value));
            return true;
        }
        if (variable.equalsIgnoreCase("stagetime")) {
            this.stageTimeMinutes = Math.max(1, Integer.parseInt(value));
            return true;
        }
        if (variable.equalsIgnoreCase("defenderdeploydelay")) {
            this.baseDefenderDeployDelaySeconds = Math.max(0, Integer.parseInt(value));
            return true;
        }
        if (variable.equalsIgnoreCase("defenderdeploydelayperobjective")) {
            this.defenderDeployDelayPerLostObjectiveSeconds = Math.max(0, Integer.parseInt(value));
            return true;
        }
        return false;
    }

    @Override
    public void readFromNBT(NBTTagCompound tags) {
        this.friendlyFire = tags.func_74767_n("ASLTFriendlyFire");
        this.autoBalance = tags.func_74764_b("ASLTAutoBalance") ? tags.func_74767_n("ASLTAutoBalance") : true;
        this.captureTicks = tags.func_74764_b("ASLTCaptureTicks") ? tags.func_74762_e("ASLTCaptureTicks") : 500;
        this.reinforcementRefill = tags.func_74764_b("ASLTReinforcements") ? Math.max(1, tags.func_74762_e("ASLTReinforcements")) : 25;
        this.stageTimeMinutes = tags.func_74764_b("ASLTStageTime") ? Math.max(1, tags.func_74762_e("ASLTStageTime")) : 12;
        this.baseDefenderDeployDelaySeconds = tags.func_74764_b("ASLTDefenderDeployDelay") ? Math.max(0, tags.func_74762_e("ASLTDefenderDeployDelay")) : 5;
        this.defenderDeployDelayPerLostObjectiveSeconds = tags.func_74764_b("ASLTDefenderDeployDelayPerObjective") ? Math.max(0, tags.func_74762_e("ASLTDefenderDeployDelayPerObjective")) : 2;
    }

    @Override
    public void saveToNBT(NBTTagCompound tags) {
        tags.func_74757_a("ASLTFriendlyFire", this.friendlyFire);
        tags.func_74757_a("ASLTAutoBalance", this.autoBalance);
        tags.func_74768_a("ASLTCaptureTicks", this.captureTicks);
        tags.func_74768_a("ASLTReinforcements", this.reinforcementRefill);
        tags.func_74768_a("ASLTStageTime", this.stageTimeMinutes);
        tags.func_74768_a("ASLTDefenderDeployDelay", this.baseDefenderDeployDelaySeconds);
        tags.func_74768_a("ASLTDefenderDeployDelayPerObjective", this.defenderDeployDelayPerLostObjectiveSeconds);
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

