/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 */
package com.hfr.items;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ItemTankBlock
extends ItemBlock {
    public ItemTankBlock(Block p_i45328_1_) {
        super(p_i45328_1_);
        this.func_77625_d(1);
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        if (stack.func_77942_o()) {
            int fill = stack.field_77990_d.func_74762_e("fill");
            if (fill > 0) {
                String s = "";
                switch (stack.field_77990_d.func_74762_e("type")) {
                    case 0: {
                        s = "Crude Oil";
                        break;
                    }
                    case 1: {
                        s = "Natural Gas";
                        break;
                    }
                    case 2: {
                        s = "Bunker Fuel";
                        break;
                    }
                    case 3: {
                        s = "Dieles";
                        break;
                    }
                    case 4: {
                        s = "Jet Fuel";
                        break;
                    }
                    case 5: {
                        s = "Petroleum Gas";
                    }
                }
                list.add("Type: " + s);
                list.add("Amount: " + fill);
            } else {
                list.add("Empty");
            }
        } else {
            list.add("Empty");
        }
    }
}

