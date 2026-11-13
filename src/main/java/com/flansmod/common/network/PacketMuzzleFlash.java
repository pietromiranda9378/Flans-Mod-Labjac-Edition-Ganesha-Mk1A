/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.world.World
 */
package com.flansmod.common.network;

import com.flansmod.client.FlansModClient;
import com.flansmod.client.model.GunAnimations;
import com.flansmod.common.network.PacketBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

public class PacketMuzzleFlash
extends PacketBase {
    private int entityID;
    private boolean offHand;

    public PacketMuzzleFlash() {
    }

    public PacketMuzzleFlash(EntityLivingBase shooter, boolean offHand) {
        this.entityID = shooter.func_145782_y();
        this.offHand = offHand;
    }

    @Override
    public void encodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        data.writeInt(this.entityID);
        data.writeBoolean(this.offHand);
    }

    @Override
    public void decodeInto(ChannelHandlerContext ctx, ByteBuf data) {
        this.entityID = data.readInt();
        this.offHand = data.readBoolean();
    }

    @Override
    public void handleServerSide(EntityPlayerMP player) {
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void handleClientSide(EntityPlayer clientPlayer) {
        World world = clientPlayer.field_70170_p;
        if (world == null) {
            return;
        }
        Entity e = world.func_73045_a(this.entityID);
        if (!(e instanceof EntityLivingBase)) {
            return;
        }
        EntityLivingBase shooter = (EntityLivingBase)e;
        GunAnimations animations = FlansModClient.getGunAnimations(shooter, this.offHand);
        animations.muzzleFlashTime = 2;
        Random r = new Random();
        int High = 3;
        int Low = -1;
        int result = r.nextInt(High - Low) + Low;
        if (result == -1) {
            result = 0;
        }
        if (result == 3) {
            result = 2;
        }
        animations.flashInt = result;
        animations.createMuzzleSmoke = true;
    }
}

