/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$LoadingCallback
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 */
package com.flansmod.common.teams;

import com.flansmod.common.FlansMod;
import com.flansmod.common.guns.EntityBullet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;

public class ChunkLoadingHandler
implements ForgeChunkManager.LoadingCallback {
    public static final Map<String, ForgeChunkManager.Ticket> LOADED = new HashMap<String, ForgeChunkManager.Ticket>();

    private static String key(World world, String shortName) {
        return world.field_73011_w.field_76574_g + "|" + shortName;
    }

    public static void releaseLoadedTicketsExcept(World world, Set<String> wantedShortNames) {
        if (world == null) {
            return;
        }
        HashSet wanted = wantedShortNames == null ? new HashSet() : wantedShortNames;
        String prefix = world.field_73011_w.field_76574_g + "|";
        for (String k : new HashSet<String>(LOADED.keySet())) {
            ForgeChunkManager.Ticket ticket;
            String shortName;
            if (!k.startsWith(prefix) || wanted.contains(shortName = k.substring(prefix.length())) || (ticket = LOADED.remove(k)) == null) continue;
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
        }
    }

    public void ticketsLoaded(List<ForgeChunkManager.Ticket> tickets, World world) {
        for (ForgeChunkManager.Ticket ticket : tickets) {
            if ("ProjectileBVR".equals(ticket.getModData().func_74779_i("Purpose"))) {
                int version = ticket.getModData().func_74762_e("Version");
                if (ticket.getEntity() instanceof EntityBullet) {
                    ((EntityBullet)ticket.getEntity()).quietlyRemoveForChunkLoading();
                }
                ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
                if (version == 1) continue;
                FlansMod.log("Rejected restored projectile chunk ticket version " + version + ".");
                continue;
            }
            if ("RemoteDroneView".equals(ticket.getModData().func_74779_i("Purpose"))) {
                ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
                continue;
            }
            String shortName = ticket.getModData().func_74779_i("ShortName");
            if (shortName == null || shortName.isEmpty()) {
                ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
                continue;
            }
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
            FlansMod.log("Released restored chunkloading ticket for map " + shortName + " in dimension " + world.field_73011_w.field_76574_g + "; rebuilding from teams.dat backup.");
        }
    }
}

