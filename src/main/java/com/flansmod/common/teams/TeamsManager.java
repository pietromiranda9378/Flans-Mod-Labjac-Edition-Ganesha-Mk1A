/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.eventhandler.Event
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent$PlayerLoggedOutEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent$PlayerRespawnEvent
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.CompressedStreamTools
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.ChunkCoordinates
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSource
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.WorldSettings$GameType
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingAttackEvent
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.player.EntityInteractEvent
 *  net.minecraftforge.event.entity.player.EntityItemPickupEvent
 *  net.minecraftforge.event.entity.player.PlayerDropsEvent
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$Action
 *  net.minecraftforge.event.world.ChunkDataEvent
 *  net.minecraftforge.event.world.WorldEvent
 *  net.minecraftforge.event.world.WorldEvent$Load
 *  net.minecraftforge.event.world.WorldEvent$Save
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.driveables.EntityDriveableWreck;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.guns.GunType;
import com.flansmod.common.guns.ItemAAGun;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.guns.ItemShootable;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.network.PacketRoundFinished;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.network.PacketTeamSelect;
import com.flansmod.common.network.PacketVoting;
import com.flansmod.common.teams.ChunkLoadingHandler;
import com.flansmod.common.teams.EntityGunItem;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.GameTypeAssault;
import com.flansmod.common.teams.GameTypeCTF;
import com.flansmod.common.teams.GameTypeConquest;
import com.flansmod.common.teams.GameTypeDM;
import com.flansmod.common.teams.GameTypeDomination;
import com.flansmod.common.teams.GameTypeTDM;
import com.flansmod.common.teams.GameTypeZombies;
import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.ItemOpStick;
import com.flansmod.common.teams.ItemTeamArmour;
import com.flansmod.common.teams.PlayerClass;
import com.flansmod.common.teams.PlayerStats;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsMap;
import com.flansmod.common.teams.TeamsRound;
import com.flansmod.common.types.InfoType;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.EntityInteractEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.WorldEvent;

public class TeamsManager {
    public static boolean enabled = true;
    public static TeamsManager instance;
    public static boolean voting;
    public static boolean explosions;
    public static boolean roundsGenerator;
    public static boolean driveablesBreakBlocks;
    public static boolean raiding;
    public static boolean violence;
    public static boolean bleeding;
    public static boolean movieProp;
    public static boolean bombsEnabled;
    public static boolean shellsEnabled;
    public static boolean bulletsEnabled;
    public static boolean forceAdventureMode;
    public static boolean canBreakGuns;
    public static boolean canBreakGlass;
    public static boolean armourDrops;
    public static boolean vehiclesNeedFuel;
    public static boolean overrideHunger;
    public static boolean rviForce;
    public static int weaponDrops;
    public static int mgLife;
    public static int planeLife;
    public static int vehicleLife;
    public static int mechaLove;
    public static int aaLife;
    public static int seaLevel;
    public static int planeRate;
    public static int vehicleRate;
    public static int seatRate;
    public static int rviRange;
    public static int rviRate;
    public static int scoreDisplayTime;
    public static int votingTime;
    public TeamsRound currentRound;
    public ArrayList<TeamsRound> rounds;
    public HashMap<String, TeamsMap> maps;
    private int nextBaseID = 1;
    public ArrayList<ITeamBase> bases;
    public ArrayList<ITeamObject> objects;
    private World chunkLoadingWorld;
    private long time;
    public int roundTimeLeft;
    public int interRoundTimeLeft;
    public TeamsRound[] voteOptions;
    public TeamsRound nextRound;
    public static boolean autoBalance;
    public static int autoBalanceInterval;
    public static boolean allowVehicleZoom;
    public static int bulletSnapshotMin;
    public static int bulletSnapshotDivisor;
    public static int bulletSnapshotMax;
    public static boolean autoBLTSS;
    public GameType currentGameType;
    public TeamsMap currentMap;
    public Team[] teams;
    public List<RotationEntry> rotation;
    public int currentRotationEntry;

    public TeamsManager() {
        instance = this;
        MinecraftForge.EVENT_BUS.register((Object)this);
        FMLCommonHandler.instance().bus().register((Object)this);
        this.bases = new ArrayList();
        this.objects = new ArrayList();
        this.maps = new HashMap();
        this.rounds = new ArrayList();
        this.rotation = new ArrayList<RotationEntry>();
        this.currentMap = null;
        new GameTypeTDM();
        new GameTypeDomination();
        new GameTypeConquest();
        new GameTypeAssault();
        new GameTypeZombies();
        new GameTypeDM();
        new GameTypeCTF();
    }

    public void reset() {
        this.currentGameType = null;
        this.teams = null;
        this.currentRound = null;
        this.bases = new ArrayList();
        this.objects = new ArrayList();
        this.maps = new HashMap();
        this.rounds = new ArrayList();
        this.rotation = new ArrayList<RotationEntry>();
        this.chunkLoadingWorld = null;
    }

    public static TeamsManager getInstance() {
        return instance;
    }

    /*
     * WARNING - void declaration
     */
    public void tick() {
        if (this.time % 40L == 0L) {
            FlansMod.getPacketHandler().sendToAll(new PacketTeamInfo());
            this.showTeamsMenuToAll(true);
        }
        if (!enabled) {
            return;
        }
        if (this.time % 20L == 0L && TeamsManager.instance.currentRound != null && TeamsManager.instance.currentRound.map != null && TeamsManager.instance.currentRound.map.getMapBounds().length != 0 && TeamsManager.instance.currentRound.teams != null) {
            void var4_7;
            Team[] teamArray = TeamsManager.instance.currentRound.teams;
            int n = teamArray.length;
            boolean i = false;
            while (var4_7 < n) {
                Team team = teamArray[var4_7];
                if (team != null && team.members != null && !team.members.isEmpty()) {
                    for (String name : team.members) {
                        Iterator<Object> player = this.getPlayer(name);
                        PlayerData data = PlayerHandler.getPlayerData(player);
                        if (!((EntityPlayer)player).field_71075_bZ.field_75098_d) {
                            if (TeamsManager.instance.currentRound.map.playerOutOfMapBounds((EntityPlayer)player) && player.func_70089_S()) {
                                ++data.outOfBoundsTime;
                                if (20 - data.outOfBoundsTime != -1) {
                                    player.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Return to the combat area! Time left: " + (20 - data.outOfBoundsTime)));
                                }
                            } else if (!TeamsManager.instance.currentRound.map.playerOutOfMapBounds((EntityPlayer)player) && player.func_70089_S() && data.outOfBoundsTime != 0) {
                                data.outOfBoundsTime = 0;
                            }
                        }
                        if (data.outOfBoundsTime <= 20) continue;
                        player.func_145747_a((IChatComponent)new ChatComponentText("\u00a76Better luck next time :)"));
                        if (player.func_70115_ae()) {
                            ((EntityPlayer)player).field_70154_o.field_70153_n.func_70078_a(null);
                            ((EntityPlayer)player).field_70154_o = null;
                        }
                        player.func_70097_a(DamageSource.field_76368_d, 100.0f);
                        data.outOfBoundsTime = 0;
                    }
                }
                ++var4_7;
            }
        }
        if (this.currentRound != null) {
            this.currentRound.gametype.tick();
        }
        ++this.time;
        for (ITeamBase base : this.bases) {
            base.tick();
        }
        for (ITeamObject object : this.objects) {
            object.tick();
        }
        if (overrideHunger && this.currentRound != null) {
            for (Iterator<Object> iterator : MinecraftServer.func_71276_C().field_71305_c) {
                for (Object player : ((World)iterator).field_73010_i) {
                    ((EntityPlayer)player).func_71024_bL().func_75122_a(20, 10.0f);
                }
            }
        }
        if (this.interRoundTimeLeft > 0) {
            --this.interRoundTimeLeft;
            if (voting) {
                if (this.nextRound != null) {
                    this.startNextRound();
                    this.interRoundTimeLeft = 0;
                    return;
                }
                if (this.interRoundTimeLeft == votingTime) {
                    this.pickVoteOptions();
                }
                if (this.interRoundTimeLeft <= votingTime) {
                    if (this.voteOptions == null) {
                        this.pickVoteOptions();
                    }
                    this.displayVotingGUI();
                }
            }
            if (this.interRoundTimeLeft == 0) {
                this.startNextRound();
            }
        }
        if (this.currentRound != null && this.roundTimeLeft > 0) {
            --this.roundTimeLeft;
            boolean roundEnded = false;
            boolean timedOut = this.roundTimeLeft == 0;
            Team winningTeam = null;
            for (Team team : this.currentRound.teams) {
                if (this.currentRound == null || this.currentRound.gametype == null || !this.currentRound.gametype.teamHasWon(team)) continue;
                roundEnded = true;
                winningTeam = team;
                break;
            }
            if (winningTeam != null) {
                TeamsManager.messageAll(winningTeam.name + " won the round!");
            } else if (timedOut) {
                roundEnded = true;
                TeamsManager.messageAll(this.randomTimeOutString());
            }
            if (this.autoBalance() && this.time % (long)autoBalanceInterval == (long)(autoBalanceInterval - 200) && this.needAutobalance()) {
                TeamsManager.messageAll("\u00a7cAutobalancing teams...");
            }
            if (this.autoBalance() && this.time % (long)autoBalanceInterval == 0L && this.needAutobalance()) {
                this.autobalance();
            }
            if (roundEnded) {
                this.roundTimeLeft = 0;
                this.interRoundTimeLeft = voting ? votingTime + scoreDisplayTime : scoreDisplayTime;
                FlansMod.getPacketHandler().sendToAll(new PacketTeamInfo());
                this.displayScoreboardGUI();
                this.currentRound.gametype.roundEnd();
                this.cleanupDriveableWrecks();
                PlayerHandler.roundEnded();
            }
        }
    }

    public boolean needAutobalance() {
        int membersTeamB;
        if (!this.autoBalance() || this.currentRound == null || this.currentRound.teams.length != 2 || this.currentRound.gametype.showZombieScore()) {
            return false;
        }
        int membersTeamA = this.currentRound.teams[0].members.size();
        return Math.abs(membersTeamA - (membersTeamB = this.currentRound.teams[1].members.size())) > 1;
    }

    public void autobalance() {
        PlayerData data;
        EntityPlayerMP playerToKick;
        int i;
        int membersTeamB;
        if (!this.autoBalance() || this.currentRound == null || this.currentRound.teams.length != 2 || this.currentRound.gametype.showZombieScore()) {
            return;
        }
        int membersTeamA = this.currentRound.teams[0].members.size();
        if (membersTeamA - (membersTeamB = this.currentRound.teams[1].members.size()) > 1) {
            for (i = 0; i < (membersTeamA - membersTeamB) / 2; ++i) {
                playerToKick = this.getPlayer(this.currentRound.teams[1].addPlayer(this.currentRound.teams[0].removeWorstPlayer()));
                data = PlayerHandler.getPlayerData((EntityPlayer)playerToKick);
                this.movePlayerProcedure(playerToKick, data);
            }
        }
        if (membersTeamB - membersTeamA > 1) {
            for (i = 0; i < (membersTeamB - membersTeamA) / 2; ++i) {
                playerToKick = this.getPlayer(this.currentRound.teams[0].addPlayer(this.currentRound.teams[1].removeWorstPlayer()));
                data = PlayerHandler.getPlayerData((EntityPlayer)playerToKick);
                this.movePlayerProcedure(playerToKick, data);
            }
        }
    }

    private void movePlayerProcedure(EntityPlayerMP playerMP, PlayerData data) {
        data.playerMovedByAutobalancer = true;
        TeamsManager.messageAll("\u00a7a" + this.substringName(playerMP.func_70005_c_()) + "\u00a76 was moved to the \u00a7" + data.newTeam.textColour + data.newTeam.name + "\u00a76 team by the autobalancer!");
        TeamsManager.messagePlayer(playerMP, "\u00a7eYou were moved to the other team by the autobalancer.");
        this.sendClassMenuToPlayer(playerMP);
        this.setPlayersNextSpawnpoint(playerMP);
    }

    public void switchToNextGameType() {
        PlayerHandler.roundEnded();
        this.currentRotationEntry = (this.currentRotationEntry + 1) % this.rotation.size();
        RotationEntry entry = this.rotation.get(this.currentRotationEntry);
        if (this.currentGameType != null && this.currentGameType != entry.gametype) {
            this.currentGameType.roundEnd();
        }
        this.currentGameType = entry.gametype;
        this.currentMap = entry.map;
        this.teams = entry.teams;
        this.currentGameType.roundStart();
    }

    public String randomTimeOutString() {
        switch (GameType.rand.nextInt(4)) {
            case 0: {
                return "That's time!";
            }
            case 1: {
                return "How dull; a tie...";
            }
            case 2: {
                return "Everybody's a loser but the clock.";
            }
        }
        return "Time up.";
    }

    public void displayScoreboardGUI() {
        for (EntityPlayer entityPlayer : TeamsManager.getPlayers()) {
            PlayerData data = PlayerHandler.getPlayerData(entityPlayer);
            if (data.builder) continue;
            TeamsManager.sendPacketToPlayer(new PacketRoundFinished(scoreDisplayTime), (EntityPlayerMP)entityPlayer);
        }
    }

    public void displayVotingGUI() {
        for (EntityPlayer entityPlayer : TeamsManager.getPlayers()) {
            PlayerData data = PlayerHandler.getPlayerData(entityPlayer);
            if (data.builder) continue;
            TeamsManager.sendPacketToPlayer(new PacketVoting(this), (EntityPlayerMP)entityPlayer);
        }
    }

    public void pickVoteOptions() {
        int i;
        Collections.sort(this.rounds);
        int optionCount = Math.min(5, this.rounds.size());
        int popularCount = Math.min(3, optionCount);
        ArrayList<TeamsRound> selectedOptions = new ArrayList<TeamsRound>();
        ArrayList<TeamsRound> wildcardPool = new ArrayList<TeamsRound>();
        for (i = 0; i < popularCount; ++i) {
            selectedOptions.add(this.rounds.get(i));
        }
        for (i = popularCount; i < this.rounds.size(); ++i) {
            if (selectedOptions.contains(this.rounds.get(i))) continue;
            wildcardPool.add(this.rounds.get(i));
        }
        Collections.shuffle(wildcardPool, GameType.rand);
        while (selectedOptions.size() < optionCount && wildcardPool.size() > 0) {
            selectedOptions.add((TeamsRound)wildcardPool.remove(0));
        }
        for (TeamsRound round : this.rounds) {
            if (selectedOptions.size() >= optionCount || selectedOptions.contains(round)) continue;
            selectedOptions.add(round);
        }
        this.voteOptions = selectedOptions.toArray(new TeamsRound[selectedOptions.size()]);
        this.refreshTeamChunkLoading();
    }

    public void start() {
        if (!enabled || this.rounds.size() == 0) {
            return;
        }
        if (this.currentRound != null) {
            this.currentRound.gametype.roundCleanup();
            this.resetScores();
        }
        this.currentRound = this.rounds.get(0);
        this.startRound();
    }

    public void startNextRound() {
        if (!enabled || this.rounds.size() == 0) {
            return;
        }
        if (this.nextRound == null) {
            if (voting) {
                int winner = 0;
                int mostVotes = 0;
                int[] numVotes = new int[this.voteOptions.length];
                for (PlayerData data : PlayerHandler.serverSideData.values()) {
                    if (data.vote <= 0) continue;
                    int n = data.vote - 1;
                    numVotes[n] = numVotes[n] + 1;
                }
                for (int i = 0; i < this.voteOptions.length; ++i) {
                    if (numVotes[i] <= mostVotes) continue;
                    mostVotes = numVotes[i];
                    winner = i;
                }
                this.nextRound = this.voteOptions[winner];
                for (TeamsRound round : this.rounds) {
                    ++round.roundsSincePlayed;
                }
                for (int i = 0; i < this.voteOptions.length; ++i) {
                    if (i == winner) {
                        this.voteOptions[i].popularity = 1.0f - (1.0f - this.voteOptions[i].popularity) * 0.8f;
                        this.voteOptions[i].roundsSincePlayed = 0;
                        continue;
                    }
                    this.voteOptions[i].popularity *= 0.9f;
                    this.voteOptions[i].popularity += 0.01f;
                }
                for (PlayerData data : PlayerHandler.serverSideData.values()) {
                    data.vote = 0;
                }
            } else {
                int lastRoundID = this.rounds.indexOf(this.currentRound);
                int nextRoundID = ++lastRoundID % this.rounds.size();
                this.nextRound = this.rounds.get(nextRoundID);
            }
        }
        if (this.currentRound != null) {
            for (ITeamBase base : this.currentRound.map.bases) {
                base.roundCleanup();
            }
            this.currentRound.gametype.roundCleanup();
            this.cleanupDriveableWrecks();
        }
        this.resetScores();
        if (this.nextRound != null) {
            this.currentRound = this.nextRound;
        }
        this.startRound();
        this.nextRound = null;
    }

    private void startRound() {
        if (roundsGenerator && this.rounds.size() < 4) {
            int roundCountForGenerate = 4 - this.rounds.size();
            this.generateRounds(roundCountForGenerate);
        }
        this.refreshTeamChunkLoading();
        FlansMod.getPacketHandler().sendToAll(new PacketRoundFinished(0));
        this.currentRound.gametype.roundStart();
        this.roundTimeLeft = this.currentRound.timeLimit * 60 * 20;
        for (ITeamBase iTeamBase : this.bases) {
            iTeamBase.startRound();
        }
        for (EntityPlayer entityPlayer : TeamsManager.getPlayers()) {
            this.forceRespawn((EntityPlayerMP)entityPlayer);
        }
        this.showTeamsMenuToAll();
        TeamsManager.messageAll("\u00a7fA new round has started!");
    }

    private void cleanupDriveableWrecks() {
        MinecraftServer server = MinecraftServer.func_71276_C();
        if (server == null || server.field_71305_c == null) {
            return;
        }
        for (WorldServer world : server.field_71305_c) {
            if (world == null) continue;
            for (Object object : new ArrayList(world.field_72996_f)) {
                if (!(object instanceof EntityDriveableWreck)) continue;
                ((EntityDriveableWreck)((Object)object)).func_70106_y();
            }
        }
    }

    public void refreshTeamChunkLoading() {
        TeamsRound rotationNext;
        int currentIndex;
        if (this.chunkLoadingWorld == null || this.maps == null) {
            return;
        }
        HashSet<TeamsMap> wantedMaps = new HashSet<TeamsMap>();
        if (this.currentRound != null && this.currentRound.map != null) {
            wantedMaps.add(this.currentRound.map);
        }
        if (this.nextRound != null && this.nextRound.map != null) {
            wantedMaps.add(this.nextRound.map);
        } else if (!voting && this.currentRound != null && this.rounds != null && this.rounds.size() > 1 && (currentIndex = this.rounds.indexOf(this.currentRound)) >= 0 && (rotationNext = this.rounds.get((currentIndex + 1) % this.rounds.size())) != null && rotationNext.map != null) {
            wantedMaps.add(rotationNext.map);
        }
        if (voting && this.voteOptions != null && this.interRoundTimeLeft > 0 && this.interRoundTimeLeft <= votingTime) {
            for (TeamsRound option : this.voteOptions) {
                if (option == null || option.map == null) continue;
                wantedMaps.add(option.map);
            }
        }
        if (this.currentRound == null && this.rounds != null && this.rounds.size() > 0 && this.rounds.get((int)0).map != null) {
            wantedMaps.add(this.rounds.get((int)0).map);
        }
        HashSet<String> wantedShortNames = new HashSet<String>();
        for (TeamsMap map : wantedMaps) {
            wantedShortNames.add(map.shortName);
        }
        ChunkLoadingHandler.releaseLoadedTicketsExcept(this.chunkLoadingWorld, wantedShortNames);
        for (TeamsMap map : this.maps.values()) {
            if (wantedMaps.contains(map)) {
                map.enableChunkLoading(this.chunkLoadingWorld);
                continue;
            }
            map.disableChunkLoading(this.chunkLoadingWorld);
        }
    }

    private void generateRounds(int roundCountForGenerate) {
        Random rand = new Random();
        ArrayList<Team> allowedTeams = new ArrayList<Team>();
        ArrayList<GameType> allowedGameTypes = new ArrayList<GameType>();
        for (Team team : Team.teams) {
            if (!team.allowedForRoundsGenerator) continue;
            allowedTeams.add(team);
        }
        for (GameType gameType : GameType.gameTypeList) {
            if (!gameType.allowedForRoundsGenerator) continue;
            allowedGameTypes.add(gameType);
        }
        for (int i = 0; i <= roundCountForGenerate; ++i) {
            GameType nextGameType = (GameType)allowedGameTypes.get(rand.nextInt(allowedGameTypes.size()));
            Team[] teamsToAdd = new Team[nextGameType.numTeamsRequired];
            teamsToAdd[0] = (Team)allowedTeams.get(rand.nextInt(allowedTeams.size()));
            teamsToAdd[1] = (Team)allowedTeams.get(rand.nextInt(allowedTeams.size()));
            int timeLimit = 10;
            int scoreLimit = 10;
            if (nextGameType instanceof GameTypeCTF) {
                scoreLimit = 5;
            } else if (nextGameType instanceof GameTypeTDM) {
                scoreLimit = 30;
            } else if (nextGameType instanceof GameTypeDM) {
                scoreLimit = 20;
            }
            this.rounds.add(new TeamsRound(TeamsMap.mapList.get(rand.nextInt(TeamsMap.mapList.size())), (GameType)allowedGameTypes.get(rand.nextInt(allowedGameTypes.size())), teamsToAdd, timeLimit + rand.nextInt(10), scoreLimit));
        }
    }

    public void showTeamsMenuToAll() {
        this.showTeamsMenuToAll(false);
    }

    public void showTeamsMenuToAll(boolean info) {
        for (EntityPlayer entityPlayer : TeamsManager.getPlayers()) {
            PlayerData data = PlayerHandler.getPlayerData(entityPlayer);
            if (data == null || data.builder && this.playerIsOp(entityPlayer)) continue;
            this.sendTeamsMenuToPlayer((EntityPlayerMP)entityPlayer, info);
        }
    }

    @SubscribeEvent
    public void onPlayerInteract(EntityInteractEvent event) {
        if (event.entityPlayer.field_71071_by.func_70448_g() != null && event.entityPlayer.field_71071_by.func_70448_g().func_77973_b() instanceof ItemOpStick) {
            ((ItemOpStick)event.entityPlayer.field_71071_by.func_70448_g().func_77973_b()).clickedEntity(event.entityPlayer.field_70170_p, event.entityPlayer, event.target);
        }
    }

    @SubscribeEvent
    public void onEntityHurt(LivingAttackEvent event) {
        if (!enabled || this.currentRound == null) {
            return;
        }
        if (event.entity instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)event.entity;
            PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
            DamageSource source = event.source;
            if (data.team == Team.spectators && source != DamageSource.field_76377_j) {
                event.setCanceled(true);
                return;
            }
            if (source instanceof EntityDamageSource && source.func_76346_g() instanceof EntityPlayerMP) {
                EntityPlayerMP attacker = (EntityPlayerMP)source.func_76346_g();
                PlayerData attackerData = PlayerHandler.getPlayerData((EntityPlayer)attacker);
                if (attackerData == null) {
                    return;
                }
                if (attacker == player) {
                    return;
                }
                if (attackerData.team == Team.spectators) {
                    event.setCanceled(true);
                    return;
                }
                if (attackerData.team == null && data.team != null || attackerData.team != null && data.team == null) {
                    event.setCanceled(true);
                    return;
                }
                if (attackerData.team != null && this.roundTimeLeft > 0 && !this.currentRound.gametype.playerCanAttack(attacker, attackerData.team, player, data.team)) {
                    event.setCanceled(true);
                }
            }
        }
    }

    @SubscribeEvent
    public void onEntityKilled(LivingDeathEvent event) {
        if (!enabled) {
            return;
        }
        if (this.currentRound != null) {
            this.currentRound.gametype.entityKilled(event.entity, event.source);
            if (event.entity instanceof EntityPlayerMP) {
                this.currentRound.gametype.playerKilled((EntityPlayerMP)event.entity, event.source);
            }
        }
    }

    @SubscribeEvent
    public void entityJoinedWorld(EntityJoinWorldEvent event) {
        if (event.entity instanceof ITeamBase) {
            this.registerBase((ITeamBase)event.entity);
        }
        if (event.entity instanceof ITeamObject) {
            this.registerObject((ITeamObject)event.entity);
        }
    }

    @SubscribeEvent
    public void playerUseEntity(EntityInteractEvent event) {
        if (!enabled) {
            return;
        }
        if (event.entityPlayer.field_70170_p.field_72995_K) {
            return;
        }
        ItemStack currentItem = event.entityPlayer.func_71045_bC();
        if (currentItem != null && currentItem.func_77973_b() != null && currentItem.func_77973_b() instanceof ItemOpStick) {
            if (event.target instanceof ITeamObject) {
                ((ItemOpStick)currentItem.func_77973_b()).clickedObject(event.entityPlayer.field_70170_p, (EntityPlayerMP)event.entityPlayer, (ITeamObject)event.target);
            }
            if (event.target instanceof ITeamBase) {
                ((ItemOpStick)currentItem.func_77973_b()).clickedBase(event.entityPlayer.field_70170_p, (EntityPlayerMP)event.entityPlayer, (ITeamBase)event.target);
            }
        } else if (this.currentRound != null) {
            if (event.target instanceof ITeamObject) {
                this.currentRound.gametype.objectClickedByPlayer((ITeamObject)event.target, (EntityPlayerMP)event.entityPlayer);
            }
            if (event.target instanceof ITeamBase) {
                this.currentRound.gametype.baseClickedByPlayer((ITeamBase)event.target, (EntityPlayerMP)event.entityPlayer);
            }
        }
    }

    @SubscribeEvent
    public void playerInteracted(PlayerInteractEvent event) {
        if (!enabled) {
            return;
        }
        if (event.action == PlayerInteractEvent.Action.LEFT_CLICK_BLOCK && !event.entityPlayer.field_71075_bZ.field_75099_e && !event.entityPlayer.field_71075_bZ.field_75098_d) {
            event.setCanceled(true);
            return;
        }
        if (event.entityPlayer.field_70170_p.field_72995_K) {
            return;
        }
        TileEntity te = event.entityPlayer.field_70170_p.func_147438_o(event.x, event.y, event.z);
        if (te != null) {
            ItemStack currentItem = event.entityPlayer.func_71045_bC();
            if (currentItem != null && currentItem.func_77973_b() != null && currentItem.func_77973_b() instanceof ItemOpStick) {
                if (te instanceof ITeamObject) {
                    ((ItemOpStick)currentItem.func_77973_b()).clickedObject(event.entityPlayer.field_70170_p, (EntityPlayerMP)event.entityPlayer, (ITeamObject)te);
                }
                if (te instanceof ITeamBase) {
                    ((ItemOpStick)currentItem.func_77973_b()).clickedBase(event.entityPlayer.field_70170_p, (EntityPlayerMP)event.entityPlayer, (ITeamBase)te);
                }
            } else if (this.currentRound != null) {
                if (te instanceof ITeamObject) {
                    this.currentRound.gametype.objectClickedByPlayer((ITeamObject)te, (EntityPlayerMP)event.entityPlayer);
                }
                if (te instanceof ITeamBase) {
                    this.currentRound.gametype.baseClickedByPlayer((ITeamBase)te, (EntityPlayerMP)event.entityPlayer);
                }
            }
        }
    }

    @SubscribeEvent
    public void playerDrops(PlayerDropsEvent event) {
        ItemStack stack;
        ArrayList<EntityItem> dropsToThrow = new ArrayList<EntityItem>();
        if (weaponDrops == 2) {
            for (EntityItem entity : event.drops) {
                stack = entity.func_92059_d();
                if (stack == null || stack.func_77973_b() == null || !(stack.func_77973_b() instanceof ItemGun)) continue;
                EntityGunItem gunEntity = new EntityGunItem(entity);
                stack.field_77994_a = 0;
                boolean alreadyAdded = false;
                for (EntityItem check : dropsToThrow) {
                    if (((ItemGun)stack.func_77973_b()).type != ((ItemGun)check.func_92059_d().func_77973_b()).type) continue;
                    alreadyAdded = true;
                }
                if (alreadyAdded) continue;
                event.entityPlayer.field_70170_p.func_72838_d((Entity)gunEntity);
                dropsToThrow.add(gunEntity);
            }
        }
        for (EntityItem entity : dropsToThrow) {
            EntityGunItem gunEntity = (EntityGunItem)entity;
            GunType gunType = ((ItemGun)gunEntity.func_92059_d().func_77973_b()).type;
            for (EntityItem ammoEntity : event.drops) {
                ShootableType bulletType;
                ItemStack ammoItemstack = ammoEntity.func_92059_d();
                if (ammoItemstack == null || !(ammoItemstack.func_77973_b() instanceof ItemShootable) || !gunType.isAmmo(bulletType = ((ItemShootable)ammoItemstack.func_77973_b()).type)) continue;
                gunEntity.ammoStacks.add(ammoItemstack.func_77946_l());
                ammoItemstack.field_77994_a = 0;
            }
        }
        for (EntityItem entity : event.drops) {
            stack = entity.func_92059_d();
            if (stack == null || stack.func_77973_b() == null || stack.field_77994_a <= 0) continue;
            if (stack.func_77973_b() instanceof ItemGun || stack.func_77973_b() instanceof ItemPlane || stack.func_77973_b() instanceof ItemVehicle || stack.func_77973_b() instanceof ItemAAGun || stack.func_77973_b() instanceof ItemBullet) {
                if (weaponDrops == 1) continue;
                dropsToThrow.add(entity);
                continue;
            }
            if (!(stack.func_77973_b() instanceof ItemTeamArmour) || armourDrops) continue;
            dropsToThrow.add(entity);
        }
        event.drops.removeAll(dropsToThrow);
    }

    @SubscribeEvent
    public void playerLoot(EntityItemPickupEvent event) {
        if (event.entity instanceof EntityPlayer) {
            ItemStack itemStack = event.item.func_92059_d();
            PlayerData data = PlayerHandler.getPlayerData(event.entityPlayer);
            if (enabled && this.currentRound != null && data != null && (data.team == Team.spectators || !this.currentRound.gametype.playerCanLoot(itemStack, InfoType.getType(itemStack), event.entityPlayer, data.team))) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void onPlayerRespawn(PlayerEvent event) {
        if (event instanceof PlayerEvent.PlayerRespawnEvent) {
            this.respawnPlayer(event.player, false);
        }
        if (event instanceof PlayerEvent.PlayerLoggedOutEvent) {
            this.onPlayerLogout(event.player);
        }
        if (event instanceof PlayerEvent.PlayerLoggedInEvent) {
            this.onPlayerLogin(event.player);
        }
    }

    public void onPlayerLogin(EntityPlayer player) {
        if (!enabled || this.currentRound == null) {
            return;
        }
        if (player instanceof EntityPlayerMP) {
            EntityPlayerMP playerMP = (EntityPlayerMP)player;
            this.sendTeamsMenuToPlayer(playerMP);
            this.currentRound.gametype.playerJoined(playerMP);
        }
    }

    public void onPlayerLogout(EntityPlayer player) {
        for (Team team : Team.teams) {
            team.removePlayer(player);
        }
    }

    public void respawnPlayer(EntityPlayer player, boolean firstSpawn) {
        Vec3 spawnPoint;
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        if (!enabled || this.currentRound == null) {
            return;
        }
        EntityPlayerMP playerMP = (EntityPlayerMP)player;
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)playerMP);
        if (data == null || data.builder && this.playerIsOp((EntityPlayer)playerMP)) {
            return;
        }
        if (firstSpawn && (spawnPoint = this.currentRound.gametype.getSpawnPoint(playerMP)) != null) {
            player.func_70634_a(spawnPoint.field_72450_a, spawnPoint.field_72448_b, spawnPoint.field_72449_c);
        }
        this.setPlayersNextSpawnpoint(playerMP);
        if (forceAdventureMode) {
            player.func_71033_a(WorldSettings.GameType.ADVENTURE);
        }
        this.resetInventory(player);
        this.currentRound.gametype.playerRespawned((EntityPlayerMP)player);
    }

    private void setPlayersNextSpawnpoint(EntityPlayerMP player, ChunkCoordinates coords) {
        player.func_71063_a(coords, true);
    }

    protected void setPlayersNextSpawnpoint(EntityPlayerMP player) {
        if (!enabled || this.currentRound == null) {
            return;
        }
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
        Vec3 spawnPoint = this.currentRound.gametype.getSpawnPoint(player);
        if (spawnPoint != null) {
            this.setPlayersNextSpawnpoint(player, new ChunkCoordinates(MathHelper.func_76128_c((double)spawnPoint.field_72450_a), MathHelper.func_76128_c((double)spawnPoint.field_72448_b) + 1, MathHelper.func_76128_c((double)spawnPoint.field_72449_c)));
        } else {
            FlansMod.log("Could not find spawn point for " + player.getDisplayName() + " on team " + (data.newTeam == null ? "null" : data.newTeam.name));
        }
    }

    public void preparePlayerRespawn(EntityPlayerMP player) {
        this.setPlayersNextSpawnpoint(player);
    }

    public void forceRespawn(EntityPlayerMP player) {
        if (this.playerIsOp((EntityPlayer)player) && PlayerHandler.getPlayerData((EntityPlayer)player).builder) {
            return;
        }
        player.field_71071_by.field_70460_b = new ItemStack[4];
        player.field_71071_by.field_70462_a = new ItemStack[36];
        player.func_70691_i(9001.0f);
        if (forceAdventureMode) {
            player.func_71033_a(WorldSettings.GameType.ADVENTURE);
        }
        this.respawnPlayer((EntityPlayer)player, true);
    }

    public void sendTeamsMenuToPlayer(EntityPlayerMP player) {
        this.sendTeamsMenuToPlayer(player, false);
    }

    public void sendTeamsMenuToPlayer(EntityPlayerMP player, boolean info) {
        if (!enabled || this.currentRound == null || this.currentRound.teams == null) {
            return;
        }
        Team[] availableTeams = this.currentRound.gametype.getTeamsCanSpawnAs(this.currentRound, (EntityPlayer)player);
        boolean playerIsOp = MinecraftServer.func_71276_C().func_71203_ab().func_152596_g(player.func_146103_bH());
        Team[] allAvailableTeams = new Team[availableTeams.length + (playerIsOp ? 2 : 1)];
        System.arraycopy(availableTeams, 0, allAvailableTeams, 0, availableTeams.length);
        allAvailableTeams[availableTeams.length] = Team.spectators;
        TeamsManager.sendPacketToPlayer(new PacketTeamSelect(allAvailableTeams, info), player);
    }

    public void sendClassMenuToPlayer(EntityPlayerMP player) {
        Team team = PlayerHandler.getPlayerData((EntityPlayer)player).newTeam;
        if (team == null) {
            this.sendTeamsMenuToPlayer(player);
        } else if (team != Team.spectators && team.classes.size() > 0) {
            TeamsManager.sendPacketToPlayer(new PacketTeamSelect(team.classes.toArray(new PlayerClass[team.classes.size()]), PlayerStats.getPlayerLvl(player), PlayerStats.getPlayerPrestige(player)), player);
        }
    }

    public boolean playerIsOp(EntityPlayer player) {
        return MinecraftServer.func_71276_C().func_71203_ab().func_152596_g(player.func_146103_bH());
    }

    public boolean autoBalance() {
        return (this.currentRound == null || this.currentRound.gametype.shouldAutobalance()) && autoBalance;
    }

    public void playerSelectedTeam(EntityPlayerMP player, String teamName) {
        Team[] validTeams;
        Team selectedTeam;
        if (!enabled || this.currentRound == null) {
            return;
        }
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
        data.builder = false;
        if (teamName.equals("null")) {
            if (this.playerIsOp((EntityPlayer)player)) {
                data.team = null;
                data.builder = true;
                return;
            }
            teamName = "spectators";
        }
        if ((selectedTeam = Team.getTeam(teamName)) == null) {
            selectedTeam = Team.spectators;
        }
        boolean isValid = selectedTeam == Team.spectators;
        for (Team validTeam : validTeams = this.currentRound.gametype.getTeamsCanSpawnAs(this.currentRound, (EntityPlayer)player)) {
            if (selectedTeam != validTeam) continue;
            isValid = true;
            break;
        }
        if (!isValid) {
            player.func_145747_a((IChatComponent)new ChatComponentText("You may not join " + selectedTeam.name + " for it is invalid. Please try again"));
            FlansMod.log(player.func_70005_c_() + " tried to spawn on an invalid team : " + selectedTeam.name);
            selectedTeam = Team.spectators;
        }
        if (selectedTeam == Team.spectators) {
            TeamsManager.messageAll(player.func_70005_c_() + " joined \u00a7" + selectedTeam.textColour + selectedTeam.name);
            if (data.team != null) {
                data.team.removePlayer((EntityPlayer)player);
            }
            data.newTeam = data.team = Team.spectators;
            data.team.addPlayer((EntityPlayer)player);
            player.func_70691_i(9001.0f);
            this.respawnPlayer((EntityPlayer)player, true);
            player.field_71071_by.field_70460_b = new ItemStack[4];
            player.field_71071_by.field_70462_a = new ItemStack[36];
        } else {
            Team otherTeam = this.currentRound.getOtherTeam(selectedTeam);
            if (this.autoBalance() && selectedTeam.members.size() > otherTeam.members.size() + 1 && !this.currentRound.gametype.showZombieScore()) {
                player.func_145747_a((IChatComponent)new ChatComponentText("You may not join " + selectedTeam.name + " due to imbalance. Please try again"));
                this.sendTeamsMenuToPlayer(player);
                return;
            }
            data.newTeam = selectedTeam;
            this.sendClassMenuToPlayer(player);
        }
        this.currentRound.gametype.playerChoseTeam(player, data.team, selectedTeam);
    }

    public void playerSelectedClass(EntityPlayerMP player, String className) {
        if (!enabled || this.currentRound == null) {
            return;
        }
        PlayerData data = PlayerHandler.getPlayerData((EntityPlayer)player);
        PlayerClass playerClass = PlayerClass.getClass(className);
        if (playerClass == null || data.newTeam == null || !data.newTeam.classes.contains(playerClass)) {
            String classDisplayName = playerClass == null ? className : playerClass.name;
            player.func_145747_a((IChatComponent)new ChatComponentText("You may not select " + classDisplayName + ". Please try again"));
            FlansMod.log(player.func_70005_c_() + " tried to pick an invalid class : " + classDisplayName);
            return;
        }
        if (!this.hasClassSlot(data.newTeam, playerClass, data)) {
            int used = this.countPlayersUsingClass(data.newTeam, playerClass);
            player.func_145747_a((IChatComponent)new ChatComponentText("The " + playerClass.name + " class is full (" + used + "/" + this.getClassCapacity(data.newTeam, playerClass, data) + "). Please choose another class."));
            this.sendClassMenuToPlayer(player);
            return;
        }
        if (data.team == data.newTeam && data.playerClass != playerClass && !data.playerMovedByAutobalancer) {
            this.currentRound.gametype.playerChoseNewClass(player, playerClass);
            data.newPlayerClass = playerClass;
            player.func_145747_a((IChatComponent)new ChatComponentText("You will respawn with the " + playerClass.name + " class"));
        } else if (data.team != null && data.team != data.newTeam) {
            TeamsManager.messageAll(player.func_70005_c_() + " switched to \u00a7" + data.newTeam.textColour + data.newTeam.name);
            this.currentRound.gametype.playerDefected(player, data.team, data.newTeam);
            this.setPlayersNextSpawnpoint(player);
            player.func_70097_a(DamageSource.field_76377_j, 10000.0f);
            if (player.func_110143_aJ() > 0.0f && !player.field_71075_bZ.field_75098_d && !player.field_70128_L) {
                FlansMod.log("Could not kill player " + player.func_70005_c_() + " while switching teams. Teleporting them instead...");
                data.newTeam.addPlayer((EntityPlayer)player);
                data.team = data.newTeam;
                data.newPlayerClass = playerClass;
                this.currentRound.gametype.playerChoseNewClass(player, playerClass);
                this.respawnPlayer((EntityPlayer)player, true);
            }
            if (data.team != null) {
                data.team.removePlayer((EntityPlayer)player);
            }
            data.newTeam.addPlayer((EntityPlayer)player);
            data.team = data.newTeam;
            data.newPlayerClass = playerClass;
        } else if (data.team == null) {
            TeamsManager.messageAll(player.func_70005_c_() + " joined \u00a7" + data.newTeam.textColour + data.newTeam.name);
            this.currentRound.gametype.playerEnteredTheGame(player, data.newTeam, playerClass);
            data.newTeam.addPlayer((EntityPlayer)player);
            data.team = data.newTeam;
            data.newPlayerClass = playerClass;
            this.currentRound.gametype.playerChoseNewClass(player, playerClass);
            this.respawnPlayer((EntityPlayer)player, true);
        } else if (data.team == data.newTeam && data.playerClass != playerClass && data.playerMovedByAutobalancer) {
            this.currentRound.gametype.playerChoseNewClass(player, playerClass);
            data.newPlayerClass = playerClass;
            this.resetInventory((EntityPlayer)player);
            Vec3 spawnPoint = this.currentRound.gametype.getSpawnPoint(player);
            if (spawnPoint != null) {
                player.func_70634_a(spawnPoint.field_72450_a, spawnPoint.field_72448_b, spawnPoint.field_72449_c);
                data.playerMovedByAutobalancer = false;
            }
        }
    }

    private int countPlayersUsingClass(Team team, PlayerClass playerClass) {
        if (team == null || playerClass == null) {
            return 0;
        }
        int count = 0;
        for (String memberName : team.members) {
            PlayerClass effectiveClass;
            PlayerData memberData = PlayerHandler.getPlayerData(memberName);
            if (memberData == null || (effectiveClass = memberData.newPlayerClass != null ? memberData.newPlayerClass : memberData.playerClass) != playerClass) continue;
            ++count;
        }
        return count;
    }

    private boolean hasClassSlot(Team team, PlayerClass playerClass, PlayerData selectingPlayer) {
        PlayerClass currentClass;
        PlayerClass playerClass2 = selectingPlayer == null ? null : (currentClass = selectingPlayer.newPlayerClass != null ? selectingPlayer.newPlayerClass : selectingPlayer.playerClass);
        if (selectingPlayer != null && selectingPlayer.team == team && currentClass == playerClass) {
            return true;
        }
        int capacity = this.getClassCapacity(team, playerClass, selectingPlayer);
        return capacity == Integer.MAX_VALUE || this.countPlayersUsingClass(team, playerClass) < capacity;
    }

    private int getClassCapacity(Team team, PlayerClass playerClass, PlayerData selectingPlayer) {
        if (team == null || playerClass == null) {
            return 0;
        }
        int capacity = Integer.MAX_VALUE;
        if (playerClass.classLimit >= 0) {
            capacity = playerClass.classLimit;
        }
        if (playerClass.classLimitPercent >= 0.0f) {
            int targetTeamSize = team.members.size();
            if (selectingPlayer == null || selectingPlayer.team != team) {
                ++targetTeamSize;
            }
            int percentageCapacity = (int)Math.ceil((float)targetTeamSize * playerClass.classLimitPercent / 100.0f);
            capacity = Math.min(capacity, percentageCapacity);
        }
        return capacity;
    }

    public void resetInventory(EntityPlayer player) {
        Team team = PlayerHandler.getPlayerData((EntityPlayer)player).team;
        PlayerClass playerClass = PlayerHandler.getPlayerData(player).getPlayerClass();
        if (team == null) {
            return;
        }
        player.field_71071_by.field_70460_b = new ItemStack[4];
        player.field_71071_by.field_70462_a = new ItemStack[36];
        if (playerClass == null || !playerClass.hasArmorOverride) {
            if (team.hat != null) {
                player.field_71071_by.field_70460_b[3] = team.hat.func_77946_l();
            }
            if (team.chest != null) {
                player.field_71071_by.field_70460_b[2] = team.chest.func_77946_l();
            }
            if (team.legs != null) {
                player.field_71071_by.field_70460_b[1] = team.legs.func_77946_l();
            }
            if (team.shoes != null) {
                player.field_71071_by.field_70460_b[0] = team.shoes.func_77946_l();
            }
        }
        if (playerClass == null) {
            return;
        }
        if (playerClass.hat != null) {
            player.field_71071_by.field_70460_b[3] = playerClass.hat.func_77946_l();
        }
        if (playerClass.chest != null) {
            player.field_71071_by.field_70460_b[2] = playerClass.chest.func_77946_l();
        }
        if (playerClass.legs != null) {
            player.field_71071_by.field_70460_b[1] = playerClass.legs.func_77946_l();
        }
        if (playerClass.shoes != null) {
            player.field_71071_by.field_70460_b[0] = playerClass.shoes.func_77946_l();
        }
        for (ItemStack stack : playerClass.startingItems) {
            player.field_71071_by.func_70441_a(stack.func_77946_l());
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            ItemStack stack;
            stack = player.field_71071_by.func_70301_a(i);
            if (stack == null || !(stack.func_77973_b() instanceof ItemGun)) continue;
            ItemGun gun = (ItemGun)stack.func_77973_b();
            GunType type = gun.type;
            if (type == null || type.ammo == null || type.ammo.isEmpty()) continue;
            gun.reload(stack, type, player.field_70170_p, player, true, false, false, false, 0.0f, false);
            if (type.canForceReload) continue;
            gun.reload(stack, type, player.field_70170_p, player, false, false, false, false, 0.0f, false);
        }
    }

    @SubscribeEvent
    public void chunkLoaded(ChunkDataEvent event) {
        Chunk chunk = event.getChunk();
        for (List list : chunk.field_76645_j) {
            for (Entity entity : list) {
                if (entity instanceof ITeamBase) {
                    this.registerBase((ITeamBase)entity);
                    if (((ITeamBase)entity).getBaseID() > this.nextBaseID) {
                        FlansMod.log("Loaded base with ID higher than the supposed highest ID. Adjusted highest ID");
                        this.nextBaseID = ((ITeamBase)entity).getBaseID();
                    }
                }
                if (!(entity instanceof ITeamObject)) continue;
                this.registerObject((ITeamObject)entity);
            }
        }
    }

    @SubscribeEvent
    public void worldData(WorldEvent event) {
        if (event.world.field_72995_K) {
            return;
        }
        if (event instanceof WorldEvent.Load) {
            this.loadPerWorldData((Event)event, event.world);
            this.savePerWorldData((Event)event, event.world);
        }
        if (event instanceof WorldEvent.Save) {
            this.savePerWorldData((Event)event, event.world);
        }
    }

    private void loadPerWorldData(Event event, World world) {
        this.reset();
        this.chunkLoadingWorld = world;
        TeamsMap.mapList.clear();
        File file = new File(world.func_72860_G().func_75765_b(), "teams_" + world.field_73011_w.func_80007_l() + ".dat");
        if (!TeamsManager.checkFileExists(file)) {
            ChunkLoadingHandler.releaseLoadedTicketsExcept(world, new HashSet<String>());
            return;
        }
        try {
            int i;
            NBTTagCompound tags = CompressedStreamTools.func_74794_a((DataInputStream)new DataInputStream(new FileInputStream(file)));
            this.nextBaseID = tags.func_74762_e("NextBaseID");
            for (i = 0; i < tags.func_74762_e("NumberOfMaps"); ++i) {
                TeamsMap map = new TeamsMap(world, tags.func_74775_l("Map_" + i));
                TeamsMap.mapList.add(map);
                this.maps.put(map.shortName, map);
            }
            if (this.maps.size() == 0) {
                this.maps.put("default" + world.func_72912_H().func_76076_i(), new TeamsMap(world, "default" + world.func_72912_H().func_76076_i(), "Default " + world.func_72912_H().func_76065_j(), null));
            }
            for (i = 0; i < tags.func_74762_e("RoundsSize"); ++i) {
                TeamsRound round = new TeamsRound(tags.func_74775_l("Round_" + i));
                this.rounds.add(round);
            }
            for (GameType gametype : GameType.gameTypes.values()) {
                gametype.readFromNBT(tags);
            }
            if (tags.func_74764_b("PlayerStats")) {
                PlayerStats.readAllFromNBT(tags.func_150295_c("PlayerStats", 10));
            } else {
                PlayerStats.readAllFromNBT(new NBTTagList());
            }
            enabled = tags.func_74767_n("Enabled");
            voting = tags.func_74767_n("Voting");
            votingTime = tags.func_74762_e("VotingTime");
            scoreDisplayTime = tags.func_74762_e("ScoreTime");
            bombsEnabled = tags.func_74767_n("Bombs");
            bulletsEnabled = tags.func_74767_n("Bullets");
            explosions = tags.func_74767_n("Explosions");
            raiding = tags.func_74767_n("Raiding");
            violence = tags.func_74767_n("Violence");
            movieProp = tags.func_74767_n("movieProp");
            forceAdventureMode = tags.func_74767_n("ForceAdventure");
            canBreakGuns = tags.func_74767_n("CanBreakGuns");
            canBreakGlass = tags.func_74767_n("CanBreakGlass");
            armourDrops = tags.func_74767_n("ArmourDrops");
            weaponDrops = tags.func_74762_e("WeaponDrops");
            vehiclesNeedFuel = tags.func_74767_n("NeedFuel");
            mgLife = tags.func_74762_e("MGLife");
            aaLife = tags.func_74762_e("AALife");
            vehicleLife = tags.func_74762_e("VehicleLife");
            seaLevel = tags.func_74762_e("SeaLevel");
            mechaLove = tags.func_74762_e("MechaLove");
            planeLife = tags.func_74762_e("PlaneLife");
            driveablesBreakBlocks = tags.func_74767_n("BreakBlocks");
            autoBalance = tags.func_74767_n("Autobalance");
            autoBalanceInterval = tags.func_74762_e("AutoBalanceInterval");
            if (enabled && this.rounds.size() > 0) {
                this.start();
            }
        }
        catch (Exception e) {
            FlansMod.log("Failed to load from teams.dat");
            e.printStackTrace();
        }
        for (InfoType type : InfoType.infoTypes) {
            type.onWorldLoad(world);
        }
    }

    private void savePerWorldData(Event event, World world) {
        File file = new File(world.func_72860_G().func_75765_b(), "teams_" + world.field_73011_w.func_80007_l() + ".dat");
        TeamsManager.checkFileExists(file);
        try {
            int i;
            NBTTagCompound tags = new NBTTagCompound();
            tags.func_74768_a("NextBaseID", this.nextBaseID);
            tags.func_74768_a("NumberOfMaps", this.maps.size());
            if (this.maps != null) {
                i = 0;
                for (TeamsMap map : this.maps.values()) {
                    NBTTagCompound mapTags = new NBTTagCompound();
                    map.writeToNBT(mapTags);
                    tags.func_74782_a("Map_" + i, (NBTBase)mapTags);
                    ++i;
                }
            }
            if (this.rounds != null) {
                tags.func_74768_a("RoundsSize", this.rounds.size());
                for (i = 0; i < this.rounds.size(); ++i) {
                    TeamsRound entry = this.rounds.get(i);
                    if (entry == null) continue;
                    NBTTagCompound roundTags = new NBTTagCompound();
                    entry.writeToNBT(roundTags);
                    tags.func_74782_a("Round_" + i, (NBTBase)roundTags);
                }
            } else {
                tags.func_74768_a("RoundsSize", 0);
            }
            if (this.currentRound != null) {
                tags.func_74768_a("CurrentRound", this.rounds.indexOf(this.currentRound));
            }
            for (GameType gametype : GameType.gameTypes.values()) {
                gametype.saveToNBT(tags);
            }
            tags.func_74782_a("PlayerStats", (NBTBase)PlayerStats.writeAllToNBT());
            tags.func_74757_a("Enabled", enabled);
            tags.func_74757_a("Voting", voting);
            tags.func_74768_a("VotingTime", votingTime);
            tags.func_74768_a("ScoreTime", scoreDisplayTime);
            tags.func_74757_a("Bombs", bombsEnabled);
            tags.func_74757_a("Bullets", bulletsEnabled);
            tags.func_74757_a("Explosions", explosions);
            tags.func_74757_a("Raiding", raiding);
            tags.func_74757_a("Violence", violence);
            tags.func_74757_a("movieProp", movieProp);
            tags.func_74757_a("ForceAdventure", forceAdventureMode);
            tags.func_74757_a("CanBreakGuns", canBreakGuns);
            tags.func_74757_a("CanBreakGlass", canBreakGlass);
            tags.func_74757_a("ArmourDrops", armourDrops);
            tags.func_74768_a("WeaponDrops", weaponDrops);
            tags.func_74757_a("NeedFuel", vehiclesNeedFuel);
            tags.func_74768_a("MGLife", mgLife);
            tags.func_74768_a("AALife", aaLife);
            tags.func_74768_a("VehicleLife", vehicleLife);
            tags.func_74776_a("SeaLevel", (float)seaLevel);
            tags.func_74768_a("MechaLove", mechaLove);
            tags.func_74768_a("PlaneLife", planeLife);
            tags.func_74757_a("BreakBlocks", driveablesBreakBlocks);
            tags.func_74757_a("Autobalance", autoBalance);
            tags.func_74768_a("AutoBalanceInterval", autoBalanceInterval);
            CompressedStreamTools.func_74800_a((NBTTagCompound)tags, (DataOutput)new DataOutputStream(new FileOutputStream(file)));
        }
        catch (Exception e) {
            FlansMod.log("Failed to save to teams.dat");
            e.printStackTrace();
        }
    }

    public static boolean checkFileExists(File file) {
        if (!file.exists()) {
            try {
                file.createNewFile();
                FlansMod.log("Created new file");
            }
            catch (Exception e) {
                FlansMod.log("Failed to create file");
                FlansMod.log(file.getAbsolutePath());
                e.printStackTrace();
            }
            return false;
        }
        return true;
    }

    public void resetScores() {
        for (Team team : Team.teams) {
            team.score = 0;
            team.members.clear();
        }
        for (EntityPlayer entityPlayer : TeamsManager.getPlayers()) {
            if (PlayerHandler.getPlayerData(entityPlayer) == null) continue;
            PlayerHandler.getPlayerData(entityPlayer).resetScore();
        }
    }

    public ITeamBase getBase(int ID) {
        for (ITeamBase base : this.bases) {
            if (base.getBaseID() != ID) continue;
            return base;
        }
        return null;
    }

    public void registerBase(ITeamBase base) {
        if (base == null) {
            return;
        }
        if (base.getBaseID() == 0) {
            base.setBaseID(this.nextBaseID++);
        } else if (base.getBaseID() >= this.nextBaseID) {
            this.nextBaseID = base.getBaseID() + 1;
        }
        this.removeDuplicateBases(base);
        if (this.bases.contains(base)) {
            return;
        }
        this.bases.add(base);
    }

    public void registerObject(ITeamObject obj) {
        if (obj == null || this.objects.contains(obj)) {
            return;
        }
        this.removeDuplicateObjects(obj);
        this.objects.add(obj);
    }

    public void unregisterBase(ITeamBase base) {
        if (base != null) {
            this.bases.remove(base);
        }
    }

    public void unregisterObject(ITeamObject obj) {
        if (obj != null) {
            this.objects.remove(obj);
        }
    }

    private void removeDuplicateBases(ITeamBase base) {
        Iterator<ITeamBase> iterator = this.bases.iterator();
        while (iterator.hasNext()) {
            ITeamBase existing = iterator.next();
            if (existing == base || !this.isSameTeamBase(existing, base)) continue;
            iterator.remove();
        }
    }

    private boolean isSameTeamBase(ITeamBase first, ITeamBase second) {
        if (first == null || second == null) {
            return false;
        }
        if (first.getBaseID() != 0 && first.getBaseID() == second.getBaseID()) {
            return true;
        }
        World firstWorld = first.getWorld();
        World secondWorld = second.getWorld();
        if (firstWorld == null || secondWorld == null || firstWorld.field_73011_w.field_76574_g != secondWorld.field_73011_w.field_76574_g) {
            return false;
        }
        return MathHelper.func_76128_c((double)first.getPosX()) == MathHelper.func_76128_c((double)second.getPosX()) && MathHelper.func_76128_c((double)first.getPosY()) == MathHelper.func_76128_c((double)second.getPosY()) && MathHelper.func_76128_c((double)first.getPosZ()) == MathHelper.func_76128_c((double)second.getPosZ());
    }

    private void removeDuplicateObjects(ITeamObject object) {
        Iterator<ITeamObject> iterator = this.objects.iterator();
        while (iterator.hasNext()) {
            ITeamObject existing = iterator.next();
            if (existing == object || !this.isSameTeamObject(existing, object)) continue;
            iterator.remove();
        }
    }

    private boolean isSameTeamObject(ITeamObject first, ITeamObject second) {
        if (first == null || second == null) {
            return false;
        }
        return MathHelper.func_76128_c((double)first.getPosX()) == MathHelper.func_76128_c((double)second.getPosX()) && MathHelper.func_76128_c((double)first.getPosY()) == MathHelper.func_76128_c((double)second.getPosY()) && MathHelper.func_76128_c((double)first.getPosZ()) == MathHelper.func_76128_c((double)second.getPosZ()) && first.getClass() == second.getClass();
    }

    public EntityPlayerMP getPlayer(String username) {
        return MinecraftServer.func_71276_C().func_71203_ab().func_152612_a(username);
    }

    public static void log(String s) {
        FlansMod.log("Teams Info : " + s);
    }

    public static void messagePlayer(EntityPlayerMP player, String s) {
        player.func_146105_b((IChatComponent)new ChatComponentText(s));
    }

    public static void messageAll(String s) {
        FlansMod.log("Teams Announcement : " + s);
        for (EntityPlayerMP player : MinecraftServer.func_71276_C().func_71203_ab().field_72404_b) {
            player.func_146105_b((IChatComponent)new ChatComponentText(s));
        }
    }

    public static void sendPacketToPlayer(PacketBase packet, EntityPlayerMP player) {
        FlansMod.getPacketHandler().sendTo(packet, player);
    }

    public static List<EntityPlayerMP> getPlayers() {
        return MinecraftServer.func_71276_C().func_71203_ab().field_72404_b;
    }

    public String substringName(String name) {
        if (name.length() > 9) {
            name = name.substring(0, 7) + "...";
        }
        return name;
    }

    public Team getTeam(int spawnerTeamID) {
        if (!enabled || this.currentRound == null || spawnerTeamID == 0) {
            return null;
        }
        if (spawnerTeamID == 1) {
            return Team.spectators;
        }
        return this.currentRound.teams[spawnerTeamID - 2];
    }

    public TeamsMap getMapFromFullName(String string) {
        for (TeamsMap map : this.maps.values()) {
            if (!map.name.equals(string)) continue;
            return map;
        }
        return null;
    }

    static {
        voting = false;
        explosions = true;
        roundsGenerator = false;
        driveablesBreakBlocks = true;
        raiding = true;
        violence = false;
        bleeding = false;
        movieProp = false;
        bombsEnabled = true;
        shellsEnabled = true;
        bulletsEnabled = true;
        forceAdventureMode = true;
        canBreakGuns = true;
        canBreakGlass = true;
        armourDrops = true;
        vehiclesNeedFuel = true;
        overrideHunger = true;
        rviForce = false;
        weaponDrops = 1;
        mgLife = 0;
        planeLife = 0;
        vehicleLife = 0;
        mechaLove = 0;
        aaLife = 0;
        seaLevel = 63;
        planeRate = 1;
        vehicleRate = 1;
        seatRate = 1;
        rviRange = 100;
        rviRate = 5;
        scoreDisplayTime = 200;
        votingTime = 200;
        autoBalance = true;
        autoBalanceInterval = 400;
        bulletSnapshotMin = 0;
        bulletSnapshotDivisor = 50;
        bulletSnapshotMax = 250;
        autoBLTSS = false;
    }

    public static class RotationEntry {
        public TeamsMap map;
        public GameType gametype;
        public Team[] teams;

        public RotationEntry(TeamsMap m, GameType g, Team[] t) {
            this.map = m;
            this.gametype = g;
            this.teams = t;
        }
    }
}

