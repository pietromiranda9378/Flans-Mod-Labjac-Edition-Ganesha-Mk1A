/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.ICrafting
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 */
package com.hfr.inventory.container;

import com.hfr.items.ModItems;
import com.hfr.tileentity.machine.TileEntityMachineRefinery;
import com.hfr.util.LockedSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerMachineRefinery
extends Container {
    private TileEntityMachineRefinery testNuke;

    public ContainerMachineRefinery(InventoryPlayer invPlayer, TileEntityMachineRefinery tedf) {
        int i;
        this.testNuke = tedf;
        this.func_75146_a(new Slot((IInventory)tedf, 0, 8, 90));
        this.func_75146_a(new Slot((IInventory)tedf, 1, 35, 90));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 2, 35, 108));
        this.func_75146_a(new Slot((IInventory)tedf, 3, 80, 90));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 4, 80, 108));
        this.func_75146_a(new Slot((IInventory)tedf, 5, 98, 90));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 6, 98, 108));
        this.func_75146_a(new Slot((IInventory)tedf, 7, 116, 90));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 8, 116, 108));
        this.func_75146_a(new Slot((IInventory)tedf, 9, 134, 90));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 10, 134, 108));
        for (i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)invPlayer, j + i * 9 + 9, 8 + j * 18, 84 + i * 18 + 56));
            }
        }
        for (i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)invPlayer, i, 8 + i * 18, 198));
        }
    }

    public void func_75132_a(ICrafting crafting) {
        super.func_75132_a(crafting);
    }

    public ItemStack func_82846_b(EntityPlayer p_82846_1_, int par2) {
        ItemStack var3 = null;
        Slot var4 = (Slot)this.field_75151_b.get(par2);
        if (var4 != null && var4.func_75216_d()) {
            ItemStack stack;
            ItemStack var5 = var4.func_75211_c();
            var3 = var5.func_77946_l();
            if (par2 <= 10 ? !this.func_75135_a(var5, 11, this.field_75151_b.size(), true) : ((var3 = (stack = var4.func_75211_c()).func_77946_l()).func_77973_b() == ModItems.canister_empty ? !this.func_75135_a(var5, 3, 4, false) && !this.func_75135_a(var5, 5, 6, false) && !this.func_75135_a(var5, 7, 8, false) : (var3.func_77973_b() == ModItems.canister_oil ? !this.func_75135_a(var5, 1, 2, false) : (var3.func_77973_b() == ModItems.gas_empty ? !this.func_75135_a(var5, 9, 10, false) : !this.func_75135_a(var5, 0, 1, false))))) {
                return null;
            }
            if (var5.field_77994_a == 0) {
                var4.func_75215_d((ItemStack)null);
            } else {
                var4.func_75218_e();
            }
        }
        return var3;
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.testNuke.func_70300_a(player);
    }
}

