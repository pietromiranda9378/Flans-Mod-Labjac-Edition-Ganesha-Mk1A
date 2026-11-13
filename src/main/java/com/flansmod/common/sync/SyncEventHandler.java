/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.eventhandler.SubscribeEvent
 *  cpw.mods.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 */
package com.flansmod.common.sync;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketHashSend;
import com.flansmod.common.sync.Sync;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.PlayerEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

public class SyncEventHandler {
    @SubscribeEvent
    public void playerJoined(PlayerEvent.PlayerLoggedInEvent event) {
        MinecraftServer mc = MinecraftServer.func_71276_C();
        if (mc.func_71262_S() && event.player instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)event.player;
            FlansMod.getPacketHandler().sendTo(new PacketHashSend(Sync.getUnifiedHash()), player);
        }
    }
}

