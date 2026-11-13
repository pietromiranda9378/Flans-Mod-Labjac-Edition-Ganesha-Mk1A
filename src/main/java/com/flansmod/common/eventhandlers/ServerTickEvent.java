/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.FMLCommonHandler
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$Phase
 *  cpw.mods.fml.common.gameevent.TickEvent$PlayerTickEvent
 *  cpw.mods.fml.common.gameevent.TickEvent$ServerTickEvent
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 */
package com.flansmod.common.eventhandlers;

import com.flansmod.common.FlansMod;
import com.flansmod.common.PlayerData;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.guns.AttachmentType;
import com.flansmod.common.guns.ItemGun;
import com.flansmod.common.network.PacketBlood;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;

public class ServerTickEvent {
    public static ArrayList<EntityPlayerMP> nightVisionPlayers = new ArrayList();
    int tickCount = 0;

    public ServerTickEvent() {
        FMLCommonHandler.instance().bus().register((Object)this);
    }

    @SubscribeEvent
    public void tick(TickEvent.ServerTickEvent event) {
        switch (event.phase) {
            case START: {
                break;
            }
            case END: {
                if (this.tickCount >= 20) {
                    Iterator<EntityPlayerMP> players = nightVisionPlayers.iterator();
                    while (players.hasNext()) {
                        EntityPlayerMP player = players.next();
                        if (player == null || player.field_70128_L || player.field_70170_p == null) {
                            players.remove();
                            continue;
                        }
                        if (player.func_71045_bC() != null && player.func_71045_bC().func_77973_b() instanceof ItemGun) {
                            ItemGun itemGun = (ItemGun)player.func_71045_bC().func_77973_b();
                            ItemStack itemstack = player.func_71045_bC();
                            AttachmentType scope = itemGun.type.getScope(itemstack);
                            if (scope != null && scope.hasNightVision) continue;
                            player.func_82170_o(Potion.field_76439_r.field_76415_H);
                            players.remove();
                            continue;
                        }
                        player.func_82170_o(Potion.field_76439_r.field_76415_H);
                        players.remove();
                    }
                    this.tickCount = 0;
                }
                ++this.tickCount;
            }
        }
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        PlayerData data;
        EntityPlayer player = event.player;
        if (event.phase == TickEvent.Phase.END && !player.field_70170_p.field_72995_K && player instanceof EntityPlayerMP && player.field_70173_aa % 5 == 0 && (data = PlayerHandler.getPlayerData(player)) != null) {
            FlansMod.getPacketHandler().sendTo(new PacketBlood(data.lastVehicle, data.blood, data.hemorrhaging, data.killStreak), (EntityPlayerMP)player);
        }
    }
}

