/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 */
package com.flansmod.client;

import com.flansmod.client.teams.ClientTeamsData;
import com.flansmod.common.driveables.EntityDriveable;
import com.flansmod.common.driveables.EntitySeat;
import com.flansmod.common.network.PacketTeamInfo;
import com.flansmod.common.teams.Team;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public final class ThermalTeamStrobe {
    private static final int STROBE_PERIOD_TICKS = 20;
    private static final int FIRST_PULSE_END = 3;
    private static final int SECOND_PULSE_START = 6;
    private static final int SECOND_PULSE_END = 9;

    private ThermalTeamStrobe() {
    }

    public static boolean isFriendlyDriveable(EntityDriveable driveable) {
        if (driveable == null) {
            return false;
        }
        EntityPlayer crew = ThermalTeamStrobe.getControllingCrewMember(driveable);
        return crew != null && crew != Minecraft.func_71410_x().field_71439_g && ThermalTeamStrobe.isFriendlyMinigamePlayer(crew);
    }

    public static boolean isFriendlyEntity(Entity entity) {
        return entity instanceof EntityPlayer && entity != Minecraft.func_71410_x().field_71439_g && ThermalTeamStrobe.isFriendlyMinigamePlayer((EntityPlayer)entity);
    }

    public static boolean isFlashOn(float partialTicks) {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71441_e == null) {
            return false;
        }
        float phase = ((float)mc.field_71441_e.func_82737_E() + partialTicks) % 20.0f;
        return phase < 3.0f || phase >= 6.0f && phase < 9.0f;
    }

    private static EntityPlayer getControllingCrewMember(EntityDriveable driveable) {
        EntityPlayer driver;
        if (driveable.seats == null) {
            return null;
        }
        if (driveable.seats.length > 0 && (driver = ThermalTeamStrobe.getPlayerInSeat(driveable.seats[0])) != null) {
            return driver;
        }
        for (int i = 1; i < driveable.seats.length; ++i) {
            EntityPlayer passenger = ThermalTeamStrobe.getPlayerInSeat(driveable.seats[i]);
            if (passenger == null) continue;
            return passenger;
        }
        return null;
    }

    private static EntityPlayer getPlayerInSeat(EntitySeat seat) {
        if (seat == null) {
            return null;
        }
        Entity rider = seat.field_70153_n;
        return rider instanceof EntityPlayer ? (EntityPlayer)rider : null;
    }

    private static boolean isFriendlyMinigamePlayer(EntityPlayer player) {
        PacketTeamInfo.TeamData team;
        Minecraft mc = Minecraft.func_71410_x();
        if (player == null || mc.field_71439_g == null || !ClientTeamsData.HasTeamInfo()) {
            return false;
        }
        int viewerTeam = ThermalTeamStrobe.getMinigameTeamIndex(mc.field_71439_g.func_70005_c_());
        int targetTeam = ThermalTeamStrobe.getMinigameTeamIndex(player.func_70005_c_());
        if (viewerTeam >= 0 && viewerTeam == targetTeam && (team = ClientTeamsData.teamData[viewerTeam]) != null && team.team != Team.spectators) {
            return true;
        }
        return mc.field_71439_g.func_96124_cp() != null && mc.field_71439_g.func_142014_c((EntityLivingBase)player);
    }

    private static int getMinigameTeamIndex(String username) {
        if (username == null || ClientTeamsData.teamData == null) {
            return -1;
        }
        for (int teamIndex = 0; teamIndex < ClientTeamsData.teamData.length; ++teamIndex) {
            PacketTeamInfo.TeamData team = ClientTeamsData.teamData[teamIndex];
            if (team == null || team.playerData == null) continue;
            for (PacketTeamInfo.PlayerScoreData player : team.playerData) {
                if (player == null || player.username == null || !player.username.equalsIgnoreCase(username)) continue;
                return teamIndex;
            }
        }
        return -1;
    }
}

