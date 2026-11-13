/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 */
package com.flansmod.common;

import com.flansmod.common.FlansMod;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ItemBlockManyNames
extends ItemBlock {
    public ItemBlockManyNames(Block b) {
        super(b);
        this.func_77627_a(true);
    }

    public String func_77667_c(ItemStack stack) {
        return super.func_77658_a() + "." + stack.func_77960_j();
    }

    public int func_77647_b(int par1) {
        return par1;
    }

    public CreativeTabs[] getCreativeTabs() {
        return new CreativeTabs[]{FlansMod.tabFlanDriveables, FlansMod.tabFlanGuns, FlansMod.tabFlanTeams, FlansMod.tabFlanParts};
    }
}

