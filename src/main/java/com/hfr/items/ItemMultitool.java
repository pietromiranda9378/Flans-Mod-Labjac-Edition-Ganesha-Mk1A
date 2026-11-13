/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.fml.relauncher.Side
 *  cpw.mods.fml.relauncher.SideOnly
 *  net.minecraft.block.Block
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 */
package com.hfr.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemMultitool
extends Item {
    public float getDigSpeed(ItemStack stack, Block block, int meta) {
        try {
            return Math.max(block.func_149712_f(null, 0, 0, 0) * 10.0f, 5.0f);
        }
        catch (NullPointerException nullPointerException) {
            return 5.0f;
        }
    }

    public int getHarvestLevel(ItemStack stack, String toolClass) {
        return 1000;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }

    public boolean func_150897_b(Block block) {
        return true;
    }
}

