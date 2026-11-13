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

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketFancyScreenShake
extends PacketBase {
    private float intensity;
    private float duration;

    public PacketFancyScreenShake() {
    }

    private PacketFancyScreenShake(float intensity, float duration) {
        this.intensity = intensity;
        this.duration = duration;
    }

    public static void send(double x, double y, double z, float intensity, float duration, float range, int dimension) {
        if (intensity <= 0.0f || duration <= 0.0f || range <= 0.0f) {
            return;
        }
        FlansMod.getPacketHandler().sendToAllAround(new PacketFancyScreenShake(intensity, duration), x, y, z, range, dimension);
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeFloat(this.intensity);
        data.writeFloat(this.duration);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.intensity = data.readFloat();
        this.duration = data.readFloat();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        FlansModClient.addFancyVehicleScreenShake(this.intensity, this.duration);
    }
}

