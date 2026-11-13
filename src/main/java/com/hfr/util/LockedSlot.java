/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 */
package com.hfr.util;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class LockedSlot
extends Slot {
    public LockedSlot(IInventory inv, int index, int x, int y) {
        super(inv, index, x, y);
    }

    public boolean func_75214_a(ItemStack stack) {
        return false;
    }
}

