/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 */
package com.hfr.items;

import com.hfr.items.ModItems;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;

public class ItemModFood
extends ItemFood {
    public ItemModFood(int p_i45340_1_) {
        super(p_i45340_1_, false);
    }

    public void func_77624_a(ItemStack itemstack, EntityPlayer player, List list, boolean bool) {
        if (this == ModItems.canned_jizz) {
            list.add("Extra goopy!");
        }
    }
}

