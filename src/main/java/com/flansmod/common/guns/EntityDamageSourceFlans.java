/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.guns;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.network.PacketKillMessage;
import com.flansmod.common.teams.Team;
import com.flansmod.common.types.InfoType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class EntityDamageSourceFlans
extends EntityDamageSourceIndirect {
    public InfoType weapon;
    public EntityPlayer shooter;
    public boolean headshot;
    public boolean melee;

    public EntityDamageSourceFlans(String s, Entity entity, EntityPlayer player, InfoType wep, boolean head, boolean isMelee) {
        super(s, entity, (Entity)player);
        this.weapon = wep;
        this.shooter = player;
        this.headshot = head;
        this.melee = isMelee;
    }

    public Entity getDamageSourceEntity() {
        return this.field_76386_o;
    }

    public IChatComponent func_151519_b(EntityLivingBase living) {
        if (!(living instanceof EntityPlayer) || this.shooter == null || PlayerHandler.getPlayerData(this.shooter) == null) {
            return super.func_151519_b(living);
        }
        EntityPlayer player = (EntityPlayer)living;
        Team killedTeam = PlayerHandler.getPlayerData((EntityPlayer)player).team;
        Team killerTeam = PlayerHandler.getPlayerData((EntityPlayer)this.shooter).team;
        float dist = player.func_70032_d((Entity)this.shooter);
        ++PlayerHandler.getPlayerData((EntityPlayer)player).died;
        ++PlayerHandler.getPlayerData((EntityPlayer)this.shooter).killStreak;
        PlayerHandler.getPlayerData((EntityPlayer)this.shooter).killStreakTimer = 0;
        FlansMod.getPacketHandler().sendToDimension(new PacketKillMessage(this.headshot, this.weapon, this.shooter.func_70694_bm() == null ? 0 : this.shooter.func_70694_bm().func_77960_j(), (killedTeam == null ? "f" : Character.valueOf(killedTeam.textColour)) + player.func_70005_c_(), (killerTeam == null ? "f" : Character.valueOf(killerTeam.textColour)) + this.shooter.func_70005_c_(), Float.valueOf(dist)), living.field_71093_bK);
        if (PlayerHandler.getPlayerData((EntityPlayer)this.shooter).killStreak > 1) {
            return new ChatComponentText(EnumChatFormatting.DARK_GREEN + this.shooter.func_70005_c_() + EnumChatFormatting.DARK_AQUA + "'s Kill Streak: " + EnumChatFormatting.RED + Integer.toString(PlayerHandler.getPlayerData((EntityPlayer)this.shooter).killStreak) + " kills");
        }
        return new ChatComponentText(FlansMod.enableKillMessages ? EnumChatFormatting.DARK_GRAY + "[" + EnumChatFormatting.RED + "Flansmod" + EnumChatFormatting.DARK_GRAY + "] " + EnumChatFormatting.ITALIC + EnumChatFormatting.DARK_RED + player.func_70005_c_() + EnumChatFormatting.RESET + EnumChatFormatting.GRAY + " was killed by " + EnumChatFormatting.ITALIC + EnumChatFormatting.DARK_GREEN + this.shooter.func_70005_c_() + (FlansMod.showDistanceInKillMessage ? "" + EnumChatFormatting.RESET + EnumChatFormatting.GRAY + " from " + EnumChatFormatting.ITALIC + EnumChatFormatting.DARK_AQUA + String.format("%.1f", Float.valueOf(dist)) + "m" + EnumChatFormatting.RESET + EnumChatFormatting.GRAY + " away" : "") : "#flansmod");
    }
}

