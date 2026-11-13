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

import com.hfr.tileentity.machine.TileEntityBox;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerBox
extends Container {
    private TileEntityBox diFurnace;

    public ContainerBox(InventoryPlayer invPlayer, TileEntityBox tedf) {
        int j;
        int i;
        this.diFurnace = tedf;
        for (i = 0; i < 3; ++i) {
            for (j = 0; j < 5; ++j) {
                this.func_75146_a(new Slot((IInventory)tedf, j + i * 5, 44 + j * 18, 17 + i * 18));
            }
        }
        for (i = 0; i < 3; ++i) {
            for (j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)invPlayer, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)invPlayer, i, 8 + i * 18, 142));
        }
    }

    public void func_75132_a(ICrafting crafting) {
        super.func_75132_a(crafting);
    }

    public ItemStack func_82846_b(EntityPlayer p_82846_1_, int par2) {
        ItemStack var3 = null;
        Slot var4 = (Slot)this.field_75151_b.get(par2);
        if (var4 != null && var4.func_75216_d()) {
            ItemStack var5 = var4.func_75211_c();
            var3 = var5.func_77946_l();
            if (par2 <= 14 ? !this.func_75135_a(var5, 15, this.field_75151_b.size(), true) : !this.func_75135_a(var5, 0, 15, false)) {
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
        return this.diFurnace.func_70300_a(player);
    }
}

