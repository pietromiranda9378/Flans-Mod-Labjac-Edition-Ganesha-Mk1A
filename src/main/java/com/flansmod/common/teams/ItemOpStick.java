/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.client.renderer.texture.IIconRegister
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.IIcon
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBaseEdit;
import com.flansmod.common.network.PacketCapturePointEdit;
import com.flansmod.common.teams.EntityConnectingLine;
import com.flansmod.common.teams.ITeamBase;
import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.TeamsManager;
import com.flansmod.common.teams.TeamsMap;
import com.flansmod.common.teams.TileEntitySpawner;
import com.flansmod.common.teams.capturepoint.TileEntityCapturePoint;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ItemOpStick
extends Item {
    public static final String[] teamNames = new String[]{"No Team", "Spectators", "Team 1", "Team 2"};
    public static final String[] stickNames = new String[]{"opStick_ownership", "opStick_connecting", "opStick_mapping", "opStick_destruction", "Shekel", "GunIcon"};
    @SideOnly(value=Side.CLIENT)
    private IIcon[] icons;

    public ItemOpStick() {
        this.func_77655_b("opStick");
        this.func_77627_a(true);
    }

    public boolean func_77629_n_() {
        return true;
    }

    public boolean func_77662_d() {
        return true;
    }

    public void clickedEntity(World world, EntityPlayer player, Entity clicked) {
        if (!(player instanceof EntityPlayerMP)) {
            return;
        }
        if (clicked instanceof ITeamBase) {
            this.clickedBase(world, (EntityPlayerMP)player, (ITeamBase)clicked);
        }
        if (clicked instanceof ITeamObject) {
            this.clickedObject(world, (EntityPlayerMP)player, (ITeamObject)clicked);
        }
    }

    public static void openBaseEditGUI(ITeamBase base, EntityPlayerMP player) {
        String[] maps = new String[TeamsManager.getInstance().maps.values().size()];
        if (maps.length == 0) {
            TeamsManager.messagePlayer(player, "Maps are not yet set up. Use /teams help");
            return;
        }
        int currentMapID = -1;
        int i = 0;
        for (TeamsMap map : TeamsManager.getInstance().maps.values()) {
            maps[i] = map.name;
            if (map == base.getMap()) {
                currentMapID = i;
            }
            ++i;
        }
        if (base instanceof TileEntityCapturePoint) {
            TileEntityCapturePoint point = (TileEntityCapturePoint)base;
            FlansMod.getPacketHandler().sendTo(new PacketCapturePointEdit(base.getBaseID(), base.getName(), point.getSymbol(), point.getCaptureRadius(), maps, currentMapID), player);
        } else {
            FlansMod.getPacketHandler().sendTo(new PacketBaseEdit(base.getBaseID(), base.getName(), maps, currentMapID, base.getDefaultOwnerID()), player);
        }
    }

    public void clickedBase(World world, EntityPlayerMP player, ITeamBase base) {
        int damage = player.field_71071_by.func_70448_g().func_77960_j();
        TeamsManager teamsManager = TeamsManager.getInstance();
        switch (damage) {
            case 0: {
                int currentOwnerID = base.getDefaultOwnerID();
                ++currentOwnerID;
                base.setDefaultOwnerID(currentOwnerID %= 4);
                base.setOwnerID(currentOwnerID);
                for (ITeamObject object : base.getObjects()) {
                    object.onBaseSet(currentOwnerID);
                }
                TeamsManager.messagePlayer(player, "Base owner changed to " + teamNames[currentOwnerID]);
                break;
            }
            case 1: {
                if (player.field_71104_cf == null) {
                    EntityConnectingLine hook = new EntityConnectingLine(world, (EntityPlayer)player, base);
                    world.func_72838_d((Entity)hook);
                    break;
                }
                if (!(player.field_71104_cf instanceof EntityConnectingLine)) break;
                EntityConnectingLine line = (EntityConnectingLine)player.field_71104_cf;
                if (line.connectedTo instanceof ITeamObject) {
                    ITeamObject object = (ITeamObject)line.connectedTo;
                    object.setBase(base);
                    base.addObject(object);
                    line.func_70106_y();
                    player.field_71104_cf = null;
                    TeamsManager.messagePlayer(player, "Successfully connected.");
                    break;
                }
                TeamsManager.messagePlayer(player, "Cannot connect bases to bases.");
                break;
            }
            case 2: {
                ItemOpStick.openBaseEditGUI(base, player);
                break;
            }
            case 3: {
                TeamsMap map = base.getMap();
                if (map != null) {
                    int cx = (int)base.getPosX() >> 4;
                    int cz = (int)base.getPosZ() >> 4;
                    TeamsManager.messagePlayer(player, "\u00a7c[Teams] \u00a7fUnforced base chunk \u00a7e(" + cx + ", " + cz + ")\u00a7f for map \u00a7b" + map.name);
                }
                base.destroy();
                break;
            }
        }
    }

    public void clickedObject(World world, EntityPlayerMP player, ITeamObject object) {
        int damage = player.field_71071_by.func_70448_g().func_77960_j();
        TeamsManager teamsManager = TeamsManager.getInstance();
        switch (damage) {
            case 0: {
                break;
            }
            case 1: {
                if (player.field_71104_cf == null) {
                    EntityConnectingLine hook = new EntityConnectingLine(world, (EntityPlayer)player, object);
                    world.func_72838_d((Entity)hook);
                    break;
                }
                if (!(player.field_71104_cf instanceof EntityConnectingLine)) break;
                EntityConnectingLine line = (EntityConnectingLine)player.field_71104_cf;
                if (line.connectedTo instanceof ITeamBase) {
                    ITeamBase base = (ITeamBase)line.connectedTo;
                    object.setBase(base);
                    base.addObject(object);
                    TeamsMap map = base.getMap();
                    if (map != null) {
                        boolean willForce = object.forceChunkLoading();
                        map.addObjectFirstTime(object);
                        if (willForce) {
                            int cx = (int)object.getPosX() >> 4;
                            int cz = (int)object.getPosZ() >> 4;
                            TeamsManager.messagePlayer(player, "\u00a7a[Teams] \u00a7fForced object chunk \u00a7e(" + cx + ", " + cz + ")\u00a7f for map \u00a7b" + map.name);
                        }
                    }
                    TeamsManager.messagePlayer(player, "Successfully connected.");
                    break;
                }
                TeamsManager.messagePlayer(player, "Cannot connect objects to objects.");
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                TileEntitySpawner sp;
                if (object instanceof TileEntitySpawner && (sp = (TileEntitySpawner)object).getBase() != null && sp.getBase().getMap() != null) {
                    TeamsMap map = sp.getBase().getMap();
                    boolean wasForcedType = object.forceChunkLoading();
                    if (wasForcedType) {
                        int cx = (int)object.getPosX() >> 4;
                        int cz = (int)object.getPosZ() >> 4;
                        TeamsManager.messagePlayer(player, "\u00a7c[Teams] \u00a7fUnforced object chunk \u00a7e(" + cx + ", " + cz + ")\u00a7f for map \u00a7b" + map.name);
                    }
                }
                object.destroy();
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public void func_94581_a(IIconRegister register) {
        this.icons = new IIcon[stickNames.length];
        for (int i = 0; i < stickNames.length; ++i) {
            this.icons[i] = register.func_94245_a("FlansMod:" + stickNames[i]);
            this.field_77791_bV = this.icons[i];
        }
    }

    public IIcon func_77617_a(int damage) {
        int j = MathHelper.func_76125_a((int)damage, (int)0, (int)15);
        return this.icons[j];
    }

    public String func_77667_c(ItemStack stack) {
        return super.func_77658_a() + "." + stack.func_77960_j();
    }
}

