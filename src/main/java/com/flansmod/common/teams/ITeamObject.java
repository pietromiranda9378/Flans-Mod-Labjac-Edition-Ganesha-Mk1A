/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.teams;

import com.flansmod.common.teams.ITeamBase;

public interface ITeamObject {
    public ITeamBase getBase();

    public void onBaseSet(int var1);

    public void onBaseCapture(int var1);

    public void setBase(ITeamBase var1);

    public void tick();

    public void destroy();

    public double getPosX();

    public double getPosY();

    public double getPosZ();

    public boolean isSpawnPoint();

    public boolean forceChunkLoading();
}

