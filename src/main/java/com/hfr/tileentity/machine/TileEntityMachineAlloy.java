/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 */
package com.hfr.tileentity.machine;

import com.hfr.tileentity.machine.TileEntityMachineBase;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class TileEntityMachineAlloy
extends TileEntityMachineBase {
    public int progress = 0;
    public static final int maxProgress = 600;
    public int fuel = 0;
    public static final int coalValue = 4;
    public static final int maxFuel = 256;

    public TileEntityMachineAlloy() {
        super(4);
    }

    @Override
    public String getName() {
        return "container.machineAlloy";
    }

    @Override
    public void func_145845_h() {
        if (!this.field_145850_b.field_72995_K) {
            while (this.slots[2] != null && this.slots[2].func_77973_b() == Items.field_151044_h && this.fuel <= 252) {
                this.func_70298_a(2, 1);
                this.fuel += 4;
            }
            while (this.slots[2] != null && this.slots[2].func_77973_b() == Item.func_150898_a((Block)Blocks.field_150402_ci) && this.fuel <= 216) {
                this.func_70298_a(2, 1);
                this.fuel += 40;
            }
        }
    }

    public int getProgressScaled(int i) {
        return this.progress * i / 600;
    }

    public int getFuelScaled(int i) {
        return this.fuel * i / 256;
    }
}

