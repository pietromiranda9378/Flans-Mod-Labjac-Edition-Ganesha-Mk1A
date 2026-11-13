/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.client.FMLClientHandler
 *  cpw.mods.fml.relauncher.ReflectionHelper
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.particle.EntityCloudFX
 *  net.minecraft.client.particle.EntityFX
 *  net.minecraft.client.particle.EntityFlameFX
 *  net.minecraft.client.particle.EntityLavaFX
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.world.World
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.common.FlansMod;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.relauncher.ReflectionHelper;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityCloudFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFlameFX;
import net.minecraft.client.particle.EntityLavaFX;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

public class PacketFlak
extends PacketBase {
    public static Random rand = new Random();
    public double x;
    public double y;
    public double z;
    public int numParticles;
    public String particleType;

    public PacketFlak() {
    }

    public PacketFlak(double x1, double y1, double z1, int n, String s) {
        this.x = x1;
        this.y = y1;
        this.z = z1;
        this.numParticles = n;
        this.particleType = s;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeDouble(this.x);
        data.writeDouble(this.y);
        data.writeDouble(this.z);
        data.writeInt(this.numParticles);
        this.writeUTF(data, this.particleType);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.x = data.readDouble();
        this.y = data.readDouble();
        this.z = data.readDouble();
        this.numParticles = data.readInt();
        this.particleType = this.readUTF(data);
    }

    @Override
    public void handleServerSide(EntityPlayerMP playerEntity) {
        FlansMod.log("Received flak packet on server. Disregarding.");
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        World world = clientPlayer.field_70170_p;
        if ("wreckImpact".equals(this.particleType)) {
            this.spawnWreckImpactEffect(world);
            return;
        }
        for (int i = 0; i < this.numParticles; ++i) {
            EntityFX obj = FlansModClient.getParticle(this.particleType, world, this.x + rand.nextGaussian(), this.y + rand.nextGaussian(), this.z + rand.nextGaussian());
            if (obj == null) continue;
            obj.field_70159_w = rand.nextGaussian() / 20.0;
            obj.field_70181_x = rand.nextGaussian() / 20.0;
            obj.field_70179_y = rand.nextGaussian() / 20.0;
            obj.field_70155_l = 250.0;
            FMLClientHandler.instance().getClient().field_71452_i.func_78873_a(obj);
        }
    }

    @SideOnly(value=Side.CLIENT)
    private void spawnWreckImpactEffect(World world) {
        Minecraft mc = FMLClientHandler.instance().getClient();
        float strength = Math.max(1.0f, (float)this.numParticles);
        int i = 0;
        while ((float)i < strength * 10.0f) {
            EntityFlameFX flame = new EntityFlameFX(world, this.x, this.y, this.z, rand.nextGaussian() * 0.1 * (double)strength, rand.nextGaussian() * 0.1 * (double)strength, rand.nextGaussian() * 0.1 * (double)strength);
            ReflectionHelper.setPrivateValue(EntityFX.class, (Object)flame, (Object)80, (String[])new String[]{"particleMaxAge", "field_70547_e"});
            flame.field_70155_l = 250.0;
            mc.field_71452_i.func_78873_a((EntityFX)flame);
            ++i;
        }
        i = 0;
        while ((float)i < strength * 25.0f) {
            EntityLavaFX lava = new EntityLavaFX(world, this.x, this.y, this.z);
            ReflectionHelper.setPrivateValue(EntityFX.class, (Object)lava, (Object)160, (String[])new String[]{"particleMaxAge", "field_70547_e"});
            ReflectionHelper.setPrivateValue(Entity.class, (Object)lava, (Object)(rand.nextGaussian() * 0.1 * (double)strength), (String[])new String[]{"motionX", "field_70159_w"});
            ReflectionHelper.setPrivateValue(Entity.class, (Object)lava, (Object)(rand.nextDouble() * 0.25 * (double)strength), (String[])new String[]{"motionY", "field_70181_x"});
            ReflectionHelper.setPrivateValue(Entity.class, (Object)lava, (Object)(rand.nextGaussian() * 0.1 * (double)strength), (String[])new String[]{"motionZ", "field_70179_y"});
            lava.field_70155_l = 250.0;
            mc.field_71452_i.func_78873_a((EntityFX)lava);
            ++i;
        }
        i = 0;
        while ((float)i < strength * 45.0f) {
            EntityCloudFX cloud = new EntityCloudFX(world, this.x, this.y, this.z, rand.nextGaussian() * 0.025 * (double)strength, rand.nextGaussian() * 0.025 * (double)strength, rand.nextGaussian() * 0.025 * (double)strength);
            ReflectionHelper.setPrivateValue(EntityFX.class, (Object)cloud, (Object)90, (String[])new String[]{"particleMaxAge", "field_70547_e"});
            ReflectionHelper.setPrivateValue(EntityFX.class, (Object)cloud, (Object)Float.valueOf(7.0f), (String[])new String[]{"particleScale", "field_70544_f"});
            ReflectionHelper.setPrivateValue(EntityCloudFX.class, (Object)cloud, (Object)7, (String[])new String[]{"field_70569_a"});
            cloud.field_70155_l = 250.0;
            mc.field_71452_i.func_78873_a((EntityFX)cloud);
            ++i;
        }
    }
}

