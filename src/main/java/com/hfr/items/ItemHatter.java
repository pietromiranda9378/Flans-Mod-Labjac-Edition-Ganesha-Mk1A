/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.world.World
 */
package com.hfr.items;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemHatter
extends Item {
    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        ItemStack slot = player.field_71071_by.func_70301_a(0);
        if (slot != null && slot.func_77973_b() instanceof ItemBlock) {
            player.field_71071_by.field_70460_b[3] = slot.func_77946_l();
            world.func_72956_a((Entity)player, "hfr:item.techBleep", 1.0f, 1.0f);
        }
        return stack;
    }
}

