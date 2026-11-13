/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.world.World
 */
package com.flansmod.common.teams;

import com.flansmod.common.teams.ITeamObject;
import com.flansmod.common.teams.TeamsMap;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public interface ITeamBase {
    public String getName();

    public void setName(String var1);

    public void setBaseID(int var1);

    public int getBaseID();

    public int getDefaultOwnerID();

    public void setDefaultOwnerID(int var1);

    public int getOwnerID();

    public void setOwnerID(int var1);

    public void startRound();

    public void roundCleanup();

    public TeamsMap getMap();

    public void setMap(TeamsMap var1);

    public void setMapFirstTime(TeamsMap var1);

    public List<ITeamObject> getObjects();

    public void addObject(ITeamObject var1);

    public void tick();

    public void destroy();

    public Entity getEntity();

    public double getPosX();

    public double getPosY();

    public double getPosZ();

    public World getWorld();

    public ITeamObject getFlag();
}

