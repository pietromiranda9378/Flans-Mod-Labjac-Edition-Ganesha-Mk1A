/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.Event
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  net.minecraft.block.Block
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.chunk.IChunkProvider
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.util.ForgeDirection
 */
package com.hfr.command;

import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.driveables.mechas.ItemMecha;
import com.hfr.blocks.BlockDummyable;
import com.hfr.blocks.ModBlocks;
import com.hfr.clowder.Clowder;
import com.hfr.clowder.ClowderFlag;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.clowder.events.RegionOwnershipChangedEvent;
import com.hfr.data.ClowderData;
import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.ClowderFlagPacket;
import com.hfr.tileentity.clowder.TileEntityFlagBig;
import com.hfr.tileentity.prop.TileEntityProp;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.ForgeDirection;

public class CommandClowder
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
        return flagLoc.x >= CommandClowder.wbnegneg.x && flagLoc.x <= CommandClowder.wbpospos.x && flagLoc.z >= CommandClowder.wbnegneg.z && flagLoc.z <= CommandClowder.wbpospos.z;
    }

    public String func_71517_b() {
        return "clowder";
    }

    public List func_71514_a() {
        return new ArrayList(){
            {
                this.add("clowder");
                this.add("c");
            }
        };
    }

    public String func_71518_a(ICommandSender sender) {
        return "/clowder help";
    }

    public int func_82362_a() {
        return 0;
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
            case "supress": {
                if (args.length <= 1) break;
                this.cmdSuppress(sender, args[1]);
                break;
            }
            case "help": 
            case "man": {
                if (args.length > 1) {
                    this.cmdHelp(sender, args[1]);
                    break;
                }
                this.cmdHelp(sender, "1");
                break;
            }
            case "create": {
                if (args.length <= 1) break;
                CommandClowder.cmdCreate(sender, args[1]);
                break;
            }
            case "disembark": {
                if (args.length <= 1) break;
                this.cmdDisembark(sender, args[1]);
                break;
            }
            case "disband": {
                if (args.length <= 1) break;
                CommandClowder.cmdDisband(sender, args[1]);
                break;
            }
            case "comrades": {
                this.cmdComrades(sender);
                break;
            }
            case "alliance": {
                this.cmdAlliance(sender);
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
            case "list": {
                this.cmdList(sender);
                break;
            }
            case "motd": {
                if (args.length <= 1) break;
                this.cmdMOTD(sender, args);
                break;
            }
            case "owner": {
                if (args.length <= 1) break;
                this.cmdOwner(sender, args[1]);
                break;
            }
            case "apply": {
                if (args.length <= 1) break;
                this.cmdApply(sender, args[1]);
                break;
            }
            case "suckoff": {
                if (args.length <= 1) break;
                this.cmdSuckoff(sender, args[1]);
                break;
            }
            case "accepttribute": {
                if (args.length <= 1) break;
                this.cmdAcceptTribute(sender, args[1]);
                break;
            }
            case "befriend": {
                if (args.length <= 1) break;
                this.cmdBefriend(sender, args[1]);
                break;
            }
            case "acceptfriend": {
                if (args.length <= 1) break;
                this.cmdAcceptFriend(sender, args[1]);
                break;
            }
            case "leave": {
                CommandClowder.cmdLeave(sender);
                break;
            }
            case "accept": {
                if (args.length <= 1) break;
                this.cmdAccept(sender, args[1]);
                break;
            }
            case "deny": {
                if (args.length <= 1) break;
                this.cmdDeny(sender, args[1]);
                break;
            }
            case "applicants": {
                this.cmdApplicants(sender);
                break;
            }
            case "kick": {
                if (args.length <= 1) break;
                this.cmdKick(sender, args[1]);
                break;
            }
            case "unfriend": {
                if (args.length <= 1) break;
                this.cmdUnfriend(sender, args[1]);
                break;
            }
            case "listflags": {
                if (args.length > 1) {
                    this.cmdListflags(sender, args[1]);
                    break;
                }
                this.cmdListflags(sender, "1");
                break;
            }
            case "flag": {
                if (args.length <= 1) break;
                this.cmdFlag(sender, args[1]);
                break;
            }
            case "retreat": {
                this.cmdRetreat(sender);
                break;
            }
            case "skirmish": {
                if (args.length <= 1) break;
                this.cmdFabricate(sender, args[1]);
                break;
            }
            case "preemptive": {
                if (args.length <= 1) break;
                this.cmdPreemptive(sender, args[1]);
                break;
            }
            case "release": {
                if (args.length <= 1) break;
                this.cmdRelease(sender, args[1]);
                break;
            }
            case "suppress": {
                if (args.length <= 1) break;
                this.cmdSuppress(sender, args[1]);
                break;
            }
            case "overtime": {
                this.cmdOverTime(sender);
                break;
            }
            case "revolt": {
                this.cmdRevolt(sender);
                break;
            }
            case "declare": {
                this.cmdDeclareWar(sender);
                break;
            }
            case "protectland": {
                this.cmdProtectLand(sender);
                break;
            }
            case "unprotectland": {
                this.cmdUnprotectLand(sender);
                break;
            }
            case "abort": {
                this.cmdAbort(sender);
                break;
            }
            case "sethome": {
                this.cmdSethome(sender);
                break;
            }
            case "setallywarp": {
                this.cmdSetAllyWarp(sender);
                break;
            }
            case "home": {
                this.cmdHome(sender);
                break;
            }
            case "allywarp": {
                this.cmdAllyWarp(sender, args[1]);
                break;
            }
            case "addwarp": 
            case "setwarp": {
                if (args.length <= 1) break;
                this.cmdAddWarp(sender, args[1]);
                break;
            }
            case "delwarp": {
                if (args.length <= 1) break;
                this.cmdDelWarp(sender, args[1]);
                break;
            }
            case "warp": {
                if (args.length <= 1) break;
                this.cmdWarp(sender, args[1]);
                break;
            }
            case "warps": {
                this.cmdWarps(sender);
                break;
            }
            case "balance": {
                this.cmdBalance(sender);
                break;
            }
            case "deposit": {
                if (args.length <= 1) break;
                this.cmdDeposit(sender, args[1]);
                break;
            }
            case "withdraw": {
                sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "This command is currently disabled!"));
                break;
            }
            case "claim": {
                this.cmdClaim(sender);
                break;
            }
            case "unclaim": {
                this.cmdUnclaim(sender);
                break;
            }
            case "promote": {
                if (args.length <= 1) break;
                this.cmdPromote(sender, args[1]);
                break;
            }
            case "demote": {
                if (args.length <= 1) break;
                this.cmdDemote(sender, args[1]);
                break;
            }
            default: {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + this.func_71518_a(sender)));
            }
        }
    }

    private void cmdRetreat(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (!clowder.totalenKrieg) {
                    if (clowder.targeted) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "In the age of skirmishes, retreat is NOT an option!"));
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This command will now notify the entire server that you tried to retreat!"));
                        for (Clowder everyone : Clowder.clowders) {
                            String attacker = "an unknown enemy";
                            if (everyone.enemy == clowder) {
                                attacker = everyone.name;
                            }
                            everyone.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "Fearing the might of " + attacker + ", the coward, " + player.getDisplayName() + ", tried to use /c retreat! Unfortunately, I removed that feature!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Your clowder is not being targeted by anyone!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no retreating during total war!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permisions to order a retreat!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdFabricate(ICommandSender sender, String name) {
        Clowder victim;
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder attacker = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder clowder = victim = name == null ? Clowder.getClowderFromPlayer((EntityPlayer)player) : Clowder.getClowderFromName(name);
        if (victim != null && attacker != null) {
            if (attacker.getPermLevel(player.getDisplayName()) > 1) {
                if (victim == attacker) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot skirmish against yourself, you barnacle-head!"));
                } else if (attacker.bitch) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Bitches cannot start wars other than revolts!"));
                } else if (attacker.enemy != null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You already have a target"));
                } else if (attacker.allies.containsKey(victim)) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + victim.name + " is our ally."));
                } else if (victim.suzerain != null && attacker.suzerain != null && victim.suzerain == attacker.suzerain) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot target a fellow vassal of our shared master!"));
                } else if (attacker.totalenKrieg && attacker.getWartime() == 0.0f && !attacker.bitch && !attacker.paxBritannica) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Because the world is in a state of total war, skirmishing is pointless!"));
                } else if (victim.isRaidable()) {
                    if (attacker.isRaidable()) {
                        if (attacker.getPrestigeReq() < attacker.getPrestige()) {
                            if (attacker.getPrestige() > (float)MainRegistry.fabricateCost) {
                                if (victim.suzerain != attacker) {
                                    if (attacker.suzerain != victim) {
                                        if (!attacker.paxBritannica) {
                                            if (!(attacker.getSkirmishDelay() > 0.1f)) {
                                                if (attacker.treaty1 == "nobody2584369" || attacker.treaty2 == "nobody2584369" || attacker.treaty3 == "nobody2584369" || attacker.treaty4 == "nobody2584369" || attacker.treaty5 == "nobody2584369" || attacker.treaty6 == "nobody2584369" || attacker.treaty7 == "nobody2584369") {
                                                    if (attacker.getFabricatetime() == 0.0f && attacker.getWartime() == 0.0f && attacker.getCanDeclareTime() == 0.0f) {
                                                        if (attacker.markTreaty((EntityPlayer)player, attacker.name, victim.name)) {
                                                            // empty if block
                                                        }
                                                    } else if (attacker.getFabricatetime() > 0.0f && attacker.enemy != null) {
                                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already preparing a skirmish! Use /c info to see the remaining time and target!"));
                                                    } else if (attacker.getWartime() > 0.0f && attacker.enemy != null) {
                                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already attacking someone!"));
                                                    } else if (attacker.getCanDeclareTime() > 0.0f && attacker.enemy != null) {
                                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Preparations are already complete! Use /c declare to begin the skirmish!"));
                                                    }
                                                } else {
                                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Calm down, you have attempted to fabricate on seven clowders within the past few hours. Take a break"));
                                                }
                                            } else {
                                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "We have attempted a border skirmish too recently! Try again in " + attacker.getSkirmishDelay() / 60.0f + " hours!"));
                                            }
                                        } else {
                                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "World peace mode is enabled!"));
                                        }
                                    } else {
                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot declare war against your master! You must start a revolt using '/c revolt'!"));
                                        sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Revolting costs double the prestige of a normal skirmish!"));
                                    }
                                } else {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot declare war against your tributary! You must cancel the tribute using '/c release'!"));
                                }
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You do not have enough prestige (" + MainRegistry.fabricateCost + ") to start a border skirmish!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Your clowder does not have enough prestige to handle its vast territories!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "We do not have enough members online to be considered online!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Your target does not have enough members online to be considered online!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to start border skirmishes!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You need to be in a clowder and have a valid target to start border skirmishes!"));
        }
    }

    private void cmdOverTime(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Sorry, this feature is #cancelled"));
    }

    private void cmdHelp(ICommandSender sender, String page) {
        int p = CommandClowder.func_71526_a((ICommandSender)sender, (String)page);
        int pages = 6;
        if (p < 1 || p > pages) {
            p = 1;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText(HELP + "/clowder [command] <args...> {optional args...}"));
        sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Commands [" + p + "/" + pages + "]:"));
        if (p == 1) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-skirmish <name>" + TITLE + " - Initiate a border skirmish against a clowder, costs " + MainRegistry.fabricateCost + " prestige"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-declare" + TITLE + " - If the skirmish is ready, this command begins the 'war'"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-preemptive <name>" + TITLE + " - If an enemy has prepared a skirmish against you, allows you to start the war yourself"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-suckoff <name>" + TITLE + " - Sends a tribute offer to a clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-accepttribute <playername>" + TITLE + " - Accepts a player's tribute offer"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-release <name>" + TITLE + " - Grants independence to a tributary. (Works during revolts)"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-revolt" + TITLE + " - If you are a tributary, starts an independence movement"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-suppress <name>" + TITLE + " - If <name> is your tributary and is seeking independence, escalates into an armed revolt"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "/clowder help 2"));
        }
        if (p == 2) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-help {page}" + TITLE + " - The thing you just used"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-owner <player>" + TITLE + " - Transfers clowder ownership"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-comrades" + TITLE + " - Shows all members of your clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-color <hexadecimal>" + TITLE + " - Sets the clowder's color"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-motd <MotD>" + TITLE + " - Sets the clowder's MotD"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "WARNING" + TITLE + " - Renaming might release your tributaries"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "/clowder help 3"));
        }
        if (p == 3) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-info {page}" + TITLE + " - Shows info on a clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-list" + TITLE + " - Lists all clowders (page functin pending)"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-apply <name>" + TITLE + " - Sends an application to a clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-leave" + TITLE + " - Leaves the clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-accept <name>" + TITLE + " - Accepts a player's application"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-deny <name>" + TITLE + " - Denies a player's application"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-applicants" + TITLE + " - Lists applying players"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-kick <player>" + TITLE + " - Removes player from clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "/clowder help 4"));
        }
        if (p == 4) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-flag <flag>" + TITLE + " - Changes clowder flag"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-listflags" + TITLE + " - Lists availible flags"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-sethome" + TITLE + " - Sets the clowder's home point"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-home" + TITLE + " - Teleports to the clowder's home"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-addwarp <name>" + TITLE + " - Creates a warp"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-delwarp <name>" + TITLE + " - Removes a warp"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-warp <name>" + TITLE + " - Teleports to a warp point"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-warps" + TITLE + " - Lists all warps"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-protectland" + TITLE + " - Sets a province as being part of your core territories"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + " - Core territory is safe from border skirmishes"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-unprotectland" + TITLE + " - Removes a province from your core territories"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "/clowder help 5"));
        }
        if (p == 5) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-retreat" + TITLE + " - Used to allow your fac to run away from battle, however, I removed this feature since skirmishes are low-risk"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-claim" + TITLE + " - Creates a new flag"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-balance" + TITLE + " - Displays how much prestige the clowder has"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-deposit <amount>" + TITLE + " - Turns prestige items into digiprestige"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-withdraw <amount>" + TITLE + " - Withdraws digiprestige as prestige items"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-promote <amount>" + TITLE + " - Promotes a member to officer"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_ADMIN + "-demote <amount>" + TITLE + " - Demotes an officer to member"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "/clowder help 6"));
        }
        if (p == 6) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-befriend <name>" + TITLE + " - Sends an alliance offer to a clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-acceptfriend <playername>" + TITLE + " - Accepts a player's alliance offer and signs a treaty"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-unfriend <name>" + TITLE + " - Cancels an alliance with a clowder"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND_LEADER + "-setallywarp" + TITLE + " - Sets the clowder's alliance rally-point"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-allywarp <name>" + TITLE + " - Teleports to an ally rally-point"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(COMMAND + "-alliance" + TITLE + " - Shows name of all allied clowders"));
        }
    }

    public static void cmdCreate(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Too bad this is for admins only now!"));
    }

    public static void cmdDisband(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Only admins can do this now!"));
    }

    private void cmdComrades(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + clowder.getDecoratedName()));
            for (String s : clowder.members.keySet()) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + s));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdAlliance(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + clowder.getDecoratedName() + " Alliance:"));
            for (Clowder s : clowder.allies.keySet()) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + s.name));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdInfo(ICommandSender sender, String name) {
        Clowder clowder;
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder2 = clowder = name == null ? Clowder.getClowderFromPlayer((EntityPlayer)player) : Clowder.getClowderFromName(name);
        if (clowder != null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + clowder.getDecoratedName()));
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + clowder.motd));
            if (clowder.totalenKrieg && !clowder.paxBritannica) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Total war mode is enabled!"));
            }
            if (clowder.paxBritannica) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "World Peace mode is enabled!"));
            }
            if (Clowder.forceOnline) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "An admin set this fac to be 'raidable' even if members offline!"));
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Owner: " + clowder.leader));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Players considered online: " + clowder.getPlayersOnline() + "/" + clowder.members.keySet().size()));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Raidable? " + clowder.isRaidable()));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Members: " + clowder.members.size()));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Vassals: " + clowder.getVassals(clowder)));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Bitches: " + clowder.getBitches(clowder)));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Prestige: " + Clowder.round(clowder.getPrestige())));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Money: " + Clowder.round(clowder.getMoney())));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Occupied marketSlots: " + clowder.orders.size() + "/" + 20));
            String warning = clowder.getPrestigeReq() < clowder.getPrestigeGen() && 0.0f <= clowder.getPrestige() ? "The claims are safe." : (0.0f <= clowder.getPrestige() ? "Safe for " + (int)Math.floor(clowder.getPrestige() / (clowder.getPrestigeReq() - clowder.getPrestigeGen())) + " more hours" : ERROR + "Can be overclaimed!");
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + warning));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + " -generating: " + Clowder.round(clowder.getPrestigeGen()) + " per hour (x" + Clowder.round((float)Math.pow(0.99, clowder.getPrestige())) + ")"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + " -consumes: " + Clowder.round(clowder.getPrestigeReq()) + " per hour"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Color: " + Integer.toHexString(clowder.color).toUpperCase()));
            if (clowder.getSkirmishDelay() > 0.0f) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Skirmish cooldown: " + clowder.getSkirmishDelay() / 60.0f + " hours"));
            }
            if (clowder.getPeaceTreaty() > 0.0f) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Treaty time with master: " + clowder.getPeaceTreaty() + " minutes"));
            }
            if (clowder.suzerain != null) {
                if (clowder.bitch) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Bitch of: " + clowder.suzerain.name));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Due to being a bitch, 1/2 of Prestige generation is lost. 1/10 goes to " + clowder.suzerain.name));
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Vassal of: " + clowder.suzerain.name));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Due to being a vassal, 1/5 of Prestige generation is lost. 1/10 goes to " + clowder.suzerain.name));
                }
            }
            if (clowder.enemy != null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Current target: " + clowder.enemy.name));
                if (clowder.getFabricatetime() > 0.0f && clowder.enemy != clowder.suzerain) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Border skirmish will be prepared in " + (int)(clowder.getFabricatetime() - 1.0f) + " minutes"));
                }
                if (clowder.getFabricatetime() > 0.0f && clowder.enemy == clowder.suzerain) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Independence will be gained peacefully in " + (int)(clowder.getFabricatetime() - 1.0f) + " minutes"));
                }
                if (clowder.getCanDeclareTime() > 0.0f && clowder.enemy != null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "You have " + clowder.getCanDeclareTime() + " minutes to start the skirmish against " + clowder.enemy.name + "!"));
                }
                if (clowder.getWartime() > 0.0f) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "Skirmish will end in " + clowder.getWartime() + " minutes"));
                }
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdRevolt(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder attacker = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (attacker.suzerain != null && attacker != null) {
            Clowder victim = attacker.suzerain;
            if (attacker.getPermLevel(player.getDisplayName()) > 1) {
                if (victim == attacker) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot fabricate a war against yourself"));
                } else if (attacker.enemy != null) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You already have a target"));
                } else if (attacker.totalenKrieg && !attacker.paxBritannica) {
                    if (attacker.getPeaceTreaty() <= 0.0f) {
                        for (Clowder everyone : Clowder.clowders) {
                            everyone.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + attacker.name + " has started an armed revolt against " + victim.name + "!"));
                            player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiWar", 2.0f, 1.0f);
                        }
                        attacker.enemy = victim;
                        attacker.enemyS = victim.name;
                        attacker.addWarTime(30.0f, player.field_70170_p);
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot revolt until the treaty expires! (" + attacker.getPeaceTreaty() + " minutes)"));
                    }
                } else if (victim.isRaidable()) {
                    if (attacker.getPeaceTreaty() <= 0.0f) {
                        if (attacker.getPrestige() > (float)(MainRegistry.fabricateCost * 2)) {
                            if (!attacker.paxBritannica) {
                                if (attacker.getFabricatetime() == 0.0f && attacker.getWartime() == 0.0f && attacker.getCanDeclareTime() == 0.0f) {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Revolt preperations are being made!"));
                                    attacker.notifyAll(player.field_70170_p, new ChatComponentText(ERROR + "Allah be with us! We will soon be free of " + victim.name + "'s tyranny! Use /c info to see remaining time!"));
                                    player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiFabrication", 2.0f, 1.0f);
                                    victim.notifyAll(player.field_70170_p, new ChatComponentText(ERROR + "WARNING! " + attacker.name + " is preparing a revolution!"));
                                    victim.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "Use /c suppress " + attacker.name + " to stop them by force! (This will start a civil-war)"));
                                    victim.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "Use /c release " + attacker.name + " to peacefully surrender to their demands!"));
                                    attacker.addPrestige(-MainRegistry.fabricateCost * 2, player.field_70170_p);
                                    attacker.addFabricateTime(60.0f, player.field_70170_p);
                                    attacker.enemy = victim;
                                    attacker.markEnemy(player.field_70170_p, attacker.name, victim.name);
                                } else if (attacker.getFabricatetime() > 0.0f && attacker.enemy != null) {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already planning a revolt! Use /c info to see the remaining time and target!"));
                                } else if (attacker.getWartime() > 0.0f && attacker.enemy != null) {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already revolting!"));
                                } else if (attacker.getCanDeclareTime() > 0.0f && attacker.enemy != null) {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "The revolt is ready! Use /c declare to rise up!"));
                                }
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "World peace mode is enabled!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You do not have enough prestige (" + MainRegistry.fabricateCost * 2 + ") to start a revolution!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot revolt until the treaty expires! (" + attacker.getPeaceTreaty() + " minutes)"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Your target does not have enough members online to be considered online!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to start revolts!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You need to be in a clowder that is a vassal!"));
        }
    }

    private void cmdPreemptive(ICommandSender sender, String name) {
        Clowder victim;
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder clowder2 = victim = name == null ? Clowder.getClowderFromPlayer((EntityPlayer)player) : Clowder.getClowderFromName(name);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (!victim.isRaidable()) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "The aggressors are not considered 'online'!"));
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Keep an eye on their /c info for our chance to strike back!"));
                } else if (victim.enemy == clowder && victim.getCanDeclareTime() > 0.0f && victim.getWartime() <= 0.0f) {
                    if (Clowder.getClowderFromName(clowder.treaty1) == clowder.enemy) {
                        clowder.treatyTime1 = 0.0f;
                        clowder.treaty1 = "nobody2584369";
                    } else if (Clowder.getClowderFromName(clowder.treaty2) == clowder.enemy) {
                        clowder.treatyTime2 = 0.0f;
                        clowder.treaty2 = "nobody2584369";
                    } else if (Clowder.getClowderFromName(clowder.treaty3) == clowder.enemy) {
                        clowder.treatyTime3 = 0.0f;
                        clowder.treaty3 = "nobody2584369";
                    } else if (Clowder.getClowderFromName(clowder.treaty4) == clowder.enemy) {
                        clowder.treatyTime4 = 0.0f;
                        clowder.treaty4 = "nobody2584369";
                    } else if (Clowder.getClowderFromName(clowder.treaty5) == clowder.enemy) {
                        clowder.treatyTime5 = 0.0f;
                        clowder.treaty5 = "nobody2584369";
                    } else if (Clowder.getClowderFromName(clowder.treaty6) == clowder.enemy) {
                        clowder.treatyTime6 = 0.0f;
                        clowder.treaty6 = "nobody2584369";
                    } else if (Clowder.getClowderFromName(clowder.treaty7) == clowder.enemy) {
                        clowder.treatyTime7 = 0.0f;
                        clowder.treaty7 = "nobody2584369";
                    }
                    clowder.save(player.field_70170_p);
                    victim.addWarTime(60.0f, player.field_70170_p);
                    victim.endDeclareTime(player.field_70170_p);
                    for (Clowder everyone : Clowder.clowders) {
                        everyone.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + clowder.name + " has declared a preemptive war against " + victim.name + "!"));
                        player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiWar", 2.0f, 1.0f);
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "That clowder is not enough of a threat!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to declare a preemptive war!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdSuppress(ICommandSender sender, String name) {
        Clowder victim;
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder clowder2 = victim = name == null ? Clowder.getClowderFromPlayer((EntityPlayer)player) : Clowder.getClowderFromName(name);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (victim.enemy == clowder && victim.suzerain == clowder && victim.getFabricatetime() > 0.0f && victim.getWartime() <= 0.0f) {
                    victim.addWarTime(30.0f, player.field_70170_p);
                    victim.endDeclareTime(player.field_70170_p);
                    for (Clowder everyone : Clowder.clowders) {
                        everyone.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + victim.name + "'s separatist movement from " + clowder.name + " has become an armed rebellion!"));
                        player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiWar", 2.0f, 1.0f);
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "That clowder is either not your vassal or is not revolting!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to order a rebel crack-down!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdAbort(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (clowder.getWartime() > 0.0f) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "It's too late. The war will go on until we win or die!"));
                } else if (clowder.getCanDeclareTime() > 0.0f || clowder.getFabricatetime() > 0.0f) {
                    clowder.notifyAll(player.field_70170_p, new ChatComponentText(LIST + "Our border conflict was shamefully cancelled!"));
                    clowder.notifyAll(player.field_70170_p, new ChatComponentText(ERROR + "We only get half of our prestige back..."));
                    clowder.notifyAll(player.field_70170_p, new ChatComponentText(ERROR + "Also we have wasted our skirmish chance of the day..."));
                    clowder.enemy.notifyAll(player.field_70170_p, new ChatComponentText(LIST + "Merely a bluff! " + clowder.name + " has abandoned the border skirmish they were preparing against us!"));
                    clowder.pussy(player.field_70170_p);
                    clowder.addPrestige((float)MainRegistry.fabricateCost * 0.5f, player.field_70170_p);
                    if (clowder.suzerain != null) {
                        clowder.suzerain.notifyAll(player.field_70170_p, new ChatComponentText(LIST + "Our vassal, " + clowder.name + " has cancelled their border skirmish preparations. Perhaps we should aid their next endeavor?"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "We have no skirmish preparations to cancel!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to cancel war!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdRelease(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder vassal = Clowder.getClowderFromName(name);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (clowder.getWartime() > 0.0f) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot release vassals while you are in an offensive war"));
                } else if (vassal.suzerain == clowder) {
                    if (vassal.getPeaceTreaty() <= 0.0f) {
                        vassal.suzerain = null;
                        vassal.suzerainS = "nobody2584369";
                        vassal.bitch = false;
                        ClowderData.getData(player.field_70170_p).func_76185_a();
                        clowder.notifyAll(player.field_70170_p, new ChatComponentText(LIST + "Our vassal " + vassal.name + " has been released!"));
                        vassal.notifyAll(player.field_70170_p, new ChatComponentText(LIST + clowder.name + " has voluntarily granted us independence"));
                        if (vassal.getFabricatetime() > 0.0f && vassal.enemy == clowder || vassal.getWartime() > 0.0f && vassal.enemy == clowder) {
                            vassal.pussy(player.field_70170_p);
                            vassal.addPrestige(MainRegistry.fabricateCost * 2, player.field_70170_p);
                            vassal.notifyAll(player.field_70170_p, new ChatComponentText(LIST + "We also get back the prestige we spent on the planned revolt!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot release them until after the treaty expires! (" + vassal.getPeaceTreaty() + " minutes)"));
                    }
                }
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to release vassals!"));
        }
    }

    private void cmdDeclareWar(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (clowder.enemy != null) {
                    if (clowder.getFabricatetime() > 1.0f) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are still fabricating the war declaration!"));
                    } else if (clowder.getCanDeclareTime() > 0.0f && clowder.getWartime() <= 0.0f) {
                        clowder.addWarTime(60.0f, player.field_70170_p);
                        clowder.endDeclareTime(player.field_70170_p);
                        clowder.save(player.field_70170_p);
                        for (Clowder everyone : Clowder.clowders) {
                            everyone.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + clowder.name + " has started a border skirmish against " + clowder.enemy.name + "!"));
                            player.field_70170_p.func_72908_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, "hfr:item.hoiWar", 2.0f, 1.0f);
                            if (everyone.suzerain != clowder) continue;
                            everyone.notifyAll(player.field_70170_p, new ChatComponentText(TITLE + "Since they are our master, we are automatically involved in their skirmish!"));
                        }
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You have no valid target!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to declare war!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdProtectLand(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.targeted) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                        ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                        if (meta != null) {
                            TileEntity te = sender.func_130014_f_().func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                            if (te != null && te instanceof TileEntityFlagBig) {
                                TileEntityFlagBig flag = (TileEntityFlagBig)te;
                                if (this.insideBorders(new ClowderTerritory.CoordPair(flag.field_145851_c / 16, flag.field_145849_e / 16))) {
                                    if (clowder.getHolyLand() < 3.0f) {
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
                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You already have too many core territories. Undo some with /c unprotectLand first!"));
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
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to set core territories!"));
                }
                System.out.println("holyland points: " + clowder.getHolyLand());
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot change core territories while being targeted for a skirmish!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdUnprotectLand(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.targeted) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                        ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                        if (meta != null) {
                            TileEntity te = sender.func_130014_f_().func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                            if (te != null && te instanceof TileEntityFlagBig) {
                                TileEntityFlagBig flag = (TileEntityFlagBig)te;
                                if (this.insideBorders(new ClowderTerritory.CoordPair(flag.field_145851_c / 16, flag.field_145849_e / 16))) {
                                    if (clowder.protectDelay < 1.0f) {
                                        if (flag.holyLand) {
                                            ClowderTerritory.Ownership oldOwner = meta.owner;
                                            flag.holyLand = false;
                                            clowder.protectReset(player.field_70170_p);
                                            flag.func_70296_d();
                                            clowder.addholyLand(-1, player.field_70170_p);
                                            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "This province is no longer marked as a core territory!"));
                                            clowder.save(player.field_70170_p);
                                            ClowderData.getData(sender.func_130014_f_()).func_76185_a();
                                        } else {
                                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This province is not a core territory!"));
                                        }
                                    } else {
                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You have unprotected a province recently!"));
                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Try again in " + clowder.getProtectDelay() + " minutes!"));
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
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to set core territories!"));
                }
                System.out.println("holyland points: " + clowder.getHolyLand());
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot change core territory when being targeted for a skirmish!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdSuckoff(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.suzerain == null) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    Clowder toApply = Clowder.getClowderFromName(name);
                    if (toApply != null) {
                        clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + sender.func_70005_c_() + " sent tribute offer to " + toApply.getDecoratedName() + "!"));
                        toApply.dickSuckers.add(player.getDisplayName());
                        toApply.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Player " + sender.func_70005_c_() + " of " + clowder.name + " is offering to pay us tribute to avoid our wrath!"));
                        toApply.notifyAll(player.field_70170_p, new ChatComponentText(INFO + " Use /c accepttribute " + sender.func_70005_c_() + " to accept the offer."));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no clowder with this name!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions for foreign diplomacy!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already a vassal!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You need to be in a clowder!"));
        }
    }

    private void cmdAcceptTribute(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (clowder.dickSuckers.contains(name)) {
                    if (Clowder.getClowderFromPlayerName(name) != null) {
                        Clowder slave = Clowder.getClowderFromPlayerName(name);
                        if (slave != clowder) {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "We accepted " + name + "'s offer to make " + slave.name + " our tributary!"));
                            slave.notifyAll(player.field_70170_p, new ChatComponentText(INFO + clowder.name + " accepted our offer. We are now their tributary."));
                            slave.suzerain = clowder;
                            slave.suzerainS = clowder.name;
                            slave.addPeaceTreaty(60.0f, player.field_70170_p);
                            slave.vassalize(player.field_70170_p, clowder.name, slave.name);
                            if (clowder.enemy == slave) {
                                clowder.pussy(player.field_70170_p);
                                slave.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Because " + clowder.name + " accepted our offer, their war goals against us were cancelled."));
                                clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Because " + slave.name + " is now our tributary, our war goals against them have been cancelled."));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "We cannot become our own tributary"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in another clowder!"));
                    }
                    clowder.dickSuckers.remove(name);
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player has no active application!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to manage applications!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdBefriend(ICommandSender sender, String name) {
        EntityPlayerMP envoy = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder diplomat = Clowder.getClowderFromPlayer((EntityPlayer)envoy);
        if (diplomat != null) {
            if (diplomat.suzerain == null) {
                if (diplomat.getPermLevel(envoy.getDisplayName()) > 1) {
                    Clowder toApply = Clowder.getClowderFromName(name);
                    if (toApply != null) {
                        if (!diplomat.totalenKrieg && !toApply.totalenKrieg) {
                            if (diplomat.allies.get(toApply) == null) {
                                diplomat.notifyAll(envoy.field_70170_p, new ChatComponentText(INFO + sender.func_70005_c_() + " sent an alliance offer to " + toApply.getDecoratedName() + "!"));
                                toApply.potentialFriends.add(envoy.getDisplayName());
                                toApply.notifyAll(envoy.field_70170_p, new ChatComponentText(INFO + "Player " + sender.func_70005_c_() + " of " + diplomat.name + " wishes to form an alliance!"));
                                toApply.notifyAll(envoy.field_70170_p, new ChatComponentText(INFO + " Use /c acceptfriend " + sender.func_70005_c_() + " to accept the offer."));
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "We are already allies!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Alliances cannot change during total war!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no clowder with this name!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions for foreign diplomacy!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Tributaries cannot form alliances!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You need to be in a clowder!"));
        }
    }

    private void cmdAcceptFriend(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.suzerain == null) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    if (clowder.potentialFriends.contains(name)) {
                        if (Clowder.getClowderFromPlayerName(name) != null) {
                            Clowder friend = Clowder.getClowderFromPlayerName(name);
                            if (friend != clowder) {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "We accepted " + name + "'s offer to make " + friend.name + " our ally!"));
                                friend.notifyAll(player.field_70170_p, new ChatComponentText(INFO + clowder.name + " accepted our offer. We are now their ally."));
                                clowder.addAlly(player.field_70170_p, friend);
                                friend.addAlly(player.field_70170_p, clowder);
                                if (clowder.enemy == friend) {
                                    clowder.pussy(player.field_70170_p);
                                    friend.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Because " + clowder.name + " accepted our alliance offer, their war goals against us were cancelled."));
                                    clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Because " + friend.name + " is now our ally, our war goals against them have been cancelled."));
                                }
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "We cannot become our own ally"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in another clowder!"));
                        }
                        clowder.potentialFriends.remove(name);
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player has no active application!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to manage applications!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Tributaries cannot form alliances!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdList(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        for (Clowder c : Clowder.clowders) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + c.getDecoratedName() + " - " + c.motd));
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + c.members.size() + " members"));
        }
        if (Clowder.clowders.isEmpty()) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "There are no clowders as of now. Use /clowder create <name>"));
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "to start your own clowder!"));
        }
    }

    private void cmdMOTD(ICommandSender sender, String[] motd) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                String stitched = "";
                for (int i = 1; i < motd.length; ++i) {
                    stitched = stitched + motd[i] + " ";
                }
                stitched = stitched.trim();
                clowder.setMotd(stitched, (EntityPlayer)player);
                sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Set clowder MotD to " + stitched + "!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to change this clowder's MOTD!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    public void cmdOwner(ICommandSender sender, String owner) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 2) {
                if (clowder.members.get(owner) != null) {
                    clowder.transferOwnership(player.field_70170_p, owner);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Transfered leadership to player " + owner + "!"));
                    clowder.notifyLeader(player.field_70170_p, new ChatComponentText(INFO + "You are now this clowder's new leader!"));
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in your clowder!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not the owner of the clowder!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdApply(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder == null) {
            Clowder toApply = Clowder.getClowderFromName(name);
            if (toApply != null) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Sent application to " + toApply.getDecoratedName() + "!"));
                toApply.applications.add(player.getDisplayName());
                toApply.notifyLeader(player.field_70170_p, new ChatComponentText(INFO + "Player " + sender.func_70005_c_() + " would like to join your clowder!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "There is no clowder with this name!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are already in a clowder!"));
        }
    }

    public static void cmdLeave(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.bitch) {
                if (clowder.getPermLevel(player.getDisplayName()) < 3) {
                    clowder.removeMember(player.field_70170_p, player.getDisplayName());
                    sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "You left this clowder!"));
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can not leave a clowder you own!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Bitches can not leave a clowder!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    public void cmdAccept(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (clowder.applications.contains(name)) {
                    if (Clowder.getClowderFromName(name) == null) {
                        clowder.addMember(player.field_70170_p, name);
                        sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Added player " + name + " to your clowder!"));
                        clowder.notifyPlayer(player.field_70170_p, name, new ChatComponentText(INFO + "You have been accepted into " + clowder.getDecoratedName() + "!"));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is already in another clowder!"));
                    }
                    clowder.applications.remove(name);
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player has no active application!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to manage applications!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    public void cmdDeny(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                if (clowder.applications.contains(name)) {
                    if (Clowder.getClowderFromName(name) == null) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Denied player " + sender.func_70005_c_() + "'s application!"));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is already in another clowder!"));
                    }
                    clowder.applications.remove(name);
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player has no active application!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to manage applications!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdApplicants(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Applicants:"));
                int cnt = 0;
                for (String key : clowder.applications) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "-" + key));
                    ++cnt;
                }
                if (cnt == 0) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "None!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to manage applications!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdKick(ICommandSender sender, String kickee) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.bitch) {
                if (!clowder.targeted) {
                    if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                        if (clowder.members.get(kickee) != null) {
                            if (player.getDisplayName().equals(kickee)) {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "You can not kick yourself, idiot!"));
                            } else {
                                clowder.notifyPlayer(player.field_70170_p, kickee, new ChatComponentText(CRITICAL + "You have been kicked from your clowder!"));
                                clowder.removeMember(player.field_70170_p, kickee);
                                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Kicked player " + kickee + "!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in your clowder!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to kick members!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot kick members when you are being targeted by enemy war goals!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Bitches cannot kick clowder members!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdUnfriend(ICommandSender sender, String kickee) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder formerFriend = Clowder.getClowderFromName(kickee);
        if (clowder != null) {
            if (!clowder.bitch) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    if (formerFriend != null) {
                        if (clowder == formerFriend) {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(CRITICAL + "You can not unfriend yourself, idiot!"));
                        } else if (!clowder.totalenKrieg && !formerFriend.totalenKrieg) {
                            formerFriend.notifyAll(player.field_70170_p, new ChatComponentText(INFO + clowder.name + " has cancelled our alliance!"));
                            clowder.removeAlly(player.field_70170_p, kickee);
                            formerFriend.removeAlly(player.field_70170_p, clowder.name);
                            clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Friendship with " + kickee + " has ended!"));
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Alliances cannot change during total war!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This action does not exist."));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to cancel alliances!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Bitches cannot perform diplomacy"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdFlag(ICommandSender sender, String flag) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                ClowderFlag f = ClowderFlag.getFromName(flag.toLowerCase());
                if (f != ClowderFlag.NONE) {
                    clowder.flag = f;
                    sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Changed flag to " + flag + "!"));
                    PacketDispatcher.wrapper.sendTo((IMessage)new ClowderFlagPacket(clowder, ""), player);
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This flag does not exist!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to change this clowder's flag!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdSethome(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts((int)player.field_70165_t, (int)player.field_70161_v);
                if (owner != null && owner.zone == ClowderTerritory.Zone.FACTION && owner.owner == clowder) {
                    if (clowder.sethomeDelay <= 0.0f) {
                        clowder.setHome(player.field_70165_t, player.field_70163_u, player.field_70161_v, (EntityPlayer)player);
                        clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Home set!"));
                        clowder.addSethomeDelay(15.0f, player.field_70170_p);
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Please wait " + (int)clowder.sethomeDelay + " minutes to set home again!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can not set the home outside of your claimed land!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to set this clowder's home point!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdSetAllyWarp(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts((int)player.field_70165_t, (int)player.field_70161_v);
                if (owner != null && owner.zone == ClowderTerritory.Zone.FACTION && owner.owner == clowder) {
                    if (clowder.sethomeDelay <= 0.0f) {
                        clowder.setAllyWarp(player.field_70165_t, player.field_70163_u, player.field_70161_v, (EntityPlayer)player);
                        clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Ally Warp set!"));
                        clowder.addSethomeDelay(15.0f, player.field_70170_p);
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Please wait " + (int)clowder.sethomeDelay + " minutes to move the alliance rally-point!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can not set the Ally Warp outside of your claimed land!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to set this clowder's Ally Warp point!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdHome(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts((int)player.field_70165_t, (int)player.field_70161_v);
            if (owner != null && (owner.zone == ClowderTerritory.Zone.WARZONE || owner.zone == ClowderTerritory.Zone.FACTION && owner.owner != clowder && clowder.allies.get(owner.owner) == null)) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can not teleport home f territory!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Please stand still for 10 seconds!"));
                Clowder.teleports.put(System.currentTimeMillis() + 10000L, new Clowder.ScheduledTeleport(clowder.homeX, clowder.homeY, clowder.homeZ, player.getDisplayName(), true));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdAllyWarp(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        Clowder ally = Clowder.getClowderFromName(name);
        if (clowder != null) {
            if (ally != null) {
                ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts((int)player.field_70165_t, (int)player.field_70161_v);
                if (owner != null && (owner.zone == ClowderTerritory.Zone.WARZONE || owner.zone == ClowderTerritory.Zone.FACTION && owner.owner != clowder && clowder.allies.get(owner.owner) == null)) {
                    System.out.println("alliesS get owner name: " + clowder.alliesS.get(owner.owner.name) + " owner.owner name: " + owner.owner.name);
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can not teleport to an Ally Warp from unfriendly territory!"));
                } else if (ally.allies.get(clowder) != null) {
                    if (ally.allyWarpX != 0 && ally.allyWarpY != 0 && ally.allyWarpZ != 0) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Please stand still for 10 seconds!"));
                        Clowder.teleports.put(System.currentTimeMillis() + 10000L, new Clowder.ScheduledTeleport(ally.allyWarpX, ally.allyWarpY, ally.allyWarpZ, player.getDisplayName(), true, true, ally.name));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + name + " did not set an alliance rally-point!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + name + " is not our ally!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + name + " is not a valid clowder!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdAddWarp(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.warps.containsKey(name)) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This warp already exists!"));
                return;
            }
            if (clowder.getPrestige() < (float)MainRegistry.warpCost) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You need at least " + MainRegistry.warpCost + " prestige to create a warp!"));
                return;
            }
            int code = clowder.tryAddWarp((EntityPlayer)player, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v, name);
            if (code == 0) {
                clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + "Created warp " + name + "!"));
                clowder.addPrestige(-MainRegistry.warpCost, player.field_70170_p);
                clowder.save(player.field_70170_p);
            } else if (code == 1) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Cannot create warp outside of your territory!"));
            } else if (code == 2) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "No nearby warp tents!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdDelWarp(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.warps.containsKey(name)) {
                clowder.warps.remove(name);
                clowder.save(player.field_70170_p);
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Deleted warp!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This warp does not exist!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdWarp(ICommandSender sender, String name) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.warps.containsKey(name)) {
                ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts((int)player.field_70165_t, (int)player.field_70161_v);
                if (owner != null && (owner.zone == ClowderTerritory.Zone.WARZONE || owner.zone == ClowderTerritory.Zone.FACTION && owner.owner != clowder && clowder.allies.get(owner.owner) == null)) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can not warp in unfriendly territory!"));
                    return;
                }
                int[] warp = clowder.warps.get(name);
                if (warp == null) {
                    return;
                }
                IChunkProvider provider = player.field_70170_p.func_72863_F();
                for (int i = 2; i <= 5; ++i) {
                    int[] pos;
                    ForgeDirection dir = ForgeDirection.getOrientation((int)i);
                    provider.func_73158_c(warp[0] + dir.offsetX * 2 >> 4, warp[2] + dir.offsetZ * 2 >> 4);
                    int tentX = warp[0] + dir.offsetX * 2;
                    int tentZ = warp[2] + dir.offsetZ * 2;
                    Block block = player.field_70170_p.func_147439_a(tentX, warp[1], tentZ);
                    if (block != ModBlocks.tp_tent || (pos = ((BlockDummyable)ModBlocks.tp_tent).findCore(player.field_70170_p, tentX, warp[1], tentZ)) == null) continue;
                    provider.func_73158_c(pos[0] >> 4, pos[2] >> 4);
                    TileEntityProp tent = (TileEntityProp)player.field_70170_p.func_147438_o(pos[0], pos[1], pos[2]);
                    if (!tent.warp.equals(name) || !tent.operational()) continue;
                    sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Please stand still for 10 seconds!"));
                    Clowder.teleports.put(System.currentTimeMillis() + 10000L, new Clowder.ScheduledTeleport(warp[0], warp[1], warp[2], player.getDisplayName(), name));
                    return;
                }
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Warp tent not found! Make sure it still exists or remove this warp!"));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This warp does not exist!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdWarps(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "Availible warps:"));
            for (String s : clowder.warps.keySet()) {
                int[] pos = clowder.warps.get(s);
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + s));
                sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + " x:" + pos[0] + " y:" + pos[1] + " z:" + pos[2]));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdBalance(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPrestige() > 0.0f) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Current prestige balance: " + LIST + clowder.getPrestige()));
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "It seems like you're bankrupt."));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdDeposit(ICommandSender sender, String a) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        int amount = CommandClowder.func_71526_a((ICommandSender)sender, (String)a);
        if (clowder != null) {
            if (amount <= 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot deposit 0 or less prestige!"));
                return;
            }
            for (int i = 0; i < amount; ++i) {
                if (!player.field_71071_by.func_146028_b(ModItems.province_point)) {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Deposited " + i + " prestige!"));
                    clowder.save(player.field_70170_p);
                    player.field_71069_bz.func_75142_b();
                    return;
                }
                player.field_71071_by.func_146026_a(ModItems.province_point);
                clowder.addPrestige(1.0f, player.field_70170_p);
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Deposited " + amount + " prestige!"));
            clowder.save(player.field_70170_p);
            player.field_71069_bz.func_75142_b();
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdWithdraw(ICommandSender sender, String a) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        int amount = CommandClowder.func_71526_a((ICommandSender)sender, (String)a);
        if (clowder != null) {
            if (amount <= 0) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot withdraw 0 or less prestige!"));
                return;
            }
            amount = Math.min(amount, (int)clowder.getPrestige());
            if (clowder.getPrestige() == 0.0f) {
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "It seems like you're bankrupt."));
                return;
            }
            clowder.addPrestige(-1.0f, player.field_70170_p);
            for (int i = 0; i < amount; ++i) {
                if (player.field_71071_by.func_70441_a(new ItemStack(ModItems.province_point))) continue;
                sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Withdrew " + i + " prestige!"));
                clowder.save(player.field_70170_p);
                player.field_71069_bz.func_75142_b();
                return;
            }
            sender.func_145747_a((IChatComponent)new ChatComponentText(INFO + "Withdrew " + amount + " prestige!"));
            clowder.save(player.field_70170_p);
            player.field_71069_bz.func_75142_b();
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdListflags(ICommandSender sender, String page) {
        int fpp = 20;
        int p = CommandClowder.func_71526_a((ICommandSender)sender, (String)page);
        int pages = (int)Math.ceil((double)ClowderFlag.getFlags().size() / (double)fpp);
        if (p < 1 || p > pages) {
            p = 1;
        }
        sender.func_145747_a((IChatComponent)new ChatComponentText(TITLE + "[" + p + "/" + pages + "] List of available flags:"));
        for (int i = (p - 1) * fpp; i < p * fpp && i < ClowderFlag.values().length; ++i) {
            if (!ClowderFlag.values()[i].show) continue;
            sender.func_145747_a((IChatComponent)new ChatComponentText(LIST + "-" + ClowderFlag.values()[i].name));
        }
    }

    private void cmdClaim(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.bitch) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                    if (meta != null) {
                        if (meta.owner.zone == ClowderTerritory.Zone.WILDERNESS || meta.owner.zone == ClowderTerritory.Zone.FACTION && meta.owner.owner.getPrestige() <= 0.0f && meta.owner.owner.getPrestigeGen() - meta.owner.owner.getPrestigeReq() < 0.0f) {
                            TileEntity te = sender.func_130014_f_().func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                            if (te != null && te instanceof TileEntityFlagBig) {
                                TileEntityFlagBig flag = (TileEntityFlagBig)te;
                                if (this.insideBorders(new ClowderTerritory.CoordPair(flag.field_145851_c / 16, flag.field_145849_e / 16))) {
                                    if (clowder.getPrestige() >= (float)flag.getCost()) {
                                        clowder.addPrestige(-flag.getCost(), sender.func_130014_f_());
                                        clowder.addPrestigeReq(flag.getCost(), sender.func_130014_f_());
                                        ClowderTerritory.Ownership oldOwner = meta.owner;
                                        flag.owner = clowder;
                                        flag.func_70296_d();
                                        for (ClowderTerritory.CoordPair a : flag.claim) {
                                            ClowderTerritory.setOwnerForCoord(sender.func_130014_f_(), a, clowder, flag.field_145851_c, flag.field_145848_d, flag.field_145849_e, flag.provinceName);
                                        }
                                        flag.isCappable = true;
                                        MinecraftForge.EVENT_BUS.post((Event)new RegionOwnershipChangedEvent(oldOwner, meta.owner, flag.provinceName));
                                        flag.func_70296_d();
                                        ClowderData.getData(sender.func_130014_f_()).func_76185_a();
                                    } else {
                                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You already claimed to your capacity. Get more prestige and make sure you have enough to maintain your claims!"));
                                    }
                                } else {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This province is out of bounds."));
                                }
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Wait.. there is no flag! Let an admin know!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot claim here"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not standing in any region (most likely you are in the ocean or out of the map)"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Your authority is not high enough to manage territory"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Bitches cannot claim land"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder"));
        }
    }

    private void cmdUnclaim(ICommandSender sender) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (!clowder.bitch) {
                if (clowder.getPermLevel(player.getDisplayName()) > 1) {
                    ClowderTerritory.TerritoryMeta meta = ClowderTerritory.territories.get(ClowderTerritory.coordsToCode(new ClowderTerritory.CoordPair(player.field_70176_ah, player.field_70164_aj)));
                    if (meta != null && meta.owner != new ClowderTerritory.Ownership(ClowderTerritory.Zone.WILDERNESS)) {
                        boolean warDeclared;
                        boolean bl = warDeclared = clowder.getWartime() > 0.0f || clowder.enemy != null && clowder.enemy.getWartime() > 0.0f || clowder.targeted;
                        if (!warDeclared || meta.owner.owner != clowder) {
                            if (meta.owner.zone == ClowderTerritory.Zone.FACTION && (meta.owner.owner == clowder || meta.owner.owner.getPrestige() <= 0.0f)) {
                                TileEntity te = sender.func_130014_f_().func_147438_o(meta.flagX, meta.flagY, meta.flagZ);
                                if (te != null && te instanceof TileEntityFlagBig) {
                                    TileEntityFlagBig flag = (TileEntityFlagBig)te;
                                    clowder.addPrestigeReq(-flag.getCost(), sender.func_130014_f_());
                                    flag.owner = null;
                                    ClowderTerritory.Ownership to = new ClowderTerritory.Ownership(ClowderTerritory.Zone.WILDERNESS);
                                    MinecraftForge.EVENT_BUS.post((Event)new RegionOwnershipChangedEvent(meta.owner, to, flag.provinceName));
                                    for (ClowderTerritory.CoordPair a : flag.claim) {
                                        ClowderTerritory.setWildernessForCoord(sender.func_130014_f_(), a);
                                    }
                                    flag.isCappable = false;
                                    flag.func_70296_d();
                                    ClowderData.getData(sender.func_130014_f_()).func_76185_a();
                                } else {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Wait.. there is no flag! Let an admin know!"));
                                }
                            } else {
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot unclaim here"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You cannot unclaim your own regions while at war you moron"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Why would you unclaim wilderness?"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Your authority is not high enough to manage territory"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Bitches cannot unclaim. Wouldn't want you transfering land to an alt!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder"));
        }
    }

    private void cmdPromote(ICommandSender sender, String promotee) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 2) {
                if (clowder.members.get(promotee) != null) {
                    if (clowder.getPermLevel(promotee) == 1) {
                        clowder.promote(player.field_70170_p, promotee);
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is already promoted!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in your clowder!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to promote members!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdDisembark(ICommandSender sender, String driverName) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        EntityPlayer driver = player.field_70170_p.func_72924_a(driverName);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (driver != null) {
                if (clowder.members.get(driverName) != null) {
                    boolean vehicleDetected = false;
                    for (int i = 0; i < player.field_71071_by.field_70462_a.length; ++i) {
                        if (player.field_71071_by.field_70462_a[i] == null || !(player.field_71071_by.field_70462_a[i].func_77973_b() instanceof ItemPlane) && !(player.field_71071_by.field_70462_a[i].func_77973_b() instanceof ItemVehicle) && !(player.field_71071_by.field_70462_a[i].func_77973_b() instanceof ItemMecha)) continue;
                        vehicleDetected = true;
                    }
                    if (!vehicleDetected) {
                        if (driver.field_70154_o != null && driver.field_70154_o instanceof EntitySeat) {
                            EntityDriveable vehicle = ((EntitySeat)driver.field_70154_o).driveable;
                            Integer WarpLimit = vehicle.driveableData.WarpLimit;
                            if (vehicle.getDriveableType().transport && vehicle != null && WarpLimit != null) {
                                if (WarpLimit > 0) {
                                    MinecraftServer.func_71276_C().func_71187_D().func_71556_a((ICommandSender)MinecraftServer.func_71276_C(), "tp " + player.getDisplayName() + " " + driverName);
                                    clowder.notifyAll(player.field_70170_p, new ChatComponentText(INFO + player.getDisplayName() + " is disembarking from " + driverName + "'s transport!"));
                                    --vehicle.driveableData.WarpLimit;
                                } else {
                                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This vehicle's warp limit has been exceeded! Try again later or try another transport!"));
                                }
                            } else {
                                System.out.println("transport config enabled?: " + vehicle.getDriveableType().transport);
                                System.out.println("is transport vehicle null?: " + vehicle == null);
                                System.out.println("is warp limit null?: " + WarpLimit == null);
                                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + driverName + " is not driving a valid transport vehicle!"));
                            }
                        } else {
                            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + driverName + " is not driving a vehicle!"));
                        }
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You may NOT disembark when a vehicle is in your inventory!"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in your clowder!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + driverName + " does not exist?"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    private void cmdDemote(ICommandSender sender, String demotee) {
        EntityPlayerMP player = CommandClowder.func_71521_c((ICommandSender)sender);
        Clowder clowder = Clowder.getClowderFromPlayer((EntityPlayer)player);
        if (clowder != null) {
            if (clowder.getPermLevel(player.getDisplayName()) > 2) {
                if (clowder.members.get(demotee) != null) {
                    if (demotee.equals(player.getDisplayName())) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You can't demote yourself!"));
                        return;
                    }
                    if (clowder.getPermLevel(demotee) == 2) {
                        clowder.demote(player.field_70170_p, demotee);
                    } else if (clowder.getPermLevel(demotee) != 3) {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is already demoted!"));
                    } else {
                        sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "Are you seriously trying to demote the clowder's leader?"));
                    }
                } else {
                    sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "This player is not in your clowder!"));
                }
            } else {
                sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You lack the permissions to demote members!"));
            }
        } else {
            sender.func_145747_a((IChatComponent)new ChatComponentText(ERROR + "You are not in any clowder!"));
        }
    }

    public List func_71516_a(ICommandSender p_71516_1_, String[] p_71516_2_) {
        return CommandClowder.func_71530_a((String[])p_71516_2_, (String[])MinecraftServer.func_71276_C().func_71213_z());
    }
}

