/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 */
package com.hfr.entity.missile;

import com.hfr.entity.IChunkLoader;
import com.hfr.entity.IEmpable;
import com.hfr.entity.missile.EntityMissileBaseSimple;
import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;

public class EntityMissileAntiBallistic
extends Entity
implements IChunkLoader,
IEmpable {
    int activationTimer;
    boolean blind;
    private ForgeChunkManager.Ticket loaderTicket;
    List<ChunkCoordIntPair> loadedChunks = new ArrayList<ChunkCoordIntPair>();

    public EntityMissileAntiBallistic(World p_i1582_1_) {
        super(p_i1582_1_);
    }

    public void func_70071_h_() {
        Vec3 movement;
        if (!this.field_70170_p.field_72995_K) {
            this.loadNeighboringChunks((int)(this.field_70165_t / 16.0), (int)(this.field_70161_v / 16.0));
        }
        if (this.activationTimer < MainRegistry.abDelay) {
            ++this.activationTimer;
            this.field_70181_x = 1.5;
            this.func_70012_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y, 0.0f, 0.0f);
            this.rotation();
        } else {
            if (this.activationTimer == MainRegistry.abDelay) {
                this.activationTimer = MainRegistry.abDelay + 10;
            }
            for (int i = 0; i < 5; ++i) {
                this.targetMissile();
                this.func_70012_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y, 0.0f, 0.0f);
                this.rotation();
                List list = this.field_70170_p.func_72839_b(null, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - 5.0), (double)(this.field_70163_u - 5.0), (double)(this.field_70161_v - 5.0), (double)(this.field_70165_t + 5.0), (double)(this.field_70163_u + 5.0), (double)(this.field_70161_v + 5.0)));
                for (Entity e : list) {
                    if (!(e instanceof EntityMissileBaseSimple)) continue;
                    this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 15.0f, true, false);
                    this.func_70106_y();
                    return;
                }
            }
        }
        if (this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) != Blocks.field_150350_a && this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) != Blocks.field_150355_j && this.field_70170_p.func_147439_a((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) != Blocks.field_150358_i) {
            if (!this.field_70170_p.field_72995_K) {
                this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 10.0f, true, false);
            }
            this.func_70106_y();
            return;
        }
        if (!this.field_70170_p.field_72995_K && ((movement = Vec3.func_72443_a((double)this.field_70159_w, (double)this.field_70181_x, (double)this.field_70179_y)).func_72433_c() < 0.1 || this.field_70173_aa > 600)) {
            this.func_70106_y();
        }
        if (this.field_70170_p.field_72995_K) {
            MainRegistry.proxy.howDoIUseTheZOMG(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0);
        }
    }

    protected void rotation() {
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

    private void targetMissile() {
        List list = this.field_70170_p.func_72839_b(null, AxisAlignedBB.func_72330_a((double)(this.field_70165_t - (double)MainRegistry.abRange), (double)0.0, (double)(this.field_70161_v - (double)MainRegistry.abRange), (double)(this.field_70165_t + (double)MainRegistry.abRange), (double)6000.0, (double)(this.field_70161_v + (double)MainRegistry.abRange)));
        Entity target = null;
        double closest = (double)MainRegistry.abRange * Math.sqrt(2.0);
        for (Entity e : list) {
            double dis;
            if (!(e instanceof EntityMissileBaseSimple) || ((EntityMissileBaseSimple)e).mode != 2 || !((dis = Math.sqrt(Math.pow(e.field_70165_t - this.field_70165_t, 2.0) + Math.pow(e.field_70163_u - this.field_70163_u, 2.0) + Math.pow(e.field_70161_v - this.field_70161_v, 2.0))) < closest)) continue;
            closest = dis;
            target = e;
        }
        if (target != null) {
            Vec3 vec = Vec3.func_72443_a((double)(target.field_70165_t - this.field_70165_t), (double)(target.field_70163_u - this.field_70163_u), (double)(target.field_70161_v - this.field_70161_v));
            vec = vec.func_72432_b();
            this.field_70159_w = vec.field_72450_a * MainRegistry.abSpeed * 10.0;
            this.field_70181_x = vec.field_72448_b * MainRegistry.abSpeed * 10.0;
            this.field_70179_y = vec.field_72449_c * MainRegistry.abSpeed * 10.0;
        } else if (this.field_70163_u > 5000.0 && !this.field_70170_p.field_72995_K) {
            this.func_70106_y();
        }
    }

    protected void func_70088_a() {
        this.field_70180_af.func_75682_a(9, (Object)0);
    }

    protected void func_70037_a(NBTTagCompound nbt) {
        nbt.func_74757_a("blind", this.blind);
        nbt.func_74768_a("age", this.field_70173_aa);
    }

    protected void func_70014_b(NBTTagCompound nbt) {
        this.blind = nbt.func_74767_n("blind");
        this.field_70173_aa = nbt.func_74762_e("age");
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_70112_a(double distance) {
        return distance < 500000.0;
    }

    @Override
    public void init(ForgeChunkManager.Ticket ticket) {
        if (!this.field_70170_p.field_72995_K && ticket != null) {
            if (this.loaderTicket == null) {
                this.loaderTicket = ticket;
                this.loaderTicket.bindEntity((Entity)this);
                this.loaderTicket.getModData();
            }
            ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)this.loaderTicket, (ChunkCoordIntPair)new ChunkCoordIntPair(this.field_70176_ah, this.field_70164_aj));
        }
    }

    public void loadNeighboringChunks(int newChunkX, int newChunkZ) {
        if (!this.field_70170_p.field_72995_K && this.loaderTicket != null) {
            for (ChunkCoordIntPair chunk : this.loadedChunks) {
                ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)this.loaderTicket, (ChunkCoordIntPair)chunk);
            }
            this.loadedChunks.clear();
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX, newChunkZ));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX + 1, newChunkZ + 1));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX - 1, newChunkZ - 1));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX + 1, newChunkZ - 1));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX - 1, newChunkZ + 1));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX + 1, newChunkZ));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX, newChunkZ + 1));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX - 1, newChunkZ));
            this.loadedChunks.add(new ChunkCoordIntPair(newChunkX, newChunkZ - 1));
            for (ChunkCoordIntPair chunk : this.loadedChunks) {
                ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)this.loaderTicket, (ChunkCoordIntPair)chunk);
            }
        }
    }

    @Override
    public void pulse() {
        this.blind = true;
    }
}

