/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.hfr.command;

import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.CumPacket;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandXCum
extends CommandBase {
    private final List aliases = new ArrayList();

    public CommandXCum() {
        this.aliases.add("xcum");
    }

    public int compareTo(Object arg0) {
        return 0;
    }

    public String func_71517_b() {
        return "xcum";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/xcum [player] <url>";
    }

    public List func_71514_a() {
        return this.aliases;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
        if (args.length != 2) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.func_71518_a(sender)));
        } else {
            EntityPlayer player = sender.func_130014_f_().func_72924_a(args[0]);
            if (player == null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Player not found."));
                return;
            }
            PacketDispatcher.wrapper.sendTo((IMessage)new CumPacket(args[1]), (EntityPlayerMP)player);
        }
    }

    public int func_82362_a() {
        return 3;
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return p_71516_2_.length >= 1 ? CommandXCum.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z()) : null;
    }
}

