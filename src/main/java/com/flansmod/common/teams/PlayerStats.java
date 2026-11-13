/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.network.PacketRankUp;
import cpw.mods.fml.relauncher.Side;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class PlayerStats {
    public UUID playerID;
    public String nickname = "NaN";
    public int kills = 0;
    public int deaths = 0;
    public int exp = 0;
    public int totalExp = 0;
    public int rank = 0;
    public int prestige = 0;
    public double avg = 0.0;
    public double longestKill = 0.0;
    public int playedRounds = 0;
    public double playTime = 0.0;
    public int MVPCount = 0;
    public int capturedFlags = 0;
    public int savedFlags = 0;
    public int vehiclesDestroyed = 0;
    private boolean dirty;

    public PlayerStats(EntityPlayerMP player) {
        this(player.func_110124_au(), player.func_70005_c_());
    }

    private PlayerStats() {
    }

    private PlayerStats(UUID uuid, String name) {
        this.playerID = uuid;
        this.nickname = name;
        this.dirty = true;
    }

    public static synchronized PlayerStats getOrCreate(EntityPlayerMP player) {
        PlayerStats stats = PlayerHandler.serverSidePlayerStats.get(player.func_70005_c_());
        if (stats == null) {
            stats = PlayerStats.getPlayerStatsByUUID(player.func_110124_au());
        }
        if (stats == null) {
            stats = new PlayerStats(player.func_110124_au(), player.func_70005_c_());
        }
        String previousName = stats.nickname;
        stats.playerID = player.func_110124_au();
        stats.nickname = player.func_70005_c_();
        if (previousName != null && !previousName.equals(stats.nickname)) {
            PlayerHandler.serverSidePlayerStats.remove(previousName);
        }
        PlayerHandler.serverSidePlayerStats.put(stats.nickname, stats);
        return stats;
    }

    public static synchronized PlayerStats getPlayerStatsFromFile(String name) {
        PlayerStats stats = PlayerHandler.serverSidePlayerStats.get(name);
        if (stats != null) {
            return stats;
        }
        for (PlayerStats playerStats : PlayerHandler.serverSidePlayerStats.values()) {
            if (playerStats.nickname == null || !playerStats.nickname.equalsIgnoreCase(name)) continue;
            return playerStats;
        }
        for (PlayerStats playerStats : PlayerHandler.serverSidePlayerStats.values()) {
            if (playerStats.nickname == null || !playerStats.nickname.toLowerCase().startsWith(name.toLowerCase())) continue;
            return playerStats;
        }
        return null;
    }

    public static synchronized List<PlayerStats> getAllPlayersStats() {
        return new ArrayList<PlayerStats>(PlayerHandler.serverSidePlayerStats.values());
    }

    public static synchronized void readAllFromNBT(NBTTagList list) {
        PlayerHandler.serverSidePlayerStats.clear();
        if (list != null) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                PlayerStats stats = new PlayerStats();
                stats.readFromNBT(list.func_150305_b(i));
                stats.dirty = false;
                PlayerHandler.serverSidePlayerStats.put(stats.nickname, stats);
            }
        }
    }

    public static synchronized NBTTagList writeAllToNBT() {
        NBTTagList list = new NBTTagList();
        for (PlayerStats stats : PlayerHandler.serverSidePlayerStats.values()) {
            NBTTagCompound tags = new NBTTagCompound();
            stats.writeToNBT(tags);
            list.func_74742_a((NBTBase)tags);
            stats.dirty = false;
        }
        return list;
    }

    public static synchronized void saveDirtyStats() {
    }

    public EntityPlayerMP getPlayer(String username) {
        return MinecraftServer.func_71276_C().func_71203_ab().func_152612_a(username);
    }

    public void savePlayerStats() {
        this.markDirty();
    }

    public void addExp(float amount) {
        int expToAdd = Math.max(0, (int)amount);
        this.exp += expToAdd;
        this.totalExp += expToAdd;
        while (this.exp >= 1000 && this.rank < 30) {
            int oldRank = this.rank++;
            this.exp -= 1000;
            EntityPlayerMP player = this.getPlayer(this.nickname);
            if (player == null) continue;
            FlansMod.getPacketHandler().sendTo(new PacketRankUp(oldRank, this.rank, this.prestige), player);
        }
        if (this.rank > 30) {
            this.rank = 30;
        }
        this.markDirty();
    }

    public void updateLongestKill(float distance) {
        this.addExp(distance / 10.0f);
        if ((double)distance > this.longestKill) {
            this.longestKill = distance;
            this.markDirty();
        }
    }

    public void updateAVG() {
        this.avg = this.playedRounds == 0 ? 0.0 : (double)this.kills / (double)this.playedRounds;
        this.markDirty();
    }

    public static void updatePrestige(ICommandSender sender) {
        if (!(sender instanceof EntityPlayerMP)) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Players only."));
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)sender;
        PlayerStats stats = PlayerHandler.getPlayerStats(player, Side.SERVER);
        if (stats == null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Stats not loaded."));
            return;
        }
        if (stats.rank < 30) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a7cYou must first reach rank 30 to gain prestige."));
            return;
        }
        ++stats.prestige;
        stats.rank = 0;
        stats.exp = 0;
        if (stats.prestige > 5) {
            stats.prestige = 5;
        }
        stats.markDirty();
        sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a7cYour rank has been reset to 0"));
        sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a76Prestiged! New prestige: " + stats.prestige));
    }

    public static void printLeaderboardExp(ICommandSender sender) {
        List<PlayerStats> statsList = PlayerStats.getAllPlayersStats();
        Collections.sort(statsList, new Comparator<PlayerStats>(){

            @Override
            public int compare(PlayerStats a, PlayerStats b) {
                return b.totalExp - a.totalExp;
            }
        });
        for (int i = 0; i < statsList.size() && i < 10; ++i) {
            String prefix;
            PlayerStats stats = statsList.get(i);
            switch (i) {
                case 0: {
                    prefix = "\u00a76\u00a7l1. ";
                    break;
                }
                case 1: {
                    prefix = "\u00a74\u00a7l2. ";
                    break;
                }
                case 2: {
                    prefix = "\u00a7a\u00a7l3. ";
                    break;
                }
                default: {
                    prefix = "\u00a7l" + (i + 1) + ". ";
                }
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText(prefix + stats.nickname + " - Rank " + stats.rank + " (" + stats.totalExp + " Exp)"));
        }
    }

    public static int getPlayerLvl(EntityPlayerMP player) {
        PlayerStats stats = PlayerStats.getOrCreate(player);
        return stats.rank;
    }

    public static int getPlayerPrestige(EntityPlayerMP player) {
        PlayerStats stats = PlayerStats.getOrCreate(player);
        return stats.prestige;
    }

    public static int[] getRankPrestige(String name) {
        PlayerStats stats = PlayerStats.getPlayerStatsFromFile(name);
        if (stats == null) {
            return new int[]{0, 0, 0};
        }
        return new int[]{stats.rank, stats.prestige, stats.exp};
    }

    public void readFromNBT(NBTTagCompound tags) {
        if (tags.func_74764_b("UUIDMost") && tags.func_74764_b("UUIDLeast")) {
            this.playerID = new UUID(tags.func_74763_f("UUIDMost"), tags.func_74763_f("UUIDLeast"));
        }
        this.nickname = tags.func_74779_i("Nickname");
        this.kills = tags.func_74762_e("Kills");
        this.deaths = tags.func_74762_e("Deaths");
        this.exp = tags.func_74762_e("Exp");
        this.totalExp = tags.func_74762_e("Total Exp");
        this.rank = tags.func_74762_e("Rank");
        this.prestige = tags.func_74762_e("Prestige");
        this.avg = tags.func_74769_h("AVG");
        this.longestKill = tags.func_74769_h("Longest Kill");
        this.playedRounds = tags.func_74762_e("Rounds Played");
        this.playTime = tags.func_74769_h("Play Time");
        this.MVPCount = tags.func_74762_e("MVP Count");
        this.capturedFlags = tags.func_74762_e("Flags Captured");
        this.savedFlags = tags.func_74762_e("Flags Saved");
        this.vehiclesDestroyed = tags.func_74762_e("Vehicles Destroyed");
    }

    public void writeToNBT(NBTTagCompound tags) {
        if (this.playerID != null) {
            tags.func_74772_a("UUIDMost", this.playerID.getMostSignificantBits());
            tags.func_74772_a("UUIDLeast", this.playerID.getLeastSignificantBits());
        }
        tags.func_74778_a("Nickname", this.nickname);
        tags.func_74768_a("Kills", this.kills);
        tags.func_74768_a("Deaths", this.deaths);
        tags.func_74768_a("Exp", this.exp);
        tags.func_74768_a("Total Exp", this.totalExp);
        tags.func_74768_a("Rank", this.rank);
        tags.func_74768_a("Prestige", this.prestige);
        tags.func_74780_a("AVG", this.avg);
        tags.func_74780_a("Longest Kill", this.longestKill);
        tags.func_74768_a("Rounds Played", this.playedRounds);
        tags.func_74780_a("Play Time", this.playTime);
        tags.func_74768_a("MVP Count", this.MVPCount);
        tags.func_74768_a("Flags Captured", this.capturedFlags);
        tags.func_74768_a("Flags Saved", this.savedFlags);
        tags.func_74768_a("Vehicles Destroyed", this.vehiclesDestroyed);
    }

    private void markDirty() {
        this.dirty = true;
    }

    private static PlayerStats getPlayerStatsByUUID(UUID playerID) {
        for (PlayerStats stats : PlayerHandler.serverSidePlayerStats.values()) {
            if (stats.playerID == null || !stats.playerID.equals(playerID)) continue;
            return stats;
        }
        return null;
    }
}

