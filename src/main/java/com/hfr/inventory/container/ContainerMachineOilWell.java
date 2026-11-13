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

import com.hfr.tileentity.machine.TileEntityMachineDerrick;
import com.hfr.util.LockedSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerMachineOilWell
extends Container {
    private TileEntityMachineDerrick testNuke;
    private int warning = 0;
    private int warning2 = 0;

    public ContainerMachineOilWell(InventoryPlayer invPlayer, TileEntityMachineDerrick tedf) {
        int i;
        this.testNuke = tedf;
        this.func_75146_a(new Slot((IInventory)tedf, 0, 44, 54));
        this.func_75146_a(new Slot((IInventory)tedf, 1, 134, 18));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 2, 134, 54));
        this.func_75146_a(new Slot((IInventory)tedf, 3, 134, 72));
        this.func_75146_a(new LockedSlot((IInventory)tedf, 4, 134, 108));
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
        crafting.func_71112_a((Container)this, 1, this.testNuke.warning);
        crafting.func_71112_a((Container)this, 2, this.testNuke.warning2);
    }

    public ItemStack func_82846_b(EntityPlayer p_82846_1_, int par2) {
        ItemStack var3 = null;
        Slot var4 = (Slot)this.field_75151_b.get(par2);
        if (var4 != null && var4.func_75216_d()) {
            ItemStack var5 = var4.func_75211_c();
            var3 = var5.func_77946_l();
            if (par2 <= 5 ? !this.func_75135_a(var5, 6, this.field_75151_b.size(), true) : !this.func_75135_a(var5, 0, 2, false) && !this.func_75135_a(var5, 3, 4, false) && !this.func_75135_a(var5, 5, 6, false)) {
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

    public void func_75142_b() {
        super.func_75142_b();
        for (int i = 0; i < this.field_75149_d.size(); ++i) {
            ICrafting par1 = (ICrafting)this.field_75149_d.get(i);
            if (this.warning != this.testNuke.warning) {
                par1.func_71112_a((Container)this, 1, this.testNuke.warning);
            }
            if (this.warning2 == this.testNuke.warning2) continue;
            par1.func_71112_a((Container)this, 2, this.testNuke.warning2);
        }
        this.warning = this.testNuke.warning;
        this.warning2 = this.testNuke.warning2;
    }

    public void func_75137_b(int i, int j) {
        if (i == 1) {
            this.testNuke.warning = j;
        }
        if (i == 2) {
            this.testNuke.warning2 = j;
        }
    }
}

