/*
 * Decompiled with CFR 0.152.
 */
package com.flansmod.common.teams;

import com.flansmod.common.teams.DeployLayoutEntry;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TeamsHudSnapshot {
    public static final TeamsHudSnapshot EMPTY = new TeamsHudSnapshot("", 0, 0, false, Collections.emptyList());
    public final String modeKey;
    public final int attackingTeamId;
    public final int defendingTeamId;
    public final boolean usesTickets;
    public final int deployDelaySeconds;
    public final String deployImage;
    public final float deployImageMinU;
    public final float deployImageMinV;
    public final float deployImageMaxU;
    public final float deployImageMaxV;
    public final List<DeployLayoutEntry> deployLayout;
    public final List<TeamObjectiveSnapshot> objectives;

    public TeamsHudSnapshot(String modeKey, int attackingTeamId, int defendingTeamId, boolean usesTickets, List<TeamObjectiveSnapshot> objectives) {
        this(modeKey, attackingTeamId, defendingTeamId, usesTickets, 0, objectives);
    }

    public TeamsHudSnapshot(String modeKey, int attackingTeamId, int defendingTeamId, boolean usesTickets, int deployDelaySeconds, List<TeamObjectiveSnapshot> objectives) {
        this(modeKey, attackingTeamId, defendingTeamId, usesTickets, deployDelaySeconds, "russianSnowCity", 0.0f, 0.0f, 1.0f, 1.0f, Collections.emptyList(), objectives);
    }

    public TeamsHudSnapshot(String modeKey, int attackingTeamId, int defendingTeamId, boolean usesTickets, int deployDelaySeconds, String deployImage, List<DeployLayoutEntry> deployLayout, List<TeamObjectiveSnapshot> objectives) {
        this(modeKey, attackingTeamId, defendingTeamId, usesTickets, deployDelaySeconds, deployImage, 0.0f, 0.0f, 1.0f, 1.0f, deployLayout, objectives);
    }

    public TeamsHudSnapshot(String modeKey, int attackingTeamId, int defendingTeamId, boolean usesTickets, int deployDelaySeconds, String deployImage, float deployImageMinU, float deployImageMinV, float deployImageMaxU, float deployImageMaxV, List<DeployLayoutEntry> deployLayout, List<TeamObjectiveSnapshot> objectives) {
        this.modeKey = modeKey == null ? "" : modeKey;
        this.attackingTeamId = attackingTeamId;
        this.defendingTeamId = defendingTeamId;
        this.usesTickets = usesTickets;
        this.deployDelaySeconds = Math.max(0, deployDelaySeconds);
        this.deployImage = deployImage == null || deployImage.length() == 0 ? "russianSnowCity" : deployImage;
        this.deployImageMinU = TeamsHudSnapshot.clamp01(deployImageMinU);
        this.deployImageMinV = TeamsHudSnapshot.clamp01(deployImageMinV);
        this.deployImageMaxU = TeamsHudSnapshot.clamp01(deployImageMaxU);
        this.deployImageMaxV = TeamsHudSnapshot.clamp01(deployImageMaxV);
        this.deployLayout = deployLayout == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList<DeployLayoutEntry>(deployLayout));
        this.objectives = objectives == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList<TeamObjectiveSnapshot>(objectives));
    }

    public boolean hasObjectives() {
        return !this.objectives.isEmpty();
    }

    private static float clamp01(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1.0f) {
            return 1.0f;
        }
        return value;
    }
}

