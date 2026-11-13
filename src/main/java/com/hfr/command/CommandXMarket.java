/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.hfr.command;

import com.hfr.data.StockData;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandXMarket
extends CommandBase {
    private final List aliases = new ArrayList();

    public CommandXMarket() {
        this.aliases.add("xmarket");
    }

    public int compareTo(Object arg0) {
        return 0;
    }

    public String func_71517_b() {
        return "xmarket";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/xmarket [setstock|triggerstock|setshares|getshares]";
    }

    public List func_71514_a() {
        return this.aliases;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
        if (args.length > 0) {
            StockData data = StockData.getData(sender.func_130014_f_());
            if (args[0].equals("setstock")) {
                if (args.length != 3) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "/xmarket setstock [shortname] [value]"));
                } else {
                    StockData.Stock setstock = data.getStockByShort(args[1]);
                    if (setstock == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + args[1] + "' is not a valid stock!"));
                        return;
                    }
                    float setamount = (float)CommandXMarket.func_82363_b((ICommandSender)sender, (String)args[2]);
                    if (setamount > 0.0f && setamount < 100.0f) {
                        setstock.value[14] = setamount;
                        data.func_76185_a();
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN + "" + args[1] + " has been set to " + setamount + "!"));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + setamount + "' is out of range or invalid!"));
                    }
                }
            } else if (args[0].equals("triggerstock")) {
                if (args.length != 3) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "/xmarket triggerstock [shortname] [N|U2|U1|D1|D2]"));
                } else {
                    StockData.Stock triggerstock = data.getStockByShort(args[1]);
                    if (triggerstock == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + args[1] + "' is not a valid stock!"));
                        return;
                    }
                    StockData.EnumStockPhase phase = StockData.EnumStockPhase.valueOf(args[2]);
                    if (phase != null) {
                        triggerstock.phase = phase;
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN + "" + args[1] + "'s phase has been set to " + args[2] + "!"));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + args[2] + "' is not a valid phase!"));
                    }
                }
            } else if (args[0].equals("setshares")) {
                if (args.length != 4) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "/xmarket setshares [shortname] [player] [amount]"));
                } else {
                    StockData.Stock setshares = data.getStockByShort(args[1]);
                    if (setshares == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + args[1] + "' is not a valid stock!"));
                        return;
                    }
                    EntityPlayerMP target = minecraftserver.func_71203_ab().func_152612_a(args[2]);
                    if (target == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Player not found."));
                        return;
                    }
                    int shares = CommandXMarket.func_71526_a((ICommandSender)sender, (String)args[3]);
                    if (shares < 0) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + shares + "' is out of range or invalid!"));
                        return;
                    }
                    data.setShares(target.getDisplayName(), setshares, shares);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN + "Player " + target.getDisplayName() + "'s shares of " + setshares.shortname + " have been set to " + shares + "!"));
                }
            } else if (args[0].equals("getshares")) {
                if (args.length != 3) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "/xmarket getshares [shortname] [player]"));
                } else {
                    StockData.Stock getshares = data.getStockByShort(args[1]);
                    if (getshares == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "'" + args[1] + "' is not a valid stock!"));
                        return;
                    }
                    EntityPlayerMP target = minecraftserver.func_71203_ab().func_152612_a(args[2]);
                    if (target == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Player not found."));
                        return;
                    }
                    int shares = data.getShares(target.getDisplayName(), getshares);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN + "Player " + target.getDisplayName() + " owns " + shares + " shares of " + getshares.shortname + "!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.func_71518_a(sender)));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.func_71518_a(sender)));
        }
    }

    public int func_82362_a() {
        return 3;
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return p_71516_2_.length >= 1 ? CommandXMarket.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z()) : null;
    }
}

