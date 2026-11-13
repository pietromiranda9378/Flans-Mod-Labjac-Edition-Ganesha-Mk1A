/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common.driveables;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.ItemPlane;
import com.flansmod.common.driveables.ItemVehicle;
import com.flansmod.common.driveables.mechas.ItemMecha;
import com.flansmod.common.guns.ItemBullet;
import com.flansmod.common.guns.ItemGrenade;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class SlotDriveableAmmunition
extends Slot {
    int slotd = 0;
    boolean restrictInput = false;
    boolean flyingNow = false;

    public SlotDriveableAmmunition(IInventory inv, int e, int x, int y, boolean filterInput, boolean flying) {
        super(inv, e, x, y);
        this.slotd = e;
        this.restrictInput = filterInput;
        this.flyingNow = flying;
    }

    public boolean func_75214_a(ItemStack stack) {
        if (stack == null || stack.func_77973_b() == null) {
            return true;
        }
        Item item = stack.func_77973_b();
        if (item instanceof ItemVehicle || item instanceof ItemPlane || item instanceof ItemMecha || this.flyingNow) {
            return false;
        }
        if (!this.restrictInput) {
            return true;
        }
        FlansMod.log("E %b", item instanceof ItemBullet || item instanceof ItemGrenade);
        return item instanceof ItemBullet || item instanceof ItemGrenade;
    }

    public void func_75215_d(ItemStack stack) {
        if (!this.func_75214_a(stack)) {
            return;
        }
        this.field_75224_c.func_70299_a(this.slotd, stack);
        this.func_75218_e();
    }
}

