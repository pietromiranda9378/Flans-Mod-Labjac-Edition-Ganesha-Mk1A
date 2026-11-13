/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 */
package com.flansmod.common.network;

import com.flansmod.client.TickHandlerClient;
import com.flansmod.common.PlayerHandler;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketBlood
extends PacketBase {
    public float blood;
    public float hemorrhaging;
    public int isBlockingLeft;
    public int isBlockingRight;
    public int isBlockingTop;
    public int isBlockingBottom;
    public int kills;
    public String lastVehicle;

    public PacketBlood() {
    }

    public PacketBlood(String lastVehicle, float blood, float hemorrhaging, int kills) {
        this.lastVehicle = lastVehicle;
        this.blood = blood;
        this.hemorrhaging = hemorrhaging;
        this.kills = kills;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.writeUTF(data, this.lastVehicle);
        data.writeFloat(this.blood);
        data.writeFloat(this.hemorrhaging);
        data.writeInt(this.kills);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.lastVehicle = this.readUTF(data);
        this.blood = data.readFloat();
        this.hemorrhaging = data.readFloat();
        this.kills = data.readInt();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        PlayerHandler.getPlayerData((EntityPlayer)clientPlayer).lastVehicle = this.lastVehicle;
        TickHandlerClient.cringeBlood = this.blood;
        TickHandlerClient.cringeHemorrhaging = this.hemorrhaging;
        TickHandlerClient.killsTotal = this.kills;
    }
}

