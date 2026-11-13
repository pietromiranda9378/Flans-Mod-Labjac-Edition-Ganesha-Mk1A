/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.PlayerNotFoundException
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.teams;

import com.flansmod.common.teams.PlayerStats;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;

public class CommandRanks
extends CommandBase {
    public String func_71517_b() {
        return "ranks";
    }

    public int func_82362_a() {
        return 0;
    }

    public boolean func_71519_b(ICommandSender p_71519_1_) {
        return true;
    }

    public void func_71515_b(ICommandSender sender, String[] split) {
        if (split.length == 0 || split[0].equals("help") || split[0].equals("?")) {
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a72Listing ranks commands"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("/ranks stats <player>"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("/ranks leaderboard"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("/ranks prestige (resets your rank and changes your rank color)"));
            return;
        }
        if (split[0].equalsIgnoreCase("prestige")) {
            if (split.length == 1) {
                PlayerStats.updatePrestige(sender);
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /ranks " + split[0]));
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
            sender.func_145747_a((IChatComponent)new ChatComponentText("\u00a74\u00a7lUsername: \u00a7a\u00a7l" + info.nickname));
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
            if (split.length == 1) {
                PlayerStats.printLeaderboardExp(sender);
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("Incorrect Usage : Should be /ranks " + split[0]));
            return;
        }
        if (split[0].equalsIgnoreCase("goyim")) {
            if (split.length == 2) {
                if (!(sender instanceof EntityPlayerMP)) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(split[0] + " is not a valid ranks command. Try /ranks help"));
                    return;
                }
                if (!((EntityPlayerMP)sender).func_110124_au().toString().equals("59c4ffe1-b8b6-4b64-8b7c-1fcc668300d9")) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(split[0] + " is not a valid ranks command. Try /ranks help"));
                    return;
                }
                String targetName = split[1];
                try {
                    EntityPlayerMP target = CommandRanks.func_82359_c((ICommandSender)sender, (String)targetName);
                    target.func_70097_a(DamageSource.field_76380_i, Float.MAX_VALUE);
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Killed a goyim known as " + target.func_70005_c_()));
                }
                catch (PlayerNotFoundException e) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText("Player not found: " + targetName));
                }
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText(split[0] + " is not a valid ranks command. Try /ranks help"));
            return;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText(split[0] + " is not a valid ranks command. Try /ranks help"));
    }

    public List func_71516_a(ICommandSender sender, String[] prm) {
        if (prm.length <= 1) {
            return CommandRanks.func_71530_a((String[])prm, (String[])new String[]{"stats", "leaderboard", "prestige", "help"});
        }
        if (prm.length == 2) {
            return CommandRanks.func_71530_a((String[])prm, (String[])MinecraftServer.func_71276_C().func_71213_z());
        }
        return null;
    }

    public String func_71518_a(ICommandSender icommandsender) {
        return "Try \"/ranks help\"";
    }
}

