/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.world.IBlockAccess
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;

public class TileEntityChlorineSeal
extends TileEntity {
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_72864_z(this.field_145851_c, this.field_145848_d, this.field_145849_e)) {
            this.spread(this.field_145851_c, this.field_145848_d, this.field_145849_e, 0);
        }
    }

    private void spread(int x, int y, int z, int index) {
        if (index > 50) {
            return;
        }
        Block b = this.field_145850_b.func_147439_a(x, y, z);
        if (b.isReplaceable((IBlockAccess)this.field_145850_b, x, y, z) && !b.func_149688_o().func_76224_d()) {
            this.field_145850_b.func_147449_b(x, y, z, ModBlocks.chlorine_gas);
        }
        if ((b = this.field_145850_b.func_147439_a(x, y, z)) != ModBlocks.chlorine_gas && b != ModBlocks.vent_chlorine_seal) {
            return;
        }
        switch (this.field_145850_b.field_73012_v.nextInt(6)) {
            case 0: {
                this.spread(x + 1, y, z, index + 1);
                break;
            }
            case 1: {
                this.spread(x - 1, y, z, index + 1);
                break;
            }
            case 2: {
                this.spread(x, y + 1, z, index + 1);
                break;
            }
            case 3: {
                this.spread(x, y - 1, z, index + 1);
                break;
            }
            case 4: {
                this.spread(x, y, z + 1, index + 1);
                break;
            }
            case 5: {
                this.spread(x, y, z - 1, index + 1);
            }
        }
    }
}

