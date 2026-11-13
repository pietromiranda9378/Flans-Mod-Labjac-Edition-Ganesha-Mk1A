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
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.World
 */
package com.hfr.entity.projectile;

import com.hfr.main.MainRegistry;
import com.hfr.packet.PacketDispatcher;
import com.hfr.packet.effect.ParticleControlPacket;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityPak
extends Entity {
    public EntityPak(World p_i1582_1_) {
        super(p_i1582_1_);
        this.func_70105_a(0.25f, 0.25f);
    }

    public void func_70071_h_() {
        this.func_70012_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y, 0.0f, 0.0f);
        this.rotation();
        Vec3 vec3 = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v);
        Vec3 vec31 = Vec3.func_72443_a((double)(this.field_70165_t + this.field_70159_w), (double)(this.field_70163_u + this.field_70181_x), (double)(this.field_70161_v + this.field_70179_y));
        MovingObjectPosition movingobjectposition = this.field_70170_p.func_72933_a(vec3, vec31);
        if (movingobjectposition != null) {
            if (!this.field_70170_p.field_72995_K) {
                this.func_70012_b(movingobjectposition.field_72311_b, movingobjectposition.field_72312_c, movingobjectposition.field_72309_d, 0.0f, 0.0f);
                int rad = 25;
                List entities = this.field_70170_p.func_72872_a(Entity.class, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - (double)rad), (double)(this.field_70163_u - (double)rad), (double)(this.field_70161_v - (double)rad), (double)(this.field_70165_t + (double)rad), (double)(this.field_70163_u + (double)rad), (double)(this.field_70161_v + (double)rad)));
                for (Entity e : entities) {
                    Vec3 vector;
                    if (e instanceof EntityPak || !((vector = Vec3.func_72443_a((double)(this.field_70165_t - e.field_70165_t), (double)(this.field_70163_u - 1.0 - e.field_70163_u), (double)(this.field_70161_v - e.field_70161_v))).func_72433_c() <= (double)rad)) continue;
                    vector = vector.func_72432_b();
                    e.field_70159_w -= vector.field_72450_a * 3.0;
                    e.field_70181_x -= vector.field_72448_b * 3.0;
                    e.field_70179_y -= vector.field_72449_c * 3.0;
                    e.func_70097_a(DamageSource.func_94539_a(null), 100.0f);
                }
                PacketDispatcher.wrapper.sendToAllAround((IMessage)new ParticleControlPacket(this.field_70165_t - this.field_70159_w * 2.0, this.field_70163_u - this.field_70181_x * 2.0, this.field_70161_v - this.field_70179_y * 2.0, 7), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 250.0));
                this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0f, false, false);
            }
            this.func_70106_y();
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            MainRegistry.proxy.howDoIUseTheZOMG(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5);
        }
        this.field_70181_x -= 0.01010155;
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

    public static EntityPak statFac(World world, EntityPlayer player) {
        EntityPak flare = new EntityPak(world);
        flare.func_70012_b(player.field_70165_t, player.field_70163_u + (double)player.func_70047_e(), player.field_70161_v, player.field_70177_z, player.field_70125_A);
        flare.field_70165_t -= (double)(MathHelper.func_76134_b((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * 0.16f);
        flare.field_70163_u -= (double)0.1f;
        flare.field_70161_v -= (double)(MathHelper.func_76126_a((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * 0.16f);
        flare.func_70107_b(flare.field_70165_t, flare.field_70163_u, flare.field_70161_v);
        flare.field_70129_M = 0.0f;
        float f = 1.0f;
        flare.field_70159_w = -MathHelper.func_76126_a((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(flare.field_70125_A / 180.0f * (float)Math.PI)) * f;
        flare.field_70179_y = MathHelper.func_76134_b((float)(flare.field_70177_z / 180.0f * (float)Math.PI)) * MathHelper.func_76134_b((float)(flare.field_70125_A / 180.0f * (float)Math.PI)) * f;
        flare.field_70181_x = -MathHelper.func_76126_a((float)(flare.field_70125_A / 180.0f * (float)Math.PI)) * f;
        flare.rotation();
        return flare;
    }

    public void rotation() {
        float f2 = MathHelper.func_76133_a((double)(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y));
        this.field_70177_z = (float)(Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0 / Math.PI);
        this.field_70125_A = (float)(Math.atan2(this.field_70181_x, f2) * 180.0 / Math.PI) - 90.0f;
        while (this.field_70125_A - this.field_70127_C < -180.0f) {
            this.field_70127_C -= 360.0f;
        }
        while (this.field_70125_A - this.field_70127_C >= 180.0f) {
            this.field_70127_C += 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B < -180.0f) {
            this.field_70126_B -= 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B >= 180.0f) {
            this.field_70126_B += 360.0f;
        }
    }
}

