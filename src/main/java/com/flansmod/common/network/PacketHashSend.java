/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package com.flansmod.common.network;

import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import com.flansmod.common.sync.Sync;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class PacketHashSend
extends PacketBase {
    private static Random rand = new Random();
    String hash;

    public PacketHashSend() {
    }

    public PacketHashSend(String typeHash) {
        this.hash = typeHash;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.writeUTF(data, this.hash);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.hash = this.readUTF(data);
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
        FlansMod.log("Received pack hash from %s (%s)", player.func_70005_c_(), this.hash);
        if (!this.hash.equals(Sync.getUnifiedHash()) && FlansMod.kickNonMatchingHashes) {
            player.field_71135_a.func_147360_c(this.randomKickString());
        }
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (FlansMod.printDebugLog) {
            FlansMod.log("Received pack hash %s", this.hash);
        }
        if (!this.hash.equals(Sync.getUnifiedHash()) && FlansMod.kickNonMatchingHashes) {
            clientPlayer.func_146105_b((IChatComponent)new ChatComponentText("[Sync] Client-Server mismatch."));
            FlansMod.log("Kicked from server, invalid hash. Make sure your packs are the same as the server's.");
            FlansMod.log("S: " + this.hash);
            FlansMod.log("C: " + Sync.getUnifiedHash());
        }
        FlansMod.getPacketHandler().sendToServer(new PacketHashSend(Sync.getUnifiedHash()));
    }

    private String randomKickString() {
        switch (rand.nextInt(4)) {
            case 0: {
                return "Sorry, you can't .txt to buff your guns anymore. [Sync mismatch]";
            }
            case 1: {
                return "Are you using the right modpack? [Sync mismatch]";
            }
            case 2: {
                return "Lol new tacos added! [Sync mismatch]";
            }
        }
        return "Your content pack configs don't match the server. [Sync mismatch]";
    }
}

