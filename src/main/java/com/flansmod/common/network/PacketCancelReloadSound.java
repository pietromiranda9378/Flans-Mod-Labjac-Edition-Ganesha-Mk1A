/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketCancelReloadSound
extends PacketBase {
    public String playerWhoReloaded;

    public PacketCancelReloadSound() {
    }

    public PacketCancelReloadSound(String playerWhoReloaded) {
        this.playerWhoReloaded = playerWhoReloaded;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.writeUTF(data, this.playerWhoReloaded);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.playerWhoReloaded = this.readUTF(data);
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Received cancel reload sound packet on server. Skipping.");
    }

    @Override
    public void handleClientSide(EntityPlayer clientPlayer) {
        ISound reloadSound = FlansModClient.reloadSound.remove(this.playerWhoReloaded);
        if (reloadSound == null) {
            return;
        }
        Minecraft.func_71410_x().func_147118_V().func_147683_b(reloadSound);
    }
}

