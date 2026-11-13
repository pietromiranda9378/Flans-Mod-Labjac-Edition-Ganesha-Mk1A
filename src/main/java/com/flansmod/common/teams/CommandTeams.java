/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.network.PacketShakeRecoil;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.PlayerStats;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TeamsMap;
import com.flansmod.common.teams.TeamsRound;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandTeams
extends CommandBase {
    private static final TeamsManager teamsManager = TeamsManager.getInstance();

    public String func_71517_b() {
        return "teams";
    }

    public void func_71515_b(ICommandSender sender, String[] split) {
        if (teamsManager == null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Teams mod is broken. You will need to look at the server side logs to see what's wrong."));
            return;
        }
        if (split.length == 0 || split[0].equals("help") || split[0].equals("?")) {
            if (split.length == 2) {
                this.sendHelpInformation(sender, Integer.parseInt(split[1]));
            } else {
                this.sendHelpInformation(sender, 1);
            }
            return;
        }
        if (split[0].equals("off")) {
            CommandTeams.teamsManager.currentRound = null;
            TeamsManager.enabled = false;
            TeamsManager.messageAll("Flan's Teams Mod disabled");
            return;
        }
        if (split[0].equals("on")) {
            TeamsManager.enabled = true;
            TeamsManager.messageAll("Flan's Teams Mod enabled");
            return;
        }
        if (!TeamsManager.enabled) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("Teams mod is disabled. Try /teams on"));
            return;
        }
        if (split[0].equals("survival")) {
            TeamsManager.explosions = true;
            TeamsManager.driveablesBreakBlocks = true;
            TeamsManager.bombsEnabled = true;
            TeamsManager.bulletsEnabled = true;
            TeamsManager.forceAdventureMode = false;
            TeamsManager.overrideHunger = false;
            TeamsManager.canBreakGuns = true;
            TeamsManager.canBreakGlass = true;
            TeamsManager.armourDrops = true;
            TeamsManager.weaponDrops = 1;
            TeamsManager.vehiclesNeedFuel = true;
            TeamsManager.mechaLove = 0;
            TeamsManager.aaLife = 0;
            TeamsManager.vehicleLife = 0;
            TeamsManager.planeLife = 0;
            TeamsManager.mgLife = 0;
            TeamsManager.messageAll("Flan's Mod switching to survival presets");
            return;
        }
        if (split[0].equals("arena")) {
            TeamsManager.explosions = false;
            TeamsManager.driveablesBreakBlocks = false;
            TeamsManager.bombsEnabled = true;
            TeamsManager.bulletsEnabled = true;
            TeamsManager.forceAdventureMode = true;
            TeamsManager.overrideHunger = true;
            TeamsManager.canBreakGuns = true;
            TeamsManager.canBreakGlass = false;
            TeamsManager.armourDrops = false;
            TeamsManager.weaponDrops = 2;
            TeamsManager.vehiclesNeedFuel = false;
            TeamsManager.mechaLove = 120;
            TeamsManager.aaLife = 120;
            TeamsManager.vehicleLife = 120;
            TeamsManager.planeLife = 120;
            TeamsManager.mgLife = 120;
            TeamsManager.messageAll("Flan's Mod switching to arena mode presets");
            return;
        }
        if (split[0].equals("listGametypes")) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Showing all available gametypes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72To pick a gametype, use \"/teams setGametype <gametype>\" with the name in brackets"));
            for (GameType gametype : GameType.gameTypes.values()) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a7f" + gametype.name + " (" + gametype.shortName + ")"));
            }
            return;
        }
        if (split[0].equals("setGametype")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74To set the gametype, use \"/teams setGametype <gametype>\" with a valid gametype."));
                return;
            }
            if (split[1].equalsIgnoreCase("none")) {
                if (CommandTeams.teamsManager.currentGameType != null) {
                    CommandTeams.teamsManager.currentGameType.roundEnd();
                }
                CommandTeams.teamsManager.currentGameType = null;
                for (PlayerData data : PlayerHandler.serverSideData.values()) {
                    if (data == null) continue;
                    data.team = null;
                }
                return;
            }
            GameType gametype = GameType.getGameType(split[1]);
            if (gametype == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Invalid gametype. To see gametypes available type \"/teams listGametypes\""));
                return;
            }
            if (CommandTeams.teamsManager.currentGameType != null) {
                CommandTeams.teamsManager.currentGameType.roundEnd();
            }
            CommandTeams.teamsManager.currentGameType = gametype;
            TeamsManager.messageAll("\u00a72" + sender.func_70005_c_() + "\u00a7f changed the gametype to \u00a72" + gametype.name);
            if (CommandTeams.teamsManager.teams != null && gametype.numTeamsRequired == CommandTeams.teamsManager.teams.length) {
                TeamsManager.messageAll("\u00a7fTeams will remain the same unless altered by an op.");
            } else {
                CommandTeams.teamsManager.teams = new Team[gametype.numTeamsRequired];
                TeamsManager.messageAll("\u00a7fTeams must be reassigned for this gametype. Please wait for an op to do so.");
            }
            gametype.roundStart();
            return;
        }
        if (split[0].equals("listMaps")) {
            if (CommandTeams.teamsManager.maps == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("The map list is null"));
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Listing maps"));
            for (TeamsMap map : CommandTeams.teamsManager.maps.values()) {
                sender.func_145747_a((IChatComponent)new ChatComponentText((CommandTeams.teamsManager.currentRound != null && map == CommandTeams.teamsManager.currentRound.map ? "\u00a74" : "") + map.name + " (" + map.shortName + ")"));
            }
            return;
        }
        if (split[0].equals("addMap")) {
            if (split.length < 3) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("You need to specify a map name"));
                return;
            }
            String shortName = split[1];
            StringBuilder name = new StringBuilder(split[2]);
            for (int i = 3; i < split.length; ++i) {
                name.append(" ").append(split[i]);
            }
            CommandTeams.teamsManager.maps.put(shortName, new TeamsMap(sender.func_130014_f_(), shortName, name.toString(), null));
            sender.func_145747_a((IChatComponent)new ChatComponentText("Added new map : " + name + " (" + shortName + ")"));
            return;
        }
        if (split[0].equals("addMapWithBounds")) {
            if (split.length < 9) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("You need to specify the bound set coordinates and a map name"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams addMapWithBounds <x1> <y1> <z1> <x2> <y2> <z2> <shortName> <longName>"));
                return;
            }
            try {
                int[] mapBounds = new int[]{Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6])};
                String shortName = split[7];
                StringBuilder name = new StringBuilder(split[8]);
                for (int i = 9; i < split.length; ++i) {
                    name.append(" ").append(split[i]);
                }
                CommandTeams.teamsManager.maps.put(shortName, new TeamsMap(sender.func_130014_f_(), shortName, name.toString(), mapBounds));
                sender.func_145747_a((IChatComponent)new ChatComponentText("Added new map with bounds : " + name + " (" + shortName + ")"));
                return;
            }
            catch (Exception ex) {
                ex.printStackTrace();
                sender.func_145747_a((IChatComponent)new ChatComponentText("Syntax error"));
                return;
            }
        }
        if (split[0].equals("removeMap")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("You need to specify a map's short name"));
                return;
            }
            if (CommandTeams.teamsManager.maps.containsKey(split[1])) {
                TeamsMap removed = CommandTeams.teamsManager.maps.remove(split[1]);
                if (removed != null) {
                    removed.disableChunkLoading(sender.func_130014_f_());
                }
                teamsManager.refreshTeamChunkLoading();
                sender.func_145747_a((IChatComponent)new ChatComponentText("Removed map " + split[1]));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Map (" + split[1] + ") not found"));
            }
            return;
        }
        if (split[0].equals("setMapImage")) {
            if (split.length != 3) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams setMapImage <map shortname> <png name>"));
                return;
            }
            TeamsMap map = CommandTeams.teamsManager.maps.get(split[1]);
            if (map == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Map (" + split[1] + ") not found"));
                return;
            }
            String image = CommandTeams.sanitiseMapImageName(split[2]);
            if (image == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Map image names may only contain letters, numbers, underscores, and dashes"));
                return;
            }
            map.deployImage = image;
            sender.func_145747_a((IChatComponent)new ChatComponentText("Set deploy image for " + map.name + " (" + map.shortName + ") to " + image + ".png"));
            FlansMod.getPacketHandler().sendToAll(new PacketTeamInfo());
            return;
        }
        if (split[0].equals("setMapName") || split[0].equals("renameMap")) {
            if (split.length < 3) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams setMapName <map shortName> <display name>"));
                return;
            }
            TeamsMap map = CommandTeams.teamsManager.maps.get(split[1]);
            if (map == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Map (" + split[1] + ") not found"));
                return;
            }
            StringBuilder displayName = new StringBuilder(split[2]);
            for (int i = 3; i < split.length; ++i) {
                displayName.append(" ").append(split[i]);
            }
            String oldName = map.name;
            map.name = displayName.toString();
            sender.func_145747_a((IChatComponent)new ChatComponentText("Renamed map " + map.shortName + " from " + oldName + " to " + map.name));
            FlansMod.getPacketHandler().sendToAll(new PacketTeamInfo());
            return;
        }
        if (split[0].equals("setRound")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("You need to specify the round index (see /teams listRounds)"));
                return;
            }
            TeamsRound round = CommandTeams.teamsManager.rounds.get(Integer.parseInt(split[1]));
            if (round != null) {
                CommandTeams.teamsManager.nextRound = round;
                teamsManager.refreshTeamChunkLoading();
                TeamsManager.messageAll("\u00a72Next round will be " + round.gametype.shortName + " in " + round.map.name);
            }
            return;
        }
        if (split[0].equals("listTeams")) {
            if (CommandTeams.teamsManager.currentGameType == null || CommandTeams.teamsManager.teams == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74The gametype is not yet set. Set it by \"/teams setGametype <gametype>\""));
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Showing currently in use teams"));
            for (int i = 0; i < CommandTeams.teamsManager.teams.length; ++i) {
                Team team = CommandTeams.teamsManager.teams[i];
                if (team == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a7f" + i + " : No team"));
                    continue;
                }
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a7" + team.textColour + i + " : " + team.name + " (" + team.shortName + ")"));
            }
            return;
        }
        if (split[0].equals("listAllTeams")) {
            if (Team.teams.size() == 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74No teams available. You need a content pack that has some teams with it"));
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Showing all available teams"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72To pick these teams, use /teams setTeams <team1> <team2> with the names in brackets"));
            for (Team team : Team.teams) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a7" + team.textColour + team.name + " (" + team.shortName + ")"));
            }
            return;
        }
        if (split[0].equals("setTeams")) {
            if (CommandTeams.teamsManager.currentGameType == null || CommandTeams.teamsManager.teams == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74No gametype selected. Please select the gametype with the setGametype command"));
                return;
            }
            if (split.length - 1 != CommandTeams.teamsManager.teams.length) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Wrong number of teams given. This gametype requires " + CommandTeams.teamsManager.teams.length + " teams to work"));
                return;
            }
            Team[] teams = new Team[CommandTeams.teamsManager.teams.length];
            StringBuilder teamList = new StringBuilder();
            for (int i = 0; i < split.length - 1; ++i) {
                Team team = Team.getTeam(split[i + 1]);
                if (team == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74" + split[i + 1] + " is not a valid team"));
                    return;
                }
                for (int j = 0; j < i; ++j) {
                    if (team != teams[j]) continue;
                    sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74You may not add " + split[i + 1] + " twice"));
                    return;
                }
                teams[i] = team;
                teamList.append(i == 0 ? "" : (i == split.length - 2 ? " and " : ", ")).append("\u00a7").append(team.textColour).append(team.name).append("\u00a7f");
            }
            CommandTeams.teamsManager.teams = teams;
            TeamsManager.messageAll("\u00a72" + sender.func_70005_c_() + "\u00a7f changed the teams to be " + teamList);
            return;
        }
        if (split[0].equals("getSticks") || split[0].equals("getOpSticks") || split[0].equals("getOpKit")) {
            EntityPlayerMP player = this.getPlayer(sender.func_70005_c_());
            if (player != null) {
                player.field_71071_by.func_70441_a(new ItemStack((Item)FlansMod.opStick, 1, 0));
                player.field_71071_by.func_70441_a(new ItemStack((Item)FlansMod.opStick, 1, 1));
                player.field_71071_by.func_70441_a(new ItemStack((Item)FlansMod.opStick, 1, 2));
                player.field_71071_by.func_70441_a(new ItemStack((Item)FlansMod.opStick, 1, 3));
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Enjoy your op sticks."));
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a77The Stick of Connecting connects objects (spawners, banners etc) to bases (flagpoles etc)"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a77The Stick of Ownership sets the team that currently owns a base"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a77The Stick of Mapping sets the map that a base is currently associated with"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a77The Stick of Destruction deletes bases and team objects"));
            }
            return;
        }
        if (split[0].equalsIgnoreCase("autobalance")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.autoBalance = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Autobalance is now " + (TeamsManager.autoBalance ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("useRotation")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.voting = !Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Voting is now " + (TeamsManager.voting ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equalsIgnoreCase("stats")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <nickname>"));
                return;
            }
            PlayerStats info = PlayerStats.getPlayerStatsFromFile(split[1]);
            if (info == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Player not found/Error reading player info"));
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Username: \u00a7a" + info.nickname));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Kills: \u00a7a" + info.kills));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Deaths: \u00a7a" + info.deaths));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74K/D Ratio: \u00a7a" + (double)info.kills / (double)info.deaths));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Rank: \u00a7a" + info.rank));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Prestige: \u00a7a" + info.prestige));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74AVG: \u00a7a" + info.avg));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Max Kill Distance: \u00a7a" + info.longestKill));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Played Rounds: \u00a7a" + info.playedRounds));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Playtime: \u00a7a" + info.playTime));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74MVP Count: \u00a7a" + info.MVPCount));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Flags Captured: \u00a7a" + info.capturedFlags));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Flags Saved: \u00a7a" + info.savedFlags));
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74Vehicles Destroyed: \u00a7a" + info.vehiclesDestroyed));
            return;
        }
        if (split[0].equalsIgnoreCase("leaderboard")) {
            PlayerStats.printLeaderboardExp(sender);
            return;
        }
        if (split[0].equals("voting")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.voting = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Voting is now " + (TeamsManager.voting ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("listRounds") || split[0].equals("listRotation")) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Current Round List"));
            for (int i = 0; i < TeamsManager.getInstance().rounds.size(); ++i) {
                TeamsRound entry = TeamsManager.getInstance().rounds.get(i);
                if (entry.map == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Round had null map"));
                    return;
                }
                if (entry.gametype == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Round had null gametype"));
                    return;
                }
                StringBuilder s = new StringBuilder(i + ". " + entry.map.shortName + ", " + entry.gametype.shortName);
                if (entry == TeamsManager.getInstance().currentRound) {
                    s.insert(0, "\u00a74");
                }
                for (int j = 0; j < entry.teams.length; ++j) {
                    s.append(", ").append(entry.teams[j].shortName);
                }
                s.append(", ").append(entry.timeLimit);
                s.append(", ").append(entry.scoreLimit);
                s.append(", Pop : ").append((int)(entry.popularity * 100.0f)).append("%");
                sender.func_145747_a((IChatComponent)new ChatComponentText(s.toString()));
            }
            return;
        }
        if (split[0].equals("removeRound") || split[0].equals("removeMapFromRotation") || split[0].equals("removeFromRotation") || split[0].equals("removeRotation")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <ID>"));
                return;
            }
            int map = Integer.parseInt(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Removed map " + map + " (" + TeamsManager.getInstance().rounds.get((int)map).map.shortName + ") from rotation"));
            TeamsManager.getInstance().rounds.remove(map);
            return;
        }
        if (split[0].equals("addMapToRotation") || split[0].equals("addToRotation") || split[0].equals("addRotation") || split[0].equals("addRound")) {
            if (split.length < 8) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <Map> <Gametype> <Team1> <Team2> ... <TimeLimit> <ScoreLimit> <isNextRoundOn true/false>"));
                return;
            }
            TeamsMap map = TeamsManager.getInstance().maps.get(split[1]);
            if (map == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Could not find map : " + split[1]));
                return;
            }
            GameType gametype = GameType.getGameType(split[2]);
            if (gametype == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Could not find gametype : " + split[2]));
                return;
            }
            if (split.length != 6 + gametype.numTeamsRequired) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <Map> <Gametype> <Team1> <Team2> ... <ScoreLimit> <TimeLimit> <isNextRoundOn true/false>"));
                return;
            }
            Team[] teams = new Team[gametype.numTeamsRequired];
            for (int i = 0; i < teams.length; ++i) {
                teams[i] = Team.getTeam(split[3 + i]);
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("Added map (" + map.shortName + ") to rotation"));
            TeamsManager.getInstance().rounds.add(new TeamsRound(map, gametype, teams, Integer.parseInt(split[3 + gametype.numTeamsRequired]), Integer.parseInt(split[4 + gametype.numTeamsRequired])));
            return;
        }
        if (split[0].equals("start") || split[0].equals("begin")) {
            teamsManager.start();
            sender.func_145747_a((IChatComponent)new ChatComponentText("Started teams map rotation"));
            return;
        }
        if (split[0].equals("nextMap") || split[0].equals("next") || split[0].equals("nextRound")) {
            CommandTeams.teamsManager.roundTimeLeft = 1;
            return;
        }
        if (split[0].equals("goToMap")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <ID>"));
                return;
            }
            int prevRotation = Integer.parseInt(split[1]) - 1;
            if (prevRotation == -1) {
                prevRotation = CommandTeams.teamsManager.rotation.size() - 1;
            }
            CommandTeams.teamsManager.currentRotationEntry = prevRotation;
            teamsManager.switchToNextGameType();
            return;
        }
        if (split[0].equals("forceAdventure") || split[0].equals("forceAdventureMode")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.forceAdventureMode = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Adventure mode will " + (TeamsManager.forceAdventureMode ? "now" : "no longer") + " be forced"));
            return;
        }
        if (split[0].equals("overrideHunger") || split[0].equals("noHunger")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.overrideHunger = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Players will " + (TeamsManager.overrideHunger ? "no longer" : "now") + " get hungry during rounds"));
            return;
        }
        if (split[0].equals("explosions")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.explosions = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Expolsions are now " + (TeamsManager.explosions ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("raiding")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.raiding = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("LabJac Raiding Expolsions are now " + (TeamsManager.raiding ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("pacifism")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.violence = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Pacifism is now " + (TeamsManager.violence ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("movieProp")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.movieProp = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicle self-driving movie prop mode is now " + (TeamsManager.movieProp ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("bleeding")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.bleeding = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Blood is now " + (TeamsManager.bleeding ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("seaLevel")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <Y coord>"));
                return;
            }
            TeamsManager.seaLevel = Integer.parseInt(split[1]);
            if (TeamsManager.seaLevel > 0 && TeamsManager.seaLevel < 256) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Sea level is now considered to be " + TeamsManager.seaLevel + " meters"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Enter a proper number numbnuts"));
            }
            return;
        }
        if (split[0].equals("roundsGenerator")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.roundsGenerator = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Rounds generator are now " + (TeamsManager.roundsGenerator ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("bombs") || split[0].equals("allowBombs")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.bombsEnabled = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Bombs are now " + (TeamsManager.bombsEnabled ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("bullets") || split[0].equals("bulletsEnabled")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.bulletsEnabled = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Bullets are now " + (TeamsManager.bulletsEnabled ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("canBreakGuns")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.canBreakGuns = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("AAGuns and MGs can " + (TeamsManager.canBreakGuns ? "now" : "no longer") + " be broken"));
            return;
        }
        if (split[0].equals("canBreakGlass")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.canBreakGlass = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Glass and glowstone can " + (TeamsManager.canBreakGlass ? "now" : "no longer") + " be broken"));
            return;
        }
        if (split[0].equals("armourDrops") || split[0].equals("armorDrops")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.armourDrops = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Armour will " + (TeamsManager.armourDrops ? "now" : "no longer") + " be dropped"));
            return;
        }
        if (split[0].equals("weaponDrops")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <on/off/smart>"));
                return;
            }
            switch (split[1].toLowerCase()) {
                case "on": {
                    TeamsManager.weaponDrops = 1;
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Weapons will be dropped normally"));
                    break;
                }
                case "off": {
                    TeamsManager.weaponDrops = 0;
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Weapons will be not be dropped"));
                    break;
                }
                case "smart": {
                    TeamsManager.weaponDrops = 2;
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Smart drops enabled"));
                }
            }
            return;
        }
        if (split[0].equals("fuelNeeded")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.vehiclesNeedFuel = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicles will " + (TeamsManager.vehiclesNeedFuel ? "now" : "no longer") + " require fuel"));
            return;
        }
        if (split[0].equals("rviForce")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.rviForce = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Long range holograms will " + (TeamsManager.vehiclesNeedFuel ? "INDEED" : "NOT") + " be forced to show even at close range"));
            return;
        }
        if (split[0].equals("mgLife")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.mgLife = Integer.parseInt(split[1]);
            if (TeamsManager.mgLife > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("MGs will despawn after " + TeamsManager.mgLife + " seconds"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("MGs will not despawn"));
            }
            return;
        }
        if (split[0].equals("planeLife")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.planeLife = Integer.parseInt(split[1]);
            if (TeamsManager.planeLife > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Planes will despawn after " + TeamsManager.planeLife + " seconds"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Planes will not despawn"));
            }
            return;
        }
        if (split[0].equals("vehicleLife")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.vehicleLife = Integer.parseInt(split[1]);
            if (TeamsManager.vehicleLife > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicles will despawn after " + TeamsManager.vehicleLife + " seconds"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicles will not despawn"));
            }
            return;
        }
        if (split[0].equals("mechaLife")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.mechaLove = Integer.parseInt(split[1]);
            if (TeamsManager.mechaLove > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Mechas will despawn after " + TeamsManager.mechaLove + " seconds"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Mechas will not despawn"));
            }
            return;
        }
        if (split[0].equals("aaLife")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.aaLife = Integer.parseInt(split[1]);
            if (TeamsManager.aaLife > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("AA Guns will despawn after " + TeamsManager.aaLife + " seconds"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("AA Guns will not despawn"));
            }
            return;
        }
        if (split[0].equalsIgnoreCase("setRank")) {
            EntityPlayerMP target;
            int newRank;
            if (split.length != 2 && split.length != 3) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Usage: /ranks setRank <rank 0-30> [player]"));
                return;
            }
            try {
                newRank = Integer.parseInt(split[1]);
            }
            catch (NumberFormatException e) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Invalid number: " + split[1]));
                return;
            }
            if (newRank < 0) {
                newRank = 0;
            }
            if (newRank > 30) {
                newRank = 30;
            }
            if (split.length == 2) {
                if (!(sender instanceof EntityPlayerMP)) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Players only."));
                    return;
                }
                target = (EntityPlayerMP)sender;
            } else {
                target = MinecraftServer.func_71276_C().func_71203_ab().func_152612_a(split[2]);
                if (target == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Player not found."));
                    return;
                }
            }
            PlayerStats stats = PlayerHandler.getPlayerStats(target);
            if (stats == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Stats not loaded."));
                return;
            }
            int MAX_RANK = 30;
            stats.rank = newRank;
            stats.exp = 0;
            int n = stats.prestige * 30 + stats.rank;
            stats.totalExp = n * 1000;
            stats.savePlayerStats();
            sender.func_145747_a((IChatComponent)new ChatComponentText("Set rank of " + target.func_70005_c_() + " to " + newRank + " (totalExp = " + stats.totalExp + ")"));
            return;
        }
        if (split[0].equalsIgnoreCase("resetRank")) {
            EntityPlayerMP target;
            if (split.length != 1 && split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Usage: /ranks resetRank [player]"));
                return;
            }
            if (split.length == 1) {
                if (!(sender instanceof EntityPlayerMP)) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Players only."));
                    return;
                }
                target = (EntityPlayerMP)sender;
            } else {
                target = MinecraftServer.func_71276_C().func_71203_ab().func_152612_a(split[1]);
                if (target == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Player not found."));
                    return;
                }
            }
            PlayerStats stats = PlayerHandler.getPlayerStats(target);
            if (stats == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Stats not loaded."));
                return;
            }
            stats.rank = 0;
            stats.prestige = 0;
            stats.exp = 0;
            stats.totalExp = 0;
            stats.savePlayerStats();
            sender.func_145747_a((IChatComponent)new ChatComponentText("Reset rank/prestige for " + target.func_70005_c_()));
            return;
        }
        if (split[0].equals("planeRate")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <tickDelay>"));
                return;
            }
            TeamsManager.planeRate = Integer.parseInt(split[1]);
            if (TeamsManager.planeRate > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Planes will spam everyone with their position data every " + split[1] + " tick(s)"));
            } else {
                TeamsManager.planeRate = 1;
                sender.func_145747_a((IChatComponent)new ChatComponentText("It has to at least be 1 silly head"));
            }
            return;
        }
        if (split[0].equals("vehicleRate")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <tickDelay>"));
                return;
            }
            TeamsManager.vehicleRate = Integer.parseInt(split[1]);
            if (TeamsManager.vehicleRate > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Land/Sea vehicles will spam everyone with their position data every " + split[1] + " tick(s)"));
            } else {
                TeamsManager.vehicleRate = 1;
                sender.func_145747_a((IChatComponent)new ChatComponentText("It has to at least be 1 silly head"));
            }
            return;
        }
        if (split[0].equals("seatRate")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <tickDelay>"));
                return;
            }
            TeamsManager.seatRate = Integer.parseInt(split[1]);
            if (TeamsManager.seatRate > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Seats/turrets will spam everyone with their data every " + split[1] + " tick(s)"));
            } else {
                TeamsManager.seatRate = 1;
                sender.func_145747_a((IChatComponent)new ChatComponentText("It has to at least be 1 silly head"));
            }
            return;
        }
        if (split[0].equals("rviRate")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <tickDelay>"));
                return;
            }
            TeamsManager.rviRate = Integer.parseInt(split[1]);
            if (TeamsManager.rviRate > 0 && TeamsManager.rviRate % 2 != 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicle indicator packets will be spammed every " + split[1] + " ticks"));
            } else if (TeamsManager.rviRate % 2 == 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("It has to be an odd number or it fucks up. I changed it to every " + ++TeamsManager.rviRate + " ticks"));
            } else {
                TeamsManager.rviRate = 5;
                sender.func_145747_a((IChatComponent)new ChatComponentText("It has to at least be 1 dumb ass"));
            }
            return;
        }
        if (split[0].equals("shake")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <shake strength>"));
                return;
            }
            int strength = Integer.parseInt(split[1]);
            EntityPlayerMP player = this.getPlayer(sender.func_70005_c_());
            if (player != null) {
                PacketShakeRecoil.sendShakePacket(player.field_70165_t, player.field_70163_u, player.field_70161_v, strength, 10.0f, player.field_71093_bK);
            }
            return;
        }
        if (split[0].equals("vehiclesBreakBlocks")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.driveablesBreakBlocks = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicles will " + (TeamsManager.driveablesBreakBlocks ? "now" : "no longer") + " break blocks"));
            return;
        }
        if (split[0].equals("vehiclesCanZoom")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.allowVehicleZoom = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("Vehicles will " + (TeamsManager.allowVehicleZoom ? "now" : "no longer") + " be able to zoom"));
            return;
        }
        if (split[0].equals("scoreDisplayTime")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.scoreDisplayTime = Integer.parseInt(split[1]) * 20;
            sender.func_145747_a((IChatComponent)new ChatComponentText("Score summary menu will appear for " + TeamsManager.scoreDisplayTime / 20 + " seconds"));
            return;
        }
        if (split[0].equals("votingTime")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.votingTime = Integer.parseInt(split[1]) * 20;
            sender.func_145747_a((IChatComponent)new ChatComponentText("Voting menu will appear for " + TeamsManager.votingTime / 20 + " seconds"));
            return;
        }
        if (split[0].equalsIgnoreCase("autobalancetime")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <time>"));
                return;
            }
            TeamsManager.autoBalanceInterval = Integer.parseInt(split[1]) * 20;
            sender.func_145747_a((IChatComponent)new ChatComponentText("Autobalance will now occur every " + TeamsManager.autoBalanceInterval / 20 + " seconds"));
            return;
        }
        if (split[0].equals("setVariable")) {
            if (TeamsManager.getInstance().currentRound == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("There is no gametype to set variables for"));
                return;
            }
            if (split.length != 3) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams setVariable <variable> <value>"));
                return;
            }
            if (TeamsManager.getInstance().currentRound.gametype.setVariable(split[1], split[2])) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Set variable " + split[1] + " in gametype " + TeamsManager.getInstance().currentRound.gametype.shortName + " to " + split[2]));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Variable " + split[1] + " did not exist in gametype " + TeamsManager.getInstance().currentRound.gametype.shortName));
            }
            return;
        }
        if (split[0].equals("ping")) {
            int ping_sum = 0;
            int ping_cnt = 0;
            List<EntityPlayerMP> list = TeamsManager.getPlayers();
            for (EntityPlayer entityPlayer : list) {
                if (!(entityPlayer instanceof EntityPlayerMP)) continue;
                EntityPlayerMP pm = (EntityPlayerMP)entityPlayer;
                sender.func_145747_a((IChatComponent)new ChatComponentText("[Ping] " + pm.field_71138_i + " : " + pm.getDisplayName()));
                if (pm.field_71138_i <= 0) continue;
                ping_sum += pm.field_71138_i;
                ++ping_cnt;
            }
            if (ping_cnt > 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("[PingAverage] " + String.format("%.1f", (double)ping_sum / (double)ping_cnt)));
            }
            return;
        }
        if (split[0].equals("bltss")) {
            if (split.length != 3) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams bltss <0 ... 100> <0 ... 1000>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("Manual rewind ms = 50 * (Min + Ping / Divisor), capped by Bullet maximum rewind (ms)."));
                return;
            }
            int bmn = Integer.parseInt(split[1]);
            int bdv = Integer.parseInt(split[2]);
            if (bmn < 0) {
                bmn = 0;
            }
            if (bmn > 100) {
                bmn = 100;
            }
            if (bdv < 0) {
                bdv = 0;
            }
            if (bdv > 1000) {
                bdv = 1000;
            }
            if (TeamsManager.bulletSnapshotMin != bmn || TeamsManager.bulletSnapshotDivisor != bdv) {
                TeamsManager.bulletSnapshotMin = bmn;
                TeamsManager.bulletSnapshotDivisor = bdv;
                FlansMod.updateBltssConfig(bmn, bdv);
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("[BulletDelay] Min=" + bmn + " : Divisor=" + bdv));
            return;
        }
        if (split[0].equals("autoBLTSS")) {
            if (split.length != 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /teams " + split[0] + " <true/false>"));
                return;
            }
            TeamsManager.autoBLTSS = Boolean.parseBoolean(split[1]);
            sender.func_145747_a((IChatComponent)new ChatComponentText("[BulletDelay] Per-shooter automatic rewind " + (TeamsManager.autoBLTSS ? "enabled" : "disabled")));
            return;
        }
        if (split[0].equals("showbltss")) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("[BulletDelay] Min=" + TeamsManager.bulletSnapshotMin + " : Divisor=" + TeamsManager.bulletSnapshotDivisor + " : MaxMs=" + TeamsManager.bulletSnapshotMax + " : PerShooterAuto=" + TeamsManager.autoBLTSS));
            return;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText(split[0] + " is not a valid teams command. Try /teams help"));
    }

    public List func_71516_a(ICommandSender sender, String[] prm) {
        if (prm.length <= 1) {
            return CommandTeams.func_71530_a((String[])prm, (String[])new String[]{"help", "off", "arena", "autobalance", "autobalancetime", "survival", "getSticks", "listGametypes", "setGametype", "listAllTeams", "listTeams", "listAllTeams", "setTeams", "addMap", "addMapWithBounds", "listMaps", "removeMap", "setMapName", "renameMap", "setMap", "setMapImage", "useRotation", "voting", "addRound", "listRounds", "removeRound", "nextMap", "goToMap", "votingTime", "scoreDisplayTime", "setVariable", "forceAdventure", "overrideHunger", "explosions", "roundsGenerator", "canBreakGuns", "canBreakGlass", "armourDrops", "weaponDrops", "fuelNeeded", "mgLife", "planeLife", "vehicleLife", "aaLife", "setRank", "resetRank", "vehiclesBreakBlocks", "ping", "bltss", "showbltss", "vehiclesCanZoom", "leaderboard", "stats"});
        }
        return null;
    }

    private void sendHelpInformation(ICommandSender sender, int page) {
        if (page > 4 || page < 1) {
            ChatComponentText text = new ChatComponentText("Invalid help page, should be in the range (1-4)");
            text.func_150256_b().func_150238_a(EnumChatFormatting.RED);
            sender.func_145747_a((IChatComponent)text);
            return;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Listing teams commands \u00a7f[Page " + page + " of 4]"));
        switch (page) {
            case 1: {
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams help [page]"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams off"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams arena"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams survival"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams getSticks"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams listGametypes"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams setGametype <name>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams listAllTeams"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams listTeams"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams addMap <shortName> <longName>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams addMapWithBounds <x1> <y1> <z1> <x2> <y2> <z2> <shortName> <longName>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams listMaps"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams removeMap <shortName>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams setMapName <shortName> <display name>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams setMapImage <map shortName> <png name>"));
                break;
            }
            case 2: {
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams useRotation <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams voting <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams addRound <map> <gametype> <team1> <team2> <TimeLimit> <ScoreLimit> <isNextRoundOn true/false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams listRounds"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams removeRound <ID>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams nextMap"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams votingTime <time>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams scoreDisplayTime <time>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams pacifism <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams raiding <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams seaLevel <Y coordinate>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams bleeding <true / false>"));
                break;
            }
            case 3: {
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams setVariable <variable> <value>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams forceAdventure <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams overrideHunger <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams explosions <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams roundsGenerator <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams canBreakGuns <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams canBreakGlass <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams armourDrops <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams weaponDrops <off / on / smart>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams fuelNeeded <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams mgLife <time>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams planeLife <time>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams vehicleLife <time>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams aaLife <time>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams autobalance <true / false>"));
                break;
            }
            case 4: {
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams vehiclesBreakBlocks <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams ping <PlayerName>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams bltss <0 ... 100> <0 ... 1000>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams showbltss"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams vehiclesCanZoom <true / false>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams leaderboard"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams stats <nickname>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams planeRate <ticks>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams vehicleRate <ticks>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams seatRate <ticks>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams rviRate <ticks>"));
                sender.func_145747_a((IChatComponent)new ChatComponentText("/teams rviForce <true / false>"));
            }
        }
    }

    private EntityPlayerMP getPlayer(String name) {
        return MinecraftServer.func_71276_C().func_71203_ab().func_152612_a(name);
    }

    private static String sanitiseMapImageName(String imageName) {
        if (imageName == null) {
            return null;
        }
        String image = imageName.trim();
        if (image.toLowerCase().endsWith(".png")) {
            image = image.substring(0, image.length() - 4);
        }
        if (image.length() == 0) {
            return null;
        }
        for (int i = 0; i < image.length(); ++i) {
            char c = image.charAt(i);
            if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '_' || c == '-') continue;
            return null;
        }
        return image;
    }

    public String func_71518_a(ICommandSender icommandsender) {
        return "Try \"/teams help\"";
    }
}

