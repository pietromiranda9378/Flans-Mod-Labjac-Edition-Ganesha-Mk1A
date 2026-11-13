/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.entity.Entity
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.MovingObjectPosition
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.ChunkCoordIntPair
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 */
package com.hfr.entity.missile;

import com.hfr.entity.IChunkLoader;
import com.hfr.entity.IEmpable;
import com.hfr.main.MainRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;

public abstract class EntityMissileBaseCruise
extends Entity
implements IChunkLoader,
IEmpable {
    private ForgeChunkManager.Ticket loaderTicket;
    public float health = MainRegistry.mHealth;
    List<ChunkCoordIntPair> loadedChunks = new ArrayList<ChunkCoordIntPair>();

    public EntityMissileBaseCruise(World p_i1582_1_) {
        super(p_i1582_1_);
        this.field_70158_ak = true;
        this.field_70180_af.func_75692_b(8, (Object)((int)this.field_70165_t));
        this.field_70180_af.func_75692_b(9, (Object)((int)this.field_70161_v));
        this.field_70180_af.func_75692_b(10, (Object)((int)this.field_70163_u));
    }

    public EntityMissileBaseCruise(World world, float x, float y, float z, int a, int b) {
        super(world);
        this.field_70158_ak = true;
        this.func_70012_b(x, y, z, 0.0f, 0.0f);
        this.field_70180_af.func_75692_b(8, (Object)a);
        this.field_70180_af.func_75692_b(9, (Object)b);
        this.field_70180_af.func_75692_b(10, (Object)((int)this.field_70163_u));
        this.field_70181_x = 2.0;
        this.func_70105_a(1.5f, 1.5f);
    }

    public boolean func_70067_L() {
        return true;
    }

    public boolean func_70097_a(DamageSource p_70097_1_, float p_70097_2_) {
        if (this.func_85032_ar()) {
            return false;
        }
        if (!this.field_70128_L && !this.field_70170_p.field_72995_K) {
            this.health -= p_70097_2_;
            if (this.health <= 0.0f) {
                this.func_70106_y();
                this.killMissile();
            }
        }
        return true;
    }

    public void func_70071_h_() {
        Vec3 mov;
        Vec3 vec31;
        Vec3 vec3;
        MovingObjectPosition movingobjectposition;
        int targetX = this.field_70180_af.func_75679_c(8);
        int targetZ = this.field_70180_af.func_75679_c(9);
        Vec3 path = Vec3.func_72443_a((double)((double)targetX - this.field_70165_t), (double)0.0, (double)((double)targetZ - this.field_70161_v));
        double absPath = path.func_72433_c();
        path = path.func_72432_b();
        path.field_72450_a *= 10.0;
        path.field_72449_c *= 10.0;
        int pX = (int)(this.field_70165_t + path.field_72450_a);
        int pZ = (int)(this.field_70161_v + path.field_72449_c);
        int y = this.field_70170_p.func_72976_f(pX, pZ) + 25;
        y += 25;
        if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_75692_b(10, (Object)y);
        } else {
            y = this.field_70180_af.func_75679_c(10);
        }
        Vec3 movement = null;
        double speed = 5.0;
        if (absPath < 1.0) {
            movement = Vec3.func_72443_a((double)0.0, (double)(-speed), (double)0.0);
        } else if (absPath > 10.0) {
            movement = Vec3.func_72443_a((double)path.field_72450_a, (double)((double)y - this.field_70163_u), (double)path.field_72449_c);
            movement = movement.func_72432_b();
            path.field_72450_a *= speed;
            path.field_72448_b *= speed;
            path.field_72449_c *= speed;
        } else {
            movement = Vec3.func_72443_a((double)((double)targetX - this.field_70165_t), (double)((double)(y -= 25) - this.field_70163_u), (double)((double)targetZ - this.field_70161_v));
            movement = movement.func_72432_b();
            path.field_72450_a *= speed;
            path.field_72448_b *= speed;
            path.field_72449_c *= speed;
        }
        this.field_70159_w = movement.field_72450_a;
        this.field_70181_x = movement.field_72448_b;
        this.field_70179_y = movement.field_72449_c;
        this.func_70012_b(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y, 0.0f, 0.0f);
        this.rotation();
        if (this.field_70170_p.field_72995_K) {
            MainRegistry.proxy.howDoIUseTheZOMG(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5);
        }
        if ((movingobjectposition = this.field_70170_p.func_72933_a(vec3 = Vec3.func_72443_a((double)this.field_70165_t, (double)this.field_70163_u, (double)this.field_70161_v), vec31 = Vec3.func_72443_a((double)(this.field_70165_t + this.field_70159_w), (double)(this.field_70163_u + this.field_70181_x), (double)(this.field_70161_v + this.field_70179_y)))) != null) {
            if (!this.field_70170_p.field_72995_K) {
                this.func_70012_b(movingobjectposition.field_72311_b, movingobjectposition.field_72312_c, movingobjectposition.field_72309_d, 0.0f, 0.0f);
                this.onImpact();
                this.func_70106_y();
            }
            return;
        }
        if (!this.field_70170_p.field_72995_K) {
            this.loadNeighboringChunks((int)(this.field_70165_t / 16.0), (int)(this.field_70161_v / 16.0));
        }
        if (!this.field_70170_p.field_72995_K && (mov = Vec3.func_72443_a((double)this.field_70159_w, (double)this.field_70181_x, (double)this.field_70179_y)).func_72433_c() < 0.1) {
            this.func_70106_y();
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

    protected void func_70037_a(NBTTagCompound nbt) {
        this.field_70159_w = nbt.func_74769_h("moX");
        this.field_70181_x = nbt.func_74769_h("moY");
        this.field_70179_y = nbt.func_74769_h("moZ");
        this.field_70165_t = nbt.func_74769_h("poX");
        this.field_70163_u = nbt.func_74769_h("poY");
        this.field_70161_v = nbt.func_74769_h("poZ");
        this.field_70180_af.func_75692_b(8, (Object)nbt.func_74762_e("tX"));
        this.field_70180_af.func_75692_b(9, (Object)nbt.func_74762_e("tZ"));
    }

    protected void func_70014_b(NBTTagCompound nbt) {
        nbt.func_74780_a("moX", this.field_70159_w);
        nbt.func_74780_a("moY", this.field_70181_x);
        nbt.func_74780_a("moZ", this.field_70179_y);
        nbt.func_74780_a("poX", this.field_70165_t);
        nbt.func_74780_a("poY", this.field_70163_u);
        nbt.func_74780_a("poZ", this.field_70161_v);
        int targetX = this.field_70180_af.func_75679_c(8);
        int targetZ = this.field_70180_af.func_75679_c(9);
        nbt.func_74768_a("tX", targetX);
        nbt.func_74768_a("tZ", targetZ);
    }

    private void killMissile() {
        this.field_70170_p.func_72885_a((Entity)this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 5.0f, true, false);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_70112_a(double distance) {
        return distance < 500000.0;
    }

    public abstract void onImpact();

    public abstract int getMissileType();

    protected void func_70088_a() {
        this.field_70180_af.func_75682_a(8, (Object)0);
        this.field_70180_af.func_75682_a(9, (Object)0);
        this.field_70180_af.func_75682_a(10, (Object)0);
        this.init(ForgeChunkManager.requestTicket((Object)MainRegistry.instance, (World)this.field_70170_p, (ForgeChunkManager.Type)ForgeChunkManager.Type.ENTITY));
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
        int targetX = this.field_70180_af.func_75679_c(8);
        int targetZ = this.field_70180_af.func_75679_c(9);
        targetX = (int)((double)targetX + this.field_70146_Z.nextGaussian());
        targetZ = (int)((double)targetZ + this.field_70146_Z.nextGaussian());
        this.field_70180_af.func_75692_b(8, (Object)targetX);
        this.field_70180_af.func_75692_b(9, (Object)targetZ);
    }

    public abstract boolean getIsBreaching();

    public void onForceImpact() {
        this.func_70097_a(DamageSource.field_76377_j, 1000.0f);
    }
}

