/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.Event
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 *  net.minecraftforge.common.MinecraftForge
 */
package com.hfr.command;

import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.clowder.events.ClowderPropertyChangedEvent;
import com.hfr.command.CommandClowder;
import com.hfr.data.ClowderData;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.ClowderFlagPacket;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import com.hfr.util.ParserUtil;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;

public class CommandClowderAdmin
extends CommandBase {
    private static final ClowderTerritory.CoordPair wbpospos = new ClowderTerritory.CoordPair(4274, 1335);
    private static final ClowderTerritory.CoordPair wbnegneg = new ClowderTerritory.CoordPair(2278, 4);
    public static final String ERROR = EnumChatFormatting.RED.toString();
    public static final String CRITICAL = EnumChatFormatting.DARK_RED.toString();
    public static final String TITLE = EnumChatFormatting.GOLD.toString();
    public static final String LIST = EnumChatFormatting.BLUE.toString();
    public static final String HELP = EnumChatFormatting.DARK_GREEN.toString();
    public static final String INFO = EnumChatFormatting.GREEN.toString();
    public static final String COMMAND = EnumChatFormatting.RED.toString();
    public static final String COMMAND_LEADER = EnumChatFormatting.DARK_RED.toString();
    public static final String COMMAND_ADMIN = EnumChatFormatting.DARK_PURPLE.toString();

    private boolean insideBorders(ClowderTerritory.CoordPair flagLoc) {
        return flagLoc.x >= CommandClowderAdmin.wbnegneg.x && flagLoc.x <= CommandClowderAdmin.wbpospos.x && flagLoc.z >= CommandClowderAdmin.wbnegneg.z && flagLoc.z <= CommandClowderAdmin.wbpospos.z;
    }

    public String func_71517_b() {
        return "xclowder";
    }

    public List func_71514_a() {
        return new ArrayList(){
            {
                this.add("xclowder");
                this.add("xc");
            }
        };
    }

    public String func_71518_a(ICommandSender sender) {
        return "/xclowder help";
    }

    public int func_82362_a() {
        return 3;
    }

    public void func_71515_b(ICommandSender sender, String[] args) {
        String cmd;
        if (sender.func_130014_f_().field_73011_w.field_76574_g != 0) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "Critical error: CatFac only works in overworld!!"));
        }
        if (Clowder.clowders.size() == 0) {
            ClowderData.getData(sender.func_130014_f_());
        }
        if (args.length < 1) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + this.func_71518_a(sender)));
            return;
        }
        switch (cmd = args[0].toLowerCase()) {
            case "addmoney": {
                if (args.length <= 1) break;
                this.cmdAddMoney(sender, args[1], args[2]);
                break;
            }
            case "retreatban": {
                if (args.length > 2) {
                    this.cmdRetreatBan(sender, args[1], args[2]);
                }
            }
            case "rename": {
                if (args.length <= 1) break;
                this.cmdRename(sender, args[1]);
                break;
            }
            case "man": 
            case "help": {
                if (args.length > 1) {
                    this.cmdHelp(sender, args[1]);
                    break;
                }
                this.cmdHelp(sender, "1");
                break;
            }
            case "color": {
                if (args.length <= 1) break;
                this.cmdColor(sender, args[1]);
                break;
            }
            case "fj": 
            case "forcejoin": {
                if (args.length <= 1) break;
                this.cmdForcejoin(sender, args[1]);
                break;
            }
            case "lib": 
            case "liberate": {
                if (args.length <= 1) break;
                this.cmdLiberate(sender, args[1]);
                break;
            }
            case "fd": 
            case "forcedisband": {
                if (args.length <= 1) break;
                this.cmdForcedisband(sender, args[1]);
                break;
            }
            case "cr": 
            case "create": {
                if (args.length <= 1) break;
                CommandClowderAdmin.cmdCreate(sender, args[1], args[2]);
                break;
            }
            case "hi": 
            case "hijack": {
                this.cmdHijack(sender);
                break;
            }
            case "updateprestige": {
                this.cmdUpdatePrestige(sender);
                break;
            }
            case "updatewar": {
                this.cmdUpdateWar(sender);
                break;
            }
            case "updatewarten": {
                this.cmdUpdateWarTen(sender);
                break;
            }
            case "deldat": 
            case "deletedata": {
                this.cmdDeletedata(sender);
                break;
            }
            case "sc": 
            case "setclaim": {
                if (args.length <= 3) break;
                this.cmdSetclaim(sender, args[1], args[2], args[3]);
                break;
            }
            case "ap": 
            case "addprestige": {
                if (args.length <= 2) break;
                this.cmdAddPrestige(sender, args[1], args[2]);
                break;
            }
            case "ag": 
            case "addgen": {
                if (args.length <= 2) break;
                this.cmdAddGen(sender, args[1], args[2]);
                break;
            }
            case "fv": 
            case "forcevassal": {
                if (args.length <= 2) break;
                this.cmdForceVassal(sender, args[1], args[2]);
                break;
            }
            case "fw": 
            case "forcewar": {
                if (args.length <= 2) break;
                this.cmdForceWar(sender, args[1], args[2]);
                break;
            }
            case "xcolor": {
                if (args.length <= 2) break;
                this.cmdColor(sender, args[1], args[2]);
                break;
            }
            case "pussy": {
                if (args.length <= 1) break;
                this.cmdPussy(sender, args[1]);
                break;
            }
            case "skirmishreset": {
                if (args.length <= 1) break;
                this.cmdSkirmishReset(sender, args[1]);
                break;
            }
            case "protectland": {
                if (args.length <= 1) break;
                this.cmdProtectLand(sender, args[1]);
                break;
            }
            case "unprotectland": {
                if (args.length <= 1) break;
                this.cmdUnprotectLand(sender, args[1]);
                break;
            }
            case "resetcounter": {
                if (args.length <= 1) break;
                this.cmdResetCounter(sender, args[1]);
                break;
            }
            case "forceonline": {
                if (args.length <= 1) break;
                this.cmdForceOnline(sender, args[1]);
                break;
            }
            case "treatybreak": {
                if (args.length <= 1) break;
                this.cmdTreatyBreak(sender, args[1]);
                break;
            }
            case "warday": {
                this.cmdTotalenKrieg(sender);
                break;
            }
            case "pacify": {
                this.cmdBritain(sender);
                break;
            }
            case "britain": {
                this.cmdGreatBritain(sender);
                break;
            }
            case "info": {
                if (args.length > 1) {
                    this.cmdInfo(sender, args[1]);
                    break;
                }
                this.cmdInfo(sender, null);
                break;
            }
            default: {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + this.func_71518_a(sender)));
            }
        }
    }

    private void cmdAddMoney(ICommandSender sender, String name, String amount) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(name);
        int am = CommandClowderAdmin.func_71526_a((ICommandSender)sender, (String)amount);
        if (clowder != null) {
            clowder.addMoney(am, player.field_70170_p);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Added " + am + " money to faction " + clowder.getDecoratedName() + "!"));
            System.out.println(sender.func_70005_c_() + "Added " + am + " money to faction " + clowder.getDecoratedName());
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no faction with this name!"));
        }
    }

    private void cmdRetreatBan(ICommandSender sender, String nameFac, String timeS) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(nameFac);
        int time = CommandClowderAdmin.func_71526_a((ICommandSender)sender, (String)timeS);
        if (time >= 0) {
            clowder.retreatBan = time;
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + nameFac + "'s retreat ban has been set to " + time + " minutes!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder name!"));
        }
    }

    private void cmdRename(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (Clowder.getClowderFromName(name) == null) {
                if (clowder.suzerain == null) {
                    if (clowder.getPrestige() > (float)MainRegistry.renameCost) {
                        if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                            clowder.addPrestige(-MainRegistry.renameCost, player.field_70170_p);
                            MinecraftForge.EVENT_BUS.post((Event)new ClowderPropertyChangedEvent(player.field_70170_p, clowder, clowder.name, name));
                            clowder.rename(name, (EntityPlayer)player);
                            clowder.save(player.field_70170_p);
                            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Renamed faction to " + name + " for " + MainRegistry.renameCost + " prestige!"));
                            PacketDispatcher.wrapper.sendTo((IMessage)new ClowderFlagPacket(clowder, ""), player);
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to rename this faction!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You need at least " + MainRegistry.renameCost + " prestige to change the clowder name!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Tributaries cannot change their name"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This name is already taken!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any faction!"));
        }
    }

    private void cmdHelp(ICommandSender sender, String page) {
        int p = CommandClowderAdmin.func_71526_a((ICommandSender)sender, (String)page);
        int pages = 2;
        if (p < 1 || p > pages) {
            p = 1;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText(HELP + "/clowder [command] <args...> {optional args...}"));
        sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Commands [" + p + "/" + pages + "]:"));
        if (p == 1) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-forcejoin <name>" + TITLE + " - Forcefully joins a faction"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-forcekick <name>" + TITLE + " - Forcefully kicks a player from his faction"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-forcedisband <name>" + TITLE + " - Forcefully disbands faction"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-hijack" + TITLE + " - Forcefully overrides leadership"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-deletedata" + TITLE + " - Deletes all clowder data (CAUTION!!)"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-setclaim <wild/safe/war> <s/c> <radius>" + TITLE + " - Claims chunks in a radius (square or circular)"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-addprestige <name> <amount>" + TITLE + " - Adds prestige (neg values to subtract)"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-create <name>" + TITLE + " - Creates a faction"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-create <clowder name> <leader name>" + TITLE + " - Creates a faction led by the specified player"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-disband <name>" + TITLE + " - Disbands a faction, name parameter for confirmation"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-rename <name>" + TITLE + " - Renames your faction"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "/clowder help 2"));
        }
        if (p == 2) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-updateprestige" + TITLE + " - Forces an hourly prestige update to happen now"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-updatewar" + TITLE + " - Forces a one minute war update to happen now"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-updatewarten" + TITLE + " - Forces ten minute war/declaration time skip"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-forcevassal <name1> <name2>" + TITLE + " - Clowder 2 becomes the vassal of clowder 1"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-liberate <name>" + TITLE + " - Liberates factions that are vassals"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-forcewar <name1> <name2>" + TITLE + " - Clowder 1 declares war agianst clowder 2"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-xcolor <name> <hexadecimal>" + TITLE + " - Sets the faction's color"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-pussy <name>" + TITLE + " - Cancels faction's wars or fabrications"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-treatybreak <name>" + TITLE + " - Wipes faction's treaties from fabrication attempts"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-info {page}" + TITLE + " - Shows debug info on a faction"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-warday" + TITLE + " - Toggles total war mode"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-britain" + TITLE + " - Toggles world peace mode"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-pacify" + TITLE + " - Cancels all wars and fabrications in the world at once"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-forceonline <name>" + TITLE + " - Forces factions to be online/offline"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-skirmishreset <name>" + TITLE + " - Wipes a factions skirmish delay"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-protectland <name>" + TITLE + " - Sets the province you are standing in of a faction to be protected"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-unprotectland <name>" + TITLE + " - Sets the province you are standing in of a faction to be unprotected"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-resetcounter <name>" + TITLE + " - Tries to reset protected-province counter for a clowder"));
        }
    }

    private void cmdUpdatePrestige(ICommandSender sender) {
        sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "Forced an hourly prestige update!"));
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder.updatePrestige(player.field_70170_p);
    }

    private void cmdUpdateWar(ICommandSender sender) {
        sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "Forced a 1 minute war/declaration/fabrication update!"));
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder.updateWars(player.field_70170_p);
    }

    private void cmdUpdateWarTen(ICommandSender sender) {
        sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "Forced a 10 minute war/declaration/fabrication update!"));
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
        Clowder.updateWars(player.field_70170_p);
    }

    private void cmdInfo(ICommandSender sender, String name) {
        Clowder clowder;
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder2 = clowder = name == null ? Clowder.getClowderFromPlayer((EntityPlayer)player) : Clowder.getClowderFromName(name);
        if (clowder != null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "suzerain string: " + clowder.suzerainS));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "enemy string: " + clowder.enemyS));
            if (clowder.suzerain != null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Tributary of: " + clowder.suzerain.name));
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Due to being a tributary, 1/2 of Prestige generation is lost. 1/4 goes to " + clowder.suzerain.name));
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 1: " + clowder.treaty1 + " " + clowder.treatyTime1 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 2: " + clowder.treaty2 + " " + clowder.treatyTime2 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 3: " + clowder.treaty3 + " " + clowder.treatyTime3 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 4: " + clowder.treaty4 + " " + clowder.treatyTime4 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 5: " + clowder.treaty5 + " " + clowder.treatyTime5 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 6: " + clowder.treaty6 + " " + clowder.treatyTime6 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("treaty 7: " + clowder.treaty7 + " " + clowder.treatyTime7 + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("retreatban: " + clowder.retreatBan + " minutes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText("targeted? " + clowder.targeted));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any faction!"));
        }
    }

    private void cmdForcejoin(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder == null) {
            Clowder tojoin = Clowder.getClowderFromName(name);
            if (tojoin != null) {
                tojoin.addMember(player.field_70170_p, player.getDisplayName());
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "You have joined " + tojoin.getDecoratedName() + "!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no faction with this name!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already in a faction!"));
        }
    }

    private void cmdLiberate(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder tofree = Clowder.getClowderFromName(name);
        if (tofree != null) {
            if (tofree.bitch) {
                tofree.bitch = false;
            }
            if (tofree.suzerain != null) {
                tofree.suzerain = null;
                tofree.suzerainS = "nobody2584369";
                ClowderData.getData(player.field_70170_p).func_76185_a();
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + tofree.name + " is now independent!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This faction is not a vassal!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no faction with this name!"));
        }
    }

    private void cmdForcekick(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        EntityPlayer kickee = player.field_70170_p.func_72924_a(name);
        Clowder clowder = Clowder.getClowderFromPlayer(kickee);
        if (clowder != null) {
            if (!clowder.leader.equals(kickee.getDisplayName())) {
                clowder.removeMember(player.field_70170_p, kickee.getDisplayName());
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "You have kicked " + kickee.getDisplayName() + " from the faction " + clowder.getDecoratedName() + "!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot kick a leader from his faction!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in a faction!"));
        }
    }

    private void cmdForcedisband(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(name);
        if (clowder != null) {
            clowder.disbandClowder(player.field_70170_p);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Faction " + clowder.getDecoratedName() + " has been disbanded!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no faction with this name!"));
        }
    }

    private void cmdHijack(ICommandSender sender) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.leader.equals(player.getDisplayName())) {
                clowder.transferOwnership(player.field_70170_p, player.getDisplayName());
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "You have assumed ownership of this faction!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already this faction's leader!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any faction!"));
        }
    }

    public static void cmdCreate(ICommandSender sender, String facName, String leaderName) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        EntityPlayer leader = player.field_70170_p.func_72924_a(leaderName);
        if (leader != null) {
            if (Clowder.getClowderFromPlayer(leader) == null) {
                if (Clowder.getClowderFromName(facName) == null) {
                    Clowder.createClowder(leader, facName);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Created clowder " + facName + " led by " + leaderName + "!"));
                    Clowder.getClowderFromName(facName).notifyAll(player.field_70170_p, new ChatComponentText(CommandClowder.CRITICAL + player.getDisplayName() + " created clowder " + facName + " led by " + leaderName + "!"));
                    Clowder.getClowderFromName(facName).notifyAll(player.field_70170_p, new ChatComponentText(CommandClowder.INFO + "Use /c claim to get started!"));
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This name is already taken!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + leaderName + " is already in a clowder!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + leaderName + " doesn't exist?"));
        }
    }

    private void cmdProtectLand(ICommandSender sender, String Clowderino) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(Clowderino);
        if (clowder != null) {
            if (!clowder.targeted) {
                ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                if (meta != null) {
                    TileEntity te = sender.func_130014_f_().func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                    if (te != null && te instanceof TileEntityFlagBig) {
                        TileEntityFlagBig flag = (TileEntityFlagBig)te;
                        if (this.insideBorders(new ClowderTerritory.CoordPair(flag.field_145851_c / 16, flag.field_145849_e / 16))) {
                            if (!flag.holyLand) {
                                ClowderTerritory.Ownership oldOwner = meta.owner;
                                flag.holyLand = true;
                                flag.func_70296_d();
                                clowder.addholyLand(1, player.field_70170_p);
                                sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "This province is now marked as a core territory!"));
                                clowder.save(player.field_70170_p);
                                ClowderData.getData(sender.func_130014_f_()).func_76185_a();
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This province is already a core territory!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This province is out of bounds."));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Wait.. there is no flag! Let an admin know!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not standing in any region (most likely you are in the ocean or out of the map)"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot change core territories while being targeted for a skirmish!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid Clowder!"));
        }
    }

    private void cmdResetCounter(ICommandSender sender, String Clowderino) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(Clowderino);
        if (clowder != null) {
            clowder.addholyLand(-3, player.field_70170_p);
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "The hidden protected province counter for " + Clowderino + " is now set to " + clowder.getHolyLand()));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder!"));
        }
    }

    private void cmdUnprotectLand(ICommandSender sender, String Clowderino) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(Clowderino);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                if (meta != null) {
                    TileEntity te = sender.func_130014_f_().func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                    if (te != null && te instanceof TileEntityFlagBig) {
                        TileEntityFlagBig flag = (TileEntityFlagBig)te;
                        if (this.insideBorders(new ClowderTerritory.CoordPair(flag.field_145851_c / 16, flag.field_145849_e / 16))) {
                            if (flag.holyLand) {
                                ClowderTerritory.Ownership oldOwner = meta.owner;
                                flag.holyLand = false;
                                flag.func_70296_d();
                                clowder.addholyLand(-1, player.field_70170_p);
                                sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "This province is no longer marked as a core territory!"));
                                clowder.save(player.field_70170_p);
                                ClowderData.getData(sender.func_130014_f_()).func_76185_a();
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This province is not a core territory!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This province is out of bounds."));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Wait.. there is no flag! Let an admin know!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not standing in any region (most likely you are in the ocean or out of the map)"));
                }
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder!"));
        }
    }

    private void cmdDeletedata(ICommandSender sender) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        ClowderTerritory.territories.clear();
        while (Clowder.clowders.size() > 0) {
            Clowder.clowders.get(0).disbandClowder(player.field_70170_p);
        }
        Clowder.inverseMap.clear();
        Clowder.retreating.clear();
        ClowderData.getData(player.field_70170_p).func_76185_a();
        sender.func_145747_a((IChatComponent)new ChatComponentText(EnumChatFormatting.OBFUSCATED + "" + EnumChatFormatting.DARK_PURPLE + "All data has been deleted!"));
    }

    private void cmdSetclaim(ICommandSender sender, String zo, String s, String r) {
        ClowderTerritory.Zone zone;
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        ClowderTerritory.Zone zone2 = zo.equals("war") ? ClowderTerritory.Zone.WARZONE : (zo.equals("safe") ? ClowderTerritory.Zone.SAFEZONE : (zone = zo.equals("wild") ? ClowderTerritory.Zone.WILDERNESS : null));
        int shape = s.equals("s") ? 0 : (s.equals("c") ? 1 : -1);
        int radius = CommandClowderAdmin.func_71526_a((ICommandSender)sender, (String)r);
        int xCoord = (int)player.field_70165_t;
        int zCoord = (int)player.field_70161_v;
        if (zone != null) {
            if (shape >= 0) {
                if (shape == 0) {
                    --radius;
                }
                if (radius < 0 || radius > 25) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid radius! Must be between 1 and 25"));
                } else {
                    int count = 0;
                    for (int x = -radius; x <= radius; ++x) {
                        for (int z = -radius; z <= radius; ++z) {
                            int posX = xCoord + x * 16;
                            int posZ = zCoord + z * 16;
                            ClowderTerritory.CoordPair loc = ClowderTerritory.getCoordPair(posX, posZ);
                            if (shape != 0 && !(Math.sqrt(Math.pow(x, 2.0) + Math.pow(z, 2.0)) < (double)radius)) continue;
                            ClowderTerritory.setZoneForCoord(player.field_70170_p, loc, zone);
                            ++count;
                        }
                    }
                    sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Changed " + count + " chunks to " + zone.toString() + "!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid shape! Applicable: s (square), c (circle)"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid zone! Applicable: wild, safe, war"));
        }
    }

    private void cmdAddPrestige(ICommandSender sender, String name, String amount) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(name);
        int am = CommandClowderAdmin.func_71526_a((ICommandSender)sender, (String)amount);
        if (clowder != null) {
            clowder.addPrestige(am, player.field_70170_p);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Added " + am + " prestige to faction " + clowder.getDecoratedName() + "!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no faction with this name!"));
        }
    }

    private void cmdAddGen(ICommandSender sender, String name, String amount) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(name);
        int am = CommandClowderAdmin.func_71526_a((ICommandSender)sender, (String)amount);
        if (clowder != null) {
            clowder.addPrestigeGen(am, player.field_70170_p);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Added " + am + " prestige generation to faction " + clowder.getDecoratedName() + "!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no faction with this name!"));
        }
    }

    private void cmdForceVassal(ICommandSender sender, String nameMaster, String nameVictim) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder Master = Clowder.getClowderFromName(nameMaster);
        Clowder Victim = Clowder.getClowderFromName(nameVictim);
        if (Master != null && Victim != null && Master.suzerain == null) {
            Victim.save(player.field_70170_p);
            Victim.vassalize(player.field_70170_p, nameMaster, nameVictim);
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + Victim.getDecoratedName() + " is now the vassal of " + Master.getDecoratedName() + "!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid factions or victim already is a vassal!"));
        }
    }

    private void cmdColor(ICommandSender sender, String nameFac, String color) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(nameFac);
        if (clowder != null) {
            int c = ParserUtil.parseColor(color);
            if (c < 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Incorrect color format! Use Hexadecimals like FF0000!"));
            } else {
                clowder.setColor(c, (EntityPlayer)player);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Set faction color to " + color + "!"));
                PacketDispatcher.wrapper.sendTo((IMessage)new ClowderFlagPacket(clowder, ""), player);
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder name!"));
        }
    }

    private void cmdColor(ICommandSender sender, String color) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.canChangeColour) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    int c = ParserUtil.parseColor(color);
                    if (!Clowder.colours.contains(c)) {
                        if (c < 0) {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Incorrect color format!"));
                        } else {
                            MinecraftForge.EVENT_BUS.post((Event)new ClowderPropertyChangedEvent(player.field_70170_p, clowder, clowder.color, c));
                            clowder.setColor(c, (EntityPlayer)player);
                            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Set faction color to " + color + "!"));
                            PacketDispatcher.wrapper.sendTo((IMessage)new ClowderFlagPacket(clowder, ""), player);
                            clowder.canChangeColour = false;
                            World world = sender.func_130014_f_();
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This colour is taken! Choose another one!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to change this factiion's color!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You have already changed your colour! You can only change your colour once every 24 hours"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any faction!"));
        }
    }

    private void cmdPussy(ICommandSender sender, String nameFac) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(nameFac);
        if (clowder != null) {
            clowder.pussy(player.field_70170_p);
            clowder.targeted = false;
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "War stuff wiped!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder name!"));
        }
    }

    private void cmdForceOnline(ICommandSender sender, String nameFac) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(nameFac);
        if (clowder != null) {
            if (Clowder.forceOnline) {
                Clowder.forceOnline = false;
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + clowder.name + " is no longer forced to be online!"));
            } else if (!Clowder.forceOnline) {
                Clowder.forceOnline = true;
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + clowder.name + " was set to be raidable by force!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder name!"));
        }
    }

    private void cmdSkirmishReset(ICommandSender sender, String nameFac) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(nameFac);
        if (clowder != null) {
            if (clowder.skirmishDelay > 0.0f) {
                clowder.addSkirmishDelay(-1200.0f, player.field_70170_p);
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + clowder.name + " is now able to skirmish again!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This clowder can already skirmish!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder name!"));
        }
    }

    private void cmdTreatyBreak(ICommandSender sender, String nameFac) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromName(nameFac);
        if (clowder != null) {
            if (clowder.getPeaceTreaty() > 0.0f) {
                clowder.addPeaceTreaty(-clowder.getPeaceTreaty(), player.field_70170_p);
            }
            clowder.treaty1 = "nobody2584369";
            clowder.treatyTime1 = 0.0f;
            clowder.treaty2 = "nobody2584369";
            clowder.treatyTime2 = 0.0f;
            clowder.treaty3 = "nobody2584369";
            clowder.treatyTime3 = 0.0f;
            clowder.treaty4 = "nobody2584369";
            clowder.treatyTime4 = 0.0f;
            clowder.treaty5 = "nobody2584369";
            clowder.treatyTime5 = 0.0f;
            clowder.treaty6 = "nobody2584369";
            clowder.treatyTime6 = 0.0f;
            clowder.treaty7 = "nobody2584369";
            clowder.treatyTime7 = 0.0f;
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "treaty stuff wiped!"));
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid clowder name!"));
        }
    }

    private void cmdTotalenKrieg(ICommandSender sender) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.totalenKrieg) {
                clowder.totalenKrieg = true;
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "You have set the world to total war mode!"));
            } else if (clowder.totalenKrieg) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "You have disabled total war mode world-wide!"));
                clowder.totalenKrieg = false;
            }
            for (Clowder everybody : Clowder.clowders) {
                if (clowder.totalenKrieg) {
                    player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiWar", 2.0f, 1.0f);
                    everybody.totalenKrieg = true;
                    everybody.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "An admin set the world to total war mode!"));
                    continue;
                }
                if (clowder.totalenKrieg) continue;
                clowder.totalenKrieg = false;
                everybody.totalenKrieg = false;
                everybody.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "An admin disabled total war mode!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You have to be in a clowder so command can access list of all clowders"));
        }
    }

    private void cmdBritain(ICommandSender sender) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "War stuff wiped!"));
            for (Clowder everybody : Clowder.clowders) {
                if (!(everybody.getWartime() > 0.0f) && !(everybody.getCanDeclareTime() > 0.0f) && !(everybody.getFabricatetime() > 0.0f)) continue;
                everybody.pussy(player.field_70170_p);
                everybody.targeted = false;
                everybody.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "An admin wiped all war stuff at once!"));
                sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + everybody.name + " was pacified!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You have to be in a clowder so command can access list of all clowders"));
        }
    }

    private void cmdGreatBritain(ICommandSender sender) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.paxBritannica) {
                clowder.paxBritannica = true;
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "You have set the world to total peace mode!"));
            } else if (clowder.paxBritannica) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "You have disabled total peace mode world-wide!"));
                clowder.paxBritannica = false;
            }
            for (Clowder everybody : Clowder.clowders) {
                if (clowder.paxBritannica) {
                    player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiNotification", 2.0f, 1.0f);
                    everybody.paxBritannica = true;
                    everybody.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "An admin set the world to total peace mode!"));
                    continue;
                }
                if (clowder.paxBritannica) continue;
                clowder.paxBritannica = false;
                everybody.paxBritannica = false;
                everybody.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "An admin disabled total peace mode!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You have to be in a clowder so command can access list of all clowders"));
        }
    }

    private void cmdForceWar(ICommandSender sender, String nameMaster, String nameVictim) {
        EntityPlayerMP player = CommandClowderAdmin.func_71521_c((ICommandSender)sender);
        Clowder Master = Clowder.getClowderFromName(nameMaster);
        Clowder Victim = Clowder.getClowderFromName(nameVictim);
        if (Master != null && Victim != null) {
            Master.enemy = Victim;
            Master.enemyS = Victim.name;
            if (Master.suzerain == Victim) {
                Master.addWarTime(30.0f, player.field_70170_p);
            } else {
                Master.addWarTime(60.0f, player.field_70170_p);
            }
            Master.save(player.field_70170_p);
            for (Clowder everyone : Clowder.clowders) {
                if (Master.suzerain == Victim) {
                    everyone.notifyAll(player.field_70170_p, new ChatComponentText(CommandClowder.TITLE + "An admin forced " + Master.name + "'s separatist movement from " + Victim.name + " to become an armed rebellion!"));
                } else {
                    everyone.notifyAll(player.field_70170_p, new ChatComponentText(CommandClowder.TITLE + Master.name + " has declared war against " + Victim.name + " by admin command!"));
                }
                player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiWar", 2.0f, 1.0f);
                if (everyone.suzerain != Master) continue;
                everyone.notifyAll(player.field_70170_p, new ChatComponentText(CommandClowder.TITLE + "Since they are our master, we are automatically involved in their war!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Invalid factions!"));
        }
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return CommandClowderAdmin.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z());
    }
}

