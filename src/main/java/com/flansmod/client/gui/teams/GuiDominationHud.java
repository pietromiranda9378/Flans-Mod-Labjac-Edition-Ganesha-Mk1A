/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.Team;
import com.flansmod.common.teams.TeamObjectiveSnapshot;
import com.flansmod.common.teams.TeamsHudSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class GuiDominationHud
extends Gui {
    private static final int BAR_BACKGROUND = -1334150534;
    private static final int BAR_OUTLINE = -1342177280;
    private static final int NEUTRAL = -4671304;
    private static final int TEXT = -1052689;
    private static final int CONTESTED = -9882;
    private static final int NAVIGATION = -45788;
    private static final int ACTIVE_OUTLINE = -2039584;
    private static final Map<Integer, ObjectiveRenderState> objectiveStates = new HashMap<Integer, ObjectiveRenderState>();
    private static int activeObjectiveId;
    private static boolean wasCapturingActiveObjective;
    private static long nextCaptureTickSoundTime;
    private static long nextContestedSoundTime;
    private static long nextContestedLosingSoundTime;
    private static int lastSoundObjectiveId;
    private static float lastSoundObjectiveProgress;
    private static boolean lastSoundObjectiveContested;
    private static long contestedWinningUntil;
    private static long contestedLosingUntil;

    public static void render(Minecraft mc, int scaledResWidth) {
        if (mc == null || mc.field_71474_y.field_74330_P) {
            return;
        }
        TeamsHudSnapshot snapshot = ClientTeamsData.hudSnapshot;
        if (snapshot == null || !snapshot.hasObjectives() || ClientTeamsData.teamData == null || ClientTeamsData.teamData.length < 2) {
            return;
        }
        PacketTeamInfo.TeamData leftTeam = GuiDominationHud.getTeamData(snapshot.attackingTeamId);
        PacketTeamInfo.TeamData rightTeam = GuiDominationHud.getTeamData(snapshot.defendingTeamId);
        if (leftTeam == null || rightTeam == null || leftTeam.team == null || rightTeam.team == null) {
            return;
        }
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDisable((int)2929);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        int center = scaledResWidth / 2;
        int y = 5;
        int barWidth = 76;
        int barHeight = 7;
        int gap = 28;
        int leftX = center - gap / 2 - barWidth;
        int rightX = center + gap / 2;
        boolean assault = ClientTeamsData.gametypeType == GameType.GametypeType.ASSAULT;
        boolean conquest = ClientTeamsData.gametypeType == GameType.GametypeType.CONQUEST;
        TeamObjectiveSnapshot frontlineObjective = assault ? GuiDominationHud.getAssaultFrontlineObjective(snapshot) : null;
        TeamObjectiveSnapshot activeObjective = GuiDominationHud.getActiveObjective(mc, assault && frontlineObjective != null ? Collections.singletonList(frontlineObjective) : snapshot.objectives);
        TeamObjectiveSnapshot navigationObjective = ClientTeamsData.getNavigationObjective(mc);
        if (!assault) {
            frontlineObjective = activeObjective;
        }
        int playerTeamId = GuiDominationHud.getPlayerTeamId(mc);
        GuiDominationHud.updateCaptureSounds(mc, activeObjective, playerTeamId);
        if (assault) {
            GuiDominationHud.drawAssaultDefenderBar(mc.field_71466_p, rightTeam, snapshot, leftX, y, barWidth, barHeight);
            GuiDominationHud.drawAssaultAttackerBar(mc.field_71466_p, leftTeam, rightX, y, barWidth, barHeight);
        } else {
            GuiDominationHud.drawTicketBar(mc.field_71466_p, leftTeam, rightTeam, leftX, y, barWidth, barHeight, false);
            GuiDominationHud.drawTicketBar(mc.field_71466_p, rightTeam, leftTeam, rightX, y, barWidth, barHeight, true);
        }
        GuiDominationHud.drawCenteredScaledText(mc.field_71466_p, GuiDominationHud.formatTime(ClientTeamsData.timeLeft), center, y + 1, 0.72f, -1052689);
        GuiDominationHud.drawCenteredScaledText(mc.field_71466_p, ClientTeamsData.map, leftX + barWidth / 2, y + 9, 0.62f, -1052689);
        GuiDominationHud.drawCenteredScaledText(mc.field_71466_p, ClientTeamsData.gametype, rightX + barWidth / 2, y + 9, 0.62f, -1052689);
        List<TeamObjectiveSnapshot> visibleObjectives = assault && frontlineObjective != null ? Collections.singletonList(frontlineObjective) : snapshot.objectives;
        GuiDominationHud.drawObjectives(mc.field_71466_p, visibleObjectives, center, y + 15, activeObjective == null ? 0 : activeObjective.id, playerTeamId);
        if (assault && playerTeamId == snapshot.attackingTeamId || conquest && navigationObjective != null) {
            GuiDominationHud.drawNavigationIndicator(mc, navigationObjective, activeObjective, center, y + 26);
        }
        GL11.glEnable((int)2929);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glPopMatrix();
    }

    private static void drawNavigationIndicator(Minecraft mc, TeamObjectiveSnapshot objective, TeamObjectiveSnapshot activeObjective, int centerX, int y) {
        if (mc == null || mc.field_71439_g == null || objective == null) {
            return;
        }
        double dx = objective.x - mc.field_71439_g.field_70165_t;
        double dz = objective.z - mc.field_71439_g.field_70161_v;
        double distance = Math.sqrt(dx * dx + dz * dz);
        if (activeObjective != null && activeObjective.id == objective.id) {
            GuiDominationHud.drawCenteredScaledText(mc.field_71466_p, "On objective", centerX, y, 0.62f, -45788);
            return;
        }
        float targetBearing = (float)Math.toDegrees(Math.atan2(dx, -dz));
        Vec3 look = mc.field_71439_g.func_70676_i(1.0f);
        float playerBearing = (float)Math.toDegrees(Math.atan2(look.field_72450_a, -look.field_72449_c));
        float relative = GuiDominationHud.wrapDegrees(targetBearing - playerBearing);
        float visibleAngle = MathHelper.func_76131_a((float)relative, (float)-75.0f, (float)75.0f);
        int arrowX = centerX + Math.round(visibleAngle * 1.35f);
        String arrow = relative < -75.0f ? "<" : (relative > 75.0f ? ">" : "^");
        String label = GuiDominationHud.getObjectiveLabel(objective.name) + " " + Math.round(distance) + "m";
        GuiDominationHud.drawCenteredScaledText(mc.field_71466_p, arrow, arrowX, y, 1.0f, -45788);
        GuiDominationHud.drawCenteredScaledText(mc.field_71466_p, label, centerX, y + 7, 0.62f, -45788);
    }

    private static float wrapDegrees(float degrees) {
        while (degrees <= -180.0f) {
            degrees += 360.0f;
        }
        while (degrees > 180.0f) {
            degrees -= 360.0f;
        }
        return degrees;
    }

    private static void drawTicketBar(FontRenderer font, PacketTeamInfo.TeamData visualTeam, PacketTeamInfo.TeamData scoreSource, int x, int y, int width, int height, boolean rightSide) {
        int scoreLimit = Math.max(1, ClientTeamsData.scoreLimit);
        int remaining = Math.max(0, scoreLimit - scoreSource.score);
        int fill = Math.min(width, Math.round((float)width * ((float)remaining / (float)scoreLimit)));
        int teamColour = GuiDominationHud.getTeamColour(visualTeam.team);
        String tickets = Integer.toString(remaining);
        GuiDominationHud.func_73734_a((int)(x - 1), (int)(y - 1), (int)(x + width + 1), (int)(y + height + 1), (int)-1342177280);
        GuiDominationHud.func_73734_a((int)x, (int)y, (int)(x + width), (int)(y + height), (int)-1334150534);
        if (rightSide) {
            GuiDominationHud.func_73734_a((int)x, (int)y, (int)(x + fill), (int)(y + height), (int)teamColour);
        } else {
            GuiDominationHud.func_73734_a((int)(x + width - fill), (int)y, (int)(x + width), (int)(y + height), (int)teamColour);
        }
        GuiDominationHud.drawCenteredScaledText(font, tickets, x + width / 2, y + 1, 0.62f, 0xFFFFFF);
    }

    private static void drawAssaultAttackerBar(FontRenderer font, PacketTeamInfo.TeamData attackers, int x, int y, int width, int height) {
        int scoreLimit = Math.max(1, ClientTeamsData.scoreLimit);
        int remaining = Math.max(0, scoreLimit - attackers.score);
        int fill = Math.min(width, Math.round((float)width * ((float)remaining / (float)scoreLimit)));
        GuiDominationHud.func_73734_a((int)(x - 1), (int)(y - 1), (int)(x + width + 1), (int)(y + height + 1), (int)-1342177280);
        GuiDominationHud.func_73734_a((int)x, (int)y, (int)(x + width), (int)(y + height), (int)-1334150534);
        GuiDominationHud.func_73734_a((int)(x + width - fill), (int)y, (int)(x + width), (int)(y + height), (int)GuiDominationHud.getTeamColour(attackers.team));
        GuiDominationHud.drawCenteredScaledText(font, Integer.toString(remaining), x + width / 2, y + 1, 0.62f, 0xFFFFFF);
    }

    private static void drawAssaultDefenderBar(FontRenderer font, PacketTeamInfo.TeamData defenders, TeamsHudSnapshot snapshot, int x, int y, int width, int height) {
        int total = Math.max(1, snapshot.objectives.size());
        int remaining = 0;
        for (TeamObjectiveSnapshot objective : snapshot.objectives) {
            if (objective.ownerTeamId == snapshot.attackingTeamId && !(objective.captureProgress < 1.0f)) continue;
            ++remaining;
        }
        int fill = Math.min(width, Math.round((float)width * ((float)remaining / (float)total)));
        GuiDominationHud.func_73734_a((int)(x - 1), (int)(y - 1), (int)(x + width + 1), (int)(y + height + 1), (int)-1342177280);
        GuiDominationHud.func_73734_a((int)x, (int)y, (int)(x + width), (int)(y + height), (int)-1334150534);
        GuiDominationHud.func_73734_a((int)x, (int)y, (int)(x + fill), (int)(y + height), (int)GuiDominationHud.getTeamColour(defenders.team));
        GuiDominationHud.drawCenteredScaledText(font, Integer.toString(remaining), x + width / 2, y + 1, 0.62f, 0xFFFFFF);
    }

    private static void drawCenteredScaledText(FontRenderer font, String text, int centerX, int y, float scale, int colour) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)centerX, (float)y, (float)0.0f);
        GL11.glScalef((float)scale, (float)scale, (float)scale);
        font.func_78261_a(text, -font.func_78256_a(text) / 2, 0, colour);
        GL11.glPopMatrix();
    }

    private static void drawObjectives(FontRenderer font, List<TeamObjectiveSnapshot> objectives, int centerX, int y, int activeId, int playerTeamId) {
        ArrayList<TeamObjectiveSnapshot> sortedObjectives = new ArrayList<TeamObjectiveSnapshot>(objectives);
        Collections.sort(sortedObjectives, new Comparator<TeamObjectiveSnapshot>(){

            @Override
            public int compare(TeamObjectiveSnapshot first, TeamObjectiveSnapshot second) {
                return GuiDominationHud.getObjectiveLabel(first.name).compareTo(GuiDominationHud.getObjectiveLabel(second.name));
            }
        });
        int iconSize = 10;
        int gap = 5;
        int maxWidth = sortedObjectives.size() * iconSize + Math.max(0, sortedObjectives.size() - 1) * gap;
        int startX = centerX - maxWidth / 2;
        for (int i = 0; i < sortedObjectives.size(); ++i) {
            TeamObjectiveSnapshot objective = (TeamObjectiveSnapshot)sortedObjectives.get(i);
            int iconX = startX + i * (iconSize + gap);
            GuiDominationHud.drawObjective(font, objective, iconX, y, iconSize, objective.id == activeId, playerTeamId);
        }
    }

    private static void drawObjective(FontRenderer font, TeamObjectiveSnapshot objective, int x, int y, int size, boolean active, int playerTeamId) {
        int borderColour;
        ObjectiveRenderState state = GuiDominationHud.getObjectiveState(objective.id);
        float targetProgress = objective.captureProgress;
        if (active && GuiDominationHud.isLocalCaptureIntent(objective, playerTeamId) && objective.capturingTeamId == 0) {
            targetProgress = objective.ownerTeamId == 0 ? Math.max(targetProgress, 0.05f) : Math.min(targetProgress, 0.95f);
        }
        float progress = state.updateProgress(targetProgress);
        float activeAmount = state.updateActive(active ? 1.0f : 0.0f);
        int ownerColour = objective.ownerTeamId == 0 ? -4671304 : GuiDominationHud.getTeamColour(GuiDominationHud.getTeamById(objective.ownerTeamId));
        int captureColour = objective.capturingTeamId == 0 ? ownerColour : GuiDominationHud.getTeamColour(GuiDominationHud.getTeamById(objective.capturingTeamId));
        int n = borderColour = activeAmount > 0.0f ? GuiDominationHud.blendColour(-871296751, -2039584, activeAmount) : -871296751;
        if (objective.contested) {
            borderColour = GuiDominationHud.blendColour(borderColour, -9882, 0.65f);
        }
        String label = GuiDominationHud.getObjectiveLabel(objective.name);
        int activeGrowth = activeAmount > 0.5f ? 2 : (activeAmount > 0.05f ? 1 : 0);
        GuiDominationHud.func_73734_a((int)(x -= activeGrowth), (int)(y -= activeGrowth), (int)(x + (size += activeGrowth * 2)), (int)(y + size), (int)borderColour);
        GuiDominationHud.func_73734_a((int)(x + 1), (int)(y + 1), (int)(x + size - 1), (int)(y + size - 1), (int)ownerColour);
        if (objective.capturingTeamId != 0 && progress > 0.0f && progress < 1.0f) {
            int fill = Math.max(1, Math.round((float)(size - 2) * progress));
            GuiDominationHud.func_73734_a((int)(x + 1), (int)(y + size - 2), (int)(x + 1 + fill), (int)(y + size - 1), (int)captureColour);
        }
        GuiDominationHud.drawCenteredScaledText(font, label, x + size / 2, y + 3, 0.64f, 0xFFFFFF);
    }

    private static String getObjectiveLabel(String name) {
        int end;
        if (name == null || name.length() == 0) {
            return "?";
        }
        if (name.charAt(0) == '[' && (end = name.indexOf(93)) > 1) {
            return name.substring(1, end);
        }
        return name.substring(0, 1).toUpperCase();
    }

    private static ObjectiveRenderState getObjectiveState(int id) {
        ObjectiveRenderState state = objectiveStates.get(id);
        if (state == null) {
            state = new ObjectiveRenderState();
            objectiveStates.put(id, state);
        }
        return state;
    }

    private static TeamObjectiveSnapshot getActiveObjective(Minecraft mc, List<TeamObjectiveSnapshot> objectives) {
        if (mc == null || mc.field_71439_g == null || objectives == null) {
            return null;
        }
        TeamObjectiveSnapshot closest = null;
        double closestDistanceSq = Double.MAX_VALUE;
        for (TeamObjectiveSnapshot objective : objectives) {
            double dx = mc.field_71439_g.field_70165_t - objective.x;
            double dz = mc.field_71439_g.field_70161_v - objective.z;
            double distanceSq = dx * dx + dz * dz;
            double radius = Math.max(1, objective.captureRadius);
            if (!(distanceSq <= radius * radius) || !(distanceSq < closestDistanceSq)) continue;
            closest = objective;
            closestDistanceSq = distanceSq;
        }
        return closest;
    }

    private static TeamObjectiveSnapshot getAssaultFrontlineObjective(TeamsHudSnapshot snapshot) {
        if (snapshot == null || snapshot.objectives == null) {
            return null;
        }
        for (TeamObjectiveSnapshot objective : snapshot.objectives) {
            if (objective.ownerTeamId == snapshot.attackingTeamId && !(objective.captureProgress < 1.0f)) continue;
            return objective;
        }
        return snapshot.objectives.isEmpty() ? null : snapshot.objectives.get(snapshot.objectives.size() - 1);
    }

    private static void updateCaptureSounds(Minecraft mc, TeamObjectiveSnapshot activeObjective, int playerTeamId) {
        boolean capturing;
        int newActiveId;
        if (mc == null || mc.field_71439_g == null) {
            return;
        }
        if (ClientTeamsData.teamInfo != null && ClientTeamsData.teamInfo.roundOver()) {
            GuiDominationHud.resetCaptureSoundState();
            return;
        }
        if (mc.field_71439_g.field_70128_L || mc.field_71439_g.func_110143_aJ() <= 0.0f) {
            GuiDominationHud.resetCaptureSoundState();
            return;
        }
        int n = newActiveId = activeObjective == null ? 0 : activeObjective.id;
        if (newActiveId != activeObjectiveId) {
            if (activeObjectiveId != 0 && wasCapturingActiveObjective) {
                GuiDominationHud.playLocalSound(mc, "UI_Flag_Capturing_Stopped", 0.45f, 1.0f);
            }
            if (activeObjectiveId != 0) {
                GuiDominationHud.playLocalSound(mc, "UI_Flag_Interact_Out", 0.4f, 1.0f);
            }
            if (newActiveId != 0) {
                GuiDominationHud.playLocalSound(mc, "UI_Flag_Interact_In", 0.4f, 1.0f);
            }
            activeObjectiveId = newActiveId;
            wasCapturingActiveObjective = false;
            nextCaptureTickSoundTime = 0L;
            nextContestedSoundTime = 0L;
            nextContestedLosingSoundTime = 0L;
            lastSoundObjectiveId = newActiveId;
            lastSoundObjectiveProgress = activeObjective == null ? 0.0f : activeObjective.captureProgress;
            lastSoundObjectiveContested = activeObjective != null && activeObjective.contested;
            contestedWinningUntil = 0L;
            contestedLosingUntil = 0L;
        }
        long now = System.currentTimeMillis();
        boolean conquest = ClientTeamsData.gametypeType == GameType.GametypeType.CONQUEST || ClientTeamsData.gametypeType == GameType.GametypeType.ASSAULT;
        GuiDominationHud.updateContestedSoundState(activeObjective, playerTeamId, conquest, now);
        boolean localCaptureIntent = GuiDominationHud.isLocalCaptureIntent(activeObjective, playerTeamId);
        boolean losingContested = activeObjective != null && activeObjective.contested && contestedLosingUntil > now;
        boolean winningContested = activeObjective != null && activeObjective.contested && contestedWinningUntil > now;
        boolean contestedStopped = activeObjective != null && activeObjective.contested && !losingContested && !winningContested;
        boolean bl = capturing = activeObjective != null && (!activeObjective.contested && (activeObjective.capturingTeamId != 0 && activeObjective.capturingTeamId == playerTeamId || localCaptureIntent) || winningContested) && activeObjective.captureProgress < 1.0f;
        if (capturing && !wasCapturingActiveObjective) {
            GuiDominationHud.playLocalSound(mc, "UI_Flag_Capturing_Start", 0.45f, 1.0f);
        } else if (!capturing && wasCapturingActiveObjective) {
            GuiDominationHud.playLocalSound(mc, "UI_Flag_Capturing_Stopped", 0.45f, 1.0f);
        }
        if (capturing && now >= nextCaptureTickSoundTime) {
            GuiDominationHud.playLocalSound(mc, "UI_Flag_Capturing", 0.4f, 1.0f);
            nextCaptureTickSoundTime = now + 450L;
        }
        if (contestedStopped && now >= nextContestedSoundTime) {
            GuiDominationHud.playLocalSound(mc, "UI_Flag_Contested_Stopped", 0.36f, 1.0f);
            nextContestedSoundTime = now + 1000L;
        }
        if (losingContested && now >= nextContestedLosingSoundTime) {
            GuiDominationHud.playLocalSound(mc, "UI_Flag_Contested_Losing", 0.36f, 1.0f);
            nextContestedLosingSoundTime = now + 1000L;
        }
        if (activeObjective != null) {
            lastSoundObjectiveProgress = activeObjective.captureProgress;
        }
        wasCapturingActiveObjective = capturing;
    }

    private static void resetCaptureSoundState() {
        activeObjectiveId = 0;
        wasCapturingActiveObjective = false;
        nextCaptureTickSoundTime = 0L;
        nextContestedSoundTime = 0L;
        nextContestedLosingSoundTime = 0L;
        contestedWinningUntil = 0L;
        contestedLosingUntil = 0L;
    }

    private static boolean isLocalCaptureIntent(TeamObjectiveSnapshot objective, int playerTeamId) {
        if (objective == null || playerTeamId == 0 || objective.ownerTeamId == playerTeamId) {
            return false;
        }
        return !objective.contested;
    }

    private static void updateContestedSoundState(TeamObjectiveSnapshot objective, int playerTeamId, boolean conquest, long now) {
        float progressDelta;
        if (objective == null || !conquest || playerTeamId == 0) {
            return;
        }
        if (objective.contested != lastSoundObjectiveContested) {
            lastSoundObjectiveProgress = objective.captureProgress;
            lastSoundObjectiveContested = objective.contested;
            contestedWinningUntil = 0L;
            contestedLosingUntil = 0L;
            return;
        }
        if (!objective.contested) {
            return;
        }
        float f = progressDelta = lastSoundObjectiveId == objective.id ? objective.captureProgress - lastSoundObjectiveProgress : 0.0f;
        if (Math.abs(progressDelta) < 0.001f) {
            return;
        }
        if (objective.capturingTeamId == playerTeamId && GuiDominationHud.isProgressMovingForTeam(objective, playerTeamId, progressDelta)) {
            contestedWinningUntil = now + 1800L;
            contestedLosingUntil = 0L;
        } else if (objective.capturingTeamId != 0 && objective.capturingTeamId != playerTeamId && GuiDominationHud.isProgressMovingAgainstTeam(objective, playerTeamId, progressDelta)) {
            contestedLosingUntil = now + 1800L;
            contestedWinningUntil = 0L;
        }
    }

    private static boolean isProgressMovingForTeam(TeamObjectiveSnapshot objective, int teamId, float progressDelta) {
        if (objective.ownerTeamId == teamId || objective.ownerTeamId == 0) {
            return progressDelta > 0.0f;
        }
        return progressDelta < 0.0f;
    }

    private static boolean isProgressMovingAgainstTeam(TeamObjectiveSnapshot objective, int teamId, float progressDelta) {
        if (objective.ownerTeamId == teamId) {
            return progressDelta < 0.0f;
        }
        return progressDelta > 0.0f;
    }

    private static int getPlayerTeamId(Minecraft mc) {
        if (mc == null || mc.field_71439_g == null) {
            return 0;
        }
        PacketTeamInfo.PlayerScoreData scoreData = ClientTeamsData.GetPlayerScoreData(mc.field_71439_g.func_70005_c_());
        if (scoreData == null || scoreData.team == null || ClientTeamsData.teamData == null) {
            return 0;
        }
        for (int i = 0; i < ClientTeamsData.teamData.length; ++i) {
            if (ClientTeamsData.teamData[i] != scoreData.team) continue;
            return i + 2;
        }
        return 0;
    }

    private static void playLocalSound(Minecraft mc, String sound, float volume, float pitch) {
        mc.field_71439_g.func_85030_a("flansmod:" + sound, volume, pitch);
    }

    private static int blendColour(int start, int end, float amount) {
        amount = amount < 0.0f ? 0.0f : (amount > 1.0f ? 1.0f : amount);
        int startA = start >> 24 & 0xFF;
        int startR = start >> 16 & 0xFF;
        int startG = start >> 8 & 0xFF;
        int startB = start & 0xFF;
        int endA = end >> 24 & 0xFF;
        int endR = end >> 16 & 0xFF;
        int endG = end >> 8 & 0xFF;
        int endB = end & 0xFF;
        return (int)((float)startA + (float)(endA - startA) * amount) << 24 | (int)((float)startR + (float)(endR - startR) * amount) << 16 | (int)((float)startG + (float)(endG - startG) * amount) << 8 | (int)((float)startB + (float)(endB - startB) * amount);
    }

    private static String formatTime(int ticks) {
        int secondsLeft = Math.max(0, ticks / 20);
        int minutesLeft = secondsLeft / 60;
        return minutesLeft + ":" + ((secondsLeft %= 60) < 10 ? "0" + secondsLeft : Integer.valueOf(secondsLeft));
    }

    private static PacketTeamInfo.TeamData getTeamData(int teamId) {
        if (teamId < 2 || ClientTeamsData.teamData == null || ClientTeamsData.teamData.length <= teamId - 2) {
            return null;
        }
        return ClientTeamsData.teamData[teamId - 2];
    }

    private static Team getTeamById(int teamId) {
        PacketTeamInfo.TeamData data = GuiDominationHud.getTeamData(teamId);
        return data == null ? null : data.team;
    }

    private static int getTeamColour(Team team) {
        return team == null ? -4671304 : 0xFF000000 | team.teamColour & 0xFFFFFF;
    }

    private static class ObjectiveRenderState {
        private float progress;
        private float active;
        private long lastProgressUpdate;
        private long lastActiveUpdate;
        private boolean initialized;

        private ObjectiveRenderState() {
        }

        private float updateProgress(float target) {
            long now = System.currentTimeMillis();
            if (!this.initialized) {
                this.progress = target;
                this.active = 0.0f;
                this.lastProgressUpdate = now;
                this.lastActiveUpdate = now;
                this.initialized = true;
                return this.progress;
            }
            float step = Math.min(1.0f, (float)(now - this.lastProgressUpdate) / 360.0f);
            this.progress += (target - this.progress) * step;
            this.lastProgressUpdate = now;
            return this.progress;
        }

        private float updateActive(float target) {
            long now = System.currentTimeMillis();
            float step = Math.min(1.0f, (float)(now - this.lastActiveUpdate) / 180.0f);
            this.active += (target - this.active) * step;
            this.lastActiveUpdate = now;
            return this.active;
        }
    }
}

