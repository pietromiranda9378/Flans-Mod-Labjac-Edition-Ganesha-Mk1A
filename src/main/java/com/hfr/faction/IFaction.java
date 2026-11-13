/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.EnumChatFormatting
 */
package com.hfr.faction;

import com.flansmod.common.driveables.EntityDriveable;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumChatFormatting;

public class IFaction {
    public void addTransportVehicle(Entity e, String displayName) {
    }

    public String getName() {
        return null;
    }

    public List getMembersOfRankAndAbove(PermLevel plebeian) {
        return null;
    }

    public void removeTransportVehicle(EntityDriveable driveable) {
    }

    public static enum PermLevel {
        INVITED(new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false}, EnumChatFormatting.DARK_GRAY, "Invited"),
        APPLICANT(new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false}, EnumChatFormatting.DARK_GRAY, "Applicant"),
        PLEBEIAN(new boolean[]{false, false, true, false, true, false, false, false, false, false, false, false, false, false, false}, EnumChatFormatting.GRAY, "Plebeian"),
        SOLDIER(new boolean[]{true, true, true, true, true, false, false, false, false, false, false, false, true, true, false}, EnumChatFormatting.AQUA, "Soldier"),
        OFFICER(new boolean[]{true, true, true, true, true, false, false, false, true, false, true, true, true, true, false}, EnumChatFormatting.BLUE, "Officer"),
        GENERAL(new boolean[]{true, true, true, true, true, true, true, true, true, true, true, true, true, true, true}, EnumChatFormatting.LIGHT_PURPLE, "General"),
        TYRANT(new boolean[]{true, true, true, true, true, true, true, true, true, true, true, true, true, true, true}, EnumChatFormatting.RED, "Tyrant");

        private final boolean[] permissionTable;
        private final EnumChatFormatting color;
        private final String displayName;

        private PermLevel(boolean[] perms, EnumChatFormatting color, String displayName) {
            this.permissionTable = perms;
            this.color = color;
            this.displayName = displayName;
        }

        public EnumChatFormatting getChatColor() {
            return this.color;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }
}

