/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.hfr.command;

import com.hfr.data.MarketData;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandXShop
extends CommandBase {
    private final List aliases = new ArrayList();

    public CommandXShop() {
        this.aliases.add("xshop");
    }

    public int compareTo(Object arg0) {
        return 0;
    }

    public String func_71517_b() {
        return "xshop";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/xshop [add|delete|help]";
    }

    public List func_71514_a() {
        return this.aliases;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        MinecraftServer minecraftserver = MinecraftServer.func_71276_C();
        EntityPlayerMP player = CommandXShop.func_71521_c((ICommandSender)sender);
        if (args.length > 0) {
            List<MarketData.Offer> offers;
            if (args[0].equals("help") || args[0].equals("man")) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "[add]: first item in hotbar is sold item, next three items are the currency"));
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "[add]: optionally, add a number as the parameter to determine the daily stock"));
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "[delete]: deletes the offer at the given index"));
            }
            if (args[0].equals("add")) {
                if (args.length < 2) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "This command requires a shop name!"));
                    return;
                }
                ItemStack[] offer = new ItemStack[4];
                for (int i = 0; i < 4; ++i) {
                    ItemStack stack = player.field_71071_by.func_70301_a(i);
                    if (stack == null) {
                        if (i == 0) {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "No offer item found!"));
                            return;
                        }
                        if (i != 1) break;
                        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "No currency items found!"));
                        return;
                    }
                    offer[i] = stack.func_77946_l();
                }
                if (offer[3] != null && offer[2].func_77973_b() == offer[3].func_77973_b() && offer[2].func_77960_j() == offer[3].func_77960_j()) {
                    offer[2].field_77994_a += offer[3].field_77994_a;
                    offer[3] = null;
                }
                if (offer[2] != null && offer[1].func_77973_b() == offer[2].func_77973_b() && offer[1].func_77960_j() == offer[2].func_77960_j()) {
                    offer[1].field_77994_a += offer[2].field_77994_a;
                    offer[2] = offer[3];
                    offer[3] = null;
                }
                MarketData data = MarketData.getData(player.field_70170_p);
                offers = data.offers.get(args[1]);
                if (offers == null) {
                    offers = new ArrayList<MarketData.Offer>();
                }
                int capacity = 0;
                if (args.length > 2) {
                    capacity = CommandXShop.func_71526_a((ICommandSender)sender, (String)args[2]);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Offer capacity is set to " + capacity + "!"));
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Offer capacity is set to infinite!"));
                }
                offers.add(new MarketData.Offer(offer, capacity));
                data.offers.put(args[1], offers);
                data.func_76185_a();
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Offer has been added to shop " + args[1] + " with index " + (offers.size() - 1) + "!"));
            }
            if (args[0].equals("delete")) {
                if (args.length < 3) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "This command requires an offer number and a shop!"));
                    return;
                }
                MarketData data = MarketData.getData(player.field_70170_p);
                int offer = CommandXShop.func_71526_a((ICommandSender)sender, (String)args[1]);
                offers = data.offers.get(args[2]);
                if (offers == null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Shop " + args[2] + " has no offers!"));
                    return;
                }
                if (offer >= offers.size() || offer < 0) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Index must be within the range of the offers!"));
                    return;
                }
                offers.remove(offer);
                data.offers.put(args[2], offers);
                data.func_76185_a();
                sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Offer has been removed!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.func_71518_a(sender)));
        }
    }

    public int func_82362_a() {
        return 3;
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return p_71516_2_.length >= 1 ? CommandXShop.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z()) : null;
    }
}

