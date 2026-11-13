/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.MathHelper
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.FlansModResourceHandler;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.Random;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.MathHelper;

public class PacketPlaySound
extends PacketBase {
    public static Random rand = new Random();
    public float posX;
    public float posY;
    public float posZ;
    public String sound;
    public boolean distort;
    public boolean silenced;
    public int screenShake;
    public float ranger;
    public boolean stop;
    public boolean playAtListener;
    public String cause = "";

    public PacketPlaySound() {
    }

    public PacketPlaySound(double x, double y, double z, String s) {
        this(x, y, z, s, false, false, 0, 50.0f, "");
    }

    public static void sendSoundPacket(double x, double y, double z, double range, int dimension, String s, boolean distort) {
        PacketPlaySound.sendSoundPacket(x, y, z, range, dimension, s, distort, false, 0, "");
    }

    public static void sendSoundPacket(double x, double y, double z, double range, int dimension, String s, boolean distort, boolean silenced) {
        PacketPlaySound.sendSoundPacket(x, y, z, range, dimension, s, distort, silenced, 0, "");
    }

    public static void sendSoundPacket(double x, double y, double z, double range, int dimension, String s, boolean distort, boolean silenced, int screenShake, String cause) {
        if (s != null && !s.isEmpty()) {
            FlansMod.getPacketHandler().sendToAllAround(new PacketPlaySound(x, y, z, s, distort, silenced, screenShake, (float)range, cause), x, y, z, (float)range, dimension);
        }
    }

    public static void sendStopSoundPacket(double x, double y, double z, double range, int dimension, String cause) {
        if (cause != null && !cause.isEmpty()) {
            PacketPlaySound packet = new PacketPlaySound(x, y, z, "", false, false, 0, (float)range, cause);
            packet.stop = true;
            FlansMod.getPacketHandler().sendToDimension(packet, dimension);
        }
    }

    public static void sendSoundPacketToListener(EntityPlayerMP player, double sourceX, double sourceY, double sourceZ, String sound, boolean distort, boolean silenced, int screenShake, float range, String cause) {
        if (player == null || sound == null || sound.isEmpty()) {
            return;
        }
        if (range > 0.0f && player.func_70092_e(sourceX, sourceY, sourceZ) <= (double)(range * range)) {
            return;
        }
        PacketPlaySound packet = new PacketPlaySound(sourceX, sourceY, sourceZ, sound, distort, silenced, screenShake, range, cause);
        packet.playAtListener = true;
        FlansMod.getPacketHandler().sendTo(packet, player);
    }

    public static void sendSoundPacketClient(String s, boolean distort, boolean silenced, EntityPlayer clientPlayer, String cause) {
        if (s != null && !s.isEmpty()) {
            FlansMod.getPacketHandler().sendTo(new PacketPlaySound(1.0, 1.0, 1.0, s, distort, silenced, 0, 88.0f, ""), (EntityPlayerMP)clientPlayer);
        }
    }

    public static void sendSoundPacketClient(String s, boolean distort, boolean silenced, EntityPlayer clientPlayer, Integer screenShake, String cause) {
        if (s != null && !s.isEmpty()) {
            FlansMod.getPacketHandler().sendTo(new PacketPlaySound(1.0, 1.0, 1.0, s, distort, silenced, screenShake, 88.0f, cause), (EntityPlayerMP)clientPlayer);
        }
    }

    public PacketPlaySound(double x, double y, double z, String s, float range) {
        this(x, y, z, s, false, 0, range);
    }

    public PacketPlaySound(double x, double y, double z, String s, boolean distort, int screenShake, float range) {
        this(x, y, z, s, distort, false, screenShake, range, "");
    }

    public PacketPlaySound(double x, double y, double z, String s, boolean distort, boolean silenced, float range) {
        this(x, y, z, s, distort, silenced, 0, range, "");
    }

    public PacketPlaySound(double x, double y, double z, String s, boolean distort, boolean silenced, int screenShake, float range, String cause) {
        this.posX = (float)x;
        this.posY = (float)y;
        this.posZ = (float)z;
        this.sound = s;
        this.distort = distort;
        this.silenced = silenced;
        this.screenShake = screenShake;
        this.ranger = range;
        this.cause = cause;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeFloat(this.posX);
        data.writeFloat(this.posY);
        data.writeFloat(this.posZ);
        this.writeUTF(data, this.sound);
        data.writeBoolean(this.distort);
        data.writeBoolean(this.silenced);
        data.writeInt(this.screenShake);
        data.writeFloat(this.ranger);
        this.writeUTF(data, this.cause);
        data.writeBoolean(this.stop);
        data.writeBoolean(this.playAtListener);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.posX = data.readFloat();
        this.posY = data.readFloat();
        this.posZ = data.readFloat();
        this.sound = this.readUTF(data);
        this.distort = data.readBoolean();
        this.silenced = data.readBoolean();
        this.screenShake = data.readInt();
        this.ranger = data.readFloat();
        this.cause = this.readUTF(data);
        this.stop = data.readBoolean();
        this.playAtListener = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Received play sound packet on server. Skipping.");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        if (this.stop) {
            ISound activeSound = FlansModClient.reloadSound.remove(this.cause);
            if (activeSound != null) {
                FMLClientHandler.instance().getClient().func_147118_V().func_147683_b(activeSound);
            }
            return;
        }
        float soundX = this.posX;
        float soundY = this.posY;
        float soundZ = this.posZ;
        EntityPlayer listener = clientPlayer;
        if (this.playAtListener) {
            listener = FMLClientHandler.instance().getClient().field_71451_h;
            if (listener == null) {
                listener = clientPlayer;
            }
            soundX = (float)listener.field_70165_t;
            soundY = (float)listener.field_70163_u;
            soundZ = (float)listener.field_70161_v;
        }
        float multiplier = 1.0f;
        float f = (float)(listener.field_70165_t - (double)soundX);
        float f1 = (float)(listener.field_70163_u - (double)soundY);
        float f2 = (float)(listener.field_70161_v - (double)soundZ);
        multiplier = (this.ranger - MathHelper.func_76129_c((float)(f * f + f1 * f1 + f2 * f2))) / this.ranger;
        multiplier = MathHelper.func_76131_a((float)multiplier, (float)0.0f, (float)1.0f);
        if (this.screenShake != 0) {
            FlansModClient.screenShake = (int)((float)FlansModClient.screenShake + multiplier * (float)this.screenShake);
        }
        PositionedSoundRecord soundToPlay = new PositionedSoundRecord(FlansModResourceHandler.getSound(this.sound), this.silenced ? 5.0f : 10.0f, (this.distort ? 1.0f / (rand.nextFloat() * 0.4f + 0.8f) : 1.0f) * (this.silenced ? 2.0f : 1.0f), soundX, soundY, soundZ);
        if (!this.cause.isEmpty()) {
            FlansModClient.reloadSound.put(this.cause, (ISound)soundToPlay);
        }
        FMLClientHandler.instance().getClient().func_147118_V().func_147682_a((ISound)soundToPlay);
    }
}

