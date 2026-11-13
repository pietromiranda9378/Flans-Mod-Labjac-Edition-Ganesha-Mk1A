/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.Mod$EventHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent$PlayerRespawnEvent
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 */
package com.flansmod.common.eventhandlers;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.guns.EntityBullet;
import com.flansmod.common.guns.EntityGrenade;
import com.flansmod.common.guns.ShootableType;
import com.flansmod.common.network.PacketKillMessage;
import com.flansmod.common.network.PacketParticle;
import com.flansmod.common.network.PacketPlaySound;
import com.flansmod.common.teams.Team;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingDeathEvent;

public class PlayerDeathEventListener {
    public PlayerDeathEventListener() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }

    @Mod.EventHandler
    @SubscribeEvent
    public void PlayerDied(LivingDeathEvent DamageEvent) {
        Entity souceEntity = DamageEvent.source.func_76364_f();
        if (DamageEvent.source.func_76355_l().equalsIgnoreCase("explosion") && (souceEntity instanceof EntityGrenade || souceEntity instanceof EntityBullet) && DamageEvent.entityLiving instanceof EntityPlayer) {
            ShootableType info;
            EntityPlayer killer = null;
            EntityPlayer killed = (EntityPlayer)DamageEvent.entityLiving;
            if (souceEntity instanceof EntityGrenade) {
                killer = (EntityPlayer)((EntityGrenade)souceEntity).thrower;
                info = ((EntityGrenade)souceEntity).type;
            } else {
                killer = (EntityPlayer)((EntityBullet)souceEntity).owner;
                info = ((EntityBullet)souceEntity).type;
            }
            Team killerTeam = null;
            Team killedTeam = null;
            killerTeam = PlayerHandler.getPlayerData((EntityPlayer)killer).team;
            killedTeam = PlayerHandler.getPlayerData((EntityPlayer)killed).team;
            PlayerHandler.getPlayerData((EntityPlayer)killed).blood = 100.0f;
            PlayerHandler.getPlayerData((EntityPlayer)killed).minorBleed = 0;
            PlayerHandler.getPlayerData((EntityPlayer)killed).Bleed = 0;
            PlayerHandler.getPlayerData((EntityPlayer)killed).hemorrhaging = 0;
            if (FlansMod.enableKillMessages) {
                FlansMod.getPacketHandler().sendToDimension(new PacketKillMessage(false, info, killer.func_70694_bm() == null ? 0 : killer.func_70694_bm().func_77960_j(), (killedTeam == null ? "f" : Character.valueOf(killedTeam.textColour)) + killed.getDisplayName(), (killerTeam == null ? "f" : Character.valueOf(killedTeam.textColour)) + killer.getDisplayName(), Float.valueOf(killed.func_70032_d((Entity)killer))), DamageEvent.entityLiving.field_71093_bK);
            }
            System.out.println(killer.getDisplayName() + " has killed " + killed.getDisplayName() + " with " + info.name + ". TickExisted:" + killed.field_70173_aa / 20 + " KilledPos(X:" + (int)killed.field_70165_t + " Y:" + (int)killed.field_70163_u + " Z:" + (int)killed.field_70161_v + ") KillerPos(X:" + (int)killer.field_70165_t + " Y:" + (int)killer.field_70163_u + " Z:" + (int)killer.field_70161_v + ")");
            if (killed.func_82169_q(2) != null) {
                System.out.println("KilledPlayer:" + killed + " wear a " + killed.func_82169_q(2).func_77977_a());
            } else {
                System.out.println("KilledPlayer:" + killed + " wear nothing.");
            }
            if (killer.func_82169_q(2) != null) {
                System.out.println("Killer:" + killer + " wear a " + killer.func_82169_q(2).func_77977_a());
            } else {
                System.out.println("Killer:" + killer + " wear nothing.");
            }
            if (killed.field_70173_aa / 20 < FlansMod.noticeSpawnKillTime) {
                System.out.println("Warning! PlayerName:" + killer.func_70005_c_() + " may do SPAWN KILL. Time:" + killed.field_70173_aa / 20 + " " + killed.func_70005_c_() + " was killed.");
            }
        }
        if (DamageEvent.entityLiving instanceof EntityPlayer) {
            EntityPlayer died = (EntityPlayer)DamageEvent.entityLiving;
            this.playDeathSound(died);
        }
    }

    @SubscribeEvent
    public void onPlayerDeath(LivingDeathEvent event) {
        if (event.entity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)event.entity;
            PlayerHandler.getPlayerData((EntityPlayer)player).blood = 100.0f;
            PlayerHandler.getPlayerData((EntityPlayer)player).minorBleed = 0;
            PlayerHandler.getPlayerData((EntityPlayer)player).Bleed = 0;
            PlayerHandler.getPlayerData((EntityPlayer)player).hemorrhaging = 0;
        }
    }

    @Mod.EventHandler
    public void onRespawnPVPEVENT(PlayerEvent.PlayerRespawnEvent pvpevent) {
        EntityPlayer player = pvpevent.player;
        PlayerHandler.getPlayerData((EntityPlayer)player).blood = 100.0f;
        PlayerHandler.getPlayerData((EntityPlayer)player).minorBleed = 0;
        PlayerHandler.getPlayerData((EntityPlayer)player).Bleed = 0;
        PlayerHandler.getPlayerData((EntityPlayer)player).hemorrhaging = 0;
    }

    public static void spawnBloodParticles(EntityPlayer player) {
        for (int i = 0; i < 5; ++i) {
            FlansMod.proxy.spawnParticle("flansmod.groundBlood", player.field_70165_t, player.field_70163_u, player.field_70161_v, 0.0, 0.0, 0.0);
            FlansMod.getPacketHandler().sendToAllAround(new PacketParticle("flansmod.groundBlood", player.field_70165_t, player.field_70163_u, player.field_70161_v, (float)Math.random() * 1.0f, (float)Math.random() * 1.0f, -((float)Math.random()) * 1.0f), player.field_70165_t, player.field_70163_u, player.field_70161_v, 255.0f, player.field_71093_bK);
        }
    }

    private void playDeathSound(EntityPlayer killed) {
        String deathSound = null;
        if (killed.func_110124_au().toString().equals("59c4ffe1-b8b6-4b64-8b7c-1fcc668300d9")) {
            deathSound = "vassileus";
            PlayerDeathEventListener.spawnBloodParticles(killed);
        }
        if (killed != null && deathSound != null) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(killed.field_70165_t, killed.field_70163_u, killed.field_70161_v, deathSound, false, false, 0, 20.0f, ""), killed.field_70165_t, killed.field_70163_u, killed.field_70161_v, 20.0f, killed.field_71093_bK);
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(killed.field_70165_t, killed.field_70163_u, killed.field_70161_v, deathSound, false, false, 0, 25.0f, ""), killed.field_70165_t, killed.field_70163_u, killed.field_70161_v, 25.0f, killed.field_71093_bK);
        }
    }
}

