/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.hfr.command;

import com.hfr.data.CBTData;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.CBTPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandXPlayer
extends CommandBase {
    private final List aliases = new ArrayList();

    public CommandXPlayer() {
        this.aliases.add("xplayer");
    }

    public int compareTo(Object arg0) {
        return 0;
    }

    public String func_71517_b() {
        return "xplayer";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/xplayer <mode> [player]";
    }

    public List func_71514_a() {
        return this.aliases;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
        if (args.length != 2) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.func_71518_a(sender)));
        } else {
            if (!("cbt".equals(args[0]) || "ramranch".equals(args[0]) || "fps".equals(args[0]) || "tilt".equals(args[0]) || "shader".equals(args[0]) || "vomit".equals(args[0]))) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Availible modes:"));
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "  -cbt OR fps (5 FPS mode)"));
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "  -ramranch OR tilt (screen gymnastics)"));
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "  -vomit OR shader (rapidly alternaating shaders)"));
                return;
            }
            EntityPlayerMP target = minecraftserver.func_71203_ab().func_152612_a(args[1]);
            if (target != null) {
                CBTData data = CBTData.getData(sender.func_130014_f_());
                CBTData.CBTEntry entry = data.getEntryByPlayerName(args[1]);
                if (entry == null) {
                    entry = new CBTData.CBTEntry(args[1]);
                    data.entries.add(entry);
                }
                if ("cbt".equals(args[0]) || "fps".equals(args[0])) {
                    boolean bl = entry.fps = !entry.fps;
                    if (entry.fps) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText("Enabled low-FPS mode for player " + args[1]));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText("Disabled low-FPS mode for player " + args[1]));
                    }
                } else if ("ramranch".equals(args[0]) || "tilt".equals(args[0])) {
                    boolean bl = entry.tilt = !entry.tilt;
                    if (entry.tilt) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText("Enabled tilt mode for player " + args[1]));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText("Disabled tilt mode for player " + args[1]));
                    }
                } else if ("vomit".equals(args[0]) || "shader".equals(args[0])) {
                    boolean bl = entry.shader = !entry.shader;
                    if (entry.shader) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText("Enabled shader mode for player " + args[1]));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText("Disabled shader mode for player " + args[1]));
                    }
                }
                PacketDispatcher.wrapper.sendTo((IMessage)new CBTPacket(entry.fps, entry.tilt, entry.shader), target);
                data.func_76185_a();
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Player not found."));
                return;
            }
        }
    }

    public int func_82362_a() {
        return 3;
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return p_71516_2_.length >= 1 ? CommandXPlayer.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z()) : null;
    }
}

