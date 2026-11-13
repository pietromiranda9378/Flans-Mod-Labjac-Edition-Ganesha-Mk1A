/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.Item
 */
package com.hfr.main;

import com.hfr.blocks.ModBlocks;
import com.hfr.items.ModItems;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class CreativeTabHFR
extends CreativeTabs {
    public CreativeTabHFR(int p_i1853_1_, String p_i1853_2_) {
        super(p_i1853_1_, p_i1853_2_);
    }

    public Item func_78016_d() {
        if (Item.func_150898_a((Block)ModBlocks.machine_radar) != null) {
            return Item.func_150898_a((Block)ModBlocks.machine_radar);
        }
        return ModItems.sexlol;
    }
}

