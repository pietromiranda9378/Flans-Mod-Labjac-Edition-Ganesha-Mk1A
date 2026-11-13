/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Vec3
 */
package com.flansmod.common.teams;

import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import net.minecraft.util.Vec3;

public interface ITeamCapturePoint {
    public int getCapturePointID();

    public String getCapturePointName();

    public int getOwnerTeamID();

    public int getCapturingTeamID();

    public float getCaptureProgress();

    public boolean isContested();

    public boolean canSpawnForTeam(Team var1);

    public Vec3 getSpawnPoint(Team var1);

    public TeamObjectiveSnapshot createObjectiveSnapshot();
}

