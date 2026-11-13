/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityClientPlayerMP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ResourceLocation
 *  org.lwjgl.opengl.GL11
 */
package com.flansmod.client.gui.teams;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.GameType;
import com.flansmod.common.teams.Team;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class GuiTeamScores
extends GuiScreen {
    public static final ResourceLocation texture = new ResourceLocation("flansmod", "gui/teamsScores.png");
    public static final ResourceLocation texture2 = new ResourceLocation("flansmod", "gui/teamsScores2.png");
    private static final ResourceLocation ranks = new ResourceLocation("flansmod", "gui/teamsRanks.png");
    private static String lastRoundEndSoundKey = "";

    public void func_73863_a(int i, int j, float f) {
        PacketTeamInfo teamInfo;
        block6: {
            block5: {
                teamInfo = FlansModClient.teamInfo;
                if (teamInfo == null) break block5;
                if (PacketTeamInfo.gametype == null) break block5;
                if (PacketTeamInfo.gametype.equals("")) break block5;
                if (PacketTeamInfo.teamData == null) break block5;
                if (PacketTeamInfo.teamData.length >= 1) break block6;
            }
            this.field_146297_k.func_147108_a(null);
            return;
        }
        if (PacketTeamInfo.sortedByTeam) {
            this.renderTwoTeamGUI(teamInfo);
        } else {
            this.renderDMGUI(teamInfo);
        }
    }

    public void renderTwoTeamGUI(PacketTeamInfo teamInfo) {
        long newTime = this.field_146297_k.field_71441_e.func_72912_H().func_76073_f();
        ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d);
        int k = scaledresolution.func_78326_a();
        int l = scaledresolution.func_78328_b();
        FontRenderer fontrenderer = this.field_146297_k.field_71466_p;
        this.func_146276_q_();
        GL11.glEnable((int)3042);
        this.field_146297_k.field_71446_o.func_110577_a(texture2);
        int guiHeight = 68 + 9 * PacketTeamInfo.numLines;
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        int m = k / 2 - 156;
        int n = l / 2 - guiHeight / 2;
        GuiTeamScores.func_146110_a((int)m, (int)n, (float)100.0f, (float)0.0f, (int)312, (int)65, (float)512.0f, (float)256.0f);
        int p = 0;
        while (true) {
            if (p >= PacketTeamInfo.numLines) break;
            GuiTeamScores.func_146110_a((int)m, (int)(n + 65 + 16 * p), (float)100.0f, (float)65.0f, (int)312, (int)16, (float)512.0f, (float)256.0f);
            ++p;
        }
        GuiTeamScores.func_146110_a((int)m, (int)(n + 65 + PacketTeamInfo.numLines * 16), (float)100.0f, (float)170.0f, (int)312, (int)10, (float)512.0f, (float)256.0f);
        if (PacketTeamInfo.showZombieScore) {
            GuiTeamScores.func_146110_a((int)(m + 103), (int)(n + 51), (float)412.0f, (float)0.0f, (int)29, (int)11, (float)512.0f, (float)256.0f);
            GuiTeamScores.func_146110_a((int)(m + 254), (int)(n + 51), (float)412.0f, (float)0.0f, (int)29, (int)11, (float)512.0f, (float)256.0f);
        }
        this.func_73731_b(this.field_146289_q, PacketTeamInfo.map, m + 6, n + 6, 0xFFFFFF);
        this.func_73731_b(this.field_146289_q, PacketTeamInfo.gametype, m + 312 - 6 - this.field_146289_q.func_78256_a(PacketTeamInfo.gametype), n + 6, 0xFFFFFF);
        if (teamInfo.roundOver()) {
            Minecraft minecraft = Minecraft.func_71410_x();
            EntityClientPlayerMP player = minecraft.field_71439_g;
            Team winners = teamInfo.getWinner();
            if (winners == null) {
                this.func_73731_b(this.field_146289_q, "Time Ran Out!", m + 10, n + 20, 0xFFFFFF);
                GuiTeamScores.playRoundEndSound(teamInfo, (EntityPlayer)player, null, true);
            } else {
                this.func_73731_b(this.field_146289_q, winners.name + " Won!", m + 10, n + 20, 0xFFFFFF);
                GuiTeamScores.playRoundEndSound(teamInfo, (EntityPlayer)player, winners, true);
            }
            this.func_73731_b(this.field_146289_q, Math.max(FlansModClient.teamsScoreGUILock / 20, 0) + "", m + 312 - 22, n + 20, 0xFFFFFF);
        } else {
            int secondsLeft = PacketTeamInfo.timeLeft / 20;
            int minutesLeft = secondsLeft / 60;
            this.func_73731_b(this.field_146289_q, "Time Left : " + minutesLeft + ":" + ((secondsLeft %= 60) < 10 ? "0" + secondsLeft : Integer.valueOf(secondsLeft)), m + 10, n + 20, 0xFFFFFF);
            this.func_73731_b(this.field_146289_q, "Score Limit : " + PacketTeamInfo.scoreLimit, m + 302 - this.field_146289_q.func_78256_a("Score Limit : " + PacketTeamInfo.scoreLimit), n + 20, 0xFFFFFF);
            lastRoundEndSoundKey = "";
        }
        block1: for (int i = 0; i < 2; ++i) {
            this.field_146289_q.func_78276_b("\u00a7" + PacketTeamInfo.teamData[i].team.textColour + PacketTeamInfo.teamData[i].team.name, m + 10 + 151 * i, n + 39, 0xFFFFFF);
            this.field_146289_q.func_78276_b("\u00a7" + PacketTeamInfo.teamData[i].team.textColour + this.getDisplayedTeamScore(teamInfo, i), m + 133 + 151 * i, n + 39, 0xFFFFFF);
            int j = 0;
            while (true) {
                if (j >= PacketTeamInfo.teamData[i].numPlayers) continue block1;
                if (PacketTeamInfo.teamData[i].playerData[j] != null) {
                    GL11.glColor3f((float)1.0f, (float)1.0f, (float)1.0f);
                    this.drawRankIcon(PacketTeamInfo.teamData[i].playerData[j].rank, PacketTeamInfo.teamData[i].playerData[j].prestige, m + 10 + 151 * i, n + 65 + 16 * j, false);
                    this.func_73731_b(this.field_146289_q, this.substringName(PacketTeamInfo.teamData[i].playerData[j].username), m + 30 + 151 * i, n + 68 + 16 * j, 0xFFFFFF);
                    this.func_73732_a(this.field_146289_q, "" + PacketTeamInfo.teamData[i].playerData[j].score, m + 111 + 151 * i, n + 68 + 16 * j, 0xFFFFFF);
                    this.func_73732_a(this.field_146289_q, "" + (PacketTeamInfo.showZombieScore ? PacketTeamInfo.teamData[i].playerData[j].zombieScore : PacketTeamInfo.teamData[i].playerData[j].kills), m + 127 + 151 * i, n + 68 + 16 * j, 0xFFFFFF);
                    this.func_73732_a(this.field_146289_q, "" + PacketTeamInfo.teamData[i].playerData[j].deaths, m + 143 + 151 * i, n + 68 + 16 * j, 0xFFFFFF);
                }
                ++j;
            }
        }
        GL11.glDisable((int)3042);
    }

    public void renderDMGUI(PacketTeamInfo teamInfo) {
        long newTime = this.field_146297_k.field_71441_e.func_72912_H().func_76073_f();
        ScaledResolution scaledresolution = new ScaledResolution(this.field_146297_k, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d);
        int k = scaledresolution.func_78326_a();
        int l = scaledresolution.func_78328_b();
        FontRenderer fontrenderer = this.field_146297_k.field_71466_p;
        this.func_146276_q_();
        GL11.glEnable((int)3042);
        this.field_146297_k.field_71446_o.func_110577_a(texture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        int guiHeight = 31 + 16 * PacketTeamInfo.numLines;
        int m = k / 2 - 128;
        int n = l / 2 - guiHeight / 2;
        this.func_73729_b(m, n, 0, 45, 256, 24);
        int p = 0;
        while (true) {
            if (p >= PacketTeamInfo.numLines) break;
            this.func_73729_b(m, n + 24 + 16 * p, 0, 69, 256, 16);
            ++p;
        }
        this.func_73729_b(m, n + 24 + PacketTeamInfo.numLines * 16, 0, 90, 256, 7);
        this.func_73732_a(this.field_146289_q, PacketTeamInfo.gametype, k / 2, n + 4, 0xFFFFFF);
        this.func_73731_b(this.field_146289_q, "Name", m + 7, n + 14, 0xFFFFFF);
        this.func_73731_b(this.field_146289_q, "Score", m + 110, n + 14, 0xFFFFFF);
        this.func_73731_b(this.field_146289_q, "Kills", m + 155, n + 14, 0xFFFFFF);
        this.func_73731_b(this.field_146289_q, "Deaths", m + 195, n + 14, 0xFFFFFF);
        int line = 0;
        if (teamInfo.roundOver()) {
            this.func_73731_b(this.field_146289_q, Math.max(FlansModClient.teamsScoreGUILock / 20, 0) + "", m + 265 - 24, n + 14, 0xFFFFFF);
            Minecraft minecraft = Minecraft.func_71410_x();
            EntityClientPlayerMP player = minecraft.field_71439_g;
            GuiTeamScores.playRoundEndSound(teamInfo, (EntityPlayer)player, null, false);
        } else {
            lastRoundEndSoundKey = "";
        }
        if (PacketTeamInfo.sortedByTeam) {
            int p2 = 0;
            while (true) {
                if (p2 < PacketTeamInfo.numTeams) {
                    if (PacketTeamInfo.teamData[p2] != null) {
                        if (PacketTeamInfo.teamData[p2].team != null) {
                            this.func_73731_b(this.field_146289_q, "\u00a7" + PacketTeamInfo.teamData[p2].team.textColour + PacketTeamInfo.teamData[p2].team.name, m + 8, n + 25 + 9 * line, 0xFFFFFF);
                            this.func_73731_b(this.field_146289_q, "" + this.getDisplayedTeamScore(teamInfo, p2), m + 100, n + 25 + 9 * line, 0xFFFFFF);
                            ++line;
                            int q = 0;
                            while (true) {
                                if (q >= PacketTeamInfo.teamData[p2].numPlayers) break;
                                this.func_73731_b(this.field_146289_q, PacketTeamInfo.teamData[p2].playerData[q].username, m + 8, n + 25 + 9 * line, 0xFFFFFF);
                                this.func_73731_b(this.field_146289_q, "" + PacketTeamInfo.teamData[p2].playerData[q].score, m + 100, n + 25 + 9 * line, 0xFFFFFF);
                                this.func_73731_b(this.field_146289_q, "" + PacketTeamInfo.teamData[p2].playerData[q].kills, m + 150, n + 25 + 9 * line, 0xFFFFFF);
                                this.func_73731_b(this.field_146289_q, "" + PacketTeamInfo.teamData[p2].playerData[q].deaths, m + 200, n + 25 + 9 * line, 0xFFFFFF);
                                ++line;
                                ++q;
                            }
                        }
                    }
                    ++p2;
                    continue;
                }
                break;
            }
        } else {
            int q = 0;
            while (true) {
                if (q >= PacketTeamInfo.teamData[0].numPlayers) break;
                GL11.glColor3f((float)1.0f, (float)1.0f, (float)1.0f);
                this.drawRankIcon(PacketTeamInfo.teamData[0].playerData[q].rank, PacketTeamInfo.teamData[0].playerData[q].prestige, m + 8, n + 25 + 16 * q, false);
                this.func_73731_b(this.field_146289_q, this.substringName(PacketTeamInfo.teamData[0].playerData[q].username), m + 28, n + 29 + 16 * line, 0xFFFFFF);
                this.func_73731_b(this.field_146289_q, "" + PacketTeamInfo.teamData[0].playerData[q].score, m + 110, n + 29 + 16 * line, 0xFFFFFF);
                this.func_73731_b(this.field_146289_q, "" + PacketTeamInfo.teamData[0].playerData[q].kills, m + 155, n + 29 + 16 * line, 0xFFFFFF);
                this.func_73731_b(this.field_146289_q, "" + PacketTeamInfo.teamData[0].playerData[q].deaths, m + 195, n + 29 + 16 * line, 0xFFFFFF);
                ++line;
                ++q;
            }
        }
        GL11.glDisable((int)3042);
    }

    private int getDisplayedTeamScore(PacketTeamInfo teamInfo, int teamIndex) {
        if (this.usesObjectiveTickets(teamInfo)) {
            if (PacketTeamInfo.teamData != null) {
                if (PacketTeamInfo.teamData.length == 2 && teamIndex >= 0 && teamIndex < 2) {
                    int opponentIndex = teamIndex == 0 ? 1 : 0;
                    return Math.max(0, PacketTeamInfo.scoreLimit - PacketTeamInfo.teamData[opponentIndex].score);
                }
            }
        }
        return PacketTeamInfo.teamData[teamIndex].score;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean usesObjectiveTickets(PacketTeamInfo teamInfo) {
        if (PacketTeamInfo.gametypeType == GameType.GametypeType.DOMINATION) return true;
        if (PacketTeamInfo.gametypeType == GameType.GametypeType.CONQUEST) return true;
        if (PacketTeamInfo.gametypeType != GameType.GametypeType.ASSAULT) return false;
        return true;
    }

    protected void drawRankIcon(int rank, int prestige, int x, int y, boolean doubleSize) {
        this.field_146297_k.field_71446_o.func_110577_a(ranks);
        if (doubleSize) {
            GuiTeamScores.func_146110_a((int)x, (int)y, (float)(rank * 32), (float)(prestige * 32), (int)32, (int)32, (float)1024.0f, (float)512.0f);
        } else {
            GuiTeamScores.func_146110_a((int)x, (int)y, (float)(rank * 16), (float)(prestige * 16), (int)16, (int)16, (float)512.0f, (float)256.0f);
        }
    }

    public String substringName(String name) {
        if (name.length() > 13) {
            name = name.substring(0, 13) + "...";
        }
        return name;
    }

    private static void playRoundEndSound(PacketTeamInfo teamInfo, EntityPlayer player, Team winner, boolean teamMode) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (teamInfo == null || player == null) {
            return;
        }
        Team localTeam = GuiTeamScores.getLocalPlayerTeam(teamInfo, player);
        String soundName = "Draw";
        if (winner != null) {
            Team loser;
            if (!winner.hasVictorySound) {
                return;
            }
            soundName = GuiTeamScores.sameTeam(localTeam, winner) ? winner.victorySound : (localTeam != null ? localTeam.defeatSound : ((loser = GuiTeamScores.getFirstNonWinningTeam(teamInfo, winner)) == null ? "Defeat" : loser.defeatSound));
        } else if (teamMode && GuiTeamScores.hasPotentialTeamWinner(teamInfo)) {
            return;
        }
        if (soundName == null || soundName.length() == 0) {
            return;
        }
        String soundKey = GuiTeamScores.buildRoundEndSoundKey(teamInfo, player, winner, localTeam, soundName);
        if (soundKey.equals(lastRoundEndSoundKey)) {
            return;
        }
        GuiTeamScores.playSound(minecraft, player, soundName);
        lastRoundEndSoundKey = soundKey;
    }

    private static Team getLocalPlayerTeam(PacketTeamInfo teamInfo, EntityPlayer player) {
        block5: {
            block4: {
                if (teamInfo == null || player == null) break block4;
                if (PacketTeamInfo.teamData != null) break block5;
            }
            return null;
        }
        String playerName = player.func_70005_c_();
        for (PacketTeamInfo.TeamData teamData : PacketTeamInfo.teamData) {
            if (teamData == null || teamData.playerData == null) continue;
            for (PacketTeamInfo.PlayerScoreData scoreData : teamData.playerData) {
                if (scoreData == null || !playerName.equals(scoreData.username)) continue;
                return teamData.team;
            }
        }
        PacketTeamInfo.PlayerScoreData scoreData = PacketTeamInfo.getPlayerScoreData(playerName);
        return scoreData == null || scoreData.team == null ? null : scoreData.team.team;
    }

    private static Team getFirstNonWinningTeam(PacketTeamInfo teamInfo, Team winner) {
        block4: {
            block3: {
                if (teamInfo == null) break block3;
                if (PacketTeamInfo.teamData != null) break block4;
            }
            return null;
        }
        for (PacketTeamInfo.TeamData teamData : PacketTeamInfo.teamData) {
            if (teamData == null || teamData.team == null || GuiTeamScores.sameTeam(teamData.team, winner)) continue;
            return teamData.team;
        }
        return null;
    }

    private static boolean hasPotentialTeamWinner(PacketTeamInfo teamInfo) {
        block6: {
            block5: {
                if (teamInfo == null) break block5;
                if (PacketTeamInfo.teamData == null) break block5;
                if (PacketTeamInfo.teamData.length >= 2) break block6;
            }
            return false;
        }
        if (PacketTeamInfo.gametypeType == GameType.GametypeType.ASSAULT) {
            return true;
        }
        for (PacketTeamInfo.TeamData teamData : PacketTeamInfo.teamData) {
            if (teamData == null) continue;
            if (teamData.score < PacketTeamInfo.scoreLimit) continue;
            return true;
        }
        return false;
    }

    private static boolean sameTeam(Team first, Team second) {
        if (first == second) {
            return true;
        }
        if (first == null || second == null || first.shortName == null || second.shortName == null) {
            return false;
        }
        return first.shortName.equals(second.shortName);
    }

    private static String buildRoundEndSoundKey(PacketTeamInfo teamInfo, EntityPlayer player, Team winner, Team localTeam, String soundName) {
        StringBuilder builder = new StringBuilder();
        builder.append(player.func_70005_c_()).append('|');
        builder.append(PacketTeamInfo.map).append('|').append(PacketTeamInfo.gametype).append('|');
        builder.append(winner == null ? "draw" : winner.shortName).append('|');
        builder.append(localTeam == null ? "none" : localTeam.shortName).append('|');
        builder.append(soundName).append('|');
        if (PacketTeamInfo.teamData != null) {
            for (PacketTeamInfo.TeamData teamData : PacketTeamInfo.teamData) {
                if (teamData == null || teamData.team == null) continue;
                builder.append(teamData.team.shortName).append(':').append(teamData.score).append(':').append(teamData.winner).append(';');
            }
        }
        return builder.toString();
    }

    public static void playSound(Minecraft minecraft, EntityPlayer player, String name) {
        if (minecraft != null && minecraft.field_71439_g != null && name != null && name.length() > 0) {
            minecraft.field_71439_g.func_85030_a("flansmod:" + name, 1.0f, 1.0f);
        }
    }

    public boolean func_73868_f() {
        return false;
    }
}

