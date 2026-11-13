/*
 * Decompiled with CFR 0.152.
 */
package com.hfr.tileentity.machine;

import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineBase;

public class TileEntityBox
extends TileEntityMachineBase {
    public int mold;

    public TileEntityBox() {
        super(15);
    }

    @Override
    public String getName() {
        return "container.box";
    }

    @Override
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            ++this.mold;
            if (this.mold >= MainRegistry.mold) {
                this.field_145850_b.func_147480_a(this.field_145851_c, this.field_145848_d, this.field_145849_e, false);
            }
            this.updateGauge(this.mold, 0, 15);
        }
    }

    @Override
    public void processGauge(int val, int id) {
        this.mold = val;
    }

    public int getMoldScaled(int i) {
        return this.mold * i / MainRegistry.mold;
    }
}

