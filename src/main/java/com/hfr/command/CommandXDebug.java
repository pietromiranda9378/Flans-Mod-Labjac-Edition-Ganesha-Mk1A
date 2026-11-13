/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.hfr.command;

import com.hfr.clowder.Clowder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandXDebug
extends CommandBase {
    public String func_71517_b() {
        return "xdebug";
    }

    public int func_82362_a() {
        return 0;
    }

    public String func_71518_a(ICommandSender sender) {
        return "/xdebug <param>";
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
        if (args.length != 1) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.func_71518_a(sender)));
        } else {
            Clowder clowder = Clowder.getClowderFromPlayerName(args[0]);
            if (clowder != null) {
                Long time = clowder.members.get(args[0]);
                if (time != null) {
                    long c = System.currentTimeMillis();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    Date logout = new Date(time);
                    Date current = new Date(c);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.DARK_GRAY + "" + time + " /logout"));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.DARK_GRAY + "" + c + " /current"));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.DARK_GRAY + "========================================================="));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.DARK_GRAY + "" + sdf.format(logout) + " /logout"));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.DARK_GRAY + "" + sdf.format(current) + " /current"));
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Time not found (???)"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Clowder not found."));
            }
        }
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return p_71516_2_.length >= 1 ? CommandXDebug.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z()) : null;
    }

    public boolean func_71519_b(ICommandSender p_71519_1_) {
        return true;
    }
}

