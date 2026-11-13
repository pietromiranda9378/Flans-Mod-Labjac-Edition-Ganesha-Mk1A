/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.hfr.command;

import com.hfr.clowder.Clowder;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.PlayerDataPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandClowderChat
extends CommandBase {
    public static final String CHAT_KEY = "clowderChat";
    public static final String MUTE_KEY = "clowderMute";
    public static final String ERROR = EnumChatFormatting.RED.toString();
    public static final String CRITICAL = EnumChatFormatting.DARK_RED.toString();
    public static final String TITLE = EnumChatFormatting.GOLD.toString();
    public static final String LIST = EnumChatFormatting.BLUE.toString();
    public static final String HELP = EnumChatFormatting.DARK_GREEN.toString();
    public static final String INFO = EnumChatFormatting.GREEN.toString();
    public static final String COMMAND = EnumChatFormatting.RED.toString();
    public static final String COMMAND_LEADER = EnumChatFormatting.DARK_RED.toString();
    public static final String COMMAND_ADMIN = EnumChatFormatting.DARK_PURPLE.toString();

    public String func_71517_b() {
        return "cc";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/cc <message>";
    }

    public int func_82362_a() {
        return 0;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        EntityPlayerMP player = CommandClowderChat.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder == null) {
            player.getEntityData().func_74768_a(CHAT_KEY, 0);
            sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "You are not in any faction, chat settings have been reset!"));
            return;
        }
        if (args.length > 0) {
            if (args[0].equals("public") || args[0].equals("p")) {
                player.getEntityData().func_74768_a(CHAT_KEY, 0);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Chat mode set to public!"));
                return;
            }
            if (args[0].equals("faction") || args[0].equals("f")) {
                player.getEntityData().func_74768_a(CHAT_KEY, 1);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Chat mode set to faction!"));
                return;
            }
            if (args[0].equals("alliance") || args[0].equals("a")) {
                player.getEntityData().func_74768_a(CHAT_KEY, 2);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Chat mode set to alliance!"));
                return;
            }
            if (args[0].equals("mute") || args[0].equals("m")) {
                player.getEntityData().func_74768_a(MUTE_KEY, 1);
                PacketDispatcher.wrapper.sendTo((IMessage)new PlayerDataPacket(MUTE_KEY, 1), player);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Public chat has been muted!"));
                return;
            }
            if (args[0].equals("unmute") || args[0].equals("u")) {
                PacketDispatcher.wrapper.sendTo((IMessage)new PlayerDataPacket(MUTE_KEY, 0), player);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Public chat has been unmuted!"));
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "Invalid arguments!"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "Try: 'public', 'faction', 'alliance' or none"));
            return;
        }
        int mode = player.getEntityData().func_74762_e(CHAT_KEY);
        if (mode == 0) {
            player.getEntityData().func_74768_a(CHAT_KEY, 1);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Chat mode set to faction!"));
            return;
        }
        if (mode == 1) {
            player.getEntityData().func_74768_a(CHAT_KEY, 2);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Chat mode set to alliance!"));
            return;
        }
        if (mode == 2) {
            player.getEntityData().func_74768_a(CHAT_KEY, 0);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Chat mode set to public!"));
            return;
        }
    }
}

