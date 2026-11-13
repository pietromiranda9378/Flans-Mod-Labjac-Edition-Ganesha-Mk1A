/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.AxisAlignedBB
 */
package com.hfr.tileentity.prop;

import com.hfr.blocks.ModBlocks;
import com.hfr.main.MainRegistry;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityBerlin
extends TileEntity {
    public void func_145845_h() {
        if (this.func_145838_q() == ModBlocks.berlin_wall) {
            boolean rot = this.func_145832_p() == 12 || this.func_145832_p() == 13;
            List entities = this.field_145850_b.func_72872_a(Entity.class, AxisAlignedBB.func_72330_a((double)(this.field_145851_c - (rot ? 1 : 0)), (double)(this.field_145848_d + 6), (double)(this.field_145849_e - (rot ? 0 : 1)), (double)(this.field_145851_c + (rot ? 2 : 1)), (double)(this.field_145848_d + 7), (double)(this.field_145849_e + (rot ? 1 : 2))));
            for (Entity entity : entities) {
                entity.func_70110_aj();
                entity.func_70097_a(MainRegistry.wire, 2.5f);
            }
        }
    }
}

