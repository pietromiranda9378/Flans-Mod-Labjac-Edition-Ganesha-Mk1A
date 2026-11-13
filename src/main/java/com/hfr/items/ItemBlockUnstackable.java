/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.item.ItemBlock
 */
package com.hfr.items;

import com.hfr.blocks.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockUnstackable
extends ItemBlock {
    public ItemBlockUnstackable(Block block) {
        super(block);
        if (block == ModBlocks.machine_derrick) {
            this.func_77625_d(16);
        } else {
            this.func_77625_d(1);
        }
    }
}

