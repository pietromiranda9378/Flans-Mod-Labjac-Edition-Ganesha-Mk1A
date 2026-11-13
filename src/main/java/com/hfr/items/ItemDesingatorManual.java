/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.hfr.items;

import com.hfr.main.MainRegistry;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class ItemDesingatorManual
extends Item {
    public ItemStack func_77659_a(ItemStack stack, World world, EntityPlayer player) {
        if (world.field_72995_K) {
            player.openGui((Object)MainRegistry.instance, 99, world, 0, 0, 0);
        }
        return stack;
    }

    public void func_77622_d(ItemStack p_77622_1_, World p_77622_2_, EntityPlayer p_77622_3_) {
        p_77622_1_.field_77990_d = new NBTTagCompound();
        p_77622_1_.field_77990_d.func_74768_a("xCoord", 0);
        p_77622_1_.field_77990_d.func_74768_a("zCoord", 0);
    }

    public void func_77624_a(ItemStack stack, EntityPlayer player, List list, boolean bool) {
        if (stack.field_77990_d != null) {
            list.add("Target Coordinates:");
            list.add("X: " + String.valueOf(stack.field_77990_d.func_74762_e("xCoord")));
            list.add("Z: " + String.valueOf(stack.field_77990_d.func_74762_e("zCoord")));
        } else {
            list.add("Please select a target.");
        }
    }
}

