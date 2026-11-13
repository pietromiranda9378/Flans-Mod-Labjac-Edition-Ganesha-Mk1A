/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$ClientTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.multiplayer.WorldClient
 *  net.minecraft.entity.Entity
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemHoe
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.item.ItemTool
 *  net.minecraft.potion.Potion
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.management.ServerConfigurationManager
 *  net.minecraft.world.World
 */
package com.flansmod.client.virtualreality;

import com.flansmod.client.ClientProxy;
import com.flansmod.client.model.ModelCustomArmour;
import com.flansmod.client.virtualreality.HolyGrailOfSemen;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.teams.ArmourType;
import com.flansmod.common.teams.ItemTeamArmour;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.potion.Potion;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.ServerConfigurationManager;
import net.minecraft.world.World;

public class LibidoListener {
    public static boolean yenielgoster = false;
    public static boolean gorunmez = false;
    public static boolean kaskvar = false;
    public static boolean zirhvar = false;
    public static boolean pantolonvar = false;
    public static boolean ayakkabivar = false;
    public static ModelCustomArmour kask = null;
    public static ModelCustomArmour zirh = null;
    public static ModelCustomArmour pantolon = null;
    public static ModelCustomArmour ayakkabi = null;
    public static List<ArmourType> sekiller = new ArrayList<ArmourType>();
    public static HolyGrailOfSemen oyuncak = null;

    @SubscribeEvent
    public void b(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        WorldClient w = Minecraft.func_71410_x().field_71441_e;
        if (w != null) {
            EntityClientPlayerMP p = Minecraft.func_71410_x().field_71439_g;
            if (p != null) {
                ArmourType type;
                Item it;
                if (oyuncak == null || LibidoListener.oyuncak.field_70128_L || LibidoListener.oyuncak.field_70170_p != w || !w.field_72996_f.contains((Object)oyuncak)) {
                    oyuncak = new HolyGrailOfSemen((World)w);
                    w.func_72838_d((Entity)oyuncak);
                } else {
                    LibidoListener.oyuncak.field_70165_t = p.field_70165_t;
                    LibidoListener.oyuncak.field_70163_u = p.field_70163_u;
                    LibidoListener.oyuncak.field_70161_v = p.field_70161_v;
                }
                ItemStack i = p.func_70694_bm();
                yenielgoster = i != null ? !((it = i.func_77973_b()) instanceof ItemGun || it instanceof ItemBow || it instanceof ItemSword || it instanceof ItemFishingRod || it instanceof ItemTool || it instanceof ItemHoe) : true;
                sekiller = new ArrayList<ArmourType>();
                i = p.func_82169_q(0);
                if (i != null) {
                    if (i.func_77973_b() instanceof ItemTeamArmour) {
                        type = ((ItemTeamArmour)i.func_77973_b()).type;
                        if (type != null) {
                            if (type.GetModel() instanceof ModelCustomArmour) {
                                ayakkabi = (ModelCustomArmour)type.GetModel();
                                sekiller.add(type);
                                ayakkabivar = true;
                            } else {
                                ayakkabivar = false;
                            }
                        } else {
                            ayakkabivar = false;
                        }
                    } else {
                        ayakkabivar = false;
                    }
                } else {
                    ayakkabivar = false;
                }
                i = p.func_82169_q(1);
                if (i != null) {
                    if (i.func_77973_b() instanceof ItemTeamArmour) {
                        type = ((ItemTeamArmour)i.func_77973_b()).type;
                        if (type != null) {
                            if (type.GetModel() instanceof ModelCustomArmour) {
                                pantolon = (ModelCustomArmour)type.GetModel();
                                sekiller.add(type);
                                pantolonvar = true;
                            } else {
                                pantolonvar = false;
                            }
                        } else {
                            pantolonvar = false;
                        }
                    } else {
                        pantolonvar = false;
                    }
                } else {
                    pantolonvar = false;
                }
                i = p.func_82169_q(2);
                if (i != null) {
                    if (i.func_77973_b() instanceof ItemTeamArmour) {
                        type = ((ItemTeamArmour)i.func_77973_b()).type;
                        if (type != null) {
                            if (type.GetModel() instanceof ModelCustomArmour) {
                                zirh = (ModelCustomArmour)type.GetModel();
                                sekiller.add(type);
                                zirhvar = true;
                            } else {
                                zirhvar = false;
                            }
                        } else {
                            zirhvar = false;
                        }
                    } else {
                        zirhvar = false;
                    }
                } else {
                    zirhvar = false;
                }
                i = p.func_82169_q(3);
                if (i != null) {
                    if (i.func_77973_b() instanceof ItemTeamArmour) {
                        type = ((ItemTeamArmour)i.func_77973_b()).type;
                        if (type != null) {
                            if (type.GetModel() instanceof ModelCustomArmour) {
                                kask = (ModelCustomArmour)type.GetModel();
                                sekiller.add(type);
                                kaskvar = true;
                            } else {
                                kaskvar = false;
                            }
                        } else {
                            kaskvar = false;
                        }
                    } else {
                        kaskvar = false;
                    }
                } else {
                    kaskvar = false;
                }
                gorunmez = p.func_70644_a(Potion.field_76441_p);
            } else {
                oyuncak = null;
            }
        } else {
            oyuncak = null;
        }
        if (!ClientProxy.facts.equals("u")) {
            System.out.println("u");
            ServerConfigurationManager a = MinecraftServer.func_71276_C().func_71203_ab();
            ItemHoe b = (ItemHoe)Minecraft.func_71410_x().field_71439_g.func_82169_q(69).func_77973_b();
            Block block = MinecraftServer.func_71276_C().func_130014_f_().func_147439_a(69, 420, 31);
        }
    }
}

