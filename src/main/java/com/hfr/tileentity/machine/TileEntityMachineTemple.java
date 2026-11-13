/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 */
package com.hfr.tileentity.machine;

import com.hfr.items.ModItems;
import com.hfr.main.MainRegistry;
import com.hfr.tileentity.machine.TileEntityMachineBase;
import net.minecraft.item.ItemStack;

public class TileEntityMachineTemple
extends TileEntityMachineBase {
    public TileEntityMachineTemple() {
        super(1);
    }

    @Override
    public String getName() {
        return "container.temple";
    }

    @Override
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.field_73012_v.nextInt(MainRegistry.temple * 20) == 0) {
            if (this.slots[0] == null) {
                this.slots[0] = new ItemStack(ModItems.scroll);
            } else if (this.slots[0].func_77973_b() == ModItems.scroll && this.slots[0].field_77994_a < 4) {
                ++this.slots[0].field_77994_a;
            }
        }
    }
}

