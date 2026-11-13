/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityDebug
extends TileEntity {
    public void func_145845_h() {
        if (this.field_145850_b.field_72995_K) {
            Random rand = this.field_145850_b.field_73012_v;
            for (int i = 0; i < 15; ++i) {
                this.field_145850_b.func_72869_a("smoke", (double)this.field_145851_c + 0.25 + rand.nextDouble() * 0.5, (double)this.field_145848_d + 1.25, (double)this.field_145849_e - 3.5 - rand.nextDouble() * 1.25, 0.0, 0.1, -0.1);
            }
            this.field_145850_b.func_72869_a("flame", (double)this.field_145851_c + 0.25 + rand.nextDouble() * 0.5, (double)this.field_145848_d + 1.35, (double)this.field_145849_e - 3.5 - rand.nextDouble() * 1.25, 0.0, 0.0, 0.0);
            if (rand.nextInt(25) == 0) {
                this.field_145850_b.func_72869_a("lava", (double)this.field_145851_c + 0.25 + rand.nextDouble() * 0.5, (double)this.field_145848_d + 1.35, (double)this.field_145849_e - 4.5, 0.0, 0.0, 0.0);
            }
        }
    }

    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntity.INFINITE_EXTENT_AABB;
    }

    @SideOnly(value=Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}

