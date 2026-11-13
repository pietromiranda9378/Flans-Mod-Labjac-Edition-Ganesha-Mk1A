/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  net.minecraft.world.ChunkPosition
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.World
 */
package com.hfr.handler;

import com.hfr.clowder.ClowderEvents;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.handler.BobbyBreaker;
import com.hfr.main.MainRegistry;
import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class BobbyExplosion
extends Explosion {
    private int grid = 16;
    private World worldObj;

    public BobbyExplosion(World world, Entity exploder, double x, double y, double z, float power) {
        super(world, exploder, x, y, z, power);
        this.worldObj = world;
    }

    public void func_77278_a() {
        float f = this.field_77280_f;
        HashSet<ChunkPosition> hashset = new HashSet<ChunkPosition>();
        for (int i = 0; i < this.grid; ++i) {
            for (int j = 0; j < this.grid; ++j) {
                for (int k = 0; k < this.grid; ++k) {
                    if (i != 0 && i != this.grid - 1 && j != 0 && j != this.grid - 1 && k != 0 && k != this.grid - 1) continue;
                    double d0 = (float)i / ((float)this.grid - 1.0f) * 2.0f - 1.0f;
                    double d1 = (float)j / ((float)this.grid - 1.0f) * 2.0f - 1.0f;
                    double d2 = (float)k / ((float)this.grid - 1.0f) * 2.0f - 1.0f;
                    double d3 = Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
                    d0 /= d3;
                    d1 /= d3;
                    d2 /= d3;
                    double d5 = this.field_77284_b;
                    double d6 = this.field_77285_c;
                    double d7 = this.field_77282_d;
                    float f2 = 0.3f;
                    for (float f1 = this.field_77280_f * (0.7f + this.worldObj.field_73012_v.nextFloat() * 0.6f); f1 > 0.0f; f1 -= f2 * 0.75f) {
                        int health;
                        int j1 = MathHelper.func_76128_c((double)d5);
                        int k1 = MathHelper.func_76128_c((double)d6);
                        int l1 = MathHelper.func_76128_c((double)d7);
                        Block block = this.worldObj.func_147439_a(j1, k1, l1);
                        int meta = this.worldObj.func_72805_g(j1, k1, l1);
                        if (block.func_149688_o() != Material.field_151579_a) {
                            float f3 = block.getExplosionResistance(this.field_77283_e, this.worldObj, j1, k1, l1, this.field_77284_b, this.field_77285_c, this.field_77282_d);
                            f1 -= (f3 + 0.3f) * f2;
                        }
                        if ((health = BobbyBreaker.getResistanceValue(block, meta)) > 0) {
                            hashset.add(new ChunkPosition(j1, k1, l1));
                            continue;
                        }
                        d5 += d0 * (double)f2;
                        d6 += d1 * (double)f2;
                        d7 += d2 * (double)f2;
                    }
                }
            }
        }
        this.field_77281_g.addAll(hashset);
    }

    public void func_77279_a(boolean something) {
        for (ChunkPosition chunkposition : this.field_77281_g) {
            int x = chunkposition.field_151329_a;
            int y = chunkposition.field_151327_b;
            int z = chunkposition.field_151328_c;
            ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts(x, z);
            if (!ClowderEvents.canExplode(owner, this.worldObj, x, y, z)) continue;
            Block block = this.worldObj.func_147439_a(x, y, z);
            int meta = this.worldObj.func_72805_g(x, y, z);
            boolean result = this.handle(this.worldObj, block, meta, x, y, z);
            if (block.func_149688_o() == Material.field_151579_a || result) continue;
            block.onBlockExploded(this.worldObj, x, y, z, (Explosion)this);
        }
    }

    public boolean handle(World world, Block b, int meta, int posX, int posY, int posZ) {
        int dim = world.field_73011_w.field_76574_g;
        int res = BobbyBreaker.getResistanceValue(b, meta);
        if (res > 0) {
            float health = BobbyBreaker.getValue(posX, posY, posZ, dim);
            if (health == -1.0f) {
                health = res;
            }
            double x = this.field_77284_b;
            double y = this.field_77285_c;
            double z = this.field_77282_d;
            if (!MainRegistry.bb_rng) {
                x = (int)x;
                y = (int)y;
                z = (int)z;
            }
            Vec3 vec = Vec3.func_72443_a((double)(this.field_77284_b - ((double)posX + 0.5)), (double)(this.field_77285_c - ((double)posY + 0.5)), (double)(this.field_77282_d - ((double)posZ + 0.5)));
            float damage = (float)((double)this.field_77280_f / vec.func_72433_c());
            int dmg = 10 - (int)Math.ceil((health -= (damage = Math.min(damage, this.field_77280_f * 2.0f))) / (float)res * 10.0f);
            if (dmg < 1) {
                dmg = 1;
            }
            if (dmg > 9) {
                dmg = 9;
            }
            if (health > 0.0f) {
                BobbyBreaker.setValue(posX, posY, posZ, dim, health);
                int key = 1;
                key = 31 * key + posX;
                key = 31 * key + posY;
                key = 31 * key + posZ;
                world.func_147443_d(key, posX, posY, posZ, dmg);
                return true;
            }
            BobbyBreaker.removeEntry(posX, posY, posZ, dim);
        }
        return false;
    }
}

