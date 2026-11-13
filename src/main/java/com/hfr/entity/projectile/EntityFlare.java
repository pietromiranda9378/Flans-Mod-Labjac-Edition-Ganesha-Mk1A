/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.common.network.NetworkRegistry$TargetPoint
 *  cpw.mods.fml.common.network.simpleimpl.IMessage
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.hfr.entity.projectile;

import com.hfr.entity.projectile.EntityShell;
import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.ClowderBorderPacket;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityFlare
extends Entity {
    public EntityFlare(World p_i1582_1_) {
        super(p_i1582_1_);
        this.func_70105_a(0.25f, 0.25f);
    }

    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.func_70012_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y, 0.0f, 0.0f);
        Vec3 vec3 = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v);
        Vec3 vec31 = Vec3.func_72443_a((double)(this.field_70165_t + this.field_70159_w), (double)(this.field_70163_u + this.field_70181_x), (double)(this.field_70161_v + this.field_70179_y));
        MovingObjectPosition movingobjectposition = this.field_70170_p.func_72933_a(vec3, vec31);
        if (movingobjectposition != null) {
            if (!this.field_70170_p.field_72995_K) {
                int i;
                this.func_70012_b(movingobjectposition.field_72311_b, movingobjectposition.field_72312_c, movingobjectposition.field_72309_d, 0.0f, 0.0f);
                for (i = 0; i < 10; ++i) {
                    PacketDispatcher.wrapper.sendToAllAround((IMessage)new ClowderBorderPacket((int)this.field_70165_t, (int)this.field_70161_v + 16, (int)this.field_70165_t, (int)this.field_70161_v - 16, 0xFF0000), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 100.0));
                    PacketDispatcher.wrapper.sendToAllAround((IMessage)new ClowderBorderPacket((int)this.field_70165_t - 16, (int)this.field_70161_v, (int)this.field_70165_t + 16, (int)this.field_70161_v, 0xFF0000), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 100.0));
                }
                for (i = 0; i < 5; ++i) {
                    EntityShell shell = new EntityShell(this.field_70170_p);
                    shell.field_70165_t = this.field_70165_t + this.field_70146_Z.nextGaussian() * (double)(i == 0 ? 0 : 10);
                    shell.field_70161_v = this.field_70161_v + this.field_70146_Z.nextGaussian() * (double)(i == 0 ? 0 : 10);
                    shell.field_70163_u = 1000.0;
                    shell.field_70181_x = -(this.field_70146_Z.nextDouble() * 0.5 + 1.0);
                    this.field_70170_p.func_72838_d((Entity)shell);
                }
            }
            this.func_70106_y();
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            MainRegistry.proxy.howDoIUseTheZOMG(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 6);
        }
        this.field_70181_x -= 0.005050775;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_70112_a(double distance) {
        return distance < 500000.0;
    }

    protected void func_70088_a() {
    }

    protected void func_70037_a(NBTTagCompound p_70037_1_) {
    }

    protected void func_70014_b(NBTTagCompound p_70014_1_) {
    }

    public static EntityFlare statFac(World world, EntityPlayer player) {
        EntityFlare flare = new EntityFlare(world);
        flare.func_70012_b(player.field_70165_t, player.field_70163_u + (double)player.func_70047_e(), player.field_70161_v, player.field_70177_z, player.field_70125_A);
        flare.field_70165_t -= (double)(MathHelper.func_76134_b((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * 0.16f);
        flare.field_70163_u -= (double)0.1f;
        flare.field_70161_v -= (double)(MathHelper.func_76126_a((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * 0.16f);
        flare.func_70107_b(flare.field_70165_t, flare.field_70163_u, flare.field_70161_v);
        flare.field_70129_M = 0.0f;
        float f = 0.6f;
        flare.field_70159_w = -MathHelper.func_76126_a((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(flare.field_70125_A / 180.0f * (float)Math.PI)) * f;
        flare.field_70179_y = MathHelper.func_76134_b((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(flare.field_70125_A / 180.0f * (float)Math.PI)) * f;
        flare.field_70181_x = -MathHelper.func_76126_a((float)(flare.field_70125_A / 180.0f * (float)Math.PI)) * f;
        return flare;
    }
}

