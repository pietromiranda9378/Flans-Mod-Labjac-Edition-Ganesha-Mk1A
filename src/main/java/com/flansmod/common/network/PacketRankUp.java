/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.gui.teams.GuiRankUpPopup;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketRankUp
extends PacketBase {
    public int oldRank;
    public int newRank;
    public int prestige;

    public PacketRankUp() {
    }

    public PacketRankUp(int oldRank, int newRank, int prestige) {
        this.oldRank = oldRank;
        this.newRank = newRank;
        this.prestige = prestige;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.oldRank);
        data.writeInt(this.newRank);
        data.writeInt(this.prestige);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.oldRank = data.readInt();
        this.newRank = data.readInt();
        this.prestige = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (FlansModClient.rankPopup == null) {
            FlansModClient.rankPopup = new GuiRankUpPopup(Minecraft.func_71410_x());
        }
        FlansModClient.rankPopup.trigger(this.oldRank, this.newRank, this.prestige);
        clientPlayer.func_85030_a("flansmod:LevelUp", 5.0f, 1.0f);
        clientPlayer.func_85030_a("flansmod:LevelUp", 5.0f, 1.0f);
    }
}

