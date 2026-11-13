/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.world.World
 */
package com.hfr.entity.grenade;

import com.hfr.blocks.ModBlocks;
import com.hfr.clowder.ClowderTerritory;
import com.hfr.entity.grenade.EntityGrenadeBouncyBase;
import com.hfr.items.ItemGrenade;
import com.hfr.items.ModItems;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityGrenadeGas
extends EntityGrenadeBouncyBase {
    private static final String __OBFID = "CL_00001722";
    Random field_70146_Z = new Random();

    public EntityGrenadeGas(World p_i1773_1_) {
        super(p_i1773_1_);
    }

    public EntityGrenadeGas(World p_i1774_1_, EntityLivingBase p_i1774_2_) {
        super(p_i1774_1_, p_i1774_2_);
    }

    public EntityGrenadeGas(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_) {
        super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
    }

    @Override
    public void explode() {
        if (!this.field_70170_p.field_72995_K) {
            this.func_70106_y();
            this.field_70170_p.func_72908_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, "random.fizz", 5.0f, 1.0f);
            ClowderTerritory.Ownership owner = ClowderTerritory.getOwnerFromInts((int)this.field_70165_t, (int)this.field_70161_v);
            if (owner.zone == ClowderTerritory.Zone.SAFEZONE || owner.zone == ClowderTerritory.Zone.WARZONE || owner.owner != null && !owner.owner.isRaidable()) {
                return;
            }
            int r = 10;
            int r2 = r * r;
            int r22 = r2 / 2;
            for (int xx = -r; xx < r; ++xx) {
                int X = xx + (int)this.field_70165_t;
                int XX = xx * xx;
                for (int yy = -r; yy < r; ++yy) {
                    int Y = yy + (int)this.field_70163_u;
                    int YY = XX + yy * yy;
                    for (int zz = -r; zz < r; ++zz) {
                        int Z = zz + (int)this.field_70161_v;
                        int ZZ = YY + zz * zz;
                        if (ZZ >= r22 - this.field_70146_Z.nextInt(3) || this.field_70146_Z.nextInt(3) == 0 || this.field_70170_p.func_147439_a(X, Y, Z).func_149688_o() != Material.field_151579_a) continue;
                        this.field_70170_p.func_147449_b(X, Y, Z, ModBlocks.chlorine_gas);
                    }
                }
            }
        }
    }

    @Override
    protected int getMaxTimer() {
        return ItemGrenade.getFuseTicks(ModItems.grenade_gas);
    }

    @Override
    protected double getBounceMod() {
        return 0.25;
    }
}

