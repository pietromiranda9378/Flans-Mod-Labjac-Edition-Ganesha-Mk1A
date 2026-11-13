/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tileentity.TileEntity
 */
package com.hfr.tileentity.machine;

import com.hfr.blocks.BlockDummyable;
import net.minecraft.tileentity.TileEntity;

public class TileEntityProxyBase
extends TileEntity {
    public boolean canUpdate() {
        return false;
    }

    public TileEntity getTE() {
        TileEntity te;
        BlockDummyable dummy;
        int[] pos;
        if (this.func_145838_q() instanceof BlockDummyable && (pos = (dummy = (BlockDummyable)this.func_145838_q()).findCore(this.field_145850_b, this.field_145851_c, this.field_145848_d, this.field_145849_e)) != null && (te = this.field_145850_b.func_147438_o(pos[0], pos[1], pos[2])) != null) {
            return te;
        }
        return null;
    }
}

